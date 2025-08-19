package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.root;

import X.C1396850mLQ;
import X.C1396930mLY;
import X.C1654000t2B;
import X.InterfaceC1653570t1U;
import X.InterfaceC1653790t1q;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bridge.CloseFriendsMomentPageBridgePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bridge.MomentFirstFramePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsFeedAdaptionPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsMomentReportPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.MomentItemColorPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.MomentPageVideoModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.MomentPageVideoMutePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.tutorial.MomentTutorialButtonModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.tutorial.MomentTutorialButtonPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.tutorial.MomentTutorialTopModule;
import com.ss.android.ugc.aweme.feed.long_press.module.FeedLongPressLayoutModule;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentTutorialRootModule extends QUIModule implements InterfaceC1653570t1U {
    public final View a;
    public final LegacyParams b;
    public final ArrayList<InterfaceC1653790t1q> c;
    public final QGroupPresenter2 d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MomentTutorialRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = this.d;
        qGroupPresenter2.add(new CloseFriendsFeedAdaptionPresenter());
        qGroupPresenter2.add(new CloseFriendsMomentReportPresenter());
        qGroupPresenter2.add(new CloseFriendsMomentPageBridgePresenter());
        qGroupPresenter2.add(new C1396930mLY());
        qGroupPresenter2.add(new MomentFirstFramePresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        C1654000t2B.LIZ(this, arrayList, this.c);
        arrayList.add(new FeedLongPressLayoutModule(this.b));
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C1396850mLQ());
        qGroupPresenter2.add(new MomentPageVideoMutePresenter());
        qGroupPresenter2.add(new MomentItemColorPresenter());
        arrayList.add(new MomentPageVideoModule(qGroupPresenter2));
        arrayList.add(new MomentTutorialTopModule());
        arrayList.add(new MomentTutorialButtonModule(new MomentTutorialButtonPresenter()));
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
    public MomentTutorialRootModule(View quickRoot, LegacyParams legacyParams) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
        this.a = quickRoot;
        this.b = legacyParams;
        this.c = new ArrayList<>();
        this.d = new QGroupPresenter2();
    }
}
