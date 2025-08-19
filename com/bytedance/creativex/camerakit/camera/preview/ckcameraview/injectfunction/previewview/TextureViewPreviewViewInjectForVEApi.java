package com.bytedance.creativex.camerakit.camera.preview.ckcameraview.injectfunction.previewview;

import X.C0RA2;
import X.C0RAP;
import X.C0RAV;
import X.C704350RdG;
import X.C705220Ref;
import X.InterfaceC704210Rd2;
import X.InterfaceC705130ReW;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.basefunction.CKCameraViewLayer;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class TextureViewPreviewViewInjectForVEApi implements InterfaceC705130ReW<InterfaceC704210Rd2>, InterfaceC704210Rd2 {
    public final C0RAP a;
    public TextureView b;
    public C705220Ref c;

    @Override // X.InterfaceC705130ReW
    public final C0RA2 getApi() {
        return this;
    }

    @Override // X.InterfaceC705130ReW
    public final void onDestroy() {
    }

    @Override // X.InterfaceC704210Rd2
    public final boolean LJIILJJIL() {
        C705220Ref c705220Ref = this.c;
        if (c705220Ref == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textureViewFunctionImpl");
            c705220Ref = null;
        }
        return c705220Ref.LIZLLL;
    }

    @Override // X.InterfaceC704210Rd2
    public final Surface getSurface() {
        C705220Ref c705220Ref = this.c;
        if (c705220Ref == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textureViewFunctionImpl");
            c705220Ref = null;
        }
        return c705220Ref.LIZJ;
    }

    @Override // X.InterfaceC704210Rd2
    public final View od() {
        TextureView textureView = this.b;
        if (textureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textureView");
            return null;
        }
        return textureView;
    }

    @Override // X.InterfaceC705130ReW
    public final void init() {
        this.b = new TextureView(this.a.getActivity());
        this.c = new C705220Ref(new ALambdaS847S0100000_16(this, 22));
        C0RAV ckCameraViewLikeFunction = this.a.LIZ().getCkCameraViewLikeFunction();
        TextureView textureView = this.b;
        if (textureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textureView");
            textureView = null;
        }
        ckCameraViewLikeFunction.LJ(textureView, new FrameLayout.LayoutParams(-1, -1), CKCameraViewLayer.Bottom.LIZ);
    }

    public TextureViewPreviewViewInjectForVEApi(C0RAP ckCameraViewContext) {
        Intrinsics.checkNotNullParameter(ckCameraViewContext, "ckCameraViewContext");
        this.a = ckCameraViewContext;
    }

    @Override // X.InterfaceC704210Rd2
    public final void LJIIZILJ(C704350RdG callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C705220Ref c705220Ref = this.c;
        if (c705220Ref == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textureViewFunctionImpl");
            c705220Ref = null;
        }
        c705220Ref.getClass();
        synchronized (c705220Ref) {
            c705220Ref.LIZIZ.add(callback);
        }
    }
}
