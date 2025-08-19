package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.log;

import X.C07O5;
import X.C1704906fE;
import X.C2359291HGy;
import X.C274780Aj3;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes34.dex */
public final class PaidRoomTeaLogAbility$commonLogDataInject$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ String $eventName;
    public final /* synthetic */ Map<String, String> $extra;
    public final /* synthetic */ C07O5 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidRoomTeaLogAbility$commonLogDataInject$1(String str, C07O5 c07o5, Map<String, String> map) {
        super(0);
        this.$eventName = str;
        this.this$0 = c07o5;
        this.$extra = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        Long lValueOf;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        String str = this.$eventName;
        HashMap map = new HashMap();
        C07O5 c07o5 = this.this$0;
        Map<String, String> map2 = this.$extra;
        c07o5.LJFF(map);
        map.put("if_clear_mode", c07o5.LIZ());
        map.put("is_paidlive", ProfileManager.VERSION);
        Room roomLIZLLL = c07o5.LIZLLL();
        String ownerUserIdString = null;
        if (roomLIZLLL != null) {
            lValueOf = Long.valueOf(roomLIZLLL.getId());
        } else {
            lValueOf = null;
        }
        map.put("room_id", String.valueOf(lValueOf));
        Room roomLIZLLL2 = c07o5.LIZLLL();
        if (roomLIZLLL2 != null) {
            ownerUserIdString = roomLIZLLL2.getOwnerUserIdString();
        }
        map.put("anchor_id", String.valueOf(ownerUserIdString));
        Room roomLIZLLL3 = c07o5.LIZLLL();
        if (roomLIZLLL3 != null) {
            map.put("from_content_id", String.valueOf(roomLIZLLL3.getRoomId()));
            map.put("from_author_id", roomLIZLLL3.getOwnerUserIdString());
            map.put("from_content_type", "live");
        }
        C1704906fE.LJI().LJJ(c07o5.a.getPaidScopeDataProvider().getDataCenter(), map);
        map.put("scene_id", c07o5.a.getSceneEnum().name());
        for (Map.Entry<String, String> entry : c07o5.c.entrySet()) {
            if (entry.getValue().length() > 0) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        if (map2 != null) {
            map.putAll(map2);
        }
        CharSequence charSequence = (CharSequence) map.get("action_type");
        if (charSequence == null || charSequence.length() == 0) {
            map.put("action_type", "click");
        }
        map.putAll(c07o5.a.getSceneContext().f1259t);
        iLiveLoggerLIZLLL.sendLogNoPrefix(str, map, Room.class, C274780Aj3.class, LiveAdLog.class);
        return Unit.INSTANCE;
    }
}
