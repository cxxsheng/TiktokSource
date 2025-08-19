package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;

@ServiceLookup("com.bytedance.android.livesdk.provideservices.WidgetLiveServiceImpl")
/* loaded from: classes34.dex */
public interface IWidgetLiveService extends IService {
    void clearWidgetCache();

    AbsMergeWidget getBarrageWidget();

    Class<? extends AbsMergeWidget> getBarrageWidgetClass();

    Class<? extends AbsMergeWidget> getCardPlaceWidget();

    AbsMergeWidget getCardPlaceWidgetInstance();

    Class<? extends AbsMergeWidget> getDiggWidget();

    Class<? extends AbsMergeWidget> getIInteractivityResourceServiceWidget();

    Class<? extends AbsMergeWidget> getPreviewMsgWinBottomRightWidget();

    Class<? extends AbsMergeWidget> getToolBarWidget();
}
