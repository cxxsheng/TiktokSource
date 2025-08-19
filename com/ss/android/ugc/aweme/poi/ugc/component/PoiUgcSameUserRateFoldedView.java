package com.ss.android.ugc.aweme.poi.ugc.component;

import X.C0W7D;
import X.C0XNL;
import X.C1829410xb6;
import X.C1908620zer;
import X.C1908630zes;
import X.C1IWM;
import X.C2226408h9;
import X.C510910Ju2;
import X.C835670Wja;
import Y.AObjectS174S0100000_37;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.newdetail.widget.PoiRepeatTextureBgView;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.PoiUgcUiHelperKt;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS136S0101000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiUgcSameUserRateFoldedView extends BaseDitoView<C1908630zes> {
    public C2226408h9 A;
    public int B;
    public int C;
    public int D;
    public String E;
    public boolean F;
    public boolean G;
    public Map<Integer, View> v;
    public PoiRepeatTextureBgView w;
    public FrameLayout x;
    public FrameLayout y;
    public PoiBundle z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJIL() {
        super.LJJIL();
        if (!this.F) {
            LJJJLZIJ("show_same_people_more_comment_button");
            this.F = true;
        }
    }

    public final void LJJJLIIL() {
        getDataCenter().LJJJJZ(1, "handle_space_divider").setValue(new JSONObject());
    }

    public final void LJJJZ() {
        RecyclerView recyclerView = getDitoViewModel().a.l;
        if (recyclerView == null || recyclerView.getItemAnimator() == null) {
            C1829410xb6 c1829410xb6 = new C1829410xb6();
            c1829410xb6.setRemoveDuration(120L);
            c1829410xb6.setAddDuration(120L);
            c1829410xb6.setMoveDuration(0L);
            c1829410xb6.setChangeDuration(0L);
            if (recyclerView != null) {
                recyclerView.setItemAnimator(c1829410xb6);
            }
        }
    }

    public final void LJJJLL() {
        int i;
        int i2;
        ViewGroup.LayoutParams layoutParams;
        C1908620zer c1908620zerLIZJ;
        C1908620zer c1908620zerLIZJ2;
        PoiBundle poiBundle = this.z;
        int iLIZ = 0;
        if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.POI.getValue()) {
            return;
        }
        C1908630zes model = getModel();
        if (model != null && (c1908620zerLIZJ2 = model.LIZJ()) != null) {
            i = c1908620zerLIZJ2.LJI;
        } else {
            i = 0;
        }
        C1908630zes model2 = getModel();
        if (model2 != null && (c1908620zerLIZJ = model2.LIZJ()) != null) {
            i2 = c1908620zerLIZJ.LJII;
        } else {
            i2 = 0;
        }
        if (this.G && i >= 1 && i2 >= 1 && i - 1 == i2) {
            iLIZ = DimensUtilKt.LIZ(16);
        }
        FrameLayout frameLayout = this.y;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (frameLayout != null) {
            layoutParams = frameLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = iLIZ;
        }
        FrameLayout frameLayout2 = this.y;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, marginLayoutParams);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        C2226408h9 c2226408h9;
        String strLIZIZ;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        C1IWM c1iwm;
        C1IWM c1iwm2;
        super.onCreate();
        setBackgroundColor(-1);
        Object obj = getDitoViewModel().z.get("poi_bundle");
        String strLIZIZ2 = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.z = poiBundle;
        Object obj2 = getDitoViewModel().z.get("skin_style");
        if (obj2 instanceof C2226408h9) {
            c2226408h9 = (C2226408h9) obj2;
        } else {
            c2226408h9 = null;
        }
        this.A = c2226408h9;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d29c2, this);
        this.x = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.container);
        this.y = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.e6m);
        this.w = (PoiRepeatTextureBgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0fc_res_0x7f0aac3c);
        DmtStatusView dmtStatusView = (DmtStatusView) LJJJJZI(R.id.y0f);
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
        }
        DmtStatusView dmtStatusView2 = (DmtStatusView) LJJJJZI(R.id.y0f);
        if (dmtStatusView2 != null) {
            dmtStatusView2.setForceLightTheme(Boolean.TRUE);
        }
        getDataCenter().LJJJJZ(1, "remove_same_user_rate_folded_component").observe(this, new C510910Ju2(new ALambdaS921S0100000_37(this, 436)));
        getDataCenter().LIZJ().observe(this, new C510910Ju2(new ALambdaS921S0100000_37(this, 437)));
        getDitoViewModel().g.LJJIJIIJI().observe(this, new AObjectS174S0100000_37(this, 74));
        FrameLayout frameLayout = this.x;
        if (frameLayout != null && this.w != null) {
            Intrinsics.checkNotNull(frameLayout);
            PoiRepeatTextureBgView poiRepeatTextureBgView = this.w;
            Intrinsics.checkNotNull(poiRepeatTextureBgView);
            PoiUgcUiHelperKt.LJ(frameLayout, poiRepeatTextureBgView, this.A);
        }
        C2226408h9 c2226408h92 = this.A;
        if (c2226408h92 != null && (c1iwm2 = c2226408h92.LIZLLL) != null) {
            strLIZIZ = c1iwm2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (!TextUtils.isEmpty(strLIZIZ)) {
            C2226408h9 c2226408h93 = this.A;
            if (c2226408h93 != null && (c1iwm = c2226408h93.LIZLLL) != null) {
                strLIZIZ2 = c1iwm.LIZIZ();
            }
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = C0W7D.LIZ(strLIZIZ2);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060227);
        }
        View viewLJJJJZI = LJJJJZI(R.id.h1__res_0x7f0a37b7);
        if (viewLJJJJZI != null) {
            viewLJJJJZI.setBackground(C835670Wja.LIZ(new ALambdaS136S0101000_37(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, this, 7)));
        }
        View viewLJJJJZI2 = LJJJJZI(R.id.jay);
        if (viewLJJJJZI2 != null) {
            viewLJJJJZI2.setBackground(C835670Wja.LIZ(new ALambdaS136S0101000_37(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, this, 8)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:237:0x039b A[Catch: Exception -> 0x03ed, TryCatch #0 {Exception -> 0x03ed, blocks: (B:205:0x0309, B:207:0x0320, B:208:0x032b, B:209:0x0334, B:211:0x033a, B:213:0x0345, B:214:0x0349, B:216:0x034d, B:218:0x0353, B:219:0x035c, B:221:0x0362, B:223:0x036d, B:224:0x0371, B:226:0x0375, B:228:0x037b, B:230:0x0383, B:232:0x0389, B:234:0x0393, B:235:0x0397, B:248:0x03c1, B:249:0x03cb, B:251:0x03cf, B:252:0x03d3, B:254:0x03d7, B:259:0x03e3, B:260:0x03e5, B:262:0x03e9, B:237:0x039b, B:239:0x039f, B:241:0x03a9, B:243:0x03af, B:245:0x03b9, B:246:0x03bd), top: B:267:0x0309 }] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03c1 A[Catch: Exception -> 0x03ed, TryCatch #0 {Exception -> 0x03ed, blocks: (B:205:0x0309, B:207:0x0320, B:208:0x032b, B:209:0x0334, B:211:0x033a, B:213:0x0345, B:214:0x0349, B:216:0x034d, B:218:0x0353, B:219:0x035c, B:221:0x0362, B:223:0x036d, B:224:0x0371, B:226:0x0375, B:228:0x037b, B:230:0x0383, B:232:0x0389, B:234:0x0393, B:235:0x0397, B:248:0x03c1, B:249:0x03cb, B:251:0x03cf, B:252:0x03d3, B:254:0x03d7, B:259:0x03e3, B:260:0x03e5, B:262:0x03e9, B:237:0x039b, B:239:0x039f, B:241:0x03a9, B:243:0x03af, B:245:0x03b9, B:246:0x03bd), top: B:267:0x0309 }] */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI() {
        /*
            Method dump skipped, instructions count: 1021
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ugc.component.PoiUgcSameUserRateFoldedView.LJJJJI():void");
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.com3.poi104", "com_ss_android_ugc_aweme_poi_ugc_component_PoiUgcSameUserRateFoldedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cc A[Catch: Exception -> 0x00eb, TryCatch #0 {Exception -> 0x00eb, blocks: (B:2:0x0000, B:4:0x0014, B:6:0x0018, B:8:0x001c, B:9:0x001e, B:11:0x0028, B:12:0x0033, B:14:0x003b, B:16:0x0046, B:17:0x004a, B:19:0x004e, B:21:0x0058, B:22:0x005c, B:24:0x006f, B:29:0x007c, B:32:0x0096, B:34:0x00a0, B:36:0x00ac, B:37:0x00b0, B:39:0x00b4, B:41:0x00bc, B:48:0x00d2, B:50:0x00d6, B:51:0x00d8, B:52:0x00db, B:43:0x00c5, B:46:0x00cc), top: B:57:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d2 A[Catch: Exception -> 0x00eb, PHI: r1
      0x00d2: PHI (r1v8 com.ss.android.ugc.aweme.app.event.EventMapBuilder) = (r1v5 com.ss.android.ugc.aweme.app.event.EventMapBuilder), (r1v17 com.ss.android.ugc.aweme.app.event.EventMapBuilder) binds: [B:47:0x00d0, B:45:0x00ca] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x00eb, blocks: (B:2:0x0000, B:4:0x0014, B:6:0x0018, B:8:0x001c, B:9:0x001e, B:11:0x0028, B:12:0x0033, B:14:0x003b, B:16:0x0046, B:17:0x004a, B:19:0x004e, B:21:0x0058, B:22:0x005c, B:24:0x006f, B:29:0x007c, B:32:0x0096, B:34:0x00a0, B:36:0x00ac, B:37:0x00b0, B:39:0x00b4, B:41:0x00bc, B:48:0x00d2, B:50:0x00d6, B:51:0x00d8, B:52:0x00db, B:43:0x00c5, B:46:0x00cc), top: B:57:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLZIJ(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ugc.component.PoiUgcSameUserRateFoldedView.LJJJLZIJ(java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiUgcSameUserRateFoldedView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
        this.B = 1;
        this.C = 1;
        this.D = 10;
        this.E = "";
    }
}
