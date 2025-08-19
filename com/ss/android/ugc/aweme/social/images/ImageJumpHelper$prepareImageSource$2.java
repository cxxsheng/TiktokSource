package com.ss.android.ugc.aweme.social.images;

import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.DownloadResultParams;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.images.ImageJumpHelper$prepareImageSource$2", f = "ImageJumpHelper.kt", i = {}, l = {344}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImageJumpHelper$prepareImageSource$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InputImageResource $imageResource;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageJumpHelper$prepareImageSource$2(InputImageResource inputImageResource, Continuation<? super ImageJumpHelper$prepareImageSource$2> continuation) {
        super(2, continuation);
        this.$imageResource = inputImageResource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageJumpHelper$prepareImageSource$2(this.$imageResource, continuation);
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
            if (this.$imageResource.getType() == 1) {
                String strHexDigest = Md5Utils.hexDigest(this.$imageResource.getUrl());
                IStoryService iStoryServiceStoryService = IExternalService.Companion.ensureReady().storyService();
                Intrinsics.checkNotNull(strHexDigest);
                String url = this.$imageResource.getUrl();
                Intrinsics.checkNotNull(url);
                this.label = 1;
                obj = IStoryService.DefaultImpls.downloadVideoWithDownloader$default(iStoryServiceStoryService, strHexDigest, url, 0, null, null, null, null, this, 120, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        this.$imageResource.setUrl(((DownloadResultParams) obj).getLocalPath());
        this.$imageResource.setType(0);
        return Unit.INSTANCE;
    }
}
