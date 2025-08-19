package com.ss.android.ugc.aweme.tools.infini.launch;

import X.C0U83;
import X.C699860RQn;
import X.InterfaceC718340Rzp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import com.ss.android.ugc.aweme.property.PublishCoverDefaultConfig;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.pixelplastic.PixelMaterialGCC;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class PixelPlasticPackComposer2NLEModel implements InterfaceC718340Rzp {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(641));

    /* JADX WARN: Removed duplicated region for block: B:142:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0431  */
    @Override // X.InterfaceC718340Rzp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.nle.editor_jni.NLEModel LIZ(com.ss.android.ugc.aweme.services.composer.editor.PackComposer r31, kotlin.Pair<java.lang.Integer, java.lang.Integer> r32, final com.ss.android.ugc.aweme.shortvideo.infini.CreationData r33, final com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r34) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 1246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.launch.PixelPlasticPackComposer2NLEModel.LIZ(com.ss.android.ugc.aweme.services.composer.editor.PackComposer, kotlin.Pair, com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData):com.bytedance.ies.nle.editor_jni.NLEModel");
    }

    public static void LIZIZ(CreationData creationData, InfiniPackData infiniPackData, CKGenericTemplateModel cKGenericTemplateModel, boolean z, int i) {
        Object obj;
        SlideGenericTemplateModel slideGenericTemplateModel;
        GenericTemplateSubType genericTemplateSubType;
        Object obj2;
        String str;
        int index;
        List<PixelMaterialGCC> pixelMaterialGCC;
        String name;
        String name2;
        PixelPlasticContextModel contextModel;
        PixelPlasticEnterFrom mvSource;
        PixelPlasticContextModel contextModel2;
        PixelPlasticEnterFrom mvSource2;
        boolean z2;
        Object obj3;
        MvMobModel mvMobModel;
        Integer numValueOf;
        List<PixelRequireMaterial> pixelMaterialEditInfo;
        Integer numValueOf2;
        List<PixelRequireMaterial> pixelMaterialEditInfo2;
        int i2;
        String name3;
        PixelPlasticContextModel contextModel3;
        PixelPlasticEnterFrom fromMvScene;
        String name4;
        PixelPlasticContextModel contextModel4;
        PixelPlasticEnterFrom fromMvSource;
        InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
        String str2 = null;
        if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
            slideGenericTemplateModel.setApplied(z);
            if (ExtensionKt.LIZIZ(cKGenericTemplateModel)) {
                genericTemplateSubType = GenericTemplateSubType.MusicBeat;
            } else {
                genericTemplateSubType = GenericTemplateSubType.Normal;
            }
            slideGenericTemplateModel.setTemplateSubType(genericTemplateSubType);
            slideGenericTemplateModel.setTemplateId(cKGenericTemplateModel.getTemplate_id());
            slideGenericTemplateModel.setTemplateName(cKGenericTemplateModel.getTitle());
            slideGenericTemplateModel.setType(Long.valueOf(cKGenericTemplateModel.getType()));
            slideGenericTemplateModel.setUseGenericTemplate(true);
            slideGenericTemplateModel.setGenericTemplateStr(GsonUtil.toJson(cKGenericTemplateModel));
            Map<String, Object> business_data = cKGenericTemplateModel.getBusiness_data();
            if (business_data != null) {
                obj2 = business_data.get("music_id");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof String) {
                str = (String) obj2;
            } else {
                str = null;
            }
            slideGenericTemplateModel.setMusicId(str);
            slideGenericTemplateModel.setRequestId(cKGenericTemplateModel.getReq_id());
            int i3 = 0;
            slideGenericTemplateModel.setConvertToClips(false);
            if (!CreationReviewerExtKt.LIZIZ(creationData) && !CreationReviewerExtKt.LLLILZJ(creationData)) {
                index = GenericTemplateScene.Follow.getIndex();
            } else {
                index = GenericTemplateScene.MultiToOne.getIndex();
            }
            slideGenericTemplateModel.setScene(index);
            PixelPlasticModel pixelPlasticModel = creationData.getPixelPlasticModel();
            if (pixelPlasticModel != null) {
                pixelMaterialGCC = pixelPlasticModel.getPixelMaterialGCC();
            } else {
                pixelMaterialGCC = null;
            }
            slideGenericTemplateModel.setPixelMaterialGCC(pixelMaterialGCC);
            slideGenericTemplateModel.setMvSlotCnt(Integer.valueOf(i));
            if (StringExtKt.isNotNullOrEmpty(CreationReviewerExtKt.LJJJJJ(creationData, infiniPackData))) {
                slideGenericTemplateModel.setMvSource(CreationReviewerExtKt.LJJJJJ(creationData, infiniPackData));
                MvMobModel mvMobModel2 = slideGenericTemplateModel.getMvMobModel();
                if (mvMobModel2 != null) {
                    mvMobModel2.setMvSource(CreationReviewerExtKt.LJJJJJ(creationData, infiniPackData));
                }
            } else {
                PixelPlasticModel pixelPlasticModel2 = creationData.getPixelPlasticModel();
                if (pixelPlasticModel2 != null && (contextModel2 = pixelPlasticModel2.getContextModel()) != null && (mvSource2 = contextModel2.getMvSource()) != null) {
                    name = mvSource2.getName();
                } else {
                    name = null;
                }
                slideGenericTemplateModel.setMvSource(name);
                MvMobModel mvMobModel3 = slideGenericTemplateModel.getMvMobModel();
                if (mvMobModel3 != null) {
                    PixelPlasticModel pixelPlasticModel3 = creationData.getPixelPlasticModel();
                    if (pixelPlasticModel3 != null && (contextModel = pixelPlasticModel3.getContextModel()) != null && (mvSource = contextModel.getMvSource()) != null) {
                        name2 = mvSource.getName();
                    } else {
                        name2 = null;
                    }
                    mvMobModel3.setMvSource(name2);
                }
            }
            if (!CreationReviewerExtKt.LIZIZ(creationData) && !CreationReviewerExtKt.LLLILZJ(creationData)) {
                slideGenericTemplateModel.setFromMVId(slideGenericTemplateModel.getTemplateId());
                MvMobModel mvMobModel4 = slideGenericTemplateModel.getMvMobModel();
                if (mvMobModel4 != null) {
                    mvMobModel4.setFromMVId(slideGenericTemplateModel.getTemplateId());
                }
            }
            MvMobModel mvMobModel5 = slideGenericTemplateModel.getMvMobModel();
            if (mvMobModel5 != null) {
                PixelPlasticModel pixelPlasticModel4 = creationData.getPixelPlasticModel();
                if (pixelPlasticModel4 != null && (contextModel4 = pixelPlasticModel4.getContextModel()) != null && (fromMvSource = contextModel4.getFromMvSource()) != null) {
                    name4 = fromMvSource.getName();
                } else {
                    name4 = null;
                }
                mvMobModel5.setFromMvSource(name4);
            }
            MvMobModel mvMobModel6 = slideGenericTemplateModel.getMvMobModel();
            if (mvMobModel6 != null) {
                mvMobModel6.setTemplateSubType(C0U83.LJIIIIZZ(cKGenericTemplateModel));
            }
            String loki_id = cKGenericTemplateModel.getLoki_id();
            if (loki_id != null && !StringsKt__StringsKt.isBlank(loki_id)) {
                z2 = false;
            } else {
                z2 = true;
            }
            String str3 = "0";
            if (!z2 && !Intrinsics.areEqual("0", cKGenericTemplateModel.getLoki_id())) {
                slideGenericTemplateModel.setTemplateLokiId(cKGenericTemplateModel.getLoki_id());
            }
            MvMobModel mvMobModel7 = slideGenericTemplateModel.getMvMobModel();
            if (mvMobModel7 != null) {
                PixelPlasticModel pixelPlasticModel5 = creationData.getPixelPlasticModel();
                if (pixelPlasticModel5 != null && (contextModel3 = pixelPlasticModel5.getContextModel()) != null && (fromMvScene = contextModel3.getFromMvScene()) != null) {
                    name3 = fromMvScene.getName();
                } else {
                    name3 = null;
                }
                mvMobModel7.setFromMvScene(name3);
            }
            MvMobModel mvMobModel8 = slideGenericTemplateModel.getMvMobModel();
            if (mvMobModel8 != null) {
                PixelPlasticModel pixelPlasticModel6 = creationData.getPixelPlasticModel();
                if (pixelPlasticModel6 != null && (pixelMaterialEditInfo2 = pixelPlasticModel6.getPixelMaterialEditInfo()) != null) {
                    if ((pixelMaterialEditInfo2 instanceof Collection) && pixelMaterialEditInfo2.isEmpty()) {
                        i2 = 0;
                    } else {
                        Iterator<T> it = pixelMaterialEditInfo2.iterator();
                        i2 = 0;
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(((PixelRequireMaterial) it.next()).isLiveMode(), Boolean.TRUE) && (i2 = i2 + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    numValueOf2 = Integer.valueOf(i2);
                } else {
                    numValueOf2 = null;
                }
                mvMobModel8.setLiveCntActive(numValueOf2);
            }
            MvMobModel mvMobModel9 = slideGenericTemplateModel.getMvMobModel();
            if (mvMobModel9 != null) {
                PixelPlasticModel pixelPlasticModel7 = creationData.getPixelPlasticModel();
                if (pixelPlasticModel7 != null && (pixelMaterialEditInfo = pixelPlasticModel7.getPixelMaterialEditInfo()) != null) {
                    if (!(pixelMaterialEditInfo instanceof Collection) || !pixelMaterialEditInfo.isEmpty()) {
                        Iterator<T> it2 = pixelMaterialEditInfo.iterator();
                        i3 = 0;
                        while (it2.hasNext()) {
                            if (((PixelRequireMaterial) it2.next()).isLiveMode() != null && (i3 = i3 + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    numValueOf = Integer.valueOf(i3);
                } else {
                    numValueOf = null;
                }
                mvMobModel9.setLiveCntTotal(numValueOf);
            }
            Map<String, Object> business_data2 = cKGenericTemplateModel.getBusiness_data();
            if (business_data2 != null && (obj3 = business_data2.get("provider")) != null && (mvMobModel = slideGenericTemplateModel.getMvMobModel()) != null) {
                mvMobModel.setProvider(String.valueOf(NumberOperationKt.toInt(obj3)));
            }
            if (!CreationReviewerExtKt.LIZIZ(creationData) && !CreationReviewerExtKt.LLLILZJ(creationData)) {
                str3 = ProfileManager.VERSION;
            }
            slideGenericTemplateModel.setImprPosition(str3);
        }
        float fLIZIZ = PublishCoverDefaultConfig.LIZIZ();
        Map<String, Object> business_data3 = cKGenericTemplateModel.getBusiness_data();
        if (business_data3 != null) {
            obj = business_data3.get(MiPushMessage.KEY_EXTRA);
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str2 = (String) obj;
        }
        InfiniEditEffectData editPageEffectData2 = infiniPackData.getEditPageEffectData();
        if (editPageEffectData2 != null) {
            editPageEffectData2.setCoverTimestamp(Float.valueOf(C699860RQn.LIZ(fLIZIZ, str2)));
        }
        CreationReviewerExtKt.Y(creationData);
    }
}
