package com.ss.android.ugc.gamora.editor.sticker.panel.ui;

import X.C1378960lsZ;
import com.GlobalProxyLancet;
import com.ss.android.ugc.gamora.editor.sticker.panel.InfoStickerPanelMobKt$mobPanelLoad$$inlined$mobOpti$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.sticker.panel.ui.InfoStickerRecyclerViewContainer$createLoadMoreListener$1$onLoadImageSuccess$1$1", f = "InfoStickerRecyclerViewContainer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InfoStickerRecyclerViewContainer$createLoadMoreListener$1$onLoadImageSuccess$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1378960lsZ $panelLoadInfo;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoStickerRecyclerViewContainer$createLoadMoreListener$1$onLoadImageSuccess$1$1(C1378960lsZ c1378960lsZ, Continuation<? super InfoStickerRecyclerViewContainer$createLoadMoreListener$1$onLoadImageSuccess$1$1> continuation) {
        super(2, continuation);
        this.$panelLoadInfo = c1378960lsZ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfoStickerRecyclerViewContainer$createLoadMoreListener$1$onLoadImageSuccess$1$1(this.$panelLoadInfo, continuation);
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
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new InfoStickerPanelMobKt$mobPanelLoad$$inlined$mobOpti$1(null, "sticker_panel_load_duration", this.$panelLoadInfo), 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
