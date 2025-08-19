package com.ss.android.ugc.aweme.shortvideo.filter;

import X.AbstractC2274651Dts;
import X.C0R23;
import X.C1367220lZd;
import X.C1368900lcL;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1369000lcV;
import com.bytedance.creativex.recorder.filter.panel.FilterInfoKeva;
import com.bytedance.keva.Keva;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordFilterPanelUiComponent extends C1368900lcL {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f12476t;

    public RecordFilterPanelUiComponent() {
        throw null;
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.s.getValue(this, u[0]);
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.f12476t.dispose();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordFilterPanelUiComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        u = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        if (this.h.LIZLLL(C0R23.class)) {
            whenReadyOrThrowInternal(this.h, C0R23.class, new ALambdaS900S0100000_16(this, 479));
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        Lazy lazy = FilterInfoKeva.LIZ;
        Lazy lazy2 = FilterInfoKeva.LIZ;
        ((Keva) lazy2.getValue()).storeInt("last_filter_id_1", 0);
        ((Keva) lazy2.getValue()).storeInt("last_filter_id_2", 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordFilterPanelUiComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer, C1367220lZd c1367220lZd, InterfaceC1369000lcV interfaceC1369000lcV, boolean z, Function1 function1) {
        super(parentScene, diContainer, "build_in", c1367220lZd, interfaceC1369000lcV, z, function1);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.s = C680170QfM.LIZ(this.h, ShortVideoContext.class);
        this.f12476t = new CompositeDisposable();
    }
}
