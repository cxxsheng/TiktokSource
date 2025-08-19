package com.ss.android.ugc.aweme.im.sdk.chat.rips.service;

import X.C1451405fR;
import X.C1492110op4;
import X.C1DE0;
import X.C2256591DDy;
import X.InterfaceC1728110uxi;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class OpenLiveRoomServiceLogic extends RipsServiceLogic {
    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenLiveRoomServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    @Subscribe
    public final void onEvent(C1492110op4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (((SessionInfo) getInjectionAware().get(SessionInfo.class, null)).isSameConversation(event.LIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live room event: ");
            sb.append(event.LIZ);
            IMLog.i(StringBuilderCache.release(sb));
            final Context context = (Context) getInjectionAware().get(Context.class, null);
            final ALambdaS573S0200000_48 aLambdaS573S0200000_48 = new ALambdaS573S0200000_48(context, event, 35);
            IMFeedLiveChannel.InnerAdaptDialog innerAdaptDialog = new IMFeedLiveChannel.InnerAdaptDialog(context) { // from class: com.ss.android.ugc.aweme.im.sdk.chat.rips.service.OpenLiveRoomServiceLogic$confirmDialog$bottomSheetDialog$1
                @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
                public int getContentResId() {
                    return R.layout.__res_0x7f0d1a85;
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel.InnerAdaptDialog, com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event2) {
                    super.onStateChanged(lifecycleOwner, event2);
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel.InnerAdaptDialog, X.InterfaceC2256481DDn
                public C2256591DDy getPadAdaptDialogConfig() {
                    return new C2256591DDy(0, false, new C1DE0(0.0f, 0.0f, 0.0f, 10.0f), null, false, false, false, false, false, false, 4091);
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel.InnerAdaptDialog, X.InterfaceC2256481DDn
                public void executePadAdaptOperation() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    View bottomSheetView = getBottomSheetView();
                    if (bottomSheetView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetView, R.id.b5b)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                    }
                    View bottomSheetView2 = getBottomSheetView();
                    if (bottomSheetView2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetView2, R.id.space)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
                public void initView() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    View bottomSheetView = getBottomSheetView();
                    if (bottomSheetView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetView, R.id.o5w)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(aLambdaS573S0200000_48, this, 696));
                    }
                    View bottomSheetView2 = getBottomSheetView();
                    if (bottomSheetView2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomSheetView2, R.id.b5b)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2676));
                    }
                }

                {
                    int iLJIIIIZZ = PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f1208c9, true);
                }
            };
            C1451405fR.LIZ(innerAdaptDialog, 6, (LifecycleOwner) getInjectionAware().LIZ(LifecycleOwner.class, null));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(innerAdaptDialog);
        }
    }
}
