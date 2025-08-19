package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group;

import X.C0MIN;
import X.C0MTI;
import X.C1723450uqC;
import X.C1866710yZG;
import X.InterfaceC1747250vSa;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupSettingItem;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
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
public final class GroupMuteGuideViewHolder extends BasicViewHolder<C0MTI> {
    public final Lazy M4;
    public final Lazy N4;
    public final Lazy O4;
    public final Lazy P4;
    public final Lazy Q4;
    public final Lazy R4;
    public final Lazy S4;
    public final Lazy T4;

    public final Map<String, String> o4() {
        return (Map) this.T4.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1866710yZG.LJFF("chat_notice_card_show", o4());
    }

    public final GroupSettingItem p4() {
        return (GroupSettingItem) this.P4.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void L3(ChatRoomState chatRoomState) {
        boolean z;
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        super.L3(chatRoomState);
        InterceptTouchLinearLayout interceptTouchLinearLayout = (InterceptTouchLinearLayout) this.N4.getValue();
        if (interceptTouchLinearLayout != null) {
            if (chatRoomState != ChatRoomState.NORMAL) {
                z = true;
            } else {
                z = false;
            }
            interceptTouchLinearLayout.setIntercept(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void n4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (isWallpaperFinalSet()) {
            ((View) this.S4.getValue()).setBackgroundResource(R.drawable.im_bg_msg_card_wallpaper_mask);
        } else {
            ((View) this.S4.getValue()).setBackgroundColor(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMuteGuideViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 422));
        this.N4 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 425));
        this.O4 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 421));
        this.P4 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 424));
        this.Q4 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 419));
        this.R4 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 423));
        this.S4 = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 420));
        this.T4 = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(Z2().getConversationId());
        if (conversationLJII != null) {
            CharSequence text = ((DmtTextView) this.M4.getValue()).getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() == 0) {
                ((TextView) this.M4.getValue()).setText(this.itemView.getContext().getText(R.string.__res_0x7f114176));
            }
            ((TextView) this.O4.getValue()).setText(this.itemView.getContext().getText(R.string.__res_0x7f114174));
            ((ImageView) this.R4.getValue()).setVisibility(8);
            final String conversationId = conversationLJII.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            C0MIN c0min = new C0MIN(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0601c4));
            String string = this.itemView.getContext().getString(R.string.__res_0x7f1144af);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            MessageViewHelper.LJIILLIIL((DmtTextView) this.O4.getValue(), ((DmtTextView) this.O4.getValue()).getText().toString(), string, c0min, new InterfaceC1747250vSa() { // from class: X.0MPt
                @Override // X.InterfaceC1747250vSa
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1747250vSa
                public final void onLongClick(View view) {
                }

                @Override // X.InterfaceC1747250vSa
                public final void LIZ(View view) {
                    String conversationId2;
                    if (view != null) {
                        String str2 = conversationId;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("card_type", "mute");
                        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(str2);
                        if (ImAbNewReportV2Experiment.LIZ()) {
                            new C1711930uXc(str2).report();
                        } else {
                            if (conversationLJII2 != null) {
                                conversationId2 = conversationLJII2.getConversationId();
                            } else {
                                conversationId2 = null;
                            }
                            C1854550yFe.LJJLIIIJLLLLLLLZ(0, Boolean.TRUE, conversationId2, ConversationExtKt.LJJJLZIJ(conversationLJII2), "click_notice_card", linkedHashMap);
                        }
                        if (conversationLJII2 != null) {
                            Context context = view.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            C553540Lgb.LIZLLL(conversationLJII2, context);
                        }
                    }
                }
            });
            boolean zIsMute = conversationLJII.isMute();
            o4().put("conversation_id", Z2().getConversationId());
            Map<String, String> mapO4 = o4();
            if (zIsMute) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            mapO4.put("is_mute", str);
            o4().put("card_type", "mute");
            o4().put("group_type", "creator_fans");
            o4().put("chat_type", "group");
            boolean zIsMute2 = conversationLJII.isMute();
            String conversationId2 = conversationLJII.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            if (p4().getSwitch().isChecked() != zIsMute2) {
                p4().setIsChecked(zIsMute2);
            }
            p4().setOnSwitchChangeListener(new ALambdaS138S1100000_13(conversationId2, this, 18));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("group mute guide card conversation is null ");
            sb.append(Z2().getConversationId());
            IMLog.e("GroupMuteGuideViewHolder", StringBuilderCache.release(sb));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.Q4.getValue(), new ACListenerS40S0100000_2(this, 2442));
    }
}
