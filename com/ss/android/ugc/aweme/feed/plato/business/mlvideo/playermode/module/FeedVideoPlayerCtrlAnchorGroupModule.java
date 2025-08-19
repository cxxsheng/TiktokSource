package com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.module;

import X.C1349370l6q;
import X.C819040Vxr;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPlayerCtrlAnchorModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedVideoPlayerCtrlAnchorGroupModule extends FeedEntryModule {
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final int LJJ(QModel qModel) {
        return qModel == null ? 8 : 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedVideoPlayerCtrlAnchorGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 0;
    }

    @Override // X.InterfaceC1666740tMj
    public final QEntry LJ() {
        return QEntry.LAYER_FEED_PLAYER_CTRL;
    }

    public FeedVideoPlayerCtrlAnchorGroupModule() {
        super(R.id.ii__res_0x7f0a3afd);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        FeedPlayerCtrlAnchorModule feedPlayerCtrlAnchorModuleLIZLLL = C1349370l6q.LIZLLL().LIZLLL();
        Intrinsics.checkNotNullExpressionValue(feedPlayerCtrlAnchorModuleLIZLLL, "getFeedPlayerCtrlAnchorModule(...)");
        arrayList.add(feedPlayerCtrlAnchorModuleLIZLLL);
        return arrayList;
    }

    @Override // X.InterfaceC1666740tMj
    public final C819040Vxr LIZ(QModel qModel) {
        return new C819040Vxr(0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FrameLayout(context);
    }
}
