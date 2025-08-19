package com.ss.android.ugc.aweme.dylite_assistant.ability;

import X.C05KN;
import X.C1136690fZo;
import X.C1137050faO;
import X.C1140480ffv;
import X.C1140490ffw;
import X.C1140670fgE;
import X.C1140720fgJ;
import X.C1140730fgK;
import X.C1140760fgN;
import X.C1144030fle;
import X.C405030Fne;
import X.InterfaceC1036180cxh;
import X.InterfaceC1137960fbr;
import X.InterfaceC13423057a;
import X.InterfaceC853660XUb;
import Y.AConsumerS112S0100000_25;
import Y.AUListenerS1S0102001_25;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils;
import com.ss.android.ugc.aweme.dylite_assistant.IDyliteAssistantService;
import com.ss.android.ugc.aweme.dylite_assistant.view.popover.AssistantPopover;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.ITaskPage;
import com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService;
import com.ss.android.ugc.aweme.top.right.ITopRightEntranceService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class DyliteAssistantAbility implements InterfaceC1137960fbr {
    public C1140670fgE LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(203));
    public C1140480ffv LIZJ;
    public C1140490ffw LIZLLL;
    public C1136690fZo LJ;

    @Override // X.InterfaceC1137960fbr
    public final void LIZ() {
        IHomePageDLiteTabService iHomePageDLiteTabService = C1144030fle.LIZ;
        if (iHomePageDLiteTabService.isLuckyBagBottomEntrance()) {
            if (LJ(this.LJ)) {
                C1140480ffv c1140480ffv = this.LIZJ;
                if (c1140480ffv != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1140480ffv);
                    return;
                }
                return;
            }
            AssistantPopover assistantPopover = (AssistantPopover) this.LIZIZ.getValue();
            Function0<Unit> function0 = assistantPopover.LJFF;
            if (function0 != null) {
                function0.invoke();
            }
            assistantPopover.LJFF = null;
            DuxPopover duxPopover = assistantPopover.LIZLLL;
            if (duxPopover != null) {
                duxPopover.LJFF();
            }
            assistantPopover.LIZLLL = null;
            return;
        }
        if (iHomePageDLiteTabService.isLuckyBagRightFirstEntrance()) {
            if (LJ(this.LJ)) {
                C1140490ffw c1140490ffw = this.LIZLLL;
                if (c1140490ffw != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1140490ffw);
                    return;
                }
                return;
            }
            C1140670fgE c1140670fgE = this.LIZ;
            if (c1140670fgE == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1140670fgE);
        }
    }

    @Override // X.InterfaceC1137960fbr
    public final boolean isShowingAssistantTips() {
        C1140490ffw c1140490ffw;
        C1140480ffv c1140480ffv;
        IHomePageDLiteTabService iHomePageDLiteTabService = C1144030fle.LIZ;
        if (iHomePageDLiteTabService.isLuckyBagBottomEntrance()) {
            DuxPopover duxPopover = ((AssistantPopover) this.LIZIZ.getValue()).LIZLLL;
            if ((duxPopover != null && duxPopover.isShowing()) || ((c1140480ffv = this.LIZJ) != null && c1140480ffv.isShowing())) {
                return true;
            }
            return false;
        }
        if (!iHomePageDLiteTabService.isLuckyBagRightFirstEntrance()) {
            return false;
        }
        C1140670fgE c1140670fgE = this.LIZ;
        if ((c1140670fgE != null && c1140670fgE.isShowing()) || ((c1140490ffw = this.LIZLLL) != null && c1140490ffw.isShowing())) {
            return true;
        }
        return false;
    }

    public static boolean LJ(C1136690fZo c1136690fZo) {
        Integer numLIZJ;
        C1137050faO c1137050faOLJ;
        String strLIZ;
        if (c1136690fZo != null) {
            numLIZJ = c1136690fZo.LIZJ();
        } else {
            numLIZJ = null;
        }
        if (numLIZJ == null) {
            return false;
        }
        if ((numLIZJ.intValue() != 1 && numLIZJ.intValue() != 2) || c1136690fZo == null || (c1137050faOLJ = c1136690fZo.LJ()) == null || (strLIZ = c1137050faOLJ.LIZ()) == null || !DefaultPathUtils.INSTANCE.isNotNullOrEmpty(strLIZ)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005b  */
    @Override // X.InterfaceC1137960fbr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(X.C1136690fZo r7) {
        /*
            r6 = this;
            java.lang.String r0 = "assistantModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Boolean r1 = r7.LJIILJJIL()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r5 = 0
            if (r0 != 0) goto L13
            return r5
        L13:
            X.0fbn r1 = r7.LJI()
            com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils r4 = com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils.INSTANCE
            r3 = 0
            if (r1 == 0) goto L5d
            java.lang.String r0 = r1.LIZJ()
        L20:
            boolean r0 = r4.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L5b
            if (r1 == 0) goto L59
            java.lang.String r0 = r1.LIZ()
        L2c:
            boolean r0 = r4.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L5b
            r2 = 1
        L33:
            X.0faO r0 = r7.LJ()
            if (r0 == 0) goto L57
            java.lang.String r0 = r0.LIZ()
        L3d:
            boolean r1 = r4.isNotNullOrEmpty(r0)
            X.0fbp r0 = r7.LJIIIIZZ()
            if (r0 == 0) goto L4b
            java.lang.String r3 = r0.LJFF()
        L4b:
            boolean r0 = r4.isNotNullOrEmpty(r3)
            if (r2 == 0) goto L56
            if (r1 == 0) goto L56
            if (r0 == 0) goto L56
            r5 = 1
        L56:
            return r5
        L57:
            r0 = r3
            goto L3d
        L59:
            r0 = r3
            goto L2c
        L5b:
            r2 = 0
            goto L33
        L5d:
            r0 = r3
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dylite_assistant.ability.DyliteAssistantAbility.LIZJ(X.0fZo):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00ce  */
    @Override // X.InterfaceC1137960fbr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(X.C1136690fZo r11) {
        /*
            r10 = this;
            java.lang.String r0 = "assistantModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.Boolean r1 = r11.LJIILJJIL()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r9 = 0
            if (r0 == 0) goto L13
            return r9
        L13:
            X.0fbn r0 = r11.LJI()
            com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils r6 = com.ss.android.ugc.aweme.bullet.utils.DefaultPathUtils.INSTANCE
            r3 = 0
            if (r0 == 0) goto Ld6
            java.lang.String r0 = r0.LIZJ()
        L20:
            boolean r5 = r6.isNotNullOrEmpty(r0)
            X.0Fne r0 = r11.LJIIL()
            if (r0 == 0) goto Ld3
            java.lang.Long r0 = r0.LIZ()
            if (r0 == 0) goto Ld3
            long r7 = r0.longValue()
            r1 = 0
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 < 0) goto Ld3
            r4 = 1
        L3b:
            X.0fbp r1 = r11.LJIIIIZZ()
            if (r1 == 0) goto Ld0
            java.lang.String r0 = r1.LJFF()
        L45:
            boolean r0 = r6.isNotNullOrEmpty(r0)
            if (r0 == 0) goto Lce
            if (r1 == 0) goto Lcc
            java.lang.String r0 = r1.LIZ()
        L51:
            boolean r0 = r6.isNotNullOrEmpty(r0)
            if (r0 == 0) goto Lce
            if (r1 == 0) goto Lca
            java.lang.String r0 = r1.LIZJ()
        L5d:
            boolean r0 = r6.isNotNullOrEmpty(r0)
            if (r0 == 0) goto Lce
            if (r1 == 0) goto L69
            java.lang.String r3 = r1.LJ()
        L69:
            boolean r0 = r6.isNotNullOrEmpty(r3)
            if (r0 == 0) goto Lce
            r3 = 1
        L70:
            X.0b6J r1 = r11.LJIIJ()
            if (r1 == 0) goto Lc8
            java.lang.Integer r0 = r1.LIZIZ()
            if (r0 == 0) goto Lc8
            int r0 = r0.intValue()
            if (r0 < 0) goto Lc8
            if (r1 == 0) goto Lc8
            java.lang.Integer r0 = r1.LIZ()
            if (r0 == 0) goto Lc8
            int r0 = r0.intValue()
            if (r0 < 0) goto Lc8
            r2 = 1
        L91:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "guideInfoResult = "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", showTimeConfigResult = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", jumpResult = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", luckyBagGuideTimeResult = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "DyliteAssistantAbility"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            if (r5 == 0) goto Lc7
            if (r4 == 0) goto Lc7
            if (r3 == 0) goto Lc7
            if (r2 == 0) goto Lc7
            r9 = 1
        Lc7:
            return r9
        Lc8:
            r2 = 0
            goto L91
        Lca:
            r0 = r3
            goto L5d
        Lcc:
            r0 = r3
            goto L51
        Lce:
            r3 = 0
            goto L70
        Ld0:
            r0 = r3
            goto L45
        Ld3:
            r4 = 0
            goto L3b
        Ld6:
            r0 = r3
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dylite_assistant.ability.DyliteAssistantAbility.LIZLLL(X.0fZo):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0fg6] */
    @Override // X.InterfaceC1137960fbr
    public final void LIZIZ(final FragmentActivity fragmentActivity, final C1136690fZo assistantModel, final Function0 onShow, final Function0 onDismiss, Function1 onFailed) {
        final View viewZ1;
        long jLongValue;
        View c1140730fgK;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        boolean z;
        String strLIZIZ;
        Long lLIZ;
        Intrinsics.checkNotNullParameter(assistantModel, "assistantModel");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        if (fragmentActivity == null) {
            onFailed.invoke("activity is null.");
            return;
        }
        this.LJ = assistantModel;
        IHomePageDLiteTabService iHomePageDLiteTabService = C1144030fle.LIZ;
        String strLIZ = null;
        if (iHomePageDLiteTabService.isLuckyBagBottomEntrance()) {
            View iconFrameView = GoldBoosterDowngradeImpl.LIZ().getIconFrameView();
            if (iconFrameView == null) {
                onFailed.invoke("anchorView is null.");
                return;
            }
            if (LJ(assistantModel)) {
                C1140480ffv c1140480ffv = new C1140480ffv(fragmentActivity, assistantModel);
                this.LIZJ = c1140480ffv;
                c1140480ffv.LIZJ(fragmentActivity, iconFrameView, onShow, onDismiss, onFailed);
                return;
            }
            final AssistantPopover assistantPopover = (AssistantPopover) this.LIZIZ.getValue();
            assistantPopover.getClass();
            assistantPopover.LJ = onShow;
            assistantPopover.LJFF = onDismiss;
            assistantPopover.LJI = onFailed;
            DuxPopover duxPopover = assistantPopover.LIZLLL;
            if (duxPopover != null && duxPopover.isShowing()) {
                onFailed.invoke("duxPopover is showing.");
                return;
            }
            C1137050faO c1137050faOLJ = assistantModel.LJ();
            if (c1137050faOLJ != null) {
                strLIZ = c1137050faOLJ.LIZ();
            }
            boolean zIsNonNullOrEmpty = StringUtilsKt.isNonNullOrEmpty(strLIZ);
            C405030Fne c405030FneLJIIL = assistantModel.LJIIL();
            if (c405030FneLJIIL != null && (lLIZ = c405030FneLJIIL.LIZ()) != null) {
                jLongValue = lLIZ.longValue();
            } else {
                jLongValue = 5;
            }
            ?? r0 = new InterfaceC13423057a() { // from class: X.0fg6
                @Override // X.InterfaceC13423057a
                public final void onCloseClick() {
                    AssistantPopover assistantPopover2 = assistantPopover;
                    Function0<Unit> function0 = assistantPopover2.LJFF;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    assistantPopover2.LJFF = null;
                    DuxPopover duxPopover2 = assistantPopover2.LIZLLL;
                    if (duxPopover2 != null) {
                        duxPopover2.LJFF();
                    }
                    assistantPopover2.LIZLLL = null;
                    C1137850fbg.LIZIZ(assistantModel);
                }
            };
            if (zIsNonNullOrEmpty) {
                c1140730fgK = new C1140720fgJ(fragmentActivity, r0, assistantModel);
            } else {
                c1140730fgK = new C1140730fgK(fragmentActivity, r0, assistantModel);
            }
            try {
                C1140760fgN c1140760fgNLIZLLL = assistantModel.LIZLLL();
                if (c1140760fgNLIZLLL == null || (strLIZIZ = c1140760fgNLIZLLL.LIZIZ()) == null) {
                    strLIZIZ = "#F4FFFC";
                }
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dyl.v.pop.ass35", "showDuxPopover$main_frame_release", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("midColor errorMsg = ");
                sb.append(th.getMessage());
                ALog.e("AssistantPopover", StringBuilderCache.release(sb));
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F4FFFC");
            }
            DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivity);
            builder.setUseDefaultView(false);
            builder.setView(c1140730fgK);
            builder.LJI = false;
            builder.setBgColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            builder.LJFF = true;
            builder.setNeedShadow(false);
            builder.LIZ(48);
            if (ABManager.getInstance().getIntValue(false, "assistant_popover_touchable_experiment", 31744, 0) > 0) {
                z = true;
            } else {
                z = false;
            }
            builder.setOutSideTouchable(z);
            builder.setAutoDismissDelayMillis(1000 * jLongValue);
            builder.setNeedArrow(true);
            builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.0fg3
                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                public final void clickBubble() {
                    String strLJFF;
                    boolean zQueryIsShowingOnClicked;
                    String strLJ;
                    C1137850fbg.LIZ(assistantModel);
                    AssistantPopover assistantPopover2 = assistantPopover;
                    Activity activity = fragmentActivity;
                    C1137940fbp c1137940fbpLJIIIIZZ = assistantModel.LJIIIIZZ();
                    Boolean boolLJIILJJIL = assistantModel.LJIILJJIL();
                    assistantPopover2.getClass();
                    if (c1137940fbpLJIIIIZZ != null) {
                        strLJFF = c1137940fbpLJIIIIZZ.LJFF();
                    } else {
                        strLJFF = null;
                    }
                    if (strLJFF != null && StringsKt__StringsKt.contains((CharSequence) strLJFF, (CharSequence) "feed/money", true)) {
                        zQueryIsShowingOnClicked = ((IDyliteAssistantService) assistantPopover2.LIZ.getValue()).queryIsShowingOnClicked();
                    } else {
                        zQueryIsShowingOnClicked = false;
                    }
                    if (c1137940fbpLJIIIIZZ != null) {
                        strLJ = c1137940fbpLJIIIIZZ.LJ();
                    } else {
                        strLJ = null;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("doOnClickBubble is called, isShowingOnClicked = ");
                    sb2.append(zQueryIsShowingOnClicked);
                    sb2.append(", expandSchema = ");
                    sb2.append(strLJFF);
                    sb2.append(", taskKey = ");
                    sb2.append(strLJ);
                    ALog.i("AssistantPopover", StringBuilderCache.release(sb2));
                    ITaskPage taskPage = ((IGoldBoosterService) assistantPopover2.LIZJ.getValue()).getTaskPage();
                    if (taskPage != null && taskPage.isExistTaskPageInstance() && !Intrinsics.areEqual(boolLJIILJJIL, Boolean.TRUE)) {
                        assistantPopover2.LIZIZ = ((IGoldBoosterService) assistantPopover2.LIZJ.getValue()).luckyCatVisibleChange().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(assistantPopover2, 74), 41));
                    }
                    AdsUriJumperServiceImpl.LIZ().startAdsAppActivity(activity, strLJFF, null);
                }
            });
            builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0fg7
                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                public final void bubbleDismiss() {
                    onDismiss.invoke();
                }
            });
            InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0fg8
                @Override // X.InterfaceC1036180cxh
                public final void bubbleShow() {
                    onShow.invoke();
                }
            };
            builder.getClass();
            builder.LJIJJLI = interfaceC1036180cxh;
            float f = 0;
            builder.setXOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            builder.setArrowOffset(0.0f);
            DuxPopover duxPopoverBuild = builder.build();
            assistantPopover.LIZLLL = duxPopoverBuild;
            if (duxPopoverBuild == null) {
                return;
            }
            duxPopoverBuild.show(iconFrameView, 48, true);
            return;
        }
        if (iHomePageDLiteTabService.isLuckyBagRightFirstEntrance()) {
            InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
            if (topCornerAbility != null && (viewZ1 = topCornerAbility.z1("homepage_lucky_bag")) != null) {
                if (LJ(assistantModel)) {
                    C1140490ffw c1140490ffw = new C1140490ffw(fragmentActivity, assistantModel);
                    this.LIZLLL = c1140490ffw;
                    c1140490ffw.LIZJ(fragmentActivity, viewZ1, onShow, onDismiss, onFailed);
                    return;
                }
                final C1140670fgE c1140670fgE = new C1140670fgE(fragmentActivity, assistantModel);
                this.LIZ = c1140670fgE;
                if (c1140670fgE.isShowing()) {
                    onFailed.invoke("isShowing");
                    return;
                }
                ALog.i("AssistantCaption", "showAssistantCaption is called.");
                c1140670fgE.LJIJJLI = viewZ1;
                c1140670fgE.LJIJ = onShow;
                c1140670fgE.LJIJI = onDismiss;
                c1140670fgE.LJIJJ = onFailed;
                C05KN c05kn = c1140670fgE.LJIILL;
                if (c05kn != null) {
                    c05kn.setVisibility(4);
                }
                final View btnEntranceInTopRight = ((ITopRightEntranceService) c1140670fgE.LJ.getValue()).getBtnEntranceInTopRight();
                if (btnEntranceInTopRight == null) {
                    onFailed.invoke("topRightFirstEntrance is null.");
                    return;
                } else {
                    TimonTransmit.android_view_View_post(btnEntranceInTopRight, new Runnable() { // from class: X.0fgD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FrameLayout.LayoutParams layoutParams;
                            Context context = viewZ1.getContext();
                            int width = viewZ1.getWidth();
                            int height = viewZ1.getHeight();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(btnEntranceInTopRight, new int[2]);
                            int iPx2dip = UIUtils.px2dip(context, r1[0]);
                            View contentView = c1140670fgE.getContentView();
                            ViewGroup.LayoutParams layoutParams2 = null;
                            if (contentView != null) {
                                layoutParams2 = contentView.getLayoutParams();
                            }
                            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                                layoutParams.gravity = 5;
                            }
                            float f2 = width;
                            int iPx2dip2 = UIUtils.px2dip(context, f2);
                            int iPx2dip3 = UIUtils.px2dip(context, height);
                            C1140670fgE c1140670fgE2 = c1140670fgE;
                            int i = iPx2dip + iPx2dip2;
                            c1140670fgE2.LJIILIIL = i;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c1140670fgE2, viewZ1, 48, i, iPx2dip3);
                            final C1140670fgE c1140670fgE3 = c1140670fgE;
                            c1140670fgE3.getClass();
                            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(width, (int) c1140670fgE3.LIZIZ());
                            valueAnimatorOfInt.setDuration(300L);
                            valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
                            valueAnimatorOfInt.addUpdateListener(new AUListenerS1S0102001_25(width, c1140670fgE3, 1 - ((c1140670fgE3.LIZIZ() - f2) / c1140670fgE3.LIZIZ()), height, 0));
                            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0fgF
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    View closeIcon;
                                    View commendText;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    c1140670fgE3.LIZLLL();
                                    if (c1140670fgE3.LIZJ()) {
                                        C05KN c05kn2 = c1140670fgE3.LJIILL;
                                        if (c05kn2 != null && (commendText = c05kn2.getCommendText()) != null) {
                                            commendText.setVisibility(4);
                                        }
                                        C05KN c05kn3 = c1140670fgE3.LJIILL;
                                        if (c05kn3 != null && (closeIcon = c05kn3.getCloseIcon()) != null) {
                                            closeIcon.setVisibility(4);
                                        }
                                    }
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    View goldText;
                                    View goldIcon;
                                    View closeIcon;
                                    String strLIZ2;
                                    View goldText2;
                                    View goldIcon2;
                                    View guideText;
                                    View guideContainer;
                                    View commendText;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    C1140670fgE c1140670fgE4 = c1140670fgE3;
                                    C05KN c05kn2 = c1140670fgE4.LJIILL;
                                    if (c05kn2 != null && (commendText = c05kn2.getCommendText()) != null) {
                                        commendText.setVisibility(0);
                                    }
                                    C05KN c05kn3 = c1140670fgE4.LJIILL;
                                    if (c05kn3 != null && (guideContainer = c05kn3.getGuideContainer()) != null) {
                                        guideContainer.setVisibility(0);
                                    }
                                    C05KN c05kn4 = c1140670fgE4.LJIILL;
                                    if (c05kn4 != null && (guideText = c05kn4.getGuideText()) != null) {
                                        guideText.setVisibility(0);
                                    }
                                    C1137920fbn c1137920fbnLJI = c1140670fgE4.LJII.LJI();
                                    if (c1137920fbnLJI != null && (strLIZ2 = c1137920fbnLJI.LIZ()) != null && strLIZ2.length() != 0) {
                                        C05KN c05kn5 = c1140670fgE4.LJIILL;
                                        if (c05kn5 != null && (goldIcon2 = c05kn5.getGoldIcon()) != null) {
                                            goldIcon2.setVisibility(0);
                                        }
                                        C05KN c05kn6 = c1140670fgE4.LJIILL;
                                        if (c05kn6 != null && (goldText2 = c05kn6.getGoldText()) != null) {
                                            goldText2.setVisibility(0);
                                        }
                                    } else {
                                        C05KN c05kn7 = c1140670fgE4.LJIILL;
                                        if (c05kn7 != null && (goldIcon = c05kn7.getGoldIcon()) != null) {
                                            goldIcon.setVisibility(8);
                                        }
                                        C05KN c05kn8 = c1140670fgE4.LJIILL;
                                        if (c05kn8 != null && (goldText = c05kn8.getGoldText()) != null) {
                                            goldText.setVisibility(8);
                                        }
                                    }
                                    C05KN c05kn9 = c1140670fgE4.LJIILL;
                                    if (c05kn9 != null && (closeIcon = c05kn9.getCloseIcon()) != null) {
                                        closeIcon.setVisibility(0);
                                    }
                                }
                            });
                            Intrinsics.checkNotNull(valueAnimatorOfInt);
                            InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(C1021840caZ.LIZIZ(), "alpha", 1.0f, 0.0f);
                            objectAnimatorOfFloat.setDuration(100L);
                            c1140670fgE.LIZIZ = new AnimatorSet();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(valueAnimatorOfInt);
                            Intrinsics.checkNotNull(objectAnimatorOfFloat);
                            arrayList.add(objectAnimatorOfFloat);
                            AnimatorSet animatorSet = c1140670fgE.LIZIZ;
                            if (animatorSet != null) {
                                animatorSet.playTogether(arrayList);
                            }
                            final C1140670fgE c1140670fgE4 = c1140670fgE;
                            AnimatorSet animatorSet2 = c1140670fgE4.LIZIZ;
                            if (animatorSet2 != null) {
                                final Function0<Unit> function0 = onShow;
                                final Function0<Unit> function02 = onDismiss;
                                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0fg5
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        ALog.i("AssistantCaption", "showAnimSet onAnimationCancel is called.");
                                        function02.invoke();
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        ALog.i("AssistantCaption", "showAnimSet onAnimationStart is called.");
                                        C05KN c05kn2 = c1140670fgE4.LJIILL;
                                        if (c05kn2 != null) {
                                            c05kn2.setVisibility(0);
                                        }
                                        function0.invoke();
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        long jLongValue2;
                                        Long lLIZ2;
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        ALog.i("AssistantCaption", "showAnimSet onAnimationEnd is called.");
                                        C405030Fne c405030FneLJIIL2 = c1140670fgE4.LJII.LJIIL();
                                        if (c405030FneLJIIL2 != null && (lLIZ2 = c405030FneLJIIL2.LIZ()) != null) {
                                            jLongValue2 = lLIZ2.longValue();
                                        } else {
                                            jLongValue2 = 5;
                                        }
                                        View contentView2 = c1140670fgE4.getContentView();
                                        if (contentView2 != null) {
                                            TimonTransmit.android_view_View_postDelayed(contentView2, (Runnable) c1140670fgE4.LJIIZILJ.getValue(), jLongValue2 * 1000);
                                        }
                                    }
                                });
                            }
                            AnimatorSet animatorSet3 = c1140670fgE.LIZIZ;
                            if (animatorSet3 != null) {
                                animatorSet3.start();
                            }
                        }
                    });
                    return;
                }
            }
            onFailed.invoke("anchorView is null.");
            return;
        }
        onFailed.invoke("other case.");
    }
}
