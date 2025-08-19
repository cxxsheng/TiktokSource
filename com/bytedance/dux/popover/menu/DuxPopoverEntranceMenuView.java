package com.bytedance.dux.popover.menu;

import X.C0XNL;
import X.C1111104Gc;
import X.C1366350lYE;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.menu.PopoverMenuLinearLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class DuxPopoverEntranceMenuView extends DuxPopoverMenuView {
    public Function1<? super View, Unit> j;
    public ArrayList<C1366350lYE> k;

    public static final class Builder {
        public final Context LIZ;
        public Function1<? super View, Unit> LIZIZ;
        public final ArrayList<C1366350lYE> LIZJ;
        public boolean LIZLLL;
        public Boolean LJ;
        public final int LJFF;
        public boolean LJI;
        public boolean LJII;

        public final DuxPopoverEntranceMenuView LIZJ() throws Throwable {
            DuxPopoverEntranceMenuView duxPopoverEntranceMenuView = new DuxPopoverEntranceMenuView(this.LIZ);
            duxPopoverEntranceMenuView.k = this.LIZJ;
            duxPopoverEntranceMenuView.setPressedWithArrow(this.LIZLLL);
            duxPopoverEntranceMenuView.setForceDark(this.LJI);
            duxPopoverEntranceMenuView.setForceLight(this.LJII);
            duxPopoverEntranceMenuView.j = this.LIZIZ;
            duxPopoverEntranceMenuView.setMinWidth(this.LJFF);
            duxPopoverEntranceMenuView.setAdaptLargeFont(this.LJ);
            duxPopoverEntranceMenuView.setLimitLargeFontScale(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(duxPopoverEntranceMenuView.getContext()), R.layout.__res_0x7f0d0c36, duxPopoverEntranceMenuView, true);
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxPopoverEntranceMenuView, R.id.ubo);
            if (duxPopoverEntranceMenuView.getMinWidth() > 0) {
                viewGroup.setMinimumWidth(duxPopoverEntranceMenuView.getMinWidth());
            }
            Iterator<C1366350lYE> it = duxPopoverEntranceMenuView.k.iterator();
            int i = 0;
            while (it.hasNext()) {
                C1366350lYE next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1366350lYE c1366350lYE = next;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(duxPopoverEntranceMenuView.getContext()), R.layout.__res_0x7f0d0c0d, viewGroup, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.dux.popover.menu.PopoverMenuLinearLayout");
                PopoverMenuLinearLayout popoverMenuLinearLayout = (PopoverMenuLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(popoverMenuLinearLayout, new ACListenerS40S0100000_2(c1366350lYE, 1050));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.jqf);
                AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.nc5);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id._2y8_res_0x7f0abc03);
                if (i == 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.vag).setVisibility(4);
                }
                if (duxPopoverEntranceMenuView.k.size() == 1) {
                    popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.ONLY_ONE);
                } else if (i == 0) {
                    popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.FIRST);
                } else if (i == duxPopoverEntranceMenuView.k.size() - 1) {
                    popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.LAST);
                }
                duxPopoverEntranceMenuView.LIZJ(popoverMenuLinearLayout);
                if (c1366350lYE.LIZ != 0) {
                    appCompatImageView.setVisibility(0);
                    appCompatImageView.setImageResource(c1366350lYE.LIZ);
                } else {
                    appCompatImageView.setVisibility(8);
                }
                CharSequence charSequence = c1366350lYE.LIZIZ;
                if (charSequence != null) {
                    textView.setText(charSequence);
                }
                if (duxPopoverEntranceMenuView.getForceDark()) {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxPopoverEntranceMenuView.getContext(), R.color.__res_0x7f060095);
                    textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    appCompatImageView.setImageTintList(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
                    popoverMenuLinearLayout.setForceDark(true);
                } else if (duxPopoverEntranceMenuView.getForceLight()) {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxPopoverEntranceMenuView.getContext(), R.color.TextReverse);
                    textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                    appCompatImageView.setImageTintList(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22));
                    popoverMenuLinearLayout.setForceLight(true);
                }
                if (c1366350lYE.LIZJ) {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxPopoverEntranceMenuView.getContext(), R.color.__res_0x7f0601e7);
                    textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23);
                    appCompatImageView.setImageTintList(ColorStateList.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23));
                }
                duxPopoverEntranceMenuView.j.invoke(popoverMenuLinearLayout);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                Intrinsics.checkNotNull(appCompatImageView);
                if (duxPopoverEntranceMenuView.getAdaptLargeFont()) {
                    ViewGroup.LayoutParams layoutParams = popoverMenuLinearLayout.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = -2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(popoverMenuLinearLayout, layoutParams);
                        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                        if (layoutParams2 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                            float f = 14;
                            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
                            ViewGroup.LayoutParams layoutParams3 = appCompatImageView.getLayoutParams();
                            if (layoutParams3 != null) {
                                float f2 = 24;
                                layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, layoutParams3);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                if (duxPopoverEntranceMenuView.getLimitLargeFontScale()) {
                    C1111104Gc.LIZ(24, 24, appCompatImageView);
                    Intrinsics.checkNotNull(textView);
                    C1111104Gc.LIZJ(textView, 15.0f);
                }
                viewGroup.addView(popoverMenuLinearLayout);
                i = i2;
            }
            return duxPopoverEntranceMenuView;
        }

        public Builder(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.LIZ = context;
            this.LIZIZ = AFLambdaS387S0000000_29.get$arr$(14);
            this.LIZJ = new ArrayList<>();
            this.LJFF = -1;
        }

        public final void LIZ(CharSequence charSequence, Integer num, Function1 function1) {
            int iIntValue;
            ArrayList<C1366350lYE> arrayList = this.LIZJ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            arrayList.add(new C1366350lYE(iIntValue, charSequence, true, function1));
        }

        public final void LIZIZ(CharSequence charSequence, Integer num, Function1 function1) {
            int iIntValue;
            ArrayList<C1366350lYE> arrayList = this.LIZJ;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            arrayList.add(new C1366350lYE(iIntValue, charSequence, false, function1));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxPopoverEntranceMenuView(Context context) {
        super(context, null, 0, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = AFLambdaS387S0000000_29.get$arr$(15);
        this.k = new ArrayList<>();
    }

    @Override // com.bytedance.dux.popover.menu.DuxPopoverMenuView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.pop.men.DuxPopoverEntranceMenuView", "com_bytedance_dux_popover_menu_DuxPopoverEntranceMenuView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
