package com.ss.android.ugc.aweme.player.sdk.windowfocus;

import X.InterfaceC1140870fgY;
import java.lang.ref.WeakReference;

/* loaded from: classes36.dex */
public interface IWindowFocusTransmitter {
    public static final IWindowFocusTransmitter DEF = new IWindowFocusTransmitter() { // from class: com.ss.android.ugc.aweme.player.sdk.windowfocus.IWindowFocusTransmitter.1
        @Override // com.ss.android.ugc.aweme.player.sdk.windowfocus.IWindowFocusTransmitter
        public final /* synthetic */ void addWindowFocusListener(WeakReference weakReference) {
            CC.$default$addWindowFocusListener(this, weakReference);
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.windowfocus.IWindowFocusTransmitter
        public final /* synthetic */ void removeWindowFocusListener(WeakReference weakReference) {
            CC.$default$removeWindowFocusListener(this, weakReference);
        }
    };

    /* renamed from: com.ss.android.ugc.aweme.player.sdk.windowfocus.IWindowFocusTransmitter$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$addWindowFocusListener(IWindowFocusTransmitter iWindowFocusTransmitter, WeakReference weakReference) {
        }

        public static void $default$removeWindowFocusListener(IWindowFocusTransmitter iWindowFocusTransmitter, WeakReference weakReference) {
        }
    }

    void addWindowFocusListener(WeakReference<InterfaceC1140870fgY> weakReference);

    void removeWindowFocusListener(WeakReference<InterfaceC1140870fgY> weakReference);
}
