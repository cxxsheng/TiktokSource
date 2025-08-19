package org.bouncycastle.jcajce.provider.symmetric;

import com.bytedance.memoryx.StringBuilderCache;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

/* loaded from: classes41.dex */
public abstract class SymmetricAlgorithmProvider extends AlgorithmProvider {
    public void addCMacAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Mac.");
        sb.append(str);
        sb.append("-CMAC");
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb), str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Alg.Alias.Mac.");
        sb2.append(str);
        sb2.append("CMAC");
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("-CMAC");
        configurableProvider.addAlgorithm(strRelease, StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("KeyGenerator.");
        sb4.append(str);
        sb4.append("-CMAC");
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb4), str3);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Alg.Alias.KeyGenerator.");
        sb5.append(str);
        sb5.append("CMAC");
        String strRelease2 = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(str);
        sb6.append("-CMAC");
        configurableProvider.addAlgorithm(strRelease2, StringBuilderCache.release(sb6));
    }

    public void addGMacAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Mac.");
        sb.append(str);
        sb.append("-GMAC");
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb), str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Alg.Alias.Mac.");
        sb2.append(str);
        sb2.append("GMAC");
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("-GMAC");
        configurableProvider.addAlgorithm(strRelease, StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("KeyGenerator.");
        sb4.append(str);
        sb4.append("-GMAC");
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb4), str3);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Alg.Alias.KeyGenerator.");
        sb5.append(str);
        sb5.append("GMAC");
        String strRelease2 = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(str);
        sb6.append("-GMAC");
        configurableProvider.addAlgorithm(strRelease2, StringBuilderCache.release(sb6));
    }

    public void addPoly1305Algorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Mac.POLY1305-");
        sb.append(str);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb), str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Alg.Alias.Mac.POLY1305");
        sb2.append(str);
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("POLY1305-");
        sb3.append(str);
        configurableProvider.addAlgorithm(strRelease, StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("KeyGenerator.POLY1305-");
        sb4.append(str);
        configurableProvider.addAlgorithm(StringBuilderCache.release(sb4), str3);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Alg.Alias.KeyGenerator.POLY1305");
        sb5.append(str);
        String strRelease2 = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("POLY1305-");
        sb6.append(str);
        configurableProvider.addAlgorithm(strRelease2, StringBuilderCache.release(sb6));
    }
}
