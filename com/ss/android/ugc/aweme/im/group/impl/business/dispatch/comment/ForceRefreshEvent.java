package com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment;

import X.C1830460xcn;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes54.dex */
public final class ForceRefreshEvent {
    public final MutableSharedFlow<String> LIZ;

    public ForceRefreshEvent(MutableSharedFlow<String> refresh) {
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        this.LIZ = refresh;
    }

    @Subscribe
    public final void onRefreshEvent(final C1830460xcn c1830460xcn) {
        String str;
        String str2 = null;
        if (c1830460xcn != null) {
            str = c1830460xcn.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, RefreshFrom.CREATE_GROUP.getValue())) {
            if (c1830460xcn != null) {
                str2 = c1830460xcn.LIZ;
            }
            if (!Intrinsics.areEqual(str2, RefreshFrom.SOCIAL_TO_PUBLIC.getValue())) {
                return;
            }
        }
        FamiliarFeedCommonExtensionsKt.LIZJ(new Runnable() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.ForceRefreshEvent.onRefreshEvent.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C02791(ForceRefreshEvent.this, c1830460xcn, null), 3, null);
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.ForceRefreshEvent$onRefreshEvent$1$1", f = "ForceRefreshEvent.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.ss.android.ugc.aweme.im.group.impl.business.dispatch.comment.ForceRefreshEvent$onRefreshEvent$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C02791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ C1830460xcn $event;
                public int label;
                public final /* synthetic */ ForceRefreshEvent this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02791(ForceRefreshEvent forceRefreshEvent, C1830460xcn c1830460xcn, Continuation<? super C02791> continuation) {
                    super(2, continuation);
                    this.this$0 = forceRefreshEvent;
                    this.$event = c1830460xcn;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C02791(this.this$0, this.$event, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                        MutableSharedFlow<String> mutableSharedFlow = this.this$0.LIZ;
                        String str = this.$event.LIZ;
                        this.label = 1;
                        if (mutableSharedFlow.emit(str, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
            }
        }, 1000L);
    }
}
