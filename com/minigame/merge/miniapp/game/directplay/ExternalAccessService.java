package com.minigame.merge.miniapp.game.directplay;

import X.C1991307kK;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniGameViewModeInstance;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ExternalAccessService extends ContextService<BdpAppContext> {
    public BdpAppStatusListener a;
    public final CopyOnWriteArrayList<C1991307kK> b;

    public final void onLaunchSuccess() {
        BdpAppStatusListener bdpAppStatusListener = this.a;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onLaunchFinish(0, "", null);
        }
    }

    public final void onAppExit(int i) {
        BdpAppStatusListener bdpAppStatusListener = this.a;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onAppExit(i);
        }
    }

    public final void onLaunchProgress(int i) {
        BdpAppStatusListener bdpAppStatusListener = this.a;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onLaunchProgress(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExternalAccessService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.b = new CopyOnWriteArrayList<>();
    }

    public final void onLaunchError(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpAppStatusListener bdpAppStatusListener = this.a;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onLaunchFinish(i, msg, null);
        }
    }

    public final void start(SchemaInfo schemaInfo, BdpStartUpParam startUpParam, BdpAppStatusListener bdpAppStatusListener) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(startUpParam, "startUpParam");
        this.a = bdpAppStatusListener;
        MiniGameViewModeInstance miniGameViewModeInstance = new MiniGameViewModeInstance(schemaInfo.getAppId(), schemaInfo, startUpParam);
        BdpAppStatusListener bdpAppStatusListener2 = this.a;
        if (bdpAppStatusListener2 != null) {
            bdpAppStatusListener2.onAppCreate(miniGameViewModeInstance);
        }
        if (!this.b.isEmpty()) {
            Iterator<C1991307kK> it = this.b.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }
}
