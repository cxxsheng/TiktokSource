package com.ss.android.ugc.aweme.live_ad.game_promote;

import O.O;
import X.C11M6;
import X.C11NE;
import X.C11PG;
import X.C11PI;
import X.C11QX;
import X.InterfaceC19773912Ic;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListenerForInstall;
import com.ss.android.download.api.download.extend.DownloadCompletedListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.live_ad.game_promote.LiveAdGameDownloader;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class LiveAdGameDownloader {
    public static final /* synthetic */ int LJIIJJI = 0;
    public AdDownloadModel LIZIZ;
    public AdDownloadController LIZJ;
    public DownloadEventConfig LJ;
    public C11M6 LJFF;
    public JSONObject LJI;
    public JSONObject LJII;
    public Function1<Object, Unit> LJIIIIZZ;
    public Function2<Object, ? super String, Unit> LJIIIZ;
    public volatile Boolean LJIIJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS337S0000000_39.get$arr$(644));
    public final ConcurrentHashMap<String, ConcurrentHashMap<Integer, WeakReference<C11PG>>> LIZLLL = new ConcurrentHashMap<>();

    public final IAdAppDownloadService LIZJ() {
        return (IAdAppDownloadService) this.LIZ.getValue();
    }

    public LiveAdGameDownloader() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "LiveAdGameDownloader_<init>_mainHandler");
    }

    public static void LJ(int i, DownloadShortInfo downloadShortInfo, C11PG c11pg) {
        long j;
        long j2;
        long j3;
        int i2;
        String str;
        boolean z;
        long j4 = -1;
        if (downloadShortInfo != null) {
            j = downloadShortInfo.currentBytes;
            j2 = downloadShortInfo.realCurrentBytes;
            j3 = downloadShortInfo.realDownloadTime;
            j4 = downloadShortInfo.totalBytes;
        } else {
            j = -1;
            j2 = -1;
            j3 = -1;
        }
        if (downloadShortInfo != null) {
            i2 = downloadShortInfo.failStatus;
            str = downloadShortInfo.fileName;
            z = downloadShortInfo.onlyWifi;
        } else {
            i2 = 0;
            str = null;
            z = false;
        }
        c11pg.LIZ(new C11QX(i, j4, j, j2, j3, str, i2, z, null, null, 1792));
    }

    public final void LIZIZ(Context context, JSONObject params, JSONObject extra) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LJI = C11NE.LIZ(params);
        JSONObject jSONObjectLIZIZ = C11NE.LIZIZ(params);
        this.LJII = jSONObjectLIZIZ;
        JSONObject jSONObject = this.LJI;
        if (jSONObject != null && jSONObjectLIZIZ != null) {
            Intrinsics.checkNotNull(jSONObject);
            JSONObject jSONObject2 = this.LJII;
            Intrinsics.checkNotNull(jSONObject2);
            LIZLLL(jSONObject, jSONObject2, extra);
            JSONObject jSONObject3 = this.LJII;
            boolean z = false;
            if (jSONObject3 != null && jSONObject3.optInt("force", 0) == 1) {
                z = true;
            }
            AdDownloadModel adDownloadModel = this.LIZIZ;
            if (adDownloadModel != null) {
                LIZJ().LJIIJ();
                String downloadTaskKey = TTDownloader.inst(context).getDownloadTaskKey(adDownloadModel);
                if (Intrinsics.areEqual(this.LJIIJ, Boolean.TRUE) && !TextUtils.isEmpty(downloadTaskKey)) {
                    LIZJ().LJIIJ().cancel(downloadTaskKey, z);
                } else {
                    LIZJ().LJIIJ().cancel(adDownloadModel.getDownloadUrl(), z);
                }
            }
        }
    }

    public final void LJI(Context context, JSONObject params, JSONObject extra) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LJI = C11NE.LIZ(params);
        JSONObject jSONObjectLIZIZ = C11NE.LIZIZ(params);
        this.LJII = jSONObjectLIZIZ;
        JSONObject jSONObject = this.LJI;
        if (jSONObject != null && jSONObjectLIZIZ != null) {
            Intrinsics.checkNotNull(jSONObject);
            JSONObject jSONObject2 = this.LJII;
            Intrinsics.checkNotNull(jSONObject2);
            LIZLLL(jSONObject, jSONObject2, extra);
            JSONObject jSONObject3 = this.LJII;
            if (jSONObject3 != null) {
                int iOptInt = jSONObject3.optInt("token");
                AdDownloadModel adDownloadModel = this.LIZIZ;
                if (adDownloadModel != null) {
                    LIZJ().LJIIJ();
                    String downloadTaskKey = TTDownloader.inst(context).getDownloadTaskKey(adDownloadModel);
                    if (Intrinsics.areEqual(this.LJIIJ, Boolean.TRUE) && !TextUtils.isEmpty(downloadTaskKey)) {
                        TTDownloader.inst(context.getApplicationContext()).unbind(downloadTaskKey, iOptInt, true);
                    } else {
                        LIZJ().LJIIJ().unbind(adDownloadModel.getDownloadUrl(), iOptInt);
                    }
                }
            }
        }
    }

    public final void LJII(Context context, JSONObject params, JSONObject extra) {
        DownloadInfo downloadInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LJI = C11NE.LIZ(params);
        JSONObject jSONObjectLIZIZ = C11NE.LIZIZ(params);
        this.LJII = jSONObjectLIZIZ;
        if (this.LJI != null && jSONObjectLIZIZ != null) {
            String strOptString = jSONObjectLIZIZ.optString("download_url");
            if (strOptString == null) {
                strOptString = "";
            }
            List<DownloadInfo> downloadInfoList = Downloader.getInstance(context).getDownloadInfoList(strOptString);
            if (downloadInfoList != null && (!downloadInfoList.isEmpty())) {
                DownloadInfo downloadInfo2 = downloadInfoList.get(0);
                if ((downloadInfo2 instanceof DownloadInfo) && (downloadInfo = downloadInfo2) != null) {
                    JSONObject jSONObject = this.LJII;
                    long jOptLong = 0;
                    if (jSONObject != null) {
                        jOptLong = jSONObject.optLong("throttle_net_speed", 0L);
                    }
                    Downloader.getInstance(context).setThrottleNetSpeed(downloadInfo.getId(), jOptLong);
                }
            }
        }
    }

    public final void LIZ(Context context, JSONObject params, JSONObject extra) {
        String strOptString;
        String logExtra;
        Boolean boolValueOf;
        AdDownloadController adDownloadController;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LJI = C11NE.LIZ(params);
        JSONObject jSONObjectLIZIZ = C11NE.LIZIZ(params);
        this.LJII = jSONObjectLIZIZ;
        JSONObject jSONObject = this.LJI;
        if (jSONObject != null && jSONObjectLIZIZ != null) {
            String str = "";
            String strOptString2 = jSONObject.optString("ad_tag", "");
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            JSONObject jSONObject2 = this.LJI;
            if (jSONObject2 == null || (strOptString = jSONObject2.optString("ad_refer", "")) == null) {
                strOptString = "";
            }
            JSONObject jSONObject3 = this.LJI;
            Intrinsics.checkNotNull(jSONObject3);
            JSONObject jSONObject4 = this.LJII;
            Intrinsics.checkNotNull(jSONObject4);
            LIZLLL(jSONObject3, jSONObject4, extra);
            this.LJ = LIZJ().getDownloadDepend().LJ(strOptString, strOptString2, new JSONObject(), !Intrinsics.areEqual(strOptString, "landing_page"), false);
            InterfaceC19773912Ic downloadDepend = LIZJ().getDownloadDepend();
            AdDownloadModel adDownloadModel = this.LIZIZ;
            JSONObject extra2 = null;
            if (adDownloadModel != null) {
                logExtra = adDownloadModel.getLogExtra();
            } else {
                logExtra = null;
            }
            AdDownloadController adDownloadControllerLJIJ = downloadDepend.LJIJ(0, logExtra);
            this.LIZJ = adDownloadControllerLJIJ;
            if (adDownloadControllerLJIJ != null) {
                adDownloadControllerLJIJ.setEnableDownloadHandlerTaskKey(true);
            }
            Function2<Object, ? super String, Unit> function2 = this.LJIIIZ;
            if (function2 != null) {
                AdDownloadController adDownloadController2 = this.LIZJ;
                try {
                    JSONObject jSONObject5 = new JSONObject();
                    JSONObject jSONObjectOptJSONObject = params.optJSONObject(MiPushMessage.KEY_EXTRA);
                    if (jSONObjectOptJSONObject != null) {
                        ToolUtils.copyJson(jSONObjectOptJSONObject, jSONObject5);
                    }
                    ToolUtils.copyJson(extra, jSONObject5);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv9.gam147.liv686", "createRoutOutCertData", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                function2.invoke(adDownloadController2, str);
            }
            JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("download_info");
            if (jSONObjectOptJSONObject2 != null) {
                boolValueOf = Boolean.valueOf(jSONObjectOptJSONObject2.optBoolean("enable_click_start_opt"));
            } else {
                boolValueOf = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enable_click_start_opt ");
            sb.append(boolValueOf);
            AdALogHelper.LIZIZ("LiveAdGameDownloader", StringBuilderCache.release(sb));
            if (boolValueOf != null && boolValueOf.booleanValue() && (adDownloadController = this.LIZJ) != null) {
                adDownloadController.setEnableClickStartOptForGameUnion(true);
            }
            String downloadTaskKey = TTDownloader.inst(context).getDownloadTaskKey(this.LIZIZ);
            if (TextUtils.isEmpty(downloadTaskKey)) {
                AdDownloadModel adDownloadModel2 = this.LIZIZ;
                if (adDownloadModel2 != null) {
                    ITTDownloader iTTDownloaderLJIIJ = LIZJ().LJIIJ();
                    String downloadUrl = adDownloadModel2.getDownloadUrl();
                    long id = adDownloadModel2.getId();
                    DownloadEventConfig downloadEventConfig = this.LJ;
                    AdDownloadController adDownloadController3 = this.LIZJ;
                    AdDownloadModel adDownloadModel3 = this.LIZIZ;
                    if (adDownloadModel3 != null) {
                        extra2 = adDownloadModel3.getExtra();
                    }
                    iTTDownloaderLJIIJ.action(downloadUrl, id, 2, downloadEventConfig, adDownloadController3, extra2);
                    return;
                }
                return;
            }
            AdDownloadModel adDownloadModel4 = this.LIZIZ;
            if (adDownloadModel4 != null) {
                ITTDownloader iTTDownloaderLJIIJ2 = LIZJ().LJIIJ();
                long id2 = adDownloadModel4.getId();
                DownloadEventConfig downloadEventConfig2 = this.LJ;
                AdDownloadController adDownloadController4 = this.LIZJ;
                AdDownloadModel adDownloadModel5 = this.LIZIZ;
                if (adDownloadModel5 != null) {
                    extra2 = adDownloadModel5.getExtra();
                }
                iTTDownloaderLJIIJ2.action(downloadTaskKey, id2, 2, downloadEventConfig2, adDownloadController4, extra2);
            }
        }
    }

    public final void LIZLLL(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        ArrayList arrayList;
        long jOptLong = jSONObject.optLong("creative_id", 0L);
        jSONObject3.putOpt("game_promote_live_ad", Boolean.TRUE);
        jSONObject3.putOpt("icon_type", "game_promote");
        jSONObject3.putOpt("live_time", Long.valueOf(System.currentTimeMillis() - C11PI.LIZ));
        AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
        builder.setId(jOptLong);
        boolean z = true;
        builder.setIsAd(true);
        builder.setExtraValue(0L);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("click_track_url_list");
        if (jSONArrayOptJSONArray != null) {
            arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                if (jSONArrayOptJSONArray.get(i) instanceof String) {
                    Object obj = jSONArrayOptJSONArray.get(i);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        builder.setClickTrackUrl(arrayList);
        builder.setModelType(0);
        builder.setLogExtra(jSONObject.optString("log_extra", ""));
        builder.setDownloadUrl(jSONObject2.optString("download_url", ""));
        int iOptInt = jSONObject2.optInt("sup_multi_cdn_abtest");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sup_multi_cdn_abtest ");
        sb.append(iOptInt);
        AdALogHelper.LIZIZ("LiveAdGameDownloader", StringBuilderCache.release(sb));
        if (iOptInt > 0) {
            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("backup_urls");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                ArrayList arrayList2 = new ArrayList();
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    String strOptString = jSONArrayOptJSONArray2.optString(i2);
                    if (LoaderUtil.INSTANCE.isNotNullOrEmpty(strOptString)) {
                        arrayList2.add(strOptString);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("backupUrls json:  ");
                    sb2.append(builder);
                    AdALogHelper.LIZIZ("LiveAdGameDownloader", StringBuilderCache.release(sb2));
                    builder.setBackupUrls(arrayList2);
                }
            }
        } else {
            AdALogHelper.LIZIZ("LiveAdGameDownloader", "isDownloadMultiCdnEnable false return");
        }
        builder.setAppIcon(jSONObject2.optString("icon", ""));
        builder.setPackageName(jSONObject2.optString("pkg_name", ""));
        builder.setAppName(jSONObject2.optString("name", ""));
        builder.setAutoInstall(true);
        builder.setThrottleNetSpeed(jSONObject2.optLong("throttle_net_speed", -1L));
        builder.setStartToast(jSONObject2.optString("start_toast", null));
        builder.setSdkMonitorScene("game_promote_ad_download");
        builder.setIgnoreIntercept(true);
        builder.setExtra(jSONObject3);
        builder.setTaskKeyCallScene(11);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("task_group", jSONObject2.optString("task_group", ""));
        builder.setTaskKeyObject(jSONObject4);
        builder.setComplianceData(jSONObject2.optString("compliance_data"));
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("download_settings");
        if (jSONObjectOptJSONObject != null) {
            jSONObjectOptJSONObject.putOpt("disable_feed_download", 0);
        } else {
            jSONObjectOptJSONObject = new JSONObject();
            jSONObjectOptJSONObject.putOpt("disable_feed_download", 0);
        }
        builder.setDownloadSettings(jSONObjectOptJSONObject);
        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("download_settings");
        int iOptInt2 = 8;
        if (jSONObjectOptJSONObject2 != null) {
            iOptInt2 = jSONObjectOptJSONObject2.optInt("ad_call_scene", 8);
        }
        builder.setCallScene(iOptInt2);
        if (jSONObject2.optInt("need_wifi", 1) != 1) {
            z = false;
        }
        builder.setNeedWifi(z);
        AdDownloadModel adDownloadModelBuild = builder.build();
        this.LIZIZ = adDownloadModelBuild;
        Function1<Object, Unit> function1 = this.LJIIIIZZ;
        if (function1 != null) {
            function1.invoke(adDownloadModelBuild);
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [X.11M6] */
    public final void LJFF(Context context, JSONObject params, JSONObject extra, final C11PG iDownloadListener) {
        String logExtra;
        String downloadUrl;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(iDownloadListener, "iDownloadListener");
        this.LJI = C11NE.LIZ(params);
        JSONObject jSONObjectLIZIZ = C11NE.LIZIZ(params);
        this.LJII = jSONObjectLIZIZ;
        JSONObject jSONObject = this.LJI;
        if (jSONObject != null && jSONObjectLIZIZ != null) {
            Intrinsics.checkNotNull(jSONObject);
            JSONObject jSONObject2 = this.LJII;
            Intrinsics.checkNotNull(jSONObject2);
            LIZLLL(jSONObject, jSONObject2, extra);
            final JSONObject jSONObjectLIZIZ2 = C11NE.LIZIZ(params);
            if (jSONObjectLIZIZ2 != null) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectLIZIZ2.optJSONObject(MiPushMessage.KEY_EXTRA);
                if (jSONObjectOptJSONObject2 == null) {
                    try {
                        jSONObjectLIZIZ2.put(MiPushMessage.KEY_EXTRA, extra);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.gam147.liv686", "dowiaex", "org/json/JSONException", ProfileManager.VERSION);
                        AdALogHelper.LIZIZ("LiveAdGameDownloader", O.C("download info add extra: ", e.getMessage()));
                    }
                } else {
                    ToolUtils.copyJson(extra, jSONObjectOptJSONObject2);
                }
            }
            InterfaceC19773912Ic downloadDepend = LIZJ().getDownloadDepend();
            AdDownloadModel adDownloadModel = this.LIZIZ;
            if (adDownloadModel != null) {
                logExtra = adDownloadModel.getLogExtra();
            } else {
                logExtra = null;
            }
            boolean z = false;
            this.LIZJ = downloadDepend.LJIJ(0, logExtra);
            JSONObject jSONObject3 = this.LJII;
            if (jSONObject3 != null) {
                int iOptInt = jSONObject3.optInt("token");
                if (this.LJIIJ == null) {
                    JSONObject jSONObject4 = this.LJII;
                    if (jSONObject4 != null && (jSONObjectOptJSONObject = jSONObject4.optJSONObject("download_settings")) != null && jSONObjectOptJSONObject.optInt("live_download_ad_fix_local_info") == 1) {
                        z = true;
                    }
                    this.LJIIJ = Boolean.valueOf(z);
                }
                final Context applicationContext = context.getApplicationContext();
                DownloadStatusChangeListenerForInstall downloadStatusChangeListenerForInstall = new DownloadStatusChangeListenerForInstall() { // from class: X.11M5
                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onIdle() {
                        LiveAdGameDownloader liveAdGameDownloader = this.a;
                        C11PG c11pg = iDownloadListener;
                        liveAdGameDownloader.getClass();
                        LiveAdGameDownloader.LJ(0, null, c11pg);
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
                        LiveAdGameDownloader liveAdGameDownloader = this.a;
                        C11PG c11pg = iDownloadListener;
                        liveAdGameDownloader.getClass();
                        LiveAdGameDownloader.LJ(5, downloadShortInfo, c11pg);
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
                        LiveAdGameDownloader liveAdGameDownloader = this.a;
                        C11PG c11pg = iDownloadListener;
                        liveAdGameDownloader.getClass();
                        LiveAdGameDownloader.LJ(3, downloadShortInfo, c11pg);
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onInstalled(DownloadShortInfo downloadShortInfo) {
                        LiveAdGameDownloader liveAdGameDownloader = this.a;
                        C11PG c11pg = iDownloadListener;
                        liveAdGameDownloader.getClass();
                        LiveAdGameDownloader.LJ(6, downloadShortInfo, c11pg);
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
                        LiveAdGameDownloader liveAdGameDownloader = this.a;
                        C11PG c11pg = iDownloadListener;
                        liveAdGameDownloader.getClass();
                        LiveAdGameDownloader.LJ(1, downloadShortInfo, c11pg);
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
                        LiveAdGameDownloader liveAdGameDownloader = this.a;
                        C11PG c11pg = iDownloadListener;
                        liveAdGameDownloader.getClass();
                        LiveAdGameDownloader.LJ(2, downloadShortInfo, c11pg);
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListenerForInstall
                    public final void onInstallFailed(DownloadShortInfo downloadShortInfo, int i) {
                        if (downloadShortInfo != null) {
                            downloadShortInfo.failStatus = i;
                        }
                        LiveAdGameDownloader liveAdGameDownloader = this.a;
                        C11PG c11pg = iDownloadListener;
                        liveAdGameDownloader.getClass();
                        LiveAdGameDownloader.LJ(13, downloadShortInfo, c11pg);
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListenerForInstall
                    public final void onJumpInstall(DownloadShortInfo downloadShortInfo, int i) {
                        if (downloadShortInfo != null) {
                            downloadShortInfo.failStatus = i;
                        }
                        LiveAdGameDownloader liveAdGameDownloader = this.a;
                        C11PG c11pg = iDownloadListener;
                        liveAdGameDownloader.getClass();
                        LiveAdGameDownloader.LJ(12, downloadShortInfo, c11pg);
                    }

                    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
                    public final void onDownloadStart(final DownloadModel downloadModel, DownloadController downloadController) {
                        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                        if (Intrinsics.areEqual(this.a.LJIIJ, Boolean.TRUE)) {
                            LiveAdGameDownloader liveAdGameDownloader = this.a;
                            final Context context2 = applicationContext;
                            Intrinsics.checkNotNull(context2);
                            final JSONObject jSONObject5 = jSONObjectLIZIZ2;
                            liveAdGameDownloader.getClass();
                            if (downloadModel instanceof AdDownloadModel) {
                                DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: X.11Kv
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws JSONException {
                                        String strOptString;
                                        try {
                                            if (!TextUtils.isEmpty(((AdDownloadModel) downloadModel).getDownloadUrl())) {
                                                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context2, "sp_download_task_info", 0);
                                                JSONObject jSONObject6 = new JSONObject();
                                                jSONObject6.putOpt("raw_data", jSONObject5);
                                                jSONObject6.putOpt("time_stamp", Long.valueOf(System.currentTimeMillis()));
                                                String strLIZ = C0HJ6.LIZ(((AdDownloadModel) downloadModel).getDownloadUrl());
                                                sharedPreferences.edit().putString(strLIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject6)).apply();
                                                KevaSpAopHook.getSharedPreferences(context2, "sp_task_info_key_url", 0).edit().putString(strLIZ, ((AdDownloadModel) downloadModel).getDownloadUrl()).apply();
                                                KevaSpAopHook.getSharedPreferences(context2, "sp_task_use_new_downloader", 0).edit().putInt(((AdDownloadModel) downloadModel).getDownloadUrl(), 0).apply();
                                                SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(context2, "sp_task_group_info", 0);
                                                JSONObject jSONObject7 = jSONObject5;
                                                String str = "";
                                                if (jSONObject7 != null && (strOptString = jSONObject7.optString("task_group", "")) != null) {
                                                    str = strOptString;
                                                }
                                                sharedPreferences2.edit().putString(((AdDownloadModel) downloadModel).getDownloadUrl(), str).apply();
                                            }
                                        } catch (JSONException e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.liv9.gam147.LiveAdGameDownloader$onDownloadStartOpt$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                            AdALogHelper.LIZIZ("LiveAdGameDownloader", "onDownloadStart: catch JSONException");
                                        }
                                    }
                                });
                            }
                            LiveAdGameDownloader liveAdGameDownloader2 = this.a;
                            C11PG c11pg = iDownloadListener;
                            liveAdGameDownloader2.getClass();
                            LiveAdGameDownloader.LJ(14, null, c11pg);
                            return;
                        }
                        DownloadComponentManager downloadComponentManager = DownloadComponentManager.getInstance();
                        final Context context3 = applicationContext;
                        final JSONObject jSONObject6 = jSONObjectLIZIZ2;
                        downloadComponentManager.submitCPUTask(new Runnable() { // from class: X.11Ku
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                String strOptString;
                                try {
                                    if (!TextUtils.isEmpty(downloadModel.getDownloadUrl())) {
                                        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context3, "sp_download_task_info", 0);
                                        JSONObject jSONObject7 = new JSONObject();
                                        jSONObject7.putOpt("raw_data", jSONObject6);
                                        jSONObject7.putOpt("time_stamp", Long.valueOf(System.currentTimeMillis()));
                                        sharedPreferences.edit().putString(C0HJ6.LIZ(downloadModel.getDownloadUrl()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject7)).apply();
                                        SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(context3, "sp_task_group_info", 0);
                                        JSONObject jSONObjectLIZIZ3 = C11NE.LIZIZ(jSONObject6);
                                        String str = "";
                                        if (jSONObjectLIZIZ3 != null && (strOptString = jSONObjectLIZIZ3.optString("task_group", "")) != null) {
                                            str = strOptString;
                                        }
                                        sharedPreferences2.edit().putString(downloadModel.getDownloadUrl(), str).apply();
                                    }
                                } catch (JSONException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.liv9.gam147.LiveAdGameDownloader$subscribe$downloadStatusChangeListener$1$onDownloadStart$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                    AdALogHelper.LIZIZ("LiveAdGameDownloader", "onDownloadStart: catch JSONException");
                                }
                            }
                        });
                        LiveAdGameDownloader liveAdGameDownloader3 = this.a;
                        C11PG c11pg2 = iDownloadListener;
                        liveAdGameDownloader3.getClass();
                        LiveAdGameDownloader.LJ(14, null, c11pg2);
                    }
                };
                if (this.LJFF == null) {
                    this.LJFF = new DownloadCompletedListener() { // from class: X.11M6
                        @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
                        public final void onDownloadFailed(DownloadInfo info, BaseException baseException, String str) {
                            Intrinsics.checkNotNullParameter(info, "info");
                        }

                        @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
                        public final void onDownloadFinished(DownloadInfo info, String str) {
                            Intrinsics.checkNotNullParameter(info, "info");
                        }

                        @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
                        public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
                            Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                        }

                        @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
                        public final void onCanceled(DownloadInfo downloadInfo) {
                            Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
                            DownloadShortInfo downloadShortInfo = new DownloadShortInfo();
                            downloadShortInfo.updateFromNewDownloadInfo(downloadInfo);
                            ConcurrentHashMap<Integer, WeakReference<C11PG>> concurrentHashMap = this.LIZ.LIZLLL.get(downloadInfo.getUrl());
                            if (concurrentHashMap != null) {
                                LiveAdGameDownloader liveAdGameDownloader = this.LIZ;
                                Iterator<Map.Entry<Integer, WeakReference<C11PG>>> it = concurrentHashMap.entrySet().iterator();
                                while (it.hasNext()) {
                                    C11PG c11pg = it.next().getValue().get();
                                    if (c11pg != null) {
                                        liveAdGameDownloader.getClass();
                                        LiveAdGameDownloader.LJ(4, downloadShortInfo, c11pg);
                                    }
                                }
                            }
                            if (Intrinsics.areEqual(this.LIZ.LJIIJ, Boolean.TRUE)) {
                                LiveAdGameDownloader liveAdGameDownloader2 = this.LIZ;
                                final Context context2 = applicationContext;
                                Intrinsics.checkNotNull(context2);
                                final String url = downloadInfo.getUrl();
                                liveAdGameDownloader2.getClass();
                                DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: X.11Kt
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        try {
                                            if (!TextUtils.isEmpty(url)) {
                                                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context2, "sp_download_task_info", 0);
                                                SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(context2, "sp_task_info_key_url", 0);
                                                SharedPreferences sharedPreferences3 = KevaSpAopHook.getSharedPreferences(context2, "sp_task_group_info", 0);
                                                SharedPreferences sharedPreferences4 = KevaSpAopHook.getSharedPreferences(context2, "sp_latest_download_time", 0);
                                                SharedPreferences sharedPreferences5 = KevaSpAopHook.getSharedPreferences(context2, "sp_latest_finish_time", 0);
                                                SharedPreferences sharedPreferences6 = KevaSpAopHook.getSharedPreferences(context2, "sp_task_use_new_downloader", 0);
                                                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                                String strLIZ = C0HJ6.LIZ(url);
                                                String string = sharedPreferences.getString(strLIZ, "");
                                                if ((string == null || string.length() == 0) && (string = sharedPreferences.getString(url, "")) == null) {
                                                    return;
                                                }
                                                JSONObject jSONObjectOptJSONObject3 = new JSONObject(string).optJSONObject("raw_data");
                                                if (jSONObjectOptJSONObject3 == null) {
                                                    jSONObjectOptJSONObject3 = new JSONObject();
                                                }
                                                editorEdit.remove(url).remove(strLIZ).apply();
                                                sharedPreferences2.edit().remove(strLIZ).apply();
                                                sharedPreferences3.edit().remove(url).apply();
                                                sharedPreferences6.edit().remove(url).apply();
                                                String strOptString = jSONObjectOptJSONObject3.optString("biz_type", "");
                                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                                String str = url + '#' + strOptString;
                                                sharedPreferences4.edit().remove(str).apply();
                                                sharedPreferences5.edit().remove(str).apply();
                                            }
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.liv9.gam147.LiveAdGameDownloader$clearAllDownloadInfo$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                });
                            }
                        }

                        @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
                        public final void onInstalled(DownloadInfo downloadInfo, String str) {
                            if (Intrinsics.areEqual(this.LIZ.LJIIJ, Boolean.TRUE) && downloadInfo != null && downloadInfo.getUrl() != null) {
                                LiveAdGameDownloader liveAdGameDownloader = this.LIZ;
                                final Context applicationContext2 = applicationContext;
                                Intrinsics.checkNotNull(applicationContext2);
                                final String url = downloadInfo.getUrl();
                                liveAdGameDownloader.getClass();
                                Intrinsics.checkNotNullParameter(applicationContext2, "applicationContext");
                                DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: X.11Ks
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        try {
                                            if (!TextUtils.isEmpty(url)) {
                                                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(applicationContext2, "sp_download_task_info", 0);
                                                String strLIZ = C0HJ6.LIZ(url);
                                                String string = sharedPreferences.getString(strLIZ, "");
                                                if (TextUtils.isEmpty(string)) {
                                                    string = sharedPreferences.getString(url, "");
                                                }
                                                if (!TextUtils.isEmpty(string)) {
                                                    Intrinsics.checkNotNull(string);
                                                    JSONObject jSONObject5 = new JSONObject(string);
                                                    JSONObject jSONObjectOptJSONObject3 = jSONObject5.optJSONObject("raw_data");
                                                    if (jSONObjectOptJSONObject3 == null) {
                                                        jSONObjectOptJSONObject3 = new JSONObject();
                                                    }
                                                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("download_settings");
                                                    if (jSONObjectOptJSONObject4 == null) {
                                                        jSONObjectOptJSONObject4 = new JSONObject();
                                                    }
                                                    if (jSONObjectOptJSONObject4.optInt("download_finish_clear_task_group", 1) == 0) {
                                                        return;
                                                    }
                                                    if (!TextUtils.isEmpty(jSONObjectOptJSONObject3.optString("task_group", ""))) {
                                                        jSONObjectOptJSONObject3.put("task_group", "sp_task_group_info");
                                                        sharedPreferences.edit().putString(strLIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5)).apply();
                                                    }
                                                }
                                                KevaSpAopHook.getSharedPreferences(applicationContext2, "sp_task_group_info", 0).edit().remove(url).apply();
                                                KevaSpAopHook.getSharedPreferences(applicationContext2, "sp_task_use_new_downloader", 0).edit().remove(url).apply();
                                            }
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv9.gam147.LiveAdGameDownloader$clearInfoWhenInstalled$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                        }
                                    }
                                });
                            }
                        }
                    };
                    LIZJ().getTTDownloader().addDownloadCompletedListener(this.LJFF);
                }
                AdDownloadModel adDownloadModel2 = this.LIZIZ;
                if (adDownloadModel2 != null && (downloadUrl = adDownloadModel2.getDownloadUrl()) != null) {
                    ConcurrentHashMap<Integer, WeakReference<C11PG>> concurrentHashMap = this.LIZLLL.get(downloadUrl);
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap<>();
                        this.LIZLLL.put(downloadUrl, concurrentHashMap);
                    }
                    concurrentHashMap.put(Integer.valueOf(iDownloadListener.hashCode()), new WeakReference<>(iDownloadListener));
                }
                LIZJ().LJIIJ().bind(context, iOptInt, downloadStatusChangeListenerForInstall, this.LIZIZ);
            }
        }
    }
}
