package com.ss.android.ugc.aweme.view;

import X.C091X;
import X.C1G59;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.external.ui.DownloadResultParams;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.ugc.aweme.EditorInstance;
import com.ss.ugc.aweme.EditorResource;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.view.RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$localPath$1", f = "RemoteResourceDownloadingPage.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$localPath$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ BizDataSchemaCompat $bizData;
    public final /* synthetic */ EditorInstance $editorInstance;
    public final /* synthetic */ C091X $listener;
    public final /* synthetic */ String $uniqueKey;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$localPath$1(String str, EditorInstance editorInstance, BizDataSchemaCompat bizDataSchemaCompat, C091X c091x, Continuation<? super RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$localPath$1> continuation) {
        super(2, continuation);
        this.$uniqueKey = str;
        this.$editorInstance = editorInstance;
        this.$bizData = bizDataSchemaCompat;
        this.$listener = c091x;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$localPath$1(this.$uniqueKey, this.$editorInstance, this.$bizData, this.$listener, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String shootWay;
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
            EditorResource resource = this.$editorInstance.getResource();
            Intrinsics.checkNotNull(resource);
            String url = resource.getUrl();
            Intrinsics.checkNotNull(url);
            BizDataSchemaCompat bizDataSchemaCompat = this.$bizData;
            if (bizDataSchemaCompat == null || (shootWay = bizDataSchemaCompat.getShootWay()) == null) {
                shootWay = "";
            }
            RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$localPath$1$localPath$1 remoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$localPath$1$localPath$1 = new RemoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$localPath$1$localPath$1(this.$listener);
            this.label = 1;
            obj = IStoryService.DefaultImpls.downloadVideoWithDownloader$default(iStoryServiceStoryService, str, url, 0, shootWay, remoteResourceDownloadingPage$Companion$ensureNeedShowLoading$2$2$localPath$1$localPath$1, null, null, this, 96, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String localPath = ((DownloadResultParams) obj).getLocalPath();
        EditorResource resource2 = this.$editorInstance.getResource();
        Intrinsics.checkNotNull(resource2);
        resource2.setUrl(localPath);
        EditorResource resource3 = this.$editorInstance.getResource();
        Intrinsics.checkNotNull(resource3);
        resource3.setLocal(Boxing.boxBoolean(true));
        ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditComposerCompat -> prepare url download end: ");
        sb.append(localPath);
        C1G59.LIZJ(composerScheme, StringBuilderCache.release(sb));
        return localPath;
    }
}
