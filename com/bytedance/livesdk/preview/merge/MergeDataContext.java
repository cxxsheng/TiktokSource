package com.bytedance.livesdk.preview.merge;

import X.C1606420rnR;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1608920rrT;
import X.InterfaceC1616790s4A;
import X.InterfaceC917280Zrv;
import android.os.Bundle;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.bytedance.livesdk.preview.event.VHEvent;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes16.dex */
public class MergeDataContext extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] y;
    public Long b;
    public boolean c;
    public boolean l;
    public Integer n;
    public String o;
    public Function1<? super String, Unit> r;
    public Function5<? super String, ? super Bundle, ? super String, ? super Bundle, ? super Map<String, String>, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public Function2<? super String, ? super HashMap<String, String>, Unit> f7901t;
    public InterfaceC917280Zrv u;
    public PreviewViewHolderStatus d = PreviewViewHolderStatus.INIT;
    public final C951570alE e = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE f = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(626));
    public final C951570alE h = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE i = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public String j = "";
    public String k = "click";

    /* renamed from: m, reason: collision with root package name */
    public boolean f7900m = true;
    public final C951570alE p = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final EnterRoomManager q = new EnterRoomManager();
    public final C951570alE v = C1606420rnR.LIZ(this, Unit.INSTANCE, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE w = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE x = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));

    public final String bl1() {
        return this.j;
    }

    public final EnterRoomManager dl1() {
        return this.q;
    }

    public final Function5<String, Bundle, String, Bundle, Map<String, String>, Unit> getMergeEnterAction() {
        return this.s;
    }

    public final Function2<String, HashMap<String, String>, Unit> getPreviewMobAction() {
        return this.f7901t;
    }

    public final PreviewViewHolderStatus getViewHolderStatus() {
        return this.d;
    }

    public final InterfaceC1616790s4A<Boolean> Zk1() {
        return (InterfaceC1616790s4A) this.p.LIZ(this, y[4]);
    }

    public final InterfaceC1162704Zy<InterfaceC1608920rrT> al1() {
        return (InterfaceC1162704Zy) this.w.LIZ(this, y[6]);
    }

    public final InterfaceC1616790s4A<Boolean> cl1() {
        return (InterfaceC1616790s4A) this.h.LIZ(this, y[2]);
    }

    public final InterfaceC1616790s4A<VHEvent> el1() {
        return (InterfaceC1616790s4A) this.f.LIZ(this, y[1]);
    }

    public final InterfaceC1162204Zt<Integer> fl1() {
        return (InterfaceC1162204Zt) this.x.LIZ(this, y[7]);
    }

    public final InterfaceC1616790s4A<VHEvent> getVhEvent() {
        return (InterfaceC1616790s4A) this.e.LIZ(this, y[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MergeDataContext.class, "vhEvent", "getVhEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MergeDataContext.class, "mergeEvent", "getMergeEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MergeDataContext.class, "enterLiveInnerEvent", "getEnterLiveInnerEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MergeDataContext.class, "otherWidgetVisibilityChange", "getOtherWidgetVisibilityChange()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(MergeDataContext.class, "backFromInnerLiveEvent", "getBackFromInnerLiveEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(MergeDataContext.class, "userDigg", "getUserDigg()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(MergeDataContext.class, "diggView", "getDiggView()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(MergeDataContext.class, "previewShowMute", "getPreviewShowMute()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    public final void setDiggWidget(InterfaceC917280Zrv interfaceC917280Zrv) {
        this.u = interfaceC917280Zrv;
    }

    public final void gl1(PreviewViewHolderStatus previewViewHolderStatus) {
        Intrinsics.checkNotNullParameter(previewViewHolderStatus, "<set-?>");
        this.d = previewViewHolderStatus;
    }
}
