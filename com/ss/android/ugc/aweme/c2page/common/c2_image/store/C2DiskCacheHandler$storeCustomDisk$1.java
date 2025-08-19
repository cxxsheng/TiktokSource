package com.ss.android.ugc.aweme.c2page.common.c2_image.store;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.c2page.common.c2_image.store.C2DiskCacheHandler$storeCustomDisk$1", f = "C2DiskCacheHandler.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {"ret", "st"}, s = {"L$0", "J$0"})
/* loaded from: classes5.dex */
public final class C2DiskCacheHandler$storeCustomDisk$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C2CustomDiskCacheEvent>, Object> {
    public final /* synthetic */ List<Aweme> $list;
    public final /* synthetic */ String $scene;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2DiskCacheHandler$storeCustomDisk$1(String str, List<? extends Aweme> list, Continuation<? super C2DiskCacheHandler$storeCustomDisk$1> continuation) {
        super(2, continuation);
        this.$scene = str;
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2DiskCacheHandler$storeCustomDisk$1(this.$scene, this.$list, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C2CustomDiskCacheEvent> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(1:(3:5|70|6)(2:9|10))(2:11|(1:13)(7:14|74|15|(7:18|19|(3:27|(1:33)|34)|35|(1:85)(5:80|43|(1:49)|50|86)|81|16)|77|51|(5:53|72|59|65|(2:67|68)(1:69))(2:54|(1:56)(1:57))))|58|72|59|65|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0123, code lost:
    
        r6 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0124, code lost:
    
        r7 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0144 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.common.c2_image.store.C2DiskCacheHandler$storeCustomDisk$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
