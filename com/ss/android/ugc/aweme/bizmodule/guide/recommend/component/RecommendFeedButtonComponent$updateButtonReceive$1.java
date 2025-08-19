package com.ss.android.ugc.aweme.bizmodule.guide.recommend.component;

import X.C1002310c54;
import X.C20191113sg;
import android.util.LruCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.JumpTabInfoStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.guide.recommend.component.RecommendFeedButtonComponent$updateButtonReceive$1", f = "RecommendFeedButtonComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class RecommendFeedButtonComponent$updateButtonReceive$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ArrayList<Aweme> $copyList;
    public final /* synthetic */ long $currentTime;
    public int label;
    public final /* synthetic */ RecommendFeedButtonComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFeedButtonComponent$updateButtonReceive$1(ArrayList<Aweme> arrayList, RecommendFeedButtonComponent recommendFeedButtonComponent, long j, Continuation<? super RecommendFeedButtonComponent$updateButtonReceive$1> continuation) {
        super(2, continuation);
        this.$copyList = arrayList;
        this.this$0 = recommendFeedButtonComponent;
        this.$currentTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendFeedButtonComponent$updateButtonReceive$1(this.$copyList, this.this$0, this.$currentTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String aid;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList<Aweme> arrayList = this.$copyList;
            RecommendFeedButtonComponent recommendFeedButtonComponent = this.this$0;
            long j = this.$currentTime;
            Iterator<Aweme> it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme next = it.next();
                if (C20191113sg.LJ(next) && (aid = next.getAid()) != null) {
                    ((LruCache) recommendFeedButtonComponent.k.getValue()).put(aid, Boxing.boxLong(j));
                    List<JumpTabInfoStruct> list = next.jumpTabInfoList;
                    if (list != null) {
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            String str = ((JumpTabInfoStruct) it2.next()).id;
                            if (str != null) {
                                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                                eventMapBuilder.appendParam("tab_id", str);
                                eventMapBuilder.appendParam("aweme_id", aid);
                                Map<String, String> mapBuilder = eventMapBuilder.builder();
                                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                                C1002310c54.LIZJ("guide_fresh_button_request_recv", mapBuilder);
                            }
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
