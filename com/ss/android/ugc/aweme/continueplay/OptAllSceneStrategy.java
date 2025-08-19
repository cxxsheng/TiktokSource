package com.ss.android.ugc.aweme.continueplay;

import X.C1693370u3g;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class OptAllSceneStrategy {
    public static final OptAllSceneStrategy LIZ = new OptAllSceneStrategy();
    public static final Set<String> LIZIZ = new LinkedHashSet();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(119));

    public static boolean LIZJ(String str) {
        if (!Intrinsics.areEqual(str, "media_history") && !Intrinsics.areEqual(str, "personal_center") && !Intrinsics.areEqual(str, "general_search") && !Intrinsics.areEqual(str, "trends_page") && !Intrinsics.areEqual(str, "trending_page")) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(Aweme aweme) {
        if (PhotosService.LIZIZ.LJJJ().isSlides(aweme)) {
            return false;
        }
        if ((aweme == null || !aweme.isStory()) && !CommonAdDataBaseUtils.LJJJ(aweme) && !Intrinsics.areEqual(C1693370u3g.LIZ(aweme), Boolean.TRUE)) {
            if (aweme != null) {
                if (aweme.isLive() || aweme.getAwemeType() == 108 || aweme.getAwemeType() == 7000 || aweme.getAwemeType() == 163) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x018f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C960980b0P LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r19, java.lang.String r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.continueplay.OptAllSceneStrategy.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):X.0b0P");
    }
}
