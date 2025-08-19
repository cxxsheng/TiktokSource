package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom;

import X.C09G0;
import X.C09HI;
import X.C2383509Fm;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom.BottomAppointBtnPresenter$onBindInner$3", f = "BottomAppointBtnPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class BottomAppointBtnPresenter$onBindInner$3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ BottomAppointBtnPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomAppointBtnPresenter$onBindInner$3(BottomAppointBtnPresenter bottomAppointBtnPresenter, Continuation<? super BottomAppointBtnPresenter$onBindInner$3> continuation) {
        super(2, continuation);
        this.this$0 = bottomAppointBtnPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BottomAppointBtnPresenter$onBindInner$3 bottomAppointBtnPresenter$onBindInner$3 = new BottomAppointBtnPresenter$onBindInner$3(this.this$0, continuation);
        bottomAppointBtnPresenter$onBindInner$3.Z$0 = ((Boolean) obj).booleanValue();
        return bottomAppointBtnPresenter$onBindInner$3;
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
        EntFeedItemType entFeedItemType;
        String strValueOf;
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.Z$0) {
                EntFeedItemType entFeedItemType2 = EntFeedItemType.APPOINT;
                BottomAppointBtnPresenter bottomAppointBtnPresenter = this.this$0;
                C2383509Fm c2383509Fm = bottomAppointBtnPresenter.b;
                String str2 = null;
                if (c2383509Fm != null) {
                    entFeedItemType = c2383509Fm.a;
                } else {
                    entFeedItemType = null;
                }
                if (entFeedItemType2 == entFeedItemType && c2383509Fm != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("recommend_appoint_");
                    Aweme aweme = c2383509Fm.b;
                    if (aweme == null || (strValueOf = aweme.getAid()) == null) {
                        strValueOf = String.valueOf(bottomAppointBtnPresenter.hashCode());
                    }
                    sb.append(strValueOf);
                    String strRelease = StringBuilderCache.release(sb);
                    C09HI c09hiW = bottomAppointBtnPresenter.W();
                    if (c09hiW != null && c09hiW.al1(strRelease)) {
                        C09HI c09hiW2 = bottomAppointBtnPresenter.W();
                        if (c09hiW2 != null) {
                            c09hiW2.bl1(strRelease);
                        }
                        C09HI c09hiW3 = bottomAppointBtnPresenter.W();
                        if (c09hiW3 != null) {
                            str = c09hiW3.g;
                        } else {
                            str = null;
                        }
                        C09HI c09hiW4 = bottomAppointBtnPresenter.W();
                        if (c09hiW4 != null) {
                            str2 = c09hiW4.h;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        C09G0.LIZLLL(eventMapBuilderNewBuilder, c2383509Fm, str, str2);
                        C09G0.LIZJ(eventMapBuilderNewBuilder, c2383509Fm);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("lv_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.mob.RecommendV2Mob", "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.mob.RecommendV2Mob", "mobAppointShow", "(Lcom/ss/android/ugc/aweme/lvideo/theater/newui/model/RecommendFeedAwemeModel;Ljava/lang/String;Ljava/lang/String;)V", "0");
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
