package com.ss.android.ugc.aweme.helper.ambient.config;

import X.InterfaceC1177480gdb;
import X.InterfaceC1177820ge9;
import android.widget.FrameLayout;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes20.dex */
public final class AmbientInitConfig {
    public final Function0<FrameLayout> LIZ;
    public final Function0<FrameLayout> LIZIZ;
    public final List<InterfaceC1177820ge9> LIZJ;
    public final InterfaceC1177480gdb LIZLLL;

    public final List<InterfaceC1177820ge9> getAmbientLifeCycleObservers() {
        return this.LIZJ;
    }

    public final Function0<FrameLayout> getContentAreaContainerProvider() {
        return this.LIZIZ;
    }

    public final Function0<FrameLayout> getExpandAreaContainerProvider() {
        return this.LIZ;
    }

    public final InterfaceC1177480gdb getScrollViewController() {
        return this.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AmbientInitConfig(Function0<? extends FrameLayout> function0, Function0<? extends FrameLayout> function02, List<? extends InterfaceC1177820ge9> list, InterfaceC1177480gdb interfaceC1177480gdb) {
        this.LIZ = function0;
        this.LIZIZ = function02;
        this.LIZJ = list;
        this.LIZLLL = interfaceC1177480gdb;
    }
}
