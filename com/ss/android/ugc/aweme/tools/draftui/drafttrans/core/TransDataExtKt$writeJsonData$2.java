package com.ss.android.ugc.aweme.tools.draftui.drafttrans.core;

import X.C1382590lyQ;
import X.C1383070lzC;
import X.C765970TuS;
import X.InterfaceC1382700lyb;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.core.TransDataExtKt$writeJsonData$2", f = "TransDataExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class TransDataExtKt$writeJsonData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $bodyJsonString;
    public final /* synthetic */ OutputStream $this_writeJsonData;
    public final /* synthetic */ String $transUri;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransDataExtKt$writeJsonData$2(String str, String str2, OutputStream outputStream, Continuation<? super TransDataExtKt$writeJsonData$2> continuation) {
        super(2, continuation);
        this.$bodyJsonString = str;
        this.$transUri = str2;
        this.$this_writeJsonData = outputStream;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransDataExtKt$writeJsonData$2(this.$bodyJsonString, this.$transUri, this.$this_writeJsonData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        boolean z;
        byte[] bytes;
        C1382590lyQ c1382590lyQ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$bodyJsonString;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                c1382590lyQ = new C1382590lyQ(this.$transUri, 0L, 1, 1);
                bytes = null;
            } else {
                bytes = this.$bodyJsonString.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                c1382590lyQ = new C1382590lyQ(this.$transUri, bytes.length, 1, 1);
            }
            String json = GsonProtectorUtils.toJson(C765970TuS.LIZIZ(), c1382590lyQ);
            Intrinsics.checkNotNull(json);
            byte[] bytes2 = json.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            C1383070lzC.LIZJ(this.$this_writeJsonData, bytes2.length);
            this.$this_writeJsonData.write(bytes2);
            if (bytes != null) {
                this.$this_writeJsonData.write(bytes);
            }
            this.$this_writeJsonData.flush();
            InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("writeJsonData , Header : ");
            sb.append(json);
            sb.append(" , Body : ");
            sb.append(this.$bodyJsonString);
            interfaceC1382700lybLIZJ.d(StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
