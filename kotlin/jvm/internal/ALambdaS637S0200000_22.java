package kotlin.jvm.internal;

import X.InterfaceC948580agP;
import com.bytedance.android.dynamic.UtilsReportKt;
import com.bytedance.android.livesdk.chatroom.room.business.gamepromote.RoomGamePromoteObserver;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes16.dex */
public class ALambdaS637S0200000_22 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS637S0200000_22(Function1 function1, Function1<? super Function1<? super String, String>, Unit> function12, InterfaceC948580agP interfaceC948580agP) {
        super(3);
        this.$t = interfaceC948580agP;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS637S0200000_22(Room room, RoomGamePromoteObserver roomGamePromoteObserver, int i) {
        super(3);
        this.$t = i;
        this.l0 = room;
        this.l1 = roomGamePromoteObserver;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS637S0200000_22 aLambdaS637S0200000_22, Object obj, Object obj2, Object obj3) {
        String cid = (String) obj;
        String cName = (String) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(cName, "cName");
        ((Function1) aLambdaS637S0200000_22.l1).invoke(new ALambdaS73S1000000_22(cid, 1));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("topic_name", cName);
        linkedHashMap.put("topic_id", cid);
        linkedHashMap.put("topic_order", Integer.valueOf(iIntValue + 1));
        UtilsReportKt.LIZIZ("livesdk_fans_selected_topic_click", linkedHashMap, (InterfaceC948580agP) aLambdaS637S0200000_22.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS637S0200000_22 r4, java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            com.bytedance.android.livesdkapi.model.BackendGeneratedData r6 = (com.bytedance.android.livesdkapi.model.BackendGeneratedData) r6
            com.bytedance.android.livesdkapi.model.BackendItem r7 = (com.bytedance.android.livesdkapi.model.BackendItem) r7
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "backend request data success.start room="
            r2.append(r0)
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            long r0 = r0.getId()
            r2.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "game-promote-backend"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            java.lang.Object r0 = r4.l1
            com.bytedance.android.livesdk.chatroom.room.business.gamepromote.RoomGamePromoteObserver r0 = (com.bytedance.android.livesdk.chatroom.room.business.gamepromote.RoomGamePromoteObserver) r0
            r0.getClass()
            com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_ARCHITECTURE_OPTIMIZE_ENDBALED r1 = com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_ARCHITECTURE_OPTIMIZE_ENDBALED.INSTANCE
            java.lang.Object r0 = r1.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = 0
            if (r0 == 0) goto L86
            boolean r0 = r5 instanceof com.bytedance.android.livesdkapi.model.GameIntroduceCardResponseV2
            if (r0 == 0) goto L43
            com.bytedance.android.livesdkapi.model.GameIntroduceCardResponseV2 r5 = (com.bytedance.android.livesdkapi.model.GameIntroduceCardResponseV2) r5
            if (r5 == 0) goto L43
            java.lang.String r3 = r5.getData()
        L43:
            java.lang.Class<com.bytedance.android.livehostapi.business.IHostGameCP> r0 = com.bytedance.android.livehostapi.business.IHostGameCP.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP r0 = (com.bytedance.android.livehostapi.business.IMiddlewareHostGameCP) r0
            if (r0 == 0) goto L77
            com.bytedance.android.livehostapi.business.depend.gamecp.IGameCpLiveService r2 = r0.getGameCpLiveService()
            if (r2 == 0) goto L77
            if (r6 == 0) goto L7d
            java.lang.Object r0 = r4.l1
            com.bytedance.android.livesdk.chatroom.room.business.gamepromote.RoomGamePromoteObserver r0 = (com.bytedance.android.livesdk.chatroom.room.business.gamepromote.RoomGamePromoteObserver) r0
            r0.getClass()
            java.lang.Object r0 = r1.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L7a
            java.lang.Class<com.bytedance.android.livesdkapi.model.GameIntroduceCardResponseV2> r0 = com.bytedance.android.livesdkapi.model.GameIntroduceCardResponseV2.class
        L6a:
            java.lang.Long r0 = r6.getTypedRoomId(r0)
            if (r0 == 0) goto L7d
            long r0 = r0.longValue()
        L74:
            r2.onCardDataRaw(r3, r0)
        L77:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7a:
            java.lang.Class<com.bytedance.android.livesdkapi.model.GameIntroduceCardResponseNew> r0 = com.bytedance.android.livesdkapi.model.GameIntroduceCardResponseNew.class
            goto L6a
        L7d:
            java.lang.Object r0 = r4.l0
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            long r0 = r0.getId()
            goto L74
        L86:
            boolean r0 = r5 instanceof com.bytedance.android.livesdkapi.model.GameIntroduceCardResponseNew
            if (r0 == 0) goto L43
            com.bytedance.android.livesdkapi.model.GameIntroduceCardResponseNew r5 = (com.bytedance.android.livesdkapi.model.GameIntroduceCardResponseNew) r5
            if (r5 == 0) goto L43
            java.lang.String r3 = r5.getData()
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS637S0200000_22.invoke$1(kotlin.jvm.internal.ALambdaS637S0200000_22, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
