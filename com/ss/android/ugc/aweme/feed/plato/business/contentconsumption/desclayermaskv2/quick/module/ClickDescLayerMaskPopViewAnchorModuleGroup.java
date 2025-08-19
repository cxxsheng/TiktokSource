package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.module;

import X.C1349370l6q;
import X.C819040Vxr;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.quick.uimodule.VideoDescMaskLayerAnchor;
import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ClickDescLayerMaskPopViewAnchorModuleGroup extends FeedEntryModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ClickDescLayerMaskPopViewAnchorModuleGroup";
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
        return QEntry.LAYER_MASK_ANCHOR;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        VideoDescMaskLayerAnchor videoDescMaskLayerAnchorLIZIZ = C1349370l6q.LIZLLL().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(videoDescMaskLayerAnchorLIZIZ, "getVideoDescMaskLayerAnchorModule(...)");
        arrayList.add(videoDescMaskLayerAnchorLIZIZ);
        return arrayList;
    }

    public ClickDescLayerMaskPopViewAnchorModuleGroup(int i) {
        super(-1);
    }

    @Override // X.InterfaceC1666740tMj
    public final C819040Vxr LIZ(QModel qModel) {
        return new C819040Vxr(0);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final int LJJ(QModel qModel) {
        VideoItemParams videoItemParams;
        if (qModel == null) {
            return 8;
        }
        String eventType = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            eventType = videoItemParams.getEventType();
        }
        if (!TextUtils.equals(eventType, "homepage_hot")) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.amo)) == null) {
            return new View(context);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
