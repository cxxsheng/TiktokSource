package com.ss.android.ugc.aweme.base.module.hangarea;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.anchor.SearchStrongAnchorComponentModule;
import com.ss.android.ugc.aweme.base.module.anchor.SearchWeakAnchorComponentModule;
import com.ss.android.ugc.aweme.base.module.hangarea.poi.PoiWordsModule;
import com.ss.android.ugc.aweme.base.module.keysegment.VideoSmartSummaryModule;
import com.ss.android.ugc.aweme.base.module.player.widget.function.SearchVideoChapterModule;
import com.ss.android.ugc.aweme.discover.absettings.SearchChapterSettings;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class HangAreaModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "HangAreaModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PoiWordsModule());
        if (((Boolean) SearchChapterSettings.LIZ.getValue()).booleanValue()) {
            arrayList.add(new SearchVideoChapterModule());
        }
        arrayList.add(new VideoSmartSummaryModule(null));
        arrayList.add(new SearchWeakAnchorComponentModule(null));
        arrayList.add(new SearchStrongAnchorComponentModule(null, false, 3));
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HangAreaModule(View rootView) {
        super(rootView, 0, null, null, 14);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -2));
        return frameLayout;
    }
}
