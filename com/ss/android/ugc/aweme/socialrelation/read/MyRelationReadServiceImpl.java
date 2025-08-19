package com.ss.android.ugc.aweme.socialrelation.read;

import X.C19362310iI;
import X.C19391710n2;
import X.C378730EmK;
import X.C381830ErK;
import X.C381850ErM;
import X.C381870ErO;
import X.C381900ErR;
import X.C382630Esc;
import X.C382640Esd;
import X.C382740Esn;
import X.C383100EtN;
import X.InterfaceC382620Esb;
import X.InterfaceC382680Esh;
import X.InterfaceC382780Esr;
import X.InterfaceC383120EtP;
import X.InterfaceC383160EtT;
import Y.AConsumerS96S0100000_8;
import Y.AFunctionS442S0100000_8;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.localize.biz.user.LocalizeUserTableRefactorEnable;
import com.ss.android.ugc.aweme.localize.settings.LocalizeDataRefactorEnable;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialrelation.read.biz.follow.FollowListData2Provider;
import com.ss.android.ugc.aweme.socialrelation.read.biz.friend.FriendListData3Provider;
import com.ss.android.ugc.aweme.socialrelation.read.query.LocalizedDataSupportNetworkQueryImpl;
import com.ss.android.ugc.aweme.socialrelation.relation.follow.MutualCountObservableValue;
import com.ss.android.ugc.aweme.socialrelation.utils.SRUtils;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.RequestSource;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class MyRelationReadServiceImpl implements InterfaceC382680Esh {
    public static final MyRelationReadServiceImpl LIZ = new MyRelationReadServiceImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(342));

    @Override // X.InterfaceC382680Esh
    public final LocalizedDataSupportNetworkQueryImpl LIZIZ() {
        return new LocalizedDataSupportNetworkQueryImpl(C381830ErK.LIZ);
    }

    @Override // X.InterfaceC382680Esh
    public final InterfaceC383160EtT<C381850ErM, C381900ErR> LIZLLL() {
        boolean z = false;
        if (C378730EmK.LIZIZ() && ((Boolean) LocalizeUserTableRefactorEnable.LIZ.getValue()).booleanValue() && LocalizeDataRefactorEnable.LIZ()) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create FriendListReader, isNew:");
        sb.append(z);
        C382740Esn.LIZIZ("friend_list", StringBuilderCache.release(sb));
        if (z) {
            return new C383100EtN(FriendListData3Provider.LIZ);
        }
        return (InterfaceC383160EtT) LIZIZ.getValue();
    }

    @Override // X.InterfaceC382680Esh
    public final C383100EtN LJFF() {
        boolean z = false;
        if (C378730EmK.LIZ() && ((Boolean) LocalizeUserTableRefactorEnable.LIZ.getValue()).booleanValue() && LocalizeDataRefactorEnable.LIZ()) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create FollowListReader, isNew:");
        sb.append(z);
        C382740Esn.LIZIZ("follow_list", StringBuilderCache.release(sb));
        if (z) {
            return new C383100EtN(FollowListData2Provider.LIZ);
        }
        return new LocalizedDataSupportNetworkQueryImpl(new InterfaceC383120EtP<C381870ErO, C381900ErR>() { // from class: X.0ErJ
            @Override // X.InterfaceC383120EtP
            public final String getDataTag() {
                return "follow_list";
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
                    return SRUtils.LIZIZ(list, AFLambdaS353S0000000_1.get$arr$(420));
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
                Observable<C381900ErR> map = C381700Er7.LIZIZ.LJFF(new C379600Enj(RequestSource.SOCIAL_PLATFORM, param.LIZ())).doOnNext(new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(295), 29)).flatMap(new AFunctionS442S0100000_8(new ALambdaS481S0200000_8(param, c382340Es9, 100), 6)).flatMap(new AFunctionS442S0100000_8(new ALambdaS892S0100000_8(param, 365), 6)).map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(296), 6));
                Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                return map;
            }

            @Override // X.InterfaceC383120EtP
            public final C381900ErR LIZJ(AbstractC381960ErX param) throws Throwable {
                Intrinsics.checkNotNullParameter(param, "param");
                Object objLIZ = C381980ErZ.LIZIZ.LIZ();
                if (Result.m1872isFailureimpl(objLIZ)) {
                    objLIZ = null;
                }
                List listEmptyList = (List) objLIZ;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getByLocal Ids:");
                sb2.append(SRUtils.LIZ(listEmptyList));
                C382740Esn.LIZIZ("follow_list", StringBuilderCache.release(sb2));
                int i = 0;
                List<C379380EnN> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C379380EnN(ApiTable.BasicUser, true, false));
                C379460EnV c379460EnVLIZ = C379470EnW.LIZ();
                c379460EnVLIZ.LIZ(listMutableListOf);
                c379460EnVLIZ.LIZLLL = false;
                UserCenterResponse<List<C379630Enm>> userCenterResponse = C381700Er7.LIZIZ.LIZJ(ApiTable.Follow, c379460EnVLIZ).get();
                if (!userCenterResponse.isSuccess()) {
                    Throwable throwable = userCenterResponse.getThrowable();
                    if (throwable == null) {
                        throw new RuntimeException("error");
                    }
                    throw throwable;
                }
                List<User> result = C379680Enr.LIZ(userCenterResponse).getResult();
                if (result == null) {
                    result = CollectionsKt__CollectionsKt.emptyList();
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : result) {
                    if (((User) obj).getFollowStatus() == 2) {
                        arrayList.add(obj);
                    }
                }
                List<String> listLJIIIIZZ = CloseFriendsDataService.INSTANCE.LJIIIIZZ();
                C381900ErR c381900ErR = new C381900ErR();
                c381900ErR.LIZ(listLJIIIIZZ);
                if (listEmptyList.isEmpty()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getByLocal exist_count:");
                    sb3.append(arrayList.size());
                    C382740Esn.LIZIZ("follow_list", StringBuilderCache.release(sb3));
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String uid = ((User) it.next()).getUid();
                        if (uid != null) {
                            arrayList2.add(uid);
                        }
                    }
                    c381900ErR.LIZIZ = arrayList2;
                    c381900ErR.LIZ = arrayList;
                    return c381900ErR;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    linkedHashMap.put(((User) next).getUid(), next);
                }
                ArrayList arrayList3 = new ArrayList();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it3 = listEmptyList.iterator();
                while (it3.hasNext()) {
                    User user = (User) linkedHashMap.get(it3.next());
                    if (user != null) {
                        arrayList3.add(user);
                        String uid2 = user.getUid();
                        if (uid2 == null) {
                            uid2 = "";
                        }
                        linkedHashSet.add(uid2);
                    } else {
                        i++;
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("getByLocal sortByIdList, exist_count:");
                sb4.append(arrayList.size());
                sb4.append(", found_count:");
                sb4.append(linkedHashSet.size());
                sb4.append(", not_found_count:");
                sb4.append(i);
                C382740Esn.LIZIZ("follow_list", StringBuilderCache.release(sb4));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (!CollectionsKt___CollectionsKt.contains(linkedHashSet, entry.getKey())) {
                        arrayList3.add(entry.getValue());
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    String uid3 = ((User) it4.next()).getUid();
                    if (uid3 != null) {
                        arrayList4.add(uid3);
                    }
                }
                c381900ErR.LIZIZ = arrayList4;
                c381900ErR.LIZ = arrayList3;
                return c381900ErR;
            }
        });
    }

    @Override // X.InterfaceC382680Esh
    public final C382640Esd LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new C382640Esd(key);
    }

    @Override // X.InterfaceC382680Esh
    public final InterfaceC382780Esr<Integer> LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            return LJ(key);
        }
        return new C382630Esc(key);
    }

    @Override // X.InterfaceC382680Esh
    public final InterfaceC382620Esb<Integer> LIZJ(final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (C19391710n2.LIZIZ.LJIILLIIL().LIZIZ()) {
            return new MutualCountObservableValue(key);
        }
        return new InterfaceC382620Esb<Integer>(key) { // from class: X.0Esa
            public final C382630Esc LIZ;

            @Override // X.InterfaceC382620Esb
            public final Object LIZIZ(Continuation<? super Integer> continuation) {
                return this.LIZ.value();
            }

            {
                Intrinsics.checkNotNullParameter(key, "key");
                this.LIZ = new C382630Esc(key);
            }

            @Override // X.InterfaceC382620Esb
            public final InterfaceC19305910Yc LIZ(LifecycleOwner lifecycleOwner, Function1<? super Integer, Unit> observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                return this.LIZ.LIZ(lifecycleOwner, observer);
            }
        };
    }
}
