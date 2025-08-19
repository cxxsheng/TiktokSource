package com.ss.android.ugc.aweme.comment.keyboard.refactor;

import X.AbstractC1038750d1q;
import X.AbstractC1055530dSu;
import X.C1036380cy1;
import X.C1048990dIM;
import X.C1049750dJa;
import X.C1050390dKc;
import X.C1052020dNF;
import X.C1052230dNa;
import X.C1052580dO9;
import X.C1053000dOp;
import X.C1053500dPd;
import X.C1055690dTA;
import X.C1056040dTj;
import X.C1056400dUJ;
import X.C1058660dXx;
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
import X.C840730Wrk;
import X.C840740Wrl;
import X.HandlerC1058330dXQ;
import X.InterfaceC1036390cy2;
import X.InterfaceC1036410cy4;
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
import android.content.Intent;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.fragment.PortraitKeyboardFragment;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseInputPanel;
import com.ss.android.ugc.aweme.comment.model.CameraCommentInputStruct;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.util.CommentKeyboardUtils;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.common.keyboard.KeyBoardObserver;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public abstract class BaseInputPanel extends AbstractC1055530dSu<C1055690dTA> implements KeyBoardObserver, InterfaceC1052210dNY, InterfaceC1049550dJG {
    public C1050390dKc actionVM;
    public final C1058660dXx contentChangeListener;
    public final Fragment fragment;
    public final C1058720dY3 inputChangeAbility;
    public C1055690dTA inputContext;
    public final C1058730dY4 inputHideAbility;
    public AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> inputRootComponentGroup;
    public final Lazy mEditText$delegate;
    public int mInputType;
    public boolean mIsPad;
    public HandlerC1058330dXQ mMyHandler;
    public MeasureLinearLayout mOutWrapper;
    public View mRootView;
    public final InterfaceC1048240dH9 pageOwner;
    public final C1058740dY5 parseDataAbility;
    public final C1058750dY6 updateViewAbility;

    @Override // X.InterfaceC1049550dJG
    public View getOperationLayout() {
        return null;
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
    public void updatePreviewImage(CameraCommentInputStruct cameraCommentInputStruct) {
    }

    @Override // X.InterfaceC1052210dNY
    public void updateViewWhenPreload() {
    }

    @Override // X.InterfaceC1052210dNY
    public CommentColorMode getColorMode() {
        return CommentColorMode.MODE_LIGHT;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final C1055690dTA getInputContext() {
        return this.inputContext;
    }

    public final AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> getInputRootComponentGroup() {
        return this.inputRootComponentGroup;
    }

    public final MeasureLinearLayout getMOutWrapper() {
        return this.mOutWrapper;
    }

    public final View getMRootView() {
        return this.mRootView;
    }

    public final InterfaceC1048240dH9 getPageOwner() {
        return this.pageOwner;
    }

    public final C1058750dY6 getUpdateViewAbility() {
        return this.updateViewAbility;
    }

    public String abilityMessage() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final CommentMentionEditText getMEditText() {
        return (CommentMentionEditText) this.mEditText$delegate.getValue();
    }

    @Override // X.InterfaceC1052210dNY
    public void hideKeyBoard() {
        CommentKeyboardUtils.LIZ(this.fragment.getContext(), getMEditText());
    }

    @Override // com.ss.android.ugc.aweme.arch.panel.BasePanel
    public C1055690dTA buildCmtContext() {
        if (this.inputContext == null) {
            InterfaceC1048240dH9 interfaceC1048240dH9 = this.pageOwner;
            FragmentActivity activity = this.fragment.getActivity();
            Intrinsics.checkNotNull(activity);
            this.inputContext = new C1055690dTA(interfaceC1048240dH9, activity);
        }
        C1055690dTA c1055690dTA = this.inputContext;
        Intrinsics.checkNotNull(c1055690dTA);
        return c1055690dTA;
    }

    private final void handleKeyboardDismiss() {
        C1055690dTA c1055690dTA = this.inputContext;
        boolean z = true;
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
        Keva keva = C543301xM.LIZIZ;
        if (!C1059240dYt.LIZ() || !(this instanceof LandscapeInputPanel)) {
            z = false;
        }
        C543301xM.LIZIZ(z);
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

    public void initView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view = this.mRootView;
        MeasureLinearLayout measureLinearLayout = null;
        if (view != null) {
            measureLinearLayout = (MeasureLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ssn);
        }
        this.mOutWrapper = measureLinearLayout;
        if (measureLinearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(measureLinearLayout, new ACListenerS61S0100000_24(this, 51));
        }
        MeasureLinearLayout measureLinearLayout2 = this.mOutWrapper;
        if (measureLinearLayout2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(measureLinearLayout2, R.id.hfk)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04fz
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1200004fz.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1200004fz viewOnClickListenerC1200004fz, View view2) {
                    String simpleName;
                    viewOnClickListenerC1200004fz.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1200004fz.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.re.BaseInputPanel$initView$2", "com_ss_android_ugc_aweme_comment_keyboard_refactor_BaseInputPanel$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        MeasureLinearLayout measureLinearLayout3 = this.mOutWrapper;
        if (measureLinearLayout3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(measureLinearLayout3, R.id.s2n)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.04g0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1200104g0.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1200104g0 viewOnClickListenerC1200104g0, View view2) {
                    String simpleName;
                    viewOnClickListenerC1200104g0.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1200104g0.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.re.BaseInputPanel$initView$3", "com_ss_android_ugc_aweme_comment_keyboard_refactor_BaseInputPanel$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    @Override // com.ss.android.ugc.aweme.arch.panel.BasePanel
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
            r3.mMyHandler = r2
            X.0dTA r0 = r3.inputContext
            if (r0 == 0) goto L4b
            androidx.fragment.app.FragmentActivity r1 = r0.b
            X.0dJD r0 = r0.B
            if (r0 == 0) goto L4c
            X.0dSG r0 = r0.yd()
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.comment.param.CommentInputParam r0 = r0.h
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.comment.input.ContentModelTAG r0 = r0.LJIIZILJ
        L36:
            X.0dSL r1 = X.C1054360dR1.LIZ(r1, r0)
            if (r1 == 0) goto L41
            X.0dXx r0 = r3.contentChangeListener
            r1.Jl(r0)
        L41:
            X.0dTA r0 = r3.inputContext
            if (r0 == 0) goto L47
            androidx.fragment.app.FragmentActivity r2 = r0.b
        L47:
            X.C1064160dgp.LIZ(r2)
            return
        L4b:
            r1 = r2
        L4c:
            r0 = r2
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseInputPanel.onDestroy():void");
    }

    public final void onShow() {
        String str;
        CommentRoot<?> commentRoot;
        MutableLiveData<Boolean> mutableLiveData;
        InterfaceC1058700dY1 interfaceC1058700dY1;
        CommentMentionEditText mEditText;
        C1052230dNa.LIZJ("BaseKeyboardPanel#onShow");
        if (this.mIsPad && this.mInputType != 0 && (mEditText = getMEditText()) != null) {
            mEditText.setInputType(this.mInputType);
        }
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA != null && (interfaceC1058700dY1 = c1055690dTA.D) != null) {
            interfaceC1058700dY1.LIZIZ(c1055690dTA.s);
        }
        requestEditFocus();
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

    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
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
            if (r3 == 0) goto L5f
            boolean r0 = r3.i
            if (r0 == r2) goto L5b
            boolean r0 = r3.k
            if (r0 == r2) goto L5b
            java.lang.Long r0 = r3.K
            if (r0 == 0) goto L5f
            long r0 = r0.longValue()
        L1e:
            r4.openKeyboard(r2, r0, r2)
        L21:
            X.0dTA r0 = r4.inputContext
            r2 = 0
            if (r0 == 0) goto L59
            androidx.fragment.app.FragmentActivity r1 = r0.b
            X.0dJD r0 = r0.B
            if (r0 == 0) goto L38
            X.0dSG r0 = r0.yd()
            if (r0 == 0) goto L38
            com.ss.android.ugc.aweme.comment.param.CommentInputParam r0 = r0.h
            if (r0 == 0) goto L38
            com.ss.android.ugc.aweme.comment.input.ContentModelTAG r2 = r0.LJIIZILJ
        L38:
            X.0dSL r1 = X.C1054360dR1.LIZ(r1, r2)
            if (r1 == 0) goto L43
            X.0dXx r0 = r4.contentChangeListener
            r1.Q41(r0)
        L43:
            java.lang.String r0 = "base updateView"
            X.C1052230dNa.LIZJ(r0)
            X.0dY6 r1 = r4.updateViewAbility
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.LIZ(r0)
            X.0d1q<? extends X.0Ees, ? extends com.ss.android.ugc.aweme.arch.logic.StateViewModel<? extends X.0Ees>> r1 = r4.inputRootComponentGroup
            if (r1 == 0) goto L58
            X.0dJb r0 = X.C1049760dJb.LIZ
            r1.LJFF(r0)
        L58:
            return
        L59:
            r1 = r2
            goto L38
        L5b:
            r4.onKeyboardVisibleStateChanged(r1, r1)
            goto L21
        L5f:
            r0 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseInputPanel.updateView():void");
    }

    public final void requestEditFocus() {
        Boolean boolValueOf;
        Integer numValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        CommentMentionEditText mEditText = getMEditText();
        if (mEditText != null) {
            mEditText.setFocusableInTouchMode(true);
        }
        CommentMentionEditText mEditText2 = getMEditText();
        if (mEditText2 != null) {
            mEditText2.setFocusable(true);
        }
        CommentMentionEditText mEditText3 = getMEditText();
        Boolean boolValueOf4 = null;
        if (mEditText3 != null) {
            boolValueOf = Boolean.valueOf(mEditText3.requestFocus());
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("input request edit focus failed, visible=");
            CommentMentionEditText mEditText4 = getMEditText();
            if (mEditText4 != null) {
                numValueOf = Integer.valueOf(mEditText4.getVisibility());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", enable=");
            CommentMentionEditText mEditText5 = getMEditText();
            if (mEditText5 != null) {
                boolValueOf2 = Boolean.valueOf(mEditText5.isEnabled());
            } else {
                boolValueOf2 = null;
            }
            sb.append(boolValueOf2);
            sb.append(", focusable=");
            CommentMentionEditText mEditText6 = getMEditText();
            if (mEditText6 != null) {
                boolValueOf3 = Boolean.valueOf(mEditText6.isFocusable());
            } else {
                boolValueOf3 = null;
            }
            sb.append(boolValueOf3);
            sb.append(", focusableInTouch=");
            CommentMentionEditText mEditText7 = getMEditText();
            if (mEditText7 != null) {
                boolValueOf4 = Boolean.valueOf(mEditText7.isFocusableInTouchMode());
            }
            sb.append(boolValueOf4);
            Ensure.ensureNotReachHere(new IllegalStateException(StringBuilderCache.release(sb)), "publishExceptionMonitor");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BaseKeyboardPanel: reqFocusRes=");
        sb2.append(boolValueOf);
        C1053000dOp.LJI(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void parseData() {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseInputPanel.parseData():void");
    }

    public final void setInputContext(C1055690dTA c1055690dTA) {
        this.inputContext = c1055690dTA;
    }

    public final void setInputRootComponentGroup(AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> abstractC1038750d1q) {
        this.inputRootComponentGroup = abstractC1038750d1q;
    }

    public final void setMOutWrapper(MeasureLinearLayout measureLinearLayout) {
        this.mOutWrapper = measureLinearLayout;
    }

    public final void setMRootView(View view) {
        this.mRootView = view;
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

    @Override // X.InterfaceC1052210dNY
    public void bindContext(FragmentActivity fragmentActivity) {
        if (this.inputContext == null && fragmentActivity != null) {
            this.inputContext = new C1055690dTA(this.pageOwner, fragmentActivity);
        }
    }

    @Override // X.InterfaceC1036410cy4
    public void justOpenKeyboard(long j) {
        CommentMentionEditText mEditText = getMEditText();
        if (mEditText != null) {
            TimonTransmit.android_view_View_postDelayed(mEditText, new Runnable() { // from class: X.0dXV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FragmentActivity fragmentActivity;
                    this.a.requestEditFocus();
                    CommentMentionEditText mEditText2 = this.a.getMEditText();
                    C1055690dTA inputContext = this.a.getInputContext();
                    if (inputContext != null) {
                        fragmentActivity = inputContext.b;
                    } else {
                        fragmentActivity = null;
                    }
                    CommentKeyboardUtils.LJFF(fragmentActivity, mEditText2);
                }
            }, j);
        }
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
        if (measureLinearLayout != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(measureLinearLayout, R.id.container)) != null) {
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.arch.panel.BasePanel
    public void onViewCreated(View view) {
        PortraitKeyboardFragment portraitKeyboardFragment;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        this.inputRootComponentGroup = new C1053500dPd((C1055690dTA) getMCmtContext());
        Lifecycle lifecycle = this.fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        C1058670dXy.LIZ(lifecycle, this.inputRootComponentGroup);
        AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> abstractC1038750d1q = this.inputRootComponentGroup;
        if (abstractC1038750d1q != null) {
            abstractC1038750d1q.LJIIIIZZ(view);
        }
        C1052230dNa.LIZJ("onViewCreated");
        this.mRootView = view;
        initView();
        Fragment fragment = this.fragment;
        if (!(fragment instanceof PortraitKeyboardFragment) || (portraitKeyboardFragment = (PortraitKeyboardFragment) fragment) == null || !portraitKeyboardFragment.s) {
            parseData();
            updateView();
        }
        C1055690dTA c1055690dTA = this.inputContext;
        if (c1055690dTA != null) {
            this.actionVM = C1063240dfL.LIZ(c1055690dTA.b);
        }
    }

    @Override // X.InterfaceC1052210dNY
    public void hide(CommentMobParameters commentMobParameters) {
        FragmentActivity fragmentActivity;
        CommentMentionEditText mEditText;
        int inputType;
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
        InterfaceC1055730dTE interfaceC1055730dTE;
        C1052230dNa.LIZJ("BaseKeyboardPanel#hide");
        CommentKeyboardUtils.LIZ(this.fragment.getContext(), getMEditText());
        ActivityResultCaller activityResultCaller = this.fragment;
        String authorUid = null;
        if ((activityResultCaller instanceof InterfaceC1055730dTE) && (interfaceC1055730dTE = (InterfaceC1055730dTE) activityResultCaller) != null) {
            interfaceC1055730dTE.hideFragment();
        }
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
        AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> abstractC1038750d1q = this.inputRootComponentGroup;
        if (abstractC1038750d1q != null) {
            abstractC1038750d1q.LJFF(C1049750dJa.LIZ);
        }
        if (this.mIsPad && (mEditText = getMEditText()) != null && (inputType = mEditText.getInputType()) != 0) {
            this.mInputType = inputType;
            CommentMentionEditText mEditText2 = getMEditText();
            if (mEditText2 != null) {
                mEditText2.setInputType(0);
            }
        }
    }

    @Override // X.InterfaceC1052210dNY
    public void show(FragmentManager fm, String tag) {
        InterfaceC1055730dTE interfaceC1055730dTE;
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(tag, "tag");
        ActivityResultCaller activityResultCaller = this.fragment;
        if ((activityResultCaller instanceof InterfaceC1055730dTE) && (interfaceC1055730dTE = (InterfaceC1055730dTE) activityResultCaller) != null) {
            interfaceC1055730dTE.showFragment(tag, fm);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0dXx] */
    public BaseInputPanel(Fragment fragment, InterfaceC1048240dH9 pageOwner) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(pageOwner, "pageOwner");
        this.fragment = fragment;
        this.pageOwner = pageOwner;
        this.mEditText$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 311));
        this.mIsPad = C1059240dYt.LIZ();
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
        this.contentChangeListener = new InterfaceC1055780dTJ() { // from class: X.0dXx
            @Override // X.InterfaceC1055780dTJ
            public final void LIZ(InputContent inputContent, String str, String str2) {
                this.a.inputChangeAbility.LIZ(inputContent);
            }
        };
        Fragment fragment2 = this.fragment;
        C1056400dUJ.LIZLLL(InterfaceC1049550dJG.class, this, fragment2);
        C1056400dUJ.LIZLLL(InterfaceC1036410cy4.class, this, fragment2);
        HandlerC1058330dXQ handlerC1058330dXQ = new HandlerC1058330dXQ(this);
        QmiHandler.setName2(handlerC1058330dXQ, "BaseInputPanel_<init>_mMyHandler");
        this.mMyHandler = handlerC1058330dXQ;
    }

    @Override // com.ss.android.ugc.aweme.common.keyboard.KeyBoardObserver
    public void updateSoftKeyboardState(boolean z, int i) {
        InterfaceC840750Wrm interfaceC840750Wrm;
        C1052580dO9 c1052580dO9 = new C1052580dO9("updateSoftKeyboardState", null);
        c1052580dO9.LIZLLL(Boolean.valueOf(z), "keyBoardVisible");
        c1052580dO9.LJ(Integer.valueOf(i), "keyBoardHeight");
        C1052230dNa.LIZIZ(c1052580dO9);
        HandlerC1058330dXQ handlerC1058330dXQ = this.mMyHandler;
        if (handlerC1058330dXQ != null) {
            QmiHandler.removeCallbacksAndMessages2(handlerC1058330dXQ, null);
        }
        C840730Wrk c840730Wrk = InterfaceC840750Wrm.LLZZZIL;
        Fragment fragment = this.fragment;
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

    public final void onActivityResult(int i, int i2, Intent intent) {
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
        C1052580dO9 c1052580dO9 = new C1052580dO9("openKeyboard", null);
        c1052580dO9.LIZLLL(Boolean.valueOf(z), "show");
        c1052580dO9.LIZ.put("delay", String.valueOf(Long.valueOf(j)));
        C1052230dNa.LIZIZ(c1052580dO9);
        CommentMentionEditText mEditText = getMEditText();
        if (mEditText != null) {
            TimonTransmit.android_view_View_postDelayed(mEditText, new Runnable(this) { // from class: X.0dXK
                public CallbackRunnable _d_p;
                public final /* synthetic */ BaseInputPanel b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Boolean boolValueOf;
                    Boolean boolValueOf2;
                    final BaseInputPanel baseInputPanel;
                    HandlerC1058330dXQ handlerC1058330dXQ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("BaseKeyboardPanel: openKeyboard=");
                    sb.append(z);
                    sb.append(", hasFocus=");
                    CommentMentionEditText mEditText2 = this.b.getMEditText();
                    FragmentActivity fragmentActivity = null;
                    if (mEditText2 != null) {
                        boolValueOf = Boolean.valueOf(mEditText2.hasFocus());
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    sb.append(", focusable=");
                    CommentMentionEditText mEditText3 = this.b.getMEditText();
                    if (mEditText3 != null) {
                        boolValueOf2 = Boolean.valueOf(mEditText3.isFocusable());
                    } else {
                        boolValueOf2 = null;
                    }
                    sb.append(boolValueOf2);
                    C1053000dOp.LJI(StringBuilderCache.release(sb));
                    if (z) {
                        this.b.requestEditFocus();
                        CommentMentionEditText mEditText4 = this.b.getMEditText();
                        C1055690dTA inputContext = this.b.getInputContext();
                        if (inputContext != null) {
                            fragmentActivity = inputContext.b;
                        }
                        CommentKeyboardUtils.LJFF(fragmentActivity, mEditText4);
                    } else {
                        CommentMentionEditText mEditText5 = this.b.getMEditText();
                        C1055690dTA inputContext2 = this.b.getInputContext();
                        if (inputContext2 != null) {
                            fragmentActivity = inputContext2.b;
                        }
                        CommentKeyboardUtils.LIZ(fragmentActivity, mEditText5);
                    }
                    C1055690dTA inputContext3 = this.b.getInputContext();
                    if ((inputContext3 != null && inputContext3.h == z) || (handlerC1058330dXQ = (baseInputPanel = this.b).mMyHandler) == null) {
                        return;
                    }
                    final boolean z3 = z;
                    final boolean z4 = z2;
                    handlerC1058330dXQ.postDelayed(new Runnable() { // from class: X.0dXl
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("BaseKeyboardPanel: show=");
                            sb2.append(z3);
                            sb2.append(", isFloating=");
                            sb2.append(z4);
                            C1053000dOp.LJI(StringBuilderCache.release(sb2));
                            baseInputPanel.onKeyboardVisibleStateChanged(z3, z4);
                        }
                    }, 500L);
                }
            }, j);
        }
    }
}
