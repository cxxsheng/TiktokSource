package com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum;

import O.O;
import X.C1027220cjF;
import Y.AObjectS164S0100000_26;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagViewGroup;
import com.ss.android.ugc.aweme.search.tag.helper.TagOriginHelper;
import com.ss.android.ugc.aweme.search.tag.listener.TagViewListener;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.ProductImagePriceInfo;
import com.ss.ugc.aweme.SpecialImageStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class HorizonSearchAutoTagPresenter implements TagViewListener {
    public final CommonHorizonParams LIZ;
    public int LIZIZ;
    public Aweme LIZJ;
    public Fragment LIZLLL;
    public Fragment LJ;
    public int LJFF;
    public int LJI;
    public List<SearchVTagInfo> LJII;
    public int LJIIIIZZ;
    public FeedItemFragmentVM LJIIIZ;
    public IFeedSlidesPhotosVM LJIIJ;
    public boolean LJIIJJI;
    public final AObjectS164S0100000_26 LJIIL;

    public final void LIZ() {
        SearchTagViewGroup searchTagViewGroup;
        this.LJI = -1;
        ICommonHorizonView commonHorizonView = this.LIZ.getCommonHorizonView();
        if (commonHorizonView == null) {
            return;
        }
        HandyViewPager handyViewPager = commonHorizonView.getHandyViewPager();
        int childCount = handyViewPager.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(handyViewPager, i);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            HorizonPagerAdapter.Holder childViewHolder = commonHorizonView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            if (childViewHolder != null) {
                ViewModel viewModel = new ViewModelProvider(childViewHolder.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
                Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
                View searchTagViewGroup2 = ((HolderAbilityVM) viewModel).getSearchTagViewGroup();
                if ((searchTagViewGroup2 instanceof SearchTagViewGroup) && (searchTagViewGroup = (SearchTagViewGroup) searchTagViewGroup2) != null) {
                    searchTagViewGroup.LJFF();
                }
            }
        }
    }

    public HorizonSearchAutoTagPresenter(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        this.LJI = -1;
        this.LJIIL = new AObjectS164S0100000_26(this, 156);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.ui.SearchTagViewGroup] */
    public final void LIZIZ(int i) {
        ICommonHorizonView commonHorizonView;
        HorizonPagerAdapter.Holder currentViewHolder;
        ?? r6;
        View feedHolderRootView;
        ?? EmptyList;
        List<InteractStickerStruct> interactStickerStructs;
        if (this.LIZIZ != 2 || !this.LJIIJJI || i < 0) {
            return;
        }
        if (CleanModeService.INSTANCE.isCleanModeOn(this.LJ, this.LIZ.getEventType())) {
            CrashlyticsWrapper.log(4, "SlidesPhotosSearchTagPresenter", "clean mode is enabled");
            return;
        }
        TagOriginHelper.INSTANCE.getClass();
        if (!TagOriginHelper.LIZIZ(null, null)) {
            CrashlyticsWrapper.log(4, "SlidesPhotosSearchTagPresenter", "checkPrivacy failed");
            return;
        }
        if (PrivacyPermissionService.LIZIZ.LIZ(this.LIZJ)) {
            CrashlyticsWrapper.log(4, "VideoSearchTagPresenter", "isPrivate video or photos");
            return;
        }
        Aweme aweme = this.LIZJ;
        if (aweme != null && (interactStickerStructs = aweme.getInteractStickerStructs()) != null) {
            Iterator it = interactStickerStructs.iterator();
            while (it.hasNext()) {
                Integer num = ((InteractStickerStruct) it.next()).imageIndex;
                if (num != null && num.intValue() == i) {
                    return;
                }
            }
        }
        if (this.LJI != i && (commonHorizonView = this.LIZ.getCommonHorizonView()) != null && (currentViewHolder = commonHorizonView.getCurrentViewHolder()) != null) {
            ViewModel viewModel = new ViewModelProvider(currentViewHolder.getInnerOwner()).get((Class<ViewModel>) HolderAbilityVM.class);
            Intrinsics.checkNotNullExpressionValue(viewModel, "ViewModelProvider(innerOwner).get(VM::class.java)");
            HolderAbilityVM holderAbilityVM = (HolderAbilityVM) viewModel;
            View searchTagViewGroup = holderAbilityVM.getSearchTagViewGroup();
            if ((searchTagViewGroup instanceof SearchTagViewGroup) && (r6 = (SearchTagViewGroup) searchTagViewGroup) != 0) {
                this.LJI = i;
                r6.setItemPlayTime(this.LJFF);
                IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.LJIIJ;
                if (iFeedSlidesPhotosVM != null) {
                    feedHolderRootView = iFeedSlidesPhotosVM.getFeedHolderRootView();
                } else {
                    feedHolderRootView = null;
                }
                r6.setHolderRootView(feedHolderRootView);
                r6.setEnterFrom(this.LIZ.getEventType());
                r6.setPhotoBitmap(new ALambdaS857S0100000_26(holderAbilityVM, 883));
                r6.setTagViewListener(this);
                r6.setAllowPauseButton(true);
                Fragment fragment = this.LIZLLL;
                if (fragment == null) {
                    fragment = this.LJ;
                }
                r6.LIZIZ(fragment, this.LIZ.getAweme());
                List<SearchVTagInfo> list = this.LJII;
                if (list != null) {
                    EmptyList = new ArrayList();
                    for (Object obj : list) {
                        SearchVTagInfo searchVTagInfo = (SearchVTagInfo) obj;
                        Integer num2 = searchVTagInfo.start;
                        if (num2 != null) {
                            int iIntValue = num2.intValue();
                            Integer num3 = searchVTagInfo.end;
                            if (num3 != null) {
                                int iIntValue2 = num3.intValue();
                                int i2 = this.LJFF;
                                if (iIntValue <= i2 && i2 <= iIntValue2) {
                                    EmptyList.add(obj);
                                }
                            }
                        }
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                r6.LJI(EmptyList, null);
                r6.LIZ(null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.tag.listener.TagViewListener
    public final void onSearchTagShow(SearchVTagInfo searchVTagInfo, Aweme aweme) {
        String str;
        int adType;
        ProductImagePriceInfo productImagePriceInfo;
        AwemeRawAd awemeRawAdLIZIZ;
        Long creativeId;
        if (aweme != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
            String ecomTuwenType = C1027220cjF.LIZIZ().getEcomTuwenType(aweme);
            if (ecomTuwenType != null) {
                eventMapBuilderNewBuilder.appendParam("ecom_tuwen_type", ecomTuwenType);
            }
            String ecomTuwenPostType = C1027220cjF.LIZIZ().getEcomTuwenPostType(aweme);
            if (ecomTuwenPostType != null) {
                eventMapBuilderNewBuilder.appendParam("ecom_tuwen_post_type", ecomTuwenPostType);
            }
            String ecomTuwenGuideInfo = C1027220cjF.LIZIZ().getEcomTuwenGuideInfo(aweme);
            if (ecomTuwenGuideInfo != null) {
                eventMapBuilderNewBuilder.appendParam("ecom_tuwen_guide_info", ecomTuwenGuideInfo);
            }
            String string = null;
            if (searchVTagInfo != null) {
                str = searchVTagInfo.tagName;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("product_label_name", O.C("search_", str));
            eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ.getEventType());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("follow_status", aweme.getFollowStatus());
            if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                eventMapBuilderNewBuilder.appendParam("cid", String.valueOf(creativeId.longValue()));
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                adType = awemeRawAdLIZIZ2.getAdType();
            } else {
                adType = 0;
            }
            eventMapBuilderNewBuilder.appendParam("ad_type", adType);
            eventMapBuilderNewBuilder.appendParam("request_id", aweme.getRequestId());
            eventMapBuilderNewBuilder.appendParam("ecom_entrance_form", "video_cart_tag");
            SpecialImageStruct specialImageStruct = aweme.specialImageInfo;
            if (specialImageStruct != null && (productImagePriceInfo = specialImageStruct.productInfo) != null) {
                string = Long.valueOf(productImagePriceInfo.anchorType).toString();
            }
            eventMapBuilderNewBuilder.appendParam("anchor_type", string);
            eventMapBuilderNewBuilder.appendParam("aweme_type", String.valueOf(aweme.getAwemeType()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_product_label_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum.HorizonSearchAutoTagPresenter", "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum.HorizonSearchAutoTagPresenter", "logTagShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/search/visualsearch/searchvtag/SearchVTagInfo;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.search.tag.listener.TagViewListener
    public final void onSearchTagClick(SearchVTagInfo searchVTagInfo, Aweme aweme) {
        String str;
        int adType;
        String string;
        int adType2;
        String string2;
        ProductImagePriceInfo productImagePriceInfo;
        AwemeRawAd awemeRawAdLIZIZ;
        Long creativeId;
        ProductImagePriceInfo productImagePriceInfo2;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long creativeId2;
        String str2 = null;
        if (aweme != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
            String ecomTuwenType = C1027220cjF.LIZIZ().getEcomTuwenType(aweme);
            if (ecomTuwenType != null) {
                eventMapBuilderNewBuilder.appendParam("ecom_tuwen_type", ecomTuwenType);
            }
            String ecomTuwenPostType = C1027220cjF.LIZIZ().getEcomTuwenPostType(aweme);
            if (ecomTuwenPostType != null) {
                eventMapBuilderNewBuilder.appendParam("ecom_tuwen_post_type", ecomTuwenPostType);
            }
            String ecomTuwenGuideInfo = C1027220cjF.LIZIZ().getEcomTuwenGuideInfo(aweme);
            if (ecomTuwenGuideInfo != null) {
                eventMapBuilderNewBuilder.appendParam("ecom_tuwen_guide_info", ecomTuwenGuideInfo);
            }
            StringBuilder sb = new StringBuilder("search_");
            if (searchVTagInfo != null) {
                str = searchVTagInfo.tagName;
            } else {
                str = null;
            }
            sb.append(str);
            eventMapBuilderNewBuilder.appendParam("product_label_name", sb.toString());
            eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ.getEventType());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("follow_status", aweme.getFollowStatus());
            if (aweme.isAd() && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId2 = awemeRawAdLIZIZ2.getCreativeId()) != null) {
                eventMapBuilderNewBuilder.appendParam("cid", String.valueOf(creativeId2.longValue()));
            }
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null) {
                adType = awemeRawAdLIZIZ3.getAdType();
            } else {
                adType = 0;
            }
            eventMapBuilderNewBuilder.appendParam("ad_type", adType);
            eventMapBuilderNewBuilder.appendParam("request_id", aweme.getRequestId());
            eventMapBuilderNewBuilder.appendParam("ecom_entrance_form", "video_cart_tag");
            SpecialImageStruct specialImageStruct = aweme.specialImageInfo;
            if (specialImageStruct != null && (productImagePriceInfo2 = specialImageStruct.productInfo) != null) {
                string = Long.valueOf(productImagePriceInfo2.anchorType).toString();
            } else {
                string = null;
            }
            eventMapBuilderNewBuilder.appendParam("anchor_type", string);
            eventMapBuilderNewBuilder.appendParam("aweme_type", String.valueOf(aweme.getAwemeType()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_product_label_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum.HorizonSearchAutoTagPresenter", "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum.HorizonSearchAutoTagPresenter", "logTagClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/search/visualsearch/searchvtag/SearchVTagInfo;)V", "0");
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
            eventMapBuilderNewBuilder2.appendParam("enter_from", this.LIZ.getEventType());
            eventMapBuilderNewBuilder2.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder2.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder2.appendParam("follow_status", aweme.getFollowStatus());
            if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                eventMapBuilderNewBuilder2.appendParam("cid", String.valueOf(creativeId.longValue()));
            }
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ4 != null) {
                adType2 = awemeRawAdLIZIZ4.getAdType();
            } else {
                adType2 = 0;
            }
            eventMapBuilderNewBuilder2.appendParam("ad_type", adType2);
            String ecomTuwenType2 = C1027220cjF.LIZIZ().getEcomTuwenType(aweme);
            if (ecomTuwenType2 != null) {
                eventMapBuilderNewBuilder2.appendParam("ecom_tuwen_type", ecomTuwenType2);
            }
            String ecomTuwenPostType2 = C1027220cjF.LIZIZ().getEcomTuwenPostType(aweme);
            if (ecomTuwenPostType2 != null) {
                eventMapBuilderNewBuilder2.appendParam("ecom_tuwen_post_type", ecomTuwenPostType2);
            }
            String ecomTuwenGuideInfo2 = C1027220cjF.LIZIZ().getEcomTuwenGuideInfo(aweme);
            if (ecomTuwenGuideInfo2 != null) {
                eventMapBuilderNewBuilder2.appendParam("ecom_tuwen_guide_info", ecomTuwenGuideInfo2);
            }
            eventMapBuilderNewBuilder2.appendParam("request_id", aweme.getRequestId());
            eventMapBuilderNewBuilder2.appendParam("ecom_entrance_form", "video_cart_tag");
            SpecialImageStruct specialImageStruct2 = aweme.specialImageInfo;
            if (specialImageStruct2 != null && (productImagePriceInfo = specialImageStruct2.productInfo) != null) {
                string2 = Long.valueOf(productImagePriceInfo.anchorType).toString();
            } else {
                string2 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("anchor_type", string2);
            eventMapBuilderNewBuilder2.appendParam("aweme_type", String.valueOf(aweme.getAwemeType()));
            StringBuilder sb2 = new StringBuilder("link_search_{");
            if (searchVTagInfo != null) {
                str2 = searchVTagInfo.tagName;
            }
            sb2.append(str2);
            sb2.append('}');
            eventMapBuilderNewBuilder2.appendParam("ecom_tuwen_click_area", sb2.toString());
            eventMapBuilderNewBuilder2.appendParam("ecom_tuwen_click_frame", "other");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("product_entrance_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum.HorizonSearchAutoTagPresenter", "com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.photoalbum.HorizonSearchAutoTagPresenter", "logEntranceClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/search/visualsearch/searchvtag/SearchVTagInfo;)V", "0");
        }
    }
}
