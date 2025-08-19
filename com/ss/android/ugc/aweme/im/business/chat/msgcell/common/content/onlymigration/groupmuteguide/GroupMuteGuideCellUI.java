package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupmuteguide;

import X.C05I4;
import X.C0MIN;
import X.C0MWE;
import X.C1723450uqC;
import X.C1866710yZG;
import X.C2234501CQz;
import X.C568860MCr;
import X.InterfaceC1747250vSa;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.model.GroupMuteGuideContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupSettingItem;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.ttm.player.MediaPlayer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupMuteGuideCellUI extends AbsCellUI<GroupMuteGuideState> {
    public static final C0MWE Companion = new Object() { // from class: X.0MWE
    };
    public final Lazy muteGuideTitleTv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 343));
    public final Lazy muteGuideHintTv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 341));
    public final Lazy muteLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 345));
    public final Lazy closeIv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 340));
    public final Lazy muteIv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 344));
    public final Lazy muteGuideLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 342));
    public final Lazy logParams$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
    public final Observer<ChatRoomState> roomStateObserver = new AObjectS151S0100000_13(this, 61);

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    private final ImageView getCloseIv() {
        return (ImageView) this.closeIv$delegate.getValue();
    }

    private final DmtTextView getMuteGuideHintTv() {
        return (DmtTextView) this.muteGuideHintTv$delegate.getValue();
    }

    private final ViewGroup getMuteGuideLayout() {
        return (ViewGroup) this.muteGuideLayout$delegate.getValue();
    }

    private final DmtTextView getMuteGuideTitleTv() {
        return (DmtTextView) this.muteGuideTitleTv$delegate.getValue();
    }

    private final ImageView getMuteIv() {
        return (ImageView) this.muteIv$delegate.getValue();
    }

    private final void initCloseIv() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCloseIv(), new ACListenerS40S0100000_2(this, 2411));
    }

    public final Map<String, String> getLogParams() {
        return (Map) this.logParams$delegate.getValue();
    }

    public final GroupSettingItem getMuteLayout() {
        return (GroupSettingItem) this.muteLayout$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1866710yZG.LJFF("chat_notice_card_show", getLogParams());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        ChatRoomStateServiceLogic roomStateServiceLogic;
        super.unBind();
        GroupMuteGuideState mState = getMState();
        if (mState != null && (roomStateServiceLogic = mState.getRoomStateServiceLogic()) != null) {
            roomStateServiceLogic.LJIJJLI(this.roomStateObserver);
        }
    }

    private final void updateWallpaperMask() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && cellInteractLIZ.LJII(cellInteractLIZ.isWallpaperFinalSet())) {
            getMuteGuideLayout().setBackgroundResource(R.drawable.im_bg_msg_card_wallpaper_mask);
        } else {
            getMuteGuideLayout().setBackgroundColor(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View mMyView = getMMyView();
        Context context = getMMyView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLIZ = C568860MCr.LIZ(context, 16.0d);
        Context context2 = getMMyView().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        UnitExtensionKt.setMargins(mMyView, iLIZ, 0, C568860MCr.LIZ(context2, 16.0d), 0);
    }

    private final void initLogParams(boolean z) {
        String conversationId;
        String str;
        Message message;
        Map<String, String> logParams = getLogParams();
        GroupMuteGuideState mState = getMState();
        if (mState != null && (message = mState.getMessage()) != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        logParams.put("conversation_id", conversationId);
        Map<String, String> logParams2 = getLogParams();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        logParams2.put("is_mute", str);
        getLogParams().put("card_type", "mute");
        getLogParams().put("group_type", "creator_fans");
        getLogParams().put("chat_type", "group");
    }

    private final void initText(GroupMuteGuideContent groupMuteGuideContent) {
        CharSequence text = getMuteGuideTitleTv().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() == 0) {
            getMuteGuideTitleTv().setText(getItemView().getContext().getText(R.string.__res_0x7f114176));
        }
        getMuteGuideHintTv().setText(getItemView().getContext().getText(R.string.__res_0x7f114174));
        getMuteIv().setVisibility(8);
    }

    private final void setClickSpan(final String str) {
        C0MIN c0min = new C0MIN(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f0601c4));
        String string = getItemView().getContext().getString(R.string.__res_0x7f1144af);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        MessageViewHelper.LJIILLIIL(getMuteGuideHintTv(), getMuteGuideHintTv().getText().toString(), string, c0min, new InterfaceC1747250vSa() { // from class: X.0MPs
            @Override // X.InterfaceC1747250vSa
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1747250vSa
            public final void onLongClick(View view) {
            }

            @Override // X.InterfaceC1747250vSa
            public final void LIZ(View view) {
                String conversationId;
                if (view != null) {
                    String str2 = str;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("card_type", "mute");
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(str2);
                    if (conversationLJII != null) {
                        conversationId = conversationLJII.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    C1854550yFe.LJJLIIIJLLLLLLLZ(0, Boolean.TRUE, conversationId, ConversationExtKt.LJJJLZIJ(conversationLJII), "click_notice_card", linkedHashMap);
                    if (conversationLJII != null) {
                        Context context = view.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C553540Lgb.LIZLLL(conversationLJII, context);
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d19f5, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    private final void initMuteLayout(boolean z, String str) {
        if (getMuteLayout().getSwitch().isChecked() != z) {
            getMuteLayout().setIsChecked(z);
        }
        getMuteLayout().setOnSwitchChangeListener(new ALambdaS138S1100000_13(str, this, 10));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((GroupMuteGuideState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(GroupMuteGuideState state, int i, List<? extends Object> payloads) {
        GroupMuteGuideContent content;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message message = state.getMessage();
        if (message == null || (content = state.getContent()) == null) {
            return;
        }
        updateWallpaperMask();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        if (conversationLJII != null) {
            initText(content);
            String conversationId = conversationLJII.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            setClickSpan(conversationId);
            initLogParams(conversationLJII.isMute());
            boolean zIsMute = conversationLJII.isMute();
            String conversationId2 = conversationLJII.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            initMuteLayout(zIsMute, conversationId2);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("group mute guide card conversation is null ");
            sb.append(message.getConversationId());
            IMLog.e("GroupMuteGuideCellHolder", StringBuilderCache.release(sb));
        }
        initCloseIv();
        ChatRoomStateServiceLogic roomStateServiceLogic = state.getRoomStateServiceLogic();
        if (roomStateServiceLogic != null) {
            roomStateServiceLogic.LJIILLIIL(this.roomStateObserver);
        }
    }
}
