package com.ss.android.ugc.aweme.mix.component;

import X.C1699130uCy;
import X.InterfaceC1659530tB6;
import Y.AObjectS170S0100000_33;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.mix.api.MixWatchedReportApi;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MixSeenReportComponent extends AbsFeedComponent {
    public static String n;
    public static final Lazy<MixWatchedReportApi> o = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS331S0000000_33.get$arr$(497));
    public boolean j;
    public final List<WeakReference<Disposable>> k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS170S0100000_33 f11295m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MixSeenReportComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        if (this.j) {
            this.j = false;
            LiveData liveData = (LiveData) this.l.getValue();
            if (liveData != null) {
                liveData.removeObserver(this.f11295m);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDetach() {
        Iterator<WeakReference<Disposable>> it = this.k.iterator();
        while (it.hasNext()) {
            Disposable disposable = it.next().get();
            if (disposable != null && (!disposable.isDisposed())) {
                disposable.dispose();
            }
        }
        ((ArrayList) this.k).clear();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        String aid;
        MixStruct mixInfo;
        if (!AccountProxyService.userService().isLogin()) {
            return;
        }
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, n) && currentAweme != null && (((mixInfo = currentAweme.getMixInfo()) != null && mixInfo.mixType == 0) || C1699130uCy.LJIIJJI(currentAweme))) {
            if (!this.j) {
                this.j = true;
                LiveData liveData = (LiveData) this.l.getValue();
                if (liveData != null) {
                    liveData.observeForever(this.f11295m);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.j) {
            return;
        }
        this.j = false;
        LiveData liveData2 = (LiveData) this.l.getValue();
        if (liveData2 == null) {
            return;
        }
        liveData2.removeObserver(this.f11295m);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixSeenReportComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = new ArrayList();
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 540));
        this.f11295m = new AObjectS170S0100000_33(this, 274);
    }
}
