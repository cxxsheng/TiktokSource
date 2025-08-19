package com.ss.android.ugc.aweme.pixelplastic.album;

import X.AbstractC422060Ga1;
import X.C0JX5;
import X.C2252381Cz3;
import X.C2268221DjV;
import X.C681840Qi3;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.album.settings.MaterialFollowupAlbumAbilityUnified;
import com.ss.android.ugc.aweme.album.settings.MaterialFollowupSupportAlbumRecommend;
import com.ss.android.ugc.aweme.album.settings.TemplateFollowupSupportShoot;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumRecommendModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraCreationType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFeatureType;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraFlowType;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.android.ugc.aweme.template.EnableGenericTemplateSupportLivePhoto;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticExtra;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PixelPlasticEnterAlbumAction extends AbstractC422060Ga1 {
    public final Activity LIZ;
    public final PixelPlasticModel LIZIZ;
    public final Map<String, Object> LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final Map<String, Object> LJI;

    @Override // X.AbstractC422060Ga1
    public final void LIZ() {
        ISocialCameraFollowShootService.EnterFrom enterFrom;
        Object obj;
        Object obj2;
        RecordInspireModel recordInspireModel;
        String shootEnterDetailMethod;
        Object obj3;
        Object obj4;
        Object obj5;
        Creation creation;
        LandingStrategy landingStrategy;
        LandingStrategy landingStrategy2;
        String scheme;
        String scheme2;
        LandingStrategy landingStrategy3;
        AiPortraitModelListResponse aiPortraitModelListResponse;
        Object obj6;
        String str;
        Object obj7;
        Boolean bool;
        Object obj8;
        String str2;
        boolean z;
        AlbumSearchTagModel albumSearchTagModel;
        String str3;
        Object obj9;
        Creation creation2;
        boolean z2 = false;
        if (Intrinsics.areEqual(this.LIZIZ.getContextModel().getMvSource(), PixelPlasticEnterFrom.MusicDetail.INSTANCE) && !Intrinsics.areEqual(this.LIZIZ.getContextModel().getEnterFrom(), "music_feed")) {
            enterFrom = ISocialCameraFollowShootService.EnterFrom.MUSIC_DETAIL;
        } else {
            enterFrom = ISocialCameraFollowShootService.EnterFrom.PIXEL_PLASTIC;
        }
        String string = null;
        if (C2252381Cz3.LIZIZ.LJ().LJIIIZ(this.LIZIZ.getMvId(), this.LIZIZ.getContextModel().getShootWay(), enterFrom)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<String, Object> map = this.LIZJ;
            if (map != null) {
                Object obj10 = map.get("trends_page_sucai_type");
                if ((obj10 instanceof String) && obj10 != null) {
                    linkedHashMap.put("trends_page_sucai_type", obj10);
                }
                Object obj11 = map.get("shoot_enter_method");
                if ((obj11 instanceof String) && obj11 != null) {
                    linkedHashMap.put("shoot_enter_method", obj11);
                }
                Object obj12 = map.get("pass_through_mob_params");
                if (obj12 != null && (obj12 instanceof Map)) {
                    for (Map.Entry entry : ((Map) obj12).entrySet()) {
                        linkedHashMap.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                    }
                }
            }
            Map<String, Object> map2 = this.LIZJ;
            if (map2 != null) {
                obj9 = map2.get("creation");
            } else {
                obj9 = null;
            }
            if (obj9 instanceof Creation) {
                creation2 = (Creation) obj9;
            } else {
                creation2 = null;
            }
            Creation creation3 = CreationDslKt.creation(new ALambdaS232S0300000_9(creation2, (Creation) this, (PixelPlasticEnterAlbumAction) linkedHashMap, (Map<String, String>) 12));
            C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
            c2252381Cz3.LIZLLL().LJII(creation3, new SocialCameraConfig(SocialCameraCreationType.FOLLOW_SHOOT, SocialCameraFeatureType.FOLLOW_SHOOT, SocialCameraFlowType.FOLLOW_SHOOT), null);
            c2252381Cz3.LIZLLL().LJIILIIL(this.LIZ, creation3);
            return;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map<String, Object> map3 = this.LIZJ;
        if (map3 != null) {
            Object obj13 = map3.get("trends_page_sucai_type");
            if ((obj13 instanceof String) && obj13 != null) {
                linkedHashMap2.put("trends_page_sucai_type", obj13);
            }
            Object obj14 = map3.get("shoot_enter_method");
            if ((obj14 instanceof String) && obj14 != null) {
                linkedHashMap2.put("shoot_enter_method", obj14);
            }
            Object obj15 = map3.get("pass_through_mob_params");
            if (obj15 != null && (obj15 instanceof Map)) {
                for (Map.Entry entry2 : ((Map) obj15).entrySet()) {
                    linkedHashMap2.put(String.valueOf(entry2.getKey()), String.valueOf(entry2.getValue()));
                }
            }
        }
        String params = FormatExtensionKtKt.toJSONString(linkedHashMap2);
        C681840Qi3 c681840Qi3 = new C681840Qi3(49);
        c681840Qi3.LIZLLL = this.LIZIZ.getContextModel().getEnterFrom();
        c681840Qi3.LJJIFFI(this.LIZIZ.getContextModel().getAlbumPrevPage());
        String creationId = this.LIZIZ.getContextModel().getCreationId();
        if (creationId == null) {
            creationId = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(creationId, "toString(...)");
        }
        c681840Qi3.LIZIZ = creationId;
        c681840Qi3.LJ(3);
        c681840Qi3.LJIL(this.LIZIZ);
        c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_REPEAT);
        c681840Qi3.LIZJ = this.LIZIZ.getContextModel().getShootWay();
        Map<String, Object> map4 = this.LIZJ;
        if (map4 != null) {
            obj = map4.get("activity_mob_json");
        } else {
            obj = null;
        }
        if ((obj instanceof String) && (str3 = (String) obj) != null) {
            c681840Qi3.LIZ.putString("activity_mob_json", str3);
        }
        Map<String, Object> map5 = this.LIZJ;
        if (map5 != null) {
            obj2 = map5.get("extra_record_inspire_model");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof RecordInspireModel) {
            recordInspireModel = (RecordInspireModel) obj2;
        } else {
            recordInspireModel = null;
        }
        c681840Qi3.LIZ.putParcelable("extra_record_inspire_model", recordInspireModel);
        if (this.LIZLLL) {
            c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_MULTI_PHOTO);
        }
        String plusIconType = this.LIZIZ.getContextModel().getPlusIconType();
        if (plusIconType != null) {
            c681840Qi3.LIZ.putString("extra_plus_icon_type", plusIconType);
        }
        if (EnableGenericTemplateSupportLivePhoto.LIZ()) {
            c681840Qi3.LIZ(true);
            c681840Qi3.LJJIIJZLJL(true);
        }
        Intrinsics.checkNotNullParameter(params, "params");
        c681840Qi3.LJIIZILJ = params;
        PixelPlasticExtra extra = this.LIZIZ.getContextModel().getExtra();
        if (extra == null || (shootEnterDetailMethod = extra.getShootEnterDetailMethod()) == null) {
            shootEnterDetailMethod = "";
        }
        c681840Qi3.LJIILJJIL = shootEnterDetailMethod;
        if (MaterialFollowupAlbumAbilityUnified.LIZ() && SettingServiceImpl.LIZ().getAlbumScanPermissionEnable() && this.LJ) {
            c681840Qi3.LJJII(new AlbumRecommendModel("人像", null, "人像", 3));
        }
        if (MaterialFollowupSupportAlbumRecommend.LIZIZ() && SettingServiceImpl.LIZ().getAlbumScanPermissionEnable()) {
            Map<String, Object> map6 = this.LJI;
            if (map6 != null) {
                obj6 = map6.get("extra_features_json");
            } else {
                obj6 = null;
            }
            if (obj6 instanceof String) {
                str = (String) obj6;
            } else {
                str = null;
            }
            Map<String, Object> map7 = this.LJI;
            if (map7 != null) {
                obj7 = map7.get("extra_fetch_vid_features");
            } else {
                obj7 = null;
            }
            if (obj7 instanceof Boolean) {
                bool = (Boolean) obj7;
            } else {
                bool = null;
            }
            Map<String, Object> map8 = this.LJI;
            if (map8 != null) {
                obj8 = map8.get("extra_item_id");
            } else {
                obj8 = null;
            }
            if (obj8 instanceof String) {
                str2 = (String) obj8;
            } else {
                str2 = null;
            }
            if (this.LJFF) {
                String strLIZ = StyleRecommendTextManager.LIZ(13);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append("“人像”");
                String strRelease = StringBuilderCache.release(sb);
                Boolean bool2 = Boolean.FALSE;
                albumSearchTagModel = new AlbumSearchTagModel(1, "人像", null, null, null, strRelease, bool2, bool2, null, 4, Boolean.TRUE, null, null, null, null);
            } else {
                int iLIZLLL = MaterialFollowupSupportAlbumRecommend.LIZLLL();
                if (MaterialFollowupSupportAlbumRecommend.LIZ() && !Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    z = true;
                } else {
                    z = false;
                }
                albumSearchTagModel = new AlbumSearchTagModel(3, null, null, str, Integer.valueOf(iLIZLLL), null, Boolean.valueOf(z), Boolean.TRUE, "相关搜索", 4, Boolean.valueOf(!MaterialFollowupSupportAlbumRecommend.LJ()), Integer.valueOf(MaterialFollowupSupportAlbumRecommend.LIZJ()), null, bool, str2);
            }
            c681840Qi3.LJJIII(albumSearchTagModel);
            C0JX5 c0jx5VideoFeaturesService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).videoFeaturesService();
            if (str == null || str.length() == 0) {
                z2 = true;
            }
            c0jx5VideoFeaturesService.monitorUseVideoFeatures(str2, "video_template", !z2, Intrinsics.areEqual(bool, Boolean.TRUE));
        }
        if (TemplateFollowupSupportShoot.LIZ()) {
            c681840Qi3.LJIIIZ(true);
        }
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        Map<String, Object> map9 = this.LIZJ;
        if (map9 != null) {
            obj3 = map9.get("ai_creation_multi_lora_portrait_data");
        } else {
            obj3 = null;
        }
        if ((obj3 instanceof AiPortraitModelListResponse) && (aiPortraitModelListResponse = (AiPortraitModelListResponse) obj3) != null) {
            bundleLIZLLL.putParcelable("ai_creation_multi_lora_portrait_data", aiPortraitModelListResponse);
        }
        Map<String, Object> map10 = this.LIZJ;
        if (map10 != null && (obj5 = map10.get("creation")) != null && (obj5 instanceof Creation) && (creation = (Creation) obj5) != null) {
            bundleLIZLLL.putSerializable("creation", creation);
            PublishComposer publish = creation.getPublish();
            if (publish != null && (landingStrategy = publish.getLandingStrategy()) != null) {
                boolean noLanding = landingStrategy.getNoLanding();
                bundleLIZLLL.putBoolean("extra_publish_no_landing", noLanding);
                if (noLanding) {
                    PublishNoLandingStack.Companion companion = PublishNoLandingStack.Companion;
                    PublishComposer publish2 = creation.getPublish();
                    if (publish2 != null && (landingStrategy3 = publish2.getLandingStrategy()) != null) {
                        scheme2 = landingStrategy3.getScheme();
                    } else {
                        scheme2 = null;
                    }
                    bundleLIZLLL.putSerializable("extra_publish_no_landing_stack", companion.getPublishNoLandingStack(scheme2));
                }
                PublishComposer publish3 = creation.getPublish();
                if (publish3 != null && (landingStrategy2 = publish3.getLandingStrategy()) != null && (scheme = landingStrategy2.getScheme()) != null) {
                    bundleLIZLLL.putString("extra_publish_no_landing_schema", scheme);
                }
            }
        } else {
            bundleLIZLLL.putSerializable("creation", CreationDslKt.creation(new ALambdaS893S0100000_9(this, 257)));
        }
        Map<String, Object> map11 = this.LIZJ;
        if (map11 != null && (obj4 = map11.get("extra_inspire_category_id")) != null) {
            string = obj4.toString();
        }
        bundleLIZLLL.putString("key_inspire_category_id", string);
        C2268221DjV.LIZ().LJJLIIIIJ().startChooseMediaActivity(this.LIZ, bundleLIZLLL);
    }

    public PixelPlasticEnterAlbumAction(Activity activity, PixelPlasticModel model, Map<String, ? extends Object> map, boolean z, boolean z2, boolean z3, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = activity;
        this.LIZIZ = model;
        this.LIZJ = map;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = map2;
    }
}
