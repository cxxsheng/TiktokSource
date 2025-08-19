package org.bouncycastle.cms;

/* loaded from: classes41.dex */
public interface SignerInformationVerifierProvider {
    SignerInformationVerifier get(SignerId signerId);
}
