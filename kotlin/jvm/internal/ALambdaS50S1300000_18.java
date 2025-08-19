package kotlin.jvm.internal;

import X.C0T5N;
import X.C0TSD;
import X.C0TVZ;
import X.C1382910lyw;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C410370FwG;
import X.C426560GhH;
import X.C545560LLb;
import X.C620802Nn;
import X.C745140T4r;
import X.C761380Tn3;
import X.C772280UBb;
import X.InterfaceC744940T3x;
import X.InterfaceC751100TRp;
import Y.AOSubscribeS367S0200000_18;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.wave.core.WaveException;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniUploadException;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.sticker.image.ResourceInfo;
import com.ss.android.ugc.aweme.story.shootvideo.send.IMStoryPublisher;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.PhotoMvChosenResultImpl;
import com.ss.android.ugc.aweme.videoquality.watch.ChangeLog;
import com.ss.android.ugc.aweme.videoquality.watch.ChangeLogType;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.ss.android.ugc.aweme.wavepublish.normal.OldPublishPerformanceTea;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public class ALambdaS50S1300000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    public static int LIZ$0(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("count");
        }
        Object[] objArr = {"count"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("count");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-218231169);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("count");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS50S1300000_18 aLambdaS50S1300000_18, Object obj) {
        PublishCallback invokeCallback = (PublishCallback) obj;
        Intrinsics.checkNotNullParameter(invokeCallback, "$this$invokeCallback");
        invokeCallback.onStageUpdate(aLambdaS50S1300000_18.s0, (State) aLambdaS50S1300000_18.l3, (PublishModel) aLambdaS50S1300000_18.l1, aLambdaS50S1300000_18.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS50S1300000_18 aLambdaS50S1300000_18, Object obj) {
        PublishCallback invokeCallback = (PublishCallback) obj;
        Intrinsics.checkNotNullParameter(invokeCallback, "$this$invokeCallback");
        invokeCallback.onStageUpdate(aLambdaS50S1300000_18.s0, (State) aLambdaS50S1300000_18.l3, (PublishModel) aLambdaS50S1300000_18.l1, aLambdaS50S1300000_18.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS50S1300000_18 aLambdaS50S1300000_18, Object obj) {
        final List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C410370FwG.LIZ(it)) {
            ((IMStoryPublisher) aLambdaS50S1300000_18.l3).LIZ((Runnable) aLambdaS50S1300000_18.l1);
            C1G59.LJI(C1776250wDM.LIZIZ, "shareImageFromEditPage >>>  image compiler error");
        } else {
            final IMStoryPublisher iMStoryPublisher = (IMStoryPublisher) aLambdaS50S1300000_18.l3;
            final Runnable runnable = (Runnable) aLambdaS50S1300000_18.l1;
            final String str = aLambdaS50S1300000_18.s0;
            final IImPublishShareService.IPublishShareCallBack iPublishShareCallBack = (IImPublishShareService.IPublishShareCallBack) aLambdaS50S1300000_18.l2;
            Task.callInBackground(new Callable() { // from class: X.0Tdv
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String curCoverPath;
                    File file = new File(it.get(0).LIZ);
                    IMStoryPublisher iMStoryPublisher2 = iMStoryPublisher;
                    Runnable runnable2 = runnable;
                    String str2 = str;
                    IImPublishShareService.IPublishShareCallBack<Boolean> iPublishShareCallBack2 = iPublishShareCallBack;
                    if (!file.exists()) {
                        iMStoryPublisher2.LIZ(runnable2);
                        C1G59.LJI(C1776250wDM.LIZIZ, "shareImageFromEditPage >>>  file not exists");
                        return null;
                    }
                    try {
                        SynthetiseResult synthetiseResult = new SynthetiseResult();
                        String outputFile = file.getAbsolutePath();
                        synthetiseResult.outputFile = outputFile;
                        Intrinsics.checkNotNullExpressionValue(outputFile, "outputFile");
                        iMStoryPublisher2.LJII(outputFile);
                        GrootStickerModel grootStickerModel = iMStoryPublisher2.LIZIZ.grootStickerModel;
                        if (grootStickerModel == null || (curCoverPath = grootStickerModel.getCurCoverPath()) == null) {
                            curCoverPath = "";
                        }
                        Intrinsics.checkNotNull(str2);
                        iMStoryPublisher2.LJFF(synthetiseResult, false, curCoverPath, str2, "", iPublishShareCallBack2);
                        if (runnable2 == null) {
                            return null;
                        }
                        runnable2.run();
                        return null;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto2.sho9.sen4.IMStoryPublisher$shareImageFromEditPage$2$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        iMStoryPublisher2.LIZ(runnable2);
                        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("shareImageFromEditPage >>>  image file error : ");
                        sb.append(th.getMessage());
                        C1G59.LJI(c1776250wDM, StringBuilderCache.release(sb));
                        return null;
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS50S1300000_18 aLambdaS50S1300000_18, Object obj) {
        String originResourcePath;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((CreationData) aLambdaS50S1300000_18.l2).getEditContextModel().getCreationId());
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) ((InfiniPackData) aLambdaS50S1300000_18.l3).getOriginDataList());
        if (infiniClipOriginalData == null || (originResourcePath = infiniClipOriginalData.getOriginResourcePath()) == null) {
            originResourcePath = "";
        }
        String packUuid = ((InfiniPackData) aLambdaS50S1300000_18.l3).getUuid();
        RenderChangeFrom action = (RenderChangeFrom) aLambdaS50S1300000_18.l1;
        String contents = aLambdaS50S1300000_18.s0;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(contents, "contents");
        creativeMobEvent.appendParam("changelogs", C761380Tn3.LIZJ(new ChangeLog(originResourcePath, packUuid, System.currentTimeMillis(), action, ChangeLogType.nle, contents)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS50S1300000_18 aLambdaS50S1300000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((DraftSaveFrom) aLambdaS50S1300000_18.l3).getUniqueCode());
        creativeMobEvent.appendParam("code", ((C0TSD) aLambdaS50S1300000_18.l2).LIZ);
        creativeMobEvent.appendParam("creation_id", ((AwemeDraft) aLambdaS50S1300000_18.l1).LJJIJIIJI());
        creativeMobEvent.appendParam("update_time", ((AwemeDraft) aLambdaS50S1300000_18.l1).LIZLLL());
        creativeMobEvent.appendParam("module", ((C0TSD) aLambdaS50S1300000_18.l2).LIZIZ);
        creativeMobEvent.appendParam("sub_module", ((C0TSD) aLambdaS50S1300000_18.l2).LIZJ);
        creativeMobEvent.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ((C0TSD) aLambdaS50S1300000_18.l2).LIZLLL);
        creativeMobEvent.appendParam("draft_type", ((AwemeDraft) aLambdaS50S1300000_18.l1).LJJIJIL());
        creativeMobEvent.appendParam("content_type", AwemeDraftExtension.LJI((AwemeDraft) aLambdaS50S1300000_18.l1));
        creativeMobEvent.appendParam("handlers", aLambdaS50S1300000_18.s0);
        Map<String, String> map = ((C0TSD) aLambdaS50S1300000_18.l2).LJ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS50S1300000_18 aLambdaS50S1300000_18, Object obj) {
        SlideImageTemplateModel slideImageTemplateModel;
        ResourceInfo resourceInfo = (ResourceInfo) obj;
        if (resourceInfo != null) {
            ShortVideoContext shortVideoContext = (ShortVideoContext) aLambdaS50S1300000_18.l2;
            Intent intent = (Intent) aLambdaS50S1300000_18.l1;
            String str = aLambdaS50S1300000_18.s0;
            PhotoMvChosenResultImpl photoMvChosenResultImpl = (PhotoMvChosenResultImpl) aLambdaS50S1300000_18.l3;
            C772280UBb c772280UBb = C772280UBb.LIZLLL;
            C772280UBb c772280UBb2 = C772280UBb.LIZLLL;
            c772280UBb2.LIZ = resourceInfo.getResourcePath();
            c772280UBb2.LIZIZ = resourceInfo.getResouceMap();
            SlideImageTemplateModel slideImageTemplateModel2 = new SlideImageTemplateModel(null, null, null, false, null, null, null, null, null);
            slideImageTemplateModel2.setTemplateStr(str);
            slideImageTemplateModel2.setModelStr(resourceInfo.getTemplateModel());
            slideImageTemplateModel2.setTempDir(resourceInfo.getResourcePath());
            slideImageTemplateModel2.setResourceMap(resourceInfo.getResouceMap());
            slideImageTemplateModel2.setUseImageTemplate(true);
            shortVideoContext.h = slideImageTemplateModel2;
            if (intent.hasExtra("image_template_id") && (slideImageTemplateModel = shortVideoContext.h) != null) {
                slideImageTemplateModel.setTemplateId(intent.getStringExtra("image_template_id"));
            }
            C620802Nn.LIZ(new ALambdaS290S0300000_16(photoMvChosenResultImpl, intent, shortVideoContext, 37));
        } else {
            C620802Nn.LIZ(new ALambdaS290S0300000_16((PhotoMvChosenResultImpl) aLambdaS50S1300000_18.l3, (Intent) aLambdaS50S1300000_18.l1, (ShortVideoContext) aLambdaS50S1300000_18.l2, 38));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS50S1300000_18 aLambdaS50S1300000_18, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        PublishModel publishModel = ((OldPublishPerformanceTea) aLambdaS50S1300000_18.l3).LJII;
        C745140T4r c745140T4r = null;
        if (publishModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel = null;
        }
        creativeMobEvent.appendParam("shoot_way", publishModel.getShootWay());
        PublishModel publishModel2 = ((OldPublishPerformanceTea) aLambdaS50S1300000_18.l3).LJII;
        if (publishModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
            publishModel2 = null;
        }
        boolean zIsRetry = publishModel2.isRetry();
        String str3 = ProfileManager.VERSION;
        if (!zIsRetry) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("retry_publish", str);
        OldPublishPerformanceTea oldPublishPerformanceTea = (OldPublishPerformanceTea) aLambdaS50S1300000_18.l3;
        Object obj2 = aLambdaS50S1300000_18.l2;
        oldPublishPerformanceTea.getClass();
        creativeMobEvent.appendParam("publish_step", OldPublishPerformanceTea.LJFF(obj2));
        creativeMobEvent.appendParam("error_code", ((WaveException) aLambdaS50S1300000_18.l1).getCode());
        creativeMobEvent.appendParam("server_log_id", aLambdaS50S1300000_18.s0);
        if (!NetUtils.LIZJ(C2268221DjV.LIZIZ())) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("network_available", str2);
        Object obj3 = aLambdaS50S1300000_18.l2;
        OldPublishPerformanceTea oldPublishPerformanceTea2 = (OldPublishPerformanceTea) aLambdaS50S1300000_18.l3;
        if (obj3 == PublishNodeTag.COMPILE) {
            InterfaceC744940T3x interfaceC744940T3x = oldPublishPerformanceTea2.LJ;
            if (interfaceC744940T3x == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
                interfaceC744940T3x = null;
            }
            creativeMobEvent.appendParam("video_editor_type", interfaceC744940T3x.kp());
            C0T5N c0t5n = oldPublishPerformanceTea2.LJFF;
            if (c0t5n == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clickPublishWaiter");
                c0t5n = null;
            }
            if (!c0t5n.LIZ) {
                str3 = "0";
            }
            creativeMobEvent.appendParam("click_publish", str3);
        }
        C745140T4r c745140T4r2 = ((OldPublishPerformanceTea) aLambdaS50S1300000_18.l3).LJI;
        if (c745140T4r2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishId");
        } else {
            c745140T4r = c745140T4r2;
        }
        creativeMobEvent.appendParam("publish_id", c745140T4r.LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS50S1300000_18 aLambdaS50S1300000_18, Object obj) throws InfiniUploadException {
        String strLJJIII;
        C0TVZ c0tvz;
        InfiniPackData it = (InfiniPackData) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CreationData creationData = (CreationData) aLambdaS50S1300000_18.l2;
        final Context context = (Context) aLambdaS50S1300000_18.l1;
        UploadFrameMonitorHelper.LJI(creationData, new InterfaceC751100TRp(context) { // from class: X.0TV5
        });
        ExtractFramesModel extractFramesModel = it.getSecurityData().getExtractFramesModel();
        AwemeDraft awemeDraft = (AwemeDraft) aLambdaS50S1300000_18.l3;
        if (awemeDraft == null) {
            strLJJIII = "";
        } else {
            strLJJIII = awemeDraft.LJJIII();
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
        }
        Intrinsics.checkNotNull(extractFramesModel);
        extractFramesModel.setStickerIds(((CreationData) aLambdaS50S1300000_18.l2).getEditorData().getProjectStickerData().getMStickerID());
        if (it.getMode() == InfiniPackMode.SINGLE_IMAGE) {
            String uploadTosKey = it.getSyntheticData().getImageUploadData().getUploadTosKey();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aLambdaS50S1300000_18.s0);
            sb.append(uploadTosKey);
            c0tvz = new C0TVZ(StringBuilderCache.release(sb), uploadTosKey, "", "", extractFramesModel, System.currentTimeMillis(), strLJJIII);
            c0tvz.LJII = 1;
        } else {
            String videoId = it.getSyntheticData().getVideoUploadData().getVideoId();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(aLambdaS50S1300000_18.s0);
            sb2.append(videoId);
            c0tvz = new C0TVZ(StringBuilderCache.release(sb2), videoId, "", "", extractFramesModel, System.currentTimeMillis(), strLJJIII);
            c0tvz.LJII = 0;
        }
        UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag try zipAndUpload", false);
        String sdkV4AuthKey = C2268221DjV.LIZ().LJIJJLI().getSdkV4AuthKey("");
        if (TextUtils.isEmpty(sdkV4AuthKey)) {
            sdkV4AuthKey = C1382910lyw.LIZ();
        }
        if (!TextUtils.isEmpty(sdkV4AuthKey)) {
            UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) GsonProtectorUtils.fromJson(new GsonBuilder().create(), sdkV4AuthKey, UploadAuthKeyConfig.class);
            if (uploadAuthKeyConfig != null && uploadAuthKeyConfig.d != null) {
                Observable observableCreate = Observable.create(new AOSubscribeS367S0200000_18(uploadAuthKeyConfig, c0tvz, 2));
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                return observableCreate;
            }
            UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag frame upload config cache is not existed", true);
            throw new InfiniUploadException(10005, " upload config cache is not existed");
        }
        C545560LLb.LIZJ.LJIIJ(" upload config cache is not existed");
        throw new InfiniUploadException(10004, " upload config cache is not existed");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ef A[Catch: all -> 0x010b, TryCatch #1 {all -> 0x010b, blocks: (B:3:0x0009, B:5:0x0040, B:7:0x0046, B:8:0x004a, B:10:0x0074, B:12:0x007b, B:14:0x0089, B:16:0x0093, B:18:0x009b, B:20:0x00a3, B:22:0x00ad, B:36:0x00f3, B:38:0x00ff, B:40:0x0105, B:24:0x00b2, B:25:0x00b9, B:26:0x00ba, B:28:0x00c2, B:30:0x00ca, B:31:0x00d1, B:32:0x00d2, B:33:0x00df, B:35:0x00ef), top: B:59:0x0009 }] */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v37, types: [T, android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v50, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r0v83 */
    /* JADX WARN: Type inference failed for: r0v84 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS50S1300000_18 r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS50S1300000_18.invoke$5(kotlin.jvm.internal.ALambdaS50S1300000_18, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS50S1300000_18(IMStoryPublisher iMStoryPublisher, IMStoryPublisher iMStoryPublisher2, Runnable runnable, String str, IImPublishShareService.IPublishShareCallBack<Boolean> iPublishShareCallBack) {
        super(1);
        this.$t = iPublishShareCallBack;
        this.l3 = iMStoryPublisher;
        this.l1 = iMStoryPublisher2;
        this.s0 = runnable;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S1300000_18(OldPublishPerformanceTea oldPublishPerformanceTea, Object obj, WaveException waveException, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = oldPublishPerformanceTea;
        this.l2 = obj;
        this.l1 = waveException;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS50S1300000_18(C426560GhH c426560GhH, C426560GhH c426560GhH2, String str, Ref.ObjectRef<Cursor> objectRef, Ref.ObjectRef<Integer> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l3 = c426560GhH;
        this.s0 = c426560GhH2;
        this.l2 = str;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S1300000_18(DraftSaveFrom draftSaveFrom, C0TSD c0tsd, AwemeDraft awemeDraft, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = draftSaveFrom;
        this.l2 = c0tsd;
        this.l1 = awemeDraft;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S1300000_18(CreationData creationData, AwemeDraft awemeDraft, String str, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = creationData;
        this.l3 = awemeDraft;
        this.s0 = str;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S1300000_18(CreationData creationData, InfiniPackData infiniPackData, RenderChangeFrom renderChangeFrom, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = creationData;
        this.l3 = infiniPackData;
        this.l1 = renderChangeFrom;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S1300000_18(ShortVideoContext shortVideoContext, Intent intent, String str, PhotoMvChosenResultImpl photoMvChosenResultImpl, int i) {
        super(1);
        this.$t = i;
        this.l2 = shortVideoContext;
        this.l1 = intent;
        this.s0 = str;
        this.l3 = photoMvChosenResultImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS50S1300000_18(String str, State state, PublishModel publishModel, Object obj, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = state;
        this.l1 = publishModel;
        this.l2 = obj;
    }
}
