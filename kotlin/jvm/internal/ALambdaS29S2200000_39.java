package kotlin.jvm.internal;

import X.C124N;
import X.C12AB;
import X.C19713611xr;
import X.C197347123a;
import X.C197407125i;
import X.C197506129d;
import X.C197510129h;
import X.C19758012Bz;
import X.C19759412Cn;
import X.C2545709rY;
import X.C444670HPa;
import X.C444930HQa;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.GetGameMapByItemIdsResponse;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGMapPlayProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.MapPollingErrorType;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.common.UnslidableTaskExecutor;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.resource.UnslidableGeckoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS29S2200000_39 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S2200000_39 aLambdaS29S2200000_39, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        String str = ((CGMapPlayProvider) aLambdaS29S2200000_39.l3).b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail to fetching map Info , error code: ");
        Intrinsics.checkNotNull(th);
        sb.append(C19713611xr.LIZ(th));
        sb.append(", gameId: ");
        sb.append(aLambdaS29S2200000_39.s1);
        sb.append(" videoId: ");
        sb.append((Long) aLambdaS29S2200000_39.l2);
        sb.append(" mapId: ");
        sb.append(aLambdaS29S2200000_39.s0);
        C197347123a.LIZ(str, StringBuilderCache.release(sb));
        ((CGMapPlayProvider) aLambdaS29S2200000_39.l3).h++;
        if (C19713611xr.LIZ(th) == 10011) {
            ((CGMapPlayProvider) aLambdaS29S2200000_39.l3).LJJJLIIL(MapPollingErrorType.API_ERROR);
        } else if (((CGMapPlayProvider) aLambdaS29S2200000_39.l3).h >= C197510129h.LIZ.getValue().LIZJ()) {
            ((CGMapPlayProvider) aLambdaS29S2200000_39.l3).LJJJLIIL(MapPollingErrorType.POLLING_LIMIT);
        } else {
            ((CGMapPlayProvider) aLambdaS29S2200000_39.l3).LJJJLL(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS29S2200000_39 aLambdaS29S2200000_39, Object obj) {
        Object value = UnslidableGeckoHelper.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        final String str = (String) value;
        File file = new File(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download res by cdn ");
        sb.append(aLambdaS29S2200000_39.s1);
        sb.append(", ");
        sb.append(str);
        sb.append(", ");
        sb.append(aLambdaS29S2200000_39.s0);
        C444930HQa.LIZ("UnscrollResDownloader", StringBuilderCache.release(sb));
        if (!file.exists() || !file.isDirectory()) {
            C444930HQa.LIZ("UnscrollResDownloader", "dir not exists, mkdirs next");
            C444670HPa.LIZ(str);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("dir status: ");
        sb2.append(file.exists());
        sb2.append(", ");
        sb2.append(file.isDirectory());
        C444930HQa.LIZ("UnscrollResDownloader", StringBuilderCache.release(sb2));
        String str2 = aLambdaS29S2200000_39.s1;
        String str3 = aLambdaS29S2200000_39.s0;
        final Function0 function0 = (Function0) aLambdaS29S2200000_39.l3;
        final Function1 function1 = (Function1) aLambdaS29S2200000_39.l2;
        DownloadTask downloadTaskWith = BaseDownloader.with(AppContextManager.INSTANCE.getApplicationContext());
        downloadTaskWith.url(str3);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str2);
        sb3.append(".zip");
        downloadTaskWith.name(StringBuilderCache.release(sb3));
        downloadTaskWith.monitorScene("unslidable_resource_1");
        downloadTaskWith.savePath(str);
        IDownloadListener iDownloadListener = new IDownloadListener() { // from class: X.121f
            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstStart(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstSuccess(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPrepare(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onCanceled, ");
                sb4.append(downloadInfo);
                C444930HQa.LIZ("UnscrollResDownloader", StringBuilderCache.release(sb4));
                Function1<String, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke("download canceled");
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onStart, ");
                sb4.append(downloadInfo);
                C444930HQa.LIZ("UnscrollResDownloader", StringBuilderCache.release(sb4));
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) throws Throwable {
                C444930HQa.LIZ("UnscrollResDownloader", "onSuccess, " + downloadInfo);
                if (downloadInfo == null) {
                    Function1<String, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke("download success but entity empty");
                        return;
                    }
                    return;
                }
                File file2 = new File(downloadInfo.getTargetFilePath());
                C444930HQa.LIZ("UnscrollResDownloader", "zipFile " + file2 + " will be unzip");
                try {
                    String path = C444670HPa.LIZIZ(file2, str);
                    C444930HQa.LIZ("UnscrollResDownloader", "unzip dir name " + path);
                    Intrinsics.checkNotNullParameter(path, "path");
                    String str4 = (String) CollectionsKt___CollectionsKt.getOrNull(new Regex("/").split(path, 0), 0);
                    if (str4 == null) {
                        str4 = "";
                    }
                    final File[] fileArr = {file2, new File(str + '/' + str4)};
                    Map<Integer, Runnable> map = UnslidableTaskExecutor.LIZ;
                    ((ArrayList) UnslidableTaskExecutor.LIZIZ).add(new Runnable() { // from class: X.0LZA
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            for (File file3 : fileArr) {
                                FilesKt__UtilsKt.deleteRecursively(file3);
                            }
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.uns.res2.UnslidableResDownloader$doDownloadByCdn$downloaderListener$1", "osuc3", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C444930HQa.LIZJ("UnscrollResDownloader", "unzip file failure: " + e.getMessage(), e);
                    Function1<String, Unit> function13 = function1;
                    if (function13 != null) {
                        function13.invoke("unzip file failure: " + e.getMessage());
                    }
                }
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                String message;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onFailed, ");
                sb4.append(downloadInfo);
                sb4.append(", ");
                sb4.append(baseException);
                C444930HQa.LIZ("UnscrollResDownloader", StringBuilderCache.release(sb4));
                Function1<String, Unit> function12 = function1;
                if (function12 != null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("download failure: ");
                    if (baseException != null) {
                        message = baseException.getMessage();
                    } else {
                        message = null;
                    }
                    sb5.append(message);
                    function12.invoke(StringBuilderCache.release(sb5));
                }
            }
        };
        downloadTaskWith.addDownloadListener(iDownloadListener.hashCode(), iDownloadListener, ListenerType.SUB, true);
        downloadTaskWith.download();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.125w, com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider] */
    /* JADX WARN: Type inference failed for: r4v7 */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S2200000_39 aLambdaS29S2200000_39, Object obj) throws JSONException {
        String mapId;
        String str;
        JSONObject jSONObjectPut;
        ?? r4;
        ?? r3;
        JSONObject jSONObject;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        String str2;
        Object objCreateFailure;
        C2545709rY c2545709rY;
        String str3 = ((CGMapPlayProvider) aLambdaS29S2200000_39.l3).b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success to fetching map Info , gameId: ");
        sb.append(aLambdaS29S2200000_39.s1);
        sb.append(" videoId: ");
        sb.append((Long) aLambdaS29S2200000_39.l2);
        sb.append(" mapId: ");
        sb.append(aLambdaS29S2200000_39.s0);
        C197347123a.LIZLLL(str3, StringBuilderCache.release(sb));
        ((CGMapPlayProvider) aLambdaS29S2200000_39.l3).h++;
        GetGameMapByItemIdsResponse getGameMapByItemIdsResponse = (GetGameMapByItemIdsResponse) ((C19759412Cn) obj).LIZIZ;
        if (getGameMapByItemIdsResponse != null && (c2545709rY = getGameMapByItemIdsResponse.a) != null) {
            mapId = c2545709rY.a;
            str = c2545709rY.b;
        } else {
            mapId = null;
            str = null;
        }
        if (mapId != null && mapId.length() != 0) {
            CGMapPlayProvider cGMapPlayProvider = (CGMapPlayProvider) aLambdaS29S2200000_39.l3;
            cGMapPlayProvider.i = true;
            cGMapPlayProvider.LJJJJZI(Boolean.TRUE);
            C197407125i c197407125iLIZ = C124N.LIZ(cGMapPlayProvider);
            if (c197407125iLIZ != null) {
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                Intrinsics.checkNotNullParameter(mapId, "mapId");
                C197506129d c197506129d = c197407125iLIZ.i;
                c197506129d.getClass();
                c197506129d.a.LJJJ("ttlive_cg_map_polling_success", MapsKt__MapsKt.mapOf(TuplesKt.to("result_map_id", mapId), TuplesKt.to("result_map_name", str2)));
                JSONObject jSONObjectLJJJJZI = c197506129d.a.LJJJJZI();
                try {
                    jSONObjectLJJJJZI.put("result_map_id", mapId);
                    objCreateFailure = jSONObjectLJJJJZI.put("result_map_name", str2);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgm", "monitorMapPollingSuccess", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                jSONObjectPut = null;
                C197407125i.LJJLIL("dygame_tech_cg_map_polling_success", (JSONObject) objCreateFailure, null);
                C197407125i c197407125i = c197506129d.a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("result_map_id", mapId);
                    Result.m1866constructorimpl(jSONObject2.put("result_map_name", str2));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.g.cl.pro6.mon.cgm", "monitorMapPollingSuccess", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                c197407125i.LJIILIIL("boot", "map_polling_success", null, null, null, jSONObject2);
            } else {
                jSONObjectPut = null;
            }
            C19758012Bz c19758012Bz = cGMapPlayProvider.a;
            if (c19758012Bz != null) {
                r4 = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class));
            } else {
                r4 = jSONObjectPut;
            }
            C19758012Bz c19758012Bz2 = cGMapPlayProvider.a;
            if (c19758012Bz2 != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null) {
                r3 = cGRuntimeContextProvider.b;
            } else {
                r3 = jSONObjectPut;
            }
            if (r3 != 0) {
                try {
                    JSONObject jSONObject3 = r3.LJIL;
                    if (jSONObject3 != null) {
                        jSONObject3.put("map_id", mapId);
                    }
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.g.cl.pro6.CGMapPlayProvider", "restartWithNewMapInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th3));
                }
            }
            if (r3 != 0 && (jSONObject = r3.LJIL) != null) {
                jSONObject.put("map_name", str);
            }
            if (r4 != 0) {
                JSONObject jSONObject4 = r4.LJJIJL().LJJIJLIJ;
                if (jSONObject4 != null) {
                    jSONObject4.put("map_id", mapId);
                }
                JSONObject jSONObject5 = r4.LJJIJL().LJJIJLIJ;
                if (jSONObject5 != null) {
                    jSONObjectPut = jSONObject5.put("map_name", str);
                }
            }
            Result.m1866constructorimpl(jSONObjectPut);
            if (r3 != 0 && r4 != 0) {
                r4.LJIIIIZZ(r3, "map_ready", new C12AB());
            }
        } else if (((CGMapPlayProvider) aLambdaS29S2200000_39.l3).h >= C197510129h.LIZ.getValue().LIZJ()) {
            String str4 = ((CGMapPlayProvider) aLambdaS29S2200000_39.l3).b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("map polling reach limit , polling count: ");
            sb2.append(((CGMapPlayProvider) aLambdaS29S2200000_39.l3).h);
            sb2.append(" gameId: ");
            sb2.append(aLambdaS29S2200000_39.s1);
            sb2.append(" videoId: ");
            sb2.append((Long) aLambdaS29S2200000_39.l2);
            sb2.append(" mapId: ");
            sb2.append(aLambdaS29S2200000_39.s0);
            C197347123a.LIZLLL(str4, StringBuilderCache.release(sb2));
            ((CGMapPlayProvider) aLambdaS29S2200000_39.l3).LJJJLIIL(MapPollingErrorType.POLLING_LIMIT);
        } else {
            ((CGMapPlayProvider) aLambdaS29S2200000_39.l3).LJJJLL(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S2200000_39(String str, String str2, Function0 function0, Function1 function1, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = function0;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S2200000_39(CGMapPlayProvider cGMapPlayProvider, String str, Long l, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = cGMapPlayProvider;
        this.s1 = str;
        this.l2 = l;
        this.s0 = str2;
    }
}
