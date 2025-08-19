package com.bytedance.bdp.appbase.service.protocol.app;

import X.C491470J9a;
import X.C491480J9b;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class SandboxAppService extends ContextService<BdpAppContext> {
    public static final C491470J9a Companion = new Object() { // from class: X.0J9a
    };
    public final C491480J9b mSandboxAppSDKInfo;

    public Set<String> getApiBlockList() {
        return null;
    }

    public Set<String> getApiTrailBlockList() {
        return null;
    }

    public Set<String> getApiWhiteList() {
        return null;
    }

    public String getBdpLaunchQuery() {
        return null;
    }

    public String getCurRouteId() {
        return "";
    }

    public long getLoadDuration() {
        return 0L;
    }

    public String getOpenId() {
        return null;
    }

    public int getPkgType() {
        return -1;
    }

    public String getPlatformSession() {
        return null;
    }

    public boolean isTrail() {
        return false;
    }

    public boolean isTrailAvailable() {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public SandboxAppSDKInfo getSandboxAppSDKInfo() {
        return this.mSandboxAppSDKInfo;
    }

    public final String getAppId() {
        return getAppContext().getAppInfo().getAppId();
    }

    public final String getAppName() {
        return getAppContext().getAppInfo().getAppName();
    }

    public final int getAppTechType() {
        return getAppContext().getAppInfo().getType();
    }

    public final String getAppVersion() {
        return getAppContext().getAppInfo().getVersion();
    }

    public final String getIcon() {
        return getAppContext().getAppInfo().getIcon();
    }

    public String getSchema() {
        SchemaInfo schemeInfo = getAppContext().getAppInfo().getSchemeInfo();
        if (schemeInfo != null) {
            return schemeInfo.toSchema();
        }
        return null;
    }

    public boolean isBox() {
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if (metaInfo == null || (metaInfo.switchBitmap & 2) == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0J9b] */
    public SandboxAppService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mSandboxAppSDKInfo = new SandboxAppSDKInfo() { // from class: X.0J9b
            @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppSDKInfo
            public final String getJsSDKUpdateVersion() {
                return "";
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppSDKInfo
            public final String getJsSDKVersion() {
                return "";
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.app.SandboxAppSDKInfo
            public final String getNativeSDKVersion() {
                return "";
            }
        };
    }
}
