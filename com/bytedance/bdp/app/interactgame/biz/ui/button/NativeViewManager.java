package com.bytedance.bdp.app.interactgame.biz.ui.button;

import X.AbstractC1796310wji;
import X.C1796420wjt;
import android.widget.FrameLayout;
import com.bytedance.bdp.app.interactgame.biz.ui.button.InteractButton;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class NativeViewManager extends ContextService<InteractGameContext> {
    public static final C1796420wjt Companion = new Object() { // from class: X.0wjt
    };
    public FrameLayout a;
    public final ConcurrentHashMap<String, AbstractC1796310wji> viewMap;

    public enum NativeViewError {
        VIEW_ID_ERROR,
        OPERATE_TYPE_ERROR,
        OPERATE_VAL_ERROR
    }

    public final FrameLayout getParentLayout() {
        return this.a;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        BdpPool.runOnMain(new ALambdaS866S0100000_35(this, 84));
        this.viewMap.clear();
    }

    public final void setParentLayout(FrameLayout frameLayout) {
        this.a = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeViewManager(InteractGameContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.viewMap = new ConcurrentHashMap<>();
    }

    public final boolean checkInteractButtonExist(InteractButton.TYPE usage) {
        Intrinsics.checkNotNullParameter(usage, "usage");
        for (Map.Entry<String, AbstractC1796310wji> entry : this.viewMap.entrySet()) {
            if (entry.getValue() instanceof InteractButton) {
                AbstractC1796310wji value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.bytedance.bdp.app.interactgame.biz.ui.button.InteractButton");
                if (((InteractButton) value).LJIIJ.LJIIJJI() == usage) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int createNativeView(org.json.JSONObject r6, java.lang.String r7, com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener<com.bytedance.bdp.appbase.base.entity.SandboxJsonObject, com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager.NativeViewError> r8) {
        /*
            r5 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r0 = 1
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "create native view, type="
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = "NativeViewManager"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r2)
            android.widget.FrameLayout r0 = r5.a
            r4 = -1
            r3 = 0
            if (r0 != 0) goto L3d
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult$Companion r1 = com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult.Companion
            java.lang.String r0 = "parentLayout is null"
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult r0 = r1.createInternalError(r0, r3)
            r8.onCompleted(r0)
            return r4
        L3d:
            java.lang.String r0 = "INTERACT_BUTTON"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L78
            com.bytedance.bdp.app.interactgame.biz.ui.button.InteractButton r2 = new com.bytedance.bdp.app.interactgame.biz.ui.button.InteractButton
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r5.getAppContext()
            com.bytedance.bdp.app.interactgame.core.InteractGameContext r0 = (com.bytedance.bdp.app.interactgame.core.InteractGameContext) r0
            r2.<init>(r0, r6)
        L50:
            android.widget.FrameLayout r0 = r5.a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult r0 = r2.LIZIZ(r0)
            if (r0 == 0) goto L90
            r8.onCompleted(r0)
            com.bytedance.bdp.appbase.context.service.operate.sync.ResultType r1 = r0.getResultType()
            com.bytedance.bdp.appbase.context.service.operate.sync.ResultType r0 = com.bytedance.bdp.appbase.context.service.operate.sync.ResultType.OK
            if (r1 != r0) goto L8c
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0wji> r1 = r5.viewMap
            int r0 = r2.LIZ()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r1.put(r0, r2)
            int r0 = r2.LIZ()
            return r0
        L78:
            java.lang.String r0 = "LIVE_INTERACT_BUTTON"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L90
            com.bytedance.bdp.app.interactgame.biz.ui.button.LiveInteractButton r2 = new com.bytedance.bdp.app.interactgame.biz.ui.button.LiveInteractButton
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r5.getAppContext()
            com.bytedance.bdp.app.interactgame.core.InteractGameContext r0 = (com.bytedance.bdp.app.interactgame.core.InteractGameContext) r0
            r2.<init>(r0, r6)
            goto L50
        L8c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto La9
        L90:
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult$Companion r2 = com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult.Companion
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "native view type not exist: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult r0 = r2.createInternalError(r0, r3)
            r8.onCompleted(r0)
        La9:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager.createNativeView(org.json.JSONObject, java.lang.String, com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener):int");
    }

    public final void operateNativeView(final String type, final String viewId, final JSONObject jSONObject, final ExtendDataFetchListener<SandboxJsonObject, NativeViewError> listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final AbstractC1796310wji abstractC1796310wji = this.viewMap.get(viewId);
        if (abstractC1796310wji == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("viewId ");
            sb.append(viewId);
            sb.append(" don't match any view");
            BdpLogger.e("NativeViewManager", StringBuilderCache.release(sb));
            ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
            NativeViewError nativeViewError = NativeViewError.VIEW_ID_ERROR;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("viewId ");
            sb2.append(viewId);
            sb2.append(" don't match any view");
            listener.onCompleted(companion.createCustomizeFail((ExtendDataFetchResult.Companion) nativeViewError, StringBuilderCache.release(sb2), (String) null));
            return;
        }
        BdpPool.runOnMain(new Function0<Unit>() { // from class: com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager.operateNativeView.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                if (Intrinsics.areEqual(type, "destroy")) {
                    this.viewMap.remove(viewId);
                    abstractC1796310wji.LIZJ(listener);
                } else {
                    abstractC1796310wji.LIZLLL(jSONObject, type, listener);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
