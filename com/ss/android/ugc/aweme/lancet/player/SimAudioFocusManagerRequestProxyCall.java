package com.ss.android.ugc.aweme.lancet.player;

import X.C0W6Y;
import X.InterfaceC20167513os;
import android.os.Handler;
import com.ss.android.ugc.aweme.player.sdk.audio.SimAudioFocusManager;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public class SimAudioFocusManagerRequestProxyCall implements Function0<Object> {
    public Handler handler;
    public Object key;
    public InterfaceC20167513os listener;
    public C0W6Y manager = SimAudioFocusManager.LJIIJ.getValue();

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        this.manager.LIZIZ(this.key, this.listener, this.handler);
        return null;
    }

    public SimAudioFocusManagerRequestProxyCall(Object obj, InterfaceC20167513os interfaceC20167513os, Handler handler) {
        this.key = obj;
        this.listener = interfaceC20167513os;
        this.handler = handler;
    }
}
