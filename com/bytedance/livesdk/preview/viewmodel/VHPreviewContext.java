package com.bytedance.livesdk.preview.viewmodel;

import X.C1606420rnR;
import X.C1606450rnU;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC920150ZwY;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.ConstantKt;
import com.bytedance.livesdk.preview.merge.MergeDataContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes16.dex */
public class VHPreviewContext extends MergeDataContext {
    public static final /* synthetic */ KProperty<Object>[] H1;
    public int A;
    public boolean B;
    public final C951570alE C = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE C1;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public Room G;
    public String H;
    public int H0;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public String f7902J;
    public Long K;
    public Long L;
    public boolean L0;
    public Long M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final C951570alE f7903O;
    public final C951570alE P;
    public boolean P0;
    public final C951570alE Q;
    public boolean R;
    public final C951570alE S;
    public long T;
    public long U;
    public long V;
    public final C951570alE V0;
    public Function0<Unit> W;

    /* renamed from: X, reason: collision with root package name */
    public final TransmitHandler f7904X;

    /* renamed from: Y, reason: collision with root package name */
    public String f7905Y;
    public InterfaceC920150ZwY Z;
    public boolean b1;
    public final C951570alE g1;
    public String p1;
    public String u1;
    public String v1;
    public PreviewViewHolderType x1;
    public boolean y1;
    public Fragment z;

    public final Fragment jl1() {
        return this.z;
    }

    public final long kl1() {
        return this.U;
    }

    public final long ll1() {
        return this.T;
    }

    public final long ml1() {
        return this.V;
    }

    public final String ol1() {
        return this.u1;
    }

    public final String pl1() {
        return this.p1;
    }

    public final boolean rl1() {
        return this.P0;
    }

    public final boolean sl1() {
        return this.L0;
    }

    public final InterfaceC1162204Zt<Integer> hl1() {
        return (InterfaceC1162204Zt) this.C1.LIZ(this, H1[7]);
    }

    public final InterfaceC1616790s4A<Unit> il1() {
        return (InterfaceC1616790s4A) this.C.LIZ(this, H1[0]);
    }

    public final InterfaceC1162204Zt<Boolean> nl1() {
        return (InterfaceC1162204Zt) this.Q.LIZ(this, H1[3]);
    }

    public final InterfaceC1162204Zt<Boolean> ql1() {
        return (InterfaceC1162204Zt) this.f7903O.LIZ(this, H1[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(VHPreviewContext.class, "doAdapterEvent", "getDoAdapterEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(VHPreviewContext.class, "isAlive", "isAlive()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(VHPreviewContext.class, "hasFilterReason", "getHasFilterReason()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(VHPreviewContext.class, "micRoomChange", "getMicRoomChange()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(VHPreviewContext.class, "pluginInstallSuccess", "getPluginInstallSuccess()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(VHPreviewContext.class, "pkStatusChange", "getPkStatusChange()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(VHPreviewContext.class, "showTab", "getShowTab()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(VHPreviewContext.class, "backPreviewCountDownForAutoScroll", "getBackPreviewCountDownForAutoScroll()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(VHPreviewContext.class, "customArgs", "getCustomArgs()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        H1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    public VHPreviewContext() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.D = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS320S0000000_22.get$arr$(628));
        this.E = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS853S0100000_22(this, 486));
        this.F = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS320S0000000_22.get$arr$(627));
        Boolean bool = Boolean.TRUE;
        this.f7903O = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        Boolean bool2 = Boolean.FALSE;
        this.P = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.Q = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.S = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VHPreviewContext_<init>_mMainHandler");
        this.f7904X = transmitHandler;
        this.f7905Y = "";
        this.H0 = -1;
        this.V0 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.g1 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.p1 = "";
        this.u1 = "";
        this.v1 = "click";
        this.x1 = PreviewViewHolderType.DEFAUT;
        this.C1 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        ConstantKt.LIZ(this, new Bundle(), AFLambdaS390S0000000_32.get$arr$(328));
    }
}
