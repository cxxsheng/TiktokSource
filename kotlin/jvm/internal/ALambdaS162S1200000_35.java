package kotlin.jvm.internal;

import X.C0JRY;
import X.C1795060whh;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Bundle;
import android.view.View;
import com.bytedance.bdp.app.miniapp.se.business.calendar.CalendarServiceImpl;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.SimpleOperateListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaClipboardService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.result.BpeaBaseOperateResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.event.LynxCustomEvent;
import com.minigame.merge.miniapp.ad.manager.ProtectNewUserForAd;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.lynx.LynxMiniGameViewNGStatusListener;
import com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerPluginEvent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class ALambdaS162S1200000_35 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS162S1200000_35 aLambdaS162S1200000_35) {
        ((CalendarServiceImpl) aLambdaS162S1200000_35.l2).realDeleteCalendarEventV2(aLambdaS162S1200000_35.s0, (CalendarResultCallback) aLambdaS162S1200000_35.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS162S1200000_35 aLambdaS162S1200000_35) {
        ((LynxMiniGameViewNGStatusListener) aLambdaS162S1200000_35.l2).LIZ.getLynxContext().getEventEmitter().sendCustomEvent(new LynxCustomEvent(((LynxMiniGameViewNGStatusListener) aLambdaS162S1200000_35.l2).LIZ.getSign(), aLambdaS162S1200000_35.s0, (Map) aLambdaS162S1200000_35.l1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS162S1200000_35 aLambdaS162S1200000_35) {
        Bundle bundle = new Bundle();
        C1795060whh c1795060whh = (C1795060whh) aLambdaS162S1200000_35.l2;
        String str = aLambdaS162S1200000_35.s0;
        Boolean bool = c1795060whh.LIZLLL;
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        Intrinsics.checkNotNullExpressionValue(bool, "paramParser.enable?:false");
        bundle.putBoolean("enable", bool.booleanValue());
        bundle.putString(MiPushMessage.KEY_CONTENT, str);
        bundle.putString("color", c1795060whh.LIZJ);
        ((BaseLivePlayer) ((View) aLambdaS162S1200000_35.l1)).notifyPluginEvent(new LivePlayerPluginEvent(703, bundle));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS162S1200000_35 aLambdaS162S1200000_35) {
        try {
            Object systemService = ((BdpAppContext) aLambdaS162S1200000_35.l1).getApplicationContext().getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            String str = aLambdaS162S1200000_35.s0;
            ClipData clip = ClipData.newPlainText(str, str);
            BdpBpeaClipboardService bdpBpeaClipboardService = (BdpBpeaClipboardService) BdpManager.getInst().getService(BdpBpeaClipboardService.class);
            Intrinsics.checkNotNullExpressionValue(clip, "clip");
            BpeaBaseOperateResult primaryClip = bdpBpeaClipboardService.setPrimaryClip((ClipboardManager) systemService, clip, "bpea-miniapp_clipboard_data_setPrimaryClip");
            if (!primaryClip.isSccuess()) {
                ((SimpleOperateListener) aLambdaS162S1200000_35.l2).onCompleted(BaseOperateResult.Companion.createInternalError(primaryClip.getErrMsg()));
            } else {
                ((SimpleOperateListener) aLambdaS162S1200000_35.l2).onCompleted(BaseOperateResult.Companion.createOK());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.app.se.pro12.dev.DeviceServiceCn$mClipboardManager$1$setClipboardData$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ((SimpleOperateListener) aLambdaS162S1200000_35.l2).onCompleted(BaseOperateResult.Companion.createNativeException(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS162S1200000_35 aLambdaS162S1200000_35) {
        ProtectNewUserForAd protectNewUserForAd = (ProtectNewUserForAd) aLambdaS162S1200000_35.l2;
        String str = aLambdaS162S1200000_35.s0;
        protectNewUserForAd.getClass();
        if (!C0JRY.LIZ().contains(ProtectNewUserForAd.LIZIZ(str))) {
            ((BdpAppContext) aLambdaS162S1200000_35.l1).addLifeObserver(((ProtectNewUserForAd) aLambdaS162S1200000_35.l2).LIZJ);
            ((ProtectNewUserForAd) aLambdaS162S1200000_35.l2).LIZ(aLambdaS162S1200000_35.s0, false);
        } else {
            ProtectNewUserForAd protectNewUserForAd2 = (ProtectNewUserForAd) aLambdaS162S1200000_35.l2;
            String str2 = aLambdaS162S1200000_35.s0;
            protectNewUserForAd2.getClass();
            if (ProtectNewUserForAd.LIZLLL(str2)) {
                ((BdpAppContext) aLambdaS162S1200000_35.l1).addLifeObserver(((ProtectNewUserForAd) aLambdaS162S1200000_35.l2).LIZJ);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1200000_35(BdpAppContext bdpAppContext, String str, SimpleOperateListener simpleOperateListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = bdpAppContext;
        this.s0 = str;
        this.l2 = simpleOperateListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1200000_35(CalendarServiceImpl calendarServiceImpl, String str, CalendarResultCallback calendarResultCallback, int i) {
        super(0);
        this.$t = i;
        this.l2 = calendarServiceImpl;
        this.s0 = str;
        this.l1 = calendarResultCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1200000_35(View view, C1795060whh c1795060whh, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l2 = c1795060whh;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS162S1200000_35(ProtectNewUserForAd protectNewUserForAd, String str, BdpAppContext bdpAppContext, int i) {
        super(0);
        this.$t = i;
        this.l2 = protectNewUserForAd;
        this.s0 = str;
        this.l1 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS162S1200000_35(LynxMiniGameViewNGStatusListener lynxMiniGameViewNGStatusListener, LynxMiniGameViewNGStatusListener lynxMiniGameViewNGStatusListener2, String str, Map<String, Object> map) {
        super(0);
        this.$t = map;
        this.l2 = lynxMiniGameViewNGStatusListener;
        this.s0 = lynxMiniGameViewNGStatusListener2;
        this.l1 = str;
    }
}
