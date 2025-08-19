package com.ss.android.ugc.aweme.feed.quick.uimodule.poi_anchor_card.bridge;

import X.AbstractC1869050yd2;
import X.InterfaceC1869070yd4;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedPoiAnchorComponentModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class PoiAnchorCardTempoMethodModule extends AbstractC1869050yd2 {
    public final FeedPoiAnchorComponentModule cardComponent;
    public final QUIManager uiManager;

    public final FeedPoiAnchorComponentModule getCardComponent() {
        return null;
    }

    @Override // X.AbstractC1869050yd2
    public String name() {
        return "PAC";
    }

    public final QUIManager getUiManager() {
        return this.uiManager;
    }

    @Override // X.AbstractC1869050yd2
    public void loadModule() {
        registerMethod("closeAnchorCard", new InterfaceC1869070yd4() { // from class: X.1I6d
            @Override // X.InterfaceC1869070yd4
            public final Object LIZ(List<?> list) {
                Boolean bool;
                if (list == null) {
                    return Boolean.FALSE;
                }
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                if ((orNull instanceof String) && orNull != null) {
                    Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                    if ((orNull2 instanceof Boolean) && (bool = (Boolean) orNull2) != null) {
                        bool.booleanValue();
                    }
                    this.LIZ.getCardComponent();
                    throw null;
                }
                return Boolean.FALSE;
            }
        });
        registerMethod("openAnchorDetail", new InterfaceC1869070yd4() { // from class: X.1I6e
            @Override // X.InterfaceC1869070yd4
            public final Object LIZ(List<?> list) {
                if (list == null) {
                    return Boolean.FALSE;
                }
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
                if ((orNull instanceof String) && orNull != null) {
                    Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
                    if ((orNull2 instanceof Map) && orNull2 != null) {
                        this.LIZ.getCardComponent();
                        throw null;
                    }
                    return Boolean.FALSE;
                }
                return Boolean.FALSE;
            }
        });
    }

    public PoiAnchorCardTempoMethodModule(QUIManager uiManager, FeedPoiAnchorComponentModule cardComponent) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(cardComponent, "cardComponent");
        this.uiManager = uiManager;
    }
}
