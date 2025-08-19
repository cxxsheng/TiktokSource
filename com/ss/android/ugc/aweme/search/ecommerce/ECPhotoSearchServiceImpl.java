package com.ss.android.ugc.aweme.search.ecommerce;

import com.bytedance.android.ec.common.api.search.vision.IECPhotoSearchService;
import com.bytedance.android.ec.common.api.search.vision.IPhotoSearchPanel;
import com.bytedance.android.ec.common.api.search.vision.IPhotoSearchPanelListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import com.ss.android.ugc.aweme.search.vision.result.panel.PhotoSearchInFlowPanel;
import java.util.Map;

/* loaded from: classes20.dex */
public final class ECPhotoSearchServiceImpl implements IECPhotoSearchService {
    public static volatile ECPhotoSearchServiceImpl LIZ;

    public static ECPhotoSearchServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (ECPhotoSearchServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ECPhotoSearchServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.ec.common.api.search.vision.IECPhotoSearchService
    public final void LIZ(IPhotoSearchPanel iPhotoSearchPanel) {
        if (iPhotoSearchPanel != null) {
            iPhotoSearchPanel.ZI();
        }
    }

    @Override // com.bytedance.android.ec.common.api.search.vision.IECPhotoSearchService
    public final IPhotoSearchPanel createPhotoSearchPanel(IPhotoSearchPanelListener iPhotoSearchPanelListener, Map<String, String> map) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        PhotoSearchInFlowPanel photoSearchInFlowPanel = new PhotoSearchInFlowPanel();
        photoSearchInFlowPanel.d = iPhotoSearchPanelListener;
        PhotoEnterModel photoEnterModel = new PhotoEnterModel();
        if (map == null || (str = map.get("enter_from")) == null) {
            str = "ecom_photo_find_similar_video";
        }
        photoEnterModel.setEnterFrom(str);
        photoEnterModel.setSearchEnterFrom(photoEnterModel.getEnterFrom());
        if (map == null || (str2 = map.get("search_entrance")) == null) {
            str2 = "ecom_photo_search_video_slide_up";
        }
        photoEnterModel.setEnterMethod(str2);
        photoEnterModel.setSearchEntrance(photoEnterModel.getEnterMethod());
        Integer numValueOf = null;
        if (map != null) {
            str3 = map.get("image_url");
        } else {
            str3 = null;
        }
        photoEnterModel.setSearchImageUrl(str3);
        if (map == null || (str4 = map.get("search_channel")) == null) {
            str4 = "ecom_mms_sim_product";
        }
        photoEnterModel.setSearchChannel(str4);
        if (map != null) {
            str5 = map.get("sku_id");
        } else {
            str5 = null;
        }
        photoEnterModel.setSkuId(str5);
        if (map != null) {
            str6 = map.get("product_id");
        } else {
            str6 = null;
        }
        photoEnterModel.setProductId(str6);
        if (map != null) {
            str7 = map.get("ecom_scene_id");
        } else {
            str7 = null;
        }
        photoEnterModel.setEcomSceneId(str7);
        if (map != null) {
            str8 = map.get("federation_info");
        } else {
            str8 = null;
        }
        photoEnterModel.setFederationInfo(str8);
        photoEnterModel.setNoCropImagesCard(true);
        if (map != null) {
            str9 = map.get("source_btm_token");
        } else {
            str9 = null;
        }
        photoEnterModel.setSourceBtmToken(str9);
        if (map != null) {
            str10 = map.get("aweme_id");
        } else {
            str10 = null;
        }
        photoEnterModel.setAwemeId(str10);
        photoSearchInFlowPanel.e = photoEnterModel;
        if (map != null && map.containsKey("panel_background_color")) {
            PhotoSearchUIConfig photoSearchUIConfig = new PhotoSearchUIConfig();
            if (map != null) {
                str11 = map.get("panel_background_color");
            } else {
                str11 = null;
            }
            photoSearchUIConfig.setResultBgColor(str11);
            photoSearchInFlowPanel.j = photoSearchUIConfig;
        }
        if (map != null && map.containsKey("innerflow_bottom_product_view_height")) {
            try {
                String str12 = map.get("innerflow_bottom_product_view_height");
                if (str12 != null) {
                    numValueOf = Integer.valueOf(Integer.parseInt(str12));
                }
                photoSearchInFlowPanel.k = numValueOf;
                return photoSearchInFlowPanel;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.pa.pho60", "cphseapan", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return photoSearchInFlowPanel;
    }
}
