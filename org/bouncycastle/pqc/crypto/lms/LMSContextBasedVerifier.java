package org.bouncycastle.pqc.crypto.lms;

/* loaded from: classes41.dex */
public interface LMSContextBasedVerifier {
    LMSContext generateLMSContext(byte[] bArr);

    boolean verify(LMSContext lMSContext);
}
