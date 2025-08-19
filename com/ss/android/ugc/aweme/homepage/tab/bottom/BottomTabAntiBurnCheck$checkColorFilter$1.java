package com.ss.android.ugc.aweme.homepage.tab.bottom;

import O.O;
import X.C2207811BMi;
import X.C2331708y8;
import X.C839650Wq0;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.bottom.BottomTabAntiBurnCheck$checkColorFilter$1", f = "BottomTabAntiBurnCheck.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class BottomTabAntiBurnCheck$checkColorFilter$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $uiType;
    public final /* synthetic */ View $view;
    public int label;
    public final /* synthetic */ C2331708y8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomTabAntiBurnCheck$checkColorFilter$1(View view, String str, C2331708y8 c2331708y8, Continuation<? super BottomTabAntiBurnCheck$checkColorFilter$1> continuation) {
        super(2, continuation);
        this.$view = view;
        this.$uiType = str;
        this.this$0 = c2331708y8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BottomTabAntiBurnCheck$checkColorFilter$1(this.$view, this.$uiType, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.tab.bottom.BottomTabAntiBurnCheck$checkColorFilter$1$2", f = "BottomTabAntiBurnCheck.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.homepage.tab.bottom.BottomTabAntiBurnCheck$checkColorFilter$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $uiType;
        public int label;
        public final /* synthetic */ C2331708y8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(C2331708y8 c2331708y8, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = c2331708y8;
            this.$uiType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$uiType, continuation);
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
                this.this$0.LIZ.put(this.$uiType, Boxing.boxBoolean(false));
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
                    String uiType = this.$uiType;
                    if (!((Boolean) pairLIZIZ.getFirst()).booleanValue()) {
                        String extra = CollectionsKt___CollectionsKt.joinToString$default((Iterable) pairLIZIZ.getSecond(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                        Intrinsics.checkNotNullParameter(uiType, "uiType");
                        Intrinsics.checkNotNullParameter(extra, "extra");
                        C2207811BMi.LIZIZ.LIZLLL("mobColorChange", O.C("Color Changed. uiType:", uiType, "  changeWay:color_filter extra:", extra));
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("ui_type", uiType);
                        eventMapBuilderNewBuilder.appendParam("change_way", "color_filter");
                        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, extra);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("home_bottom_tab_color_change", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HomeTabColorMobHelper", "com.ss.android.ugc.aweme.homepage.tab.mob.HomeTabColorMobHelper", "mobBottomTabContentColorChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
                    }
                }
            } else {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$uiType, null);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
