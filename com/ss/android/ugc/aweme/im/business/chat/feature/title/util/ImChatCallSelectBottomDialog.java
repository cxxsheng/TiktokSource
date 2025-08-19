package com.ss.android.ugc.aweme.im.business.chat.feature.title.util;

import X.C1DEC;
import X.C1DED;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.channel.ChatCallSelectBottomChannel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class ImChatCallSelectBottomDialog extends ChatCallSelectBottomChannel.InnerAdaptDialog {
    public final Function0<Unit> audio;
    public View cancel;
    public View chatAudio;
    public View chatVideo;
    public View space;
    public final Function0<Unit> video;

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
        this.chatAudio = findViewById(R.id.dev);
        this.chatVideo = findViewById(R.id.dg4);
        this.cancel = findViewById(R.id.b5b);
        this.space = findViewById(R.id.space);
        View view = this.chatVideo;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2387));
        }
        View view2 = this.chatAudio;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 2388));
        }
        View view3 = this.cancel;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 2389));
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImChatCallSelectBottomDialog(Context context, Function0<Unit> video, Function0<Unit> audio) {
        super(context, PlatformAbility.LIZIZ.getPad().LJIIIIZZ(R.style.__res_0x7f1208c9, true));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(video, "video");
        Intrinsics.checkNotNullParameter(audio, "audio");
        this.video = video;
        this.audio = audio;
    }
}
