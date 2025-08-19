package com.ss.android.ugc.aweme.o.share.core;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.common.logger.LoggerType;
import com.ss.android.ugc.aweme.o.share.core.ShareViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShareUIModule extends QUIModule {
    public final List<QUIModule> a;
    public final QGroupPresenter b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ShareUIModule";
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
    public ShareUIModule(final String host, int i, List<? extends QUIModule> list, List<? extends QIPresenter> list2) {
        super(i);
        Intrinsics.checkNotNullParameter(host, "host");
        this.a = list;
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        qGroupPresenter.add(new BaseSharePresenter(host) { // from class: X.0l15
            public final String j;

            {
                Intrinsics.checkNotNullParameter(host, "host");
                this.j = host;
            }

            @Override // com.ss.android.ugc.aweme.o.share.core.BaseSharePresenter
            public final void LJJIJIIJIL(QModel model, InterfaceC1319850kLE shareParams) {
                String aid;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(shareParams, "shareParams");
                super.LJJIJIIJIL(model, shareParams);
                final ShareViewModel shareViewModel = this.i;
                if (shareViewModel != null) {
                    EventBusWrapper.unregister(shareViewModel);
                    C1341530kuC c1341530kuC = shareViewModel.f;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unbind, host=");
                    sb.append(shareViewModel.a);
                    sb.append(", aid=");
                    InterfaceC1319850kLE interfaceC1319850kLE = shareViewModel.b;
                    if (interfaceC1319850kLE != null && (aweme = interfaceC1319850kLE.getAweme()) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    C1341530kuC.LIZJ(c1341530kuC, "ShareViewModel", StringBuilderCache.release(sb));
                    ThreadUtils.LIZIZ(new Runnable() { // from class: X.0l16
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            shareViewModel.d.setValue(null);
                        }
                    });
                }
            }

            @Override // com.ss.android.ugc.aweme.o.share.core.BaseSharePresenter
            public final void LJJIJ(QModel model, InterfaceC1319850kLE shareParams) {
                long shareCount;
                String strLIZIZ;
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(shareParams, "shareParams");
                super.LJJIJ(model, shareParams);
                ShareViewModel shareViewModel = this.i;
                if (shareViewModel != null) {
                    String host2 = this.j;
                    QContext qContext = getQContext();
                    Intrinsics.checkNotNullParameter(host2, "host");
                    EventBusWrapper.register(shareViewModel);
                    C1341530kuC c1341530kuCLIZ = C1341520kuB.LIZ(host2, LoggerType.SHARE);
                    shareViewModel.f = c1341530kuCLIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bind, host=");
                    sb.append(host2);
                    sb.append(", aid=");
                    sb.append(shareParams.getAweme().getAid());
                    C1341530kuC.LIZJ(c1341530kuCLIZ, "ShareViewModel", StringBuilderCache.release(sb));
                    shareViewModel.a = host2;
                    shareViewModel.b = shareParams;
                    shareViewModel.c = new WeakReference<>(qContext);
                    AwemeStatistics statistics = shareParams.getAweme().getStatistics();
                    if (statistics != null) {
                        shareCount = statistics.getShareCount();
                    } else {
                        shareCount = 0;
                    }
                    long jMax = Math.max(0L, shareCount);
                    MutableLiveData<C1345840l19> mutableLiveData = shareViewModel.d;
                    if (jMax > 0) {
                        strLIZIZ = C1HGI.LIZIZ(jMax);
                    } else {
                        strLIZIZ = "分享";
                    }
                    Intrinsics.checkNotNull(strLIZIZ);
                    mutableLiveData.postValue(new C1345840l19(strLIZIZ, jMax));
                }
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
