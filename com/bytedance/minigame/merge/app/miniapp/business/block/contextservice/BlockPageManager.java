package com.bytedance.minigame.merge.app.miniapp.business.block.contextservice;

import X.C0J1S;
import X.C484670Iso;
import X.C485420Iu1;
import android.util.Log;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class BlockPageManager extends ContextService<C484670Iso> {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public void handleColdLaunch() {
        if (disablePageBlock()) {
            return;
        }
        final SuffixMetaServiceInterface suffixMetaServiceInterface = (SuffixMetaServiceInterface) getAppContext().getService(SuffixMetaServiceInterface.class);
        suffixMetaServiceInterface.subscribe(new C0J1S() { // from class: com.bytedance.minigame.merge.app.miniapp.business.block.contextservice.BlockPageManager.1
            @Override // X.C0J1S
            public void onError(String str) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get suffix meta error:");
                sb.append(str);
                AppBrandLogger.e("BlockPageManager", StringBuilderCache.release(sb));
                suffixMetaServiceInterface.unsubscribe(this);
                BlockPageMonitor.requestFail(BlockPageManager.this.getAppContext(), str);
            }

            @Override // X.C0J1S
            public void onSuccess(SuffixMetaEntity suffixMetaEntity) {
                if (suffixMetaEntity == null) {
                    return;
                }
                if (!suffixMetaEntity.a) {
                    suffixMetaServiceInterface.unsubscribe(this);
                }
                try {
                    BlockPageManager.this.pushData(new JSONArray(suffixMetaEntity.b));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.bu.blo.con8.BlockPageManager$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    AppBrandLogger.e("BlockPageManager", e);
                }
            }
        });
    }

    public void handleHotLaunch() {
        if (disablePageBlock()) {
            return;
        }
        ((SuffixMetaServiceInterface) getAppContext().getService(SuffixMetaServiceInterface.class)).getRemoteImmediately(new C0J1S() { // from class: com.bytedance.minigame.merge.app.miniapp.business.block.contextservice.BlockPageManager.2
            @Override // X.C0J1S
            public void onError(String str) throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get suffix meta error:");
                sb.append(str);
                AppBrandLogger.e("BlockPageManager", StringBuilderCache.release(sb));
                BlockPageMonitor.requestFail(BlockPageManager.this.getAppContext(), str);
            }

            @Override // X.C0J1S
            public void onSuccess(SuffixMetaEntity suffixMetaEntity) {
                try {
                    BlockPageManager.this.pushData(new JSONArray(suffixMetaEntity.b));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.bu.blo.con8.BlockPageManager$2", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    AppBrandLogger.e("BlockPageManager", e);
                }
            }
        });
    }

    private boolean disablePageBlock() {
        if (getAppContext().e.isLocalTest()) {
            return true;
        }
        getAppContext();
        if (C485420Iu1.LIZIZ(0, GameSettings.TT_TMA_SWITCH, GameSettings.TmaSwitch.PAGE_BLOCK) != 1) {
            return true;
        }
        return false;
    }

    public void handleErrorPage() {
        AppBrandLogger.i("BlockPageManager", "handle error page");
        ((SuffixMetaServiceInterface) getAppContext().getService(SuffixMetaServiceInterface.class)).removeLocalCache(SuffixMetaEntity.PROPERTY.shieldPage, true);
        getAppContext().getCurrentActivity();
    }

    public BlockPageManager(C484670Iso c484670Iso) {
        super(c484670Iso);
    }

    public void pushData(JSONArray jSONArray) throws JSONException {
        if (jSONArray != null && jSONArray.length() != 0) {
            try {
                ((JscCoreService) getAppContext().getService(JscCoreService.class)).sendGeneralConfig(jSONArray);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.ap.m.bu.blo.con8.blo10", "pusd", "java/lang/Throwable", ProfileManager.VERSION);
                AppBrandLogger.e("BlockPageManager", "push data error", th);
                C484670Iso appContext = getAppContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("push data error:");
                sb.append(Log.getStackTraceString(th));
                BlockPageMonitor.pushGeneralDataFail(appContext, StringBuilderCache.release(sb));
            }
        }
    }
}
