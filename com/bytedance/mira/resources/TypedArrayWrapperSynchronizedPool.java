package com.bytedance.mira.resources;

import X.C2320451FlY;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Pools;
import android.util.TypedValue;
import java.lang.ref.WeakReference;

/* loaded from: classes21.dex */
public class TypedArrayWrapperSynchronizedPool extends Pools.SynchronizedPool<TypedArray> {
    public static boolean isOpen;
    public WeakReference<Resources> resourcesHolder;

    static {
        boolean z;
        if (Build.VERSION.SDK_INT >= 26) {
            z = true;
        } else {
            z = false;
        }
        isOpen = z;
    }

    @Override // android.util.Pools.SynchronizedPool, android.util.Pools.SimplePool, android.util.Pools.Pool
    public TypedArray acquire() {
        final Resources resources;
        TypedArray typedArray = (TypedArray) super.acquire();
        if (!isOpen || (resources = this.resourcesHolder.get()) == null) {
            return typedArray;
        }
        if (typedArray == null) {
            return new TypedArray(resources) { // from class: X.1FlY
                @Override // android.content.res.TypedArray
                public final Drawable getDrawable(int i) {
                    Drawable drawable = super.getDrawable(i);
                    InterfaceC2319991Fko interfaceC2319991Fko = C457700HqP.LIZ().LIZLLL.LJJ;
                    if (interfaceC2319991Fko != null) {
                        TypedValue typedValue = new TypedValue();
                        if (getValue(i, typedValue)) {
                            interfaceC2319991Fko.LIZ(typedValue.resourceId);
                        }
                    }
                    return drawable;
                }
            };
        }
        if (typedArray instanceof C2320451FlY) {
            return typedArray;
        }
        return new TypedArray(resources) { // from class: X.1FlY
            @Override // android.content.res.TypedArray
            public final Drawable getDrawable(int i) {
                Drawable drawable = super.getDrawable(i);
                InterfaceC2319991Fko interfaceC2319991Fko = C457700HqP.LIZ().LIZLLL.LJJ;
                if (interfaceC2319991Fko != null) {
                    TypedValue typedValue = new TypedValue();
                    if (getValue(i, typedValue)) {
                        interfaceC2319991Fko.LIZ(typedValue.resourceId);
                    }
                }
                return drawable;
            }
        };
    }

    public TypedArrayWrapperSynchronizedPool(int i, Resources resources) {
        super(i);
        this.resourcesHolder = new WeakReference<>(resources);
    }
}
