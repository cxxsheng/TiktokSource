package kotlin.jvm.internal;

import X.C0QW5;
import X.C0S6T;
import X.C0TDB;
import X.C0U9H;
import X.C1G59;
import X.C2268221DjV;
import X.C524530Kau;
import X.C693630R2o;
import X.C745370T5o;
import X.C745380T5p;
import X.C746740TAv;
import X.C747080TCd;
import X.C753240TZv;
import X.C760560Tlj;
import X.C771820U9h;
import X.InterfaceC741680SwN;
import X.InterfaceC744940T3x;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarColorOptExperiment;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.privacy.DismissAction;
import com.ss.android.ugc.aweme.privacy.model.PrivacyConstants;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineConfig;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.setting.CameraAnchorsSupportCancelSwitch;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIImageRecoveryData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.repository.params.DataInfos;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverEditActivity;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.next.InfiniNextComponent;
import com.ss.android.ugc.aweme.tools.infini.next.PublishAnchorDataProcessor;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.ugc.aweme.commerce.Mission;
import com.ss.ugc.aweme.creative.CoverClipParams;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public class ALambdaS46S0210000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS46S0210000_18 aLambdaS46S0210000_18, Object obj) {
        InfiniComposer infini = (InfiniComposer) obj;
        Intrinsics.checkNotNullParameter(infini, "$this$infini");
        infini.pack(new ALambdaS46S0210000_18((InfiniPackData) aLambdaS46S0210000_18.l0, (CoverEditActivity) aLambdaS46S0210000_18.l1, aLambdaS46S0210000_18.z2, 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS46S0210000_18 aLambdaS46S0210000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", C753240TZv.LIZ((BaseShortVideoContext) aLambdaS46S0210000_18.l1));
        creativeMobEvent.appendParam("type", ((PublicationExamineConfig) aLambdaS46S0210000_18.l0).getItemType());
        if (aLambdaS46S0210000_18.z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "2";
        }
        creativeMobEvent.appendParam("popup_type", str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS46S0210000_18 aLambdaS46S0210000_18, Object obj) {
        CreationData creationData = (CreationData) obj;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (!aLambdaS46S0210000_18.z2 && CameraAnchorsSupportCancelSwitch.INSTANCE.isOpen()) {
            InfiniNextComponent infiniNextComponent = (InfiniNextComponent) aLambdaS46S0210000_18.l1;
            PublishAnchorDataProcessor publishAnchorDataProcessor = infiniNextComponent.E;
            InterfaceC741680SwN interfaceC741680SwNR5 = infiniNextComponent.z0().r5();
            publishAnchorDataProcessor.getClass();
            PublishAnchorDataProcessor.LIZ(creationData, interfaceC741680SwNR5);
        }
        ((Function1) aLambdaS46S0210000_18.l0).invoke(creationData);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS46S0210000_18 aLambdaS46S0210000_18, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = ((ChapterMob) aLambdaS46S0210000_18.l1).LIZ();
        if (aLambdaS46S0210000_18.z2) {
            str = "select";
        } else {
            str = "cancel";
        }
        eventMapBuilderLIZ.appendParam("action_type", str);
        boolean enable = ChapterSeekBarColorOptExperiment.INSTANCE.getEnable();
        String str3 = ProfileManager.VERSION;
        if (!enable) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderLIZ.appendParam("is_color_filled", str2);
        Boolean bool = (Boolean) aLambdaS46S0210000_18.l0;
        if (bool != null) {
            if (!bool.booleanValue()) {
                str3 = "0";
            }
            eventMapBuilderLIZ.appendParam("is_create_chapter", str3);
        }
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS46S0210000_18 aLambdaS46S0210000_18, Object obj) {
        DismissAction action = (DismissAction) obj;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action == DismissAction.CONFIRM) {
            ((C747080TCd) aLambdaS46S0210000_18.l1).c.setChecked(!r1.LJIIIZ());
            ((C746740TAv) aLambdaS46S0210000_18.l0).LJFF.invoke(Boolean.valueOf(((C747080TCd) aLambdaS46S0210000_18.l1).c.LJIIIZ()));
            CreativeMonitorExperiment.LJII("allow_download_notify_click", new ALambdaS87S0110000_17(aLambdaS46S0210000_18.z2, (C746740TAv) aLambdaS46S0210000_18.l0, 7));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS46S0210000_18 aLambdaS46S0210000_18, Object obj) {
        C771820U9h setState = (C771820U9h) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        C0U9H c0u9h = (C0U9H) aLambdaS46S0210000_18.l1;
        return C771820U9h.LIZ(setState, null, null, null, null, new C693630R2o(c0u9h), null, new C693630R2o(new Triple(Integer.valueOf(c0u9h.LIZLLL), -1, Integer.valueOf(((Ref.IntRef) aLambdaS46S0210000_18.l0).element))), null, null, null, new C693630R2o(Boolean.valueOf(aLambdaS46S0210000_18.z2)), null, null, 28351);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS46S0210000_18 aLambdaS46S0210000_18, Object obj) {
        List<CKGenericTemplateModel> listEmptyList;
        DataInfos default_data;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, "pixel_image_template");
        creativeMobEvent.appendParam("success", aLambdaS46S0210000_18.z2 ? 1 : 0);
        InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent = (InfiniSlideSlipBottomStickerComponent) aLambdaS46S0210000_18.l1;
        GenericTemplatePanelData genericTemplatePanelData = (GenericTemplatePanelData) aLambdaS46S0210000_18.l0;
        infiniSlideSlipBottomStickerComponent.getClass();
        if (genericTemplatePanelData == null || (default_data = genericTemplatePanelData.getDefault_data()) == null || (listEmptyList = default_data.getTemplate_list()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator<T> it = listEmptyList.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (GenericTemplateExtKt.isPixelImageTypeOfGenericTemplate(Integer.valueOf((int) ((CKGenericTemplateModel) it.next()).getType()))) {
                i++;
            } else {
                i2++;
            }
        }
        Pair pair = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        creativeMobEvent.appendParam("pixel_template_cont", iIntValue);
        creativeMobEvent.appendParam("effect_count", iIntValue2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS46S0210000_18 aLambdaS46S0210000_18, Object obj) {
        String str;
        String id;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        CreateBaseAwemeResponse createBaseAwemeResponse = (CreateBaseAwemeResponse) aLambdaS46S0210000_18.l0;
        String str2 = "";
        if (createBaseAwemeResponse == null || (str = createBaseAwemeResponse.itemAwemeId) == null) {
            str = "";
        }
        creativeMobEvent.appendParam("item_id", str);
        creativeMobEvent.appendParam("author_id", C2268221DjV.LIZ().getAccountService().getCurUser().getUid());
        creativeMobEvent.appendParam("is_reedit", 0);
        creativeMobEvent.appendParam("status", aLambdaS46S0210000_18.z2 ? 1 : 0);
        Mission mission = ((InterfaceC744940T3x) aLambdaS46S0210000_18.l1).getCommerceModel().getMission();
        if (mission != null) {
            id = mission.getId();
        } else {
            id = null;
        }
        creativeMobEvent.appendParam("star_type", !C745380T5p.LIZ(id) ? 1 : 0);
        EditPermissionModel editPermissionModel = ((InterfaceC744940T3x) aLambdaS46S0210000_18.l1).getEditPermissionModel();
        String creationId = ((InterfaceC744940T3x) aLambdaS46S0210000_18.l1).getEditContextModel().getCreationId();
        if (creationId != null) {
            str2 = creationId;
        }
        C745370T5o c745370T5o = new C745370T5o(str2);
        Intrinsics.checkNotNullParameter(editPermissionModel, "<this>");
        creativeMobEvent.appendParam("douyin_visibility", PrivacyPermissionService.LIZIZ.LJJJLZIJ(Integer.valueOf(C0TDB.LIZJ(editPermissionModel, AwemePermissionDependScene.GET_MOB_TEXT, c745370T5o))));
        String str3 = PrivacyConstants.INSTANCE.getSXgPermissionMobReflectMap().get(((InterfaceC744940T3x) aLambdaS46S0210000_18.l1).getEditPermissionModel().getXgPrivateType());
        if (str3 == null) {
            str3 = "public";
        }
        creativeMobEvent.appendParam("xigua_visibility", str3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS46S0210000_18 aLambdaS46S0210000_18, Object obj) {
        String coverUrl;
        CreationData creationData;
        InfiniPackData infiniPackData;
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        int iIntValue;
        int iIntValue2;
        AIImageRecoveryData aIImageRecoveryDataLIZ;
        InfiniClipOriginalData originalData;
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        InfiniPackData infiniPackData2 = (InfiniPackData) aLambdaS46S0210000_18.l0;
        String strLJ = null;
        if (infiniPackData2 != null) {
            coverUrl = infiniPackData2.getCoverUrl();
        } else {
            coverUrl = null;
        }
        if ((coverUrl == null || coverUrl.length() == 0) && (creationData = ((CoverEditActivity) aLambdaS46S0210000_18.l1).h) != null && CreationReviewerExtKt.LLLLLLLZIL(creationData) && (infiniPackData = (InfiniPackData) aLambdaS46S0210000_18.l0) != null) {
            CreationData creationData2 = ((CoverEditActivity) aLambdaS46S0210000_18.l1).h;
            if (creationData2 != null) {
                strLJ = CoverExtKt.LJ(creationData2);
            }
            infiniPackData.setCoverUrl(strLJ);
        }
        pack.setType(InfiniPackMode.SINGLE_IMAGE);
        boolean z = aLambdaS46S0210000_18.z2;
        InfiniPackData infiniPackData3 = (InfiniPackData) aLambdaS46S0210000_18.l0;
        if (infiniPackData3 != null && (originDataList = infiniPackData3.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null) {
            if (z && (aIImageRecoveryDataLIZ = C760560Tlj.LIZ(infiniPackData3)) != null && (originalData = aIImageRecoveryDataLIZ.getOriginalData()) != null) {
                infiniClipOriginalData = originalData;
            }
            ClipComposer clipComposer = new ClipComposer();
            clipComposer.setType(InfiniResourceMode.IMAGE);
            String strLJIIIZ = CoverExtKt.LJIIIZ(infiniPackData3);
            clipComposer.setFileUri(strLJIIIZ);
            clipComposer.setFileUrl(strLJIIIZ);
            C0S6T c0s6t = C0S6T.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("usableCoverUrl:");
            sb.append(strLJIIIZ);
            C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb));
            Pair<Integer, Integer> pairLIZ = C524530Kau.LIZ(strLJIIIZ);
            if (infiniPackData3.getCoverModel().getPickFrameInfo() != null) {
                CoverClipParams pickFrameInfo = infiniPackData3.getCoverModel().getPickFrameInfo();
                if (pickFrameInfo != null) {
                    iIntValue = pickFrameInfo.getDraftCoverWidth();
                } else {
                    iIntValue = pairLIZ.getFirst().intValue();
                }
                clipComposer.setOriginWidth(iIntValue);
                CoverClipParams pickFrameInfo2 = infiniPackData3.getCoverModel().getPickFrameInfo();
                if (pickFrameInfo2 != null) {
                    iIntValue2 = pickFrameInfo2.getDraftCoverHeight();
                } else {
                    iIntValue2 = pairLIZ.getSecond().intValue();
                }
                clipComposer.setOriginHeight(iIntValue2);
            } else {
                clipComposer.setOriginWidth(pairLIZ.getFirst().intValue());
                clipComposer.setOriginHeight(pairLIZ.getSecond().intValue());
            }
            C0QW5 c0qw5LIZLLL = FileMetaInfoQueryManager.LIZLLL(36, strLJIIIZ, false);
            clipComposer.setOriginOrientation(c0qw5LIZLLL.LIZLLL);
            clipComposer.setOriginRotation(c0qw5LIZLLL.LJ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("originWidth:");
            sb2.append(clipComposer.getOriginWidth());
            sb2.append(":originHeight:");
            sb2.append(clipComposer.getOriginHeight());
            sb2.append(":originOrientation:");
            sb2.append(clipComposer.getOriginOrientation());
            sb2.append(":originRotation:");
            sb2.append(clipComposer.getOriginRotation());
            C1G59.LJIILIIL(c0s6t, StringBuilderCache.release(sb2));
            clipComposer.setOriginMimeType(infiniClipOriginalData.getOriginMimeType());
            clipComposer.setOriginFileSize(infiniClipOriginalData.getOriginFileSize());
            clipComposer.setOriginBitrate(infiniClipOriginalData.getOriginBitrate());
            clipComposer.setOriginFps(infiniClipOriginalData.getOriginFps());
            clipComposer.setOriginCodeId(infiniClipOriginalData.getOriginCodeId());
            clipComposer.setHDR(infiniClipOriginalData.isHDR());
            clipComposer.setNeedTranscode(infiniClipOriginalData.getNeedTranscode());
            clipComposer.setFastImport(infiniClipOriginalData.isFastImport());
            clipComposer.setDuration(infiniClipOriginalData.getDuration());
            clipComposer.setEndTime(infiniClipOriginalData.getDuration());
            clipComposer.setLivePhoto(infiniClipOriginalData.getLivePhoto());
            pack.addClip(clipComposer);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0210000_18(C747080TCd c747080TCd, C746740TAv c746740TAv, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = c747080TCd;
        this.l0 = c746740TAv;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0210000_18(CreateBaseAwemeResponse createBaseAwemeResponse, boolean z, InterfaceC744940T3x interfaceC744940T3x, int i) {
        super(1);
        this.$t = i;
        this.l0 = createBaseAwemeResponse;
        this.z2 = z;
        this.l1 = interfaceC744940T3x;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0210000_18(InfiniPackData infiniPackData, CoverEditActivity coverEditActivity, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniPackData;
        this.l1 = coverEditActivity;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0210000_18(C0U9H c0u9h, Ref.IntRef intRef, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0u9h;
        this.l0 = intRef;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0210000_18(BaseShortVideoContext baseShortVideoContext, PublicationExamineConfig publicationExamineConfig, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseShortVideoContext;
        this.l0 = publicationExamineConfig;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0210000_18(ChapterMob chapterMob, boolean z, Boolean bool, int i) {
        super(1);
        this.$t = i;
        this.l1 = chapterMob;
        this.z2 = z;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS46S0210000_18(boolean z, boolean z2, InfiniNextComponent infiniNextComponent, Function1<? super CreationData, Unit> function1) {
        super(1);
        this.$t = function1;
        this.z2 = z;
        this.l1 = z2;
        this.l0 = infiniNextComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS46S0210000_18(boolean z, InfiniSlideSlipBottomStickerComponent infiniSlideSlipBottomStickerComponent, GenericTemplatePanelData genericTemplatePanelData, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = infiniSlideSlipBottomStickerComponent;
        this.l0 = genericTemplatePanelData;
    }
}
