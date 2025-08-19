package com.bytedance.bdp.app.miniapp.pkg.base;

import com.bytedance.bdp.appbase.meta.impl.pkgloader.ttapkgdecoder.utils.PathUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class TTAPkgInfo {
    public final byte[] LIZ;
    public final HashMap<String, TTAPkgFile> LIZIZ;
    public final ArrayList<TTAPkgFile> LIZJ;
    public final Lazy LIZLLL;

    public final Collection<String> LIZIZ() {
        Set<String> setKeySet = this.LIZIZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "mFileMap.keys");
        return setKeySet;
    }

    public final byte[] getKeySeed() {
        return (byte[]) this.LIZLLL.getValue();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTAPkgInfo{mFile=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final TTAPkgFile LIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.LIZIZ.get(path);
    }

    public TTAPkgInfo(byte[] extraInfo) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        this.LIZ = extraInfo;
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new ArrayList<>();
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 116));
    }

    public final Set<String> fileListOfPath(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        HashSet hashSet = new HashSet();
        if (LIZIZ().isEmpty()) {
            return hashSet;
        }
        for (String str : LIZIZ()) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, path, false, 2, null)) {
                String relatePath = PathUtils.relativize(str, path);
                Intrinsics.checkNotNullExpressionValue(relatePath, "relatePath");
                String[] strArr = (String[]) new Regex("/").split(relatePath, 0).toArray(new String[0]);
                if (strArr.length != 0) {
                    hashSet.add(strArr[0]);
                }
            }
        }
        return hashSet;
    }
}
