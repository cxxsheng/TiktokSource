package com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectViewModel$2$1", f = "FavoriteGenericEffectViewModel.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class FavoriteGenericEffectViewModel$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LiveDataWrapper<?> $wrapper;
    public int label;
    public final /* synthetic */ FavoriteGenericEffectViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FavoriteGenericEffectViewModel$2$1(FavoriteGenericEffectViewModel favoriteGenericEffectViewModel, LiveDataWrapper<?> liveDataWrapper, Continuation<? super FavoriteGenericEffectViewModel$2$1> continuation) {
        super(2, continuation);
        this.this$0 = favoriteGenericEffectViewModel;
        this.$wrapper = liveDataWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FavoriteGenericEffectViewModel$2$1(this.this$0, this.$wrapper, continuation);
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            FavoriteGenericEffectViewModel$2$1$panelWrapper$1 favoriteGenericEffectViewModel$2$1$panelWrapper$1 = new FavoriteGenericEffectViewModel$2$1$panelWrapper$1(this.$wrapper, this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, favoriteGenericEffectViewModel$2$1$panelWrapper$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        LiveDataWrapper<List<GenericEffectPanelModel>> liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper == null) {
            return Unit.INSTANCE;
        }
        this.this$0.Yk1("收藏", liveDataWrapper);
        return Unit.INSTANCE;
    }
}
