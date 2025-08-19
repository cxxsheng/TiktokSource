package com.ss.ttvideoengine.fetcher;

import O.O;
import X.C0IKR;
import X.C0ILL;
import X.C0ILX;
import X.C1C7B;
import X.C437510Gyw;
import X.C438970H3c;
import X.C469000IKp;
import X.InterfaceC469260ILp;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.net.TTHTTPNetwork;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class VideoInfoFetcher {
    public static HashMap<String, Integer> errorMapping;
    public boolean isExternNetClient;
    public String mAuth;
    public boolean mCancelled;
    public Context mContext;
    public JSONObject mEnvParams;
    public Future mFuture;
    public Handler mHandler;
    public String mHost;
    public String mKeyseed;
    public FetcherListener mListener;
    public TTVNetClient mNetworkSession;
    public JSONObject mParams;
    public int mPlayVersion;
    public String mProjectTag;
    public HashMap<String, Resolution> mResolutionMap;
    public int mRetryIndex;
    public long mStartFetchT;
    public ArrayList<String> mTriedHost;
    public int mType;
    public String mURLWithoutParams;
    public boolean mUseFallbakApi;
    public boolean mUseVideoModelCache;
    public boolean mUseVideoModelCacheForce;
    public String mVID;
    public VideoModel mVideoModel;
    public TreeMap<String, String> queryMap;
    public String mApiString = "";
    public boolean mGetMethodEnable = true;
    public int mErrorCode = -1;
    public int mMaxRetryCount = 1;
    public String[] EnvParamsStrs = {"device_type", "device_id", "ac", "aid", "device_platform", "ab_version", "app_name", "version_code", "os_version", "menifest_version_code", "update_version_code", "user_id", "web_id", "player_version", "barragemask"};
    public String[] ParamsStrs = {"Action", "Version", "video_id", "codec_type", "base64", "url_type", "format_type", "ptoken", "preload", "cdn_type"};

    public interface FetcherListener {
        void onCompletion(VideoModel videoModel, Error error);

        void onLog(String str);

        void onRetry(Error error);

        void onStatusException(int i, String str);
    }

    private boolean _isTriedAllHost() {
        if (this.mTriedHost == null) {
            return false;
        }
        throw new UnsupportedOperationException("tob only");
    }

    public void cancel() {
        synchronized (this) {
            QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
            FetcherListener fetcherListener = this.mListener;
            if (fetcherListener == null) {
                return;
            }
            fetcherListener.onLog("fetcher cancelled");
            if (this.mCancelled) {
                return;
            }
            this.mCancelled = true;
            Future future = this.mFuture;
            if (future != null) {
                future.cancel(true);
            }
            this.mNetworkSession.cancel();
        }
    }

    private void _fetchInfoInternal() throws SecurityException {
        if (this.mUseVideoModelCache && (TextUtils.isEmpty(this.mApiString) || !C437510Gyw.LIZIZ(this.mContext) || this.mUseVideoModelCacheForce)) {
            TTVideoEngineLog.i("VideoInfoFetcher", "get videomodel from DB");
            C1C7B.LIZ(new Runnable() { // from class: X.0H3e
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:26:0x00bf  */
                /* JADX WARN: Removed duplicated region for block: B:28:0x00d0  */
                /* JADX WARN: Removed duplicated region for block: B:34:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws java.lang.SecurityException {
                    /*
                        r10 = this;
                        java.lang.String r5 = "VideoInfoFetcher"
                        com.ss.ttvideoengine.fetcher.VideoInfoFetcher r0 = r10.a
                        java.lang.String r8 = r0.mVID
                        java.lang.String r9 = "videomodel"
                        boolean r0 = android.text.TextUtils.isEmpty(r8)
                        java.lang.String r6 = "1"
                        java.lang.String r4 = "java/lang/Exception"
                        r3 = 0
                        if (r0 != 0) goto Lb5
                        android.database.sqlite.SQLiteDatabase r0 = X.C438970H3c.LIZ
                        if (r0 == 0) goto Lb5
                        java.lang.String r2 = "SELECT * FROM %s WHERE vid='%s'"
                        r0 = 2
                        java.lang.Object[] r1 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L79
                        r0 = 0
                        r1[r0] = r9     // Catch: java.lang.Exception -> L79
                        r0 = 1
                        r1[r0] = r8     // Catch: java.lang.Exception -> L79
                        java.lang.String r1 = java.lang.String.format(r2, r1)     // Catch: java.lang.Exception -> L79
                        android.database.sqlite.SQLiteDatabase r0 = X.C438970H3c.LIZ     // Catch: java.lang.Exception -> L79
                        android.database.Cursor r7 = r0.rawQuery(r1, r3)     // Catch: java.lang.Exception -> L79
                        X.0H3f r2 = new X.0H3f     // Catch: java.lang.Exception -> L79
                        r2.<init>()     // Catch: java.lang.Exception -> L79
                        boolean r0 = r7.moveToFirst()     // Catch: java.lang.Exception -> L7c
                        if (r0 == 0) goto L4f
                        int r0 = X.C438970H3c.LIZ(r7, r9)     // Catch: java.lang.Exception -> L7c
                        java.lang.String r0 = r7.getString(r0)     // Catch: java.lang.Exception -> L7c
                        r2.LIZIZ = r0     // Catch: java.lang.Exception -> L7c
                        java.lang.String r0 = "time"
                        int r0 = X.C438970H3c.LIZ(r7, r0)     // Catch: java.lang.Exception -> L7c
                        long r0 = r7.getLong(r0)     // Catch: java.lang.Exception -> L7c
                        r2.LIZ = r0     // Catch: java.lang.Exception -> L7c
                    L4f:
                        r7.close()     // Catch: java.lang.Exception -> L7c
                        boolean r0 = com.ss.ttvideoengine.utils.TTVideoEngineLog.disableStringBuilderOptimize()     // Catch: java.lang.Exception -> L7c
                        if (r0 == 0) goto L8a
                        java.lang.String r7 = "VideoModelDBManager"
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L7c
                        java.lang.String r0 = "query vid:"
                        r1.append(r0)     // Catch: java.lang.Exception -> L7c
                        r1.append(r8)     // Catch: java.lang.Exception -> L7c
                        java.lang.String r0 = " videomodel:"
                        r1.append(r0)     // Catch: java.lang.Exception -> L7c
                        java.lang.String r0 = r2.LIZIZ     // Catch: java.lang.Exception -> L7c
                        r1.append(r0)     // Catch: java.lang.Exception -> L7c
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L7c
                        com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r7, r0)     // Catch: java.lang.Exception -> L7c
                        goto L8a
                    L79:
                        r7 = move-exception
                        r2 = r3
                        goto L7d
                    L7c:
                        r7 = move-exception
                    L7d:
                        java.lang.String r1 = "c.s.tt.dat1.vid17"
                        java.lang.String r0 = "q"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r1, r0, r4, r6)
                        com.ss.ttvideoengine.utils.TTVideoEngineLog.d(r7)
                        if (r2 == 0) goto Lb5
                    L8a:
                        java.lang.String r0 = r2.LIZIZ
                        boolean r0 = android.text.TextUtils.isEmpty(r0)
                        if (r0 != 0) goto Lb5
                        org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> La5
                        java.lang.String r0 = r2.LIZIZ     // Catch: java.lang.Exception -> La5
                        r1.<init>(r0)     // Catch: java.lang.Exception -> La5
                        java.lang.String r0 = "using videomodel from DB"
                        com.ss.ttvideoengine.utils.TTVideoEngineLog.i(r5, r0)     // Catch: java.lang.Exception -> La5
                        com.ss.ttvideoengine.fetcher.VideoInfoFetcher r0 = r10.a     // Catch: java.lang.Exception -> La5
                        r0._getInfoSuccess(r1, r2)     // Catch: java.lang.Exception -> La5
                        return
                    La5:
                        r2 = move-exception
                        java.lang.String r1 = "c.s.tt.fet.VideoInfoFetcher$1"
                        java.lang.String r0 = "ru"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r0, r4, r6)
                        java.lang.String r0 = r2.toString()
                        com.ss.ttvideoengine.utils.TTVideoEngineLog.e(r5, r0)
                    Lb5:
                        com.ss.ttvideoengine.fetcher.VideoInfoFetcher r0 = r10.a
                        java.lang.String r0 = r0.mApiString
                        boolean r0 = android.text.TextUtils.isEmpty(r0)
                        if (r0 == 0) goto Ld0
                        com.ss.ttvideoengine.fetcher.VideoInfoFetcher r4 = r10.a
                        com.ss.ttvideoengine.utils.Error r3 = new com.ss.ttvideoengine.utils.Error
                        r2 = -9999(0xffffffffffffd8f1, float:NaN)
                        java.lang.String r1 = "apistring empty and no cache"
                        java.lang.String r0 = "kTTVideoErrorDomainFetchingInfo"
                        r3.<init>(r0, r2, r1)
                        r4._notifyError(r3)
                        return
                    Ld0:
                        com.ss.ttvideoengine.fetcher.VideoInfoFetcher r1 = r10.a
                        java.lang.String r0 = r1.mApiString
                        r1._beginToFetch(r0, r3)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC438990H3e.run():void");
                }
            }, false);
        } else if (TextUtils.isEmpty(this.mApiString)) {
            _notifyError(new Error("kTTVideoErrorDomainFetchingInfo", -9999, "apistring empty"));
        } else {
            _beginToFetch(this.mApiString, null);
        }
    }

    public void setListener(FetcherListener fetcherListener) {
        this.mListener = fetcherListener;
    }

    public void setPlayType(int i) {
        this.mType = i;
    }

    public void setResolutionMap(HashMap<String, Resolution> map) {
        this.mResolutionMap = map;
    }

    public void setUseVideoModelCacheForce(boolean z) {
        this.mUseVideoModelCacheForce = z;
    }

    public void setVideoID(String str) {
        this.mVID = str;
    }

    public void setUseFallbakApi(Boolean bool) {
        this.mUseFallbakApi = bool.booleanValue();
    }

    private void _notifyShouldRetry(Error error) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(0, error));
    }

    public void setUseVideoModelCache(boolean z) {
        this.mUseVideoModelCache = z;
        if (z) {
            C438970H3c.LIZIZ(this.mContext);
        }
    }

    private void _notifySuccess(VideoModel videoModel) {
        TTVideoEngineLog.i("VideoInfoFetcher", "_notifySuccess");
        this.mHandler.sendMessage(this.mHandler.obtainMessage(2, videoModel));
    }

    public void _notifyError(Error error) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_notifyError ");
            sb.append(error);
            TTVideoEngineLog.i("VideoInfoFetcher", StringBuilderCache.release(sb));
        }
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, error));
    }

    private int parseErrorCode(JSONObject jSONObject) {
        if (jSONObject.has("CodeN")) {
            return jSONObject.optInt("CodeN");
        }
        if (jSONObject.has("Code")) {
            String strOptString = jSONObject.optString("Code");
            if (TextUtils.isEmpty(strOptString)) {
                return -1;
            }
            int iIndexOf = strOptString.indexOf(".");
            if (iIndexOf > 0) {
                strOptString = strOptString.substring(0, iIndexOf);
            }
            if (errorMapping == null) {
                HashMap<String, Integer> map = new HashMap<>();
                errorMapping = map;
                map.put("InvalidClientTokenId", 100009);
                errorMapping.put("SignatureDoesNotMatch", 100010);
                errorMapping.put("MissingSignature", 100005);
                errorMapping.put("InvalidTimestamp", 100006);
                errorMapping.put("LackProjectPolicy", 100012);
                errorMapping.put("AccessDenied", 100013);
                errorMapping.put("InternalServiceError", 100014);
                errorMapping.put("InternalServiceTimeout", 100016);
                errorMapping.put("FlowLimitExceeded", 100018);
                errorMapping.put("ServiceUnavailableTemp", 100019);
                errorMapping.put("MethodNotAllowed", 100020);
            }
            if (errorMapping.containsKey(strOptString)) {
                try {
                    return errorMapping.get(strOptString).intValue();
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.fet.vid25", "paercod", "java/lang/NullPointerException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return -1;
                }
            }
            return -1;
        }
        return -1;
    }

    public void _retryIfNeeded(Error error) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_retryIfNeeded error ");
            sb.append(error);
            TTVideoEngineLog.i("VideoInfoFetcher", StringBuilderCache.release(sb));
        }
        synchronized (this) {
            if (this.mCancelled) {
                return;
            }
            if (error != null) {
                if (TextUtils.isEmpty(error.domain) && error.code == -9979) {
                    error = new Error("kTTVideoErrorDomainFetchingInfo", -9979, error.internalCode, error.description);
                } else if (TextUtils.isEmpty(error.domain)) {
                    error = new Error("kTTVideoErrorDomainFetchingInfo", -9994, error.internalCode, error.description);
                }
            } else {
                error = new Error("kTTVideoErrorDomainFetchingInfo", -9994);
            }
            if (error.code == -9969) {
                int i = error.internalCode;
                if (i / 10000 != 10 && i != -9970) {
                    error.code = -9990;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("<apiStr:");
                sb2.append(this.mApiString);
                sb2.append(">");
                String strRelease = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(error.description);
                sb3.append(strRelease);
                error.description = StringBuilderCache.release(sb3);
                _notifyError(error);
                return;
            }
            if (this.mRetryIndex < this.mMaxRetryCount) {
                _notifyShouldRetry(error);
                this.mRetryIndex++;
                _fetchInfoInternal();
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("<apiStr:");
                sb4.append(this.mApiString);
                sb4.append(">");
                String strRelease2 = StringBuilderCache.release(sb4);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(error.description);
                sb5.append(strRelease2);
                error.description = StringBuilderCache.release(sb5);
                _notifyError(error);
            }
        }
    }

    private String _parseAPIString(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return "_parseAPIString:apistring is empty";
        }
        try {
            this.mHost = new URL(str).getHost();
            String[] strArrSplit = str.split("[?]");
            if (strArrSplit.length < 2) {
                return "_parseAPIString:apistring param is empty";
            }
            String[] strArrSplit2 = strArrSplit[1].split("&");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strArrSplit[0]);
            sb.append("?");
            this.mURLWithoutParams = StringBuilderCache.release(sb);
            this.mEnvParams = new JSONObject();
            this.mParams = new JSONObject();
            this.queryMap = new TreeMap<>();
            for (int i = 0; i < strArrSplit2.length; i++) {
                if (this.mGetMethodEnable) {
                    String[] strArrSplit3 = strArrSplit2[i].split("=");
                    this.queryMap.put(strArrSplit3[0], strArrSplit3[1]);
                } else if (strArrSplit2[i].indexOf("Action") != 0 && strArrSplit2[i].indexOf("Version") != 0) {
                    String[] strArrSplit4 = strArrSplit2[i].split("=");
                    if (strArrSplit4.length >= 2) {
                        String str2 = strArrSplit4[0];
                        String strRelease = strArrSplit4[1];
                        for (int i2 = 2; i2 < strArrSplit4.length; i2++) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strRelease);
                            sb2.append("=");
                            sb2.append(strArrSplit4[i2]);
                            strRelease = StringBuilderCache.release(sb2);
                        }
                        int i3 = 0;
                        while (true) {
                            try {
                                String[] strArr = this.EnvParamsStrs;
                                if (i3 >= strArr.length) {
                                    break;
                                }
                                if (strArr[i3].equals(str2)) {
                                    this.mEnvParams.put(str2, strRelease);
                                }
                                i3++;
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.tt.fet.vid25", "par24", "org/json/JSONException", ProfileManager.VERSION);
                                return "_parseAPIString:put params error";
                            }
                        }
                        int i4 = 0;
                        while (true) {
                            String[] strArr2 = this.ParamsStrs;
                            if (i4 < strArr2.length) {
                                if (strArr2[i4].equals(str2)) {
                                    this.mParams.put(str2, strRelease);
                                }
                                i4++;
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(this.mURLWithoutParams);
                    sb3.append(strArrSplit2[i]);
                    this.mURLWithoutParams = StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(this.mURLWithoutParams);
                    sb4.append("&");
                    this.mURLWithoutParams = StringBuilderCache.release(sb4);
                    String[] strArrSplit5 = strArrSplit2[i].split("=");
                    this.queryMap.put(strArrSplit5[0], strArrSplit5[1]);
                }
            }
            String str3 = this.mURLWithoutParams;
            this.mURLWithoutParams = str3.substring(0, str3.length() - 1);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.fet.vid25", "par24", "java/lang/Throwable", ProfileManager.VERSION);
            return "_parseAPIString:apistring to URL error";
        }
    }

    public void fetchInfo(String str, String str2) throws SecurityException {
        this.mApiString = str;
        this.mAuth = str2;
        this.mRetryIndex = 0;
        _fetchInfoInternal();
    }

    private void _notifyException(int i, String str) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_notifyException ");
            sb.append(i);
            sb.append(", excMessage ");
            sb.append(str);
            TTVideoEngineLog.i("VideoInfoFetcher", StringBuilderCache.release(sb));
        }
        this.mHandler.sendMessage(this.mHandler.obtainMessage(3, i, 0, str));
    }

    public void fetchInfo(InterfaceC469260ILp interfaceC469260ILp, String str) {
        String str2;
        int iLIZJ = C469000IKp.LIZJ(interfaceC469260ILp);
        String str3 = null;
        if (iLIZJ != 2 && iLIZJ != 4 && interfaceC469260ILp.LIZ()) {
            str2 = ((C0ILL) interfaceC469260ILp).LJIIJJI;
        } else {
            str2 = null;
        }
        if (interfaceC469260ILp.LIZLLL()) {
            str3 = ((C0IKR) interfaceC469260ILp).LJI;
        }
        fetchInfo(str, str2, iLIZJ, str3);
    }

    public VideoInfoFetcher(Context context, TTVNetClient tTVNetClient) {
        TTVNetClient tTVNetClient2 = tTVNetClient;
        this.mContext = context;
        final Looper looperLJIIJJI = TTHelper.LJIIJJI();
        TransmitHandler transmitHandler = new TransmitHandler(this, looperLJIIJJI) { // from class: X.0IN0
            public final WeakReference<VideoInfoFetcher> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                VideoInfoFetcher.FetcherListener fetcherListener;
                VideoInfoFetcher videoInfoFetcher = this.r.get();
                if (videoInfoFetcher == null || (fetcherListener = videoInfoFetcher.mListener) == null) {
                    return;
                }
                if (videoInfoFetcher.mCancelled) {
                    fetcherListener.onLog("fetcher is cancelled");
                    return;
                }
                int i = message.what;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                fetcherListener.onStatusException(message.arg1, (String) message.obj);
                                return;
                            }
                            return;
                        } else {
                            VideoModel videoModel = (VideoModel) message.obj;
                            videoInfoFetcher.mVideoModel = videoModel;
                            fetcherListener.onCompletion(videoModel, null);
                            return;
                        }
                    }
                    fetcherListener.onCompletion(null, (Error) message.obj);
                    return;
                }
                fetcherListener.onRetry((Error) message.obj);
            }

            {
                this.r = new WeakReference<>(this);
            }
        };
        QmiHandler.setName2(transmitHandler, "VideoInfoFetcher_<init>_mHandler");
        this.mHandler = transmitHandler;
        if (tTVNetClient2 != null ? tTVNetClient2 != null : (tTVNetClient2 = C0ILX.LIZ) != null) {
            this.isExternNetClient = true;
            this.mNetworkSession = tTVNetClient2;
        } else {
            this.isExternNetClient = false;
            this.mNetworkSession = new TTHTTPNetwork();
        }
        this.mProjectTag = "";
    }

    public void _beginToFetch(String str, JSONObject jSONObject) throws SecurityException {
        HashMap map;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_beginToFetch url ");
            sb.append(str);
            TTVideoEngineLog.i("VideoInfoFetcher", StringBuilderCache.release(sb));
        }
        this.mStartFetchT = SystemClock.elapsedRealtime();
        if (!TextUtils.isEmpty(this.mAuth)) {
            map = new HashMap();
            map.put("Authorization", this.mAuth);
        } else {
            map = null;
        }
        Method[] declaredMethods = this.mNetworkSession.getClass().getDeclaredMethods();
        if (declaredMethods != null && declaredMethods.length > 0) {
            for (Method method : declaredMethods) {
                if (method != null && method.getName() != null && method.getName().equals("startTask") && method.getParameterTypes().length == 5) {
                    this.mNetworkSession.startTask(str, map, (JSONObject) null, 0, new TTVNetClient.CompletionListener() { // from class: X.0H4F
                        @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
                        public final void onCompletion(JSONObject jSONObject2, Error error) {
                            if (jSONObject2 == null) {
                                if (error != null) {
                                    this.LIZ._retryIfNeeded(error);
                                    return;
                                }
                            } else if (error != null) {
                                this.LIZ.mErrorCode = error.internalCode;
                            }
                            this.LIZ._getInfoSuccess(jSONObject2, null);
                        }
                    });
                    return;
                }
            }
        }
        this.mNetworkSession.startTask(str, map, new TTVNetClient.CompletionListener() { // from class: X.0H4E
            @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
            public final void onCompletion(JSONObject jSONObject2, Error error) {
                if (jSONObject2 == null && error != null) {
                    this.LIZ._retryIfNeeded(error);
                } else {
                    this.LIZ._getInfoSuccess(jSONObject2, null);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void _getInfoSuccess(org.json.JSONObject r9, X.C439000H3f r10) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.fetcher.VideoInfoFetcher._getInfoSuccess(org.json.JSONObject, X.0H3f):void");
    }

    public void fetchInfo(String str, String str2, int i) {
        fetchInfo(str, str2, i, null);
    }

    public VideoInfoFetcher(Context context, TTVNetClient tTVNetClient, String str) {
        TTVNetClient tTVNetClient2 = tTVNetClient;
        this.mContext = context;
        final Looper looperLJIIJJI = TTHelper.LJIIJJI();
        TransmitHandler transmitHandler = new TransmitHandler(this, looperLJIIJJI) { // from class: X.0IN0
            public final WeakReference<VideoInfoFetcher> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                VideoInfoFetcher.FetcherListener fetcherListener;
                VideoInfoFetcher videoInfoFetcher = this.r.get();
                if (videoInfoFetcher == null || (fetcherListener = videoInfoFetcher.mListener) == null) {
                    return;
                }
                if (videoInfoFetcher.mCancelled) {
                    fetcherListener.onLog("fetcher is cancelled");
                    return;
                }
                int i = message.what;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                fetcherListener.onStatusException(message.arg1, (String) message.obj);
                                return;
                            }
                            return;
                        } else {
                            VideoModel videoModel = (VideoModel) message.obj;
                            videoInfoFetcher.mVideoModel = videoModel;
                            fetcherListener.onCompletion(videoModel, null);
                            return;
                        }
                    }
                    fetcherListener.onCompletion(null, (Error) message.obj);
                    return;
                }
                fetcherListener.onRetry((Error) message.obj);
            }

            {
                this.r = new WeakReference<>(this);
            }
        };
        QmiHandler.setName2(transmitHandler, "VideoInfoFetcher_<init>_mHandler");
        this.mHandler = transmitHandler;
        if (tTVNetClient2 != null ? tTVNetClient2 != null : (tTVNetClient2 = C0ILX.LIZ) != null) {
            this.isExternNetClient = true;
            this.mNetworkSession = tTVNetClient2;
        } else {
            this.isExternNetClient = false;
            this.mNetworkSession = new TTHTTPNetwork();
        }
        this.mProjectTag = str;
    }

    public void fetchInfo(String str, String str2, int i, String str3) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.i("VideoInfoFetcher", O.C("fetchInfo apiString ", str, ", auth ", str2, ", playversion ", Integer.valueOf(i), ", keyseed ", str3));
        }
        this.mApiString = str;
        this.mAuth = str2;
        this.mRetryIndex = 0;
        this.mPlayVersion = i;
        this.mKeyseed = str3;
        try {
            this.mHost = new URL(str).getHost();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.fet.vid25", "feti", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        _fetchInfoInternal();
    }
}
