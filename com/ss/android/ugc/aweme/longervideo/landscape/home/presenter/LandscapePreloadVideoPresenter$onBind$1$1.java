package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter;

import X.C09F8;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.LandscapePreloadVideoPresenter$onBind$1$1", f = "LandscapePreloadVideoPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LandscapePreloadVideoPresenter$onBind$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<LandscapeFeedItem> $it;
    public int label;
    public final /* synthetic */ C09F8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapePreloadVideoPresenter$onBind$1$1(C09F8 c09f8, List<LandscapeFeedItem> list, Continuation<? super LandscapePreloadVideoPresenter$onBind$1$1> continuation) {
        super(2, continuation);
        this.this$0 = c09f8;
        this.$it = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LandscapePreloadVideoPresenter$onBind$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073 A[Catch: all -> 0x00e7, TryCatch #0 {, blocks: (B:6:0x0011, B:7:0x0026, B:9:0x002c, B:11:0x0034, B:12:0x0037, B:14:0x003f, B:16:0x0048, B:18:0x0052, B:19:0x0056, B:21:0x005c, B:22:0x0060, B:24:0x0066, B:29:0x007d, B:31:0x0084, B:34:0x008d, B:36:0x0095, B:38:0x0099, B:40:0x00ab, B:41:0x00af, B:47:0x00bd, B:49:0x00c1, B:44:0x00b7, B:46:0x00bb, B:27:0x0073, B:52:0x00c9, B:54:0x00d3, B:60:0x00de), top: B:69:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007d A[Catch: all -> 0x00e7, TryCatch #0 {, blocks: (B:6:0x0011, B:7:0x0026, B:9:0x002c, B:11:0x0034, B:12:0x0037, B:14:0x003f, B:16:0x0048, B:18:0x0052, B:19:0x0056, B:21:0x005c, B:22:0x0060, B:24:0x0066, B:29:0x007d, B:31:0x0084, B:34:0x008d, B:36:0x0095, B:38:0x0099, B:40:0x00ab, B:41:0x00af, B:47:0x00bd, B:49:0x00c1, B:44:0x00b7, B:46:0x00bb, B:27:0x0073, B:52:0x00c9, B:54:0x00d3, B:60:0x00de), top: B:69:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c6 A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.LandscapePreloadVideoPresenter$onBind$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
