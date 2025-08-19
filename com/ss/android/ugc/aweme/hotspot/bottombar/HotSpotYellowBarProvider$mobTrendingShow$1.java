package com.ss.android.ugc.aweme.hotspot.bottombar;

import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.bottombar.HotSpotYellowBarProvider$mobTrendingShow$1", f = "HotSpotYellowBarProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes22.dex */
public final class HotSpotYellowBarProvider$mobTrendingShow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ BottomBarInfo $barInfo;
    public final /* synthetic */ String $eventName;
    public final /* synthetic */ boolean $isClick;
    public final /* synthetic */ VideoItemParams $videoItemParams;
    public int label;
    public final /* synthetic */ HotSpotYellowBarProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotYellowBarProvider$mobTrendingShow$1(VideoItemParams videoItemParams, HotSpotYellowBarProvider hotSpotYellowBarProvider, BottomBarInfo bottomBarInfo, String str, boolean z, Continuation<? super HotSpotYellowBarProvider$mobTrendingShow$1> continuation) {
        super(2, continuation);
        this.$videoItemParams = videoItemParams;
        this.this$0 = hotSpotYellowBarProvider;
        this.$barInfo = bottomBarInfo;
        this.$eventName = str;
        this.$isClick = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotSpotYellowBarProvider$mobTrendingShow$1(this.$videoItemParams, this.this$0, this.$barInfo, this.$eventName, this.$isClick, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01ca  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.bottombar.HotSpotYellowBarProvider$mobTrendingShow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
