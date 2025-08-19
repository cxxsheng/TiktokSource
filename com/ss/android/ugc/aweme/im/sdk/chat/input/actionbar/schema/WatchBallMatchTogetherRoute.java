package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C16ET;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1728460uyH;
import X.C1743650vMm;
import X.C1743660vMn;
import X.C1DE0;
import X.C2256591DDy;
import X.C446901ho;
import X.C817760Vvn;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.consult.event.IMLiveRoomCloseEvent;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS242S0300000_19;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS99S1300000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class WatchBallMatchTogetherRoute extends BaseActionbarRoute {
    public static final C1728460uyH Companion = new Object() { // from class: X.0uyH
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"conversation_id", "key"});
    }

    private final void confirmDialog(final Context context, final Function0<Unit> function0) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new IMFeedLiveChannel.InnerAdaptDialog(context) { // from class: com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.WatchBallMatchTogetherRoute$confirmDialog$bottomSheetDialog$1
            @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
            public int getContentResId() {
                return R.layout.__res_0x7f0d1a85;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel.InnerAdaptDialog, com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel.InnerAdaptDialog, X.InterfaceC2256481DDn
            public void executePadAdaptOperation() {
                View viewFindViewById = findViewById(R.id.b5b);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                View viewFindViewById2 = findViewById(R.id.space);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(8);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.panel.channel.IMFeedLiveChannel.InnerAdaptDialog, X.InterfaceC2256481DDn
            public C2256591DDy getPadAdaptDialogConfig() {
                return new C2256591DDy(0, false, new C1DE0(0.0f, 0.0f, 0.0f, 10.0f), null, false, false, false, false, false, false, 4091);
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
            public void initView() {
                ImageView imageView = (ImageView) findViewById(R.id.ih1);
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.im_ic_action_bar_watch_ball_match);
                }
                TextView textView = (TextView) findViewById(R.id.ij__res_0x7f0a3b25);
                if (textView != null) {
                    textView.setText(R.string.__res_0x7f114d02);
                }
                View viewFindViewById = findViewById(R.id.o5w);
                if (viewFindViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(function0, this, 687));
                }
                View viewFindViewById2 = findViewById(R.id.b5b);
                if (viewFindViewById2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 2653));
                }
            }

            {
                int iLJIIIIZZ = PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f1208c9, true);
            }
        });
    }

    public final void schemaAction(Context context, String str) {
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                DmtToast.makeNeutralToast(currentActivity, R.string.__res_0x7f116154).show();
                return;
            }
            return;
        }
        EventBusWrapper.post(new IMLiveRoomCloseEvent());
        if (str != null) {
            String string = Uri.parse(str).buildUpon().build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C16ET c16etLIZ = C1726060uuP.LIZ(string, "watch_ball_match_together");
            c16etLIZ.LJFF = "smart_router";
            c16etLIZ.LIZIZ();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", "chat");
            eventMapBuilderNewBuilder.appendParam("enter_from", "action_bar");
            eventMapBuilderNewBuilder.appendParam("entrance_type", "action_bar");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_match_chat_channel_icon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.WatchBallMatchTogetherRoute", "com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.WatchBallMatchTogetherRoute", "schemaAction", "(Landroid/content/Context;Ljava/lang/String;)V", "0");
        }
    }

    public final void sendWatchBallMatchCardMessage(String str, Map<String, String> map) {
        try {
            ShareLiveContent shareLiveContent = (ShareLiveContent) GsonUtil.LJ(ShareLiveContent.class, map.get("card_info"));
            if (shareLiveContent != null) {
                shareLiveContent.setType(2104);
                String roomDesc = shareLiveContent.getRoomDesc();
                if (roomDesc == null || roomDesc.length() == 0) {
                    shareLiveContent.setRoomDesc(C817760Vvn.LJFF(R.string.__res_0x7f11802a));
                }
                C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
                c1743650vMmLIZIZ.LJIIJ(shareLiveContent);
                c1743650vMmLIZIZ.LIZ.LIZIZ = str;
                c1743650vMmLIZIZ.LJII();
                return;
            }
            IMLog.LIZJ("ShareLiveContent null");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.inp.act2.sc.wat17", "senwatbalmatcarme", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("WatchBallMatch parse error = " + e);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Boolean doAction(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String param = getParam("conversation_id");
        String param2 = getParam("key");
        if (param != null && param2 != null && context != null) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(param);
            if (conversationLJII == null) {
                return Boolean.FALSE;
            }
            confirmDialog(context, new ALambdaS99S1300000_34(this, conversationLJII, param2, context, 6));
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public final void doRealAction(Conversation conversation, String str, Context context) {
        int i;
        int conversationType = conversation.getConversationType();
        if (conversationType == IMEnum.ConversationType.SINGLE_CHAT) {
            i = 1;
        } else if (conversationType != IMEnum.ConversationType.GROUP_CHAT) {
            return;
        } else {
            i = 0;
        }
        HashMap map = new HashMap();
        map.put("conv_id", String.valueOf(conversation.getConversationShortId()));
        map.put("conv_type", String.valueOf(i));
        ChatRoomApiUtil.LIZ.getWatchBallMatchResponse(new C446901ho(str, map)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS242S0300000_19(context, this, conversation, 21), 161), new AConsumerS106S0100000_19((Function1) new ALambdaS892S0100000_8(context, 228), 161));
    }
}
