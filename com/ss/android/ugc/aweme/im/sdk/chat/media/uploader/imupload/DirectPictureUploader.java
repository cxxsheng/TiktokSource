package com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload;

import X.C1744840vOh;
import X.C1744940vOr;
import X.InterfaceC21443718pE;
import X.InterfaceC972210bIW;
import android.database.Cursor;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController$internalBDImageUpload$1;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadConfigV2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes17.dex */
public final class DirectPictureUploader implements InterfaceC21443718pE {
    public final String LIZIZ;
    public final UploadConfigV2 LIZJ;
    public final C1744840vOh LIZLLL;
    public final C1744940vOr LJ;
    public final String LJFF;
    public InterfaceC972210bIW LJI;
    public Job LJII;

    /* loaded from: classes32.dex */
    public interface PictureUploadApi {
        @POST("im/image/upload/")
        Call<UploadResult> upload(@Header("Im-Upload-Authorization") String str, @Body TypedOutput typedOutput, @ExtraInfo Object obj);
    }

    public static int LIZJ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        com.bytedance.helios.statichook.api.ExtraInfo extraInfo = new com.bytedance.helios.statichook.api.ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(830183418);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    @Override // X.InterfaceC21443718pE
    public final void LIZ() {
    }

    public static final class EncryptImageData {

        @SerializedName("md5")
        public final String md5;

        @SerializedName("oid")
        public final String oid;

        @SerializedName("data_size")
        public final Long size;

        @SerializedName("skey")
        public final String skey;

