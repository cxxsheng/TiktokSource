package com.bytedance.xbridge.cn.gen;

import X.AbstractC544970LIu;
import android.content.Context;
import android.os.SystemClock;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge2_Creator_uploadAvatar {
    public static IDLXBridgeMethod create() {
        return new AbstractC544970LIu() { // from class: X.0LIt
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v16, types: [X.0LIv] */
            /* JADX WARN: Type inference failed for: r1v9, types: [com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService] */
            /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r5v1, types: [java.io.FilterOutputStream] */
            /* JADX WARN: Type inference failed for: r5v4 */
            /* JADX WARN: Type inference failed for: r5v6 */
            /* JADX WARN: Type inference failed for: r5v7 */
            /* JADX WARN: Type inference failed for: r5v8 */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) throws IOException {
                XContextProviderFactory contextProviderFactory;
                Context context;
                BufferedOutputStream bufferedOutputStream;
                ContextProviderFactory contextProviderFactory2;
                InterfaceC544990LIw params = (InterfaceC544990LIw) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
                if ((contextProviderFactory3 == null || (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory3.provideInstance(ContextProviderFactory.class)) == null || (context = (Context) contextProviderFactory2.provideInstance(Context.class)) == null) && ((contextProviderFactory = getContextProviderFactory()) == null || (context = (Context) contextProviderFactory.provideInstance(Context.class)) == null)) {
                    return;
                }
                ?? base64String = params.getParams().getBase64String();
                ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(callback, (CompletionBlock<Object>) 271);
                String str = "";
                try {
                    if (base64String != 0) {
                        try {
                            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
                            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context)) == null) {
                                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, "");
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(SystemClock.currentThreadTimeMillis());
                            sb.append(".png");
                            File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, StringBuilderCache.release(sb));
                            byte[] bArrDecode = Base64.decode((String) base64String, 0);
                            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                            try {
                                bufferedOutputStream.write(bArrDecode);
                                String canonicalPath = file.getCanonicalPath();
                                Intrinsics.checkNotNullExpressionValue(canonicalPath, "getCanonicalPath(...)");
                                bufferedOutputStream.close();
                                str = canonicalPath;
                                base64String = bufferedOutputStream;
                            } catch (Exception e) {
                                e = e;
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.med22", "decodeBase64ImgFile", "java/lang/Exception", ProfileManager.VERSION);
                                CrashlyticsWrapper.catchException(e);
                                C535900KtF.LIZJ("MediaUtils", "decodeBase64File fail", null);
                                aLambdaS843S0100000_12.invoke();
                                base64String = bufferedOutputStream;
                                OpenPlatformServiceImpl.LJJIII().LJFF(str, new C0LJF() { // from class: X.0LIv
                                    @Override // X.C0LJF
                                    public final void LIZIZ(String str2) throws JSONException {
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("uri", str2);
                                        EventCenter.enqueueEvent(new Event("uploadAvatarResult", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                                    }

                                    @Override // X.C0LJF
                                    public final void LIZ(Number number, String str2) throws JSONException {
                                        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("errNo", number);
                                        jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
                                        EventCenter.enqueueEvent(new Event("uploadAvatarResult", jCurrentThreadTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                                    }
                                });
                                callback.onRawSuccess(null);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            bufferedOutputStream = null;
                        }
                    }
                    OpenPlatformServiceImpl.LJJIII().LJFF(str, new C0LJF() { // from class: X.0LIv
                        @Override // X.C0LJF
                        public final void LIZIZ(String str2) throws JSONException {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("uri", str2);
                            EventCenter.enqueueEvent(new Event("uploadAvatarResult", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                        }

                        @Override // X.C0LJF
                        public final void LIZ(Number number, String str2) throws JSONException {
                            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("errNo", number);
                            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
                            EventCenter.enqueueEvent(new Event("uploadAvatarResult", jCurrentThreadTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                        }
                    });
                    callback.onRawSuccess(null);
                } finally {
                    if (base64String != 0) {
                        base64String.close();
                    }
                }
            }
        };
    }
}
