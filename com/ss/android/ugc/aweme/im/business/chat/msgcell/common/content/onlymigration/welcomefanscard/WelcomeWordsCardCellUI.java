package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.welcomefanscard;

import X.C05I4;
import X.C1723450uqC;
import X.C1745320vPT;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C1866710yZG;
import X.C20433414qf;
import X.C2234501CQz;
import X.InterfaceC2249731Cum;
import X.InterfaceC574060MWr;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.SettingNewMemberReportCopyWritting;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class WelcomeWordsCardCellUI extends AbsCellUI<WelcomeWordsCardState> {
    public ConstraintLayout cardCl;
    public ImageView closeIv;
    public Conversation conversation;
    public Message currentMessage;
    public RemoteImageView fansGroupAvatarIv;
    public int maxTimes = 5;
    public FrameLayout newMemberReportBtn;
    public TextView newMemberReportTv;
    public int retryTimes;
    public TextView welcomeTitleTv;

    private final boolean isFinish() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    public final boolean isOverdue() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private final boolean isFinalState() {
        if (!isOverdue() && !isFinish()) {
            return false;
        }
        return true;
    }

    private final void enableOptions() {
        FrameLayout frameLayout = this.newMemberReportBtn;
        if (frameLayout != null) {
            frameLayout.setEnabled(true);
        }
        TextView textView = this.newMemberReportTv;
        if (textView != null) {
            textView.setEnabled(true);
        }
        TextView textView2 = this.newMemberReportTv;
        if (textView2 != null) {
            textView2.setText("新人报道");
        }
    }

    private final void disableOptions() {
        Message message = this.currentMessage;
        if (message != null) {
            message.addLocalExt("overdue", ProfileManager.VERSION);
        }
        Message message2 = this.currentMessage;
        if (message2 != null) {
            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
            UpdateMessageParam.LJIIIIZZ.getClass();
            messageOperatorImplLIZ.LJIILIIL(message2, null, UpdateMessageParam.LJIIJJI);
        }
        FrameLayout frameLayout = this.newMemberReportBtn;
        if (frameLayout != null) {
            frameLayout.setEnabled(false);
        }
        TextView textView = this.newMemberReportTv;
        if (textView != null) {
            textView.setEnabled(false);
        }
        TextView textView2 = this.newMemberReportTv;
        if (textView2 != null) {
            textView2.setText("新人报道");
        }
    }

    private final void finishOptions() {
        Message message = this.currentMessage;
        if (message != null) {
            message.addLocalExt("enter_greet_finish", ProfileManager.VERSION);
        }
        Message message2 = this.currentMessage;
        if (message2 != null) {
            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
            UpdateMessageParam.LJIIIIZZ.getClass();
            messageOperatorImplLIZ.LJIILIIL(message2, null, UpdateMessageParam.LJIIJJI);
        }
        FrameLayout frameLayout = this.newMemberReportBtn;
        if (frameLayout != null) {
            frameLayout.setEnabled(false);
        }
        TextView textView = this.newMemberReportTv;
        if (textView != null) {
            textView.setEnabled(false);
        }
        TextView textView2 = this.newMemberReportTv;
        if (textView2 != null) {
            textView2.setText("已完成");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        SessionInfo sessionInfo;
        super.onAttachedToWindow();
        String str = C1848800y6N.LIZ;
        WelcomeWordsCardState mState = getMState();
        if (mState != null) {
            sessionInfo = mState.getSessionInfo();
        } else {
            sessionInfo = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (sessionInfo instanceof GroupSessionInfo) {
            linkedHashMap.put("group_type", ((GroupSessionInfo) sessionInfo).getGroupType());
        }
        C1866710yZG.LJFF("group_newcomer_show", linkedHashMap);
        isFinalState();
    }

    public final void bindImageView() {
        String strLJJIIJ = C1754270vdu.LIZLLL().LJJIIJ(this.conversation);
        boolean z = true;
        int i = this.retryTimes + 1;
        this.retryTimes = i;
        if (i >= this.maxTimes) {
            return;
        }
        if (strLJJIIJ != null && strLJJIIJ.length() != 0) {
            z = false;
        }
        if (z) {
            CrashlyticsWrapper.log(4, "GroupInvitePasswordBottomSheet", "icon is empty");
            RemoteImageView remoteImageView = this.fansGroupAvatarIv;
            if (remoteImageView != null) {
                TimonTransmit.android_view_View_postDelayed(remoteImageView, new Runnable() { // from class: X.0MWq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.bindImageView();
                    }
                }, 1000L);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindImageView:");
        sb.append(strLJJIIJ);
        sb.append(",currentTimes:");
        sb.append(this.retryTimes);
        CrashlyticsWrapper.log(4, "GroupInvitePasswordBottomSheet", StringBuilderCache.release(sb));
        RemoteImageView remoteImageView2 = this.fansGroupAvatarIv;
        if (remoteImageView2 == null) {
            remoteImageView2 = null;
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(remoteImageView2);
        frescoLoadParams.LIZLLL = strLJJIIJ;
        frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.FIT_CENTER;
        frescoLoadParams.setCallerId("cause_WelcomeWordsCardViewHolder");
        ImFrescoHelper.loadFresco(frescoLoadParams);
        ConstraintLayout constraintLayout = this.cardCl;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundResource(R.drawable.im_bg_creator_fans_group_invite_password_round_opt);
        }
    }

    public final void welcomeWord() {
        String str;
        Object obj;
        FragmentActivity activity = getMHolderContext().getActivity();
        Object obj2 = null;
        if ((activity instanceof FragmentActivity) && activity != null) {
            RipsScene ripsScene = RipsScene.ChatRoom;
            InterfaceC574060MWr interfaceC574060MWr = (InterfaceC574060MWr) RipsDslKt.getRipsService(activity, InputApi.class, ripsScene);
            if (interfaceC574060MWr == null) {
                if (activity != null) {
                    obj = (PanelApi) RipsDslKt.getRipsService(activity, PanelApi.class, ripsScene);
                } else {
                    obj = null;
                }
                if (obj instanceof InterfaceC574060MWr) {
                    obj2 = obj;
                }
                interfaceC574060MWr = (InterfaceC574060MWr) obj2;
                if (interfaceC574060MWr == null) {
                    return;
                }
            }
            List<String> reportList = SettingNewMemberReportCopyWritting.LIZ().getReportList();
            if (reportList != null && !reportList.isEmpty()) {
                List<String> reportList2 = SettingNewMemberReportCopyWritting.LIZ().getReportList();
                Intrinsics.checkNotNull(reportList2);
                List<String> reportList3 = SettingNewMemberReportCopyWritting.LIZ().getReportList();
                Intrinsics.checkNotNull(reportList3);
                str = reportList2.get(RangesKt___RangesKt.random(CollectionsKt__CollectionsKt.getIndices(reportList3), Random.Default));
            } else {
                str = "大家好~";
            }
            interfaceC574060MWr.writeActivateTitledInput("[新人报道]", str);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        this.fansGroupAvatarIv = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.h_l_res_0x7f0a3951);
        this.welcomeTitleTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._4_e_res_0x7f0aca93);
        this.newMemberReportBtn = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.r4f);
        this.newMemberReportTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.r4g);
        this.cardCl = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.c3c);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.dwv);
        this.closeIv = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2422));
        }
        FrameLayout frameLayout = this.newMemberReportBtn;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS50S0100000_13(this, 125));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1cfd, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((WelcomeWordsCardState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(WelcomeWordsCardState state, int i, List<? extends Object> payloads) {
        String conversationId;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.currentMessage = state.getMsg();
        if (this.conversation == null) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            Message message = this.currentMessage;
            if (message != null) {
                conversationId = message.getConversationId();
            } else {
                conversationId = null;
            }
            this.conversation = c20433414qfLIZ.LJII(conversationId);
        }
        bindImageView();
        Conversation conversation = this.conversation;
        if (conversation != null && conversation.getConversationId() != null) {
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            TextView textView = this.welcomeTitleTv;
            Conversation conversation2 = this.conversation;
            if (textView != null && conversation2 != null) {
                InterfaceC2249731Cum interfaceC2249731Cum = (InterfaceC2249731Cum) ((LinkedHashMap) GroupConfigsManager.LIZIZ).get(ConversationExtKt.LJJJLZIJ(conversation2));
                if (interfaceC2249731Cum != null) {
                    interfaceC2249731Cum.LJJJJIZL(conversation2, textView);
                }
            }
        }
        if (isOverdue()) {
            disableOptions();
        } else if (isFinish()) {
            finishOptions();
        } else {
            enableOptions();
        }
    }
}
