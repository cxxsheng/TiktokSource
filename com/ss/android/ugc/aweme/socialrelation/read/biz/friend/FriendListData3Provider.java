package com.ss.android.ugc.aweme.socialrelation.read.biz.friend;

import X.AbstractC381960ErX;
import X.C19391710n2;
import X.C376300EiP;
import X.C377460EkH;
import X.C377860Ekv;
import X.C378090ElI;
import X.C378170ElQ;
import X.C381850ErM;
import X.C381860ErN;
import X.C381900ErR;
import X.C381950ErW;
import X.C382740Esn;
import X.InterfaceC383120EtP;
import Y.AFunctionS442S0100000_8;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.localize.biz.friend.LocalizeFriendEntity;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserEntity;
import com.ss.android.ugc.aweme.localize.extension.LocalizeExtensionsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialrelation.utils.SRUtils;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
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
public final class FriendListData3Provider implements InterfaceC383120EtP<C381850ErM, C381900ErR> {
    public static final FriendListData3Provider LIZ = new FriendListData3Provider();
    public static final String LIZIZ = "friend_list";

    @Override // X.InterfaceC383120EtP
    public final String getDataTag() {
        return LIZIZ;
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
            return SRUtils.LIZIZ(list, AFLambdaS353S0000000_1.get$arr$(421));
        }
        return "";
    }

    public static void LJ(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            User user = (User) it.next();
            int iLIZIZ = CloseFriendsDataService.INSTANCE.LIZIZ(user.getUid());
            user.setCloseFriendType(iLIZIZ);
            boolean z = true;
            if (iLIZIZ != 1 && iLIZIZ != 3) {
                z = false;
            }
            user.setIsCloseFriend(ObjectExtKt.toInt(z));
        }
    }

    @Override // X.InterfaceC383120EtP
    public final Observable<C381900ErR> LIZ(AbstractC381960ErX abstractC381960ErX) {
        C381850ErM param = (C381850ErM) abstractC381960ErX;
        Intrinsics.checkNotNullParameter(param, "param");
        C381950ErW c381950ErW = param.LIZLLL;
        if (c381950ErW == null) {
            Observable<C381900ErR> observableError = Observable.error(new RuntimeException("netParam invalid"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        Observable<C381900ErR> map = SRFriendListApiRepo.LIZ(param, c381950ErW, false).flatMap(new AFunctionS442S0100000_8(new ALambdaS892S0100000_8(param, 366), 7)).map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(299), 7));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC383120EtP
    public final C381900ErR LIZJ(AbstractC381960ErX abstractC381960ErX) {
        String str;
        C381850ErM param = (C381850ErM) abstractC381960ErX;
        Intrinsics.checkNotNullParameter(param, "param");
        List<String> listLIZLLL = C19391710n2.LIZIZ.LJJIIZI().LIZLLL();
        String str2 = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getByLocal Ids:");
        sb.append(SRUtils.LIZ(listLIZLLL));
        C382740Esn.LIZIZ(str2, StringBuilderCache.release(sb));
        if (param.LIZ.length() > 0) {
            str = param.LIZ;
        } else {
            str = "friend_list_provider";
        }
        C377860Ekv c377860Ekv = new C377860Ekv(str);
        List<User> listEmptyList = LocalizeExtensionsKt.LIZ((C378090ElI) C378170ElQ.LIZ(Reflection.getOrCreateKotlinClass(LocalizeFriendEntity.class)).LJI(C376300EiP.LIZIZ, c377860Ekv).LIZ(new C377460EkH(false), LocalizeUserEntity.class).commit()).LIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> listLJIIIIZZ = CloseFriendsDataService.INSTANCE.LJIIIIZZ();
        C381900ErR c381900ErR = new C381900ErR();
        c381900ErR.LIZ(listLJIIIIZZ);
        if (listLIZLLL.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getByLocal exist_count:");
            sb2.append(listEmptyList.size());
            C382740Esn.LIZIZ(str2, StringBuilderCache.release(sb2));
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listEmptyList.iterator();
            while (it.hasNext()) {
                String uid = ((User) it.next()).getUid();
                if (uid != null) {
                    arrayList.add(uid);
                }
            }
            c381900ErR.LIZIZ = arrayList;
            c381900ErR.LIZ = listEmptyList;
        } else {
            List<User> listLJFF = LJFF(listEmptyList, listLIZLLL);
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
            if (param.LIZIZ) {
                LJ(listLJFF);
                return c381900ErR;
            }
        }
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
    /* JADX WARN: Removed duplicated region for block: B:58:0x014f  */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0Em5] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(X.C381850ErM r11, com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList r12, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.profile.model.User>> r13) throws com.ss.android.ugc.aweme.localize.storage.model.LocalizeException {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialrelation.read.biz.friend.FriendListData3Provider.LJI(X.0ErM, com.ss.android.ugc.aweme.friends.friendlist.FamiliarUserList, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
