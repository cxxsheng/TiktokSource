package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.channel.snackbar;

import X.C0ME3;
import X.C1009500cGf;
import X.C1013230cMg;
import X.C1B76;
import X.C1B77;
import X.C1B8J;
import X.C1FRN;
import X.C1FRO;
import X.C1FRP;
import X.InterfaceC1009050cFw;
import X.InterfaceC1013930cNo;
import X.InterfaceC2208541BPd;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason;
import com.ss.android.ugc.aweme.homepage.edit.model.PinTopTriggerType;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLTopTabPinExp;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.channel.snackbar.conditions.ChannelVisibleCondition;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.channel.snackbar.conditions.PlayTimeCondition;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.channel.snackbar.conditions.SessionStayTimeCondition;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes47.dex */
public final class MLTopTabPinComponent extends C1B8J implements C1FRN {
    public boolean e;
    public final String g;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(384));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(383));
    public final C1009500cGf d = new InterfaceC1013930cNo() { // from class: X.0cGf
        @Override // X.InterfaceC1013930cNo
        public final String LIZ() {
            return "homepage_mediumvideo";
        }

        {
            MLTopTabPinExp.LIZ.getClass();
            MLTopTabPinExp mLTopTabPinExp = MLTopTabPinExp.LIZ;
        }

        @Override // X.InterfaceC1013930cNo
        public final void LIZJ(String componentId) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
        }

        @Override // X.InterfaceC1013930cNo
        public final void LIZLLL(String componentId) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
        }

        @Override // X.InterfaceC1013930cNo
        public final void LJII(String componentId) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
        }

        @Override // X.InterfaceC1013930cNo
        public final void LJ(String componentId, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
        }

        @Override // X.InterfaceC1013930cNo
        public final void LIZIZ(String componentId, PinTopDismissReason dismissReason, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
        }

        @Override // X.InterfaceC1013930cNo
        public final void LJI(String str, AbstractC2210941BYj abstractC2210941BYj, Map<String, ? extends Object> map, Function3<? super Boolean, ? super AbstractC2210941BYj, ? super Function1<? super Boolean, Unit>, Unit> function3) {
            C1009510cGg.LIZ(str, abstractC2210941BYj, function3);
        }

        @Override // X.InterfaceC1013930cNo
        public final void LJFF(String componentId, AbstractC2210941BYj style, PinTopTriggerType triggerType, Function1 isIntercept) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(triggerType, "triggerType");
            Intrinsics.checkNotNullParameter(isIntercept, "isIntercept");
            MLTopTabPinExp.LIZ.getClass();
            if (MLTopTabPinExp.LJFF && triggerType == PinTopTriggerType.COMMON) {
                isIntercept.invoke(Boolean.TRUE);
            } else {
                isIntercept.invoke(Boolean.FALSE);
            }
        }
    };
    public final long f = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;

    public final Set<C1FRO> LJJIIJZLJL() {
        return (Set) this.c.getValue();
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
        if (pinTopAbility != null) {
            pinTopAbility.bp(this.d);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0cGf] */
    public MLTopTabPinComponent() {
        String str;
        MLTopTabPinExp.LIZ.getClass();
        int iLIZ = MLTopTabPinExp.LIZ();
        if (iLIZ == MLTopTabPinExp.LIZIZ) {
            str = "300s_playtime";
        } else if (iLIZ == MLTopTabPinExp.LIZJ) {
            str = "300s_action";
        } else if (iLIZ == MLTopTabPinExp.LIZLLL) {
            str = "frequent";
        } else {
            str = "error exp value";
        }
        this.g = str;
    }

    @Override // X.C1FRN
    public final void LJIIL(C1FRO condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        getClass();
        LJJIIJZLJL().add(condition);
        ((Set) this.b.getValue()).remove(condition);
    }

    @Override // X.C1FRN
    public final void LIZLLL(C1FRO condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        ((Set) this.b.getValue()).add(condition);
        LJJIIJZLJL().remove(condition);
        if (LJJIIJZLJL().isEmpty() && !this.e) {
            this.e = true;
            getClass();
            InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
            if (pinTopAbility != null) {
                pinTopAbility.Mo0(new C1013230cMg("mediumvideo_common_pin_top_complex_snackbar", "homepage_mediumvideo", new InterfaceC2208541BPd() { // from class: X.1FRU
                    @Override // X.InterfaceC2208541BPd
                    public final void LJ(PinTopFailedReason reason, String str) {
                        Intrinsics.checkNotNullParameter(reason, "reason");
                    }

                    @Override // X.InterfaceC2208541BPd
                    public final void onSuccess() {
                    }
                }, null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("trigger_type", this.g)), null, 40));
            }
        }
    }

    @Override // X.C1B8J
    public final void LJIJJLI(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
        if (pinTopAbility != null) {
            pinTopAbility.ys0(this.d);
        }
        MLTopTabPinExp.LIZ.getClass();
        if (!MLTopTabPinExp.LJFF) {
            return;
        }
        LJJIIJZLJL().add(new ChannelVisibleCondition(this));
        if (MLTopTabPinExp.LJI) {
            LJJIIJZLJL().add(new PlayTimeCondition(this.f, this));
        } else if (MLTopTabPinExp.LJII) {
            LJJIIJZLJL().add(new PlayTimeCondition(this.f, this));
            Set<C1FRO> setLJJIIJZLJL = LJJIIJZLJL();
            C1FRP c1frp = new C1FRP(this);
            AFLambdaS410S0000000_50 block = AFLambdaS410S0000000_50.get$arr$(75);
            Intrinsics.checkNotNullParameter(block, "block");
            c1frp.b = (List) block.invoke(c1frp);
            setLJJIIJZLJL.add(c1frp);
        } else if (MLTopTabPinExp.LJIIIIZZ) {
            LJJIIJZLJL().add(new SessionStayTimeCondition(this));
            LJJIIJZLJL().add(new PlayTimeCondition(15000L, this));
        }
        Iterator<T> it = LJJIIJZLJL().iterator();
        while (it.hasNext()) {
            ((C1FRO) it.next()).LJ(LJIILIIL());
        }
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1B76.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS934S0100000_50(this, 173));
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C1B77.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS934S0100000_50(this, 174));
    }
}
