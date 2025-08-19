package com.bytedance.ies.bullet.kit.web;

import X.AbstractC1523260pdJ;
import X.InterfaceC1523290pdM;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class CustomWebSettings extends AbstractC1523260pdJ<CustomWebSettings> {
    public final InterfaceC1523290pdM<Boolean> hardwareAccelerationProperty;
    public final InterfaceC1523290pdM<Boolean> longClickableProperty;

    public final InterfaceC1523290pdM<Boolean> getHardwareAccelerationProperty() {
        return this.hardwareAccelerationProperty;
    }

    public final InterfaceC1523290pdM<Boolean> getLongClickableProperty() {
        return this.longClickableProperty;
    }

    public CustomWebSettings() {
        this(null, null);
    }

    @Override // X.InterfaceC1523270pdK
    public Map<String, InterfaceC1523290pdM<?>> getProperties() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("hardwareAcceleration", this.hardwareAccelerationProperty), TuplesKt.to("longClickable", this.longClickableProperty));
    }

    public CustomWebSettings(final Boolean bool, final Boolean bool2) {
        this.hardwareAccelerationProperty = new InterfaceC1523290pdM<T>(bool) { // from class: X.0pdL
            public boolean LIZ;
            public T LIZIZ;

            @Override // X.InterfaceC1523290pdM
            public final T getProperty() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1523290pdM
            public final boolean isSet() {
                return this.LIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                boolean z;
                if (bool != 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZ = z;
                this.LIZIZ = bool;
            }

            @Override // X.InterfaceC1523290pdM
            public final void LIZ(InterfaceC1523290pdM<T> other, boolean z) {
                Intrinsics.checkNotNullParameter(other, "other");
                if (this.LIZ) {
                    if (other.isSet() && z) {
                        T property = other.getProperty();
                        this.LIZ = true;
                        this.LIZIZ = property;
                        return;
                    }
                    return;
                }
                if (!other.isSet()) {
                    return;
                }
                T property2 = other.getProperty();
                this.LIZ = true;
                this.LIZIZ = property2;
            }
        };
        this.longClickableProperty = new InterfaceC1523290pdM<T>(bool2) { // from class: X.0pdL
            public boolean LIZ;
            public T LIZIZ;

            @Override // X.InterfaceC1523290pdM
            public final T getProperty() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1523290pdM
            public final boolean isSet() {
                return this.LIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                boolean z;
                if (bool2 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZ = z;
                this.LIZIZ = bool2;
            }

            @Override // X.InterfaceC1523290pdM
            public final void LIZ(InterfaceC1523290pdM<T> other, boolean z) {
                Intrinsics.checkNotNullParameter(other, "other");
                if (this.LIZ) {
                    if (other.isSet() && z) {
                        T property = other.getProperty();
                        this.LIZ = true;
                        this.LIZIZ = property;
                        return;
                    }
                    return;
                }
                if (!other.isSet()) {
                    return;
                }
                T property2 = other.getProperty();
                this.LIZ = true;
                this.LIZIZ = property2;
            }
        };
    }
}
