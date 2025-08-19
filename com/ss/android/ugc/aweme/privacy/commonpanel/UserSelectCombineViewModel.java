package com.ss.android.ugc.aweme.privacy.commonpanel;

import X.C1294110jfi;
import X.C1316330kFY;
import X.C19391710n2;
import X.C1DCD;
import X.C1DCI;
import X.C1DCJ;
import X.C1DCL;
import X.C1DCN;
import X.C1DCO;
import X.C1DCP;
import X.C1DCR;
import X.C970790bGE;
import Y.AConsumerS135S0100000_48;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectCombineViewModel;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.privacy.model.LastSelectInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS112S0110000_48;
import kotlin.jvm.internal.ALambdaS53S0301000_48;
import kotlin.jvm.internal.ALambdaS92S0201000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class UserSelectCombineViewModel extends C1DCD {
    public static final Map<String, List<User>> n = new LinkedHashMap();
    public static final List<User> o = new ArrayList();
    public static final Map<String, List<User>> p = new LinkedHashMap();
    public final CommonPanelParams k;
    public final C1DCP l;

    /* renamed from: m, reason: collision with root package name */
    public final C1DCR f11779m;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.l.LJFF.dispose();
    }

    static {
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.1DCG
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "UserSelectCombineViewModel";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                Map<String, List<User>> map = UserSelectCombineViewModel.n;
                C1DCF.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                Map<String, List<User>> map = UserSelectCombineViewModel.n;
                C1DCF.LIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                Map<String, List<User>> map = UserSelectCombineViewModel.n;
                C1DCF.LIZ();
            }
        });
    }

    public final List<Object> gl1() {
        String uid;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.e);
        List<User> list = this.g;
        ArrayList arrayList2 = new ArrayList();
        for (User user : list) {
            User user2 = user;
            if ((user2 != null && user2.getFollowStatus() == 2) || !this.k.getJustSearchFriends()) {
                List<User> list2 = this.e;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (User user3 : list2) {
                        String uid2 = null;
                        if (user2 != null) {
                            uid = user2.getUid();
                        } else {
                            uid = null;
                        }
                        if (user3 != null) {
                            uid2 = user3.getUid();
                        }
                        if (Intrinsics.areEqual(uid, uid2)) {
                            break;
                        }
                    }
                }
                arrayList2.add(user);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public final void hl1() {
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        Disposable disposableSubscribe;
        int i = this.i;
        if (i != 1) {
            int i2 = 2;
            if (i == 2) {
                C1DCP c1dcp = this.l;
                C970790bGE c970790bGEDl1 = C1DCD.dl1(this, new ALambdaS984S0100000_48(this, 65));
                c1dcp.getClass();
                C1DCL commonPanelData = C1DCN.LIZ(1, null, c970790bGEDl1, null);
                Intrinsics.checkNotNullParameter(commonPanelData, "commonPanelData");
                int i3 = commonPanelData.LIZ;
                C1DCO<User> c1dco = commonPanelData.LIZIZ;
                C1DCO<User> c1dco2 = commonPanelData.LIZJ;
                if (i3 == 0) {
                    if (c1dco != null) {
                        c1dco.onLoading();
                    }
                } else if (c1dco2 != null) {
                    c1dco2.onLoading();
                }
                C1DCJ c1dcj = new C1DCJ();
                c1dcj.LIZ = AccountProxyService.userService().getCurUserId();
                c1dcj.LIZIZ = AccountProxyService.userService().getCurSecUserId();
                c1dcj.LIZJ = c1dcp.LIZIZ;
                c1dcj.LIZLLL = c1dcp.LIZ;
                c1dcj.LJ = c1dcp.LIZJ;
                c1dcj.LJFF = 1;
                if (C1294110jfi.LIZ("android.permission.READ_CONTACTS")) {
                    i2 = 1;
                }
                c1dcj.LJI = i2;
                c1dcj.LJII = C1294110jfi.LIZIZ();
                c1dcj.LJIIIIZZ = c1dcp.LIZLLL;
                c1dcj.LJIIIZ = c1dcp.LJ;
                C1DCI c1dci = new C1DCI(c1dcj);
                CommonPanelApi.LIZ.getClass();
                Observable<FollowerItemList> observableObserveOn2 = C1316330kFY.LIZ().queryFollowerList(c1dci.LIZ, c1dci.LIZIZ, c1dci.LIZJ, c1dci.LIZLLL, c1dci.LJ, c1dci.LJFF, c1dci.LJI, c1dci.LJII, c1dci.LJIIIIZZ, c1dci.LJIIIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
                c1dcp.LJFF.add(observableObserveOn2.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS53S0301000_48(c1dcp, (C1DCP) 1, (int) null, (C1DCO<User>) c970790bGEDl1, (C1DCO<User>) 0), 74), new AConsumerS135S0100000_48((Function1) new ALambdaS53S0301000_48(c1dcp, (C1DCP) 1, (int) null, (C1DCO<User>) c970790bGEDl1, (C1DCO<User>) 1), 74)));
                return;
            }
            return;
        }
        C1DCR c1dcr = this.f11779m;
        C970790bGE c970790bGEDl12 = C1DCD.dl1(this, new ALambdaS984S0100000_48(this, 66));
        c1dcr.getClass();
        C1DCL commonPanelData2 = C1DCN.LIZ(1, null, c970790bGEDl12, null);
        Intrinsics.checkNotNullParameter(commonPanelData2, "commonPanelData");
        int i4 = commonPanelData2.LIZ;
        C1DCO<User> c1dco3 = commonPanelData2.LIZIZ;
        C1DCO<User> c1dco4 = commonPanelData2.LIZJ;
        if (i4 == 0) {
            if (c1dco3 != null) {
                c1dco3.onLoading();
            }
        } else if (c1dco4 != null) {
            c1dco4.onLoading();
        }
        Observable observableLJIJ = C19391710n2.LIZIZ.LJIJ(c1dcr.LIZ, c1dcr.LIZIZ, 26, false);
        if (observableLJIJ == null || (observableSubscribeOn = observableLJIJ.subscribeOn(Schedulers.io())) == null || (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) == null || (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS53S0301000_48(1, (int) null, (C1DCO<User>) c970790bGEDl12, (C1DCO<User>) c1dcr, (C1DCR) 2), 74), new AConsumerS135S0100000_48((Function1) new ALambdaS92S0201000_48(1, (int) null, (C1DCO<User>) c970790bGEDl12, (C1DCO<User>) 7), 74))) == null) {
            return;
        }
        c1dcr.LIZJ.add(disposableSubscribe);
    }

    public UserSelectCombineViewModel(CommonPanelParams commonPanelParams) {
        Intrinsics.checkNotNullParameter(commonPanelParams, "commonPanelParams");
        this.k = commonPanelParams;
        this.l = new C1DCP(commonPanelParams.getListPageSize());
        this.f11779m = new C1DCR(commonPanelParams.getListPageSize());
    }

    public final void fl1(List<User> list) {
        Iterator<User> it;
        String uid;
        if (this.k.getNeedFilterNotSeeMe() && list != null && (it = list.iterator()) != null) {
            while (it.hasNext()) {
                User next = it.next();
                List<String> list2 = this.f;
                if (next != null) {
                    uid = next.getUid();
                } else {
                    uid = null;
                }
                if (CollectionsKt___CollectionsKt.contains(list2, uid)) {
                    it.remove();
                }
            }
        }
    }

    public final void il1(boolean z) {
        ((ArrayList) this.e).clear();
        Observable<LastSelectInfo> lastSelectData = this.k.getLastSelectData();
        if (lastSelectData != null) {
            lastSelectData.subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS112S0110000_48(this, z, 10), 73), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 339), 73));
        }
    }

    public final void el1(List<User> list) {
        String uid;
        Iterator<User> it = list.iterator();
        while (it.hasNext()) {
            User next = it.next();
            List<User> list2 = this.g;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<User> it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        User next2 = it2.next();
                        String uid2 = null;
                        if (next2 != null) {
                            uid = next2.getUid();
                        } else {
                            uid = null;
                        }
                        if (next != null) {
                            uid2 = next.getUid();
                        }
                        if (Intrinsics.areEqual(uid, uid2)) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        if (this.k.getJustSearchFriends()) {
            Iterator<User> it3 = list.iterator();
            while (it3.hasNext()) {
                User next3 = it3.next();
                if (next3 == null || next3.getFollowStatus() != 2) {
                    it3.remove();
                }
            }
        }
        ((ArrayList) this.g).addAll(list);
    }
}
