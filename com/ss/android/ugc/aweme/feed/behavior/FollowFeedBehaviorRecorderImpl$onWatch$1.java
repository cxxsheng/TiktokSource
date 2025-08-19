package com.ss.android.ugc.aweme.feed.behavior;

import X.C2077207yB;
import X.C409470Fuo;
import Y.AComparatorS58S0000000_4;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.ss.android.ugc.aweme.feed.play.FollowFeedGlobalUnwatchStateMachine;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.behavior.FollowFeedBehaviorRecorderImpl$onWatch$1", f = "FollowFeedBehaviorRecorderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class FollowFeedBehaviorRecorderImpl$onWatch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C409470Fuo $event;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowFeedBehaviorRecorderImpl$onWatch$1(C409470Fuo c409470Fuo, Continuation<? super FollowFeedBehaviorRecorderImpl$onWatch$1> continuation) {
        super(2, continuation);
        this.$event = c409470Fuo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FollowFeedBehaviorRecorderImpl$onWatch$1(this.$event, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FollowFeedBehaviorRecorderImpl followFeedBehaviorRecorderImpl = FollowFeedBehaviorRecorderImpl.a;
            followFeedBehaviorRecorderImpl.LIZJ().storeBoolean("key_watch_live_once", true);
            FollowFeedGlobalUnwatchStateMachine.FIFOMaxSizeSet fIFOMaxSizeSet = new FollowFeedGlobalUnwatchStateMachine.FIFOMaxSizeSet(30);
            String string = followFeedBehaviorRecorderImpl.LIZJ().getString("key_watch_live_history", "[]");
            AhaUtil.Companion.getClass();
            List mutableList = ArraysKt___ArraysKt.toMutableList((Object[]) Json.INSTANCE.fromJson(string, C2077207yB[].class));
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(mutableList, new AComparatorS58S0000000_4(2));
            C409470Fuo c409470Fuo = this.$event;
            Iterator it = listSortedWith.iterator();
            while (true) {
                str = "";
                if (!it.hasNext()) {
                    break;
                }
                C2077207yB c2077207yB = (C2077207yB) it.next();
                AhaUtil.Companion.getClass();
                if (DateUtils.LJI(c2077207yB.LIZ, c409470Fuo.LIZIZ)) {
                    Set<String> set = c2077207yB.LIZIZ;
                    String str2 = c409470Fuo.LIZ;
                    if (str2 != null) {
                        str = str2;
                    }
                    set.add(str);
                    booleanRef.element = true;
                }
                fIFOMaxSizeSet.add(c2077207yB);
            }
            if (!booleanRef.element) {
                C409470Fuo c409470Fuo2 = this.$event;
                long j = c409470Fuo2.LIZIZ;
                String[] strArr = new String[1];
                String str3 = c409470Fuo2.LIZ;
                if (str3 != null) {
                    str = str3;
                }
                strArr[0] = str;
                fIFOMaxSizeSet.add(new C2077207yB(j, SetsKt__SetsKt.mutableSetOf(strArr)));
            }
            AhaUtil.Companion.getClass();
            String json = Json.INSTANCE.toJson(fIFOMaxSizeSet.toArray());
            if (json == null) {
                return Unit.INSTANCE;
            }
            FollowFeedBehaviorRecorderImpl.a.LIZJ().storeString("key_watch_live_history", json);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
