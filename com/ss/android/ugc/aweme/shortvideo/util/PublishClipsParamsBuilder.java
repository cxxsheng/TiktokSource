package com.ss.android.ugc.aweme.shortvideo.util;

import X.C0T7G;
import X.C0T7X;
import X.C0TGL;
import X.C760300TlJ;
import X.InterfaceC744940T3x;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.infini.LivePhotoSaveLocalSwitch;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniMusicBeatModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.SlidesBeatInfo;
import com.ss.android.ugc.aweme.shortvideo.model.PublishImageModel;
import com.ss.android.ugc.aweme.shortvideo.model.PublishSlidesModel;
import com.ss.android.ugc.aweme.shortvideo.model.SlidesClipInfo;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.MaterialUploadEmptyCheck;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes11.dex */
public abstract class PublishClipsParamsBuilder {

    public static final class CreateAweme extends PublishClipsParamsBuilder {
        public static final CreateAweme LIZ = new CreateAweme();

        public final PublishSlidesModel LIZIZ(final CreationData creationData) {
            int[] intArray;
            ArrayList<SlidesBeatInfo> slidesBeatInfoList;
            Intrinsics.checkNotNullParameter(creationData, "creationData");
            PublishSlidesModel publishSlidesModel = new PublishSlidesModel();
            List<InfiniPackData> packData = creationData.getEditorData().getPackData();
            final boolean z = true;
            if (!(packData instanceof Collection) || !packData.isEmpty()) {
                Iterator<T> it = packData.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    InfiniPackData infiniPackData = (InfiniPackData) it.next();
                    if (InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData) && !InfiniPackDataReviewerExtKt.LJJLIIIJJI(infiniPackData) && InfiniPackDataReviewerExtKt.LJJLIIIJLJLI(infiniPackData)) {
                        z = false;
                        break;
                    }
                }
            }
            publishSlidesModel.setClips(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.mapIndexed(CollectionsKt___CollectionsKt.asSequence(creationData.getEditorData().getPackData()), new Function2<Integer, InfiniPackData, SlidesClipInfo>() { // from class: com.ss.android.ugc.aweme.shortvideo.util.PublishClipsParamsBuilder$CreateAweme$buildSlidesClipData$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ SlidesClipInfo invoke(Integer num, InfiniPackData infiniPackData2) {
                    UploadData.Image imageLIZIZ;
                    String uploadTosKey;
                    UploadData uploadDataLIZJ;
                    UploadData uploadDataLIZJ2;
                    int iIntValue = num.intValue();
                    InfiniPackData pack = infiniPackData2;
                    Intrinsics.checkNotNullParameter(pack, "pack");
                    int i = C0T7G.LIZ[pack.getMode().ordinal()];
                    int i2 = 3;
                    boolean z2 = false;
                    if (i != 1 && i != 2) {
                        if (i == 3) {
                            String uuid = pack.getUuid();
                            String uploadTosKey2 = C0TGL.LIZ(pack).getUploadTosKey();
                            Integer numValueOf = Integer.valueOf(C0TGL.LIZ(pack).getHeight());
                            Integer numValueOf2 = Integer.valueOf(C0TGL.LIZ(pack).getWidth());
                            CoverPublishModel coverPublishModel = creationData.getPublishModel().getCoverPublishModel();
                            if (coverPublishModel != null && coverPublishModel.getImageCurrentIndex() == iIntValue) {
                                z2 = true;
                            }
                            SlidesClipInfo slidesClipInfo = new SlidesClipInfo(uuid, null, null, uploadTosKey2, numValueOf, numValueOf2, Boolean.valueOf(z2), Float.valueOf(0.0f), 2, null, null, null, null, null, Integer.valueOf(C760300TlJ.LIZIZ(pack) ? 1 : 0));
                            MaterialUploadEmptyCheck.LIZ("SlidesClipData_Image", slidesClipInfo.getImageUri());
                            return slidesClipInfo;
                        }
                        throw new IllegalArgumentException("unsupported pack mode");
                    }
                    boolean z3 = z;
                    if (InfiniPackDataReviewerExtKt.LJJJLZIJ(pack) && z3 && !InfiniPackDataReviewerExtKt.LJJLIIIJJI(pack)) {
                        i2 = 5;
                    } else if (!InfiniPackDataReviewerExtKt.LJJJJLL(pack) || !z3 || InfiniPackDataReviewerExtKt.LJJLIIIJJI(pack)) {
                        if (InfiniPackDataReviewerExtKt.LJJLIIIIJ(pack)) {
                            i2 = 1;
                        } else {
                            i2 = 4;
                        }
                    }
                    Integer numLIZ = InfiniPackDataReviewerExtKt.LIZ(pack, Integer.valueOf(i2));
                    String uuid2 = pack.getUuid();
                    String videoId = C0TGL.LIZJ(pack).getVideoId();
                    if (i2 == 5 && (LivePhotoSaveLocalSwitch.LIZ() & 8) != 0) {
                        imageLIZIZ = C0TGL.LIZ(pack);
                    } else {
                        imageLIZIZ = C0TGL.LIZIZ(pack);
                    }
                    String uploadTosKey3 = imageLIZIZ.getUploadTosKey();
                    if (i2 == 5) {
                        uploadTosKey = C0TGL.LIZ(pack).getUploadTosKey();
                    } else {
                        uploadTosKey = null;
                    }
                    if (i2 == 5) {
                        uploadDataLIZJ = C0TGL.LIZ(pack);
                    } else {
                        uploadDataLIZJ = C0TGL.LIZJ(pack);
                    }
                    Integer numValueOf3 = Integer.valueOf(uploadDataLIZJ.getHeight());
                    if (i2 == 5) {
                        uploadDataLIZJ2 = C0TGL.LIZ(pack);
                    } else {
                        uploadDataLIZJ2 = C0TGL.LIZJ(pack);
                    }
                    Integer numValueOf4 = Integer.valueOf(uploadDataLIZJ2.getWidth());
                    CoverPublishModel coverPublishModel2 = creationData.getPublishModel().getCoverPublishModel();
                    if (coverPublishModel2 != null && coverPublishModel2.getImageCurrentIndex() == iIntValue) {
                        z2 = true;
                    }
                    SlidesClipInfo slidesClipInfo2 = new SlidesClipInfo(uuid2, videoId, uploadTosKey3, uploadTosKey, numValueOf3, numValueOf4, Boolean.valueOf(z2), Float.valueOf(creationData.getPublishModel().getCoverTsp()), Integer.valueOf(i2), Boolean.valueOf(InfiniPackDataReviewerExtKt.LJJI(pack)), null, null, null, numLIZ, Integer.valueOf(C760300TlJ.LIZIZ(pack) ? 1 : 0));
                    MaterialUploadEmptyCheck.LIZ("SlidesClipData_Video", slidesClipInfo2.getVideoId());
                    return slidesClipInfo2;
                }
            })));
            InfiniMusicBeatModel musicBeatModel = creationData.getEditorData().getAudioData().getMusicBeatModel();
            if (musicBeatModel != null && (slidesBeatInfoList = musicBeatModel.getSlidesBeatInfoList()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(slidesBeatInfoList, 10));
                Iterator<SlidesBeatInfo> it2 = slidesBeatInfoList.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(it2.next().getMusicNextTime()));
                }
                intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
            } else {
                intArray = null;
            }
            publishSlidesModel.setMusicBeats(intArray);
            publishSlidesModel.setDurationInfo(C0T7X.LIZ(creationData));
            return publishSlidesModel;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0073  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.ss.android.ugc.aweme.shortvideo.model.PublishSlidesModel LIZJ(X.InterfaceC744940T3x r22, com.ss.android.ugc.aweme.shortvideo.model.VideoCreation r23) {
            /*
                r21 = this;
                java.lang.String r0 = "dataProvider"
                r3 = r22
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                java.lang.String r0 = "result"
                r5 = r23
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                com.ss.android.ugc.aweme.shortvideo.model.PublishSlidesModel r2 = new com.ss.android.ugc.aweme.shortvideo.model.PublishSlidesModel
                r2.<init>()
                com.ss.ugc.aweme.creative.LivePhotoDraftModel r0 = r3.Po()
                r4 = 1
                if (r0 == 0) goto L73
                int r1 = r0.getMode()
                if (r1 == r4) goto L71
                r0 = 2
                if (r1 == r0) goto L71
                r0 = 0
            L24:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                boolean r0 = r0.booleanValue()
                if (r0 != r4) goto L73
            L2e:
                r4 = 3
            L2f:
                java.lang.String r6 = r3.Bq()
                java.lang.String r7 = r5.getMaterialId()
                float r3 = r3.Pr()
                int r1 = r5.LJJLL()
                int r0 = r5.LJJZ()
                java.lang.String r8 = r5.LJJLJ()
                com.ss.android.ugc.aweme.shortvideo.model.SlidesClipInfo r5 = new com.ss.android.ugc.aweme.shortvideo.model.SlidesClipInfo
                r9 = 0
                java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
                java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
                java.lang.Float r13 = java.lang.Float.valueOf(r3)
                java.lang.Integer r14 = java.lang.Integer.valueOf(r4)
                r12 = r9
                r15 = r9
                r16 = r9
                r17 = r9
                r18 = r9
                r19 = r9
                r20 = r9
                r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
                java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r5)
                r2.setClips(r0)
                return r2
            L71:
                r0 = 1
                goto L24
            L73:
                boolean r0 = r3.Oi()
                if (r0 == 0) goto L80
                boolean r0 = r3.ho()
                if (r0 != 0) goto L80
                goto L2e
            L80:
                boolean r0 = r3.Um()
                if (r0 != 0) goto L2f
                r4 = 4
                goto L2f
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.util.PublishClipsParamsBuilder.CreateAweme.LIZJ(X.0T3x, com.ss.android.ugc.aweme.shortvideo.model.VideoCreation):com.ss.android.ugc.aweme.shortvideo.model.PublishSlidesModel");
        }

        public final PublishSlidesModel LIZ(InterfaceC744940T3x dataProvider, VideoCreation result) {
            InfiniPackData infiniPackData;
            int i;
            int imageCurrentIndex;
            Object objCreateFailure;
            String videoCoverUri;
            CreationData creationData;
            InfiniProjectData editorData;
            List<InfiniPackData> packData;
            Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
            Intrinsics.checkNotNullParameter(result, "result");
            PublishSlidesModel publishSlidesModel = new PublishSlidesModel();
            List<PublishImageModel> imageGroupModel = result.imageGroupModel;
            Intrinsics.checkNotNullExpressionValue(imageGroupModel, "imageGroupModel");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageGroupModel, 10));
            int i2 = 0;
            for (Object obj : imageGroupModel) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                PublishImageModel publishImageModel = (PublishImageModel) obj;
                Intrinsics.checkNotNull(publishImageModel);
                BaseShortVideoContext baseShortVideoContextRi = dataProvider.Ri();
                if ((baseShortVideoContextRi instanceof CreationData) && (creationData = (CreationData) baseShortVideoContextRi) != null && (editorData = creationData.getEditorData()) != null && (packData = editorData.getPackData()) != null) {
                    infiniPackData = packData.get(i2);
                } else {
                    infiniPackData = null;
                }
                boolean z = true;
                if (infiniPackData != null && InfiniPackDataReviewerExtKt.LJJJLZIJ(infiniPackData) && !InfiniPackDataReviewerExtKt.LJJLIIIJJI(infiniPackData)) {
                    if (!InfiniPackDataReviewerExtKt.LJJLIIIJLJLI(infiniPackData)) {
                        i = 5;
                    } else {
                        i = 4;
                    }
                } else {
                    String videoId = publishImageModel.getVideoId();
                    if (videoId != null && videoId.length() != 0) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                }
                String uuid = publishImageModel.getUuid();
                String uri = publishImageModel.getUri();
                String videoId2 = publishImageModel.getVideoId();
                int height = publishImageModel.getHeight();
                int width = publishImageModel.getWidth();
                CoverPublishModel coverPublishModel = dataProvider.getPublishModel().getCoverPublishModel();
                if (coverPublishModel != null) {
                    imageCurrentIndex = coverPublishModel.getImageCurrentIndex();
                } else {
                    imageCurrentIndex = 0;
                }
                if (imageCurrentIndex != i2) {
                    z = false;
                }
                boolean readText = publishImageModel.getReadText();
                String imageStickerId = publishImageModel.getImageStickerId();
                String imageTemplateId = publishImageModel.getImageTemplateId();
                try {
                    String templateType = publishImageModel.getTemplateType();
                    if (templateType != null) {
                        objCreateFailure = StringsKt__StringNumberConversionsKt.toIntOrNull(templateType);
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.uti.pub37", "buimacli1d", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Integer num = (Integer) objCreateFailure;
                Integer livePhotoType = publishImageModel.getLivePhotoType();
                if (i == 5) {
                    videoCoverUri = publishImageModel.getVideoCoverUri();
                    if (videoCoverUri == null) {
                        videoCoverUri = publishImageModel.getUri();
                    }
                } else {
                    videoCoverUri = null;
                }
                arrayList.add(new SlidesClipInfo(uuid, videoId2, videoCoverUri, uri, Integer.valueOf(height), Integer.valueOf(width), Boolean.valueOf(z), null, Integer.valueOf(i), Boolean.valueOf(readText), imageStickerId, imageTemplateId, num, livePhotoType, publishImageModel.isNewTextMode()));
                i2 = i3;
            }
            publishSlidesModel.setClips(arrayList);
            publishSlidesModel.setDurationInfo(C0T7X.LIZ(dataProvider.Ri()));
            return publishSlidesModel;
        }
    }
}
