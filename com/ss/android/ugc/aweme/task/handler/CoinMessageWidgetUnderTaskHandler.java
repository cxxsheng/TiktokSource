package com.ss.android.ugc.aweme.task.handler;

/* loaded from: classes19.dex */
public final class CoinMessageWidgetUnderTaskHandler extends WidgetIncentiveTaskHandler {
    @Override // com.ss.android.ugc.aweme.task.handler.WidgetIncentiveTaskHandler
    public boolean isInstallTask() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.task.handler.WidgetIncentiveTaskHandler, com.ss.android.ugc.aweme.task.handler.BaseCompatTaskHandler
    public boolean needInitStartTask() {
        return true;
    }

    public CoinMessageWidgetUnderTaskHandler() {
        super("message_widget_sign_in");
    }
}
