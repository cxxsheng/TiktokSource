package com.bytedance.ies.android.loki_base.lifecycle;

import X.C1544500qBZ;
import X.C1673790tY6;
import X.InterfaceC21510018zv;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class ComponentLifecycleWrapper implements ILokiComponentLifeCycle {
    public final CopyOnWriteArrayList<ILokiComponentLifeCycle> LIZ = new CopyOnWriteArrayList<>();

    @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
    public final void LIZ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Iterator<ILokiComponentLifeCycle> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(lokiComponent);
        }
    }

    @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
    public final void LIZIZ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Iterator<ILokiComponentLifeCycle> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(lokiComponent);
        }
    }

    @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
    public final void LIZJ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Iterator<ILokiComponentLifeCycle> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(lokiComponent);
        }
    }

    @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
    public final void LIZLLL(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Iterator<ILokiComponentLifeCycle> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(lokiComponent);
        }
    }

    @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
    public final void LJ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Iterator<ILokiComponentLifeCycle> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJ(lokiComponent);
        }
    }

    @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
    public final void LJFF(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Iterator<ILokiComponentLifeCycle> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJFF(lokiComponent);
        }
    }

    @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
    public void onLoadTemplateFinish(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Iterator<ILokiComponentLifeCycle> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onLoadTemplateFinish(lokiComponent);
        }
    }

    @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
    public void onPageStart(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Iterator<ILokiComponentLifeCycle> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onPageStart(lokiComponent);
        }
    }

    @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
    public void onRenderSuccess(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Iterator<ILokiComponentLifeCycle> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onRenderSuccess(lokiComponent);
        }
    }

    @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
    public void onStartLoad(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Iterator<ILokiComponentLifeCycle> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onStartLoad(lokiComponent);
        }
    }

    @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
    public void onStartLoadTemplate(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Iterator<ILokiComponentLifeCycle> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onStartLoadTemplate(lokiComponent);
        }
    }

    @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
    public final void LJII(InterfaceC21510018zv lokiComponent, JSONObject extra) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Iterator<ILokiComponentLifeCycle> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJII(lokiComponent, extra);
        }
    }

    @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
    public final void LJI(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        Intrinsics.checkNotNullParameter(error, "error");
        Iterator<ILokiComponentLifeCycle> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJI(lokiComponent, error);
        }
        final IComponentView iComponentViewLJIIJ = lokiComponent.LJIIJ();
        if (iComponentViewLJIIJ != null) {
            String str = error.LIZJ;
            if (str == null) {
                str = "";
            }
            iComponentViewLJIIJ.setFailReason(str);
            if (!lokiComponent.getComponentConfig().LIZIZ) {
                return;
            }
            IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
            if (iHostContextDepend == null || !iHostContextDepend.isDebuggable()) {
                TimonTransmit.android_view_View_post(iComponentViewLJIIJ.realView(), new Runnable() { // from class: X.18TY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        iComponentViewLJIIJ.destroy();
                    }
                });
            }
        }
    }
}
