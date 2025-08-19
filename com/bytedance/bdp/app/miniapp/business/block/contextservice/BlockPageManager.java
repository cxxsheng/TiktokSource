package com.bytedance.bdp.app.miniapp.business.block.contextservice;

import X.C481450Inc;
import X.C481470Ine;
import X.C481480Inf;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.inner.InnerService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class BlockPageManager extends ContextService<MiniAppContext> {
    public static final C481480Inf Companion = new Object() { // from class: X.0Inf
    };
    public final Lazy a;
    public final Lazy b;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final SuffixMetaServiceInterface getService() {
        return (SuffixMetaServiceInterface) this.b.getValue();
    }

    public final C481450Inc getSettings$miniapp_basic_release() {
        return (C481450Inc) this.a.getValue();
    }

    public final void handleColdLaunch() {
        if (getSettings$miniapp_basic_release().LIZ) {
            return;
        }
        getService().subscribe(new SuffixMetaServiceInterface.SuffixMetaListener() { // from class: X.0Ind
            @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface.SuffixMetaListener
            public final void onError(String errMsg) throws JSONException {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get suffix meta error:");
                sb.append(errMsg);
                BdpLogger.e("BlockPageManager", StringBuilderCache.release(sb));
                this.LIZ.getService().unsubscribe(this);
                C481470Ine.LIZ(this.LIZ.getAppContext(), 1000, errMsg);
            }

            @Override // com.tt.miniapp.service.suffixmeta.SuffixMetaServiceInterface.SuffixMetaListener
            public final void onSuccess(SuffixMetaEntity suffixMetaEntity) {
                JSONArray jSONArray;
                if (suffixMetaEntity == null) {
                    return;
                }
                if (!suffixMetaEntity.diskCache) {
                    this.LIZ.getService().unsubscribe(this);
                }
                try {
                    JSONArray jSONArray2 = new JSONArray(suffixMetaEntity.shieldPage);
                    if (this.LIZ.getSettings$miniapp_basic_release().LIZIZ) {
                        jSONArray = new JSONArray((Collection) suffixMetaEntity.ignoreQueryKey);
                    } else {
                        jSONArray = new JSONArray();
                    }
                    this.LIZ.pushData(jSONArray2, jSONArray);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bu.blo.con8.BlockPageManager$handleColdLaunch$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    BdpLogger.e("BlockPageManager", e);
                }
            }
        });
    }

    public final void handleErrorPage() throws JSONException {
        BdpLogger.i("BlockPageManager", "handle error page");
        getService().removeLocalCache(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"shieldPage", "pageHash"}), true);
        if (getAppContext().getCurrentActivity() != null && ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getNormalViewWindowCount() > 1) {
            C481470Ine.LIZ(getAppContext(), 1004, "show error not first page");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlockPageManager(MiniAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 30));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 29));
    }

    public final void pushData(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray != null && jSONArray.length() != 0) {
            ((JscCoreService) getAppContext().getService(JscCoreService.class)).sendGeneralConfig(jSONArray, jSONArray2);
        }
    }

    public final boolean handlePageHashBlock(String routeId, String str) {
        SuffixMetaEntity orNull;
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        if (str != null && getSettings$miniapp_basic_release().LIZJ && (orNull = getService().getOrNull(true)) != null) {
            boolean zContains = orNull.pageHash.contains(str);
            if (zContains) {
                handleShieldPage(routeId, "hash");
            }
            return zContains;
        }
        return false;
    }

    public final void handleShieldPage(String routeId, String shieldType) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(shieldType, "shieldType");
        ((InnerService) getAppContext().getService(InnerService.class)).showErrorPage("appblock", true, true);
        ((PageTimeline) getAppContext().getService(PageTimeline.class)).pageShieldEvent(routeId, shieldType);
    }
}
