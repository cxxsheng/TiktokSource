package kotlin.jvm.internal;

import X.C1919610zwa;
import X.C2335121GLz;
import X.C784260Uir;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.CacheManager;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.PagedCacheManager;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import io.reactivex.Single;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ALambdaS0S2501000_51 extends Lambda implements Function1 {
    public final int $t;
    public int i7;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S2501000_51 aLambdaS0S2501000_51, Object obj) {
        String idStr;
        String ownerUserIdString;
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo;
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo2;
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((CacheManager) aLambdaS0S2501000_51.l6).LJIIL(aLambdaS0S2501000_51.s1) && !((CacheManager) aLambdaS0S2501000_51.l6).LJI()) {
            ((CacheManager) aLambdaS0S2501000_51.l6).LJIIIIZZ = true;
            GoodsShelvesRepository.Companion companion = GoodsShelvesRepository.LJIIL;
            String str = aLambdaS0S2501000_51.s0;
            if (str == null) {
                str = "0";
            }
            String strValueOf = String.valueOf(aLambdaS0S2501000_51.i7);
            C2335121GLz c2335121GLz = (C2335121GLz) aLambdaS0S2501000_51.l3;
            if (c2335121GLz == null || (liveLocalLifeRoomInfo2 = c2335121GLz.LIZIZ) == null || (idStr = liveLocalLifeRoomInfo2.getRoomId()) == null) {
                Room room = (Room) aLambdaS0S2501000_51.l2;
                if (room != null) {
                    idStr = room.getIdStr();
                } else {
                    idStr = null;
                }
            }
            C2335121GLz c2335121GLz2 = (C2335121GLz) aLambdaS0S2501000_51.l3;
            if (c2335121GLz2 == null || (liveLocalLifeRoomInfo = c2335121GLz2.LIZIZ) == null || (ownerUserIdString = liveLocalLifeRoomInfo.getAnchorId()) == null) {
                Room room2 = (Room) aLambdaS0S2501000_51.l2;
                if (room2 != null) {
                    ownerUserIdString = room2.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
            }
            return companion.getLiveGoodsShelveListPrefetch(str, strValueOf, idStr, ownerUserIdString, null, null, null, null, null, (Map) aLambdaS0S2501000_51.l5, (Map) aLambdaS0S2501000_51.l4);
        }
        return Single.never();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S2501000_51 aLambdaS0S2501000_51, Object obj) {
        String idStr;
        String ownerUserIdString;
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo;
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo2;
        Long it = (Long) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((PagedCacheManager) aLambdaS0S2501000_51.l6).LJIIL(aLambdaS0S2501000_51.s1) && !((PagedCacheManager) aLambdaS0S2501000_51.l6).LJI()) {
            ((PagedCacheManager) aLambdaS0S2501000_51.l6).LJIIL = true;
            GoodsShelvesRepository.Companion companion = GoodsShelvesRepository.LJIIL;
            String str = aLambdaS0S2501000_51.s0;
            if (str == null) {
                str = "0";
            }
            String strValueOf = String.valueOf(aLambdaS0S2501000_51.i7);
            C2335121GLz c2335121GLz = (C2335121GLz) aLambdaS0S2501000_51.l3;
            if (c2335121GLz == null || (liveLocalLifeRoomInfo2 = c2335121GLz.LIZIZ) == null || (idStr = liveLocalLifeRoomInfo2.getRoomId()) == null) {
                Room room = (Room) aLambdaS0S2501000_51.l2;
                if (room != null) {
                    idStr = room.getIdStr();
                } else {
                    idStr = null;
                }
            }
            C2335121GLz c2335121GLz2 = (C2335121GLz) aLambdaS0S2501000_51.l3;
            if (c2335121GLz2 == null || (liveLocalLifeRoomInfo = c2335121GLz2.LIZIZ) == null || (ownerUserIdString = liveLocalLifeRoomInfo.getAnchorId()) == null) {
                Room room2 = (Room) aLambdaS0S2501000_51.l2;
                if (room2 != null) {
                    ownerUserIdString = room2.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
            }
            return companion.getLiveGoodsShelveListPrefetch(str, strValueOf, idStr, ownerUserIdString, 0, Integer.valueOf(C1919610zwa.LIZ().LIZIZ()), Integer.valueOf(ShelfDefaultTabManager.LIZIZ()), Integer.valueOf(ShelfDefaultTabManager.LIZIZ()), Integer.valueOf(C784260Uir.LIZ()), (Map) aLambdaS0S2501000_51.l5, (Map) aLambdaS0S2501000_51.l4);
        }
        return Single.never();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S2501000_51(PagedCacheManager pagedCacheManager, PagedCacheManager pagedCacheManager2, String str, String str2, int i, C2335121GLz c2335121GLz, Room room, Map<String, String> map, Map<String, String> map2) {
        super(1);
        this.$t = map2;
        this.l6 = pagedCacheManager;
        this.s1 = pagedCacheManager2;
        this.s0 = str;
        this.i7 = str2;
        this.l3 = i;
        this.l2 = c2335121GLz;
        this.l5 = room;
        this.l4 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S2501000_51(CacheManager cacheManager, CacheManager cacheManager2, String str, String str2, int i, C2335121GLz c2335121GLz, Room room, Map<String, String> map, Map<String, String> map2) {
        super(1);
        this.$t = map2;
        this.l6 = cacheManager;
        this.s1 = cacheManager2;
        this.s0 = str;
        this.i7 = str2;
        this.l3 = i;
        this.l2 = c2335121GLz;
        this.l5 = room;
        this.l4 = map;
    }
}
