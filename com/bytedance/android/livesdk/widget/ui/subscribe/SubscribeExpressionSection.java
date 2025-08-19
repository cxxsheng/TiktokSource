package com.bytedance.android.livesdk.widget.ui.subscribe;

import X.C1576560r1H;
import X.C1576820r1h;
import X.C1576910r1q;
import X.C1584160rDX;
import X.C1635900sYz;
import X.C274780Aj3;
import X.C289910BHu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1576830r1i;
import X.InterfaceC1584170rDY;
import X.InterfaceC1702306eo;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.profit.vip.IEmoji;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.model.ExpressionSection;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SubscribeExpressionSection extends ExpressionSection {
    public final String LIZJ;
    public final boolean LIZLLL = true;
    public Disposable LJ;

    @Override // com.bytedance.android.livesdk.model.ExpressionSection
    public final int LIZIZ() {
        return R.drawable.__res_0x7f086bc2;
    }

    @Override // com.bytedance.android.livesdk.model.ExpressionSection
    public final /* bridge */ /* synthetic */ CharSequence LIZJ() {
        return "会员表情";
    }

    @Override // com.bytedance.android.livesdk.model.ExpressionSection
    public final boolean LIZ() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.livesdk.model.ExpressionSection
    public final void LIZLLL() {
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJ = null;
    }

    public SubscribeExpressionSection(String str) {
        this.LIZJ = str;
    }

    @Override // com.bytedance.android.livesdk.model.ExpressionSection
    public final void LJ(ExpressionSection.EnterType type) {
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQH0;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQH02;
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == ExpressionSection.EnterType.CLICK) {
            C1576560r1H.LIZIZ(2, false);
        }
        LJFF(false);
        PluginProperty<Integer> pluginProperty = InterfaceC1584170rDY.LJIL;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, 3);
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI = C1635900sYz.LJIIJJI();
        if (interfaceC1576830r1iLJIIJJI != null) {
            interfaceC1576830r1iLJIIJJI.lf0("emoji");
        }
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI2 = C1635900sYz.LJIIJJI();
        if (interfaceC1576830r1iLJIIJJI2 != null && (interfaceC1162204ZtQH02 = interfaceC1576830r1iLJIIJJI2.QH0()) != null && interfaceC1162204ZtQH02.getValue().booleanValue()) {
            LJI(type);
            return;
        }
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI3 = C1635900sYz.LJIIJJI();
        if (interfaceC1576830r1iLJIIJJI3 != null && (interfaceC1162204ZtQH0 = interfaceC1576830r1iLJIIJJI3.QH0()) != null && (observableOnValueChanged = interfaceC1162204ZtQH0.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 979), 430));
        } else {
            disposableSubscribe = null;
        }
        this.LJ = disposableSubscribe;
    }

    public final void LJI(ExpressionSection.EnterType type) {
        C1576910r1q c1576910r1qXl;
        List<IEmoji> arrayList;
        boolean z;
        String str;
        String str2;
        boolean zBooleanValue;
        Object obj;
        Object obj2;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ0;
        C1584160rDX value;
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI = C1635900sYz.LJIIJJI();
        if (interfaceC1576830r1iLJIIJJI != null) {
            c1576910r1qXl = interfaceC1576830r1iLJIIJJI.Xl();
        } else {
            c1576910r1qXl = null;
        }
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI2 = C1635900sYz.LJIIJJI();
        if (interfaceC1576830r1iLJIIJJI2 == null || (interfaceC1162204ZtSQ0 = interfaceC1576830r1iLJIIJJI2.sQ0()) == null || (value = interfaceC1162204ZtSQ0.getValue()) == null || (arrayList = value.LIZ) == null) {
            arrayList = new ArrayList();
        }
        if (c1576910r1qXl != null) {
            z = false;
            for (IEmoji iEmoji : arrayList) {
                if (iEmoji.isNew()) {
                    c1576910r1qXl.LIZ.add(Long.valueOf(iEmoji.getId()));
                    z = true;
                }
            }
            InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI3 = C1635900sYz.LJIIJJI();
            if (interfaceC1576830r1iLJIIJJI3 != null) {
                interfaceC1576830r1iLJIIJJI3.DP0(c1576910r1qXl);
            }
        } else {
            z = false;
        }
        String str3 = this.LIZJ;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("livevip_status", C1576560r1H.LIZ());
        int i = C1576820r1h.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "draw";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "click";
        }
        pairArr[1] = TuplesKt.to("enter_type", str);
        if (InterfaceC1584170rDY.LJIJI.LIZ().booleanValue()) {
            str2 = "vip_page";
        } else {
            str2 = UGCMonitor.EVENT_COMMENT;
        }
        pairArr[2] = TuplesKt.to("request_page", str2);
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI4 = C1635900sYz.LJIIJJI();
        if (interfaceC1576830r1iLJIIJJI4 != null && (interfaceC1702306eoIsAnchor = interfaceC1576830r1iLJIIJJI4.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        String str4 = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("is_anchor", obj);
        if (!z) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[4] = TuplesKt.to("have_new", obj2);
        if (!Intrinsics.areEqual(str3, "emoji_detail_page")) {
            str4 = "0";
        }
        pairArr[5] = TuplesKt.to("is_from_screen_chat", str4);
        MiddlewareLiveLogger.inst().sendLog("livesdk_livevip_emoji_panel_show", MapsKt__MapsKt.mapOf(pairArr), IRoom.class, C274780Aj3.class);
    }
}
