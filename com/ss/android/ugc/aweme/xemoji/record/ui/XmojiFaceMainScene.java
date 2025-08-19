package com.ss.android.ugc.aweme.xemoji.record.ui;

import X.C0RKT;
import X.C0RKU;
import X.C689040Qtf;
import X.C692300Qyv;
import X.InterfaceC1421105aY;
import X.InterfaceC680210QfQ;
import Y.ACListenerS45S0100000_8;
import Y.AObjectS286S0100000_16;
import Y.AObjectS350S0200000_16;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.xemoji.record.ui.XmojiFaceMainScene;
import com.ss.android.ugc.tools.view.widget.AVAutoRTLImageView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class XmojiFaceMainScene extends Scene implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final C689040Qtf<Boolean> b;
    public final C689040Qtf<C0RKT> c;
    public final C692300Qyv<Function0<RectF>> d;
    public AVAutoRTLImageView e;
    public XmojiFaceMaskView f;
    public TextView g;
    public XmojiRecordView h;
    public int i;
    public final AIEmojiRouteParam j;
    public boolean k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final void LLJJIJIIJIL() {
        if (!this.k) {
            return;
        }
        XmojiRecordView xmojiRecordView = this.h;
        if (xmojiRecordView != null) {
            xmojiRecordView.LIZ();
        }
        XmojiFaceMaskView xmojiFaceMaskView = this.f;
        if (xmojiFaceMaskView != null) {
            xmojiFaceMaskView.f = true;
            xmojiFaceMaskView.invalidate();
        }
        this.k = false;
    }

    public final void LLJJIJIL() {
        if (this.k || !((Boolean) ((C689040Qtf) this.a.LJII("agreementAuthorized", C692300Qyv.class)).getValue()).booleanValue()) {
            return;
        }
        XmojiRecordView xmojiRecordView = this.h;
        if (xmojiRecordView != null) {
            xmojiRecordView.LIZIZ();
        }
        XmojiFaceMaskView xmojiFaceMaskView = this.f;
        if (xmojiFaceMaskView != null) {
            xmojiFaceMaskView.f = false;
            xmojiFaceMaskView.invalidate();
        }
        this.k = true;
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        AVAutoRTLImageView aVAutoRTLImageView = (AVAutoRTLImageView) requireViewById(R.id.lj2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(aVAutoRTLImageView, new ACListenerS45S0100000_8(this, 79));
        this.e = aVAutoRTLImageView;
        this.b.observe(this, new AObjectS286S0100000_16(this, 581));
        this.f = (XmojiFaceMaskView) requireViewById(R.id.ytn);
        XmojiRecordView xmojiRecordView = (XmojiRecordView) requireViewById(R.id.vf_);
        xmojiRecordView.setRecordListener(new InterfaceC1421105aY() { // from class: X.0RKS
            @Override // X.InterfaceC1421105aY
            public final void shotScreen() {
                XmojiFaceMainScene xmojiFaceMainScene = this.LIZ;
                if (xmojiFaceMainScene.k) {
                    ((C0RKU) xmojiFaceMainScene.a.LJII(null, C0RKU.class)).i3();
                }
            }
        });
        ((C0RKU) this.a.LJII(null, C0RKU.class)).C91().observe(this, new AObjectS350S0200000_16(this, xmojiRecordView, 62));
        this.h = xmojiRecordView;
        this.g = (TextView) requireViewById(R.id._1ji_res_0x7f0ab33e);
        this.d.LJFF(new ALambdaS847S0100000_16(this, 1105));
        this.c.observe(this, new AObjectS286S0100000_16(this, 582));
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.j != null) {
            i = R.layout.__res_0x7f0d0210;
        } else {
            i = R.layout.__res_0x7f0d4515;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public XmojiFaceMainScene(ObjectContainer diContainer, C692300Qyv enableTopMarginEvent, C692300Qyv faceDetectState, C692300Qyv faceMaskRectProvider) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(enableTopMarginEvent, "enableTopMarginEvent");
        Intrinsics.checkNotNullParameter(faceDetectState, "faceDetectState");
        Intrinsics.checkNotNullParameter(faceMaskRectProvider, "faceMaskRectProvider");
        this.a = diContainer;
        this.b = enableTopMarginEvent;
        this.c = faceDetectState;
        this.d = faceMaskRectProvider;
        diContainer.LJII(null, ShortVideoContext.class);
        this.j = (AIEmojiRouteParam) diContainer.LJIILIIL(null, AIEmojiRouteParam.class);
    }
}
