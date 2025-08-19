package com.ss.android.ugc.aweme.sticker.flash_mob;

import X.C2306101F8j;
import X.C409430Fuk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListMobHelper$mobOnBindViewHolder$1", f = "FlashMobRecListMobHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class FlashMobRecListMobHelper$mobOnBindViewHolder$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IEditDataDelegate $editData;
    public final /* synthetic */ boolean $hasText;
    public final /* synthetic */ FlashMobRecScene $recScene;
    public final /* synthetic */ C2306101F8j $recommendItem;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashMobRecListMobHelper$mobOnBindViewHolder$1(IEditDataDelegate iEditDataDelegate, C2306101F8j c2306101F8j, FlashMobRecScene flashMobRecScene, boolean z, Continuation<? super FlashMobRecListMobHelper$mobOnBindViewHolder$1> continuation) {
        super(2, continuation);
        this.$editData = iEditDataDelegate;
        this.$recommendItem = c2306101F8j;
        this.$recScene = flashMobRecScene;
        this.$hasText = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlashMobRecListMobHelper$mobOnBindViewHolder$1(this.$editData, this.$recommendItem, this.$recScene, this.$hasText, continuation);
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
            final IEditDataDelegate iEditDataDelegate = this.$editData;
            final C2306101F8j c2306101F8j = this.$recommendItem;
            final FlashMobRecScene flashMobRecScene = this.$recScene;
            final boolean z = this.$hasText;
            CreativeMonitorExperiment.LJII("show_recom_flash_title", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListMobHelper$mobOnBindViewHolder$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                    String strLIZ;
                    EventMapBuilder creativeMobEvent = eventMapBuilder;
                    Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                    EventMapBuilder eventMapBuilderLIZIZ = FlashMobRecListMobHelper.LIZIZ(iEditDataDelegate);
                    eventMapBuilderLIZIZ.appendParam("flash_mob_title", c2306101F8j.LIZIZ());
                    eventMapBuilderLIZIZ.appendParam("tag_from", flashMobRecScene.getScene());
                    eventMapBuilderLIZIZ.appendParam("has_title", (String) new C409430Fuk(Boolean.valueOf(z), ProfileManager.VERSION).LIZ("0"));
                    eventMapBuilderLIZIZ.appendParam("is_use_sug", (String) new C409430Fuk(Boolean.valueOf(c2306101F8j.LIZJ), ProfileManager.VERSION).LIZ("0"));
                    String strLIZ2 = c2306101F8j.LIZ();
                    if (strLIZ2 != null && strLIZ2.length() != 0) {
                        strLIZ = c2306101F8j.LIZ();
                    } else {
                        strLIZ = "extract_frame_recom";
                    }
                    eventMapBuilderLIZIZ.appendParam("title_from", strLIZ);
                    creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
                    creativeMobEvent.appendParam("flash_mob_type", c2306101F8j.LIZJ());
                    return Unit.INSTANCE;
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
