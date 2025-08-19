package com.ss.android.ugc.aweme.topic.ui;

import X.C0XNL;
import X.C1220130hkO;
import X.C1323980kRt;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.scrollablelayout.ScrollableLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TopicDetailScrollableLayout extends ScrollableLayout {
    @Override // com.ss.android.ugc.aweme.common.widget.scrollablelayout.ScrollableLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.ui.TopicDetailScrollableLayout", "com_ss_android_ugc_aweme_topic_ui_TopicDetailScrollableLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopicDetailScrollableLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        float dimension;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        if (resources != null) {
            dimension = resources.getDimension(R.dimen.__res_0x7f070a18);
        } else {
            dimension = 0.0f;
        }
        setTabsMarginTop((int) (dimension + C1220130hkO.LIZIZ(context)));
        this.I = new C1323980kRt() { // from class: X.0kRx
            @Override // X.C1323980kRt
            public final boolean LIZIZ() {
                int childCount;
                View viewLIZ = LIZ();
                if (viewLIZ == null) {
                    return false;
                }
                if (viewLIZ instanceof RecyclerView) {
                    ViewGroup viewGroup = (ViewGroup) viewLIZ;
                    if (viewGroup.getChildCount() == 0 || (childCount = viewGroup.getChildCount()) < 0) {
                        return false;
                    }
                    int i = 0;
                    while (true) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() != 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() != 0) {
                            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() < ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) {
                                return false;
                            }
                            return true;
                        }
                        if (i == childCount) {
                            return false;
                        }
                        i++;
                    }
                } else {
                    return super.LIZIZ();
                }
            }
        };
    }
}
