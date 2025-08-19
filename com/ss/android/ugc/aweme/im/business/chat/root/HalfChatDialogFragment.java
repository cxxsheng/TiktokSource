package com.ss.android.ugc.aweme.im.business.chat.root;

import X.C0HJL;
import X.C1389640m9n;
import X.C1720520ulT;
import X.C1728540uyP;
import X.C1738560vEZ;
import X.C1752390vas;
import X.C1754270vdu;
import X.InterfaceC1738540vEX;
import X.InterfaceC1738550vEY;
import X.InterfaceC1752770vbU;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.api.def.PlatformEnum$IMBizScene;
import com.heytap.mcssdk.constant.MessageConstant;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.ui.BaseDialogFragment;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.consult.event.IMLiveRoomCloseEvent;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImNetSceneTagUtil;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.event.CloseHalfChatEvent;
import com.ss.android.ugc.aweme.im.service.event.ShowHalfChatEvent;
import com.ss.android.ugc.aweme.im.service.event.WillCloseHalfChatEvent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public final class HalfChatDialogFragment extends BaseDialogFragment implements InterfaceC1752770vbU {
    public static final C1738560vEZ Companion = new Object() { // from class: X.0vEZ
    };
    public InterfaceC1738540vEX halfChatRoomFragment;
    public boolean isPauseLive;
    public int scene;
    public SessionInfo sessionInfo;
    public final Lazy provider$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 598));
    public final Lazy shouldShowLiveFloat$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 599));

    private final int getLayout() {
        return R.layout.__res_0x7f0d18c8;
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/chat/root/HalfChatDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "HalfChatDialogFragment";
    }

    @Override // X.InterfaceC1752770vbU
    public void onHalfChatExpandStart() {
    }

    public final InterfaceC1738540vEX getBackPressOwner() {
        return this.halfChatRoomFragment;
    }

    public final InterfaceC1738540vEX getHalfChatRoomFragment() {
        return this.halfChatRoomFragment;
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    public final InterfaceC1738550vEY supplyFragmentProvider() {
        return new InterfaceC1738550vEY() { // from class: X.0vEV
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1738550vEY
            public final InterfaceC1738540vEX LIZ(SessionInfo sessionInfo, Fragment parentFragment, InterfaceC1752770vbU callBack) {
                boolean z;
                Fragment fragment;
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                Intrinsics.checkNotNullParameter(parentFragment, "parentFragment");
                Intrinsics.checkNotNullParameter(callBack, "callBack");
                ((C20433714qi) C1730050v0q.LIZ()).LIZJ(PlatformEnum$IMBizScene.ENTER_CHAT_ROOM);
                C1754270vdu.LIZ().LJI();
                FragmentManager childFragmentManager = parentFragment.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("chat_room_fragment");
                if (fragmentFindFragmentByTag == null) {
                    ImPerfMonitor.LJ(sessionInfo.getConversationId());
                    InterfaceC1738540vEX interfaceC1738540vEXSupplyInternalFragment = this.LIZ.supplyInternalFragment();
                    ImPerfMonitor.LIZJ(sessionInfo.getConversationId());
                    interfaceC1738540vEXSupplyInternalFragment.CL(callBack);
                    Intrinsics.checkNotNull(interfaceC1738540vEXSupplyInternalFragment, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                    z = false;
                    fragment = (Fragment) interfaceC1738540vEXSupplyInternalFragment;
                } else {
                    z = true;
                    fragment = fragmentFindFragmentByTag;
                }
                Bundle bundle = new Bundle();
                bundle.putSerializable("key_session_info", sessionInfo);
                fragment.setArguments(bundle);
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                if (z) {
                    fragmentTransactionBeginTransaction.show(fragment);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                } else {
                    fragmentTransactionBeginTransaction.replace(R.id.kg6, fragment, "chat_room_fragment");
                    fragmentTransactionBeginTransaction.addToBackStack("chat_room_fragment");
                    fragmentTransactionBeginTransaction.setTransition(MessageConstant.MessageType.MESSAGE_P2P);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
                ImPerfMonitor.LJIIJJI(sessionInfo.getConversationId());
                return (InterfaceC1738540vEX) fragment;
            }
        };
    }

    public final InterfaceC1738540vEX supplyInternalFragment() {
        return new RipsHalfChatRoomFragment();
    }

    private final InterfaceC1738550vEY getProvider() {
        return (InterfaceC1738550vEY) this.provider$delegate.getValue();
    }

    private final boolean getShouldShowLiveFloat() {
        return ((Boolean) this.shouldShowLiveFloat$delegate.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ImNetSceneTagUtil.LIZJ(2, false);
    }

    private final void hideLiveFloat() {
        if (getShouldShowLiveFloat() && C1752390vas.LIZJ()) {
            PlatformAbility.LIZIZ.getLive().stopShowFloat();
        }
    }

    private final void showLiveFloat() {
        FrameLayout frameLayout;
        if (getShouldShowLiveFloat() && C1752390vas.LIZJ()) {
            View view = getView();
            View rootView = null;
            if (view != null) {
                rootView = view.getRootView();
            }
            if ((rootView instanceof FrameLayout) && (frameLayout = (FrameLayout) rootView) != null) {
                PlatformAbility.LIZIZ.getLive().LJJ(this, frameLayout);
            }
        }
    }

    public final void finish() {
        InterfaceC1738540vEX interfaceC1738540vEX;
        if (getActivity() != null && getActivity() != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            if (!activity.isFinishing() && getDialog() != null && (interfaceC1738540vEX = this.halfChatRoomFragment) != null && interfaceC1738540vEX.Y7()) {
                dismissAllowingStateLoss();
                hideLiveFloat();
            }
        }
    }

    public final void initViews() {
        Serializable serializable;
        SessionInfo sessionInfo;
        Bundle arguments = getArguments();
        Window window = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("key_session_info");
        } else {
            serializable = null;
        }
        if ((serializable instanceof SessionInfo) && (sessionInfo = (SessionInfo) serializable) != null) {
            this.sessionInfo = sessionInfo;
            this.scene = sessionInfo.getScene();
            InterfaceC1738540vEX interfaceC1738540vEXLIZ = getProvider().LIZ(sessionInfo, this, this);
            this.halfChatRoomFragment = interfaceC1738540vEXLIZ;
            if (interfaceC1738540vEXLIZ != null) {
                Dialog dialog = getDialog();
                if (dialog != null) {
                    window = dialog.getWindow();
                }
                interfaceC1738540vEXLIZ.LLI(window);
            }
        }
    }

    @Override // X.InterfaceC1752770vbU
    public boolean onHalfChatRoomCloseEnd() {
        if (getActivity() != null && getActivity() != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            if (!activity.isFinishing() && getDialog() != null) {
                dismissAllowingStateLoss();
                hideLiveFloat();
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        IMLog.LIZIZ("HalfChatDialogFragment", "onStop");
        if (this.scene == 24) {
            ChatRoomEvent chatRoomEvent = new ChatRoomEvent();
            chatRoomEvent.LIZ = "event_stay_page";
            EventBusWrapper.post(chatRoomEvent);
        }
        IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
        if (xrtcProxy != null) {
            xrtcProxy.LJFF(this);
        }
    }

    @Override // X.InterfaceC1752770vbU
    public void onHalfChatExpandFinish() {
        Window window;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        if (C1752390vas.LIZLLL(true)) {
            this.isPauseLive = true;
        }
        showLiveFloat();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Dialog dialog = getDialog();
            Window window2 = null;
            if (dialog != null) {
                window = dialog.getWindow();
            } else {
                window = null;
            }
            C0HJL.LJ(window, Boolean.TRUE);
            Dialog dialog2 = getDialog();
            if (dialog2 != null) {
                window2 = dialog2.getWindow();
            }
            if (C1720520ulT.LIZJ) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = C1720520ulT.LIZLLL;
            } else if (ABIMExperienceOptPart1.LJIILJJIL()) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = ABIMExperienceOptPart1.LJIILL();
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.BGPrimary);
            }
            if (window2 != null && window2.getStatusBarColor() != iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2) {
                window2.setStatusBarColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
        }
    }

    @Override // X.InterfaceC1752770vbU
    public void onHalfChatRoomCloseStart() {
        Window window;
        EventBusWrapper.post(new WillCloseHalfChatEvent());
        if (this.isPauseLive) {
            C1752390vas.LIZLLL(false);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Dialog dialog = getDialog();
            Window window2 = null;
            if (dialog != null) {
                window = dialog.getWindow();
            } else {
                window = null;
            }
            C0HJL.LIZLLL(window);
            Dialog dialog2 = getDialog();
            if (dialog2 != null) {
                window2 = dialog2.getWindow();
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.transparent);
            if (window2 != null && window2.getStatusBarColor() != iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2) {
                window2.setStatusBarColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onResume() {
        View rootView;
        super.onResume();
        if (this.isPauseLive) {
            C1752390vas.LIZ();
        }
        InterfaceC1738540vEX interfaceC1738540vEX = this.halfChatRoomFragment;
        if (interfaceC1738540vEX != null && !interfaceC1738540vEX.ef()) {
            showLiveFloat();
        }
        IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
        if (xrtcProxy != null) {
            View view = getView();
            if (view != null) {
                rootView = view.getRootView();
            } else {
                rootView = null;
            }
            Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
            xrtcProxy.LJIL(this, (ViewGroup) rootView);
        }
        ImNetSceneTagUtil.LIZJ(2, true);
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        EventBusWrapper.register(this);
        EventBusWrapper.post(new ShowHalfChatEvent());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(IMLiveRoomCloseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        finish();
    }

    @JvmStatic
    public static final boolean isFragmentActivity(Context context) {
        Companion.getClass();
        Activity activityLIZ = C1728540uyP.LIZ();
        if (activityLIZ != null) {
            context = activityLIZ;
        } else if (context == null) {
            return false;
        }
        if (context instanceof FragmentActivity) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        C1752390vas.LIZ = 0;
        if (getShouldShowLiveFloat() && C1752390vas.LIZJ()) {
            i = R.style.__res_0x7f1208e2;
        } else {
            i = R.style.__res_0x7f120873;
        }
        setStyle(2, i);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        CloseHalfChatEvent closeHalfChatEvent = new CloseHalfChatEvent();
        SessionInfo sessionInfo = this.sessionInfo;
        if (sessionInfo != null) {
            closeHalfChatEvent.setEnterFrom(sessionInfo.getEnterFromForMob());
            closeHalfChatEvent.setSessionId(sessionInfo.getConversationId());
        }
        EventBusWrapper.post(closeHalfChatEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void start(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r8) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.HalfChatDialogFragment.start(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo):void");
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        C1389640m9n.LIZ(manager, this, str);
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Window window2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setSoftInputMode(48);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(48);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0vEW
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    InterfaceC1738540vEX halfChatRoomFragment;
                    if (i != 4 || keyEvent.getAction() != 0) {
                        return false;
                    }
                    InterfaceC1738540vEX halfChatRoomFragment2 = this.a.getHalfChatRoomFragment();
                    if ((halfChatRoomFragment2 == null || !halfChatRoomFragment2.onBackPressed()) && (halfChatRoomFragment = this.a.getHalfChatRoomFragment()) != null) {
                        halfChatRoomFragment.Vx();
                    }
                    return true;
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayout(), viewGroup, false);
    }
}
