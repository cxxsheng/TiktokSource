package com.bytedance.android.livesdk.livecommerce.iron.ui;

import X.AbstractViewOnClickListenerC324150CgU;
import X.C0XNL;
import X.C1GMA;
import X.C2346971GnE;
import X.C2347011GnI;
import X.C622090OLk;
import X.C622230OLy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.BaseParamsKt;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.LoginUtil;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.core.widget.ECNetImageView;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS47S1400000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class IronPromotionListBackgroundView extends FrameLayout {
    public ViewGroup a;
    public ECNetImageView b;
    public TextView c;
    public ConstraintLayout d;
    public ECNetImageView e;
    public ECDraweeView f;
    public TextView g;
    public ECDraweeView h;
    public Group i;
    public ECCustomizedElementView j;
    public ECCustomizedElementView k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C622090OLk f6818m;
    public IPromotionJumpDispatcher n;
    public C2347011GnI o;
    public int p;
    public String q;
    public Map<String, String> r;
    public TitleSwitchHelperV2 s;

    /* renamed from: t, reason: collision with root package name */
    public TitleSwitchHelperV2 f6819t;
    public final C2346971GnE u;

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ui.iro2", "com_bytedance_android_livesdk_livecommerce_iron_ui_IronPromotionListBackgroundView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1GnE] */
    public IronPromotionListBackgroundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.p = 1;
        this.q = "";
        this.u = new AbstractViewOnClickListenerC324150CgU() { // from class: X.1GnE
            {
                super(null, "bind_key_live_promotion_list", 1);
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
            /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
            @Override // X.AbstractViewOnClickListenerC324150CgU
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(android.view.View r14) {
                /*
                    Method dump skipped, instructions count: 327
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2346971GnE.LIZ(android.view.View):void");
            }
        };
    }

    public final String LIZIZ(String str, BtmModel btmModel) throws JSONException {
        LiveRoomParams liveRoomParams;
        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(str);
        BtmUtilsKt.LIZJ(urlBuilderV2, btmModel);
        C622090OLk c622090OLk = this.f6818m;
        if (c622090OLk != null && (liveRoomParams = (LiveRoomParams) c622090OLk.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class))) != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                String groupId = liveRoomParams.getGroupId();
                if (groupId != null) {
                    jSONObject.put("group_id", groupId);
                }
                jSONObject.put("room_id", liveRoomParams.getRoomId());
                jSONObject.put("request_id", liveRoomParams.getRequestId());
                jSONObject.put("action_type", liveRoomParams.getActionType());
                jSONObject.put("enter_from_merge", liveRoomParams.getEnterFromMerge());
                jSONObject.put("enter_method", liveRoomParams.getEnterMethod());
                String strIsOtherChannel = liveRoomParams.isOtherChannel();
                if (strIsOtherChannel != null) {
                    jSONObject.put("is_other_channel", strIsOtherChannel);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ui.iro2", "buopscfohouarr3", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
            urlBuilderV2.addOrReplaceParam("source_info", jSONObject);
        }
        return urlBuilderV2.build();
    }

    public final void LIZLLL(C1GMA c1gma, String str, C622090OLk c622090OLk) {
        String strLIZ;
        if (c1gma != null && (strLIZ = c1gma.LIZ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append("show");
            C622230OLy c622230OLy = new C622230OLy(StringBuilderCache.release(sb), BaseParamsKt.orEmpty(c622090OLk));
            c622230OLy.LIZLLL(c1gma.LIZIZ());
            c622230OLy.LIZLLL(this.r);
            if (str == null) {
                str = "";
            }
            c622230OLy.LIZJ("button_text", str);
            c622230OLy.LJII("a1.b0715.c9204.d320869");
        }
    }

    public static void LJ(AbsBaseParams absBaseParams, String str, BtmModel btmModel) {
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        if (eCLiveABUtils.getEC_LIVE_EVENT_ATTRIBUTION_PARAMS_UPLOAD()) {
            C622230OLy c622230OLy = new C622230OLy("ecom_module_click", BaseParamsKt.orEmpty(absBaseParams));
            Integer ec_live_report_platform_max_length = eCLiveABUtils.getEC_LIVE_REPORT_PLATFORM_MAX_LENGTH();
            Intrinsics.checkNotNullExpressionValue(ec_live_report_platform_max_length, "<get-EC_LIVE_REPORT_PLATFORM_MAX_LENGTH>(...)");
            c622230OLy.LIZJ("schema", StringsKt___StringsKt.take(str, ec_live_report_platform_max_length.intValue()));
            c622230OLy.LIZJ("page_name", "livesdk_live_room");
            c622230OLy.LIZJ("module_name", "livesdk_live_list");
            c622230OLy.LIZJ("click_area", "header_promotion");
            c622230OLy.LJII(btmModel.getBtm());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    public final void LIZJ(String str, String str2, C1GMA c1gma, String str3, C622090OLk c622090OLk, int i) {
        String strLIZ;
        BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via((View) this), "a1.b0715.c9204.d320869");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = str;
        if (str2 != null) {
            LoginUtil loginUtil = LoginUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            loginUtil.checkLogin(context, new ALambdaS47S1400000_51(this, (IronPromotionListBackgroundView) c622090OLk, (C622090OLk) objectRef, (Ref.ObjectRef<String>) btmModelLIZLLL, (BtmModel) str2, (String) 0));
        } else {
            if (i == 4) {
                objectRef.element = LIZIZ(str, btmModelLIZLLL);
            }
            IPromotionJumpDispatcher iPromotionJumpDispatcher = this.n;
            if (iPromotionJumpDispatcher != null) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                iPromotionJumpDispatcher.LIZ(context2, (String) objectRef.element, btmModelLIZLLL, "list_card_topatmosphere");
            }
        }
        if (c1gma != null && (strLIZ = c1gma.LIZ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append("click");
            C622230OLy c622230OLy = new C622230OLy(StringBuilderCache.release(sb), BaseParamsKt.orEmpty(c622090OLk));
            c622230OLy.LIZLLL(c1gma.LIZIZ());
            c622230OLy.LIZLLL(this.r);
            if (str3 == null) {
                str3 = "";
            }
            c622230OLy.LIZJ("button_text", str3);
            ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
            if (eCLiveABUtils.getEC_LIVE_EVENT_ATTRIBUTION_PARAMS_UPLOAD()) {
                String str4 = (String) objectRef.element;
                Integer ec_live_report_platform_max_length = eCLiveABUtils.getEC_LIVE_REPORT_PLATFORM_MAX_LENGTH();
                Intrinsics.checkNotNullExpressionValue(ec_live_report_platform_max_length, "<get-EC_LIVE_REPORT_PLATFORM_MAX_LENGTH>(...)");
                c622230OLy.LIZJ("schema", StringsKt___StringsKt.take(str4, ec_live_report_platform_max_length.intValue()));
            }
            c622230OLy.LJII(btmModelLIZLLL.getBtm());
        }
        LJ(c622090OLk, str, btmModelLIZLLL);
    }

    /* JADX WARN: Removed duplicated region for block: B:255:0x05fd  */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.bytedance.android.ec.core.utils.EComTargetImageLoadListener, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final com.bytedance.android.livesdk.livecommerce.iron.ui.IronPromotionListBackgroundView r20, X.C2347011GnI r21, final int r22, final java.lang.String r23, final X.C622090OLk r24, com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher r25) {
        /*
            Method dump skipped, instructions count: 1643
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.iron.ui.IronPromotionListBackgroundView.LIZ(com.bytedance.android.livesdk.livecommerce.iron.ui.IronPromotionListBackgroundView, X.1GnI, int, java.lang.String, X.0OLk, com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher):void");
    }
}
