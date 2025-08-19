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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.core.TransDataExtKt$writeMsgData$3", f = "TransDataExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class TransDataExtKt$writeMsgData$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ OutputStream $this_writeMsgData;
    public final /* synthetic */ String $transUri;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransDataExtKt$writeMsgData$3(String str, OutputStream outputStream, Continuation<? super TransDataExtKt$writeMsgData$3> continuation) {
        super(2, continuation);
        this.$transUri = str;
        this.$this_writeMsgData = outputStream;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransDataExtKt$writeMsgData$3(this.$transUri, this.$this_writeMsgData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String json = GsonProtectorUtils.toJson(C765970TuS.LIZIZ(), new C1382590lyQ(this.$transUri, 0L, 0, 1));
            Intrinsics.checkNotNull(json);
            byte[] bytes = json.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            C1383070lzC.LIZJ(this.$this_writeMsgData, bytes.length);
            this.$this_writeMsgData.write(bytes);
            this.$this_writeMsgData.flush();
            InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("writeMsgData , Header : ");
            sb.append(json);
            interfaceC1382700lybLIZJ.d(StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
