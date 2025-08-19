package com.ss.android.ugc.aweme.marketing.impl.preload;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.marketing.impl.preload.BtmPageCallback;
import com.ss.android.ugc.aweme.marketing.impl.preload.MarketingPreloadServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class BtmPageCallback implements IBtmPageCallback {
    public final MarketingPreloadServiceImpl LIZ;
    public final Lazy LIZIZ;

    @Override // com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback
    public final void onPageCreated(Object obj) {
    }

    @Override // com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback
    public final void onPageDestroyed(Object obj) {
    }

    @Override // com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback
    public final void onPagePaused(Object obj) {
    }

    public BtmPageCallback(MarketingPreloadServiceImpl service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = service;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(362));
    }

    @Override // com.bytedance.android.btm.api.page.lifecycle.IBtmPageCallback
    public final void onPageResumed(final Object obj) {
        ExecutorService executorService;
        if (obj != null && (executorService = (ExecutorService) this.LIZIZ.getValue()) != null) {
            executorService.submit(new Runnable() { // from class: X.0evj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BtmPageInfo btmPageInfo;
                    String pageBtm;
                    BtmPageCallback btmPageCallback = this.a;
                    WeakReference weakReference = new WeakReference(obj);
                    btmPageCallback.getClass();
                    Object obj2 = weakReference.get();
                    if (obj2 != null && (btmPageInfo = BtmSDK.INSTANCE.getBtmPageInfo(PageFinder.via(obj2))) != null && (pageBtm = btmPageInfo.getPageBtm()) != null) {
                        final MarketingPreloadServiceImpl marketingPreloadServiceImpl = btmPageCallback.LIZ;
                        marketingPreloadServiceImpl.getClass();
                        Iterator<Function1<String, Unit>> it = marketingPreloadServiceImpl.LJFF.iterator();
                        while (it.hasNext()) {
                            it.next().invoke(pageBtm);
                        }
                        if (marketingPreloadServiceImpl.LJFF.isEmpty()) {
                            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0evi
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    BtmSDK.INSTANCE.unregisterBtmPageCallback((BtmPageCallback) marketingPreloadServiceImpl.LIZJ.getValue());
                                }
                            });
                        }
                    }
                }
            });
        }
    }
}
