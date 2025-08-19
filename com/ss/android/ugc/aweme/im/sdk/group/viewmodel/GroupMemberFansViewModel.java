package com.ss.android.ugc.aweme.im.sdk.group.viewmodel;

import X.AbstractC1023460cdB;
import X.AbstractC397190Fb0;
import X.C0FQE;
import X.C0XH9;
import X.C1750380vXd;
import X.C1842730xwa;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.group.model.FollowerSearchResponse;
import com.ss.android.ugc.aweme.im.sdk.group.model.SearchUser;
import com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberFansViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS76S0210000_8;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupMemberFansViewModel extends AbstractC397190Fb0<IMContact> implements C0XH9 {

    /* renamed from: t, reason: collision with root package name */
    public String f10741t;
    public BaseListPresenter<AbstractC1023460cdB<User, FollowerItemList>> v;
    public boolean w;
    public List<? extends IMContact> u = CollectionsKt__CollectionsKt.emptyList();
    public final C1842730xwa x = new C1842730xwa();
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 522));
    public final Lazy z = LazyKt__LazyJVMKt.lazy((GroupMemberFansViewModel$searchHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.im.sdk.group.viewmodel.GroupMemberFansViewModel$searchHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "GroupMemberFansViewModel$searchHandler$2_invoke");
            return transmitHandler;
        }
    });

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<User> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        fl1();
    }

    @Override // X.C0XH9
    public final void showLoading() {
        il1();
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        yl1(new ALambdaS867S0100000_36(this, 523));
    }

    @Override // X.AbstractC397190Fb0
    public final void refresh() {
        List mutableList;
        List<IMContact> value = this.g.getValue();
        if (value != null && !value.isEmpty()) {
            MutableLiveData<List<IMContact>> mutableLiveData = this.g;
            mutableLiveData.postValue(mutableLiveData.getValue());
            List<IMContact> value2 = this.g.getValue();
            if (value2 != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) value2);
            } else {
                mutableList = null;
            }
            jl1(mutableList, this.w);
            return;
        }
        String str = this.f10741t;
        if (str != null) {
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            GroupMemberManager.LJIIL(str, new ALambdaS892S0100000_8(this, 262));
        }
        BaseListPresenter<AbstractC1023460cdB<User, FollowerItemList>> baseListPresenterXl1 = xl1();
        if (baseListPresenterXl1 == null) {
            return;
        }
        baseListPresenterXl1.sendRequest(1);
    }

    public final BaseListPresenter<AbstractC1023460cdB<User, FollowerItemList>> xl1() {
        String uid;
        String secUid;
        String uid2;
        String secUid2;
        BaseListPresenter<AbstractC1023460cdB<User, FollowerItemList>> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            return baseListPresenter;
        }
        User userLIZIZ = C0FQE.LIZIZ();
        if (userLIZIZ != null && (uid2 = userLIZIZ.getUid()) != null && uid2.length() != 0 && (secUid2 = userLIZIZ.getSecUid()) != null && secUid2.length() != 0) {
            AbstractC1023460cdB<User, FollowerItemList> abstractC1023460cdBCreateFollowerFetchModel = PlatformAbility.LIZIZ.getProfile().createFollowerFetchModel(userLIZIZ.getUid(), userLIZIZ.getSecUid());
            if (abstractC1023460cdBCreateFollowerFetchModel == null) {
                CrashlyticsWrapper.log("GroupFansViewModel validateFollowPresenter model null");
                return null;
            }
            BaseListPresenter<AbstractC1023460cdB<User, FollowerItemList>> baseListPresenter2 = new BaseListPresenter<>();
            this.v = baseListPresenter2;
            Intrinsics.checkNotNull(baseListPresenter2);
            baseListPresenter2.bindModel(abstractC1023460cdBCreateFollowerFetchModel);
            BaseListPresenter<AbstractC1023460cdB<User, FollowerItemList>> baseListPresenter3 = this.v;
            Intrinsics.checkNotNull(baseListPresenter3);
            baseListPresenter3.LJJ(this);
            return this.v;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupFansViewModel validateFollowPresenter uid or secUid null: ");
        if (userLIZIZ != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(", ");
        if (userLIZIZ != null) {
            secUid = userLIZIZ.getSecUid();
        } else {
            secUid = null;
        }
        sb.append(secUid);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        return null;
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        yl1(new ALambdaS561S0200000_36(this, exc, 100));
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        yl1(new ALambdaS561S0200000_36(this, exc, 101));
    }

    public final void Al1(Function0<Unit> function0) {
        Integer value = this.l.getValue();
        if (value != null && 1 == value.intValue()) {
            function0.invoke();
        }
    }

    public final void yl1(Function0<Unit> function0) {
        Integer value = this.l.getValue();
        if (value != null && value.intValue() == 0) {
            function0.invoke();
        }
    }

    @Override // X.AbstractC397190Fb0
    public final void search(String str) {
        if ((str == null || str.length() == 0) && this != null) {
            return;
        }
        this.n.setValue(str);
        C1842730xwa c1842730xwa = this.x;
        Intrinsics.checkNotNull(str);
        c1842730xwa.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1842730xwa.LIZ = str;
        this.x.LIZIZ = 0;
        il1();
        QmiHandler.removeCallbacks2((Handler) this.z.getValue(), (Runnable) this.y.getValue());
        ((Handler) this.z.getValue()).postDelayed((Runnable) this.y.getValue(), 150L);
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<User> list, boolean z) {
        yl1(new ALambdaS76S0210000_8(this, (GroupMemberFansViewModel) z, (boolean) list, (List<User>) 1));
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<User> list, boolean z) {
        yl1(new ALambdaS76S0210000_8(this, (GroupMemberFansViewModel) z, (boolean) list, (List<User>) 2));
    }

    public final void zl1(final int i, final String str) {
        Single.fromObservable(C1750380vXd.LIZ.searchFollowers(str, i, 15, "")).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<FollowerSearchResponse>() { // from class: X.0xwb
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                CrashlyticsWrapper.logException(e);
                if (!Intrinsics.areEqual(str, this.x.LIZ)) {
                    return;
                }
                if (i > 0) {
                    GroupMemberFansViewModel groupMemberFansViewModel = this;
                    groupMemberFansViewModel.getClass();
                    groupMemberFansViewModel.Al1(new ALambdaS561S0200000_36(groupMemberFansViewModel, e, 99));
                } else {
                    GroupMemberFansViewModel groupMemberFansViewModel2 = this;
                    groupMemberFansViewModel2.getClass();
                    groupMemberFansViewModel2.Al1(new ALambdaS561S0200000_36(groupMemberFansViewModel2, e, 98));
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(FollowerSearchResponse followerSearchResponse) {
                List mutableList;
                FollowerSearchResponse response = followerSearchResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                if (Intrinsics.areEqual(str, this.x.LIZ)) {
                    response.getClass();
                    this.x.getClass();
                    this.x.LIZIZ = response.getCursor();
                    List<SearchUser> data = response.getData();
                    if (data != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : data) {
                            if (((SearchUser) obj).getUser() != null) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            SearchUser searchUser = (SearchUser) it.next();
                            IMUser.Companion companion = IMUser.Companion;
                            User user = searchUser.getUser();
                            Intrinsics.checkNotNull(user);
                            IMUser iMUserFromUser = companion.fromUser(user);
                            Intrinsics.checkNotNull(iMUserFromUser, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMContact");
                            arrayList2.add(iMUserFromUser);
                        }
                        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                    } else {
                        mutableList = null;
                    }
                    if (i > 0) {
                        GroupMemberFansViewModel groupMemberFansViewModel = this;
                        boolean hasMore = response.getHasMore();
                        groupMemberFansViewModel.getClass();
                        groupMemberFansViewModel.Al1(new ALambdaS76S0210000_8(groupMemberFansViewModel, (GroupMemberFansViewModel) mutableList, (List<IMContact>) hasMore, true));
                        return;
                    }
                    GroupMemberFansViewModel groupMemberFansViewModel2 = this;
                    boolean hasMore2 = response.getHasMore();
                    groupMemberFansViewModel2.getClass();
                    groupMemberFansViewModel2.Al1(new ALambdaS76S0210000_8(groupMemberFansViewModel2, (GroupMemberFansViewModel) mutableList, (List<IMContact>) hasMore2, true));
                }
            }
        });
    }
}
