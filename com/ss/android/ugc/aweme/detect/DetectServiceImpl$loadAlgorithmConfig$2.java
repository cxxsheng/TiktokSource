package com.ss.android.ugc.aweme.detect;

import X.C549030LYk;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.BufferedReader;
import java.io.FileReader;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detect.DetectServiceImpl$loadAlgorithmConfig$2", f = "DetectServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DetectServiceImpl$loadAlgorithmConfig$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ C549030LYk $detectConfig;
    public int label;
    public final /* synthetic */ DetectServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetectServiceImpl$loadAlgorithmConfig$2(C549030LYk c549030LYk, DetectServiceImpl detectServiceImpl, Continuation<? super DetectServiceImpl$loadAlgorithmConfig$2> continuation) {
        super(2, continuation);
        this.$detectConfig = c549030LYk;
        this.this$0 = detectServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DetectServiceImpl$loadAlgorithmConfig$2(this.$detectConfig, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$detectConfig.LJFF;
            boolean z2 = false;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            Throwable th = null;
            if (!(!z)) {
                str = null;
            }
            if (str == null) {
                DetectServiceImpl detectServiceImpl = this.this$0;
                String str2 = this.$detectConfig.LJ;
                detectServiceImpl.getClass();
                if (str2 == null || str2.length() == 0) {
                    z2 = true;
                }
                if (z2 || !FileUtils.LIZJ(str2)) {
                    return null;
                }
                BufferedReader bufferedReader = new BufferedReader(new FileReader(str2));
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, null);
                    return text;
                } finally {
                }
            } else {
                return str;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
