package com.ss.android.ugc.aweme.follow.view;

import X.C0XNL;
import X.C2242161CiZ;
import X.C2242171Cia;
import X.C2242181Cib;
import X.C2242191Cic;
import X.C2242201Cid;
import X.C2242221Cif;
import X.C960950b0M;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MultiLabelView extends LinearLayout {
    public final Map<String, View> a;

    public final View LIZJ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (this.a.containsKey(tag)) {
            return (View) ((LinkedHashMap) this.a).get(tag);
        }
        return null;
    }

    public final void setAllIconVisibility(int i) {
        Iterator it = ((LinkedHashMap) this.a).values().iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.v.MultiLabelView", "com_ss_android_ugc_aweme_follow_view_MultiLabelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(List<? extends C2242201Cid> labels) {
        Intrinsics.checkNotNullParameter(labels, "labels");
        for (C2242201Cid c2242201Cid : labels) {
            int i = c2242201Cid.LIZIZ;
            if (i != 0) {
                if (i == 1) {
                    Intrinsics.checkNotNull(c2242201Cid, "null cannot be cast to non-null type com.ss.android.ugc.aweme.follow.view.ImageIconLabel");
                    C2242221Cif c2242221Cif = (C2242221Cif) c2242201Cid;
                    SmartImageView smartImageView = new SmartImageView(getContext());
                    LIZ(smartImageView, c2242221Cif, true);
                    this.a.put(c2242221Cif.LIZ, smartImageView);
                    addView(smartImageView);
                    smartImageView.setVisibility(8);
                }
            } else {
                Intrinsics.checkNotNull(c2242201Cid, "null cannot be cast to non-null type com.ss.android.ugc.aweme.follow.view.TextLabel");
                C2242191Cic c2242191Cic = (C2242191Cic) c2242201Cid;
                DmtTextView dmtTextView = new DmtTextView(getContext());
                LIZIZ(dmtTextView, c2242191Cic, true);
                this.a.put(c2242191Cic.LIZ, dmtTextView);
                addView(dmtTextView);
                dmtTextView.setVisibility(8);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLabelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
    }

    public final void LJFF(String tag, Function1<? super C2242221Cif, Unit> config) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(config, "config");
        View view = (View) ((LinkedHashMap) this.a).get(tag);
        if (view != null) {
            C2242221Cif c2242221Cif = new C2242221Cif(tag);
            config.invoke(c2242221Cif);
            SmartImageView smartImageView = (SmartImageView) view;
            LIZ(smartImageView, c2242221Cif, false);
            smartImageView.setVisibility(0);
        }
    }

    public final void LJI(String tag, Function1<? super C2242191Cic, Unit> config) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(config, "config");
        View view = (View) ((LinkedHashMap) this.a).get(tag);
        if (view != null) {
            C2242191Cic c2242191Cic = new C2242191Cic(tag);
            config.invoke(c2242191Cic);
            DmtTextView dmtTextView = (DmtTextView) view;
            LIZIZ(dmtTextView, c2242191Cic, false);
            dmtTextView.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.lighten.loader.SmartImageView r6, X.C2242221Cif r7, boolean r8) {
        /*
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r7.LJII
            if (r0 == 0) goto L56
            X.08hE r0 = X.C2227308hI.LIZ(r0)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
        Lc:
            if (r1 == 0) goto L1f
            java.lang.Integer r0 = r7.LJIIIZ
            if (r0 == 0) goto L19
            int r0 = r0.intValue()
            r1.placeholder(r0)
        L19:
            r1.into(r6)
            r1.display()
        L1f:
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r7.LJI
            if (r2 == 0) goto L2d
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 2206(0x89e, float:3.091E-42)
            r1.<init>(r2, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r6, r1)
        L2d:
            X.1Cia r5 = r7.LJFF
            if (r5 == 0) goto L4c
            double r0 = r5.LIZ
            int r4 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            double r0 = r5.LIZIZ
            int r3 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            double r0 = r5.LIZJ
            int r2 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            double r0 = r5.LIZLLL
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            r6.setPadding(r4, r3, r2, r0)
        L4c:
            int r2 = r7.LIZJ
            int r1 = r7.LIZLLL
            X.1Cib r0 = r7.LJ
            LJ(r6, r2, r1, r0, r8)
            return
        L56:
            java.lang.Integer r0 = r7.LJIIIIZZ
            if (r0 == 0) goto L1f
            int r0 = r0.intValue()
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r0)
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.follow.view.MultiLabelView.LIZ(com.bytedance.lighten.loader.SmartImageView, X.1Cif, boolean):void");
    }

    public static void LIZIZ(DmtTextView dmtTextView, C2242191Cic c2242191Cic, boolean z) {
        CharSequence charSequence = c2242191Cic.LJII;
        if (charSequence != null) {
            dmtTextView.setText(charSequence);
        }
        Float f = c2242191Cic.LJIIIIZZ;
        if (f != null) {
            dmtTextView.setTextSize(c2242191Cic.LJIIIZ, f.floatValue());
        }
        dmtTextView.setGravity(c2242191Cic.LJIIJJI);
        Integer num = c2242191Cic.LJIIJ;
        if (num != null) {
            dmtTextView.setTextColor(num.intValue());
        }
        C2242161CiZ c2242161CiZ = c2242191Cic.LJIIL;
        if (c2242161CiZ != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            if (c2242161CiZ.LIZIZ != null) {
                gradientDrawable.setCornerRadius(UnitUtils.dp2px(r0.doubleValue()));
            }
            Integer num2 = c2242161CiZ.LIZ;
            if (num2 != null) {
                gradientDrawable.setColor(num2.intValue());
            }
            C960950b0M c960950b0M = c2242161CiZ.LIZJ;
            if (c960950b0M != null) {
                gradientDrawable.setStroke(UnitUtils.dp2px(c960950b0M.LIZ), c960950b0M.LIZIZ);
            }
            dmtTextView.setBackground(gradientDrawable);
        }
        Function0<Unit> function0 = c2242191Cic.LJI;
        if (function0 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(function0, 2207));
        }
        C2242171Cia c2242171Cia = c2242191Cic.LJFF;
        if (c2242171Cia != null) {
            dmtTextView.setPadding(UnitUtils.dp2px(c2242171Cia.LIZ), UnitUtils.dp2px(c2242171Cia.LIZIZ), UnitUtils.dp2px(c2242171Cia.LIZJ), UnitUtils.dp2px(c2242171Cia.LIZLLL));
        }
        LJ(dmtTextView, c2242191Cic.LIZJ, c2242191Cic.LIZLLL, c2242191Cic.LJ, z);
    }

    public static void LJ(View view, int i, int i2, C2242181Cib c2242181Cib, boolean z) {
        if (z) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i2);
            if (c2242181Cib != null) {
                layoutParams.setMargins(UnitUtils.dp2px(c2242181Cib.LIZ), UnitUtils.dp2px(c2242181Cib.LIZIZ), UnitUtils.dp2px(c2242181Cib.LIZJ), UnitUtils.dp2px(c2242181Cib.LIZLLL));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        if (i != 0 && i2 != 0) {
            marginLayoutParams.width = i;
            marginLayoutParams.height = i2;
        }
        if (c2242181Cib != null) {
            marginLayoutParams.setMargins(UnitUtils.dp2px(c2242181Cib.LIZ), UnitUtils.dp2px(c2242181Cib.LIZIZ), UnitUtils.dp2px(c2242181Cib.LIZJ), UnitUtils.dp2px(c2242181Cib.LIZLLL));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
    }
}
