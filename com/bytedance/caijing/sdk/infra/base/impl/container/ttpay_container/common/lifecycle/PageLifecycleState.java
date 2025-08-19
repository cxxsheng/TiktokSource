package com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.lifecycle;

import X.AbstractC1510410pIa;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebView;
import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.monitor.TTPayAnnieMonitor;
import com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.state.State;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes26.dex */
public final class PageLifecycleState extends AbstractC1510410pIa implements ITTPayAnnieService, ICJTag {
    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        return "PageLifecycleState";
    }

    @Override // X.AbstractC1510410pIa
    public final boolean LJJLIIIJLLLLLLLZ(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return false;
    }

    @Override // X.AbstractC1510410pIa
    public final void LJJLIIJ(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
    }

    @Override // X.AbstractC1510410pIa
    public final void LJJLJLI(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final String getFromCJQuery(ISchemaData iSchemaData, String str) {
        return ITTPayAnnieService.DefaultImpls.LIZLLL(iSchemaData, "cj_biz");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.impl.container.ttpay_container.common.base.ITTPayAnnieService
    public final ISchemaData getSchemaData(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        return ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, iContainer);
    }

    @Override // X.AbstractC1510410pIa
    public final void LJJLJ(ContextProviderFactory contextProviderFactory, IContainer iContainer) {
        KeyEvent.Callback callbackRealView;
        BulletContext bulletContext;
        IKitViewService viewService;
        WebView webView = null;
        if (contextProviderFactory != null && (bulletContext = (BulletContext) contextProviderFactory.provideInstance(BulletContext.class)) != null && (viewService = bulletContext.getViewService()) != null) {
            callbackRealView = viewService.realView();
        } else {
            callbackRealView = null;
        }
        if (callbackRealView instanceof WebView) {
            webView = (WebView) callbackRealView;
        }
        ITTPayAnnieService.DefaultImpls.LJIIIZ(contextProviderFactory, iContainer).LJIIIIZZ.LJII = System.currentTimeMillis();
        TTPayAnnieMonitor.a.LIZIZ("onPageDestroy", contextProviderFactory, iContainer, webView);
    }

    @Override // X.AbstractC1510410pIa
    public final void LJJLIL(ContextProviderFactory contextProviderFactory, IContainer iContainer, Bundle bundle) {
        long jLIZLLL;
        String strLJ;
        Long longOrNull;
        State stateLJIIIZ = ITTPayAnnieService.DefaultImpls.LJIIIZ(contextProviderFactory, iContainer);
        ISchemaData iSchemaDataLJII = ITTPayAnnieService.DefaultImpls.LJII(contextProviderFactory, iContainer);
        if (iSchemaDataLJII != null && (strLJ = ITTPayAnnieService.DefaultImpls.LJ(iSchemaDataLJII, "cj_open_time")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJ)) != null) {
            jLIZLLL = longOrNull.longValue();
        } else {
            AbsBulletMonitorCallback absBulletMonitorCallbackLIZIZ = ITTPayAnnieService.DefaultImpls.LIZIZ(contextProviderFactory);
            if (absBulletMonitorCallbackLIZIZ != null) {
                jLIZLLL = absBulletMonitorCallbackLIZIZ.LIZLLL("open_time");
            } else {
                jLIZLLL = 0;
            }
        }
        stateLJIIIZ.LJIIIIZZ.LIZ = jLIZLLL;
        AbsBulletMonitorCallback absBulletMonitorCallbackLIZIZ2 = ITTPayAnnieService.DefaultImpls.LIZIZ(contextProviderFactory);
        if (absBulletMonitorCallbackLIZIZ2 != null) {
            stateLJIIIZ.LJIIIIZZ.LIZIZ = absBulletMonitorCallbackLIZIZ2.LIZLLL("prepare_init_data_end");
        }
        AbsBulletMonitorCallback absBulletMonitorCallbackLIZIZ3 = ITTPayAnnieService.DefaultImpls.LIZIZ(contextProviderFactory);
        if (absBulletMonitorCallbackLIZIZ3 != null) {
            stateLJIIIZ.LJIIIIZZ.LIZJ = absBulletMonitorCallbackLIZIZ3.LIZLLL("container_create");
        }
    }
}
