package com.bytedance.android.livesdk.player;

import X.C907020ZbN;
import X.C907040ZbP;
import X.C907080ZbT;
import X.InterfaceC905600ZXv;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.player.setting.SettingKeyUtils;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerSpmLoggerConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes16.dex */
public final class PlayerLoggerNextLiveData<T> extends C907040ZbP<T> {
    public static final Lazy<Boolean> g;
    public static final Lazy<Boolean> h;
    public static final Lazy<Boolean> i;
    public static final Lazy<Boolean> j;
    public final InterfaceC905600ZXv c;
    public final String d;
    public final boolean e;
    public final AbstractMap<Observer<? super T>, C907020ZbN<T>> f;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS320S0000000_22.get$arr$(526));
        h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS320S0000000_22.get$arr$(527));
        i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS320S0000000_22.get$arr$(524));
        j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS320S0000000_22.get$arr$(525));
    }

    @Override // X.C907040ZbP, androidx.lifecycle.LiveData
    public final void observeForever(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        observeForever(observer, false);
    }

    @Override // X.C907040ZbP, androidx.lifecycle.LiveData
    public final void removeObserver(Observer<? super T> observer) {
        C907080ZbT c907080ZbT;
        C907020ZbN c907020ZbN;
        Observer<? super T> observer2;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (this.c != null && !this.e && ((PlayerSpmLoggerConfig) LivePlayerService.INSTANCE.getConfig(PlayerSpmLoggerConfig.class)).getEnableEventLog()) {
            C907020ZbN<T> c907020ZbN2 = this.f.get(observer);
            if (c907020ZbN2 != null) {
                this.f.remove(observer);
                super.removeObserver(c907020ZbN2);
                return;
            }
            if (j.getValue().booleanValue() && (observer instanceof C907080ZbT) && (c907080ZbT = (C907080ZbT) observer) != null && (c907080ZbT.b instanceof C907020ZbN)) {
                Observer<? super T> observer3 = c907080ZbT.b;
                if ((observer3 instanceof C907020ZbN) && (c907020ZbN = (C907020ZbN) observer3) != null && (observer2 = c907020ZbN.d) != null) {
                    TypeIntrinsics.asMutableMap(this.f).remove(observer2);
                }
            }
            super.removeObserver(observer);
            return;
        }
        super.removeObserver(observer);
    }

    @Override // X.C907040ZbP
    public final void observeForever(Observer<? super T> observer, boolean z) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.observeForever(LIZIZ(this.c, observer), false);
    }

    public PlayerLoggerNextLiveData(InterfaceC905600ZXv interfaceC905600ZXv, String eventName) {
        AbstractMap<Observer<? super T>, C907020ZbN<T>> map;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.c = interfaceC905600ZXv;
        this.d = eventName;
        if (((PlayerConfig) LivePlayerService.INSTANCE.getConfig(PlayerConfig.class)).getFixObserverMemLeak()) {
            map = new WeakHashMap<>();
        } else {
            map = new HashMap<>();
        }
        this.f = map;
    }

    public final void LIZ(T t2, String contextInfo) {
        Intrinsics.checkNotNullParameter(contextInfo, "contextInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(contextInfo);
        sb.append(" set ");
        sb.append(this.d);
        sb.append(" with ");
        sb.append(t2);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC905600ZXv interfaceC905600ZXv = this.c;
        if (interfaceC905600ZXv != null) {
            interfaceC905600ZXv.logPlayerClientEventHub(strRelease, null);
        }
        setValue(t2);
    }

    @Override // X.C907040ZbP, androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner owner, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (g.getValue().booleanValue()) {
            observe(owner, observer, false);
        } else {
            observe(owner, LIZIZ(this.c, observer), false);
        }
    }

    public final Observer<? super T> LIZIZ(InterfaceC905600ZXv interfaceC905600ZXv, Observer<? super T> observer) {
        boolean enableEventLog;
        C907020ZbN<T> c907020ZbN;
        Object value = SettingKeyUtils.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((Boolean) value).booleanValue()) {
            enableEventLog = i.getValue().booleanValue();
        } else {
            enableEventLog = ((PlayerSpmLoggerConfig) LivePlayerService.INSTANCE.getConfig(PlayerSpmLoggerConfig.class)).getEnableEventLog();
        }
        if (interfaceC905600ZXv != null && !this.e && enableEventLog) {
            if (SettingKeyUtils.LIZ()) {
                C907020ZbN<T> c907020ZbN2 = this.f.get(observer);
                if ((c907020ZbN2 instanceof C907020ZbN) && (c907020ZbN = c907020ZbN2) != null) {
                    return c907020ZbN;
                }
            }
            C907020ZbN<T> c907020ZbN3 = new C907020ZbN<>(interfaceC905600ZXv, this, this.d, observer);
            this.f.put(observer, c907020ZbN3);
            return c907020ZbN3;
        }
        return observer;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayerLoggerNextLiveData(InterfaceC905600ZXv interfaceC905600ZXv, String eventName, boolean z) {
        this(interfaceC905600ZXv, eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.e = z;
    }

    @Override // X.C907040ZbP
    public final void observe(LifecycleOwner owner, Observer<? super T> observer, boolean z) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.observe(owner, LIZIZ(this.c, observer), z);
    }
}
