package com.ss.android.ugc.aweme.bullet.secure;

import X.AbstractC1523920peN;
import X.C0WNA;
import X.C1517240pTb;
import X.C1522530pc8;
import X.C1523900peL;
import X.C1524030peY;
import X.C1524050pea;
import X.C1525300pgb;
import X.InterfaceC1525310pgc;
import android.content.Context;
import android.webkit.WebView;
import com.bytedance.ies.argus.base.ArgusInitializer;
import com.bytedance.ies.argus.base.ArgusServiceManager;
import com.bytedance.ies.argus.bean.ArgusCommonVerifyReason;
import com.bytedance.ies.bullet.secure.HybridSecureManager;
import com.bytedance.ies.seclink.ISecLinkService;
import com.bytedance.ies.seclink.impl.SecLinkServiceImpl;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS156S1100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class HybridSecureInitTask implements LegoTask {
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
    public final /* synthetic */ Worker.Result doWork() {
        return LegoTask.CC.$default$doWork(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Condition getCondition() {
        return LegoTask.CC.$default$getCondition(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ int getPriority() {
        return LegoTask.CC.$default$getPriority(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ResourceType getResourceType() {
        return LegoTask.CC.$default$getResourceType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ ScheduleType getScheduleType() {
        return LegoTask.CC.$default$getScheduleType(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ int getState() {
        return LegoTask.CC.$default$getState(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ Worker getWorker() {
        LegoComponent.CC.$default$getWorker(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
    public final /* synthetic */ String key() {
        return getClass().getSimpleName();
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ ProcessType process() {
        return ProcessType.MAIN;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final /* synthetic */ boolean serialExecute() {
        return LegoTask.CC.$default$serialExecute(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ int targetProcess() {
        return LegoComponent.CC.$default$targetProcess(this);
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoComponent
    public final /* synthetic */ TriggerType triggerType() {
        return TriggerType.TASK_BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return WorkType.BOOT_FINISH;
    }

    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Lazy<HybridSecureManager> lazy = HybridSecureManager.LIZJ;
        C1517240pTb.LIZ().getClass();
        C1522530pc8.LIZ.getClass();
        ArgusInitializer argusInitializer = C1522530pc8.LIZIZ;
        if (argusInitializer != null) {
            argusInitializer.LIZIZ();
        }
        if (C0WNA.LIZ().LJFF()) {
            AbstractC1523920peN abstractC1523920peN = new AbstractC1523920peN() { // from class: com.ss.android.ugc.aweme.bullet.secure.service.HybridHostGuardManager$createArgusWebSecureDelegate$1
                public final InterfaceC1525310pgc LIZ = SecurityServiceImpl.LJIIIIZZ().LIZIZ();
                public final ISecLinkService LIZIZ = SecLinkServiceImpl.LJIIJJI();

                @Override // X.AbstractC1523930peO
                public final void LIZ() {
                }

                @Override // X.AbstractC1523920peN
                public final void LIZIZ() {
                }

                @Override // X.AbstractC1523920peN
                public final void LIZJ(WebView webView, String url, C1524030peY<C1524050pea> verifyResult) {
                    Intrinsics.checkNotNullParameter(webView, "webView");
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(verifyResult, "verifyResult");
                    String strOnLoadUrl = this.LIZ.onLoadUrl(webView, url);
                    if (!(!Intrinsics.areEqual(strOnLoadUrl, url))) {
                        strOnLoadUrl = null;
                    }
                    C1525300pgb c1525300pgbLJIIIZ = this.LIZIZ.LJIIIZ(webView);
                    if (strOnLoadUrl != null || c1525300pgbLJIIIZ != null) {
                        ArgusCommonVerifyReason argusCommonVerifyReason = ArgusCommonVerifyReason.REWRITE_BY_EXTERN_SERVICE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("name=");
                        sb.append("host_inject");
                        C1524030peY.LJI(verifyResult, argusCommonVerifyReason, StringBuilderCache.release(sb), new ALambdaS156S1100000_31(strOnLoadUrl, c1525300pgbLJIIIZ, 11), 4);
                    }
                }

                @Override // X.AbstractC1523920peN
                public final void LIZLLL(WebView webView, String url, C1524030peY<C1524050pea> verifyResult) {
                    Intrinsics.checkNotNullParameter(webView, "webView");
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(verifyResult, "verifyResult");
                    if (this.LIZ.shouldOverrideUrlLoading(webView, url)) {
                        ArgusCommonVerifyReason argusCommonVerifyReason = ArgusCommonVerifyReason.BLOCK_BY_EXTERN_SERVICE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("name=");
                        sb.append("host_inject");
                        C1524030peY.LIZLLL(verifyResult, argusCommonVerifyReason, StringBuilderCache.release(sb), null, 4);
                        return;
                    }
                    C1525300pgb c1525300pgbLJIIIZ = this.LIZIZ.LJIIIZ(webView);
                    if (c1525300pgbLJIIIZ == null) {
                        return;
                    }
                    ArgusCommonVerifyReason argusCommonVerifyReason2 = ArgusCommonVerifyReason.REWRITE_BY_EXTERN_SERVICE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("name=");
                    sb2.append("host_inject");
                    C1524030peY.LJI(verifyResult, argusCommonVerifyReason2, StringBuilderCache.release(sb2), new ALambdaS915S0100000_31(c1525300pgbLJIIIZ, 133), 4);
                }
            };
            Lazy<ArgusServiceManager> lazy2 = ArgusServiceManager.LIZIZ;
            ArgusServiceManager argusServiceManagerLIZ = C1523900peL.LIZ();
            argusServiceManagerLIZ.getClass();
            CopyOnWriteArrayList<AbstractC1523920peN> copyOnWriteArrayList = argusServiceManagerLIZ.LIZ;
            if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
                Iterator<AbstractC1523920peN> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                    if (Intrinsics.areEqual("host_inject", "host_inject")) {
                        return;
                    }
                }
            }
            argusServiceManagerLIZ.LIZ.add(abstractC1523920peN);
        }
    }
}
