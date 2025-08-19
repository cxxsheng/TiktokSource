package com.ss.android.ugc.aweme.teen.recommendfeed.precache;

import X.C0I1X;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.teen.recommendfeed.precache.TeenNetworkVideoDownloader$downloadVideo$1$onResponse$1", f = "TeenNetworkVideoDownloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class TeenNetworkVideoDownloader$downloadVideo$1$onResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SsResponse<TypedInput> $response;
    public final /* synthetic */ String $sourceId;
    public int label;
    public final /* synthetic */ C0I1X this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenNetworkVideoDownloader$downloadVideo$1$onResponse$1(C0I1X c0i1x, SsResponse<TypedInput> ssResponse, String str, Continuation<? super TeenNetworkVideoDownloader$downloadVideo$1$onResponse$1> continuation) {
        super(2, continuation);
        this.this$0 = c0i1x;
        this.$response = ssResponse;
        this.$sourceId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TeenNetworkVideoDownloader$downloadVideo$1$onResponse$1(this.this$0, this.$response, this.$sourceId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String strLIZIZ;
        FileOutputStream fileOutputStream;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0I1X c0i1x = this.this$0;
            SsResponse<TypedInput> ssResponse = this.$response;
            String str = this.$sourceId;
            c0i1x.getClass();
            if (!TextUtils.isEmpty(str) && ssResponse.isSuccessful()) {
                InputStream inputStreamIn = ssResponse.body().in();
                Long lValueOf = 0L;
                if (ssResponse.raw().getHeaders() != null && ssResponse.raw().getHeaders().size() > 0) {
                    List<Header> headers = ssResponse.raw().getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers, "getHeaders(...)");
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(headers, 10));
                    for (Header header : headers) {
                        if (StringsKt__StringsJVMKt.equals("Content-Length", header.getName(), true)) {
                            try {
                                String value = header.getValue();
                                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                lValueOf = Long.valueOf(Long.parseLong(value));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.rec6.pre9.tee5", "cavi", "java/lang/Exception", ProfileManager.VERSION);
                                CrashlyticsWrapper.log(6, "TeenNetworkVideoDownloader", String.valueOf(e.getMessage()));
                            }
                        }
                        arrayList.add(Unit.INSTANCE);
                    }
                }
                if (inputStreamIn != null && (strLIZIZ = TeenCacheHelper.LIZIZ(str)) != null) {
                    String strConcat = strLIZIZ.concat(".temp");
                    File parentFile = new File(strConcat).getParentFile();
                    if (parentFile != null) {
                        if (!parentFile.exists()) {
                            parentFile.mkdirs();
                        }
                        FileOutputStream fileOutputStream2 = null;
                        try {
                            try {
                                try {
                                    fileOutputStream = new FileOutputStream(strConcat);
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStream = fileOutputStream2;
                                if (fileOutputStream != null) {
                                }
                                inputStreamIn.close();
                                throw th;
                            }
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.te.rec6.pre9.tee5", "cavi", "java/io/IOException", ProfileManager.VERSION);
                            CrashlyticsWrapper.log(6, "TeenNetworkVideoDownloader", String.valueOf(e3.getMessage()));
                        }
                        try {
                            byte[] bArr = new byte[8192];
                            long j = 0;
                            for (int i = inputStreamIn.read(bArr); i > 0; i = inputStreamIn.read(bArr)) {
                                fileOutputStream.write(bArr, 0, i);
                                j += i;
                            }
                            fileOutputStream.flush();
                            if (j == lValueOf.longValue()) {
                                FileHelper.LJIL(strConcat, strLIZIZ);
                            } else {
                                File file = new File(strConcat);
                                if (file.exists() && !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                                    CrashlyticsWrapper.log(6, "TeenNetworkVideoDownloader", "Failed to delete temporary file: " + file);
                                }
                            }
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.rec6.pre9.tee5", "cavi", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.log(6, "TeenNetworkVideoDownloader", String.valueOf(e.getMessage()));
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            inputStreamIn.close();
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                fileOutputStream.close();
                                inputStreamIn.close();
                                throw th;
                            } catch (IOException e5) {
                                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.te.rec6.pre9.tee5", "cavi", "java/io/IOException", ProfileManager.VERSION);
                                CrashlyticsWrapper.log(6, "TeenNetworkVideoDownloader", String.valueOf(e5.getMessage()));
                                throw th;
                            }
                        }
                        inputStreamIn.close();
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
