package com.bytedance.minigame.merge.app.minigame.live.module.prefix;

import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.tip.GLiveTipUtil;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class StartLiveCallback {
    public static final Companion Companion = new Companion();
    public final GameLiveServiceImpl service;

    public static final class Companion {
    }

    public void onSuccess() {
        AppBrandLogger.d("GLive.client.m.prefix.cb-start-live", "开启围观检查通过");
    }

    public StartLiveCallback(GameLiveServiceImpl service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
    }

    public void onResult(int i) {
        if (i != -240) {
            switch (i) {
                case 0:
                    onSuccess();
                    break;
                case 1:
                    GLiveTipUtil gLiveTipUtil = GLiveTipUtil.INSTANCE;
                    Application applicationContext = this.service.getAppContext().getApplicationContext();
                    String string = this.service.getAppContext().getApplicationContext().getString(R.string.__res_0x7f1158c8);
                    Intrinsics.checkNotNullExpressionValue(string, "service.appContext.appli…_live_open_failed_denied)");
                    gLiveTipUtil.showTipToast(applicationContext, string);
                    AppBrandLogger.e("GLive.client.m.prefix.cb-start-live", "open game live failed: live-sdk denied");
                    break;
                case 2:
                    GLiveTipUtil gLiveTipUtil2 = GLiveTipUtil.INSTANCE;
                    Application applicationContext2 = this.service.getAppContext().getApplicationContext();
                    String string2 = this.service.getAppContext().getApplicationContext().getString(R.string.__res_0x7f1158cc);
                    Intrinsics.checkNotNullExpressionValue(string2, "service.appContext.appli…e_open_failed_not_logged)");
                    gLiveTipUtil2.showTipToast(applicationContext2, string2);
                    AppBrandLogger.e("GLive.client.m.prefix.cb-start-live", "open game live failed: not logged in");
                    break;
                case 3:
                    String string3 = this.service.getAppContext().getApplicationContext().getString(R.string.__res_0x7f1158cb);
                    Intrinsics.checkNotNullExpressionValue(string3, "service.appContext.appli…pen_failed_not_certified)");
                    GLiveTipUtil.INSTANCE.showTipToast(this.service.getAppContext().getApplicationContext(), string3);
                    AppBrandLogger.e("GLive.client.m.prefix.cb-start-live", "open game live failed: user not certified");
                    break;
                case 4:
                    GLiveTipUtil gLiveTipUtil3 = GLiveTipUtil.INSTANCE;
                    Application applicationContext3 = this.service.getAppContext().getApplicationContext();
                    String string4 = this.service.getAppContext().getApplicationContext().getString(R.string.__res_0x7f1158cd);
                    Intrinsics.checkNotNullExpressionValue(string4, "service.appContext.appli…g_live_open_failed_young)");
                    gLiveTipUtil3.showTipToast(applicationContext3, string4);
                    AppBrandLogger.e("GLive.client.m.prefix.cb-start-live", "open game live failed: user age less than 18");
                    break;
                case 5:
                case 6:
                    GLiveTipUtil gLiveTipUtil4 = GLiveTipUtil.INSTANCE;
                    Application applicationContext4 = this.service.getAppContext().getApplicationContext();
                    String string5 = this.service.getAppContext().getApplicationContext().getString(R.string.__res_0x7f1158ca);
                    Intrinsics.checkNotNullExpressionValue(string5, "service.appContext.appli…live_open_failed_network)");
                    gLiveTipUtil4.showTipToast(applicationContext4, string5);
                    AppBrandLogger.e("GLive.client.m.prefix.cb-start-live", "open game live failed: network");
                    break;
                default:
                    GLiveTipUtil gLiveTipUtil5 = GLiveTipUtil.INSTANCE;
                    Application applicationContext5 = this.service.getAppContext().getApplicationContext();
                    String string6 = this.service.getAppContext().getApplicationContext().getString(R.string.__res_0x7f1158c7);
                    Intrinsics.checkNotNullExpressionValue(string6, "service.appContext.appli…roapp_g_live_open_failed)");
                    gLiveTipUtil5.showTipToast(applicationContext5, string6);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("open game live failed: other error(");
                    sb.append(i);
                    sb.append(')');
                    AppBrandLogger.e("GLive.client.m.prefix.cb-start-live", StringBuilderCache.release(sb));
                    break;
            }
            return;
        }
        GLiveTipUtil gLiveTipUtil6 = GLiveTipUtil.INSTANCE;
        Application applicationContext6 = this.service.getAppContext().getApplicationContext();
        String string7 = this.service.getAppContext().getApplicationContext().getString(R.string.__res_0x7f1158c9);
        Intrinsics.checkNotNullExpressionValue(string7, "service.appContext.appli…p_g_live_open_failed_mic)");
        gLiveTipUtil6.showTipToast(applicationContext6, string7);
        AppBrandLogger.e("GLive.client.m.prefix.cb-start-live", "open game live failed: microphone permission");
    }
}
