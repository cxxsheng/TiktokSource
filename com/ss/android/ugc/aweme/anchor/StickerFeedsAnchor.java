package com.ss.android.ugc.aweme.anchor;

import X.AnonymousClass0861;
import X.AnonymousClass0862;
import X.C1091570eP2;
import X.C1326250kVY;
import X.C1338760kpj;
import X.C1340460ksT;
import X.C1343770kxo;
import X.C1384390m1K;
import X.C16EO;
import X.C1972707hK;
import X.C460350Hug;
import X.InterfaceC818030VwE;
import X.RunnableC1340450ksS;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS22S0101000_4;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.anchor.StickerFeedsAnchor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.anchor.tools.ToolsDoubleLineAnchor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CreativeStickerAnchorConfig;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools_detail.ToolsDetailRouteServiceImpl;
import com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.AnchorStyleInfo;
import com.ss.ugc.aweme.AwemeAigcStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class StickerFeedsAnchor extends ToolsDoubleLineAnchor implements InterfaceC818030VwE {
    public final Activity B;
    public final String C;
    public final C1384390m1K D;
    public boolean E;
    public boolean F;
    public final String G;
    public final String H;
    public int H0;
    public final String I;

    /* renamed from: J, reason: collision with root package name */
    public String f8602J;
    public JSONObject K;
    public final String L;
    public final Lazy L0;
    public final String M;
    public final String N;

    /* renamed from: O, reason: collision with root package name */
    public final String f8603O;
    public final String P;
    public final RunnableC1340450ksS P0;
    public final String Q;
    public final LinearLayout R;
    public final ImageView S;
    public final DmtTextView T;
    public final DmtTextView U;
    public final TransmitHandler V;
    public final AnonymousClass0862 V0;
    public String W;

    /* renamed from: X, reason: collision with root package name */
    public String f8604X;

    /* renamed from: Y, reason: collision with root package name */
    public String f8605Y;
    public int Z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.tools.ToolsDoubleLineAnchor
    public final C1340460ksT LJJIFFI() {
        return (C1340460ksT) this.L0.getValue();
    }

    @Override // X.InterfaceC818030VwE
    public final void LJI() {
        this.d.setGravity(17);
        LJIIIZ();
        this.E = this.D.LIZIZ();
        this.F = false;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", LJJIIJZLJL("", "", "anchor_entrance_show", false), "com.ss.android.ugc.aweme.anchor.StickerFeedsAnchor", "com.ss.android.ugc.aweme.anchor.StickerFeedsAnchor", "mobAnchorShowRealImpl", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.tools.ToolsDoubleLineAnchor
    public final boolean LJJI() {
        Aweme aweme;
        if (LJJIFFI().LIZJ() && this.v != QUIModuleBusinessScene.COMMENT) {
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!LJJIIZ() && ((aweme = this.l) == null || aweme.hasImageSticker != 1)) {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC818030VwE
    public final void LIZIZ() {
        NewFaceStickerBean stickerEntranceInfo;
        boolean z;
        String strOptString;
        Aweme aweme = this.l;
        if (aweme != null && (stickerEntranceInfo = aweme.getStickerEntranceInfo()) != null) {
            C1343770kxo c1343770kxo = C1343770kxo.LIZIZ;
            if (!c1343770kxo.LJFF() && this.D.LIZIZ()) {
                z = true;
            } else {
                z = false;
            }
            this.E = z;
            this.F = true;
            DmtTextView dmtTextView = this.f;
            ImageView imageView = this.e;
            DmtTextView dmtTextView2 = this.d;
            RemoteImageView remoteImageView = this.c;
            Context context = dmtTextView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1343770kxo.LJIIJ(dmtTextView, imageView, dmtTextView2, remoteImageView, c1343770kxo.LJ(stickerEntranceInfo.userCount, context), stickerEntranceInfo.iconUrl);
            String str = "";
            JSONObject jSONObjectLJJIIJZLJL = LJJIIJZLJL("", "", "show_anchor_popup", false);
            JSONObject jSONObject = this.f8671m;
            if (jSONObject != null && (strOptString = jSONObject.optString("request_id")) != null) {
                str = strOptString;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_anchor_popup", jSONObjectLJJIIJZLJL.put("impr_id", str), "com.ss.android.ugc.aweme.anchor.StickerFeedsAnchor", "com.ss.android.ugc.aweme.anchor.StickerFeedsAnchor", "switchToCreationGuide", "()V", "0");
        }
    }

    public final String LJJIIJ() {
        String strOptString;
        JSONObject jSONObjectLIZLLL;
        String strOptString2;
        JSONObject jSONObject = this.f8671m;
        if (jSONObject == null || (strOptString = jSONObject.optString("request_id")) == null) {
            strOptString = "";
        }
        if (Intrinsics.areEqual(strOptString, "") && (jSONObjectLIZLLL = ISearchService.Companion.LIZ(ISearchService.LIZ).LLZZJLIL().LIZLLL(this.B, this.l)) != null && (strOptString2 = jSONObjectLIZLLL.optString("log_pb")) != null) {
            return strOptString2;
        }
        LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId(strOptString);
        String strLIZ = C1972707hK.LIZ.LIZ(logPbBean);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "formatLogPb(...)");
        return strLIZ;
    }

    public final boolean LJJIIZ() {
        String str;
        JSONObject jSONObjectString2JSONObject;
        String string;
        String string2;
        String string3;
        AnchorInfo anchorInfo;
        AnchorStyleInfo anchorStyleInfo;
        Aweme aweme = this.l;
        String string4 = null;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (anchorStyleInfo = anchorInfo.styleInfo) != null) {
            str = anchorStyleInfo.extra;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Json json = Json.INSTANCE;
            JSONObject jSONObjectString2JSONObject2 = json.string2JSONObject(str);
            if (jSONObjectString2JSONObject2 != null && jSONObjectString2JSONObject2.has(this.L) && (jSONObjectString2JSONObject = json.string2JSONObject(JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject2, this.L))) != null) {
                if (jSONObjectString2JSONObject.has(this.N) && jSONObjectString2JSONObject.has(this.f8603O)) {
                    string = JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, this.N);
                    string2 = JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, this.f8603O);
                } else {
                    string = null;
                    string2 = null;
                }
                if (jSONObjectString2JSONObject.has(this.P) && jSONObjectString2JSONObject.has(this.Q)) {
                    string4 = JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, this.P);
                    string3 = JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, this.Q);
                } else {
                    string3 = null;
                }
                if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                    if (TextUtils.isEmpty(string4)) {
                        return false;
                    }
                    if (TextUtils.isEmpty(string3)) {
                        return false;
                    }
                }
                return true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.an.sti5", "istapro4", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i(this.H, e.getMessage());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0109 A[Catch: Exception -> 0x019a, TryCatch #2 {Exception -> 0x019a, blocks: (B:23:0x0079, B:25:0x0083, B:30:0x00a6, B:55:0x00f1, B:57:0x00fa, B:59:0x0100, B:76:0x014d, B:78:0x0151, B:80:0x015a, B:81:0x0161, B:83:0x0167, B:86:0x0171, B:88:0x0175, B:90:0x0179, B:92:0x017f, B:94:0x0187, B:96:0x0192, B:98:0x0196, B:60:0x0109, B:62:0x0111, B:64:0x0119, B:66:0x011d, B:68:0x0129, B:69:0x0134, B:71:0x013f, B:72:0x0143, B:54:0x00e5, B:29:0x0099, B:27:0x0091), top: B:107:0x0079, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0151 A[Catch: Exception -> 0x019a, TryCatch #2 {Exception -> 0x019a, blocks: (B:23:0x0079, B:25:0x0083, B:30:0x00a6, B:55:0x00f1, B:57:0x00fa, B:59:0x0100, B:76:0x014d, B:78:0x0151, B:80:0x015a, B:81:0x0161, B:83:0x0167, B:86:0x0171, B:88:0x0175, B:90:0x0179, B:92:0x017f, B:94:0x0187, B:96:0x0192, B:98:0x0196, B:60:0x0109, B:62:0x0111, B:64:0x0119, B:66:0x011d, B:68:0x0129, B:69:0x0134, B:71:0x013f, B:72:0x0143, B:54:0x00e5, B:29:0x0099, B:27:0x0091), top: B:107:0x0079, inners: #3 }] */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.tools.ToolsDoubleLineAnchor, com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.anchor.StickerFeedsAnchor.LIZLLL():void");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) throws JSONException {
        if (this.E && !Intrinsics.areEqual("general_search", this.C)) {
            String strLJIIJ = C16EO.LJIIJ(this.l);
            Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getDistributeTypeDes(...)");
            int i = 1;
            JSONObject jSONObjectLJJIIJZLJL = LJJIIJZLJL(strLJIIJ, "click_anchor", "enter_prop_detail", true);
            jSONObjectLJJIIJZLJL.put("is_hint", this.F ? 1 : 0);
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            if (C460350Hug.LIZ(application) || PadCommonServiceImpl.LIZJ().isPad()) {
                i = 0;
            }
            jSONObjectLJJIIJZLJL.put("is_half_screen", i);
            TrackerAttributionWrapper.LJ("enter_prop_detail", "com.ss.android.ugc.aweme.anchor.StickerFeedsAnchor", "com.ss.android.ugc.aweme.anchor.StickerFeedsAnchor", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0", jSONObjectLJJIIJZLJL);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", LJJIIJZLJL("", "click_anchor", "anchor_entrance_click", false), "com.ss.android.ugc.aweme.anchor.StickerFeedsAnchor", "com.ss.android.ugc.aweme.anchor.StickerFeedsAnchor", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        String str;
        AnchorInfo anchorInfo;
        String id;
        Bundle extras;
        AwemeAigcStruct awemeAigcStruct;
        super.onClick(view);
        Aweme aweme = this.l;
        if (aweme != null) {
            String str2 = this.C;
            String str3 = "";
            boolean z = true;
            if (str2 == null || Intrinsics.areEqual(str2, "personal_homepage") || (((awemeAigcStruct = aweme.aigcInfo) != null && awemeAigcStruct.isStickerAigc == 1) || this.E || view == null)) {
                ToolsDetailRouteService toolsDetailRouteServiceLJI = ToolsDetailRouteServiceImpl.LJI();
                Activity activity = this.B;
                Bundle bundle = new Bundle();
                if (this.F) {
                    bundle.putString("new_selected_method", this.G);
                }
                if (C1338760kpj.LIZIZ(view) == null) {
                    z = false;
                }
                String string = this.d.getText().toString();
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                bundle.putString("is_feed_video_anchor", str);
                bundle.putString("previous_page", this.C);
                bundle.putString("shoot_previous_page", this.C);
                bundle.putString("from_anchor", ProfileManager.VERSION);
                Intent intent = this.B.getIntent();
                if (intent != null && (extras = intent.getExtras()) != null) {
                    String string2 = extras.getString("activity_video_type");
                    if (string2 != null) {
                        bundle.putString("activity_video_type", string2);
                    }
                    String string3 = extras.getString("activity_extra_json");
                    if (string3 != null) {
                        bundle.putString("activity_extra_json", string3);
                    }
                    String string4 = extras.getString("activity_mob_json");
                    if (string4 != null) {
                        bundle.putString("activity_mob_json", string4);
                    }
                }
                C1326250kVY.LJ(bundle, this.C, new JSONObject());
                if (Intrinsics.areEqual("general_search", this.C)) {
                    JSONObject jSONObjectLIZLLL = ISearchService.Companion.LIZ(ISearchService.LIZ).LLZZJLIL().LIZLLL(this.B, this.l);
                    if (jSONObjectLIZLLL != null) {
                        bundle.putString("prop_search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL));
                    }
                    String str4 = this.C;
                    if (str4 != null) {
                        bundle.putString("enter_from", str4);
                    }
                }
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                bundle.putString("from_group_id", aid);
                bundle.putLong("enter_timestamp", System.currentTimeMillis());
                Aweme aweme2 = this.l;
                if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null && (id = anchorInfo.getId()) != null) {
                    str3 = id;
                }
                bundle.putString("from_anchor_prop_id", str3);
                bundle.putString("anchor_title", string);
                toolsDetailRouteServiceLJI.LIZIZ(activity, aweme, bundle, LJJIIJ(), this.f8602J, null);
                return;
            }
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("");
            builder.LIZJ("shoot_way", "prop_page");
            builder.LIZJ("enter_method", "click_anchor");
            builder.LIZJ("prop_selected_from", "prop_page");
            SharePackage sharePackage = new SharePackage(builder);
            C1091570eP2 c1091570eP2 = new C1091570eP2(aweme, str2, this.G, 4);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1091570eP2.execute(context, sharePackage);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.tools.ToolsDoubleLineAnchor
    public final void LJJIII(String msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LJJI()) {
            return;
        }
        IAVMobService iAVMobServiceProvideMobService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideMobService();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("success", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("msg", msg);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "prop");
        iAVMobServiceProvideMobService.onEventV3("tools_double_line_anchor_show", eventMapBuilderNewBuilder.builder());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.0ksS] */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0862] */
    public StickerFeedsAnchor(ViewGroup parent, Activity activity, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.B = activity;
        this.C = str;
        C1384390m1K c1384390m1K = (C1384390m1K) CreativeStickerAnchorConfig.LIZIZ.getValue();
        this.D = c1384390m1K;
        this.E = c1384390m1K.LIZIZ();
        this.G = "click_hint_prop_anchor";
        this.H = "StickerFeedsAnchor";
        this.I = "task_prop";
        this.L = "sticker_gold_coin";
        this.M = "after_time";
        this.N = "begin_gold_icon";
        this.f8603O = "begin_reward_text";
        this.P = "gold_icon";
        this.Q = "reward_text";
        this.R = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.pi4);
        this.S = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.m38);
        this.T = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.j6f);
        this.U = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._1n__res_0x7f0ab400);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StickerFeedsAnchor_<init>_mHandler");
        this.V = transmitHandler;
        this.L0 = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(64));
        this.P0 = new Runnable() { // from class: X.0ksS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str2 = this.a.H;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("runnable : showGoldIconAndTextRunnable, goldIcon = ");
                sb.append(this.a.W);
                sb.append(", rewardText = ");
                sb.append(this.a.f8604X);
                ALog.i(str2, StringBuilderCache.release(sb));
                StickerFeedsAnchor stickerFeedsAnchor = this.a;
                stickerFeedsAnchor.LJJIIZI(stickerFeedsAnchor.W, stickerFeedsAnchor.f8604X, true);
            }
        };
        this.V0 = new Runnable() { // from class: X.0862
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int height;
                int i;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
                valueAnimatorOfFloat.setDuration(400L);
                DmtTextView dmtTextView = this.a.U;
                if (dmtTextView != null) {
                    height = dmtTextView.getHeight();
                } else {
                    height = 0;
                }
                int i2 = -height;
                DmtTextView dmtTextView2 = this.a.U;
                if (dmtTextView2 != null) {
                    dmtTextView2.setVisibility(0);
                }
                DmtTextView dmtTextView3 = this.a.U;
                if (dmtTextView3 != null) {
                    ViewGroup.LayoutParams layoutParams = dmtTextView3.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        i = marginLayoutParams.leftMargin;
                    } else {
                        i = 0;
                    }
                    this.a.getClass();
                    AnonymousClass0861.LIZ(dmtTextView3, i, i2, 0, 12);
                }
                DmtTextView dmtTextView4 = this.a.U;
                if (dmtTextView4 != null) {
                    dmtTextView4.setAlpha(0.0f);
                }
                DmtTextView dmtTextView5 = this.a.U;
                if (dmtTextView5 != null) {
                    dmtTextView5.requestLayout();
                }
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS22S0101000_4(i2, this.a, 2));
                valueAnimatorOfFloat.start();
            }
        };
    }

    public final void LJJIIZI(String str, String str2, boolean z) {
        DmtTextView dmtTextView;
        Video video;
        String string;
        int i;
        int i2;
        int i3;
        int height;
        int i4;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        String str3 = this.H;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showGoldIconAndText is called, goldIcon = ");
        sb.append(str);
        sb.append(", rewardText = ");
        sb.append(str2);
        ALog.i(str3, StringBuilderCache.release(sb));
        if (this.S != null && this.T != null && this.R != null) {
            if (str != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                lightenImageRequestBuilderLoad.intoImageView(this.S);
                lightenImageRequestBuilderLoad.display();
            }
            this.T.setText(str2);
            this.T.setContentDescription(str2);
            if (z) {
                Aweme aweme = this.l;
                if (aweme != null && (video = aweme.getVideo()) != null && video.getDuration() > 400) {
                    if (this.S != null && this.T != null && this.R != null) {
                        this.S.measure(View.MeasureSpec.makeMeasureSpec(DimensUtilKt.getDp(13), 1073741824), View.MeasureSpec.makeMeasureSpec(DimensUtilKt.getDp(13), 1073741824));
                        Paint paint = new Paint();
                        paint.setTextSize(this.T.getTextSize());
                        CharSequence text = this.T.getText();
                        if (text == null || (string = text.toString()) == null) {
                            string = "";
                        }
                        float fMeasureText = paint.measureText(string);
                        this.T.getLayoutParams().width = (int) fMeasureText;
                        ViewGroup.LayoutParams layoutParams = this.S.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            i = marginLayoutParams4.leftMargin;
                        } else {
                            i = 0;
                        }
                        int measuredWidth = i + this.S.getMeasuredWidth();
                        ViewGroup.LayoutParams layoutParams2 = this.S.getLayoutParams();
                        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                            i2 = marginLayoutParams3.rightMargin;
                        } else {
                            i2 = 0;
                        }
                        float f = measuredWidth + i2 + fMeasureText;
                        ViewGroup.LayoutParams layoutParams3 = this.T.getLayoutParams();
                        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                            i3 = marginLayoutParams2.rightMargin;
                        } else {
                            i3 = 0;
                        }
                        final float f2 = f + i3;
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
                        valueAnimatorOfFloat.setDuration(400L);
                        this.R.setAlpha(0.0f);
                        final Ref.IntRef intRef = new Ref.IntRef();
                        if (this.f8605Y != null) {
                            DmtTextView dmtTextView2 = this.U;
                            if (dmtTextView2 != null) {
                                height = dmtTextView2.getHeight();
                            } else {
                                height = 0;
                            }
                            intRef.element = -height;
                            DmtTextView dmtTextView3 = this.U;
                            if (dmtTextView3 != null) {
                                dmtTextView3.setVisibility(0);
                            }
                            DmtTextView dmtTextView4 = this.U;
                            if (dmtTextView4 != null) {
                                ViewGroup.LayoutParams layoutParams4 = dmtTextView4.getLayoutParams();
                                if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                                    i4 = marginLayoutParams.leftMargin;
                                } else {
                                    i4 = 0;
                                }
                                AnonymousClass0861.LIZ(dmtTextView4, i4, intRef.element, 0, 12);
                            }
                        }
                        DmtTextView dmtTextView5 = this.U;
                        if (dmtTextView5 != null) {
                            dmtTextView5.setAlpha(0.0f);
                        }
                        DmtTextView dmtTextView6 = this.U;
                        if (dmtTextView6 != null) {
                            dmtTextView6.requestLayout();
                        }
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0863
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator animation) {
                                ViewGroup.MarginLayoutParams marginLayoutParams5;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Object animatedValue = animation.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                float fFloatValue = ((Float) animatedValue).floatValue();
                                ViewGroup.LayoutParams layoutParams5 = this.a.R.getLayoutParams();
                                layoutParams5.width = (int) (f2 * fFloatValue);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.R, layoutParams5);
                                this.a.R.requestLayout();
                                DmtTextView dmtTextView7 = this.a.U;
                                int i5 = 0;
                                if (dmtTextView7 != null && dmtTextView7.getVisibility() == 0) {
                                    DmtTextView dmtTextView8 = this.a.U;
                                    if (dmtTextView8 != null) {
                                        ViewGroup.LayoutParams layoutParams6 = dmtTextView8.getLayoutParams();
                                        if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
                                            i5 = marginLayoutParams5.leftMargin;
                                        }
                                        AnonymousClass0861.LIZ(dmtTextView8, i5, (int) (intRef.element * (1.0f - fFloatValue)), DimensUtilKt.getDp(4), 4);
                                    }
                                    DmtTextView dmtTextView9 = this.a.U;
                                    if (dmtTextView9 != null) {
                                        dmtTextView9.requestLayout();
                                    }
                                }
                                if (fFloatValue > 0.5f) {
                                    Ref.BooleanRef booleanRef2 = booleanRef;
                                    if (!booleanRef2.element) {
                                        booleanRef2.element = true;
                                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS192S0100000_4(this.a, 56));
                                        valueAnimatorOfFloat2.start();
                                    }
                                }
                            }
                        });
                        valueAnimatorOfFloat.start();
                        this.R.setVisibility(0);
                        return;
                    }
                    return;
                }
                this.R.setVisibility(0);
                if (this.f8605Y == null || (dmtTextView = this.U) == null) {
                    return;
                }
                dmtTextView.setVisibility(0);
                return;
            }
            this.R.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0317 A[LOOP:0: B:208:0x0311->B:210:0x0317, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJJIIJZLJL(java.lang.String r19, java.lang.String r20, java.lang.String r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 957
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.anchor.StickerFeedsAnchor.LJJIIJZLJL(java.lang.String, java.lang.String, java.lang.String, boolean):org.json.JSONObject");
    }
}
