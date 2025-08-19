package org.bouncycastle.jcajce.provider.digest;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

/* loaded from: classes41.dex */
public abstract class DigestAlgorithmProvider extends AlgorithmProvider {
    public void addHMACAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HMAC");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Mac.");
        sb2.append(strRelease);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb2), str2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Alg.Alias.Mac.HMAC-");
        sb3.append(str);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb3), strRelease);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Alg.Alias.Mac.HMAC/");
        sb4.append(str);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb4), strRelease);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("KeyGenerator.");
        sb5.append(strRelease);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb5), str3);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("Alg.Alias.KeyGenerator.HMAC-");
        sb6.append(str);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb6), strRelease);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("Alg.Alias.KeyGenerator.HMAC/");
        sb7.append(str);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb7), strRelease);
    }

    public void addHMACAlias(ConfigurableProvider configurableProvider, String str, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HMAC");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Alg.Alias.Mac.");
        sb2.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb2), strRelease);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Alg.Alias.KeyGenerator.");
        sb3.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb3), strRelease);
    }
}
