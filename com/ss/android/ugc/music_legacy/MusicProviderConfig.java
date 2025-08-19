package com.ss.android.ugc.music_legacy;

import X.C1DQS;
import X.C20063913Vq;
import X.C2259911DQs;
import android.text.TextUtils;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes44.dex */
public final class MusicProviderConfig {
    public static final MusicProviderConfig LIZ = new MusicProviderConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(560));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(559));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(561));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(558));

    public static final MusicProviderConfig getInstance() {
        return LIZ;
    }

    public static String LIZ() {
        String str = (String) LIZIZ.getValue();
        if (!StringsKt__StringsJVMKt.endsWith$default(str, "/", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(File.separator);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public static String LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) LIZIZ.getValue());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DigestUtils.md5Hex(str));
        sb2.append(".mp3");
        sb.append(StringBuilderCache.release(sb2));
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(UrlModel urlModel, String str) {
        String strLIZJ;
        String urlKey;
        String strRelease;
        String strLJFF = null;
        if (urlModel != null) {
            strLIZJ = C2259911DQs.LIZJ(urlModel);
            urlKey = urlModel.getUrlKey();
        } else {
            strLIZJ = null;
            urlKey = null;
        }
        if (str != null) {
            strLJFF = C2259911DQs.LJFF(strLIZJ, str, urlKey);
        }
        if (TextUtils.isEmpty(strLJFF)) {
            IMusicExternalServiceKt.LIZ().LJIIJ().LIZLLL("MusicProviderConfig getFilePathById music id is null");
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZ());
            sb.append(C20063913Vq.LIZ(strLJFF));
            strRelease = StringBuilderCache.release(sb);
        }
        C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getFilePathForDownload key=");
        sb2.append(strLJFF);
        sb2.append(" path=");
        sb2.append(strRelease);
        c1dqsLJIIJ.d(StringBuilderCache.release(sb2));
        return strRelease;
    }
}
