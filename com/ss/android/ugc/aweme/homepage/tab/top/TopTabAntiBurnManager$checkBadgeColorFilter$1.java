package com.ss.android.ugc.aweme.homepage.tab.top;

import X.C1BNP;
import X.C2332108yC;
import X.C839650Wq0;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.top.TopTabAntiBurnManager$checkBadgeColorFilter$1", f = "TopTabAntiBurnManager.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TopTabAntiBurnManager$checkBadgeColorFilter$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $badgeTypeStr;
    public final /* synthetic */ View $view;
    public int label;
    public final /* synthetic */ C2332108yC this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopTabAntiBurnManager$checkBadgeColorFilter$1(View view, String str, C2332108yC c2332108yC, Continuation<? super TopTabAntiBurnManager$checkBadgeColorFilter$1> continuation) {
        super(2, continuation);
        this.$view = view;
        this.$badgeTypeStr = str;
        this.this$0 = c2332108yC;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TopTabAntiBurnManager$checkBadgeColorFilter$1(this.$view, this.$badgeTypeStr, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.top.TopTabAntiBurnManager$checkBadgeColorFilter$1$2", f = "TopTabAntiBurnManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.homepage.tab.top.TopTabAntiBurnManager$checkBadgeColorFilter$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $badgeTypeStr;
        public int label;
        public final /* synthetic */ C2332108yC this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C2332108yC c2332108yC, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = c2332108yC;
            this.$badgeTypeStr = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$badgeTypeStr, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.LIZ.put(this.$badgeTypeStr, Boxing.boxBoolean(false));
                C1BNP c1bnp = C1BNP.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("view is removed. badgeType:");
                sb.append(this.$badgeTypeStr);
                c1bnp.LIZLLL("TopTabAntiBurnManager", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (this.$view.getVisibility() == 0) {
                Pair pairLIZIZ = C839650Wq0.LIZIZ(this.$view);
                if (pairLIZIZ != null) {
                    String uiType = this.$badgeTypeStr;
                    if (!((Boolean) pairLIZIZ.getFirst()).booleanValue()) {
                        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default((Iterable) pairLIZIZ.getSecond(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                        Intrinsics.checkNotNullParameter(uiType, "uiType");
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("ui_type", uiType);
                        eventMapBuilderNewBuilder.appendParam("change_way", "ColorFilter");
                        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, strJoinToString$default);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("home_top_tab_color_change", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HomeTabColorMobHelper", "com.ss.android.ugc.aweme.homepage.tab.mob.HomeTabColorMobHelper", "mobTopTabContentColorChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                    }
                }
            } else {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$badgeTypeStr, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
