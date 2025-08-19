package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.imagespublishcover;

import X.C0QYO;
import X.C0TMB;
import X.C0TSQ;
import X.C2274291DtI;
import X.C703530Rbw;
import X.C760300TlJ;
import X.C761980To1;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.basic.BasicAlbumSelectControl;
import com.ss.android.ugc.aweme.shortvideo.images.thumbs.jumpalbum.InfiniPublishEnterAlbumAction;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.TmpPublishAddImageCountOptSwitch;
import java.com.ss.android.ugc.aweme.mediachoose.helper.EditMediaModel;
import java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class ImagesPublishCoverComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function0<Unit> {
    public ImagesPublishCoverComponent$sceneActions$1$6(Object obj) {
        super(0, obj, ImagesPublishCoverComponent.class, "addMediasClick", "addMediasClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Pair pair;
        BasicAlbumSelectControl selectControl;
        int iIntValue;
        int i;
        int i2;
        Integer maxCount;
        PageAlbum pageAlbum;
        BasicAlbum basic;
        String imageSource;
        String videoSource;
        long videoDuration;
        Long coverPresentTimestampUS;
        boolean zBooleanValue;
        LiveState liveStateI01;
        Boolean bool;
        ImagesPublishCoverComponent imagesPublishCoverComponent = (ImagesPublishCoverComponent) this.receiver;
        if (!imagesPublishCoverComponent.F0().getBusinessType().LIZIZ) {
            int i3 = 1;
            PublishMobHelper.LJJ(imagesPublishCoverComponent.F0(), 0, true, false, 20);
            if (imagesPublishCoverComponent.A) {
                C0TMB c0tmbP0 = imagesPublishCoverComponent.P0();
                if (c0tmbP0 != null && (liveStateI01 = c0tmbP0.i01()) != null && (bool = (Boolean) liveStateI01.getValue()) != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                imagesPublishCoverComponent.I = zBooleanValue;
            }
            imagesPublishCoverComponent.hideKeyboard();
            CreationData creationDataA1 = imagesPublishCoverComponent.a1();
            try {
                DraftAndPublishApi draftAndPublishApiA0 = imagesPublishCoverComponent.A0();
                if (draftAndPublishApiA0 != null) {
                    draftAndPublishApiA0.cancelPrePublish("add_media");
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                List<InfiniPackData> packData = creationDataA1.getEditorData().getPackData();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : packData) {
                    InfiniPackData infiniPackData = (InfiniPackData) obj;
                    if (!InfiniPackDataReviewerExtKt.LJJLIIIJ(infiniPackData) && !C760300TlJ.LIZIZ(infiniPackData)) {
                        arrayList3.add(obj);
                    }
                }
                List list = CollectionsKt___CollectionsKt.toList(arrayList3);
                Iterator it = list.iterator();
                while (true) {
                    pair = null;
                    Integer numValueOf = null;
                    selectControl = null;
                    selectControl = null;
                    selectControl = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    InfiniPackData infiniPackData2 = (InfiniPackData) it.next();
                    String originResourcePath = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData2.getOriginDataList())).getOriginResourcePath();
                    arrayList.add(originResourcePath);
                    EditMediaModel editMediaModel = new EditMediaModel(originResourcePath, 0, 0, null, 0, 0L);
                    if (InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData2)) {
                        editMediaModel.setType(i3);
                        editMediaModel.setSubtype(6);
                        MediaModel mediaModel = new MediaModel(-1L);
                        InfiniPackLivePhotoData livePhotoData = infiniPackData2.getLivePhotoData();
                        if (livePhotoData != null) {
                            imageSource = livePhotoData.getImageSource();
                        } else {
                            imageSource = null;
                        }
                        mediaModel.setFileLocalUriPath(imageSource);
                        MediaModel mediaModel2 = new MediaModel(-1L);
                        InfiniPackLivePhotoData livePhotoData2 = infiniPackData2.getLivePhotoData();
                        if (livePhotoData2 != null) {
                            videoSource = livePhotoData2.getVideoSource();
                        } else {
                            videoSource = null;
                        }
                        mediaModel2.setFileLocalUriPath(videoSource);
                        InfiniPackLivePhotoData livePhotoData3 = infiniPackData2.getLivePhotoData();
                        long jLongValue = 0;
                        if (livePhotoData3 != null) {
                            videoDuration = livePhotoData3.getVideoDuration();
                        } else {
                            videoDuration = 0;
                        }
                        mediaModel2.setDuration(videoDuration);
                        InfiniPackLivePhotoData livePhotoData4 = infiniPackData2.getLivePhotoData();
                        if (livePhotoData4 != null && (coverPresentTimestampUS = livePhotoData4.getCoverPresentTimestampUS()) != null) {
                            jLongValue = coverPresentTimestampUS.longValue();
                        }
                        editMediaModel.setLivePhotoExportModel(new LivePhotoExportModel(mediaModel, mediaModel2, jLongValue));
                        InfiniPackLivePhotoData livePhotoData5 = infiniPackData2.getLivePhotoData();
                        if (livePhotoData5 != null) {
                            numValueOf = Integer.valueOf(livePhotoData5.getMode());
                        }
                        editMediaModel.setLivePhotoState(numValueOf);
                    }
                    arrayList2.add(editMediaModel);
                    i3 = 1;
                }
                C0QYO.LIZ(creationDataA1, list);
                if (((Boolean) TmpPublishAddImageCountOptSwitch.LIZ.getValue()).booleanValue()) {
                    FeatureConfig featureConfig = creationDataA1.getFeatureConfig();
                    if (featureConfig != null && (pageAlbum = featureConfig.getPageAlbum()) != null && (basic = pageAlbum.getBasic()) != null) {
                        selectControl = basic.getSelectControl();
                    }
                    int iLIZIZ = C0TSQ.LIZIZ(creationDataA1);
                    if (selectControl != null && (maxCount = selectControl.getMaxCount()) != null) {
                        iIntValue = maxCount.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    if (CreationReviewerExtKt.LLILLIZIL(creationDataA1)) {
                        List<InfiniPackData> packData2 = creationDataA1.getEditorData().getPackData();
                        if (!(packData2 instanceof Collection) || !packData2.isEmpty()) {
                            Iterator<T> it2 = packData2.iterator();
                            i2 = 0;
                            while (it2.hasNext()) {
                                if (InfiniPackDataReviewerExtKt.LJJLIIIJ((InfiniPackData) it2.next()) && (i2 = i2 + 1) < 0) {
                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                }
                            }
                        } else {
                            i2 = 0;
                        }
                        if (iIntValue == -1) {
                            iIntValue = 100 - i2;
                        } else {
                            iIntValue -= i2;
                        }
                    }
                    if (CreationReviewerExtKt.LJIIIIZZ(creationDataA1)) {
                        List<InfiniPackData> packData3 = creationDataA1.getEditorData().getPackData();
                        if (!(packData3 instanceof Collection) || !packData3.isEmpty()) {
                            Iterator<T> it3 = packData3.iterator();
                            i = 0;
                            while (it3.hasNext()) {
                                if (C760300TlJ.LIZIZ((InfiniPackData) it3.next()) && (i = i + 1) < 0) {
                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                }
                            }
                        } else {
                            i = 0;
                        }
                        if (iIntValue == -1) {
                            iIntValue = 100 - i;
                        } else {
                            iIntValue -= i;
                        }
                    }
                    pair = new Pair(Integer.valueOf(iLIZIZ), Integer.valueOf(iIntValue));
                }
                CreationData creationDataA12 = imagesPublishCoverComponent.a1();
                Intrinsics.checkNotNullParameter(creationDataA12, "<this>");
                if ((CreationReviewerExtKt.LLLLLLZ(creationDataA12) || CreationReviewerExtKt.j(creationDataA12) || CreationReviewerExtKt.LLLLLZ(creationDataA12)) && CreationReviewerExtKt.t(creationDataA12) && !creationDataA12.getPublishMobData().isEditAwemeAfterPublish() && !CreationReviewerExtKt.LLLZ(creationDataA12) && !CreationReviewerExtKt.LLLLZLLIL(creationDataA12)) {
                    Activity activityLJ = C2274291DtI.LJ(imagesPublishCoverComponent);
                    Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    C703530Rbw.LIZIZ((FragmentActivity) activityLJ, arrayList, arrayList2, creationDataA1, RequestToken.IMAGE_GROUP_ADD_MEDIAS.getUniqueCode());
                } else {
                    Activity activityLJ2 = C2274291DtI.LJ(imagesPublishCoverComponent);
                    int uniqueCode = RequestToken.IMAGE_GROUP_ADD_MEDIAS.getUniqueCode();
                    if (pair == null) {
                        pair = new Pair(Integer.valueOf(C0TSQ.LIZIZ(creationDataA1)), 35);
                    }
                    new InfiniPublishEnterAlbumAction(activityLJ2, uniqueCode, arrayList, creationDataA1, pair).LIZ();
                }
                C761980To1.LIZJ(creationDataA1);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.com7.cov.ima105.ima106", "amed1cl", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
