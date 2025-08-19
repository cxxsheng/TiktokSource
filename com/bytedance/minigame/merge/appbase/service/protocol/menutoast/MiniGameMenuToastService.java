package com.bytedance.minigame.merge.appbase.service.protocol.menutoast;

import X.C0JRY;
import android.content.SharedPreferences;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.minigame.merge.miniapp.game.depend.BdpMiniGameDependService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class MiniGameMenuToastService extends ContextService<BdpAppContext> {
    public final String TAG;
    public boolean isOpeningSchemaPage;
    public Runnable showToastRunnable;

    public enum MenuToastType {
        MORE_MENU,
        GAME_CENTER
    }

    public final void setOpeningSchemaPage() {
        this.isOpeningSchemaPage = true;
    }

    public final void finishSchemaPage() {
        this.isOpeningSchemaPage = false;
        Runnable runnable = this.showToastRunnable;
        if (runnable != null) {
            runnable.run();
        }
        this.showToastRunnable = null;
    }

    public final void stopListen() {
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("showGameToolbarMorePanelBubble", false, null);
    }

    public final void startListen() {
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("showGameToolbarMorePanelBubble", true, new BdpAwemeService.JsEventCallback() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.menutoast.MiniGameMenuToastService.startListen.1
            @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JsEventCallback
            public void onReceiveJsEvent(String str, JSONObject jSONObject) {
                String strOptString;
                String str2 = MiniGameMenuToastService.this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive showGameToolbarMorePanelBubble event at ");
                sb.append(System.currentTimeMillis());
                sb.append(", params: ");
                sb.append(jSONObject);
                BdpLogger.i(str2, StringBuilderCache.release(sb));
                MiniGameMenuToastService miniGameMenuToastService = MiniGameMenuToastService.this;
                Integer numValueOf = null;
                if (jSONObject == null || (strOptString = jSONObject.optString("toast")) == null) {
                    strOptString = "";
                }
                if (jSONObject != null) {
                    numValueOf = Integer.valueOf(jSONObject.optInt("duration"));
                }
                miniGameMenuToastService.showToast(strOptString, numValueOf, MenuToastType.MORE_MENU);
            }
        });
        SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(getAppContext().getApplicationContext(), "mgl_game_center_guide_tip");
        if (((BdpMiniGameDependService) BdpManager.getInst().getService(BdpMiniGameDependService.class)).getAlwaysShowGameCenterGuideTip() || !sharedPreferencesLIZIZ.getBoolean("has_show", false)) {
            String string = ResUtils.getString(R.string.__res_0x7f115810);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.mgl_game_center_guide_tip)");
            showToast(string, 5, MenuToastType.GAME_CENTER);
            sharedPreferencesLIZIZ.edit().putBoolean("has_show", true).apply();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameMenuToastService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.TAG = "MiniGameMenuToastService";
    }

    public final void showToast(final String content, final Integer num, final MenuToastType type) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(type, "type");
        if (content.length() != 0) {
            if (num != null && num.intValue() <= 0) {
                return;
            }
            if (!this.isOpeningSchemaPage) {
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("schema page is finish, show toast view immediately at ");
                sb.append(System.currentTimeMillis());
                BdpLogger.i(str, StringBuilderCache.release(sb));
                MenuToastView.Companion.showMenuToast(content, num, getAppContext(), type);
                return;
            }
            String str2 = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("schema page is opening, show toast view later at ");
            sb2.append(System.currentTimeMillis());
            BdpLogger.i(str2, StringBuilderCache.release(sb2));
            this.showToastRunnable = new Runnable() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.menutoast.MiniGameMenuToastService.showToast.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str3 = MiniGameMenuToastService.this.TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("schema page is close, show toast view now at ");
                    sb3.append(System.currentTimeMillis());
                    BdpLogger.i(str3, StringBuilderCache.release(sb3));
                    MenuToastView.Companion.showMenuToast(content, num, MiniGameMenuToastService.this.getAppContext(), type);
                }
            };
        }
    }
}
