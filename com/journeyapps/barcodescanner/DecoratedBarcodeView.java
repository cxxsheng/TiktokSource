package com.journeyapps.barcodescanner;

import X.C0XNL;
import X.C833660WgL;
import X.C833680WgN;
import X.InterfaceC833670WgM;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.journeyapps.barcodescanner.BarcodeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes14.dex */
public class DecoratedBarcodeView extends FrameLayout {
    public BarcodeView a;
    public ViewfinderView b;
    public TextView c;

    public void setTorchListener(InterfaceC833670WgM interfaceC833670WgM) {
    }

    public TextView getStatusView() {
        return this.c;
    }

    public ViewfinderView getViewFinder() {
        return this.b;
    }

    public BarcodeView getBarcodeView() {
        return (BarcodeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._5g4_res_0x7f0ad56c);
    }

    public void setStatusText(String str) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void LIZ(C833660WgL c833660WgL) {
        BarcodeView barcodeView = this.a;
        C833680WgN c833680WgN = new C833680WgN(this, c833660WgL);
        barcodeView.getClass();
        barcodeView.z = BarcodeView.DecodeMode.CONTINUOUS;
        barcodeView.A = c833680WgN;
        barcodeView.LJIIIIZZ();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 24) {
            if (i != 25) {
                if (i == 27 || i == 80) {
                    return true;
                }
                return super.onKeyDown(i, keyEvent);
            }
            this.a.setTorch(false);
            return true;
        }
        this.a.setTorch(true);
        return true;
    }

    public DecoratedBarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040f91});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, R.layout.__res_0x7f0d45ac);
        typedArrayObtainStyledAttributes.recycle();
        FrameLayout.inflate(getContext(), resourceId, this);
        BarcodeView barcodeView = (BarcodeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._5g4_res_0x7f0ad56c);
        this.a = barcodeView;
        if (barcodeView != null) {
            barcodeView.LIZ(attributeSet);
            ViewfinderView viewfinderView = (ViewfinderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._5g6_res_0x7f0ad576);
            this.b = viewfinderView;
            if (viewfinderView != null) {
                viewfinderView.setCameraPreview(this.a);
                this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._5g5_res_0x7f0ad575);
                return;
            }
            throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.ViewfinderView on provided layout with the id \"zxing_viewfinder_view\".");
        }
        throw new IllegalArgumentException("There is no a com.journeyapps.barcodescanner.BarcodeView on provided layout with the id \"zxing_barcode_surface\".");
    }
}
