package com.ss.android.ugc.aweme.comment.keyboard.ref;

import X.AbstractC1038750d1q;
import X.C081600Cd;
import X.C1036380cy1;
import X.C1044620dBJ;
import X.C1048990dIM;
import X.C1049750dJa;
import X.C1050390dKc;
import X.C1052020dNF;
import X.C1052230dNa;
import X.C1052580dO9;
import X.C1053000dOp;
import X.C1053500dPd;
import X.C1055040dS7;
import X.C1055690dTA;
import X.C1056040dTj;
import X.C1056400dUJ;
import X.C1058650dXw;
import X.C1058670dXy;
import X.C1058720dY3;
import X.C1058730dY4;
import X.C1058740dY5;
import X.C1058750dY6;
import X.C1059240dYt;
import X.C1063240dfL;
import X.C1064160dgp;
import X.C2046807tH;
import X.C2304211F1c;
import X.C543301xM;
import X.C564380Ly5;
import X.C840730Wrk;
import X.C840740Wrl;
import X.HandlerC1058330dXQ;
import X.InterfaceC1036390cy2;
import X.InterfaceC1048240dH9;
import X.InterfaceC1049520dJD;
import X.InterfaceC1049550dJG;
import X.InterfaceC1052210dNY;
import X.InterfaceC1052840dOZ;
import X.InterfaceC1055700dTB;
import X.InterfaceC1055730dTE;
import X.InterfaceC1055780dTJ;
import X.InterfaceC1058160dX9;
import X.InterfaceC1058400dXX;
import X.InterfaceC1058700dY1;
import X.InterfaceC1061150dby;
import X.InterfaceC374110Ees;
import X.InterfaceC840750Wrm;
import Y.ACListenerS61S0100000_24;
import Y.AUListenerS209S0100000_24;
import android.R;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentInputSendFixSettings;
import com.ss.android.ugc.aweme.comment.experiment.CommentNeedKeepKeyboardWhenShowing;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.CameraCommentInputStruct;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.util.CommentKeyboardUtils;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.experiment.CommentFixKeyboardLeakMemorySettings;
import com.ss.android.ugc.aweme.experiment.CommentKeyboardFragmentPanelLeakSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragment;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public abstract class CommentKeyboardFragmentPanel extends KeyboardFragmentPanel implements InterfaceC1052210dNY, InterfaceC1049550dJG, InterfaceC1055730dTE {
    public C1050390dKc actionVM;
    public ValueAnimator bgSDAnim;
    public View containerView;
    public final C1058650dXw contentChangeListener;
    public Runnable editTextRunnable;
    public final C1058720dY3 inputChangeAbility;
    public C1055690dTA inputContext;
    public final C1058730dY4 inputHideAbility;
    public AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> inputRootComponentGroup2;
    public Runnable keyboardPositionRunnable;
    public final Lazy mCommentAccessibility$delegate;
    public final Lazy mEditText$delegate;
    public int mInputType;
    public boolean mIsPad;
    public HandlerC1058330dXQ mMyHandler;
    public MeasureLinearLayout mOutWrapper;
    public Runnable openKeyboardRunnable;
    public final C1058740dY5 parseDataAbility;
    public Integer sdColor;
    public Integer transColor;
    public final C1058750dY6 updateViewAbility;

    @Override // X.InterfaceC1052210dNY
    public abstract /* synthetic */ void bindContext(FragmentActivity fragmentActivity);

    @Override // X.InterfaceC1049550dJG
    public View getOperationLayout() {
        return null;
    }

    @Override // X.InterfaceC1055730dTE
    public InterfaceC1052210dNY getPanel() {
        return this;
    }

    @Override // X.InterfaceC1049550dJG
    public View getPanelHolderView() {
        return null;
    }

    @Override // X.InterfaceC1049550dJG
    public abstract /* synthetic */ void onKeyboardVisibleStateChanged(boolean z, boolean z2);

    @Override // X.InterfaceC1052210dNY
    public void resetParam() {
    }

    public void setFromDuoshan(boolean z) {
    }

    @Override // X.InterfaceC1052210dNY
    @Deprecated(message = "已废弃，新框架无需调用此方法；重构期间保留空实现，后续会下线")
    public void show(FragmentManager fm, String tag) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // X.InterfaceC1052210dNY
    public void updatePreviewImage(CameraCommentInputStruct cameraCommentInputStruct) {
    }

    @Override // X.InterfaceC1052210dNY
    public void updateViewWhenPreload() {
    }

    @Override // X.InterfaceC1052210dNY
    public CommentColorMode getColorMode() {
        return CommentColorMode.MODE_LIGHT;
    }

    public final C1055690dTA getInputContext() {
        return this.inputContext;
    }

    public final AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> getInputRootComponentGroup2() {
        return this.inputRootComponentGroup2;
    }

    public final MeasureLinearLayout getMOutWrapper() {
        return this.mOutWrapper;
    }

    public final C1058750dY6 getUpdateViewAbility() {
        return this.updateViewAbility;
    }

    @Override // X.InterfaceC1052210dNY
    public void hideKeyBoard() {
        closeKeyboard(getMEditText());
    }

    private final C564380Ly5 getMCommentAccessibility() {
        return (C564380Ly5) this.mCommentAccessibility$delegate.getValue();
    }

    public String abilityMessage() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final CommentMentionEditText getMEditText() {
        return (CommentMentionEditText) this.mEditText$delegate.getValue();
    }

    private final void postKeyboardPositionCallback() {
        if (CommentFixKeyboardLeakMemorySettings.LIZ()) {
            Runnable runnable = this.keyboardPositionRunnable;
            if (runnable != null) {
                ThreadUtils.LIZ(runnable);
            }
            Runnable runnable2 = new Runnable() { // from class: X.0dXe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1058700dY1 interfaceC1058700dY1;
                    int[] iArr = new int[2];
                    C1058500dXh c1058500dXh = InterfaceC1058480dXf.g0;
                    C1055690dTA inputContext = this.a.getInputContext();
                    c1058500dXh.getClass();
                    InterfaceC1058480dXf interfaceC1058480dXfLIZ = C1058500dXh.LIZ(inputContext);
                    if (interfaceC1058480dXfLIZ != null) {
                        interfaceC1058480dXfLIZ.getLocationOnScreen(iArr);
                    }
                    C1055690dTA inputContext2 = this.a.getInputContext();
                    if (inputContext2 != null && (interfaceC1058700dY1 = inputContext2.D) != null) {
                        interfaceC1058700dY1.LIZ(iArr);
                    }
                }
            };
            ThreadUtils.LIZJ(300L, runnable2);
            this.keyboardPositionRunnable = runnable2;
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommentKeyboardFragmentPanel_postKeyboardPositionCallback");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0dXg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1058700dY1 interfaceC1058700dY1;
                int[] iArr = new int[2];
                C1058500dXh c1058500dXh = InterfaceC1058480dXf.g0;
                C1055690dTA inputContext = this.a.getInputContext();
                c1058500dXh.getClass();
                InterfaceC1058480dXf interfaceC1058480dXfLIZ = C1058500dXh.LIZ(inputContext);
                if (interfaceC1058480dXfLIZ != null) {
                    interfaceC1058480dXfLIZ.getLocationOnScreen(iArr);
                }
                C1055690dTA inputContext2 = this.a.getInputContext();
                if (inputContext2 != null && (interfaceC1058700dY1 = inputContext2.D) != null) {
                    interfaceC1058700dY1.LIZ(iArr);
                }
            }
        }, 300L);
    }

    private final void showBgAnim() {
        ValueAnimator valueAnimator = this.bgSDAnim;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), this.transColor, this.sdColor);
        this.bgSDAnim = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            valueAnimatorOfObject.setDuration(150L);
        }
        ValueAnimator valueAnimator2 = this.bgSDAnim;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new AUListenerS209S0100000_24(this, 15));
        }
        ValueAnimator valueAnimator3 = this.bgSDAnim;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel, X.InterfaceC1055730dTE
    public void hideFragment() {
        ValueAnimator valueAnimator;
        super.hideFragment();
        ValueAnimator valueAnimator2 = this.bgSDAnim;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.bgSDAnim) != null) {
            valueAnimator.cancel();
        }
        Integer num = this.transColor;
        if (num != null) {
            int iIntValue = num.intValue();
            View view = this.containerView;
            if (view != null) {
                view.setBackgroundColor(iIntValue);
            }
        }
        getMCommentAccessibility().LIZIZ();
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onPause() {
        super.onPause();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            AudioCommentPlayStateModel audioCommentPlayStateModel = new AudioCommentPlayStateModel(1, null, null);
            audioCommentPlayStateModel.LJIIJJI();
            audioCommentPlayStateModel.LJIIIZ("jump_other_page");
            commentServiceLLLL.LLJJIJIL(activity, audioCommentPlayStateModel);
        }
    }

    public final void unregisterAbilities() {
        C1056400dUJ.LJFF(C1058740dY5.class, this.parseDataAbility);
        C1056400dUJ.LJFF(C1058750dY6.class, this.updateViewAbility);
        C1056400dUJ.LJFF(C1058730dY4.class, this.inputHideAbility);
        C1056400dUJ.LJFF(C1058720dY3.class, this.inputChangeAbility);
        C1056400dUJ.LJFF(InterfaceC1049550dJG.class, this);
    }

    private final void handleKeyboardDismiss() {
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA != null && !c1055690dTA.LJIIJ()) {
            return;
        }
        C1055690dTA c1055690dTA2 = this.inputContext;
        if (c1055690dTA2 != null && c1055690dTA2.LJIIIZ()) {
            C1055690dTA c1055690dTA3 = this.inputContext;
            if (c1055690dTA3 == null || !c1055690dTA3.n) {
                return;
            }
            InterfaceC1058160dX9.LLZLLLL.getClass();
            InterfaceC1058160dX9 interfaceC1058160dX9LIZ = C840740Wrl.LIZ(c1055690dTA3);
            if (interfaceC1058160dX9LIZ == null) {
                return;
            }
            interfaceC1058160dX9LIZ.Zg1();
            return;
        }
        C543301xM.LIZIZ(false);
        C1052230dNa.LIZJ("triggerDismiss");
        if (C543301xM.LIZ()) {
            HandlerC1058330dXQ handlerC1058330dXQ = this.mMyHandler;
            if (handlerC1058330dXQ != null) {
                C1052230dNa.LIZJ("sendDismissMessage");
                handlerC1058330dXQ.sendEmptyMessageDelayed(0, 50L);
            }
            C1052230dNa.LIZJ("sendDismissMessage");
        }
    }

    @Override // com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel
    public void onFragmentShow() {
        String str;
        CommentRoot<?> commentRoot;
        MutableLiveData<Boolean> mutableLiveData;
        InterfaceC1058700dY1 interfaceC1058700dY1;
        CommentMentionEditText mEditText;
        super.onFragmentShow();
        showBgAnim();
        C1052230dNa.LIZJ("CommentKeyboardFragmentPanel#onShow");
        if (this.mIsPad && this.mInputType != 0 && (mEditText = getMEditText()) != null) {
            mEditText.setInputType(this.mInputType);
        }
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA != null && (interfaceC1058700dY1 = c1055690dTA.D) != null) {
            interfaceC1058700dY1.LIZIZ(c1055690dTA.s);
        }
        requestEditFocus(getMEditText());
        C1050390dKc c1050390dKc = this.actionVM;
        if (c1050390dKc != null && (mutableLiveData = c1050390dKc.r) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
        C1055690dTA c1055690dTA2 = this.inputContext;
        c1036380cy1.getClass();
        InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA2);
        if (interfaceC1036390cy2LIZ != null) {
            interfaceC1036390cy2LIZ.sI(true);
        }
        C1055690dTA c1055690dTA3 = this.inputContext;
        if (c1055690dTA3 != null && (commentRoot = c1055690dTA3.d) != null) {
            str = commentRoot.LIZ;
        } else {
            str = null;
        }
        C2304211F1c.LIZLLL("SHOW_KEYBOARD_PANEL", str);
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onResume() {
        Boolean boolValueOf;
        super.onResume();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentKeyboardFragmentPanel: onResume, ");
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA != null) {
            boolValueOf = Boolean.valueOf(c1055690dTA.LJII());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        C1055690dTA c1055690dTA2 = this.inputContext;
        if (c1055690dTA2 != null && c1055690dTA2.LJII()) {
            if (CommentFixKeyboardLeakMemorySettings.LIZ()) {
                Runnable runnable = this.openKeyboardRunnable;
                if (runnable != null) {
                    ThreadUtils.LIZ(runnable);
                }
                Runnable runnable2 = new Runnable() { // from class: X.0dXL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.isFragmentShowing() || !((Boolean) CommentNeedKeepKeyboardWhenShowing.LIZ.getValue()).booleanValue()) {
                            C1055690dTA inputContext = this.a.getInputContext();
                            if (inputContext != null) {
                                inputContext.LJIIL(false);
                            }
                            C1036370cy0 c1036370cy0 = InterfaceC1049550dJG.LLZLLIL;
                            C1055690dTA inputContext2 = this.a.getInputContext();
                            c1036370cy0.getClass();
                            InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(inputContext2);
                            if (interfaceC1049550dJGLIZ != null) {
                                interfaceC1049550dJGLIZ.openKeyboard(true, 0L, false);
                            }
                        }
                    }
                };
                ThreadUtils.LIZJ(500L, runnable2);
                this.openKeyboardRunnable = runnable2;
                return;
            }
            Looper looperMyLooper = Looper.myLooper();
            Intrinsics.checkNotNull(looperMyLooper);
            TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
            QmiHandler.setName2(transmitHandler, "CommentKeyboardFragmentPanel_onResume");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0dXM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.isFragmentShowing() || !((Boolean) CommentNeedKeepKeyboardWhenShowing.LIZ.getValue()).booleanValue()) {
                        C1055690dTA inputContext = this.a.getInputContext();
                        if (inputContext != null) {
                            inputContext.LJIIL(false);
                        }
                        C1036370cy0 c1036370cy0 = InterfaceC1049550dJG.LLZLLIL;
                        C1055690dTA inputContext2 = this.a.getInputContext();
                        c1036370cy0.getClass();
                        InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(inputContext2);
                        if (interfaceC1049550dJGLIZ != null) {
                            interfaceC1049550dJGLIZ.openKeyboard(true, 0L, false);
                        }
                    }
                }
            }, 500L);
        }
    }

    @Override // com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel
    public void showFragment() {
        C1053000dOp.LJI("CommentKeyboardFragmentPanel#showFragment");
        if (C081600Cd.LIZ && getView() == null) {
            return;
        }
        super.showFragment();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            getMCommentAccessibility().LIZ(getKeyboardConfig().LIZIZ, (ViewGroup) activity.findViewById(R.id.content));
            View view = this.containerView;
            if (view != null) {
                view.setImportantForAccessibility(1);
            }
        }
        C1055040dS7.LIZ(false, 0, Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0063  */
    @Override // com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateView() {
        /*
            r4 = this;
            com.bytedance.keva.Keva r0 = X.C543301xM.LIZIZ
            long r0 = java.lang.System.currentTimeMillis()
            X.C543301xM.LIZJ = r0
            X.0dTA r3 = r4.inputContext
            r1 = 0
            r2 = 1
            if (r3 == 0) goto L63
            boolean r0 = r3.i
            if (r0 == r2) goto L5f
            boolean r0 = r3.k
            if (r0 == r2) goto L5f
            boolean r0 = r3.l
            if (r0 == r2) goto L5f
            java.lang.Long r0 = r3.K
            if (r0 == 0) goto L63
            long r0 = r0.longValue()
        L22:
            r4.openKeyboard(r2, r0, r2)
        L25:
            X.0dTA r0 = r4.inputContext
            r2 = 0
            if (r0 == 0) goto L5d
            androidx.fragment.app.FragmentActivity r1 = r0.b
            X.0dJD r0 = r0.B
            if (r0 == 0) goto L3c
            X.0dSG r0 = r0.yd()
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.comment.param.CommentInputParam r0 = r0.h
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.comment.input.ContentModelTAG r2 = r0.LJIIZILJ
        L3c:
            X.0dSL r1 = X.C1054360dR1.LIZ(r1, r2)
            if (r1 == 0) goto L47
            X.0dXw r0 = r4.contentChangeListener
            r1.Q41(r0)
        L47:
            java.lang.String r0 = "base updateView"
            X.C1052230dNa.LIZJ(r0)
            X.0dY6 r1 = r4.updateViewAbility
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.LIZ(r0)
            X.0d1q<? extends X.0Ees, ? extends com.ss.android.ugc.aweme.arch.logic.StateViewModel<? extends X.0Ees>> r1 = r4.inputRootComponentGroup2
            if (r1 == 0) goto L5c
            X.0dJb r0 = X.C1049760dJb.LIZ
            r1.LJFF(r0)
        L5c:
            return
        L5d:
            r1 = r2
            goto L3c
        L5f:
            r4.onKeyboardVisibleStateChanged(r1, r1)
            goto L25
        L63:
            r0 = 0
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel.updateView():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDestroy() {
        /*
            r3 = this;
            X.0dIM r1 = X.InterfaceC1058400dXX.D1
            X.0dTA r0 = r3.inputContext
            r1.getClass()
            X.0dXX r0 = X.C1048990dIM.LIZ(r0)
            if (r0 == 0) goto L16
            X.0den r0 = r0.gd0()
            if (r0 == 0) goto L16
            r0.onDestroy()
        L16:
            X.0dXQ r0 = r3.mMyHandler
            r2 = 0
            if (r0 == 0) goto L1e
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacksAndMessages2(r0, r2)
        L1e:
            X.0dKc r0 = r3.actionVM
            if (r0 == 0) goto L2b
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.r
            if (r1 == 0) goto L2b
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
        L2b:
            r3.mMyHandler = r2
            X.0dTA r0 = r3.inputContext
            if (r0 == 0) goto La2
            androidx.fragment.app.FragmentActivity r1 = r0.b
            X.0dJD r0 = r0.B
            if (r0 == 0) goto La3
            X.0dSG r0 = r0.yd()
            if (r0 == 0) goto La3
            com.ss.android.ugc.aweme.comment.param.CommentInputParam r0 = r0.h
            if (r0 == 0) goto La3
            com.ss.android.ugc.aweme.comment.input.ContentModelTAG r0 = r0.LJIIZILJ
        L43:
            X.0dSL r1 = X.C1054360dR1.LIZ(r1, r0)
            if (r1 == 0) goto L4e
            X.0dXw r0 = r3.contentChangeListener
            r1.Jl(r0)
        L4e:
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentFixKeyboardLeakMemorySettings.LIZ()
            if (r0 == 0) goto L63
            java.lang.Runnable r0 = r3.editTextRunnable
            if (r0 == 0) goto L63
            com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText r1 = r3.getMEditText()
            if (r1 == 0) goto L63
            java.lang.Runnable r0 = r3.editTextRunnable
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
        L63:
            r3.editTextRunnable = r2
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentFixKeyboardLeakMemorySettings.LIZ()
            if (r0 == 0) goto L72
            java.lang.Runnable r0 = r3.keyboardPositionRunnable
            if (r0 == 0) goto L72
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZ(r0)
        L72:
            r3.keyboardPositionRunnable = r2
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentFixKeyboardLeakMemorySettings.LIZ()
            if (r0 == 0) goto L81
            java.lang.Runnable r0 = r3.openKeyboardRunnable
            if (r0 == 0) goto L81
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZ(r0)
        L81:
            r3.openKeyboardRunnable = r2
            X.0dTA r0 = r3.inputContext
            if (r0 == 0) goto La0
            androidx.fragment.app.FragmentActivity r0 = r0.b
        L89:
            X.C1064160dgp.LIZ(r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.comment.experiment.CommentKeyBoardActivityLeakFixSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L9f
            r3.unregisterAbilities()
            r3.inputContext = r2
        L9f:
            return
        La0:
            r0 = r2
            goto L89
        La2:
            r1 = r2
        La3:
            r0 = r2
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel.onDestroy():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0136  */
    @Override // com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateData() {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.ref.CommentKeyboardFragmentPanel.updateData():void");
    }

    public final void setInputContext(C1055690dTA c1055690dTA) {
        this.inputContext = c1055690dTA;
    }

    public final void setInputRootComponentGroup2(AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> abstractC1038750d1q) {
        this.inputRootComponentGroup2 = abstractC1038750d1q;
    }

    public final void setMOutWrapper(MeasureLinearLayout measureLinearLayout) {
        this.mOutWrapper = measureLinearLayout;
    }

    @Override // X.InterfaceC1052210dNY
    public void setCommentHostAwemePlayerDelegate(InterfaceC1052840dOZ interfaceC1052840dOZ) {
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA != null) {
            c1055690dTA.LIZ(interfaceC1052840dOZ);
        }
    }

    @Override // X.InterfaceC1052210dNY
    public void setCommentInputManager(InterfaceC1049520dJD interfaceC1049520dJD) {
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA != null) {
            c1055690dTA.B = interfaceC1049520dJD;
        }
    }

    @Override // X.InterfaceC1052210dNY
    public void setEnterFrom(String str) {
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA != null) {
            c1055690dTA.q = str;
        }
    }

    @Override // X.InterfaceC1052210dNY
    public void setGroup(CommentRoot<?> commentRoot) {
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA != null) {
            c1055690dTA.d = commentRoot;
        }
    }

    @Override // X.InterfaceC1052210dNY
    public void setOnDialogFragmentDismissListener(InterfaceC1058700dY1 interfaceC1058700dY1) {
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA != null) {
            c1055690dTA.D = interfaceC1058700dY1;
        }
    }

    @Override // X.InterfaceC1052210dNY
    public void setOnEmojiActionListener(InterfaceC1061150dby interfaceC1061150dby) {
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA != null) {
            c1055690dTA.C = interfaceC1061150dby;
        }
    }

    @Override // X.InterfaceC1052210dNY
    public void setOnKeyboardActionListener(InterfaceC1055700dTB interfaceC1055700dTB) {
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA != null) {
            c1055690dTA.E = interfaceC1055700dTB;
        }
    }

    public AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> buildInputRootComponent(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        return new C1053500dPd(inputContext);
    }

    @Override // X.InterfaceC1036410cy4
    public void justOpenKeyboard(long j) {
        openKeyboard(getMEditText(), true, j, false);
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        EmojiServiceProxy.get().LJJJ(newConfig);
    }

    @Override // com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel
    public void onFadeInAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        super.onFadeInAnimationEnd(animation);
        postKeyboardPositionCallback();
    }

    @Override // X.InterfaceC1052210dNY
    public void setInputContent(InputContent inputContent) {
        InterfaceC1049520dJD interfaceC1049520dJD;
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA != null && (interfaceC1049520dJD = c1055690dTA.B) != null) {
            interfaceC1049520dJD.qd(inputContent);
        }
    }

    @Override // X.InterfaceC1052210dNY
    public void setPublishScene(CommentPublishScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA != null) {
            c1055690dTA.r = scene;
        }
    }

    @Override // X.InterfaceC1049550dJG
    public void changeInputContainerVisibility(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        MeasureLinearLayout measureLinearLayout = this.mOutWrapper;
        if (measureLinearLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(measureLinearLayout, com.ss.android.ugc.aweme.R.id.container)) != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
    }

    private final void handleKeyboardVisible(int i) {
        FragmentActivity fragmentActivity;
        boolean z;
        C1055690dTA c1055690dTA;
        InputFunctionConfig inputFunctionConfig;
        InputFunctionConfig inputFunctionConfig2;
        KeyboardUtils.saveKeyBoardHeightInPx(i);
        C1055690dTA c1055690dTA2 = this.inputContext;
        if (c1055690dTA2 != null) {
            fragmentActivity = c1055690dTA2.b;
        } else {
            fragmentActivity = null;
        }
        boolean z2 = false;
        if (c1055690dTA2 != null && c1055690dTA2.f) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = !z;
        if ((c1055690dTA2 == null || (inputFunctionConfig2 = c1055690dTA2.A) == null || !inputFunctionConfig2.isEmojiDisabled()) && ((c1055690dTA = this.inputContext) == null || (inputFunctionConfig = c1055690dTA.A) == null || !inputFunctionConfig.isMiniEmojiPanelDisabled())) {
            z2 = true;
        }
        CommentKeyboardUtils.LJI(fragmentActivity, i, z3, z2);
        postKeyboardPositionCallback();
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onCreate(Bundle bundle) {
        View viewFindViewById;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            viewFindViewById = activity.findViewById(getKeyboardConfig().LIZIZ);
        } else {
            viewFindViewById = null;
        }
        this.containerView = viewFindViewById;
        this.transColor = Integer.valueOf(C1044620dBJ.LJJJJLL(com.ss.android.ugc.aweme.R.color.Transparent));
        this.sdColor = Integer.valueOf(C1044620dBJ.LJJJJLL(com.ss.android.ugc.aweme.R.color.__res_0x7f060261));
    }

    @Override // X.InterfaceC1052210dNY
    public void hide(CommentMobParameters commentMobParameters) {
        Context context;
        FragmentActivity fragmentActivity;
        CommentMentionEditText mEditText;
        int inputType;
        CommentMentionEditText mEditText2;
        MutableLiveData<Boolean> mutableLiveData;
        InterfaceC1058400dXX interfaceC1058400dXXLIZ;
        CommentRoot<?> commentRoot;
        Boolean boolValueOf;
        CommentRoot<?> commentRoot2;
        AwemeStatistics statistics;
        String str;
        CommentRoot<?> commentRoot3;
        String groupId;
        CommentRoot<?> commentRoot4;
        String typeContent;
        InterfaceC1058700dY1 interfaceC1058700dY1;
        CommentMobParameters commentMobParameters2;
        String closeMethod;
        String typeContent2;
        C1052230dNa.LIZJ("CommentKeyboardFragmentPanel#hide");
        CommentMentionEditText mEditText3 = getMEditText();
        KeyboardFragment fragment = getFragment();
        String authorUid = null;
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        CommentKeyboardUtils.LIZ(context, mEditText3);
        hideFragment();
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA != null) {
            fragmentActivity = c1055690dTA.b;
        } else {
            fragmentActivity = null;
        }
        C1064160dgp.LIZ(fragmentActivity);
        C1055690dTA c1055690dTA2 = this.inputContext;
        if (c1055690dTA2 != null && (interfaceC1058700dY1 = c1055690dTA2.D) != null) {
            InputContent inputContentLJI = c1055690dTA2.LJI();
            C1055690dTA c1055690dTA3 = this.inputContext;
            if (c1055690dTA3 != null && (commentMobParameters2 = c1055690dTA3.s) != null) {
                if (commentMobParameters != null) {
                    closeMethod = commentMobParameters.getCloseMethod();
                } else {
                    closeMethod = null;
                }
                commentMobParameters2.setCloseMethod(closeMethod);
                if (commentMobParameters != null) {
                    typeContent2 = commentMobParameters.getTypeContent();
                } else {
                    typeContent2 = null;
                }
                commentMobParameters2.setTypeContent(typeContent2);
            } else {
                commentMobParameters2 = null;
            }
            interfaceC1058700dY1.LIZJ(inputContentLJI, commentMobParameters2);
        }
        C1055690dTA c1055690dTA4 = this.inputContext;
        if (c1055690dTA4 != null && c1055690dTA4.h && (commentMobParameters == null || (typeContent = commentMobParameters.getTypeContent()) == null || typeContent.length() == 0)) {
            C1055690dTA c1055690dTA5 = this.inputContext;
            if (c1055690dTA5 != null) {
                commentRoot = c1055690dTA5.d;
            } else {
                commentRoot = null;
            }
            Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
            C1055690dTA c1055690dTA6 = this.inputContext;
            if (c1055690dTA6 != null) {
                boolValueOf = Boolean.valueOf(c1055690dTA6.f);
            } else {
                boolValueOf = null;
            }
            if (C1056040dTj.LIZ(awemeLIZIZ, boolValueOf)) {
                C1055690dTA c1055690dTA7 = this.inputContext;
                if (c1055690dTA7 != null) {
                    commentRoot2 = c1055690dTA7.d;
                } else {
                    commentRoot2 = null;
                }
                Aweme awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot2);
                if (awemeLIZIZ2 != null && (statistics = awemeLIZIZ2.getStatistics()) != null && statistics.getCommentCount() == 0) {
                    C1055690dTA c1055690dTA8 = this.inputContext;
                    if (c1055690dTA8 != null) {
                        str = c1055690dTA8.q;
                        commentRoot3 = c1055690dTA8.d;
                    } else {
                        str = null;
                        commentRoot3 = null;
                    }
                    Aweme awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot3);
                    if (awemeLIZIZ3 != null) {
                        groupId = awemeLIZIZ3.getGroupId();
                    } else {
                        groupId = null;
                    }
                    C1055690dTA c1055690dTA9 = this.inputContext;
                    if (c1055690dTA9 != null) {
                        commentRoot4 = c1055690dTA9.d;
                    } else {
                        commentRoot4 = null;
                    }
                    Aweme awemeLIZIZ4 = C1052020dNF.LIZIZ(commentRoot4);
                    if (awemeLIZIZ4 != null) {
                        authorUid = awemeLIZIZ4.getAuthorUid();
                    }
                    C2046807tH.LIZ(str, groupId, authorUid);
                }
            }
        }
        C1048990dIM c1048990dIM = InterfaceC1058400dXX.D1;
        C1055690dTA c1055690dTA10 = this.inputContext;
        c1048990dIM.getClass();
        InterfaceC1058400dXX interfaceC1058400dXXLIZ2 = C1048990dIM.LIZ(c1055690dTA10);
        if (interfaceC1058400dXXLIZ2 != null && interfaceC1058400dXXLIZ2.j41() && (interfaceC1058400dXXLIZ = C1048990dIM.LIZ(this.inputContext)) != null) {
            interfaceC1058400dXXLIZ.ue0();
        }
        C1055690dTA c1055690dTA11 = this.inputContext;
        if (c1055690dTA11 != null) {
            c1055690dTA11.h = false;
        }
        InterfaceC1036390cy2.k0.getClass();
        InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA11);
        if (interfaceC1036390cy2LIZ != null) {
            interfaceC1036390cy2LIZ.sI(false);
        }
        C1050390dKc c1050390dKc = this.actionVM;
        if (c1050390dKc != null && (mutableLiveData = c1050390dKc.r) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
        C1052230dNa.LIZJ("base onInputHide");
        this.inputHideAbility.LIZ(Boolean.TRUE);
        AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> abstractC1038750d1q = this.inputRootComponentGroup2;
        if (abstractC1038750d1q != null) {
            abstractC1038750d1q.LJFF(C1049750dJa.LIZ);
        }
        if (this.mIsPad && (mEditText = getMEditText()) != null && (inputType = mEditText.getInputType()) != 0) {
            this.mInputType = inputType;
            if (((Number) CommentInputSendFixSettings.LIZ.getValue()).intValue() != 1 && (mEditText2 = getMEditText()) != null) {
                mEditText2.setInputType(0);
            }
        }
    }

    @Override // X.InterfaceC1055730dTE
    public void showFragment(String tag, FragmentManager fm) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(fm, "fm");
        showFragment();
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA != null) {
            this.inputRootComponentGroup2 = buildInputRootComponent(c1055690dTA);
        }
        KeyboardFragment fragment = getFragment();
        if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            C1058670dXy.LIZ(lifecycle, this.inputRootComponentGroup2);
        }
        AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> abstractC1038750d1q = this.inputRootComponentGroup2;
        if (abstractC1038750d1q != null) {
            abstractC1038750d1q.LJIIIIZZ(view);
        }
        C1055690dTA c1055690dTA2 = this.inputContext;
        if (c1055690dTA2 != null) {
            this.actionVM = C1063240dfL.LIZ(c1055690dTA2.b);
        }
        MeasureLinearLayout measureLinearLayout = (MeasureLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.ssn);
        this.mOutWrapper = measureLinearLayout;
        if (measureLinearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(measureLinearLayout, new ACListenerS61S0100000_24(this, 48));
        }
        MeasureLinearLayout measureLinearLayout2 = this.mOutWrapper;
        if (measureLinearLayout2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(measureLinearLayout2, com.ss.android.ugc.aweme.R.id.hfk)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04fx
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1199804fx.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1199804fx viewOnClickListenerC1199804fx, View view2) {
                    String simpleName;
                    viewOnClickListenerC1199804fx.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1199804fx.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.ref4.CommentKeyboardFragmentPanel$onViewCreated$4", "com_ss_android_ugc_aweme_comment_keyboard_ref_CommentKeyboardFragmentPanel$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        MeasureLinearLayout measureLinearLayout3 = this.mOutWrapper;
        if (measureLinearLayout3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(measureLinearLayout3, com.ss.android.ugc.aweme.R.id.s2n)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.04fy
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1199904fy.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1199904fy viewOnClickListenerC1199904fy, View view2) {
                    String simpleName;
                    viewOnClickListenerC1199904fy.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1199904fy.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.ref4.CommentKeyboardFragmentPanel$onViewCreated$5", "com_ss_android_ugc_aweme_comment_keyboard_ref_CommentKeyboardFragmentPanel$onViewCreated$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0dXw] */
    public CommentKeyboardFragmentPanel(final KeyboardFragment fragment, final FragmentActivity fragmentActivity) {
        super(fragment, fragmentActivity);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.mCommentAccessibility$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(180));
        this.mEditText$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 305));
        this.mIsPad = C1059240dYt.LIZ();
        this.transColor = 0;
        this.sdColor = 0;
        C1058740dY5 c1058740dY5 = new C1058740dY5();
        C1056400dUJ.LJ(C1058740dY5.class, c1058740dY5, fragment);
        this.parseDataAbility = c1058740dY5;
        C1058750dY6 c1058750dY6 = new C1058750dY6();
        C1056400dUJ.LJ(C1058750dY6.class, c1058750dY6, fragment);
        this.updateViewAbility = c1058750dY6;
        C1058730dY4 c1058730dY4 = new C1058730dY4();
        C1056400dUJ.LJ(C1058730dY4.class, c1058730dY4, fragment);
        this.inputHideAbility = c1058730dY4;
        C1058720dY3 c1058720dY3 = new C1058720dY3();
        C1056400dUJ.LJ(C1058720dY3.class, c1058720dY3, fragment);
        this.inputChangeAbility = c1058720dY3;
        this.contentChangeListener = new InterfaceC1055780dTJ() { // from class: X.0dXw
            @Override // X.InterfaceC1055780dTJ
            public final void LIZ(InputContent inputContent, String str, String str2) {
                this.a.inputChangeAbility.LIZ(inputContent);
            }
        };
        if (CommentKeyboardFragmentPanelLeakSettings.LIZ() && fragmentActivity != null && (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed())) {
            return;
        }
        C1056400dUJ.LIZLLL(InterfaceC1049550dJG.class, this, fragment);
        HandlerC1058330dXQ handlerC1058330dXQ = new HandlerC1058330dXQ(this);
        QmiHandler.setName2(handlerC1058330dXQ, "CommentKeyboardFragmentPanel_<init>_mMyHandler");
        this.mMyHandler = handlerC1058330dXQ;
        if (fragmentActivity != null) {
            this.inputContext = new C1055690dTA(new InterfaceC1048240dH9() { // from class: X.0dY7
                @Override // X.InterfaceC1048240dH9
                public final LifecycleOwner getPageLifecycleOwner() {
                    return fragment;
                }
            }, fragmentActivity);
            if (CommentKeyboardFragmentPanelLeakSettings.LIZ()) {
                fragmentActivity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0UpN
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        fragmentActivity.getLifecycle().removeObserver(this);
                        this.unregisterAbilities();
                    }
                });
            }
        }
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA == null) {
            return;
        }
        c1055690dTA.e = fragment;
    }

    @Override // com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel
    public void onActivityResult(int i, int i2, Intent intent) {
        C840730Wrk c840730Wrk = InterfaceC840750Wrm.LLZZZIL;
        C1055690dTA c1055690dTA = this.inputContext;
        c840730Wrk.getClass();
        InterfaceC840750Wrm interfaceC840750WrmLIZ = C840730Wrk.LIZ(c1055690dTA);
        if (interfaceC840750WrmLIZ != null) {
            interfaceC840750WrmLIZ.onActivityResult(i, i2, intent);
        }
    }

    @Override // X.InterfaceC1036410cy4
    public void openKeyboard(final boolean z, long j, final boolean z2) {
        openKeyboard(getMEditText(), z, j, z2);
        if (CommentFixKeyboardLeakMemorySettings.LIZ()) {
            CommentMentionEditText mEditText = getMEditText();
            if (mEditText != null) {
                TimonTransmit.android_view_View_removeCallbacks(mEditText, this.editTextRunnable);
            }
            Runnable runnable = new Runnable() { // from class: X.0dXO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1055690dTA inputContext = this.a.getInputContext();
                    if (inputContext != null && inputContext.h == z) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CommentKeyboardFragmentPanel: openKeyboard=");
                    sb.append(z);
                    C1053000dOp.LJI(StringBuilderCache.release(sb));
                    final CommentKeyboardFragmentPanel commentKeyboardFragmentPanel = this.a;
                    HandlerC1058330dXQ handlerC1058330dXQ = commentKeyboardFragmentPanel.mMyHandler;
                    if (handlerC1058330dXQ == null) {
                        return;
                    }
                    final boolean z3 = z;
                    final boolean z4 = z2;
                    handlerC1058330dXQ.postDelayed(new Runnable() { // from class: X.0dXj
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("CommentKeyboardFragmentPanel: show=");
                            sb2.append(z3);
                            sb2.append(", isFloating=");
                            sb2.append(z4);
                            C1053000dOp.LJI(StringBuilderCache.release(sb2));
                            commentKeyboardFragmentPanel.onKeyboardVisibleStateChanged(z3, z4);
                        }
                    }, 500L);
                }
            };
            CommentMentionEditText mEditText2 = getMEditText();
            if (mEditText2 != null) {
                TimonTransmit.android_view_View_postDelayed(mEditText2, runnable, j);
            }
            this.editTextRunnable = runnable;
            return;
        }
        CommentMentionEditText mEditText3 = getMEditText();
        if (mEditText3 != null) {
            TimonTransmit.android_view_View_postDelayed(mEditText3, new Runnable() { // from class: X.0dXP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1055690dTA inputContext = this.a.getInputContext();
                    if (inputContext != null && inputContext.h == z) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CommentKeyboardFragmentPanel: openKeyboard=");
                    sb.append(z);
                    C1053000dOp.LJI(StringBuilderCache.release(sb));
                    final CommentKeyboardFragmentPanel commentKeyboardFragmentPanel = this.a;
                    HandlerC1058330dXQ handlerC1058330dXQ = commentKeyboardFragmentPanel.mMyHandler;
                    if (handlerC1058330dXQ == null) {
                        return;
                    }
                    final boolean z3 = z;
                    final boolean z4 = z2;
                    handlerC1058330dXQ.postDelayed(new Runnable() { // from class: X.0dXk
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("CommentKeyboardFragmentPanel: show=");
                            sb2.append(z3);
                            sb2.append(", isFloating=");
                            sb2.append(z4);
                            C1053000dOp.LJI(StringBuilderCache.release(sb2));
                            commentKeyboardFragmentPanel.onKeyboardVisibleStateChanged(z3, z4);
                        }
                    }, 500L);
                }
            }, j);
        }
    }

    @Override // com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel
    public void onKeyboardState(boolean z, int i, boolean z2) {
        InterfaceC840750Wrm interfaceC840750Wrm;
        super.onKeyboardState(z, i, z2);
        C1052580dO9 c1052580dO9 = new C1052580dO9("updateSoftKeyboardState", null);
        c1052580dO9.LIZLLL(Boolean.valueOf(z), "keyBoardVisible");
        c1052580dO9.LJ(Integer.valueOf(i), "keyBoardHeight");
        C1052230dNa.LIZIZ(c1052580dO9);
        HandlerC1058330dXQ handlerC1058330dXQ = this.mMyHandler;
        if (handlerC1058330dXQ != null) {
            QmiHandler.removeCallbacksAndMessages2(handlerC1058330dXQ, null);
        }
        C840730Wrk c840730Wrk = InterfaceC840750Wrm.LLZZZIL;
        KeyboardFragment fragment = getFragment();
        c840730Wrk.getClass();
        if (fragment != null && (interfaceC840750Wrm = (InterfaceC840750Wrm) C1056400dUJ.LIZ(InterfaceC840750Wrm.class, fragment)) != null) {
            interfaceC840750Wrm.lL0(z);
        }
        if (z) {
            handleKeyboardVisible(i);
        } else {
            handleKeyboardDismiss();
        }
        onKeyboardVisibleStateChanged(z, false);
    }
}
