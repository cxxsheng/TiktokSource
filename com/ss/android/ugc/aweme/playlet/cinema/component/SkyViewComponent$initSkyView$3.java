package com.ss.android.ugc.aweme.playlet.cinema.component;

import X.C1297240jkl;
import X.C1297660jlR;
import X.C1B1F;
import android.widget.FrameLayout;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.cinema.component.SkyViewComponent$initSkyView$3", f = "SkyViewComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class SkyViewComponent$initSkyView$3 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C1B1F this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyViewComponent$initSkyView$3(C1B1F c1b1f, Continuation<? super SkyViewComponent$initSkyView$3> continuation) {
        super(2, continuation);
        this.this$0 = c1b1f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SkyViewComponent$initSkyView$3 skyViewComponent$initSkyView$3 = new SkyViewComponent$initSkyView$3(this.this$0, continuation);
        skyViewComponent$initSkyView$3.L$0 = obj;
        return skyViewComponent$initSkyView$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            if (StringExtKt.isNotNullOrEmpty(str)) {
                C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ(this.this$0.a.getPageName());
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c1297660jlRLIZIZ.LJII == 0) {
                    c1297660jlRLIZIZ.LJII = jCurrentTimeMillis;
                }
                FrameLayout frameLayout = this.this$0.c;
                if (frameLayout != null) {
                    ViewExtensionsKt.LJIIIIZZ(frameLayout);
                }
                this.this$0.LIZIZ().f.postValue(str);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
