package com.bytedance.android.shopping.anchorv4.dto;

import X.C0CXG;
import X.C328650Cnk;
import X.C328690Cno;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.shopping.anchorv4.bottomnav.BottomNavVO;
import com.bytedance.android.shopping.anchorv4.dto.adapter.JsonToStringAdapter;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import com.bytedance.android.shopping.anchorv4.dto.business.HeadMoreVideo;
import com.bytedance.android.shopping.anchorv4.dto.meta.PageMeta;
import com.bytedance.android.shopping.anchorv4.topbanner.TopBannerVO;
import com.bytedance.android.shopping.anchorv4.topnav.TopNavVO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PackParsedDTO implements Serializable {

    @SerializedName("actions")
    public final C328650Cnk actionGroup;

    @SerializedName("action_storage")
    public C0CXG actionStorage;

    @SerializedName("bottom_button")
    public final ComponentDTO bottomButton;

    @SerializedName("bottom_button_meta")
    public final JsonObject bottomButtonObject;

    @SerializedName("bottom")
    public final BottomNavVO bottomNavVO;

    @SerializedName("components")
    public List<? extends ISlice> components;

    @SerializedName("container_layout")
    public final JsonObject containerLayout;

    @SerializedName("control")
    public final Control control;

    @SerializedName("debug_params")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String debugParams;

    @SerializedName("gallery")
    public final GalleryVO galleryVO;

    @SerializedName("global")
    public final C328690Cno global;

    @SerializedName("half_strand")
    public final ComponentDTO halfStrandVO;

    @SerializedName("header_v2")
    public final AnchorV4HeadV2VO headerV2;

    @SerializedName("left_pan_guide")
    public final ComponentDTO leftPanGuide;

    @SerializedName("head_more_video")
    public final HeadMoreVideo moreVideo;

    @SerializedName("page_config")
    public final PageConfig pageConfig;

    @SerializedName("page_meta")
    public final PageMeta pageMeta;

    @SerializedName("pendant_container")
    public final PendantContainer pendantContainer;

    @SerializedName("pendant_info")
    public final ComponentDTO pendantInfo;

    @SerializedName("photo_urls")
    public final List<String> photoUrls;

    @SerializedName("play_back_float_entry")
    public final ComponentDTO playBackFloatEntry;

    @SerializedName("questionnaire_entrance")
    public final QuestionnaireEntrance questionnaireEntrance;

    @SerializedName("screen_shot_params")
    public String screenShotParams;

    @SerializedName("screen_shot_popup_schema")
    public String screenShotPopupSchema;

    @SerializedName("scroll_nodes")
    public final List<ScrollNode> scrollNodes;

    @SerializedName("shop_float_entry")
    public final ComponentDTO shopFloatEntry;

    @SerializedName("small_video")
    public final ComponentDTO smallVideoVO;

    @SerializedName("templates")
    public final Map<String, SlcElement> templates;

    @SerializedName("top_banner")
    public final TopBannerVO topBannerVO;

    @SerializedName("top_nav")
    public final TopNavVO topNavVO;

    @SerializedName("top_right_controls")
    public final ComponentDTO topRightControls;

    @SerializedName("top_right_meta")
    public final JsonObject topRightMeta;

    public final PackParsedDTO copy(List<? extends ISlice> list, C0CXG c0cxg, JsonObject jsonObject, JsonObject jsonObject2, List<String> list2, Map<String, SlcElement> map, String str, String str2, ComponentDTO componentDTO, ComponentDTO componentDTO2, TopNavVO topNavVO, BottomNavVO bottomNavVO, TopBannerVO topBannerVO, GalleryVO galleryVO, HeadMoreVideo headMoreVideo, ComponentDTO componentDTO3, PageConfig pageConfig, QuestionnaireEntrance questionnaireEntrance, PendantContainer pendantContainer, JsonObject jsonObject3, Control control, List<ScrollNode> list3, ComponentDTO componentDTO4, ComponentDTO componentDTO5, PageMeta pageMeta, String str3, ComponentDTO componentDTO6, ComponentDTO componentDTO7, ComponentDTO componentDTO8, AnchorV4HeadV2VO anchorV4HeadV2VO, C328650Cnk c328650Cnk, C328690Cno c328690Cno) {
        return new PackParsedDTO(list, c0cxg, jsonObject, jsonObject2, list2, map, str, str2, componentDTO, componentDTO2, topNavVO, bottomNavVO, topBannerVO, galleryVO, headMoreVideo, componentDTO3, pageConfig, questionnaireEntrance, pendantContainer, jsonObject3, control, list3, componentDTO4, componentDTO5, pageMeta, str3, componentDTO6, componentDTO7, componentDTO8, anchorV4HeadV2VO, c328650Cnk, c328690Cno);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PackParsedDTO)) {
            return false;
        }
        PackParsedDTO packParsedDTO = (PackParsedDTO) obj;
        return Intrinsics.areEqual(this.components, packParsedDTO.components) && Intrinsics.areEqual(this.actionStorage, packParsedDTO.actionStorage) && Intrinsics.areEqual(this.bottomButtonObject, packParsedDTO.bottomButtonObject) && Intrinsics.areEqual(this.topRightMeta, packParsedDTO.topRightMeta) && Intrinsics.areEqual(this.photoUrls, packParsedDTO.photoUrls) && Intrinsics.areEqual(this.templates, packParsedDTO.templates) && Intrinsics.areEqual(this.screenShotParams, packParsedDTO.screenShotParams) && Intrinsics.areEqual(this.screenShotPopupSchema, packParsedDTO.screenShotPopupSchema) && Intrinsics.areEqual(this.bottomButton, packParsedDTO.bottomButton) && Intrinsics.areEqual(this.topRightControls, packParsedDTO.topRightControls) && Intrinsics.areEqual(this.topNavVO, packParsedDTO.topNavVO) && Intrinsics.areEqual(this.bottomNavVO, packParsedDTO.bottomNavVO) && Intrinsics.areEqual(this.topBannerVO, packParsedDTO.topBannerVO) && Intrinsics.areEqual(this.galleryVO, packParsedDTO.galleryVO) && Intrinsics.areEqual(this.moreVideo, packParsedDTO.moreVideo) && Intrinsics.areEqual(this.shopFloatEntry, packParsedDTO.shopFloatEntry) && Intrinsics.areEqual(this.pageConfig, packParsedDTO.pageConfig) && Intrinsics.areEqual(this.questionnaireEntrance, packParsedDTO.questionnaireEntrance) && Intrinsics.areEqual(this.pendantContainer, packParsedDTO.pendantContainer) && Intrinsics.areEqual(this.containerLayout, packParsedDTO.containerLayout) && Intrinsics.areEqual(this.control, packParsedDTO.control) && Intrinsics.areEqual(this.scrollNodes, packParsedDTO.scrollNodes) && Intrinsics.areEqual(this.halfStrandVO, packParsedDTO.halfStrandVO) && Intrinsics.areEqual(this.smallVideoVO, packParsedDTO.smallVideoVO) && Intrinsics.areEqual(this.pageMeta, packParsedDTO.pageMeta) && Intrinsics.areEqual(this.debugParams, packParsedDTO.debugParams) && Intrinsics.areEqual(this.pendantInfo, packParsedDTO.pendantInfo) && Intrinsics.areEqual(this.playBackFloatEntry, packParsedDTO.playBackFloatEntry) && Intrinsics.areEqual(this.leftPanGuide, packParsedDTO.leftPanGuide) && Intrinsics.areEqual(this.headerV2, packParsedDTO.headerV2) && Intrinsics.areEqual(this.actionGroup, packParsedDTO.actionGroup) && Intrinsics.areEqual(this.global, packParsedDTO.global);
    }

    public int hashCode() {
        List<? extends ISlice> list = this.components;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C0CXG c0cxg = this.actionStorage;
        int iHashCode2 = (iHashCode + (c0cxg == null ? 0 : c0cxg.hashCode())) * 31;
        JsonObject jsonObject = this.bottomButtonObject;
        int iHashCode3 = (iHashCode2 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        JsonObject jsonObject2 = this.topRightMeta;
        int iHashCode4 = (iHashCode3 + (jsonObject2 == null ? 0 : jsonObject2.hashCode())) * 31;
        List<String> list2 = this.photoUrls;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Map<String, SlcElement> map = this.templates;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.screenShotParams;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.screenShotPopupSchema;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ComponentDTO componentDTO = this.bottomButton;
        int iHashCode9 = (iHashCode8 + (componentDTO == null ? 0 : componentDTO.hashCode())) * 31;
        ComponentDTO componentDTO2 = this.topRightControls;
        int iHashCode10 = (iHashCode9 + (componentDTO2 == null ? 0 : componentDTO2.hashCode())) * 31;
        TopNavVO topNavVO = this.topNavVO;
        int iHashCode11 = (iHashCode10 + (topNavVO == null ? 0 : topNavVO.hashCode())) * 31;
        BottomNavVO bottomNavVO = this.bottomNavVO;
        int iHashCode12 = (iHashCode11 + (bottomNavVO == null ? 0 : bottomNavVO.hashCode())) * 31;
        TopBannerVO topBannerVO = this.topBannerVO;
        int iHashCode13 = (iHashCode12 + (topBannerVO == null ? 0 : topBannerVO.hashCode())) * 31;
        GalleryVO galleryVO = this.galleryVO;
        int iHashCode14 = (iHashCode13 + (galleryVO == null ? 0 : galleryVO.hashCode())) * 31;
        HeadMoreVideo headMoreVideo = this.moreVideo;
        int iHashCode15 = (iHashCode14 + (headMoreVideo == null ? 0 : headMoreVideo.hashCode())) * 31;
        ComponentDTO componentDTO3 = this.shopFloatEntry;
        int iHashCode16 = (iHashCode15 + (componentDTO3 == null ? 0 : componentDTO3.hashCode())) * 31;
        PageConfig pageConfig = this.pageConfig;
        int iHashCode17 = (iHashCode16 + (pageConfig == null ? 0 : pageConfig.hashCode())) * 31;
        QuestionnaireEntrance questionnaireEntrance = this.questionnaireEntrance;
        int iHashCode18 = (iHashCode17 + (questionnaireEntrance == null ? 0 : questionnaireEntrance.hashCode())) * 31;
        PendantContainer pendantContainer = this.pendantContainer;
        int iHashCode19 = (iHashCode18 + (pendantContainer == null ? 0 : pendantContainer.hashCode())) * 31;
        JsonObject jsonObject3 = this.containerLayout;
        int iHashCode20 = (iHashCode19 + (jsonObject3 == null ? 0 : jsonObject3.hashCode())) * 31;
        Control control = this.control;
        int iHashCode21 = (iHashCode20 + (control == null ? 0 : control.hashCode())) * 31;
        List<ScrollNode> list3 = this.scrollNodes;
        int iHashCode22 = (iHashCode21 + (list3 == null ? 0 : list3.hashCode())) * 31;
        ComponentDTO componentDTO4 = this.halfStrandVO;
        int iHashCode23 = (iHashCode22 + (componentDTO4 == null ? 0 : componentDTO4.hashCode())) * 31;
        ComponentDTO componentDTO5 = this.smallVideoVO;
        int iHashCode24 = (iHashCode23 + (componentDTO5 == null ? 0 : componentDTO5.hashCode())) * 31;
        PageMeta pageMeta = this.pageMeta;
        int iHashCode25 = (iHashCode24 + (pageMeta == null ? 0 : pageMeta.hashCode())) * 31;
        String str3 = this.debugParams;
        int iHashCode26 = (iHashCode25 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ComponentDTO componentDTO6 = this.pendantInfo;
        int iHashCode27 = (iHashCode26 + (componentDTO6 == null ? 0 : componentDTO6.hashCode())) * 31;
        ComponentDTO componentDTO7 = this.playBackFloatEntry;
        int iHashCode28 = (iHashCode27 + (componentDTO7 == null ? 0 : componentDTO7.hashCode())) * 31;
        ComponentDTO componentDTO8 = this.leftPanGuide;
        int iHashCode29 = (iHashCode28 + (componentDTO8 == null ? 0 : componentDTO8.hashCode())) * 31;
        AnchorV4HeadV2VO anchorV4HeadV2VO = this.headerV2;
        int iHashCode30 = (iHashCode29 + (anchorV4HeadV2VO == null ? 0 : anchorV4HeadV2VO.hashCode())) * 31;
        C328650Cnk c328650Cnk = this.actionGroup;
        int iHashCode31 = (iHashCode30 + (c328650Cnk == null ? 0 : c328650Cnk.hashCode())) * 31;
        C328690Cno c328690Cno = this.global;
        return iHashCode31 + (c328690Cno != null ? c328690Cno.hashCode() : 0);
    }

    public String toString() {
        return "PackParsedDTO(components=" + this.components + ", actionStorage=" + this.actionStorage + ", bottomButtonObject=" + this.bottomButtonObject + ", topRightMeta=" + this.topRightMeta + ", photoUrls=" + this.photoUrls + ", templates=" + this.templates + ", screenShotParams=" + this.screenShotParams + ", screenShotPopupSchema=" + this.screenShotPopupSchema + ", bottomButton=" + this.bottomButton + ", topRightControls=" + this.topRightControls + ", topNavVO=" + this.topNavVO + ", bottomNavVO=" + this.bottomNavVO + ", topBannerVO=" + this.topBannerVO + ", galleryVO=" + this.galleryVO + ", moreVideo=" + this.moreVideo + ", shopFloatEntry=" + this.shopFloatEntry + ", pageConfig=" + this.pageConfig + ", questionnaireEntrance=" + this.questionnaireEntrance + ", pendantContainer=" + this.pendantContainer + ", containerLayout=" + this.containerLayout + ", control=" + this.control + ", scrollNodes=" + this.scrollNodes + ", halfStrandVO=" + this.halfStrandVO + ", smallVideoVO=" + this.smallVideoVO + ", pageMeta=" + this.pageMeta + ", debugParams=" + this.debugParams + ", pendantInfo=" + this.pendantInfo + ", playBackFloatEntry=" + this.playBackFloatEntry + ", leftPanGuide=" + this.leftPanGuide + ", headerV2=" + this.headerV2 + ", actionGroup=" + this.actionGroup + ", global=" + this.global + ')';
    }

    public final C328650Cnk getActionGroup() {
        return this.actionGroup;
    }

    public final C0CXG getActionStorage() {
        return this.actionStorage;
    }

    public final ComponentDTO getBottomButton() {
        return this.bottomButton;
    }

    public final JsonObject getBottomButtonObject() {
        return this.bottomButtonObject;
    }

    public final BottomNavVO getBottomNavVO() {
        return this.bottomNavVO;
    }

    public final List<ISlice> getComponents() {
        return this.components;
    }

    public final JsonObject getContainerLayout() {
        return this.containerLayout;
    }

    public final Control getControl() {
        return this.control;
    }

    public final String getDebugParams() {
        return this.debugParams;
    }

    public final GalleryVO getGalleryVO() {
        return this.galleryVO;
    }

    public final C328690Cno getGlobal() {
        return this.global;
    }

    public final ComponentDTO getHalfStrandVO() {
        return this.halfStrandVO;
    }

    public final AnchorV4HeadV2VO getHeaderV2() {
        return this.headerV2;
    }

    public final ComponentDTO getLeftPanGuide() {
        return this.leftPanGuide;
    }

    public final HeadMoreVideo getMoreVideo() {
        return this.moreVideo;
    }

    public final PageConfig getPageConfig() {
        return this.pageConfig;
    }

    public final PageMeta getPageMeta() {
        return this.pageMeta;
    }

    public final PendantContainer getPendantContainer() {
        return this.pendantContainer;
    }

    public final ComponentDTO getPendantInfo() {
        return this.pendantInfo;
    }

    public final List<String> getPhotoUrls() {
        return this.photoUrls;
    }

    public final ComponentDTO getPlayBackFloatEntry() {
        return this.playBackFloatEntry;
    }

    public final QuestionnaireEntrance getQuestionnaireEntrance() {
        return this.questionnaireEntrance;
    }

    public final String getScreenShotParams() {
        return this.screenShotParams;
    }

    public final String getScreenShotPopupSchema() {
        return this.screenShotPopupSchema;
    }

    public final List<ScrollNode> getScrollNodes() {
        return this.scrollNodes;
    }

    public final ComponentDTO getShopFloatEntry() {
        return this.shopFloatEntry;
    }

    public final ComponentDTO getSmallVideoVO() {
        return this.smallVideoVO;
    }

    public final Map<String, SlcElement> getTemplates() {
        return this.templates;
    }

    public final TopBannerVO getTopBannerVO() {
        return this.topBannerVO;
    }

    public final TopNavVO getTopNavVO() {
        return this.topNavVO;
    }

    public final ComponentDTO getTopRightControls() {
        return this.topRightControls;
    }

    public final JsonObject getTopRightMeta() {
        return this.topRightMeta;
    }

    public PackParsedDTO() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setActionStorage(C0CXG c0cxg) {
        this.actionStorage = c0cxg;
    }

    public final void setComponents(List<? extends ISlice> list) {
        this.components = list;
    }

    public final void setScreenShotParams(String str) {
        this.screenShotParams = str;
    }

    public final void setScreenShotPopupSchema(String str) {
        this.screenShotPopupSchema = str;
    }

    public PackParsedDTO(List<? extends ISlice> list, C0CXG c0cxg, JsonObject jsonObject, JsonObject jsonObject2, List<String> list2, Map<String, SlcElement> map, String str, String str2, ComponentDTO componentDTO, ComponentDTO componentDTO2, TopNavVO topNavVO, BottomNavVO bottomNavVO, TopBannerVO topBannerVO, GalleryVO galleryVO, HeadMoreVideo headMoreVideo, ComponentDTO componentDTO3, PageConfig pageConfig, QuestionnaireEntrance questionnaireEntrance, PendantContainer pendantContainer, JsonObject jsonObject3, Control control, List<ScrollNode> list3, ComponentDTO componentDTO4, ComponentDTO componentDTO5, PageMeta pageMeta, String str3, ComponentDTO componentDTO6, ComponentDTO componentDTO7, ComponentDTO componentDTO8, AnchorV4HeadV2VO anchorV4HeadV2VO, C328650Cnk c328650Cnk, C328690Cno c328690Cno) {
        this.components = list;
        this.actionStorage = c0cxg;
        this.bottomButtonObject = jsonObject;
        this.topRightMeta = jsonObject2;
        this.photoUrls = list2;
        this.templates = map;
        this.screenShotParams = str;
        this.screenShotPopupSchema = str2;
        this.bottomButton = componentDTO;
        this.topRightControls = componentDTO2;
        this.topNavVO = topNavVO;
        this.bottomNavVO = bottomNavVO;
        this.topBannerVO = topBannerVO;
        this.galleryVO = galleryVO;
        this.moreVideo = headMoreVideo;
        this.shopFloatEntry = componentDTO3;
        this.pageConfig = pageConfig;
        this.questionnaireEntrance = questionnaireEntrance;
        this.pendantContainer = pendantContainer;
        this.containerLayout = jsonObject3;
        this.control = control;
        this.scrollNodes = list3;
        this.halfStrandVO = componentDTO4;
        this.smallVideoVO = componentDTO5;
        this.pageMeta = pageMeta;
        this.debugParams = str3;
        this.pendantInfo = componentDTO6;
        this.playBackFloatEntry = componentDTO7;
        this.leftPanGuide = componentDTO8;
        this.headerV2 = anchorV4HeadV2VO;
        this.actionGroup = c328650Cnk;
        this.global = c328690Cno;
    }
}
