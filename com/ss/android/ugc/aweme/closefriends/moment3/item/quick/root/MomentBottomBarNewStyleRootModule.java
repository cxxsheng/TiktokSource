package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.root;

import X.C1400520mRL;
import X.InterfaceC1400620mRV;
import X.InterfaceC1400690mRc;
import Y.AObserverS259S0100000_29;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.browse.EnableMomentBrowseRecord;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.CloseFriendsBaseBottomDiggPresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.CloseFriendsFeedBottomSharePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.MomentPageBottomDiggModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.MomentPageBottomReplyModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.MomentPageBottomReplyNewStylePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.MomentPageBottomShareModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.browse.MomentBottomBarBrowseModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.browse.MomentBottomBarBrowsePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.digganim.MomentDiggLottieModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.digganim.MomentDiggLottiePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.scope.MomentBottomBarPublishScopeModule;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.scope.MomentBottomBarPublishScopePresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentBottomBarNewStyleRootModule extends QUIModule {
    public final ViewGroup a;
    public final QIPresenter b;
    public final List<QUIModule> c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "MomentBottomBarNewStyleRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0mTw] */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new MomentBottomBarPublishScopeModule(R.id.b78, new MomentBottomBarPublishScopePresenter()));
        EnableMomentBrowseRecord.LIZ.getClass();
        if (EnableMomentBrowseRecord.LIZ()) {
            arrayList.add(new MomentBottomBarBrowseModule(R.id.b78, new MomentBottomBarBrowsePresenter()));
            arrayList.add(new MomentDiggLottieModule(new MomentDiggLottiePresenter()));
        }
        arrayList.add(new MomentPageBottomReplyModule(new MomentPageBottomReplyNewStylePresenter()));
        arrayList.add(new MomentPageBottomShareModule(new CloseFriendsFeedBottomSharePresenter()));
        arrayList.add(new MomentPageBottomDiggModule(new CloseFriendsBaseBottomDiggPresenter() { // from class: X.0mTw
            @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.CloseFriendsBaseBottomDiggPresenter, com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
            public final void observeVM(Fragment fragment) {
                C1318760kJT c1318760kJT;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                super.observeVM(fragment);
                VideoItemParams videoItemParams = this.h;
                if (videoItemParams != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
                    c1318760kJT.al1("update_diig_view", new AObserverS259S0100000_29(this, 44), false);
                }
            }
        }));
        arrayList.addAll(this.c);
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        InterfaceC1400690mRc interfaceC1400690mRcLIZ;
        if (qModel != null && (interfaceC1400690mRcLIZ = C1400520mRL.LIZ(qModel)) != null && (interfaceC1400690mRcLIZ instanceof InterfaceC1400620mRV)) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0fef, viewGroup, false);
        ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b_6)).inflate();
        this.a.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentBottomBarNewStyleRootModule(ViewGroup quickRoot, QGroupPresenter2 mPresenter, List extraModule) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(quickRoot, "quickRoot");
        Intrinsics.checkNotNullParameter(mPresenter, "mPresenter");
        Intrinsics.checkNotNullParameter(extraModule, "extraModule");
        this.a = quickRoot;
        this.b = mPresenter;
        this.c = extraModule;
    }
}
