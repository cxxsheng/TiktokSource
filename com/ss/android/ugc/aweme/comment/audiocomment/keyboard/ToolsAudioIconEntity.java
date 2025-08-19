package com.ss.android.ugc.aweme.comment.audiocomment.keyboard;

import X.C0O3W;
import X.C0X0P;
import X.C0XNL;
import X.C1036370cy0;
import X.C1041840d6p;
import X.C1041850d6q;
import X.C1044620dBJ;
import X.C1048990dIM;
import X.C1053160dP5;
import X.C1055690dTA;
import X.C1059240dYt;
import X.C1063490dfk;
import X.C1068710doA;
import X.InterfaceC1049550dJG;
import X.InterfaceC1058400dXX;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManagerExtKt;
import com.ss.android.ugc.aweme.comment.experiment.CommentAudioProductionExp;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.lottery.LotteryManager;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotPageGroupData;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotPageInputGroupData;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ToolsAudioIconEntity extends C0X0P {
    @Override // X.C0X0Q
    public final int LIZIZ() {
        return R.drawable.__res_0x7f082da7;
    }

    @Override // X.C0X0Q
    public final View LIZJ(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return null;
    }

    @Override // X.C0X0Q
    public final String LIZ() {
        return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110932);
    }

    public static void LJIIIIZZ(C1055690dTA c1055690dTA) {
        if (c1055690dTA.f2865t && c1055690dTA.f2854m) {
            InterfaceC1058400dXX.D1.getClass();
            InterfaceC1058400dXX interfaceC1058400dXXLIZ = C1048990dIM.LIZ(c1055690dTA);
            if (interfaceC1058400dXXLIZ != null) {
                interfaceC1058400dXXLIZ.ue0();
            }
        }
        C1053160dP5.LIZ(c1055690dTA.e, Boolean.valueOf(c1055690dTA.f2865t));
        if (!c1055690dTA.h && c1055690dTA.f2865t && !c1055690dTA.i && !c1055690dTA.k && !LotteryManager.LIZLLL && !c1055690dTA.LJII()) {
            InterfaceC1049550dJG.LLZLLIL.getClass();
            InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(c1055690dTA);
            if (interfaceC1049550dJGLIZ != null) {
                interfaceC1049550dJGLIZ.openKeyboard(true, 0L, true);
            }
        }
    }

    @Override // X.C0X0P
    public final boolean LJ(C1055690dTA inputContext) {
        InputFunctionConfig inputFunctionConfig;
        Object obj;
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        if (!C1059240dYt.LIZ() && !C1068710doA.LIZIZ() && ((Boolean) CommentAudioProductionExp.LIZ.getValue()).booleanValue() && ((inputFunctionConfig = inputContext.A) == null || !inputFunctionConfig.isAudioCommentDisabled())) {
            CommentRoot<?> commentRoot = inputContext.d;
            Object obj2 = null;
            if (commentRoot != null) {
                obj = commentRoot.LIZJ;
            } else {
                obj = null;
            }
            if (!(obj instanceof HotSpotPageGroupData)) {
                if (commentRoot != null) {
                    obj2 = commentRoot.LIZJ;
                }
                if (!(obj2 instanceof HotSpotPageInputGroupData)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.C0X0P
    public final View LIZLLL(View rootView, final C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        View viewLIZLLL = super.LIZLLL(rootView, inputContext);
        if (viewLIZLLL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZLLL, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.comment.audiocomment.keyboard.ToolsAudioIconEntity$initIfViewNull$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ToolsAudioIconEntity$initIfViewNull$1$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ToolsAudioIconEntity$initIfViewNull$1$1 toolsAudioIconEntity$initIfViewNull$1$1, View view) {
                    InputContent inputContentLJI = inputContext.LJI();
                    if (inputContentLJI != null && inputContentLJI.LIZIZ()) {
                        C1055690dTA c1055690dTA = inputContext;
                        CommentInputManagerExtKt.LJI(c1055690dTA, true, false, "click_audio", null, new ALambdaS549S0200000_24(c1055690dTA, this, 19));
                    } else {
                        ToolsAudioIconEntity toolsAudioIconEntity = this;
                        C1055690dTA c1055690dTA2 = inputContext;
                        toolsAudioIconEntity.getClass();
                        ToolsAudioIconEntity.LJIIIIZZ(c1055690dTA2);
                        C1055690dTA c1055690dTA3 = inputContext;
                        C1063490dfk.LJFF(c1055690dTA3.d, c1055690dTA3.q);
                    }
                    String simpleName = null;
                    C1041840d6p.LIZ(new C1041850d6q("input_audio_tap", C0O3W.LIZIZ(inputContext.e), inputContext.d, null, false, 120), null);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(toolsAudioIconEntity$initIfViewNull$1$1.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.aud5.ke.ToolsAudioIconEntity$initIfViewNull$1$1", "com_ss_android_ugc_aweme_comment_audiocomment_keyboard_ToolsAudioIconEntity$initIfViewNull$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            viewLIZLLL.setVisibility(0);
        }
        return viewLIZLLL;
    }
}
