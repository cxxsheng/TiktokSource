package com.ss.android.ugc.aweme.task.handler;

/* loaded from: classes19.dex */
public final class CoinMallWidgetUnderTaskHandler extends WidgetIncentiveTaskHandlerV2 {
    @Override // com.ss.android.ugc.aweme.task.handler.WidgetIncentiveTaskHandlerV2
    public boolean isAccessTask() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.task.handler.WidgetIncentiveTaskHandlerV2, com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler
    public boolean needInitStartTask() {
        return true;
    }

    public CoinMallWidgetUnderTaskHandler() {
        super("mall_widget_guide_reopen");
    }
}
