package org.bouncycastle.jcajce.provider.util;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* loaded from: classes41.dex */
public abstract class AsymmetricAlgorithmProvider extends AlgorithmProvider {
    public void addSignatureAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("WITH");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("with");
        sb2.append(str2);
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("With");
        sb3.append(str2);
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append("/");
        sb4.append(str2);
        String strRelease4 = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Signature.");
        sb5.append(strRelease);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb5), str3);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("Alg.Alias.Signature.");
        sb6.append(strRelease2);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb6), strRelease);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("Alg.Alias.Signature.");
        sb7.append(strRelease3);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb7), strRelease);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("Alg.Alias.Signature.");
        sb8.append(strRelease4);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb8), strRelease);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("Alg.Alias.Signature.");
        sb9.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb9), strRelease);
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("Alg.Alias.Signature.OID.");
        sb10.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb10), strRelease);
    }

    public void addSignatureAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Signature.");
        sb.append(str);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb), str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Alg.Alias.Signature.");
        sb2.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb2), str);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Alg.Alias.Signature.OID.");
        sb3.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb3), str);
    }

    public void registerOid(ConfigurableProvider configurableProvider, ASN1ObjectIdentifier aSN1ObjectIdentifier, String str, AsymmetricKeyInfoConverter asymmetricKeyInfoConverter) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Alg.Alias.KeyFactory.");
        sb.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb), str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Alg.Alias.KeyPairGenerator.");
        sb2.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb2), str);
        configurableProvider.addKeyInfoConverter(aSN1ObjectIdentifier, asymmetricKeyInfoConverter);
    }

    public void registerOidAlgorithmParameterGenerator(ConfigurableProvider configurableProvider, ASN1ObjectIdentifier aSN1ObjectIdentifier, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Alg.Alias.AlgorithmParameterGenerator.");
        sb.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb), str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Alg.Alias.AlgorithmParameters.");
        sb2.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb2), str);
    }

    public void registerOidAlgorithmParameters(ConfigurableProvider configurableProvider, ASN1ObjectIdentifier aSN1ObjectIdentifier, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Alg.Alias.AlgorithmParameters.");
        sb.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb), str);
    }
}
