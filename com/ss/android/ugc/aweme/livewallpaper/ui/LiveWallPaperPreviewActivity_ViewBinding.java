package com.ss.android.ugc.aweme.livewallpaper.ui;

import Y.ACListenerS259S0200000_38;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.livewallpaper.model.LiveWallPaperBean;
import com.ss.android.ugc.aweme.livewallpaper.ui.LiveWallPaperPreviewActivity;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes43.dex */
public class LiveWallPaperPreviewActivity_ViewBinding implements Unbinder {
    public LiveWallPaperPreviewActivity LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;

    @Override // butterknife.Unbinder
    public final void unbind() {
        LiveWallPaperPreviewActivity liveWallPaperPreviewActivity = this.LIZ;
        if (liveWallPaperPreviewActivity != null) {
            this.LIZ = null;
            liveWallPaperPreviewActivity.a = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, null);
            this.LIZIZ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, null);
            this.LIZJ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, null);
            this.LIZLLL = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    public LiveWallPaperPreviewActivity_ViewBinding(final LiveWallPaperPreviewActivity liveWallPaperPreviewActivity, View view) {
        this.LIZ = liveWallPaperPreviewActivity;
        liveWallPaperPreviewActivity.a = (SurfaceView) Utils.findRequiredViewAsType(view, R.id.xzz, "field 'mPreviewSurface'", SurfaceView.class);
        View viewFindRequiredView = Utils.findRequiredView(view, R.id.back_btn, "method 'exit'");
        this.LIZIZ = viewFindRequiredView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView, new DebouncingOnClickListener() { // from class: X.1BrN
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                liveWallPaperPreviewActivity.exit(view2);
            }
        });
        View viewFindRequiredView2 = Utils.findRequiredView(view, R.id._2_w_res_0x7f0abddc, "method 'setLiveWallPaper'");
        this.LIZJ = viewFindRequiredView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView2, new DebouncingOnClickListener() { // from class: X.1BrJ
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                final LiveWallPaperPreviewActivity liveWallPaperPreviewActivity2 = liveWallPaperPreviewActivity;
                if (!C20715015uz.LJIIL(liveWallPaperPreviewActivity2, liveWallPaperPreviewActivity2.b.getId())) {
                    if (C20715015uz.LJIILIIL(liveWallPaperPreviewActivity2)) {
                        ALog.i("LiveWallPaperPreviewActivity", "can not setLiveWallPaper, shouldShowPermissionGuideDialog");
                        return;
                    }
                    C2222081BrH c2222081BrH = C2222081BrH.LJFF;
                    InterfaceC2214721BfP interfaceC2214721BfP = new InterfaceC2214721BfP() { // from class: X.1BrF
                        @Override // X.InterfaceC2214721BfP
                        public final void onResult(boolean z, String str) {
                            if (z) {
                                DmtToast.makePositiveToast(liveWallPaperPreviewActivity2.getApplicationContext(), R.string.__res_0x7f117af8).show();
                                C20715015uz.LJIIIZ(0, "");
                                liveWallPaperPreviewActivity2.finish();
                            } else {
                                C20715015uz.LJIIIZ(1, str);
                            }
                            C20715015uz.LJIIJJI(liveWallPaperPreviewActivity2.b.getId(), "paper_set", z);
                        }
                    };
                    c2222081BrH.getClass();
                    if (!TextUtils.isEmpty("paper_set")) {
                        ((HashMap) c2222081BrH.LJ).put("paper_set", interfaceC2214721BfP);
                    }
                    liveWallPaperPreviewActivity2.b.setSource("paper_set");
                    LiveWallPaperBean liveWallPaperBean = liveWallPaperPreviewActivity2.b;
                    c2222081BrH.LIZLLL.setId(liveWallPaperBean.getId());
                    c2222081BrH.LIZLLL.setThumbnailPath(liveWallPaperBean.getThumbnailPath());
                    c2222081BrH.LIZLLL.setVideoPath(liveWallPaperBean.getVideoPath());
                    c2222081BrH.LIZLLL.setWidth(liveWallPaperBean.getWidth());
                    c2222081BrH.LIZLLL.setHeight(liveWallPaperBean.getHeight());
                    c2222081BrH.LIZLLL.setSource(liveWallPaperBean.getSource());
                    c2222081BrH.LIZ(liveWallPaperPreviewActivity2);
                    String id = liveWallPaperPreviewActivity2.b.getId();
                    MobClick mobClickObtain = MobClick.obtain();
                    mobClickObtain.setEventName("wall_paper_click");
                    mobClickObtain.setLabelName("set_wall_paper");
                    mobClickObtain.setValue(id);
                    MobClickHelper.onEvent(mobClickObtain);
                }
            }
        });
        View viewFindRequiredView3 = Utils.findRequiredView(view, R.id.mf9, "method 'onClickMore'");
        this.LIZLLL = viewFindRequiredView3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindRequiredView3, new DebouncingOnClickListener() { // from class: X.110s
            @Override // butterknife.internal.DebouncingOnClickListener
            public final void doClick(View view2) {
                LiveWallPaperPreviewActivity liveWallPaperPreviewActivity2 = liveWallPaperPreviewActivity;
                liveWallPaperPreviewActivity2.getClass();
                AlertDialogHelper alertDialogHelper = new AlertDialogHelper(liveWallPaperPreviewActivity2);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C19398410o7(liveWallPaperPreviewActivity2.getResources().getString(R.string.__res_0x7f11230c)));
                arrayList.add(new C19398410o7(liveWallPaperPreviewActivity2.getResources().getString(R.string.__res_0x7f110cca)));
                AbstractC194740110t abstractC194740110tCreateMoreSettingAdapter = C19512111Fk.LIZIZ.createMoreSettingAdapter(liveWallPaperPreviewActivity2, arrayList);
                alertDialogHelper.setAdapter(abstractC194740110tCreateMoreSettingAdapter, new ACListenerS259S0200000_38(abstractC194740110tCreateMoreSettingAdapter, liveWallPaperPreviewActivity2, 11));
                try {
                    alertDialogHelper.show();
                } catch (Resources.NotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.ui.liv620", "oclmor", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                }
            }
        });
    }
}
