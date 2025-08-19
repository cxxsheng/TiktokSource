package com.ss.android.ugc.aweme.poi.search;

import X.C1002310c54;
import X.C1015760cQl;
import X.C103I;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1490740omr;
import X.C1492340opR;
import X.C1534150pus;
import X.C1534170puu;
import X.C161U;
import X.C16JT;
import X.C16JU;
import X.C16JV;
import X.C16JW;
import X.C16JZ;
import X.C1865307Ce;
import X.C1903590zWk;
import X.C1906470zbO;
import X.C20787016Ft;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C319580CXx;
import X.C818860VxZ;
import X.C895903Vi;
import Y.ACListenerS79S0100000_42;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.poi.toolkit.fps.FpsKit;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.poi.model.PoiOperationType;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor;
import com.ss.android.ugc.aweme.poi.api.PoiAwemeAddPoiApi;
import com.ss.android.ugc.aweme.poi.bean.PoiAwemeAddPoiResp;
import com.ss.android.ugc.aweme.poi.bean.PoiCpsInfo;
import com.ss.android.ugc.aweme.poi.bean.SearchTab;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.search.PoiSearchDialog;
import com.ss.android.ugc.aweme.poi.search.utils.PoiSearchDialogParams;
import com.ss.android.ugc.aweme.poi.ui.PoiActivityDetailActivity;
import com.ss.android.ugc.aweme.poi.ui.PoiAwemeAddPoiTipDialog;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class PoiSearchDialog extends Dialog {
    public boolean hasMobPoiActivityShow;
    public String mActivityDescription;
    public String mActivityId;
    public String mActivitySchema;
    public String mActivitySource;
    public String mAwemeAddPoiEventType;
    public String mAwemeId;
    public Context mContext;
    public long mCreatedTime;
    public PoiStruct mCurPoiForSimpleSteps;
    public ImmersionBar mImmersionBar;
    public boolean mIsFromAwemeAddPoi;
    public boolean mIsFromLive;
    public boolean mIsFromPublishView;
    public ImageView mIvClose;
    public long mLayoutInflateTime;
    public C16JV mOnPOIChangeListener;
    public C16JW mPagerAdapter;
    public long mParamInitTime;
    public PoiSearchDialogParams mPoiSearchDialogParams;
    public PoiSearchDialogTitle mPoiSearchDialogTitle;
    public View mSearchLayout;
    public ViewPager mSearchViewPager;
    public long mStartCreateTime;
    public String mTagId;
    public long mViewInitTime;

    public void com_ss_android_ugc_aweme_poi_search_PoiSearchDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_poi_search_PoiSearchDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_poi_search_PoiSearchDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private Map<String, String> getPublishParam() {
        HashMap map = new HashMap();
        map.put("is_open_gps_guide", String.valueOf(this.mPagerAdapter.b.getOpenGpsGuideCode()));
        return map;
    }

    private void hideIME() {
        C16JW c16jw = this.mPagerAdapter;
        ((C16JZ) ((ArrayList) c16jw.a).get(c16jw.c)).hideIme();
    }

    private void initEvent() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mSearchLayout, new ACListenerS79S0100000_42(this, 86));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mIvClose, new ACListenerS79S0100000_42(this, 87));
    }

    public String getCurrentLogId() {
        C16JW c16jw = this.mPagerAdapter;
        return ((C16JZ) ((ArrayList) c16jw.a).get(c16jw.c)).getCurrentLogId();
    }

    public String getPoiSearchRegionType() {
        C16JW c16jw = this.mPagerAdapter;
        return ((C16JZ) ((ArrayList) c16jw.a).get(c16jw.c)).getPoiSearchRegionType();
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C16JW c16jw = this.mPagerAdapter;
        c16jw.d = true;
        ((C16JZ) ((ArrayList) c16jw.a).get(c16jw.c)).onPageSelected();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        hideIME();
        ImmersionBar immersionBar = this.mImmersionBar;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        C16JW c16jw = this.mPagerAdapter;
        if (c16jw != null) {
            Iterator it = ((ArrayList) c16jw.a).iterator();
            while (it.hasNext()) {
                ((C16JZ) it.next()).onPageDestroy();
            }
        }
        synchronized (C1903590zWk.LIZ) {
            C1906470zbO c1906470zbO = C1903590zWk.LIZIZ;
            if (c1906470zbO != null) {
                c1906470zbO.LIZ.LIZJ();
            }
            C1903590zWk.LIZIZ = null;
        }
        super.dismiss();
    }

    private void initView() {
        View viewFindViewById = findViewById(R.id.status_bar);
        this.mIvClose = (ImageView) findViewById(R.id.t9__res_0x7f0a84c5);
        this.mSearchLayout = findViewById(R.id.t_d_res_0x7f0a84cc);
        this.mPoiSearchDialogTitle = (PoiSearchDialogTitle) findViewById(R.id.v0__res_0x7f0a901a);
        this.mSearchViewPager = (ViewPager) findViewById(R.id.t_n_res_0x7f0a84d6);
        try {
            ImmersionBar immersionBarWith = ImmersionBar.with((Activity) this.mContext, this, "PoiSearchDialog");
            this.mImmersionBar = immersionBarWith;
            immersionBarWith.statusBarColor(R.color.Transparent);
            immersionBarWith.statusBarDarkFont(true);
            immersionBarWith.init();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.poi173", "inv", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        viewFindViewById.getLayoutParams().height = StatusBarUtils.getStatusBarHeight(this.mContext);
    }

    private void mobPageCreate() {
        long j = this.mCreatedTime;
        long j2 = j - this.mStartCreateTime;
        long j3 = this.mLayoutInflateTime;
        long j4 = j3 - j;
        long j5 = this.mParamInitTime;
        long j6 = j5 - j3;
        long j7 = this.mViewInitTime - j5;
        synchronized (C1903590zWk.LIZ) {
            C1906470zbO c1906470zbO = C1903590zWk.LIZIZ;
            if (c1906470zbO != null) {
                if (c1906470zbO.LJ) {
                    return;
                }
                PoiChainDurationMonitor poiChainDurationMonitor = c1906470zbO.LIZIZ;
                C1015760cQl c1015760cQl = new C1015760cQl("poi_page_create");
                c1015760cQl.LIZLLL = true;
                c1015760cQl.LIZ("activity_create", String.valueOf(j2));
                c1015760cQl.LIZ("layout_inflate", String.valueOf(j4));
                c1015760cQl.LIZ("param_init", String.valueOf(j6));
                c1015760cQl.LIZ("view_init", String.valueOf(j7));
                poiChainDurationMonitor.LIZLLL(c1015760cQl.LIZJ());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initEvent$1(View view) {
        hideIME();
    }

    public void setOnPoiChangeListener(C16JV c16jv) {
        this.mOnPOIChangeListener = c16jv;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public void setNotShowNoMyLocation(boolean z) {
        this.mPagerAdapter.b.setNotShowNoMyLocation(z);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(PoiSearchDialog poiSearchDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(poiSearchDialog, false);
        }
        poiSearchDialog.com_ss_android_ugc_aweme_poi_search_PoiSearchDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(PoiSearchDialog poiSearchDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(poiSearchDialog, true);
        }
        poiSearchDialog.com_ss_android_ugc_aweme_poi_search_PoiSearchDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(PoiSearchDialog poiSearchDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(poiSearchDialog, false);
        }
        poiSearchDialog.com_ss_android_ugc_aweme_poi_search_PoiSearchDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initEvent$2(View view) {
        C1534150pus.LIZJ.getClass();
        C1534150pus c1534150pusLIZ = C1534170puu.LIZ();
        c1534150pusLIZ.getClass();
        c1534150pusLIZ.LIZ(PoiOperationType.CLOSE_POI_LIST, "");
        dismiss();
    }

    private void setPoiActivityTitle(String poiActivityTitle) {
        if (!TextUtils.isEmpty(poiActivityTitle)) {
            C16JW c16jw = this.mPagerAdapter;
            c16jw.getClass();
            Intrinsics.checkNotNullParameter(poiActivityTitle, "poiActivityTitle");
            c16jw.b.setPoiActivityTitle(poiActivityTitle);
        }
    }

    @Subscribe(priority = 2, threadMode = ThreadMode.POSTING)
    public void onPoiListInfoChooseEvent(C1492340opR c1492340opR) {
        EventBusWrapper.post(new C16JU(new PoiStruct(), 0));
        EventBus.getDefault().cancelEventDelivery(c1492340opR);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void refreshPoiData(C20787016Ft c20787016Ft) {
        Iterator it = ((ArrayList) this.mPagerAdapter.a).iterator();
        while (it.hasNext()) {
            ((C16JZ) it.next()).LJI();
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Unit lambda$onEvent$3(final C16JU c16ju) {
        String awemeId = this.mAwemeId;
        String poiId = c16ju.LIZIZ.poiId;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        PoiAwemeAddPoiApi.LIZ.getClass();
        C103I.LIZ().awemeAddPoi(awemeId, poiId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PoiAwemeAddPoiResp>() { // from class: X.16JX
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                DmtToast.makeNeutralToast(this.b.mContext, R.string.__res_0x7f111bb0).show();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", this.b.mAwemeAddPoiEventType);
                C1002310c54.LIZJ("add_poi_guide_fail", eventMapBuilderNewBuilder.builder());
            }

            @Override // io.reactivex.Observer
            public final void onNext(PoiAwemeAddPoiResp poiAwemeAddPoiResp) {
                PoiAwemeAddPoiResp poiAwemeAddPoiResp2 = poiAwemeAddPoiResp;
                if (poiAwemeAddPoiResp2.LJJLIIIJLJLI() != null && poiAwemeAddPoiResp2.LJJLIIIJLJLI().booleanValue()) {
                    ((C16JT) this.b.mOnPOIChangeListener).LIZ(c16ju);
                    this.b.dismiss();
                    return;
                }
                DmtToast.makeNeutralToast(this.b.mContext, R.string.__res_0x7f111bb0).show();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", Boolean.valueOf(this.b.mIsFromAwemeAddPoi));
                C1002310c54.LIZJ("add_poi_guide_fail", eventMapBuilderNewBuilder.builder());
            }
        });
        return Unit.INSTANCE;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPoiChooseFromMarketEvent(C1490740omr c1490740omr) {
        C16JW c16jw = this.mPagerAdapter;
        if (c16jw != null) {
            PoiStruct selectPoi = ((C16JZ) ((ArrayList) c16jw.a).get(c16jw.c)).getSelectPoi();
            if (selectPoi == null) {
                return;
            }
            SearchTab.Store.getValue();
            EventBusWrapper.post(new C16JU(selectPoi));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPoiCpsInfoChooseEvent(C319580CXx c319580CXx) {
        C16JW c16jw = this.mPagerAdapter;
        PoiStruct selectPoi = ((C16JZ) ((ArrayList) c16jw.a).get(c16jw.c)).getSelectPoi();
        if (selectPoi == null) {
            return;
        }
        SearchTab.Store.getValue();
        EventBusWrapper.post(new C16JU(selectPoi));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPoiForceClose(C895903Vi c895903Vi) {
        JSONObject jSONObject;
        if (c895903Vi != null && TextUtils.equals(c895903Vi.LIZ, "notification") && (jSONObject = c895903Vi.LIZIZ) != null && TextUtils.equals(jSONObject.optString("eventName"), "force_close_add_store_sign_window")) {
            dismiss();
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_search_PoiSearchDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    private void initData(int i) throws Resources.NotFoundException {
        C16JW c16jw = new C16JW(this.mContext, this.mPoiSearchDialogParams);
        this.mPagerAdapter = c16jw;
        this.mSearchViewPager.setAdapter(c16jw);
        this.mPoiSearchDialogTitle.setViewPager(this.mSearchViewPager);
        PoiSearchDialogTitle poiSearchDialogTitle = this.mPoiSearchDialogTitle;
        PoiSearchDialogParams params = this.mPoiSearchDialogParams;
        poiSearchDialogTitle.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.isFromLive()) {
            poiSearchDialogTitle.getMSearchTvTitle().setText(R.string.__res_0x7f1169d3);
        } else {
            poiSearchDialogTitle.getMSearchTvTitle().setText(R.string.__res_0x7f1102e5);
        }
        boolean z = false;
        if (params.isShopSearchShown() && !params.isFromLive()) {
            poiSearchDialogTitle.getMLineBottom().setVisibility(0);
            poiSearchDialogTitle.getMTabLayout().setVisibility(0);
            poiSearchDialogTitle.getMSearchTvTitle().setVisibility(8);
            poiSearchDialogTitle.getMTabLayout().setTabMargin(20);
        } else {
            poiSearchDialogTitle.getMTabLayout().setVisibility(4);
            poiSearchDialogTitle.getMLineBottom().setVisibility(4);
            poiSearchDialogTitle.getMSearchTvTitle().setVisibility(0);
        }
        this.mSearchViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.16JY
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i2, float f, int i3) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i2) {
                C16JW c16jw2;
                if (i2 == 1 && (c16jw2 = this.a.mPagerAdapter) != null) {
                    ((C16JZ) ((ArrayList) c16jw2.a).get(c16jw2.c)).hideIme();
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i2) {
                C16JW c16jw2 = this.a.mPagerAdapter;
                if (c16jw2 != null && c16jw2.c != i2 && i2 >= 0 && i2 < ((ArrayList) c16jw2.a).size()) {
                    c16jw2.c = i2;
                    if (c16jw2.d) {
                        ((C16JZ) ((ArrayList) c16jw2.a).get(i2)).onPageSelected();
                    }
                }
            }
        });
        setNotShowNoMyLocation(this.mIsFromLive);
        setPoiActivityTitle(this.mActivityDescription);
        this.mSearchViewPager.setCurrentItem(i);
        if (ABManager.getInstance().getIntValue(true, "client_poi_optimize_search_cps", 31744, 0) == 1) {
            z = true;
        }
        C161U.LIZ = z;
    }

    @Subscribe
    public void onEvent(final C16JU c16ju) {
        int i = c16ju.LIZ;
        if (i == 4) {
            if (!this.hasMobPoiActivityShow) {
                this.hasMobPoiActivityShow = true;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "poi_choose_page");
                eventMapBuilderNewBuilder.appendParam("tag_related_type", this.mActivitySource);
                eventMapBuilderNewBuilder.appendParam("banner_id", this.mActivityId);
                if (TextUtils.equals("challenge", this.mActivitySource)) {
                    eventMapBuilderNewBuilder.appendParam("tag_id", this.mTagId);
                }
                C1002310c54.LIZJ("show_poi_event", eventMapBuilderNewBuilder.builder());
                return;
            }
            return;
        }
        if (i == 3) {
            hideIME();
            if (!TextUtils.isEmpty(this.mActivitySchema)) {
                Activity activity = (Activity) this.mContext;
                String schemaUrl = this.mActivitySchema;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(schemaUrl, "schemaUrl");
                Intent intent = new Intent(activity, (Class<?>) PoiActivityDetailActivity.class);
                intent.putExtra("schema_url", schemaUrl);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                activity.overridePendingTransition(R.anim.__res_0x7f010265, 0);
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "poi_choose_page");
            eventMapBuilderNewBuilder2.appendParam("tag_related_type", this.mActivitySource);
            eventMapBuilderNewBuilder2.appendParam("banner_id", this.mActivityId);
            if (TextUtils.equals("challenge", this.mActivitySource)) {
                eventMapBuilderNewBuilder2.appendParam("tag_id", this.mTagId);
            }
            C1002310c54.LIZJ("click_poi_event", eventMapBuilderNewBuilder2.builder());
            return;
        }
        if (this.mOnPOIChangeListener != null) {
            c16ju.LJFF = getPublishParam();
            if (this.mIsFromAwemeAddPoi && c16ju.LIZ == 2) {
                Context context = this.mContext;
                String eventType = this.mAwemeAddPoiEventType;
                PoiStruct poiStruct = c16ju.LIZIZ;
                Function0 function0 = new Function0() { // from class: X.16Jb
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return this.a.lambda$onEvent$3(c16ju);
                    }
                };
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new PoiAwemeAddPoiTipDialog(context, eventType, poiStruct, function0));
                return;
            }
            ((C16JT) this.mOnPOIChangeListener).LIZ(c16ju);
            dismiss();
        }
    }

    public PoiSearchDialog(Activity activity, Bundle bundle) {
        this(activity, 0, bundle);
    }

    public static /* synthetic */ void lambda$new$0(Window window, DialogInterface dialogInterface) {
        if (window != null) {
            window.setWindowAnimations(R.style.__res_0x7f120a07);
        }
    }

    public PoiSearchDialog(Activity activity, int i, Bundle bundle) throws Resources.NotFoundException {
        super(activity, R.style.__res_0x7f120a12);
        this.mCreatedTime = SystemClock.elapsedRealtime();
        setContentView(R.layout.__res_0x7f0d28b7);
        this.mLayoutInflateTime = SystemClock.elapsedRealtime();
        int i2 = 0;
        if (bundle != null) {
            String string = bundle.getString("candidateloc", "");
            String string2 = bundle.getString("top_ids_by_video", "");
            String string3 = bundle.getString("hash_tag", "");
            boolean z = bundle.getBoolean("enable_global_search");
            this.mIsFromLive = bundle.getBoolean("is_from_live", false);
            boolean z2 = bundle.getBoolean("is_in_room", false);
            this.mIsFromAwemeAddPoi = bundle.getBoolean("is_from_aweme_add_poi", false);
            this.mActivityDescription = bundle.getString("poi_activity_description", "");
            this.mActivitySource = bundle.getString("poi_activity_source", "");
            this.mActivityId = bundle.getString("poi_activity_id", "");
            this.mTagId = bundle.getString("poi_tag_id", "");
            this.mActivitySchema = bundle.getString("poi_activity_schema", "");
            this.mAwemeId = bundle.getString("add_poi_aweme_id", "");
            this.mAwemeAddPoiEventType = bundle.getString("add_poi_event_type", "");
            String string4 = bundle.getString("creation_id", "");
            boolean z3 = bundle.getBoolean("poi_is_simple_step_code");
            String string5 = bundle.getString("shoot_way");
            int i3 = bundle.getInt("poi_dialog_default_tab", 0);
            Serializable serializable = bundle.getSerializable("poi_cur_poi_for_simple_step");
            boolean z4 = bundle.getBoolean("is_store_search_show", false);
            String string6 = bundle.getString("current_poi_id");
            PoiCpsInfo poiCpsInfo = (PoiCpsInfo) bundle.getSerializable("current_poi_cps_info");
            this.mIsFromPublishView = bundle.getBoolean("is_from_publish_view", false);
            this.mStartCreateTime = bundle.getLong("activity_create_start_timestamps", SystemClock.elapsedRealtime());
            if (serializable != null) {
                this.mCurPoiForSimpleSteps = (PoiStruct) serializable;
            }
            this.mPoiSearchDialogParams = new PoiSearchDialogParams(string, string2, string3, this.mIsFromLive, false, false, "", z2, this.mAwemeId, string4, z3, this.mCurPoiForSimpleSteps, string5, z4, string6, poiCpsInfo, z, false, new HashMap(), this.mIsFromPublishView, false);
            i2 = i3;
        }
        this.mParamInitTime = SystemClock.elapsedRealtime();
        final Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(34);
            C1903590zWk c1903590zWk = C1903590zWk.LIZ;
            long j = this.mStartCreateTime;
            boolean zIsShopSearchShown = this.mPoiSearchDialogParams.isShopSearchShown();
            synchronized (c1903590zWk) {
                if (C1903590zWk.LIZIZ != null) {
                    C1906470zbO c1906470zbO = C1903590zWk.LIZIZ;
                    if (c1906470zbO != null) {
                        c1906470zbO.LIZ.LIZJ();
                    }
                    C1903590zWk.LIZIZ = null;
                }
                if (getWindow() != null) {
                    Window window2 = getWindow();
                    if (window2 != null) {
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                        C1903590zWk.LIZIZ = new C1906470zbO(j, window2, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, zIsShopSearchShown, i2);
                    }
                    FpsKit.INSTANCE.getClass();
                    FpsKit.LIZIZ(this);
                }
            }
        }
        this.mContext = activity;
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.16Ja
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                PoiSearchDialog.lambda$new$0(window, dialogInterface);
            }
        });
        initView();
        initEvent();
        initData(i2);
        this.mViewInitTime = SystemClock.elapsedRealtime();
        mobPageCreate();
    }
}
