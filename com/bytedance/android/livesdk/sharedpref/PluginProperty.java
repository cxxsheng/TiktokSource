package com.bytedance.android.livesdk.sharedpref;

import X.C289860BHp;
import X.C289870BHq;
import X.C289910BHu;
import java.lang.reflect.Type;

/* loaded from: classes52.dex */
public class PluginProperty<T> extends C289860BHp<T> {
    @Override // X.C289860BHp
    public final T LIZ() {
        T t2 = (T) C289910BHu.LIZJ(this);
        if (t2 == null) {
            T t3 = (T) C289870BHq.LIZIZ(this);
            C289910BHu.LJ(this, t3);
            return t3;
        }
        return t2;
    }

    @Override // X.C289860BHp
    public final void LIZIZ(T t2) {
        C289910BHu.LJ(this, t2);
    }

    public final void LIZJ(T t2) {
        super.LIZIZ(t2);
    }

    public PluginProperty(String str, Class<T> cls) {
        super(str, (Type) cls);
    }

    public PluginProperty(String str, T t2) {
        super(str, t2);
    }

    public PluginProperty(Type type, Object obj) {
        super("tt_live_sdk", type, obj, "mic_dress_entrance_style");
    }

    public PluginProperty(String str, String str2, T t2) {
        super(str, str2, t2);
    }
}
