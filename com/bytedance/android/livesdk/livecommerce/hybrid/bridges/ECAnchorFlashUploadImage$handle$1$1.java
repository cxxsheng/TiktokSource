package com.bytedance.android.livesdk.livecommerce.hybrid.bridges;

import X.C0E48;
import X.C0OY9;
import X.C0OYD;
import X.InterfaceC19884712kM;
import Y.AConsumerS95S0100000_7;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.ec.adapter.api.model.network.multipart.DigestUtil;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.utils.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

@DebugMetadata(c = "com.bytedance.android.livesdk.livecommerce.hybrid.bridges.ECAnchorFlashUploadImage$handle$1$1", f = "ECAnchorFlashUploadImage.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class ECAnchorFlashUploadImage$handle$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $base64Str;
    public final /* synthetic */ ECBaseBridgeMethod.IReturn $iReturn;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAnchorFlashUploadImage$handle$1$1(String str, ECBaseBridgeMethod.IReturn iReturn, Continuation<? super ECAnchorFlashUploadImage$handle$1$1> continuation) {
        super(2, continuation);
        this.$base64Str = str;
        this.$iReturn = iReturn;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECAnchorFlashUploadImage$handle$1$1(this.$base64Str, this.$iReturn, continuation);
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
            String str = this.$base64Str;
            this.label = 1;
            obj = FileUtils.LIZ(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        final byte[] bArr = (byte[]) obj;
        if (bArr != null && bArr.length > 0) {
            String str2 = C0OY9.LIZ;
            final String strLIZ = C0OY9.LIZ(C0OYD.LJJIFFI);
            C0OY9.LIZIZ(strLIZ, new InterfaceC19884712kM<C0E48>() { // from class: X.12kZ
                @Override // X.InterfaceC19884712kM
                public final C21386718g2<C0E48> execute() {
                    TransmitHandler transmitHandler = C0OP7.LIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    StringBuilder sb = StringBuilderCache.get();
                    String str3 = C0OY9.LIZ;
                    sb.append(str3);
                    sb.append("data");
                    sb.append("file");
                    sb.append("ts");
                    sb.append(jCurrentTimeMillis);
                    sb.append(str3);
                    String strMd5Hex = DigestUtil.md5Hex(StringBuilderCache.release(sb).getBytes());
                    FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                    filterNullArrayList.add(C19884912kO.LIZ("ts", String.valueOf(jCurrentTimeMillis)));
                    filterNullArrayList.add(C19884912kO.LIZ("sign", strMd5Hex));
                    Map<String, String> mapLIZ = C19884412kJ.LIZ(filterNullArrayList);
                    String url = strLIZ;
                    byte[] content = bArr;
                    C0OYE.LIZ(url, filterNullArrayList);
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(content, "content");
                    return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C19884012kF.LIZ(url, filterNullArrayList, true, MultipartBody.Part.createFormData("data", "file", RequestBody.create(MediaType.parse("multipart/form-data"), content))), C0E48.class), mapLIZ, null);
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this.$iReturn, 54), 13), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(44), 13));
        } else {
            ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ECAnchorFlashUploadImage"), "byteArray is empty", null, 2, null);
        }
        return Unit.INSTANCE;
    }
}
