package com.ss.android.ugc.aweme.im.sdk.chatprofile.singlechat.actions;

import X.C0CV5;
import X.C1723450uqC;
import X.C1754270vdu;
import X.C1849320y7D;
import X.C1858430yLu;
import X.C1866710yZG;
import X.C394750FTa;
import X.InterfaceC559030LpS;
import Y.ACListenerS26S0200000_13;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.UpsetSettingsExtHelper;
import com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CloseFriendModifyBgDialog extends BaseBottomDialogFragment {
    public static final C394750FTa Companion = new C394750FTa();
    public final int SELECT_NULL;
    public Conversation conversation;
    public final int SELECT_DEFAULT = 1;
    public final int SELECT_CLOSE = 2;

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public int layoutResource() {
        return R.layout.__res_0x7f0d183a;
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initData() {
        String string;
        int i;
        String string2;
        super.initData();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("key_conversation_id")) == null) {
            string = "";
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString("key_enter_from")) != null) {
            str = string2;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("enter_from", str);
        C1866710yZG.LJFF("close_friends_bubble_setting_show", c1849320y7D.builder());
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(string);
        this.conversation = conversationLJII;
        if (conversationLJII == null) {
            dismissAllowingStateLoss();
        }
        if (IMChatThemeEntranceSettings.LIZ()) {
            String strLLFF = C1754270vdu.LIZIZ().LLFF(this.conversation);
            if (Intrinsics.areEqual(strLLFF, "default")) {
                setSelect(this.SELECT_DEFAULT);
                return;
            } else if (Intrinsics.areEqual(strLLFF, "CloseFriend")) {
                setSelect(this.SELECT_CLOSE);
                return;
            } else {
                setSelect(this.SELECT_NULL);
                return;
            }
        }
        if (ConversationExtKt.LJLZ(this.conversation)) {
            i = this.SELECT_CLOSE;
        } else {
            i = this.SELECT_DEFAULT;
        }
        setSelect(i);
    }

    public final void setSelect(int i) {
        View view = getView();
        if (view != null) {
            if (i == this.SELECT_NULL) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xoe).setSelected(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xo__res_0x7f0a9adb).setSelected(false);
            } else if (i == this.SELECT_DEFAULT) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xoe).setSelected(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xo__res_0x7f0a9adb).setSelected(false);
            } else {
                if (i != this.SELECT_CLOSE) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xoe).setSelected(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xo__res_0x7f0a9adb).setSelected(true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.widget.BaseBottomDialogFragment
    public void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.xoe), R.id.xq0).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#168EF9"));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.xoe), new ACListenerS40S0100000_2(this, 2700));
        User curUser = PlatformAbility.LIZIZ.getAccount().getCurUser();
        ImFrescoHelper.LIZ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.xoe), R.id.avatar_iv), curUser.getAvatarThumb(), "CloseFriendModifyBgDialog");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.xo__res_0x7f0a9adb), R.id.xq0).setBackgroundColor(C1754270vdu.LIZIZ().LJJJ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.xo__res_0x7f0a9adb), new ACListenerS40S0100000_2(this, 2701));
        ImFrescoHelper.LIZ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.xo__res_0x7f0a9adb), R.id.avatar_iv), curUser.getAvatarThumb(), "CloseFriendModifyBgDialog1");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.d5y), new ACListenerS26S0200000_13(rootView, this, 58));
    }

    public final void setBubbleColor(String str) {
        String string;
        String conversationId;
        String conversationId2;
        String conversationId3;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        Bundle arguments = getArguments();
        String str2 = "";
        if (arguments == null || (string = arguments.getString("key_enter_from")) == null) {
            string = "";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("enter_from", string);
        c1849320y7D.LJJIFFI("to_status", str);
        C1866710yZG.LJFF("close_friends_bubble_setting_click", c1849320y7D.builder());
        if (IMChatThemeEntranceSettings.LIZ()) {
            Conversation conversation = this.conversation;
            if (conversation != null && (conversationId3 = conversation.getConversationId()) != null) {
                str2 = conversationId3;
            }
            UpsetSettingsExtHelper.LIZLLL(str2, CollectionsKt__CollectionsJVMKt.listOf(new C1858430yLu("a:cell_bubble_color", str)), AFLambdaS298S0000000_2.get$arr$(139));
        } else {
            Conversation conversation2 = this.conversation;
            if (conversation2 != null && (conversationId = conversation2.getConversationId()) != null) {
                str2 = conversationId;
            }
            UpsetSettingsExtHelper.LIZJ(str2, CollectionsKt__CollectionsJVMKt.listOf(new C1858430yLu("a:cell_bubble_color", str)), AFLambdaS298S0000000_2.get$arr$(140), 8);
        }
        Conversation conversation3 = this.conversation;
        if (conversation3 != null) {
            conversationId2 = conversation3.getConversationId();
        } else {
            conversationId2 = null;
        }
        EventBusWrapper.post(new C0CV5(conversationId2));
    }
}
