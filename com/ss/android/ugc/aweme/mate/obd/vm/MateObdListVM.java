package com.ss.android.ugc.aweme.mate.obd.vm;

import X.C09B3;
import X.C1748690vUu;
import X.C19311510a6;
import X.C19326610cX;
import X.C19326710cY;
import X.C19389610mh;
import X.C194917117o;
import X.C1DCZ;
import X.C2178201A6l;
import X.C859470Xgs;
import X.InterfaceC19311910aA;
import X.InterfaceC778360UYl;
import Y.AFunctionS470S0100000_38;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ezlist.ext.nopaging.EzNoPagingListViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.mate.obd.experiment.MateObdConfigSettings;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdListVM;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.service.RecommendRequestApiImpl;
import com.ss.android.ugc.aweme.relation.mate.operate.MateOperator;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateActionType;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.BatchAddMateResponse;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.OperateMateResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MateObdListVM extends EzNoPagingListViewModel<InterfaceC778360UYl> {
    public List<InterfaceC778360UYl> d;
    public List<InterfaceC778360UYl> e;
    public List<InterfaceC778360UYl> f;
    public int g;
    public int h = 1;
    public String i = "invalid_enter_from";
    public String j = "";
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(445));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(442));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11185m = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(443));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(444));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NetworkState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NetworkState[] $VALUES;
        public static final NetworkState ERROR;
        public static final NetworkState LOADING;
        public static final NetworkState PARTLY_SUCCESS;
        public static final NetworkState SUCCESS;

        public static EnumEntries<NetworkState> getEntries() {
            return $ENTRIES;
        }

        public static NetworkState[] values() {
            return (NetworkState[]) $VALUES.clone();
        }

        static {
            NetworkState networkState = new NetworkState("LOADING", 0);
            LOADING = networkState;
            NetworkState networkState2 = new NetworkState("SUCCESS", 1);
            SUCCESS = networkState2;
            NetworkState networkState3 = new NetworkState("PARTLY_SUCCESS", 2);
            PARTLY_SUCCESS = networkState3;
            NetworkState networkState4 = new NetworkState("ERROR", 3);
            ERROR = networkState4;
            NetworkState[] networkStateArr = {networkState, networkState2, networkState3, networkState4};
            $VALUES = networkStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(networkStateArr);
        }

        public static NetworkState valueOf(String str) {
            return (NetworkState) Enum.valueOf(NetworkState.class, str);
        }

        public NetworkState(String str, int i) {
        }
    }

    public final C09B3<C194917117o> cl1() {
        return (C09B3) this.l.getValue();
    }

    public final C09B3<C194917117o> dl1() {
        return (C09B3) this.f11185m.getValue();
    }

    public final C09B3<C194917117o> el1() {
        return (C09B3) this.n.getValue();
    }

    public final C09B3<Set<String>> fl1() {
        return (C09B3) this.k.getValue();
    }

    public final boolean gl1() {
        boolean z;
        List<InterfaceC778360UYl> list = this.e;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final Observable<List<InterfaceC778360UYl>> bl1() {
        List<InterfaceC778360UYl> list = this.e;
        if (C1748690vUu.LIZIZ(list) && list != null) {
            C19389610mh.LIZ("getRecUserList from cache");
            Observable<List<InterfaceC778360UYl>> observable = Single.just(list).toObservable();
            if (observable != null) {
                return observable;
            }
        }
        RecommendRequestApiImpl recommendRequestApiImplLIZIZ = RelationService.INSTANCE.recommendService().LIZIZ();
        C19326610cX c19326610cX = new C19326610cX();
        c19326610cX.LIZIZ = 47;
        Observable map = recommendRequestApiImplLIZIZ.LIZ(new C19326710cY(c19326610cX), 0).map(new AFunctionS470S0100000_38(new ALambdaS922S0100000_38(this, 599), 25));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static boolean il1(C194917117o c194917117o) {
        NetworkState networkState;
        if (c194917117o != null) {
            networkState = c194917117o.LIZ;
        } else {
            networkState = null;
        }
        if (networkState == NetworkState.LOADING) {
            return true;
        }
        return false;
    }

    public final void kl1(Fragment lifecycleOwner) {
        NetworkState networkState;
        NetworkState networkState2;
        boolean zLIZLLL;
        NetworkState networkState3;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C194917117o value = el1().getValue();
        if (value != null) {
            networkState = value.LIZ;
        } else {
            networkState = null;
        }
        NetworkState networkState4 = NetworkState.LOADING;
        if (networkState == networkState4) {
            return;
        }
        C194917117o value2 = cl1().getValue();
        if (value2 != null) {
            networkState2 = value2.LIZ;
        } else {
            networkState2 = null;
        }
        NetworkState networkState5 = NetworkState.SUCCESS;
        if (networkState2 == networkState5) {
            el1().setValue(new C194917117o(networkState5, (String) null, 6));
            return;
        }
        if (cl1().getValue() != null) {
            C194917117o value3 = cl1().getValue();
            if (value3 != null) {
                networkState3 = value3.LIZ;
            } else {
                networkState3 = null;
            }
            if (networkState3 != NetworkState.ERROR) {
                el1().setValue(new C194917117o(networkState4, (String) null, 6));
                IMExtKt.LJIIJ(cl1(), lifecycleOwner, new AObjectS175S0100000_38(this, 117));
                return;
            }
        }
        Context context = lifecycleOwner.getContext();
        if (context == null) {
            zLIZLLL = true;
        } else {
            zLIZLLL = C2178201A6l.LIZLLL(context);
        }
        if (!zLIZLLL) {
            el1().setValue(new C194917117o(NetworkState.ERROR, "网络错误，请检查网络后重试", 4));
        } else {
            IMExtKt.LJIIJ(cl1(), lifecycleOwner, new AObjectS175S0100000_38(this, 116));
            hl1(this, lifecycleOwner, true, false, 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.117n] */
    public final void jl1(LifecycleOwner lifecycleOwner) {
        final Set<String> mutableSet;
        boolean z;
        String str;
        Object next;
        User user;
        C859470Xgs c859470Xgs;
        String uid;
        C859470Xgs c859470Xgs2;
        User user2;
        Object next2;
        C859470Xgs c859470Xgs3;
        String uid2;
        C859470Xgs c859470Xgs4;
        User user3;
        Fragment fragment;
        Context context;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (il1(dl1().getValue())) {
            return;
        }
        Set<String> value = fl1().getValue();
        if (value != null) {
            mutableSet = CollectionsKt___CollectionsKt.toMutableSet(value);
        } else {
            mutableSet = null;
        }
        if (mutableSet != null && !mutableSet.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            dl1().setValue(new C194917117o(NetworkState.ERROR, "请勾选后再发送朋友申请", 4));
            return;
        }
        if ((lifecycleOwner instanceof Fragment) && (fragment = (Fragment) lifecycleOwner) != null && (context = fragment.getContext()) != null && !C2178201A6l.LIZLLL(context)) {
            dl1().setValue(new C194917117o(NetworkState.ERROR, "网络错误，请检查网络后重试", 4));
            return;
        }
        for (Object obj : mutableSet) {
            List<InterfaceC778360UYl> list = this.e;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        InterfaceC778360UYl interfaceC778360UYl = (InterfaceC778360UYl) next2;
                        if ((interfaceC778360UYl instanceof C859470Xgs) && (c859470Xgs4 = (C859470Xgs) interfaceC778360UYl) != null && (user3 = c859470Xgs4.LIZ) != null) {
                            uid2 = user3.getUid();
                        } else {
                            uid2 = null;
                        }
                        if (Intrinsics.areEqual(obj, uid2)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                InterfaceC778360UYl interfaceC778360UYl2 = (InterfaceC778360UYl) next2;
                if (interfaceC778360UYl2 != null && (interfaceC778360UYl2 instanceof C859470Xgs) && (c859470Xgs3 = (C859470Xgs) interfaceC778360UYl2) != null) {
                    String enterFrom = this.i;
                    User user4 = c859470Xgs3.LIZ;
                    int i = c859470Xgs3.LIZIZ;
                    int i2 = this.h;
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    Intrinsics.checkNotNullParameter(user4, "user");
                    MateObdMobUtils.LJIIIIZZ(enterFrom, user4, i, "add_friend", Integer.valueOf(i2));
                }
            }
        }
        String enterFrom2 = this.i;
        int size = mutableSet.size();
        int i3 = this.h;
        Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
        if (size > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom2);
            eventMapBuilderNewBuilder.appendParam("friend_cnt", size);
            eventMapBuilderNewBuilder.appendParamIfNotNull("enter_method", MateObdMobUtils.LIZIZ(Integer.valueOf(i3)));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("obd_application_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils", "com.ss.android.ugc.aweme.mate.obd.utils.MateObdMobUtils", "mobSendRequest", "(Ljava/lang/String;II)V", "0");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postMateRequest uidList: ");
        sb.append(mutableSet);
        C19389610mh.LIZ(StringBuilderCache.release(sb));
        dl1().setValue(new C194917117o(NetworkState.LOADING, (String) null, 6));
        final List arrayList = this.e;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        C1DCZ.LIZIZ.LIZJ().LIZ();
        MateOperator mateOperator = MateOperator.LIZ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableSet, 10));
        for (String str2 : mutableSet) {
            C19311510a6 c19311510a6 = new C19311510a6(str2);
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    InterfaceC778360UYl interfaceC778360UYl3 = (InterfaceC778360UYl) next;
                    if ((interfaceC778360UYl3 instanceof C859470Xgs) && (c859470Xgs2 = (C859470Xgs) interfaceC778360UYl3) != null && (user2 = c859470Xgs2.LIZ) != null) {
                        uid = user2.getUid();
                    } else {
                        uid = null;
                    }
                    if (Intrinsics.areEqual(uid, str2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if ((next instanceof C859470Xgs) && (c859470Xgs = (C859470Xgs) next) != null) {
                user = c859470Xgs.LIZ;
            } else {
                user = null;
            }
            c19311510a6.LIZIZ = user;
            c19311510a6.LIZJ = AddMateActionType.ADD;
            arrayList2.add(c19311510a6);
        }
        String str3 = this.i;
        if (Intrinsics.areEqual(str3, "friend_panel_banner")) {
            str = this.j;
        } else {
            str = "";
        }
        mateOperator.LIZIZ(arrayList2, MateObdMobUtils.LIZ(str3, str), new InterfaceC19311910aA<BatchAddMateResponse>() { // from class: X.117n
            @Override // X.InterfaceC19311910aA
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC19311910aA
            public final void onRequestFailed(Throwable th) {
                this.LIZ.dl1().setValue(new C194917117o(MateObdListVM.NetworkState.ERROR, "发送朋友申请失败，请重试", th));
            }

            @Override // X.InterfaceC19311910aA
            public final void LIZ(OperateMateResponse operateMateResponse) {
                C859250XgW c859250XgW;
                C194917117o c194917117o;
                String mateCommitMsg;
                boolean z2;
                String uid3;
                C859470Xgs c859470Xgs5;
                User user5;
                List<C19311410a5> mateCommitResult;
                BatchAddMateResponse batchAddMateResponse = (BatchAddMateResponse) operateMateResponse;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (batchAddMateResponse != null && (mateCommitResult = batchAddMateResponse.getMateCommitResult()) != null) {
                    for (C19311410a5 c19311410a5 : mateCommitResult) {
                        if (c19311410a5.LIZJ() == 1) {
                            String strLIZLLL = c19311410a5.LIZLLL();
                            if (strLIZLLL == null) {
                                strLIZLLL = "";
                            }
                            linkedHashSet.add(strLIZLLL);
                        }
                    }
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                List<InterfaceC778360UYl> list2 = arrayList;
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    for (InterfaceC778360UYl interfaceC778360UYl4 : list2) {
                        if ((interfaceC778360UYl4 instanceof C859470Xgs) && (c859470Xgs5 = (C859470Xgs) interfaceC778360UYl4) != null && (user5 = c859470Xgs5.LIZ) != null) {
                            uid3 = user5.getUid();
                        } else {
                            uid3 = null;
                        }
                        if (Intrinsics.areEqual(uid3, next3)) {
                            linkedHashSet2.add(interfaceC778360UYl4);
                        }
                    }
                }
                mutableSet.removeAll(linkedHashSet);
                int size2 = (this.LIZ.getData().size() - arrayList.size()) - 1;
                InterfaceC778360UYl interfaceC778360UYl5 = this.LIZ.getData().get(size2);
                if (interfaceC778360UYl5 instanceof C859250XgW) {
                    c859250XgW = (C859250XgW) interfaceC778360UYl5;
                } else {
                    c859250XgW = null;
                }
                if (c859250XgW != null) {
                    List<InterfaceC778360UYl> list3 = arrayList;
                    MateObdListVM mateObdListVM = this.LIZ;
                    Set<String> set = mutableSet;
                    int size3 = list3.size() - linkedHashSet2.size();
                    C118I c118i = MateObdConfigSettings.LIZ;
                    String strLJI = MateObdConfigSettings.LIZIZ(mateObdListVM.h).LJI();
                    if (strLJI == null) {
                        strLJI = "为你推荐";
                    }
                    c859250XgW.LIZ = strLJI;
                    if (set.size() == size3) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c859250XgW.LIZLLL = z2;
                    mateObdListVM.getData().LIZLLL(size2, c859250XgW);
                }
                arrayList.removeAll(linkedHashSet2);
                this.LIZ.getData().LJFF(linkedHashSet2);
                C09B3<C194917117o> c09b3Dl1 = this.LIZ.dl1();
                if (mutableSet.size() > 0) {
                    if (batchAddMateResponse == null || (mateCommitMsg = batchAddMateResponse.getMateCommitMsg()) == null || mateCommitMsg.length() <= 0) {
                        if (mutableSet.size() == 1) {
                            mateCommitMsg = "发送朋友申请失败，请重试";
                        } else {
                            mateCommitMsg = "部分朋友申请发送失败，可以尝试重试";
                        }
                    }
                    c194917117o = new C194917117o(MateObdListVM.NetworkState.PARTLY_SUCCESS, mateCommitMsg, 4);
                } else {
                    c194917117o = new C194917117o(MateObdListVM.NetworkState.SUCCESS, (String) null, 6);
                }
                c09b3Dl1.setValue(c194917117o);
                this.LIZ.fl1().setValue(mutableSet);
                EventBusWrapper.post(new C962450b2m(linkedHashSet.size(), linkedHashSet.size() + mutableSet.size(), this.LIZ.h));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void hl1(final com.ss.android.ugc.aweme.mate.obd.vm.MateObdListVM r6, androidx.lifecycle.LifecycleOwner r7, boolean r8, boolean r9, int r10) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mate.obd.vm.MateObdListVM.hl1(com.ss.android.ugc.aweme.mate.obd.vm.MateObdListVM, androidx.lifecycle.LifecycleOwner, boolean, boolean, int):void");
    }
}
