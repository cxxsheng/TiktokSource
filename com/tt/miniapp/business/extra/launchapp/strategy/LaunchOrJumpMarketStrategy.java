package com.tt.miniapp.business.extra.launchapp.strategy;

import X.C1809170x4S;
import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.PackageUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.router.helper.OpenMarketHelper;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager;
import com.tt.miniapp.business.extra.launchapp.util.LaunchAppEventUtil;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public final class LaunchOrJumpMarketStrategy extends LaunchAppStrategy {
    @Override // com.tt.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy
    public String generateRealSchema() {
        if (getInstalled()) {
            return getParam().LIZJ;
        }
        String strCreateMarketSchema = OpenMarketHelper.INSTANCE.createMarketSchema(getParam().LIZ);
        if (strCreateMarketSchema != null) {
            return strCreateMarketSchema;
        }
        return getParam().LIZJ;
    }

    @Override // com.tt.miniapp.business.extra.launchapp.strategy.LaunchAppStrategy
    public void showDialog(final LaunchAppStrategyManager.ResultCallback resultCallback) {
        String string;
        String str;
        BdpHostBaseUIService bdpHostBaseUIService = (BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class);
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null) {
            if (resultCallback != null) {
                resultCallback.onResult(LaunchAppStrategyManager.ResultType.NATIVE_ERROR, "current activity is null");
                return;
            }
            return;
        }
        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
        if (getInstalled()) {
            string = ResUtils.getString(R.string.__res_0x7f1159e5);
        } else {
            string = ResUtils.getString(R.string.__res_0x7f1159e4);
        }
        Intrinsics.checkNotNullExpressionValue(string, "if (installed) {\n       …o_download)\n            }");
        String str2 = String.format(string, Arrays.copyOf(new Object[]{PackageUtil.getApplicationName(getAppContext().getApplicationContext())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        builder.setTitle(str2);
        String str3 = getParam().LJI;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            str = getParam().LJI;
        } else {
            String string2 = ResUtils.getString(R.string.__res_0x7f1159e2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.micro…launch_app_to_experience)");
            str = String.format(string2, Arrays.copyOf(new Object[]{getParam().LIZIZ}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        builder.setContent(str);
        builder.setContentMaxLine(1);
        builder.setCancelText(ResUtils.getString(R.string.__res_0x7f115a1c));
        builder.setConfirmText(ResUtils.getString(R.string.__res_0x7f115a47));
        bdpHostBaseUIService.showDialog(currentActivity, builder.build(), null, new BdpShowModalCallback() { // from class: com.tt.miniapp.business.extra.launchapp.strategy.LaunchOrJumpMarketStrategy.showDialog.1
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public final /* synthetic */ void onConfirmClickWithContent(String str4) {
                BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str4);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public void onShow() {
                BdpShowModalCallback.CC.$default$onShow(this);
                LaunchAppEventUtil.INSTANCE.mpComponentPullDownlaodShow(LaunchOrJumpMarketStrategy.this.getAppContext());
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public void onCancelClick() {
                LaunchAppStrategyManager.ResultCallback resultCallback2 = resultCallback;
                if (resultCallback2 != null) {
                    resultCallback2.onResult(LaunchAppStrategyManager.ResultType.USER_CANCEL, "user canceled");
                }
                LaunchAppEventUtil.INSTANCE.mpComponentPullDownlaodClick(LaunchOrJumpMarketStrategy.this.getAppContext(), LaunchOrJumpMarketStrategy.this.getInstalled(), false);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
            public void onConfirmClick() {
                LaunchOrJumpMarketStrategy launchOrJumpMarketStrategy = LaunchOrJumpMarketStrategy.this;
                launchOrJumpMarketStrategy.launchAppInMainProcess(resultCallback, launchOrJumpMarketStrategy.generateRealSchema());
                LaunchAppEventUtil.INSTANCE.mpComponentPullDownlaodClick(LaunchOrJumpMarketStrategy.this.getAppContext(), LaunchOrJumpMarketStrategy.this.getInstalled(), true);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LaunchOrJumpMarketStrategy(BdpAppContext appContext, C1809170x4S param, boolean z) {
        super(appContext, param, z);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(param, "param");
    }
}
