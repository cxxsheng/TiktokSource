package com.ss.android.ugc.aweme.storytab.listdata;

import X.C03WC;
import X.C1D0R;
import X.C2253121D0p;
import X.C2253271D1e;
import X.C512520Jwd;
import X.InterfaceC2252991D0c;
import Y.AConsumerS135S0100000_48;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabStatus;
import com.ss.android.ugc.aweme.storytab.listdata.StoryTabPostDataManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes44.dex */
public final class StoryTabSocialTabRepo implements InterfaceC2252991D0c {
    public final StoryTabPostDataManager LIZ;
    public final Lazy LIZIZ;
    public final MutableLiveData<SocialTabStatus> LIZJ;
    public final MutableLiveData<SocialTabLoadMoreStatus> LIZLLL;

    @Override // X.InterfaceC2252991D0c
    public final MutableLiveData LJJJI() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2252991D0c
    public final MutableLiveData Zh() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2252991D0c
    public final MutableLiveData bi() {
        return this.LIZ.LIZJ;
    }

    @Override // X.InterfaceC2252991D0c
    public final void refresh() {
        this.LIZ.LJIIJJI();
    }

    @Override // X.InterfaceC2252991D0c
    public final LiveData<List<Object>> getDataList() {
        LiveData<List<Object>> liveData = (LiveData) this.LIZIZ.getValue();
        Intrinsics.checkNotNull(liveData, "null cannot be cast to non-null type androidx.lifecycle.LiveData<kotlin.collections.List<kotlin.Any>>");
        return liveData;
    }

    @Override // X.InterfaceC2252991D0c
    public final boolean isLoading() {
        return this.LIZ.LIZLLL.getValue() instanceof C1D0R;
    }

    @Override // X.InterfaceC2252991D0c
    public final void loadMore() {
        StoryTabPostDataManager storyTabPostDataManager = this.LIZ;
        storyTabPostDataManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMore, isLoading:");
        sb.append(storyTabPostDataManager.LIZLLL.getValue() instanceof C1D0R);
        C2253271D1e.LJ("post_data", StringBuilderCache.release(sb));
        if (!(storyTabPostDataManager.LIZLLL.getValue() instanceof C1D0R)) {
            storyTabPostDataManager.LIZLLL.postValue(new C1D0R());
            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) storyTabPostDataManager.LJFF.getValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new StoryTabPostDataManager$loadMore$1(storyTabPostDataManager, null), 2, null);
        }
    }

    public StoryTabSocialTabRepo(C2253121D0p socialTabContext) {
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        StoryTabPostDataManager storyTabPostDataManager = new StoryTabPostDataManager(socialTabContext.LIZIZ());
        this.LIZ = storyTabPostDataManager;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 561));
        this.LIZJ = new MutableLiveData<>();
        this.LIZLLL = new MutableLiveData<>();
        storyTabPostDataManager.LIZLLL.observe(socialTabContext.LIZLLL, new C512520Jwd(new ALambdaS932S0100000_48(this, 459)));
    }

    @Override // X.InterfaceC2252991D0c
    public final void ai(final C2253121D0p socialTabContext) {
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        StoryTabPostDataManager storyTabPostDataManager = this.LIZ;
        LifecycleOwner lifecycleOwner = socialTabContext.LIZLLL;
        storyTabPostDataManager.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Disposable disposableSubscribe = storyTabPostDataManager.LJ.LIZJ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(storyTabPostDataManager, 458), 99));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C03WC.LIZIZ(disposableSubscribe, lifecycleOwner);
        socialTabContext.LIZLLL.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1D0M
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                } else if (event == Lifecycle.Event.ON_CREATE) {
                    onCreate();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
            public final void onCreate() {
                StoryTabPostDataManager storyTabPostDataManager2 = this.a.LIZ;
                storyTabPostDataManager2.getClass();
                EventBusWrapper.register(storyTabPostDataManager2);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                StoryTabPostDataManager storyTabPostDataManager2 = this.a.LIZ;
                CoroutineScopeKt.cancel$default((CoroutineScope) storyTabPostDataManager2.LJFF.getValue(), null, 1, null);
                EventBusWrapper.unregister(storyTabPostDataManager2);
                socialTabContext.LIZLLL.getLifecycle().removeObserver(this);
            }
        });
    }
}
