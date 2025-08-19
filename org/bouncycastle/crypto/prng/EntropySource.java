package org.bouncycastle.crypto.prng;

/* loaded from: classes41.dex */
public interface EntropySource {
    int entropySize();

    byte[] getEntropy();

    boolean isPredictionResistant();
}
