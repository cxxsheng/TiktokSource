package com.ss.android.ugc.aweme.im.business.menusettingpage;

import X.C05IK;
import X.C0XNL;
import X.C1866710yZG;
import X.C555440Ljf;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImMenuEduPngSettings;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class MenuEducationFragment extends BottomSheetDialogFragment implements View.OnClickListener, SceneInterface {
    public static final C05IK Companion = new Object() { // from class: X.05IK
    };
    public DmtTextView actionTextView;
    public ImageView closeBtn;
    public DmtTextView contentView;
    public AvatarImageView iconView;
    public DmtTextView knowBtn;
    public RemoteImageView rectIconView;
    public String schema;
    public DmtTextView titleTv;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/menusettingpage/MenuEducationFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MenuEducationFragment";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_im_business_menusettingpage_MenuEducationFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private final void initView() {
        DmtTextView dmtTextView = this.actionTextView;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        RemoteImageView remoteImageView = this.rectIconView;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        AvatarImageView avatarImageView = this.iconView;
        if (avatarImageView != null) {
            avatarImageView.setVisibility(8);
        }
        DmtTextView dmtTextView2 = this.titleTv;
        if (dmtTextView2 != null) {
            dmtTextView2.setText("私信菜单功能");
        }
        DmtTextView dmtTextView3 = this.contentView;
        if (dmtTextView3 != null) {
            dmtTextView3.setText("可设置品牌介绍、产品介绍、最新活动等栏目，快速让顾客了解品牌");
        }
        IMViewExtKt.LIZIZ(this.rectIconView, (int) UIUtils.dip2Px(getContext(), 150.0f));
        IMViewExtKt.LJIIIZ(this.rectIconView, (int) UIUtils.dip2Px(getContext(), 204.0f));
        C555440Ljf c555440Ljf = new C555440Ljf(this.rectIconView);
        c555440Ljf.LIZ.LIZLLL = (String) ImMenuEduPngSettings.LIZ.getValue();
        c555440Ljf.LIZ("cause_MenuEducationFragment");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public BottomSheetDialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new BottomSheetDialog(context, R.style.__res_0x7f1208ef);
    }

    public void com_ss_android_ugc_aweme_im_business_menusettingpage_MenuEducationFragment__onClick$___twin___(View view) {
        if (Intrinsics.areEqual(view, this.knowBtn) || Intrinsics.areEqual(view, this.closeBtn)) {
            dismiss();
        }
    }

    public static void com_ss_android_ugc_aweme_im_business_menusettingpage_MenuEducationFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(MenuEducationFragment menuEducationFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_im_business_menusettingpage_MenuEducationFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(menuEducationFragment, view);
        } else {
            OperateMonitor.onClick(view, menuEducationFragment.getClass().getName());
            com_ss_android_ugc_aweme_im_business_menusettingpage_MenuEducationFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(menuEducationFragment, view);
        }
    }

    public static void com_ss_android_ugc_aweme_im_business_menusettingpage_MenuEducationFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(MenuEducationFragment menuEducationFragment, View view) {
        String simpleName;
        menuEducationFragment.com_ss_android_ugc_aweme_im_business_menusettingpage_MenuEducationFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(menuEducationFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.menusettingpage.MenuEducationFragment", "com_ss_android_ugc_aweme_im_business_menusettingpage_MenuEducationFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1866710yZG.LJFF("fans_group_update_notice_show", new HashMap());
        this.contentView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
        this.closeBtn = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close);
        this.actionTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.action);
        this.knowBtn = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nxv);
        this.iconView = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.image);
        this.rectIconView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vp2);
        this.titleTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.iconView);
        frescoLoadParams.LJ = R.drawable.__res_0x7f08282c;
        frescoLoadParams.setCallerId("cause_MenuEducationFragment");
        ImFrescoHelper.loadFresco(frescoLoadParams);
        initView();
        ImageView imageView = this.closeBtn;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        }
        DmtTextView dmtTextView = this.knowBtn;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1848, viewGroup, false);
    }
}
