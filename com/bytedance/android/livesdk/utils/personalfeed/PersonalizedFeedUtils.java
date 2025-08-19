package com.bytedance.android.livesdk.utils.personalfeed;

import X.C279360AqR;
import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes52.dex */
public final class PersonalizedFeedUtils {
    public static final PersonalizedFeedUtils LIZ = new PersonalizedFeedUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(308));

    public static C279360AqR LIZ() {
        return (C279360AqR) LIZIZ.getValue();
    }

    @JvmStatic
    public static final boolean enableWillShow() {
        LIZ.getClass();
        return LIZ().LIZLLL();
    }

    @JvmStatic
    public static final boolean isDirectEventNotify() {
        LIZ.getClass();
        return LIZ().LIZIZ();
    }

    @JvmStatic
    public static final boolean isIgnoreCheck() {
        LIZ.getClass();
        return LIZ().LJFF();
    }

    @JvmStatic
    public static final boolean isPersonalOpen() {
        LIZ.getClass();
        return LIZ().LIZJ();
    }

    @JvmStatic
    public static final int personalizedLoadMoreCount() {
        if (!isPersonalOpen()) {
            return -1;
        }
        LIZ.getClass();
        return (-1) + LIZ().LJI();
    }

    @JvmStatic
    public static final void logD(String subTag, String msg) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subTag:");
        sb.append(subTag);
        sb.append(", msg:");
        sb.append(msg);
        ALogger.d("PersonalizedFeedUtils", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void logE(String subTag, String msg) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subTag:");
        sb.append(subTag);
        sb.append(", msg:");
        sb.append(msg);
        ALogger.e("PersonalizedFeedUtils", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void logI(String subTag, String msg) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subTag:");
        sb.append(subTag);
        sb.append(", msg:");
        sb.append(msg);
        ALogger.i("PersonalizedFeedUtils", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final boolean canRequestPersonalizedFeed(Bundle bundle, String from) {
        boolean z;
        Intrinsics.checkNotNullParameter(from, "from");
        boolean z2 = false;
        if (!isPersonalOpen()) {
            return false;
        }
        LIZ.getClass();
        if (LIZ().LJIIIIZZ() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z && Intrinsics.areEqual(from, "single_request") && bundle != null) {
            String string = bundle.getString("enter_from_merge", "");
            String string2 = bundle.getString("enter_method", "");
            boolean z3 = bundle.getBoolean("extra_preview_lande_scape_enter", false);
            int i = bundle.getInt("personalized_feed_backend_index", -1);
            boolean z4 = bundle.getBoolean("extra_enter_from_preview_live_mix", false);
            if (i == 0 && isPersonalOpen() && string2 != null && string != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string);
                sb.append('-');
                sb.append(string2);
                String strRelease = StringBuilderCache.release(sb);
                List<String> listLJ = LIZ().LJ();
                if (listLJ != null && (!(listLJ instanceof Collection) || !listLJ.isEmpty())) {
                    Iterator<T> it = listLJ.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (StringsKt__StringsJVMKt.startsWith$default(strRelease, (String) it.next(), false, 2, null)) {
                            if (!z3 && !z4) {
                                z2 = true;
                            }
                        }
                    }
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canRequest:");
            sb2.append(z2);
            sb2.append(", from:");
            sb2.append(from);
            sb2.append(", enterFromMerge:");
            sb2.append(string);
            sb2.append(", enterMethod:");
            sb2.append(string2);
            sb2.append(", personalizedIndex ");
            sb2.append(i);
            sb2.append("，isPreviewLandscapeEnter：");
            sb2.append(z3);
            sb2.append(", isEnterFromPreviewLiveMix:");
            sb2.append(z4);
            logI("PersonalizedFeedUtils", StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("canRequest:");
        sb3.append(z2);
        sb3.append(", from:");
        sb3.append(from);
        logI("PersonalizedFeedUtils", StringBuilderCache.release(sb3));
        return z2;
    }
}
