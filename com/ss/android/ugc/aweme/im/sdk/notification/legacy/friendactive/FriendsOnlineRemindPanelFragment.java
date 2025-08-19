package com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive;

import X.C1090930eO0;
import X.C2245971Coi;
import X.C837340WmH;
import X.C845780Wzt;
import X.InterfaceC855380XaH;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.MaxHeightFrameLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendsOnlineRemindPanelFragment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class FriendsOnlineRemindPanelFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C837340WmH Companion = new C837340WmH();
    public C845780Wzt friendOnlinePanelWidget;
    public ColdLaunchFriendsOnlinePushContent onlinePushContent;
    public final Lazy desireHeight$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(606));
    public float panelSlideOffset = -10.0f;

    @JvmStatic
    public static final DialogFragment show(FragmentActivity fragmentActivity, ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent) {
        Companion.getClass();
        return C837340WmH.LIZ(fragmentActivity, coldLaunchFriendsOnlinePushContent);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/notification/legacy/friendactive/FriendsOnlineRemindPanelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FriendsOnlineRemindPanelFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        setCleanModeInFeedPage(false);
    }

    public final int getDesireHeight() {
        return ((Number) this.desireHeight$delegate.getValue()).intValue();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.fri15", "dis", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new BottomSheetDialog(context, R.style.__res_0x7f1208d3) { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendsOnlineRemindPanelFragment.onCreateDialog.1
            @Override // android.app.Dialog
            public void onBackPressed() {
                dismiss();
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
            public void setContentView(View view) {
                MaxHeightFrameLayout maxHeightFrameLayout;
                Intrinsics.checkNotNullParameter(view, "view");
                C1090930eO0.LIZ(getWindow(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F8F8F8"));
                super.setContentView(view);
                if ((view instanceof MaxHeightFrameLayout) && (maxHeightFrameLayout = (MaxHeightFrameLayout) view) != null) {
                    maxHeightFrameLayout.setMaxHeight(FriendsOnlineRemindPanelFragment.this.getDesireHeight());
                }
            }
        };
    }

    private final void configBottomSheetAttrs(final View view) {
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0WPW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Window window;
                View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
                Window window2;
                View view2 = view;
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                layoutParams.height = this.getDesireHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                Dialog dialog = this.getDialog();
                if (dialog != null && (window2 = dialog.getWindow()) != null) {
                    window2.setDimAmount(0.0f);
                }
                Dialog dialog2 = this.getDialog();
                if (dialog2 != null) {
                    dialog2.setCanceledOnTouchOutside(true);
                }
                Dialog dialog3 = this.getDialog();
                if (dialog3 != null && (window = dialog3.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
                    final FriendsOnlineRemindPanelFragment friendsOnlineRemindPanelFragment = this;
                    viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundColor(0);
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
                    bottomSheetBehaviorFrom.setHideable(true);
                    bottomSheetBehaviorFrom.setSkipCollapsed(true);
                    bottomSheetBehaviorFrom.setState(3);
                    bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0WPX
                        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                        public final void onSlide(View bottomSheet, float f) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            friendsOnlineRemindPanelFragment.panelSlideOffset = f;
                        }

                        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                        public final void onStateChanged(View bottomSheet, int i) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            if (i == 5) {
                                friendsOnlineRemindPanelFragment.dismiss();
                            }
                        }
                    });
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2843));
    }

    private final void setCleanModeInFeedPage(boolean z) {
        CleanModeService cleanModeService = CleanModeService.INSTANCE;
        FragmentActivity activity = getActivity();
        String strLIZ = C2245971Coi.LIZ();
        CleanModeCommand cleanModeCommand = new CleanModeCommand(z, "FriendOnline");
        cleanModeCommand.LIZ();
        cleanModeService.toggleCleanMode(activity, strLIZ, cleanModeCommand);
    }

    private final void initView(View view) {
        Integer numValueOf;
        List<IMUser> userList;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.imy), new ACListenerS40S0100000_2(this, 2844));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.im0);
        Object[] objArr = new Object[1];
        ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent = this.onlinePushContent;
        if (coldLaunchFriendsOnlinePushContent != null && (userList = coldLaunchFriendsOnlinePushContent.getUserList()) != null) {
            numValueOf = Integer.valueOf(userList.size());
        } else {
            numValueOf = null;
        }
        objArr[0] = numValueOf;
        textView.setText(getString(R.string.__res_0x7f11401e, objArr));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        configBottomSheetAttrs(view);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0WmI] */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Serializable serializable;
        List<IMUser> userList;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setCleanModeInFeedPage(true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1867, viewGroup, false);
        Bundle arguments = getArguments();
        ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("online_friends");
        } else {
            serializable = null;
        }
        if (serializable instanceof ColdLaunchFriendsOnlinePushContent) {
            coldLaunchFriendsOnlinePushContent = (ColdLaunchFriendsOnlinePushContent) serializable;
        }
        this.onlinePushContent = coldLaunchFriendsOnlinePushContent;
        if (coldLaunchFriendsOnlinePushContent != null && (userList = coldLaunchFriendsOnlinePushContent.getUserList()) != null) {
            if (!userList.isEmpty()) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                this.friendOnlinePanelWidget = new C845780Wzt(userList, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new InterfaceC855380XaH() { // from class: X.0WmI
                });
            } else {
                dismiss();
            }
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
