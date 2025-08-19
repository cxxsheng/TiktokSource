package com.bytedance.minigame.merge.appbase.service.protocol.cloudgame;

import X.C0JFA;
import android.view.ViewGroup;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.minigame.merge.miniapp.cloudminigame.view.CloudMiniGameTipDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class CloudMiniGameUIService extends ContextService<BdpAppContext> {
    public abstract void checkNetworkLatency(int i);

    public abstract CloudMiniGameTipDialog createTipDialog(C0JFA c0jfa);

    public abstract void onResolutionSwitchResult(Integer num, String str);

    public abstract void setNetworkLatency(int i, boolean z);

    public abstract void showCloudQualitySettingDialog();

    public abstract void showNetworkLatencyView(ViewGroup viewGroup);

    public abstract void showTitleBarAnimation();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudMiniGameUIService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
