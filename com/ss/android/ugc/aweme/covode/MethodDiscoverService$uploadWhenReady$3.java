package com.ss.android.ugc.aweme.covode;

import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.method_discover.MethodDiscover;
import com.bytedance.method_discover.RecordCallback;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ott.cast.entity.utils.AndroidUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.covode.upload.RecordUploadService;
import com.ss.android.ugc.aweme.covode.upload.UploadResponse;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.zip.GZIPOutputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.MediaType;
import okhttp3.RequestBody;

@DebugMetadata(c = "com.ss.android.ugc.aweme.covode.MethodDiscoverService$uploadWhenReady$3", f = "MethodDiscoverService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MethodDiscoverService$uploadWhenReady$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Throwable, Unit> $onFail;
    public final /* synthetic */ Function0<Unit> $onSuccess;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MethodDiscoverService$uploadWhenReady$3(Function0<Unit> function0, Function1<? super Throwable, Unit> function1, Continuation<? super MethodDiscoverService$uploadWhenReady$3> continuation) {
        super(2, continuation);
        this.$onSuccess = function0;
        this.$onFail = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MethodDiscoverService$uploadWhenReady$3(this.$onSuccess, this.$onFail, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MethodDiscover methodDiscover = MethodDiscoverService.LIZIZ;
            if (methodDiscover != null) {
                final Function0<Unit> function0 = this.$onSuccess;
                final Function1<Throwable, Unit> function1 = this.$onFail;
                Boxing.boxBoolean(methodDiscover.whenRecordAvailableJavaLock(new RecordCallback() { // from class: X.0imC
                    @Override // com.bytedance.method_discover.RecordCallback
                    public final void whenRecordAvailable(String cachePath) throws Throwable {
                        String strSubstring;
                        Throwable th;
                        Intrinsics.checkNotNullParameter(cachePath, "cachePath");
                        File file = new File(cachePath);
                        final Function0<Unit> onSuccess = function0;
                        final Function1<Throwable, Unit> onFail = function1;
                        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                        Intrinsics.checkNotNullParameter(onFail, "onFail");
                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                        String str = "";
                        if (Intrinsics.areEqual(appContextManager.getGitSHA(), "")) {
                            strSubstring = appContextManager.getReleaseBuild().substring(0, 7);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        } else {
                            strSubstring = appContextManager.getGitSHA().substring(0, 7);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        }
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        final String str2 = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date(jCurrentTimeMillis));
                        final String str3 = "Android";
                        final long appId = appContextManager.getAppId();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(appContextManager.getReleaseBuild());
                        sb.append('_');
                        sb.append(appContextManager.getBuildTimestamp());
                        final String strRelease = StringBuilderCache.release(sb);
                        final String channel = appContextManager.getChannel();
                        final String strValueOf = String.valueOf(appContextManager.getUpdateVersionCode());
                        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
                        if (strTryGetDeviceId != null) {
                            str = strTryGetDeviceId;
                        }
                        Intrinsics.checkNotNull(str2);
                        byte[] byteArray = FilesKt__FileReadWriteKt.readBytes(file);
                        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                        try {
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArray);
                            th = null;
                            try {
                                ByteStreamsKt.copyTo$default(byteArrayInputStream, gZIPOutputStream, 0, 2, null);
                                try {
                                    CloseableKt.closeFinally(byteArrayInputStream, null);
                                    CloseableKt.closeFinally(gZIPOutputStream, null);
                                    byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                                    Intrinsics.checkNotNullExpressionValue(byteArray2, "toByteArray(...)");
                                    final String strEncodeToString = Base64.encodeToString(byteArray2, 0);
                                    Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
                                    final String str4 = str;
                                    final String str5 = strSubstring;
                                    RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json"), GsonProtectorUtils.toJson(new GsonBuilder().create(), new Object(str3, str5, appId, strRelease, channel, strValueOf, str4, str2, jCurrentTimeMillis, strEncodeToString) { // from class: X.0imD

                                        @SerializedName("os")
                                        public final String LIZ;

                                        @SerializedName("app_commit_id")
                                        public final String LIZIZ;

                                        @SerializedName(Constants.APP_ID)
                                        public final long LIZJ;

                                        @SerializedName("buildId")
                                        public final String LIZLLL;

                                        @SerializedName("channel")
                                        public final String LJ;

                                        @SerializedName("update_version_code")
                                        public final String LJFF;

                                        @SerializedName("device_id")
                                        public final String LJI;

                                        @SerializedName("date")
                                        public final String LJII;

                                        @SerializedName("timestamp")
                                        public final long LJIIIIZZ;

                                        @SerializedName("file")
                                        public final String LJIIIZ;

                                        {
                                            Intrinsics.checkNotNullParameter(str3, "os");
                                            Intrinsics.checkNotNullParameter(str5, "appCommitId");
                                            Intrinsics.checkNotNullParameter(strRelease, "buildId");
                                            Intrinsics.checkNotNullParameter(channel, "channel");
                                            Intrinsics.checkNotNullParameter(strValueOf, "updateVersionCode");
                                            Intrinsics.checkNotNullParameter(str4, "deviceId");
                                            Intrinsics.checkNotNullParameter(str2, "date");
                                            Intrinsics.checkNotNullParameter(strEncodeToString, "file");
                                            this.LIZ = str3;
                                            this.LIZIZ = str5;
                                            this.LIZJ = appId;
                                            this.LIZLLL = strRelease;
                                            this.LJ = channel;
                                            this.LJFF = strValueOf;
                                            this.LJI = str4;
                                            this.LJII = str2;
                                            this.LJIIIIZZ = jCurrentTimeMillis;
                                            this.LJIIIZ = strEncodeToString;
                                        }
                                    }));
                                    RecordUploadService recordUploadService = C1259710imE.LIZ;
                                    if (recordUploadService != null) {
                                        Intrinsics.checkNotNull(requestBodyCreate);
                                        Call<UploadResponse> callUploadFile = recordUploadService.uploadFile(requestBodyCreate);
                                        if (callUploadFile != null) {
                                            callUploadFile.enqueue(new Callback<UploadResponse>() { // from class: X.0igI
                                                @Override // com.bytedance.retrofit2.Callback
                                                public final void onFailure(Call<UploadResponse> call, Throwable t2) {
                                                    Intrinsics.checkNotNullParameter(call, "call");
                                                    Intrinsics.checkNotNullParameter(t2, "t");
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    AndroidUtils.LIZ.getClass();
                                                    sb2.append(AndroidUtils.LIZ(t2));
                                                    sb2.append('\n');
                                                    sb2.append(call);
                                                    ALog.d("method_discover", StringBuilderCache.release(sb2));
                                                    onFail.invoke(t2);
                                                }

                                                @Override // com.bytedance.retrofit2.Callback
                                                public final void onResponse(Call<UploadResponse> call, SsResponse<UploadResponse> response) {
                                                    Intrinsics.checkNotNullParameter(call, "call");
                                                    Intrinsics.checkNotNullParameter(response, "response");
                                                    ALog.d("method_discover", response.message());
                                                    if (response.isSuccessful()) {
                                                        onSuccess.invoke();
                                                        return;
                                                    }
                                                    Function1<Throwable, Unit> function12 = onFail;
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("service?.uploadFile failed with code ");
                                                    sb2.append(response.code());
                                                    sb2.append(", msg: ");
                                                    sb2.append(response.message());
                                                    function12.invoke(new RuntimeException(StringBuilderCache.release(sb2)));
                                                }
                                            });
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.covode.up.Compressor", "compressByGZIP", "java/lang/Throwable", ProfileManager.VERSION);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        th = th;
                                    }
                                    try {
                                        throw th;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        CloseableKt.closeFinally(gZIPOutputStream, th);
                                        throw th;
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                try {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.covode.up.Compressor", "compressByGZIP", "java/lang/Throwable", ProfileManager.VERSION);
                                    try {
                                        throw th;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        try {
                                            CloseableKt.closeFinally(byteArrayInputStream, th);
                                            throw th;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.covode.up.Compressor", "compressByGZIP", "java/lang/Throwable", ProfileManager.VERSION);
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    th = null;
                                }
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            th = null;
                        }
                    }
                }));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
