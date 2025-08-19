package com.ss.android.ugc.aweme.favorites.ui;

import X.C0XNL;
import X.InterfaceC1341470ku6;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes13.dex */
public class UnFavouritesDialog extends BottomSheetDialog implements InterfaceC1341470ku6, View.OnClickListener {
    public Aweme mAweme;
    public CollectActionPresenter mCollectActionPresenter;
    public Context mContext;
    public String mEnterFrom;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_favorites_ui_UnFavouritesDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private void initCancelButton() {
        View viewFindViewById = findViewById(R.id._3sg_res_0x7f0ac147);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this);
        }
    }

    private void initUnfavouriteView() {
        View viewFindViewById = findViewById(R.id._3sh_res_0x7f0ac148);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this);
        }
    }

    private void initView() {
        initUnfavouriteDialog();
        initUnfavouriteView();
        initCancelButton();
    }

    private void initPresenter() {
        CollectActionPresenter collectActionPresenter = new CollectActionPresenter();
        this.mCollectActionPresenter = collectActionPresenter;
        collectActionPresenter.aweme = this.mAweme;
        collectActionPresenter.setEnterFrom(this.mEnterFrom);
        this.mCollectActionPresenter.LJJ(this);
    }

    private void initUnfavouriteDialog() {
        int screenHeight = UIUtils.getScreenHeight(this.mContext) - UIUtils.getStatusBarHeight(this.mContext);
        Window window = getWindow();
        if (window != null) {
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.gravity = 80;
            getWindow().setAttributes(attributes);
            setCanceledOnTouchOutside(true);
        }
    }

    private void unFavouriteAweme() {
        CollectActionPresenter collectActionPresenter = this.mCollectActionPresenter;
        if (collectActionPresenter != null) {
            collectActionPresenter.sendRequest(2, this.mAweme.getAid(), 0);
            IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (iPoiMobServiceLJJIJIL != null) {
                iPoiMobServiceLJJIJIL.LJIJJ(eventMapBuilderNewBuilder, this.mAweme);
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", this.mEnterFrom);
            eventMapBuilderNewBuilder.appendParam("group_id", this.mAweme.getAid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_favourite_video", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.ui.UnFavouritesDialog", "com.ss.android.ugc.aweme.favorites.ui.UnFavouritesDialog", "unFavouriteAweme", "()V", "0");
        }
    }

    @Override // X.InterfaceC1341470ku6
    public void onCollectSuccess(BaseResponse baseResponse) {
        AwemeService.LJIJI().LJIIJ(0, this.mAweme);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d05d5);
        initView();
        initPresenter();
    }

    public void com_ss_android_ugc_aweme_favorites_ui_UnFavouritesDialog__onClick$___twin___(View view) {
        int id = view.getId();
        if (id == R.id._3sh_res_0x7f0ac148) {
            unFavouriteAweme();
            dismiss();
        } else {
            if (id != R.id._3sg_res_0x7f0ac147) {
                return;
            }
            dismiss();
        }
    }

    @Override // X.InterfaceC1341470ku6
    public void onCollectFailed(Exception exc) {
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f110fa1).show();
    }

    public static void com_ss_android_ugc_aweme_favorites_ui_UnFavouritesDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(UnFavouritesDialog unFavouritesDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_favorites_ui_UnFavouritesDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(unFavouritesDialog, view);
        } else {
            OperateMonitor.onClick(view, unFavouritesDialog.getClass().getName());
            com_ss_android_ugc_aweme_favorites_ui_UnFavouritesDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(unFavouritesDialog, view);
        }
    }

    public static void com_ss_android_ugc_aweme_favorites_ui_UnFavouritesDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(UnFavouritesDialog unFavouritesDialog, View view) {
        String simpleName;
        unFavouritesDialog.com_ss_android_ugc_aweme_favorites_ui_UnFavouritesDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(unFavouritesDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.ui.UnFavouritesDialog", "com_ss_android_ugc_aweme_favorites_ui_UnFavouritesDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public UnFavouritesDialog(Context context, Aweme aweme, String str) {
        this(context, aweme, str, R.style.__res_0x7f120924);
    }

    public UnFavouritesDialog(Context context, Aweme aweme, String str, int i) {
        super(context, i < 0 ? R.style.__res_0x7f120924 : i);
        this.mAweme = aweme;
        this.mContext = context;
        this.mEnterFrom = str;
    }
}
