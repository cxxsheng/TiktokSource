package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.C0TDB;
import X.C1FEY;
import X.C1FTD;
import X.C1G59;
import X.C523180KWz;
import X.C747830TFa;
import X.C748080TFz;
import X.C749400TLb;
import X.C755690Tds;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.port.internal.ShareMsgParam;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask;
import com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S1600100_12;
import kotlin.jvm.internal.ALambdaS173S0400000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask$launchCompileJob$2", f = "ShareMsgTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ShareMsgTask$launchCompileJob$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<String> $cont;
    public final /* synthetic */ ShareMsgParam $param;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ShareMsgTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShareMsgTask$launchCompileJob$2(ShareMsgParam shareMsgParam, ShareMsgTask shareMsgTask, Continuation<? super String> continuation, Continuation<? super ShareMsgTask$launchCompileJob$2> continuation2) {
        super(2, continuation2);
        this.$param = shareMsgParam;
        this.this$0 = shareMsgTask;
        this.$cont = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShareMsgTask$launchCompileJob$2 shareMsgTask$launchCompileJob$2 = new ShareMsgTask$launchCompileJob$2(this.$param, this.this$0, this.$cont, continuation);
        shareMsgTask$launchCompileJob$2.L$0 = obj;
        return shareMsgTask$launchCompileJob$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UploadSaveModel saveModel;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ShareMsgParam shareMsgParam = this.$param;
            String str = shareMsgParam.LIZIZ;
            VideoPublishEditModel videoPublishEditModelMakeCopy = VideoPublishEditModel.makeCopy(shareMsgParam.LIZ);
            videoPublishEditModelMakeCopy.getPublishModel().setSaveModel(C749400TLb.LIZJ());
            PublishModel publishModel = videoPublishEditModelMakeCopy.getPublishModel();
            if (publishModel != null && (saveModel = publishModel.getSaveModel()) != null) {
                saveModel.setWaterMark(false);
            }
            ToolsLogBusiness.SendMsg sendMsg = ToolsLogBusiness.SendMsg.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===> compile launch, key: ");
            sb.append(str);
            C1G59.LIZLLL(sendMsg, "send_msg", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("===> start compile, key: ");
            sb2.append(str);
            C1G59.LIZLLL(sendMsg, "send_msg", StringBuilderCache.release(sb2));
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = C523180KWz.LIZ[this.$param.LJ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("===> compile as Image Group, key: ");
                        sb3.append(str);
                        C1G59.LIZLLL(sendMsg, "send_msg", StringBuilderCache.release(sb3));
                        VEImagePublishEditPresenter vEImagePublishEditPresenter = new VEImagePublishEditPresenter(null, false, false, 8);
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        ((ArrayList) this.this$0.q).add(vEImagePublishEditPresenter);
                        Intrinsics.checkNotNull(videoPublishEditModelMakeCopy);
                        String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        vEImagePublishEditPresenter.LIZ(videoPublishEditModelMakeCopy, string, new ALambdaS0S1600100_12(videoPublishEditModelMakeCopy, (VideoPublishEditModel) this.this$0, (ShareMsgTask) vEImagePublishEditPresenter, (VEImagePublishEditPresenter) atomicBoolean, (AtomicBoolean) this.$cont, (Continuation<? super String>) jCurrentTimeMillis, (long) str, (String) this.$param, (ShareMsgParam) 3), new ALambdaS173S0400000_12(this.this$0, (ShareMsgTask) vEImagePublishEditPresenter, (VEImagePublishEditPresenter) atomicBoolean, (AtomicBoolean) this.$cont, (Continuation<? super String>) 1));
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("===> compile as Image, key: ");
                    sb4.append(str);
                    C1G59.LIZLLL(sendMsg, "send_msg", StringBuilderCache.release(sb4));
                    videoPublishEditModelMakeCopy.getPublishModel().setSaveModel(C749400TLb.LIZIZ(videoPublishEditModelMakeCopy));
                    C755690Tds<SynthetiseResult> c755690TdsCreateSingleImageSynthesisFuture = new C748080TFz().createSingleImageSynthesisFuture(this.this$0.p, videoPublishEditModelMakeCopy);
                    Intrinsics.checkNotNullExpressionValue(c755690TdsCreateSingleImageSynthesisFuture, "createSingleImageSynthesisFuture(...)");
                    LIZ(jCurrentTimeMillis, this.$param, c755690TdsCreateSingleImageSynthesisFuture, videoPublishEditModelMakeCopy, this.this$0, str, this.$cont);
                }
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("===> compile as Video, key: ");
                sb5.append(str);
                C1G59.LIZLLL(sendMsg, "send_msg", StringBuilderCache.release(sb5));
                C747830TFa.LIZ(0);
                EditPermissionModel editPermissionModel = videoPublishEditModelMakeCopy.getEditPermissionModel();
                Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
                AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.OLD_SHARE_MSG_TASK;
                Intrinsics.checkNotNull(videoPublishEditModelMakeCopy);
                C0TDB.LJIIL(new C1FTD(awemePermissionModifierTag, C0TDB.LJIILIIL(videoPublishEditModelMakeCopy).LIZ, null), editPermissionModel);
                String strLIZJ = C1FEY.LIZJ("");
                FileUtils.LJII(strLIZJ, true);
                C755690Tds<SynthetiseResult> c755690TdsCreateVideoSynthesisFuture = new C748080TFz().createVideoSynthesisFuture(videoPublishEditModelMakeCopy, strLIZJ);
                Intrinsics.checkNotNullExpressionValue(c755690TdsCreateVideoSynthesisFuture, "createVideoSynthesisFuture(...)");
                LIZ(jCurrentTimeMillis, this.$param, c755690TdsCreateVideoSynthesisFuture, videoPublishEditModelMakeCopy, this.this$0, str, this.$cont);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final void LIZ(final long j, final ShareMsgParam shareMsgParam, final C755690Tds c755690Tds, final VideoPublishEditModel videoPublishEditModel, final ShareMsgTask shareMsgTask, final String str, final Continuation continuation) {
        ((ArrayList) shareMsgTask.q).add(c755690Tds);
        Futures.addCallback(c755690Tds, new FutureCallback<SynthetiseResult>() { // from class: X.0KP0
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                ToolsLogBusiness.SendMsg sendMsg = ToolsLogBusiness.SendMsg.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("===> synthetic failed, key: ");
                sb.append(str);
                C1G59.LJII(sendMsg, "send_msg", StringBuilderCache.release(sb));
                Continuation<String> continuation2 = continuation;
                Object objCreateFailure = ResultKt.createFailure(new RuntimeException(t2));
                Result.m1866constructorimpl(objCreateFailure);
                continuation2.resumeWith(objCreateFailure);
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(SynthetiseResult synthetiseResult) {
                boolean z;
                ShareMsgTask shareMsgTask2 = shareMsgTask;
                ((ArrayList) shareMsgTask2.q).remove(c755690Tds);
                String localTempPath = videoPublishEditModel.getLocalTempPath();
                if (localTempPath != null && localTempPath.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    ToolsLogBusiness.SendMsg sendMsg = ToolsLogBusiness.SendMsg.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("===> synthetic returns null, key: ");
                    sb.append(str);
                    C1G59.LJII(sendMsg, "send_msg", StringBuilderCache.release(sb));
                    Continuation<String> continuation2 = continuation;
                    Object objCreateFailure = ResultKt.createFailure(new RuntimeException("synthetic returns null"));
                    Result.m1866constructorimpl(objCreateFailure);
                    continuation2.resumeWith(objCreateFailure);
                    return;
                }
                ToolsLogBusiness.SendMsg sendMsg2 = ToolsLogBusiness.SendMsg.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("===> onCompileDone, cost = ");
                sb2.append(System.currentTimeMillis() - j);
                sb2.append(", key: ");
                sb2.append(str);
                C1G59.LIZLLL(sendMsg2, "send_msg", StringBuilderCache.release(sb2));
                ShareMsgTask.s.put(shareMsgParam.LIZIZ, localTempPath);
                Continuation<String> continuation3 = continuation;
                Result.m1866constructorimpl(localTempPath);
                continuation3.resumeWith(localTempPath);
            }
        }, ShareMsgTask.f13706t.getValue());
    }
}
