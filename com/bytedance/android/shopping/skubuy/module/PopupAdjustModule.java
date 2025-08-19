package com.bytedance.android.shopping.skubuy.module;

import X.AbstractC356380DrN;
import X.AbstractC356710Dru;
import X.C355550Dq2;
import X.C355770DqO;
import X.C355810DqS;
import X.C356120Dqx;
import X.C356480DrX;
import X.C357840Dtj;
import X.InterfaceC354600DoV;
import X.InterfaceC355370Dpk;
import X.InterfaceC356060Dqr;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.PopupCode;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.WidgetName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PopupAdjustModule<STATE extends InterfaceC356060Dqr, PROPS extends C355810DqS> extends AbstractC356710Dru<STATE, PROPS> {
    public final String LIZIZ;

    @Override // X.AbstractC356710Dru
    public final String LJII() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopupAdjustModule(C355550Dq2<STATE, PROPS> containerContext) {
        super(containerContext);
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZIZ = "PopupAdjustModule";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC356710Dru
    public final void LJIILL(InterfaceC354600DoV interfaceC354600DoV, Map<String, ? extends View> containerMap) {
        Object obj;
        Map<String, Object> mapLIZIZ;
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        View view = null;
        if (interfaceC354600DoV != null && (mapLIZIZ = interfaceC354600DoV.LIZIZ()) != null) {
            obj = mapLIZIZ.get("popup_code");
        } else {
            obj = null;
        }
        if ((obj instanceof String) && obj != null) {
            Map<String, RecyclerView> popup = ((InterfaceC356060Dqr) this.LIZ.LIZ).getPopup();
            View view2 = containerMap.get("body");
            if (view2 instanceof RecyclerView) {
                view = view2;
            }
            popup.put(obj, view);
        }
    }

    @Override // X.AbstractC356710Dru
    public final void LJIILIIL(InterfaceC354600DoV interfaceC354600DoV, Map<String, ? extends View> containerMap) {
        C355770DqO c355770DqO;
        Map<String, Object> mapLIZIZ;
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        Object obj = null;
        if (interfaceC354600DoV != null && (mapLIZIZ = interfaceC354600DoV.LIZIZ()) != null) {
            obj = mapLIZIZ.get("popup_code");
        }
        if ((obj instanceof String) && obj != null) {
            ((InterfaceC356060Dqr) this.LIZ.LIZ).getPopup().remove(obj);
            if (((InterfaceC356060Dqr) this.LIZ.LIZ).getPopup().isEmpty()) {
                AbstractC356380DrN abstractC356380DrN = this.LIZ.LJ.LJI.get(WidgetName.POPUP.getValue());
                if ((abstractC356380DrN instanceof C355770DqO) && (c355770DqO = (C355770DqO) abstractC356380DrN) != null) {
                    c355770DqO.LIZIZ(new C356480DrX(false));
                }
            }
        }
    }

    @Override // X.AbstractC356710Dru
    public final void LJIILJJIL(InterfaceC354600DoV renderObject, Map<String, ? extends View> containerMap) {
        Object obj;
        Object obj2;
        Map map;
        String str;
        Map map2;
        List<InterfaceC354600DoV> nodeListFilterFields;
        String str2;
        Map map3;
        Intrinsics.checkNotNullParameter(renderObject, "renderObject");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
        Map<String, Object> mapLIZIZ = renderObject.LIZIZ();
        Map<String, ? extends Object> map4 = null;
        if (mapLIZIZ != null) {
            obj = mapLIZIZ.get("popup_code");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            obj = null;
        }
        if (obj == null) {
            obj = "";
        }
        Object objLIZIZ = this.LIZ.LIZLLL.LIZJ().LIZIZ("popup_mask_click_events");
        if ((objLIZIZ instanceof Map) && (map3 = (Map) objLIZIZ) != null) {
            obj2 = map3.get(obj);
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof Map) && (map = (Map) obj2) != null) {
            Object obj3 = map.get("trigger_type");
            if (obj3 instanceof String) {
                str = (String) obj3;
            } else {
                str = null;
            }
            Object obj4 = map.get("match_vo");
            if (obj4 instanceof Map) {
                map2 = (Map) obj4;
            } else {
                map2 = null;
            }
            Object obj5 = map.get(MiPushMessage.KEY_EXTRA);
            if (obj5 instanceof Map) {
                map4 = (Map) obj5;
            }
            if (map2 != null && (nodeListFilterFields = this.LIZ.LIZLLL.LIZJ().getNodeListFilterFields(new ALambdaS891S0100000_7(map2, (Map<String, ?>) 483))) != null) {
                for (InterfaceC354600DoV interfaceC354600DoV : nodeListFilterFields) {
                    InterfaceC355370Dpk interfaceC355370DpkLIZJ = this.LIZ.LIZLLL.LIZJ();
                    String strLIZ = interfaceC354600DoV.LIZ();
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    interfaceC355370DpkLIZJ.LJII(null, strLIZ, str2, map4, "popup_mask_click");
                }
            }
        }
    }

    @Override // X.AbstractC356710Dru
    public final void LJIILLIIL(InterfaceC354600DoV interfaceC354600DoV, IPopupConfig config) {
        Object obj;
        C355770DqO c355770DqO;
        C356120Dqx c356120Dqx;
        int iLIZIZ;
        Map<String, Object> mapLIZIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        if (interfaceC354600DoV != null && (mapLIZIZ = interfaceC354600DoV.LIZIZ()) != null) {
            obj = mapLIZIZ.get("popup_code");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, PopupCode.PRICE_DETAIL_CARD.getCode())) {
            AbstractC356380DrN abstractC356380DrN = this.LIZ.LJ.LJI.get(WidgetName.FOOTER.getValue());
            if (abstractC356380DrN instanceof C356120Dqx) {
                c356120Dqx = (C356120Dqx) abstractC356380DrN;
            } else {
                c356120Dqx = null;
            }
            if (c356120Dqx != null) {
                InterfaceC355370Dpk yataAbility = this.LIZ.LIZLLL.LIZJ();
                Intrinsics.checkNotNullParameter(yataAbility, "yataAbility");
                View childAt = c356120Dqx.LIZJ.getChildAt(r1.getChildCount() - 1);
                if (childAt != null) {
                    iLIZIZ = childAt.getMeasuredHeight();
                } else {
                    iLIZIZ = C357840Dtj.LIZIZ(64);
                }
            } else {
                iLIZIZ = C357840Dtj.LIZIZ(64);
            }
            this.LIZ.LIZLLL.LIZJ().LJI(config, iLIZIZ);
        }
        AbstractC356380DrN abstractC356380DrN2 = this.LIZ.LJ.LJI.get(WidgetName.POPUP.getValue());
        if ((abstractC356380DrN2 instanceof C355770DqO) && (c355770DqO = (C355770DqO) abstractC356380DrN2) != null) {
            c355770DqO.LIZIZ(new C356480DrX(true));
        }
    }
}
