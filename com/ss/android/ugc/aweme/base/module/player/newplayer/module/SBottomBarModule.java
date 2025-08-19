package com.ss.android.ugc.aweme.base.module.player.newplayer.module;

import X.C863440XnH;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.player.widget.bottombar.SearchVideoBottomBarModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarStyleAB;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SBottomBarModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SBottomBarModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C863440XnH() { // from class: X.0XnG
            @Override // X.C863440XnH
            public final void c0(C865830Xr8 config) {
                Intrinsics.checkNotNullParameter(config, "config");
                C863580XnV c863580XnV = config.LIZ;
                if (c863580XnV != null && c863580XnV.LIZ != null) {
                    getView().setVisibility(0);
                } else {
                    getView().setVisibility(8);
                }
            }
        };
    }

    public SBottomBarModule() {
        super(null, R.id.rd2, null, null, 13);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SMixBottomBarModule());
        if (!SearchBottomBarStyleAB.LIZ()) {
            arrayList.add(new SearchVideoBottomBarModule(-1, null));
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FrameLayout(context);
    }
}
