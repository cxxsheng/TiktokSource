package com.bytedance.bdp.appbase.service.protocol.app;

import X.C493630JHi;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class MiniProgramAppService extends ContextService<BdpAppContext> {
    public static final C493630JHi Companion = new Object() { // from class: X.0JHi
    };
    public final Lazy mIdeConfig$delegate;

    public abstract String getDefaultStartPage();

    public abstract JSONObject getExtInfoJson();

    public abstract boolean isGame();

    public abstract void onBeforeExitReturn(boolean z);

    public static final class DycloudConfig {
        public final String LIZ;
        public final String LIZIZ;

        public final String getCallContainerHost() {
            return this.LIZ;
        }

        public final String getWebsocketHost() {
            return this.LIZIZ;
        }

        public DycloudConfig(JSONObject jSONObject) {
            String strOptString;
            String strOptString2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dycloud_config:");
            sb.append(jSONObject);
            BdpLogger.i("MiniProgramAppService", StringBuilderCache.release(sb));
            String str = null;
            this.LIZ = (jSONObject == null || (strOptString2 = jSONObject.optString("call_container")) == null || !(StringsKt__StringsKt.isBlank(strOptString2) ^ true) || Intrinsics.areEqual(strOptString2, "null")) ? null : strOptString2;
            if (jSONObject != null && (strOptString = jSONObject.optString("websocket")) != null && (!StringsKt__StringsKt.isBlank(strOptString)) && !Intrinsics.areEqual(strOptString, "null")) {
                str = strOptString;
            }
            this.LIZIZ = str;
        }
    }

    public static final class IdeConfig {
        public final boolean LIZ;
        public final DycloudConfig LIZIZ;

        public final DycloudConfig getDycloudConfig() {
            return this.LIZIZ;
        }

        public final boolean getSkipDomainCheck() {
            return this.LIZ;
        }

        public IdeConfig(BdpAppContext context) {
            String customField;
            DycloudConfig dycloudConfig;
            Intrinsics.checkNotNullParameter(context, "context");
            this.LIZ = true;
            SchemaInfo schemeInfo = context.getAppInfo().getSchemeInfo();
            if (schemeInfo != null && (customField = schemeInfo.getCustomField("ide_config")) != null) {
                SandboxJsonObject sandboxJsonObject = new SandboxJsonObject(customField);
                this.LIZ = sandboxJsonObject.getBoolean("skip_domain_check", true);
                try {
                    dycloudConfig = new DycloudConfig((JSONObject) sandboxJsonObject.get("dycloud_config"));
                } catch (ClassCastException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.se.pro12.ap.min83", "<i", "java/lang/ClassCastException", ProfileManager.VERSION);
                    BdpLogger.e("MiniProgramAppService", e);
                    dycloudConfig = new DycloudConfig(new JSONObject());
                }
                this.LIZIZ = dycloudConfig;
            }
        }
    }

    public final IdeConfig getIdeConfig() {
        return getMIdeConfig();
    }

    private final IdeConfig getMIdeConfig() {
        return (IdeConfig) this.mIdeConfig$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniProgramAppService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mIdeConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(context, 252));
    }
}
