package com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.view;

import X.C0XNL;
import X.C1373670lk2;
import X.C769470U0g;
import X.C827940WTd;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverElementBean;
import com.ss.android.ugc.aweme.setting.CoverToolsExperienceRecommendOpt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class RecommendCoverContainerView extends LinearLayoutCompat {
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.pic9.v.RecommendCoverContainerView", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_pick_view_RecommendCoverContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecommendCoverContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendCoverContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (CoverToolsExperienceRecommendOpt.INSTANCE.enable()) {
            setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            addView(new C827940WTd(context), new ViewGroup.LayoutParams(-1, (int) (C827940WTd.f + (C827940WTd.g * 2))));
        }
    }

    public final void LIZIZ(List<RecommendCoverElementBean> recommendCovers, Function0<Boolean> needChooseDefaultCover, final Function3<? super RecommendCoverElementBean, ? super Boolean, ? super Integer, Unit> clickCallback) {
        Intrinsics.checkNotNullParameter(recommendCovers, "recommendCovers");
        Intrinsics.checkNotNullParameter(needChooseDefaultCover, "needChooseDefaultCover");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        if (recommendCovers.isEmpty()) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            setVisibility(8);
            return;
        }
        Intrinsics.checkNotNullParameter(this, "<this>");
        setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        final int i = 0;
        for (Object obj : recommendCovers) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final RecommendCoverElementBean recommendCoverElementBean = (RecommendCoverElementBean) obj;
            if (recommendCoverElementBean.getThumbBitmap() != null || StringExtKt.isNotNullOrEmpty(recommendCoverElementBean.getThumbBitmapPath())) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final C769470U0g c769470U0g = new C769470U0g(context);
                if (i == 0 && needChooseDefaultCover.invoke().booleanValue()) {
                    c769470U0g.setMShowStroke(true);
                    clickCallback.invoke(recommendCoverElementBean, Boolean.TRUE, Integer.valueOf(i));
                } else {
                    c769470U0g.setMShowStroke(false);
                }
                if (StringExtKt.isNotNullOrEmpty(recommendCoverElementBean.getThumbBitmapPath())) {
                    c769470U0g.setVideoCoverFrameViewWithPath(recommendCoverElementBean);
                } else {
                    c769470U0g.setVideoCoverFrameView(recommendCoverElementBean.getThumbBitmap());
                }
                C1373670lk2.LJ(c769470U0g, 300, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.view.RecommendCoverContainerView$initData$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        C769470U0g c769470U0g2;
                        clickCallback.invoke(recommendCoverElementBean, Boolean.FALSE, Integer.valueOf(i));
                        int childCount = this.getChildCount();
                        for (int i3 = 0; i3 < childCount; i3++) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C769470U0g) && (c769470U0g2 = (C769470U0g) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                                c769470U0g2.setMShowStroke(false);
                            }
                        }
                        c769470U0g.setMShowStroke(true);
                        return Unit.INSTANCE;
                    }
                });
                float f = C769470U0g.g;
                float f2 = C769470U0g.i * 2;
                addView(c769470U0g, new ViewGroup.LayoutParams((int) (f + f2), (int) (C769470U0g.h + f2)));
            }
            i = i2;
        }
    }
}
