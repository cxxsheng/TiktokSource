package com.minigame.merge.miniapp.log;

import X.C0IZ9;
import X.C473260IaP;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.minigame.merge.util.FileUtils;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.network.mime.ByteArrayRequestBody;
import com.bytedance.bdp.appbase.network.mime.MultipartRequestBody;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.log.CpLog;
import com.bytedance.minigame.merge.appbase.service.protocol.log.CpLogService;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.log.CpLogServiceImpl;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.util.DateUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.path.PathUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS145S0201000_35;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class CpLogServiceImpl extends CpLogService {
    public static final /* synthetic */ int i = 0;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    public final JSONObject getCpLogSettings() {
        return (JSONObject) this.g.getValue();
    }

    public final String getOpenId() {
        return (String) this.h.getValue();
    }

    public final Pair<String, byte[]> getALogFiles() {
        Object obj;
        List<String> logFiles = BdpLogger.getLogFiles(getAppContext().getCreateTime());
        Intrinsics.checkNotNullExpressionValue(logFiles, "logFiles");
        Iterator<T> it = logFiles.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String it2 = (String) next;
            Intrinsics.checkNotNullExpressionValue(it2, "it");
            if (StringsKt__StringsKt.contains$default((CharSequence) it2, (CharSequence) "open_platform", false, 2, (Object) null)) {
                obj = next;
                break;
            }
        }
        String str = (String) obj;
        if (str != null && str.length() != 0) {
            String name = new File(str).getName();
            byte[] file = FileUtils.readFile(str);
            if (file == null) {
                file = new byte[0];
            }
            return new Pair<>(name, file);
        }
        return new Pair<>("", new byte[0]);
    }

    public final File getFeedbackLogFileDir(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(PathUtil.getFeedbackLogBaseDir(getAppContext().getApplicationContext(), getAppContext().getAppInfo().getType()));
        sb.append(str);
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.log.CpLogService
    public void sendFeedbackLog(final long j) {
        if (((Boolean) this.c.getValue()).booleanValue()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendFeedbackLog, feedbackId=");
        sb.append(j);
        BdpLogger.i("CpLogService", StringBuilderCache.release(sb));
        ((ExecutorService) this.a.getValue()).execute(new Runnable() { // from class: com.minigame.merge.miniapp.log.CpLogServiceImpl.sendFeedbackLog.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final String appId = CpLogServiceImpl.this.getAppContext().getAppInfo().getAppId();
                final byte[] filesContent = CpLogServiceImpl.this.getFilesContent(CpLogServiceImpl.this.getFeedbackLogFileDir(appId));
                final Pair<String, byte[]> platformLogContent = CpLogServiceImpl.this.getALogFiles();
                if (filesContent.length == 0 && platformLogContent.getSecond().length == 0) {
                    BdpLogger.i("CpLogService", "send empty feedback log");
                    return;
                }
                CpLogServiceImpl cpLogServiceImpl = CpLogServiceImpl.this;
                final BdpAppContext appContext = cpLogServiceImpl.getAppContext();
                final long j2 = j;
                Intrinsics.checkNotNullParameter(appContext, "appContext");
                Intrinsics.checkNotNullParameter(platformLogContent, "platformLogContent");
                Chain<BdpNetResponse> chainSendCpLogWithRetryCount = cpLogServiceImpl.sendCpLogWithRetryCount(Chain.Companion.create().map(new Function2<Flow, Object, BdpNetResponse>() { // from class: com.minigame.merge.miniapp.log.MiniGameLogRequester$requestSendFeedbackLog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ BdpNetResponse invoke(Flow flow, Object obj) {
                        Flow map = flow;
                        Intrinsics.checkNotNullParameter(map, "$this$map");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Uri.Builder builderBuildUpon = Uri.parse("https://minigame.zijieapi.com/mgplatform/api/apps/log/upload_feedback_log").buildUpon();
                        builderBuildUpon.appendQueryParameter("feedback_id", String.valueOf(j2));
                        String appId2 = appContext.getAppInfo().getAppId();
                        if (appId2 == null) {
                            appId2 = "";
                        }
                        builderBuildUpon.appendQueryParameter("micro_game_id", appId2);
                        builderBuildUpon.appendQueryParameter("route_id", ((GameTimeline) appContext.getService(GameTimeline.class)).getCurRouteId());
                        MultipartRequestBody multipartRequestBody = new MultipartRequestBody();
                        byte[] bArr = filesContent;
                        if (bArr.length != 0) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("cp_");
                            sb2.append(appContext.getAppInfo().getAppId());
                            sb2.append("_feedback_log.txt");
                            multipartRequestBody.addPart("cp_log", new ByteArrayRequestBody("", bArr, StringBuilderCache.release(sb2)));
                        }
                        if (platformLogContent.getSecond().length != 0) {
                            multipartRequestBody.addPart("platform_log", new ByteArrayRequestBody("", platformLogContent.getSecond(), platformLogContent.getFirst()));
                        }
                        linkedHashMap.put("Content-Type", multipartRequestBody.contentType());
                        linkedHashMap.put("Content-Length", String.valueOf(multipartRequestBody.LJFF));
                        BdpAppContext bdpAppContext = appContext;
                        String string = builderBuildUpon.build().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "urlBuilder.build().toString()");
                        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, string, BdpFromSource.bdp);
                        builder.setHeaders(linkedHashMap);
                        builder.addHostCommonParams(true);
                        builder.addBdpCommonParams(true);
                        builder.post(multipartRequestBody);
                        return BdpNetworkManager.Companion.with(appContext.getApplicationContext()).newCall(builder.build()).execute();
                    }
                }), 3);
                final CpLogServiceImpl cpLogServiceImpl2 = CpLogServiceImpl.this;
                chainSendCpLogWithRetryCount.map(new Function2<Flow, BdpNetResponse, Unit>() { // from class: com.minigame.merge.miniapp.log.CpLogServiceImpl.sendFeedbackLog.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Flow flow, BdpNetResponse bdpNetResponse) {
                        File feedbackLogFileDir;
                        Flow map = flow;
                        BdpNetResponse it = bdpNetResponse;
                        Intrinsics.checkNotNullParameter(map, "$this$map");
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (it.isSuccessful() && (feedbackLogFileDir = cpLogServiceImpl2.getFeedbackLogFileDir(appId)) != null) {
                            IOUtils.delete(feedbackLogFileDir);
                        }
                        cpLogServiceImpl2.postCpLogEvent(filesContent.length, platformLogContent.getSecond().length, it.getCode(), it.getMessage(), false);
                        return Unit.INSTANCE;
                    }
                }).start();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpLogServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(141));
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(142));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 214));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 215));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 216));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 217));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(347));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 430));
    }

    public final String createFeedbackLog(CpLog cpLog) {
        Object objValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DateUtils.LIZ(cpLog.getTimestamp()));
        sb.append('.');
        String str = String.format("%03d", Arrays.copyOf(new Object[]{Long.valueOf(cpLog.getTimestamp() % 1000)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (TextUtils.isEmpty(cpLog.getMethod())) {
            objValueOf = "I";
        } else {
            objValueOf = Character.valueOf(Character.toUpperCase(cpLog.getMethod().charAt(0)));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(' ');
        sb2.append(objValueOf);
        sb2.append(' ');
        sb2.append(cpLog.getMessage());
        return StringBuilderCache.release(sb2);
    }

    public final byte[] getFilesContent(File file) {
        if (file != null && file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return new byte[0];
            }
            if (fileArrListFiles.length > 1) {
                ArraysKt___ArraysJvmKt.sortWith(fileArrListFiles, new Comparator() { // from class: X.02QP
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((File) t2).lastModified()), Long.valueOf(((File) t3).lastModified()));
                    }
                });
            }
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                String absolutePath = file2.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "it.absolutePath");
                arrayList.add(absolutePath);
            }
            byte[] files = FileUtils.readFiles(arrayList);
            if (files == null) {
                return new byte[0];
            }
            return files;
        }
        return new byte[0];
    }

    public final List<CpLog> parseToLogs(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i2);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
            String message = jSONObject.optString("message");
            long jOptLong = jSONObject.optLong("timestamp");
            String method = jSONObject.optString("method");
            List<String> listOptListString = BdpRequestHelper.optListString(jSONObject, "filterMsg");
            Intrinsics.checkNotNullExpressionValue(message, "message");
            Intrinsics.checkNotNullExpressionValue(method, "method");
            arrayList.add(new CpLog(message, jOptLong, method, listOptListString));
        }
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final byte[] createRealtimeLogs(List<CpLog> list) {
        StringBuilder sb = new StringBuilder();
        for (CpLog cpLog : list) {
            sb.append(cpLog.getTimestamp());
            sb.append(' ');
            String method = cpLog.getMethod();
            int i2 = 5;
            switch (method.hashCode()) {
                case 107332:
                    if (method.equals("log")) {
                        i2 = 3;
                        break;
                    }
                    break;
                case 3237038:
                    method.equals("info");
                    break;
                case 3641990:
                    if (method.equals("warn")) {
                        i2 = 2;
                        break;
                    }
                    break;
                case 95458899:
                    if (method.equals("debug")) {
                        i2 = 1;
                        break;
                    }
                    break;
                case 96784904:
                    if (method.equals("error")) {
                        i2 = 4;
                        break;
                    }
                    break;
            }
            sb.append(i2);
            sb.append(' ');
            List<String> filterMsg = cpLog.getFilterMsg();
            if (filterMsg != null) {
                Iterator<T> it = filterMsg.iterator();
                while (it.hasNext()) {
                    sb.append((String) it.next());
                    sb.append(' ');
                }
            }
            sb.append('\n');
            sb.append(cpLog.getMessage());
            sb.append('\n');
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public final Chain<BdpNetResponse> sendCpLogWithRetryCount(Chain<BdpNetResponse> chain, int i2) {
        return Chain.Companion.create().join(new ALambdaS972S0100000_35(chain, (Chain<?>) 39)).join(new ALambdaS145S0201000_35(i2, (int) this, (CpLogServiceImpl) chain, (Chain<BdpNetResponse>) 0));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.log.CpLogService
    public void saveFeedbackLog(final JSONArray logs, final Function2<? super Integer, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(logs, "logs");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((Boolean) this.c.getValue()).booleanValue()) {
            callback.invoke(3, "");
        } else {
            ((ExecutorService) this.a.getValue()).execute(new Runnable() { // from class: X.0HpF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    String str = "";
                    try {
                        List<CpLog> toLogs = this.a.parseToLogs(logs);
                        if (toLogs.isEmpty()) {
                            callback.invoke(6, "empty logs");
                            return;
                        }
                        StringBuilder sb = new StringBuilder();
                        CpLogServiceImpl cpLogServiceImpl = this.a;
                        Iterator<T> it = toLogs.iterator();
                        while (it.hasNext()) {
                            sb.append(cpLogServiceImpl.createFeedbackLog((CpLog) it.next()));
                            sb.append('\n');
                        }
                        String string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
                        CpLogServiceImpl cpLogServiceImpl2 = this.a;
                        String appId = cpLogServiceImpl2.getAppContext().getAppInfo().getAppId();
                        byte[] bytes = string.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(cpLogServiceImpl2.getFeedbackLogFileByAppId(appId, bytes.length), true));
                        bufferedWriter.write(string);
                        bufferedWriter.flush();
                        bufferedWriter.close();
                        callback.invoke(0, "");
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.log.CpLogServiceImpl$saveFeedbackLog$1", "ru", "java/io/IOException", ProfileManager.VERSION);
                        Function2<Integer, String, Unit> function2 = callback;
                        String message = e.getMessage();
                        if (message != null) {
                            str = message;
                        }
                        function2.invoke(1, str);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.mi.me.m.log.CpLogServiceImpl$saveFeedbackLog$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        Function2<Integer, String, Unit> function22 = callback;
                        String message2 = e2.getMessage();
                        if (message2 != null) {
                            str = message2;
                        }
                        function22.invoke(7, str);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.log.CpLogService
    public void sendRealtimeLog(final JSONArray logs, final Function2<? super Integer, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(logs, "logs");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo().LJFF) {
            callback.invoke(4, "not login");
            return;
        }
        if (((Boolean) this.d.getValue()).booleanValue()) {
            callback.invoke(3, "");
        } else if (TextUtils.isEmpty(getOpenId())) {
            callback.invoke(5, "");
        } else {
            ((ExecutorService) this.b.getValue()).execute(new Runnable() { // from class: com.minigame.merge.miniapp.log.CpLogServiceImpl.sendRealtimeLog.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final String strName;
                    SchemaInfo.VersionType versionType;
                    CpLogServiceImpl cpLogServiceImpl = CpLogServiceImpl.this;
                    byte[] bArrCreateRealtimeLogs = cpLogServiceImpl.createRealtimeLogs(cpLogServiceImpl.parseToLogs(logs));
                    if (bArrCreateRealtimeLogs.length == 0) {
                        callback.invoke(6, "empty logs");
                        return;
                    }
                    int length = bArrCreateRealtimeLogs.length;
                    SchemaInfo schemeInfo = CpLogServiceImpl.this.getAppContext().getAppInfo().getSchemeInfo();
                    if (schemeInfo == null || (versionType = schemeInfo.getVersionType()) == null || (strName = versionType.name()) == null) {
                        strName = "current";
                    }
                    CpLogServiceImpl cpLogServiceImpl2 = CpLogServiceImpl.this;
                    final BdpAppContext appContext = cpLogServiceImpl2.getAppContext();
                    final String openId = CpLogServiceImpl.this.getOpenId();
                    if (openId == null) {
                        openId = "";
                    }
                    final String updateVersionStr = MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionStr();
                    Intrinsics.checkNotNullExpressionValue(updateVersionStr, "MiniAppBaseBundleManager…onInfo().updateVersionStr");
                    final String gameVersion = CpLogServiceImpl.this.getAppContext().getAppInfo().getVersion();
                    CpLogServiceImpl cpLogServiceImpl3 = CpLogServiceImpl.this;
                    final byte[] bodyContent = cpLogServiceImpl3.createRealtimeLogs(cpLogServiceImpl3.parseToLogs(logs));
                    Intrinsics.checkNotNullParameter(appContext, "appContext");
                    Intrinsics.checkNotNullParameter(gameVersion, "gameVersion");
                    Intrinsics.checkNotNullParameter(bodyContent, "bodyContent");
                    cpLogServiceImpl2.sendCpLogWithRetryCount(Chain.Companion.create().map(new Function2<Flow, Object, BdpNetResponse>() { // from class: com.minigame.merge.miniapp.log.MiniGameLogRequester$requestSendRealtimeLog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ BdpNetResponse invoke(Flow flow, Object obj) {
                            Flow map = flow;
                            Intrinsics.checkNotNullParameter(map, "$this$map");
                            Uri.Builder builderBuildUpon = Uri.parse("https://minigame.zijieapi.com/mgplatform/api/apps/log/upload_real_time_log").buildUpon();
                            builderBuildUpon.appendQueryParameter("open_id", openId);
                            String appId = appContext.getAppInfo().getAppId();
                            if (appId == null) {
                                appId = "";
                            }
                            builderBuildUpon.appendQueryParameter(Constants.APP_ID, appId);
                            builderBuildUpon.appendQueryParameter("tma_jssdk_version", updateVersionStr);
                            builderBuildUpon.appendQueryParameter("version_type", strName);
                            builderBuildUpon.appendQueryParameter("game_version", gameVersion);
                            builderBuildUpon.appendQueryParameter(Constants.EXTRA_KEY_APP_VERSION, ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getVersionName());
                            String appId2 = appContext.getAppInfo().getAppId();
                            if (appId2 == null) {
                                appId2 = "";
                            }
                            builderBuildUpon.appendQueryParameter("micro_game_id", appId2);
                            builderBuildUpon.appendQueryParameter("route_id", ((GameTimeline) appContext.getService(GameTimeline.class)).getCurRouteId());
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            byte[] bArr = bodyContent;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("cp_");
                            sb.append(appContext.getAppInfo().getAppId());
                            sb.append("_realtime_log.txt");
                            ByteArrayRequestBody byteArrayRequestBody = new ByteArrayRequestBody("", bArr, StringBuilderCache.release(sb));
                            linkedHashMap.put("Content-Type", "text/plain");
                            linkedHashMap.put("Content-Length", String.valueOf(byteArrayRequestBody.LIZ.length));
                            BdpAppContext bdpAppContext = appContext;
                            String string = builderBuildUpon.build().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "urlBuilder.build().toString()");
                            BdpNetRequest.Builder builder = new BdpNetRequest.Builder(bdpAppContext, string, BdpFromSource.bdp);
                            builder.setHeaders(linkedHashMap);
                            builder.addHostCommonParams(true);
                            builder.addBdpCommonParams(true);
                            builder.post(byteArrayRequestBody);
                            return BdpNetworkManager.Companion.with(appContext.getApplicationContext()).newCall(builder.build()).execute();
                        }
                    }), 3).map(new ALambdaS145S0201000_35((Function2) callback, (Function2<? super Integer, ? super String, Unit>) CpLogServiceImpl.this, (CpLogServiceImpl) length, 1)).start();
                }
            });
        }
    }

    public final File getFeedbackLogFileByAppId(String str, int i2) {
        File feedbackLogFileDir = getFeedbackLogFileDir(str);
        if (feedbackLogFileDir == null) {
            return null;
        }
        File[] logfiles = feedbackLogFileDir.listFiles();
        boolean z = true;
        if (logfiles != null) {
            if (logfiles.length > 1) {
                ArraysKt___ArraysJvmKt.sortWith(logfiles, new Comparator() { // from class: X.02QO
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((File) t2).lastModified()), Long.valueOf(((File) t3).lastModified()));
                    }
                });
            }
            if (logfiles.length != 0) {
                z = false;
            }
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append("_log.txt");
            return new File(feedbackLogFileDir, StringBuilderCache.release(sb));
        }
        Intrinsics.checkNotNullExpressionValue(logfiles, "logfiles");
        File file = (File) ArraysKt___ArraysKt.last(logfiles);
        File file2 = (File) ArraysKt___ArraysKt.first(logfiles);
        if (file != null && IOUtils.getFileSize(file) + i2 < ((Number) this.f.getValue()).intValue()) {
            return file;
        }
        if (logfiles.length >= ((Number) this.e.getValue()).intValue() && file2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(System.currentTimeMillis());
        sb2.append("_log.txt");
        return new File(feedbackLogFileDir, StringBuilderCache.release(sb2));
    }

    public final void postCpLogEvent(int i2, int i3, int i4, String str, boolean z) {
        String str2;
        String str3;
        if (z) {
            str2 = "mp_realtime_log_post";
        } else {
            str2 = "mp_feedback_log_post";
        }
        if (i4 == 0) {
            str3 = "success";
        } else {
            str3 = "fail";
        }
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ(str2, getAppContext(), null, null);
        c473260IaPLIZ.LIZ.kv("log_size", Integer.valueOf(i2));
        c473260IaPLIZ.LIZ.kv("platform_log_size", Integer.valueOf(i3));
        c473260IaPLIZ.LIZ.kv("result_type", str3);
        c473260IaPLIZ.LIZ.kv("error_code", Integer.valueOf(i4));
        c473260IaPLIZ.LIZ.kv("error_msg", str);
        c473260IaPLIZ.LIZ();
    }
}
