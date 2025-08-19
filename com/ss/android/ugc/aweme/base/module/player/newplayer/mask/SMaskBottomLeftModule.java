package com.ss.android.ugc.aweme.base.module.player.newplayer.mask;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.player.newplayer.module.SBottomLikeModule;
import com.ss.android.ugc.aweme.base.module.player.newplayer.module.SBottomPlayUserModule;
import com.ss.android.ugc.aweme.base.module.player.newplayer.module.SBottomTitleModule;
import com.ss.android.ugc.aweme.base.module.player.newplayer.module.SVideo2TextModule;
import com.ss.android.ugc.aweme.base.module.player.widget.function.SearchAIRefineTagModule;
import com.ss.android.ugc.aweme.base.module.player.widget.function.SearchVideoDownloadHintModule;
import com.ss.android.ugc.aweme.base.module.player.widget.function.SearchVideoTextCopyButtonModule;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchAiRefineExp;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SMaskBottomLeftModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SMaskBottomLeftModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    public SMaskBottomLeftModule() {
        super(null, R.id.rd6, null, null, 13);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SBottomPlayUserModule());
        arrayList.add(new SBottomLikeModule());
        arrayList.add(new SBottomTitleModule());
        arrayList.add(new SearchVideoTextCopyButtonModule());
        arrayList.add(new SearchVideoDownloadHintModule());
        arrayList.add(new SVideo2TextModule());
        if (GeneralSearchAiRefineExp.LIZ()) {
            arrayList.add(new SearchAIRefineTagModule());
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        RelativeLayout relativeLayout = new RelativeLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new ViewGroup.LayoutParams(-1, -2));
        return relativeLayout;
    }
}