        public final EncryptImageData copy(String str, String str2, String str3, Long l) {
            return new EncryptImageData(str, str2, str3, l);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EncryptImageData)) {
                return false;
            }
            EncryptImageData encryptImageData = (EncryptImageData) obj;
            return Intrinsics.areEqual(this.oid, encryptImageData.oid) && Intrinsics.areEqual(this.skey, encryptImageData.skey) && Intrinsics.areEqual(this.md5, encryptImageData.md5) && Intrinsics.areEqual(this.size, encryptImageData.size);
        }

        public int hashCode() {
            String str = this.oid;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.skey;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.md5;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Long l = this.size;
            return iHashCode3 + (l != null ? l.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EncryptImageData(oid=");
            sb.append(this.oid);
            sb.append(", skey=");
            sb.append(this.skey);
            sb.append(", md5=");
            sb.append(this.md5);
            sb.append(", size=");
            sb.append(this.size);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getMd5() {
            return this.md5;
        }

        public final String getOid() {
            return this.oid;
        }

        public final Long getSize() {
            return this.size;
        }

        public final String getSkey() {
            return this.skey;
        }

        public final boolean isValid() {
            if (this.oid != null && this.skey != null && this.md5 != null && this.size != null) {
                return true;
            }
            return false;
        }

        public EncryptImageData(String str, String str2, String str3, Long l) {
            this.oid = str;
            this.skey = str2;
            this.md5 = str3;
            this.size = l;
        }
    }

    public static final class UploadResult {

        @SerializedName("encrypt_image_data")
        public final EncryptImageData encryptImageData;

        @SerializedName("status_code")
        public final Long statusCode;

        @SerializedName("status_msg")
        public final String statusMsg;

        public final UploadResult copy(Long l, String str, EncryptImageData encryptImageData) {
            return new UploadResult(l, str, encryptImageData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UploadResult)) {
                return false;
            }
            UploadResult uploadResult = (UploadResult) obj;
            return Intrinsics.areEqual(this.statusCode, uploadResult.statusCode) && Intrinsics.areEqual(this.statusMsg, uploadResult.statusMsg) && Intrinsics.areEqual(this.encryptImageData, uploadResult.encryptImageData);
        }

        public int hashCode() {
            Long l = this.statusCode;
            int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
            String str = this.statusMsg;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            EncryptImageData encryptImageData = this.encryptImageData;
            return iHashCode2 + (encryptImageData != null ? encryptImageData.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UploadResult(statusCode=");
            sb.append(this.statusCode);
            sb.append(", statusMsg=");
            sb.append(this.statusMsg);
            sb.append(", encryptImageData=");
            sb.append(this.encryptImageData);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final EncryptImageData getEncryptImageData() {
            return this.encryptImageData;
        }

        public final Long getStatusCode() {
            return this.statusCode;
        }

        public final String getStatusMsg() {
            return this.statusMsg;
        }

        public UploadResult(Long l, String str, EncryptImageData encryptImageData) {
            this.statusCode = l;
            this.statusMsg = str;
            this.encryptImageData = encryptImageData;
        }
    }

    @Override // X.InterfaceC21443718pE
    public final void close() {
        this.LJI = null;
        Job job = this.LJII;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        IMLog.i("DirectPictureUploader", "close");
    }

    @Override // X.InterfaceC21443718pE
    public final void start() {
        this.LJII = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), Dispatchers.getMain(), null, new AnonymousClass1(null), 2, null);
    }

    @Override // X.InterfaceC21443718pE
    public final void LIZIZ(BDUploadController$internalBDImageUpload$1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJI = listener;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setListener: ");
        sb.append(listener);
        IMLog.i("DirectPictureUploader", StringBuilderCache.release(sb));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$start$1", f = "DirectPictureUploader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$start$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = DirectPictureUploader.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$start$1$1", f = "DirectPictureUploader.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$start$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02801 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ MutableSharedFlow<Integer> $progressFlow;
            public int label;
            public final /* synthetic */ DirectPictureUploader this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02801(DirectPictureUploader directPictureUploader, MutableSharedFlow<Integer> mutableSharedFlow, Continuation<? super C02801> continuation) {
                super(2, continuation);
                this.this$0 = directPictureUploader;
                this.$progressFlow = mutableSharedFlow;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02801(this.this$0, this.$progressFlow, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    DirectPictureUploader directPictureUploader = this.this$0;
                    MutableSharedFlow<Integer> mutableSharedFlow = this.$progressFlow;
                    this.label = 1;
                    if (directPictureUploader.LIZLLL(mutableSharedFlow, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$start$1$2", f = "DirectPictureUploader.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$start$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ MutableSharedFlow<Integer> $progressFlow;
            public int label;
            public final /* synthetic */ DirectPictureUploader this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(MutableSharedFlow<Integer> mutableSharedFlow, DirectPictureUploader directPictureUploader, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$progressFlow = mutableSharedFlow;
                this.this$0 = directPictureUploader;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$progressFlow, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(this.$progressFlow);
                    final DirectPictureUploader directPictureUploader = this.this$0;
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.0bIV
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            int iIntValue = ((Number) obj2).intValue();
                            InterfaceC972210bIW interfaceC972210bIW = directPictureUploader.LJI;
                            if (interfaceC972210bIW != null) {
                                long j = iIntValue;
                                interfaceC972210bIW.LIZIZ(1, j, new C972220bIX(null, null, null, j, 0L, BuildConfig.VERSION_CODE));
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C02801(DirectPictureUploader.this, mutableSharedFlowMutableSharedFlow$default, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(mutableSharedFlowMutableSharedFlow$default, DirectPictureUploader.this, null), 3, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[PHI: r3
      0x002b: PHI (r3v5 java.lang.Object) = (r3v4 java.lang.Object), (r3v0 java.lang.Object) binds: [B:27:0x00c0, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(kotlinx.coroutines.flow.MutableSharedFlow<java.lang.Integer> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$doUpload$1
            if (r0 == 0) goto Lc3
            r7 = r14
            com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$doUpload$1 r7 = (com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$doUpload$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lc3
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r3 = r7.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r6 = 3
            r11 = 2
            java.lang.String r10 = "DirectPictureUploader"
            r9 = 1
            r5 = 0
            if (r0 == 0) goto L38
            if (r0 == r9) goto L2c
            if (r0 == r11) goto L72
            if (r0 != r6) goto Lca
            kotlin.ResultKt.throwOnFailure(r3)
        L2b:
            return r3
        L2c:
            java.lang.Object r13 = r7.L$1
            kotlinx.coroutines.flow.MutableSharedFlow r13 = (kotlinx.coroutines.flow.MutableSharedFlow) r13
            java.lang.Object r2 = r7.L$0
            com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader r2 = (com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader) r2
            kotlin.ResultKt.throwOnFailure(r3)
            goto L52
        L38:
            kotlin.ResultKt.throwOnFailure(r3)
            java.lang.String r0 = "doUpload waitForSlot"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r10, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager r1 = com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager.LIZ
            java.lang.String r0 = r12.LJFF
            r7.L$0 = r12
            r7.L$1 = r13
            r7.label = r9
            java.lang.Object r0 = r1.LIZ(r0, r7)
            if (r0 != r8) goto L51
            return r8
        L51:
            r2 = r12
        L52:
            java.lang.String r0 = "doUpload start"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r10, r0)
            kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
            r4.<init>()
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$doUpload$response$1 r0 = new com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$doUpload$response$1
            r0.<init>(r2, r13, r4, r5)
            r7.L$0 = r2
            r7.L$1 = r4
            r7.label = r11
            java.lang.Object r3 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r7)
            if (r3 != r8) goto L7d
            return r8
        L72:
            java.lang.Object r4 = r7.L$1
            kotlin.jvm.internal.Ref$ObjectRef r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4
            java.lang.Object r2 = r7.L$0
            com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader r2 = (com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader) r2
            kotlin.ResultKt.throwOnFailure(r3)
        L7d:
            com.bytedance.retrofit2.SsResponse r3 = (com.bytedance.retrofit2.SsResponse) r3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "doUpload finished, response: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r10, r0)
            com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager r0 = com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager.LIZ
            java.lang.String r1 = r2.LJFF
            java.lang.String r0 = "taskId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlinx.coroutines.Job> r0 = com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager.LIZIZ
            java.lang.Object r0 = r0.remove(r1)
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            if (r0 == 0) goto Lad
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r5, r9, r5)
            kotlinx.coroutines.sync.Semaphore r0 = com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager.LIZJ
            r0.release()
        Lad:
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$doUpload$2 r0 = new com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$doUpload$2
            r0.<init>(r3, r2, r4, r5)
            r7.L$0 = r5
            r7.L$1 = r5
            r7.label = r6
            java.lang.Object r3 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r7)
            if (r3 != r8) goto L2b
            return r8
        Lc3:
            com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$doUpload$1 r7 = new com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$doUpload$1
            r7.<init>(r12, r14)
            goto L12
        Lca:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader.LIZLLL(kotlinx.coroutines.flow.MutableSharedFlow, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public DirectPictureUploader(String filePath, UploadConfigV2 imageConfig, C1744840vOh uploadTypeConfig, C1744940vOr c1744940vOr) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
        Intrinsics.checkNotNullParameter(uploadTypeConfig, "uploadTypeConfig");
        this.LIZIZ = filePath;
        this.LIZJ = imageConfig;
        this.LIZLLL = uploadTypeConfig;
        this.LJ = c1744940vOr;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LJFF = string;
    }
}
