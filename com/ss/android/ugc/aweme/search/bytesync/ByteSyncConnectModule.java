package com.ss.android.ugc.aweme.search.bytesync;

import X.C0Z4H;
import X.C0ZHL;
import X.C778102u8;
import Y.AObjectS164S0100000_26;
import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ByteSyncConnectModule extends BaseModule {
    public final C778102u8 d;

    public static void I0() {
        Application application;
        WsServiceManager wsServiceManager = WsServiceManager.INSTANCE;
        if (!wsServiceManager.getWsChannelBridgeService().isConnected()) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                wsServiceManager.getWsChannelBridgeService().initAndConnect(application, "search");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ws time: ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                StringBuilderCache.release(sb);
            }
        }
    }

    public ByteSyncConnectModule(C778102u8 c778102u8) {
        this.d = c778102u8;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C778102u8 c778102u8 = this.d;
        if (c778102u8 == null || !c778102u8.LIZ) {
            ArrayList<String> arrayList = ByteSyncConnectExperiment.LIZ;
            if (!((ArrayList) ByteSyncConnectExperiment.LIZIZ.getValue()).contains(moduleContext.LJ.LIZ)) {
                return;
            }
        }
        ThreadExtensionKt.postOnUiThread(new ALambdaS857S0100000_26(this, 779));
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z4H) {
            obj = next;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS164S0100000_26(this, 145));
        }
    }
}
