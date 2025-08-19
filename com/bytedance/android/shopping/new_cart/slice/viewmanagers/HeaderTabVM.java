package com.bytedance.android.shopping.new_cart.slice.viewmanagers;

import X.C1885230z38;
import X.C357620DtN;
import X.C358800DvH;
import X.C358830DvK;
import X.C360400Dxr;
import X.C360930Dyi;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.shopping.new_cart.container.CartSliceCustomWidgetAdapterComponent;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HeaderTabVM extends BaseSlcViewManager<C358800DvH> {
    public final SlcTemplateContext H4;
    public final Function0<CartSliceCustomWidgetAdapterComponent> I4;
    public final Lazy J4;
    public final Lazy K4;
    public final Lazy L4;

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final C1885230z38 LIZIZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getView().dispatchHoverEvent(event)) {
            return new C1885230z38(this, true);
        }
        return null;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final View onCreateView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C358800DvH(context, this.H4, (C360930Dyi) this.J4.getValue(), (C357620DtN) this.L4.getValue());
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> props) {
        String str;
        List<Map> list;
        Intrinsics.checkNotNullParameter(props, "props");
        ArrayList arrayList = new ArrayList();
        Object obj = props.get("tab_list");
        String str2 = null;
        if (obj != null && (obj instanceof List) && (list = (List) obj) != null) {
            for (Map map : list) {
                C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                CartViewModel cartViewModel = (CartViewModel) this.K4.getValue();
                if (map != null && !map.isEmpty()) {
                    try {
                        Object objFromJson = GsonUtil.fromJson(ECHybridGsonUtilKt.toJSONString(map), (Class<Object>) C358830DvK.class);
                        if (objFromJson != null) {
                            arrayList.add(objFromJson);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.new7.ut.car15", "gobfma", "java/lang/Throwable", ProfileManager.VERSION);
                        if (cartViewModel != null) {
                            C360400Dxr c360400Dxr2 = C360400Dxr.LIZ;
                            C360400Dxr.LJI(cartViewModel, "getObjectFromMap", th.getMessage(), MapsKt__MapsKt.emptyMap());
                        }
                    }
                }
            }
        }
        Object obj2 = props.get("tab_color");
        if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
            str = "#FF3344";
        }
        C358800DvH view = getView();
        Object obj3 = props.get("selected_tab_type");
        if (obj3 instanceof String) {
            str2 = (String) obj3;
        }
        view.LIZJ(str2, str, arrayList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderTabVM(SlcTemplateContext slcTemplateContext, Function0<CartSliceCustomWidgetAdapterComponent> provider) {
        super(slcTemplateContext);
        Intrinsics.checkNotNullParameter(slcTemplateContext, "slcTemplateContext");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.H4 = slcTemplateContext;
        this.I4 = provider;
        this.J4 = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 725));
        this.K4 = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 724));
        this.L4 = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 723));
    }
}
