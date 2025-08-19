package com.bytedance.android.shopping.abscontainer.arch.platform.yata;

import X.C0E6E;
import X.C0E6Y;
import X.C352290Dkm;
import X.C352370Dku;
import X.C353200DmF;
import X.C354920Dp1;
import X.C356180Dr3;
import X.C356580Drh;
import X.C356650Dro;
import X.C356770Ds0;
import X.C356800Ds3;
import X.C357800Dtf;
import X.C357950Dtu;
import X.C358600Dux;
import X.C363140E5l;
import X.ChoreographerFrameCallbackC356790Ds2;
import X.InterfaceC363520E6x;
import android.view.Choreographer;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.store.node.RenderNode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PlatformYataPageCallbackImpl implements InterfaceC363520E6x {
    public final C356580Drh<?, ?> LIZ;
    public final C356770Ds0 LIZIZ;

    @Override // X.C0E70
    @Deprecated(message = "老版的临时过渡的接口方法，SDK不再深度维护，最好不要使用")
    public final void LIZLLL(RenderNode renderNode) {
    }

    @Override // X.C0E7B
    public final void LJI(C357800Dtf requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
    }

    @Override // X.C0E6N
    public final void LJIIIIZZ(C0E6Y c0e6y, IPopupConfig iPopupConfig, Map<String, ? extends View> map) {
    }

    @Override // X.C0E7B
    public final void LJIIL(C357800Dtf requestModel, C352290Dkm result) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Drn] */
    @Override // X.C0E70
    public final void LIZ() {
        final C356770Ds0 c356770Ds0 = this.LIZIZ;
        if (!c356770Ds0.LIZIZ.get() && c356770Ds0.LIZIZ.compareAndSet(false, true)) {
            Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC356790Ds2(new C356800Ds3(new Runnable() { // from class: X.0Drn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C356580Drh<?, ?> c356580Drh = c356770Ds0.LIZ;
                    if (c356580Drh != null) {
                        C357950Dtu c357950Dtu = c356580Drh.LJIIIIZZ.LIZIZ.LIZ;
                        if (c357950Dtu == null) {
                            c357950Dtu = new C357950Dtu(0);
                        }
                        c356580Drh.LJIIIZ.LIZ(C357950Dtu.LIZ(c357950Dtu, null, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), 255));
                        c356580Drh.LJFF.LIZ();
                    }
                }
            }), c356770Ds0));
        }
    }

    public PlatformYataPageCallbackImpl(C356580Drh<?, ?> c356580Drh) {
        this.LIZ = c356580Drh;
        this.LIZIZ = new C356770Ds0(c356580Drh);
    }

    @Override // X.InterfaceC363150E5m
    public final void LJIILIIL(C358600Dux model) {
        C356650Dro c356650Dro;
        C0E6E source = C0E6E.LIZIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(model, "model");
        C356580Drh<?, ?> c356580Drh = this.LIZ;
        if (c356580Drh != null && (c356650Dro = c356580Drh.LJI) != null) {
            c356650Dro.LIZ(new PlatformYataPageCallbackImpl$onFetchBegin$1(this, model, null));
        }
    }

    @Override // X.C0E7F
    public final void LJII(YataStoreData storeData) {
        C356580Drh<?, ?> c356580Drh;
        Intrinsics.checkNotNullParameter(storeData, "storeData");
        if (!Intrinsics.areEqual(storeData.LIZJ, Strategy.Adjust.INSTANCE) && (c356580Drh = this.LIZ) != null) {
            C357950Dtu c357950Dtu = c356580Drh.LJIIIIZZ.LIZIZ.LIZ;
            if (c357950Dtu == null) {
                c357950Dtu = new C357950Dtu(0);
            }
            c356580Drh.LJIIIZ.LIZ(C357950Dtu.LIZ(c357950Dtu, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, 447));
            c356580Drh.LJFF.LIZIZ();
        }
    }

    @Override // X.C0E7F
    public final void LJIIIZ(YataStoreData storeData, Object obj) {
        C356580Drh<?, ?> c356580Drh;
        Intrinsics.checkNotNullParameter(storeData, "storeData");
        if (!Intrinsics.areEqual(storeData.LIZJ, Strategy.Adjust.INSTANCE) && (c356580Drh = this.LIZ) != null) {
            c356580Drh.LJFF.LIZJ();
        }
    }

    @Override // X.C0E6N
    public final void LJIIJJI(C0E6Y c0e6y, IPopupConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C356580Drh<?, ?> c356580Drh = this.LIZ;
        if (c356580Drh != null) {
            c356580Drh.LJFF.LJIJ(C356180Dr3.LIZ(c0e6y), config);
        }
    }

    @Override // X.C0E6N
    public final void LIZJ(C0E6Y root, IPopupConfig config, Map<String, ? extends View> containerMap) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        C356580Drh<?, ?> c356580Drh = this.LIZ;
        if (c356580Drh != null) {
            c356580Drh.LJFF.LJIILL(C356180Dr3.LIZ(root), containerMap);
        }
    }

    @Override // X.C0E6N
    public final void LJFF(C0E6Y root, IPopupConfig config, Map<String, ? extends View> containerMap) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        C356580Drh<?, ?> c356580Drh = this.LIZ;
        if (c356580Drh != null) {
            C354920Dp1 root2 = C356180Dr3.LIZ(root);
            Intrinsics.checkNotNullParameter(root2, "root");
            c356580Drh.LJFF.LJIILLIIL(root2, containerMap);
        }
    }

    @Override // X.C0E6N
    public final void LIZIZ(C0E6Y root, IPopupConfig config, Map<String, ? extends View> containerMap) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        View view = containerMap.get("body");
        if ((view instanceof RecyclerView) && (recyclerView = (RecyclerView) view) != null) {
            recyclerView.setClipToPadding(false);
            recyclerView.setClipChildren(false);
        }
        C356580Drh<?, ?> c356580Drh = this.LIZ;
        if (c356580Drh != null) {
            c356580Drh.LJFF.LJIIZILJ(C356180Dr3.LIZ(root), containerMap);
        }
    }

    @Override // X.InterfaceC363150E5m
    public final void LJIILL(Strategy source, Object obj, C358600Dux model, C363140E5l c363140E5l, C352370Dku responseInfo, C353200DmF c353200DmF) {
        C356650Dro c356650Dro;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(responseInfo, "responseInfo");
        C356580Drh<?, ?> c356580Drh = this.LIZ;
        if (c356580Drh != null && (c356650Dro = c356580Drh.LJI) != null) {
            c356650Dro.LIZ(new PlatformYataPageCallbackImpl$onFetchEnd$1(obj, c353200DmF, this, model, null));
        }
    }
}
