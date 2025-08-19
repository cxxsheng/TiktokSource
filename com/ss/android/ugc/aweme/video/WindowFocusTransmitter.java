package com.ss.android.ugc.aweme.video;

import X.C1131000fQd;
import X.InterfaceC1140870fgY;
import Y.AConsumerS112S0100000_25;
import com.ss.android.ugc.aweme.player.sdk.windowfocus.IWindowFocusTransmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes19.dex */
public class WindowFocusTransmitter implements IWindowFocusTransmitter {
    public List<WeakReference<InterfaceC1140870fgY>> windowFocusListeners = new CopyOnWriteArrayList();

    public WindowFocusTransmitter() {
        C1131000fQd.LIZ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25(this, 128));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.windowfocus.IWindowFocusTransmitter
    public void addWindowFocusListener(WeakReference<InterfaceC1140870fgY> weakReference) {
        this.windowFocusListeners.add(weakReference);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.windowfocus.IWindowFocusTransmitter
    public void removeWindowFocusListener(WeakReference<InterfaceC1140870fgY> weakReference) {
        this.windowFocusListeners.remove(weakReference);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Boolean bool) {
        InterfaceC1140870fgY interfaceC1140870fgY;
        for (WeakReference<InterfaceC1140870fgY> weakReference : this.windowFocusListeners) {
            if (weakReference != null && (interfaceC1140870fgY = weakReference.get()) != null) {
                interfaceC1140870fgY.onWindowFocusChanged(bool.booleanValue());
            }
        }
    }
}
