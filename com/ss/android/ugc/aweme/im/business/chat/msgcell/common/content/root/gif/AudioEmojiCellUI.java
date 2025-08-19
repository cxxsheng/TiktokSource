package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif;

import X.C05I4;
import X.C1707880uR5;
import X.C1730940v2H;
import X.C1735790vA6;
import X.C1750900vYT;
import X.C1751290vZ6;
import X.C1751420vZJ;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS171S0100000_34;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.view.AudioEmojiPlayView;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioEmojiPlayHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioEmojiContent;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class AudioEmojiCellUI extends StubCellUI<AudioEmojiState> {
    public AudioEmojiContent audioEmojiContent;
    public Message curMsg;
    public ChatRoomState currentRoomState;
    public AudioEmojiPlayView playView;
    public final Lazy roomStateServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 476));
    public final Lazy playHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 475));
    public final Lazy audioPlayCallback$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 474));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.k4o;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d167c;
    }

    private final C1730940v2H getAudioPlayCallback() {
        return (C1730940v2H) this.audioPlayCallback$delegate.getValue();
    }

    private final ChatRoomStateServiceLogic getRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.roomStateServiceLogic$delegate.getValue();
    }

    private final boolean isPlaying() {
        AudioEmojiPlayView audioEmojiPlayView = this.playView;
        if (audioEmojiPlayView == null || !audioEmojiPlayView.LIZ()) {
            return false;
        }
        return true;
    }

    public final AudioEmojiPlayHelper getPlayHelper() {
        return (AudioEmojiPlayHelper) this.playHelper$delegate.getValue();
    }

    public final void hideAudioBtn() {
        C1707880uR5.LIZLLL(getMMyView());
        AudioEmojiPlayView audioEmojiPlayView = this.playView;
        if (audioEmojiPlayView != null) {
            C1707880uR5.LIZLLL(audioEmojiPlayView);
        }
    }

    private final long findVoiceDuration() {
        AudioEmojiContent audioEmojiContent = this.audioEmojiContent;
        if (audioEmojiContent != null) {
            long voiceDuration = audioEmojiContent.getVoiceDuration();
            if (voiceDuration != 0) {
                return voiceDuration;
            }
        }
        return ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AudioEmojiState audioEmojiState = (AudioEmojiState) getMState();
        if (audioEmojiState != null && audioEmojiState.isAudioEmoji()) {
            C1735790vA6.LIZLLL(this.audioEmojiContent);
            AudioEmojiPlayHelper playHelper = getPlayHelper();
            if (playHelper != null) {
                C1730940v2H callback = getAudioPlayCallback();
                Intrinsics.checkNotNullParameter(callback, "callback");
                ((ArrayList) playHelper.LJFF).add(callback);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AudioEmojiState audioEmojiState = (AudioEmojiState) getMState();
        if (audioEmojiState != null && audioEmojiState.isAudioEmoji()) {
            AudioEmojiPlayHelper playHelper = getPlayHelper();
            if (playHelper != null) {
                C1730940v2H callback = getAudioPlayCallback();
                Intrinsics.checkNotNullParameter(callback, "callback");
                ((ArrayList) playHelper.LJFF).remove(callback);
            }
            stopPlay("playLayout detach");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        AudioEmojiPlayView audioEmojiPlayView = (AudioEmojiPlayView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.tjm);
        this.playView = audioEmojiPlayView;
        if (audioEmojiPlayView != null) {
            audioEmojiPlayView.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioEmojiPlayView.getContext(), R.color.TextPrimary), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF168EF9"), 2);
        }
        ChatRoomStateServiceLogic roomStateServiceLogic = getRoomStateServiceLogic();
        if (roomStateServiceLogic != null) {
            roomStateServiceLogic.LJIILLIIL(new AObjectS171S0100000_34(this, 69));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMMyView(), new ACListenerS40S0100000_2(this, 2424));
    }

    private final void startPlay(long j) {
        AudioEmojiPlayView audioEmojiPlayView = this.playView;
        if (audioEmojiPlayView != null) {
            audioEmojiPlayView.LIZJ(j);
        }
    }

    private final void stopPlay(String str) {
        AudioEmojiPlayView audioEmojiPlayView = this.playView;
        if (audioEmojiPlayView != null) {
            audioEmojiPlayView.LIZLLL(str);
        }
    }

    private final void showAudioEmojiPlay(AudioEmojiState audioEmojiState) {
        C1707880uR5.LJFF(getMMyView());
        resetLayoutToLeftOrRight(audioEmojiState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onRoomStateChange(ChatRoomState chatRoomState) {
        Function1<ChatRoomState, Unit> roomStateChangedCallback;
        AudioEmojiState audioEmojiState = (AudioEmojiState) getMState();
        if (audioEmojiState != null && (roomStateChangedCallback = audioEmojiState.getRoomStateChangedCallback()) != null) {
            roomStateChangedCallback.invoke(chatRoomState);
        }
        AudioEmojiState audioEmojiState2 = (AudioEmojiState) getMState();
        if (audioEmojiState2 != null && audioEmojiState2.isAudioEmoji() && isPlaying()) {
            stopPlay("roomStateChange");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void adaptWallpaper(boolean z) {
        Integer wallpaperResDefault;
        Integer wallpaperRes;
        Drawable drawable = null;
        if (z) {
            View mMyView = getMMyView();
            AudioEmojiState audioEmojiState = (AudioEmojiState) getMState();
            if (audioEmojiState != null && (wallpaperRes = audioEmojiState.getWallpaperRes()) != null) {
                drawable = ContextCompat.getDrawable(getMHolderContext().getContext(), wallpaperRes.intValue());
            }
            mMyView.setBackground(drawable);
            return;
        }
        View mMyView2 = getMMyView();
        AudioEmojiState audioEmojiState2 = (AudioEmojiState) getMState();
        if (audioEmojiState2 != null && (wallpaperResDefault = audioEmojiState2.getWallpaperResDefault()) != null) {
            drawable = ContextCompat.getDrawable(getMHolderContext().getContext(), wallpaperResDefault.intValue());
        }
        mMyView2.setBackground(drawable);
    }

    private final void resetLayoutToLeftOrRight(AudioEmojiState audioEmojiState) {
        ViewGroup viewGroup;
        ViewParent parent = getMMyView().getParent();
        if ((parent instanceof FrameLayout) && (viewGroup = (ViewGroup) parent) != null) {
            if (audioEmojiState.isSender()) {
                if (viewGroup.getId() != R.id.lnf) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, getMMyView());
                    ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.lnf)).addView(getMMyView());
                    return;
                }
                return;
            }
            if (viewGroup.getId() == R.id.r5__res_0x7f0a77b1) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, getMMyView());
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.r5__res_0x7f0a77b1)).addView(getMMyView());
        }
    }

    private final void onProgress(long j, Float f) {
        float fFloatValue;
        AudioEmojiPlayView audioEmojiPlayView = this.playView;
        if (audioEmojiPlayView != null && audioEmojiPlayView.LIZ()) {
            return;
        }
        IMLog.LIZJ("notify progress but view not start, call startPlay");
        float f2 = j;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        float f3 = f2 * (1.0f - fFloatValue);
        AudioEmojiPlayView audioEmojiPlayView2 = this.playView;
        if (audioEmojiPlayView2 == null) {
            return;
        }
        audioEmojiPlayView2.LIZJ((long) f3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateFuncLayoutVisible(ChatRoomState chatRoomState, boolean z) {
        AudioEmojiState audioEmojiState = (AudioEmojiState) getMState();
        if (audioEmojiState != null && audioEmojiState.isAudioEmoji()) {
            inflate();
            if (z) {
                onRoomStateChange(chatRoomState);
            }
            showAudioEmojiPlay(audioEmojiState);
            return;
        }
        if (C1750900vYT.LIZ[chatRoomState.ordinal()] == 1) {
            if (audioEmojiState != null) {
                inflate();
                showAudioEmojiPlay(audioEmojiState);
                return;
            } else {
                C1707880uR5.LIZLLL(getMMyView());
                return;
            }
        }
        C1707880uR5.LIZLLL(getMMyView());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindAudioBtn(Message message, boolean z) {
        AudioEmojiPlayHelper playHelper;
        Long l;
        String str;
        Long longOrNull;
        Function3<Boolean, String, Integer, Unit> playCallback;
        String playUUid;
        Float fValueOf;
        C1707880uR5.LJFF(getMMyView());
        AudioEmojiPlayView audioEmojiPlayView = this.playView;
        if (audioEmojiPlayView != null) {
            C1707880uR5.LJFF(audioEmojiPlayView);
        }
        AudioEmojiPlayView audioEmojiPlayView2 = this.playView;
        if (audioEmojiPlayView2 != null) {
            audioEmojiPlayView2.LIZLLL("bindContent");
        }
        adaptWallpaper(z);
        AudioEmojiPlayHelper playHelper2 = getPlayHelper();
        if (playHelper2 != null) {
            AudioEmojiState audioEmojiState = (AudioEmojiState) getMState();
            if (audioEmojiState != null) {
                playUUid = audioEmojiState.getPlayUUid();
            } else {
                playUUid = null;
            }
            C1751290vZ6 c1751290vZ6LIZJ = playHelper2.LIZJ(playUUid);
            if (c1751290vZ6LIZJ != null) {
                String str2 = c1751290vZ6LIZJ.LIZIZ;
                AudioPlayStatus audioPlayStatus = c1751290vZ6LIZJ.LIZJ;
                C1751420vZJ c1751420vZJ = c1751290vZ6LIZJ.LJ;
                if (c1751420vZJ != null) {
                    fValueOf = Float.valueOf(c1751420vZJ.LIZLLL);
                } else {
                    fValueOf = null;
                }
                updatePlayStatus(str2, audioPlayStatus, fValueOf);
            }
        }
        if (message.isSelf() && (playHelper = getPlayHelper()) != null && (l = playHelper.LIZIZ) != null && (str = message.getLocalExt().get("ext_emoji_send_time")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            long jLongValue = longOrNull.longValue();
            if (jLongValue == l.longValue() && SystemClock.elapsedRealtime() - jLongValue < 5000) {
                AudioEmojiState audioEmojiState2 = (AudioEmojiState) getMState();
                if (audioEmojiState2 != null && (playCallback = audioEmojiState2.getPlayCallback()) != null) {
                    playCallback.invoke(Boolean.FALSE, "panelSend-auto", 3);
                }
                AudioEmojiPlayHelper playHelper3 = getPlayHelper();
                if (playHelper3 != null) {
                    playHelper3.LIZIZ = null;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((AudioEmojiState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(AudioEmojiState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message message = state.getMessage();
        this.curMsg = message;
        this.audioEmojiContent = state.getAudioEmojiContent();
        if (state.getShow() && message != null && state.getAudioEmojiContent() != null) {
            inflate();
            ChatRoomState chatRoomState = this.currentRoomState;
            if (chatRoomState == null) {
                chatRoomState = ChatRoomState.NORMAL;
            }
            boolean zIsWallpaperFinalSet = false;
            updateFuncLayoutVisible(chatRoomState, false);
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null) {
                zIsWallpaperFinalSet = cellInteractLIZ.isWallpaperFinalSet();
            }
            bindAudioBtn(message, zIsWallpaperFinalSet);
            return;
        }
        hideAudioBtn();
    }

    public final void updatePlayStatus(String str, AudioPlayStatus audioPlayStatus, Float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePlayStatus,uuid=");
        sb.append(str);
        sb.append(",playStatus=");
        sb.append(audioPlayStatus);
        sb.append(",progress=");
        sb.append(f);
        IMLog.LIZ(StringBuilderCache.release(sb));
        switch (C1750900vYT.LIZIZ[audioPlayStatus.ordinal()]) {
            case 1:
            case 2:
            case 3:
                break;
            case 4:
                startPlay(findVoiceDuration());
                break;
            case 5:
            case 6:
            case 7:
            case 8:
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updatePlayStatus-");
                sb2.append(audioPlayStatus);
                stopPlay(StringBuilderCache.release(sb2));
                break;
            case 9:
                onProgress(findVoiceDuration(), f);
                break;
            default:
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("uuid=");
                sb3.append(str);
                sb3.append(", not handle,playStatus=");
                sb3.append(audioPlayStatus);
                IMLog.LIZ(StringBuilderCache.release(sb3));
                break;
        }
    }
}
