package com.ss.android.ugc.aweme.location.permission;

import X.AnonymousClass0979;
import X.C15LY;
import X.C20547915Lu;
import X.C20726815wt;
import X.C884450Yg4;
import X.InterfaceC20546415Lf;
import X.InterfaceC884460Yg5;
import android.app.Activity;
import android.view.View;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS265S0300000_42;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class BottomBar implements InterfaceC884460Yg5 {
    public final String LIZ;
    public final Cert LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public InterfaceC20546415Lf LJ;
    public DuxPopupNotice LJFF;
    public View LJI;
    public String LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;

    @Override // X.InterfaceC884460Yg5
    public final void hide() {
        LIZ(false);
    }

    public final void LIZIZ(C884450Yg4 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJ = callback;
    }

    public final void LIZJ(String param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LJII = param;
    }

    public final void LIZ(boolean z) {
        DuxPopupNotice duxPopupNotice = this.LJFF;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        InterfaceC20546415Lf interfaceC20546415Lf = this.LJ;
        if (interfaceC20546415Lf != null) {
            interfaceC20546415Lf.LIZJ(z, false);
        }
    }

    public final void LIZLLL(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C20547915Lu c20547915Lu = new C20547915Lu(this, context);
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(context, C20726815wt.LIZIZ);
        builder.setEnableAutoDismiss(false);
        if (AnonymousClass0979.LIZ()) {
            builder.setLimitLargeFontScale(true);
        }
        builder.setLeftIconAttrs(AFLambdaS378S0000000_20.get$arr$(161));
        builder.setLeftTextAttrs(new ALambdaS265S0300000_42(c20547915Lu, context, this, 7));
        builder.setRightIconAttrs(new ALambdaS901S0100000_17(this, 88));
        View view = this.LJI;
        if (view != null) {
            builder.setParentView(this.LJIIIIZZ, this.LJIIIZ, 80, view);
            builder.setUseDefaultAnchorView(false);
        }
        DuxPopupNotice duxPopupNoticeBuild = builder.build();
        duxPopupNoticeBuild.show();
        this.LJFF = duxPopupNoticeBuild;
        InterfaceC20546415Lf interfaceC20546415Lf = this.LJ;
        if (interfaceC20546415Lf != null) {
            interfaceC20546415Lf.LIZIZ();
        }
        C15LY.LIZ("location_float_guide_bar_show", this.LIZ, null, this.LJII);
    }

    public BottomBar(String enterFrom, TokenCert locationCert, String str, String str2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(locationCert, "locationCert");
        this.LIZ = enterFrom;
        this.LIZIZ = locationCert;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
