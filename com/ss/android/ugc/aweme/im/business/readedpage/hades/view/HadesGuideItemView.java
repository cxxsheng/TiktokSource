package com.ss.android.ugc.aweme.im.business.readedpage.hades.view;

import X.C0G8G;
import X.C0XNL;
import X.C1707120uPr;
import X.C1707210uQ0;
import X.C1720340ulB;
import X.C1720520ulT;
import X.C1865690yXc;
import X.InterfaceC1707260uQ5;
import X.InterfaceC1707270uQ6;
import Y.ACListenerS46S0200000_34;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import defpackage.v2;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS127S1000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class HadesGuideItemView extends FrameLayout implements InterfaceC1707270uQ6 {
    public boolean a;
    public InterfaceC1707260uQ5 b;
    public final Lazy c;

    @Override // X.InterfaceC1707270uQ6
    public final View realView() {
        return this;
    }

    @Override // X.InterfaceC1707270uQ6
    public final String type() {
        return "guide";
    }

    @Override // X.InterfaceC1707270uQ6
    public final boolean LIZ() {
        return this.a;
    }

    private final C0G8G getHadesVM() {
        return (C0G8G) this.c.getValue();
    }

    @Override // X.InterfaceC1707270uQ6
    public final void LIZJ() {
        ViewGroup viewGroup;
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
        }
    }

    @Override // X.InterfaceC1707270uQ6
    public final void LIZIZ(boolean z) {
        this.a = z;
    }

    @Override // X.InterfaceC1707270uQ6
    public final void LJ(InterfaceC1707260uQ5 operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        this.b = operator;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.readedpage.had.v.HadesGuideItemView", "com_ss_android_ugc_aweme_im_business_readedpage_hades_view_HadesGuideItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HadesGuideItemView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(context, 710));
        FrameLayout.inflate(context, R.layout.__res_0x7f0d18c0, this);
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060112));
            AhaUtil.Companion.getClass();
            gradientDrawable.setCornerRadius(C1865690yXc.LIZ(8.0f));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGInput));
            gradientDrawable2.setCornerRadius(C1865690yXc.LIZ(8.0f));
            setBackground(new LayerDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2}));
        } else {
            setBackgroundResource(R.drawable.im_hades_name_bg);
            String str = C1720520ulT.LIZ;
            C1720520ulT.LIZLLL(0, this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS46S0200000_34(this, this, 11));
    }

    @Override // X.InterfaceC1707270uQ6
    public final void LIZLLL(String emojiKey, List<C1707120uPr> items, boolean z) {
        C1707210uQ0 c1707210uQ0;
        Intrinsics.checkNotNullParameter(emojiKey, "emojiKey");
        Intrinsics.checkNotNullParameter(items, "items");
        C1707120uPr c1707120uPr = (C1707120uPr) CollectionsKt___CollectionsKt.firstOrNull((List) items);
        if (c1707120uPr == null) {
            return;
        }
        C1720340ulB c1720340ulB = c1707120uPr.LIZJ;
        if ((c1720340ulB instanceof C1707210uQ0) && (c1707210uQ0 = (C1707210uQ0) c1720340ulB) != null) {
            String str = c1707120uPr.LIZLLL;
            C0G8G hadesVM = getHadesVM();
            if (hadesVM != null) {
                String key = c1707210uQ0.LJIIJJI;
                ALambdaS127S1000000_34 aLambdaS127S1000000_34 = new ALambdaS127S1000000_34(str, 1);
                Intrinsics.checkNotNullParameter(key, "key");
                if (!((Set) hadesVM.c.getValue()).contains(key)) {
                    ((Set) hadesVM.c.getValue()).add(key);
                    aLambdaS127S1000000_34.invoke();
                }
            }
        }
    }
}
