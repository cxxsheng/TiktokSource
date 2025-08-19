package com.ss.android.ugc.aweme.im.search.coordinator;

import X.C1857240yJz;
import X.C1857290yK4;
import X.C546620LPd;
import X.C559650LqS;
import X.C559670LqU;
import X.C559680LqV;
import X.InterfaceC546600LPb;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.search.repository.SearchRepository;
import com.ss.android.ugc.aweme.im.search.ui.LoadMoreStatus;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public final class SearchCoordinator {
    public final Function0<Unit> LIZ;
    public final Function1<C546620LPd<C1857240yJz>, Unit> LIZIZ;
    public final Function1<C546620LPd<C559680LqV>, Unit> LIZJ;
    public final Function1<C546620LPd<C559670LqU>, Unit> LIZLLL;
    public final Function1<C559670LqU, Unit> LJ;
    public final Function1<C546620LPd<C1857290yK4>, Unit> LJFF;
    public final Function1<C546620LPd<C559670LqU>, Unit> LJI;
    public final MutableLiveData<LoadMoreStatus> LJII;
    public final InterfaceC546600LPb LJIIIIZZ;
    public final SearchRepository LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public Job LJIJ;
    public Job LJIJI;

    public final C559650LqS LIZIZ() {
        return (C559650LqS) this.LJIILIIL.getValue();
    }

    public final void LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJII.setValue(LoadMoreStatus.LOADING);
        LIZIZ().LIZIZ = this.LJIIZILJ;
        this.LJIJI = BuildersKt__Builders_commonKt.launch$default(this.LJIIIIZZ.dI0(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SearchCoordinator$loadMoreConversationMsg$1(this, key, null), 2, null);
    }

    public final void LJ(String str) {
        Job job = this.LJIJI;
        boolean z = false;
        if (job != null && job.isActive()) {
            z = true;
        }
        if (!z) {
            this.LJIJ = BuildersKt__Builders_commonKt.launch$default(this.LJIIIIZZ.dI0(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SearchCoordinator$startSearchFromServer$2(this, str, null), 2, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(this.LJIIIIZZ.dI0(), Dispatchers.getMain(), null, new SearchCoordinator$startSearchFromServer$1(this, null), 2, null);
        }
    }

    public static void LIZ(SearchCoordinator searchCoordinator, C546620LPd c546620LPd) {
        int size;
        boolean z;
        List listSubList;
        searchCoordinator.getClass();
        List<? extends T> list = c546620LPd.LJIIJJI;
        if (list != 0) {
            size = list.size();
        } else {
            size = 0;
        }
        if (size > 3) {
            z = true;
        } else {
            z = false;
        }
        c546620LPd.LJIIIZ = z;
        if (size > 3) {
            List<? extends T> list2 = c546620LPd.LJIIJJI;
            if (list2 != 0) {
                listSubList = list2.subList(0, 3);
            } else {
                listSubList = null;
            }
            c546620LPd.LJIIJJI = listSubList;
        }
    }

    public final void LIZLLL(int i, String str) {
        if (Intrinsics.areEqual(str, this.LJIILLIIL)) {
            return;
        }
        Job job = this.LJIJI;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.LJIJ;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.LJIILLIIL = str;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                this.LJIJI = BuildersKt__Builders_commonKt.launch$default(this.LJIIIIZZ.dI0(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SearchCoordinator$startSearchNotice$1(this, str, null), 2, null);
                                return;
                            }
                            return;
                        } else {
                            this.LJII.setValue(LoadMoreStatus.LOADING);
                            LIZIZ().LIZIZ = this.LJIIZILJ;
                            this.LJIJI = BuildersKt__Builders_commonKt.launch$default(this.LJIIIIZZ.dI0(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SearchCoordinator$startSearchConversationMsg$1(this, str, null), 2, null);
                            return;
                        }
                    }
                    this.LJIJI = BuildersKt__Builders_commonKt.launch$default(this.LJIIIIZZ.dI0(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SearchCoordinator$startSearchConversation$1(this, str, null), 2, null);
                    return;
                }
                this.LJIJI = BuildersKt__Builders_commonKt.launch$default(this.LJIIIIZZ.dI0(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SearchCoordinator$startSearchGroup$1(this, str, null), 2, null);
                return;
            }
            this.LJIJI = BuildersKt__Builders_commonKt.launch$default(this.LJIIIIZZ.dI0(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SearchCoordinator$startSearchContact$1(this, str, null), 2, null);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            LJ(str);
            return;
        }
        Job job3 = this.LJIJI;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.LJIJI = BuildersKt__Builders_commonKt.launch$default(this.LJIIIIZZ.dI0(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SearchCoordinator$startSearchAll$1(this, str, null), 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchCoordinator(Function0<Unit> dataUpdateCallback, Function1<? super C546620LPd<C1857240yJz>, Unit> updateContactsCallback, Function1<? super C546620LPd<C559680LqV>, Unit> updateGroupsCallback, Function1<? super C546620LPd<C559670LqU>, Unit> updateConversationsCallback, Function1<? super C559670LqU, Unit> updateTopConversationCallback, Function1<? super C546620LPd<C1857290yK4>, Unit> updateNoticeCallback, Function1<? super C546620LPd<C559670LqU>, Unit> updateServerConversationsCallback, MutableLiveData<LoadMoreStatus> loadMoreStatusLiveData, InterfaceC546600LPb imSearchViewModelApi) {
        Intrinsics.checkNotNullParameter(dataUpdateCallback, "dataUpdateCallback");
        Intrinsics.checkNotNullParameter(updateContactsCallback, "updateContactsCallback");
        Intrinsics.checkNotNullParameter(updateGroupsCallback, "updateGroupsCallback");
        Intrinsics.checkNotNullParameter(updateConversationsCallback, "updateConversationsCallback");
        Intrinsics.checkNotNullParameter(updateTopConversationCallback, "updateTopConversationCallback");
        Intrinsics.checkNotNullParameter(updateNoticeCallback, "updateNoticeCallback");
        Intrinsics.checkNotNullParameter(updateServerConversationsCallback, "updateServerConversationsCallback");
        Intrinsics.checkNotNullParameter(loadMoreStatusLiveData, "loadMoreStatusLiveData");
        Intrinsics.checkNotNullParameter(imSearchViewModelApi, "imSearchViewModelApi");
        this.LIZ = dataUpdateCallback;
        this.LIZIZ = updateContactsCallback;
        this.LIZJ = updateGroupsCallback;
        this.LIZLLL = updateConversationsCallback;
        this.LJ = updateTopConversationCallback;
        this.LJFF = updateNoticeCallback;
        this.LJI = updateServerConversationsCallback;
        this.LJII = loadMoreStatusLiveData;
        this.LJIIIIZZ = imSearchViewModelApi;
        this.LJIIIZ = new SearchRepository();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 573));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 575));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 574));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 576));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 577));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 578));
    }
}
