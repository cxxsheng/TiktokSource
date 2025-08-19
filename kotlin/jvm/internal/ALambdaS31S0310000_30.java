package kotlin.jvm.internal;

import X.C07OV;
import X.C07RS;
import X.C07RT;
import X.C1463590o54;
import X.C1473370oKq;
import X.C2359291HGy;
import X.C289910BHu;
import X.InterfaceC1485280oe3;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfInfoService;
import com.bytedance.android.live.openplatform.impl.miniappcommon.api.response.GetShelfInfoResponse;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.setting.RecordReplayHighlightsSetting;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public class ALambdaS31S0310000_30 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S0310000_30 aLambdaS31S0310000_30, Object obj) {
        GetShelfInfoResponse response = (GetShelfInfoResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        C1473370oKq.LIZIZ(PerformanceScene.SHELF_REQUEST).LIZIZ();
        AudienceShelfInfoService audienceShelfInfoService = (AudienceShelfInfoService) aLambdaS31S0310000_30.l2;
        boolean z = aLambdaS31S0310000_30.z3;
        audienceShelfInfoService.LJIIIZ(z, response, new ALambdaS54S0210000_30(audienceShelfInfoService, (AudienceShelfInfoService) z, (boolean) aLambdaS31S0310000_30.l0, (Function0<Unit>) 15), (Function1) aLambdaS31S0310000_30.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S0310000_30 aLambdaS31S0310000_30, Object obj) {
        String currentUserIdStr;
        Object obj2;
        Object obj3;
        String idStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        C1463590o54 it = (C1463590o54) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C07RS.LIZ((RecordReplayHighlightsSetting) aLambdaS31S0310000_30.l2, (C07RT) aLambdaS31S0310000_30.l0, aLambdaS31S0310000_30.z3);
        if (aLambdaS31S0310000_30.z3) {
            ToastUtil.centerToast(R.string.__res_0x7f11a388);
        }
        String str = "on";
        String str2 = "open";
        if (C07OV.LIZ.getValue().booleanValue()) {
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            HashMap map = new HashMap();
            boolean z = aLambdaS31S0310000_30.z3;
            Room room = (Room) aLambdaS31S0310000_30.l1;
            if (z) {
                obj2 = "open";
            } else {
                obj2 = "close";
            }
            map.put("is_open", obj2);
            map.put("request_page", "live_room");
            map.put("live_status_type", "live_on");
            if (z) {
                obj3 = "on";
            } else {
                obj3 = "off";
            }
            map.put("to_status", obj3);
            map.put("anchor_id", String.valueOf(currentUserIdStr));
            if (room != null) {
                idStr = room.getIdStr();
            } else {
                idStr = null;
            }
            map.put("room_id", String.valueOf(idStr));
            iLiveLoggerLIZLLL.sendLog("livesdk_live_record_status", map, Room.class);
        }
        RecordReplayHighlightsSetting recordReplayHighlightsSetting = (RecordReplayHighlightsSetting) aLambdaS31S0310000_30.l2;
        Pair[] pairArr = new Pair[4];
        if (!aLambdaS31S0310000_30.z3) {
            str2 = "close";
        }
        pairArr[0] = TuplesKt.to("is_open", str2);
        pairArr[1] = TuplesKt.to("request_page", "live_room");
        pairArr[2] = TuplesKt.to("live_status_type", "live_on");
        if (!aLambdaS31S0310000_30.z3) {
            str = "off";
        }
        pairArr[3] = TuplesKt.to("to_status", str);
        recordReplayHighlightsSetting.LIZIZ(MapsKt__MapsKt.mapOf(pairArr));
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GEN_PLAY_OPEN;
        Boolean boolValueOf = Boolean.valueOf(it.a);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_PLAY_AUTO_PUBLISH;
        Boolean boolValueOf2 = Boolean.valueOf(it.b);
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, boolValueOf2);
        PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_COMMERCE_REPLAY_SWITCH_ENABLE;
        Boolean boolValueOf3 = Boolean.valueOf(it.d);
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, boolValueOf3);
        PluginProperty<Boolean> pluginProperty4 = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_IS_OPEN;
        Boolean boolValueOf4 = Boolean.valueOf(it.f);
        pluginProperty4.getClass();
        C289910BHu.LJ(pluginProperty4, boolValueOf4);
        if (((RecordReplayHighlightsSetting) aLambdaS31S0310000_30.l2).f6368t && !it.a) {
            C289910BHu.LJ(pluginProperty2, Boolean.valueOf(it.b));
            PluginProperty<Boolean> pluginProperty5 = LivePluginProperties.LIVE_PLAY_AUTO_SYNC_TO_XT;
            Boolean boolValueOf5 = Boolean.valueOf(it.c);
            pluginProperty5.getClass();
            C289910BHu.LJ(pluginProperty5, boolValueOf5);
            ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
            HashMap map2 = new HashMap();
            map2.put("action_type", "0");
            map2.put("event_page", "live_take_page");
            map2.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            iLiveLoggerLIZLLL2.sendLog("livesdk_live_replay_is_auto_publish", map2, new Object[0]);
        }
        ((RecordReplayHighlightsSetting) aLambdaS31S0310000_30.l2).s.refreshSettingItems();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS31S0310000_30(AudienceShelfInfoService audienceShelfInfoService, AudienceShelfInfoService audienceShelfInfoService2, boolean z, Function1<? super String, Unit> function1, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = audienceShelfInfoService;
        this.z3 = audienceShelfInfoService2;
        this.l1 = z;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0310000_30(RecordReplayHighlightsSetting recordReplayHighlightsSetting, C07RT c07rt, boolean z, Room room, int i) {
        super(1);
        this.$t = i;
        this.l2 = recordReplayHighlightsSetting;
        this.l0 = c07rt;
        this.z3 = z;
        this.l1 = room;
    }
}
