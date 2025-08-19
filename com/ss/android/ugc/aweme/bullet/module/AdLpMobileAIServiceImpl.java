package com.ss.android.ugc.aweme.bullet.module;

import X.C13DQ;
import X.InterfaceC785260UkT;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.security.api.adlp.IAdMobileAISecService;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.aweme.smart_client_api.SmartClientPackageBuffer;
import com.bytedance.aweme.smart_client_api.SmartClientPackageExtraParam;
import com.bytedance.aweme.smart_client_api.SmartClientTaskResultCallback;
import com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYRequestConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class AdLpMobileAIServiceImpl implements IAdMobileAISecService {
    public static final C13DQ Companion = new Object() { // from class: X.13DQ
    };
    public static final HashSet<String> foundPackageSet = new HashSet<>();

    @Override // com.bytedance.android.ad.security.api.adlp.IAdMobileAISecService
    public boolean isPitayaEnvReady() {
        if (SmartClientExperiment.isOpenSmartClient() && SmartClientManager.INSTANCE.getInitSmartClient()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ad.security.api.adlp.IAdMobileAISecService
    public void release(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        try {
            PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).releaseEngine(businessName);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.mod.adl22", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void queryPackageIfNotFound(final String str, final PTYPackageCallback pTYPackageCallback) {
        if (foundPackageSet.contains(str)) {
            pTYPackageCallback.onResult(true, null, null);
        } else {
            PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).queryPackage(str, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.bullet.module.AdLpMobileAIServiceImpl.queryPackageIfNotFound.1
                @Override // com.bytedance.pitaya.api.PTYPackageCallback
                public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
                    if (z) {
                        AdLpMobileAIServiceImpl.foundPackageSet.add(str);
                        pTYPackageCallback.onResult(z, pTYError, pTYPackageInfo);
                        return;
                    }
                    IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                    String str2 = str;
                    PTYRequestConfig pTYRequestConfig = new PTYRequestConfig(true, null);
                    final String str3 = str;
                    final PTYPackageCallback pTYPackageCallback2 = pTYPackageCallback;
                    core.requestUpdate(str2, pTYRequestConfig, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.bullet.module.AdLpMobileAIServiceImpl$queryPackageIfNotFound$1$onResult$1
                        @Override // com.bytedance.pitaya.api.PTYPackageCallback
                        public void onResult(boolean z2, PTYError pTYError2, PTYPackageInfo pTYPackageInfo2) {
                            if (z2) {
                                AdLpMobileAIServiceImpl.foundPackageSet.add(str3);
                            }
                            pTYPackageCallback2.onResult(z2, pTYError2, pTYPackageInfo2);
                        }
                    });
                }
            });
        }
    }

    @Override // com.bytedance.android.ad.security.api.adlp.IAdMobileAISecService
    public void checkPornScene(final String businessName, final Bitmap bitmap, final Function1<? super InterfaceC785260UkT, Unit> callback) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: com.ss.android.ugc.aweme.bullet.module.AdLpMobileAIServiceImpl.checkPornScene.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getRowBytes() * bitmap.getHeight());
                bitmap.copyPixelsToBuffer(byteBufferAllocate);
                final byte[] bArrArray = byteBufferAllocate.array();
                final JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("format", 0);
                    jSONObject.put("width", bitmap.getWidth());
                    jSONObject.put("height", bitmap.getHeight());
                    jSONObject.put("stride", bitmap.getWidth() * 4);
                    jSONObject.put("orient", 0);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.mod.AdLpMobileAIServiceImpl$checkPornScene$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                AdLpMobileAIServiceImpl adLpMobileAIServiceImpl = this;
                final String str = businessName;
                final Function1<InterfaceC785260UkT, Unit> function1 = callback;
                final Bitmap bitmap2 = bitmap;
                adLpMobileAIServiceImpl.queryPackageIfNotFound(str, new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.bullet.module.AdLpMobileAIServiceImpl.checkPornScene.1.1
                    @Override // com.bytedance.pitaya.api.PTYPackageCallback
                    public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
                        if (!z) {
                            function1.invoke(new InterfaceC785260UkT() { // from class: X.0Ukg
                                @Override // X.InterfaceC785260UkT
                                public final float getScore() {
                                    return 0.0f;
                                }
                            });
                            return;
                        }
                        SmartClientManager smartClientManager = SmartClientManager.INSTANCE;
                        String str2 = str;
                        byte[] bArr = bArrArray;
                        Bitmap bitmap3 = bitmap2;
                        int length = bArr.length;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        SmartClientPackageExtraParam smartClientPackageExtraParam = new SmartClientPackageExtraParam("{}", CollectionsKt__CollectionsJVMKt.listOf(new SmartClientPackageBuffer(bArr, null, bitmap3, length, true, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)), null);
                        final Function1<InterfaceC785260UkT, Unit> function12 = function1;
                        smartClientManager.runPackageByBusinessName(str2, null, smartClientPackageExtraParam, new SmartClientTaskResultCallback() { // from class: X.0Ucl
                            @Override // com.bytedance.aweme.smart_client_api.SmartClientTaskResultCallback
                            public final void onTaskResult(String str3, int i, String str4, List<SmartClientPackageBuffer> list, JSONObject jSONObject2) {
                                if (str4 == null) {
                                    str4 = "";
                                }
                                final JSONObject jSONObject3 = new JSONObject(str4);
                                function12.invoke(new InterfaceC785260UkT(jSONObject3) { // from class: X.0UkS
                                    public final float LIZ;

                                    @Override // X.InterfaceC785260UkT
                                    public final float getScore() {
                                        return this.LIZ;
                                    }

                                    {
                                        float fOptDouble;
                                        JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("rst");
                                        if (jSONObjectOptJSONObject != null) {
                                            fOptDouble = (float) jSONObjectOptJSONObject.optDouble("confidence");
                                        } else {
                                            fOptDouble = 0.0f;
                                        }
                                        this.LIZ = fOptDouble;
                                    }
                                });
                            }
                        });
                    }
                });
            }
        });
    }
}
