package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.root;

import X.C1365560lWx;
import X.C1365630lX4;
import X.C1365650lX6;
import X.C1382180lxl;
import X.C1382200lxn;
import X.C1396930mLY;
import X.C1401400mSl;
import X.C1654000t2B;
import X.C20554315Og;
import X.InterfaceC1653570t1U;
import X.InterfaceC1653790t1q;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.doublecamera.component.ComposeImagesView;
import com.ss.android.ugc.aweme.closefriends.feed.utils.MomentResizeUtil;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedImageView;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bridge.CloseFriendsMomentPageBridgePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bridge.MomentFirstFramePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsBasePhotoPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsFeedAdaptionPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsMomentReportPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsPageDualPhotoPresenter$loadImage$3;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsPageDualPhotoPresenter$loadImage$4;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsWidgetGuidePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.MomentItemColorPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.MomentPageDualPhotoModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.MomentPagePhotoModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.digg.MomentPageFeedDiggModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.gaussianblur.MomentContentBlurPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.gaussianblur.MomentReverseFriendGaussianBlurModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.gaussianblur.MomentReverseFriendGaussianBlurPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.more.CloseFriendsFeedDownloadPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.more.CloseFriendsFeedMorePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.CloseFriendsPageTitleTagPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentContainerScrollAnimPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentPageTopLayoutModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentPageTopLayoutPresenter;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.long_press.module.FeedLongPressLayoutModule;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPagePhotosRootModule extends QUIModule implements InterfaceC1653570t1U {
    public final View a;
    public final LegacyParams b;
    public final ArrayList<InterfaceC1653790t1q> c;
    public final QGroupPresenter2 d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MomentPagePhotosRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = this.d;
        qGroupPresenter2.add(new CloseFriendsMomentReportPresenter());
        qGroupPresenter2.add(new CloseFriendsMomentPageBridgePresenter());
        qGroupPresenter2.add(new MomentFirstFramePresenter());
        qGroupPresenter2.add(new C1401400mSl());
        qGroupPresenter2.add(new C1396930mLY());
        qGroupPresenter2.add(new CloseFriendsWidgetGuidePresenter());
        qGroupPresenter2.add(new CloseFriendsFeedAdaptionPresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        C1654000t2B.LIZ(this, arrayList, this.c);
        arrayList.add(new FeedLongPressLayoutModule(this.b));
        arrayList.add(new MomentReverseFriendGaussianBlurModule(new MomentReverseFriendGaussianBlurPresenter()));
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new MomentItemColorPresenter());
        qGroupPresenter2.add(new MomentContentBlurPresenter(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.id.dx__res_0x7f0a1da6))));
        qGroupPresenter2.add(new C1365560lWx());
        qGroupPresenter2.add(new CloseFriendsBasePhotoPresenter() { // from class: X.0mLa
            @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsBasePhotoPresenter
            public final void f0() {
                ViewParent parent;
                VerticalViewPager verticalViewPagerLJFF = this.d.mFeedContext.feedViewPagerContext().LJFF();
                MomentRoundedImageView momentRoundedImageView = this.n;
                View view = null;
                if (momentRoundedImageView != null) {
                    parent = momentRoundedImageView.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
                MomentResizeUtil.LJ(view, verticalViewPagerLJFF, this.a.LJI);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsBasePhotoPresenter
            public final void c0(int i) {
                C1401650mTA c1401650mTA = this.a.LIZIZ;
                if (c1401650mTA != null) {
                    c1401650mTA.Zk1(i);
                }
            }
        });
        arrayList.add(new MomentPagePhotoModule(qGroupPresenter2));
        QGroupPresenter2 qGroupPresenter22 = new QGroupPresenter2();
        qGroupPresenter22.add(new MomentPageTopLayoutPresenter());
        qGroupPresenter22.add(new C1382200lxn());
        qGroupPresenter22.add(new C1382180lxl());
        qGroupPresenter22.add(new CloseFriendsPageTitleTagPresenter());
        qGroupPresenter22.add(new C20554315Og("close_friends_moment", null, null));
        qGroupPresenter22.add(new MomentContainerScrollAnimPresenter());
        QGroupPresenter2 qGroupPresenter23 = new QGroupPresenter2();
        qGroupPresenter23.add(new CloseFriendsFeedMorePresenter());
        qGroupPresenter23.add(new CloseFriendsFeedDownloadPresenter());
        qGroupPresenter23.add(new C1365630lX4());
        qGroupPresenter23.add(new C1365650lX6());
        qGroupPresenter22.add(qGroupPresenter23);
        arrayList.add(new MomentPageTopLayoutModule(qGroupPresenter22));
        QGroupPresenter2 qGroupPresenter24 = new QGroupPresenter2();
        qGroupPresenter24.add(new MomentSyncPresenter() { // from class: X.0mRt
            public ComposeImagesView n;

            @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
            public final void T(VideoItemParams videoItemParams) {
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                super.T(videoItemParams);
            }

            @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
            public final void initView(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                ComposeImagesView composeImagesView = (ComposeImagesView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.dya);
                if (composeImagesView != null) {
                    float fLJ = MomentUtilsInnerKt.LJ();
                    composeImagesView.LJ(Float.valueOf(fLJ), Float.valueOf(MomentUtilsInnerKt.LIZLLL()));
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f06009d));
                    gradientDrawable.setCornerRadius(fLJ);
                    composeImagesView.setBackground(gradientDrawable);
                } else {
                    composeImagesView = null;
                }
                this.n = composeImagesView;
            }

            /* JADX WARN: Type inference failed for: r0v18, types: [X.0mSE] */
            @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
            public final void bind(VideoItemParams videoItemParams) {
                Object parent;
                View view;
                InterfaceC1400690mRc interfaceC1400690mRc;
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                super.bind(videoItemParams);
                VerticalViewPager verticalViewPagerLJFF = this.d.mFeedContext.feedViewPagerContext().LJFF();
                ComposeImagesView composeImagesView = this.n;
                InterfaceC1400690mRc interfaceC1400690mRc2 = null;
                if (composeImagesView != null) {
                    parent = composeImagesView.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    view = null;
                }
                MomentResizeUtil.LJ(view, verticalViewPagerLJFF, this.a.LJI);
                ComposeImagesView composeImagesView2 = this.n;
                if (composeImagesView2 != null && (interfaceC1400690mRc = this.a.LJI) != null) {
                    if (interfaceC1400690mRc instanceof InterfaceC1401550mT0) {
                        interfaceC1400690mRc2 = interfaceC1400690mRc;
                    }
                    InterfaceC1401550mT0 interfaceC1401550mT0 = (InterfaceC1401550mT0) interfaceC1400690mRc2;
                    if (interfaceC1401550mT0 != null) {
                        composeImagesView2.setVisibility(0);
                        String strId = interfaceC1401550mT0.id();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        IMomentPost.SCENE scene = IMomentPost.SCENE.HIGH_RES;
                        linkedHashMap.put("background_uri", interfaceC1401550mT0.LJ(scene));
                        IMomentPost.SCENE scene2 = IMomentPost.SCENE.LOW_RES;
                        linkedHashMap.put("background_thumbnail_uri", interfaceC1401550mT0.LJ(scene2));
                        linkedHashMap.put("drag_uri", interfaceC1401550mT0.LJI(scene));
                        linkedHashMap.put("drag_thumbnail_uri", interfaceC1401550mT0.LJI(scene2));
                        composeImagesView2.LIZLLL(new C1400930mS0(strId, linkedHashMap, "_moment_feed", this.d.LJIJ(), false, this.d.LJJ().getEnterFrom(), new InterfaceC1400890mRw() { // from class: X.0mRv
                        }, new ViewOnTouchListenerC1401110mSI(composeImagesView2.getBackgroundView(), new InterfaceC1401090mSG() { // from class: X.0mSE
                            @Override // X.InterfaceC1401090mSG
                            public final void LIZLLL() {
                                C1025120cfr c1025120cfr;
                                C1400860mRt c1400860mRt = this.LIZ;
                                VideoItemParams videoItemParams2 = c1400860mRt.h;
                                if (videoItemParams2 != null && (c1025120cfr = videoItemParams2.feedItemFragment) != null && c1025120cfr.isAdded() && c1025120cfr.getActivity() != null && !C21629519e6.LJJJJLL(c1400860mRt.l)) {
                                    InterfaceC1401080mSF interfaceC1401080mSF = (InterfaceC1401080mSF) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC1401080mSF.class);
                                    if (interfaceC1401080mSF != null) {
                                        interfaceC1401080mSF.LLJLLL();
                                    }
                                    MomentUtilsInnerKt.LJIILIIL();
                                }
                            }
                        }), new CloseFriendsPageDualPhotoPresenter$loadImage$3(this), new CloseFriendsPageDualPhotoPresenter$loadImage$4(this), AFLambdaS327S0000000_29.get$arr$(209), AFLambdaS327S0000000_29.get$arr$(210)));
                    }
                }
            }
        });
        qGroupPresenter24.add(new MomentItemColorPresenter());
        qGroupPresenter24.add(new MomentContentBlurPresenter(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.id.dya))));
        arrayList.add(new MomentPageDualPhotoModule(qGroupPresenter24));
        arrayList.add(new MomentPageFeedDiggModule());
        return arrayList;
    }

    @Override // X.InterfaceC1653570t1U
    public final void LJIILIIL(InterfaceC1653790t1q buildSubModuleListener) {
        Intrinsics.checkNotNullParameter(buildSubModuleListener, "buildSubModuleListener");
        this.c.add(buildSubModuleListener);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentPagePhotosRootModule(View quickRoot, LegacyParams legacyParams, VideoItemParams videoItemParams) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        this.a = quickRoot;
        this.b = legacyParams;
        this.c = new ArrayList<>();
        this.d = new QGroupPresenter2();
    }
}
