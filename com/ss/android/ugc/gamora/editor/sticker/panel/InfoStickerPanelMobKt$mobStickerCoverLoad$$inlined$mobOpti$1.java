package com.ss.android.ugc.gamora.editor.sticker.panel;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.sticker.panel.InfoStickerPanelMobKt$mobStickerCoverLoad$$inlined$mobOpti$1", f = "InfoStickerPanelMob.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InfoStickerPanelMobKt$mobStickerCoverLoad$$inlined$mobOpti$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Long $duration$inlined;
    public final /* synthetic */ String $errorMsg$inlined;
    public final /* synthetic */ boolean $state$inlined;
    public final /* synthetic */ String $url$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoStickerPanelMobKt$mobStickerCoverLoad$$inlined$mobOpti$1(Continuation continuation, boolean z, String str, Long l, String str2) {
        super(2, continuation);
        this.$state$inlined = z;
        this.$url$inlined = str;
        this.$duration$inlined = l;
        this.$errorMsg$inlined = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfoStickerPanelMobKt$mobStickerCoverLoad$$inlined$mobOpti$1(continuation, this.$state$inlined, this.$url$inlined, this.$duration$inlined, this.$errorMsg$inlined);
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
            final boolean z = this.$state$inlined;
            final String str = this.$url$inlined;
            final Long l = this.$duration$inlined;
            final String str2 = this.$errorMsg$inlined;
            CreativeMonitorExperiment.LJII("sticker_cover_load_finish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.sticker.panel.InfoStickerPanelMobKt$mobStickerCoverLoad$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    long jLongValue;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam("success", Boolean.valueOf(z));
                    creativeMobEvent.appendParam("download_url", str);
                    Long l2 = l;
                    if (l2 != null) {
                        jLongValue = l2.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    creativeMobEvent.appendParam("duration", jLongValue);
                    creativeMobEvent.appendParam("error_msg", str2);
                    return Unit.INSTANCE;
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
