package com.bytedance.android.shopping.abscontainer.commonbiz.module;

import X.AbstractC356710Dru;
import X.C02MT;
import X.C337620D5h;
import X.C354960Dp5;
import X.C354970Dp6;
import X.C355550Dq2;
import X.C355810DqS;
import X.C355940Dqf;
import X.C356100Dqv;
import X.C356150Dr0;
import X.C356320DrH;
import X.C356430DrS;
import X.C358600Dux;
import X.InterfaceC355000Dp9;
import X.InterfaceC355890Dqa;
import X.InterfaceC355900Dqb;
import X.InterfaceC356500DrZ;
import X.InterfaceC356900DsD;
import com.bytedance.android.shopping.abscontainer.arch.core.data.RefreshProtocolSource;
import com.bytedance.android.shopping.abscontainer.commonbiz.module.CoreFlowModule;
import com.bytedance.android.shopping.abscontainer.commonbiz.widget.error.ErrorButtonAction;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CoreFlowModule<STATE extends InterfaceC355890Dqa & InterfaceC355900Dqb & InterfaceC355000Dp9, PROPS extends C355810DqS> extends AbstractC356710Dru<STATE, PROPS> {
    public final String LIZIZ;
    public long LIZJ;
    public InterfaceC356500DrZ LIZLLL;

    @Override // X.AbstractC356710Dru
    public final String LJII() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC356710Dru
    public final void LIZIZ() {
        ((InterfaceC355890Dqa) this.LIZ.LIZ).LJIIL().LIZJ(new C354970Dp6(false, false, false, false, 14));
    }

    @Override // X.AbstractC356710Dru
    public final void LJIJ() {
        ((InterfaceC355890Dqa) this.LIZ.LIZ).LJIIL().LIZ(new InterfaceC356900DsD(this) { // from class: X.0Dq1
            public final /* synthetic */ CoreFlowModule<InterfaceC355890Dqa, C355810DqS> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC356900DsD
            public final void onChanged(Object obj) {
                C354970Dp6 c354970Dp6 = (C354970Dp6) obj;
                if (c354970Dp6 != null) {
                    this.LIZ.LIZ.LJ.LJ.LIZIZ(c354970Dp6);
                }
            }
        });
        ((InterfaceC355890Dqa) this.LIZ.LIZ).LIZIZ().LIZ(new InterfaceC356900DsD(this) { // from class: X.0Dq0
            public final /* synthetic */ CoreFlowModule<InterfaceC355890Dqa, C355810DqS> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC356900DsD
            public final void onChanged(Object obj) {
                C354960Dp5 c354960Dp5 = (C354960Dp5) obj;
                if (c354960Dp5 != null) {
                    this.LIZ.LIZ.LJ.LJFF.LIZLLL(c354960Dp5);
                }
            }
        });
        ((InterfaceC355890Dqa) this.LIZ.LIZ).LJIIL().LIZJ(new C354970Dp6(true, true, false, true));
    }

    public final void LJIJJLI() {
        ((InterfaceC355890Dqa) this.LIZ.LIZ).LJIIL().LIZJ(new C354970Dp6(true, true, false, false, 8));
        ((InterfaceC355890Dqa) this.LIZ.LIZ).LIZIZ().LIZJ(new C354960Dp5(126));
        this.LIZ.LIZLLL.LJ().refresh();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreFlowModule(C355550Dq2<STATE, PROPS> containerContext) {
        super(containerContext);
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZIZ = "CoreFlowModule";
    }

    @Override // X.AbstractC356710Dru
    public final void LIZLLL(C355940Dqf response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ((InterfaceC355890Dqa) this.LIZ.LIZ).LIZLLL(response);
        ((InterfaceC355890Dqa) this.LIZ.LIZ).LIZIZ().LIZJ(new C354960Dp5(126));
        ((InterfaceC355900Dqb) this.LIZ.LIZ).LJJIII(response);
        this.LIZ.LIZLLL.LIZJ().LJIIIIZZ(response.LIZ, RefreshProtocolSource.QUERY, new C356430DrS("biz_first_enter", response.LIZIZ));
    }

    @Override // X.AbstractC356710Dru
    public final void LJFF(C358600Dux model) {
        ArrayList arrayList;
        Object obj;
        Map map;
        List<C356320DrH> list;
        Intrinsics.checkNotNullParameter(model, "model");
        String str = model.LIZIZ;
        C356150Dr0 c356150Dr0LJIIJ = ((InterfaceC355900Dqb) this.LIZ.LIZ).LJIIJ();
        Integer num = null;
        if (c356150Dr0LJIIJ != null && (list = c356150Dr0LJIIJ.LIZIZ) != null) {
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (Intrinsics.areEqual(((C356320DrH) obj2).LIZIZ, str)) {
                    arrayList.add(obj2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            return;
        }
        String str2 = model.LIZJ;
        Object objLIZIZ = this.LIZ.LIZLLL.LIZJ().LIZIZ("delay_loading_map");
        if ((objLIZIZ instanceof Map) && (map = (Map) objLIZIZ) != null) {
            obj = map.get(str2);
        } else {
            obj = null;
        }
        if (obj instanceof Integer) {
            num = (Integer) obj;
        }
        int iLJI = C337620D5h.LJI(num);
        if (iLJI > 0) {
            ((InterfaceC355890Dqa) this.LIZ.LIZ).LJIIL().LIZJ(new C354970Dp6(true, false, false, true));
            InterfaceC356500DrZ interfaceC356500DrZ = this.LIZLLL;
            if (interfaceC356500DrZ != null) {
                interfaceC356500DrZ.cancel();
            }
            this.LIZLLL = this.LIZ.LIZLLL.LJI().LIZ(iLJI, new ALambdaS838S0100000_7((CoreFlowModule) this, 156));
            return;
        }
        ((InterfaceC355890Dqa) this.LIZ.LIZ).LJIIL().LIZJ(new C354970Dp6(true, false, true, true));
    }

    @Override // X.AbstractC356710Dru
    public final void LIZJ(C356100Dqv response) {
        Object obj;
        Map mapMapOf;
        String str;
        String str2;
        String str3;
        String str4;
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(response, "response");
        ((InterfaceC355890Dqa) this.LIZ.LIZ).LIZLLL(response);
        ((InterfaceC355890Dqa) this.LIZ.LIZ).LJIIL().LIZJ(new C354970Dp6(false, false, false, false, 14));
        C02MT c02mt = response.LIZ;
        String str5 = null;
        if (c02mt != null && (map = c02mt.LIZLLL) != null) {
            obj = ((LinkedHashMap) map).get("error_form");
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            mapMapOf = (Map) obj;
        } else {
            mapMapOf = null;
        }
        if (mapMapOf == null) {
            mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("icon", "https://p6-piu.byteimg.com/tos-cn-i-8jisjyls3a/c5f693c88544439089cde4031581841b~tplv-8jisjyls3a-image.image"), TuplesKt.to(MiPushMessage.KEY_TITLE, "网络异常"), TuplesKt.to(MiPushMessage.KEY_DESC, "请重新刷新页面"), TuplesKt.to("button_text", "刷新"), TuplesKt.to("button_action", ErrorButtonAction.REFRESH.getValue()), TuplesKt.to("debounce_time", 0));
        }
        Object obj2 = mapMapOf.get("icon");
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        Object obj3 = mapMapOf.get(MiPushMessage.KEY_TITLE);
        if (obj3 instanceof String) {
            str2 = (String) obj3;
        } else {
            str2 = null;
        }
        Object obj4 = mapMapOf.get(MiPushMessage.KEY_DESC);
        if (obj4 instanceof String) {
            str3 = (String) obj4;
        } else {
            str3 = null;
        }
        Object obj5 = mapMapOf.get("button_text");
        if (obj5 instanceof String) {
            str4 = (String) obj5;
        } else {
            str4 = null;
        }
        Object obj6 = mapMapOf.get("button_action");
        if (obj6 instanceof String) {
            str5 = (String) obj6;
        }
        ((InterfaceC355890Dqa) this.LIZ.LIZ).LIZIZ().LIZJ(new C354960Dp5(str, str2, str3, str4, str5, true, true));
        this.LIZ.LJ.LJFF.LIZJ(new ALambdaS532S0200000_7(this, mapMapOf, (Map<String, ? extends Object>) 32));
        this.LIZ.LJ.LJFF.LIZIZ(new ALambdaS838S0100000_7((CoreFlowModule) this, 155));
    }

    @Override // X.AbstractC356710Dru
    public final void LJI(C358600Dux model, C355940Dqf response) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(response, "response");
        InterfaceC356500DrZ interfaceC356500DrZ = this.LIZLLL;
        if (interfaceC356500DrZ != null) {
            interfaceC356500DrZ.cancel();
        }
    }

    @Override // X.AbstractC356710Dru
    public final void LJ(C358600Dux model, C356100Dqv response) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(response, "response");
        InterfaceC356500DrZ interfaceC356500DrZ = this.LIZLLL;
        if (interfaceC356500DrZ != null) {
            interfaceC356500DrZ.cancel();
        }
        ((InterfaceC355890Dqa) this.LIZ.LIZ).LJIIL().LIZJ(new C354970Dp6(false, false, false, false, 14));
    }
}
