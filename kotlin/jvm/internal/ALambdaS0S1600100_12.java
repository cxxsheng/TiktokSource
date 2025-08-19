package kotlin.jvm.internal;

import X.C0SDQ;
import X.C1G59;
import X.C2268221DjV;
import X.C2313071FZe;
import X.C416000GCt;
import X.C426320Ggt;
import X.C530350KkI;
import X.C530360KkJ;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.alog.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.port.internal.ShareMsgParam;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.CallbackDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallback;
import com.ss.android.ugc.aweme.services.composer.publish.IntentCallback;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.ui.EditDraftIntentKtxKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.ShareMsgTask;
import com.ss.android.ugc.gamora.editor.image.VEImagePublishEditPresenter;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public class ALambdaS0S1600100_12 extends Lambda implements Function1 {
    public final int $t;
    public long j7;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1600100_12 aLambdaS0S1600100_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Intent intent = (Intent) aLambdaS0S1600100_12.l3;
        final AwemeDraft awemeDraft = (AwemeDraft) aLambdaS0S1600100_12.l2;
        final Activity activity = (Activity) aLambdaS0S1600100_12.l1;
        callback.setIntentCallback(new IntentCallback() { // from class: com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl$buildDraft$4$1
            /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.shortvideo.AVMusic] */
            @Override // com.ss.android.ugc.aweme.services.composer.publish.IntentCallback
            public Intent defaultIntent() {
                Intent intent2 = new Intent();
                Intent intent3 = intent;
                AwemeDraft awemeDraft2 = awemeDraft;
                Ref.ObjectRef<AVMusic> objectRef2 = objectRef;
                Activity activity2 = activity;
                if (intent3 != null) {
                    intent2.putExtras(intent3);
                }
                VideoPublishEditModel videoPublishEditModelLJJJI = C2268221DjV.LIZ().LJIIZILJ().LJJJI(awemeDraft2, null, "AIGCDraftServiceImpl");
                objectRef2.element = awemeDraft2.LJJZ();
                intent2.putExtras(EditDraftIntentKtxKt.LIZ(activity2, videoPublishEditModelLJJJI, 0, null, "AIGCDraftServiceImpl.buildDraft"));
                return intent2;
            }
        });
        final String str = aLambdaS0S1600100_12.s0;
        final AIGCStickerModel aIGCStickerModel = (AIGCStickerModel) aLambdaS0S1600100_12.l6;
        final long j = aLambdaS0S1600100_12.j7;
        final Function0 function0 = (Function0) aLambdaS0S1600100_12.l4;
        final Function0 function02 = (Function0) aLambdaS0S1600100_12.l5;
        final Activity activity2 = (Activity) aLambdaS0S1600100_12.l1;
        callback.setEditCallback(new EditCallback() { // from class: com.ss.android.ugc.aweme.draft.AIGCDraftServiceImpl$buildDraft$4$2
            @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
            public boolean isRemainInIntent() {
                return EditCallback.DefaultImpls.isRemainInIntent(this);
            }

            @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
            public void onNavEditAction(boolean z) {
                if (!z) {
                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS840S0100000_9(activity2, 52));
                }
            }

            @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
            public void onIntentAction(Intent intent2) {
                Intrinsics.checkNotNullParameter(intent2, "intent");
                intent2.removeExtra("isFromDraft");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" COMPLETE; start onIntentAction");
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                final VideoPublishEditModel videoPublishEditModelLIZ = C2268221DjV.LIZ().LJIIZILJ().LIZ(intent2, "AigcDraftService");
                C2313071FZe.LIZIZ(aIGCStickerModel, videoPublishEditModelLIZ.aigcStickerModel);
                AIGCStickerModel aIGCStickerModelLIZ = C2313071FZe.LIZ(aIGCStickerModel);
                videoPublishEditModelLIZ.aigcStickerModel = aIGCStickerModelLIZ;
                videoPublishEditModelLIZ.mStickerID = aIGCStickerModelLIZ.getStickerId();
                if (!C416000GCt.LIZ()) {
                    AwemeDraft awemeDraftLJIIL = C2268221DjV.LIZ().LJIIZILJ().LJIIL(videoPublishEditModelLIZ, "AigcDraftService", "AigcDraftService");
                    awemeDraftLJIIL.LLLLJI(objectRef.element);
                    C2268221DjV.LIZ().LJJIIZ();
                    DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
                    C426320Ggt<VideoPublishEditModel> c426320Ggt = new C426320Ggt<>(DraftSaveFrom.AIGC, awemeDraftLJIIL, videoPublishEditModelLIZ, DraftVisibility.VISIBLE);
                    final String str2 = str;
                    final long j2 = j;
                    final Function0<Unit> function03 = function0;
                    final Function0<Unit> function04 = function02;
                    draftServiceOld.LJIL(true, c426320Ggt, null, new IDraftSaveCallback() { // from class: X.0GEg
                        @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                        public final void onDraftSaveSuccess() {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str2);
                            sb2.append(" COMPLETE; onDraftSaveSuccess");
                            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                            AIGCDraftServiceImpl aIGCDraftServiceImpl = AIGCDraftServiceImpl.LIZ;
                            AIGCDraftServiceImpl.LIZ().LJ(videoPublishEditModelLIZ.aigcStickerModel, j2, true, "video_draft");
                            Function0<Unit> function05 = function03;
                            if (function05 != null) {
                                function05.invoke();
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                        public final void onDraftSaveFailed(String str3) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str2);
                            sb2.append(" IN_PROGRESS; onDraftSaveFailed; errorMsg = ");
                            sb2.append(str3);
                            DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                            AIGCDraftServiceImpl aIGCDraftServiceImpl = AIGCDraftServiceImpl.LIZ;
                            AIGCDraftServiceImpl.LIZ().LJ(videoPublishEditModelLIZ.aigcStickerModel, j2, false, "video_draft");
                            Function0<Unit> function05 = function04;
                            if (function05 != null) {
                                function05.invoke();
                            }
                        }
                    });
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AIGCDraftServiceImpl$buildDraft$4$2$onIntentAction$1(videoPublishEditModelLIZ, str, j, function0, function02, null), 2, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1600100_12 aLambdaS0S1600100_12, Object obj) {
        Creation it = (Creation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePhotos-> invoke VideoComposerService#preview, canceled:");
        sb.append((AtomicBoolean) aLambdaS0S1600100_12.l2);
        Log.i("SharePhotos", StringBuilderCache.release(sb));
        if (!((AtomicBoolean) aLambdaS0S1600100_12.l2).get()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            IComposerService iComposerService = (IComposerService) aLambdaS0S1600100_12.l3;
            Context context = (Context) aLambdaS0S1600100_12.l4;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            EditorComposer infiniEditor = it.getInfiniEditor();
            Intrinsics.checkNotNull(infiniEditor);
            IComposerService.DefaultImpls.startEditor$default(iComposerService, (Activity) context, infiniEditor, it.getPublish(), it.getBizData(), null, null, null, CreationDslKt.callback(new ALambdaS1S1300200_12((ShareImageToStoryModel) aLambdaS0S1600100_12.l6, aLambdaS0S1600100_12.s0, aLambdaS0S1600100_12.j7, jCurrentTimeMillis, null, (VideoShareToDailyListener) aLambdaS0S1600100_12.l1, 2)), null, 256, null);
        } else {
            ToolsLogUtil.d(C530360KkJ.LIZIZ, "canceled image share");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1600100_12 aLambdaS0S1600100_12, Object obj) {
        VideoComposer it = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePhotos-> invoke VideoComposerService#preview, canceled:");
        sb.append((AtomicBoolean) aLambdaS0S1600100_12.l2);
        Log.i("SharePhotos", StringBuilderCache.release(sb));
        if (!((AtomicBoolean) aLambdaS0S1600100_12.l2).get()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            IVideoComposerService iVideoComposerService = (IVideoComposerService) aLambdaS0S1600100_12.l6;
            Context context = (Context) aLambdaS0S1600100_12.l3;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            IVideoComposerService.DefaultImpls.preview$default(iVideoComposerService, (Activity) context, it, new ALambdaS1S1300200_12((ShareImageToStoryModel) aLambdaS0S1600100_12.l5, aLambdaS0S1600100_12.s0, aLambdaS0S1600100_12.j7, jCurrentTimeMillis, null, (VideoShareToDailyListener) aLambdaS0S1600100_12.l1, 3), null, 8, null);
        } else {
            ToolsLogUtil.d(C530360KkJ.LIZIZ, "canceled image share");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S1600100_12 aLambdaS0S1600100_12, Object obj) {
        List syntheticResults = (List) obj;
        Intrinsics.checkNotNullParameter(syntheticResults, "syntheticResults");
        if (((VideoPublishEditModel) aLambdaS0S1600100_12.l2).getSaveLocalModel().getStartDownloadTime() == null) {
            ((VideoPublishEditModel) aLambdaS0S1600100_12.l2).getSaveLocalModel().setStartDownloadTime(Long.valueOf(((ShareMsgTask) aLambdaS0S1600100_12.l6).f11930m.LIZIZ));
        }
        ShareMsgTask shareMsgTask = (ShareMsgTask) aLambdaS0S1600100_12.l6;
        ((ArrayList) shareMsgTask.q).remove((VEImagePublishEditPresenter) aLambdaS0S1600100_12.l4);
        if (!((AtomicBoolean) aLambdaS0S1600100_12.l5).getAndSet(true)) {
            if (syntheticResults.isEmpty()) {
                Continuation continuation = (Continuation) aLambdaS0S1600100_12.l1;
                Object objCreateFailure = ResultKt.createFailure(new RuntimeException("Image synthetic returns null"));
                Result.m1866constructorimpl(objCreateFailure);
                continuation.resumeWith(objCreateFailure);
            } else {
                ToolsLogBusiness.SendMsg sendMsg = ToolsLogBusiness.SendMsg.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("===> onCompileDone, cost = ");
                sb.append(System.currentTimeMillis() - aLambdaS0S1600100_12.j7);
                sb.append(", key: ");
                sb.append(aLambdaS0S1600100_12.s0);
                C1G59.LIZLLL(sendMsg, "send_msg", StringBuilderCache.release(sb));
                ShareMsgTask.s.put(((ShareMsgParam) aLambdaS0S1600100_12.l3).LIZIZ, ((C0SDQ) CollectionsKt___CollectionsKt.first(syntheticResults)).LIZ);
                Continuation continuation2 = (Continuation) aLambdaS0S1600100_12.l1;
                String str = ((C0SDQ) CollectionsKt___CollectionsKt.first(syntheticResults)).LIZ;
                Result.m1866constructorimpl(str);
                continuation2.resumeWith(str);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1600100_12(AtomicBoolean atomicBoolean, IComposerService iComposerService, Context context, ShareImageToStoryModel shareImageToStoryModel, String str, long j, C530350KkI c530350KkI, VideoShareToDailyListener videoShareToDailyListener, int i) {
        super(1);
        this.$t = i;
        this.l2 = atomicBoolean;
        this.l3 = iComposerService;
        this.l4 = context;
        this.l6 = shareImageToStoryModel;
        this.s0 = str;
        this.j7 = j;
        this.l1 = videoShareToDailyListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1600100_12(AtomicBoolean atomicBoolean, IVideoComposerService iVideoComposerService, Context context, ShareImageToStoryModel shareImageToStoryModel, String str, long j, C530350KkI c530350KkI, VideoShareToDailyListener videoShareToDailyListener, int i) {
        super(1);
        this.$t = i;
        this.l2 = atomicBoolean;
        this.l6 = iVideoComposerService;
        this.l3 = context;
        this.l5 = shareImageToStoryModel;
        this.s0 = str;
        this.j7 = j;
        this.l1 = videoShareToDailyListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x000f: IPUT (r10 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS0S1600100_12) (LINE:151322639) kotlin.jvm.internal.ALambdaS0S1600100_12.s0 java.lang.String, block:B:2:0x0000 */
    public ALambdaS0S1600100_12(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel videoPublishEditModel2, ShareMsgTask shareMsgTask, VEImagePublishEditPresenter vEImagePublishEditPresenter, AtomicBoolean atomicBoolean, Continuation<? super String> continuation, long j, String str, ShareMsgParam shareMsgParam) {
        String str2;
        super(1);
        this.$t = shareMsgParam;
        this.l2 = videoPublishEditModel;
        this.l6 = videoPublishEditModel2;
        this.l4 = shareMsgTask;
        this.l5 = vEImagePublishEditPresenter;
        this.l1 = atomicBoolean;
        this.j7 = continuation;
        this.s0 = str2;
        this.l3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x000f: IPUT (r10 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS0S1600100_12) (LINE:151388175) kotlin.jvm.internal.ALambdaS0S1600100_12.l4 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS0S1600100_12(Intent intent, Intent intent2, AwemeDraft awemeDraft, Activity activity, String str, AIGCStickerModel aIGCStickerModel, long j, Function0<Unit> function0, Function0<Unit> function02) {
        Object obj;
        super(1);
        this.$t = function02;
        this.l3 = intent;
        this.l2 = intent2;
        this.l1 = awemeDraft;
        this.s0 = activity;
        this.l6 = str;
        this.j7 = aIGCStickerModel;
        this.l4 = obj;
        this.l5 = function0;
    }
}
