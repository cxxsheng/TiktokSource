package com.ss.android.ugc.aweme.feed.danmaku.ui.detail.frame;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.area.DDPBottomSpacingArea;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.area.DDPDangerInteractAreaModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.area.DDPInformationAreaModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.area.DDPInteractAreaModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.area.DDPSettingAreaModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DDPAbsModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DanmakuDetailPanelRootModule extends QUIModule {
    public final View a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DanmakuDetailPanelRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new DDPAbsModule[]{new DDPInformationAreaModule(), new DDPInteractAreaModule(), new DDPDangerInteractAreaModule(), new DDPSettingAreaModule(), new DDPBottomSpacingArea()});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuDetailPanelRootModule(View root) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(root, "root");
        this.a = root;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.e4y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
