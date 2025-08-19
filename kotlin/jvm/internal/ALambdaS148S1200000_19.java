package kotlin.jvm.internal;

import O.O;
import X.C0VMG;
import X.C0VQK;
import X.C15ZY;
import X.C197347123a;
import X.C21620319cc;
import X.C2227308hI;
import X.C405390FoE;
import X.C775290UMq;
import X.C798140VCn;
import X.C800460VLl;
import X.C809310ViA;
import android.app.Activity;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3PromotionRequestParamKt;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.evil.EvilView$publishSingleEvent$1$1;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.bindmobile.GuideBindPhoneManager;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.service.IBindService;
import com.ss.android.ugc.aweme.account.utils.AccountMobHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.ecom.store.EcomStorePresenter;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.im.streak.fake.StreakFake;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.CommerceLabelStruct;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes13.dex */
public class ALambdaS148S1200000_19 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS148S1200000_19 aLambdaS148S1200000_19) {
        Card card = ((EvilView) aLambdaS148S1200000_19.l2).getCard();
        if (card != null) {
            card.LJIIIZ(new EvilView$publishSingleEvent$1$1(aLambdaS148S1200000_19, null));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS148S1200000_19 aLambdaS148S1200000_19) {
        AccountMobHelper.LJIILL((BaseAccountFlowFragment) aLambdaS148S1200000_19.l1, new C798140VCn("window", "submit", aLambdaS148S1200000_19.s0), false, "confirm", null);
        ((Function0) aLambdaS148S1200000_19.l2).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS148S1200000_19 aLambdaS148S1200000_19) {
        BuildersKt__Builders_commonKt.launch$default((StreakFake) aLambdaS148S1200000_19.l2, new C15ZY(aLambdaS148S1200000_19.s0), null, (Function2) aLambdaS148S1200000_19.l1, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS148S1200000_19 aLambdaS148S1200000_19) {
        Object objCreateFailure;
        String str = ((CloudGameFloatViewHelper) aLambdaS148S1200000_19.l2).d;
        String str2 = aLambdaS148S1200000_19.s0;
        try {
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aLambdaS148S1200000_19.l1);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.CloudGameFloatViewHelper$sendJSEventToControlPanel$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        C197347123a.LIZLLL(str, O.C("fail to send JS event to control panel: ", str2, ", data: ", (String) objCreateFailure));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS148S1200000_19 aLambdaS148S1200000_19) {
        ((Function1) aLambdaS148S1200000_19.l2).invoke(Boolean.TRUE);
        AccountMobHelper.LJIILL((BaseAccountFlowFragment) aLambdaS148S1200000_19.l1, new C798140VCn("window", "submit", aLambdaS148S1200000_19.s0), false, "send_voice_code", null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS148S1200000_19 aLambdaS148S1200000_19) {
        String curUserId = null;
        ((C0VQK) aLambdaS148S1200000_19.l1).onError(null, "checkTeenagerMode fail");
        PushSwitchAccountManager.LJFF(true, aLambdaS148S1200000_19.s0, ((C809310ViA) aLambdaS148S1200000_19.l2).LIZIZ, null);
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        }
        PushSwitchAccountManager.LJ(3, ((C809310ViA) aLambdaS148S1200000_19.l2).LIZIZ, curUserId, aLambdaS148S1200000_19.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS148S1200000_19 aLambdaS148S1200000_19) {
        ((DialogInterface) aLambdaS148S1200000_19.l2).dismiss();
        if (C800460VLl.LJI() && TextUtils.isEmpty(C800460VLl.LIZJ().getBindPhone()) && GuideBindPhoneManager.LJ().getBoolean(GuideBindPhoneManager.LIZJ(), false)) {
            IBindService iBindServiceBindService = AccountProxyService.bindService();
            Activity activity = (Activity) aLambdaS148S1200000_19.l1;
            String str = aLambdaS148S1200000_19.s0;
            Bundle bundle = new Bundle();
            bundle.putInt("next_page_need_to_jump", Step.PHONE_SMS_BIND.getValue());
            ((C0VMG) iBindServiceBindService).LIZIZ(activity, str, bundle, null);
        } else {
            DuxToast.showText((Activity) aLambdaS148S1200000_19.l1, R.string.__res_0x7f1108aa);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS148S1200000_19 aLambdaS148S1200000_19) {
        String str;
        int i;
        final View viewLJJIJL = ((EcomStorePresenter) aLambdaS148S1200000_19.l2).getQuery().LJIIJ(R.id.y6v).LJJIJL();
        SmartImageView smartImageView = (SmartImageView) ((EcomStorePresenter) aLambdaS148S1200000_19.l2).getQuery().LJIIJ(R.id.y66).LJJIJL();
        TextView textView = (TextView) ((EcomStorePresenter) aLambdaS148S1200000_19.l2).getQuery().LJIIJ(R.id.y63).LJJIJL();
        final TextView textView2 = (TextView) ((EcomStorePresenter) aLambdaS148S1200000_19.l2).getQuery().LJIIJ(R.id.y8i).LJJIJL();
        View viewLJJIJL2 = ((EcomStorePresenter) aLambdaS148S1200000_19.l2).getQuery().LJIIJ(R.id.y62).LJJIJL();
        View viewLJJIJL3 = ((EcomStorePresenter) aLambdaS148S1200000_19.l2).getQuery().LJIIJ(R.id.y6p).LJJIJL();
        if (((EcomStorePresenter) aLambdaS148S1200000_19.l2).LJJJJZ()) {
            ((EcomStorePresenter) aLambdaS148S1200000_19.l2).LJJJJLI(textView);
            ((EcomStorePresenter) aLambdaS148S1200000_19.l2).LJJJJLI(textView2);
            if (((EcomStorePresenter) aLambdaS148S1200000_19.l2).LJJJJZ() && smartImageView != null) {
                int i2 = C775290UMq.LIZ[C21620319cc.LIZIZ.LIZIZ().ordinal()];
                if (i2 != 1) {
                    if (i2 != 2 && i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = 18;
                } else {
                    i = 16;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(DimensUtilKt.getDp(Integer.valueOf(i)), DimensUtilKt.getDp(Integer.valueOf(i)));
                layoutParams.setMarginEnd(DimensUtilKt.getDp(4));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
            }
            if (((EcomStorePresenter) aLambdaS148S1200000_19.l2).LJJJJZ() && viewLJJIJL != null) {
                viewLJJIJL.setPadding(DimensUtilKt.getDp(6), DimensUtilKt.getDp(Double.valueOf(5.5d)), DimensUtilKt.getDp(6), DimensUtilKt.getDp(Double.valueOf(5.5d)));
            }
        }
        if (viewLJJIJL != null) {
            viewLJJIJL.setVisibility(0);
        }
        JSONObject jSONObjectLIZ = C405390FoE.LIZ((CommerceLabelStruct) aLambdaS148S1200000_19.l1);
        String strOptString = null;
        if (jSONObjectLIZ != null) {
            strOptString = jSONObjectLIZ.optString("need_enforce_ui", "");
        }
        if (Intrinsics.areEqual(strOptString, "true")) {
            if (viewLJJIJL != null) {
                viewLJJIJL.setBackgroundResource(R.drawable.__res_0x7f0814a7);
            }
            if (viewLJJIJL3 != null) {
                viewLJJIJL3.setVisibility(0);
            }
        } else {
            if (viewLJJIJL != null) {
                viewLJJIJL.setBackgroundResource(R.drawable.__res_0x7f0814a6);
            }
            if (viewLJJIJL3 != null) {
                viewLJJIJL3.setVisibility(8);
            }
        }
        UrlModel urlModel = ((CommerceLabelStruct) aLambdaS148S1200000_19.l1).labelIcon;
        if (urlModel != null && smartImageView != null) {
            EcomStorePresenter ecomStorePresenter = (EcomStorePresenter) aLambdaS148S1200000_19.l2;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.with(ecomStorePresenter.getQContext().context());
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
        if (StringUtilsKt.isNonNullOrEmpty(((CommerceLabelStruct) aLambdaS148S1200000_19.l1).labelHeader)) {
            if (textView != null) {
                textView.setText(((CommerceLabelStruct) aLambdaS148S1200000_19.l1).labelHeader);
                textView.setVisibility(0);
            }
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        if (StringUtilsKt.isNonNullOrEmpty(((CommerceLabelStruct) aLambdaS148S1200000_19.l1).labelText)) {
            if (textView2 != null) {
                textView2.setText(((CommerceLabelStruct) aLambdaS148S1200000_19.l1).labelText);
                textView2.setVisibility(0);
            }
        } else if (textView2 != null) {
            textView2.setVisibility(8);
        }
        String str2 = ((CommerceLabelStruct) aLambdaS148S1200000_19.l1).labelHeader;
        if (str2 != null && str2.length() != 0 && (str = ((CommerceLabelStruct) aLambdaS148S1200000_19.l1).labelText) != null && str.length() != 0) {
            if (viewLJJIJL2 != null) {
                viewLJJIJL2.setVisibility(0);
            }
        } else if (viewLJJIJL2 != null) {
            viewLJJIJL2.setVisibility(8);
        }
        if (textView2 != null) {
            TimonTransmit.android_view_View_post(textView2, new Runnable() { // from class: X.08U4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Integer numValueOf;
                    View view;
                    TextView textView3 = textView2;
                    if (textView3 != null && (numValueOf = Integer.valueOf(textView3.getLineCount())) != null && numValueOf.intValue() > 1 && (view = viewLJJIJL) != null) {
                        view.setVisibility(8);
                    }
                }
            });
        }
        if (viewLJJIJL != null) {
            final EcomStorePresenter ecomStorePresenter2 = (EcomStorePresenter) aLambdaS148S1200000_19.l2;
            final CommerceLabelStruct commerceLabelStruct = (CommerceLabelStruct) aLambdaS148S1200000_19.l1;
            final String str3 = aLambdaS148S1200000_19.s0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIJL, new View.OnClickListener() { // from class: X.0adE
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC946610adE.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC946610adE viewOnClickListenerC946610adE, View view) throws JSONException {
                    boolean z;
                    String strLIZ;
                    String simpleName;
                    String strOptString2;
                    String strOptString3;
                    String aid;
                    String authorUid;
                    String requestId;
                    String string;
                    String string2;
                    String extra;
                    Integer numValueOf;
                    String requestId2;
                    String aid2;
                    String authorUid2;
                    String strOptString4;
                    String strOptString5;
                    String string3;
                    String string4;
                    String string5;
                    String string6;
                    String requestId3;
                    String aid3;
                    String authorUid3;
                    AwemeRawAd awemeRawAdLIZIZ;
                    Long creativeId;
                    String authorUid4;
                    AwemeRawAd awemeRawAdLIZIZ2;
                    AwemeRawAd awemeRawAdLIZIZ3;
                    Long creativeId2;
                    AnchorInfo anchorInfo;
                    AwemeRawAd awemeRawAdLIZIZ4;
                    AwemeRawAd awemeRawAdLIZIZ5;
                    Long creativeId3;
                    C930030aCU orDefault;
                    C930030aCU orDefault2;
                    String string7;
                    JSONObject jSONObjectLIZ2;
                    ecomStorePresenter2.f9876t = System.currentTimeMillis();
                    EcomStorePresenter ecomStorePresenter3 = ecomStorePresenter2;
                    CommerceLabelStruct commerceLabelStruct2 = commerceLabelStruct;
                    ecomStorePresenter3.getClass();
                    if (C225000n7.LIZ && (jSONObjectLIZ2 = C405390FoE.LIZ(commerceLabelStruct2)) != null && jSONObjectLIZ2.optInt("biz_type", -1) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String strOptString6 = null;
                    if (z) {
                        EcomStorePresenter ecomStorePresenter4 = ecomStorePresenter2;
                        String str4 = str3;
                        CommerceLabelStruct commerceLabelStruct3 = commerceLabelStruct;
                        ecomStorePresenter4.getClass();
                        if (str4 != null && str4.length() != 0 && (orDefault2 = C929980aCP.LIZ.getOrDefault(str4, null)) != null) {
                            JSONObject jSONObjectLIZ3 = C405390FoE.LIZ(commerceLabelStruct3);
                            if (jSONObjectLIZ3 != null) {
                                strOptString6 = jSONObjectLIZ3.optString("shop_id", "");
                            }
                            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("shop_id", strOptString6), TuplesKt.to("updated_state", String.valueOf(orDefault2.LIZIZ)), TuplesKt.to("is_dispatch_address_empty", String.valueOf(orDefault2.LIZJ)), TuplesKt.to("is_dispatch_store_id_empty", String.valueOf(orDefault2.LIZLLL)), TuplesKt.to("set_address_code", String.valueOf(orDefault2.LJ)), TuplesKt.to("set_address_error_msg", orDefault2.LJFF), TuplesKt.to("request_error_code", String.valueOf(orDefault2.LJI)), TuplesKt.to("request_error_msg", orDefault2.LJII));
                            Map mapLJJJLIIL = EcomStorePresenter.LJJJLIIL(commerceLabelStruct3);
                            if (mapLJJJLIIL != null) {
                                mapMutableMapOf.putAll(mapLJJJLIIL);
                            }
                            JSONObject jSONObject = new JSONObject();
                            BtmSDK btmSDK = BtmSDK.INSTANCE;
                            PageFinder pageFinderVia = PageFinder.via(ecomStorePresenter4.LJJIZ().fragment);
                            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                            for (Map.Entry<String, Object> entry : btmSDK.createReportParams("c70244.d90640", pageFinderVia).entrySet()) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                if (value != null) {
                                    string7 = value.toString();
                                } else {
                                    string7 = null;
                                }
                                mapMutableMapOf.put(key, string7);
                            }
                            mapMutableMapOf.putAll(KtSafeMethodExtensionKt.toMap(jSONObject));
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_instant_below_store_update", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.feed.ecom.store.EcomStorePresenter", "com.ss.android.ugc.aweme.feed.ecom.store.EcomStorePresenter", "sendInstantStoreCacheEvent", "(Ljava/lang/String;Lcom/ss/ugc/aweme/CommerceLabelStruct;)V", "0");
                        }
                        String str5 = str3;
                        if (str5 == null || str5.length() == 0 || (orDefault = C929980aCP.LIZ.getOrDefault(str5, null)) == null || (strLIZ = orDefault.LIZ) == null) {
                            strLIZ = commerceLabelStruct.schema;
                        }
                    } else {
                        strLIZ = commerceLabelStruct.schema;
                    }
                    if (strLIZ != null && StringUtilKt.isNotNullOrEmpty(strLIZ)) {
                        CommerceLabelStruct commerceLabelStruct4 = commerceLabelStruct;
                        EcomStorePresenter ecomStorePresenter5 = ecomStorePresenter2;
                        JSONObject jSONObjectLIZ4 = C405390FoE.LIZ(commerceLabelStruct4);
                        if (jSONObjectLIZ4 == null) {
                            strOptString2 = "";
                            strOptString3 = "";
                        } else {
                            strOptString2 = jSONObjectLIZ4.optString("shop_id", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            strOptString3 = jSONObjectLIZ4.optString("entrance_location", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        }
                        ALog.i("EcomStorePresenter", "updateStore, shopId: " + strOptString2 + ", entranceLocation: " + strOptString3);
                        Pair[] pairArr = new Pair[12];
                        pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
                        pairArr[1] = TuplesKt.to("store_type", "shop");
                        pairArr[2] = TuplesKt.to("shop_id", strOptString2);
                        pairArr[3] = TuplesKt.to("entrance_location", strOptString3);
                        String str6 = ecomStorePresenter5.h;
                        if (str6 == null) {
                            str6 = "";
                        }
                        pairArr[4] = TuplesKt.to("store_source_page", str6);
                        pairArr[5] = TuplesKt.to("store_group_type", UGCMonitor.TYPE_VIDEO);
                        Aweme awemeLJJIJLIJ = ecomStorePresenter5.LJJIJLIJ();
                        if (awemeLJJIJLIJ != null) {
                            aid = awemeLJJIJLIJ.getAid();
                        } else {
                            aid = null;
                        }
                        pairArr[6] = TuplesKt.to("pre_group_id", aid);
                        Aweme awemeLJJIJLIJ2 = ecomStorePresenter5.LJJIJLIJ();
                        if (awemeLJJIJLIJ2 != null) {
                            authorUid = awemeLJJIJLIJ2.getAuthorUid();
                        } else {
                            authorUid = null;
                        }
                        pairArr[7] = TuplesKt.to("pre_group_user_id", authorUid);
                        Aweme awemeLJJIJLIJ3 = ecomStorePresenter5.LJJIJLIJ();
                        if (awemeLJJIJLIJ3 != null) {
                            requestId = awemeLJJIJLIJ3.getRequestId();
                        } else {
                            requestId = null;
                        }
                        pairArr[8] = TuplesKt.to("request_id", requestId);
                        Aweme awemeLJJIJLIJ4 = ecomStorePresenter5.LJJIJLIJ();
                        if (awemeLJJIJLIJ4 == null || (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ4)) == null || (creativeId3 = awemeRawAdLIZIZ5.getCreativeId()) == null || (string = creativeId3.toString()) == null) {
                            string = "";
                        }
                        pairArr[9] = TuplesKt.to("cid", string);
                        Aweme awemeLJJIJLIJ5 = ecomStorePresenter5.LJJIJLIJ();
                        if (awemeLJJIJLIJ5 == null || (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ5)) == null || (string2 = Integer.valueOf(awemeRawAdLIZIZ4.getAdType()).toString()) == null) {
                            string2 = "0";
                        }
                        pairArr[10] = TuplesKt.to("ad_type", string2);
                        pairArr[11] = TuplesKt.to("video_guide_store", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(ecomStorePresenter5.LJJJJLL()));
                        Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr);
                        Map mapLJJJLIIL2 = EcomStorePresenter.LJJJLIIL(commerceLabelStruct4);
                        if (mapLJJJLIIL2 != null) {
                            mapMutableMapOf2.putAll(mapLJJJLIIL2);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia2 = PageFinder.via(ecomStorePresenter5.LJJIZ().fragment);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                        for (Map.Entry<String, Object> entry2 : btmSDK2.createReportParams("c70244.d90640", pageFinderVia2).entrySet()) {
                            jSONObject2.putOpt(entry2.getKey(), entry2.getValue());
                        }
                        mapMutableMapOf2.putAll(KtSafeMethodExtensionKt.toMap(jSONObject2));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_store_entrance", (Map<String, String>) mapMutableMapOf2, "com.ss.android.ugc.aweme.feed.ecom.store.EcomStorePresenter", "com.ss.android.ugc.aweme.feed.ecom.store.EcomStorePresenter$updateStore$1$4", "com_ss_android_ugc_aweme_feed_ecom_store_EcomStorePresenter$updateStore$1$4__onClick$___twin___", "(Landroid/view/View;)V", "0");
                        Aweme awemeLJJIJLIJ6 = ecomStorePresenter5.LJJIJLIJ();
                        if (awemeLJJIJLIJ6 != null && (anchorInfo = awemeLJJIJLIJ6.getAnchorInfo()) != null) {
                            extra = anchorInfo.getExtra();
                        } else {
                            extra = null;
                        }
                        JSONObject jSONObjectLJJJLL = ecomStorePresenter5.LJJJLL(extra);
                        Pair[] pairArr2 = new Pair[12];
                        pairArr2[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
                        String str7 = ecomStorePresenter5.h;
                        if (str7 == null) {
                            str7 = "";
                        }
                        pairArr2[1] = TuplesKt.to("enter_from", str7);
                        pairArr2[2] = TuplesKt.to("shop_id", strOptString2);
                        Aweme awemeLJJIJLIJ7 = ecomStorePresenter5.LJJIJLIJ();
                        if (awemeLJJIJLIJ7 != null) {
                            numValueOf = Integer.valueOf(awemeLJJIJLIJ7.getFollowStatus());
                        } else {
                            numValueOf = null;
                        }
                        pairArr2[3] = TuplesKt.to("follow_status", String.valueOf(numValueOf));
                        Aweme awemeLJJIJLIJ8 = ecomStorePresenter5.LJJIJLIJ();
                        if (awemeLJJIJLIJ8 != null) {
                            requestId2 = awemeLJJIJLIJ8.getRequestId();
                        } else {
                            requestId2 = null;
                        }
                        pairArr2[4] = TuplesKt.to("request_id", requestId2);
                        pairArr2[5] = TuplesKt.to("video_toshop_type", "down");
                        Aweme awemeLJJIJLIJ9 = ecomStorePresenter5.LJJIJLIJ();
                        if (awemeLJJIJLIJ9 != null) {
                            aid2 = awemeLJJIJLIJ9.getAid();
                        } else {
                            aid2 = null;
                        }
                        pairArr2[6] = TuplesKt.to("group_id", aid2);
                        Aweme awemeLJJIJLIJ10 = ecomStorePresenter5.LJJIJLIJ();
                        if (awemeLJJIJLIJ10 != null) {
                            authorUid2 = awemeLJJIJLIJ10.getAuthorUid();
                        } else {
                            authorUid2 = null;
                        }
                        pairArr2[7] = TuplesKt.to("author_id", authorUid2);
                        if (jSONObjectLJJJLL == null || (strOptString4 = jSONObjectLJJJLL.optString("promotion_id")) == null) {
                            strOptString4 = "";
                        }
                        pairArr2[8] = TuplesKt.to("commodity_id", strOptString4);
                        if (jSONObjectLJJJLL == null || (strOptString5 = jSONObjectLJJJLL.optString("promotion_source")) == null) {
                            strOptString5 = "";
                        }
                        pairArr2[9] = TuplesKt.to("commodity_type", strOptString5);
                        Aweme awemeLJJIJLIJ11 = ecomStorePresenter5.LJJIJLIJ();
                        if (awemeLJJIJLIJ11 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ11)) == null || (creativeId2 = awemeRawAdLIZIZ3.getCreativeId()) == null || (string3 = creativeId2.toString()) == null) {
                            string3 = "";
                        }
                        pairArr2[10] = TuplesKt.to("cid", string3);
                        Aweme awemeLJJIJLIJ12 = ecomStorePresenter5.LJJIJLIJ();
                        if (awemeLJJIJLIJ12 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ12)) == null || (string4 = Integer.valueOf(awemeRawAdLIZIZ2.getAdType()).toString()) == null) {
                            string4 = "0";
                        }
                        pairArr2[11] = TuplesKt.to("ad_type", string4);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("product_entrance_click_toshop", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr2), "com.ss.android.ugc.aweme.feed.ecom.store.EcomStorePresenter", "com.ss.android.ugc.aweme.feed.ecom.store.EcomStorePresenter$updateStore$1$4", "com_ss_android_ugc_aweme_feed_ecom_store_EcomStorePresenter$updateStore$1$4__onClick$___twin___", "(Landroid/view/View;)V", "0");
                        Aweme awemeLJJIJLIJ13 = ecomStorePresenter5.LJJIJLIJ();
                        if (awemeLJJIJLIJ13 != null && awemeLJJIJLIJ13.isAd()) {
                            HashMap map = new HashMap();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.putOpt("shop_id", strOptString2);
                            Aweme awemeLJJIJLIJ14 = ecomStorePresenter5.LJJIJLIJ();
                            if (awemeLJJIJLIJ14 != null) {
                                authorUid4 = awemeLJJIJLIJ14.getAuthorUid();
                            } else {
                                authorUid4 = null;
                            }
                            jSONObject3.putOpt("author_id", authorUid4);
                            map.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                            FeedRawAdLogServiceImpl.LJLLI().LJJLIIIJLJLI(ecomStorePresenter5.getQContext().context(), ecomStorePresenter5.LJJIJLIJ(), "shop_unit_down", map);
                        }
                        try {
                            JSONObject jSONObject4 = AnchorV3PromotionRequestParamKt.toJSONObject(Uri.parse(strLIZ).getQueryParameter("entrance_info"));
                            AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(ecomStorePresenter5.LJJIJLIJ());
                            if (awemeRawAdLIZIZ6 == null || (creativeId = awemeRawAdLIZIZ6.getCreativeId()) == null || (string5 = creativeId.toString()) == null) {
                                string5 = "";
                            }
                            JSONObject jSONObjectPutOpt = jSONObject4.putOpt("cid", string5);
                            Aweme awemeLJJIJLIJ15 = ecomStorePresenter5.LJJIJLIJ();
                            if (awemeLJJIJLIJ15 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ15)) == null || (string6 = Integer.valueOf(awemeRawAdLIZIZ.getAdType()).toString()) == null) {
                                string6 = "0";
                            }
                            JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("ad_type", string6);
                            Aweme awemeLJJIJLIJ16 = ecomStorePresenter5.LJJIJLIJ();
                            if (awemeLJJIJLIJ16 == null || (requestId3 = awemeLJJIJLIJ16.getRequestId()) == null) {
                                requestId3 = "";
                            }
                            JSONObject jSONObjectPutOpt3 = jSONObjectPutOpt2.putOpt("request_id", requestId3);
                            Aweme awemeLJJIJLIJ17 = ecomStorePresenter5.LJJIJLIJ();
                            if (awemeLJJIJLIJ17 != null) {
                                aid3 = awemeLJJIJLIJ17.getAid();
                            } else {
                                aid3 = null;
                            }
                            JSONObject jSONObjectPutOpt4 = jSONObjectPutOpt3.putOpt("pre_group_id", aid3);
                            Aweme awemeLJJIJLIJ18 = ecomStorePresenter5.LJJIJLIJ();
                            if (awemeLJJIJLIJ18 != null) {
                                authorUid3 = awemeLJJIJLIJ18.getAuthorUid();
                            } else {
                                authorUid3 = null;
                            }
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPutOpt4.putOpt("pre_group_user_id", authorUid3).putOpt("video_guide_store", ecomStorePresenter5.LJJJJLL()));
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                            strLIZ = C028X.LIZ(strLIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.eco.sto.EcomStorePresenter$updateStore$1$4", "com_ss_android_ugc_aweme_feed_ecom_store_EcomStorePresenter$updateStore$1$4__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        C1027220cjF.LIZIZ().openCommerceRouterSchema(ecomStorePresenter5.getQContext().activity(), strLIZ);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ2 = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC946610adE.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ2);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.eco.sto.EcomStorePresenter$updateStore$1$4", "com_ss_android_ugc_aweme_feed_ecom_store_EcomStorePresenter$updateStore$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S1200000_19(CloudGameFloatViewHelper cloudGameFloatViewHelper, String str, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l2 = cloudGameFloatViewHelper;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS148S1200000_19(StreakFake streakFake, StreakFake streakFake2, String str, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        super(0);
        this.$t = function2;
        this.l2 = streakFake;
        this.s0 = streakFake2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S1200000_19(DialogInterface dialogInterface, Activity activity, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = dialogInterface;
        this.l1 = activity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S1200000_19(EcomStorePresenter ecomStorePresenter, CommerceLabelStruct commerceLabelStruct, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = ecomStorePresenter;
        this.l1 = commerceLabelStruct;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS148S1200000_19(Function1 function1, Function1<? super Boolean, Unit> function12, BaseAccountFlowFragment baseAccountFlowFragment, String str) {
        super(0);
        this.$t = str;
        this.l2 = function1;
        this.l1 = function12;
        this.s0 = baseAccountFlowFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S1200000_19(EvilView evilView, String str, Map map, int i) {
        super(0);
        this.$t = i;
        this.l2 = evilView;
        this.s0 = str;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S1200000_19(C0VQK c0vqk, String str, C809310ViA c809310ViA, int i) {
        super(0);
        this.$t = i;
        this.l1 = c0vqk;
        this.s0 = str;
        this.l2 = c809310ViA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS148S1200000_19(BaseAccountFlowFragment baseAccountFlowFragment, BaseAccountFlowFragment baseAccountFlowFragment2, String str, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = baseAccountFlowFragment;
        this.s0 = baseAccountFlowFragment2;
        this.l2 = str;
    }
}
