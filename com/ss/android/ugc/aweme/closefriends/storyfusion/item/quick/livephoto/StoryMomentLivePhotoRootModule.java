package com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.livephoto;

import X.C1366490lYS;
import X.C1396810mLM;
import X.C1396840mLP;
import X.C1402790mV0;
import X.C2264311DdC;
import Y.AObserverS259S0100000_29;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.feed.utils.MomentResizeUtil;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.livephoto.MomentLongPressModule;
import com.ss.android.ugc.aweme.closefriends.settings.StoryMomentBlurBGSwitch;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.StoryMomentBaseRootModule;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.blurbg.StoryMomentBlurBackgroundModule;
import com.ss.android.ugc.aweme.familiar.api.SocialFamiliarSettingData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class StoryMomentLivePhotoRootModule extends StoryMomentBaseRootModule {
    public final LegacyParams b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "StoryMomentLivePhotoRootModule";
    }

    @Override // com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.StoryMomentBaseRootModule
    public final List<QIPresenter> LJIJ(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.StoryMomentBaseRootModule
    public final Collection<QUIModule> LJIIZILJ(View rootView) {
        Integer momentStoryMerge;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new StoryMomentLivePhotoModule(CollectionsKt__CollectionsKt.listOf((Object[]) new MomentSyncPresenter[]{new C1396840mLP() { // from class: X.0mLS
            public FrameLayout o;

            @Override // X.AbstractC1400490mRI
            public final float Z() {
                return MomentUtilsInnerKt.LJII();
            }

            @Override // X.C1396840mLP, X.AbstractC1400490mRI
            public final void c0() {
                MomentResizeUtil.LJFF(this.o, this.d.mFeedContext.feedViewPagerContext().LJFF(), this.a.LJI);
            }

            @Override // X.AbstractC1400490mRI, com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
            public final void initView(View rootView2) {
                Intrinsics.checkNotNullParameter(rootView2, "rootView");
                super.initView(rootView2);
                this.o = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.dyc);
            }

            @Override // X.C1396840mLP, com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
            public final void observeVM(Fragment fragment) {
                QLiveData<Integer> doAdaptation;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                super.observeVM(fragment);
                FeedItemFragmentVM feedItemFragmentVM = this.i;
                if (feedItemFragmentVM != null && (doAdaptation = feedItemFragmentVM.getDoAdaptation()) != null) {
                    doAdaptation.observe(fragment, new AObserverS259S0100000_29(this, 58));
                }
            }

            @Override // X.C1396840mLP, X.AbstractC1400490mRI, com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
            public final void bind(VideoItemParams videoItemParams) {
                Video video;
                UrlModel originCover;
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                super.bind(videoItemParams);
                Aweme aweme = this.l;
                if (aweme != null) {
                    List<ImageUrlStruct> list = aweme.images;
                    if ((list == null || list.size() == 0) && (video = aweme.getVideo()) != null && (originCover = video.getOriginCover()) != null) {
                        ImageUrlStruct imageUrlStruct = new ImageUrlStruct();
                        imageUrlStruct.uri = originCover.getUri();
                        imageUrlStruct.urlList = originCover.getUrlList();
                        Integer height = originCover.getHeight();
                        Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
                        imageUrlStruct.height = height.intValue();
                        Integer width = originCover.getWidth();
                        Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
                        imageUrlStruct.width = width.intValue();
                        aweme.images = CollectionsKt__CollectionsJVMKt.listOf(imageUrlStruct);
                    }
                }
            }
        }, new StoryMomentLivePhotoPinchPresenter()})));
        SocialFamiliarSettingData socialFamiliarSettingData = C2264311DdC.LIZIZ.LJIIJJI().get();
        if (socialFamiliarSettingData == null || (momentStoryMerge = socialFamiliarSettingData.getMomentStoryMerge()) == null || momentStoryMerge.intValue() != 1) {
            QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
            qGroupPresenter2.add(new C1396810mLM());
            qGroupPresenter2.add(new C1366490lYS(this.b, R.id.dx__res_0x7f0a1da6));
            listMutableListOf.add(new MomentLongPressModule(qGroupPresenter2));
        }
        if (StoryMomentBlurBGSwitch.LIZ()) {
            listMutableListOf.add(new StoryMomentBlurBackgroundModule(CollectionsKt__CollectionsJVMKt.listOf(new C1402790mV0())));
        }
        return listMutableListOf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryMomentLivePhotoRootModule(View rootView, LegacyParams legacyParams) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        this.b = legacyParams;
    }
}
