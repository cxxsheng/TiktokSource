package com.bytedance.ies.bullet.service.router;

import X.C1534800pvv;
import X.C1534820pvx;
import X.C1534850pw0;
import android.net.Uri;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.container.util.AnnieXContainerManager;
import com.bytedance.android.anniex.lite.AnnieXLiteFragment;
import com.bytedance.android.anniex.lite.LitePageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IPopUpService;
import com.bytedance.ies.bullet.service.base.IPrefetchService;
import com.bytedance.ies.bullet.service.base.IPrefetchV2Service;
import com.bytedance.ies.bullet.service.base.IPrefetchV2ServiceKt;
import com.bytedance.ies.bullet.service.base.IRouterAbilityProvider;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.bullet.service.base.router.config.StackManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.LaunchMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes26.dex */
public final class RouterService {
    public static final C1534850pw0 Companion = new Object() { // from class: X.0pw0
    };
    public final String bid;
    public final IRouterInterceptor interceptor;

    public final String getBid() {
        return this.bid;
    }

    public final IRouterInterceptor getInterceptor() {
        return this.interceptor;
    }

    public RouterService() {
        this("default_bid", new DefaultRouterInterceptor());
    }

    private final <T extends IBulletService> T getService(Class<T> cls) {
        return (T) ServiceCenter.Companion.instance().get(this.bid, cls);
    }

