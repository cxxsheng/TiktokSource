package com.journeyapps.barcodescanner;

import X.C0XNL;
import X.C1774960wBH;
import X.C1775120wBX;
import X.C1775230wBi;
import X.C1775250wBk;
import X.C1775260wBl;
import X.C1775280wBn;
import X.C783660Uht;
import X.InterfaceC1775290wBo;
import X.RunnableC1774930wBE;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.ResultPoint;
import com.journeyapps.barcodescanner.BarcodeCallback;
import com.journeyapps.barcodescanner.BarcodeResult;
import com.journeyapps.barcodescanner.BarcodeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import defpackage.v2;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes30.dex */
public class BarcodeView extends C1775120wBX {
    public BarcodeCallback A;
    public C1775230wBi B;
    public InterfaceC1775290wBo C;
    public TransmitHandler D;
    public DecodeMode z;

    /* loaded from: classes14.dex */
    public enum DecodeMode {
        NONE,
        SINGLE,
        CONTINUOUS
    }

    @Override // X.C1775120wBX
    public final void LIZJ() {
        LJIIIIZZ();
    }

    public InterfaceC1775290wBo getDecoderFactory() {
        return this.C;
    }

    @Override // X.C1775120wBX
    public final void LIZIZ() {
        LJIIIZ();
        super.LIZIZ();
    }

    public final void LJIIIZ() {
        C1775230wBi c1775230wBi = this.B;
        if (c1775230wBi != null) {
            C783660Uht.LIZ();
            synchronized (c1775230wBi.LJII) {
                c1775230wBi.LJI = false;
                QmiHandler.removeCallbacksAndMessages2(c1775230wBi.LIZJ, null);
                c1775230wBi.LIZIZ.quit();
            }
            this.B = null;
        }
    }

    public final C1775260wBl LJII() {
        if (this.C == null) {
            this.C = new C1775250wBk();
        }
        C1775280wBn c1775280wBn = new C1775280wBn();
        HashMap map = new HashMap();
        map.put(DecodeHintType.NEED_RESULT_POINT_CALLBACK, c1775280wBn);
        C1775250wBk c1775250wBk = (C1775250wBk) this.C;
        c1775250wBk.getClass();
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        enumMap.putAll(map);
        Map<DecodeHintType, ?> map2 = c1775250wBk.LIZIZ;
        if (map2 != null) {
            enumMap.putAll(map2);
        }
        Collection<BarcodeFormat> collection = c1775250wBk.LIZ;
        if (collection != null) {
            enumMap.put((EnumMap) DecodeHintType.POSSIBLE_FORMATS, (DecodeHintType) collection);
        }
        String str = c1775250wBk.LIZJ;
        if (str != null) {
            enumMap.put((EnumMap) DecodeHintType.CHARACTER_SET, (DecodeHintType) str);
        }
        MultiFormatReader multiFormatReader = new MultiFormatReader();
        multiFormatReader.setHints(enumMap);
        C1775260wBl c1775260wBl = new C1775260wBl(multiFormatReader);
        c1775280wBn.LIZ = c1775260wBl;
        return c1775260wBl;
    }

    public final void LJIIIIZZ() {
        LJIIIZ();
        if (this.z != DecodeMode.NONE && this.g) {
            C1775230wBi c1775230wBi = new C1775230wBi(getCameraInstance(), LJII(), this.D);
            this.B = c1775230wBi;
            c1775230wBi.LJFF = getPreviewFramingRect();
            C1775230wBi c1775230wBi2 = this.B;
            c1775230wBi2.getClass();
            C783660Uht.LIZ();
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(C1775230wBi.LJIIJ);
            c1775230wBi2.LIZIZ = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            TransmitHandler transmitHandler = new TransmitHandler(c1775230wBi2.LIZIZ.getLooper(), c1775230wBi2.LJIIIIZZ);
            QmiHandler.setName2(transmitHandler, "DecoderThread_start_handler");
            c1775230wBi2.LIZJ = transmitHandler;
            c1775230wBi2.LJI = true;
            C1774960wBH c1774960wBH = c1775230wBi2.LIZ;
            if (c1774960wBH.LJFF) {
                c1774960wBH.LIZ.LIZIZ(new RunnableC1774930wBE(c1774960wBH, c1775230wBi2.LJIIIZ));
            }
        }
    }

    public void setDecoderFactory(InterfaceC1775290wBo interfaceC1775290wBo) {
        C783660Uht.LIZ();
        this.C = interfaceC1775290wBo;
        C1775230wBi c1775230wBi = this.B;
        if (c1775230wBi != null) {
            c1775230wBi.LIZLLL = LJII();
        }
    }

    @Override // X.C1775120wBX, android.view.View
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

    public BarcodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.z = DecodeMode.NONE;
        Handler.Callback callback = new Handler.Callback() { // from class: X.0WgO
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    return LIZ(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final boolean LIZ(Message message) {
                BarcodeView barcodeView;
                BarcodeCallback barcodeCallback;
                int i = message.what;
                if (i == R.id._5gt_res_0x7f0acc0b) {
                    BarcodeResult barcodeResult = (BarcodeResult) message.obj;
                    if (barcodeResult != null && (barcodeCallback = (barcodeView = this.a).A) != null) {
                        BarcodeView.DecodeMode decodeMode = barcodeView.z;
                        BarcodeView.DecodeMode decodeMode2 = BarcodeView.DecodeMode.NONE;
                        if (decodeMode != decodeMode2) {
                            barcodeCallback.barcodeResult(barcodeResult);
                            BarcodeView barcodeView2 = this.a;
                            if (barcodeView2.z == BarcodeView.DecodeMode.SINGLE) {
                                barcodeView2.getClass();
                                barcodeView2.z = decodeMode2;
                                barcodeView2.A = null;
                                barcodeView2.LJIIIZ();
                            }
                        }
                    }
                    return true;
                }
                if (i == R.id._5gs_res_0x7f0acc0a) {
                    return true;
                }
                if (i == R.id._5gu_res_0x7f0acc0c) {
                    List<ResultPoint> list = (List) message.obj;
                    BarcodeView barcodeView3 = this.a;
                    BarcodeCallback barcodeCallback2 = barcodeView3.A;
                    if (barcodeCallback2 != null && barcodeView3.z != BarcodeView.DecodeMode.NONE) {
                        barcodeCallback2.possibleResultPoints(list);
                    }
                    return true;
                }
                return false;
            }
        };
        this.C = new C1775250wBk();
        TransmitHandler transmitHandler = new TransmitHandler(callback);
        QmiHandler.setName2(transmitHandler, "BarcodeView_initialize_resultHandler");
        this.D = transmitHandler;
    }
}
