package com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.foodtaketout;

import X.C08X5;
import X.C1027220cjF;
import X.C1027860ckH;
import X.C1028280ckx;
import X.C1029030cmA;
import X.C618510O7q;
import android.app.Activity;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.ab.DisableShowFoodTakeoutAnchorSetting;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.foodtakeout.ECFoodTakeoutAnchorCache;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.foodtakeout.UpdateFailReason;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ECFoodTakeoutAnchor extends BaseFeedsAnchor {
    public AnchorInfo A;
    public boolean B;
    public UpdateFailReason C;
    public String D;
    public final Activity x;
    public final String y;
    public C1029030cmA z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJ() {
        super.LJ();
        LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onDestroyView() {
        super.onDestroyView();
        LJJIFFI();
    }

    public final void LJJIFFI() {
        String aid;
        Aweme aweme = this.l;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        TypeIntrinsics.asMutableMap(ECFoodTakeoutAnchorCache.LIZ).remove(aid);
        this.C = UpdateFailReason.None;
        this.B = false;
        this.D = "";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        if (LJJI()) {
            C1027220cjF.LIZIZ().logCommerceEvents("product_entrance_show", C1028280ckx.LIZ.LIZ(this.l, "c70244.d100508", this.a, this.z, "video_cart_tag", this.y));
        }
    }

    public final boolean LJJI() {
        String authorUid;
        Integer numLIZ;
        if (((Boolean) DisableShowFoodTakeoutAnchorSetting.LIZ.getValue()).booleanValue()) {
            return false;
        }
        Aweme aweme = this.l;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        if (TextUtils.equals(authorUid, C618510O7q.LIZ.getCurrentUserId())) {
            return true;
        }
        C1029030cmA c1029030cmA = this.z;
        if (c1029030cmA == null || (numLIZ = c1029030cmA.LIZ()) == null || numLIZ.intValue() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LIZLLL() throws JSONException {
        String strLIZLLL;
        super.LIZLLL();
        if (!LJJI()) {
            return;
        }
        C1029030cmA c1029030cmA = this.z;
        String aid = null;
        if (c1029030cmA != null) {
            strLIZLLL = c1029030cmA.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        if (strLIZLLL == "POST") {
            return;
        }
        Aweme aweme = this.l;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        if (((LinkedHashMap) ECFoodTakeoutAnchorCache.LIZ).get(aid) == null) {
            this.B = true;
            ECFoodTakeoutAnchorCache.LJ(this.l, this.a, new ALambdaS855S0100000_24(this, 417), new ALambdaS961S0100000_24(this, 37));
        }
    }

    public final void LJJII() {
        String aid;
        String extra;
        AnchorInfo anchorInfo;
        Aweme aweme = this.l;
        C1029030cmA c1029030cmA = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        AnchorInfo anchorInfo2 = (AnchorInfo) ((LinkedHashMap) ECFoodTakeoutAnchorCache.LIZ).get(aid);
        this.A = anchorInfo2;
        if (anchorInfo2 == null) {
            Aweme aweme2 = this.l;
            if (aweme2 != null) {
                anchorInfo = aweme2.getAnchorInfo();
            } else {
                anchorInfo = null;
            }
            this.A = anchorInfo;
        }
        AnchorInfo anchorInfo3 = this.A;
        if (anchorInfo3 != null && (extra = anchorInfo3.getExtra()) != null) {
            try {
                c1029030cmA = (C1029030cmA) GsonProtectorUtils.fromJson(new Gson(), extra, new TypeToken<C1029030cmA>() { // from class: X.0clz
                }.getType());
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.pu.ext1.foo2.ecf13", "uanci", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        this.z = c1029030cmA;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        String openUrl;
        super.onClick(view);
        AnchorInfo anchorInfo = this.A;
        if (anchorInfo != null && (openUrl = anchorInfo.getOpenUrl()) != null) {
            C1028280ckx.LIZ.LIZIZ("c70244.d100508", this.x, openUrl, this.y, this.a, "video_cart_tag", this.l, this.z);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        String logExtra;
        int i;
        String aid;
        String authorUid;
        Integer numValueOf;
        String strLJ;
        String strLJIIIIZZ;
        String requestId;
        String strLJFF;
        Long lLJI;
        AwemeRawAd awemeRawAdLIZIZ;
        Long creativeId;
        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
        C1027860ckH c1027860ckHLIZ = C1028280ckx.LIZ.LIZ(this.l, "c70244.d100508", this.a, this.z, "video_cart_tag", this.y);
        AnchorInfo anchorInfo = this.A;
        if (anchorInfo != null) {
            logExtra = anchorInfo.getLogExtra();
        } else {
            logExtra = null;
        }
        c1027860ckHLIZ.LJLJJL = logExtra;
        iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_click", c1027860ckHLIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.B) {
            linkedHashMap.put("status", "requesting");
        } else {
            UpdateFailReason updateFailReason = this.C;
            if (updateFailReason == UpdateFailReason.None) {
                linkedHashMap.put("status", "anchor_req_success");
            } else if (updateFailReason != UpdateFailReason.GET_STORE_LIST_PARAMS_INVALID && updateFailReason != UpdateFailReason.GET_STORE_LIST_REQUEST_FAIL && updateFailReason != UpdateFailReason.GET_STORE_LIST_RESP_DATA_NULL && updateFailReason != UpdateFailReason.GET_STORE_LIST_RESP_LIST_EMPTY && updateFailReason != UpdateFailReason.ADDRESS_FROM_LBS_INVALID) {
                if (updateFailReason != UpdateFailReason.UPDATE_ANCHOR_REQUEST_FAIL && updateFailReason != UpdateFailReason.UPDATE_ANCHOR_RESP_INVALID && updateFailReason != UpdateFailReason.UPDATE_ANCHOR_RESP_DATA_NULL) {
                    linkedHashMap.put("status", "other");
                } else {
                    linkedHashMap.put("status", "anchor_req_failed");
                }
            } else {
                linkedHashMap.put("status", "lbs_req_failed");
            }
        }
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, Integer.valueOf(this.C.getReason()));
        if (!this.B && this.C == UpdateFailReason.None) {
            i = 0;
        } else {
            i = 1;
        }
        linkedHashMap.put("is_downgrade", Integer.valueOf(i));
        C1027860ckH c1027860ckH = new C1027860ckH();
        c1027860ckH.LJ = this.y;
        Aweme aweme = this.l;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1027860ckH.LJFF = aid;
        Aweme aweme2 = this.l;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1027860ckH.LJI = authorUid;
        Aweme aweme3 = this.l;
        if (aweme3 != null) {
            numValueOf = Integer.valueOf(aweme3.getFollowStatus());
        } else {
            numValueOf = null;
        }
        c1027860ckH.LJIILLIIL = numValueOf;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via((View) this.a);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        c1027860ckH.LJLILLLLZI = btmSDK.createReportParams("c70244.d100508", pageFinderVia);
        C1029030cmA c1029030cmA = this.z;
        if (c1029030cmA != null) {
            strLJ = c1029030cmA.LJ();
        } else {
            strLJ = null;
        }
        c1027860ckH.LJJII = strLJ;
        C1029030cmA c1029030cmA2 = this.z;
        if (c1029030cmA2 != null) {
            strLJIIIIZZ = c1029030cmA2.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        c1027860ckH.LJLIL = strLJIIIIZZ;
        c1027860ckH.LJJJJIZL = Integer.valueOf(AnchorBusinessType.EC_FOOD_TAKEOUT_ANCHOR.getTYPE());
        Aweme aweme4 = this.l;
        if (aweme4 != null) {
            requestId = aweme4.getRequestId();
        } else {
            requestId = null;
        }
        c1027860ckH.LJJLIIIJ = requestId;
        c1027860ckH.LJJIIJ = "video_cart_tag";
        C1029030cmA c1029030cmA3 = this.z;
        if (c1029030cmA3 != null) {
            strLJFF = c1029030cmA3.LJFF();
        } else {
            strLJFF = null;
        }
        c1027860ckH.LJIIJJI = strLJFF;
        C1029030cmA c1029030cmA4 = this.z;
        if (c1029030cmA4 != null) {
            lLJI = c1029030cmA4.LJI();
        } else {
            lLJI = null;
        }
        c1027860ckH.LJIIL = lLJI;
        c1027860ckH.LJLIIIL = C618510O7q.LIZ.getCurrentUserId();
        Aweme aweme5 = this.l;
        if (aweme5 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme5)) != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            c1027860ckH.LJJIIZI = String.valueOf(creativeId.longValue());
        }
        linkedHashMap.put("group_id", c1027860ckH.LJFF);
        linkedHashMap.put("product_id", c1027860ckH.LJJII);
        linkedHashMap.put("sub_product_id", c1027860ckH.LJLIL);
        linkedHashMap.put("enter_from", c1027860ckH.LJ);
        if (!TextUtils.isEmpty(this.D)) {
            linkedHashMap.put("log_id", this.D);
        }
        ApmAgent.monitorEvent("ec_food_takeout_video_anchor_schema_open_ret", new JSONObject(linkedHashMap), new JSONObject(new LinkedHashMap()), null);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) throws Resources.NotFoundException {
        super.LJIILLIIL(jSONObject, aweme);
        LJJII();
        if (LJJI()) {
            this.j.setVisibility(8);
            this.k.setVisibility(8);
            if (TextUtils.isEmpty(this.d.getText())) {
                this.d.setText("外卖");
            }
        } else {
            this.a.setVisibility(8);
        }
        if (C08X5.LIZIZ()) {
            float f = 6;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.t5__res_0x7f0a8427).setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            float fLIZ = C08X5.LIZ();
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(20 * fLIZ);
            float f2 = 14 * fLIZ;
            int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(f2);
            int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(f2);
            int iRoundToInt4 = MathKt__MathJVMKt.roundToInt(10 * fLIZ);
            this.b.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (iRoundToInt - 20) + 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            this.b.requestLayout();
            this.d.setTextSize(1, iRoundToInt2);
            this.f.setTextSize(1, iRoundToInt3);
            if (this.c.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                float f3 = iRoundToInt;
                layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams2);
            }
            ViewGroup.LayoutParams layoutParams3 = this.e.getLayoutParams();
            layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, MathKt__MathJVMKt.roundToInt(fLIZ), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iRoundToInt4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECFoodTakeoutAnchor(ViewGroup parent, Activity activity, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.x = activity;
        this.y = str;
        this.C = UpdateFailReason.None;
    }
}
