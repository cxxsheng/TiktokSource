package com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick;

import X.C1396890mLU;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bridge.CloseFriendsFeedBridgePresenter;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.content.CloseFriendsMomentReportPresenter;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.ext.StoryMomentOtherBizPresenter;
import com.ss.android.ugc.aweme.closefriends.storyfusion.item.quick.ext.StoryMomentToProfilePresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class StoryMomentBaseRootModule extends QUIModule {
    public final View a;

    public abstract Collection<QUIModule> LJIIZILJ(View view);

    public abstract List<QIPresenter> LJIJ(View view);

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(LJIIZILJ(this.a));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new CloseFriendsFeedBridgePresenter());
        qGroupPresenter2.add(new CloseFriendsMomentReportPresenter());
        qGroupPresenter2.add(new StoryMomentOtherBizPresenter());
        qGroupPresenter2.add(new StoryMomentToProfilePresenter());
        qGroupPresenter2.addAll(LJIJ(this.a));
        qGroupPresenter2.add(new C1396890mLU());
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryMomentBaseRootModule(View rootView) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
