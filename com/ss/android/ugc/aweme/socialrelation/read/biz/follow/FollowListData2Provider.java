package com.ss.android.ugc.aweme.socialrelation.read.biz.follow;

import X.AbstractC381960ErX;
import X.C377460EkH;
import X.C377770Ekm;
import X.C377860Ekv;
import X.C378090ElI;
import X.C378170ElQ;
import X.C378290Elc;
import X.C381860ErN;
import X.C381870ErO;
import X.C381900ErR;
import X.C381980ErZ;
import X.C382340Es9;
import X.C382740Esn;
import X.InterfaceC383120EtP;
import Y.AFunctionS442S0100000_8;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.localize.biz.follow.LocalizeFollowEntity;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity;
import com.ss.android.ugc.aweme.localize.extension.LocalizeExtensionsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialrelation.read.biz.friend.SRFriendListApiRepo;
import com.ss.android.ugc.aweme.socialrelation.utils.SRUtils;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class FollowListData2Provider implements InterfaceC383120EtP<C381870ErO, C381900ErR> {
    public static final FollowListData2Provider LIZ = new FollowListData2Provider();
    public static final String LIZIZ = "follow_list";

    @Override // X.InterfaceC383120EtP
    public final String getDataTag() {
        return LIZIZ;
    }

    public static C377770Ekm LJ() {
        LocalizeFollowEntity.Companion.getClass();
        return new C377770Ekm(new C378290Elc("follow_status", 2), null);
    }

    @Override // X.InterfaceC383120EtP
    public final Object LIZIZ(C381860ErN param) {
        Intrinsics.checkNotNullParameter(param, "param");
        throw new RuntimeException("not support");
    }

    @Override // X.InterfaceC383120EtP
    public final String LIZLLL(C381900ErR c381900ErR) {
        List<? extends User> list;
        C381900ErR c381900ErR2 = c381900ErR;
        if (c381900ErR2 != null && (list = c381900ErR2.LIZ) != null && !list.isEmpty()) {
            return SRUtils.LIZIZ(list, AFLambdaS353S0000000_1.get$arr$(419));
        }
        return "";
    }

    @Override // X.InterfaceC383120EtP
    public final Observable<C381900ErR> LIZ(AbstractC381960ErX abstractC381960ErX) {
        C381870ErO param = (C381870ErO) abstractC381960ErX;
        Intrinsics.checkNotNullParameter(param, "param");
        C382340Es9 c382340Es9 = param.LIZIZ;
        if (c382340Es9 == null) {
            Observable<C381900ErR> observableError = Observable.error(new RuntimeException("netParam invalid"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        Observable<C381900ErR> map = SRFriendListApiRepo.LIZIZ(param, c382340Es9, false).flatMap(new AFunctionS442S0100000_8(new ALambdaS892S0100000_8(param, 363), 5)).map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(294), 5));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC383120EtP
    public final C381900ErR LIZJ(AbstractC381960ErX param) {
        String str;
        Intrinsics.checkNotNullParameter(param, "param");
        Object objLIZ = C381980ErZ.LIZIZ.LIZ();
        if (Result.m1872isFailureimpl(objLIZ)) {
            objLIZ = null;
        }
        List<String> listEmptyList = (List) objLIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String str2 = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getByLocal Ids:");
        sb.append(SRUtils.LIZ(listEmptyList));
        C382740Esn.LIZIZ(str2, StringBuilderCache.release(sb));
        if (param.LIZ.length() > 0) {
            str = param.LIZ;
        } else {
            str = "follow_list_provider";
        }
        C377860Ekv c377860Ekv = new C377860Ekv(str);
        List<User> listEmptyList2 = LocalizeExtensionsKt.LIZ((C378090ElI) C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeFollowEntity.class)).LJI(LJ(), c377860Ekv).LIZ(new C377460EkH(false), LocalizeUserEntity.class).commit()).LIZ;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> listLJIIIIZZ = CloseFriendsDataService.INSTANCE.LJIIIIZZ();
        C381900ErR c381900ErR = new C381900ErR();
        c381900ErR.LIZ(listLJIIIIZZ);
        if (listEmptyList.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getByLocal exist_count:");
            sb2.append(listEmptyList2.size());
            C382740Esn.LIZIZ(str2, StringBuilderCache.release(sb2));
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listEmptyList2.iterator();
            while (it.hasNext()) {
                String uid = ((User) it.next()).getUid();
                if (uid != null) {
                    arrayList.add(uid);
                }
            }
            c381900ErR.LIZIZ = arrayList;
            c381900ErR.LIZ = listEmptyList2;
            return c381900ErR;
        }
        List<User> listLJFF = LJFF(listEmptyList2, listEmptyList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = ((ArrayList) listLJFF).iterator();
        while (it2.hasNext()) {
            String uid2 = ((User) it2.next()).getUid();
            if (uid2 != null) {
                arrayList2.add(uid2);
            }
        }
        c381900ErR.LIZIZ = arrayList2;
        Intrinsics.checkNotNullParameter(listLJFF, "<set-?>");
        c381900ErR.LIZ = listLJFF;
        return c381900ErR;
    }

    public final List<User> LJFF(List<? extends User> list, List<String> list2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((User) obj).getUid(), obj);
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = list2.iterator();
        int i = 0;
        while (it.hasNext()) {
            User user = (User) linkedHashMap.get(it.next());
            if (user != null) {
                arrayList.add(user);
                String uid = user.getUid();
                if (uid == null) {
                    uid = "";
                }
                linkedHashSet.add(uid);
            } else {
                i++;
            }
        }
        String str = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getByLocal sortByIdList, exist_count:");
        sb.append(list.size());
        sb.append(", found_count:");
        sb.append(linkedHashSet.size());
        sb.append(", not_found_count:");
        sb.append(i);
        C382740Esn.LIZIZ(str, StringBuilderCache.release(sb));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!CollectionsKt___CollectionsKt.contains(linkedHashSet, entry.getKey())) {
                arrayList.add(entry.getValue());
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a9  */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(X.C381870ErO r13, com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList r14, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.profile.model.User>> r15) throws com.ss.android.ugc.aweme.localize.storage.model.LocalizeException {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialrelation.read.biz.follow.FollowListData2Provider.LJI(X.0ErO, com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
