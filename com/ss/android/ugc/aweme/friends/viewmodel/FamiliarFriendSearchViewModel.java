package com.ss.android.ugc.aweme.friends.viewmodel;

import X.C112H;
import X.C112Y;
import X.C194773112a;
import X.C194776112d;
import X.C194777112e;
import X.C194790112r;
import X.InterfaceC194781112i;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.model.SearchUserList;
import com.ss.android.ugc.aweme.friends.search.SearchToken;
import com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.RelationLog;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS105S0110000_38;
import kotlin.jvm.internal.ALambdaS119S1200000_38;
import kotlin.jvm.internal.ALambdaS163S1100000_38;
import kotlin.jvm.internal.ALambdaS34S0310000_38;
import kotlin.jvm.internal.ALambdaS45S0010000_38;
import kotlin.jvm.internal.ALambdaS62S0210000_38;
import kotlin.jvm.internal.ALambdaS65S1300000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes33.dex */
public final class FamiliarFriendSearchViewModel extends C112H<Object> {
    public static final /* synthetic */ int h = 0;
    public InterfaceC194781112i b = C194790112r.LIZ;
    public final NextLiveData<C194777112e> c;
    public final NextLiveData<C194773112a> d;
    public Disposable e;
    public Disposable f;
    public Disposable g;

    static {
        new C194776112d();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.f;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.g;
        if (disposable3 != null) {
            disposable3.dispose();
        }
    }

    public FamiliarFriendSearchViewModel() {
        NextLiveData<C194777112e> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(new C194777112e(0));
        this.c = nextLiveData;
        NextLiveData<C194773112a> nextLiveData2 = new NextLiveData<>();
        nextLiveData2.setValue(new C194773112a(0, null));
        this.d = nextLiveData2;
    }

