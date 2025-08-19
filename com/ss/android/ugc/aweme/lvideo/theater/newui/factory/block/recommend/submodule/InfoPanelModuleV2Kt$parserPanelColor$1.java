package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule;

import X.C09I5;
import X.C09I9;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lvideo.theater.TheaterPageVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.RecommendVideoVHV2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.InfoPanelModuleV2Kt$parserPanelColor$1", f = "InfoPanelModuleV2.kt", i = {}, l = {15}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InfoPanelModuleV2Kt$parserPanelColor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ RecommendVideoVHV2 $this_parserPanelColor;
    public final /* synthetic */ UrlModel $urlModel;
    public final /* synthetic */ TheaterPageVM $viewModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoPanelModuleV2Kt$parserPanelColor$1(TheaterPageVM theaterPageVM, UrlModel urlModel, RecommendVideoVHV2 recommendVideoVHV2, Continuation<? super InfoPanelModuleV2Kt$parserPanelColor$1> continuation) {
        super(2, continuation);
        this.$viewModel = theaterPageVM;
        this.$urlModel = urlModel;
        this.$this_parserPanelColor = recommendVideoVHV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfoPanelModuleV2Kt$parserPanelColor$1(this.$viewModel, this.$urlModel, this.$this_parserPanelColor, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
            TheaterPageVM theaterPageVM = this.$viewModel;
            UrlModel urlModel = this.$urlModel;
            this.label = 1;
            obj = theaterPageVM.Yk1(urlModel, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C09I5 c09i5 = (C09I5) obj;
        if (c09i5 instanceof C09I9) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.$this_parserPanelColor.itemView, R.id._4ct_res_0x7f0ac51a).setBackgroundColor(((Number) ((C09I9) c09i5).LIZIZ).intValue());
        }
        return Unit.INSTANCE;
    }
}
