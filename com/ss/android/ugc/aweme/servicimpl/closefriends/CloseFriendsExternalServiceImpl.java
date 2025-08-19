package com.ss.android.ugc.aweme.servicimpl.closefriends;

import X.C1772040w6Z;
import X.C1772240w6t;
import X.C1772860w7t;
import X.InterfaceC1404360mXX;
import com.bytedance.alligator.tools.now.camera.api.INowCameraComponentService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsConvertor;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.closefriends.IMomentDraftService;
import com.ss.android.ugc.aweme.services.closefriends.IMomentPublishStateService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.closefriends.INowAbService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowCameraMobService;
import com.ss.android.ugc.aweme.services.social.closefriends.INowPerformanceService;
import com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishEventType;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishExtra;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishFinishParam;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.creative.AspectRatioData;
import com.ss.ugc.aweme.creative.PermissionModel;
import com.ss.ugc.aweme.creative.SecurityModel;
import com.ss.ugc.aweme.creative.VideoModel;
import io.reactivex.subjects.PublishSubject;
import java.lang.reflect.Type;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CloseFriendsExternalServiceImpl implements ICloseFriendsExternalService {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(238));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(ReportExperiment.MASK_REPORT));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(524));
    public final C1772040w6Z LIZLLL = new INowCameraMobService() { // from class: X.0w6Z
        @Override // com.ss.android.ugc.aweme.services.social.closefriends.INowCameraMobService
        public final void mobSocialMomentFragment(long j) {
            String str = C1771950w6Q.LIZ;
        }

        @Override // com.ss.android.ugc.aweme.services.social.closefriends.INowCameraMobService
        public final String getNewShootWayByEnterMethod(String str) {
            return C1406110maM.LIZ(str);
        }

        @Override // com.ss.android.ugc.aweme.services.social.closefriends.INowCameraMobService
        public final void mobSocialInstantiateItem(long j) {
            if (C1771950w6Q.LIZJ) {
                String str = C1771950w6Q.LIZ;
            }
        }

        @Override // com.ss.android.ugc.aweme.services.social.closefriends.INowCameraMobService
        public final void mobSocialScrollViewOnMeasure(long j) {
            if (C1771950w6Q.LIZJ) {
                C0L4T c0l4t = C1771950w6Q.LIZLLL;
                if (c0l4t.LIZ == 0) {
                    System.currentTimeMillis();
                }
                System.currentTimeMillis();
                c0l4t.LIZ++;
            }
        }

        @Override // com.ss.android.ugc.aweme.services.social.closefriends.INowCameraMobService
        public final void mobSocialFeedListFragment(long j, long j2) {
            String str = C1771950w6Q.LIZ;
        }

        @Override // com.ss.android.ugc.aweme.services.social.closefriends.INowCameraMobService
        public final void mobSocialMomentActivity(long j, long j2) {
            String str = C1771950w6Q.LIZ;
        }
    };
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(241));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(239));

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public final IMomentPublishStateService getMomentPublishStateService() {
        return new IMomentPublishStateService() { // from class: X.0w8i
            public static final PublishSubject<IPublishStateChangeEvent> LIZIZ;

            static {
                PublishSubject<IPublishStateChangeEvent> publishSubjectCreate = PublishSubject.create();
                Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
                LIZIZ = publishSubjectCreate;
            }

            @Override // com.ss.android.ugc.aweme.services.closefriends.IMomentPublishStateService
            public final void addPublishStateTask(int i, AwemeDraft awemeDraft, CreateBaseAwemeResponse createBaseAwemeResponse) {
                ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
                ICloseFriendsConvertor closeFriendsConvertor;
                IMomentPublishModel iMomentPublishModelConvert2MomentModel;
                MomentPublishEventType momentPublishEventType;
                IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
                if (iExternalService != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) != null && (closeFriendsConvertor = iCloseFriendsExternalServiceCloseFriendsExternalService.getCloseFriendsConvertor()) != null && (iMomentPublishModelConvert2MomentModel = closeFriendsConvertor.convert2MomentModel(awemeDraft)) != null) {
                    if (i != -1) {
                        if (i == 0 || i != 1) {
                            momentPublishEventType = MomentPublishEventType.PENDING;
                        } else {
                            momentPublishEventType = MomentPublishEventType.SUCCESS;
                        }
                    } else {
                        momentPublishEventType = MomentPublishEventType.FAIL;
                    }
                    PublishSubject<IPublishStateChangeEvent> publishSubject = LIZIZ;
                    C1773380w8j c1773380w8j = new C1773380w8j(momentPublishEventType, iMomentPublishModelConvert2MomentModel);
                    if (createBaseAwemeResponse != null) {
                        c1773380w8j.LIZJ = new MomentPublishFinishParam(true, new C1773420w8n(createBaseAwemeResponse).LIZIZ, "", null);
                    }
                    publishSubject.onNext(c1773380w8j);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public final INowCameraMobService getNowCameraMobService() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public final ICloseFriendsConvertor getCloseFriendsConvertor() {
        return new ICloseFriendsConvertor() { // from class: X.0w91
            @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsConvertor
            public final Aweme convert2Aweme(InterfaceC1404450mXg momentAweme) {
                C1773730w9I c1773730w9I;
                Intrinsics.checkNotNullParameter(momentAweme, "momentAweme");
                if ((momentAweme instanceof C1773730w9I) && (c1773730w9I = (C1773730w9I) momentAweme) != null) {
                    return c1773730w9I.LIZ;
                }
                "only MomentAwemeImpl is support within AwemeTools".toString();
                throw new IllegalArgumentException("only MomentAwemeImpl is support within AwemeTools");
            }

            @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsConvertor
            public final IMomentPublishModel convert2MomentModel(AwemeDraft awemeDraft) {
                String coverImagePath;
                List<String> imagesExtraUploadFrames;
                String coverImagePath2;
                int iValueOf;
                int iValueOf2;
                int iLJ;
                Object objValueOf;
                String coverImagePath3;
                String imagesExtraUploadText;
                boolean z;
                AspectRatioData aspectRatioData;
                AspectRatioData aspectRatioData2;
                List<String> list = null;
                if (awemeDraft == null) {
                    return null;
                }
                C1773210w8S c1773210w8S = new C1773210w8S(awemeDraft.LJJIJIIJI()) { // from class: X.0Kfd
                    public final String LJJJI;

                    @Override // X.C1773210w8S, com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
                    public final boolean isIdleOrFailed() {
                        return !CollectionsKt___CollectionsKt.contains(LIZ(), this.LJJJI);
                    }

                    @Override // X.C1773210w8S, com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
                    public final boolean isPublishRunning() {
                        return CollectionsKt___CollectionsKt.contains(LIZ(), this.LJJJI);
                    }

                    public static HashSet LIZ() {
                        HashSet hashSet = new HashSet();
                        IExternalService.Companion companion = IExternalService.Companion;
                        hashSet.addAll(IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().getPublishingDraftKey());
                        String hideDraftCreationIdOnAutoRetry = IExternalService.Companion.getOrDefault$default(companion, null, 1, null).publishService().getHideDraftCreationIdOnAutoRetry();
                        if (hideDraftCreationIdOnAutoRetry != null) {
                            hashSet.add(hideDraftCreationIdOnAutoRetry);
                        }
                        return hashSet;
                    }

                    {
                        this.LJJJI = str;
                    }
                };
                long jCurrentTimeMillis = System.currentTimeMillis();
                c1773210w8S.LIZIZ = jCurrentTimeMillis;
                c1773210w8S.LIZJ = jCurrentTimeMillis;
                String strLJJIII = awemeDraft.LJJIII();
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
                int i = 0;
                if (strLJJIII.length() == 0) {
                    strLJJIII = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "toString(...)");
                }
                c1773210w8S.LIZ = strLJJIII;
                C425890GgC c425890GgCLIZ = awemeDraft.LIZ();
                if (c425890GgCLIZ == null || (coverImagePath = c425890GgCLIZ.LIZ()) == null) {
                    coverImagePath = awemeDraft.LJLJLJ().getCoverImagePath();
                }
                c1773210w8S.LJII = coverImagePath;
                c1773210w8S.LJ = 25;
                SecurityModel security = awemeDraft.LJJIJ().getSecurity();
                if (security != null) {
                    imagesExtraUploadFrames = security.getImagesExtraUploadFrames();
                } else {
                    imagesExtraUploadFrames = null;
                }
                c1773210w8S.LJIIIZ = imagesExtraUploadFrames;
                C425890GgC c425890GgCLIZ2 = awemeDraft.LIZ();
                if (c425890GgCLIZ2 == null || (coverImagePath2 = c425890GgCLIZ2.LIZ()) == null) {
                    coverImagePath2 = awemeDraft.LJLJLJ().getCoverImagePath();
                }
                c1773210w8S.LJIIJ = coverImagePath2;
                VideoModel video = awemeDraft.LJJIJ().getVideo();
                if (video != null && (aspectRatioData2 = video.getAspectRatioData()) != null) {
                    iValueOf = Integer.valueOf(aspectRatioData2.getAspectRatioPreviewHeight());
                } else {
                    iValueOf = -1;
                }
                c1773210w8S.LJIIL = iValueOf;
                VideoModel video2 = awemeDraft.LJJIJ().getVideo();
                if (video2 != null && (aspectRatioData = video2.getAspectRatioData()) != null) {
                    iValueOf2 = Integer.valueOf(aspectRatioData.getAspectRatioPreviewWidth());
                } else {
                    iValueOf2 = -1;
                }
                c1773210w8S.LJIILIIL = iValueOf2;
                String strLJJ = awemeDraft.LJJ();
                Intrinsics.checkNotNullExpressionValue(strLJJ, "getContentSource(...)");
                c1773210w8S.LJI = strLJJ;
                PermissionModel permission = awemeDraft.LJJIJ().getPermission();
                if (permission != null) {
                    AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.AWEME_DRAFT_TO_MOMENT;
                    String strLJJIII2 = awemeDraft.LJJIII();
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getCreationId(...)");
                    iLJ = C748930TJg.LJ(new C745360T5n(awemePermissionDependScene, strLJJIII2), permission);
                } else {
                    iLJ = 5;
                }
                c1773210w8S.LJIJI = iLJ;
                try {
                    SecurityModel security2 = awemeDraft.LJJIJ().getSecurity();
                    if (security2 != null) {
                        imagesExtraUploadText = security2.getImagesExtraUploadText();
                    } else {
                        imagesExtraUploadText = null;
                    }
                    Map map = (Map) GsonUtil.fromJson(imagesExtraUploadText, (Type) Map.class);
                    if (map != null) {
                        if (!map.isEmpty()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Boolean.valueOf(z).booleanValue()) {
                            list = (List) map.get("32");
                        }
                    }
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.clo.clo21", "con14mommod", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                }
                c1773210w8S.LJJII = list;
                if (list != null) {
                    i = 1;
                }
                c1773210w8S.LJIL = i;
                C750150TNy c750150TNyLJJJJI = awemeDraft.LJJJJI();
                if (c750150TNyLJJJJI == null) {
                    objValueOf = "";
                } else {
                    objValueOf = Integer.valueOf(c750150TNyLJJJJI.LIZ());
                }
                c1773210w8S.LJJ = objValueOf.toString();
                c1773210w8S.LJJI = "";
                c1773210w8S.LJIILLIIL = awemeDraft.LLJILLL();
                c1773210w8S.LJJIIZI = true;
                c1773210w8S.LJJIFFI = new MomentPublishExtra();
                C425890GgC c425890GgCLIZ3 = awemeDraft.LIZ();
                if (c425890GgCLIZ3 == null || (coverImagePath3 = c425890GgCLIZ3.LIZ()) == null) {
                    coverImagePath3 = awemeDraft.LJLJLJ().getCoverImagePath();
                }
                c1773210w8S.LJIIJ = coverImagePath3;
                return c1773210w8S;
            }

            @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsConvertor
            public final IMomentPublishModel convert2StoryModel(AwemeDraft awemeDraft) {
                String coverImagePath;
                List<String> imagesExtraUploadFrames;
                String coverImagePath2;
                int iValueOf;
                int iValueOf2;
                int iLJ;
                Object objValueOf;
                String coverImagePath3;
                String imagesExtraUploadText;
                boolean z;
                AspectRatioData aspectRatioData;
                AspectRatioData aspectRatioData2;
                List<String> list = null;
                if (awemeDraft == null) {
                    return null;
                }
                C1773550w90 c1773550w90 = new C1773550w90();
                long jCurrentTimeMillis = System.currentTimeMillis();
                c1773550w90.LIZIZ = jCurrentTimeMillis;
                c1773550w90.LIZJ = jCurrentTimeMillis;
                String strLJJIII = awemeDraft.LJJIII();
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
                int i = 0;
                if (strLJJIII.length() == 0) {
                    strLJJIII = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "toString(...)");
                }
                c1773550w90.LIZ = strLJJIII;
                C425890GgC c425890GgCLIZ = awemeDraft.LIZ();
                if (c425890GgCLIZ == null || (coverImagePath = c425890GgCLIZ.LIZ()) == null) {
                    coverImagePath = awemeDraft.LJLJLJ().getCoverImagePath();
                }
                c1773550w90.LJFF = coverImagePath;
                c1773550w90.LIZLLL = 25;
                SecurityModel security = awemeDraft.LJJIJ().getSecurity();
                if (security != null) {
                    imagesExtraUploadFrames = security.getImagesExtraUploadFrames();
                } else {
                    imagesExtraUploadFrames = null;
                }
                c1773550w90.LJI = imagesExtraUploadFrames;
                C425890GgC c425890GgCLIZ2 = awemeDraft.LIZ();
                if (c425890GgCLIZ2 == null || (coverImagePath2 = c425890GgCLIZ2.LIZ()) == null) {
                    coverImagePath2 = awemeDraft.LJLJLJ().getCoverImagePath();
                }
                c1773550w90.LJII = coverImagePath2;
                VideoModel video = awemeDraft.LJJIJ().getVideo();
                if (video != null && (aspectRatioData2 = video.getAspectRatioData()) != null) {
                    iValueOf = Integer.valueOf(aspectRatioData2.getAspectRatioPreviewHeight());
                } else {
                    iValueOf = -1;
                }
                c1773550w90.LJIIIIZZ = iValueOf;
                VideoModel video2 = awemeDraft.LJJIJ().getVideo();
                if (video2 != null && (aspectRatioData = video2.getAspectRatioData()) != null) {
                    iValueOf2 = Integer.valueOf(aspectRatioData.getAspectRatioPreviewWidth());
                } else {
                    iValueOf2 = -1;
                }
                c1773550w90.LJIIIZ = iValueOf2;
                String strLJJ = awemeDraft.LJJ();
                Intrinsics.checkNotNullExpressionValue(strLJJ, "getContentSource(...)");
                c1773550w90.LJ = strLJJ;
                PermissionModel permission = awemeDraft.LJJIJ().getPermission();
                if (permission != null) {
                    AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.AWEME_DRAFT_TO_STORY;
                    String strLJJIII2 = awemeDraft.LJJIII();
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getCreationId(...)");
                    iLJ = C748930TJg.LJ(new C745360T5n(awemePermissionDependScene, strLJJIII2), permission);
                } else {
                    iLJ = 5;
                }
                c1773550w90.LJIILL = iLJ;
                try {
                    SecurityModel security2 = awemeDraft.LJJIJ().getSecurity();
                    if (security2 != null) {
                        imagesExtraUploadText = security2.getImagesExtraUploadText();
                    } else {
                        imagesExtraUploadText = null;
                    }
                    Map map = (Map) GsonUtil.fromJson(imagesExtraUploadText, (Type) Map.class);
                    if (map != null) {
                        if (!map.isEmpty()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (Boolean.valueOf(z).booleanValue()) {
                            list = (List) map.get("32");
                        }
                    }
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.clo.clo21", "con14sto3mod", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                }
                c1773550w90.LJIJJ = list;
                if (list != null) {
                    i = 1;
                }
                c1773550w90.LJIILLIIL = i;
                C750150TNy c750150TNyLJJJJI = awemeDraft.LJJJJI();
                if (c750150TNyLJJJJI == null) {
                    objValueOf = "";
                } else {
                    objValueOf = Integer.valueOf(c750150TNyLJJJJI.LIZ());
                }
                c1773550w90.LJIIZILJ = objValueOf.toString();
                c1773550w90.LJIJ = "";
                c1773550w90.LJIIL = awemeDraft.LLJILLL();
                c1773550w90.LJJIFFI = true;
                c1773550w90.LJIJI = new MomentPublishExtra();
                C425890GgC c425890GgCLIZ3 = awemeDraft.LIZ();
                if (c425890GgCLIZ3 == null || (coverImagePath3 = c425890GgCLIZ3.LIZ()) == null) {
                    coverImagePath3 = awemeDraft.LJLJLJ().getCoverImagePath();
                }
                c1773550w90.LJII = coverImagePath3;
                return c1773550w90;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public final InterfaceC1404360mXX getMomentComponentService() {
        return (InterfaceC1404360mXX) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public final IMomentDraftService getNewMomentDraftService() {
        return (IMomentDraftService) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public final INowAbService getNowAbService() {
        return (C1772860w7t) this.LJFF.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public final INowCameraComponentService getNowComponentService() {
        return (INowCameraComponentService) this.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public final INowPerformanceService getNowPerformanceService() {
        return (C1772240w6t) this.LJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService
    public final String getMomentStoryDisplayName(String str) {
        Intrinsics.checkNotNullParameter(str, "default");
        return BrandService.INSTANCE.getString(str);
    }
}
