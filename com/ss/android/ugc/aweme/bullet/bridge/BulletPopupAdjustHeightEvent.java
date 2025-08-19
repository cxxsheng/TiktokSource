package com.ss.android.ugc.aweme.bullet.bridge;

import X.AbstractC1506330pC0;
import X.InterfaceC537170KvI;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IPopUpService;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.popup.PopUpService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.ALambdaS33S0100100_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class BulletPopupAdjustHeightEvent extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletPopupAdjustHeightEvent(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "adjustPopupHeight";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        PopUpService popUpService;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        int iOptInt = params.optInt("heightPercent", 100);
        boolean zOptBoolean = params.optBoolean("animated", true);
        boolean zOptBoolean2 = params.optBoolean("draggable", false);
        long jOptLong = params.optLong("delayMills", 100L);
        try {
            IBulletService iBulletService = ServiceCenter.Companion.instance().get(IPopUpService.class);
            if ((iBulletService instanceof PopUpService) && (popUpService = (PopUpService) iBulletService) != null) {
                popUpService.adjustHeight(iOptInt, zOptBoolean, zOptBoolean2, new ALambdaS33S0100100_4(jOptLong, iReturn, 1));
            } else {
                iReturn.onFailed(-1, "Unknown error");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.bul31", "h", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown error:");
            sb.append(th.getMessage());
            iReturn.onFailed(-1, StringBuilderCache.release(sb));
        }
    }
}
