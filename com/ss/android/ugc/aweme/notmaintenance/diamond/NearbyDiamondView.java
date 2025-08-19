package com.ss.android.ugc.aweme.notmaintenance.diamond;

import X.C0XNL;
import X.C1002310c54;
import X.C1012580cLd;
import X.C1012590cLe;
import X.C20741315zE;
import X.C989900bl3;
import X.C993850brQ;
import X.InterfaceC1012660cLl;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyDiamondView extends LinearLayout {
    public LinearLayout a;
    public final int b;
    public final int c;
    public final ArrayList<C1012580cLd> d;
    public final ArrayList<NearbyDiamondCell> e;
    public InterfaceC1012660cLl f;
    public boolean g;
    public boolean h;

    public final void setRecycleView(boolean z) {
    }

    public final void setTwoLineMode(boolean z) {
    }

    public final LinearLayout getContain() {
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contain");
        return null;
    }

    public final void LIZJ() {
        this.g = false;
        Iterator<C1012580cLd> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().D1();
        }
    }

    public final void LIZIZ() {
        Iterator<NearbyDiamondCell> it = this.e.iterator();
        while (it.hasNext()) {
            NearbyDiamondCell next = it.next();
            HashMap map = new HashMap();
            String str = next.eventName;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            map.put("show_name", str);
            String str3 = next.desc;
            if (str3 == null) {
                str3 = "";
            }
            map.put("text", str3);
            map.put("enter_from", "homepage_fresh");
            Iterator it2 = C989900bl3.LIZIZ(NearbyPageType.TAB_NEARBY).iterator();
            while (it2.hasNext()) {
                C993850brQ c993850brQ = (C993850brQ) it2.next();
                String str4 = c993850brQ.LIZ;
                String str5 = c993850brQ.LIZIZ;
                if (str5 == null) {
                    str5 = "";
                }
                map.put(str4, str5);
            }
            C1002310c54.LIZJ("fresh_transformer_show", map);
            if (next.type == 3 && !TextUtils.isEmpty(next.schema)) {
                String str6 = next.schema;
                if (str6 != null) {
                    str2 = str6;
                }
                C20741315zE.LIZJ(str2);
            }
        }
    }

    public final void setFullScreenSkyLight(boolean z) {
        this.h = z;
    }

    public final void setINearbyClickable(InterfaceC1012660cLl interfaceC1012660cLl) {
        this.f = interfaceC1012660cLl;
    }

    public final void setThumbState(boolean z) {
        this.g = z;
    }

    public final void setContain(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.a = linearLayout;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.dia.NearbyDiamondView", "com_ss_android_ugc_aweme_notmaintenance_diamond_NearbyDiamondView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0G80] */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            X.0cLl r2 = r6.f
            if (r2 == 0) goto L42
            X.0cTy r2 = (X.AbstractC1017750cTy) r2
            android.app.Activity r0 = r2.getActivity()
            r1 = 1
            if (r0 == 0) goto L37
            android.app.Activity r0 = r2.getActivity()
            boolean r0 = r0.isDestroyed()
            if (r0 != 0) goto L37
            android.app.Activity r0 = r2.getActivity()
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L37
            X.0c89 r0 = r2.r
            if (r0 == 0) goto L37
            X.0G80 r0 = r0.getModel()
            if (r0 == 0) goto L37
            X.0c89 r0 = r2.r
            X.0G80 r0 = r0.getModel()
            boolean r0 = r0.isLoading()
            if (r0 == 0) goto L42
        L37:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto L66
            boolean r5 = r0.booleanValue()
            goto L47
        L42:
            boolean r1 = super.onInterceptTouchEvent(r7)
            goto L37
        L47:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L59
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L59
            if (r0 == 0) goto L65
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L59
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L59
            if (r0 == 0) goto L65
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L59
            return r5
        L59:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.not1.dia.NearbyDiamondView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_notmaintenance_diamond_NearbyDiamondView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L65:
            return r5
        L66:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.notmaintenance.diamond.NearbyDiamondView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setData(List<? extends NearbyDiamondCell> diamondList) {
        Intrinsics.checkNotNullParameter(diamondList, "diamondList");
        this.e.clear();
        if (diamondList.isEmpty()) {
            setVisibility(4);
            return;
        }
        this.g = false;
        setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getContain());
        Iterator<C1012580cLd> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        if (diamondList.size() <= 2) {
            this.d.clear();
            for (NearbyDiamondCell nearbyDiamondCell : diamondList) {
                if (diamondList.size() == 1) {
                    LIZ(nearbyDiamondCell, true);
                } else {
                    LIZ(nearbyDiamondCell, false);
                }
            }
            ViewGroup.LayoutParams layoutParams = getContain().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i = this.c;
            marginLayoutParams.setMargins(i, 0, i, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getContain(), marginLayoutParams);
        } else {
            this.d.clear();
            for (NearbyDiamondCell nearbyDiamondCell2 : diamondList) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1012590cLe c1012590cLe = new C1012590cLe(context);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(getContext(), 56.0f), 1.0f);
                int i2 = this.b;
                layoutParams2.setMargins(i2, 0, i2, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1012590cLe, layoutParams2);
                c1012590cLe.setMode(2);
                c1012590cLe.I1(nearbyDiamondCell2);
                if (c1012590cLe.getMode() == 3) {
                    ViewGroup.LayoutParams layoutParams3 = c1012590cLe.getContain().getLayoutParams();
                    layoutParams3.height = (int) UIUtils.dip2Px(c1012590cLe.getContext(), 56.0f);
                    layoutParams3.width = (int) UIUtils.dip2Px(c1012590cLe.getContext(), 114.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1012590cLe.getContain(), layoutParams3);
                } else {
                    ViewGroup.LayoutParams layoutParams4 = c1012590cLe.getContain().getLayoutParams();
                    layoutParams4.height = (int) UIUtils.dip2Px(c1012590cLe.getContext(), 56.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1012590cLe.getContain(), layoutParams4);
                }
                ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams((int) UIUtils.dip2Px(c1012590cLe.getContext(), 24.0f), (int) UIUtils.dip2Px(c1012590cLe.getContext(), 24.0f));
                layoutParams5.topToTop = 0;
                layoutParams5.startToStart = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams5).topMargin = (int) UIUtils.dip2Px(c1012590cLe.getContext(), 11.0f);
                ((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin = (int) UIUtils.dip2Px(c1012590cLe.getContext(), 8.0f);
                ConstraintLayout.LayoutParams layoutParams6 = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams6.topToTop = 0;
                layoutParams6.startToStart = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams6).leftMargin = (int) UIUtils.dip2Px(c1012590cLe.getContext(), 38.0f);
                ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin = (int) UIUtils.dip2Px(c1012590cLe.getContext(), 12.0f);
                ConstraintLayout.LayoutParams layoutParams7 = new ConstraintLayout.LayoutParams(-2, -2);
                layoutParams7.topToBottom = R.id.f5a;
                layoutParams7.startToStart = R.id.f5a;
                ((ViewGroup.MarginLayoutParams) layoutParams7).topMargin = (int) UIUtils.dip2Px(c1012590cLe.getContext(), 2.0f);
                DmtTextView dmtTextView = c1012590cLe.f;
                DmtTextView dmtTextView2 = null;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleTv");
                    dmtTextView = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams6);
                DmtTextView dmtTextView3 = c1012590cLe.i;
                if (dmtTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("descTv");
                    dmtTextView3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView3, layoutParams7);
                AnimationImageView animationImageView = c1012590cLe.j;
                if (animationImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cardIv");
                    animationImageView = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(animationImageView, layoutParams5);
                DmtTextView dmtTextView4 = c1012590cLe.i;
                if (dmtTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("descTv");
                } else {
                    dmtTextView2 = dmtTextView4;
                }
                dmtTextView2.setMaxWidth(c1012590cLe.y);
                c1012590cLe.H1(false);
                getContain().addView(c1012590cLe);
                this.d.add(c1012590cLe);
            }
            ViewGroup.LayoutParams layoutParams8 = getContain().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams8, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams8;
            int i3 = this.c;
            marginLayoutParams2.setMargins(i3, 0, i3, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getContain(), marginLayoutParams2);
        }
        this.e.addAll(diamondList);
        if (!this.h) {
            LIZIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyDiamondView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        UIUtils.dip2Px(context, 109.0f);
        this.b = (int) UIUtils.dip2Px(context, 3.0f);
        this.c = (int) UIUtils.dip2Px(context, 7.0f);
        context.getResources().getDisplayMetrics();
        UIUtils.dip2Px(context, 14.0f);
        new WrapLinearLayoutManager(context, 0);
        this.d = new ArrayList<>();
        this.e = new ArrayList<>();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d26c9, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f5c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setContain((LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    public final void LIZ(NearbyDiamondCell nearbyDiamondCell, boolean z) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1012590cLe c1012590cLe = new C1012590cLe(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(getContext(), 40.0f), 1.0f);
        int i = this.b;
        layoutParams.setMargins(i, 0, i, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1012590cLe, layoutParams);
        c1012590cLe.setMode(1);
        c1012590cLe.setOnlyOneDiamond(z);
        c1012590cLe.I1(nearbyDiamondCell);
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams((int) UIUtils.dip2Px(c1012590cLe.getContext(), 24.0f), (int) UIUtils.dip2Px(c1012590cLe.getContext(), 24.0f));
        layoutParams2.startToStart = 0;
        layoutParams2.topToTop = 0;
        layoutParams2.bottomToBottom = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = (int) UIUtils.dip2Px(c1012590cLe.getContext(), 8.0f);
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams3.topToTop = 0;
        layoutParams3.bottomToBottom = 0;
        layoutParams3.startToEnd = R.id.f4__res_0x7f0a2b9d;
        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = (int) UIUtils.dip2Px(c1012590cLe.getContext(), 1.0f);
        ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = (int) UIUtils.dip2Px(c1012590cLe.getContext(), 6.0f);
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams4.topToTop = 0;
        layoutParams4.bottomToBottom = 0;
        layoutParams4.startToEnd = R.id.f5a;
        ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = (int) UIUtils.dip2Px(c1012590cLe.getContext(), 3.0f);
        AnimationImageView animationImageView = c1012590cLe.j;
        DmtTextView dmtTextView = null;
        if (animationImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardIv");
            animationImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(animationImageView, layoutParams2);
        DmtTextView dmtTextView2 = c1012590cLe.f;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            dmtTextView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, layoutParams3);
        DmtTextView dmtTextView3 = c1012590cLe.i;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("descTv");
            dmtTextView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView3, layoutParams4);
        if (c1012590cLe.d) {
            DmtTextView dmtTextView4 = c1012590cLe.i;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descTv");
            } else {
                dmtTextView = dmtTextView4;
            }
            dmtTextView.setMaxWidth(c1012590cLe.z);
        } else if (c1012590cLe.getMode() == 1) {
            DmtTextView dmtTextView5 = c1012590cLe.i;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descTv");
            } else {
                dmtTextView = dmtTextView5;
            }
            dmtTextView.setMaxWidth(c1012590cLe.x);
        }
        c1012590cLe.H1(false);
        getContain().addView(c1012590cLe);
        this.d.add(c1012590cLe);
    }
}
