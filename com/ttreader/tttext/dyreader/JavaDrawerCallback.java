package com.ttreader.tttext.dyreader;

import X.C21749519xS;
import X.InterfaceC2223161Bt1;
import X.InterfaceC2223221Bt7;
import android.graphics.Canvas;
import android.graphics.Rect;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* loaded from: classes43.dex */
public class JavaDrawerCallback {
    public final InterfaceC2223221Bt7 callback_;
    public final long instance_ = nativeCreateDrawerCallback();

    private native long nativeCreateDrawerCallback();

    private native void nativeDestroyDrawerCallback(long j);

    public long GetInstance() {
        return this.instance_;
    }

    public void finalize() throws Throwable {
        super.finalize();
        nativeDestroyDrawerCallback(this.instance_);
    }

    public void DrawTexture(int i) {
        this.callback_.LIZLLL();
    }

    public void HandleDrawException(Throwable th) {
        this.callback_.LIZIZ(th);
    }

    public void OnPreDrawBuffer(byte[] bArr) {
        this.callback_.LJFF();
    }

    public JavaDrawerCallback(InterfaceC2223221Bt7 interfaceC2223221Bt7) {
        this.callback_ = interfaceC2223221Bt7;
    }

    public int FetchThemeColor(byte[] bArr) throws IOException {
        C21749519xS c21749519xS = new C21749519xS(new ByteArrayInputStream(bArr));
        try {
            int i = c21749519xS.readInt();
            c21749519xS.readInt();
            c21749519xS.LIZ();
            InterfaceC2223221Bt7 interfaceC2223221Bt7 = this.callback_;
            if (i >= 0) {
                int length = TTTextDefinition.LIZJ.length;
            }
            return interfaceC2223221Bt7.LIZ();
        } catch (Exception e) {
            HandleDrawException(e);
            return 0;
        }
    }

    public void DrawBackgroundDelegate(InterfaceC2223161Bt1 interfaceC2223161Bt1, Rect rect) {
        if (interfaceC2223161Bt1 == null) {
            return;
        }
        this.callback_.LIZJ();
    }

    public void DrawRunDelegate(Canvas canvas, InterfaceC2223161Bt1 interfaceC2223161Bt1, Rect rect) {
        if (interfaceC2223161Bt1 == null) {
            return;
        }
        this.callback_.LJ();
    }
}
