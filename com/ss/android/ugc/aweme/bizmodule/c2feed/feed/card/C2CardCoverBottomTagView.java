package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.card;

import X.C0XNL;
import X.C1009520cGh;
import X.C1111104Gc;
import X.C835530WjM;
import X.C972830bJW;
import X.C985040bdD;
import X.C997880bxv;
import X.InterfaceC997790bxm;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLargeFontModeCompat;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.ugc.aweme.NearbyFeedDualAnchorInfoStruct;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes17.dex */
public final class C2CardCoverBottomTagView extends LinearLayout implements InterfaceC997790bxm {
    public List<? extends NearbyVideoAttribute.GrouponBottomTag> a;
    public NearbyPageType b;
    public Aweme c;
    public C835530WjM d;
    public TextView e;

    @Override // X.InterfaceC997790bxm
    public View getView() {
        return this;
    }

    public final TextView getAdTagView() {
        return this.e;
    }

    public final Aweme getAweme() {
        return this.c;
    }

    public final NearbyPageType getPageType() {
        return this.b;
    }

    public final List<NearbyVideoAttribute.GrouponBottomTag> getTags() {
        return this.a;
    }

    public final C835530WjM getTagsView() {
        return this.d;
    }

    @Override // X.InterfaceC997790bxm
    public final void LIZ() {
        Aweme aweme = this.c;
        if (aweme != null) {
            C972830bJW<NearbyC2AnchorMob> c972830bJW = NearbyC2AnchorMob.LIZJ;
            NearbyC2AnchorMob nearbyC2AnchorMobLIZ = C985040bdD.LIZ(this.b);
            if (nearbyC2AnchorMobLIZ != null) {
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                nearbyC2AnchorMobLIZ.LIZ(aid, aweme.nearbyFeedDualAnchorInfo);
            }
        }
    }

    public final void LIZLLL() {
        int childCount;
        TextView textView;
        C835530WjM c835530WjM = this.d;
        if (c835530WjM != null) {
            childCount = c835530WjM.getChildCount();
        } else {
            childCount = 0;
        }
        if (childCount > 0 || ((textView = this.e) != null && ViewExtensionsKt.isVisibile(textView))) {
            int iLIZ = C997880bxv.LIZ(0.1f);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
            gradientDrawable.setColors(new int[]{0, iLIZ});
            setBackground(gradientDrawable);
            return;
        }
        setBackground(null);
    }

    public final DuxTextView LIZJ() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
        if (NearbyLargeFontModeCompat.LIZ()) {
            C1111104Gc.LIZJ(duxTextView, 8.0f);
        } else {
            duxTextView.setTextSize(1, 8.0f);
        }
        duxTextView.setTextColor(Color.argb(217, 255, 255, 255));
        float f = 2;
        float f2 = (float) 1.5d;
        duxTextView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        gradientDrawable.setColor(Color.argb(20, 22, 24, 35));
        duxTextView.setBackground(gradientDrawable);
        return duxTextView;
    }

    public final void setAdTagView(TextView textView) {
        this.e = textView;
    }

    public final void setAweme(Aweme aweme) {
        this.c = aweme;
    }

    public final void setTags(List<? extends NearbyVideoAttribute.GrouponBottomTag> list) {
        this.a = list;
    }

    public final void setTagsView(C835530WjM c835530WjM) {
        this.d = c835530WjM;
    }

    public final void setPageType(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<set-?>");
        this.b = nearbyPageType;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.car.C2CardCoverBottomTagView", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_card_C2CardCoverBottomTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2CardCoverBottomTagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = NearbyPageType.PAGE_GROUP_BUY;
        float f = 8;
        setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        setGravity(80);
        setOrientation(0);
    }

    @Override // X.InterfaceC997790bxm
    public final void LIZIZ(Aweme aweme, NearbyPageType pageType) {
        List<NearbyVideoAttribute.GrouponBottomTag> list;
        String aid;
        NearbyVideoAttribute nearbyVideoAttribute;
        String str;
        NearbyVideoAttribute nearbyVideoAttribute2;
        NearbyVideoAttribute.NearbyTags nearbyTags;
        NearbyVideoAttribute.GrouponTagStruct grouponTagStruct;
        NearbyVideoAttribute.GrouponTextStruct grouponTextStruct;
        NearbyVideoAttribute nearbyVideoAttribute3;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.c = aweme;
        this.b = pageType;
        NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStruct = null;
        if (aweme != null && (nearbyVideoAttribute3 = aweme.nearbyVideoAttribute) != null) {
            list = nearbyVideoAttribute3.grouponBottomTagList;
        } else {
            list = null;
        }
        this.a = list;
        if (this.d == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C835530WjM c835530WjM = new C835530WjM(context);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
            layoutParams.weight = 1.0f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c835530WjM, layoutParams);
            this.d = c835530WjM;
            addView(c835530WjM);
        }
        C835530WjM c835530WjM2 = this.d;
        if (c835530WjM2 != null) {
            c835530WjM2.LIZ(this.a);
        }
        Aweme aweme2 = this.c;
        if (aweme2 != null && (nearbyVideoAttribute = aweme2.nearbyVideoAttribute) != null && nearbyVideoAttribute.hasAdTag) {
            if (this.e == null) {
                DuxTextView duxTextViewLIZJ = LIZJ();
                this.e = duxTextViewLIZJ;
                addView(duxTextViewLIZJ);
            }
            TextView textView = this.e;
            if (textView != null) {
                if (aweme != null && (nearbyVideoAttribute2 = aweme.nearbyVideoAttribute) != null && (nearbyTags = nearbyVideoAttribute2.grouponBottomRightTag) != null && (grouponTagStruct = nearbyTags.e) != null && (grouponTextStruct = grouponTagStruct.b) != null) {
                    str = grouponTextStruct.a;
                } else {
                    str = null;
                }
                if (!C1009520cGh.LIZ(str)) {
                    str = "广告";
                }
                textView.setText(str);
            }
        } else {
            TextView textView2 = this.e;
            if (textView2 != null) {
                ViewExtensionsKt.makeGone(textView2);
            }
        }
        LIZLLL();
        C972830bJW<NearbyC2AnchorMob> c972830bJW = NearbyC2AnchorMob.LIZJ;
        NearbyC2AnchorMob nearbyC2AnchorMobLIZ = C985040bdD.LIZ(this.b);
        if (nearbyC2AnchorMobLIZ != null) {
            Aweme aweme3 = this.c;
            if (aweme3 == null || (aid = aweme3.getAid()) == null) {
                aid = "";
            }
            Aweme aweme4 = this.c;
            if (aweme4 != null) {
                nearbyFeedDualAnchorInfoStruct = aweme4.nearbyFeedDualAnchorInfo;
            }
            nearbyC2AnchorMobLIZ.LIZIZ(aid, nearbyFeedDualAnchorInfoStruct);
        }
    }
}
