package com.ss.android.ugc.aweme.im.internal;

import X.C0FF8;
import X.C1750770vYG;
import X.C1754050vdY;
import X.C1839710xri;
import X.C1842300xvt;
import X.C1849480y7T;
import X.C1866710yZG;
import X.C194974119t;
import com.bytedance.ies.im.core.api.exp.ImSharePanelDataOpt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def.RelationFetchScene;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class RelationService implements IRelationService {
    public static volatile RelationService LIZ;

    public static RelationService LJIIIIZZ() {
        if (LIZ == null) {
            synchronized (RelationService.class) {
                if (LIZ == null) {
                    LIZ = new RelationService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IRelationService
    public final void LIZIZ() {
        RelationFetchManager.LJFF(RelationFetchManager.a, RelationFetchScene.LOADER_DIFF, false, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager$signalFromFollowLoader$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }, 6);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IRelationService
    public final C1849480y7T LJ() {
        RelationFetchManager.a.getClass();
        return RelationFetchManager.LJII();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IRelationService
    public final long LJI() {
        RelationFetchManager.a.getClass();
        return RelationFetchManager.LJI();
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IRelationService
    public final String LIZJ() {
        RelationFetchManager.a.getClass();
        String string = C1754050vdY.LJ().LIZ.getString("KEY_COMMENT_SHARE_GROUP_CHAT_IDS", "");
        if (string.length() <= 0) {
            return null;
        }
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IRelationService
    public final void LIZ(String record) {
        Intrinsics.checkNotNullParameter(record, "record");
        RelationFetchManager.a.getClass();
        C1754050vdY.LJ().LIZ.storeString("KEY_COMMENT_SHARE_GROUP_CHAT_IDS", record);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IRelationService
    public final List<Conversation> LJII(List<? extends Conversation> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return C1842300xvt.LIZ(new RelationFilterParams(0, false, 3)).LIZ(list);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IRelationService
    public final List<IMUser> LIZLLL(List<String> list) throws JSONException {
        boolean z;
        List<IMUser> listLJII;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (ImSharePanelDataOpt.LIZ()) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "RecommendDataSource-RecShare";
            userRequestParam.LIZLLL = list;
            listLJII = IMUserRepository.LJIJ(userRequestParam);
            if (list.size() != listLJII.size()) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJII, 10));
                Iterator<T> it = listLJII.iterator();
                while (it.hasNext()) {
                    arrayList.add(((IMContact) it.next()).getSecUid());
                }
                C0FF8 c0ff82 = new C0FF8();
                c0ff82.LIZ.LJ = "RecommendDataSource-RecShare-2";
                c0ff82.LIZIZ(UserRequestParam.Scene.NET);
                ArrayList arrayList2 = new ArrayList();
                for (String str : list) {
                    if (!arrayList.contains(str)) {
                        arrayList2.add(str);
                    }
                }
                UserRequestParam userRequestParam2 = c0ff82.LIZ;
                userRequestParam2.LIZLLL = arrayList2;
                IMUserRepository.LJIILLIIL(userRequestParam2, null);
            }
        } else {
            C194974119t.LJIILLIIL().getClass();
            listLJII = C194974119t.LJII("getShareRecList", null, list);
            Intrinsics.checkNotNull(listLJII);
        }
        int size = list.size();
        int size2 = list.size() - listLJII.size();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("total_count", size);
        jSONObject.put("not_exist_count", size2);
        C1866710yZG.LJI("third_share_user_not_exist", jSONObject);
        IMModuleTag iMModuleTag = IMModuleTag.SHARE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zhengbin-test Rec getShareRecList cost=");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listLJII) {
            if (!C1839710xri.LJFF((IMContact) obj)) {
                arrayList3.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
    }

    @Override // com.ss.android.ugc.aweme.im.internal.IRelationService
    public final void LJFF(String source, List list, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        C1750770vYG.LIZLLL(source, list, z);
    }
}
