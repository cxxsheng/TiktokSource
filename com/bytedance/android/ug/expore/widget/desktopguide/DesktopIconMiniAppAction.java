package com.bytedance.android.ug.expore.widget.desktopguide;

import X.AbstractC1113390eyE;
import X.C398180Fcb;
import X.C537930KwW;
import X.C537940KwX;
import X.InterfaceC1110430etS;
import X.InterfaceC464590I3q;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconMiniAppAction;
import com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.example.ug.explore.api.keva.MiniAppWidgetKevaManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public final class DesktopIconMiniAppAction extends AbstractC1113390eyE {
    public static final DesktopIconMiniAppAction g = new DesktopIconMiniAppAction();
    public static final Function0<String> h;
    public static final Function0<String> i;
    public static final Lazy j;
    public static final C537930KwW k;

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return k;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.MICRO_APP_WIDGET_11;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0KwW] */
    static {
        DesktopAppServiceImpl.LJIIZILJ().LJI("micro_app", new InterfaceC1110430etS() { // from class: X.0esH
            @Override // X.InterfaceC1110430etS
            public final void LJIILIIL(C1110350etK sceneInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
            }

            @Override // X.InterfaceC1110430etS
            public final void LJII(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LIZJ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILJJIL(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                C1105450elQ.LIZ(c1110350etK, c1110250etA);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJ(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
                C1105450elQ.LJ(sceneInfo, desktopAppStrategyInfo);
                if (Intrinsics.areEqual(sceneInfo.LIZLLL.LIZ, "micro_app")) {
                    C537940KwX c537940KwXLIZJ = MiniAppWidgetKevaManager.LIZJ(null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDesktopAppInstallShow: ");
                    sb.append(c537940KwXLIZJ);
                    ALog.i("DesktopIconMiniAppAction", StringBuilderCache.release(sb));
                }
            }

            @Override // X.InterfaceC1110430etS
            public final void LIZIZ(C1110350etK sceneInfo, String failType) {
                InterfaceC537950KwY interfaceC537950KwY;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(failType, "failType");
                C1105450elQ.LJFF(sceneInfo, failType);
                if (Intrinsics.areEqual(sceneInfo.LIZLLL.LIZ, "micro_app")) {
                    C537940KwX c537940KwXLIZJ = MiniAppWidgetKevaManager.LIZJ(null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDesktopShowFailed: ");
                    sb.append(c537940KwXLIZJ);
                    sb.append(", ");
                    sb.append(failType);
                    ALog.i("DesktopIconMiniAppAction", StringBuilderCache.release(sb));
                    C537940KwX c537940KwX = MiniAppWidgetKevaManager.LIZIZ;
                    if (c537940KwX != null && (interfaceC537950KwY = c537940KwX.LJFF) != null) {
                        interfaceC537950KwY.onFailed(failType);
                    }
                    MiniAppWidgetKevaManager.LIZIZ = null;
                }
            }

            @Override // X.InterfaceC1110430etS
            public final void LJFF(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
                InterfaceC537950KwY interfaceC537950KwY;
                InterfaceC537950KwY interfaceC537950KwY2;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                C1105450elQ.LIZLLL(sceneInfo, desktopAppGuideClickInfo);
                if (Intrinsics.areEqual(sceneInfo.LIZLLL.LIZ, "micro_app")) {
                    C537940KwX c537940KwXLIZJ = MiniAppWidgetKevaManager.LIZJ(null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDesktopAppInstallClick: ");
                    sb.append(c537940KwXLIZJ);
                    sb.append(", clickType: ");
                    sb.append(desktopAppGuideClickInfo.LIZJ);
                    ALog.i("DesktopIconMiniAppAction", StringBuilderCache.release(sb));
                    String str = desktopAppGuideClickInfo.LIZJ;
                    if (!Intrinsics.areEqual(str, IDesktopInstallListener.WidgetAuthClickType.CLICK_INSTALL_TYPE.getType())) {
                        if (Intrinsics.areEqual(str, IDesktopInstallListener.WidgetAuthClickType.CLICK_CLOSE_TYPE.getType())) {
                            C537940KwX c537940KwX = MiniAppWidgetKevaManager.LIZIZ;
                            if (c537940KwX != null && (interfaceC537950KwY2 = c537940KwX.LJFF) != null) {
                                interfaceC537950KwY2.onDenied();
                            }
                            MiniAppWidgetKevaManager.LIZIZ = null;
                            return;
                        }
                        if (!Intrinsics.areEqual(str, IDesktopInstallListener.WidgetAuthClickType.CLICK_CANCEL_TYPE.getType())) {
                            return;
                        }
                        C537940KwX c537940KwX2 = MiniAppWidgetKevaManager.LIZIZ;
                        if (c537940KwX2 != null && (interfaceC537950KwY = c537940KwX2.LJFF) != null) {
                            interfaceC537950KwY.onDenied();
                        }
                        MiniAppWidgetKevaManager.LIZIZ = null;
                    }
                }
            }
        });
        h = AFLambdaS309S0000000_12.get$arr$(15);
        i = AFLambdaS309S0000000_12.get$arr$(14);
        j = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(13));
        k = new C398180Fcb() { // from class: X.0KwW
            {
                DesktopIconMiniAppAction desktopIconMiniAppAction = DesktopIconMiniAppAction.g;
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                Uri data = intent.getData();
                if (data != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onReceive: action=");
                    sb.append(intent.getAction());
                    sb.append(", data=");
                    sb.append(data);
                    ALog.i("DesktopIconMiniAppAction", StringBuilderCache.release(sb));
                    SmartRouter.buildRoute(context, data.toString()).open();
                }
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LIZJ(Context context, int i2, Bundle bundle) {
                boolean z;
                Intrinsics.checkNotNullParameter(context, "context");
                String strLIZ = MiniAppWidgetKevaManager.LIZ(i2);
                if (strLIZ != null && strLIZ.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onWidgetDelete: ");
                    sb.append(strLIZ);
                    ALog.i("MiniAppWidgetKevaManager", StringBuilderCache.release(sb));
                    MiniAppWidgetKevaManager.LIZIZ().erase(strLIZ);
                    return;
                }
                ALog.e("MiniAppWidgetKevaManager", "onWidgetDelete: installedMpId is null");
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIIZZ(int i2, Context context, Bundle bundle, String addWidgetType) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onInstalled: ");
                sb.append(i2);
                ALog.i("DesktopIconMiniAppAction", StringBuilderCache.release(sb));
                C537940KwX c537940KwX = MiniAppWidgetKevaManager.LIZIZ;
                if (c537940KwX != null) {
                    Intrinsics.checkNotNull(c537940KwX);
                    MiniAppWidgetKevaManager.LIZIZ = C537940KwX.LIZ(c537940KwX, i2);
                    Keva kevaLIZIZ = MiniAppWidgetKevaManager.LIZIZ();
                    C537940KwX c537940KwX2 = MiniAppWidgetKevaManager.LIZIZ;
                    Intrinsics.checkNotNull(c537940KwX2);
                    kevaLIZIZ.storeString(c537940KwX2.LIZJ(), GsonUtil.toJson(MiniAppWidgetKevaManager.LIZIZ));
                    C537940KwX c537940KwX3 = MiniAppWidgetKevaManager.LIZIZ;
                    Intrinsics.checkNotNull(c537940KwX3);
                    InterfaceC537950KwY interfaceC537950KwY = c537940KwX3.LJFF;
                    if (interfaceC537950KwY != null) {
                        interfaceC537950KwY.onWidgetInstalled();
                    }
                    MiniAppWidgetKevaManager.LIZIZ = null;
                    return;
                }
                ALog.e("MiniAppWidgetKevaManager", "onWidgetInstall: toInstallWidgetData is null");
            }
        };
    }

    public final String LJJJI(String str) {
        if (str != null && str.length() != 0) {
            return Uri.parse(str).buildUpon().appendQueryParameter(Scene.SCENE_SERVICE, h.invoke()).build().toString();
        }
        return null;
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i2, Bundle bundle) throws InterruptedException {
        C537940KwX c537940KwX;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getNewRefreshView(): ");
        sb.append(i2);
        ALog.i("DesktopIconMiniAppAction", StringBuilderCache.release(sb));
        String strLIZ = MiniAppWidgetKevaManager.LIZ(i2);
        if (strLIZ != null && (c537940KwX = (C537940KwX) GsonUtil.fromJson(MiniAppWidgetKevaManager.LIZIZ().getString(strLIZ, ""), C537940KwX.class)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("return installedWidgetData: ");
            sb2.append(c537940KwX);
            ALog.i("DesktopIconMiniAppAction", StringBuilderCache.release(sb2));
            RemoteViews remoteViewsLJJJ = g.LJJJ(context, key, i2, c537940KwX);
            if (remoteViewsLJJJ != null) {
                return remoteViewsLJJJ;
            }
        }
        C537940KwX c537940KwXLIZJ = MiniAppWidgetKevaManager.LIZJ(Integer.valueOf(i2));
        if (c537940KwXLIZJ != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("return toInstallWidgetData: ");
            sb3.append(c537940KwXLIZJ);
            ALog.i("DesktopIconMiniAppAction", StringBuilderCache.release(sb3));
            RemoteViews remoteViewsLJJJ2 = g.LJJJ(context, key, i2, c537940KwXLIZJ);
            if (remoteViewsLJJJ2 != null) {
                return remoteViewsLJJJ2;
            }
        }
        AppWidgetKey appWidgetKey = AppWidgetKey.MICRO_APP_WIDGET_11;
        Lazy lazy = j;
        PendingIntent pendingIntentLJIILLIIL = LJIILLIIL(i2, context, appWidgetKey, (String) lazy.getValue(), "", "widget", i.invoke(), null);
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d009d);
        remoteViews.setOnClickPendingIntent(R.id.root_view, pendingIntentLJIILLIIL);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("return default remoteView: 抖音小程序, ");
        sb4.append((String) lazy.getValue());
        sb4.append(", ");
        sb4.append(i2);
        ALog.i("DesktopIconMiniAppAction", StringBuilderCache.release(sb4));
        return remoteViews;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RemoteViews LJJJ(Context context, AppWidgetKey appWidgetKey, int i2, C537940KwX c537940KwX) throws InterruptedException {
        boolean z;
        Bitmap bitmap;
        String strLIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getNewRefreshView(): widgetData: ");
        sb.append(c537940KwX);
        ALog.i("DesktopIconMiniAppAction", StringBuilderCache.release(sb));
        String strLIZIZ = c537940KwX.LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadBitmap():警告：请勿在主线程中调用该方法！");
                sb2.append(Arrays.toString(new IllegalStateException().getStackTrace()));
                sb2.append(' ');
                ALog.e("DesktopIconMiniAppAction", StringBuilderCache.release(sb2));
                bitmap = null;
            } else {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZIZ);
                lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0KJw
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap2) {
                        objectRef.element = bitmap2;
                        countDownLatch.countDown();
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onFailed: ");
                        sb3.append(th);
                        ALog.e("DesktopIconMiniAppAction", StringBuilderCache.release(sb3));
                        countDownLatch.countDown();
                    }
                });
                countDownLatch.await(20L, TimeUnit.SECONDS);
                bitmap = (Bitmap) objectRef.element;
            }
        } else {
            bitmap = null;
        }
        String strLJJJI = LJJJI(c537940KwX.LJ());
        if (bitmap != null && (strLIZLLL = c537940KwX.LIZLLL()) != null && strLIZLLL.length() != 0 && strLJJJI != null && strLJJJI.length() != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("return specific remoteView: ");
            sb3.append(c537940KwX.LIZLLL());
            sb3.append(", ");
            sb3.append(strLJJJI);
            sb3.append(", ");
            sb3.append(i2);
            ALog.i("DesktopIconMiniAppAction", StringBuilderCache.release(sb3));
            String strLIZLLL2 = c537940KwX.LIZLLL();
            Intrinsics.checkNotNull(strLIZLLL2);
            return AbstractC1113390eyE.LJJIL(this, context, appWidgetKey, bitmap, strLIZLLL2, i2, strLJJJI, null, i.invoke(), null, null, 832);
        }
        ALog.e("DesktopIconMiniAppAction", "load bitmap failed");
        return null;
    }
}
