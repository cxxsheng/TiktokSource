package kotlin.jvm.internal;

import X.C0Q6W;
import X.C12M5;
import X.C274780Aj3;
import X.C309360Bxj;
import X.C312290C5w;
import X.C312360C6d;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomAnchorWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.anchor.RealTimeChorusAnchorWidget;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ALambdaS0S1103100_6 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public int i3;
    public int i4;
    public long j5;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1103100_6 aLambdaS0S1103100_6, Object obj) throws JSONException {
        int i;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        C12M5 c12m5 = (C12M5) obj;
        ((KtvRoomAnchorWidget) aLambdaS0S1103100_6.l1).V1 = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i2 = aLambdaS0S1103100_6.i2;
        int i3 = aLambdaS0S1103100_6.i3;
        long j = aLambdaS0S1103100_6.j5;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLLL(i2, i3, 0, j, c12m5);
        HashMap map = new HashMap();
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJI((KtvRoomAnchorWidget) aLambdaS0S1103100_6.l1).LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            i = c312290C5wLJJIII.LIZIZ;
        } else {
            i = 0;
        }
        int i4 = aLambdaS0S1103100_6.i2;
        if (i4 != 5) {
            if (i4 == 9) {
                if (i == 61) {
                    map.put("before_function", "chorus");
                } else {
                    map.put("before_function", "sing_room");
                }
            }
        } else {
            map.put("before_function", "chat_room");
        }
        int i5 = aLambdaS0S1103100_6.i3;
        if (i5 != 5) {
            if (i5 == 9) {
                if (aLambdaS0S1103100_6.i4 == 61) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a1c1);
                    map.put("interact_function", "chorus");
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11a1c2);
                    map.put("interact_function", "sing_room");
                }
                MiddlewareLiveLogger.inst().sendLog("anchor_ktv_open_success", MapsKt__MapsKt.emptyMap(), IRoom.class, C274780Aj3.class);
            }
        } else {
            if (aLambdaS0S1103100_6.i2 != i5) {
                ToastUtil.centerToast(R.string.__res_0x7f11a1c0);
            }
            map.put("interact_function", "chat_room");
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(TalkRoomLogUtils.LJFF)) {
            String str = TalkRoomLogUtils.LJFF;
            Intrinsics.checkNotNull(str);
            map.put("request_page", str);
        } else {
            map.put("request_page", "link_icon");
        }
        MiddlewareLiveLogger.inst().sendLog("anchor_switch_room_type", map, IRoom.class, C274780Aj3.class);
        TalkRoomLogUtils.LJFF = null;
        if (C0Q6W.LJLJLLL()) {
            String strLJFF = TalkRoomLogUtils.LJFF();
            Intrinsics.checkNotNullParameter(strLJFF, "<set-?>");
            TalkRoomLogUtils.LJIIJ = strLJFF;
            C312360C6d.LJ((ISwitchSceneResponse) c12m5.LIZJ, c12m5.logId);
        }
        ((KtvRoomAnchorWidget) aLambdaS0S1103100_6.l1).B4((ISwitchSceneResponse) c12m5.LIZJ, "switchSceneApi", "switch_scene response");
        TalkRoomLogUtils.LJJJJL(aLambdaS0S1103100_6.i2, ((ISwitchSceneResponse) c12m5.LIZJ).getTotalApply(), ((ISwitchSceneResponse) c12m5.LIZJ).getTotalLinked());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1103100_6 aLambdaS0S1103100_6, Object obj) throws JSONException {
        int i;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        C12M5 c12m5 = (C12M5) obj;
        ((RealTimeChorusAnchorWidget) aLambdaS0S1103100_6.l1).b2 = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i2 = aLambdaS0S1103100_6.i2;
        int i3 = aLambdaS0S1103100_6.i3;
        long j = aLambdaS0S1103100_6.j5;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLLL(i2, i3, 0, j, c12m5);
        HashMap map = new HashMap();
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJI((RealTimeChorusAnchorWidget) aLambdaS0S1103100_6.l1).LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            i = c312290C5wLJJIII.LIZIZ;
        } else {
            i = 0;
        }
        int i4 = aLambdaS0S1103100_6.i2;
        if (i4 != 5) {
            if (i4 == 9) {
                if (i == 61) {
                    map.put("before_function", "chorus");
                } else {
                    map.put("before_function", "sing_room");
                }
            }
        } else {
            map.put("before_function", "chat_room");
        }
        int i5 = aLambdaS0S1103100_6.i3;
        if (i5 != 5) {
            if (i5 == 9) {
                if (aLambdaS0S1103100_6.i4 == 61) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a1c1);
                    map.put("interact_function", "chorus");
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11a1c2);
                    map.put("interact_function", "sing_room");
                }
                MiddlewareLiveLogger.inst().sendLog("anchor_ktv_open_success", MapsKt__MapsKt.emptyMap(), IRoom.class, C274780Aj3.class);
            }
        } else {
            if (aLambdaS0S1103100_6.i2 != i5) {
                ToastUtil.centerToast(R.string.__res_0x7f11a1c0);
            }
            map.put("interact_function", "chat_room");
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(TalkRoomLogUtils.LJFF)) {
            String str = TalkRoomLogUtils.LJFF;
            Intrinsics.checkNotNull(str);
            map.put("request_page", str);
        } else {
            map.put("request_page", "link_icon");
        }
        MiddlewareLiveLogger.inst().sendLog("anchor_switch_room_type", map, IRoom.class, C274780Aj3.class);
        TalkRoomLogUtils.LJFF = null;
        if (C0Q6W.LJLJLLL()) {
            String strLJFF = TalkRoomLogUtils.LJFF();
            Intrinsics.checkNotNullParameter(strLJFF, "<set-?>");
            TalkRoomLogUtils.LJIIJ = strLJFF;
            C312360C6d.LJ((ISwitchSceneResponse) c12m5.LIZJ, c12m5.logId);
        }
        ((RealTimeChorusAnchorWidget) aLambdaS0S1103100_6.l1).B4((ISwitchSceneResponse) c12m5.LIZJ, "switchSceneApi", "switch_scene response");
        TalkRoomLogUtils.LJJJJL(aLambdaS0S1103100_6.i2, ((ISwitchSceneResponse) c12m5.LIZJ).getTotalApply(), ((ISwitchSceneResponse) c12m5.LIZJ).getTotalLinked());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1103100_6(RealTimeChorusAnchorWidget realTimeChorusAnchorWidget, int i, int i2, String str, long j, int i3, int i4) {
        super(1);
        this.$t = i4;
        this.l1 = realTimeChorusAnchorWidget;
        this.i2 = i;
        this.i3 = i2;
        this.s0 = str;
        this.j5 = j;
        this.i4 = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1103100_6(KtvRoomAnchorWidget ktvRoomAnchorWidget, int i, int i2, String str, long j, int i3, int i4) {
        super(1);
        this.$t = i4;
        this.l1 = ktvRoomAnchorWidget;
        this.i2 = i;
        this.i3 = i2;
        this.s0 = str;
        this.j5 = j;
        this.i4 = i3;
    }
}
