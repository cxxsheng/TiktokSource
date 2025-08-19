package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C0KN6;
import X.C520400KMh;
import X.InterfaceC520450KMm;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerCompat;
import com.ss.android.ugc.aweme.services.external.ability.PoiAvMusicHolder;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS34S2100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiPublishCommentPostMethod$silentPublish$1", f = "XPoiPublishCommentPostMethod.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class XPoiPublishCommentPostMethod$silentPublish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CompletionBlock<C0KN6> $callback;
    public final /* synthetic */ String $challengeName;
    public final /* synthetic */ String $containerId;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ InterfaceC520450KMm $params;
    public final /* synthetic */ AVPublishInfo $publishInfo;
    public int label;
    public final /* synthetic */ XPoiPublishCommentPostMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPoiPublishCommentPostMethod$silentPublish$1(InterfaceC520450KMm interfaceC520450KMm, Context context, String str, CompletionBlock<C0KN6> completionBlock, AVPublishInfo aVPublishInfo, String str2, XPoiPublishCommentPostMethod xPoiPublishCommentPostMethod, Continuation<? super XPoiPublishCommentPostMethod$silentPublish$1> continuation) {
        super(2, continuation);
        this.$params = interfaceC520450KMm;
        this.$context = context;
        this.$containerId = str;
        this.$callback = completionBlock;
        this.$publishInfo = aVPublishInfo;
        this.$challengeName = str2;
        this.this$0 = xPoiPublishCommentPostMethod;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XPoiPublishCommentPostMethod$silentPublish$1(this.$params, this.$context, this.$containerId, this.$callback, this.$publishInfo, this.$challengeName, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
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
            Object obj2 = this.$params.getLogParams().get("enter_from");
            if (obj2 instanceof String) {
                str = (String) obj2;
            } else {
                str = null;
            }
            Object obj3 = this.$params.getLogParams().get("comment_shoot_way");
            if (obj3 instanceof String) {
                str2 = (String) obj3;
            } else {
                str2 = null;
            }
            PoiAvMusicHolder poiAvMusicHolder = PoiAvMusicHolder.INSTANCE;
            AVMusic avMusic = poiAvMusicHolder.getAvMusic();
            poiAvMusicHolder.setAvMusic(null);
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            Context context = this.$context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            EditComposerCompat editComposerCompatEditor = CreationDslKt.editor(new ALambdaS235S0300000_12(this.$params, this.$publishInfo, avMusic, 53));
            PublishComposerCompat publishComposerCompatPublish = CreationDslKt.publish(new ALambdaS137S1100000_12(this.$params, this.$challengeName, 72));
            BizDataCompat bizDataCompatBizData = CreationDslKt.bizData(new ALambdaS34S2100000_12(str, str2, this.$params, 13));
            Callback callback = CreationDslKt.callback(new ALambdaS235S0300000_12(this.$publishInfo, this.this$0, this.$params, 56));
            this.label = 1;
            if (iComposerServiceComposerService.silentPublish((Activity) context, editComposerCompatEditor, publishComposerCompatPublish, bizDataCompatBizData, callback, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0KN6 c0kn6 = (C0KN6) XBridgeKTXKt.createXModel(C0KN6.class);
        C520400KMh.LJIILJJIL(this.$containerId, this.$params, c0kn6, null, 24);
        CompletionBlock.DefaultImpls.onSuccess$default(this.$callback, c0kn6, null, 2, null);
        return Unit.INSTANCE;
    }
}
