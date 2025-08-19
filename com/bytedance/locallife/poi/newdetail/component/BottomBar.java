package com.bytedance.locallife.poi.newdetail.component;

import X.C1015280cPz;
import X.C15MJ;
import X.C15MM;
import X.InterfaceC20546415Lf;
import X.InterfaceC884460Yg5;
import android.app.Activity;
import android.view.View;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.popupNotice.NoticeExtra;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.poi.experiment.PoiBigFontExperiment;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS265S0300000_42;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class BottomBar implements InterfaceC884460Yg5 {
    public final String LIZ = "poi_page";
    public InterfaceC20546415Lf LIZIZ;
    public DuxPopupNotice LIZJ;
    public View LIZLLL;
    public int LJ;
    public int LJFF;

    @Override // X.InterfaceC884460Yg5
    public final void hide() {
        LIZ(false);
    }

    public final void LIZ(boolean z) {
        DuxPopupNotice duxPopupNotice = this.LIZJ;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        InterfaceC20546415Lf interfaceC20546415Lf = this.LIZIZ;
        if (interfaceC20546415Lf != null) {
            interfaceC20546415Lf.LIZJ(z, false);
        }
    }

    public final void LIZLLL(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C15MJ c15mj = new C15MJ(this, context);
        NoticeExtra noticeExtraLIZIZ = HostServiceUtilsKt.LJJIIZI().LIZIZ();
        if (noticeExtraLIZIZ == null) {
            noticeExtraLIZIZ = new C15MM() { // from class: X.15ML
            };
        }
        Intrinsics.checkNotNull(noticeExtraLIZIZ, "null cannot be cast to non-null type com.bytedance.dux.popupNotice.NoticeExtra");
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(context, noticeExtraLIZIZ);
        builder.setEnableAutoDismiss(false);
        if (PoiBigFontExperiment.LIZ()) {
            builder.setLimitLargeFontScale(true);
        }
        builder.setLeftIconAttrs(AFLambdaS395S0000000_37.get$arr$(41));
        builder.setLeftTextAttrs(new ALambdaS265S0300000_42(c15mj, context, this, 4));
        builder.setRightIconAttrs(new ALambdaS888S0100000_4(this, 106));
        View view = this.LIZLLL;
        if (view != null) {
            builder.setParentView(this.LJ, this.LJFF, 80, view);
            builder.setUseDefaultAnchorView(false);
        }
        DuxPopupNotice duxPopupNoticeBuild = builder.build();
        duxPopupNoticeBuild.show();
        this.LIZJ = duxPopupNoticeBuild;
        InterfaceC20546415Lf interfaceC20546415Lf = this.LIZIZ;
        if (interfaceC20546415Lf != null) {
            interfaceC20546415Lf.LIZIZ();
        }
        LIZIZ("location_float_guide_bar_show", this.LIZ, null, null);
    }

    public final InterfaceC884460Yg5 LIZJ(int i, View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LIZLLL = parentView;
        this.LJ = 0;
        this.LJFF = i;
        return this;
    }

    public static void LIZIZ(String event, String from, String str, String str2) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(from, "from");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", from);
        if (str != null) {
            jSONObject.put("status", str);
        }
        if (str2 != null) {
            jSONObject.put("extra_report_params", str2);
        }
        C1015280cPz.LIZLLL(event, jSONObject);
    }
}
