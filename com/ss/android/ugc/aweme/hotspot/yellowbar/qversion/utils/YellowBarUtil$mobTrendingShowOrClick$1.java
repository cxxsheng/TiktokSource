package com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.utils;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.utils.YellowBarUtil$mobTrendingShowOrClick$1", f = "YellowBarUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes22.dex */
public final class YellowBarUtil$mobTrendingShowOrClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, Object> $extra;
    public final /* synthetic */ HotListStruct $hotListStruct;
    public final /* synthetic */ boolean $isClick;
    public final /* synthetic */ VideoItemParams $videoItemParams;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YellowBarUtil$mobTrendingShowOrClick$1(VideoItemParams videoItemParams, HotListStruct hotListStruct, boolean z, Map<String, Object> map, Continuation<? super YellowBarUtil$mobTrendingShowOrClick$1> continuation) {
        super(2, continuation);
        this.$videoItemParams = videoItemParams;
        this.$hotListStruct = hotListStruct;
        this.$isClick = z;
        this.$extra = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new YellowBarUtil$mobTrendingShowOrClick$1(this.$videoItemParams, this.$hotListStruct, this.$isClick, this.$extra, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01d7  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.utils.YellowBarUtil$mobTrendingShowOrClick$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
