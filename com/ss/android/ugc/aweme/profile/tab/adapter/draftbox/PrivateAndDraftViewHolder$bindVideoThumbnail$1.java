package com.ss.android.ugc.aweme.profile.tab.adapter.draftbox;

import android.graphics.Bitmap;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.PrivateAndDraftViewHolder$bindVideoThumbnail$1", f = "PrivateAndDraftViewHolder.kt", i = {}, l = {493}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PrivateAndDraftViewHolder$bindVideoThumbnail$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ SmartImageView $draftCover;
    public final /* synthetic */ IAVDraftService $draftService;
    public int label;
    public final /* synthetic */ PrivateAndDraftViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivateAndDraftViewHolder$bindVideoThumbnail$1(PrivateAndDraftViewHolder privateAndDraftViewHolder, SmartImageView smartImageView, AwemeDraft awemeDraft, IAVDraftService iAVDraftService, Continuation<? super PrivateAndDraftViewHolder$bindVideoThumbnail$1> continuation) {
        super(2, continuation);
        this.this$0 = privateAndDraftViewHolder;
        this.$draftCover = smartImageView;
        this.$draft = awemeDraft;
        this.$draftService = iAVDraftService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PrivateAndDraftViewHolder$bindVideoThumbnail$1(this.this$0, this.$draftCover, this.$draft, this.$draftService, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IAVDraftService iAVDraftServiceDraftService;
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
            PrivateAndDraftViewHolder$bindVideoThumbnail$1$cover$1 privateAndDraftViewHolder$bindVideoThumbnail$1$cover$1 = new PrivateAndDraftViewHolder$bindVideoThumbnail$1$cover$1(this.$draftService, this.$draft, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, privateAndDraftViewHolder$bindVideoThumbnail$1$cover$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) obj;
        if (str != null) {
            Integer num = this.this$0.k;
            int iHashCode = str.hashCode();
            if (num != null && num.intValue() == iHashCode) {
                return Unit.INSTANCE;
            }
            FrescoHelper.LJIIIZ(this.$draftCover, Uri.fromFile(new File(str)).toString(), ((Number) this.this$0.f11844m.getValue()).intValue(), (((Number) this.this$0.f11844m.getValue()).intValue() * 4) / 3);
            this.this$0.k = Boxing.boxInt(str.hashCode());
        } else {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAVDraftServiceDraftService = orNull.draftService()) != null) {
                AwemeDraft awemeDraft = this.$draft;
                final SmartImageView smartImageView = this.$draftCover;
                final PrivateAndDraftViewHolder privateAndDraftViewHolder = this.this$0;
                iAVDraftServiceDraftService.loadAwemeDraftThumbCover(awemeDraft, new IEffectService.OnVideoCoverCallback() { // from class: X.0GEX
                    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService.OnVideoCoverCallback
                    public final void onGetVideoCoverFailed(int i2) {
                        SmartImageView smartImageView2 = smartImageView;
                        if (smartImageView2 != null) {
                            smartImageView2.setImageResource(R.color.__res_0x7f060260);
                        }
                        privateAndDraftViewHolder.k = null;
                    }

                    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService.OnVideoCoverCallback
                    public final void onGetVideoCoverSuccess(Bitmap bitmap) {
                        SmartImageView smartImageView2;
                        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                        if (!bitmap.isRecycled() && (smartImageView2 = smartImageView) != null) {
                            smartImageView2.setImageBitmap(bitmap);
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }
}
