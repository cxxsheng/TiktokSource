package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetCallBack;
import com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetResponse;
import com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class XPayPrefetchResMethod extends IXPayBaseMethod {
    public static final Companion j = new Companion(0);
    public static final HashMap<String, String> k = new HashMap<>();
    public static final HashMap<String, WebResourceResponse> l = new HashMap<>();
    public final String h = "ttcjpay.prefetchRes";
    public final char[] i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }

        public static WebResourceResponse LIZ(String str) {
            boolean z;
            String str2 = XPayPrefetchResMethod.k.get(str);
            if (str2 != null) {
                File file = new File(str2);
                if (file.exists() && file.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    file = null;
                }
                if (file != null) {
                    XPayPrefetchResMethod.j.getClass();
                    String strLIZIZ = LIZIZ(str);
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        HashMap map = new HashMap();
                        map.put("Access-Control-Allow-Origin", "*");
                        map.put("Content-Type", strLIZIZ);
                        if (Intrinsics.areEqual("font/ttf", strLIZIZ)) {
                            return new WebResourceResponse(strLIZIZ, "", CameraPositionSearchWaitTime.DEFAULT, "OK", map, fileInputStream);
                        }
                        WebResourceResponse webResourceResponse = new WebResourceResponse(strLIZIZ, "", fileInputStream);
                        webResourceResponse.setResponseHeaders(map);
                        return webResourceResponse;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.xb.br.xpa3", "gres1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return null;
                    }
                }
            }
            return null;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:105:0x0149, code lost:
        
            return "image/jpeg";
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0079, code lost:
        
            if (r1.equals("jpeg") == false) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00be, code lost:
        
            if (r1.equals("jpg") == false) goto L6;
         */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.String LIZIZ(java.lang.String r13) {
            /*
                Method dump skipped, instructions count: 396
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayPrefetchResMethod.Companion.LIZIZ(java.lang.String):java.lang.String");
        }
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.h;
    }

    public final void LIZLLL(String str) {
        HashMap<String, String> map = k;
        String str2 = map.get(str);
        if (str2 != null) {
            File file = new File(str2);
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            map.remove(str);
        }
        l.remove(str);
    }

    public final String LJ(String str) throws NoSuchAlgorithmException {
        boolean z;
        if (str != null) {
            try {
                if (str.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    Charset charsetForName = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                    byte[] bytes = str.getBytes(charsetForName);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    messageDigest.update(bytes);
                    return LJFF(messageDigest.digest());
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.xb.br.xpa", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public final String LJFF(byte[] bArr) {
        if (bArr == null) {
            ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
            if (aLogService != null) {
                aLogService.e("ttcjpay.prefetchRes", "bytes is null");
            }
        } else {
            int length = bArr.length;
            if (length <= bArr.length) {
                int i = length * 2;
                char[] cArr = new char[i];
                int i2 = 0;
                for (byte b : bArr) {
                    int i3 = b & 255;
                    int i4 = i2 + 1;
                    char[] cArr2 = this.i;
                    cArr[i2] = cArr2[i3 >> 4];
                    i2 = i4 + 1;
                    cArr[i4] = cArr2[i3 & 15];
                }
                return new String(cArr, 0, i);
            }
        }
        return null;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.base.IXPayBaseMethod
    public final void LIZ(Context context, JSONObject params, IXPayBaseMethod.AnonymousClass2 callback) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strOptString = params.optString("action_type");
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("url_list");
        if (jSONArrayOptJSONArray != null) {
            try {
                arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    Object objOpt = jSONArrayOptJSONArray.opt(i);
                    if (objOpt instanceof String) {
                        arrayList.add(objOpt);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.js.xb.br.xpa", "calnat", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            arrayList = null;
        }
        final long jOptLong = params.optLong("cache_time", 120000L);
        if (Intrinsics.areEqual(strOptString, "fetch")) {
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!StringsKt__StringsKt.isBlank((String) next)) {
                        arrayList2.add(next);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    final String str = (String) it2.next();
                    if (k.get(str) != null) {
                        HashMap<String, WebResourceResponse> map = l;
                        if (map.get(str) == null) {
                            j.getClass();
                            WebResourceResponse webResourceResponseLIZ = Companion.LIZ(str);
                            if (webResourceResponseLIZ != null) {
                                map.put(str, webResourceResponseLIZ);
                            }
                        }
                    } else {
                        Uri uri = Uri.parse(str);
                        j.getClass();
                        if (StringsKt__StringsKt.contains$default((CharSequence) Companion.LIZIZ(str), (CharSequence) "image", false, 2, (Object) null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(uri.getScheme());
                            sb.append("://");
                            sb.append(uri.getHost());
                            String strRelease = StringBuilderCache.release(sb);
                            TTNetService tTNetService = (TTNetService) CJServiceManager.INSTANCE.getService(TTNetService.class);
                            if (tTNetService != null) {
                                tTNetService.downloadFileTTNet(strRelease, str, new TTNetCallBack() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayPrefetchResMethod$callNative$2$2
                                    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetCallBack
                                    public final void onFailure(Throwable th) {
                                        ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
                                        if (aLogService != null) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("Throwable: ");
                                            sb2.append(th);
                                            aLogService.i("ttcjpay.prefetchRes", StringBuilderCache.release(sb2));
                                        }
                                    }

                                    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetCallBack
                                    public final void onResponse(TTNetResponse tTNetResponse) {
                                        InputStream inputSteam;
                                        if (tTNetResponse != null && tTNetResponse.getInputSteam() != null && (inputSteam = tTNetResponse.getInputSteam()) != null) {
                                            final XPayPrefetchResMethod xPayPrefetchResMethod = this.LIZ;
                                            final String str2 = str;
                                            long j2 = jOptLong;
                                            xPayPrefetchResMethod.getClass();
                                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new XPayPrefetchResMethod$save$1(str2, xPayPrefetchResMethod, inputSteam, null), 3, null);
                                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                            QmiHandler.setName2(transmitHandler, "XPayPrefetchResMethod$callNative$2$2_onResponse");
                                            transmitHandler.postDelayed(new Runnable() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayPrefetchResMethod$callNative$2$2$onResponse$1$1
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    xPayPrefetchResMethod.LIZLLL(str2);
                                                }
                                            }, j2);
                                        }
                                    }
                                });
                            }
                        } else {
                            TTNetService tTNetService2 = (TTNetService) CJServiceManager.INSTANCE.getService(TTNetService.class);
                            if (tTNetService2 != null) {
                                tTNetService2.getTTNet(str, null, 5242880, new TTNetCallBack() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayPrefetchResMethod$callNative$2$3
                                    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetCallBack
                                    public final void onFailure(Throwable th) {
                                        ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
                                        if (aLogService != null) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("Throwable: ");
                                            sb2.append(th);
                                            aLogService.i("ttcjpay.prefetchRes", StringBuilderCache.release(sb2));
                                        }
                                    }

                                    @Override // com.bytedance.caijing.sdk.infra.base.api.ttnet.TTNetCallBack
                                    public final void onResponse(TTNetResponse tTNetResponse) {
                                        int length2;
                                        String body;
                                        String body2;
                                        if (tTNetResponse != null && (body2 = tTNetResponse.getBody()) != null) {
                                            length2 = body2.length();
                                        } else {
                                            length2 = 0;
                                        }
                                        ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
                                        if (aLogService != null) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("length: ");
                                            sb2.append(length2);
                                            aLogService.i("ttcjpay.prefetchRes", StringBuilderCache.release(sb2));
                                        }
                                        if (length2 > 0 && tTNetResponse != null && (body = tTNetResponse.getBody()) != null) {
                                            byte[] bytes = body.getBytes(Charsets.UTF_8);
                                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                                            final XPayPrefetchResMethod xPayPrefetchResMethod = this.LIZ;
                                            final String str2 = str;
                                            long j2 = jOptLong;
                                            xPayPrefetchResMethod.getClass();
                                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new XPayPrefetchResMethod$save$1(str2, xPayPrefetchResMethod, byteArrayInputStream, null), 3, null);
                                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                            QmiHandler.setName2(transmitHandler, "XPayPrefetchResMethod$callNative$2$3_onResponse");
                                            transmitHandler.postDelayed(new Runnable() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayPrefetchResMethod$callNative$2$3$onResponse$1$1
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    xPayPrefetchResMethod.LIZLLL(str2);
                                                }
                                            }, j2);
                                        }
                                    }
                                });
                            }
                        }
                    }
                }
            }
        } else if (Intrinsics.areEqual(strOptString, "clear") && arrayList != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                if (!StringsKt__StringsKt.isBlank((String) next2)) {
                    arrayList3.add(next2);
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                LIZLLL((String) it4.next());
            }
        }
        callback.success(new LinkedHashMap());
    }
}
