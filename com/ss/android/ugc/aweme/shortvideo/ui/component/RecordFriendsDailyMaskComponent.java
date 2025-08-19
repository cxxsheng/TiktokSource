package com.ss.android.ugc.aweme.shortvideo.ui.component;

import X.AbstractC2274651Dts;
import X.C05M2;
import X.C2317371Fga;
import X.C680160QfL;
import X.C680170QfM;
import X.C692270Qys;
import X.C692280Qyt;
import X.C692300Qyv;
import X.C693400R1r;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC687510QrC;
import X.InterfaceC691090Qwy;
import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes9.dex */
public final class RecordFriendsDailyMaskComponent extends LogicComponent<InterfaceC691090Qwy> implements InterfaceC691090Qwy, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final RecordFriendsDailyMaskComponent d;
    public final C693400R1r e;
    public final C05M2 f;
    public final C680160QfL g;
    public boolean h;
    public final CoroutineScope i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordFriendsDailyMaskComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl);
        j = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC691090Qwy
    public final boolean IO() {
        if (this.b.isAdded(this.f) && this.b.isShowing(this.f)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC691090Qwy
    public final boolean Ik1() {
        if (this.h && this.e.LIZIZ() > C692270Qys.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.a.LIZLLL(InterfaceC687510QrC.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC687510QrC.class, new ALambdaS900S0100000_16(this, 733));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        try {
            CoroutineScopeKt.cancel$default(this.i, null, 1, null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com3.rec90", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void uf() {
        C692300Qyv c692300QyvD11;
        if (this.b.isAdded(this.f)) {
            this.b.remove(this.f);
            InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.g.getValue(this, j[0]);
            if (interfaceC687510QrC != null && (c692300QyvD11 = interfaceC687510QrC.D11()) != null) {
                c692300QyvD11.LIZLLL(this);
            }
        }
    }

    @Override // X.InterfaceC691090Qwy
    public final void D01() throws Resources.NotFoundException {
        if (this.h && this.e.LIZIZ() > C692270Qys.LIZ()) {
            this.h = false;
            Keva keva = C692270Qys.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("friends_daily_mask_shown_count");
            sb.append(C2317371Fga.LJIJI.getCurrentUserID());
            keva.storeInt(StringBuilderCache.release(sb), C692270Qys.LIZ() + 1);
            this.b.add(this.c, this.f, "RecordFriendsDailyMaskScene");
            if (this.e.LIZJ() <= 0) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(this.i, null, null, new RecordFriendsDailyMaskComponent$tryShowFriendsDailyMask$1(this, null), 3, null);
        }
    }

    public RecordFriendsDailyMaskComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.vom;
        this.d = this;
        ABManager aBManager = ABManager.getInstance();
        C693400R1r c693400R1r = C692280Qyt.LIZ;
        C693400R1r c693400R1r2 = (C693400R1r) aBManager.getValueSafely(true, "studio_create_friends_daily_mask_page_config", 31744, C693400R1r.class, c693400R1r);
        c693400R1r = c693400R1r2 != null ? c693400R1r2 : c693400R1r;
        this.e = c693400R1r;
        this.f = new C05M2(new RecordFriendsDailyMaskComponent$maskScene$1(this), c693400R1r);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.h = true;
        this.i = CoroutineScopeKt.MainScope();
    }
}
