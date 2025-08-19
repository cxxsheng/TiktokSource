package com.bytedance.android.xr.impl.preload;

import X.C1822620xQ9;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.zoom.XrPageZoomLargeExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class XrtcPreloadHelper implements ByteXGenericLifecycleObserver {
    public static final XrtcPreloadHelper a = new XrtcPreloadHelper();
    public static boolean b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            handleVoipActivityDestory();
        }
    }

    @JvmStatic
    public static final void LIZIZ() {
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0xQ7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Context contextLIZIZ;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadVoipViews, hasNitaView=");
                Nita nita = Nita.INSTANCE;
                sb.append(nita.hasNitaView("xrtc_voip_page_layout"));
                sb.append('}');
                xrRtcLogger.LIZJ("XrtcPreloadHelper", StringBuilderCache.release(sb));
                if (!nita.hasNitaView("xrtc_voip_page_layout")) {
                    nita.addNitaView(new AbsGlobalNitaView() { // from class: X.0xQ8
                        @Override // com.bytedance.nita.api.INitaView
                        public final int theme() {
                            return 0;
                        }

                        @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                        public final String viewTag() {
                            return "xrtc_voip_page_layout";
                        }

                        @Override // com.bytedance.nita.api.INitaView
                        public final NitaSchdulerType schdulerType() {
                            return NitaSchdulerType.AT_ONCE;
                        }

                        @Override // com.bytedance.nita.api.INitaView
                        public final int[] layoutResIds() {
                            return new int[]{R.layout.__res_0x7f0d4518, R.layout.__res_0x7f0d454f, R.layout.__res_0x7f0d454d, R.layout.__res_0x7f0d454d, R.layout.__res_0x7f0d454d, R.layout.__res_0x7f0d454d, R.layout.__res_0x7f0d454d, R.layout.__res_0x7f0d454d};
                        }
                    });
                    Activity activityLJ = XQContextImpl.LJIIIIZZ().LJ();
                    if (XrPageZoomLargeExp.LIZ() && activityLJ != null) {
                        contextLIZIZ = XrPageZoomLargeExp.LIZIZ(activityLJ);
                    } else {
                        contextLIZIZ = null;
                    }
                    nita.preCreateView("xrtc_voip_page_layout", 1, contextLIZIZ);
                }
            }
        });
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void handleVoipActivityDestory() {
        Nita.INSTANCE.getClass();
        Nita.LJIIZILJ("xrtc_voip_page_layout");
    }

    @JvmStatic
    public static final void LIZ() {
        if (!b) {
            b = true;
            C1822620xQ9.LIZIZ(AFLambdaS334S0000000_36.get$arr$(163));
        }
    }
}
