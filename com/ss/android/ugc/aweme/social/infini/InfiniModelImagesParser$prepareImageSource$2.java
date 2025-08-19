package com.ss.android.ugc.aweme.social.infini;

import X.C0L7P;
import X.C0L7S;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.DownloadResultParams;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.ugc.aweme.creation.Activity;
import com.ss.ugc.aweme.creation.BizData;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser$prepareImageSource$2", f = "InfiniModelImagesParser.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniModelImagesParser$prepareImageSource$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0L7S $imageWrapper;
    public int label;
    public final /* synthetic */ InfiniModelImagesParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniModelImagesParser$prepareImageSource$2(C0L7S c0l7s, InfiniModelImagesParser infiniModelImagesParser, Continuation<? super InfiniModelImagesParser$prepareImageSource$2> continuation) {
        super(2, continuation);
        this.$imageWrapper = c0l7s;
        this.this$0 = infiniModelImagesParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniModelImagesParser$prepareImageSource$2(this.$imageWrapper, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        int i;
        BizData bizDataLIZ;
        Activity activity;
        String activityVideoType;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (!TextUtils.isEmpty(this.$imageWrapper.LIZJ)) {
                String strHexDigest = Md5Utils.hexDigest(this.$imageWrapper.LIZJ);
                IStoryService iStoryServiceStoryService = IExternalService.Companion.ensureReady().storyService();
                Intrinsics.checkNotNull(strHexDigest);
                String str = this.$imageWrapper.LIZJ;
                C0L7P c0l7p = this.this$0.LIZ.LJIIIZ;
                if (c0l7p != null && (bizDataLIZ = c0l7p.LIZ()) != null && (activity = bizDataLIZ.getActivity()) != null && (activityVideoType = activity.getActivityVideoType()) != null) {
                    i = Integer.parseInt(activityVideoType);
                } else {
                    i = 0;
                }
                this.label = 1;
                obj = IStoryService.DefaultImpls.downloadVideoWithDownloader$default(iStoryServiceStoryService, strHexDigest, str, i, null, null, null, null, this, 120, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        String localPath = ((DownloadResultParams) obj).getLocalPath();
        C0L7S c0l7s = this.$imageWrapper;
        if (localPath == null) {
            localPath = "";
        }
        c0l7s.getClass();
        c0l7s.LIZ = localPath;
        return Unit.INSTANCE;
    }
}
