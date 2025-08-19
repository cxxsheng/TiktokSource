package com.ss.android.ugc.aweme.poi.live.ui;

import X.C0L2B;
import X.C0XNL;
import X.C1002310c54;
import X.C1006140cBF;
import X.C1489200okN;
import X.C160X;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS555S0100000_31;
import Y.ACallableS135S0200000_42;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.app.ActivityCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.IPoiSearchService;
import com.ss.android.ugc.aweme.poi.api.PoiApi;
import com.ss.android.ugc.aweme.poi.bean.PoiRoomResponse;
import com.ss.android.ugc.aweme.poi.live.api.PoiBindLiveApi;
import com.ss.android.ugc.aweme.poi.live.ui.LivePoiDialogForAnchor;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiExtension;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.services.PoiSearchService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LivePoiDialogForAnchor extends AppCompatDialog {
    public final boolean isInRoom;
    public final Context mContext;
    public Disposable mDisposable;
    public boolean mHasCoupon;
    public boolean mHasSpu;
    public int mHeightHigh;
    public int mHeightLow;
    public PoiDetail mPoiDetail;
    public String mPoiIdForLiveAnchor;
    public final String poiId;
    public final long roomId;

    public final void requestLocationPermission() {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-request_permission_in_live_anchor_in_poi", "");
        try {
            com_ss_android_ugc_aweme_poi_live_ui_LivePoiDialogForAnchor_actual_fork_by_bpea_requestLocationPermission();
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final void deletePoiImpl() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LivePoiDeleteDialogForAnchor(this.mContext, new ALambdaS873S0100000_42(this, 470)));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Disposable disposable;
        super.dismiss();
        Disposable disposable2 = this.mDisposable;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.mDisposable) != null) {
            disposable.dispose();
        }
    }

    private final void initView() {
        if (this.isInRoom) {
            ((TextView) findViewById(R.id.title)).setText(R.string.__res_0x7f1169bb);
            queryPoiDetailByRoomId();
        } else {
            ((TextView) findViewById(R.id.title)).setText(R.string.__res_0x7f1169ba);
            initViewBeforeLive();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.qgx), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.poi.live.ui.LivePoiDialogForAnchor.initView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                if (LivePoiDialogForAnchor.this.mPoiDetail != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LivePoiManagementDialogForAnchors(LivePoiDialogForAnchor.this.getMContext(), new ALambdaS833S0100000_2(LivePoiDialogForAnchor.this, 355), new ALambdaS833S0100000_2(LivePoiDialogForAnchor.this, 356)));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.l.ui.LivePoiDialogForAnchor$initView$1", "com_ss_android_ugc_aweme_poi_live_ui_LivePoiDialogForAnchor$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    private final void com_ss_android_ugc_aweme_poi_live_ui_LivePoiDialogForAnchor_actual_fork_by_bpea_requestLocationPermission() {
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (!companion.isLocationPermissionsGranted()) {
            Context context = this.mContext;
            if (context instanceof Activity) {
                String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
                if (ActivityCompat.shouldShowRequestPermissionRationale((Activity) context, strArr[0]) && ActivityCompat.shouldShowRequestPermissionRationale((Activity) this.mContext, strArr[1])) {
                    companion.getINSTANCE().requestLocationPermissionWithCertification((Activity) this.mContext, TokenCert.Companion.with("bpea-request_permission_in_live_anchor_in_poi"), new C0L2B() { // from class: X.1604
                        @Override // X.C0L2B
                        public final void onPermissionDenied() {
                        }

                        @Override // X.C0L2B
                        public final void onPermissionGranted() {
                            this.LIZ.jumpToSelectPoiDialog();
                        }
                    });
                    return;
                }
                Context context2 = this.mContext;
                ACListenerS555S0100000_31 aCListenerS555S0100000_31 = new ACListenerS555S0100000_31(this, 3);
                AlertDialog.Builder builder = new AlertDialog.Builder(context2);
                builder.setMessage(R.string.__res_0x7f1169d0);
                builder.setPositiveButton(R.string.__res_0x7f1169cf, aCListenerS555S0100000_31);
                builder.setNegativeButton(R.string.__res_0x7f1169ce, new DialogInterface.OnClickListener() { // from class: X.0mn6
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialog, int i) {
                        Intrinsics.checkNotNullParameter(dialog, "dialog");
                        dialog.dismiss();
                    }
                });
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(builder);
                return;
            }
        }
        jumpToSelectPoiDialog();
    }

    private final void initStatusView() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.mContext), R.layout.__res_0x7f0d29a0, null, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3y_res_0x7f0a0501), new ACListenerS40S0100000_2(this, 3378));
        DmtStatusView dmtStatusView = (DmtStatusView) findViewById(R.id.y0f);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this.mContext);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setEmptyView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        builderCreateDefaultBuilder.setColorMode(1);
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS43S0100000_6(this, 546));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
    }

    private final void initViewBeforeLive() {
        findViewById(R.id.e3b).setVisibility(8);
        if (TextUtils.isEmpty(this.mPoiIdForLiveAnchor)) {
            ((DmtStatusView) findViewById(R.id.y0f)).showEmpty();
            ((TextView) findViewById(R.id.qgx)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.mContext.getResources(), R.color.__res_0x7f060198));
        } else {
            ((TextView) findViewById(R.id.qgx)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.mContext.getResources(), R.color.TextPrimary));
            queryPoiDetailByPoiId(this.mPoiIdForLiveAnchor);
        }
    }

    private final void queryPoiDetailByRoomId() {
        if (this.roomId == 0) {
            C1489200okN.LIZ.getClass();
            queryPoiDetailByPoiId(C1489200okN.LIZJ);
            return;
        }
        findViewById(R.id.e3b).setVisibility(8);
        ((DmtStatusView) findViewById(R.id.y0f)).showLoading();
        PoiBindLiveApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(PoiBindLiveApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ((PoiBindLiveApi) objCreate).queryPoiDetailByRoomId(String.valueOf(this.roomId)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new Observer<PoiRoomResponse>() { // from class: X.09DZ
            @Override // io.reactivex.Observer
            public final void onComplete() {
                LivePoiDialogForAnchor livePoiDialogForAnchor = this.a;
                if (livePoiDialogForAnchor.mPoiDetail != null) {
                    livePoiDialogForAnchor.findViewById(R.id.e3b).setVisibility(0);
                    ((DmtStatusView) this.a.findViewById(R.id.y0f)).reset();
                } else {
                    livePoiDialogForAnchor.findViewById(R.id.e3b).setVisibility(8);
                    ((DmtStatusView) this.a.findViewById(R.id.y0f)).showEmpty();
                    ((TextView) this.a.findViewById(R.id.qgx)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getMContext().getResources(), R.color.__res_0x7f060198));
                }
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.mDisposable = d;
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                LivePoiDialogForAnchor livePoiDialogForAnchor = this.a;
                livePoiDialogForAnchor.mPoiDetail = null;
                ((DmtStatusView) livePoiDialogForAnchor.findViewById(R.id.y0f)).showEmpty();
                ((TextView) this.a.findViewById(R.id.qgx)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getMContext().getResources(), R.color.__res_0x7f060198));
            }

            @Override // io.reactivex.Observer
            public final void onNext(PoiRoomResponse poiRoomResponse) throws Resources.NotFoundException {
                PoiRoomResponse response = poiRoomResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                C09AF c09afLJJLIIIJLJLI = response.LJJLIIIJLJLI();
                if (c09afLJJLIIIJLJLI != null && c09afLJJLIIIJLJLI.LIZ() != null) {
                    this.a.mPoiDetail = PoiDetail.mapToPoiDetailFromCommonStruct(response.LJJLIIIJLJLI().LIZ());
                    this.a.fillPoiInfo();
                } else {
                    LivePoiDialogForAnchor livePoiDialogForAnchor = this.a;
                    livePoiDialogForAnchor.mPoiDetail = null;
                    ((DmtStatusView) livePoiDialogForAnchor.findViewById(R.id.y0f)).showEmpty();
                    ((TextView) this.a.findViewById(R.id.qgx)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getMContext().getResources(), R.color.__res_0x7f060198));
                }
            }
        });
    }

    public final void jumpToSelectPoiDialog() {
        Activity activity;
        IPoiSearchService iPoiSearchServiceLJII = PoiSearchService.LJII();
        if (iPoiSearchServiceLJII == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("candidateloc", "");
        bundle.putBoolean("enable_global_search", false);
        bundle.putBoolean("is_over_sea", false);
        bundle.putBoolean("is_from_live", true);
        bundle.putBoolean("is_in_room", this.isInRoom);
        Context context = this.mContext;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(iPoiSearchServiceLJII.LIZ(activity, bundle, new C160X() { // from class: X.1603
            @Override // X.C160X
            public final void LIZ(IPoiSearchService.ResultType resultType, PoiStruct poiStruct, String str, int i) {
                String str2;
                String str3;
                C1489200okN c1489200okN = C1489200okN.LIZ;
                String str4 = null;
                if (poiStruct != null) {
                    str2 = poiStruct.poiId;
                } else {
                    str2 = null;
                }
                c1489200okN.getClass();
                C1489200okN.LIZJ = str2;
                if (poiStruct != null) {
                    str3 = poiStruct.poiName;
                } else {
                    str3 = null;
                }
                C1489200okN.LIZLLL = str3;
                LivePoiDialogForAnchor livePoiDialogForAnchor = this.LIZ;
                if (poiStruct != null) {
                    str4 = poiStruct.poiId;
                }
                livePoiDialogForAnchor.queryPoiDetailByPoiId(str4);
                this.LIZ.mobChoosePoiEvent(poiStruct);
            }
        }));
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fillPoiInfo() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.live.ui.LivePoiDialogForAnchor.fillPoiInfo():void");
    }

    public final void mobChoosePoiEvent(PoiStruct poiStruct) {
        Task.call(new ACallableS135S0200000_42(this, poiStruct, 6), MobClickHelper.getExecutorService());
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d28c1);
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
        }
        initLayoutParams(this.mHeightHigh);
        initStatusView();
        initView();
    }

    public final void initLayoutParams(int i) {
        WindowManager.LayoutParams attributes;
        Window window = getWindow();
        if (window != null) {
            attributes = window.getAttributes();
            if (attributes != null) {
                attributes.gravity = 80;
                attributes.width = -1;
                attributes.height = i;
            }
        } else {
            attributes = null;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
        setCanceledOnTouchOutside(true);
    }

    public final void mobChoosePoiEventImpl(PoiStruct poiStruct) {
        Object obj;
        String str;
        String str2;
        String str3;
        String str4 = null;
        if (poiStruct != null) {
            obj = poiStruct.get("keyword");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            Object obj2 = poiStruct.get("keyword");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            str = (String) obj2;
        } else {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            str2 = "default_search_poi";
        } else {
            str2 = "search_poi";
        }
        if (this.isInRoom) {
            str3 = "live_take_detail";
        } else {
            str3 = "live_take_entrance";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("keyword", str);
        if (poiStruct != null) {
            str4 = poiStruct.poiId;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str4);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("choose_poi", mapBuilder);
    }

    public final void queryPoiDetailByPoiId(String str) {
        findViewById(R.id.e3b).setVisibility(8);
        ((DmtStatusView) findViewById(R.id.y0f)).showLoading();
        if (str != null) {
            boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
            PoiApi.LIZ.queryPoiDetailForLive(str, "all", 0, C1006140cBF.LIZJ(), zIsLocationEnabled ? 1 : 0).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new Observer<PoiDetail>() { // from class: X.1602
                @Override // io.reactivex.Observer
                public final void onComplete() {
                    this.a.findViewById(R.id.e3b).setVisibility(0);
                    ((DmtStatusView) this.a.findViewById(R.id.y0f)).reset();
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.mDisposable = d;
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    ((DmtStatusView) this.a.findViewById(R.id.y0f)).showError();
                }

                @Override // io.reactivex.Observer
                public final void onNext(PoiDetail poiDetail) throws Resources.NotFoundException {
                    String poiId;
                    PoiDetail poiDetail2 = poiDetail;
                    Intrinsics.checkNotNullParameter(poiDetail2, "poiDetail");
                    PoiDetail poiDetail3 = this.a.mPoiDetail;
                    String poiName = null;
                    if (poiDetail3 != null) {
                        poiId = poiDetail3.getPoiId();
                    } else {
                        poiId = null;
                    }
                    if (!TextUtils.equals(poiId, poiDetail2.getPoiId())) {
                        LivePoiDialogForAnchor livePoiDialogForAnchor = this.a;
                        String poiId2 = poiDetail2.getPoiId();
                        Intrinsics.checkNotNullExpressionValue(poiId2, "getPoiId(...)");
                        livePoiDialogForAnchor.bindLivePoi(1, poiId2);
                    }
                    this.a.mPoiDetail = poiDetail2;
                    C1489200okN c1489200okN = C1489200okN.LIZ;
                    String poiId3 = poiDetail2.getPoiId();
                    c1489200okN.getClass();
                    C1489200okN.LIZJ = poiId3;
                    PoiDetail poiDetail4 = this.a.mPoiDetail;
                    if (poiDetail4 != null) {
                        poiName = poiDetail4.getPoiName();
                    }
                    C1489200okN.LIZLLL = poiName;
                    this.a.fillPoiInfo();
                }
            });
        }
    }

    public final void bindLivePoi(int i, String str) {
        if (this.isInRoom && this.roomId != 0) {
            PoiBindLiveApi.LIZ.getClass();
            Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(PoiBindLiveApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            ((PoiBindLiveApi) objCreate).bindLivePoi(str, String.valueOf(this.roomId), i).subscribeOn(Schedulers.io()).subscribe();
        }
    }

    private final String getBusinessTime(Context context, PoiDetail poiDetail) throws Resources.NotFoundException {
        String enterpriseBusinessTime;
        PoiExtension poiExtension;
        if (poiDetail == null) {
            return null;
        }
        if (poiDetail.isPoiOwnerValid()) {
            enterpriseBusinessTime = poiDetail.getEnterpriseBusinessTime(context.getResources().getStringArray(R.array.__res_0x7f030077), context.getResources().getString(R.string.__res_0x7f116ada));
        } else {
            enterpriseBusinessTime = null;
        }
        if (StringUtils.isEmpty(enterpriseBusinessTime) && (poiExtension = poiDetail.poiExtension) != null) {
            enterpriseBusinessTime = poiExtension.open_time;
        }
        if (StringUtils.isEmpty(enterpriseBusinessTime)) {
            return null;
        }
        String string = context.getResources().getString(R.string.__res_0x7f116adb);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{enterpriseBusinessTime}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePoiDialogForAnchor(Context mContext, String str, boolean z, long j) {
        super(mContext, R.style.__res_0x7f1209f7);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.poiId = str;
        this.isInRoom = z;
        this.roomId = j;
        this.mHeightHigh = (int) (UIUtils.getScreenHeight(mContext) * 0.6f);
        this.mHeightLow = (int) (UIUtils.getScreenHeight(mContext) * 0.4f);
        this.mPoiIdForLiveAnchor = str;
    }
}
