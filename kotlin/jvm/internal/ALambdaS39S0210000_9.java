package kotlin.jvm.internal;

import X.C086J;
import X.C086M;
import X.C0GFD;
import X.C0GK2;
import X.C0GM1;
import X.C0JX5;
import X.C411310Fxm;
import X.C418540GMn;
import X.C418770GNk;
import X.C422010GZw;
import X.C422040GZz;
import X.C422050Ga0;
import X.C423250Gbw;
import X.C425370GfM;
import X.C739390Ssg;
import X.InterfaceC411010FxI;
import X.InterfaceC741680SwN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationAlbumLegalHintKeva;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSceneMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSourceMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcTypeMobEnum;
import com.ss.android.ugc.aweme.album.settings.DisableAIGCAlbumImageMinSizeCheck;
import com.ss.android.ugc.aweme.album.settings.MaterialFollowupAlbumAbilityUnified;
import com.ss.android.ugc.aweme.album.settings.MaterialFollowupSupportAlbumRecommend;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.rate.api.PoiRateAwemeResponse;
import com.ss.android.ugc.aweme.poi.rate.viewmodel.PoiSpuRateListViewModel;
import com.ss.android.ugc.aweme.property.AICreationAlbumHint;
import com.ss.android.ugc.aweme.property.AICreationNewAlbumBottomHint;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.album.AlbumImageRatio;
import com.ss.android.ugc.aweme.services.composer.album.AlbumSelectSize;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.editor.AICreationComposer;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitorParamProvidersKt;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCEffectAlbumActivityJumper;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCEffectAlbumJumper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumRecommendModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName;
import com.ss.android.ugc.aweme.sticker.repository.internals.favorite.DefaultFavoriteStickerEditor;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.TemplateResponseItem;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.MultiModeAIGCEditUpdateHelper;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditLoadingUIComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.task.AIGCLivePhotoServiceTaskBizImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.album.AlbumSearchTagType;
import com.ss.ugc.aweme.creation.album.AlbumSelectState;
import com.ss.ugc.aweme.creation.album.AlbumTabSearchType;
import com.ss.ugc.aweme.creation.album.SearchTabConfig;
import com.ss.ugc.aweme.creation.album.SearchTagConfig;
import com.ss.ugc.aweme.creative.CreativeRecommendMobModel;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ALambdaS39S0210000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0210000_9(InterfaceC411010FxI interfaceC411010FxI, PoiSpuRateListViewModel poiSpuRateListViewModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC411010FxI;
        this.l1 = poiSpuRateListViewModel;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0210000_9(UnifyAIGCEditLoadingState unifyAIGCEditLoadingState, UnifyAIGCEditLoadingUIComponent unifyAIGCEditLoadingUIComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = unifyAIGCEditLoadingState;
        this.l1 = unifyAIGCEditLoadingUIComponent;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0210000_9(CreationData creationData, EditPageSlideEffectMobModel editPageSlideEffectMobModel, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = creationData;
        this.l1 = editPageSlideEffectMobModel;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS39S0210000_9(boolean z, boolean z2, List<AigcMedia> list, MultiModeAIGCEditUpdateHelper multiModeAIGCEditUpdateHelper) {
        super(1);
        this.$t = multiModeAIGCEditUpdateHelper;
        this.z2 = z;
        this.l0 = z2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS39S0210000_9(boolean z, boolean z2, Pair<Integer, Integer> pair, AIGCEffectAlbumActivityJumper aIGCEffectAlbumActivityJumper) {
        super(1);
        this.$t = aIGCEffectAlbumActivityJumper;
        this.z2 = z;
        this.l0 = z2;
        this.l1 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0210000_9(boolean z, Ref.IntRef intRef, Ref.IntRef intRef2, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l0 = intRef;
        this.l1 = intRef2;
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
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS39S0210000_9 aLambdaS39S0210000_9, Object obj) {
        ((DefaultFavoriteStickerEditor) aLambdaS39S0210000_9.l1).LJJ((Effect) aLambdaS39S0210000_9.l0, aLambdaS39S0210000_9.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS39S0210000_9 aLambdaS39S0210000_9, Object obj) {
        ((DefaultFavoriteStickerEditor) aLambdaS39S0210000_9.l1).LJJ((Effect) aLambdaS39S0210000_9.l0, !aLambdaS39S0210000_9.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S0210000_9 aLambdaS39S0210000_9, Object obj) {
        PoiRateAwemeResponse poiRateAwemeResponse = (PoiRateAwemeResponse) obj;
        if ((!poiRateAwemeResponse.LJJLIIJ().isEmpty()) && ((C411310Fxm) CollectionsKt___CollectionsKt.last((List) poiRateAwemeResponse.LJJLIIJ())).LIZ() == null) {
            poiRateAwemeResponse.setHasMore(0);
        }
        InterfaceC411010FxI interfaceC411010FxI = (InterfaceC411010FxI) aLambdaS39S0210000_9.l0;
        Intrinsics.checkNotNull(poiRateAwemeResponse);
        interfaceC411010FxI.LIZ(poiRateAwemeResponse);
        PoiSpuRateListViewModel poiSpuRateListViewModel = (PoiSpuRateListViewModel) aLambdaS39S0210000_9.l1;
        poiSpuRateListViewModel.setState(new ALambdaS65S0210000_42(poiSpuRateListViewModel, poiRateAwemeResponse, aLambdaS39S0210000_9.z2, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS39S0210000_9 aLambdaS39S0210000_9, Object obj) {
        C0GK2 stepEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepEndAndReport, "$this$stepEndAndReport");
        AIGCPerfMonitorParamProvidersKt.LIZJ(stepEndAndReport);
        stepEndAndReport.param("status", !aLambdaS39S0210000_9.z2 ? 1 : 0);
        stepEndAndReport.param("pic_cnt", ((Ref.IntRef) aLambdaS39S0210000_9.l0).element);
        stepEndAndReport.param("video_cnt", ((Ref.IntRef) aLambdaS39S0210000_9.l1).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S0210000_9 aLambdaS39S0210000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("task_id", ((C0GFD) aLambdaS39S0210000_9.l0).LJFF());
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((C0GFD) aLambdaS39S0210000_9.l0).LIZLLL().LIZ);
        creativeMobEvent.appendParam("server_task_id", ((C0GFD) aLambdaS39S0210000_9.l0).LJ());
        creativeMobEvent.appendParam("status", aLambdaS39S0210000_9.z2 ? 1 : 0);
        for (Map.Entry entry : ((Map) aLambdaS39S0210000_9.l1).entrySet()) {
            creativeMobEvent.appendParam((String) entry.getKey(), entry.getValue());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS39S0210000_9 aLambdaS39S0210000_9, Object obj) {
        List packList = (List) obj;
        Intrinsics.checkNotNullParameter(packList, "packList");
        if (aLambdaS39S0210000_9.z2) {
            int i = 0;
            for (Object obj2 : (List) aLambdaS39S0210000_9.l0) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                AigcMedia aigcMedia = (AigcMedia) obj2;
                InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) packList.get(i);
                if (interfaceC741680SwN.getMode() == InfiniPackMode.SINGLE_VIDEO) {
                    interfaceC741680SwN.getData().setCoverUrl(aigcMedia.getCoverPath());
                }
                i = i2;
            }
            MultiModeAIGCEditUpdateHelper multiModeAIGCEditUpdateHelper = (MultiModeAIGCEditUpdateHelper) aLambdaS39S0210000_9.l1;
            C0GM1 c0gm1 = (C0GM1) multiModeAIGCEditUpdateHelper.LJIIJ.getValue(multiModeAIGCEditUpdateHelper, MultiModeAIGCEditUpdateHelper.LJIIL[9]);
            if (c0gm1 != null) {
                c0gm1.Xj1();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS39S0210000_9 aLambdaS39S0210000_9, Object obj) {
        C418770GNk postState = (C418770GNk) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C418770GNk.LIZ(postState, null, null, 0L, null, (UnifyAIGCEditLoadingState) aLambdaS39S0210000_9.l0, null, null, null, null, null, false, false, false, null, null, false, null, null, null, 0, ((UnifyAIGCEditLoadingUIComponent) aLambdaS39S0210000_9.l1).t0(aLambdaS39S0210000_9.z2), false, 0, 7340015);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS39S0210000_9 aLambdaS39S0210000_9, Object obj) {
        Integer num;
        List<String> music;
        String str;
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        if (aLambdaS39S0210000_9.z2 && ((List) aLambdaS39S0210000_9.l1).size() > 1) {
            num = 2;
        } else {
            num = null;
        }
        Effect effect = (Effect) aLambdaS39S0210000_9.l0;
        if (effect != null && (music = effect.getMusic()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music)) != null) {
            audio.setAutoLoadMusicId(str);
            audio.setBeatModeState(num);
        } else {
            audio.setMusicRecType(2);
            audio.setBeatModeState(num);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS39S0210000_9 aLambdaS39S0210000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS39S0210000_9(aLambdaS39S0210000_9.z2, (boolean) aLambdaS39S0210000_9.l0, (Pair<Integer, Integer>) aLambdaS39S0210000_9.l1, (AIGCEffectAlbumActivityJumper) 5)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS893S0100000_9((AIGCEffectAlbumActivityJumper) aLambdaS39S0210000_9.l1, 491)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS82S0110000_12(aLambdaS39S0210000_9.z2, (boolean) aLambdaS39S0210000_9.l0, (Pair<Integer, Integer>) 19)));
        creation.setCallback(CreationDslKt.callback(new ALambdaS937S0100000_53((AIGCEffectAlbumActivityJumper) aLambdaS39S0210000_9.l1, 104)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS39S0210000_9 aLambdaS39S0210000_9, Object obj) {
        String effectId;
        AigcSourceMobEnum aigcSourceMobEnumLJIILIIL;
        AigcTypeMobEnum aigcTypeMobEnumLJIILJJIL;
        String strLJIJJ;
        String name;
        AIGCMobParams setAIGCMobParams = (AIGCMobParams) obj;
        Intrinsics.checkNotNullParameter(setAIGCMobParams, "$this$setAIGCMobParams");
        AIGCCoreMobParams coreMobParams = setAIGCMobParams.getCoreMobParams();
        AIGCLivePhotoServiceTaskBizImpl aIGCLivePhotoServiceTaskBizImpl = (AIGCLivePhotoServiceTaskBizImpl) aLambdaS39S0210000_9.l1;
        Effect effectLJJIIZI = CreationReviewerExtKt.LJJIIZI(aIGCLivePhotoServiceTaskBizImpl.LIZIZ());
        String str = "";
        if (effectLJJIIZI == null || (effectId = effectLJJIIZI.getEffectId()) == null) {
            effectId = "";
        }
        coreMobParams.setStickerId(effectId);
        Effect effectLJJIIZI2 = CreationReviewerExtKt.LJJIIZI(aIGCLivePhotoServiceTaskBizImpl.LIZIZ());
        if (effectLJJIIZI2 != null && (name = effectLJJIIZI2.getName()) != null) {
            str = name;
        }
        coreMobParams.setStickerName(str);
        Effect effectLJJIIZI3 = CreationReviewerExtKt.LJJIIZI(aIGCLivePhotoServiceTaskBizImpl.LIZIZ());
        Integer numValueOf = null;
        if (effectLJJIIZI3 != null) {
            aigcSourceMobEnumLJIILIIL = C418540GMn.LJIILIIL(effectLJJIIZI3);
        } else {
            aigcSourceMobEnumLJIILIIL = null;
        }
        coreMobParams.setAigcSource(aigcSourceMobEnumLJIILIIL);
        Effect effectLJJIIZI4 = CreationReviewerExtKt.LJJIIZI(aIGCLivePhotoServiceTaskBizImpl.LIZIZ());
        if (effectLJJIIZI4 != null) {
            aigcTypeMobEnumLJIILJJIL = C418540GMn.LJIILJJIL(effectLJJIIZI4);
        } else {
            aigcTypeMobEnumLJIILJJIL = null;
        }
        coreMobParams.setAigcType(aigcTypeMobEnumLJIILJJIL);
        coreMobParams.setAigcScene(AigcSceneMobEnum.AIPortrait);
        Effect effectLJJIIZI5 = CreationReviewerExtKt.LJJIIZI(aIGCLivePhotoServiceTaskBizImpl.LIZIZ());
        if (effectLJJIIZI5 != null) {
            strLJIJJ = C418540GMn.LJIJJ(effectLJJIIZI5);
        } else {
            strLJIJJ = null;
        }
        coreMobParams.setLokiBizParam(strLJIJJ);
        Effect effectLJJIIZI6 = CreationReviewerExtKt.LJJIIZI(aIGCLivePhotoServiceTaskBizImpl.LIZIZ());
        if (effectLJJIIZI6 != null) {
            numValueOf = Integer.valueOf(C418540GMn.LJJIJIIJI(effectLJJIIZI6));
        }
        coreMobParams.setUgcVersion(numValueOf);
        AIGCBusinessMobParams businessMobParams = setAIGCMobParams.getBusinessMobParams();
        List list = (List) aLambdaS39S0210000_9.l0;
        boolean z = aLambdaS39S0210000_9.z2;
        AIGCLivePhotoServiceTaskBizImpl aIGCLivePhotoServiceTaskBizImpl2 = (AIGCLivePhotoServiceTaskBizImpl) aLambdaS39S0210000_9.l1;
        businessMobParams.setUploadMediaCnt(list.size());
        businessMobParams.setClientStartTime(System.currentTimeMillis());
        businessMobParams.setAsync(z);
        UnifyAIGCEffectConfig unifyAIGCEffectConfig = UnifyAIGCEffectConfig.LIZ;
        businessMobParams.setDraft(UnifyAIGCEffectConfig.LJIILL(aIGCLivePhotoServiceTaskBizImpl2.LIZ()));
        businessMobParams.setAigcMediaEnum(AigcMediaEnum.LivePhoto);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS39S0210000_9 aLambdaS39S0210000_9, Object obj) {
        boolean z;
        String strLIZ;
        String strLIZ2;
        String templateUrl;
        String md5;
        C086M response = (C086M) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList<C423250Gbw> arrayListLIZLLL = response.LIZLLL();
        if (arrayListLIZLLL != null && !arrayListLIZLLL.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        int iIntValue = -1;
        String str = "";
        if (!z) {
            TemplateResponseItem templateResponseItemLIZ = response.LIZLLL().get(0).LIZ();
            if (templateResponseItemLIZ != null) {
                if (aLambdaS39S0210000_9.z2) {
                    templateUrl = templateResponseItemLIZ.getNleTemplateUrl();
                } else {
                    templateUrl = templateResponseItemLIZ.getTemplateUrl();
                }
                if (aLambdaS39S0210000_9.z2) {
                    md5 = templateResponseItemLIZ.getNleTemplateMd5();
                } else {
                    md5 = templateResponseItemLIZ.getMd5();
                }
                Function2 function2 = (Function2) aLambdaS39S0210000_9.l1;
                if (templateUrl == null) {
                    templateUrl = "not_set";
                }
                if (md5 != null) {
                    str = md5;
                }
                function2.invoke(templateUrl, str);
            } else {
                Function3 function3 = (Function3) aLambdaS39S0210000_9.l0;
                Integer numLIZIZ = response.LIZIZ();
                if (numLIZIZ != null) {
                    iIntValue = numLIZIZ.intValue();
                }
                Integer numValueOf = Integer.valueOf(iIntValue);
                String strLIZJ = response.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                C086J c086jLIZ = response.LIZ();
                if (c086jLIZ != null && (strLIZ2 = c086jLIZ.LIZ()) != null) {
                    str = strLIZ2;
                }
                function3.invoke(numValueOf, strLIZJ, str);
            }
        } else {
            Function3 function32 = (Function3) aLambdaS39S0210000_9.l0;
            Integer numLIZIZ2 = response.LIZIZ();
            if (numLIZIZ2 != null) {
                iIntValue = numLIZIZ2.intValue();
            }
            Integer numValueOf2 = Integer.valueOf(iIntValue);
            String strLIZJ2 = response.LIZJ();
            if (strLIZJ2 == null) {
                strLIZJ2 = "";
            }
            C086J c086jLIZ2 = response.LIZ();
            if (c086jLIZ2 != null && (strLIZ = c086jLIZ2.LIZ()) != null) {
                str = strLIZ;
            }
            function32.invoke(numValueOf2, strLIZJ2, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS39S0210000_9 aLambdaS39S0210000_9, Object obj) {
        String effectId;
        String str;
        String strLJIIJ;
        Effect effect;
        Integer numValueOf;
        AIGCUGCLORAData ugcLoraData;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("shoot_way", ((CreationData) aLambdaS39S0210000_9.l0).getEditReportModel().getShootWay());
        Effect effect2 = ((EditPageSlideEffectMobModel) aLambdaS39S0210000_9.l1).getEffect();
        CreativeRecommendMobModel curRecommendMobModel = null;
        if (effect2 != null) {
            effectId = effect2.getEffectId();
        } else {
            effectId = null;
        }
        pairArr[1] = TuplesKt.to("prop_list", effectId);
        if (aLambdaS39S0210000_9.z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[2] = TuplesKt.to("is_default_prop", str);
        pairArr[3] = TuplesKt.to("save_draft_method", "ai_create_queue");
        pairArr[4] = TuplesKt.to("enter_from", "ai_create_queue");
        Effect effect3 = ((EditPageSlideEffectMobModel) aLambdaS39S0210000_9.l1).getEffect();
        if (effect3 != null) {
            strLJIIJ = C418540GMn.LJIIJ(effect3);
        } else {
            strLJIIJ = null;
        }
        pairArr[5] = TuplesKt.to("aigc_type", strLJIIJ);
        creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
        AICreationEditModel aiCreationEditModel = ((EditPageSlideEffectMobModel) aLambdaS39S0210000_9.l1).getAiCreationEditModel();
        if (aiCreationEditModel != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null) {
            creativeMobEvent.appendParam("is_create_role", ugcLoraData.isCreateRole());
            creativeMobEvent.appendParam("input_word_cnt", ugcLoraData.getInputWordCount());
            creativeMobEvent.appendParam("key_word_cnt", ugcLoraData.getKeywordCount());
            creativeMobEvent.appendParam("aigc_generated_mode", ugcLoraData.getAigcGeneratedMode());
            creativeMobEvent.appendParam("ai_tab_name", ugcLoraData.getAiTabName());
        }
        AICreationEditModel aiCreationEditModel2 = ((EditPageSlideEffectMobModel) aLambdaS39S0210000_9.l1).getAiCreationEditModel();
        if ((aiCreationEditModel2 != null && (numValueOf = aiCreationEditModel2.getEffectProvider()) != null) || ((effect = ((EditPageSlideEffectMobModel) aLambdaS39S0210000_9.l1).getEffect()) != null && (numValueOf = Integer.valueOf(effect.getProvider())) != null)) {
            creativeMobEvent.appendParam("effect_provider", numValueOf.intValue());
        }
        CreativeBizCoreMobEventName creativeBizCoreMobEventName = CreativeBizCoreMobEventName.SAVE_DRAFT;
        AICreationEditModel aiCreationEditModel3 = ((EditPageSlideEffectMobModel) aLambdaS39S0210000_9.l1).getAiCreationEditModel();
        if (aiCreationEditModel3 != null) {
            curRecommendMobModel = aiCreationEditModel3.getCurRecommendMobModel();
        }
        C425370GfM.LIZ(creativeMobEvent, creativeBizCoreMobEventName, curRecommendMobModel);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS39S0210000_9 aLambdaS39S0210000_9, Object obj) {
        AICreationModel aICreationModelCopy;
        AICreationComposer aiCreationComposer = (AICreationComposer) obj;
        Intrinsics.checkNotNullParameter(aiCreationComposer, "$this$aiCreationComposer");
        if (aLambdaS39S0210000_9.z2) {
            AICreationModel aICreationModel = (AICreationModel) aLambdaS39S0210000_9.l1;
            if (aICreationModel != null) {
                aICreationModelCopy = aICreationModel.copy(aICreationModel.isAICreationProp, aICreationModel.effect, aICreationModel.effectList, aICreationModel.keyword, aICreationModel.effectString, aICreationModel.aigcCreateWay, aICreationModel.fromPropId, aICreationModel.aiCreationEnterFrom, aICreationModel.presetMusic, aICreationModel.suiteEffectId, aICreationModel.aigcMobData, aICreationModel.aiType, aICreationModel.rawMediaList, ((AigcMedia) aLambdaS39S0210000_9.l0).getCoverPath(), aICreationModel.extra, aICreationModel.aigcFromGroupId, aICreationModel.fromScenario, aICreationModel.ugcLoraData, aICreationModel.aiEntrance, aICreationModel.loraModel, aICreationModel.multiPortraitModel, aICreationModel.aigcRecordParams, aICreationModel.loraPortraitPic, aICreationModel.aiCreationQueueInfo, aICreationModel.newPipelineData, aICreationModel.aigcInputResource, aICreationModel.forceDurationMS, aICreationModel.referenceImageInfoString, aICreationModel.initInsertTopMusic, aICreationModel.modelIdList, aICreationModel.backupEffect, aICreationModel.aigcGeneratedMode, aICreationModel.publishModelId, aICreationModel.publishModelPicPath, aICreationModel.infiniAvatarList, aICreationModel.aigcGenerateResourceType, aICreationModel.retryScene, aICreationModel.loraRetryContext, aICreationModel.aigcGenerateLivePhotoList, aICreationModel.unifyLoadingCover, aICreationModel.fusionToolsData);
            } else {
                aICreationModelCopy = null;
            }
        } else {
            aICreationModelCopy = (AICreationModel) aLambdaS39S0210000_9.l1;
        }
        aiCreationComposer.setAiCreationModel(aICreationModelCopy);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS39S0210000_9 aLambdaS39S0210000_9, Object obj) {
        String strLIZ;
        String hint;
        RecordInspireModel recordInspireModel;
        Object obj2;
        String str;
        Object obj3;
        Boolean bool;
        Object obj4;
        String str2;
        boolean z;
        String hint2;
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(44);
        Boolean bool2 = Boolean.TRUE;
        album.setEnableStartAnimation(bool2);
        album.setColumnCount(3);
        album.setEnableBottomDocker(bool2);
        album.setEnablePermissionTips(bool2);
        boolean z2 = false;
        if (aLambdaS39S0210000_9.z2) {
            if (((Number) ((Pair) aLambdaS39S0210000_9.l0).getFirst()).intValue() >= 1 && ((Number) ((Pair) aLambdaS39S0210000_9.l0).getSecond()).intValue() > 1) {
                strLIZ = ((AIGCEffectAlbumActivityJumper) aLambdaS39S0210000_9.l1).LIZJ.getString(R.string.__res_0x7f110439, ((Pair) aLambdaS39S0210000_9.l0).getFirst(), ((Pair) aLambdaS39S0210000_9.l0).getSecond());
            } else if (((Number) ((Pair) aLambdaS39S0210000_9.l0).getFirst()).intValue() == 1 && ((Number) ((Pair) aLambdaS39S0210000_9.l0).getSecond()).intValue() == 1) {
                strLIZ = ((AIGCEffectAlbumActivityJumper) aLambdaS39S0210000_9.l1).LIZJ.getString(R.string.__res_0x7f11043b);
            } else {
                strLIZ = ((AIGCEffectAlbumActivityJumper) aLambdaS39S0210000_9.l1).LIZJ.getString(R.string.__res_0x7f11043a);
            }
        } else {
            strLIZ = AICreationAlbumHint.LIZ();
        }
        if (MaterialFollowupAlbumAbilityUnified.LIZ()) {
            if (AICreationAlbumLegalHintKeva.LIZ()) {
                String strLIZ2 = AICreationNewAlbumBottomHint.LIZ();
                if (strLIZ2.length() > 0) {
                    album.setAigcLegalHintContent(strLIZ2);
                }
                album.setHintTextSizeSp(Float.valueOf(13.0f));
                AICreationAlbumLegalHintKeva.LIZIZ();
            } else if (!aLambdaS39S0210000_9.z2) {
                album.setHintText("");
                Effect effect = ((AIGCEffectAlbumActivityJumper) aLambdaS39S0210000_9.l1).LIZLLL;
                if (((effect != null && (hint2 = effect.getHint()) != null && hint2.length() > 0) || (hint2 = strLIZ) != null) && hint2.length() != 0) {
                    album.setAigcLegalHintContent(hint2);
                }
                album.setHintTextSizeSp(Float.valueOf(13.0f));
            }
            if (aLambdaS39S0210000_9.z2) {
                album.setHintText(strLIZ);
            }
        } else {
            if (AICreationAlbumLegalHintKeva.LIZ()) {
                String strLIZ3 = AICreationNewAlbumBottomHint.LIZ();
                if (strLIZ3.length() > 0) {
                    album.setAigcLegalHintContent(strLIZ3);
                }
                album.setHintTextSizeSp(Float.valueOf(11.0f));
                AICreationAlbumLegalHintKeva.LIZIZ();
            } else {
                album.setAigcLegalHintContent("");
            }
            if (aLambdaS39S0210000_9.z2) {
                album.setHintText(strLIZ);
            } else {
                album.setHintText("");
                Effect effect2 = ((AIGCEffectAlbumActivityJumper) aLambdaS39S0210000_9.l1).LIZLLL;
                if (effect2 != null && (hint = effect2.getHint()) != null && hint.length() > 0) {
                    strLIZ = hint;
                } else if (strLIZ != null) {
                }
                if (strLIZ.length() != 0) {
                    album.setTopSubTitleContent(strLIZ);
                }
            }
        }
        if (!DisableAIGCAlbumImageMinSizeCheck.LIZ()) {
            album.setMinSelectSize(new AlbumSelectSize(128, 128, C739390Ssg.LIZJ(R.string.__res_0x7f1180f8)));
            album.setImageRatio(new AlbumImageRatio(4.0f, C739390Ssg.LIZJ(R.string.__res_0x7f1180f8)));
        }
        ShortVideoContext shortVideoContext = ((AIGCEffectAlbumActivityJumper) aLambdaS39S0210000_9.l1).LJIIIIZZ;
        if (shortVideoContext != null) {
            recordInspireModel = shortVideoContext.M6;
        } else {
            recordInspireModel = null;
        }
        album.setRecordInspireModel(recordInspireModel);
        if (C422050Ga0.LIZ() && SettingServiceImpl.LIZ().getAlbumScanPermissionEnable()) {
            album.setRecommendModel(new AlbumRecommendModel("人像", null, "人像", 3));
        }
        if (MaterialFollowupSupportAlbumRecommend.LIZIZ() && SettingServiceImpl.LIZ().getAlbumScanPermissionEnable()) {
            Map<String, Object> map = ((AIGCEffectAlbumActivityJumper) aLambdaS39S0210000_9.l1).LIZIZ.LJIIJ;
            if (map != null) {
                obj2 = map.get("extra_features_json");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof String) {
                str = (String) obj2;
            } else {
                str = null;
            }
            Map<String, Object> map2 = ((AIGCEffectAlbumActivityJumper) aLambdaS39S0210000_9.l1).LIZIZ.LJIIJ;
            if (map2 != null) {
                obj3 = map2.get("extra_fetch_vid_features");
            } else {
                obj3 = null;
            }
            if (obj3 instanceof Boolean) {
                bool = (Boolean) obj3;
            } else {
                bool = null;
            }
            Map<String, Object> map3 = ((AIGCEffectAlbumActivityJumper) aLambdaS39S0210000_9.l1).LIZIZ.LJIIJ;
            if (map3 != null) {
                obj4 = map3.get("extra_item_id");
            } else {
                obj4 = null;
            }
            if (obj4 instanceof String) {
                str2 = (String) obj4;
            } else {
                str2 = null;
            }
            int iLIZLLL = MaterialFollowupSupportAlbumRecommend.LIZLLL();
            if (MaterialFollowupSupportAlbumRecommend.LIZ() && !Intrinsics.areEqual(bool, bool2)) {
                z = true;
            } else {
                z = false;
            }
            album.setSearchTagModel(new AlbumSearchTagModel(3, null, null, str, Integer.valueOf(iLIZLLL), null, Boolean.valueOf(z), bool2, "相关搜索", 4, Boolean.valueOf(!MaterialFollowupSupportAlbumRecommend.LJ()), Integer.valueOf(MaterialFollowupSupportAlbumRecommend.LIZJ()), null, bool, str2));
            C0JX5 c0jx5VideoFeaturesService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).videoFeaturesService();
            if (str == null || str.length() == 0) {
                z2 = true;
            }
            c0jx5VideoFeaturesService.monitorUseVideoFeatures(str2, "ai_creation", !z2, Intrinsics.areEqual(bool, bool2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS39S0210000_9 aLambdaS39S0210000_9, Object obj) {
        AlbumSelectState albumSelectState;
        String strLIZ;
        String hint;
        Object obj2;
        String str;
        Object obj3;
        Boolean bool;
        Object obj4;
        String str2;
        boolean z;
        boolean z2;
        String hint2;
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(44);
        album.setColumnCount(3);
        album.setRecordInspireModel(((AIGCEffectAlbumJumper) aLambdaS39S0210000_9.l1).LJIILJJIL);
        if (aLambdaS39S0210000_9.z2) {
            albumSelectState = AlbumSelectState.ALBUM_SELECT_STATE_ONLY_MULTI_PHOTO;
        } else {
            albumSelectState = AlbumSelectState.ALBUM_SELECT_STATE_ONLY_SINGLE_PHOTO;
        }
        album.setSelectState(Integer.valueOf(albumSelectState.getValue()));
        if (aLambdaS39S0210000_9.z2) {
            if (((Number) ((Pair) aLambdaS39S0210000_9.l0).getFirst()).intValue() >= 1 && ((Number) ((Pair) aLambdaS39S0210000_9.l0).getSecond()).intValue() > 1) {
                strLIZ = ((AIGCEffectAlbumJumper) aLambdaS39S0210000_9.l1).LIZLLL.getString(R.string.__res_0x7f110439, ((Pair) aLambdaS39S0210000_9.l0).getFirst(), ((Pair) aLambdaS39S0210000_9.l0).getSecond());
            } else if (((Number) ((Pair) aLambdaS39S0210000_9.l0).getFirst()).intValue() == 1 && ((Number) ((Pair) aLambdaS39S0210000_9.l0).getSecond()).intValue() == 1) {
                strLIZ = ((AIGCEffectAlbumJumper) aLambdaS39S0210000_9.l1).LIZLLL.getString(R.string.__res_0x7f11043b);
            } else {
                strLIZ = ((AIGCEffectAlbumJumper) aLambdaS39S0210000_9.l1).LIZLLL.getString(R.string.__res_0x7f11043a);
            }
        } else {
            strLIZ = AICreationAlbumHint.LIZ();
        }
        if (MaterialFollowupAlbumAbilityUnified.LIZ()) {
            if (AICreationAlbumLegalHintKeva.LIZ()) {
                String strLIZ2 = AICreationNewAlbumBottomHint.LIZ();
                if (strLIZ2.length() > 0) {
                    album.setAigcLegalHintContent(strLIZ2);
                }
                album.setHintTextSizeSp(Float.valueOf(13.0f));
                AICreationAlbumLegalHintKeva.LIZIZ();
            } else if (!aLambdaS39S0210000_9.z2) {
                album.setHintText("");
                Effect effect = ((AIGCEffectAlbumJumper) aLambdaS39S0210000_9.l1).LJIJJLI;
                if (((effect != null && (hint2 = effect.getHint()) != null && hint2.length() > 0) || (hint2 = strLIZ) != null) && hint2.length() != 0) {
                    album.setAigcLegalHintContent(hint2);
                }
                album.setHintTextSizeSp(Float.valueOf(13.0f));
            }
            if (aLambdaS39S0210000_9.z2) {
                album.setHintText(strLIZ);
            }
        } else {
            if (AICreationAlbumLegalHintKeva.LIZ()) {
                String strLIZ3 = AICreationNewAlbumBottomHint.LIZ();
                if (strLIZ3.length() > 0) {
                    album.setAigcLegalHintContent(strLIZ3);
                }
                album.setHintTextSizeSp(Float.valueOf(11.0f));
                AICreationAlbumLegalHintKeva.LIZIZ();
            } else {
                album.setAigcLegalHintContent("");
            }
            if (aLambdaS39S0210000_9.z2) {
                album.setHintText(strLIZ);
            } else {
                album.setHintText("");
                Effect effect2 = ((AIGCEffectAlbumJumper) aLambdaS39S0210000_9.l1).LJIJJLI;
                if (effect2 != null && (hint = effect2.getHint()) != null && hint.length() > 0) {
                    strLIZ = hint;
                } else if (strLIZ != null) {
                }
                if (strLIZ.length() != 0) {
                    album.setTopSubTitleContent(strLIZ);
                }
            }
        }
        Boolean bool2 = Boolean.TRUE;
        album.setEnableBottomDocker(bool2);
        album.setEnablePermissionTips(bool2);
        if (!DisableAIGCAlbumImageMinSizeCheck.LIZ()) {
            album.setMinSelectSize(new AlbumSelectSize(128, 128, C739390Ssg.LIZJ(R.string.__res_0x7f1180f8)));
            album.setImageRatio(new AlbumImageRatio(4.0f, C739390Ssg.LIZJ(R.string.__res_0x7f1180f8)));
        }
        album.setMaterialSource("");
        if (C422050Ga0.LIZ() && SettingServiceImpl.LIZ().getAlbumScanPermissionEnable()) {
            album.setSearchTabConfig(new SearchTabConfig("人像", new ArrayList(), "人像", AlbumTabSearchType.FACE_SEARCH));
        }
        if (MaterialFollowupSupportAlbumRecommend.LIZIZ() && SettingServiceImpl.LIZ().getAlbumScanPermissionEnable()) {
            Map<String, Object> map = ((AIGCEffectAlbumJumper) aLambdaS39S0210000_9.l1).LIZIZ.LIZIZ;
            if (map != null) {
                obj2 = map.get("extra_features_json");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof String) {
                str = (String) obj2;
            } else {
                str = null;
            }
            Map<String, Object> map2 = ((AIGCEffectAlbumJumper) aLambdaS39S0210000_9.l1).LIZIZ.LIZIZ;
            if (map2 != null) {
                obj3 = map2.get("extra_fetch_vid_features");
            } else {
                obj3 = null;
            }
            if (obj3 instanceof Boolean) {
                bool = (Boolean) obj3;
            } else {
                bool = null;
            }
            Map<String, Object> map3 = ((AIGCEffectAlbumJumper) aLambdaS39S0210000_9.l1).LIZIZ.LIZIZ;
            if (map3 != null) {
                obj4 = map3.get("extra_item_id");
            } else {
                obj4 = null;
            }
            if (obj4 instanceof String) {
                str2 = (String) obj4;
            } else {
                str2 = null;
            }
            AlbumSearchTagType albumSearchTagType = AlbumSearchTagType.JSON;
            int iLIZLLL = MaterialFollowupSupportAlbumRecommend.LIZLLL();
            if (MaterialFollowupSupportAlbumRecommend.LIZ() && !Intrinsics.areEqual(bool, bool2)) {
                z = true;
            } else {
                z = false;
            }
            album.setSearchTagConfig(new SearchTagConfig(4, albumSearchTagType, "", new ArrayList(), Integer.valueOf(iLIZLLL), null, Boolean.valueOf(z), bool2, "相关搜索", Boolean.valueOf(!MaterialFollowupSupportAlbumRecommend.LJ()), Integer.valueOf(MaterialFollowupSupportAlbumRecommend.LIZJ()), null, str, bool, str2));
            C0JX5 c0jx5VideoFeaturesService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).videoFeaturesService();
            if (str != null && str.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            c0jx5VideoFeaturesService.monitorUseVideoFeatures(str2, "ai_creation", true ^ z2, Intrinsics.areEqual(bool, bool2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS39S0210000_9 aLambdaS39S0210000_9, Object obj) {
        AlbumSelectState albumSelectState;
        String strLIZ;
        String hint;
        Object obj2;
        String str;
        Object obj3;
        Boolean bool;
        Object obj4;
        String str2;
        boolean z;
        boolean z2;
        String hint2;
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(57);
        album.setRequestCode(((C422010GZw) aLambdaS39S0210000_9.l1).LIZIZ.LIZIZ);
        album.setColumnCount(3);
        album.setRecordInspireModel(((C422010GZw) aLambdaS39S0210000_9.l1).LJIILJJIL);
        if (aLambdaS39S0210000_9.z2) {
            albumSelectState = AlbumSelectState.ALBUM_SELECT_STATE_ONLY_MULTI_PHOTO;
        } else {
            albumSelectState = AlbumSelectState.ALBUM_SELECT_STATE_ONLY_SINGLE_PHOTO;
        }
        album.setSelectState(Integer.valueOf(albumSelectState.getValue()));
        if (C422040GZz.LIZ() && SettingServiceImpl.LIZ().getAlbumScanPermissionEnable()) {
            album.setRecommendModel(new AlbumRecommendModel("人像", null, "人像", 3));
            album.setShowAlbumSearchBar(Boolean.FALSE);
        }
        if (aLambdaS39S0210000_9.z2) {
            if (((Number) ((Pair) aLambdaS39S0210000_9.l0).getFirst()).intValue() >= 1 && ((Number) ((Pair) aLambdaS39S0210000_9.l0).getSecond()).intValue() > 1) {
                strLIZ = ((C422010GZw) aLambdaS39S0210000_9.l1).LIZ.LIZ.getString(R.string.__res_0x7f110439, ((Pair) aLambdaS39S0210000_9.l0).getFirst(), ((Pair) aLambdaS39S0210000_9.l0).getSecond());
            } else if (((Number) ((Pair) aLambdaS39S0210000_9.l0).getFirst()).intValue() == 1 && ((Number) ((Pair) aLambdaS39S0210000_9.l0).getSecond()).intValue() == 1) {
                strLIZ = ((C422010GZw) aLambdaS39S0210000_9.l1).LIZ.LIZ.getString(R.string.__res_0x7f11043b);
            } else {
                strLIZ = ((C422010GZw) aLambdaS39S0210000_9.l1).LIZ.LIZ.getString(R.string.__res_0x7f11043a);
            }
        } else {
            strLIZ = AICreationAlbumHint.LIZ();
        }
        if (MaterialFollowupAlbumAbilityUnified.LIZ()) {
            if (AICreationAlbumLegalHintKeva.LIZ()) {
                String strLIZ2 = AICreationNewAlbumBottomHint.LIZ();
                if (strLIZ2.length() > 0) {
                    album.setAigcLegalHintContent(strLIZ2);
                }
                album.setHintTextSizeSp(Float.valueOf(13.0f));
                AICreationAlbumLegalHintKeva.LIZIZ();
            } else if (!aLambdaS39S0210000_9.z2) {
                album.setHintText("");
                Effect effect = ((C422010GZw) aLambdaS39S0210000_9.l1).LJIJJ;
                if (((effect != null && (hint2 = effect.getHint()) != null && hint2.length() > 0) || (hint2 = strLIZ) != null) && hint2.length() != 0) {
                    album.setAigcLegalHintContent(hint2);
                }
                album.setHintTextSizeSp(Float.valueOf(13.0f));
            }
            if (aLambdaS39S0210000_9.z2) {
                album.setHintText(strLIZ);
            }
        } else {
            if (AICreationAlbumLegalHintKeva.LIZ()) {
                String strLIZ3 = AICreationNewAlbumBottomHint.LIZ();
                if (strLIZ3.length() > 0) {
                    album.setAigcLegalHintContent(strLIZ3);
                }
                album.setHintTextSizeSp(Float.valueOf(11.0f));
                AICreationAlbumLegalHintKeva.LIZIZ();
            } else {
                album.setAigcLegalHintContent("");
            }
            if (aLambdaS39S0210000_9.z2) {
                album.setHintText(strLIZ);
            } else {
                album.setHintText("");
                Effect effect2 = ((C422010GZw) aLambdaS39S0210000_9.l1).LJIJJ;
                if (effect2 != null && (hint = effect2.getHint()) != null && hint.length() > 0) {
                    strLIZ = hint;
                } else if (strLIZ != null) {
                }
                if (strLIZ.length() != 0) {
                    album.setTopSubTitleContent(strLIZ);
                }
            }
        }
        Boolean bool2 = Boolean.TRUE;
        album.setEnableBottomDocker(bool2);
        album.setEnablePermissionTips(bool2);
        if (!DisableAIGCAlbumImageMinSizeCheck.LIZ()) {
            album.setMinSelectSize(new AlbumSelectSize(128, 128, C739390Ssg.LIZJ(R.string.__res_0x7f1180f8)));
            album.setImageRatio(new AlbumImageRatio(4.0f, C739390Ssg.LIZJ(R.string.__res_0x7f1180f8)));
        }
        album.setMaterialSource("");
        if (C422050Ga0.LIZ() && SettingServiceImpl.LIZ().getAlbumScanPermissionEnable()) {
            album.setSearchTabConfig(new SearchTabConfig("人像", new ArrayList(), "人像", AlbumTabSearchType.FACE_SEARCH));
        }
        if (MaterialFollowupSupportAlbumRecommend.LIZIZ() && SettingServiceImpl.LIZ().getAlbumScanPermissionEnable()) {
            Map<String, Object> map = ((C422010GZw) aLambdaS39S0210000_9.l1).LIZIZ.LIZLLL;
            if (map != null) {
                obj2 = map.get("extra_features_json");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof String) {
                str = (String) obj2;
            } else {
                str = null;
            }
            Map<String, Object> map2 = ((C422010GZw) aLambdaS39S0210000_9.l1).LIZIZ.LIZLLL;
            if (map2 != null) {
                obj3 = map2.get("extra_fetch_vid_features");
            } else {
                obj3 = null;
            }
            if (obj3 instanceof Boolean) {
                bool = (Boolean) obj3;
            } else {
                bool = null;
            }
            Map<String, Object> map3 = ((C422010GZw) aLambdaS39S0210000_9.l1).LIZIZ.LIZLLL;
            if (map3 != null) {
                obj4 = map3.get("extra_item_id");
            } else {
                obj4 = null;
            }
            if (obj4 instanceof String) {
                str2 = (String) obj4;
            } else {
                str2 = null;
            }
            AlbumSearchTagType albumSearchTagType = AlbumSearchTagType.JSON;
            int iLIZLLL = MaterialFollowupSupportAlbumRecommend.LIZLLL();
            if (MaterialFollowupSupportAlbumRecommend.LIZ() && !Intrinsics.areEqual(bool, bool2)) {
                z = true;
            } else {
                z = false;
            }
            album.setSearchTagConfig(new SearchTagConfig(4, albumSearchTagType, "", new ArrayList(), Integer.valueOf(iLIZLLL), null, Boolean.valueOf(z), bool2, "相关搜索", Boolean.valueOf(!MaterialFollowupSupportAlbumRecommend.LJ()), Integer.valueOf(MaterialFollowupSupportAlbumRecommend.LIZJ()), null, str, bool, str2));
            C0JX5 c0jx5VideoFeaturesService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).videoFeaturesService();
            if (str != null && str.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            c0jx5VideoFeaturesService.monitorUseVideoFeatures(str2, "ai_creation", true ^ z2, Intrinsics.areEqual(bool, bool2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0210000_9(DefaultFavoriteStickerEditor defaultFavoriteStickerEditor, Effect effect, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = defaultFavoriteStickerEditor;
        this.l0 = effect;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS39S0210000_9(AIGCLivePhotoServiceTaskBizImpl aIGCLivePhotoServiceTaskBizImpl, AIGCLivePhotoServiceTaskBizImpl aIGCLivePhotoServiceTaskBizImpl2, List<AigcMedia> list, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l1 = aIGCLivePhotoServiceTaskBizImpl;
        this.l0 = aIGCLivePhotoServiceTaskBizImpl2;
        this.z2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS39S0210000_9(AIGCEffectAlbumJumper aIGCEffectAlbumJumper, AIGCEffectAlbumJumper aIGCEffectAlbumJumper2, boolean z, Pair<Integer, Integer> pair) {
        super(1);
        this.$t = pair;
        this.l1 = aIGCEffectAlbumJumper;
        this.z2 = aIGCEffectAlbumJumper2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS39S0210000_9(C0GFD c0gfd, C0GFD c0gfd2, boolean z, Map<String, ? extends Object> map) {
        super(1);
        this.$t = map;
        this.l0 = c0gfd;
        this.z2 = c0gfd2;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS39S0210000_9(C422010GZw c422010GZw, C422010GZw c422010GZw2, boolean z, Pair<Integer, Integer> pair) {
        super(1);
        this.$t = pair;
        this.l1 = c422010GZw;
        this.z2 = c422010GZw2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS39S0210000_9(boolean z, boolean z2, Function2<? super String, ? super String, Unit> function2, Function3<? super Integer, ? super String, ? super String, Unit> function3) {
        super(1);
        this.$t = function3;
        this.z2 = z;
        this.l1 = z2;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS39S0210000_9(boolean z, boolean z2, List<AigcMedia> list, Effect effect) {
        super(1);
        this.$t = effect;
        this.z2 = z;
        this.l1 = z2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0210000_9(boolean z, AICreationModel aICreationModel, AigcMedia aigcMedia, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = aICreationModel;
        this.l0 = aigcMedia;
    }
}
