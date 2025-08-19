package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.presenter;

import X.C861140XjZ;
import Y.ACListenerS42S0100000_4;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class StaggerAlbumRootPresenter extends SearchCardBasePresenter {
    public StaggerAlbumRootPresenter(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public final void Y(SearchCardStaggerModel model) {
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        b0();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.c47);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS42S0100000_4(this, 233));
        }
        ItemMobParam itemMobParamLIZJ = model.LIZJ();
        if (itemMobParamLIZJ != null) {
            if (getQContext().vmOfManager(C861140XjZ.class) != null && (str = (String) ((HashMap) C861140XjZ.Yk1(model, model.f8617m, itemMobParamLIZJ)).get("search_params")) != null) {
                itemMobParamLIZJ.LJIILIIL = str;
            }
            itemMobParamLIZJ.LJIJJLI(AFLambdaS377S0000000_19.get$arr$(304));
            itemMobParamLIZJ.LJIIZILJ = model.p;
        }
    }
}
