package org.bouncycastle.pqc.crypto.xmss;

import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.pqc.crypto.xmss.OTSHashAddress;
import org.bouncycastle.pqc.crypto.xmss.XMSSPrivateKeyParameters;
import org.bouncycastle.pqc.crypto.xmss.XMSSPublicKeyParameters;

/* loaded from: classes41.dex */
public final class XMSSKeyPairGenerator implements AsymmetricCipherKeyPairGenerator {
    public XMSSParameters params;
    public SecureRandom prng;

    private XMSSPrivateKeyParameters generatePrivateKey(XMSSParameters xMSSParameters, SecureRandom secureRandom) {
        int treeDigestSize = xMSSParameters.getTreeDigestSize();
        byte[] bArr = new byte[treeDigestSize];
        secureRandom.nextBytes(bArr);
        byte[] bArr2 = new byte[treeDigestSize];
        secureRandom.nextBytes(bArr2);
        byte[] bArr3 = new byte[treeDigestSize];
        secureRandom.nextBytes(bArr3);
        XMSSPrivateKeyParameters.Builder builder = new XMSSPrivateKeyParameters.Builder(xMSSParameters);
        builder.withSecretKeySeed(bArr);
        builder.withSecretKeyPRF(bArr2);
        builder.withPublicSeed(bArr3);
        builder.withBDSState(new BDS(xMSSParameters, bArr3, bArr, (OTSHashAddress) new OTSHashAddress.Builder().build()));
        return builder.build();
    }

    @Override // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public AsymmetricCipherKeyPair generateKeyPair() {
        XMSSPrivateKeyParameters xMSSPrivateKeyParametersGeneratePrivateKey = generatePrivateKey(this.params, this.prng);
        XMSSNode root = xMSSPrivateKeyParametersGeneratePrivateKey.getBDSState().getRoot();
        XMSSPrivateKeyParameters.Builder builder = new XMSSPrivateKeyParameters.Builder(this.params);
        builder.withSecretKeySeed(xMSSPrivateKeyParametersGeneratePrivateKey.getSecretKeySeed());
        builder.withSecretKeyPRF(xMSSPrivateKeyParametersGeneratePrivateKey.getSecretKeyPRF());
        builder.withPublicSeed(xMSSPrivateKeyParametersGeneratePrivateKey.getPublicSeed());
        builder.withRoot(root.getValue());
        builder.withBDSState(xMSSPrivateKeyParametersGeneratePrivateKey.getBDSState());
        XMSSPrivateKeyParameters xMSSPrivateKeyParametersBuild = builder.build();
        XMSSPublicKeyParameters.Builder builder2 = new XMSSPublicKeyParameters.Builder(this.params);
        builder2.withRoot(root.getValue());
        builder2.withPublicSeed(xMSSPrivateKeyParametersBuild.getPublicSeed());
        return new AsymmetricCipherKeyPair((AsymmetricKeyParameter) builder2.build(), (AsymmetricKeyParameter) xMSSPrivateKeyParametersBuild);
    }

    @Override // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public void init(KeyGenerationParameters keyGenerationParameters) {
        XMSSKeyGenerationParameters xMSSKeyGenerationParameters = (XMSSKeyGenerationParameters) keyGenerationParameters;
        this.prng = xMSSKeyGenerationParameters.getRandom();
        this.params = xMSSKeyGenerationParameters.getParameters();
    }
}
