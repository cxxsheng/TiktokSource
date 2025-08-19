package com.bytedance.ies.ugc.aweme.interest.album.gallery;

import android.content.Context;
import com.bytedance.ies.ugc.aweme.interest.api.MediaInfo;
import com.bytedance.ies.ugc.aweme.interest.api.PhotoInfo;
import com.bytedance.ies.ugc.aweme.interest.api.UrlStruct;
import com.bytedance.ies.ugc.aweme.interest.utils.ImageDownloadUtil;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.album.gallery.InterestGalleryFragment$onDownloadClick$1", f = "InterestGalleryFragment.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class InterestGalleryFragment$onDownloadClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MediaInfo $mediaInfo;
    public int label;
    public final /* synthetic */ InterestGalleryFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestGalleryFragment$onDownloadClick$1(MediaInfo mediaInfo, InterestGalleryFragment interestGalleryFragment, Continuation<? super InterestGalleryFragment$onDownloadClick$1> continuation) {
        super(2, continuation);
        this.$mediaInfo = mediaInfo;
        this.this$0 = interestGalleryFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InterestGalleryFragment$onDownloadClick$1(this.$mediaInfo, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UrlStruct download;
        List<String> urlList;
        String str;
        Object objLIZJ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objLIZJ = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            PhotoInfo photo = this.$mediaInfo.getPhoto();
            if (photo != null && (download = photo.getDownload()) != null && (urlList = download.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) != null) {
                Context contextRequireContext = this.this$0.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                ImageDownloadUtil imageDownloadUtil = ImageDownloadUtil.LIZ;
                this.label = 1;
                objLIZJ = imageDownloadUtil.LIZJ(contextRequireContext, str, this);
                if (objLIZJ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        InterestGalleryFragment interestGalleryFragment = this.this$0;
        if (Result.m1869exceptionOrNullimpl(objLIZJ) != null) {
            interestGalleryFragment.showToast("下载失败");
        }
        InterestGalleryFragment interestGalleryFragment2 = this.this$0;
        if (Result.m1873isSuccessimpl(objLIZJ)) {
            interestGalleryFragment2.showToast("下载成功，去相册查看");
        }
        return Unit.INSTANCE;
    }
}
