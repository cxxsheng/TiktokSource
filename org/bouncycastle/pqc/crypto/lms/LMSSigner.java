package org.bouncycastle.pqc.crypto.lms;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.pqc.crypto.MessageSigner;

/* loaded from: classes41.dex */
public class LMSSigner implements MessageSigner {
    public LMSPrivateKeyParameters privKey;
    public LMSPublicKeyParameters pubKey;

    @Override // org.bouncycastle.pqc.crypto.MessageSigner
    public byte[] generateSignature(byte[] bArr) {
        try {
            return LMS.generateSign(this.privKey, bArr).getEncoded();
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unable to encode signature: ");
            sb.append(e.getMessage());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }

    @Override // org.bouncycastle.pqc.crypto.MessageSigner
    public void init(boolean z, CipherParameters cipherParameters) {
        if (z) {
            this.privKey = (LMSPrivateKeyParameters) cipherParameters;
        } else {
            this.pubKey = (LMSPublicKeyParameters) cipherParameters;
        }
    }

    @Override // org.bouncycastle.pqc.crypto.MessageSigner
    public boolean verifySignature(byte[] bArr, byte[] bArr2) {
        try {
            return LMS.verifySignature(this.pubKey, LMSSignature.getInstance(bArr2), bArr);
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unable to decode signature: ");
            sb.append(e.getMessage());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }
}
