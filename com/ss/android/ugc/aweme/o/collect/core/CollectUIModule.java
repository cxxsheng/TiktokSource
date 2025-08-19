package com.ss.android.ugc.aweme.o.collect.core;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.favorites.model.CollectsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.collect.core.CollectViewModel;
import com.ss.android.ugc.aweme.o.common.logger.LoggerType;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS52S0210000_28;
import kotlin.jvm.internal.ALambdaS604S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CollectUIModule extends QUIModule {
    public final List<QUIModule> a;
    public final QGroupPresenter b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CollectUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        return frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CollectUIModule(final String host, final String enterMethod, final boolean z, int i, List<? extends QUIModule> list, List<? extends QIPresenter> list2) {
        super(i);
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.a = list;
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new BaseCollectPresenter(host, enterMethod, z) { // from class: X.0ku8
            public final String j;
            public final String k;
            public final boolean l;

            @Override // com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter
            public final void LJJIJL(QModel model, InterfaceC1319840kLD collectParams) {
                String aid;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(collectParams, "collectParams");
                super.LJJIJL(model, collectParams);
                final CollectViewModel collectViewModel = this.i;
                if (collectViewModel != null) {
                    C1341530kuC c1341530kuC = collectViewModel.f;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unbind, host=");
                    sb.append(collectViewModel.a);
                    sb.append(", aid=");
                    InterfaceC1319840kLD interfaceC1319840kLD = collectViewModel.b;
                    if (interfaceC1319840kLD != null && (aweme = interfaceC1319840kLD.getAweme()) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    C1341530kuC.LIZJ(c1341530kuC, "CollectViewModel", StringBuilderCache.release(sb));
                    Iterator it = ((ArrayList) collectViewModel.i).iterator();
                    while (it.hasNext()) {
                        ((Function0) it.next()).invoke();
                    }
                    ((ArrayList) collectViewModel.i).clear();
                    CollectClient<C1341050ktQ, C1341130ktY, InterfaceC1340780ksz, CollectsResponse> collectClient = collectViewModel.h;
                    if (collectClient != null) {
                        collectClient.LJIIIZ();
                    }
                    collectViewModel.h = null;
                    ThreadUtils.LIZIZ(new Runnable() { // from class: X.0kuA
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            collectViewModel.d.setValue(null);
                        }
                    });
                }
            }

            @Override // com.ss.android.ugc.aweme.o.collect.core.BaseCollectPresenter
            public final void LJJIJIL(QModel model, InterfaceC1319840kLD collectParams) {
                Function0<Unit> function0LJFF;
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(collectParams, "collectParams");
                super.LJJIJIL(model, collectParams);
                CollectViewModel collectViewModel = this.i;
                if (collectViewModel != null) {
                    String host2 = this.j;
                    Context context = getQContext().context();
                    String enterMethod2 = this.k;
                    boolean z2 = this.l;
                    LifecycleOwner lifecycle = getQContext().lifecycleOwner();
                    Intrinsics.checkNotNullParameter(host2, "host");
                    Intrinsics.checkNotNullParameter(enterMethod2, "enterMethod");
                    Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                    C1341530kuC c1341530kuC = collectViewModel.f;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bind, host=");
                    sb.append(host2);
                    sb.append(", aid=");
                    sb.append(collectParams.getAweme().getAid());
                    C1341530kuC.LIZJ(c1341530kuC, "CollectViewModel", StringBuilderCache.release(sb));
                    collectViewModel.a = host2;
                    collectViewModel.b = collectParams;
                    collectViewModel.c = new WeakReference<>(context);
                    collectViewModel.f = C1341520kuB.LIZ(host2, LoggerType.COLLECT);
                    CollectClient<C1341050ktQ, C1341130ktY, InterfaceC1340780ksz, CollectsResponse> collectClientLIZ = C1341280ktn.LIZ(host2, new ALambdaS52S0210000_28(z2, collectViewModel, collectParams, 1));
                    collectViewModel.h = collectClientLIZ;
                    collectClientLIZ.LIZ(collectViewModel.j, new C1341130ktY(collectParams.getAweme()), collectParams.getEnterFrom(), enterMethod2, lifecycle);
                    CollectClient<C1341050ktQ, C1341130ktY, InterfaceC1340780ksz, CollectsResponse> collectClient = collectViewModel.h;
                    if (collectClient != null && (function0LJFF = collectClient.LJFF(new ALambdaS604S0200000_28(collectViewModel, collectParams, 6))) != null) {
                        ((ArrayList) collectViewModel.i).add(function0LJFF);
                    }
                }
            }

            {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                this.j = host;
                this.k = enterMethod;
                this.l = z;
            }
        });
        if (list2 != null) {
            Iterator<? extends QIPresenter> it = list2.iterator();
            while (it.hasNext()) {
                qGroupPresenter.add(it.next());
            }
        }
        this.b = qGroupPresenter;
    }
}
