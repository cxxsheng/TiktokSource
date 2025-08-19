package com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayBasicExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayPrefetchResMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.caijing.sdk.infra.base.impl.jsb.xbridge.bridge.XPayPrefetchResMethod$save$1", f = "XPayPrefetchResMethod.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class XPayPrefetchResMethod$save$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InputStream $inputStream;
    public final /* synthetic */ String $sourceUrl;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ XPayPrefetchResMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPayPrefetchResMethod$save$1(String str, XPayPrefetchResMethod xPayPrefetchResMethod, InputStream inputStream, Continuation<? super XPayPrefetchResMethod$save$1> continuation) {
        super(2, continuation);
        this.$sourceUrl = str;
        this.this$0 = xPayPrefetchResMethod;
        this.$inputStream = inputStream;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XPayPrefetchResMethod$save$1 xPayPrefetchResMethod$save$1 = new XPayPrefetchResMethod$save$1(this.$sourceUrl, this.this$0, this.$inputStream, continuation);
        xPayPrefetchResMethod$save$1.L$0 = obj;
        return xPayPrefetchResMethod$save$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        ALogService aLogService;
        File file;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$sourceUrl;
            XPayPrefetchResMethod xPayPrefetchResMethod = this.this$0;
            InputStream inputStream = this.$inputStream;
            try {
                file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(CJPayBasicExtensionKt.getContext()), "cj_static_cache_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.js.xb.br.XPayPrefetchResMethod$save$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Uri.parse(str).isHierarchical()) {
                return Unit.INSTANCE;
            }
            String strLJ = xPayPrefetchResMethod.LJ(str);
            if (strLJ == null) {
                strLJ = String.valueOf(str.hashCode());
            }
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
            if (fileExtensionFromUrl == null) {
                fileExtensionFromUrl = "jsbundle";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJ);
            sb.append('.');
            sb.append(fileExtensionFromUrl);
            File file2 = new File(file, StringBuilderCache.release(sb));
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            Throwable th2 = null;
            objCreateFailure = null;
            objCreateFailure = null;
            try {
                ByteStreamsKt.copyTo$default(inputStream, fileOutputStream, 0, 2, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                HashMap<String, String> map = XPayPrefetchResMethod.k;
                map.put(str, file2.getAbsolutePath());
                String str2 = map.get(str);
                if (str2 != null) {
                    XPayPrefetchResMethod.j.getClass();
                    WebResourceResponse webResourceResponseLIZ = XPayPrefetchResMethod.Companion.LIZ(str2);
                    if (webResourceResponseLIZ != null) {
                        XPayPrefetchResMethod.l.put(str, webResourceResponseLIZ);
                        objCreateFailure = Unit.INSTANCE;
                    }
                }
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null && (aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class)) != null) {
                    aLogService.e("ttcjpay.prefetchRes", "[save] Throwable: " + thM1869exceptionOrNullimpl);
                }
                return Unit.INSTANCE;
            } finally {
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
