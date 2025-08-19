package com.ss.android.ugc.aweme.shortvideo.ui;

import X.AbstractC2274651Dts;
import X.C0GR4;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680230QfS;
import X.C682580QjF;
import X.C689040Qtf;
import X.C689640Qud;
import X.C692300Qyv;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC688550Qss;
import X.InterfaceC690230Qva;
import X.InterfaceC692890Qzs;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.gamora.recorder.bottom.RecordBottomTabScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordPageUIComponent extends LogicComponent<InterfaceC690230Qva> implements InterfaceC690230Qva, InterfaceC680210QfQ, C0GR4 {
    public static final /* synthetic */ KProperty<Object>[] A;
    public final ObjectContainer a;
    public final int b;
    public final ShortVideoContext c;
    public final Bundle d;
    public final AbstractC2274651Dts e;
    public final RecordPageUIComponent f;
    public ObjectContainer g;
    public final C680160QfL h;
    public final C692300Qyv<C682580QjF> i;
    public final DistinctMutableLiveState j;
    public final DistinctMutableLiveState k;
    public final C694510R5y<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final C692300Qyv<Boolean> f12574m;
    public final C694510R5y<Unit> n;
    public final C694510R5y<Triple<Integer, Integer, Intent>> o;
    public final C694510R5y<Boolean> p;
    public final InterfaceC687550QrG q;
    public final C680150QfK r;
    public final C680230QfS s;

    /* renamed from: t, reason: collision with root package name */
    public InterceptFrameLayout f12575t;
    public long u;
    public long v;
    public long w;
    public boolean x;
    public final boolean y;
    public final Lazy z;

    @Override // X.InterfaceC684500QmL
    public final C694510R5y Dj1() {
        return this.p;
    }

    @Override // X.InterfaceC684500QmL
    public final C692300Qyv G40() {
        return this.f12574m;
    }

    @Override // X.InterfaceC684500QmL
    public final C694510R5y J40() {
        return this.l;
    }

    @Override // X.InterfaceC684500QmL
    public final C694510R5y Ky0() {
        return this.n;
    }

    @Override // X.InterfaceC684500QmL
    public final C694510R5y LU() {
        return this.o;
    }

    @Override // X.InterfaceC684500QmL
    public final C692300Qyv RP() {
        return this.i;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC684500QmL
    public final boolean pC() {
        return this.x;
    }

    @Override // X.InterfaceC684500QmL
    public final C689040Qtf rw() {
        return this.j;
    }

    @Override // X.InterfaceC684500QmL
    public final DistinctMutableLiveState yH() {
        return this.k;
    }

    @Override // X.InterfaceC684500QmL
    public final void he() {
        this.n.LJI(Unit.INSTANCE);
    }

    @Override // X.InterfaceC684500QmL
    public final void MR0() {
        this.l.LJI(Unit.INSTANCE);
        this.f12574m.LJFF(Boolean.TRUE);
    }

    public final C689640Qud s0() {
        return (C689640Qud) this.z.getValue();
    }

    @Override // X.InterfaceC690230Qva
    public final ObjectContainer getObjectContainer() {
        if (this.g == null && s0().getActivity() != null) {
            this.g = AlsDSLKt.LIZLLL(s0()).LJFF();
        }
        return this.g;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordPageUIComponent.class, "recordLogicCallbackApi", "getRecordLogicCallbackApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordPageUIComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(RecordPageUIComponent.class, "recordLogic", "getRecordLogic()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        A = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC684500QmL
    public final boolean PE0() {
        RecordBottomTabScene recordBottomTabScene;
        if (!getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED) || (recordBottomTabScene = (RecordBottomTabScene) s0().findSceneByTag("RecordBottomTabScene")) == null || !TextUtils.equals((CharSequence) recordBottomTabScene.LLJJJIL(), s0().getString(R.string.__res_0x7f11743a))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x01e2  */
    @Override // com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.RecordPageUIComponent.onCreate():void");
    }

    @Override // X.InterfaceC684500QmL
    public final void v70(boolean z) {
        this.x = z;
    }

    @Override // X.InterfaceC684500QmL
    public final Drawable Iw0(Drawable drawable) {
        InterceptFrameLayout interceptFrameLayout = this.f12575t;
        if (interceptFrameLayout == null) {
            return null;
        }
        Drawable background = interceptFrameLayout.getBackground();
        interceptFrameLayout.setBackground(drawable);
        return background;
    }

    @Override // X.InterfaceC684500QmL
    public final void Yj0(boolean z) {
        VT0(z, false, false);
        this.p.LJI(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC684500QmL
    public final void jw0(boolean z) {
        this.k.LJFF(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC684500QmL
    public final void sh1(Pair<Boolean, Boolean> pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        this.j.LJFF(pair);
    }

    @Override // X.InterfaceC684500QmL
    public final void VT0(boolean z, boolean z2, boolean z3) {
        this.i.LJFF(new C682580QjF(z, z2, z3));
    }

    @Override // X.C0GR4
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        this.o.LJI(new Triple<>(Integer.valueOf(i), Integer.valueOf(i2), intent));
        return false;
    }

    public RecordPageUIComponent(ObjectContainer diContainer, int i, ShortVideoContext shortVideoContext, Bundle bundle, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = i;
        this.c = shortVideoContext;
        this.d = bundle;
        this.e = parentScene;
        this.f = this;
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
        this.i = new C692300Qyv<>(new C682580QjF());
        Boolean bool = Boolean.FALSE;
        this.j = new DistinctMutableLiveState(TuplesKt.to(bool, bool));
        this.k = new DistinctMutableLiveState(bool);
        this.l = new C694510R5y<>();
        this.f12574m = new C692300Qyv<>(bool);
        this.n = new C694510R5y<>();
        this.o = new C694510R5y<>();
        this.p = new C694510R5y<>();
        diContainer.LJII(null, FragmentActivity.class);
        this.q = (InterfaceC687550QrG) diContainer.LJII(null, InterfaceC687550QrG.class);
        this.r = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.s = new C680230QfS(diContainer);
        this.u = -1L;
        this.v = -1L;
        this.w = -1L;
        this.y = StudioCreateCameraSpecificationsRecord.LIZ();
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 699));
    }
}
