package com.ss.android.ugc.aweme.playlet.guide_dialog;

import X.C1BTA;
import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PlayletTabRevisitGuideStrategy {
    public static final PlayletTabRevisitGuideStrategy INSTANCE = new PlayletTabRevisitGuideStrategy();
    public static final Lazy keva$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(487));

    public final void clearLocalRecord() {
        getKeva().clear();
    }

    private final Keva getKeva() {
        return (Keva) keva$delegate.getValue();
    }

    private final boolean isInPlayletTabOrPlayletCenterScene() {
        String str;
        PlayletCenterSourceHolder.INSTANCE.getClass();
        HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
        if (mapLIZIZ != null) {
            str = (String) mapLIZIZ.get("first_page");
        } else {
            str = null;
        }
        if (!TextUtils.equals(str, "homepage_playlet_stream") && !TextUtils.equals(str, "playlet_center_page_stream")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    private final boolean isMeetAppCondition() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    private final boolean isDialogNotShown(RevisitGuideDialogType revisitGuideDialogType) {
        Keva keva = getKeva();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("guide_dialog_show_count_");
        sb.append(revisitGuideDialogType.getValue());
        if (keva.getInt(StringBuilderCache.release(sb), 0) > 0) {
            return false;
        }
        return true;
    }

    public final boolean canShowPlayletTabGuideDialog(RevisitGuideDialogType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (isMeetAppCondition() && C1BTA.LIZIZ.LJIJJ("homepage_playlet_stream") && !isInPlayletTabOrPlayletCenterScene() && isDialogNotShown(type) && !isOtherDialogShownWithin24Hours(type)) {
            return true;
        }
        return false;
    }

    private final boolean isOtherDialogShownWithin24Hours(RevisitGuideDialogType revisitGuideDialogType) {
        for (RevisitGuideDialogType revisitGuideDialogType2 : RevisitGuideDialogType.values()) {
            if (revisitGuideDialogType2 != revisitGuideDialogType) {
                Keva keva = INSTANCE.getKeva();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("guide_dialog_show_time_");
                sb.append(revisitGuideDialogType2.getValue());
                long j = keva.getLong(StringBuilderCache.release(sb), 0L);
                if (j > 0 && System.currentTimeMillis() - j < 86400000) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void recordPlayletTabGuideDialogShown(RevisitGuideDialogType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Keva keva = getKeva();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("guide_dialog_show_count_");
        sb.append(type.getValue());
        keva.storeInt(StringBuilderCache.release(sb), 1);
        Keva keva2 = getKeva();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("guide_dialog_show_time_");
        sb2.append(type.getValue());
        keva2.storeLong(StringBuilderCache.release(sb2), System.currentTimeMillis());
    }
}
