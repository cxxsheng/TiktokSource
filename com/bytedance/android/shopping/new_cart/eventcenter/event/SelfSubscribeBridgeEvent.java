package com.bytedance.android.shopping.new_cart.eventcenter.event;

import X.C0E62;
import X.C0E64;
import X.C0E66;
import X.C0E67;
import X.C360930Dyi;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.shopping.new_cart.eventcenter.event.SelfSubscribeBridgeEvent;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SelfSubscribeBridgeEvent extends C0E64 {
    public final C360930Dyi LIZ;
    public final Lazy LIZIZ;

    public SelfSubscribeBridgeEvent(C360930Dyi objectContainer) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZ = objectContainer;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 718));
    }

    @Override // X.C0E64
    public final C0E66 LIZJ(final C0E62 input) {
        Object obj;
        final String str;
        final String str2;
        Intrinsics.checkNotNullParameter(input, "input");
        Map<String, Object> mapLJJII = input.LJJII();
        if (mapLJJII != null) {
            obj = mapLJJII.get("bridge_event_name");
        } else {
            obj = null;
        }
        if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
            Object obj2 = mapLJJII.get("yata_event_name");
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            } else {
                str2 = null;
            }
            if (!this.LIZ.LIZIZ.LJIIIZ.containsKey(str)) {
                IECJsEventSubscriber iECJsEventSubscriber = new IECJsEventSubscriber() { // from class: X.0Duk
                    @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
                    public void onReceiveJsEvent(final JSONObject params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        YaTaInstance yaTaInstanceInvoke = this.LIZ.LIZ.LIZIZ.LIZ.invoke();
                        SelfSubscribeBridgeEvent selfSubscribeBridgeEvent = this.LIZ;
                        String str3 = str;
                        final C0E62 c0e62 = input;
                        final String str4 = str2;
                        final YaTaInstance yaTaInstance = yaTaInstanceInvoke;
                        C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                        C360400Dxr.LIZJ((CartViewModel) selfSubscribeBridgeEvent.LIZIZ.getValue(), String.valueOf(str3), new Runnable() { // from class: X.0Dul
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                AbsYataEventCenter absYataEventCenterLJIIJJI = yaTaInstance.LJIIJJI();
                                C0E63 c0e63 = C0E62.LIZIZ;
                                YaTaInstance yaTaInstance2 = yaTaInstance;
                                String strLJIJJ = c0e62.LJIJJ();
                                String str5 = str4;
                                Map<String, ? extends Object> mapLJFF = StringExtensionsKt.LJFF(params);
                                String str6 = str4;
                                if (str6 == null) {
                                    str6 = "yata_event_name";
                                }
                                absYataEventCenterLJIIJJI.LJII(c0e63.LIZ(yaTaInstance2, null, strLJIJJ, str5, mapLJFF, str6));
                            }
                        }, null);
                    }
                };
                ECLiveHybridUtil.registerJsEventSubscriber(str, iECJsEventSubscriber);
                this.LIZ.LIZIZ.LJIIIZ.put(str, iECJsEventSubscriber);
                return C0E67.LIZJ(false, null, null, 7);
            }
            return C0E67.LIZ(false, false, "bridge_event_name already subscribed", null, null, 57);
        }
        return C0E67.LIZ(false, false, "Empty bridge_event_name", null, null, 57);
    }
}