    private final boolean shouldCloseAffinity(Uri uri) {
        String queryParameter;
        Object objCreateFailure;
        Object obj = null;
        if (uri == null) {
            queryParameter = null;
        } else {
            try {
                queryParameter = uri.getQueryParameter("launch_mode");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ro.rou11", "shocloaff", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        objCreateFailure = Boolean.valueOf(Intrinsics.areEqual(queryParameter, ProfileManager.VERSION));
        Result.m1866constructorimpl(objCreateFailure);
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public RouterService(String bid, IRouterInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.bid = bid;
        this.interceptor = interceptor;
    }

    private final void closeAnnieXContainer(String containerId, Function1<? super IContainer, Unit> function1) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        IContainer iContainerLIZJ = AnnieXContainerManager.LIZJ(containerId);
        if (iContainerLIZJ != null || (iContainerLIZJ = AnnieXContainerManager.LIZJ(containerId)) != null) {
            AnnieXContainerManager.LIZIZ(containerId);
            function1.invoke(iContainerLIZJ);
        }
    }

    private final void closeSameDialogFragment(String containerId, Function1<? super IRouterAbilityProvider, Unit> function1) {
        Object next;
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Iterator it = ((ArrayList) LitePageService.e).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((AnnieXLiteFragment) next).getContainerId(), containerId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IRouterAbilityProvider iRouterAbilityProvider = (IRouterAbilityProvider) next;
        if (iRouterAbilityProvider != null) {
            function1.invoke(iRouterAbilityProvider);
            iRouterAbilityProvider.close();
        }
    }

    private final void closeSamePage(String str, Function1<? super IRouterAbilityProvider, Unit> function1) {
        for (IRouterAbilityProvider iRouterAbilityProvider : StackManager.Companion.getInstance().getActivityList()) {
            if (Intrinsics.areEqual(iRouterAbilityProvider.getContainerId(), str)) {
                function1.invoke(iRouterAbilityProvider);
                iRouterAbilityProvider.close();
                return;
            }
        }
    }

    private final void closeSamePopup(String str, Function1<? super IRouterAbilityProvider, Unit> function1) {
        List<IRouterAbilityProvider> popupStack;
        IPopUpService iPopUpService = (IPopUpService) getService(IPopUpService.class);
        if (iPopUpService != null && (popupStack = iPopUpService.getPopupStack()) != null) {
            for (IRouterAbilityProvider iRouterAbilityProvider : popupStack) {
                if (Intrinsics.areEqual(iRouterAbilityProvider.getContainerId(), str)) {
                    function1.invoke(iRouterAbilityProvider);
                    iRouterAbilityProvider.close();
                    return;
                }
            }
        }
    }

    public final boolean close(String containerId, String sessionId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("session_id", sessionId);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        hybridLogger.i("XRouter", "routerService close start", MapsKt__MapsKt.mapOf(TuplesKt.to("containerId", containerId), TuplesKt.to("bid", this.bid)), loggerContext);
        if (containerId.length() == 0) {
            return false;
        }
        closeSamePage(containerId, new ALambdaS504S0200000_31(loggerContext, booleanRef, 42));
        closeSamePopup(containerId, new ALambdaS504S0200000_31(loggerContext, booleanRef, 43));
        closeSameDialogFragment(containerId, new ALambdaS504S0200000_31(loggerContext, booleanRef, 44));
        closeAnnieXContainer(containerId, new ALambdaS503S0200000_30(loggerContext, booleanRef, 154));
        hybridLogger.i("XRouter", "routerService close result", MapsKt__MapsKt.mapOf(TuplesKt.to("result", Boolean.valueOf(booleanRef.element)), TuplesKt.to("containerId", containerId)), loggerContext);
        return booleanRef.element;
    }

    private final void printLog(String str, LogLevel logLevel, String str2) {
        BulletLogger.INSTANCE.printLog(str, logLevel, str2);
    }

    private final boolean closeAffinityPage(String str, String str2, IRouterAbilityProvider iRouterAbilityProvider) {
        boolean z = false;
        for (IRouterAbilityProvider iRouterAbilityProvider2 : StackManager.Companion.getInstance().getActivityList()) {
            String bid = iRouterAbilityProvider2.getBid();
            String channel = iRouterAbilityProvider2.getChannel();
            String bundle = iRouterAbilityProvider2.getBundle();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("closeAffinityPage, channel:");
            sb.append(channel);
            sb.append(", bundle:");
            sb.append(bundle);
            sb.append(", bid:");
            sb.append(bid);
            printLog(StringBuilderCache.release(sb), LogLevel.I, "XRouter");
            if (!Intrinsics.areEqual(iRouterAbilityProvider2, iRouterAbilityProvider) && Intrinsics.areEqual(bid, this.bid) && Intrinsics.areEqual(channel, str) && Intrinsics.areEqual(bundle, str2)) {
                printLog("do closeAffinityPage", LogLevel.I, "XRouter");
                iRouterAbilityProvider2.close();
                z = true;
            }
        }
        return z;
    }

    private final boolean closeAffinityPopup(String str, String str2, IRouterAbilityProvider iRouterAbilityProvider) {
        List<IRouterAbilityProvider> popupStack;
        IPopUpService iPopUpService = (IPopUpService) getService(IPopUpService.class);
        boolean z = false;
        if (iPopUpService != null && (popupStack = iPopUpService.getPopupStack()) != null) {
            z = false;
            for (IRouterAbilityProvider iRouterAbilityProvider2 : popupStack) {
                String bid = iRouterAbilityProvider2.getBid();
                String channel = iRouterAbilityProvider2.getChannel();
                String bundle = iRouterAbilityProvider2.getBundle();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("closeAffinityPopup, channel:");
                sb.append(channel);
                sb.append(", bundle:");
                sb.append(bundle);
                sb.append(", bid:");
                sb.append(bid);
                printLog(StringBuilderCache.release(sb), LogLevel.I, "XRouter");
                if (!Intrinsics.areEqual(iRouterAbilityProvider2, iRouterAbilityProvider) && Intrinsics.areEqual(bid, this.bid) && Intrinsics.areEqual(channel, str) && Intrinsics.areEqual(bundle, str2)) {
                    printLog("do closeAffinityPopup", LogLevel.I, "XRouter");
                    iRouterAbilityProvider2.close();
                    z = true;
                }
            }
        }
        return z;
    }

    private final Integer mergeFlags(String str, Uri uri, RouterOpenConfig routerOpenConfig) {
        Object objCreateFailure;
        int iIntValue;
        Integer intOrNull;
        LaunchMode value;
        Object obj = null;
        try {
            String queryParameter = uri.getQueryParameter("flags");
            if (Intrinsics.areEqual(queryParameter, "clear_top")) {
                iIntValue = 67108864;
            } else {
                iIntValue = 0;
                if (queryParameter != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) != null) {
                    iIntValue = 0 | intOrNull.intValue();
                }
            }
            C1534820pvx c1534820pvxLIZJ = C1534800pvv.LIZJ(BulletContextManager.Companion.getInstance().getContext(str));
            LaunchMode launchMode = LaunchMode.CLEAR_TOP_FLAG;
            if (c1534820pvxLIZJ != null) {
                value = c1534820pvxLIZJ.getValue();
            } else {
                value = null;
            }
            if (launchMode == value) {
                iIntValue |= 67108864;
            }
            Integer flags = routerOpenConfig.getFlags();
            if (flags != null) {
                iIntValue |= flags.intValue();
            }
            objCreateFailure = Integer.valueOf(iIntValue);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ro.rou11", "merfla4", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Integer) obj;
    }

    private final void doOptimiseTask(Uri uri, Uri uri2, BulletContext bulletContext) {
        IPrefetchService iPrefetchService;
        ISchemaData iSchemaData = bulletContext.getSchemaModelUnion().LIZ;
        Boolean bool = Boolean.FALSE;
        BooleanParam booleanParam = new BooleanParam(iSchemaData, "disable_prefetch", bool);
        BooleanParam booleanParam2 = new BooleanParam(bulletContext.getSchemaModelUnion().LIZ, "enable_prefetch", bool);
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RouterService.doOptimiseTask, disablePrefetch=");
        sb.append(booleanParam.getValue());
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
        if (Intrinsics.areEqual(booleanParam.getValue(), bool) && !Intrinsics.areEqual(booleanParam2.getValue(), Boolean.TRUE) && (iPrefetchService = (IPrefetchService) getService(IPrefetchService.class)) != null) {
            iPrefetchService.prefetchForRouter(uri);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("RouterService.doOptimiseTask, prefetchService.bid=");
            sb2.append(iPrefetchService.getBid());
            bulletLogger.printLog(StringBuilderCache.release(sb2), LogLevel.I, "");
        }
        IPrefetchV2Service prefetchV2Service = IPrefetchV2ServiceKt.getPrefetchV2Service();
        if (prefetchV2Service != null) {
            prefetchV2Service.prefetch(uri2, this.bid, bulletContext);
            bulletContext.setPrefetchUri(uri2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x03d8, code lost:
    
        if (r3 == null) goto L86;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean open(android.content.Context r29, android.net.Uri r30, com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig r31) {
        /*
            Method dump skipped, instructions count: 1282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.router.RouterService.open(android.content.Context, android.net.Uri, com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void tryCloseAffinity(com.bytedance.ies.bullet.core.BulletContext r29, java.lang.String r30, java.lang.String r31, com.bytedance.ies.bullet.service.base.IRouterAbilityProvider r32) {
        /*
            Method dump skipped, instructions count: 813
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.service.router.RouterService.tryCloseAffinity(com.bytedance.ies.bullet.core.BulletContext, java.lang.String, java.lang.String, com.bytedance.ies.bullet.service.base.IRouterAbilityProvider):void");
    }
}
