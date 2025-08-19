package com.ss.android.ugc.aweme.sticker.flash_mob;

import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS1S2121000_17;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListMobHelper$mobOnGatherResult$2", f = "FlashMobRecListMobHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class FlashMobRecListMobHelper$mobOnGatherResult$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IEditDataDelegate $editData;
    public final /* synthetic */ String $flashMobTitleFrom;
    public final /* synthetic */ int $hasFlashMob;
    public final /* synthetic */ String $id;
    public final /* synthetic */ boolean $isFlashMobReading;
    public final /* synthetic */ boolean $isJoinMode;
    public final /* synthetic */ boolean $isTitleMerged;
    public final /* synthetic */ int $selectFriendCount;
    public final /* synthetic */ String $title;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashMobRecListMobHelper$mobOnGatherResult$2(IEditDataDelegate iEditDataDelegate, boolean z, int i, String str, String str2, int i2, String str3, boolean z2, boolean z3, Continuation<? super FlashMobRecListMobHelper$mobOnGatherResult$2> continuation) {
        super(2, continuation);
        this.$editData = iEditDataDelegate;
        this.$isJoinMode = z;
        this.$hasFlashMob = i;
        this.$id = str;
        this.$title = str2;
        this.$selectFriendCount = i2;
        this.$flashMobTitleFrom = str3;
        this.$isTitleMerged = z2;
        this.$isFlashMobReading = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlashMobRecListMobHelper$mobOnGatherResult$2(this.$editData, this.$isJoinMode, this.$hasFlashMob, this.$id, this.$title, this.$selectFriendCount, this.$flashMobTitleFrom, this.$isTitleMerged, this.$isFlashMobReading, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlashMobInfoStruct flashMobInfoStruct;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String contentSource = this.$editData.getMobData().getContentSource();
            String contentType = this.$editData.getMobData().getContentType();
            String creationId = this.$editData.getShortVideoContext().getEditContextModel().getCreationId();
            String shootWay = this.$editData.getShortVideoContext().getEditReportModel().getShootWay();
            int i = !this.$isJoinMode ? 1 : 0;
            int i2 = this.$hasFlashMob;
            String str = this.$id;
            InteractStickerStruct flashMobStruct = this.$editData.getShortVideoContext().getEditReportModel().getFlashMobStruct();
            if (flashMobStruct != null) {
                flashMobInfoStruct = flashMobStruct.flashMobInfo;
            } else {
                flashMobInfoStruct = null;
            }
            FlashMobMobHelper.LIZIZ("flash_mob_status_update", "video_edit_page", contentSource, contentType, creationId, shootWay, "", i, i2, str, flashMobInfoStruct, new ALambdaS1S2121000_17(this.$title, this.$selectFriendCount, this.$editData, this.$flashMobTitleFrom, this.$isTitleMerged, this.$isFlashMobReading, 0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
