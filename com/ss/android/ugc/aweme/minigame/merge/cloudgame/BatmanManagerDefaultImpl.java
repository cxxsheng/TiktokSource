package com.ss.android.ugc.aweme.minigame.merge.cloudgame;

import X.C0JFJ;
import X.C0JFL;
import X.C0JFN;
import X.C0JFO;
import X.C0JFX;
import X.C0JJ3;
import X.C19865212hD;
import X.C472290IXg;
import X.C472300IXh;
import X.C472370IXo;
import X.C473250IaO;
import X.C473260IaP;
import X.C482310Ip0;
import X.C484170Is0;
import X.C484180Is1;
import X.C484210Is4;
import X.C484220Is5;
import X.C489900J2z;
import X.C493070JFe;
import X.InterfaceC493050JFc;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.service.protocol.preference.PreferenceService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.cloudplay.common.model.CGFunctionConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.cloudgame.listener.CloudGameMsgListener;
import com.bytedance.minigame.cloudgame.utils.XUtils;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.launchoption.contextservice.LaunchInfoService;
import com.bytedance.minigame.merge.appbase.launchoption.contextservice.entity.ColdLaunchOptionEntity;
import com.bytedance.minigame.merge.appbase.location.contextservice.LocationService;
import com.bytedance.minigame.merge.appbase.location.contextservice.entity.GetLocationEntity;
import com.bytedance.minigame.nativegame.UnityNativeEngine;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.minigame.merge.miniapp.ad.service.BdpAdDependService;
import com.minigame.merge.miniapp.cloudminigame.base.CloudFileType;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.minigame.merge.miniapp.cloudminigame.base.XPlayState;
import com.minigame.merge.miniapp.cloudminigame.util.XPlayConfigInfo;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.NavigateGameModule;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.minigame.merge.cloudgame.BatmanManagerDefaultImpl;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameBizEvent;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameBizInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.api.IResolutionInfo;
import com.ss.android.ugc.aweme.plugin.xground.player.api.ITransfer$SendListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayStartParams;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayViewInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.audio.CGAudioCaptureListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.location.CloudGameLocation;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.location.CloudGameLocationListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGUploadStatusListener;
import com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BatmanManagerDefaultImpl implements IBatManManger {
    public static volatile BatmanManagerDefaultImpl LJIL;
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public XplayViewInterface LJFF;
    public CloudGameBizInterface LJI;
    public ViewGroup LJII;
    public MiniAppFileDao LJIIIIZZ;
    public BdpAppContext LJIIIZ;
    public SurfaceView LJIIJ;
    public int LJIIJJI;
    public long LJIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public CloudGameMsgListener LJIJ;
    public TextView LJIJI;
    public View LJIJJ;
    public XPlayState LJ = XPlayState.NONE;
    public String LJIILIIL = "";
    public String LJIIZILJ = "";
    public String LJIJJLI = "";

    public static BatmanManagerDefaultImpl LJJI() {
        if (LJIL == null) {
            synchronized (BatmanManagerDefaultImpl.class) {
                if (LJIL == null) {
                    LJIL = new BatmanManagerDefaultImpl();
                }
            }
        }
        return LJIL;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LIZ() {
        this.LIZ = false;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LIZJ() {
        C484170Is0.LIZJ();
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final String LJIIIIZZ() {
        return this.LJIIZILJ;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final boolean LJIIJJI() {
        return this.LIZLLL;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final boolean LJIILL() {
        return this.LIZ;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final boolean LJIIZILJ() {
        return this.LIZIZ;
    }

    public final boolean LJJIIJZLJL() {
        XplayViewInterface xplayViewInterface = this.LJFF;
        if (xplayViewInterface != null && xplayViewInterface.getView() != null) {
            return true;
        }
        return false;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void doPause() {
        XplayViewInterface xplayViewInterface;
        if (LJJIIJZLJL() && (xplayViewInterface = this.LJFF) != null) {
            xplayViewInterface.pausePlay();
        }
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final boolean LJFF() {
        if (C484170Is0.LIZJ()) {
            return C484170Is0.LIZJ;
        }
        XPlayState xPlayState = this.LJ;
        if (xPlayState != XPlayState.DO_INIT && xPlayState != XPlayState.INIT_SUCCESS && xPlayState != XPlayState.PLAY_SUCCESS) {
            return false;
        }
        return true;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJI() {
        this.LJIIZILJ = "game_load_success";
        HashMap map = new HashMap();
        map.put("status", "game_load_success");
        C489900J2z.LIZ().LJIJI("ClientGameStatus", map);
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIJ() {
        this.LJIIZILJ = "game_load_failed";
        HashMap map = new HashMap();
        map.put("status", "game_load_failed");
        C489900J2z.LIZ().LJIJI("ClientGameStatus", map);
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void doResume() {
        if (!LJJIIJZLJL()) {
            return;
        }
        XplayViewInterface xplayViewInterface = this.LJFF;
        if (xplayViewInterface != null) {
            xplayViewInterface.resumePlay();
        }
        LJJIII();
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void onDestroy() {
        if (!C484170Is0.LIZJ() && LJJIIJZLJL() && this.LJ != XPlayState.STOP) {
            LJIILLIIL("onDestroy");
        }
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final List<C0JFJ> LJII() {
        IResolutionInfo currentResolutionInfo;
        List<IResolutionInfo> supportResolutionInfos;
        String name;
        if (C484170Is0.LIZJ()) {
            return null;
        }
        XplayViewInterface xplayViewInterface = this.LJFF;
        if (xplayViewInterface != null) {
            currentResolutionInfo = xplayViewInterface.getCurrentResolutionInfo();
        } else {
            currentResolutionInfo = null;
        }
        XplayViewInterface xplayViewInterface2 = this.LJFF;
        if (xplayViewInterface2 == null || (supportResolutionInfos = xplayViewInterface2.getSupportResolutionInfos()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(supportResolutionInfos, 10));
        for (IResolutionInfo iResolutionInfo : supportResolutionInfos) {
            String id = iResolutionInfo.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            String name2 = iResolutionInfo.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            if (currentResolutionInfo != null) {
                name = currentResolutionInfo.getName();
            } else {
                name = null;
            }
            arrayList.add(new C0JFJ(id, name2, Intrinsics.areEqual(name, iResolutionInfo.getName())));
        }
        return arrayList;
    }

    public final void LJJIII() {
        String appId;
        BdpAppContext bdpAppContext;
        IAppInfo appInfo;
        IAppInfo appInfo2;
        BdpAppContext bdpAppContext2 = this.LJIIIZ;
        View view = null;
        if (bdpAppContext2 != null && (appInfo2 = bdpAppContext2.getAppInfo()) != null) {
            appId = appInfo2.getAppId();
        } else {
            appId = null;
        }
        if (appId != null && (bdpAppContext = this.LJIIIZ) != null && (appInfo = bdpAppContext.getAppInfo()) != null && appInfo.isCloudNormalGame()) {
            BdpLogger.i("BatmanManagerDefaultImpl", "resetZOrder openInCloud, return");
            return;
        }
        XplayViewInterface xplayViewInterface = this.LJFF;
        if (xplayViewInterface != null) {
            view = xplayViewInterface.getView();
        }
        Intrinsics.checkNotNull(view);
        SurfaceView surfaceView = (SurfaceView) CollectionsKt___CollectionsKt.firstOrNull(LJJIFFI(view));
        if (surfaceView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resetZOrder surfaceView = ");
            sb.append(surfaceView);
            BdpLogger.d("BatmanManagerDefaultImpl", StringBuilderCache.release(sb));
            surfaceView.setZOrderOnTop(true);
            surfaceView.setZOrderMediaOverlay(true);
            return;
        }
        BdpLogger.e("BatmanManagerDefaultImpl", "resetZOrder surfaceView = null, return");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void onPause() {
        if (C484170Is0.LIZJ()) {
            HashMap map = new HashMap();
            map.put("onHide", Boolean.TRUE);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OnAppHideEvent-->");
            sb.append(map);
            BdpLogger.i("BatmanManagerDefaultImpl", StringBuilderCache.release(sb));
            LJIJI("OnAppHideEvent", map);
            return;
        }
        if (!LJJIIJZLJL()) {
            return;
        }
        doPause();
        HashMap map2 = new HashMap();
        map2.put("onHide", Boolean.TRUE);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("OnAppHideEvent-->");
        sb2.append(map2);
        BdpLogger.i("BatmanManagerDefaultImpl", StringBuilderCache.release(sb2));
        LJIJI("OnAppHideEvent", map2);
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void onResume() {
        String schema;
        String schema2;
        String str = "";
        if (C484170Is0.LIZJ()) {
            NavigateGameModule navigateGameModule = C0JFO.LJJIIJ;
            if (navigateGameModule != null) {
                BdpAppContext bdpAppContext = this.LJIIIZ;
                Intrinsics.checkNotNull(bdpAppContext);
                SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
                if (schemeInfo != null && (schema2 = schemeInfo.toSchema()) != null) {
                    str = schema2;
                }
                navigateGameModule.onResumeByCloud(str);
                return;
            }
            return;
        }
        if (!LJJIIJZLJL()) {
            return;
        }
        doResume();
        NavigateGameModule navigateGameModule2 = C0JFO.LJJIIJ;
        if (navigateGameModule2 != null) {
            BdpAppContext bdpAppContext2 = this.LJIIIZ;
            Intrinsics.checkNotNull(bdpAppContext2);
            SchemaInfo schemeInfo2 = bdpAppContext2.getAppInfo().getSchemeInfo();
            if (schemeInfo2 != null && (schema = schemeInfo2.toSchema()) != null) {
                str = schema;
            }
            navigateGameModule2.onResumeByCloud(str);
        }
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void play() {
        XplayViewInterface xplayViewInterface;
        boolean zIsPlaying;
        XplayViewInterface xplayViewInterface2;
        if (C484170Is0.LIZJ() || !LJJIIJZLJL()) {
            return;
        }
        if (C484170Is0.LIZJ()) {
            zIsPlaying = C484170Is0.LIZJ;
        } else {
            if (LJJIIJZLJL() && (xplayViewInterface = this.LJFF) != null) {
                zIsPlaying = xplayViewInterface.isPlaying();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("play-->");
            sb.append(this.LJ);
            BdpLogger.i("BatmanManagerDefaultImpl", StringBuilderCache.release(sb));
            LJJIII();
            if (this.LJ != XPlayState.INIT_SUCCESS && (xplayViewInterface2 = this.LJFF) != null) {
                xplayViewInterface2.play();
                return;
            }
        }
        if (zIsPlaying) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("play-->");
        sb2.append(this.LJ);
        BdpLogger.i("BatmanManagerDefaultImpl", StringBuilderCache.release(sb2));
        LJJIII();
        if (this.LJ != XPlayState.INIT_SUCCESS) {
        }
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LIZLLL(boolean z) {
        this.LIZJ = z;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIJJLI(boolean z) {
        this.LIZ = z;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIIJ(XPlayState playState) {
        Intrinsics.checkNotNullParameter(playState, "playState");
        this.LJ = playState;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void switchResolution(int i) {
        XplayViewInterface xplayViewInterface;
        if (!C484170Is0.LIZJ() && (xplayViewInterface = this.LJFF) != null) {
            xplayViewInterface.switchResolution(i);
        }
    }

    public final void LJJ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.equals(this.LJIJJLI)) {
            return;
        }
        this.LJIJJLI = text;
        if (this.LJIJI == null) {
            return;
        }
        BdpPool.runOnMain(new ALambdaS178S1100000_1(this, text, 34));
    }

    public static List LJJIFFI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList arrayList = new ArrayList();
        if (view instanceof SurfaceView) {
            arrayList.add(view);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                arrayList.addAll(LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt));
            }
        }
        return arrayList;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIIL(ViewGroup superView) {
        ViewParent parent;
        View view;
        Intrinsics.checkNotNullParameter(superView, "superView");
        XplayViewInterface xplayViewInterface = this.LJFF;
        View view2 = null;
        if (xplayViewInterface != null && (view = xplayViewInterface.getView()) != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (Intrinsics.areEqual(superView, parent)) {
            XplayViewInterface xplayViewInterface2 = this.LJFF;
            if (xplayViewInterface2 != null) {
                view2 = xplayViewInterface2.getView();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(superView, view2);
        }
    }

    public final void LJJIIJ(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        BdpLogger.i("BatmanManagerDefaultImpl", "setHandleMessageListener-->");
        sendMessage("_message_for_connect_ws_");
        ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).initAdDepend();
        final boolean zIsCloudNormalGame = appContext.getAppInfo().isCloudNormalGame();
        C0JFO.LIZIZ(appContext).setCallbackInternal(new InterfaceC493050JFc() { // from class: X.0JFR
            @Override // X.InterfaceC493050JFc
            public final void LIZ(Map<String, Object> map) throws JSONException {
                if (zIsCloudNormalGame) {
                    JSONObject jSONObjectLJI = C19865212hD.LJI("onAdStateChanged", new JSONObject(map));
                    IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJI);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    iBatManMangerLIZ.sendMessage(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    return;
                }
                JSONObject jSONObjectLIZJ = C19865212hD.LIZJ("onAdStateChanged", C19865212hD.LIZ(), map);
                BatmanManagerDefaultImpl batmanManagerDefaultImpl = this;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                batmanManagerDefaultImpl.sendMessage(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            }
        });
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final boolean LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (XGroundPlayerDependImpl.LJ().isPluginInstalled()) {
            return true;
        }
        try {
            boolean zLoad = OldPluginService.createIPluginServicebyMonsterPlugin(false).load("com.ss.android.ugc.aweme.plugin.xground.player");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadResult:");
            sb.append(zLoad);
            BdpLogger.e("BatmanManagerDefaultImpl", StringBuilderCache.release(sb));
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mi.me.clo1.bat1", "chxplpluisrea2", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("load xground plugin error :");
            sb2.append(th.getMessage());
            BdpLogger.e("BatmanManagerDefaultImpl", StringBuilderCache.release(sb2));
            return false;
        }
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIILIIL(BdpAppContext appCtx) {
        int backScGameTimeOut;
        View view;
        Intrinsics.checkNotNullParameter(appCtx, "appCtx");
        if (C484170Is0.LIZJ()) {
            return;
        }
        XplayViewInterface xplayViewInterface = this.LJFF;
        if (xplayViewInterface != null && (view = xplayViewInterface.getView()) != null) {
            view.setVisibility(0);
        }
        LJJIIJ(appCtx);
        LJJIII();
        MiniAppFileDao miniAppFileDao = this.LJIIIIZZ;
        if (miniAppFileDao != null) {
            Intrinsics.checkNotNull(miniAppFileDao);
            XPlayConfigInfo xPlayConfigInfoLJII = XUtils.LJII(appCtx, miniAppFileDao);
            if (xPlayConfigInfoLJII != null && (backScGameTimeOut = xPlayConfigInfoLJII.getBackScGameTimeOut()) > 10) {
                BdpPool.postMain(backScGameTimeOut * 1000, new ALambdaS842S0100000_11(this, 488));
            }
        }
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIILLIIL(String from) {
        Dispatcher dispatcher;
        ExecutorService executorService;
        Intrinsics.checkNotNullParameter(from, "from");
        if (C484170Is0.LIZJ()) {
            C484170Is0.LIZJ = false;
            C0JFN.LIZ.getClass();
            OkHttpClient okHttpClient = C0JFN.LJFF;
            if (okHttpClient != null && (dispatcher = okHttpClient.dispatcher()) != null && (executorService = dispatcher.executorService()) != null) {
                executorService.shutdown();
            }
            WebSocket webSocket = C0JFN.LIZJ;
            if (webSocket != null) {
                webSocket.close(1000, "close");
            }
            QmiHandler.removeCallbacks2(C0JFN.LJII, C0JFN.LJIIIIZZ);
            BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 487));
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            BdpAppContext bdpAppContext = this.LJIIIZ;
            Intrinsics.checkNotNull(bdpAppContext);
            toastUtils.showToast(bdpAppContext.getApplicationContext(), "云加速结束", 0);
            return;
        }
        this.LJIIJ = null;
        if (!LJJIIJZLJL()) {
            return;
        }
        BdpPool.runOnMain(new ALambdaS187S1100000_11(this, from, 16));
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void muteAudio(boolean z) {
        MiniAppFileDao miniAppFileDao = this.LJIIIIZZ;
        if (miniAppFileDao == null || this.LJIIIZ == null) {
            return;
        }
        C472300IXh c472300IXh = C472290IXg.LIZ;
        Intrinsics.checkNotNull(miniAppFileDao);
        GameEngine gameEngine = C472290IXg.LIZIZ(miniAppFileDao).LIZIZ;
        if (gameEngine != GameEngine.UnityWebGL && gameEngine == GameEngine.Unity) {
            UnityNativeEngine.INSTANCE.muteAudio(z);
            return;
        }
        if (z) {
            BdpAppContext bdpAppContext = this.LJIIIZ;
            Intrinsics.checkNotNull(bdpAppContext);
            ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).sendMsgToJsCore("onGameAudioMute", null);
        } else {
            BdpAppContext bdpAppContext2 = this.LJIIIZ;
            Intrinsics.checkNotNull(bdpAppContext2);
            ((JsRuntimeService) bdpAppContext2.getService(JsRuntimeService.class)).sendMsgToJsCore("onGameAudioResume", null);
        }
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void sendMessage(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (C484170Is0.LIZJ()) {
            C0JFN.LIZ.getClass();
            String str = C0JFN.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WebSocket sendMsg msg = ");
            sb.append(content);
            BdpLogger.i(str, StringBuilderCache.release(sb));
            WebSocket webSocket = C0JFN.LIZJ;
            if (webSocket != null) {
                webSocket.send(content);
                return;
            }
            return;
        }
        if (!LJFF()) {
            return;
        }
        try {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendMessage-->");
            sb2.append(content);
            BdpLogger.i("BatmanManagerDefaultImpl", StringBuilderCache.release(sb2));
            XplayViewInterface xplayViewInterface = this.LJFF;
            if (xplayViewInterface != null) {
                xplayViewInterface.sendCustomMessage(content, new ITransfer$SendListener() { // from class: X.0JFV
                    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.ITransfer$SendListener
                    public final void onSendResult(boolean z, int i, String str2, String str3) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onSendResult success-->");
                        sb3.append(z);
                        sb3.append(",seq-->");
                        sb3.append(str3);
                        BdpLogger.i("BatmanManagerDefaultImpl", StringBuilderCache.release(sb3));
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.clo1.bat1", "senme", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BatmanManagerDefaultImpl", "sendMessage error ", e);
        }
    }

    public static Map LJJII(BdpAppContext appContext) throws JSONException {
        String lastNavigateMsg;
        C484220Is5 c484220Is5;
        String schema;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        HashMap map = new HashMap();
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            NavigateGameModule navigateGameModule = C0JFO.LJJIIJ;
            String str = "";
            if (navigateGameModule != null) {
                SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
                if (schemeInfo == null || (schema = schemeInfo.toSchema()) == null) {
                    schema = "";
                }
                navigateGameModule.attachRefererInfoToMap(schema, linkedHashMap);
            }
            NavigateGameModule navigateGameModule2 = C0JFO.LJJIIJ;
            if (navigateGameModule2 != null) {
                lastNavigateMsg = navigateGameModule2.getLastNavigateMsg();
            } else {
                lastNavigateMsg = null;
            }
            if (!TextUtils.isEmpty(lastNavigateMsg)) {
                if (lastNavigateMsg == null) {
                    lastNavigateMsg = "";
                }
                linkedHashMap.put("navigate_msg", lastNavigateMsg);
            }
            linkedHashMap.put("host_AppId", HostAppInfoUtil.getHostInfo().getAppId());
            linkedHashMap.put("host_AppName", HostAppInfoUtil.getHostInfo().getAppName());
            BdpHostInfo hostInfo = HostAppInfoUtil.getHostInfo();
            String appId = appContext.getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            linkedHashMap.put("device_id", hostInfo.getDeviceId(appId));
            linkedHashMap.put("launch_from", appContext.getAppInfo().getScene());
            linkedHashMap.put("uc_runtime", C472370IXo.LIZ("launchfrom", 1));
            linkedHashMap.put("version_type", appContext.getAppInfo().getVersionType().name());
            LJIL(appContext, linkedHashMap);
            synchronized (C484220Is5.LJ) {
                c484220Is5 = C484220Is5.LJFF;
            }
            if (c484220Is5 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c484220Is5.LIZJ);
                sb.append("");
                linkedHashMap.put("host_AppId", StringBuilderCache.release(sb));
                linkedHashMap.put("launch_from", c484220Is5.LIZ);
                JSONObject jSONObject = (JSONObject) linkedHashMap.get("otherLaunchOption");
                if (jSONObject != null) {
                    jSONObject.put(Scene.SCENE_SERVICE, c484220Is5.LIZ);
                }
            }
            map.putAll(linkedHashMap);
            map.put("android_sdk_version", C0JFO.LJI.getAndroidSDKVersion());
            map.put("game_publish_version", C0JFO.LJI.getGamePublishVersion());
            String appId2 = appContext.getAppInfo().getAppId();
            if (appId2 != null) {
                str = appId2;
            }
            map.put("game_app_id", str);
            map.put("appInfoData", C0JFO.LJI(appContext).getAppInfoSyncForCloud());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.clo1.bat1", "gclo2gaexd", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            BdpLogger.e("BatmanManagerDefaultImpl", "addLaunchOptionFromSchema ", e);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getCloudGameExtraData extra2Game = ");
        sb2.append(map);
        BdpLogger.i("BatmanManagerDefaultImpl", StringBuilderCache.release(sb2));
        return map;
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIJI(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C19865212hD.LIZJ(eventName, C19865212hD.LIZ(), map));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        sendMessage(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public static void LJIL(BdpAppContext bdpAppContext, Map map) throws JSONException {
        try {
            IAppInfo appInfo = bdpAppContext.getAppInfo();
            ColdLaunchOptionEntity coldLaunchOption = ((LaunchInfoService) bdpAppContext.getService(LaunchInfoService.class)).getColdLaunchOption();
            SchemaInfo schemeInfo = appInfo.getSchemeInfo();
            Intrinsics.checkNotNull(schemeInfo);
            JSONObject refererInfo = schemeInfo.getRefererInfo();
            if (refererInfo == null) {
                refererInfo = new JSONObject();
            }
            map.put("refererInfo", refererInfo);
            SchemaInfo schemeInfo2 = appInfo.getSchemeInfo();
            Intrinsics.checkNotNull(schemeInfo2);
            JSONObject query = schemeInfo2.getQuery();
            if (query == null) {
                query = new JSONObject();
            }
            map.put("query", query);
            String extraJson = appInfo.getExtraJson();
            if (extraJson != null) {
                map.put(MiPushMessage.KEY_EXTRA, new JSONObject(extraJson));
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, coldLaunchOption.path);
            jSONObject.put(Scene.SCENE_SERVICE, coldLaunchOption.scene);
            jSONObject.put("subScene", coldLaunchOption.subScene);
            jSONObject.put("shareTicket", coldLaunchOption.shareTicket);
            jSONObject.put("groupId", coldLaunchOption.groupId);
            jSONObject.put("isSticky", coldLaunchOption.isSticky);
            map.put("otherLaunchOption", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.clo1.bat1", "alauopt2fsc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            BdpLogger.e("BatmanManagerDefaultImpl", "addLaunchOptionFromSchema ", e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0188, code lost:
    
        if (r24.LJIILL != false) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02de  */
    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(com.bytedance.bdp.appbase.context.BdpAppContext r25, com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame.merge.cloudgame.BatmanManagerDefaultImpl.LJ(com.bytedance.bdp.appbase.context.BdpAppContext, com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao):boolean");
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIILJJIL(Uri uri, final Function0 success, final Function1 fail) {
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(fail, "fail");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadCloudFile is start...uri:");
        sb.append(uri);
        sb.append(",mediaType:");
        sb.append(0);
        BdpLogger.i("BatmanManagerDefaultImpl", StringBuilderCache.release(sb));
        CloudGameBizInterface cloudGameBizInterface = this.LJI;
        if (cloudGameBizInterface != null) {
            cloudGameBizInterface.uploadMediaFile(uri, 0, new CGUploadStatusListener() { // from class: X.0JFS
                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGUploadStatusListener
                public final void onStart() {
                    BdpLogger.i("BatmanManagerDefaultImpl", "uploadCloudFile start...");
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGUploadStatusListener
                public final void onSucceed() {
                    BdpLogger.i("BatmanManagerDefaultImpl", "uploadCloudFile succeed...");
                    success.invoke();
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGUploadStatusListener
                public final void onFailed(String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("uploadCloudFile fail, ");
                    sb2.append(errorMsg);
                    BdpLogger.e("BatmanManagerDefaultImpl", StringBuilderCache.release(sb2));
                    fail.invoke(errorMsg);
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGUploadStatusListener
                public final void onProgress(long j, long j2, float f) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("uploadCloudFile onProgress, current ");
                    sb2.append(j);
                    sb2.append(", total ");
                    sb2.append(j2);
                    sb2.append(", rate:");
                    sb2.append(f);
                    BdpLogger.i("BatmanManagerDefaultImpl", StringBuilderCache.release(sb2));
                }
            });
        }
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIIIZ(final String[] downloadURLs, CloudFileType fileType, final Function1<? super ArrayList<String>, Unit> success, final Function2<? super String, ? super Integer, Unit> fail) {
        String str;
        Intrinsics.checkNotNullParameter(downloadURLs, "downloadURLs");
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(fail, "fail");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadURLs...");
        sb.append(downloadURLs);
        BdpLogger.i("BatmanManagerDefaultImpl", StringBuilderCache.release(sb));
        final ArrayList arrayList = new ArrayList();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        int i = C484210Is4.LIZIZ[fileType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = ".mp4";
            }
        } else {
            str = ".jpg";
        }
        for (String str2 : downloadURLs) {
            if (str2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(System.currentTimeMillis());
                sb2.append(str);
                String strRelease = StringBuilderCache.release(sb2);
                CloudGameBizInterface cloudGameBizInterface = this.LJI;
                if (cloudGameBizInterface != null) {
                    cloudGameBizInterface.downloadMediaFile(str2, strRelease, new IDownloadListener() { // from class: X.0JSG
                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onCanceled(DownloadInfo downloadInfo) {
                            String url;
                            Object[] objArr = new Object[1];
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onCanceled for ");
                            if (downloadInfo != null) {
                                url = downloadInfo.getUrl();
                            } else {
                                url = null;
                            }
                            sb3.append(url);
                            objArr[0] = StringBuilderCache.release(sb3);
                            BdpLogger.i("BatmanManagerDefaultImpl", objArr);
                            Ref.BooleanRef booleanRef2 = booleanRef;
                            if (!booleanRef2.element) {
                                booleanRef2.element = true;
                                fail.invoke("upload cancel", -1003);
                            }
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFirstStart(DownloadInfo downloadInfo) {
                            String url;
                            Object[] objArr = new Object[1];
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onFirstStart for ");
                            if (downloadInfo != null) {
                                url = downloadInfo.getUrl();
                            } else {
                                url = null;
                            }
                            sb3.append(url);
                            objArr[0] = StringBuilderCache.release(sb3);
                            BdpLogger.i("BatmanManagerDefaultImpl", objArr);
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onPause(DownloadInfo downloadInfo) {
                            String url;
                            Object[] objArr = new Object[1];
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onPause for ");
                            if (downloadInfo != null) {
                                url = downloadInfo.getUrl();
                            } else {
                                url = null;
                            }
                            sb3.append(url);
                            objArr[0] = StringBuilderCache.release(sb3);
                            BdpLogger.i("BatmanManagerDefaultImpl", objArr);
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onPrepare(DownloadInfo downloadInfo) {
                            String url;
                            Object[] objArr = new Object[1];
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onPrepare for ");
                            if (downloadInfo != null) {
                                url = downloadInfo.getUrl();
                            } else {
                                url = null;
                            }
                            sb3.append(url);
                            objArr[0] = StringBuilderCache.release(sb3);
                            BdpLogger.i("BatmanManagerDefaultImpl", objArr);
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onProgress(DownloadInfo downloadInfo) {
                            String url;
                            Object[] objArr = new Object[1];
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onProgress for ");
                            if (downloadInfo != null) {
                                url = downloadInfo.getUrl();
                            } else {
                                url = null;
                            }
                            sb3.append(url);
                            objArr[0] = StringBuilderCache.release(sb3);
                            BdpLogger.i("BatmanManagerDefaultImpl", objArr);
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onStart(DownloadInfo downloadInfo) {
                            String url;
                            Object[] objArr = new Object[1];
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onStart for ");
                            if (downloadInfo != null) {
                                url = downloadInfo.getUrl();
                            } else {
                                url = null;
                            }
                            sb3.append(url);
                            objArr[0] = StringBuilderCache.release(sb3);
                            BdpLogger.i("BatmanManagerDefaultImpl", objArr);
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFirstSuccess(DownloadInfo downloadInfo) {
                            String url;
                            String savePath;
                            Object[] objArr = new Object[1];
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onFirstSuccess for ");
                            if (downloadInfo != null) {
                                url = downloadInfo.getUrl();
                            } else {
                                url = null;
                            }
                            sb3.append(url);
                            objArr[0] = StringBuilderCache.release(sb3);
                            BdpLogger.i("BatmanManagerDefaultImpl", objArr);
                            ArrayList<String> arrayList2 = arrayList;
                            if (downloadInfo == null || (savePath = downloadInfo.getSavePath()) == null) {
                                savePath = "";
                            }
                            arrayList2.add(savePath);
                            if (arrayList.size() == downloadURLs.length) {
                                Ref.BooleanRef booleanRef2 = booleanRef;
                                if (!booleanRef2.element) {
                                    booleanRef2.element = true;
                                    success.invoke(arrayList);
                                }
                            }
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onSuccessed(DownloadInfo downloadInfo) {
                            String url;
                            String savePath;
                            Object[] objArr = new Object[1];
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onSuccessed for ");
                            String name = null;
                            if (downloadInfo != null) {
                                url = downloadInfo.getUrl();
                            } else {
                                url = null;
                            }
                            sb3.append(url);
                            objArr[0] = StringBuilderCache.release(sb3);
                            BdpLogger.i("BatmanManagerDefaultImpl", objArr);
                            StringBuilder sb4 = StringBuilderCache.get();
                            if (downloadInfo != null) {
                                savePath = downloadInfo.getSavePath();
                            } else {
                                savePath = null;
                            }
                            sb4.append(savePath);
                            sb4.append('/');
                            if (downloadInfo != null) {
                                name = downloadInfo.getName();
                            }
                            sb4.append(name);
                            arrayList.add(StringBuilderCache.release(sb4));
                            if (arrayList.size() == downloadURLs.length) {
                                Ref.BooleanRef booleanRef2 = booleanRef;
                                if (!booleanRef2.element) {
                                    booleanRef2.element = true;
                                    success.invoke(arrayList);
                                }
                            }
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                            String url;
                            Object[] objArr = new Object[1];
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onFailed for ");
                            if (downloadInfo != null) {
                                url = downloadInfo.getUrl();
                            } else {
                                url = null;
                            }
                            sb3.append(url);
                            objArr[0] = StringBuilderCache.release(sb3);
                            BdpLogger.e("BatmanManagerDefaultImpl", objArr);
                            Ref.BooleanRef booleanRef2 = booleanRef;
                            if (!booleanRef2.element) {
                                booleanRef2.element = true;
                                fail.invoke("upload fail", -1002);
                            }
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                            String url;
                            Object[] objArr = new Object[1];
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onRetry for ");
                            if (downloadInfo != null) {
                                url = downloadInfo.getUrl();
                            } else {
                                url = null;
                            }
                            sb3.append(url);
                            objArr[0] = StringBuilderCache.release(sb3);
                            BdpLogger.i("BatmanManagerDefaultImpl", objArr);
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                            String url;
                            Object[] objArr = new Object[1];
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onRetryDelay for ");
                            if (downloadInfo != null) {
                                url = downloadInfo.getUrl();
                            } else {
                                url = null;
                            }
                            sb3.append(url);
                            objArr[0] = StringBuilderCache.release(sb3);
                            BdpLogger.i("BatmanManagerDefaultImpl", objArr);
                        }
                    });
                }
            }
        }
    }

    @Override // com.minigame.merge.miniapp.cloudminigame.base.IBatManManger
    public final void LJIJJ(final BdpAppContext appCtx, MiniAppFileDao fileDao, ViewGroup rootView, int i, final C0JFL playFailCallback) throws JSONException {
        String gameId;
        ViewGroup.LayoutParams layoutParams;
        View view;
        String strRelease;
        Intrinsics.checkNotNullParameter(appCtx, "appCtx");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(playFailCallback, "playFailCallback");
        this.LJIIIIZZ = fileDao;
        this.LJIIIZ = appCtx;
        this.LJII = rootView;
        this.LJIIJJI = i;
        this.LJIIL = System.currentTimeMillis();
        if (C484170Is0.LIZ(fileDao)) {
            if (C484170Is0.LIZ(fileDao)) {
                playFailCallback.onPlaySuccess();
                playFailCallback.onFirstFrame();
                BdpPool.runOnMain(new ALambdaS536S0200000_11(this, rootView, 109));
                C484180Is1 c484180Is1LIZIZ = C484170Is0.LIZIZ(fileDao);
                Intrinsics.checkNotNull(c484180Is1LIZIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ws://");
                sb.append(c484180Is1LIZIZ.LIZIZ());
                sb.append(':');
                sb.append(c484180Is1LIZIZ.LIZJ());
                sb.append("/cloud_mock");
                String strRelease2 = StringBuilderCache.release(sb);
                BdpAppContext bdpAppContext = this.LJIIIZ;
                Intrinsics.checkNotNull(bdpAppContext);
                Map mapLJJII = LJJII(bdpAppContext);
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : ((HashMap) mapLJJII).entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue().toString());
                }
                String strEncode = URLEncoder.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                if (StringsKt__StringsKt.contains$default((CharSequence) strRelease2, (CharSequence) "?", false, 2, (Object) null)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease2);
                    sb2.append("&mock_start=");
                    sb2.append(strEncode);
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease2);
                    sb3.append("?mock_start=");
                    sb3.append(strEncode);
                    strRelease = StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("mockConnectWsServer mockWsUrl = ");
                sb4.append(strRelease);
                BdpLogger.e("BatmanManagerDefaultImpl", StringBuilderCache.release(sb4));
                LJJ("长连接 链接中... ");
                BdpAppContext bdpAppContext2 = this.LJIIIZ;
                Intrinsics.checkNotNull(bdpAppContext2);
                this.LJIJ = new CloudGameMsgListener(bdpAppContext2);
                LJJIIJ(appCtx);
                C0JFN c0jfn = C0JFN.LIZ;
                WebSocketListener webSocketListener = new WebSocketListener() { // from class: X.0JFQ
                    @Override // okhttp3.WebSocketListener
                    public final void onMessage(WebSocket webSocket, String text) {
                        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                        Intrinsics.checkNotNullParameter(text, "text");
                        CloudGameMsgListener cloudGameMsgListener = this.LIZ.LJIJ;
                        Intrinsics.checkNotNull(cloudGameMsgListener);
                        cloudGameMsgListener.LIZIZ(text);
                    }

                    @Override // okhttp3.WebSocketListener
                    public final void onOpen(WebSocket webSocket, Response response) {
                        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                        Intrinsics.checkNotNullParameter(response, "response");
                        super.onOpen(webSocket, response);
                        this.LIZ.LJJ("ws 链接成功");
                    }

                    @Override // okhttp3.WebSocketListener
                    public final void onFailure(WebSocket webSocket, Throwable t2, Response response) {
                        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        super.onFailure(webSocket, t2, response);
                        this.LIZ.LJJ("ws 链接失败 , 请确定 open_cloud.flag  端口或者Ip 是否正确");
                        playFailCallback.LIZIZ(t2.getMessage());
                    }

                    @Override // okhttp3.WebSocketListener
                    public final void onClosed(WebSocket webSocket, int i2, String reason) {
                        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        super.onClosed(webSocket, i2, reason);
                        BatmanManagerDefaultImpl batmanManagerDefaultImpl = this.LIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("ws 关闭 code =");
                        sb5.append(i2);
                        sb5.append(" reason = ");
                        sb5.append(reason);
                        batmanManagerDefaultImpl.LJJ(StringBuilderCache.release(sb5));
                    }
                };
                c0jfn.getClass();
                C0JFN.LIZLLL.add(webSocketListener);
                C0JFO.LJJII.setCloudProxy(new C0JFX() { // from class: X.0JFP
                    @Override // X.C0JFX
                    public final boolean LIZ() {
                        return this.LIZ.LJFF();
                    }

                    @Override // X.C0JFX
                    public final void LIZIZ() {
                        BdpLogger.e("BatmanManagerDefaultImpl", "showClientGame");
                        this.LIZ.LJIILLIIL("sc_client_mock");
                    }

                    @Override // X.C0JFX
                    public final void LIZJ(JSONObject data) throws JSONException {
                        Intrinsics.checkNotNullParameter(data, "data");
                        JSONObject jSONObjectLIZLLL = C19865212hD.LIZLLL("ClientGameDataEvent", C19865212hD.LIZ(), data);
                        BatmanManagerDefaultImpl batmanManagerDefaultImpl = this.LIZ;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        batmanManagerDefaultImpl.sendMessage(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        ToastUtils.INSTANCE.showToast(appCtx.getApplicationContext(), "底下SC 游戏加载完成", 1);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("sendDataToCloudGame data = ");
                        sb5.append(data);
                        BdpLogger.e("BatmanManagerDefaultImpl", StringBuilderCache.release(sb5));
                    }
                });
                c0jfn.LIZ(strRelease);
                return;
            }
            return;
        }
        C473250IaO.LIZ = System.currentTimeMillis();
        C473260IaP c473260IaP = new C473260IaP("mp_cloud_game_start", appCtx, null, null);
        c473260IaP.LIZIZ(Long.valueOf(System.currentTimeMillis() - C473250IaO.LIZIZ), "cloud_during");
        c473260IaP.LIZIZ(Long.valueOf(System.currentTimeMillis()), "time");
        c473260IaP.LIZ();
        C0JJ3 hostClientUserInfo = ((UserInfoManager) appCtx.getService(UserInfoManager.class)).getHostClientUserInfo();
        String deviceId = HostAppInfoUtil.getInstance().getDeviceId();
        String str = "";
        Pair pair = new Pair("", "");
        XPlayConfigInfo xPlayConfigInfoLJII = XUtils.LJII(appCtx, fileDao);
        if (xPlayConfigInfoLJII == null || (gameId = xPlayConfigInfoLJII.getGameId()) == null) {
            gameId = "";
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("game id = ");
        sb5.append(gameId);
        BdpLogger.i("XUtils", StringBuilderCache.release(sb5));
        if (gameId.length() != 0) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) gameId, new String[]{"###"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() >= 2) {
                pair = new Pair(listSplit$default.get(0), listSplit$default.get(1));
            }
        }
        if (((CharSequence) pair.getFirst()).length() == 0) {
            playFailCallback.LIZ("加载失败，请重试");
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("XplayManager config is error ,game_id =  ");
            sb6.append((String) pair.getFirst());
            sb6.append(", ");
            sb6.append((String) pair.getSecond());
            BdpLogger.i("BatmanManagerDefaultImpl", StringBuilderCache.release(sb6));
            return;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("init from metaInfo gameid = ");
        sb7.append((String) pair.getFirst());
        sb7.append(", channel =  ");
        sb7.append((String) pair.getSecond());
        BdpLogger.i("BatmanManagerDefaultImpl", StringBuilderCache.release(sb7));
        XGroundPlayerService.Companion companion = XGroundPlayerService.Companion;
        XGroundPlayerService xGroundPlayerService = companion.get();
        Activity currentActivity = appCtx.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        Context applicationContext = currentActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String str2 = hostClientUserInfo.LJI;
        if (str2 != null) {
            str = str2;
        }
        Intrinsics.checkNotNull(deviceId);
        xGroundPlayerService.initialize(applicationContext, str, deviceId);
        XGroundPlayerService xGroundPlayerService2 = companion.get();
        Activity currentActivity2 = appCtx.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.LJI = xGroundPlayerService2.createCloudGameBusiness((FragmentActivity) currentActivity2);
        rootView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0JFT
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                View view3;
                BatmanManagerDefaultImpl batmanManagerDefaultImpl = this.a;
                if (batmanManagerDefaultImpl.LJIIJ == null) {
                    XplayViewInterface xplayViewInterface = batmanManagerDefaultImpl.LJFF;
                    if (xplayViewInterface != null) {
                        view3 = xplayViewInterface.getView();
                    } else {
                        view3 = null;
                    }
                    Intrinsics.checkNotNull(view3);
                    batmanManagerDefaultImpl.LJIIJ = (SurfaceView) CollectionsKt___CollectionsKt.firstOrNull(BatmanManagerDefaultImpl.LJJIFFI(view3));
                    BatmanManagerDefaultImpl batmanManagerDefaultImpl2 = this.a;
                    if (batmanManagerDefaultImpl2.LJIIJ != null) {
                        batmanManagerDefaultImpl2.LJJIII();
                    }
                }
            }
        });
        HashMap map = new HashMap();
        map.put("LOCATION", 0);
        this.LJFF = companion.get().createXplayView(this.LJI);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("rootView width: ");
        sb8.append(rootView.getWidth());
        sb8.append(", height: ");
        sb8.append(rootView.getHeight());
        BdpLogger.i("BatmanManagerDefaultImpl", StringBuilderCache.release(sb8));
        CGFunctionConfig cGFunctionConfig = new CGFunctionConfig();
        cGFunctionConfig.setEnableMediaImageUpload(true);
        cGFunctionConfig.setEnableMediaImageDownload(true);
        cGFunctionConfig.setEnableMediaVideoDownload(true);
        int i2 = this.LJIIJJI;
        int i3 = C482310Ip0.LIZIZ;
        C473260IaP c473260IaP2 = new C473260IaP("mp_init_xplay_start", appCtx, null, null);
        c473260IaP2.LIZ.kv("minigame_type", Integer.valueOf(i2));
        c473260IaP2.LIZ();
        XplayViewInterface xplayViewInterface = this.LJFF;
        if (xplayViewInterface != null) {
            XplayStartParams xplayStartParams = new XplayStartParams();
            xplayStartParams.LIZJ = rootView.getWidth();
            xplayStartParams.LIZLLL = rootView.getHeight();
            String str3 = (String) pair.getFirst();
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            xplayStartParams.LIZ = str3;
            String str4 = (String) pair.getSecond();
            Intrinsics.checkNotNullParameter(str4, "<set-?>");
            xplayStartParams.LIZIZ = str4;
            Map<String, ? extends Object> mapLJJII2 = LJJII(appCtx);
            Intrinsics.checkNotNullParameter(mapLJJII2, "<set-?>");
            xplayStartParams.LJII = mapLJJII2;
            xplayStartParams.LJ();
            xplayStartParams.LJIJJ = map;
            xplayStartParams.LJIL = cGFunctionConfig;
            xplayViewInterface.init(xplayStartParams, new XGroundPlayerListener(appCtx, this.LJIIJJI, this.LJIIL, playFailCallback));
        }
        CloudGameBizInterface cloudGameBizInterface = this.LJI;
        if (cloudGameBizInterface != null) {
            cloudGameBizInterface.init(null, new BusinessListener(appCtx) { // from class: X.0JL5
                public final CloudGameMsgListener LIZ;

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
                public final void onReceiveExitGameRequest() {
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
                public final void onReceiveAuthRequest() {
                    BusinessListener.DefaultImpls.onReceiveAuthRequest(this);
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
                public final void onReceiveRealNameAuthRequest() {
                    BusinessListener.DefaultImpls.onReceiveRealNameAuthRequest(this);
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
                public void onCommonBizEvent(CloudGameBizEvent cloudGameBizEvent) {
                    BusinessListener.DefaultImpls.onCommonBizEvent(this, cloudGameBizEvent);
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
                public final void onCommonNotify(Map<String, Object> map2) {
                    BusinessListener.DefaultImpls.onCommonNotify(this, map2);
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
                public final void onReceiveMiddlewareCustomMsg(JSONObject jSONObject2) {
                    BusinessListener.DefaultImpls.onReceiveMiddlewareCustomMsg(this, jSONObject2);
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
                public final void onReceivePodInfo(JSONObject jSONObject2) {
                    BusinessListener.DefaultImpls.onReceivePodInfo(this, jSONObject2);
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
                public final void onReceiveCustomMsg(String str5) {
                    this.LIZ.LIZIZ(str5);
                }

                {
                    Intrinsics.checkNotNullParameter(appCtx, "appContext");
                    this.LIZ = new CloudGameMsgListener(appCtx);
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
                public final void showShareImageDialog(String str5, boolean z) {
                    BusinessListener.DefaultImpls.showShareImageDialog(this, str5, z);
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.BusinessListener
                public final void cloudFileTransfer(String transferId, String[] urls, String str5, Function2<? super Boolean, ? super String, Unit> function2) {
                    Intrinsics.checkNotNullParameter(transferId, "transferId");
                    Intrinsics.checkNotNullParameter(urls, "urls");
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("cloudFileTransfer, transferId:");
                    sb9.append(transferId);
                    sb9.append(", urls:");
                    sb9.append(urls);
                    sb9.append(", extra:");
                    sb9.append(str5);
                    BdpLogger.i("XGroundOpenPlatformListener", StringBuilderCache.release(sb9));
                    this.LIZ.LIZ(urls, str5, function2);
                }
            });
        }
        CloudGameBizInterface cloudGameBizInterface2 = this.LJI;
        if (cloudGameBizInterface2 != null) {
            cloudGameBizInterface2.setAudioCaptureListener(new CGAudioCaptureListener() { // from class: X.0JFW
                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.audio.CGAudioCaptureListener
                public final void onAudioCaptureStateChanged(boolean z) {
                    BdpLogger.i("BatmanManagerDefaultImpl", "onAudioCaptureStateChanged");
                    if (z) {
                        BdpLogger.i("BatmanManagerDefaultImpl", "enableAudioCapture start audio capture");
                        XplayViewInterface xplayViewInterface2 = this.LIZ.LJFF;
                        if (xplayViewInterface2 != null) {
                            xplayViewInterface2.enableAudioCapture(true);
                            return;
                        }
                        return;
                    }
                    BdpLogger.i("BatmanManagerDefaultImpl", "enableAudioCapture is false, stop audio capture");
                    XplayViewInterface xplayViewInterface3 = this.LIZ.LJFF;
                    if (xplayViewInterface3 == null) {
                        return;
                    }
                    xplayViewInterface3.enableAudioCapture(false);
                }
            });
        }
        CloudGameBizInterface cloudGameBizInterface3 = this.LJI;
        if (cloudGameBizInterface3 != null) {
            cloudGameBizInterface3.setLocationListener(new CloudGameLocationListener(appCtx) { // from class: X.0JHb
                public final BdpAppContext LIZ;

                {
                    Intrinsics.checkNotNullParameter(appCtx, "context");
                    this.LIZ = appCtx;
                }

                @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.location.CloudGameLocationListener
                public final void onRequestCurrentLocation(final Function4<? super Integer, ? super CloudGameLocation, ? super String, ? super String, Unit> requestResultCallback) {
                    Intrinsics.checkNotNullParameter(requestResultCallback, "requestResultCallback");
                    BdpLogger.i("XGroundOpenPlatformListener", "onRequestCurrentLocation ...");
                    JSONObject authSetting = ((PreferenceService) this.LIZ.getService(PreferenceService.class)).getAuthSetting();
                    if (!authSetting.optBoolean("scope.userLocation")) {
                        BdpLogger.i("XGroundOpenPlatformListener", "scope.userLocation is  false, return auth deny");
                        requestResultCallback.invoke(0, null, "10200", "getLocation:fail auth deny");
                        return;
                    }
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("scope.userLocation ");
                    sb9.append(authSetting);
                    BdpLogger.i("XGroundOpenPlatformListener", StringBuilderCache.release(sb9));
                    ((LocationService) this.LIZ.getService(LocationService.class)).getLocation("wgs84", new ExtendDataFetchListener<GetLocationEntity, GetLocationEntity.FailType>() { // from class: X.0wvm
                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                        public final void onCommonError(ExtendDataFetchResult<GetLocationEntity, GetLocationEntity.FailType> operateResult) {
                            Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                            requestResultCallback.invoke(0, null, String.valueOf(operateResult.getFailType()), "get location onCommonError");
                        }

                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                        public final void onSuccess(GetLocationEntity getLocationEntity) {
                            GetLocationEntity data = getLocationEntity;
                            Intrinsics.checkNotNullParameter(data, "data");
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("onSuccess, data: ");
                            sb10.append(data.latitude);
                            sb10.append(", ");
                            sb10.append(data.longitude);
                            sb10.append(',');
                            sb10.append(data.accuracy);
                            sb10.append(", ");
                            sb10.append(data.speed);
                            sb10.append(", ");
                            sb10.append(data.city);
                            sb10.append(", ");
                            sb10.append(data.altitude);
                            sb10.append(", ");
                            sb10.append(data.horizontalAccuracy);
                            sb10.append(", ");
                            sb10.append(data.verticalAccuracy);
                            BdpLogger.i("XGroundOpenPlatformListener", StringBuilderCache.release(sb10));
                            requestResultCallback.invoke(1, new CloudGameLocation(data.latitude, data.longitude, System.currentTimeMillis(), (float) data.accuracy), "0", "success");
                        }

                        @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
                        public final void onBusinessError(Enum r6, ExtendDataFetchResult operateResult) {
                            GetLocationEntity.FailType failType = (GetLocationEntity.FailType) r6;
                            Intrinsics.checkNotNullParameter(failType, "failType");
                            Intrinsics.checkNotNullParameter(operateResult, "operateResult");
                            requestResultCallback.invoke(0, null, failType.toString(), "get location onCommonError");
                        }
                    });
                }
            });
        }
        CloudGameBizInterface cloudGameBizInterface4 = this.LJI;
        if (cloudGameBizInterface4 != null) {
            cloudGameBizInterface4.addPermissionListener(new C493070JFe(appCtx));
        }
        CloudGameBizInterface cloudGameBizInterface5 = this.LJI;
        if (cloudGameBizInterface5 != null) {
            cloudGameBizInterface5.setMediaDownloadListener(new XGroundMediaDownloadListener(appCtx));
        }
        CloudGameBizInterface cloudGameBizInterface6 = this.LJI;
        if (cloudGameBizInterface6 != null) {
            cloudGameBizInterface6.setMediaUploadListener(new XGroundMediaUploadListener(appCtx));
        }
        if (LJJIIJZLJL()) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("superView.childCount-after->");
            sb9.append(rootView.getChildCount());
            BdpLogger.i("BatmanManagerDefaultImpl", StringBuilderCache.release(sb9));
            if (XUtils.LIZ) {
                layoutParams = new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 400, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            }
            XplayViewInterface xplayViewInterface2 = this.LJFF;
            if (xplayViewInterface2 != null && (view = xplayViewInterface2.getView()) != null) {
                view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            }
            XplayViewInterface xplayViewInterface3 = this.LJFF;
            Intrinsics.checkNotNull(xplayViewInterface3);
            rootView.addView(xplayViewInterface3.getView(), 0, layoutParams);
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("superView.childCount-before->");
            sb10.append(rootView.getChildCount());
            BdpLogger.i("BatmanManagerDefaultImpl", StringBuilderCache.release(sb10));
            int childCount = rootView.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(rootView, i4);
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("testView index ");
                sb11.append(i4);
                sb11.append(": ");
                sb11.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getClass().getSimpleName());
                BdpLogger.d("BatmanManagerDefaultImpl", StringBuilderCache.release(sb11));
            }
        }
        C0JFO.LJJII.setCloudProxy(new C0JFX() { // from class: com.ss.android.ugc.aweme.minigame.merge.cloudgame.BatmanManagerDefaultImpl$init$4
            @Override // X.C0JFX
            public final void LIZIZ() {
                BdpLogger.e("BatmanManagerDefaultImpl", "showClientGame");
                this.LIZ.LJIILLIIL("sc_client");
            }

            @Override // X.C0JFX
            public final boolean LIZ() {
                BdpPool.runOnMain(new ALambdaS842S0100000_11(this.LIZ, 486));
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append("hasRunCloudGame isCloudGameRunning = ");
                sb12.append(this.LIZ.LJFF());
                BdpLogger.e("BatmanManagerDefaultImpl", StringBuilderCache.release(sb12));
                return this.LIZ.LJFF();
            }

            @Override // X.C0JFX
            public final void LIZJ(JSONObject data) throws JSONException {
                Intrinsics.checkNotNullParameter(data, "data");
                JSONObject jSONObjectLIZLLL = C19865212hD.LIZLLL("ClientGameDataEvent", C19865212hD.LIZ(), data);
                BatmanManagerDefaultImpl batmanManagerDefaultImpl = this.LIZ;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                batmanManagerDefaultImpl.sendMessage(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append("sendDataToCloudGame data = ");
                sb12.append(data);
                BdpLogger.e("BatmanManagerDefaultImpl", StringBuilderCache.release(sb12));
            }
        });
    }
}
