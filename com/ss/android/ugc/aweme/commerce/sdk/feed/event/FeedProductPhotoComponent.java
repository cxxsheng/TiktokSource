package com.ss.android.ugc.aweme.commerce.sdk.feed.event;

import X.C1036480cyB;
import X.C1036490cyC;
import X.C1328480kZ9;
import X.C1657820t8L;
import X.C2020007ox;
import X.InterfaceC1036470cyA;
import X.InterfaceC1036500cyD;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.ies.ugc.aweme.photos.extend.PhotoEntrancePriority;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.commerce.sdk.feed.event.FeedProductPhotoComponent;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.ProductImagePriceInfo;
import com.ss.ugc.aweme.SpecialImageStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes18.dex */
public final class FeedProductPhotoComponent extends AbsFeedComponent {
    public final List<InterfaceC1036470cyA> j;
    public int k;
    public final C1036490cyC l;

    /* renamed from: m, reason: collision with root package name */
    public final C1036480cyB f9061m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedProductPhotoComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZLLL(InterfaceC1036500cyD.class, this.f9061m);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0cyC] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0cyB] */
    public FeedProductPhotoComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new ArrayList();
        this.l = new ViewPager.OnPageChangeListener() { // from class: X.0cyC
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                FeedProductPhotoComponent feedProductPhotoComponent = this.a;
                feedProductPhotoComponent.k = i;
                if (i == 0) {
                    Iterator<InterfaceC1036470cyA> it = feedProductPhotoComponent.j.iterator();
                    while (it.hasNext()) {
                        it.next().run();
                    }
                    ((ArrayList) this.a.j).clear();
                }
            }
        };
        this.f9061m = new InterfaceC1036500cyD() { // from class: X.0cyB
            @Override // X.InterfaceC1036500cyD
            public final PhotoEntrancePriority getPriority() {
                return PhotoEntrancePriority.PRODUCT;
            }

            @Override // X.InterfaceC1036500cyD
            public final boolean LJIIIZ(C1036510cyE params) {
                Activity activityP;
                String string;
                PenetrateTouchRelativeLayout penetrateTouchRelativeLayout;
                ImageUrlStruct imageUrlStruct;
                String str;
                String string2;
                String string3;
                String string4;
                VideoViewHolder videoViewHolder;
                Intrinsics.checkNotNullParameter(params, "params");
                Aweme aweme = params.LIZ;
                SpecialImageStruct specialImageStruct = aweme.specialImageInfo;
                if (specialImageStruct == null || TextUtils.isEmpty(specialImageStruct.detailSchema) || (activityP = feedContext.getActivityP()) == null || specialImageStruct.imageType != 1) {
                    return false;
                }
                FeedParam feedParamP = feedContext.getFeedParamP();
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(feedContext.getFragmentP());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c70244.d67300", pageFinderVia, null);
                if (strCreateJumpSourceBtmToken == null || (string = Uri.parse(specialImageStruct.detailSchema).buildUpon().appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken).toString()) == null) {
                    string = specialImageStruct.detailSchema;
                }
                IFeedViewHolder currentViewHolderP = feedContext.getCurrentViewHolderP();
                ICommonHorizonView iCommonHorizonViewLJJZ = this.LJJZ(currentViewHolderP);
                String str2 = "";
                if (iCommonHorizonViewLJJZ != null && this.k == 0) {
                    iCommonHorizonViewLJJZ.stopLoop();
                    ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
                    View pinchOriginView = iCommonHorizonViewLJJZ.getPinchOriginView();
                    if ((currentViewHolderP instanceof VideoViewHolder) && (videoViewHolder = (VideoViewHolder) currentViewHolderP) != null) {
                        penetrateTouchRelativeLayout = videoViewHolder.x;
                    } else {
                        penetrateTouchRelativeLayout = null;
                    }
                    List<ImageUrlStruct> list = aweme.images;
                    if (list != null) {
                        imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, aweme.photosCurPos);
                    } else {
                        imageUrlStruct = null;
                    }
                    ProductImagePriceInfo productImagePriceInfo = specialImageStruct.productInfo;
                    if (productImagePriceInfo != null) {
                        str = productImagePriceInfo.commodityId;
                        string2 = Long.valueOf(productImagePriceInfo.commodityType).toString();
                    } else {
                        str = null;
                        string2 = null;
                    }
                    ProductImagePriceInfo productImagePriceInfo2 = specialImageStruct.productInfo;
                    if (productImagePriceInfo2 != null) {
                        string3 = Long.valueOf(productImagePriceInfo2.productId).toString();
                    } else {
                        string3 = null;
                    }
                    ProductImagePriceInfo productImagePriceInfo3 = specialImageStruct.productInfo;
                    if (productImagePriceInfo3 != null) {
                        string4 = Long.valueOf(productImagePriceInfo3.anchorType).toString();
                    } else {
                        string4 = null;
                    }
                    C1026560ciB c1026560ciB = new C1026560ciB(str, string2, string3, string4);
                    String str3 = params.LIZJ;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    String eventType = feedParamP.getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                    PenetrateTouchRelativeLayout penetrateTouchRelativeLayout2 = penetrateTouchRelativeLayout;
                    iCommerceServiceLIZIZ.jumpProductDetailFromProductImage(activityP, pinchOriginView, penetrateTouchRelativeLayout2, imageUrlStruct, string, aweme, c1026560ciB, str2, eventType, C1027220cjF.LIZIZ().getEcomImageClickFrame(aweme));
                    return true;
                }
                List<InterfaceC1036470cyA> list2 = this.j;
                String str4 = params.LIZJ;
                if (str4 == null) {
                    str4 = "";
                }
                String eventType2 = feedParamP.getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
                ((ArrayList) list2).add(new InterfaceC1036470cyA(currentViewHolderP, activityP, aweme, specialImageStruct, str4, eventType2, iCommonHorizonViewLJJZ, string) { // from class: X.0cy9
                    public final long LIZ;
                    public final IFeedViewHolder LIZIZ;
                    public final Activity LIZJ;
                    public final Aweme LIZLLL;
                    public final SpecialImageStruct LJ;
                    public final String LJFF;
                    public final String LJI;
                    public final ICommonHorizonView LJII;
                    public final String LJIIIIZZ;

                    @Override // X.InterfaceC1036470cyA
                    public final void run() {
                        View pinchOriginView2;
                        PenetrateTouchRelativeLayout penetrateTouchRelativeLayout3;
                        ImageUrlStruct imageUrlStruct2;
                        String str5;
                        String string5;
                        String string6;
                        VideoViewHolder videoViewHolder2;
                        if (SystemClock.elapsedRealtime() - this.LIZ >= 1000) {
                            return;
                        }
                        ICommonHorizonView iCommonHorizonView = this.LJII;
                        if (iCommonHorizonView != null) {
                            iCommonHorizonView.stopLoop();
                        }
                        ICommerceService iCommerceServiceLIZIZ2 = C1027220cjF.LIZIZ();
                        Activity activity = this.LIZJ;
                        ICommonHorizonView iCommonHorizonView2 = this.LJII;
                        String string7 = null;
                        if (iCommonHorizonView2 != null) {
                            pinchOriginView2 = iCommonHorizonView2.getPinchOriginView();
                        } else {
                            pinchOriginView2 = null;
                        }
                        IFeedViewHolder iFeedViewHolder = this.LIZIZ;
                        if ((iFeedViewHolder instanceof VideoViewHolder) && (videoViewHolder2 = (VideoViewHolder) iFeedViewHolder) != null) {
                            penetrateTouchRelativeLayout3 = videoViewHolder2.x;
                        } else {
                            penetrateTouchRelativeLayout3 = null;
                        }
                        Aweme aweme2 = this.LIZLLL;
                        List<ImageUrlStruct> list3 = aweme2.images;
                        if (list3 != null) {
                            imageUrlStruct2 = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list3, aweme2.photosCurPos);
                        } else {
                            imageUrlStruct2 = null;
                        }
                        String str6 = this.LJIIIIZZ;
                        if (str6 == null) {
                            str6 = this.LJ.detailSchema;
                        }
                        Aweme aweme3 = this.LIZLLL;
                        ProductImagePriceInfo productImagePriceInfo4 = this.LJ.productInfo;
                        if (productImagePriceInfo4 != null) {
                            str5 = productImagePriceInfo4.commodityId;
                            string5 = Long.valueOf(productImagePriceInfo4.commodityType).toString();
                        } else {
                            str5 = null;
                            string5 = null;
                        }
                        ProductImagePriceInfo productImagePriceInfo5 = this.LJ.productInfo;
                        if (productImagePriceInfo5 != null) {
                            string6 = Long.valueOf(productImagePriceInfo5.productId).toString();
                        } else {
                            string6 = null;
                        }
                        ProductImagePriceInfo productImagePriceInfo6 = this.LJ.productInfo;
                        if (productImagePriceInfo6 != null) {
                            string7 = Long.valueOf(productImagePriceInfo6.anchorType).toString();
                        }
                        iCommerceServiceLIZIZ2.jumpProductDetailFromProductImage(activity, pinchOriginView2, penetrateTouchRelativeLayout3, imageUrlStruct2, str6, aweme3, new C1026560ciB(str5, string5, string6, string7), this.LJFF, this.LJI, C1027220cjF.LIZIZ().getEcomImageClickFrame(this.LIZLLL));
                    }

                    {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        Intrinsics.checkNotNullParameter(activityP, "activity");
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        Intrinsics.checkNotNullParameter(specialImageStruct, "specialImageInfo");
                        Intrinsics.checkNotNullParameter(str4, "enterMethod");
                        Intrinsics.checkNotNullParameter(eventType2, "eventType");
                        this.LIZ = jElapsedRealtime;
                        this.LIZIZ = currentViewHolderP;
                        this.LIZJ = activityP;
                        this.LIZLLL = aweme;
                        this.LJ = specialImageStruct;
                        this.LJFF = str4;
                        this.LJI = eventType2;
                        this.LJII = iCommonHorizonViewLJJZ;
                        this.LJIIIIZZ = string;
                    }
                });
                return true;
            }
        };
    }

    public final ICommonHorizonView LJJZ(IFeedViewHolder iFeedViewHolder) {
        IFeedSlidesPhotosVM feedSlidesPhotosVM;
        C1657820t8L c1657820t8LBh0;
        if (iFeedViewHolder == null || (feedSlidesPhotosVM = iFeedViewHolder.getFeedSlidesPhotosVM()) == null || (c1657820t8LBh0 = feedSlidesPhotosVM.bh0()) == null) {
            return null;
        }
        return (ICommonHorizonView) c1657820t8LBh0.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        this.k = 0;
        ICommonHorizonView iCommonHorizonViewLJJZ = LJJZ(getCurrentViewHolder());
        if (iCommonHorizonViewLJJZ != null) {
            iCommonHorizonViewLJJZ.addOnPageChangeListener(this.l);
        }
    }

    @Subscribe
    public final void onReceiveSetCurrentImagePositionEvent(C2020007ox c2020007ox) {
        Aweme aweme;
        Aweme currentAweme;
        String aid;
        SpecialImageStruct specialImageStruct;
        List<ImageUrlStruct> list;
        ICommonHorizonView iCommonHorizonViewLJJZ;
        if (c2020007ox == null || (aweme = c2020007ox.LIZ) == null || (currentAweme = getCurrentAweme()) == null) {
            return;
        }
        String aid2 = aweme.getAid();
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null) {
            aid = currentAweme2.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid2, aid) || (specialImageStruct = currentAweme.specialImageInfo) == null || specialImageStruct.imageType != 1 || (list = currentAweme.images) == null) {
            return;
        }
        int size = list.size();
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            if (Intrinsics.areEqual(c2020007ox.LIZIZ, list.get(i2).uri)) {
                i = i2;
            }
        }
        if (i >= 0 && (iCommonHorizonViewLJJZ = LJJZ(getCurrentViewHolder())) != null) {
            iCommonHorizonViewLJJZ.setCurrentPosition(i, false, 0L);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        EventBusWrapper.register(this);
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZIZ(InterfaceC1036500cyD.class, this.f9061m);
        }
    }
}
