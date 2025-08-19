package com.ss.android.ugc.aweme.backflow.textcode;

import X.C20670315nm;
import X.C20670515no;
import android.app.Activity;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.share.action.BaseCopyAction;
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
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.backflow.textcode.TextCodeCompactHelper$goShareChannelMainPage$1", f = "TextCodeCompactHelper.kt", i = {0}, l = {93}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class TextCodeCompactHelper$goShareChannelMainPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ String $channelKey;
    public final /* synthetic */ C20670315nm $presenter;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextCodeCompactHelper$goShareChannelMainPage$1(C20670315nm c20670315nm, Activity activity, String str, Continuation<? super TextCodeCompactHelper$goShareChannelMainPage$1> continuation) {
        super(2, continuation);
        this.$presenter = c20670315nm;
        this.$activity = activity;
        this.$channelKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TextCodeCompactHelper$goShareChannelMainPage$1 textCodeCompactHelper$goShareChannelMainPage$1 = new TextCodeCompactHelper$goShareChannelMainPage$1(this.$presenter, this.$activity, this.$channelKey, continuation);
        textCodeCompactHelper$goShareChannelMainPage$1.L$0 = obj;
        return textCodeCompactHelper$goShareChannelMainPage$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.backflow.textcode.TextCodeCompactHelper$goShareChannelMainPage$1$1", f = "TextCodeCompactHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.backflow.textcode.TextCodeCompactHelper$goShareChannelMainPage$1$1, reason: invalid class name */
    /* loaded from: classes38.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ String $channelKey;
        public final /* synthetic */ C20670315nm $presenter;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C20670315nm c20670315nm, Activity activity, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$presenter = c20670315nm;
            this.$activity = activity;
            this.$channelKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$presenter, this.$activity, this.$channelKey, continuation);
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
                if (!TextUtils.isEmpty(this.$presenter.LIZ.LIZLLL)) {
                    BaseCopyAction baseCopyAction = new BaseCopyAction(16, "", false);
                    String strLIZ = this.$presenter.LIZ.LIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "getShareTextWithToken(...)");
                    baseCopyAction.LIZ(this.$activity, strLIZ);
                    C20670515no.LIZ(this.$activity, this.$channelKey, false);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            this.L$0 = coroutineScope;
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(this.$presenter, this.$activity, this.$channelKey, null), 2, null);
        return Unit.INSTANCE;
    }
}
