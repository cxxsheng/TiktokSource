package com.tt.miniapp.component.nativeview.liveplayer.core.controller;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction;
import com.tt.miniapp.liveplayer.liveaudit.LiveAuditManager;
import com.tt.miniapp.secure.HttpSecureControlResult;
import com.tt.miniapp.secure.HttpSecureController;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class AuditLivePlayerController extends BaseLivePlayerController {
    public static final Companion Companion = new Companion();
    public Object mAuditLock;
    public boolean mAuditNoPast;

    public static final class Companion {
    }

    public final boolean isAuditPassed() {
        return !this.mAuditNoPast;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public void release() {
        super.release();
        Integer componentID = getComponentID();
        if (componentID != null) {
            ((LiveAuditManager) getMMiniAppContext().getService(LiveAuditManager.class)).onRemoveLive(componentID.intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuditLivePlayerController(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        this.mAuditLock = new Object();
    }

    public void auditNoPast(String str) {
        stop(LivePlayerFEAction.STOP_BY_AUDIT_NO_PAST);
        release();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live component{");
        sb.append(getComponentID());
        sb.append("} audit no pass");
        BdpLogger.e("AuditLivePlayerController", StringBuilderCache.release(sb));
        if (this.mAuditNoPast) {
            return;
        }
        synchronized (this.mAuditLock) {
            this.mAuditNoPast = true;
        }
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public void pause(LivePlayerFEAction livePlayerFEAction) {
        if (this.mAuditNoPast) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live player: ");
            sb.append(getComponentID());
            sb.append(", URL: ");
            sb.append(getPlayUrl());
            sb.append(" audit fail, call pause err");
            BdpLogger.i("AuditLivePlayerController", StringBuilderCache.release(sb));
            return;
        }
        super.pause(livePlayerFEAction);
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public void play(LivePlayerFEAction livePlayerFEAction) {
        if (this.mAuditNoPast) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live player: ");
            sb.append(getComponentID());
            sb.append(", URL: ");
            sb.append(getPlayUrl());
            sb.append(" audit fail, call play err");
            BdpLogger.i("AuditLivePlayerController", StringBuilderCache.release(sb));
            return;
        }
        super.play(livePlayerFEAction);
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public void stop(LivePlayerFEAction livePlayerFEAction) {
        if (this.mAuditNoPast) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live player: ");
            sb.append(getComponentID());
            sb.append(", URL: ");
            sb.append(getPlayUrl());
            sb.append(" audit fail, call pause err");
            BdpLogger.i("AuditLivePlayerController", StringBuilderCache.release(sb));
            return;
        }
        super.stop(livePlayerFEAction);
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public void setPlayUrl(String url, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        setPlayUrl(url, headers, null);
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public void setMuted(boolean z, LivePlayerFEAction livePlayerFEAction) {
        if (this.mAuditNoPast) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live player: ");
            sb.append(getComponentID());
            sb.append(", URL: ");
            sb.append(getPlayUrl());
            sb.append(" audit fail, call setMute err");
            BdpLogger.i("AuditLivePlayerController", StringBuilderCache.release(sb));
            return;
        }
        super.setMuted(z, livePlayerFEAction);
    }

    private final void startAudit(String str, Map<String, String> map) {
        boolean z;
        HttpSecureControlResult httpSecureControlResultExecSecureControl = HttpSecureController.INSTANCE.execSecureControl(getMMiniAppContext(), str, map, "live-player");
        if (httpSecureControlResultExecSecureControl != null && httpSecureControlResultExecSecureControl.shouldIntercept()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("intercept http file path : ");
            sb.append(str);
            BdpLogger.i("AuditLivePlayerController", StringBuilderCache.release(sb));
            return;
        }
        if (httpSecureControlResultExecSecureControl != null && httpSecureControlResultExecSecureControl.needAutoUpgradeHttps()) {
            String autoUpgradedUrl = httpSecureControlResultExecSecureControl.getAutoUpgradedUrl();
            if (autoUpgradedUrl != null) {
                str = autoUpgradedUrl;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("auto upgrade http file path: ");
            sb2.append(str);
            BdpLogger.i("AuditLivePlayerController", StringBuilderCache.release(sb2));
        }
        Integer componentID = getComponentID();
        if (componentID != null) {
            ((LiveAuditManager) getMMiniAppContext().getService(LiveAuditManager.class)).onUpdateLive(componentID.intValue(), str);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController, com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public void setPlayUrl(String url, Map<String, String> headers, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (!isAdComponent()) {
            startAudit(url, headers);
        }
        super.setPlayUrl(url, headers, jSONObject);
    }
}
