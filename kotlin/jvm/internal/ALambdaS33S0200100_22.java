package kotlin.jvm.internal;

import X.C941030aUE;
import X.C950140aiv;
import X.C950360ajH;
import android.os.Bundle;
import com.bytedance.android.live.v2.Bridge;
import com.bytedance.android.live.v2.Bridge$getStringDataCache$1;
import com.bytedance.android.live.v2.StrategyDataModel;
import com.bytedance.android.livesdk.chatroom.room.SchemaStreamRequestManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.rts.foundation.Promise;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2FeedAvatarPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes16.dex */
public class ALambdaS33S0200100_22 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S0200100_22 aLambdaS33S0200100_22, Object obj) {
        Room room;
        C941030aUE c941030aUE = (C941030aUE) obj;
        ((SchemaStreamRequestManager) aLambdaS33S0200100_22.l1).LJII = System.currentTimeMillis() - ((SchemaStreamRequestManager) aLambdaS33S0200100_22.l1).LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request success time cost = ");
        sb.append(((SchemaStreamRequestManager) aLambdaS33S0200100_22.l1).LJII);
        SchemaStreamRequestManager.LIZ(StringBuilderCache.release(sb));
        if (c941030aUE != null && (room = (Room) c941030aUE.data) != null) {
            SchemaStreamRequestManager.LIZIZ((SchemaStreamRequestManager) aLambdaS33S0200100_22.l1, aLambdaS33S0200100_22.j2, (Bundle) aLambdaS33S0200100_22.l0, room);
        } else {
            ((SchemaStreamRequestManager) aLambdaS33S0200100_22.l1).LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS33S0200100_22 aLambdaS33S0200100_22, Object obj) {
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        Story2FeedAvatarPresenter story2FeedAvatarPresenter = (Story2FeedAvatarPresenter) aLambdaS33S0200100_22.l1;
        Map map2 = (Map) map.get(Integer.valueOf(story2FeedAvatarPresenter.a0(story2FeedAvatarPresenter.j, story2FeedAvatarPresenter.h)));
        if (map2 != null) {
            long j = aLambdaS33S0200100_22.j2;
            Story2FeedAvatarPresenter story2FeedAvatarPresenter2 = (Story2FeedAvatarPresenter) aLambdaS33S0200100_22.l1;
            User user = (User) aLambdaS33S0200100_22.l0;
            UserLiveStatus userLiveStatus = (UserLiveStatus) map2.get(Long.valueOf(j));
            if (userLiveStatus == null) {
                userLiveStatus = new UserLiveStatus();
                userLiveStatus.setRoomId(0L);
                userLiveStatus.setLiveStatus(0);
            }
            Aweme aweme = story2FeedAvatarPresenter2.j;
            if (aweme != null && !aweme.isLive()) {
                story2FeedAvatarPresenter2.c0(userLiveStatus, user);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S0200100_22 aLambdaS33S0200100_22, Object obj) {
        String str;
        Map mapAsMutableMap;
        String str2 = (String) obj;
        if (str2 != null && str2.length() > 0) {
            Object objLIZ = C950140aiv.LIZ(C950140aiv.LIZJ(str2), "data");
            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            Map mapAsMutableMap2 = TypeIntrinsics.asMutableMap(objLIZ);
            String str3 = "";
            if (!C950140aiv.LIZIZ("id", mapAsMutableMap2)) {
                str = "";
            } else {
                Object objLIZ2 = C950140aiv.LIZ(mapAsMutableMap2, "id");
                Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.String");
                str = (String) objLIZ2;
            }
            if (C950140aiv.LIZIZ("strategy_hash", mapAsMutableMap2)) {
                Intrinsics.checkNotNull(C950140aiv.LIZ(mapAsMutableMap2, "strategy_hash"), "null cannot be cast to non-null type kotlin.String");
            }
            ArrayList arrayList = null;
            if (C950140aiv.LIZIZ("ab_info", mapAsMutableMap2)) {
                Object objLIZ3 = C950140aiv.LIZ(mapAsMutableMap2, "ab_info");
                Intrinsics.checkNotNull(objLIZ3, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                mapAsMutableMap = TypeIntrinsics.asMutableMap(objLIZ3);
            } else {
                mapAsMutableMap = null;
            }
            if (C950140aiv.LIZIZ("combine", mapAsMutableMap2)) {
                Object objLIZ4 = C950140aiv.LIZ(mapAsMutableMap2, "combine");
                Intrinsics.checkNotNull(objLIZ4, "null cannot be cast to non-null type java.util.ArrayList<kotlin.collections.MutableMap<kotlin.String, kotlin.Any>>");
                arrayList = (ArrayList) objLIZ4;
            }
            StrategyDataModel strategyDataModel = new StrategyDataModel(str, mapAsMutableMap, arrayList);
            Map map = (Map) aLambdaS33S0200100_22.l1;
            if (str != null) {
                Intrinsics.checkNotNull(str);
                str3 = str;
            }
            C950360ajH.LJ(map, "strategy_id", str3);
            Map map2 = (Map) aLambdaS33S0200100_22.l1;
            Boolean bool = Boolean.TRUE;
            C950360ajH.LJ(map2, "init_by_cache", bool);
            C950360ajH.LJ((Map) aLambdaS33S0200100_22.l1, "local_load_time", Long.valueOf(System.currentTimeMillis() - aLambdaS33S0200100_22.j2));
            ((Function3) aLambdaS33S0200100_22.l0).invoke(strategyDataModel, bool, (Map) aLambdaS33S0200100_22.l1);
        }
        return new Promise(new Bridge$getStringDataCache$1(Bridge.LIZIZ, "k_strategy_hash_key"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS33S0200100_22) (LINE:67239943) kotlin.jvm.internal.ALambdaS33S0200100_22.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS33S0200100_22(Map map, Map<String, Object> map2, long j, Function3<? super StrategyDataModel, ? super Boolean, ? super Map<String, Object>, Unit> function3) {
        Object obj;
        super(1);
        this.$t = function3;
        this.l1 = map;
        this.j2 = map2;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0200100_22(SchemaStreamRequestManager schemaStreamRequestManager, long j, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = schemaStreamRequestManager;
        this.j2 = j;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0200100_22(Story2FeedAvatarPresenter story2FeedAvatarPresenter, long j, User user, int i) {
        super(1);
        this.$t = i;
        this.l1 = story2FeedAvatarPresenter;
        this.j2 = j;
        this.l0 = user;
    }
}
