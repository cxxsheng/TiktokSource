package com.bytedance.android.livesdk.reddot;

import X.C07ER;
import X.C07EW;
import X.C289910BHu;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.TreeSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RedDotDelegate implements Comparable<RedDotDelegate> {
    public RedDot a;
    public TreeSet<RedDotDelegate> b;
    public TreeSet<RedDotDelegate> c;
    public final Lazy d;
    public final PluginProperty<Integer> e;
    public boolean f;
    public Function0<Boolean> g;

    public final RedDot LIZJ() {
        RedDot redDot = this.a;
        if (redDot != null) {
            return redDot;
        }
        Intrinsics.throwUninitializedPropertyAccessException("redDot");
        return null;
    }

    public final PluginProperty<Boolean> LIZLLL() {
        return (PluginProperty) this.d.getValue();
    }

    public RedDotDelegate() {
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 366));
    }

    public final void LJ() {
        PluginProperty<Integer> pluginProperty;
        Integer numLIZ;
        this.f = true;
        int i = LIZJ().c;
        if (i != 0) {
            if (i != 1 && i != 2) {
                return;
            }
            PluginProperty<Boolean> pluginPropertyLIZLLL = LIZLLL();
            Boolean bool = Boolean.TRUE;
            pluginPropertyLIZLLL.getClass();
            C289910BHu.LJ(pluginPropertyLIZLLL, bool);
            return;
        }
        PluginProperty<Integer> pluginProperty2 = this.e;
        int iIntValue = 0;
        if ((pluginProperty2 != null && (numLIZ = pluginProperty2.LIZ()) != null && numLIZ.intValue() > 100) || (pluginProperty = this.e) == null) {
            return;
        }
        Integer numLIZ2 = pluginProperty.LIZ();
        if (numLIZ2 != null) {
            iIntValue = numLIZ2.intValue();
        }
        C289910BHu.LJ(pluginProperty, Integer.valueOf(iIntValue + 1));
    }

    public final String toString() {
        Integer numLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ().a);
        sb.append("，sp-");
        sb.append(LIZLLL().LIZ());
        String strRelease = StringBuilderCache.release(sb);
        int iIntValue = 0;
        if (LIZJ().c == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", count-");
            PluginProperty<Integer> pluginProperty = this.e;
            if (pluginProperty != null && (numLIZ = pluginProperty.LIZ()) != null) {
                iIntValue = numLIZ.intValue();
            }
            sb2.append(iIntValue);
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(LIZJ().a);
        sb3.append("-sp-");
        sb3.append(LIZLLL().LIZ());
        return StringBuilderCache.release(sb3);
    }

    @Override // java.lang.Comparable
    public final int compareTo(RedDotDelegate redDotDelegate) {
        RedDotDelegate other = redDotDelegate;
        Intrinsics.checkNotNullParameter(other, "other");
        return LIZJ().compareTo(other.LIZJ());
    }

    public RedDotDelegate(RedDot dot) {
        Intrinsics.checkNotNullParameter(dot, "dot");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 366));
        this.a = dot;
        if (LIZJ().c == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LIZJ().a);
            sb.append("count");
            this.e = new PluginProperty<>(StringBuilderCache.release(sb), 0);
        }
    }

    public final boolean LIZIZ(boolean z) {
        if (new SettingKey<Boolean>() { // from class: X.07Ca
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            Function0<Boolean> function0 = this.g;
            if (function0 == null || function0.invoke().booleanValue()) {
                Iterator<C07EW> it = C07ER.LIZ.iterator();
                while (it.hasNext()) {
                    if (!it.next().LIZ(this, z)) {
                    }
                }
                return true;
            }
        } else {
            Function0<Boolean> function02 = this.g;
            if (function02 == null || function02.invoke().booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
