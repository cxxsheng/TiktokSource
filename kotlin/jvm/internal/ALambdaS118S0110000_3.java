package kotlin.jvm.internal;

import X.C06TN;
import X.C1706706fW;
import X.C1724406iN;
import X.C18561078q;
import android.animation.ValueAnimator;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayBaseGestureWidget;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.ReplayDanmakuInputWidget;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.ReplayDanmakuSendWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.utils.MorePanelBubbleAlog;
import com.bytedance.android.livesdk.chatroom.vs_base.player.ReplayPlayManageService;
import com.bytedance.android.livesdk.microom.enhance.MicRoomAnchorFollowEnhance;
import com.bytedance.android.livesdk.microom.enhance.MicRoomRowOneFollowEnhance;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.im.ui.IMRecognizeSenseLoadingDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes34.dex */
public class ALambdaS118S0110000_3 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS118S0110000_3(ReplayBaseGestureWidget replayBaseGestureWidget, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = replayBaseGestureWidget;
        this.z1 = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS118S0110000_3 aLambdaS118S0110000_3) {
        if (!aLambdaS118S0110000_3.z1) {
            ((MicRoomAnchorFollowEnhance) aLambdaS118S0110000_3.l0).LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS118S0110000_3 aLambdaS118S0110000_3) {
        ((MicRoomRowOneFollowEnhance) aLambdaS118S0110000_3.l0).LIZIZ(aLambdaS118S0110000_3.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS118S0110000_3 aLambdaS118S0110000_3) {
        if (aLambdaS118S0110000_3.z1) {
            ((MicRoomRowOneFollowEnhance) aLambdaS118S0110000_3.l0).LIZJ(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS118S0110000_3 aLambdaS118S0110000_3) {
        ((ReplayBaseGestureWidget) aLambdaS118S0110000_3.l0).th(Boolean.valueOf(aLambdaS118S0110000_3.z1), true, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS118S0110000_3 aLambdaS118S0110000_3) {
        ReplayDanmakuInputWidget replayDanmakuInputWidget = (ReplayDanmakuInputWidget) aLambdaS118S0110000_3.l0;
        replayDanmakuInputWidget.j.getClass();
        if (aLambdaS118S0110000_3.z1) {
            C1724406iN.LJ(replayDanmakuInputWidget.dataCenter);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS118S0110000_3 aLambdaS118S0110000_3) {
        ((ReplayDanmakuSendWidget) aLambdaS118S0110000_3.l0).getClass();
        if (aLambdaS118S0110000_3.z1) {
            C1724406iN.LJ(((ReplayDanmakuSendWidget) aLambdaS118S0110000_3.l0).dataCenter);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS118S0110000_3 aLambdaS118S0110000_3) {
        C1706706fW.LIZ().e("ReplayPlayManageService", "scheduleClose afterAction");
        ((ReplayPlayManageService) aLambdaS118S0110000_3.l0).playNext(aLambdaS118S0110000_3.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS118S0110000_3 aLambdaS118S0110000_3) {
        int i;
        if (aLambdaS118S0110000_3.z1) {
            View view = (View) aLambdaS118S0110000_3.l0;
            if (C18561078q.LIZIZ()) {
                i = R.drawable.__res_0x7f0863a6;
            } else {
                i = R.drawable.__res_0x7f0863a5;
            }
            view.setBackgroundResource(i);
        } else {
            ((View) aLambdaS118S0110000_3.l0).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
        }
        MorePanelBubbleAlog.SimpleAlogArgsBuilder simpleAlogArgsBuilder = new MorePanelBubbleAlog.SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL("ButtonViewBinder");
        simpleAlogArgsBuilder.LIZJ("动效展示结束");
        MorePanelBubbleAlog.LIZ(simpleAlogArgsBuilder.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS118S0110000_3 aLambdaS118S0110000_3) {
        if (aLambdaS118S0110000_3.z1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((IMRecognizeSenseLoadingDialog) aLambdaS118S0110000_3.l0);
        } else {
            ValueAnimator valueAnimator = ((IMRecognizeSenseLoadingDialog) aLambdaS118S0110000_3.l0).loadAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            C06TN.LIZ((IMRecognizeSenseLoadingDialog) aLambdaS118S0110000_3.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS118S0110000_3(boolean z, MicRoomRowOneFollowEnhance micRoomRowOneFollowEnhance, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = micRoomRowOneFollowEnhance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS118S0110000_3(boolean z, IMRecognizeSenseLoadingDialog iMRecognizeSenseLoadingDialog, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = iMRecognizeSenseLoadingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS118S0110000_3(boolean z, View view, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS118S0110000_3(boolean z, MicRoomAnchorFollowEnhance micRoomAnchorFollowEnhance, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = micRoomAnchorFollowEnhance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS118S0110000_3(MicRoomRowOneFollowEnhance micRoomRowOneFollowEnhance, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = micRoomRowOneFollowEnhance;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS118S0110000_3(ReplayDanmakuInputWidget replayDanmakuInputWidget, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = replayDanmakuInputWidget;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS118S0110000_3(ReplayDanmakuSendWidget replayDanmakuSendWidget, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = replayDanmakuSendWidget;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS118S0110000_3(ReplayPlayManageService replayPlayManageService, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = replayPlayManageService;
        this.z1 = z;
    }
}
