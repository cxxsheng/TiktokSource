package com.bytedance.android.shopping.sku.common.jsb;

import X.C349060DfZ;
import X.C349130Dfg;
import X.C349300Dfx;
import X.C349430DgA;
import X.C350010Dh6;
import X.InterfaceC350000Dh5;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.CarModelInfoHelper;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ProductPoiInfoHelper;
import com.bytedance.android.ec.core.utils.RefreshSelectedCarModelEvent;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.event.RefreshSelectedPoiInfoEvent;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonOnceInTimeHelper;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuCommonEventCenter {
    public final IDisposableScope LIZ;
    public final InterfaceC350000Dh5 LIZIZ;
    public final List<Pair<String, IECJsEventSubscriber>> LIZJ;
    public final SkuCommonOnceInTimeHelper LIZLLL;

    public final void LIZ() {
        EventBusWrapper.register(this);
        Iterator<T> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            ECLiveHybridUtil.registerJsEventSubscriber((String) pair.getFirst(), (IECJsEventSubscriber) pair.getSecond());
        }
        C349130Dfg.LIZ = new ALambdaS891S0100000_7(this, 461);
        C349060DfZ c349060DfZ = C349130Dfg.LIZIZ;
        ECLiveHybridUtil.registerJsEventSubscriber("prescribeIMPageClose", c349060DfZ);
        ECLiveHybridUtil.registerJsEventSubscriber("reloadSKUPanel", c349060DfZ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCarModelEvent(RefreshSelectedCarModelEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZIZ.onCarModelEvent(event.getCarModelInfo());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPoiInfoEvent(RefreshSelectedPoiInfoEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZIZ.onPoiInfoEvent(event.getPoiInfo());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChartEvent(C349430DgA event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZLLL.LIZ(new ALambdaS838S0100000_7(this, 945));
    }

    public SkuCommonEventCenter(IDisposableScope disposable, InterfaceC350000Dh5 callback) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = disposable;
        this.LIZIZ = callback;
        this.LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("updateSelectedShop", ProductPoiInfoHelper.INSTANCE.getJsEventSubscriber()), TuplesKt.to("updateSelectedCarModel", CarModelInfoHelper.INSTANCE.getJsEventSubscriber()), TuplesKt.to("CLIENT_SHOULD_UPDATE_RECOMMEND_SIZE", C349300Dfx.LIZ), TuplesKt.to("next_page_event", new C350010Dh6(new ALambdaS891S0100000_7(this, 460)).LIZ), TuplesKt.to("ecom.buynow.dismiss", new IECJsEventSubscriber() { // from class: X.0Dh3
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ.LIZIZ.LIZJ(params);
            }
        }), TuplesKt.to("ecom.buynow.show", new IECJsEventSubscriber() { // from class: X.0Dh4
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ.LIZIZ.LIZIZ(params);
            }
        })});
        this.LIZLLL = new SkuCommonOnceInTimeHelper(disposable, 200L);
    }
}
