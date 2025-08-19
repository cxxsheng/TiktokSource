package com.ss.android.ugc.aweme.wavepublish;

import X.AbstractC745160T4t;
import X.AbstractC753930Tb2;
import X.C0CVT;
import X.C0GHI;
import X.C0R93;
import X.C0T41;
import X.C0T42;
import X.C0T4Z;
import X.C0TDB;
import X.C0TEP;
import X.C0TGI;
import X.C0TKQ;
import X.C0TMS;
import X.C0TSO;
import X.C0TYP;
import X.C1FTD;
import X.C20844016ah;
import X.C2317371Fga;
import X.C745140T4r;
import X.C745360T5n;
import X.C747260TCv;
import X.C748080TFz;
import X.C748090TGa;
import X.C748100TGb;
import X.C748110TGc;
import X.C748170TGi;
import X.C748930TJg;
import X.C771520U8d;
import X.InterfaceC744940T3x;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.setting.performance.FriendsDailyStoryPermissionChange;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.StoryPermissionCheckFailedAction;
import com.ss.android.ugc.aweme.shortvideo.StoryPermissionMockFailed;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.infini.utils.checker.handler.LinkHashMapWrapper;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.shortvideo.publish.CreateAwemeApi;
import com.ss.android.ugc.aweme.shortvideo.publisher.CreateAwemeMob;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.StoryPublishPermissionChecker;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.InfiniCreateAwemeTask;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.PitayaRedPacketStruct;
import com.ss.ugc.aweme.SharePostInfo;
import com.ss.ugc.aweme.creative.ChargeContentModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CreateAwemeTask extends AbstractC753930Tb2 {
    @Override // X.AbstractC753930Tb2
    public final boolean LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return false;
    }

    public static final class HttpError extends Throwable {
        public final int errorCode;

        public final int getErrorCode() {
            return this.errorCode;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HttpError(SsResponse<? extends CreateBaseAwemeResponse> response) {
            super("HttpError");
            Intrinsics.checkNotNullParameter(response, "response");
            this.errorCode = response.code();
        }
    }

    public static final class NullExecuteError extends Throwable {
        public final int errorCode;

        public final int getErrorCode() {
            return this.errorCode;
        }

        public NullExecuteError() {
            super("NullExecuteError");
            this.errorCode = -3;
        }
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) throws Throwable {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Object next5;
        VideoCreation videoCreation;
        Object next6;
        String str;
        Object next7;
        boolean z;
        int iLJ;
        Object objCreateFailure;
        boolean z2;
        CreateAwemeResponse createAwemeResponse;
        Aweme aweme;
        SharePostInfo sharePostInfo;
        String str2;
        String str3;
        String str4;
        String str5;
        Integer numIsPermissionRefactor;
        Integer numIsPermissionRefactor2;
        String str6;
        ChargeContentModel chargeInfo;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof SynthetiseResult) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof SynthetiseResult)) {
            next = null;
        }
        SynthetiseResult synthetiseResult = (SynthetiseResult) next;
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C748090TGa) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C748090TGa)) {
            next2 = null;
        }
        C748090TGa c748090TGa = (C748090TGa) next2;
        Iterator<T> it3 = args.LIZ.iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof C748100TGb) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof C748100TGb)) {
            next3 = null;
        }
        C748100TGb c748100TGb = (C748100TGb) next3;
        Iterator<T> it4 = args.LIZ.iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (next4 instanceof C0TGI) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (!(next4 instanceof C0TGI)) {
            next4 = null;
        }
        C0TGI c0tgi = (C0TGI) next4;
        Iterator<T> it5 = args.LIZ.iterator();
        while (true) {
            if (it5.hasNext()) {
                next5 = it5.next();
                if (next5 instanceof C747260TCv) {
                    break;
                }
            } else {
                next5 = null;
                break;
            }
        }
        if (!(next5 instanceof C747260TCv)) {
            next5 = null;
        }
        C747260TCv c747260TCv = (C747260TCv) next5;
        Iterator<T> it6 = args.LIZ.iterator();
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            Object next8 = it6.next();
            if (next8 instanceof C0T41) {
                if (next8 != null) {
                    VideoPublishEditModel videoPublishEditModel = ((C0T41) next8).LIZ;
                    Iterator<T> it7 = args.LIZ.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            break;
                        }
                        Object next9 = it7.next();
                        if (next9 instanceof C745140T4r) {
                            if (next9 != null) {
                                C745140T4r c745140T4r = (C745140T4r) next9;
                                if (C0TKQ.LIZ(videoPublishEditModel)) {
                                    Iterator<T> it8 = args.LIZ.iterator();
                                    while (true) {
                                        if (!it8.hasNext()) {
                                            break;
                                        }
                                        Object next10 = it8.next();
                                        if (next10 instanceof VideoCreation) {
                                            if (next10 != null) {
                                                videoCreation = (VideoCreation) next10;
                                            }
                                        }
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.model.VideoCreation");
                                }
                                Iterator<T> it9 = args.LIZ.iterator();
                                while (true) {
                                    if (!it9.hasNext()) {
                                        break;
                                    }
                                    Object next11 = it9.next();
                                    if (next11 instanceof C0T4Z) {
                                        if (next11 != null) {
                                            videoCreation = ((C0T4Z) next11).LIZ;
                                        }
                                    }
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.UploadTaskResult");
                                Iterator<T> it10 = args.LIZ.iterator();
                                while (true) {
                                    if (it10.hasNext()) {
                                        next6 = it10.next();
                                        if (next6 instanceof C0CVT) {
                                            break;
                                        }
                                    } else {
                                        next6 = null;
                                        break;
                                    }
                                }
                                if (!(next6 instanceof C0CVT)) {
                                    next6 = null;
                                }
                                C0CVT c0cvt = (C0CVT) next6;
                                if (c0cvt != null) {
                                    str = c0cvt.LIZ;
                                } else {
                                    str = null;
                                }
                                List<String> list = VideoPublishEditModelExtKt.LIZ;
                                Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
                                List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI(videoPublishEditModel.getMainBusinessContext(), 24, InteractTrackPage.TRACK_PAGE_EDIT);
                                if (listLJIIJJI != null) {
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj : listLJIIJJI) {
                                        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) obj;
                                        if (interactStickerStruct.getType() == 24 && interactStickerStruct.flashMobInfo != null) {
                                            arrayList.add(obj);
                                        }
                                    }
                                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                                    Iterator it11 = arrayList.iterator();
                                    while (it11.hasNext()) {
                                        arrayList2.add(((InteractStickerStruct) it11.next()).flashMobInfo);
                                    }
                                    Iterator it12 = arrayList2.iterator();
                                    while (it12.hasNext()) {
                                        FlashMobInfoStruct flashMobInfoStruct = (FlashMobInfoStruct) it12.next();
                                        if (flashMobInfoStruct != null) {
                                            PitayaRedPacketStruct pitayaRedPacketStruct = new PitayaRedPacketStruct();
                                            pitayaRedPacketStruct.id = UUID.randomUUID().toString();
                                            flashMobInfoStruct.pitayaRedPacketInfo = pitayaRedPacketStruct;
                                        }
                                    }
                                }
                                InterfaceC744940T3x interfaceC744940T3xLIZ = new C0TEP(videoPublishEditModel, null, 2).LIZ();
                                Iterator<T> it13 = args.LIZ.iterator();
                                while (true) {
                                    if (it13.hasNext()) {
                                        next7 = it13.next();
                                        if (next7 instanceof C748110TGc) {
                                            break;
                                        }
                                    } else {
                                        next7 = null;
                                        break;
                                    }
                                }
                                if (!(next7 instanceof C748110TGc)) {
                                    next7 = null;
                                }
                                C748110TGc c748110TGc = (C748110TGc) next7;
                                if (c748110TGc != null && (str6 = c748110TGc.LIZ) != null && (chargeInfo = interfaceC744940T3xLIZ.getPublishModel().getChargeInfo()) != null) {
                                    chargeInfo.setCoverUri(str6);
                                }
                                StoryPermissionMockFailed storyPermissionMockFailed = StoryPermissionMockFailed.INSTANCE;
                                if (storyPermissionMockFailed.isNotStory()) {
                                    videoPublishEditModel.getQuickStoryModel().set24Story(Boolean.FALSE);
                                }
                                if (storyPermissionMockFailed.isNotFriends()) {
                                    if (FriendsDailyStoryPermissionChange.INSTANCE.isOpen() && (numIsPermissionRefactor2 = videoPublishEditModel.getQuickStoryModel().isPermissionRefactor()) != null && 1 == numIsPermissionRefactor2.intValue()) {
                                        QuickStoryModel quickStoryModel = videoPublishEditModel.getQuickStoryModel();
                                        Intrinsics.checkNotNullExpressionValue(quickStoryModel, "getQuickStoryModel(...)");
                                        z = false;
                                        C748930TJg.LJIIJJI(0, new C1FTD(AwemePermissionModifierTag.MOCK_CHECK_FAILED, C0TDB.LJIILIIL(videoPublishEditModel).LIZ, null), quickStoryModel);
                                    } else {
                                        z = false;
                                        EditPermissionModel editPermissionModel = videoPublishEditModel.getEditPermissionModel();
                                        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
                                        C0TDB.LJIIL(new C1FTD(AwemePermissionModifierTag.MOCK_CHECK_FAILED, C0TDB.LJIILIIL(videoPublishEditModel).LIZ, null), editPermissionModel);
                                    }
                                } else {
                                    z = false;
                                }
                                if (storyPermissionMockFailed.isNotNewStory()) {
                                    videoPublishEditModel.getQuickStoryModel().set24Story(Boolean.FALSE);
                                }
                                LinkHashMapWrapper linkHashMapWrapperLJ = new C748080TFz().LJ(C2317371Fga.LIZ, interfaceC744940T3xLIZ, videoCreation, synthetiseResult, str);
                                Lazy lazy = StoryPublishPermissionChecker.LIZ;
                                boolean zAreEqual = Intrinsics.areEqual(videoPublishEditModel.getQuickStoryModel().is24Story(), Boolean.TRUE);
                                boolean zIsFromShortCutPublish = videoPublishEditModel.getPublishModel().isFromShortCutPublish();
                                String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
                                String str7 = "";
                                if (creationId == null) {
                                    creationId = "";
                                }
                                if (FriendsDailyStoryPermissionChange.INSTANCE.isOpen() && (numIsPermissionRefactor = videoPublishEditModel.getQuickStoryModel().isPermissionRefactor()) != null && 1 == numIsPermissionRefactor.intValue()) {
                                    QuickStoryModel quickStoryModel2 = videoPublishEditModel.getQuickStoryModel();
                                    Intrinsics.checkNotNullExpressionValue(quickStoryModel2, "getQuickStoryModel(...)");
                                    Integer numLJFF = C748930TJg.LJFF(new C745360T5n(AwemePermissionDependScene.OLD_STORY_CREATE_AWEME_TASK_UNDERTAKE, C0TDB.LJIILIIL(videoPublishEditModel).LIZ), quickStoryModel2);
                                    if (numLJFF != null) {
                                        iLJ = numLJFF.intValue();
                                    } else {
                                        iLJ = C0TSO.LIZ(videoPublishEditModel.getEditReportModel().getPublishNoLanding());
                                    }
                                } else {
                                    EditPermissionModel editPermissionModel2 = videoPublishEditModel.getEditPermissionModel();
                                    Intrinsics.checkNotNullExpressionValue(editPermissionModel2, "getEditPermissionModel(...)");
                                    iLJ = C748930TJg.LJ(new C745360T5n(AwemePermissionDependScene.OLD_STORY_CREATE_AWEME_TASK_UNDERTAKE, C0TDB.LJIILIIL(videoPublishEditModel).LIZ), editPermissionModel2);
                                }
                                EditPermissionModel editPermissionModel3 = videoPublishEditModel.getEditPermissionModel();
                                Intrinsics.checkNotNullExpressionValue(editPermissionModel3, "getEditPermissionModel(...)");
                                AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.OLD_STORY_CREATE_AWEME_TASK_UNDERTAKE;
                                int iLJ2 = C748930TJg.LJ(new C745360T5n(awemePermissionDependScene, C0TDB.LJIILIIL(videoPublishEditModel).LIZ), editPermissionModel3);
                                QuickStoryModel quickStoryModel3 = videoPublishEditModel.getQuickStoryModel();
                                Intrinsics.checkNotNullExpressionValue(quickStoryModel3, "getQuickStoryModel(...)");
                                List listLIZJ = C748930TJg.LIZJ(new C745360T5n(awemePermissionDependScene, C0TDB.LJIILIIL(videoPublishEditModel).LIZ), quickStoryModel3);
                                String newStoryPublishFrom = videoPublishEditModel.getQuickStoryModel().getNewStoryPublishFrom();
                                if (newStoryPublishFrom != null) {
                                    str7 = newStoryPublishFrom;
                                }
                                if (!StoryPublishPermissionChecker.LIZ(zAreEqual, zIsFromShortCutPublish, creationId, iLJ, iLJ2, listLIZJ, str7, videoPublishEditModel.getEditReportModel().getShootWay()) && StoryPermissionCheckFailedAction.INSTANCE.sendFailed()) {
                                    InfiniCreateAwemeTask.PermissionStateError permissionStateError = new InfiniCreateAwemeTask.PermissionStateError();
                                    ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(permissionStateError.getErrorCode(), permissionStateError);
                                    return;
                                }
                                Intrinsics.checkNotNull(linkHashMapWrapperLJ);
                                if (c748100TGb != null && (str5 = c748100TGb.LIZ) != null && str5.length() > 0) {
                                    linkHashMapWrapperLJ.put("cover_text_uri", str5);
                                }
                                if (c748090TGa != null && (str4 = c748090TGa.LIZ) != null && str4.length() > 0) {
                                    linkHashMapWrapperLJ.put("cover_optimized_uri", str4);
                                }
                                if (c0tgi != null && (str3 = c0tgi.LIZ) != null && str3.length() > 0) {
                                    linkHashMapWrapperLJ.put("custom_cover_image_uri", str3);
                                    linkHashMapWrapperLJ.put("custom_cover_image_height", String.valueOf(c0tgi.LIZJ));
                                    linkHashMapWrapperLJ.put("custom_cover_image_width", String.valueOf(c0tgi.LIZIZ));
                                }
                                C748170TGi.LIZ.getClass();
                                C748170TGi.LIZJ(linkHashMapWrapperLJ, c747260TCv);
                                try {
                                    ((C20844016ah) C2317371Fga.LJIILLIIL).getClass();
                                    Call<CreateAwemeResponse> callCreateAwemeApi = CreateAwemeApi.LIZ.createAwemeApi(linkHashMapWrapperLJ);
                                    if (callCreateAwemeApi != null) {
                                        SsResponse<CreateAwemeResponse> ssResponseExecute = callCreateAwemeApi.execute();
                                        if (ssResponseExecute != null) {
                                            if (ssResponseExecute.isSuccessful()) {
                                                CreateAwemeResponse createAwemeResponseBody = ssResponseExecute.body();
                                                createAwemeResponseBody.materialId = videoCreation.getMaterialId();
                                                createAwemeResponseBody.publishId = c745140T4r.LIZ;
                                                try {
                                                    CreateAwemeMob createAwemeMob = (CreateAwemeMob) C2317371Fga.LIZIZ.fromJson(C2317371Fga.LIZIZ.toJson(createAwemeResponseBody), CreateAwemeMob.class);
                                                    if (createAwemeMob != null && createAwemeMob.getAweme() != null) {
                                                        Aweme aweme2 = createAwemeMob.getAweme();
                                                        Intrinsics.checkNotNull(aweme2);
                                                        createAwemeResponseBody.itemAwemeId = aweme2.getAid();
                                                    }
                                                } catch (Throwable th) {
                                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.cre24", "trpaitid", "java/lang/Throwable", ProfileManager.VERSION);
                                                    ToolsLogUtil.e(C0GHI.LIZIZ, th);
                                                }
                                                try {
                                                    if ((createAwemeResponseBody instanceof CreateAwemeResponse) && (createAwemeResponse = createAwemeResponseBody) != null && (aweme = createAwemeResponse.aweme) != null) {
                                                        String strLJLZ = VideoPublishEditModelExtKt.LJLZ(videoPublishEditModel);
                                                        if (strLJLZ != null && strLJLZ.length() != 0 && aweme.sharePostOriginComment == null && aweme.isSharePost && ((sharePostInfo = aweme.sharePostInfo) == null || (str2 = sharePostInfo.shareText) == null || str2.length() == 0)) {
                                                            SharePostInfo sharePostInfo2 = aweme.sharePostInfo;
                                                            if (sharePostInfo2 == null) {
                                                                sharePostInfo2 = new SharePostInfo();
                                                            }
                                                            sharePostInfo2.shareText = strLJLZ;
                                                            aweme.sharePostInfo = sharePostInfo2;
                                                        }
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    objCreateFailure = Boolean.valueOf(z2);
                                                    Result.m1866constructorimpl(objCreateFailure);
                                                } catch (Throwable th2) {
                                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.wa.inf.ut.bin8", "moc", "java/lang/Throwable", ProfileManager.VERSION);
                                                    objCreateFailure = ResultKt.createFailure(th2);
                                                    Result.m1866constructorimpl(objCreateFailure);
                                                }
                                                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                                                    objCreateFailure = Boolean.FALSE;
                                                }
                                                ((Boolean) objCreateFailure).booleanValue();
                                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(createAwemeResponseBody, z);
                                                return;
                                            }
                                            HttpError httpError = new HttpError(ssResponseExecute);
                                            ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(httpError.getErrorCode(), httpError);
                                            return;
                                        }
                                    }
                                    NullExecuteError nullExecuteError = new NullExecuteError();
                                    ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(nullExecuteError.getErrorCode(), nullExecuteError);
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.cre24", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    Exception excLIZ = C0TYP.LIZ(e);
                                    if (excLIZ == null) {
                                        excLIZ = e;
                                    }
                                    ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(C771520U8d.LIZIZ("create_aweme", e), excLIZ);
                                    return;
                                }
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishId");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.EditModelContainer");
    }
}
