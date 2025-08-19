package com.ss.android.ugc.aweme.modules.relatedList.preload;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.modules.relatedList.preload.RVListPreloadManager$preload$1", f = "RVListPreloadManager.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes36.dex */
public final class RVListPreloadManager$preload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, Object> $extra;
    public final /* synthetic */ Aweme $feedAweme;
    public final /* synthetic */ String $relatedAid;
    public final /* synthetic */ Aweme $relatedAweme;
    public final /* synthetic */ String $scene;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RVListPreloadManager$preload$1(Aweme aweme, Aweme aweme2, Map<String, ? extends Object> map, String str, String str2, Continuation<? super RVListPreloadManager$preload$1> continuation) {
        super(2, continuation);
        this.$relatedAweme = aweme;
        this.$feedAweme = aweme2;
        this.$extra = map;
        this.$scene = str;
        this.$relatedAid = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RVListPreloadManager$preload$1(this.$relatedAweme, this.$feedAweme, this.$extra, this.$scene, this.$relatedAid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1 A[Catch: Exception -> 0x00ee, TryCatch #0 {Exception -> 0x00ee, blocks: (B:51:0x00bd, B:52:0x00c0, B:54:0x00c4, B:56:0x00ca, B:61:0x00d6, B:63:0x00dc, B:65:0x00e6, B:9:0x001b, B:13:0x002a, B:15:0x0032, B:16:0x0034, B:18:0x0043, B:25:0x0052, B:31:0x0064, B:34:0x006d, B:38:0x0078, B:48:0x00b2, B:41:0x00a1, B:44:0x00a9, B:28:0x005b, B:21:0x004a), top: B:70:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bc A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.modules.relatedList.preload.RVListPreloadManager$preload$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
