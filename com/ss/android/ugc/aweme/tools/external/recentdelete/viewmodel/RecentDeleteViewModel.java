package com.ss.android.ugc.aweme.tools.external.recentdelete.viewmodel;

import X.C1748690vUu;
import X.C21629519e6;
import Y.AConsumerS96S0100000_8;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.recentdelete.RestoreWorkType;
import com.ss.android.ugc.aweme.spi.PrivacyPermissionServiceImpl;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionFailType;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionResponse;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteActionType;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteAwemeApiRx;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteAwemeList;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteManagementMode;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteNetworkState;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteRequestUtils;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S0401100_8;
import kotlin.jvm.internal.ALambdaS113S0101000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class RecentDeleteViewModel extends ViewModel {
    public int b;
    public int c;
    public int d;
    public String l;
    public boolean n;
    public boolean a = true;
    public final MutableLiveData<RecentDeleteAwemeList> e = new MutableLiveData<>(null);
    public final MutableLiveData<RecentDeleteNetworkState> f = new MutableLiveData<>(RecentDeleteNetworkState.Initial);
    public final MutableLiveData<Integer> g = new MutableLiveData<>(Integer.valueOf(RecentDeleteManagementMode.PREVIEW.getMode()));
    public final MutableLiveData<List<String>> h = new MutableLiveData<>();
    public final MutableLiveData<Boolean> i = new MutableLiveData<>(Boolean.FALSE);
    public final MutableLiveData<Long> j = new MutableLiveData<>(0L);
    public final MutableLiveData<Integer> k = new MutableLiveData<>(0);

    /* renamed from: m, reason: collision with root package name */
    public boolean f13121m = true;
    public final Set<Integer> o = new LinkedHashSet();

    public final void Yk1() {
        List<Aweme> awemeList;
        Integer numValueOf;
        RecentDeleteAwemeList value = this.e.getValue();
        if (value != null && (awemeList = value.getAwemeList()) != null && (numValueOf = Integer.valueOf(awemeList.size())) != null && !Intrinsics.areEqual(this.k.getValue(), numValueOf)) {
            this.k.setValue(numValueOf);
        }
    }

    public final void al1(boolean z) {
        int i;
        String nextCursor;
        RecentDeleteAwemeApiRx recentDeleteAwemeApiRx;
        Observable<RecentDeleteAwemeList> observableQueryDeleteRecycleView;
        Observable<RecentDeleteAwemeList> observableSubscribeOn;
        Observable<RecentDeleteAwemeList> observableObserveOn;
        if (z) {
            i = 4;
            RecentDeleteAwemeList value = this.e.getValue();
            if (value == null || (nextCursor = value.getNextCursor()) == null) {
            }
            Lazy lazy = RecentDeleteRequestUtils.LIZ;
            recentDeleteAwemeApiRx = (RecentDeleteAwemeApiRx) RecentDeleteRequestUtils.LIZ.getValue();
            if (recentDeleteAwemeApiRx != null && (observableQueryDeleteRecycleView = recentDeleteAwemeApiRx.queryDeleteRecycleView(nextCursor, 20)) != null && (observableSubscribeOn = observableQueryDeleteRecycleView.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new AConsumerS96S0100000_8(new ALambdaS113S0101000_8(this, i, 6), 40), new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(this, 384), 40));
            }
            this.f.setValue(RecentDeleteNetworkState.Loading);
        }
        i = 1;
        nextCursor = "";
        Lazy lazy2 = RecentDeleteRequestUtils.LIZ;
        recentDeleteAwemeApiRx = (RecentDeleteAwemeApiRx) RecentDeleteRequestUtils.LIZ.getValue();
        if (recentDeleteAwemeApiRx != null) {
            observableObserveOn.subscribe(new AConsumerS96S0100000_8(new ALambdaS113S0101000_8(this, i, 6), 40), new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(this, 384), 40));
        }
        this.f.setValue(RecentDeleteNetworkState.Loading);
    }

    public final void Zk1(int i, List awemeIdList, List list) {
        int size;
        List<Aweme> awemeList;
        List mutableList;
        ArrayList arrayList;
        List listEmptyList;
        long diggCount;
        int size2;
        int iIntValue;
        List<Aweme> awemeList2;
        int size3;
        Intrinsics.checkNotNullParameter(awemeIdList, "awemeIdList");
        if (i == RecentDeleteActionType.DELETE.getValue()) {
            int i2 = this.c;
            int size4 = awemeIdList.size();
            if (list != null) {
                size3 = list.size();
            } else {
                size3 = 0;
            }
            this.c = i2 + (size4 - size3);
        } else if (i == RecentDeleteActionType.RESTORE.getValue()) {
            int i3 = this.d;
            int size5 = awemeIdList.size();
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            this.d = i3 + (size5 - size);
        }
        RecentDeleteAwemeList value = this.e.getValue();
        if (value == null) {
            value = new RecentDeleteAwemeList();
        }
        RecentDeleteAwemeList value2 = this.e.getValue();
        Long lValueOf = null;
        if (value2 != null) {
            awemeList = value2.getAwemeList();
        } else {
            awemeList = null;
        }
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : awemeIdList) {
                if (!list.contains(obj)) {
                    arrayList2.add(obj);
                }
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        } else {
            mutableList = awemeIdList;
        }
        RecentDeleteAwemeList value3 = this.e.getValue();
        if (value3 != null && (awemeList2 = value3.getAwemeList()) != null) {
            arrayList = new ArrayList();
            for (Object obj2 : awemeList2) {
                if (CollectionsKt___CollectionsKt.contains(mutableList, ((Aweme) obj2).getAid())) {
                    arrayList.add(obj2);
                }
            }
            listEmptyList = arrayList;
        } else {
            arrayList = null;
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator it = listEmptyList.iterator();
        while (true) {
            if (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                if (Intrinsics.areEqual(aweme.getAid(), this.l)) {
                    this.n = true;
                }
                if (this.o.size() >= 3) {
                    break;
                }
                if (i == RecentDeleteActionType.RESTORE.getValue()) {
                    if (C21629519e6.LJJJZ(aweme)) {
                        this.o.add(Integer.valueOf(RestoreWorkType.STORY.getValue()));
                    } else if (PrivacyPermissionServiceImpl.LJJLIIIJJIZ().LIZ(aweme)) {
                        this.o.add(Integer.valueOf(RestoreWorkType.PRIVATE.getValue()));
                    } else {
                        Set<Integer> set = this.o;
                        RestoreWorkType restoreWorkType = RestoreWorkType.POST;
                        if (!set.contains(Integer.valueOf(restoreWorkType.getValue()))) {
                            this.o.add(Integer.valueOf(restoreWorkType.getValue()));
                        }
                    }
                }
            } else if (i == RecentDeleteActionType.RESTORE.getValue()) {
                long j = 0;
                if (arrayList != null) {
                    Iterator it2 = arrayList.iterator();
                    j = 0;
                    while (it2.hasNext()) {
                        AwemeStatistics statistics = ((Aweme) it2.next()).getStatistics();
                        if (statistics != null) {
                            diggCount = statistics.getDiggCount();
                        } else {
                            diggCount = 0;
                        }
                        j += diggCount;
                    }
                }
                MutableLiveData<Long> mutableLiveData = this.j;
                Long value4 = mutableLiveData.getValue();
                if (value4 != null) {
                    lValueOf = Long.valueOf(value4.longValue() + j);
                }
                mutableLiveData.setValue(lValueOf);
            }
        }
        if (awemeList != null && C1748690vUu.LIZIZ(awemeList)) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : awemeList) {
                String aid = ((Aweme) obj3).getAid();
                if (!CollectionsKt___CollectionsKt.contains(awemeIdList, aid) || (list != null && CollectionsKt___CollectionsKt.contains(list, aid))) {
                    arrayList3.add(obj3);
                }
            }
            value.setAwemeList(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3));
        }
        if (list != null) {
            size2 = list.size();
        } else {
            size2 = 0;
        }
        this.e.setValue(value);
        this.h.setValue(list);
        MutableLiveData<Integer> mutableLiveData2 = this.k;
        Integer value5 = mutableLiveData2.getValue();
        if (value5 != null) {
            iIntValue = (value5.intValue() - awemeIdList.size()) + size2;
        } else {
            iIntValue = 0;
        }
        mutableLiveData2.setValue(Integer.valueOf(Math.max(0, iIntValue)));
    }

    public final void bl1(List<String> awemeIdList, int i, Function2<? super Integer, ? super Integer, Unit> response, Function2<? super Integer, ? super Boolean, Unit> actionLoadingListener) {
        Observable<RecentDeleteActionResponse> observableQueryDeleteRecycleAction;
        Observable<RecentDeleteActionResponse> observableSubscribeOn;
        Observable<RecentDeleteActionResponse> observableObserveOn;
        RecentDeleteAwemeList value;
        List<Aweme> awemeList;
        Object next;
        AwemeStatus status;
        Intrinsics.checkNotNullParameter(awemeIdList, "awemeIdList");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(actionLoadingListener, "actionLoadingListener");
        if (awemeIdList.size() == 1 && (value = this.e.getValue()) != null && (awemeList = value.getAwemeList()) != null) {
            Iterator<T> it = awemeList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((Aweme) next).getAid(), awemeIdList.get(0))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Aweme aweme = (Aweme) next;
            if (aweme != null && (status = aweme.getStatus()) != null && status.getDisableSoftRecovery() == 1) {
                Zk1(i, awemeIdList, awemeIdList);
                response.invoke(Integer.valueOf(i), Integer.valueOf(RecentDeleteActionFailType.DISABLE_SOFT_RECOVERY.getValue()));
                return;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        actionLoadingListener.invoke(Integer.valueOf(i), Boolean.TRUE);
        Integer value2 = this.g.getValue();
        int mode = RecentDeleteManagementMode.MANAGE.getMode();
        if (value2 != null && value2.intValue() == mode) {
            Lazy lazy = RecentDeleteRequestUtils.LIZ;
            String awemeIdList2 = FormatExtensionKtKt.toJSONString(awemeIdList);
            Intrinsics.checkNotNullParameter(awemeIdList2, "awemeIdList");
            RecentDeleteAwemeApiRx recentDeleteAwemeApiRx = (RecentDeleteAwemeApiRx) RecentDeleteRequestUtils.LIZ.getValue();
            if (recentDeleteAwemeApiRx != null && (observableQueryDeleteRecycleAction = recentDeleteAwemeApiRx.queryDeleteRecycleAction(awemeIdList2, i)) != null && (observableSubscribeOn = observableQueryDeleteRecycleAction.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new AConsumerS96S0100000_8(new ALambdaS0S0401100_8((List) awemeIdList, (List<String>) this, (RecentDeleteViewModel) i, (int) response, (Function2<? super Integer, ? super Integer, Unit>) actionLoadingListener, (Function2<? super Integer, ? super Boolean, Unit>) jCurrentTimeMillis, 0L), 40), new AConsumerS96S0100000_8(new ALambdaS0S0401100_8(this, (RecentDeleteViewModel) response, (Function2<? super Integer, ? super Integer, Unit>) i, (int) actionLoadingListener, (Function2<? super Integer, ? super Boolean, Unit>) jCurrentTimeMillis, (long) awemeIdList, (List<String>) 1), 40));
            }
        }
    }
}
