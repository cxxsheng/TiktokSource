package com.bytedance.android.livesdk.widget;

import X.InterfaceC1461790o2A;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class CommonStandardBottomDialog extends LiveStandardSheetDialog {
    public boolean isViewValid;

    public boolean canLandscapeSlide() {
        return false;
    }

    public abstract int getLayoutId();

    public final boolean isViewValid() {
        return this.isViewValid;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isViewValid = true;
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isViewValid = false;
    }

    public boolean shouldDisableSlide() {
        if (!isLandscape() || canLandscapeSlide()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(getLayoutId());
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setGravity(80);
        }
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.07EG
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return this.LIZ.shouldDisableSlide();
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonStandardBottomDialog(Context context, boolean z) {
        this(context, z, false, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonStandardBottomDialog(Context context, boolean z, boolean z2, boolean z3) {
        super(context, z, z2, z3, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
