package com.bytedance.ug.sdk.luckydog.base.container;

import X.C205009153s;
import X.C828710WWc;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.base.pagecollect.PageMemCollectManager;
import com.bytedance.ug.sdk.luckydog.base.pagerelease.ContainerInfo;
import com.bytedance.ug.sdk.luckydog.base.pagerelease.PageReleaseManager;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleListener;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS167S1200000_41;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class LuckyDogContainerService implements ILuckyDogContainerLifeCycleService, WeakHandler.IHandler {
    public final WeakHandler a;
    public final List<ILuckyDogContainerLifeCycleListener> b;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // com.bytedance.ug.sdk.service.IUgService
    public final String name() {
        return "LuckyDogContainerService";
    }

    public LuckyDogContainerService() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "LuckyDogContainerService_<init>_handler");
        this.a = weakHandler;
        this.b = new ArrayList();
    }

    public final void LIZ(final Function0<Unit> function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            function0.invoke();
        } else {
            this.a.post(new Runnable() { // from class: X.07nj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Intrinsics.checkExpressionValueIsNotNull(function0.invoke(), "invoke(...)");
                }
            });
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService
    public final void registerListener(ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerListener : ");
        sb.append(iLuckyDogContainerLifeCycleListener);
        LuckyDogLogger.d("LuckyCatContainerLifeCycleManager", StringBuilderCache.release(sb));
        LIZ(new ALambdaS566S0200000_41(this, iLuckyDogContainerLifeCycleListener, 62));
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService
    public final void unRegister(ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unRegister : ");
        sb.append(iLuckyDogContainerLifeCycleListener);
        LuckyDogLogger.d("LuckyCatContainerLifeCycleManager", StringBuilderCache.release(sb));
        LIZ(new ALambdaS566S0200000_41(this, iLuckyDogContainerLifeCycleListener, 63));
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleListener
    public final void onPageCreated(String str, Bundle bundle) {
        LuckyDogLogger.d("LuckyCatContainerLifeCycleManager", "onPageCreated");
        LifecycleSDK.getTopActivity();
        LIZ(new ALambdaS167S1200000_41(this, str, bundle, 6));
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleListener
    public final void onPageDestroy(String str, Bundle bundle) {
        LuckyDogLogger.d("LuckyCatContainerLifeCycleManager", "onPageDestroy");
        LIZ(new ALambdaS167S1200000_41(this, str, bundle, 7));
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleListener
    public final void onPageShow(String str, Bundle bundle) {
        LuckyDogLogger.d("LuckyCatContainerLifeCycleManager", "onPageShow");
        LIZ(new ALambdaS167S1200000_41(this, str, bundle, 9));
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        boolean z;
        PageMemCollectManager.g.getClass();
        String strLIZIZ = C828710WWc.LIZIZ(uri.toString());
        boolean z2 = true;
        if (strLIZIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && iKitViewService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoadUriSuccess path:");
            sb.append(strLIZIZ);
            LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb));
            C205009153s c205009153s = PageMemCollectManager.d;
            if (c205009153s.LIZJ(strLIZIZ) && c205009153s.LIZ(strLIZIZ).LJIIJJI == 1) {
                PageMemCollectManager.LJJI(strLIZIZ);
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onLoadUriSuccess()...path is ");
        sb2.append(strLIZIZ);
        sb2.append(", kitView is null:");
        if (iKitViewService != null) {
            z2 = false;
        }
        sb2.append(z2);
        LuckyDogLogger.e("PageMemCollectManager", StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleListener
    public final void onPageHide(String str, Bundle bundle) {
        boolean z;
        LuckyDogLogger.d("LuckyCatContainerLifeCycleManager", "onPageHide");
        LIZ(new ALambdaS167S1200000_41(this, str, bundle, 8));
        PageMemCollectManager.g.getClass();
        String strLIZIZ = C828710WWc.LIZIZ(str);
        if (strLIZIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LuckyDogLogger.e("PageMemCollectManager", "onPageHide path is empty");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageHide path:");
        sb.append(strLIZIZ);
        LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb));
        if (!PageMemCollectManager.d.LIZJ(strLIZIZ)) {
            return;
        }
        PageMemCollectManager.LJIJJLI("onPageHide");
    }

    @Override // com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleService
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        boolean z;
        boolean z2;
        boolean z3;
        String strLJJI = PageReleaseManager.j.LJJI(uri);
        boolean z4 = true;
        if (strLJJI.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && iBulletContainer != null) {
            if (PageReleaseManager.b.LJ.containsKey(strLJJI)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadStart()...path: ");
                sb.append(strLJJI);
                LuckyDogLogger.i("PageReleaseManager", StringBuilderCache.release(sb));
                PageReleaseManager.c.put(strLJJI, new ContainerInfo(uri, strLJJI, new WeakReference(iBulletContainer)));
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onLoadStart()...path is ");
            sb2.append(strLJJI);
            sb2.append(", container is null:");
            if (iBulletContainer == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb2.append(z2);
            LuckyDogLogger.e("PageReleaseManager", StringBuilderCache.release(sb2));
        }
        PageMemCollectManager.g.getClass();
        String strLIZIZ = C828710WWc.LIZIZ(uri.toString());
        if (strLIZIZ.length() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3 && iBulletContainer != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onLoadStart path:");
            sb3.append(strLIZIZ);
            LuckyDogLogger.i("PageMemCollectManager", StringBuilderCache.release(sb3));
            C205009153s c205009153s = PageMemCollectManager.d;
            if (c205009153s.LIZJ(strLIZIZ)) {
                String string = uri.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "uri.toString()");
                PageMemCollectManager.LJJ(string, "feScene");
                if (c205009153s.LIZ(strLIZIZ).LJIIJ == 1) {
                    PageMemCollectManager.LJJI(strLIZIZ);
                    return;
                }
                return;
            }
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("onLoadStart()...path is ");
        sb4.append(strLIZIZ);
        sb4.append(", container is null:");
        if (iBulletContainer != null) {
            z4 = false;
        }
        sb4.append(z4);
        LuckyDogLogger.e("PageMemCollectManager", StringBuilderCache.release(sb4));
    }
}
