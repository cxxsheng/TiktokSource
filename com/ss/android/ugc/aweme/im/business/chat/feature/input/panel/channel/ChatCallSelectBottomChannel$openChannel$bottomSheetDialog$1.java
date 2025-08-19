package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel;

import X.C1723450uqC;
import X.C1DEC;
import X.C1DED;
import Y.ACListenerS33S0300000_34;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.ChatCallSelectBottomChannel;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.jvm.internal.ALambdaS507S0200000_34;

/* loaded from: classes29.dex */
public final class ChatCallSelectBottomChannel$openChannel$bottomSheetDialog$1 extends ChatCallSelectBottomChannel.InnerAdaptDialog {
    public final /* synthetic */ Context $context;
    public View cancel;
    public View chatAudio;
    public View chatVideo;
    public View space;
    public final /* synthetic */ ChatCallSelectBottomChannel this$0;
    public TextView videText;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1a87;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.ChatCallSelectBottomChannel.InnerAdaptDialog, com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final View getCancel() {
        return this.cancel;
    }

    public final View getChatAudio() {
        return this.chatAudio;
    }

    public final View getChatVideo() {
        return this.chatVideo;
    }

    public final View getSpace() {
        return this.space;
    }

    public final TextView getVideText() {
        return this.videText;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.ChatCallSelectBottomChannel.InnerAdaptDialog, com.aweme.im.platform.host.model.pad.IMPadComponent
    public void executePadAdaptOperation() {
        View view = this.cancel;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.space;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.ChatCallSelectBottomChannel.InnerAdaptDialog, com.aweme.im.platform.host.model.pad.IMPadComponent
    public C1DEC getPadAdaptDialogConfig() {
        return new C1DEC(0, new C1DED(0.0f, 0.0f, 0.0f, 10.0f), false, 1019);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        TextView textView;
        this.chatAudio = findViewById(R.id.dev);
        this.chatVideo = findViewById(R.id.dg4);
        this.cancel = findViewById(R.id.b5b);
        this.videText = (TextView) findViewById(R.id._4j3_res_0x7f0ac63e);
        this.space = findViewById(R.id.space);
        ChatCallSelectBottomChannel chatCallSelectBottomChannel = this.this$0;
        chatCallSelectBottomChannel.LIZ.LIZ("ActionBar_dialog", new ALambdaS507S0200000_34(chatCallSelectBottomChannel, this, 40));
        ChatCallSelectBottomChannel chatCallSelectBottomChannel2 = this.this$0;
        chatCallSelectBottomChannel2.LIZ.LIZIZ("ActionBar_dialog", new ALambdaS507S0200000_34(chatCallSelectBottomChannel2, this, 41));
        View view = this.chatVideo;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS33S0300000_34(this.this$0, this.$context, this, 3));
        }
        View view2 = this.chatAudio;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS33S0300000_34(this.this$0, this.$context, this, 4));
        }
        View view3 = this.cancel;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 2374));
        }
        View view4 = this.chatVideo;
        if (view4 != null && ViewExtensionsKt.isVisibile(view4) && IMExtensionsKt.isNonNullOrEmpty(this.this$0.LJFF) && (textView = this.videText) != null) {
            textView.setText(this.this$0.LJFF);
        }
    }

    public final void setCancel(View view) {
        this.cancel = view;
    }

    public final void setChatAudio(View view) {
        this.chatAudio = view;
    }

    public final void setChatVideo(View view) {
        this.chatVideo = view;
    }

    public final void setSpace(View view) {
        this.space = view;
    }

    public final void setVideText(TextView textView) {
        this.videText = textView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.ChatCallSelectBottomChannel.InnerAdaptDialog, com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.this$0.LIZ.LIZ.getConversationId());
        if (conversationLJII != null) {
            ChatCallSelectBottomChannel chatCallSelectBottomChannel = this.this$0;
            PlatformAbility.LIZIZ.getXrtcAwemeService().LJIILLIIL(chatCallSelectBottomChannel.LIZ.LIZ.getSingleChatFromSecUserId(), Long.valueOf(conversationLJII.getConversationShortId()), conversationLJII.isSingleChat());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatCallSelectBottomChannel$openChannel$bottomSheetDialog$1(Context context, ChatCallSelectBottomChannel chatCallSelectBottomChannel) {
        super(context, PlatformAbility.LIZIZ.getPad().LJIIIIZZ(R.style.__res_0x7f1208c9, true));
        this.$context = context;
        this.this$0 = chatCallSelectBottomChannel;
    }
}
