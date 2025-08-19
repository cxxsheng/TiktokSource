package com.ss.android.ugc.aweme.comment.keyboard.ref;

import X.AbstractC1038750d1q;
import X.C1036370cy0;
import X.C1036380cy1;
import X.C1044620dBJ;
import X.C1048980dIL;
import X.C1048990dIM;
import X.C1049530dJE;
import X.C1049760dJb;
import X.C1051050dLg;
import X.C1052230dNa;
import X.C1052580dO9;
import X.C1053000dOp;
import X.C1055690dTA;
import X.C1058550dXm;
import X.C840740Wrl;
import X.C840780Wrp;
import X.C846410X2e;
import X.InterfaceC1036390cy2;
import X.InterfaceC1049000dIN;
import X.InterfaceC1049520dJD;
import X.InterfaceC1049540dJF;
import X.InterfaceC1049550dJG;
import X.InterfaceC1053190dP8;
import X.InterfaceC1058160dX9;
import X.InterfaceC1058400dXX;
import X.InterfaceC1058690dY0;
import X.InterfaceC374110Ees;
import Y.ACListenerS61S0100000_24;
import android.animation.Animator;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.ref.PortraitCommentKeyboardFragmentPanel;
import com.ss.android.ugc.aweme.comment.lottery.LotteryEventType;
import com.ss.android.ugc.aweme.comment.lottery.LotteryManager;
import com.ss.android.ugc.aweme.comment.model.CameraCommentInputStruct;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.util.CommentKeyboardUtils;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragment;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class PortraitCommentKeyboardFragmentPanel extends CommentKeyboardFragmentPanel {
    public CommentColorMode colorMode;
    public Animator mOperationAnim;
    public ViewGroup mOperationLayout;
    public View mOutView;
    public Observer<BreakPointUpdate> mWindowConfigObserver;
    public boolean miniPanelShowed;
    public ViewGroup panelHolder;

    @Override // com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel, X.InterfaceC1052210dNY
    public void bindContext(FragmentActivity fragmentActivity) {
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel, X.InterfaceC1052210dNY
    @Deprecated(message = "已废弃，新框架无需调用此方法；重构期间保留空实现，后续会下线")
    public void resetParam() {
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel, X.InterfaceC1049550dJG
    public View getOperationLayout() {
        return this.mOperationLayout;
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel, X.InterfaceC1049550dJG
    public View getPanelHolderView() {
        return this.panelHolder;
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel, X.InterfaceC1052210dNY
    public CommentColorMode getColorMode() {
        CommentColorMode commentColorMode;
        C1055690dTA inputContext = getInputContext();
        if (inputContext == null || (commentColorMode = inputContext.g) == null) {
            return CommentColorMode.MODE_LIGHT;
        }
        return commentColorMode;
    }

    private final boolean isFloatingWindow() {
        DuxWindowAdaptManager.INSTANCE.getClass();
        if (DuxWindowAdaptManager.LJIILL() && !DuxWindowAdaptManager.LJIILJJIL() && !DuxWindowAdaptManager.LJIIZILJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onDestroy() {
        super.onDestroy();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.mWindowConfigObserver;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        this.mWindowConfigObserver = null;
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel, X.InterfaceC1052210dNY
    public void updateViewWhenPreload() {
        if (getView() != null) {
            getUpdateViewAbility().LIZ(Boolean.TRUE);
            AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> inputRootComponentGroup2 = getInputRootComponentGroup2();
            if (inputRootComponentGroup2 != null) {
                inputRootComponentGroup2.LJFF(C1049760dJb.LIZ);
            }
        }
    }

    private final boolean canSearchUserOnKeyboardVisible() {
        C1055690dTA inputContext;
        Fragment fragment;
        InterfaceC1053190dP8 interfaceC1053190dP8;
        C1055690dTA inputContext2 = getInputContext();
        if (inputContext2 == null || !inputContext2.LJIIIZ()) {
            return true;
        }
        C1055690dTA inputContext3 = getInputContext();
        if ((inputContext3 == null || (fragment = inputContext3.e) == null || (interfaceC1053190dP8 = (InterfaceC1053190dP8) C840780Wrp.LIZ(InterfaceC1053190dP8.class, fragment)) == null || !interfaceC1053190dP8.Y90()) && ((inputContext = getInputContext()) == null || !inputContext.n)) {
            return true;
        }
        return false;
    }

    private final void initViewColor() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CommentColorMode commentColorMode;
        CommentColorMode commentColorMode2;
        ViewGroup viewGroup = this.panelHolder;
        if (viewGroup != null) {
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1055690dTA inputContext = getInputContext();
            if (inputContext == null || (commentColorMode2 = inputContext.g) == null) {
                commentColorMode2 = CommentColorMode.MODE_LIGHT;
            }
            viewGroup.setBackgroundColor(CommentColorUtil.LIZ(context, R.color.__res_0x7f060004, commentColorMode2));
        }
        MeasureLinearLayout mOutWrapper = getMOutWrapper();
        if (mOutWrapper != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mOutWrapper, R.id.hfk)) != null) {
            Context context2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C1055690dTA inputContext2 = getInputContext();
            if (inputContext2 == null || (commentColorMode = inputContext2.g) == null) {
                commentColorMode = CommentColorMode.MODE_LIGHT;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(CommentColorUtil.LIZ(context2, R.color.__res_0x7f060004, commentColorMode));
        }
    }

    private final void updatePanelHolderHeight() {
        boolean z;
        C1055690dTA inputContext = getInputContext();
        if (inputContext != null && inputContext.h) {
            z = true;
        } else {
            z = false;
        }
        int iLIZLLL = CommentKeyboardUtils.LIZLLL(false, z);
        if (C1044620dBJ.LJIILL(this.panelHolder) != iLIZLLL) {
            C1044620dBJ.LJJJLL(this.panelHolder, iLIZLLL);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload = ");
        sb.append(getKeyboardConfig().LJI);
        sb.append(" panelHeight = ");
        sb.append(iLIZLLL);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel, X.InterfaceC1052210dNY
    public void hide(CommentMobParameters commentMobParameters) {
        InterfaceC1049520dJD interfaceC1049520dJD;
        super.hide(commentMobParameters);
        this.miniPanelShowed = false;
        C1055690dTA inputContext = getInputContext();
        if (inputContext != null && (interfaceC1049520dJD = inputContext.B) != null && interfaceC1049520dJD.sd()) {
            C1052230dNa.LIZJ("send LOTTERY_CLOSE event");
            EventBusWrapper.post(new C1051050dLg(LotteryEventType.LOTTERY_CLOSE, null, 30));
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onCreate(Bundle bundle) {
        int iLIZ;
        CommentColorMode commentColorMode;
        Bundle arguments;
        super.onCreate(bundle);
        KeyboardFragment fragment = getFragment();
        if (fragment != null && (arguments = fragment.getArguments()) != null) {
            iLIZ = arguments.getInt("colorMode");
        } else {
            iLIZ = C846410X2e.LIZ(CommentColorMode.MODE_LIGHT);
        }
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                commentColorMode = CommentColorMode.MODE_LIGHT;
            } else {
                commentColorMode = CommentColorMode.MODE_LIGHT_OR_DARK;
            }
        } else {
            commentColorMode = CommentColorMode.MODE_DARK;
        }
        this.colorMode = commentColorMode;
        C1055690dTA inputContext = getInputContext();
        if (inputContext != null) {
            CommentColorMode colorMode = this.colorMode;
            Intrinsics.checkNotNullParameter(colorMode, "colorMode");
            inputContext.g = colorMode;
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel, X.InterfaceC1052210dNY
    public void updatePreviewImage(CameraCommentInputStruct cameraCommentInputStruct) {
        InputContent inputContentLJI;
        if (cameraCommentInputStruct == null) {
            return;
        }
        C1055690dTA inputContext = getInputContext();
        if (inputContext != null && (inputContentLJI = inputContext.LJI()) != null) {
            InputContent.LJI(inputContentLJI, null, null, null, null, cameraCommentInputStruct, null, 111);
        }
        C1048980dIL c1048980dIL = InterfaceC1049000dIN.LLZZLLIL;
        C1055690dTA inputContext2 = getInputContext();
        c1048980dIL.getClass();
        InterfaceC1049000dIN interfaceC1049000dINLIZ = C1048980dIL.LIZ(inputContext2);
        if (interfaceC1049000dINLIZ != null) {
            interfaceC1049000dINLIZ.Sx0();
        }
        C840740Wrl c840740Wrl = InterfaceC1058160dX9.LLZLLLL;
        C1055690dTA inputContext3 = getInputContext();
        c840740Wrl.getClass();
        InterfaceC1058160dX9 interfaceC1058160dX9LIZ = C840740Wrl.LIZ(inputContext3);
        if (interfaceC1058160dX9LIZ != null) {
            interfaceC1058160dX9LIZ.iz(cameraCommentInputStruct);
        }
        C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
        C1055690dTA inputContext4 = getInputContext();
        c1036380cy1.getClass();
        InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(inputContext4);
        if (interfaceC1036390cy2LIZ != null) {
            interfaceC1036390cy2LIZ.Ru0(true);
        }
        C1036370cy0 c1036370cy0 = InterfaceC1049550dJG.LLZLLIL;
        C1055690dTA inputContext5 = getInputContext();
        c1036370cy0.getClass();
        InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(inputContext5);
        if (interfaceC1049550dJGLIZ != null) {
            interfaceC1049550dJGLIZ.openKeyboard(true, 0L, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateOperationLayoutVisibility(boolean r7) {
        /*
            r6 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateOperationLayoutVisibility: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1052230dNa.LIZJ(r0)
            X.0dIO r1 = X.InterfaceC1058560dXn.q0
            X.0dTA r0 = r6.getInputContext()
            r1.getClass()
            X.0dXn r4 = X.C1049010dIO.LIZ(r0)
            r2 = 8
            r3 = 1
            r5 = 0
            if (r7 == 0) goto L36
            X.0dTA r0 = r6.getInputContext()
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig r0 = r0.A
            if (r0 == 0) goto L45
            boolean r0 = r0.isEmojiDisabled()
            if (r0 != r3) goto L45
        L36:
            if (r4 == 0) goto L3b
        L38:
            r4.c7()
        L3b:
            if (r7 != 0) goto L6e
            android.view.ViewGroup r0 = r6.mOperationLayout
            if (r0 == 0) goto L44
            r0.setVisibility(r2)
        L44:
            return
        L45:
            if (r4 == 0) goto L6e
            boolean r0 = r4.dt0()
            if (r0 != r3) goto L38
            X.0dTA r0 = r6.getInputContext()
            if (r0 == 0) goto Ld4
            com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig r0 = r0.A
            if (r0 == 0) goto Ld4
            java.lang.Boolean r1 = r0.getFastEmojiX3Style()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Ld4
            android.view.ViewGroup r0 = r6.mOperationLayout
            if (r0 == 0) goto L6a
            r0.setVisibility(r5)
        L6a:
            r4.c7()
            return
        L6e:
            android.view.ViewGroup r0 = r6.mOperationLayout
            if (r0 == 0) goto L75
            r0.setVisibility(r5)
        L75:
            X.0dHJ r0 = X.C1041290d5w.LIZ()
            if (r0 == 0) goto L7d
            r0.e = r3
        L7d:
            boolean r0 = r6.miniPanelShowed
            if (r0 != 0) goto L95
            r6.miniPanelShowed = r3
            X.0Wrl r1 = X.InterfaceC1058160dX9.LLZLLLL
            X.0dTA r0 = r6.getInputContext()
            r1.getClass()
            X.0dX9 r0 = X.C840740Wrl.LIZ(r0)
            if (r0 == 0) goto L95
            r0.LM0()
        L95:
            android.view.ViewGroup r0 = r6.mOperationLayout
            if (r0 == 0) goto L44
            int r0 = r0.getVisibility()
            if (r0 != r2) goto L44
            android.animation.Animator r0 = r6.mOperationAnim
            if (r0 == 0) goto Lb0
            boolean r0 = r0.isRunning()
            if (r0 != r3) goto Lb0
            android.animation.Animator r0 = r6.mOperationAnim
            if (r0 == 0) goto Lb0
            r0.cancel()
        Lb0:
            android.view.ViewGroup r1 = r6.mOperationLayout
            if (r1 == 0) goto Lb8
            r0 = 0
            r1.setAlpha(r0)
        Lb8:
            android.view.ViewGroup r2 = r6.mOperationLayout
            android.util.Property r1 = android.view.View.ALPHA
            r0 = 2
            float[] r0 = new float[r0]
            r0 = {x00f4: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r2, r1, r0)
            r0 = 100
            android.animation.ObjectAnimator r0 = r2.setDuration(r0)
            r6.mOperationAnim = r0
            if (r0 == 0) goto L44
            r0.start()
            return
        Ld4:
            android.view.ViewGroup r0 = r6.mOperationLayout
            if (r0 == 0) goto Ldb
            r0.setVisibility(r2)
        Ldb:
            X.0dTA r0 = r6.getInputContext()
            if (r0 == 0) goto Lf1
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r0 = r0.d
        Le3:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1052020dNF.LIZIZ(r0)
            r4.YF(r0)
            r4.Nr(r7)
            r4.oy()
            return
        Lf1:
            r0 = 0
            goto Le3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.ref.PortraitCommentKeyboardFragmentPanel.updateOperationLayoutVisibility(boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortraitCommentKeyboardFragmentPanel(KeyboardFragment fragment, FragmentActivity fragmentActivity) {
        super(fragment, fragmentActivity);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.colorMode = CommentColorMode.MODE_LIGHT;
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0dXR
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    if (viewTreeObserver.isAlive()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                    }
                    if (!this.getKeyboardConfig().LJI) {
                        C1055040dS7.LIZ(true, 0, Long.valueOf(System.currentTimeMillis()));
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) getFragment());
        breakPointConfig.setOrientation(2);
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0dxZ
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                BreakPointClass horizontalBreakPoint = windowSizeWithPageSize.getHorizontalBreakPoint();
                BreakPointClass breakPointClass = BreakPointClass.LIZJ;
                if (Intrinsics.areEqual(horizontalBreakPoint, BreakPointClass.LIZJ)) {
                    Handler handlerLIZIZ = GlobalHandler.LIZIZ();
                    final PortraitCommentKeyboardFragmentPanel portraitCommentKeyboardFragmentPanel = this.a;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0dXU
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InputFunctionConfig inputFunctionConfig;
                            C1055690dTA inputContext = portraitCommentKeyboardFragmentPanel.getInputContext();
                            if (inputContext != null && (inputFunctionConfig = inputContext.A) != null && inputFunctionConfig.isEmojiDisabled()) {
                                C1044620dBJ.LJJJLL(portraitCommentKeyboardFragmentPanel.panelHolder, 0);
                                return;
                            }
                            ViewGroup viewGroup = portraitCommentKeyboardFragmentPanel.panelHolder;
                            int i = Constants.LIZ;
                            C1044620dBJ.LJJJLL(viewGroup, Constants.LJIILLIIL);
                        }
                    });
                }
            }
        };
        duxWindowAdaptManager.getClass();
        this.mWindowConfigObserver = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ssm);
        this.mOutView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS61S0100000_24(this, 49));
        }
        this.mOperationLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sl9);
        this.panelHolder = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s2n);
        if (getKeyboardConfig().LJI) {
            updatePanelHolderHeight();
        }
        initViewColor();
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel, X.InterfaceC1049550dJG
    public void onKeyboardVisibleStateChanged(boolean z, boolean z2) {
        InputFunctionConfig inputFunctionConfig;
        boolean z3;
        C1055690dTA inputContext;
        boolean z4;
        InputFunctionConfig inputFunctionConfig2;
        InputFunctionConfig inputFunctionConfig3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        C1052580dO9 c1052580dO9 = new C1052580dO9("Portrait#onKeyboardVisibleStateChanged", null);
        c1052580dO9.LIZLLL(Boolean.valueOf(z), "visible");
        c1052580dO9.LIZLLL(Boolean.valueOf(z2), "isFloating");
        C1052230dNa.LIZIZ(c1052580dO9);
        if (LotteryManager.LIZLLL) {
            C1052230dNa.LIZJ("return, showLotteryPanel=true");
            return;
        }
        C1048980dIL c1048980dIL = InterfaceC1049000dIN.LLZZLLIL;
        C1055690dTA inputContext2 = getInputContext();
        c1048980dIL.getClass();
        InterfaceC1049000dIN interfaceC1049000dINLIZ = C1048980dIL.LIZ(inputContext2);
        if (interfaceC1049000dINLIZ != null && interfaceC1049000dINLIZ.LI0()) {
            C1052230dNa.LIZJ("isShareGroupDialogShowing=true");
            return;
        }
        if (z2 || isFloatingWindow()) {
            View view = getView();
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s2n);
            }
            if (z) {
                C1055690dTA inputContext3 = getInputContext();
                if (inputContext3 != null && (inputFunctionConfig = inputContext3.A) != null && inputFunctionConfig.isEmojiDisabled()) {
                    C1044620dBJ.LJJJLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
                } else {
                    C1044620dBJ.LJJJLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Constants.LJIILLIIL);
                }
            } else {
                C1044620dBJ.LJJJLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, CommentKeyboardUtils.LIZLLL(false, false));
            }
        }
        C1058550dXm c1058550dXm = InterfaceC1058690dY0.o0;
        C1055690dTA inputContext4 = getInputContext();
        c1058550dXm.getClass();
        InterfaceC1058690dY0 interfaceC1058690dY0LIZ = C1058550dXm.LIZ(inputContext4);
        C840740Wrl c840740Wrl = InterfaceC1058160dX9.LLZLLLL;
        C1055690dTA inputContext5 = getInputContext();
        c840740Wrl.getClass();
        InterfaceC1058160dX9 interfaceC1058160dX9LIZ = C840740Wrl.LIZ(inputContext5);
        C1048990dIM c1048990dIM = InterfaceC1058400dXX.D1;
        C1055690dTA inputContext6 = getInputContext();
        c1048990dIM.getClass();
        InterfaceC1058400dXX interfaceC1058400dXXLIZ = C1048990dIM.LIZ(inputContext6);
        C1055690dTA inputContext7 = getInputContext();
        if (inputContext7 != null) {
            inputContext7.h = z;
        }
        if (z) {
            C1055690dTA inputContext8 = getInputContext();
            if (inputContext8 != null) {
                inputContext8.i = false;
            }
            C1055690dTA inputContext9 = getInputContext();
            if (inputContext9 != null) {
                inputContext9.k = false;
            }
            if (interfaceC1058400dXXLIZ != null) {
                interfaceC1058400dXXLIZ.A91(KeyboardUtils.getKeyBoardHeightInPx());
            }
            if (canSearchUserOnKeyboardVisible() && interfaceC1058400dXXLIZ != null) {
                interfaceC1058400dXXLIZ.tv();
            }
            if (interfaceC1058160dX9LIZ != null) {
                interfaceC1058160dX9LIZ.Bj();
                interfaceC1058160dX9LIZ.aH0(false);
                C1055690dTA inputContext10 = getInputContext();
                if ((inputContext10 != null && (inputFunctionConfig3 = inputContext10.A) != null && inputFunctionConfig3.isEmojiDisabled()) || ((inputContext = getInputContext()) != null && (inputFunctionConfig2 = inputContext.A) != null && inputFunctionConfig2.isMiniEmojiPanelDisabled())) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                interfaceC1058160dX9LIZ.VM0(z4);
            }
            updateOperationLayoutVisibility(true);
            if (interfaceC1058690dY0LIZ != null) {
                interfaceC1058690dY0LIZ.updateVisibility(false);
            }
        } else {
            if (interfaceC1058400dXXLIZ != null) {
                interfaceC1058400dXXLIZ.ue0();
            }
            if (interfaceC1058690dY0LIZ != null) {
                C1055690dTA inputContext11 = getInputContext();
                if (inputContext11 != null && inputContext11.k) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                interfaceC1058690dY0LIZ.updateVisibility(z3);
            }
            if (interfaceC1058160dX9LIZ != null) {
                interfaceC1058160dX9LIZ.Bv();
            }
            C1055690dTA inputContext12 = getInputContext();
            if (inputContext12 != null && inputContext12.i) {
                if (interfaceC1058160dX9LIZ != null) {
                    interfaceC1058160dX9LIZ.aH0(true);
                }
                updateOperationLayoutVisibility(false);
            } else {
                C1055690dTA inputContext13 = getInputContext();
                if (inputContext13 != null && inputContext13.k) {
                    if (interfaceC1058160dX9LIZ != null) {
                        interfaceC1058160dX9LIZ.aH0(false);
                    }
                    updateOperationLayoutVisibility(false);
                }
            }
        }
        C1049530dJE c1049530dJE = InterfaceC1049540dJF.Y1;
        C1055690dTA inputContext14 = getInputContext();
        c1049530dJE.getClass();
        InterfaceC1049540dJF interfaceC1049540dJFLIZ = C1049530dJE.LIZ(inputContext14);
        if (interfaceC1049540dJFLIZ != null) {
            interfaceC1049540dJFLIZ.EX(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel, com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel
    public void onKeyboardState(boolean z, int i, boolean z2) {
        super.onKeyboardState(z, i, z2);
        if (z) {
            updatePanelHolderHeight();
        }
    }
}
