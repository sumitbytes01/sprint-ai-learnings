# sprint-ai-learnings

As java developers, we dont want to create LLMs or start things from scratch or to train models.
We want to use existing LLMs in our application using our skills to make our application more powerful
and LLM capable.

Artificial Intelligence:
Artificial intelligence (AI) is the broad field of computer science focused on creating systems that can perform tasks
requiring human-like intelligence, such as reasoning, learning, perception, and decision-making.

Machine Learning:
Unlike regular programming, Machine learning (ML) is a subset of artificial intelligence where algorithms learn patterns
from data to make
predictions or decisions without being explicitly programmed for every scenario.

    Supervised, unsupervised, and reinforcement learning are three main ways of training machine learning models, differing
    mainly in the kind of data and feedback they use.

    Supervised learning
    Uses labeled data: each input comes with a known correct output (label), and the model learns a mapping from inputs to
    outputs.
    Typical problems:
    Classification (spam/not spam, cat vs dog).
    Regression (predicting house prices, sales).

    Unsupervised learning
    Uses unlabeled data: only inputs are given, with no explicit correct output; the model tries to find structure or
    patterns in the data.
    Typical problems:
    Clustering (grouping similar customers).
    Dimensionality reduction (PCA), anomaly detection.

    Reinforcement learning
    Involves an agent interacting with an environment, taking actions and receiving rewards or penalties as feedback over
    time.
    Goal is to learn a policy (strategy) that maximizes cumulative reward, often in sequential decision-making tasks (games,
    robotics, trading, self-driving cars).

    In short:
    
    Supervised: learn from labeled examples to predict outputs.
    
    Unsupervised: find hidden patterns in unlabeled data.
    
    Reinforcement: learn by trial and error from rewards in an environment.

    Use case of machine learning:
    Facial recognition
    Recognising tumors on xray scans
    Abnormality on ultrasounds
    Self drive mode
    Fraud detection
    Spam filtering
    Recommendation system: Netflix

Deep Learning:
    Deep learning is a subset of machine learning that uses **multi-layered** **artificial neural networks**—often
    with dozens or hundreds of layers—to automatically learn hierarchical patterns from raw, unstructured data like
    images, text, or audio.
    **Neural networks** in deep learning stack layers of interconnected nodes: 
    **early layers** detect simple features (edges in
    images), 
    **middle layers** combine them into shapes or patterns, and 
    **final layers** recognize complex objects (faces, speech).

    Training involves feeding massive datasets through these networks, adjusting weights via backpropagation to minimize
    prediction errors—no manual feature engineering needed, unlike traditional ML.

    Common applications
    Computer vision: Image classification, object detection (e.g., self-driving cars).
    NLP: Translation, chatbots, sentiment analysis via Transformers.
    Other: Speech recognition, recommendation systems, generative AI like Stable Diffusion.

**Aspect	        Machine Learning	                                            Deep Learning**
Data needs	    Smaller, often structured; requires feature extraction	Massive raw data; learns features automatically

Architecture	Simpler models (trees, SVMs)	                        Deep neural networks (CNNs, RNNs, Transformers)

Compute	            CPU-friendly	                                        GPU/TPU heavy for parallel processing

Interpretability	More transparent	                                            Often "black box"

LLMs:
    Attention mechanism:
        Attention is all you need.
        introduced in 2017
        allows models to understand context by focusing on relevant parts of text , similar to how humans read 
    Transformer Architecture:
        A specialised neural network designed to understand language.
        Uses attention mechanism to understand the importance of words in context.
        input text -> tokenization -> Neural Nw pattern recognition -> Prediction match(87%)
        next word partition
    How LLMs learn:
        Training Process:
            Pre-Training: foundation work
            Fine-tuning: Specialization
    GPT
        Generative Pre-trained transformer
        Text generation, code generation, complex reasoning and problem solving

Prompt Engineering:
    Clear communication is key
    Structure determines success
    Zero shot
    One shot
    Few shots
    Chain of thoughts
    XML tag
    Task decomposition
Prompting with Audio/Voice
    Wisper Flow

Hints:
    use specifics
    use AI to improve your prompts
    specify a role wherever applicable
    Iterate and refine
    Save good prompts

Java and AI:
    prompt+open ai api key -> curl would do the job right ?
    Sprint AI provides us more, much more than a facility to make a rest api call

Sprint AI:
    Portable API support across AI providers for chat, audio and image.
    Addresses fundamental challenge of AI integration. Connecting you enterprise data and PIs with AI models.
    Support for all major AI model providers for chat completion,embeddings, text to image, audio transcription, text to speech 
    supports all major vector databases
    tools/function calling
    RAG
    Synchronous and streaming api options

Context window
    All messages gets added to the context window:
        System message
        Use message
        Assistant message
        Tools message
Pricing is based on the context window

GPT/Gemini/Claude
    task fit
    quality and benchmark
    context window
    latency and throughput
    cost and licensing
    privacy and data residency
    Integration and tooling
    Governance and support

Initialise a spring ai project
connect openAi LLM with Sprint Rest API
    blocking and non-blocking calls
Using Prompt
Using System Prompts

Structured Outputs

MultiModularity API

