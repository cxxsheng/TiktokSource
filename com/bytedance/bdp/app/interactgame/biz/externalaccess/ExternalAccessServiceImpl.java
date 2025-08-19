package com.bytedance.bdp.app.interactgame.biz.externalaccess;

import X.C482800Ipn;
import X.InterfaceC472570IYi;
import android.os.Bundle;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ExternalAccessServiceImpl extends ExternalAccessService implements InterfaceC472570IYi {
    public BdpInteractGameInstance a;
    public BdpAppStatusListener b;
    public final CopyOnWriteArrayList<C482800Ipn> c;
    public volatile boolean d;

    @Override // X.InterfaceC472570IYi
    public void onFirstPaint() {
    }

    @Override // X.InterfaceC472570IYi
    public void onLaunchSuccess() {
        BdpAppStatusListener bdpAppStatusListener = this.b;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onLaunchFinish(0, "", null);
        }
    }

    @Override // X.InterfaceC472570IYi
    public void onAppExit(int i) {
        BdpAppStatusListener bdpAppStatusListener = this.b;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onAppExit(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExternalAccessServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.c = new CopyOnWriteArrayList<>();
    }

    @Override // X.InterfaceC472570IYi
    public void onAppConfigReady(AppConfig appConfig) {
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        BdpAppStatusListener bdpAppStatusListener = this.b;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onAppConfigDataReady(appConfig.appConfigJson);
        }
        BdpAppStatusListener bdpAppStatusListener2 = this.b;
        if (bdpAppStatusListener2 != null) {
            bdpAppStatusListener2.onLaunchProgress(80);
        }
    }

    @Override // X.InterfaceC472570IYi
    public void onMetaReady(MetaInfo meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        BdpAppStatusListener bdpAppStatusListener = this.b;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onMetaReady(meta.getOriginData());
        }
        BdpAppStatusListener bdpAppStatusListener2 = this.b;
        if (bdpAppStatusListener2 != null) {
            bdpAppStatusListener2.onLaunchProgress(10);
        }
    }

    @Override // X.InterfaceC472570IYi
    public void onLaunchError(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        BdpAppStatusListener bdpAppStatusListener = this.b;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onLaunchFinish(i, msg, null);
        }
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.externalaccess.ExternalAccessService
    public void dispatchCustomEvent(String event, Bundle params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!this.d) {
            this.c.add(new C482800Ipn(event, params));
            return;
        }
        BdpInteractGameInstance bdpInteractGameInstance = this.a;
        if (bdpInteractGameInstance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appInstance");
            bdpInteractGameInstance = null;
        }
        bdpInteractGameInstance.getClass();
        BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS140S1200000_11(bdpInteractGameInstance, event, params, 0));
    }

    @Override // com.bytedance.bdp.app.interactgame.biz.externalaccess.ExternalAccessService
    public void start(SchemaInfo schemaInfo, BdpStartUpParam startUpParam, BdpAppStatusListener bdpAppStatusListener) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(startUpParam, "startUpParam");
        this.b = bdpAppStatusListener;
        BdpInteractGameInstance bdpInteractGameInstance = new BdpInteractGameInstance(schemaInfo, startUpParam);
        BdpAppContext appContext = getAppContext();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        bdpInteractGameInstance.LIZJ = appContext;
        this.a = bdpInteractGameInstance;
        BdpAppStatusListener bdpAppStatusListener2 = this.b;
        if (bdpAppStatusListener2 != null) {
            bdpAppStatusListener2.onAppCreate(bdpInteractGameInstance);
        }
        ((InteractLaunchSchedulerService) getAppContext().getService(InteractLaunchSchedulerService.class)).registerLaunchStatusListener(this);
        this.d = true;
        if (true ^ this.c.isEmpty()) {
            Iterator<C482800Ipn> it = this.c.iterator();
            while (it.hasNext()) {
                C482800Ipn next = it.next();
                dispatchCustomEvent(next.LIZ, next.LIZIZ);
            }
        }
    }
}
