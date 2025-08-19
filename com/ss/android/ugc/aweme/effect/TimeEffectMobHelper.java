package com.ss.android.ugc.aweme.effect;

import X.C0S20;
import X.C1ANX;
import X.C741540Sw9;
import X.InterfaceC2182621ANl;
import androidx.activity.result.ActivityResultCaller;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS6S1200100_16;

/* loaded from: classes42.dex */
public final class TimeEffectMobHelper {
    @JvmStatic
    public static final void onEffectDurationAdjustEvent(long j, ViewPager viewPager, C741540Sw9 c741540Sw9, VideoPublishEditModel videoPublishEditModel, EffectPointModel effectPointModel, String str, boolean z) {
        EffectPointModel effectPointModel2;
        if (viewPager == null || c741540Sw9 == null || videoPublishEditModel == null) {
            return;
        }
        if (C1ANX.LIZIZ(viewPager, c741540Sw9, z)) {
            if (effectPointModel == null) {
                return;
            } else {
                CreativeMonitorExperiment.LJII("duration_adjust_complete", new ALambdaS6S1200100_16(videoPublishEditModel, effectPointModel, str, j, 1));
            }
        }
        EffectCategoryResponse effectCategoryResponseLJJ = c741540Sw9.LJJ(viewPager.getCurrentItem());
        if (effectCategoryResponseLJJ != null && C0S20.LIZ(effectCategoryResponseLJJ.getKey())) {
            ActivityResultCaller activityResultCaller = c741540Sw9.c;
            if (!(activityResultCaller instanceof InterfaceC2182621ANl) || (effectPointModel2 = (EffectPointModel) CollectionsKt___CollectionsKt.firstOrNull((List) ((InterfaceC2182621ANl) activityResultCaller).getCurrentEffect())) == null) {
                return;
            }
            CreativeMonitorExperiment.LJII("duration_adjust_complete", new ALambdaS6S1200100_16(videoPublishEditModel, effectPointModel2, str, j, 2));
        }
    }
}
