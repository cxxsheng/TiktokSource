package com.ss.android.ugc.aweme.feed.tag.template.element;

import X.C0XNL;
import X.InterfaceC687070QqU;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.ugc.aweme.LabelContainer;
import com.ss.ugc.aweme.StaticLabelInfo;
import com.ss.ugc.aweme.StaticLabelStyle;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public class TemplateTagView extends LinearLayout implements InterfaceC687070QqU {
    public StaticLabelInfo a;
    public String b;

    public final String getDisplayContent() {
        return this.b;
    }

    public final void setDisplayContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    @Override // X.InterfaceC687070QqU
    public final void release(Object obj) {
        ThreadUtilsKt.runOnMainThread(new ALambdaS558S0200000_33(this, obj, 38));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.tag.tem.el.TemplateTagView", "com_ss_android_ugc_aweme_feed_tag_template_element_TemplateTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        int size;
        StaticLabelInfo staticLabelInfo;
        StaticLabelStyle staticLabelStyle;
        List<Integer> list;
        List<LabelContainer> list2;
        super.onViewAdded(view);
        int childCount = getChildCount();
        StaticLabelInfo staticLabelInfo2 = this.a;
        int i = 0;
        if (staticLabelInfo2 != null && (list2 = staticLabelInfo2.containers) != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        if (childCount >= size && (staticLabelInfo = this.a) != null && (staticLabelStyle = staticLabelInfo.style) != null && (list = staticLabelStyle.padding) != null && !list.isEmpty() && list.size() >= 2) {
            setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, list.get(0).floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, list.get(list.size() - 1).floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            if (list.size() != 2) {
                int i2 = childCount - 1;
                while (i < i2) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                    i++;
                    if (i < list.size()) {
                        ViewExtensionFunctionsKt.setMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, -1, -1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, list.get(i).floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -1);
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateTagView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = "";
    }
}
