package com.ss.android.ugc.aweme.im.sdk.group.fansgroup;

import X.C05IJ;
import X.C0XNL;
import X.C1726060uuP;
import X.C1865790yXm;
import X.C1866710yZG;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SelfFansGroupLevelEduFragment extends BottomSheetDialogFragment implements View.OnClickListener, SceneInterface {
    public static final C05IJ Companion = new Object() { // from class: X.05IJ
    };
    public DmtTextView actionTextView;
    public ImageView closeBtn;
    public DmtTextView contentView;
    public AvatarImageView iconView;
    public DmtTextView knowBtn;
    public String schema;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/fansgroup/SelfFansGroupLevelEduFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SelfFansGroupLevelEduFragment";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_im_sdk_group_fansgroup_SelfFansGroupLevelEduFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public BottomSheetDialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new BottomSheetDialog(context, R.style.__res_0x7f1208ef);
    }

    public void com_ss_android_ugc_aweme_im_sdk_group_fansgroup_SelfFansGroupLevelEduFragment__onClick$___twin___(View view) {
        StringBuilder sb;
        String str;
        if (Intrinsics.areEqual(view, this.actionTextView)) {
            if (StringUtilKt.isNotNullOrEmpty(this.schema)) {
                if (C1865790yXm.LJIILJJIL()) {
                    sb = StringBuilderCache.get();
                    sb.append(this.schema);
                    str = "?theme=douyin";
                } else {
                    sb = StringBuilderCache.get();
                    sb.append(this.schema);
                    str = "?theme=webcast_douyin_light";
                }
                sb.append(str);
                C1726060uuP.LIZIZ(StringBuilderCache.release(sb), "fans_group_level_theme");
                C1866710yZG.LJFF("fans_group_level_rule_show", new HashMap());
                dismiss();
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(view, this.knowBtn) && !Intrinsics.areEqual(view, this.closeBtn)) {
            return;
        }
        dismiss();
    }

    public static void com_ss_android_ugc_aweme_im_sdk_group_fansgroup_SelfFansGroupLevelEduFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(SelfFansGroupLevelEduFragment selfFansGroupLevelEduFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_im_sdk_group_fansgroup_SelfFansGroupLevelEduFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(selfFansGroupLevelEduFragment, view);
        } else {
            OperateMonitor.onClick(view, selfFansGroupLevelEduFragment.getClass().getName());
            com_ss_android_ugc_aweme_im_sdk_group_fansgroup_SelfFansGroupLevelEduFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(selfFansGroupLevelEduFragment, view);
        }
    }

    public static void com_ss_android_ugc_aweme_im_sdk_group_fansgroup_SelfFansGroupLevelEduFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(SelfFansGroupLevelEduFragment selfFansGroupLevelEduFragment, View view) {
        String simpleName;
        selfFansGroupLevelEduFragment.com_ss_android_ugc_aweme_im_sdk_group_fansgroup_SelfFansGroupLevelEduFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(selfFansGroupLevelEduFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.fan.SelfFansGroupLevelEduFragment", "com_ss_android_ugc_aweme_im_sdk_group_fansgroup_SelfFansGroupLevelEduFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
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
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i = arguments.getInt("group_num");
            this.schema = arguments.getString("schema");
            DmtTextView dmtTextView = this.contentView;
            if (dmtTextView != null) {
                dmtTextView.setText(getString(R.string.__res_0x7f114936, Integer.valueOf(i)));
            }
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.iconView);
        frescoLoadParams.LJ = R.drawable.__res_0x7f08282c;
        frescoLoadParams.setCallerId("cause_SelfFansGroupLevelEduFragment");
        ImFrescoHelper.loadFresco(frescoLoadParams);
        DmtTextView dmtTextView2 = this.actionTextView;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, this);
        }
        ImageView imageView = this.closeBtn;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        }
        DmtTextView dmtTextView3 = this.knowBtn;
        if (dmtTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView3, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1848, viewGroup, false);
    }
}
