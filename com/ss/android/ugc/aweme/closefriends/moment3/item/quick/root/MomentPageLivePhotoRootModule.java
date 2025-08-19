package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.root;

import X.C1365560lWx;
import X.C1365630lX4;
import X.C1365650lX6;
import X.C1382180lxl;
import X.C1382200lxn;
import X.C1396840mLP;
import X.C1396930mLY;
import X.C1399250mPI;
import X.C1401400mSl;
import X.C1654000t2B;
import X.C20554315Og;
import X.InterfaceC1653570t1U;
import X.InterfaceC1653790t1q;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bridge.CloseFriendsMomentPageBridgePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bridge.MomentFirstFramePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsFeedAdaptionPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsMomentReportPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsWidgetGuidePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.MomentItemColorPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.MomentPageVideoModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.digg.MomentPageFeedDiggModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.gaussianblur.MomentContentBlurPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.gaussianblur.MomentReverseFriendGaussianBlurModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.gaussianblur.MomentReverseFriendGaussianBlurPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.livephoto.MomentLivePhotoMutePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.livephoto.MomentLongPressModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.more.CloseFriendsFeedDownloadPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.more.CloseFriendsFeedMorePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.CloseFriendsPageTitleTagPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentContainerScrollAnimPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentPageTopLayoutModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentPageTopLayoutPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPageLivePhotoRootModule extends QUIModule implements InterfaceC1653570t1U {
    public final View a;
    public final LegacyParams b;
    public final ArrayList<InterfaceC1653790t1q> c;
    public final QGroupPresenter2 d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MomentPageLivePhotoRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = this.d;
        qGroupPresenter2.add(new CloseFriendsMomentReportPresenter());
        qGroupPresenter2.add(new CloseFriendsMomentPageBridgePresenter());
        qGroupPresenter2.add(new C1401400mSl());
        qGroupPresenter2.add(new MomentFirstFramePresenter());
        qGroupPresenter2.add(new MomentContentBlurPresenter(CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.id.pr2))));
        qGroupPresenter2.add(new CloseFriendsWidgetGuidePresenter());
        qGroupPresenter2.add(new C1396930mLY());
        qGroupPresenter2.add(new CloseFriendsFeedAdaptionPresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        C1654000t2B.LIZ(this, arrayList, this.c);
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C1399250mPI(this.b));
        arrayList.add(new MomentLongPressModule(qGroupPresenter2));
        arrayList.add(new MomentReverseFriendGaussianBlurModule(new MomentReverseFriendGaussianBlurPresenter()));
        QGroupPresenter2 qGroupPresenter22 = new QGroupPresenter2();
        qGroupPresenter22.add(new C1396840mLP());
        qGroupPresenter22.add(new MomentLivePhotoMutePresenter());
        qGroupPresenter22.add(new MomentItemColorPresenter());
        qGroupPresenter22.add(new MomentContentBlurPresenter(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.dx__res_0x7f0a1da6), Integer.valueOf(R.id.ntq)})));
        qGroupPresenter22.add(new C1365560lWx());
        arrayList.add(new MomentPageVideoModule(qGroupPresenter22));
        QGroupPresenter2 qGroupPresenter23 = new QGroupPresenter2();
        qGroupPresenter23.add(new MomentPageTopLayoutPresenter());
        qGroupPresenter23.add(new C1382200lxn());
        qGroupPresenter23.add(new C1382180lxl());
        qGroupPresenter23.add(new CloseFriendsPageTitleTagPresenter());
        qGroupPresenter23.add(new C20554315Og("close_friends_moment", null, null));
        qGroupPresenter23.add(new MomentContainerScrollAnimPresenter());
        QGroupPresenter2 qGroupPresenter24 = new QGroupPresenter2();
        qGroupPresenter24.add(new CloseFriendsFeedMorePresenter());
        qGroupPresenter24.add(new CloseFriendsFeedDownloadPresenter());
        qGroupPresenter24.add(new C1365630lX4());
        qGroupPresenter24.add(new C1365650lX6());
        qGroupPresenter23.add(qGroupPresenter24);
        arrayList.add(new MomentPageTopLayoutModule(qGroupPresenter23));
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
    public MomentPageLivePhotoRootModule(View quickRoot, LegacyParams legacyParams, VideoItemParams videoItemParams) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        this.a = quickRoot;
        this.b = legacyParams;
        this.c = new ArrayList<>();
        this.d = new QGroupPresenter2();
    }
}
