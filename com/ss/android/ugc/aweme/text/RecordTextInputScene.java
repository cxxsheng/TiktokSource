package com.ss.android.ugc.aweme.text;

import X.C0GR3;
import X.C0GX3;
import X.C1373670lk2;
import X.C1EHD;
import X.C1EHE;
import X.C1EHJ;
import X.InterfaceC680210QfQ;
import X.InterfaceC688550Qss;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene;
import com.ss.android.ugc.aweme.property.ToolAddScTextRootScene;
import com.ss.android.ugc.aweme.views.AutoRTLImageView;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes46.dex */
public final class RecordTextInputScene extends BaseNativeTextInputScene<C1EHJ> implements InterfaceC680210QfQ {
    public final C1EHD A;
    public final ObjectContainer x;
    public AutoRTLImageView y;
    public TextView z;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene
    public final void LLJJIJIL() {
        super.LLJJIJIL();
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.text.RecordTextInputScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1EHE) obj).LIZIZ);
            }
        }), new ALambdaS933S0100000_49(this, 244));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.text.RecordTextInputScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((C1EHE) obj).LIZJ);
            }
        }), new ALambdaS933S0100000_49(this, 245));
    }

    @Override // com.ss.android.ugc.aweme.nativetext.BaseNativeTextInputScene
    public final void initView() {
        super.initView();
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.v___res_0x7f0a91d6);
        this.z = textView;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.z;
        if (textView2 != null) {
            C1373670lk2.LIZLLL(textView2, new ALambdaS880S0100000_49(this, 225));
        }
        AutoRTLImageView autoRTLImageView = (AutoRTLImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.anp);
        this.y = autoRTLImageView;
        if (autoRTLImageView != null) {
            autoRTLImageView.setVisibility(0);
        }
        AutoRTLImageView autoRTLImageView2 = this.y;
        if (autoRTLImageView2 != null) {
            C1373670lk2.LIZLLL(autoRTLImageView2, new ALambdaS880S0100000_49(this, 226));
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1EHD] */
    public RecordTextInputScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.x = diContainer;
        if (ToolAddScTextRootScene.LIZ()) {
            disableSupportRestore();
            disableSceneRestore();
        }
        this.A = new C0GR3() { // from class: X.1EHD
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4 && this.a.isVisible()) {
                    ((C1EHJ) this.a.getUiActions()).a.invoke(Boolean.TRUE, this.a.y);
                    return true;
                }
                return false;
            }
        };
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C0GX3 c0gx3;
        C0GX3 c0gx32;
        super.onActivityCreated(bundle);
        if (requireActivity() instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
            if ((componentCallbacks2RequireActivity instanceof C0GX3) && (c0gx32 = (C0GX3) componentCallbacks2RequireActivity) != null) {
                c0gx32.LJJLIL(this.A);
                return;
            }
            return;
        }
        Object objLJII = this.x.LJII(null, InterfaceC688550Qss.class);
        if (!(objLJII instanceof C0GX3) || (c0gx3 = (C0GX3) objLJII) == null) {
            return;
        }
        c0gx3.LJJLIL(this.A);
    }
}
