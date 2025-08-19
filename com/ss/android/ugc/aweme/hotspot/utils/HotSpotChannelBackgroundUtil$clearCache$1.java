package com.ss.android.ugc.aweme.hotspot.utils;

import android.net.Uri;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.Lighten;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil$clearCache$1", f = "HotSpotChannelBackgroundUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class HotSpotChannelBackgroundUtil$clearCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public HotSpotChannelBackgroundUtil$clearCache$1(Continuation<? super HotSpotChannelBackgroundUtil$clearCache$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotSpotChannelBackgroundUtil$clearCache$1(continuation);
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
            Keva keva = HotSpotChannelBackgroundUtil.LIZ;
            String string = keva.getString("url", "");
            if (string != null) {
                Lighten.LIZ().LIZLLL(Uri.parse(string));
                Lighten.LIZ().LIZ(Uri.parse(string));
            }
            keva.storeString("url", "");
            keva.storeString("fe_config", "");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
