package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption;

import com.ss.android.ugc.aweme.feed.plato.extension.IFeedPanelComponentGroupProvider;

/* loaded from: classes12.dex */
public final class ContentConsumptionComponentsGroupProvider implements IFeedPanelComponentGroupProvider {
    public static volatile ContentConsumptionComponentsGroupProvider a;

    public static ContentConsumptionComponentsGroupProvider LJJIIJ() {
        if (a == null) {
            synchronized (ContentConsumptionComponentsGroupProvider.class) {
                if (a == null) {
                    a = new ContentConsumptionComponentsGroupProvider();
                }
            }
        }
        return a;
    }
}
