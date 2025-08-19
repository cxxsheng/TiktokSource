package com.bytedance.android.ug.expore.widget.desktopguide;

import X.AbstractC1113390eyE;
import X.C398180Fcb;
import X.C536500KuD;
import X.C537910KwU;
import X.C537920KwV;
import X.InterfaceC1110430etS;
import X.InterfaceC464590I3q;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.widget.RemoteViews;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconMiniGameAction;
import com.bytedance.android.ug.expore.widget.minigame.GetPromotionInfoResp;
import com.bytedance.android.ug.expore.widget.minigame.MiniGameWidgetUpdateManager;
import com.bytedance.android.ug.legacy.api.desktopguide.listener.IDesktopInstallListener;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.example.ug.explore.api.keva.MiniGameWidgetKevaManager;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class DesktopIconMiniGameAction extends AbstractC1113390eyE {
    public static final DesktopIconMiniGameAction g = new DesktopIconMiniGameAction();
    public static final ConcurrentHashMap<Long, GetPromotionInfoResp> h = new ConcurrentHashMap<>();
    public static final Function0<String> i;
    public static final Function0<String> j;
    public static final Lazy k;
    public static final C536500KuD l;

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return l;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.MICRO_GAME_WIDGET_11;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0KuD] */
    static {
        DesktopAppServiceImpl.LJIIZILJ().LJI("micro_game", new InterfaceC1110430etS() { // from class: X.0esI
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
                if (Intrinsics.areEqual(sceneInfo.LIZLLL.LIZ, "micro_game")) {
                    C537910KwU c537910KwULIZJ = MiniGameWidgetKevaManager.LIZJ(null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDesktopAppInstallShow: ");
                    sb.append(c537910KwULIZJ);
                    ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb));
                }
            }

            @Override // X.InterfaceC1110430etS
            public final void LIZIZ(C1110350etK sceneInfo, String failType) {
                InterfaceC536510KuE interfaceC536510KuE;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(failType, "failType");
                C1105450elQ.LJFF(sceneInfo, failType);
                if (Intrinsics.areEqual(sceneInfo.LIZLLL.LIZ, "micro_game")) {
                    C537910KwU c537910KwULIZJ = MiniGameWidgetKevaManager.LIZJ(null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDesktopShowFailed: ");
                    sb.append(c537910KwULIZJ);
                    sb.append(", ");
                    sb.append(failType);
                    ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb));
                    C537910KwU c537910KwU = MiniGameWidgetKevaManager.LIZJ;
                    if (c537910KwU != null && (interfaceC536510KuE = c537910KwU.LJFF) != null) {
                        interfaceC536510KuE.onFailed(failType);
                    }
                    MiniGameWidgetKevaManager.LIZJ = null;
                }
            }

            @Override // X.InterfaceC1110430etS
            public final void LJFF(C1110350etK sceneInfo, C1110250etA desktopAppGuideClickInfo) {
                InterfaceC536510KuE interfaceC536510KuE;
                InterfaceC536510KuE interfaceC536510KuE2;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopAppGuideClickInfo, "desktopAppGuideClickInfo");
                C1105450elQ.LIZLLL(sceneInfo, desktopAppGuideClickInfo);
                if (Intrinsics.areEqual(sceneInfo.LIZLLL.LIZ, "micro_game")) {
                    C537910KwU c537910KwULIZJ = MiniGameWidgetKevaManager.LIZJ(null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDesktopAppInstallClick: ");
                    sb.append(c537910KwULIZJ);
                    sb.append(", clickType: ");
                    sb.append(desktopAppGuideClickInfo.LIZJ);
                    ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb));
                    String str = desktopAppGuideClickInfo.LIZJ;
                    if (!Intrinsics.areEqual(str, IDesktopInstallListener.WidgetAuthClickType.CLICK_INSTALL_TYPE.getType())) {
                        if (Intrinsics.areEqual(str, IDesktopInstallListener.WidgetAuthClickType.CLICK_CLOSE_TYPE.getType())) {
                            C537910KwU c537910KwU = MiniGameWidgetKevaManager.LIZJ;
                            if (c537910KwU != null && (interfaceC536510KuE2 = c537910KwU.LJFF) != null) {
                                interfaceC536510KuE2.onDenied();
                            }
                            MiniGameWidgetKevaManager.LIZJ = null;
                            return;
                        }
                        if (!Intrinsics.areEqual(str, IDesktopInstallListener.WidgetAuthClickType.CLICK_CANCEL_TYPE.getType())) {
                            return;
                        }
                        C537910KwU c537910KwU2 = MiniGameWidgetKevaManager.LIZJ;
                        if (c537910KwU2 != null && (interfaceC536510KuE = c537910KwU2.LJFF) != null) {
                            interfaceC536510KuE.onDenied();
                        }
                        MiniGameWidgetKevaManager.LIZJ = null;
                    }
                }
            }
        });
        i = AFLambdaS309S0000000_12.get$arr$(18);
        j = AFLambdaS309S0000000_12.get$arr$(17);
        k = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(16));
        l = new C398180Fcb() { // from class: X.0KuD
            {
                DesktopIconMiniGameAction desktopIconMiniGameAction = DesktopIconMiniGameAction.g;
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
                    ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb));
                    SmartRouter.buildRoute(context, data.toString()).open();
                }
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LIZJ(Context context, int i2, Bundle bundle) {
                boolean z;
                Intrinsics.checkNotNullParameter(context, "context");
                String strLIZ = MiniGameWidgetKevaManager.LIZ(i2);
                if (strLIZ != null && strLIZ.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onWidgetDelete: ");
                    sb.append(strLIZ);
                    ALog.i("MiniGameWidgetKevaManager", StringBuilderCache.release(sb));
                    MiniGameWidgetKevaManager.LIZIZ().erase(strLIZ);
                } else {
                    ALog.e("MiniGameWidgetKevaManager", "onWidgetDelete: installedMpId is null");
                }
                MiniGameWidgetUpdateManager.LIZIZ(i2);
            }

            @Override // X.C398180Fcb, X.InterfaceC464590I3q
            public final void LJIIIIZZ(int i2, Context context, Bundle bundle, String addWidgetType) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onInstalled: ");
                sb.append(i2);
                ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb));
                C537910KwU c537910KwU = MiniGameWidgetKevaManager.LIZJ;
                if (c537910KwU != null) {
                    Intrinsics.checkNotNull(c537910KwU);
                    MiniGameWidgetKevaManager.LIZJ = C537910KwU.LIZ(c537910KwU, i2);
                    Keva kevaLIZIZ = MiniGameWidgetKevaManager.LIZIZ();
                    C537910KwU c537910KwU2 = MiniGameWidgetKevaManager.LIZJ;
                    Intrinsics.checkNotNull(c537910KwU2);
                    kevaLIZIZ.storeString(c537910KwU2.LIZJ(), GsonUtil.toJson(MiniGameWidgetKevaManager.LIZJ));
                    C537910KwU c537910KwU3 = MiniGameWidgetKevaManager.LIZJ;
                    Intrinsics.checkNotNull(c537910KwU3);
                    InterfaceC536510KuE interfaceC536510KuE = c537910KwU3.LJFF;
                    if (interfaceC536510KuE != null) {
                        interfaceC536510KuE.onWidgetInstalled();
                    }
                    MiniGameWidgetKevaManager.LIZJ = null;
                } else {
                    ALog.e("MiniGameWidgetKevaManager", "onWidgetInstall: toInstallWidgetData is null");
                    c537910KwU = null;
                }
                MiniGameWidgetUpdateManager.LIZ(i2, c537910KwU);
            }
        };
    }

    public final String LJJJI(String str) {
        if (str != null && str.length() != 0) {
            return Uri.parse(str).buildUpon().appendQueryParameter(Scene.SCENE_SERVICE, i.invoke()).build().toString();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C537920KwV LJJJIL(com.bytedance.android.ug.expore.widget.minigame.GetPromotionInfoResp r7, X.C537910KwU r8) {
        /*
            java.util.List r0 = r7.getBubbles()
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L9b
            java.util.Iterator r3 = r0.iterator()
        Lc:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r6 = r3.next()
            r2 = r6
            com.bytedance.android.ug.expore.widget.minigame.Bubbles r2 = (com.bytedance.android.ug.expore.widget.minigame.Bubbles) r2
            com.bytedance.android.ug.expore.widget.minigame.GamePromotion r0 = r2.getGame()
            if (r0 == 0) goto Lc
            java.lang.String r1 = r0.getAppId()
            if (r1 == 0) goto Lc
            java.lang.String r0 = r8.LIZJ()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = r1.equals(r0)
            if (r0 != r4) goto Lc
            com.bytedance.android.ug.expore.widget.minigame.GamePromotion r0 = r2.getGame()
            int r1 = r0.getAid()
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            int r0 = r0.getAppId()
            if (r1 != r0) goto Lc
        L43:
            com.bytedance.android.ug.expore.widget.minigame.Bubbles r6 = (com.bytedance.android.ug.expore.widget.minigame.Bubbles) r6
            if (r6 == 0) goto L9c
            java.lang.String r4 = r6.getShortNotice()
            java.lang.String r3 = r6.getMd5Key()
        L4f:
            if (r4 == 0) goto L97
            int r0 = r4.length()
            if (r0 == 0) goto L97
            r0 = 0
        L58:
            java.lang.String r2 = "DesktopIconMiniGameAction"
            if (r0 != 0) goto L9f
            if (r3 == 0) goto L9f
            int r0 = r3.length()
            if (r0 == 0) goto L9f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getWidgetBubbleInfo  success "
            r1.append(r0)
            com.bytedance.android.ug.expore.widget.minigame.GamePromotion r0 = r6.getGame()
            if (r0 == 0) goto L77
            java.lang.String r5 = r0.getAppId()
        L77:
            r1.append(r5)
            java.lang.String r0 = ",shortNotice:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ",key:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
            X.0KwV r0 = new X.0KwV
            r0.<init>(r3, r4)
            return r0
        L97:
            r0 = 1
            goto L58
        L99:
            r6 = r5
            goto L43
        L9b:
            r6 = r5
        L9c:
            r4 = r5
            r3 = r5
            goto L4f
        L9f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getWidgetBubbleInfo success content is empty "
            r1.append(r0)
            int r0 = r7.getErrorNo()
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            java.lang.String r0 = r7.getErrorMsg()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconMiniGameAction.LJJJIL(com.bytedance.android.ug.expore.widget.minigame.GetPromotionInfoResp, X.0KwU):X.0KwV");
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i2, Bundle bundle) throws JSONException, InterruptedException {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        RemoteViews remoteViewsLJJJ;
        C537910KwU c537910KwU;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getNewRefreshView(): ");
        sb.append(i2);
        ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb));
        String strLIZ = MiniGameWidgetKevaManager.LIZ(i2);
        if (strLIZ != null && (c537910KwU = (C537910KwU) GsonUtil.fromJson(MiniGameWidgetKevaManager.LIZIZ().getString(strLIZ, ""), C537910KwU.class)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("return installedWidgetData: ");
            sb2.append(c537910KwU);
            ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("addCacheDataToRemote widgetData:");
            sb3.append(c537910KwU);
            ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb3));
            if (!MiniGameWidgetUpdateManager.LIZ.contains(Integer.valueOf(c537910KwU.LJFF()))) {
                MiniGameWidgetUpdateManager.LIZ(c537910KwU.LJFF(), c537910KwU);
            }
            RemoteViews remoteViewsLJJJ2 = g.LJJJ(context, key, i2, c537910KwU);
            if (remoteViewsLJJJ2 != null) {
                return remoteViewsLJJJ2;
            }
        }
        C537910KwU c537910KwULIZJ = MiniGameWidgetKevaManager.LIZJ(Integer.valueOf(i2));
        if (c537910KwULIZJ != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("return toInstallWidgetData: ");
            sb4.append(c537910KwULIZJ);
            ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb4));
            RemoteViews remoteViewsLJJJ3 = g.LJJJ(context, key, i2, c537910KwULIZJ);
            if (remoteViewsLJJJ3 != null) {
                return remoteViewsLJJJ3;
            }
        }
        C537910KwU c537910KwULIZJ2 = MiniGameWidgetUpdateManager.LIZJ(i2);
        if (c537910KwULIZJ2 != null && (remoteViewsLJJJ = g.LJJJ(context, key, i2, c537910KwULIZJ2)) != null) {
            return remoteViewsLJJJ;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("return default remoteView: 抖音小游戏中心, ");
        Lazy lazy = k;
        sb5.append((String) lazy.getValue());
        sb5.append(", ");
        sb5.append(i2);
        ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb5));
        Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f0801e0, null);
        if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
            DesktopIconMiniGameAction desktopIconMiniGameAction = g;
            String string = context.getString(R.string.__res_0x7f110082);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            desktopIconMiniGameAction.getClass();
            return AbstractC1113390eyE.LJJIL(desktopIconMiniGameAction, context, key, bitmap, string, i2, (String) lazy.getValue(), null, j.invoke(), null, null, 832);
        }
        PendingIntent pendingIntentLJIILLIIL = LJIILLIIL(i2, context, AppWidgetKey.MICRO_GAME_WIDGET_11, (String) lazy.getValue(), "", "widget", j.invoke(), null);
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d009e);
        remoteViews.setOnClickPendingIntent(R.id.root_view, pendingIntentLJIILLIIL);
        return remoteViews;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v51, types: [T, X.0KwV] */
    public final RemoteViews LJJJ(Context context, AppWidgetKey appWidgetKey, int i2, C537910KwU c537910KwU) throws JSONException, InterruptedException {
        boolean z;
        Bitmap bitmap;
        boolean z2;
        C537920KwV c537920KwV;
        String strLIZLLL;
        String strLIZJ;
        Uri uri;
        String queryParameter;
        String str;
        boolean z3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getNewRefreshView(): widgetData: ");
        sb.append(c537910KwU);
        ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb));
        String strLIZIZ = c537910KwU.LIZIZ();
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
                ALog.e("DesktopIconMiniGameAction", StringBuilderCache.release(sb2));
                bitmap = null;
            } else {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZIZ);
                lightenImageRequestBuilderLoad.with(AppContextManager.INSTANCE.getApplicationContext());
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0KJy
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
                        ALog.e("DesktopIconMiniGameAction", StringBuilderCache.release(sb3));
                        countDownLatch.countDown();
                    }
                });
                countDownLatch.await(20L, TimeUnit.SECONDS);
                bitmap = (Bitmap) objectRef.element;
            }
        } else {
            bitmap = null;
        }
        String strLJJJI = LJJJI(c537910KwU.LJ());
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        GetPromotionInfoResp getPromotionInfoResp = h.get(Long.valueOf(ThreadMethodProxy.currentThread().getId()));
        if (getPromotionInfoResp == null) {
            BuildersKt__BuildersKt.runBlocking$default(null, new DesktopIconMiniGameAction$getWidgetBubble$1(objectRef2, c537910KwU, booleanRef, null), 1, null);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("get bubble net widgetId:");
            sb3.append(c537910KwU.LJFF());
            sb3.append(" mpId:");
            sb3.append(c537910KwU.LIZJ());
            sb3.append(" id:");
            sb3.append(ThreadMethodProxy.currentThread().getId());
            sb3.append(" name:");
            sb3.append(ThreadMethodProxy.currentThread().getName());
            sb3.append(" hasBubble:");
            if (objectRef2.element != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb3.append(z2);
            sb3.append(" isConsumed:");
            sb3.append(booleanRef.element);
            ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb3));
            c537920KwV = (C537920KwV) objectRef2.element;
        } else {
            ?? LJJJIL = LJJJIL(getPromotionInfoResp, c537910KwU);
            objectRef2.element = LJJJIL;
            if (LJJJIL != 0) {
                Lazy lazy = MiniGameWidgetKevaManager.LIZ;
                if (MiniGameWidgetKevaManager.LIZLLL(c537910KwU.LIZJ(), ((C537920KwV) objectRef2.element).LIZ())) {
                    booleanRef.element = true;
                    objectRef2.element = null;
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("get bubble cache widgetId:");
            sb4.append(c537910KwU.LJFF());
            sb4.append(" mpId:");
            sb4.append(c537910KwU.LIZJ());
            sb4.append(" id:");
            sb4.append(ThreadMethodProxy.currentThread().getId());
            sb4.append(" name:");
            sb4.append(ThreadMethodProxy.currentThread().getName());
            sb4.append(" hasBubble:");
            if (objectRef2.element != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            sb4.append(z3);
            sb4.append(" isConsumed:");
            sb4.append(booleanRef.element);
            ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb4));
            c537920KwV = (C537920KwV) objectRef2.element;
        }
        if (c537920KwV != null) {
            HashMap map = new HashMap();
            map.put("_param_for_special", "micro_game");
            map.put("mp_id", String.valueOf(c537910KwU.LIZJ()));
            map.put("mp_name", String.valueOf(c537910KwU.LIZLLL()));
            map.put(Scene.SCENE_SERVICE, i.invoke());
            map.put("launch_from", "desktop");
            map.put("location", "widget");
            map.put("badge_info", c537920KwV.LIZJ());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_desk_widget_badge_push", map, "com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconMiniGameAction", "com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconMiniGameAction", "logWidgetBadge", "(Lcom/example/ug/explore/api/keva/MiniGameWidgetData;Lcom/bytedance/android/ug/expore/widget/minigame/WidgetBubble;)V", "0");
        }
        if (strLJJJI != null && strLJJJI.length() != 0 && c537920KwV != null && (queryParameter = (uri = Uri.parse(strLJJJI)).getQueryParameter("bdp_log")) != null && queryParameter.length() != 0) {
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(c537920KwV.LIZJ())) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            JSONObject jSONObject = new JSONObject(queryParameter);
            jSONObject.put("is_widget_badget", str);
            jSONObject.put("badge_info", c537920KwV.LIZJ());
            JSONObject jSONObjectPut = jSONObject.put("badge_key", c537920KwV.LIZ());
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.appendQueryParameter("bdp_log", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut));
            strLJJJI = builderBuildUpon.build().toString();
        }
        if (bitmap != null && (strLIZLLL = c537910KwU.LIZLLL()) != null && strLIZLLL.length() != 0 && strLJJJI != null && strLJJJI.length() != 0) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("return specific remoteView: ");
            sb5.append(c537910KwU.LIZLLL());
            sb5.append(", ");
            sb5.append(strLJJJI);
            sb5.append(", ");
            sb5.append(i2);
            ALog.i("DesktopIconMiniGameAction", StringBuilderCache.release(sb5));
            String strLIZLLL2 = c537910KwU.LIZLLL();
            Intrinsics.checkNotNull(strLIZLLL2);
            if (c537920KwV == null || (strLIZJ = c537920KwV.LIZJ()) == null) {
                strLIZJ = "";
            }
            return AbstractC1113390eyE.LJJIL(this, context, appWidgetKey, bitmap, strLIZLLL2, i2, strLJJJI, strLIZJ, j.invoke(), null, null, CameraPositionConfigMaxFrameSize.DEFAULT);
        }
        ALog.e("DesktopIconMiniGameAction", "load bitmap failed");
        return null;
    }
}
