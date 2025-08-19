package com.ss.android.ugc.aweme.usercenter.service;

import X.C379380EnN;
import X.C379460EnV;
import X.C379470EnW;
import X.C379630Enm;
import X.C379640Enn;
import X.C379650Eno;
import X.C379670Enq;
import X.C380410Ep2;
import X.C380470Ep8;
import X.C380520EpD;
import X.C382040Erf;
import X.C487001oH;
import X.InterfaceC379550Ene;
import X.InterfaceC381890ErQ;
import Y.AFunctionS442S0100000_8;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.logic.TableUnifyStateManager;
import com.ss.android.ugc.aweme.usercenter.internal.logic.query.DynamicQueryTask;
import com.ss.android.ugc.aweme.usercenter.internal.logic.query.UCDataGetter;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.FriendModel;
import com.ss.android.ugc.aweme.usercenter.model.MateModel;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import com.ss.android.ugc.aweme.usercenter.model.table.follow.FollowRelationModel;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS76S0210000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class UCFriendServiceImpl implements InterfaceC381890ErQ {
    public static final UCFriendServiceImpl LIZ = new UCFriendServiceImpl();

    @Override // X.InterfaceC381890ErQ
    public final boolean LJFF() {
        return UCUserRelationStatusLocalUpdateService.LJIIIZ("familiar_list");
    }

    @Override // X.InterfaceC381890ErQ
    public final boolean LJI() {
        return UCUserRelationStatusLocalUpdateService.LJIIIZ("mate_list");
    }

    @Override // X.InterfaceC381890ErQ
    public final boolean LJIIJ() {
        return UCUserRelationStatusLocalUpdateService.LJIIIZ("mutual_list");
    }

    @Override // X.InterfaceC381890ErQ
    public final Observable<Integer> LIZLLL() {
        PublishSubject<C379650Eno> publishSubject = TableUnifyStateManager.LIZ;
        Observable<Integer> map = TableUnifyStateManager.LIZIZ(UCTable.FRIEND).filter(new C379640Enn(AFLambdaS360S0000000_8.get$arr$(335))).map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(336), 18));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC381890ErQ
    public final Observable<Unit> LJIIJJI() {
        PublishSubject<C379650Eno> publishSubject = TableUnifyStateManager.LIZ;
        Observable<Unit> map = TableUnifyStateManager.LIZIZ(UCTable.MATE).filter(new C379640Enn(AFLambdaS360S0000000_8.get$arr$(337))).map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(338), 18));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static void LJIIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("friends, ");
        sb.append(str);
        UserCenterUtils.LJFF(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC381890ErQ
    public final void LIZJ(List<String> friendUidList) {
        Intrinsics.checkNotNullParameter(friendUidList, "friendUidList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateOrDeleteMatesWithUid list friendUids=");
        sb.append(friendUidList.size());
        LJIIL(StringBuilderCache.release(sb));
        InterfaceC379550Ene<MateModel, C380410Ep2> interfaceC379550EneLJIIIIZZ = TableStorageIns.LIZ.LJIIIIZZ();
        if (C382040Erf.LIZJ()) {
            List listLIZLLL = interfaceC379550EneLJIIIIZZ.LJI().LIZLLL();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10)), 16));
            for (Object obj : listLIZLLL) {
                linkedHashMap.put(((C380410Ep2) obj).LIZLLL, obj);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (((C380410Ep2) entry.getValue()).LJ == 3) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = linkedHashMap2.entrySet().iterator();
            while (it.hasNext()) {
                Object key = ((Map.Entry) it.next()).getKey();
                if (key != null) {
                    arrayList.add(key);
                }
            }
            List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            mutableList.removeAll(friendUidList);
            if (!mutableList.isEmpty()) {
                interfaceC379550EneLJIIIIZZ.LIZJ("friends_api").LJI(mutableList, null);
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (String str : friendUidList) {
                C380410Ep2 c380410Ep2 = (C380410Ep2) linkedHashMap.get(str);
                if (c380410Ep2 != null) {
                    c380410Ep2.LJ = 3;
                    arrayList2.add(c380410Ep2);
                } else {
                    C380410Ep2 c380410Ep22 = new C380410Ep2();
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    c380410Ep22.LIZLLL = str;
                    c380410Ep22.LJ = 3;
                    arrayList3.add(c380410Ep22);
                }
            }
            if (!arrayList2.isEmpty()) {
                interfaceC379550EneLJIIIIZZ.LIZJ("friends_api").LIZ(arrayList2);
            }
            if (!arrayList3.isEmpty()) {
                interfaceC379550EneLJIIIIZZ.LIZJ("friends_api").LIZ(arrayList3);
                return;
            }
            return;
        }
        interfaceC379550EneLJIIIIZZ.LIZJ("friends_api").LJIIIIZZ(null);
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(friendUidList, 10));
        for (String str2 : friendUidList) {
            C380410Ep2 c380410Ep23 = new C380410Ep2();
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c380410Ep23.LIZLLL = str2;
            c380410Ep23.LJ = 3;
            arrayList4.add(c380410Ep23);
        }
        interfaceC379550EneLJIIIIZZ.LIZJ("friends_api").LIZ(arrayList4);
    }

    @Override // X.InterfaceC381890ErQ
    public final void LJIIIZ(List<String> idList) {
        Intrinsics.checkNotNullParameter(idList, "idList");
        if (C487001oH.LIZ()) {
            InterfaceC379550Ene<FollowRelationModel, C380520EpD> interfaceC379550EneLJFF = TableStorageIns.LIZ.LJFF();
            List listLIZLLL = interfaceC379550EneLJFF.LJI().LIZLLL();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10)), 16));
            for (Object obj : listLIZLLL) {
                linkedHashMap.put(((C380520EpD) obj).LIZLLL, obj);
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listLIZLLL) {
                if (((C380520EpD) obj2).LJ == 2) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                String str = ((C380520EpD) it.next()).LIZLLL;
                if (str != null) {
                    arrayList4.add(str);
                }
            }
            List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
            mutableList.removeAll(idList);
            if (!mutableList.isEmpty()) {
                interfaceC379550EneLJFF.LIZJ("mutual_api_update").LJI(mutableList, null);
            }
            for (String str2 : idList) {
                C380520EpD c380520EpD = (C380520EpD) linkedHashMap.get(str2);
                if (c380520EpD != null) {
                    c380520EpD.LJ = 2;
                    arrayList.add(c380520EpD);
                } else {
                    C380520EpD c380520EpD2 = new C380520EpD();
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    c380520EpD2.LIZLLL = str2;
                    c380520EpD2.LJ = 2;
                    arrayList2.add(c380520EpD2);
                }
            }
            if (!arrayList.isEmpty()) {
                interfaceC379550EneLJFF.LIZJ("mutual_api_update").LIZ(arrayList);
            }
            if (!arrayList2.isEmpty()) {
                interfaceC379550EneLJFF.LIZJ("mutual_api_insert").LIZ(arrayList2);
                return;
            }
            return;
        }
        InterfaceC379550Ene<FollowRelationModel, C380520EpD> interfaceC379550EneLJFF2 = TableStorageIns.LIZ.LJFF();
        List<C380520EpD> listLIZLLL2 = interfaceC379550EneLJFF2.LJI().LIZLLL();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        for (C380520EpD c380520EpD3 : listLIZLLL2) {
            String str3 = c380520EpD3.LIZLLL;
            if (str3 == null) {
                str3 = "";
            }
            if (idList.contains(str3)) {
                if (c380520EpD3.LJ != 2) {
                    c380520EpD3.LJ = 2;
                    arrayList6.add(c380520EpD3);
                }
            } else {
                arrayList5.add(str3);
            }
        }
        List<String> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) idList);
        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL2, 10));
        Iterator it2 = listLIZLLL2.iterator();
        while (it2.hasNext()) {
            arrayList7.add(((C380520EpD) it2.next()).LIZLLL);
        }
        mutableList2.removeAll(arrayList7);
        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList2, 10));
        for (String str4 : mutableList2) {
            C380520EpD c380520EpD4 = new C380520EpD();
            Intrinsics.checkNotNullParameter(str4, "<set-?>");
            c380520EpD4.LIZLLL = str4;
            c380520EpD4.LJ = 2;
            arrayList8.add(c380520EpD4);
        }
        interfaceC379550EneLJFF2.LIZJ("mutual_api_insert").LIZ(arrayList8);
        interfaceC379550EneLJFF2.LIZJ("mutual_api_update").LIZ(arrayList6);
        interfaceC379550EneLJFF2.LIZJ("mutual_api").LJI(arrayList5, null);
    }

    @Override // X.InterfaceC381890ErQ
    public final DynamicQueryTask LIZIZ(List ids, List joinTables) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(joinTables, "joinTables");
        C379460EnV c379460EnVLIZIZ = C379470EnW.LIZIZ(ids);
        c379460EnVLIZIZ.LIZJ = joinTables;
        c379460EnVLIZIZ.LIZLLL = true;
        return new DynamicQueryTask(new ALambdaS839S0100000_8(c379460EnVLIZIZ, 421));
    }

    @Override // X.InterfaceC381890ErQ
    public final DynamicQueryTask LJIIIIZZ(List ids, List joinTables) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(joinTables, "joinTables");
        C379460EnV c379460EnVLIZIZ = C379470EnW.LIZIZ(ids);
        c379460EnVLIZIZ.LIZJ = joinTables;
        c379460EnVLIZIZ.LIZLLL = true;
        return new DynamicQueryTask(new ALambdaS839S0100000_8(c379460EnVLIZIZ, 422));
    }

    @Override // X.InterfaceC381890ErQ
    public final DynamicQueryTask LJ(final C379460EnV param, final int i) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (!param.LIZ) {
            return new DynamicQueryTask(AFLambdaS304S0000000_8.get$arr$(396));
        }
        return new DynamicQueryTask(new Function0<UserCenterResponse<List<? extends C379630Enm>>>() { // from class: com.ss.android.ugc.aweme.usercenter.service.UCFriendServiceImpl$getAll$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ UserCenterResponse<List<? extends C379630Enm>> invoke() {
                UserCenterResponse<List<? extends C379630Enm>> userCenterResponseLIZ = UCDataGetter.LIZ(UCTable.FRIEND, param, null);
                if (userCenterResponseLIZ.isSuccess()) {
                    List<? extends C379630Enm> result = userCenterResponseLIZ.getResult();
                    if (result == null) {
                        result = CollectionsKt__CollectionsKt.emptyList();
                    }
                    final int i2 = i;
                    List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(result, new Comparator() { // from class: X.0Enh
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
                        @Override // java.util.Comparator
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final int compare(T r5, T r6) {
                            /*
                                r4 = this;
                                X.0Enm r5 = (X.C379630Enm) r5
                                int r0 = r1
                                r3 = 0
                                r2 = 1
                                if (r0 != r2) goto L38
                                com.ss.android.ugc.aweme.usercenter.model.FriendModel r0 = r5.LIZIZ
                                if (r0 == 0) goto L45
                                int r0 = r0.getAffinityIndex()
                                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                            L14:
                                X.0Enm r6 = (X.C379630Enm) r6
                                int r0 = r1
                                if (r0 != r2) goto L2b
                                com.ss.android.ugc.aweme.usercenter.model.FriendModel r0 = r6.LIZIZ
                                if (r0 == 0) goto L26
                                int r0 = r0.getAffinityIndex()
                                java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
                            L26:
                                int r0 = kotlin.comparisons.ComparisonsKt__ComparisonsKt.compareValues(r1, r3)
                                return r0
                            L2b:
                                com.ss.android.ugc.aweme.usercenter.model.FriendModel r0 = r6.LIZIZ
                                if (r0 == 0) goto L26
                                int r0 = r0.getTimeIndex()
                                java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
                                goto L26
                            L38:
                                com.ss.android.ugc.aweme.usercenter.model.FriendModel r0 = r5.LIZIZ
                                if (r0 == 0) goto L45
                                int r0 = r0.getTimeIndex()
                                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                                goto L14
                            L45:
                                r1 = r3
                                goto L14
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C379580Enh.compare(java.lang.Object, java.lang.Object):int");
                        }
                    });
                    UserCenterResponse.Companion.getClass();
                    return C379670Enq.LIZIZ(listSortedWith);
                }
                return userCenterResponseLIZ;
            }
        });
    }

    @Override // X.InterfaceC381890ErQ
    public final void LJII(List<String> friendUidList, List<String> closeFriendsUidList) {
        String str;
        Intrinsics.checkNotNullParameter(friendUidList, "friendUidList");
        Intrinsics.checkNotNullParameter(closeFriendsUidList, "closeFriendsUidList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateFriendsWithUid list friendUids=");
        sb.append(friendUidList.size());
        sb.append(", closeFriendsUid=");
        sb.append(closeFriendsUidList.size());
        LJIIL(StringBuilderCache.release(sb));
        InterfaceC379550Ene<FriendModel, C380470Ep8> interfaceC379550EneLJI = TableStorageIns.LIZ.LJI();
        List<C380470Ep8> listLIZLLL = interfaceC379550EneLJI.LJI().LIZLLL();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C380470Ep8 c380470Ep8 : listLIZLLL) {
            String str2 = c380470Ep8.LIZLLL;
            if (str2 == null) {
                str = "";
            } else {
                str = str2;
            }
            if (friendUidList.contains(str2)) {
                c380470Ep8.LJI = closeFriendsUidList.contains(str) ? 1 : 0;
                c380470Ep8.LJFF = friendUidList.indexOf(str);
                arrayList2.add(c380470Ep8);
            } else {
                arrayList.add(str);
            }
        }
        interfaceC379550EneLJI.LIZJ("friends_api").LIZ(arrayList2);
        interfaceC379550EneLJI.LIZJ("friends_api").LJI(arrayList, AFLambdaS360S0000000_8.get$arr$(339));
    }

    @Override // X.InterfaceC381890ErQ
    public final DynamicQueryTask LIZ(List friendUids, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(friendUids, "friendUids");
        boolean z4 = !z;
        List<C379380EnN> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C379380EnN(ApiTable.BasicUser, true, z4));
        if (z3) {
            listMutableListOf.add(new C379380EnN(ApiTable.CloseFriend, false, false));
        }
        C379460EnV c379460EnVLIZIZ = C379470EnW.LIZIZ(friendUids);
        c379460EnVLIZIZ.LIZLLL = z4;
        c379460EnVLIZIZ.LIZ(listMutableListOf);
        return new DynamicQueryTask(new ALambdaS76S0210000_8(c379460EnVLIZIZ, (C379460EnV) z2, (boolean) friendUids, (List<String>) 8));
    }
}
