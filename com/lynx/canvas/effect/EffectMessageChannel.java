package com.lynx.canvas.effect;

import X.C1H0N;
import com.bef.effectsdk.message.MessageCenter;
import com.lynx.canvas.effect.EffectMessageChannel;

/* loaded from: classes48.dex */
public class EffectMessageChannel {
    public static C1H0N LIZ;

    public static native void nativeOnStickerMessageReceived(long j, int i, int i2, int i3, String str);

    public static void destroy() {
        MessageCenter.destroy();
    }

    public static void removeListener() {
        MessageCenter.removeListener(LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1H0N, com.bef.effectsdk.message.MessageCenter$Listener] */
    public static void addListener(final long j) {
        ?? r0 = new MessageCenter.Listener() { // from class: X.1H0N
            @Override // com.bef.effectsdk.message.MessageCenter.Listener
            public final void onMessageReceived(int i, int i2, int i3, String str) {
                EffectMessageChannel.nativeOnStickerMessageReceived(j, i, i2, i3, str);
            }
        };
        LIZ = r0;
        MessageCenter.addListener(r0);
    }
}
