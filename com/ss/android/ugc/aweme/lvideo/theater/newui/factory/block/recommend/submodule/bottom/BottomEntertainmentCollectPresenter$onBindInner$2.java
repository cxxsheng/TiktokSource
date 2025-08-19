package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom;

import X.C09G0;
import X.C09HI;
import X.C2383509Fm;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.RecommendFeedAwemeModelKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom.BottomEntertainmentCollectPresenter$onBindInner$2", f = "BottomEntertainmentCollectPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class BottomEntertainmentCollectPresenter$onBindInner$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ BottomEntertainmentCollectPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomEntertainmentCollectPresenter$onBindInner$2(BottomEntertainmentCollectPresenter bottomEntertainmentCollectPresenter, Continuation<? super BottomEntertainmentCollectPresenter$onBindInner$2> continuation) {
        super(2, continuation);
        this.this$0 = bottomEntertainmentCollectPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BottomEntertainmentCollectPresenter$onBindInner$2 bottomEntertainmentCollectPresenter$onBindInner$2 = new BottomEntertainmentCollectPresenter$onBindInner$2(this.this$0, continuation);
        bottomEntertainmentCollectPresenter$onBindInner$2.Z$0 = ((Boolean) obj).booleanValue();
        return bottomEntertainmentCollectPresenter$onBindInner$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strValueOf;
        String str;
        String str2;
        Aweme aweme;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.Z$0) {
                BottomEntertainmentCollectPresenter bottomEntertainmentCollectPresenter = this.this$0;
                boolean zLIZIZ = RecommendFeedAwemeModelKt.LIZIZ(bottomEntertainmentCollectPresenter.b);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recommend_favorite_");
                C2383509Fm c2383509Fm = bottomEntertainmentCollectPresenter.b;
                if (c2383509Fm == null || (aweme = c2383509Fm.b) == null || (strValueOf = aweme.getAid()) == null) {
                    strValueOf = String.valueOf(bottomEntertainmentCollectPresenter.hashCode());
                }
                sb.append(strValueOf);
                String strRelease = StringBuilderCache.release(sb);
                C09HI c09hiW = bottomEntertainmentCollectPresenter.W();
                if (c09hiW != null && c09hiW.al1(strRelease)) {
                    C09HI c09hiW2 = bottomEntertainmentCollectPresenter.W();
                    if (c09hiW2 != null) {
                        c09hiW2.bl1(strRelease);
                    }
                    C2383509Fm c2383509Fm2 = bottomEntertainmentCollectPresenter.b;
                    C09HI c09hiW3 = bottomEntertainmentCollectPresenter.W();
                    String str3 = null;
                    if (c09hiW3 != null) {
                        str = c09hiW3.g;
                    } else {
                        str = null;
                    }
                    C09HI c09hiW4 = bottomEntertainmentCollectPresenter.W();
                    if (c09hiW4 != null) {
                        str3 = c09hiW4.h;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    C09G0.LIZLLL(eventMapBuilderNewBuilder, c2383509Fm2, str, str3);
                    if (zLIZIZ) {
                        str2 = "已收藏";
                    } else {
                        str2 = "收藏";
                    }
                    eventMapBuilderNewBuilder.appendParam("button_text", str2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_video_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.mob.RecommendV2Mob", "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.mob.RecommendV2Mob", "mobFavoriteShow", "(Lcom/ss/android/ugc/aweme/lvideo/theater/newui/model/RecommendFeedAwemeModel;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
