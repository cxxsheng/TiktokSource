package com.ss.android.ugc.aweme.shortvideo.ckbeauty;

import X.AbstractC2274651Dts;
import X.C0R03;
import X.C0R1H;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C680630Qg6;
import X.C689310Qu6;
import X.C690770QwS;
import X.C704130Rcu;
import X.InterfaceC1392410mEG;
import X.InterfaceC383470Ety;
import X.InterfaceC686500QpZ;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC690730QwO;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.RecordBeautyFixCheckExclusion;
import com.ss.android.ugc.aweme.property.RecordPageAddStyleBeauty;
import com.ss.android.ugc.aweme.top.component.CKBeautyPanelComponent;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class CKRecordBeautyPanelComponent extends CKBeautyPanelComponent<InterfaceC686500QpZ> implements InterfaceC686500QpZ {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final C689310Qu6 k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680630Qg6 f12370m;
    public final C680150QfK n;
    public boolean o;
    public final CKRecordBeautyPanelComponent p;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.p;
    }

    public final InterfaceC690730QwO D0() {
        return (InterfaceC690730QwO) this.l.getValue(this, q[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.b.LIZLLL(InterfaceC688630Qt0.class)) {
            whenReadyOrThrowInternal(this.b, InterfaceC688630Qt0.class, new ALambdaS900S0100000_16(this, 426));
        }
    }

    @Override // com.ss.android.ugc.aweme.top.component.CKBeautyPanelComponent
    public final void A0() {
        C689310Qu6 c689310Qu6 = this.k;
        KProperty<?>[] kPropertyArr = q;
        C0R03 c0r03 = (C0R03) c689310Qu6.getValue(this, kPropertyArr[0]);
        if (c0r03 != null) {
            C690770QwS.LIZ(c0r03, false);
        }
        ((C0R1H) this.n.getValue(this, kPropertyArr[3])).gR(new C704130Rcu(true, false, false));
        InterfaceC690730QwO interfaceC690730QwOD0 = D0();
        if (interfaceC690730QwOD0 != null) {
            interfaceC690730QwOD0.Tv0(true);
        }
        InterfaceC690730QwO interfaceC690730QwOD02 = D0();
        if (interfaceC690730QwOD02 != null) {
            interfaceC690730QwOD02.Qb(true);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CKRecordBeautyPanelComponent.class, "gestureApiComponent", "getGestureApiComponent()Lcom/bytedance/creativex/recorder/gesture/api/GestureApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CKRecordBeautyPanelComponent.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CKRecordBeautyPanelComponent.class, "stickerRootApi", "getStickerRootApi()Lcom/ss/android/ugc/aweme/sticker/root/StickerRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CKRecordBeautyPanelComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.top.component.CKBeautyPanelComponent
    public final void B0() {
        Effect currentEffect;
        C689310Qu6 c689310Qu6 = this.k;
        KProperty<?>[] kPropertyArr = q;
        C0R03 c0r03 = (C0R03) c689310Qu6.getValue(this, kPropertyArr[0]);
        if (c0r03 != null) {
            C690770QwS.LIZ(c0r03, true);
        }
        ((C0R1H) this.n.getValue(this, kPropertyArr[3])).gR(new C704130Rcu(false, false, false));
        InterfaceC690730QwO interfaceC690730QwOD0 = D0();
        if (interfaceC690730QwOD0 != null) {
            interfaceC690730QwOD0.Tv0(false);
        }
        InterfaceC690730QwO interfaceC690730QwOD02 = D0();
        if (interfaceC690730QwOD02 != null) {
            interfaceC690730QwOD02.Qb(false);
        }
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) this.f12370m.getValue(this, kPropertyArr[2]);
        String name = null;
        if (interfaceC688630Qt0 != null && interfaceC688630Qt0.getCurrentEffect() != null) {
            InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cq effect:");
            InterfaceC688630Qt0 interfaceC688630Qt02 = (InterfaceC688630Qt0) this.f12370m.getValue(this, kPropertyArr[2]);
            if (interfaceC688630Qt02 != null && (currentEffect = interfaceC688630Qt02.getCurrentEffect()) != null) {
                name = currentEffect.getName();
            }
            sb.append(name);
            sb.append("  call checkExclusion");
            CKBeautyLog.LIZ(StringBuilderCache.release(sb));
            this.o = true;
            s0().Ag();
            return;
        }
        if (RecordPageAddStyleBeauty.LIZ()) {
            s0().y3();
        } else {
            if (!((Boolean) RecordBeautyFixCheckExclusion.LIZ.getValue()).booleanValue()) {
                return;
            }
            s0().a3();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKRecordBeautyPanelComponent(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        super(parent, diContainer);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        ObjectContainer objectContainer = this.b;
        this.k = new C689310Qu6(objectContainer);
        this.l = C680170QfM.LIZIZ(objectContainer, InterfaceC690730QwO.class);
        ObjectContainer objectContainer2 = this.b;
        this.f12370m = new C680630Qg6(objectContainer2);
        this.n = C680170QfM.LIZ(objectContainer2, InterfaceC687550QrG.class);
        this.p = this;
    }
}
