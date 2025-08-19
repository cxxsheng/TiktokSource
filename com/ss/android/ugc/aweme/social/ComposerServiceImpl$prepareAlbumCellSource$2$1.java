package com.ss.android.ugc.aweme.social;

import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.external.ui.DownloadResultParams;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.album.CustomCellConfig;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl$prepareAlbumCellSource$2$1", f = "ComposerServiceImpl.kt", i = {}, l = {1878}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ComposerServiceImpl$prepareAlbumCellSource$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Unit> $continuation;
    public final /* synthetic */ Creation $creation;
    public final /* synthetic */ CustomCellConfig $customCellConfig;
    public final /* synthetic */ String $uniqueKey;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ComposerServiceImpl$prepareAlbumCellSource$2$1(String str, CustomCellConfig customCellConfig, Creation creation, CancellableContinuation<? super Unit> cancellableContinuation, Continuation<? super ComposerServiceImpl$prepareAlbumCellSource$2$1> continuation) {
        super(2, continuation);
        this.$uniqueKey = str;
        this.$customCellConfig = customCellConfig;
        this.$creation = creation;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComposerServiceImpl$prepareAlbumCellSource$2$1(this.$uniqueKey, this.$customCellConfig, this.$creation, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String shootWay;
        CustomCellConfig customCellConfig;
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
            IStoryService iStoryServiceStoryService = IExternalService.Companion.ensureReady().storyService();
            String str = this.$uniqueKey;
            Intrinsics.checkNotNull(str);
            String customCellImageUrl = this.$customCellConfig.getCustomCellImageUrl();
            Intrinsics.checkNotNull(customCellImageUrl);
            BizData bizData = this.$creation.getBizData();
            if (bizData == null || (shootWay = bizData.getShootWay()) == null) {
                shootWay = "";
            }
            this.label = 1;
            obj = IStoryService.DefaultImpls.downloadVideoWithDownloader$default(iStoryServiceStoryService, str, customCellImageUrl, 0, shootWay, null, null, null, this, 112, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String localPath = ((DownloadResultParams) obj).getLocalPath();
        AlbumComposer album = this.$creation.getAlbum();
        if (album != null && (customCellConfig = album.getCustomCellConfig()) != null) {
            customCellConfig.setCustomCellImageUrl(localPath);
        }
        CancellableContinuation<Unit> cancellableContinuation = this.$continuation;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        cancellableContinuation.resumeWith(unit);
        return unit;
    }
}
