package com.bytedance.android.shopping.anchorv4.vm;

import X.C0CWZ;
import X.C0CYK;
import X.C0CZO;
import X.C319600CXz;
import X.C326790Ckk;
import X.C326980Cl3;
import X.C327490Cls;
import X.C327960Cmd;
import X.C328650Cnk;
import X.C328710Cnq;
import X.C332620Cu9;
import X.C336210Czw;
import X.InterfaceC321780Ccf;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionRecommendResponse;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO;
import com.bytedance.android.shopping.anchorv4.bottomnav.BottomNavVO;
import com.bytedance.android.shopping.anchorv4.components.PendantsComponentVO;
import com.bytedance.android.shopping.anchorv4.components.ShopFloatEntryVO;
import com.bytedance.android.shopping.anchorv4.components.SmallVideoWindowVO;
import com.bytedance.android.shopping.anchorv4.components.topbanner.HalfStrandVO;
import com.bytedance.android.shopping.anchorv4.dto.ScrollNode;
import com.bytedance.android.shopping.anchorv4.dto.business.GalleryVO;
import com.bytedance.android.shopping.anchorv4.dto.business.HeadMoreVideo;
import com.bytedance.android.shopping.anchorv4.floatwidget.pendantContainer.PendantContainerVO;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.PlayBackEntryVO;
import com.bytedance.android.shopping.anchorv4.leftpan.LeftPanGuideVO;
import com.bytedance.android.shopping.anchorv4.nav.controls.TopRightControlsVO;
import com.bytedance.android.shopping.anchorv4.topbanner.TopBannerVO;
import com.bytedance.android.shopping.anchorv4.topnav.TopNavVO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.jedi.arch.State;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AnchorV4State implements State {
    public final InterfaceC321780Ccf IFindSameGoods;
    public final C336210Czw addCartGuide;
    public final BottomButtonVO bottomButtonVO;
    public final BottomNavVO bottomNavVO;
    public final Boolean bottomTipsVisible;
    public final C326790Ckk collapseInfo;
    public final String commentPreloadData;
    public final List<ISlcAdapterItem> componentVOS;
    public final JsonObject containerLayout;
    public final C0CWZ detailHeadVO;
    public final List<String> detailImageList;
    public final List<C0CYK> detailImageVOS;
    public final GalleryVO galleryVO;
    public final C328650Cnk globalAction;
    public final List<C332620Cu9> guessUVOS;
    public final HalfStrandVO halfStrandVO;
    public final boolean hasMore;
    public final AnchorV4HeadV2VO headV2;
    public final List<ISlcAdapterItem> instantRevisionRecommendData;
    public final int interactTime;
    public final C328710Cnq lastPageState;
    public final LeftPanGuideVO leftPanGuideVO;
    public final boolean loadingMore;
    public final HeadMoreVideo moreVideo;
    public final JSONObject pdpLynxDataAfterPack;
    public final PendantContainerVO pendantContainerVO;
    public final Map<String, PendantsComponentVO> pendantsVOS;
    public final PlayBackEntryVO playBackEntryVO;
    public final C326980Cl3 questionnaireEntrance;
    public final List<ScrollNode> scrollNodes;
    public final C327960Cmd searchSuggest;
    public final ShopFloatEntryVO shopFloatEntry;
    public final PromotionRecommendResponse shopRecommends;
    public final C327490Cls showGuessULike;
    public final List<String> showMoreEntrance;
    public final SmallVideoWindowVO smallVideoWindowVO;
    public final Map<String, Object> supermarketCartBarData;
    public final Map<String, SlcElement> templates;
    public final C319600CXz titleSingleLineData;
    public final TopBannerVO topBannerVO;
    public final TopNavVO topNavVO;
    public final TopRightControlsVO topRightControlsVO;
    public final List<C0CZO> unifiedTipsVOS;

    public final AnchorV4State copy(List<? extends ISlcAdapterItem> list, Map<String, SlcElement> map, C0CWZ c0cwz, List<C0CYK> list2, List<C0CZO> list3, List<C332620Cu9> list4, C327490Cls c327490Cls, BottomButtonVO bottomButtonVO, TopRightControlsVO topRightControlsVO, HalfStrandVO halfStrandVO, C326980Cl3 c326980Cl3, PendantContainerVO pendantContainerVO, List<String> list5, SmallVideoWindowVO smallVideoWindowVO, ShopFloatEntryVO shopFloatEntryVO, PlayBackEntryVO playBackEntryVO, AnchorV4HeadV2VO anchorV4HeadV2VO, PromotionRecommendResponse promotionRecommendResponse, InterfaceC321780Ccf interfaceC321780Ccf, C327960Cmd c327960Cmd, List<ScrollNode> list6, C326790Ckk c326790Ckk, boolean z, boolean z2, C328710Cnq c328710Cnq, Map<String, PendantsComponentVO> map2, LeftPanGuideVO leftPanGuideVO, int i, C336210Czw c336210Czw, Boolean bool, C328650Cnk c328650Cnk, JSONObject jSONObject, List<String> list7, Map<String, ? extends Object> map3, TopNavVO topNavVO, BottomNavVO bottomNavVO, TopBannerVO topBannerVO, C319600CXz c319600CXz, GalleryVO galleryVO, String str, List<? extends ISlcAdapterItem> list8, HeadMoreVideo headMoreVideo, JsonObject jsonObject) {
        return new AnchorV4State(list, map, c0cwz, list2, list3, list4, c327490Cls, bottomButtonVO, topRightControlsVO, halfStrandVO, c326980Cl3, pendantContainerVO, list5, smallVideoWindowVO, shopFloatEntryVO, playBackEntryVO, anchorV4HeadV2VO, promotionRecommendResponse, interfaceC321780Ccf, c327960Cmd, list6, c326790Ckk, z, z2, c328710Cnq, map2, leftPanGuideVO, i, c336210Czw, bool, c328650Cnk, jSONObject, list7, map3, topNavVO, bottomNavVO, topBannerVO, c319600CXz, galleryVO, str, list8, headMoreVideo, jsonObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4State)) {
            return false;
        }
        AnchorV4State anchorV4State = (AnchorV4State) obj;
        return Intrinsics.areEqual(this.componentVOS, anchorV4State.componentVOS) && Intrinsics.areEqual(this.templates, anchorV4State.templates) && Intrinsics.areEqual(this.detailHeadVO, anchorV4State.detailHeadVO) && Intrinsics.areEqual(this.detailImageVOS, anchorV4State.detailImageVOS) && Intrinsics.areEqual(this.unifiedTipsVOS, anchorV4State.unifiedTipsVOS) && Intrinsics.areEqual(this.guessUVOS, anchorV4State.guessUVOS) && Intrinsics.areEqual(this.showGuessULike, anchorV4State.showGuessULike) && Intrinsics.areEqual(this.bottomButtonVO, anchorV4State.bottomButtonVO) && Intrinsics.areEqual(this.topRightControlsVO, anchorV4State.topRightControlsVO) && Intrinsics.areEqual(this.halfStrandVO, anchorV4State.halfStrandVO) && Intrinsics.areEqual(this.questionnaireEntrance, anchorV4State.questionnaireEntrance) && Intrinsics.areEqual(this.pendantContainerVO, anchorV4State.pendantContainerVO) && Intrinsics.areEqual(this.showMoreEntrance, anchorV4State.showMoreEntrance) && Intrinsics.areEqual(this.smallVideoWindowVO, anchorV4State.smallVideoWindowVO) && Intrinsics.areEqual(this.shopFloatEntry, anchorV4State.shopFloatEntry) && Intrinsics.areEqual(this.playBackEntryVO, anchorV4State.playBackEntryVO) && Intrinsics.areEqual(this.headV2, anchorV4State.headV2) && Intrinsics.areEqual(this.shopRecommends, anchorV4State.shopRecommends) && Intrinsics.areEqual(this.IFindSameGoods, anchorV4State.IFindSameGoods) && Intrinsics.areEqual(this.searchSuggest, anchorV4State.searchSuggest) && Intrinsics.areEqual(this.scrollNodes, anchorV4State.scrollNodes) && Intrinsics.areEqual(this.collapseInfo, anchorV4State.collapseInfo) && this.loadingMore == anchorV4State.loadingMore && this.hasMore == anchorV4State.hasMore && Intrinsics.areEqual(this.lastPageState, anchorV4State.lastPageState) && Intrinsics.areEqual(this.pendantsVOS, anchorV4State.pendantsVOS) && Intrinsics.areEqual(this.leftPanGuideVO, anchorV4State.leftPanGuideVO) && this.interactTime == anchorV4State.interactTime && Intrinsics.areEqual(this.addCartGuide, anchorV4State.addCartGuide) && Intrinsics.areEqual(this.bottomTipsVisible, anchorV4State.bottomTipsVisible) && Intrinsics.areEqual(this.globalAction, anchorV4State.globalAction) && Intrinsics.areEqual(this.pdpLynxDataAfterPack, anchorV4State.pdpLynxDataAfterPack) && Intrinsics.areEqual(this.detailImageList, anchorV4State.detailImageList) && Intrinsics.areEqual(this.supermarketCartBarData, anchorV4State.supermarketCartBarData) && Intrinsics.areEqual(this.topNavVO, anchorV4State.topNavVO) && Intrinsics.areEqual(this.bottomNavVO, anchorV4State.bottomNavVO) && Intrinsics.areEqual(this.topBannerVO, anchorV4State.topBannerVO) && Intrinsics.areEqual(this.titleSingleLineData, anchorV4State.titleSingleLineData) && Intrinsics.areEqual(this.galleryVO, anchorV4State.galleryVO) && Intrinsics.areEqual(this.commentPreloadData, anchorV4State.commentPreloadData) && Intrinsics.areEqual(this.instantRevisionRecommendData, anchorV4State.instantRevisionRecommendData) && Intrinsics.areEqual(this.moreVideo, anchorV4State.moreVideo) && Intrinsics.areEqual(this.containerLayout, anchorV4State.containerLayout);
    }

    public int hashCode() {
        List<ISlcAdapterItem> list = this.componentVOS;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, SlcElement> map = this.templates;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        C0CWZ c0cwz = this.detailHeadVO;
        int iHashCode3 = (iHashCode2 + (c0cwz == null ? 0 : c0cwz.hashCode())) * 31;
        List<C0CYK> list2 = this.detailImageVOS;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C0CZO> list3 = this.unifiedTipsVOS;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<C332620Cu9> list4 = this.guessUVOS;
        int iHashCode6 = (iHashCode5 + (list4 == null ? 0 : list4.hashCode())) * 31;
        C327490Cls c327490Cls = this.showGuessULike;
        int iHashCode7 = (iHashCode6 + (c327490Cls == null ? 0 : c327490Cls.hashCode())) * 31;
        BottomButtonVO bottomButtonVO = this.bottomButtonVO;
        int iHashCode8 = (iHashCode7 + (bottomButtonVO == null ? 0 : bottomButtonVO.hashCode())) * 31;
        TopRightControlsVO topRightControlsVO = this.topRightControlsVO;
        int iHashCode9 = (iHashCode8 + (topRightControlsVO == null ? 0 : topRightControlsVO.hashCode())) * 31;
        HalfStrandVO halfStrandVO = this.halfStrandVO;
        int iHashCode10 = (iHashCode9 + (halfStrandVO == null ? 0 : halfStrandVO.hashCode())) * 31;
        C326980Cl3 c326980Cl3 = this.questionnaireEntrance;
        int iHashCode11 = (iHashCode10 + (c326980Cl3 == null ? 0 : c326980Cl3.hashCode())) * 31;
        PendantContainerVO pendantContainerVO = this.pendantContainerVO;
        int iHashCode12 = (iHashCode11 + (pendantContainerVO == null ? 0 : pendantContainerVO.hashCode())) * 31;
        List<String> list5 = this.showMoreEntrance;
        int iHashCode13 = (iHashCode12 + (list5 == null ? 0 : list5.hashCode())) * 31;
        SmallVideoWindowVO smallVideoWindowVO = this.smallVideoWindowVO;
        int iHashCode14 = (iHashCode13 + (smallVideoWindowVO == null ? 0 : smallVideoWindowVO.hashCode())) * 31;
        ShopFloatEntryVO shopFloatEntryVO = this.shopFloatEntry;
        int iHashCode15 = (iHashCode14 + (shopFloatEntryVO == null ? 0 : shopFloatEntryVO.hashCode())) * 31;
        PlayBackEntryVO playBackEntryVO = this.playBackEntryVO;
        int iHashCode16 = (iHashCode15 + (playBackEntryVO == null ? 0 : playBackEntryVO.hashCode())) * 31;
        AnchorV4HeadV2VO anchorV4HeadV2VO = this.headV2;
        int iHashCode17 = (iHashCode16 + (anchorV4HeadV2VO == null ? 0 : anchorV4HeadV2VO.hashCode())) * 31;
        PromotionRecommendResponse promotionRecommendResponse = this.shopRecommends;
        int iHashCode18 = (iHashCode17 + (promotionRecommendResponse == null ? 0 : promotionRecommendResponse.hashCode())) * 31;
        InterfaceC321780Ccf interfaceC321780Ccf = this.IFindSameGoods;
        int iHashCode19 = (iHashCode18 + (interfaceC321780Ccf == null ? 0 : interfaceC321780Ccf.hashCode())) * 31;
        C327960Cmd c327960Cmd = this.searchSuggest;
        int iHashCode20 = (iHashCode19 + (c327960Cmd == null ? 0 : c327960Cmd.hashCode())) * 31;
        List<ScrollNode> list6 = this.scrollNodes;
        int iHashCode21 = (iHashCode20 + (list6 == null ? 0 : list6.hashCode())) * 31;
        C326790Ckk c326790Ckk = this.collapseInfo;
        int iHashCode22 = (((((iHashCode21 + (c326790Ckk == null ? 0 : c326790Ckk.hashCode())) * 31) + (this.loadingMore ? 1231 : 1237)) * 31) + (this.hasMore ? 1231 : 1237)) * 31;
        C328710Cnq c328710Cnq = this.lastPageState;
        int iHashCode23 = (iHashCode22 + (c328710Cnq == null ? 0 : c328710Cnq.hashCode())) * 31;
        Map<String, PendantsComponentVO> map2 = this.pendantsVOS;
        int iHashCode24 = (iHashCode23 + (map2 == null ? 0 : map2.hashCode())) * 31;
        LeftPanGuideVO leftPanGuideVO = this.leftPanGuideVO;
        int iHashCode25 = (((iHashCode24 + (leftPanGuideVO == null ? 0 : leftPanGuideVO.hashCode())) * 31) + this.interactTime) * 31;
        C336210Czw c336210Czw = this.addCartGuide;
        int iHashCode26 = (iHashCode25 + (c336210Czw == null ? 0 : c336210Czw.hashCode())) * 31;
        Boolean bool = this.bottomTipsVisible;
        int iHashCode27 = (iHashCode26 + (bool == null ? 0 : bool.hashCode())) * 31;
        C328650Cnk c328650Cnk = this.globalAction;
        int iHashCode28 = (iHashCode27 + (c328650Cnk == null ? 0 : c328650Cnk.hashCode())) * 31;
        JSONObject jSONObject = this.pdpLynxDataAfterPack;
        int iHashCode29 = (iHashCode28 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        List<String> list7 = this.detailImageList;
        int iHashCode30 = (iHashCode29 + (list7 == null ? 0 : list7.hashCode())) * 31;
        Map<String, Object> map3 = this.supermarketCartBarData;
        int iHashCode31 = (iHashCode30 + (map3 == null ? 0 : map3.hashCode())) * 31;
        TopNavVO topNavVO = this.topNavVO;
        int iHashCode32 = (iHashCode31 + (topNavVO == null ? 0 : topNavVO.hashCode())) * 31;
        BottomNavVO bottomNavVO = this.bottomNavVO;
        int iHashCode33 = (iHashCode32 + (bottomNavVO == null ? 0 : bottomNavVO.hashCode())) * 31;
        TopBannerVO topBannerVO = this.topBannerVO;
        int iHashCode34 = (iHashCode33 + (topBannerVO == null ? 0 : topBannerVO.hashCode())) * 31;
        C319600CXz c319600CXz = this.titleSingleLineData;
        int iHashCode35 = (iHashCode34 + (c319600CXz == null ? 0 : c319600CXz.hashCode())) * 31;
        GalleryVO galleryVO = this.galleryVO;
        int iHashCode36 = (iHashCode35 + (galleryVO == null ? 0 : galleryVO.hashCode())) * 31;
        String str = this.commentPreloadData;
        int iHashCode37 = (iHashCode36 + (str == null ? 0 : str.hashCode())) * 31;
        List<ISlcAdapterItem> list8 = this.instantRevisionRecommendData;
        int iHashCode38 = (iHashCode37 + (list8 == null ? 0 : list8.hashCode())) * 31;
        HeadMoreVideo headMoreVideo = this.moreVideo;
        int iHashCode39 = (iHashCode38 + (headMoreVideo == null ? 0 : headMoreVideo.hashCode())) * 31;
        JsonObject jsonObject = this.containerLayout;
        return iHashCode39 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public String toString() {
        return "AnchorV4State(componentVOS=" + this.componentVOS + ", templates=" + this.templates + ", detailHeadVO=" + this.detailHeadVO + ", detailImageVOS=" + this.detailImageVOS + ", unifiedTipsVOS=" + this.unifiedTipsVOS + ", guessUVOS=" + this.guessUVOS + ", showGuessULike=" + this.showGuessULike + ", bottomButtonVO=" + this.bottomButtonVO + ", topRightControlsVO=" + this.topRightControlsVO + ", halfStrandVO=" + this.halfStrandVO + ", questionnaireEntrance=" + this.questionnaireEntrance + ", pendantContainerVO=" + this.pendantContainerVO + ", showMoreEntrance=" + this.showMoreEntrance + ", smallVideoWindowVO=" + this.smallVideoWindowVO + ", shopFloatEntry=" + this.shopFloatEntry + ", playBackEntryVO=" + this.playBackEntryVO + ", headV2=" + this.headV2 + ", shopRecommends=" + this.shopRecommends + ", IFindSameGoods=" + this.IFindSameGoods + ", searchSuggest=" + this.searchSuggest + ", scrollNodes=" + this.scrollNodes + ", collapseInfo=" + this.collapseInfo + ", loadingMore=" + this.loadingMore + ", hasMore=" + this.hasMore + ", lastPageState=" + this.lastPageState + ", pendantsVOS=" + this.pendantsVOS + ", leftPanGuideVO=" + this.leftPanGuideVO + ", interactTime=" + this.interactTime + ", addCartGuide=" + this.addCartGuide + ", bottomTipsVisible=" + this.bottomTipsVisible + ", globalAction=" + this.globalAction + ", pdpLynxDataAfterPack=" + this.pdpLynxDataAfterPack + ", detailImageList=" + this.detailImageList + ", supermarketCartBarData=" + this.supermarketCartBarData + ", topNavVO=" + this.topNavVO + ", bottomNavVO=" + this.bottomNavVO + ", topBannerVO=" + this.topBannerVO + ", titleSingleLineData=" + this.titleSingleLineData + ", galleryVO=" + this.galleryVO + ", commentPreloadData=" + this.commentPreloadData + ", instantRevisionRecommendData=" + this.instantRevisionRecommendData + ", moreVideo=" + this.moreVideo + ", containerLayout=" + this.containerLayout + ')';
    }

    public final C336210Czw getAddCartGuide() {
        return this.addCartGuide;
    }

    public final BottomButtonVO getBottomButtonVO() {
        return this.bottomButtonVO;
    }

    public final BottomNavVO getBottomNavVO() {
        return this.bottomNavVO;
    }

    public final Boolean getBottomTipsVisible() {
        return this.bottomTipsVisible;
    }

    public final C326790Ckk getCollapseInfo() {
        return this.collapseInfo;
    }

    public final String getCommentPreloadData() {
        return this.commentPreloadData;
    }

    public final List<ISlcAdapterItem> getComponentVOS() {
        return this.componentVOS;
    }

    public final JsonObject getContainerLayout() {
        return this.containerLayout;
    }

    public final C0CWZ getDetailHeadVO() {
        return this.detailHeadVO;
    }

    public final List<String> getDetailImageList() {
        return this.detailImageList;
    }

    public final List<C0CYK> getDetailImageVOS() {
        return this.detailImageVOS;
    }

    public final GalleryVO getGalleryVO() {
        return this.galleryVO;
    }

    public final C328650Cnk getGlobalAction() {
        return this.globalAction;
    }

    public final List<C332620Cu9> getGuessUVOS() {
        return this.guessUVOS;
    }

    public final HalfStrandVO getHalfStrandVO() {
        return this.halfStrandVO;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final AnchorV4HeadV2VO getHeadV2() {
        return this.headV2;
    }

    public final InterfaceC321780Ccf getIFindSameGoods() {
        return this.IFindSameGoods;
    }

    public final List<ISlcAdapterItem> getInstantRevisionRecommendData() {
        return this.instantRevisionRecommendData;
    }

    public final int getInteractTime() {
        return this.interactTime;
    }

    public final C328710Cnq getLastPageState() {
        return this.lastPageState;
    }

    public final LeftPanGuideVO getLeftPanGuideVO() {
        return this.leftPanGuideVO;
    }

    public final boolean getLoadingMore() {
        return this.loadingMore;
    }

    public final HeadMoreVideo getMoreVideo() {
        return this.moreVideo;
    }

    public final JSONObject getPdpLynxDataAfterPack() {
        return this.pdpLynxDataAfterPack;
    }

    public final PendantContainerVO getPendantContainerVO() {
        return this.pendantContainerVO;
    }

    public final Map<String, PendantsComponentVO> getPendantsVOS() {
        return this.pendantsVOS;
    }

    public final PlayBackEntryVO getPlayBackEntryVO() {
        return this.playBackEntryVO;
    }

    public final C326980Cl3 getQuestionnaireEntrance() {
        return this.questionnaireEntrance;
    }

    public final List<ScrollNode> getScrollNodes() {
        return this.scrollNodes;
    }

    public final C327960Cmd getSearchSuggest() {
        return this.searchSuggest;
    }

    public final ShopFloatEntryVO getShopFloatEntry() {
        return this.shopFloatEntry;
    }

    public final PromotionRecommendResponse getShopRecommends() {
        return this.shopRecommends;
    }

    public final C327490Cls getShowGuessULike() {
        return this.showGuessULike;
    }

    public final List<String> getShowMoreEntrance() {
        return this.showMoreEntrance;
    }

    public final SmallVideoWindowVO getSmallVideoWindowVO() {
        return this.smallVideoWindowVO;
    }

    public final Map<String, Object> getSupermarketCartBarData() {
        return this.supermarketCartBarData;
    }

    public final Map<String, SlcElement> getTemplates() {
        return this.templates;
    }

    public final C319600CXz getTitleSingleLineData() {
        return this.titleSingleLineData;
    }

    public final TopBannerVO getTopBannerVO() {
        return this.topBannerVO;
    }

    public final TopNavVO getTopNavVO() {
        return this.topNavVO;
    }

    public final TopRightControlsVO getTopRightControlsVO() {
        return this.topRightControlsVO;
    }

    public final List<C0CZO> getUnifiedTipsVOS() {
        return this.unifiedTipsVOS;
    }

    public AnchorV4State() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnchorV4State(List<? extends ISlcAdapterItem> list, Map<String, SlcElement> map, C0CWZ c0cwz, List<C0CYK> list2, List<C0CZO> list3, List<C332620Cu9> list4, C327490Cls c327490Cls, BottomButtonVO bottomButtonVO, TopRightControlsVO topRightControlsVO, HalfStrandVO halfStrandVO, C326980Cl3 c326980Cl3, PendantContainerVO pendantContainerVO, List<String> list5, SmallVideoWindowVO smallVideoWindowVO, ShopFloatEntryVO shopFloatEntryVO, PlayBackEntryVO playBackEntryVO, AnchorV4HeadV2VO anchorV4HeadV2VO, PromotionRecommendResponse promotionRecommendResponse, InterfaceC321780Ccf interfaceC321780Ccf, C327960Cmd c327960Cmd, List<ScrollNode> list6, C326790Ckk c326790Ckk, boolean z, boolean z2, C328710Cnq c328710Cnq, Map<String, PendantsComponentVO> map2, LeftPanGuideVO leftPanGuideVO, int i, C336210Czw c336210Czw, Boolean bool, C328650Cnk c328650Cnk, JSONObject jSONObject, List<String> list7, Map<String, ? extends Object> map3, TopNavVO topNavVO, BottomNavVO bottomNavVO, TopBannerVO topBannerVO, C319600CXz c319600CXz, GalleryVO galleryVO, String str, List<? extends ISlcAdapterItem> list8, HeadMoreVideo headMoreVideo, JsonObject jsonObject) {
        this.componentVOS = list;
        this.templates = map;
        this.detailHeadVO = c0cwz;
        this.detailImageVOS = list2;
        this.unifiedTipsVOS = list3;
        this.guessUVOS = list4;
        this.showGuessULike = c327490Cls;
        this.bottomButtonVO = bottomButtonVO;
        this.topRightControlsVO = topRightControlsVO;
        this.halfStrandVO = halfStrandVO;
        this.questionnaireEntrance = c326980Cl3;
        this.pendantContainerVO = pendantContainerVO;
        this.showMoreEntrance = list5;
        this.smallVideoWindowVO = smallVideoWindowVO;
        this.shopFloatEntry = shopFloatEntryVO;
        this.playBackEntryVO = playBackEntryVO;
        this.headV2 = anchorV4HeadV2VO;
        this.shopRecommends = promotionRecommendResponse;
        this.IFindSameGoods = interfaceC321780Ccf;
        this.searchSuggest = c327960Cmd;
        this.scrollNodes = list6;
        this.collapseInfo = c326790Ckk;
        this.loadingMore = z;
        this.hasMore = z2;
        this.lastPageState = c328710Cnq;
        this.pendantsVOS = map2;
        this.leftPanGuideVO = leftPanGuideVO;
        this.interactTime = i;
        this.addCartGuide = c336210Czw;
        this.bottomTipsVisible = bool;
        this.globalAction = c328650Cnk;
        this.pdpLynxDataAfterPack = jSONObject;
        this.detailImageList = list7;
        this.supermarketCartBarData = map3;
        this.topNavVO = topNavVO;
        this.bottomNavVO = bottomNavVO;
        this.topBannerVO = topBannerVO;
        this.titleSingleLineData = c319600CXz;
        this.galleryVO = galleryVO;
        this.commentPreloadData = str;
        this.instantRevisionRecommendData = list8;
        this.moreVideo = headMoreVideo;
        this.containerLayout = jsonObject;
    }
}
