package com.ss.android.ugc.aweme.homepage.popguide;

import X.C08LI;
import X.C0LNW;
import X.C0XY0;
import X.C0XY5;
import X.C0XY8;
import X.C112J;
import X.C112K;
import X.C1AS3;
import X.C405040Fnf;
import X.C854360XWt;
import X.C854680XXz;
import X.C856600XcF;
import X.InterfaceC1036180cxh;
import Y.ACListenerS42S0100000_4;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.experiment.HomeBottomTabLongPressExp;
import com.ss.android.ugc.aweme.homepage.popguide.TabPopGuideVerifyResult;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class TabPopGuideViewManager implements C0XY8 {
    public final Activity LIZ;
    public final View LIZIZ;
    public final C0XY5 LIZJ;
    public DuxPopover LIZLLL;
    public LinearLayout LJ;
    public C405040Fnf LJFF;
    public List<C0XY0> LJI;
    public String LJII;
    public final ACListenerS42S0100000_4 LJIIIIZZ;

    public final String LIZLLL() {
        if (LJFF()) {
            return this.LJII;
        }
        return "";
    }

    public final boolean LJFF() {
        DuxPopover duxPopover = this.LIZLLL;
        if (duxPopover != null) {
            return duxPopover.isShowing();
        }
        return false;
    }

    public final void LJ() {
        DuxPopover duxPopover = this.LIZLLL;
        if (duxPopover != null && duxPopover.isShowing()) {
            DuxPopover duxPopover2 = this.LIZLLL;
            Intrinsics.checkNotNull(duxPopover2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
        }
    }

    public final void LIZJ() {
        LinearLayout linearLayout;
        boolean z;
        long j;
        if (this.LIZLLL == null) {
            LinearLayout linearLayout2 = new LinearLayout(this.LIZ);
            this.LJ = linearLayout2;
            Intrinsics.checkNotNull(linearLayout2);
            linearLayout2.setOrientation(0);
            List<C0XY0> list = this.LJI;
            if (list == null) {
                linearLayout = this.LJ;
                Intrinsics.checkNotNull(linearLayout);
            } else {
                Intrinsics.checkNotNull(list);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 78, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 79, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    if (i > 0) {
                        layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    C08LI c08li = new C08LI(this.LIZ);
                    List<C0XY0> list2 = this.LJI;
                    Intrinsics.checkNotNull(list2);
                    C0XY0 data = list2.get(i);
                    Intrinsics.checkNotNullParameter(data, "data");
                    c08li.c = data;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08li, this.LJIIIIZZ);
                    LinearLayout linearLayout3 = this.LJ;
                    Intrinsics.checkNotNull(linearLayout3);
                    linearLayout3.addView(c08li, layoutParams);
                }
                linearLayout = this.LJ;
                Intrinsics.checkNotNull(linearLayout);
            }
            DuxPopover.Builder builder = new DuxPopover.Builder(this.LIZ);
            builder.setOutSideTouchable(true);
            builder.setUseDefaultView(false);
            C405040Fnf c405040Fnf = this.LJFF;
            if (c405040Fnf != null) {
                z = c405040Fnf.LIZIZ;
            } else {
                z = false;
            }
            builder.LIZIZ = z;
            builder.setNeedArrow(false);
            builder.LJJIIJZLJL = true;
            builder.LIZLLL(0.0f, 4.0f);
            builder.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14000000");
            builder.setView(linearLayout);
            builder.LJJIJ = true;
            builder.LJJIJLIJ = true;
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            int i2 = DuxPopoverLayout.C;
            builder.setXOffset(iRoundToInt - i2);
            builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + i2);
            C405040Fnf c405040Fnf2 = this.LJFF;
            if (c405040Fnf2 != null) {
                j = c405040Fnf2.LIZ;
            } else {
                j = 0;
            }
            builder.setAutoDismissDelayMillis(j);
            builder.LJIJJLI = new InterfaceC1036180cxh() { // from class: X.0XY2
                @Override // X.InterfaceC1036180cxh
                public final void bubbleShow() {
                    this.LIZ.LIZJ.LIZIZ(TabPopGuideVerifyResult.SUCCESS);
                }
            };
            builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0XY3
                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                public final void bubbleDismiss() {
                    this.LIZ.LIZJ.onHide();
                }
            });
            DuxPopover duxPopover = new DuxPopover(builder);
            ArrayList arrayList = new ArrayList();
            arrayList.add(LIZIZ(duxPopover.LJIIJJI(), "scaleX", 0.0f, 1.0f));
            arrayList.add(LIZIZ(duxPopover.LJIIJJI(), "scaleY", 0.0f, 1.0f));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(LIZIZ(duxPopover.LJIIJJI(), "scaleX", 1.0f, 0.0f));
            arrayList2.add(LIZIZ(duxPopover.LJIIJJI(), "scaleY", 1.0f, 0.0f));
            duxPopover.LJJJIL = arrayList;
            duxPopover.LJJJJ = arrayList2;
            this.LIZLLL = duxPopover;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        List<C0XY0> list = this.LJI;
        if (list != null && !list.isEmpty()) {
            this.LJII = enterMethod;
            LIZJ();
            C1AS3.LIZIZ.LIZLLL("TabPopGuideViewManager", "start request popview.");
            ComponentCallbacks2 componentCallbacks2 = this.LIZ;
            Intrinsics.checkNotNull(componentCallbacks2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            TabPopGuideTrigger tabPopGuideTrigger = TabPopGuideTrigger.LIZ;
            tabPopGuideTrigger.getClass();
            PopViewManager.LJIIIIZZ((LifecycleOwner) componentCallbacks2, new String[]{C0LNW.LIZ(tabPopGuideTrigger)}, new ALambdaS851S0100000_20(this, 448));
            C112K c112k = C112J.LIZJ;
            Activity activity = this.LIZ;
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            PopViewManager.LJIIJJI(C112K.LIZ(c112k, activity, (LifecycleOwner) activity), tabPopGuideTrigger);
            return;
        }
        this.LIZJ.LIZIZ(TabPopGuideVerifyResult.DATA_EMPTY);
    }

    @Override // X.C0XY8
    public final void LIZ(final C856600XcF wrapper) {
        boolean zJg0;
        int i;
        int i2;
        String str;
        int i3;
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        if (DialogShowingManager.Companion.getInstance(this.LIZ).isAnyDialogShowing(false)) {
            this.LIZJ.LIZIZ(TabPopGuideVerifyResult.OTHER_DIALOG_SHOWING);
            return;
        }
        LIZJ();
        if (this.LJ != null) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                zJg0 = bottomTabAbility.jg0();
            } else {
                zJg0 = true;
            }
            LinearLayout linearLayout = this.LJ;
            Intrinsics.checkNotNull(linearLayout);
            int childCount = linearLayout.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                LinearLayout linearLayout2 = this.LJ;
                Intrinsics.checkNotNull(linearLayout2);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout2, i4);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C08LI) {
                    C08LI c08li = (C08LI) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    if (c08li.c != null) {
                        if (zJg0) {
                            i = R.drawable.__res_0x7f0824d2;
                        } else {
                            i = R.drawable.__res_0x7f0824d3;
                        }
                        c08li.setBackgroundResource(i);
                        TextView textView = c08li.a;
                        C0XY0 c0xy0 = c08li.c;
                        Intrinsics.checkNotNull(c0xy0);
                        textView.setText(c0xy0.LIZIZ);
                        if (zJg0) {
                            i2 = R.color.__res_0x7f060096;
                        } else {
                            i2 = R.color.TextPrimary;
                        }
                        c08li.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c08li.getContext().getResources(), i2));
                        C0XY0 c0xy02 = c08li.c;
                        Intrinsics.checkNotNull(c0xy02);
                        if (zJg0) {
                            str = c0xy02.LIZJ;
                            C0XY0 c0xy03 = c08li.c;
                            Intrinsics.checkNotNull(c0xy03);
                            i3 = c0xy03.LJ;
                        } else {
                            str = c0xy02.LIZLLL;
                            C0XY0 c0xy04 = c08li.c;
                            Intrinsics.checkNotNull(c0xy04);
                            i3 = c0xy04.LJFF;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str);
                        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                        lightenImageRequestBuilderLoad.into(c08li.b);
                        lightenImageRequestBuilderLoad.placeholder(i3);
                        lightenImageRequestBuilderLoad.display();
                    }
                }
            }
        }
        DuxPopover duxPopover = this.LIZLLL;
        Intrinsics.checkNotNull(duxPopover);
        duxPopover.show(this.LIZIZ, 48, false);
        TimonTransmit.android_view_View_post(this.LIZIZ, new Runnable() { // from class: X.0XY1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuxPopover duxPopover2 = this.a.LIZLLL;
                if (duxPopover2 != null && duxPopover2.isShowing()) {
                    return;
                }
                C1AS3.LIZIZ.LIZ("TabPopGuideViewManager", "showDirectly popup window unshow, call wrapper dismiss.");
                wrapper.LIZIZ();
            }
        });
    }

    public final void LJI(C405040Fnf guideConfig, List<C0XY0> list) {
        Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
        this.LJFF = guideConfig;
        this.LJI = list;
    }

    public TabPopGuideViewManager(FragmentActivity activity, View anchorView, C854680XXz callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = activity;
        this.LIZIZ = anchorView;
        this.LIZJ = callback;
        this.LJII = "";
        this.LJIIIIZZ = new ACListenerS42S0100000_4(this, 303);
    }

    public static ObjectAnimator LIZIZ(DuxPopoverLayout duxPopoverLayout, String str, float f, float f2) {
        long j;
        if (((C854360XWt) HomeBottomTabLongPressExp.LIZIZ.getValue()).LIZ() == 160) {
            j = 160;
        } else {
            j = 200;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxPopoverLayout, str, f, f2);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        return objectAnimatorOfFloat;
    }
}
