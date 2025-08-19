package com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload;

import X.C972220bIX;
import X.InterfaceC972210bIW;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.DirectPictureUploader$doUpload$2", f = "DirectPictureUploader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class DirectPictureUploader$doUpload$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<String> $apiException;
    public final /* synthetic */ SsResponse<DirectPictureUploader.UploadResult> $response;
    public int label;
    public final /* synthetic */ DirectPictureUploader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectPictureUploader$doUpload$2(SsResponse<DirectPictureUploader.UploadResult> ssResponse, DirectPictureUploader directPictureUploader, Ref.ObjectRef<String> objectRef, Continuation<? super DirectPictureUploader$doUpload$2> continuation) {
        super(2, continuation);
        this.$response = ssResponse;
        this.this$0 = directPictureUploader;
        this.$apiException = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DirectPictureUploader$doUpload$2(this.$response, this.this$0, this.$apiException, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        DirectPictureUploader.EncryptImageData encryptImageData;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SsResponse<DirectPictureUploader.UploadResult> ssResponse = this.$response;
            if (ssResponse == null) {
                InterfaceC972210bIW interfaceC972210bIW = this.this$0.LJI;
                if (interfaceC972210bIW != null) {
                    interfaceC972210bIW.LIZIZ(7, 0L, new C972220bIX(null, this.$apiException.element, null, 0L, -50002L, 101));
                }
                InterfaceC972210bIW interfaceC972210bIW2 = this.this$0.LJI;
                if (interfaceC972210bIW2 == null) {
                    return null;
                }
                interfaceC972210bIW2.LIZIZ(0, 0L, null);
                return Unit.INSTANCE;
            }
            if (ssResponse.code() != 200) {
                InterfaceC972210bIW interfaceC972210bIW3 = this.this$0.LJI;
                if (interfaceC972210bIW3 != null) {
                    interfaceC972210bIW3.LIZIZ(7, 0L, new C972220bIX(null, this.$response.message(), null, 0L, this.$response.code(), 101));
                }
                InterfaceC972210bIW interfaceC972210bIW4 = this.this$0.LJI;
                if (interfaceC972210bIW4 == null) {
                    return null;
                }
                interfaceC972210bIW4.LIZIZ(0, 0L, null);
                return Unit.INSTANCE;
            }
            DirectPictureUploader.UploadResult uploadResultBody = this.$response.body();
            if (uploadResultBody != null && (encryptImageData = uploadResultBody.getEncryptImageData()) != null && encryptImageData.isValid()) {
                String oid = encryptImageData.getOid();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("SourceMd5", encryptImageData.getMd5());
                jSONObject.put("SecretKey", encryptImageData.getSkey());
                C972220bIX c972220bIX = new C972220bIX(oid, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), 100L, 0L, 56);
                InterfaceC972210bIW interfaceC972210bIW5 = this.this$0.LJI;
                if (interfaceC972210bIW5 != null) {
                    interfaceC972210bIW5.LIZIZ(6, 0L, c972220bIX);
                }
            } else {
                InterfaceC972210bIW interfaceC972210bIW6 = this.this$0.LJI;
                if (interfaceC972210bIW6 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("body: ");
                    sb.append(this.$response.body());
                    interfaceC972210bIW6.LIZIZ(7, 0L, new C972220bIX(null, StringBuilderCache.release(sb), null, 0L, -50003L, 101));
                }
            }
            InterfaceC972210bIW interfaceC972210bIW7 = this.this$0.LJI;
            if (interfaceC972210bIW7 == null) {
                return null;
            }
            interfaceC972210bIW7.LIZIZ(0, 0L, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
