package com.ss.android.ugc.aweme.closefriends.browse;

import X.C1121080fAd;
import X.C1287504u6;
import X.C1451705fU;
import X.C1451905fW;
import X.C1452005fX;
import X.C831970Wdc;
import X.C939500aRl;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class NewMomentBrowseRecordGuidePanel extends DuxBasicPanelFragment {
    public static final C1452005fX Companion = new Object() { // from class: X.05fX
    };
    public DmtTextView firstLineContent;
    public String mClickType = "exit";
    public DuxButton panelStyle1IKnowBtn;
    public View panelStyle2BtnContainer;
    public DuxButton panelStyle2GoToSeeBtn;
    public DuxButton panelStyle2IKnowBtn;
    public C1287504u6 params;
    public DmtTextView secondLineContent;
    public DmtTextView titleText;

    private final int getPanelType() {
        GuidePanelViewType guidePanelViewType;
        C1287504u6 c1287504u6 = this.params;
        if (c1287504u6 != null && (guidePanelViewType = c1287504u6.LIZIZ) != null) {
            int i = C1451705fU.LIZ[guidePanelViewType.ordinal()];
            if (i == 1) {
                return 1;
            }
            if (i == 2) {
                return 2;
            }
        }
        return 0;
    }

    private final C939500aRl getUnionPopViewViewModel() {
        FragmentActivity fragmentActivity;
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (!(validTopActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) validTopActivity) == null) {
            return null;
        }
        return (C939500aRl) ViewModelProviders.of(fragmentActivity).get(C939500aRl.class);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C939500aRl unionPopViewViewModel = getUnionPopViewViewModel();
        if (unionPopViewViewModel != null) {
            unionPopViewViewModel.onDismiss("type_browse_record");
        }
        EventBusWrapper.register(new C1121080fAd(false, "type_browse_record"));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        String str = this.mClickType;
        int panelType = getPanelType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_type", str);
        eventMapBuilderNewBuilder.appendParam("style", panelType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("moment_video_play_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendMomentVideoPlayPopupClick", "(Ljava/lang/String;I)V", "0");
    }

    private final void initPanelContent() {
        GuidePanelViewType guidePanelViewType;
        GuidePanelViewType guidePanelViewType2;
        String strLIZ;
        String strLIZ2;
        DmtTextView dmtTextView = this.titleText;
        if (dmtTextView != null) {
            NewMomentBrowseRecordGuideConfig.LIZ.getClass();
            dmtTextView.setText(NewMomentBrowseRecordGuideConfig.LIZ().LJ());
        }
        C1287504u6 c1287504u6 = this.params;
        String strLIZIZ = null;
        if (c1287504u6 != null) {
            guidePanelViewType = c1287504u6.LIZIZ;
        } else {
            guidePanelViewType = null;
        }
        if (guidePanelViewType == GuidePanelViewType.TYPE_1) {
            DmtTextView dmtTextView2 = this.firstLineContent;
            if (dmtTextView2 != null) {
                NewMomentBrowseRecordGuideConfig.LIZ.getClass();
                C1451905fW c1451905fWLIZJ = NewMomentBrowseRecordGuideConfig.LIZ().LIZJ();
                if (c1451905fWLIZJ != null) {
                    strLIZ2 = c1451905fWLIZJ.LIZ();
                } else {
                    strLIZ2 = null;
                }
                dmtTextView2.setText(strLIZ2);
            }
            DmtTextView dmtTextView3 = this.secondLineContent;
            if (dmtTextView3 != null) {
                NewMomentBrowseRecordGuideConfig.LIZ.getClass();
                C1451905fW c1451905fWLIZJ2 = NewMomentBrowseRecordGuideConfig.LIZ().LIZJ();
                if (c1451905fWLIZJ2 != null) {
                    strLIZIZ = c1451905fWLIZJ2.LIZIZ();
                }
                dmtTextView3.setText(strLIZIZ);
            }
            DuxButton duxButton = this.panelStyle1IKnowBtn;
            if (duxButton != null) {
                NewMomentBrowseRecordGuideConfig.LIZ.getClass();
                duxButton.setText(NewMomentBrowseRecordGuideConfig.LIZ().LIZ());
            }
            View view = this.panelStyle2BtnContainer;
            if (view != null) {
                view.setVisibility(8);
            }
            DuxButton duxButton2 = this.panelStyle1IKnowBtn;
            if (duxButton2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS40S0100000_2(this, 1560));
                return;
            }
            return;
        }
        if (c1287504u6 != null) {
            guidePanelViewType2 = c1287504u6.LIZIZ;
        } else {
            guidePanelViewType2 = null;
        }
        if (guidePanelViewType2 != GuidePanelViewType.TYPE_2) {
            return;
        }
        DmtTextView dmtTextView4 = this.firstLineContent;
        if (dmtTextView4 != null) {
            NewMomentBrowseRecordGuideConfig.LIZ.getClass();
            C1451905fW c1451905fWLIZLLL = NewMomentBrowseRecordGuideConfig.LIZ().LIZLLL();
            if (c1451905fWLIZLLL != null) {
                strLIZ = c1451905fWLIZLLL.LIZ();
            } else {
                strLIZ = null;
            }
            dmtTextView4.setText(strLIZ);
        }
        DmtTextView dmtTextView5 = this.secondLineContent;
        if (dmtTextView5 != null) {
            NewMomentBrowseRecordGuideConfig.LIZ.getClass();
            C1451905fW c1451905fWLIZLLL2 = NewMomentBrowseRecordGuideConfig.LIZ().LIZLLL();
            if (c1451905fWLIZLLL2 != null) {
                strLIZIZ = c1451905fWLIZLLL2.LIZIZ();
            }
            dmtTextView5.setText(strLIZIZ);
        }
        DuxButton duxButton3 = this.panelStyle2IKnowBtn;
        if (duxButton3 != null) {
            NewMomentBrowseRecordGuideConfig.LIZ.getClass();
            duxButton3.setText(NewMomentBrowseRecordGuideConfig.LIZ().LIZ());
        }
        DuxButton duxButton4 = this.panelStyle2GoToSeeBtn;
        if (duxButton4 != null) {
            NewMomentBrowseRecordGuideConfig.LIZ.getClass();
            duxButton4.setText(NewMomentBrowseRecordGuideConfig.LIZ().LIZIZ());
        }
        DuxButton duxButton5 = this.panelStyle1IKnowBtn;
        if (duxButton5 != null) {
            duxButton5.setVisibility(8);
        }
        DuxButton duxButton6 = this.panelStyle2IKnowBtn;
        if (duxButton6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton6, new ACListenerS40S0100000_2(this, 1561));
        }
        DuxButton duxButton7 = this.panelStyle2GoToSeeBtn;
        if (duxButton7 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton7, new ACListenerS40S0100000_2(this, 1562));
    }

    public final void clickDismissPanel(String str) {
        this.mClickType = str;
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C831970Wdc c831970Wdc;
        super.onCreate(bundle);
        Context context = getContext();
        if (context != null) {
            c831970Wdc = new C831970Wdc(context, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c831970Wdc.LJII, new ACListenerS40S0100000_2(this, 1563));
        } else {
            c831970Wdc = null;
        }
        setPanelHeader(c831970Wdc);
        setOutsideClickListener(new ACListenerS40S0100000_2(this, 1564));
    }

    private final void initView(View view) {
        this.titleText = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e50);
        this.firstLineContent = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e4e);
        this.secondLineContent = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e5p);
        this.panelStyle1IKnowBtn = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b53);
        this.panelStyle2BtnContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b___res_0x7f0a12f7);
        this.panelStyle2IKnowBtn = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5y);
        this.panelStyle2GoToSeeBtn = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5x);
        initPanelContent();
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        super.show(manager, str);
        Lazy lazy = NewMomentBrowseRecordGuideKeva.LIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        ((Keva) NewMomentBrowseRecordGuideKeva.LIZ.getValue()).storeBoolean(curUserId, true);
        int panelType = getPanelType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "close_friends_moment");
        eventMapBuilderNewBuilder.appendParam("style", panelType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("moment_video_play_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendMomentVideoPlayPopupShow", "(Ljava/lang/String;I)V", "0");
        EventBusWrapper.register(new C1121080fAd(true, "type_browse_record"));
        C939500aRl unionPopViewViewModel = getUnionPopViewViewModel();
        if (unionPopViewViewModel != null) {
            unionPopViewViewModel.Yk1("type_browse_record");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0ff8, viewGroup, false);
    }
}
