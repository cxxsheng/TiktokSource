package com.ss.android.ugc.aweme.servicimpl;

import X.AbstractC687310Qqs;
import X.C686190Qp4;
import X.C687410Qr2;
import X.C688280QsR;
import X.InterfaceC680210QfQ;
import X.InterfaceC687330Qqu;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.gamora.recorder.bottom.TabItemListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ComplexShootBottomTabModule implements InterfaceC687330Qqu, InterfaceC680210QfQ {
    public static final C688280QsR a;
    public static final /* synthetic */ KProperty<Object>[] b;

    @Override // X.InterfaceC687330Qqu
    public final AbstractC687310Qqs LIZ() {
        return null;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return null;
    }

    @Override // X.InterfaceC687330Qqu
    public final void initialize() {
    }

    @Override // X.InterfaceC687330Qqu
    public final C687410Qr2 LIZIZ() {
        new C687410Qr2(null, null, null, false, new TabItemListener() { // from class: com.ss.android.ugc.aweme.servicimpl.ComplexShootBottomTabModule$createBottomTabItem$1
            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public boolean blockSelected() {
                return TabItemListener.DefaultImpls.blockSelected(this);
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                this.LIZ.getClass();
                KProperty<Object>[] kPropertyArr = ComplexShootBottomTabModule.b;
                throw null;
            }

            @Override // com.ss.android.ugc.gamora.recorder.bottom.TabItemListener
            public final boolean LIZIZ(C687410Qr2 model, C686190Qp4 extraInfo) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                this.LIZ.getClass();
                KProperty<Object>[] kPropertyArr = ComplexShootBottomTabModule.b;
                throw null;
            }
        });
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0QsR] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ComplexShootBottomTabModule.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ComplexShootBottomTabModule.class, "bottomTabApiComponent", "getBottomTabApiComponent()Lcom/ss/android/ugc/gamora/recorder/bottom/BottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        b = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        a = new Object() { // from class: X.0QsR
        };
    }
}
