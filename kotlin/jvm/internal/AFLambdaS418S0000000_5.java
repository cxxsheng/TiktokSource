package kotlin.jvm.internal;

import X.C0A3A;
import X.C0PWP;
import X.C652710PcA;
import com.bytedance.android.ec.model.promotion.ECUIPingGroup;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.soloktv.model.RecommendItem;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.livecommerce.model.ECV2InteractionData;
import com.bytedance.android.livesdk.livecommerce.model.ECV2UpdatedGroupInfo;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes51.dex */
public class AFLambdaS418S0000000_5 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(5);
    public final int $t;

    public static AFLambdaS418S0000000_5 get$arr$(int i) {
        AFLambdaS418S0000000_5 aFLambdaS418S0000000_5 = (AFLambdaS418S0000000_5) arr$.get(i);
        if (aFLambdaS418S0000000_5 != null) {
            return aFLambdaS418S0000000_5;
        }
        arr$.compareAndSet(i, null, new AFLambdaS418S0000000_5(i));
        return (AFLambdaS418S0000000_5) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS418S0000000_5(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS418S0000000_5 aFLambdaS418S0000000_5, Object obj, Object obj2) {
        List gifts = (List) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(gifts, "gifts");
        return gifts;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS418S0000000_5 aFLambdaS418S0000000_5, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Boolean) obj2).booleanValue();
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn()) {
            KtvContext.L1.getClass();
            if (!C0PWP.LJI().Fl1()) {
                ToastUtil.centerToast("检测到发热严重，建议稍后再尝试连线");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS418S0000000_5 aFLambdaS418S0000000_5, Object obj, Object obj2) {
        ArrayList arrayList;
        ECV2InteractionData interactionData = (ECV2InteractionData) obj;
        ECUIPromotion.AtmosphereTopState atmosphereHeaderState = (ECUIPromotion.AtmosphereTopState) obj2;
        Intrinsics.checkNotNullParameter(interactionData, "interactionData");
        Intrinsics.checkNotNullParameter(atmosphereHeaderState, "atmosphereHeaderState");
        atmosphereHeaderState.interactionFull = interactionData.full;
        List<ECV2InteractionData.InteractionContent> list = interactionData.contents;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C0A3A.LIZ((ECV2InteractionData.InteractionContent) it.next()));
            }
        } else {
            arrayList = null;
        }
        atmosphereHeaderState.interactionData = arrayList;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS418S0000000_5 aFLambdaS418S0000000_5, Object obj, Object obj2) {
        ECUIPingGroup groupData = (ECUIPingGroup) obj;
        ECV2UpdatedGroupInfo updateInfo = (ECV2UpdatedGroupInfo) obj2;
        Intrinsics.checkNotNullParameter(groupData, "groupData");
        Intrinsics.checkNotNullParameter(updateInfo, "updateInfo");
        groupData.setAvatarList(updateInfo.avatarList);
        groupData.setJoined(updateInfo.joined);
        groupData.setPersent(updateInfo.persent);
        groupData.setGroupSize(updateInfo.groupSize);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS418S0000000_5 aFLambdaS418S0000000_5, Object obj, Object obj2) {
        Long lValueOf;
        long jLongValue;
        String idString;
        RecommendItem item = (RecommendItem) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(item, "item");
        IBaseUser user = item.getUser();
        if (user != null) {
            lValueOf = Long.valueOf(user.getLiveRoomId());
        } else {
            lValueOf = null;
        }
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        IBaseUser user2 = item.getUser();
        if (user2 == null || (idString = user2.getIdString()) == null) {
            idString = "";
        }
        HashMap map = new HashMap();
        C652710PcA.LJJI(true, map);
        map.put("room_id", String.valueOf(jLongValue));
        map.put("anchor_id", idString);
        map.put("order_num", String.valueOf(iIntValue));
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_livepage_room_show", map, IRoom.class);
        return Unit.INSTANCE;
    }
}
