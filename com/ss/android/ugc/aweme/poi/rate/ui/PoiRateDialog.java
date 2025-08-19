package com.ss.android.ugc.aweme.poi.rate.ui;

import X.C0X1W;
import X.C1002310c54;
import X.C1071820dtB;
import X.C1254790ieI;
import X.C1347250l3Q;
import X.C1349630l7G;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC1347280l3T;
import X.InterfaceC1347290l3U;
import Y.ACListenerS101S0300000_9;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS218S0200000_20;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.metrics.ShootEvent;
import com.ss.android.ugc.aweme.poi.rate.api.PoiRateApi;
import com.ss.android.ugc.aweme.poi.rate.api.PoiRateResponse;
import com.ss.android.ugc.aweme.poi.rate.ui.PoiRateDialog;
import com.ss.android.ugc.aweme.poi.widget.RatingBar;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.services.external.ui.PoiConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.ugc.aweme.poi.POIModel;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS585S0200000_9;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class PoiRateDialog extends AppCompatDialog {
    public final CompositeDisposable compositeDisposable;
    public final Context mContext;
    public String mCouponId;
    public boolean mHasRated;
    public String mOrderId;
    public int mOrderType;
    public String mPoiId;
    public String mPoiLat;
    public String mPoiLng;
    public String mPoiName;
    public String mPoiRateId;
    public String mPoiRatePrompt;
    public float mRate;
    public String mSpuId;
    public final C1347250l3Q param;
    public HashMap<String, String> paramMap;
    public AnimatorSet set;

    public final int getRateLevel(float f) {
        return f == 1.0f ? R.string.__res_0x7f116a86 : f == 2.0f ? R.string.__res_0x7f116a8c : f == 3.0f ? R.string.__res_0x7f116a8b : f == 4.0f ? R.string.__res_0x7f116a80 : R.string.__res_0x7f116a7f;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final C1347250l3Q getParam() {
        return this.param;
    }

    public final HashMap<String, String> getParamMap() {
        return this.paramMap;
    }

    private final void mobPoiRateShootShowEvent() {
        C1002310c54.LIZJ("poi_rate_shoot_show", this.paramMap);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.compositeDisposable.dispose();
        AnimatorSet animatorSet = this.set;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_rate_ui_PoiRateDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C1002310c54.LIZJ("poi_rate_show", this.paramMap);
    }

    public final void mobPoiRateSubmitEvent() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("rate", (int) this.mRate);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.paramMap);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("poi_rate_submit", mapBuilder);
    }

    public final void jumpToShoot() {
        if (AvOutsideServiceImpl.LIZ().abTestService().needLoginBeforeRecord()) {
            Context context = this.mContext;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            AccountProxyService.showLogin(context, "poi_page", "click_record");
            return;
        }
        ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin", null).then(new ALambdaS912S0100000_28(this, 327));
    }

    private final void initParams() {
        int iIntValue;
        C1347250l3Q c1347250l3Q = this.param;
        String str = c1347250l3Q.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        this.mPoiId = str;
        String str3 = c1347250l3Q.LIZIZ;
        if (str3 == null) {
            str3 = "";
        }
        this.mPoiName = str3;
        String str4 = c1347250l3Q.LIZJ;
        if (str4 == null) {
            str4 = "";
        }
        this.mPoiLat = str4;
        String str5 = c1347250l3Q.LIZLLL;
        if (str5 == null) {
            str5 = "";
        }
        this.mPoiLng = str5;
        Integer num = c1347250l3Q.LJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.mOrderType = iIntValue;
        String str6 = c1347250l3Q.LJFF;
        if (str6 == null) {
            str6 = "";
        }
        this.mOrderId = str6;
        String str7 = c1347250l3Q.LJI;
        if (str7 == null) {
            str7 = "";
        }
        this.mSpuId = str7;
        String str8 = c1347250l3Q.LJII;
        if (str8 != null) {
            str2 = str8;
        }
        this.mCouponId = str2;
    }

    private final void initView() {
        DmtStatusView dmtStatusView = (DmtStatusView) findViewById(R.id.y0f);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this.mContext);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setColorMode(0);
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3397));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.close), new ACListenerS40S0100000_2(this, 3398));
        ((RatingBar) findViewById(R.id.yxo)).setOnRatingChangeListener(new InterfaceC1347280l3T() { // from class: X.0l3P
            @Override // X.InterfaceC1347280l3T
            public final void LIZ(float f) {
                PoiRateDialog poiRateDialog = this.LIZ;
                poiRateDialog.mRate = f;
                poiRateDialog.findViewById(R.id._3x3_res_0x7f0ac227).setBackgroundResource(R.drawable.__res_0x7f084cb6);
                ((TextView) this.LIZ.findViewById(R.id.trs)).setText(this.LIZ.getRateLevel(f));
            }
        });
        ((RatingBar) findViewById(R.id.yxo)).setUnClickableClickListener(new InterfaceC1347290l3U() { // from class: X.0l3S
            @Override // X.InterfaceC1347290l3U
            public final void onClick() {
                PoiRateDialog poiRateDialog = this.LIZ;
                if (poiRateDialog.mHasRated) {
                    DmtToast.makeNegativeToast(poiRateDialog.getMContext(), R.string.__res_0x7f116a83).show();
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._3x3_res_0x7f0ac227), new ACListenerS40S0100000_2(this, 3399));
    }

    public final boolean checkDraft() {
        final IAVDraftService iAVDraftServiceDraftService;
        final AwemeDraft awemeDraftQueryDraft;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IExternalService iExternalService = (IExternalService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService == null || (awemeDraftQueryDraft = (iAVDraftServiceDraftService = iExternalService.draftService()).queryDraft(2, this.mPoiRateId)) == null) {
            return false;
        }
        AlertDialog alertDialogLIZLLL = C0X1W.LIZLLL(this.mContext, R.string.__res_0x7f116a82, R.string.__res_0x7f110cca, new DialogInterface.OnClickListener() { // from class: X.0l3R
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                iAVDraftServiceDraftService.deleteDraft(2, awemeDraftQueryDraft, "poi rate dialog delete");
                this.jumpToShootReal();
            }
        }, R.string.__res_0x7f111e60, new ACListenerS101S0300000_9(iExternalService, this, awemeDraftQueryDraft, 1));
        alertDialogLIZLLL.setCanceledOnTouchOutside(false);
        alertDialogLIZLLL.setCancelable(false);
        return true;
    }

    public final void rate() {
        if (!NetworkUtils.isNetworkAvailable(this.mContext)) {
            DmtToast.makeNegativeToast(this.mContext, R.string.network_unavailable).show();
            return;
        }
        startAnim();
        int i = (int) (this.mRate * 10);
        PoiRateApi.LIZ.getClass();
        PoiRateApi poiRateApiLIZ = C1071820dtB.LIZ();
        String str = this.mPoiId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPoiId");
            str = null;
        }
        int i2 = this.mOrderType;
        String str2 = this.mOrderId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOrderId");
            str2 = null;
        }
        String str3 = this.mSpuId;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSpuId");
            str3 = null;
        }
        String str4 = this.mCouponId;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCouponId");
            str4 = null;
        }
        poiRateApiLIZ.ratePoi(str, i, i2, str2, str3, str4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PoiRateResponse>() { // from class: X.0G1B
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.compositeDisposable.add(d);
            }

            @Override // io.reactivex.Observer
            public final void onNext(PoiRateResponse poiRateResponse) {
                PoiRateResponse response = poiRateResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                PoiRateDialog poiRateDialog = this.a;
                C411310Fxm c411310FxmLJJLIIIJLLLLLLLZ = response.LJJLIIIJLLLLLLLZ();
                if (c411310FxmLJJLIIIJLLLLLLLZ != null) {
                    poiRateDialog.mPoiRateId = c411310FxmLJJLIIIJLLLLLLLZ.LIZJ();
                }
                String strLJJLIIIJLJLI = response.LJJLIIIJLJLI();
                if (strLJJLIIIJLJLI != null) {
                    poiRateDialog.mPoiRatePrompt = strLJJLIIIJLJLI;
                }
            }
        });
    }

    public final void requestScore() {
        if (!NetworkUtils.isNetworkAvailable(this.mContext)) {
            DmtToast.makeNegativeToast(this.mContext, R.string.network_unavailable).show();
            return;
        }
        ((DmtStatusView) findViewById(R.id.y0f)).showLoading();
        PoiRateApi.LIZ.getClass();
        PoiRateApi poiRateApiLIZ = C1071820dtB.LIZ();
        String str = this.mPoiId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPoiId");
            str = null;
        }
        int i = this.mOrderType;
        String str2 = this.mOrderId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOrderId");
            str2 = null;
        }
        String str3 = this.mSpuId;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSpuId");
            str3 = null;
        }
        String str4 = this.mCouponId;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCouponId");
            str4 = null;
        }
        poiRateApiLIZ.requestRate(str, i, str2, str3, str4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PoiRateResponse>() { // from class: X.0GoL
            @Override // io.reactivex.Observer
            public final void onComplete() {
                this.a.findViewById(R.id.y0f).setVisibility(8);
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.compositeDisposable.add(d);
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ((DmtStatusView) this.a.findViewById(R.id.y0f)).showError();
            }

            @Override // io.reactivex.Observer
            public final void onNext(PoiRateResponse poiRateResponse) throws NumberFormatException {
                PoiRateResponse response = poiRateResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                PoiRateDialog poiRateDialog = this.a;
                C411310Fxm c411310FxmLJJLIIIJLLLLLLLZ = response.LJJLIIIJLLLLLLLZ();
                if (c411310FxmLJJLIIIJLLLLLLLZ != null) {
                    poiRateDialog.mPoiRateId = c411310FxmLJJLIIIJLLLLLLLZ.LIZJ();
                    float f = Float.parseFloat(c411310FxmLJJLIIIJLLLLLLLZ.LIZLLL());
                    if (f <= 0.0f) {
                        poiRateDialog.mHasRated = false;
                        ((RatingBar) poiRateDialog.findViewById(R.id.yxo)).setClickable(true);
                        poiRateDialog.findViewById(R.id._3x3_res_0x7f0ac227).setBackgroundResource(R.drawable.__res_0x7f084cb7);
                    } else {
                        ((RatingBar) poiRateDialog.findViewById(R.id.yxo)).setStar(f);
                        poiRateDialog.startAnim();
                    }
                }
                String strLJJLIIIJLJLI = response.LJJLIIIJLJLI();
                if (strLJJLIIIJLJLI != null) {
                    poiRateDialog.mPoiRatePrompt = strLJJLIIIJLJLI;
                }
            }
        });
    }

    public final void startAnim() {
        this.mHasRated = true;
        ((RatingBar) findViewById(R.id.yxo)).setClickable(false);
        ((ImageView) findViewById(R.id._3x4_res_0x7f0ac228)).setVisibility(0);
        findViewById(R.id._3x3_res_0x7f0ac227).setBackgroundResource(R.drawable.__res_0x7f084cb6);
        ((TextView) findViewById(R.id._3x2_res_0x7f0ac226)).setText(R.string.__res_0x7f116a8d);
        findViewById(R.id.kh5).setVisibility(0);
        findViewById(R.id.kh6).setVisibility(0);
        mobPoiRateShootShowEvent();
        ViewGroup.LayoutParams layoutParams = findViewById(R.id.kh4).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams3 = findViewById(R.id.b3v).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        int i = layoutParams2.height;
        int iDip2Px = (int) UIUtils.dip2Px(this.mContext, 88.0f);
        int i2 = layoutParams4.height;
        int iDip2Px2 = (int) UIUtils.dip2Px(this.mContext, 112.0f);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, iDip2Px);
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i2, iDip2Px2);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS218S0200000_20(layoutParams2, this, 13));
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS218S0200000_20(layoutParams4, this, 14));
        AnimatorSet animatorSet = new AnimatorSet();
        this.set = animatorSet;
        animatorSet.setDuration(250L);
        AnimatorSet animatorSet2 = this.set;
        if (animatorSet2 != null) {
            animatorSet2.playTogether(valueAnimatorOfInt, valueAnimatorOfInt2);
        }
        AnimatorSet animatorSet3 = this.set;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
    }

    public final void jumpToShootReal() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String str = this.paramMap.get("coupon_code");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = this.paramMap.get("supplier_id");
        if (str3 != null) {
            str2 = str3;
        }
        ShootEvent shootEvent = new ShootEvent();
        String str4 = this.mOrderId;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOrderId");
            str4 = null;
        }
        shootEvent.LJJIJ = str4;
        shootEvent.LJJIIZ = str;
        shootEvent.LJJIIZI = str2;
        String str5 = this.mPoiId;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPoiId");
            str5 = null;
        }
        shootEvent.LJJ = str5;
        shootEvent.LJJIIJZLJL = string;
        shootEvent.LJIJJ = "poi_rate";
        shootEvent.post();
        POIModel pOIModel = new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
        String str6 = this.mPoiId;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPoiId");
            str6 = null;
        }
        pOIModel.setSourcePoiId(str6);
        String str7 = this.mPoiName;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPoiName");
            str7 = null;
        }
        pOIModel.setSourcePoiName(str7);
        String str8 = this.mPoiLat;
        if (str8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPoiLat");
            str8 = null;
        }
        pOIModel.setPoiLatitude(Double.valueOf(C1349630l7G.LIZIZ(str8)));
        String str9 = this.mPoiLng;
        if (str9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPoiLng");
            str9 = null;
        }
        pOIModel.setPoiLongitude(Double.valueOf(C1349630l7G.LIZIZ(str9)));
        pOIModel.setPoiRatingId(this.mPoiRateId);
        pOIModel.setPoiRatingDesc(this.mPoiRatePrompt);
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.shootWay("poi_rate");
        builder.creationId(string);
        builder.poiSticker(new PoiConfig(pOIModel, null, null));
        Hive.INSTANCE.loadServiceByUser(IExternalService.class, "PoiRateDialog", new ALambdaS585S0200000_9(this, builder, 3));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_rate_ui_PoiRateDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_rate_ui_PoiRateDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_rate_ui_PoiRateDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public final void setParamMap(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.paramMap = map;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_rate_ui_PoiRateDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_rate_ui_PoiRateDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_rate_ui_PoiRateDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_poi_rate_ui_PoiRateDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_poi_rate_ui_PoiRateDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_rate_ui_PoiRateDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_rate_ui_PoiRateDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
        if (appCompatDialog instanceof com.bytedance.ies.uikit.dialog.AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((appCompatDialog instanceof BottomSheetDialog) || (appCompatDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (appCompatDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(appCompatDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(appCompatDialog);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d28c6);
        initParams();
        Window window = getWindow();
        if (window != null) {
            attributes = window.getAttributes();
            if (attributes != null) {
                attributes.gravity = 80;
                attributes.width = -1;
                attributes.height = (int) UIUtils.dip2Px(this.mContext, 360.0f);
            }
        } else {
            attributes = null;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
        setCanceledOnTouchOutside(true);
        initView();
        requestScore();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_rate_ui_PoiRateDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_rate_ui_PoiRateDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(appCompatDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                c2252541CzJ.LJIIIIZZ(appCompatDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(appCompatDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(appCompatDialog));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiRateDialog(Context mContext, C1347250l3Q param, HashMap<String, String> paramMap) {
        super(mContext, R.style.__res_0x7f1209f7);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        this.mContext = mContext;
        this.param = param;
        this.paramMap = paramMap;
        this.compositeDisposable = new CompositeDisposable();
        this.mPoiRateId = "";
        this.mPoiRatePrompt = "";
    }
}