    public static List bl1(List list) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((IMUser) obj).getUid(), curUserId)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public static List al1(List list, List list2) {
        if (list.isEmpty()) {
            return list2;
        }
        Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(list2);
        for (Object obj : list) {
            if (mutableSet.contains(obj)) {
                mutableSet.remove(obj);
            }
        }
        List list3 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            if (mutableSet.contains(obj2)) {
                arrayList.add(obj2);
            }
        }
        return CollectionsKt___CollectionsKt.plus((Collection) list3, (Iterable) arrayList);
    }

    public final void el1(C112Y c112y, List<? extends IMUser> list, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchFromNet, prefix=");
        sb.append(list.size());
        sb.append(", isLoadMore=");
        sb.append(z);
        RelationLog.i("familiar_friends_search", StringBuilderCache.release(sb));
        final C194777112e value = this.c.getValue();
        if (value == null) {
            return;
        }
        Disposable disposable = this.g;
        if ((disposable != null && !disposable.isDisposed()) || !value.LIZJ) {
            return;
        }
        final String str = value.LIZ;
        if (value.LJIIJ.isEmpty()) {
            C194776112d.LJ(this.d, AFLambdaS396S0000000_38.get$arr$(231));
        } else {
            C194776112d.LJ(this.d, AFLambdaS396S0000000_38.get$arr$(232));
        }
        this.g = Single.create(new SingleOnSubscribe() { // from class: X.0hX9
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<SearchUserList> emitter) {
                SearchUserList searchUserList;
                String rawData;
                User user;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                FamiliarFriendSearchViewModel familiarFriendSearchViewModel = this.LIZ;
                String keyWord = str;
                long j = value.LIZIZ;
                familiarFriendSearchViewModel.getClass();
                Intrinsics.checkNotNullParameter(keyWord, "keyWord");
                C1183640gnX c1183640gnX = new C1183640gnX(keyWord);
                c1183640gnX.LIZLLL.setValue(c1183640gnX, C1183640gnX.LJIIIZ[0], Long.valueOf(j));
                c1183640gnX.LJIILL(10);
                familiarFriendSearchViewModel.b.LIZLLL();
                c1183640gnX.LJIJ("familiar_search_result");
                c1183640gnX.LJJIJIIJI("friends_search");
                try {
                    searchUserList = (SearchUserList) C1IUN.LIZJ.niceSearch(SearchToken.LIZJ, c1183640gnX);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.vie1.fam32", "seausli", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
                if (searchUserList == null) {
                    searchUserList = new SearchUserList();
                }
                List<SearchUser> userList = searchUserList.getUserList();
                if (userList != null) {
                    for (SearchUser searchUser : userList) {
                        if (searchUser.getUser() == null) {
                            try {
                                Gson gson = GsonProvider.CC.get().getGson();
                                SearchDynamicPatch dynamicPatch = searchUser.getDynamicPatch();
                                if (dynamicPatch == null || (rawData = dynamicPatch.getRawData()) == null) {
                                    rawData = "";
                                }
                                SearchUser searchUser2 = (SearchUser) GsonProtectorUtils.fromJson(gson, rawData, SearchUser.class);
                                if (searchUser2 != null) {
                                    user = searchUser2.getUser();
                                } else {
                                    user = null;
                                }
                                searchUser.setUser(user);
                            } catch (JsonParseException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fri.vie1.FamiliarFriendSearchViewModel$searchFromNet$3", "sub1", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            } catch (UnsupportedOperationException e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fri.vie1.FamiliarFriendSearchViewModel$searchFromNet$3", "sub1", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            }
                        }
                    }
                }
                emitter.onSuccess(searchUserList);
            }
        }).map(new AFunctionS470S0100000_38(new ALambdaS119S1200000_38(this, c112y, str, 6), 21)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS34S0310000_38(this, (FamiliarFriendSearchViewModel) z, (boolean) list, (List<? extends IMUser>) value, (C194777112e) 1), 96), new AConsumerS125S0100000_38((Function1) new ALambdaS62S0210000_38(this, (FamiliarFriendSearchViewModel) list, (List<? extends IMUser>) z, true), 96));
    }

    public final void cl1(final String keyWord, final List<? extends IMUser> friends, final C112Y searchIMUserManager, final List<String> familiarUidList) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        Intrinsics.checkNotNullParameter(friends, "friends");
        Intrinsics.checkNotNullParameter(searchIMUserManager, "searchIMUserManager");
        Intrinsics.checkNotNullParameter(familiarUidList, "familiarUidList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("search ");
        sb.append(keyWord);
        RelationLog.i("familiar_friends_search", StringBuilderCache.release(sb));
        if (keyWord.length() == 0) {
            C194776112d.LJ(this.c, new ALambdaS163S1100000_38(keyWord, familiarUidList, 13));
            return;
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.f;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.g;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        this.e = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel$search$2
            /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
            @Override // io.reactivex.SingleOnSubscribe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(io.reactivex.SingleEmitter<java.util.List<com.ss.android.ugc.aweme.im.service.model.IMUser>> r5) {
                /*
                    r4 = this;
                    java.lang.String r0 = "emitter"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.util.List<com.ss.android.ugc.aweme.im.service.model.IMUser> r0 = r1
                    java.util.Iterator r2 = r0.iterator()
                Lb:
                    boolean r0 = r2.hasNext()
                    r1 = 1
                    if (r0 == 0) goto L1f
                    java.lang.Object r0 = r2.next()
                    com.ss.android.ugc.aweme.im.service.model.IMUser r0 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r0
                    X.C194776112d.LIZ(r0)
                    r0.setFamiliar(r1)
                    goto Lb
                L1f:
                    com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel r0 = r2
                    com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.112e> r0 = r0.c
                    java.lang.Object r0 = r0.getValue()
                    X.112e r0 = (X.C194777112e) r0
                    if (r0 == 0) goto L35
                    java.util.List<java.lang.String> r0 = r0.LJIIIZ
                    if (r0 == 0) goto L35
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L45
                L35:
                    com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel r0 = r2
                    com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.112e> r3 = r0.c
                    kotlin.jvm.internal.ALambdaS922S0100000_38 r2 = new kotlin.jvm.internal.ALambdaS922S0100000_38
                    java.util.List<java.lang.String> r1 = r5
                    r0 = 518(0x206, float:7.26E-43)
                    r2.<init>(r1, r0)
                    X.C194776112d.LJ(r3, r2)
                L45:
                    X.112Y r2 = r3
                    java.util.List<com.ss.android.ugc.aweme.im.service.model.IMUser> r1 = r1
                    java.lang.String r0 = r4
                    r2.getClass()
                    java.util.List r1 = X.C112Y.LIZJ(r0, r1)
                    if (r1 == 0) goto L63
                    com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel r0 = r2
                    r0.getClass()
                    java.util.List r0 = com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel.bl1(r1)
                    if (r0 == 0) goto L63
                L5f:
                    r5.onSuccess(r0)
                    return
                L63:
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    goto L5f
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel$search$2.subscribe(io.reactivex.SingleEmitter):void");
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS65S1300000_38(this, (FamiliarFriendSearchViewModel) searchIMUserManager, (C112Y) keyWord, (String) familiarUidList, (List<String>) 2), 96), new AConsumerS125S0100000_38((Function1) AFLambdaS356S0000000_4.get$arr$(330), 96));
    }

    public static void dl1(final FamiliarFriendSearchViewModel familiarFriendSearchViewModel, final C112Y c112y, final List list, boolean z, int i) {
        final boolean z2 = z;
        if ((i & 8) != 0) {
            z2 = false;
        }
        familiarFriendSearchViewModel.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchFollowing, prefix=");
        sb.append(list.size());
        RelationLog.i("familiar_friends_search", StringBuilderCache.release(sb));
        final C194777112e value = familiarFriendSearchViewModel.c.getValue();
        if (value != null) {
            Disposable disposable = familiarFriendSearchViewModel.f;
            if (disposable != null && !disposable.isDisposed()) {
                return;
            }
            familiarFriendSearchViewModel.f = Single.create(new SingleOnSubscribe() { // from class: X.112c
                /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
                @Override // io.reactivex.SingleOnSubscribe
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void subscribe(io.reactivex.SingleEmitter<java.util.List<com.ss.android.ugc.aweme.im.service.model.IMUser>> r3) {
                    /*
                        r2 = this;
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                        X.112Y r1 = r1
                        X.112e r0 = r2
                        java.lang.String r0 = r0.LIZ
                        r1.getClass()
                        java.util.List r1 = X.C112Y.LIZIZ(r0)
                        if (r1 == 0) goto L23
                        com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel r0 = r3
                        r0.getClass()
                        java.util.List r0 = com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel.bl1(r1)
                        if (r0 == 0) goto L23
                    L1f:
                        r3.onSuccess(r0)
                        return
                    L23:
                        java.util.ArrayList r0 = new java.util.ArrayList
                        r0.<init>()
                        goto L1f
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C194775112c.subscribe(io.reactivex.SingleEmitter):void");
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new Function1<List<IMUser>, Unit>() { // from class: com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel$searchFollowing$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<IMUser> list2) {
                    final List<IMUser> list3 = list2;
                    FamiliarFriendSearchViewModel familiarFriendSearchViewModel2 = this.this$0;
                    Intrinsics.checkNotNull(list3);
                    List<String> list4 = value.LJIIIZ;
                    familiarFriendSearchViewModel2.getClass();
                    Iterator<Integer> it = RangesKt___RangesKt.until(0, list3.size()).iterator();
                    int i2 = -1;
                    while (it.hasNext()) {
                        final int iNextInt = ((IntIterator) it).nextInt();
                        if (CollectionsKt__CollectionsKt.binarySearch$default(list4, 0, 0, new Function1<String, Integer>() { // from class: com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel$shiftFamiliarToFront$1$found$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Integer invoke(String str) {
                                String it2 = str;
                                Intrinsics.checkNotNullParameter(it2, "it");
                                String uid = list3.get(iNextInt).getUid();
                                if (uid == null) {
                                    uid = "";
                                }
                                return Integer.valueOf(it2.compareTo(uid));
                            }
                        }, 3, (Object) null) > -1) {
                            list3.get(iNextInt).setFamiliar(true);
                            i2++;
                            Collections.rotate(list3.subList(i2, iNextInt + 1), 1);
                        } else {
                            list3.get(iNextInt).setFamiliar(false);
                        }
                    }
                    FamiliarFriendSearchViewModel familiarFriendSearchViewModel3 = this.this$0;
                    List<IMUser> list5 = list;
                    familiarFriendSearchViewModel3.getClass();
                    List<? extends IMUser> listAl1 = FamiliarFriendSearchViewModel.al1(list5, list3);
                    if (listAl1.size() < 15) {
                        C194776112d.LJ(this.this$0.c, new ALambdaS45S0010000_38(z2, 3));
                        this.this$0.el1(c112y, listAl1, false);
                    } else {
                        C194776112d.LJ(this.this$0.c, new ALambdaS105S0110000_38(z2, (boolean) listAl1, (List<? extends IMUser>) 6));
                        C194776112d.LJ(this.this$0.d, new ALambdaS922S0100000_38(value, 519));
                    }
                    return Unit.INSTANCE;
                }
            }, 96), new AConsumerS125S0100000_38((Function1) AFLambdaS356S0000000_4.get$arr$(331), 96));
        }
    }
}
