package com.ss.android.ugc.gamora.recorder.bottom.root;

import X.C0R57;
import X.C680160QfL;
import X.C680170QfM;
import X.C686210Qp6;
import X.C686240Qp9;
import X.C692300Qyv;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC686150Qp0;
import X.InterfaceC686230Qp8;
import X.InterfaceC689590QuY;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.gamora.recorder.bottom.StoryBaseRecordBottomTabComponent;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public class RecordBottomRootComponent extends LogicComponent<InterfaceC689590QuY> implements InterfaceC689590QuY, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final RecordBottomRootComponent b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C694510R5y<C686210Qp6> e;
    public final C694510R5y<C686210Qp6> f;

    @Override // X.InterfaceC689590QuY
    public final C694510R5y R0() {
        return this.f;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC689590QuY
    public final C694510R5y<C686210Qp6> gl() {
        return this.e;
    }

    private final InterfaceC686230Qp8 s0() {
        return (InterfaceC686230Qp8) this.c.getValue(this, g[0]);
    }

    @Override // X.InterfaceC689590QuY
    public final String P1() {
        String strP1;
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 == null || (strP1 = interfaceC686230Qp8S0.P1()) == null) {
            return "";
        }
        return strP1;
    }

    @Override // X.InterfaceC689590QuY
    public final boolean Qg() {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            return interfaceC686230Qp8S0.Qg();
        }
        return false;
    }

    @Override // X.InterfaceC689590QuY
    public final C692300Qyv<Integer> Tp() {
        StoryBaseRecordBottomTabComponent storyBaseRecordBottomTabComponent;
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (!(interfaceC686230Qp8S0 instanceof StoryBaseRecordBottomTabComponent) || (storyBaseRecordBottomTabComponent = (StoryBaseRecordBottomTabComponent) interfaceC686230Qp8S0) == null) {
            return null;
        }
        return storyBaseRecordBottomTabComponent.z;
    }

    @Override // X.InterfaceC689590QuY
    public final boolean c5() {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            return interfaceC686230Qp8S0.c5();
        }
        return false;
    }

    @Override // X.InterfaceC689590QuY
    public final boolean ck() {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            return C686240Qp9.LIZJ(interfaceC686230Qp8S0);
        }
        return false;
    }

    @Override // X.InterfaceC689590QuY
    public final boolean l11() {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            return C686240Qp9.LIZ(interfaceC686230Qp8S0);
        }
        return false;
    }

    @Override // X.InterfaceC689590QuY
    public final boolean l91() {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            return C686240Qp9.LJ(interfaceC686230Qp8S0);
        }
        return false;
    }

    @Override // X.InterfaceC689590QuY
    public final String t8() {
        String strT8;
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 == null || (strT8 = interfaceC686230Qp8S0.t8()) == null) {
            return "";
        }
        return strT8;
    }

    @Override // X.InterfaceC689590QuY
    public final int xg() {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            return interfaceC686230Qp8S0.xg();
        }
        return 0;
    }

    @Override // X.InterfaceC689590QuY
    public final void LLILZLL() {
        InterfaceC686150Qp0 interfaceC686150Qp0 = (InterfaceC686150Qp0) this.d.getValue(this, g[1]);
        if (interfaceC686150Qp0 != null) {
            interfaceC686150Qp0.LLILZLL();
        }
    }

    @Override // X.InterfaceC689590QuY
    public final boolean S91() {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            String strP1 = interfaceC686230Qp8S0.P1();
            FamiliarRecordPageUtil.LIZJ.getClass();
            return TextUtils.equals(strP1, FamiliarRecordPageUtil.LJIILL);
        }
        return false;
    }

    @Override // X.InterfaceC689590QuY
    public final boolean bu() {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 == null || !C686240Qp9.LIZJ(interfaceC686230Qp8S0)) {
            return false;
        }
        FamiliarRecordPageUtil.LIZJ.getClass();
        if (!Intrinsics.areEqual(FamiliarRecordPageUtil.LJFF, interfaceC686230Qp8S0.t8())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC689590QuY
    public final boolean gy() {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 == null || !C686240Qp9.LIZJ(interfaceC686230Qp8S0)) {
            return false;
        }
        FamiliarRecordPageUtil.LIZJ.getClass();
        if (!Intrinsics.areEqual(FamiliarRecordPageUtil.LJI, interfaceC686230Qp8S0.t8())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC689590QuY
    public final boolean mH() {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 == null || !C686240Qp9.LIZJ(interfaceC686230Qp8S0)) {
            return false;
        }
        FamiliarRecordPageUtil.LIZJ.getClass();
        if (!Intrinsics.areEqual(FamiliarRecordPageUtil.LJ, interfaceC686230Qp8S0.t8())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC689590QuY
    public final boolean p70() {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            String strP1 = interfaceC686230Qp8S0.P1();
            if (C686240Qp9.LIZJ(interfaceC686230Qp8S0)) {
                strP1 = interfaceC686230Qp8S0.t8();
            }
            return !FamiliarRecordPageUtil.LJIIL(strP1);
        }
        return false;
    }

    @Override // X.InterfaceC689590QuY
    public final boolean uQ() {
        InterfaceC686150Qp0 interfaceC686150Qp0 = (InterfaceC686150Qp0) this.d.getValue(this, g[1]);
        if (interfaceC686150Qp0 != null) {
            return interfaceC686150Qp0.SC0();
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordBottomRootComponent.class, "bottomTabApiComponent", "getBottomTabApiComponent()Lcom/ss/android/ugc/gamora/recorder/bottom/BottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordBottomRootComponent.class, "splitShootApiComponent", "getSplitShootApiComponent()Lcom/ss/android/ugc/aweme/story/splitshoot/SplitShootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC689590QuY
    public final boolean ob() {
        InterfaceC686230Qp8 interfaceC686230Qp8S0;
        InterfaceC686230Qp8 interfaceC686230Qp8S02 = s0();
        if (interfaceC686230Qp8S02 != null) {
            String strP1 = interfaceC686230Qp8S02.P1();
            if (C686240Qp9.LIZJ(interfaceC686230Qp8S02)) {
                strP1 = interfaceC686230Qp8S02.t8();
            }
            if ((!FamiliarRecordPageUtil.LJIIL(strP1)) && (interfaceC686230Qp8S0 = s0()) != null) {
                String strP12 = interfaceC686230Qp8S0.P1();
                FamiliarRecordPageUtil.LIZJ.getClass();
                if (!TextUtils.equals(strP12, FamiliarRecordPageUtil.LJIILL)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InterfaceC686150Qp0.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC686150Qp0.class, new ALambdaS900S0100000_16(this, 1238));
        }
        if (this.a.LIZLLL(InterfaceC686230Qp8.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC686230Qp8.class, new ALambdaS900S0100000_16(this, 1239));
        }
    }

    @Override // X.InterfaceC689590QuY
    public final void LJJIIJ(boolean z) {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            interfaceC686230Qp8S0.LJJIIJ(z);
        }
    }

    @Override // X.InterfaceC689590QuY
    public final void LJJJLIIL(boolean z) {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            interfaceC686230Qp8S0.LJJJLIIL(z);
        }
    }

    @Override // X.InterfaceC689590QuY
    public final void LLLLILI(int i) {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            interfaceC686230Qp8S0.LLLLILI(i);
        }
    }

    @Override // X.InterfaceC689590QuY
    public final void LLZZZIL(C0R57 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            interfaceC686230Qp8S0.LLZZZIL(event);
        }
    }

    @Override // X.InterfaceC689590QuY
    public final void Q6(boolean z) {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            interfaceC686230Qp8S0.Q6(z);
        }
    }

    @Override // X.InterfaceC689590QuY
    public final void Z4(Object tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            interfaceC686230Qp8S0.Z4(tag);
        }
    }

    @Override // X.InterfaceC689590QuY
    public final void k7(boolean z) {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            interfaceC686230Qp8S0.k7(z);
        }
    }

    @Override // X.InterfaceC689590QuY
    public final void n7(boolean z) {
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            interfaceC686230Qp8S0.n7(z);
        }
    }

    @Override // X.InterfaceC689590QuY
    public final View f5(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            return interfaceC686230Qp8S0.f5(tag);
        }
        return null;
    }

    @Override // X.InterfaceC689590QuY
    public final void ke(boolean z) {
        InterfaceC686150Qp0 interfaceC686150Qp0 = (InterfaceC686150Qp0) this.d.getValue(this, g[1]);
        if (interfaceC686150Qp0 != null) {
            interfaceC686150Qp0.ke(z);
        }
    }

    public RecordBottomRootComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC686230Qp8.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC686150Qp0.class);
        this.e = new C694510R5y<>();
        this.f = new C694510R5y<>();
    }

    @Override // X.InterfaceC689590QuY
    public final boolean oK(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 == null) {
            return false;
        }
        String strP1 = interfaceC686230Qp8S0.P1();
        FamiliarRecordPageUtil.LIZJ.getClass();
        if (!TextUtils.equals(strP1, FamiliarRecordPageUtil.LJIIJ) && !C686240Qp9.LIZ(interfaceC686230Qp8S0)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC689590QuY
    public final void E6(int i, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        InterfaceC686230Qp8 interfaceC686230Qp8S0 = s0();
        if (interfaceC686230Qp8S0 != null) {
            interfaceC686230Qp8S0.E6(i, tag);
        }
    }
}
