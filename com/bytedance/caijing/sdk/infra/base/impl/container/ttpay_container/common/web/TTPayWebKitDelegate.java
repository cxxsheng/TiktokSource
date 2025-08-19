package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.web;

import android.view.View;
import android.webkit.WebView;
import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.android.ttcjpaysdk.base.ktextension.ICJTagKt;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.monitor.TTPayAnnieMonitor;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.state.Stage;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.state.State;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class TTPayWebKitDelegate extends DefaultWebKitDelegate implements ITTPayAnnieService, ICJTag {
    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        return "TTPayWebKitDelegate";
    }

    public final State LJFF() {
        if (getProviderFactory() == null) {
            return null;
        }
        return ITTPayAnnieService.DefaultImpls.LJIIIZ(getProviderFactory(), null);
    }

    @Override // com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate, com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public final void onPageStarted() {
        State stateLJFF = LJFF();
        if (stateLJFF != null) {
            stateLJFF.LIZ = Stage.STAGE_CONTAINER_LOAD_TEMPLATE_START;
            stateLJFF.LJIIIIZZ.LJ = System.currentTimeMillis();
        }
    }

    @Override // com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate, com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public final void onLoadFail() {
        View viewRealView;
        WebView webView;
        IKitViewService viewService;
        super.onLoadFail();
        ICJTagKt.i(this, "[onLoadFail] invoke");
        State stateLJFF = LJFF();
        if (stateLJFF != null) {
            stateLJFF.LIZ = Stage.STAGE_CONTAINER_LOAD_FAILED;
            stateLJFF.LJIIIIZZ.LJI = System.currentTimeMillis();
        }
        if (getProviderFactory() != null && getBulletContext() != null) {
            BulletContext bulletContext = getBulletContext();
            if (bulletContext != null && (viewService = bulletContext.getViewService()) != null) {
                viewRealView = viewService.realView();
            } else {
                viewRealView = null;
            }
            if (viewRealView instanceof WebView) {
                webView = (WebView) viewRealView;
            } else {
                webView = null;
            }
            TTPayAnnieMonitor.a.LIZIZ("onLoadFail", getProviderFactory(), null, webView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0059 A[Catch: all -> 0x007c, TryCatch #0 {all -> 0x007c, blocks: (B:7:0x0012, B:9:0x0018, B:11:0x001e, B:12:0x0022, B:14:0x0026, B:20:0x0031, B:21:0x0035, B:25:0x0043, B:26:0x004b, B:28:0x0059, B:30:0x005f, B:31:0x006b, B:32:0x0076), top: B:39:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate, com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoadSuccess() {
        /*
            r5 = this;
            java.lang.String r0 = "[onLoadSuccess] invoke"
            com.android.ttcjpaysdk.base.ktextension.ICJTagKt.i(r5, r0)
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r0 = r5.getProviderFactory()
            if (r0 == 0) goto Lad
            com.bytedance.ies.bullet.core.BulletContext r0 = r5.getBulletContext()
            if (r0 == 0) goto Lad
            r4 = 0
            com.bytedance.ies.bullet.core.BulletContext r0 = r5.getBulletContext()     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L29
            com.bytedance.ies.bullet.service.base.IKitViewService r0 = r0.getViewService()     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L29
            android.view.View r3 = r0.realView()     // Catch: java.lang.Throwable -> L7c
        L22:
            boolean r0 = r3 instanceof android.webkit.WebView     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L2e
            android.webkit.WebView r3 = (android.webkit.WebView) r3     // Catch: java.lang.Throwable -> L7c
            goto L2b
        L29:
            r3 = r4
            goto L22
        L2b:
            if (r3 == 0) goto L2f
            goto L31
        L2e:
            r3 = r4
        L2f:
            r2 = -1
            goto L35
        L31:
            int r2 = r3.getProgress()     // Catch: java.lang.Throwable -> L7c
        L35:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L7c
            java.lang.String r0 = "load progress = "
            r1.append(r0)     // Catch: java.lang.Throwable -> L7c
            if (r3 == 0) goto L41
            goto L43
        L41:
            r0 = r4
            goto L4b
        L43:
            int r0 = r3.getProgress()     // Catch: java.lang.Throwable -> L7c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L7c
        L4b:
            r1.append(r0)     // Catch: java.lang.Throwable -> L7c
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L7c
            com.android.ttcjpaysdk.base.ktextension.ICJTagKt.i(r5, r0)     // Catch: java.lang.Throwable -> L7c
            r0 = 100
            if (r2 != r0) goto L76
            com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.state.State r1 = r5.LJFF()     // Catch: java.lang.Throwable -> L7c
            if (r1 == 0) goto L6b
            com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.state.Stage r0 = com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.state.Stage.STAGE_CONTAINER_LOAD_END     // Catch: java.lang.Throwable -> L7c
            r1.LIZ = r0     // Catch: java.lang.Throwable -> L7c
            com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.state.Timestamp r2 = r1.LJIIIIZZ     // Catch: java.lang.Throwable -> L7c
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L7c
            r2.LJFF = r0     // Catch: java.lang.Throwable -> L7c
        L6b:
            com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.monitor.TTPayAnnieMonitor r2 = com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.monitor.TTPayAnnieMonitor.a     // Catch: java.lang.Throwable -> L7c
            java.lang.String r1 = "onLoadSuccess"
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r0 = r5.getProviderFactory()     // Catch: java.lang.Throwable -> L7c
            r2.LIZIZ(r1, r0, r4, r3)     // Catch: java.lang.Throwable -> L7c
        L76:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7c
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L7c
            goto L8f
        L7c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.cai.sd.inf1.ba.im.con.ttpay_container.com.web.TTPayWebKitDelegate"
            java.lang.String r0 = "olosu"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L8f:
            java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r2 == 0) goto Lad
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[onLoadSuccess] errorMsg: "
            r1.append(r0)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            com.android.ttcjpaysdk.base.ktextension.ICJTagKt.e(r5, r1, r0)
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.web.TTPayWebKitDelegate.onLoadSuccess():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TTPayWebKitDelegate(WebKitService kitService) {
        super(kitService);
        Intrinsics.checkNotNullParameter(kitService, "kitService");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final String getFromCJQuery(ISchemaData iSchemaData, String str) {
        return ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaData, "cj_biz");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, iContainer);
    }

    @Override // com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate, com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate
    public final void onLoadStart(String url, String sessionId) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        super.onLoadStart(url, sessionId);
        State stateLJFF = LJFF();
        if (stateLJFF != null) {
            stateLJFF.LIZ = Stage.STAGE_CONTAINER_LOAD_START;
            stateLJFF.LJIIIIZZ.LIZLLL = System.currentTimeMillis();
        }
    }
}
