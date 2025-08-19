package com.ss.android.ugc.aweme.sticker.flash_mob;

import X.C2306101F8j;
import X.C409430Fuk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListMobHelper$mobOnBindViewHolder$2", f = "FlashMobRecListMobHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes47.dex */
public final class FlashMobRecListMobHelper$mobOnBindViewHolder$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $hasText;
    public final /* synthetic */ FlashMobRecScene $recScene;
    public final /* synthetic */ C2306101F8j $recommendItem;
    public final /* synthetic */ ShortVideoContext $shortVideoContext;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashMobRecListMobHelper$mobOnBindViewHolder$2(ShortVideoContext shortVideoContext, C2306101F8j c2306101F8j, FlashMobRecScene flashMobRecScene, boolean z, Continuation<? super FlashMobRecListMobHelper$mobOnBindViewHolder$2> continuation) {
        super(2, continuation);
        this.$shortVideoContext = shortVideoContext;
        this.$recommendItem = c2306101F8j;
        this.$recScene = flashMobRecScene;
        this.$hasText = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlashMobRecListMobHelper$mobOnBindViewHolder$2(this.$shortVideoContext, this.$recommendItem, this.$recScene, this.$hasText, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            final EventMapBuilder eventMapBuilderLIZ = FlashMobRecListMobHelper.LIZ(this.$shortVideoContext);
            eventMapBuilderLIZ.appendParam("flash_mob_title", this.$recommendItem.LIZIZ());
            eventMapBuilderLIZ.appendParam("tag_from", this.$recScene.getScene());
            eventMapBuilderLIZ.appendParam("has_title", (String) new C409430Fuk(Boxing.boxBoolean(this.$hasText), ProfileManager.VERSION).LIZ("0"));
            eventMapBuilderLIZ.appendParam("is_use_sug", (String) new C409430Fuk(Boxing.boxBoolean(this.$recommendItem.LIZJ), ProfileManager.VERSION).LIZ("0"));
            eventMapBuilderLIZ.appendParam("flash_mob_type", this.$recommendItem.LIZJ());
            String strLIZ2 = this.$recommendItem.LIZ();
            if (strLIZ2 != null && strLIZ2.length() != 0) {
                strLIZ = this.$recommendItem.LIZ();
            } else {
                strLIZ = "extract_frame_recom";
            }
            eventMapBuilderLIZ.appendParam("title_from", strLIZ);
            CreativeMonitorExperiment.LJII("show_recom_flash_title", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListMobHelper$mobOnBindViewHolder$2.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
                    return Unit.INSTANCE;
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
