package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.root;

import X.C1365560lWx;
import X.C1365630lX4;
import X.C1365650lX6;
import X.C1382180lxl;
import X.C1382200lxn;
import X.C1396850mLQ;
import X.C1396930mLY;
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
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.MomentPageVideoMutePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.gaussianblur.MomentContentBlurPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.gaussianblur.MomentReverseFriendGaussianBlurModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.gaussianblur.MomentReverseFriendGaussianBlurPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.more.CloseFriendsFeedDownloadPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.more.CloseFriendsFeedMorePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.CloseFriendsPageTitleTagPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentContainerScrollAnimPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentPageTopLayoutModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentPageTopLayoutPresenter;
import com.ss.android.ugc.aweme.feed.long_press.module.FeedLongPressLayoutModule;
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
public final class MomentPageVideoRootModule extends QUIModule implements InterfaceC1653570t1U {
    public final View a;
    public final LegacyParams b;
    public final ArrayList<InterfaceC1653790t1q> c;
    public final QGroupPresenter2 d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MomentPageVideoRootModule";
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
        arrayList.add(new FeedLongPressLayoutModule(this.b));
        arrayList.add(new MomentReverseFriendGaussianBlurModule(new MomentReverseFriendGaussianBlurPresenter()));
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C1396850mLQ());
        qGroupPresenter2.add(new MomentPageVideoMutePresenter());
        qGroupPresenter2.add(new MomentItemColorPresenter());
        qGroupPresenter2.add(new MomentContentBlurPresenter(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.dx__res_0x7f0a1da6), Integer.valueOf(R.id.ntq)})));
        qGroupPresenter2.add(new C1365560lWx());
        arrayList.add(new MomentPageVideoModule(qGroupPresenter2));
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
    public MomentPageVideoRootModule(View quickRoot, LegacyParams legacyParams, VideoItemParams videoItemParams) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        this.a = quickRoot;
        this.b = legacyParams;
        this.c = new ArrayList<>();
        this.d = new QGroupPresenter2();
    }
}
