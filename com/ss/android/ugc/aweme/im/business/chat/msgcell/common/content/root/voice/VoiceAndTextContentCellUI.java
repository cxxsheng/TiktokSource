package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice;

import X.C05I4;
import X.C0MFH;
import X.C0MYU;
import X.C0MZ8;
import X.C1435805cv;
import X.C1707580uQb;
import X.C1707880uR5;
import X.C1719100ujB;
import X.C1730830v26;
import X.C1740710vI2;
import X.C1743720vMt;
import X.C1746440vRH;
import X.C1746570vRU;
import X.C1748140vU1;
import X.C1748160vU3;
import X.C1751020vYf;
import X.C1751100vYn;
import X.C1751290vZ6;
import X.C1751330vZA;
import X.C1751420vZJ;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20556115Oy;
import X.C2234501CQz;
import X.C962140b2H;
import X.InterfaceC1076610e0u;
import X.InterfaceC1719110ujC;
import X.InterfaceC1751380vZF;
import X.InterfaceC575060MaD;
import X.InterfaceC581950MlK;
import X.InterpolatorC827910WTa;
import Y.AUListenerS218S0100000_34;
import Y.AUListenerS6S0100001_34;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.text.TextPaint;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioMessageUpdateOptSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioPlayAccessibilityFixSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.ABIMVoiceLengthOptSetting;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.abtest.IMfixaudioEmoji2TextUISetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.voice.VoiceContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextContentCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.voice.GeneralNewVoiceViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.voice.VoiceWaveProgress;
import com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioTextStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressTextView;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.exview.ImImageView;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class VoiceAndTextContentCellUI extends AbsCellUI<VoiceAndTextState> implements InterfaceC575060MaD {
    public C1751100vYn audioHelper;
    public C1719100ujB audioTouchHelper;
    public boolean isTextLoading;
    public boolean isTouchDrag;
    public ListLogicApi listLogicApi;
    public float loadingHeight;
    public Integer maxWidth;
    public LinearLayout rootView;
    public ConstraintLayout voiceContainerView;
    public ImImageView voiceIconView;
    public CircleProgressTextView voiceLoadingView;
    public C20556115Oy voiceTextContentViewStub;
    public boolean voiceTextContentVisible;
    public DuxTextView voiceTimeView;
    public VoiceWaveProgress voiceWaveView;
    public Float wavePlayProgress;
    public float withOutTextHeight;
    public float withOutTextWidth;
    public C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public AudioPlayStatus curPlayStatus = AudioPlayStatus.DEFAULT;
    public AudioTextStatus curTextStatus = AudioTextStatus.DEFAULT;
    public final boolean enableUpdateAudioMsg = ABIMAudioMessageUpdateOptSetting.LIZ();
    public final InterfaceC1751380vZF audioCallBack = new InterfaceC1751380vZF() { // from class: X.0vYi
        @Override // X.InterfaceC1751380vZF
        public final void LIZIZ(AudioRecordStatus status, C1751630vZe info) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(info, "info");
        }

        @Override // X.InterfaceC1751380vZF
        public final void LIZJ(final AudioPlayStatus status, final C1751290vZ6 info) {
            View contentView;
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(info, "info");
            VoiceAndTextContentCellUI voiceAndTextContentCellUI = this.LIZ;
            if (!voiceAndTextContentCellUI.isTouchDrag && (contentView = voiceAndTextContentCellUI.getMHolderContext().getContentView()) != null) {
                final VoiceAndTextContentCellUI voiceAndTextContentCellUI2 = this.LIZ;
                TimonTransmit.android_view_View_post(contentView, new Runnable() { // from class: X.0vZH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        voiceAndTextContentCellUI2.updatePlayStatus(status, info);
                    }
                });
            }
        }

        @Override // X.InterfaceC1751380vZF
        public final boolean LIZLLL(AudioTextStatus status, String str) {
            String uuid;
            Message msg;
            Intrinsics.checkNotNullParameter(status, "status");
            if (str != null) {
                VoiceAndTextState mState = this.LIZ.getMState();
                if (mState != null && (msg = mState.getMsg()) != null) {
                    uuid = msg.getUuid();
                } else {
                    uuid = null;
                }
                if (Intrinsics.areEqual(str, uuid)) {
                    this.LIZ.updateTextStatusWithNotify(status);
                    return true;
                }
                return false;
            }
            return false;
        }
    };
    public final C1751330vZA touchCallback = new InterfaceC1719110ujC() { // from class: X.0vZA
        @Override // X.InterfaceC1719110ujC
        public final boolean LJII() {
            VoiceAndTextContentCellUI voiceAndTextContentCellUI = this.LIZ;
            return voiceAndTextContentCellUI.canTouchDrag(voiceAndTextContentCellUI.curPlayStatus);
        }

        @Override // X.InterfaceC1719110ujC
        public final boolean LIZ(View view, MotionEvent event) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(event, "event");
            VoiceWaveProgress voiceWaveProgress = this.LIZ.voiceWaveView;
            if (voiceWaveProgress == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceWaveView");
                voiceWaveProgress = null;
            }
            return voiceWaveProgress.LJ(view, event);
        }
    };
    public final InterfaceC1076610e0u waveListener = new InterfaceC1076610e0u() { // from class: X.0vYc
        @Override // X.InterfaceC1076610e0u
        public final boolean LJII() {
            VoiceAndTextContentCellUI voiceAndTextContentCellUI = this.LIZ;
            return voiceAndTextContentCellUI.canTouchDrag(voiceAndTextContentCellUI.curPlayStatus);
        }

        @Override // X.InterfaceC1076610e0u
        public final void LIZ() {
            Integer playIcon;
            VoiceAndTextContentCellUI voiceAndTextContentCellUI = this.LIZ;
            voiceAndTextContentCellUI.isTouchDrag = false;
            voiceAndTextContentCellUI.curPlayStatus = AudioPlayStatus.PLAY_PAUSE;
            VoiceAndTextState mState = voiceAndTextContentCellUI.getMState();
            if (mState != null) {
                playIcon = mState.getPlayIcon();
            } else {
                playIcon = null;
            }
            voiceAndTextContentCellUI.bindOptStatus(playIcon, null, Boolean.TRUE);
        }

        @Override // X.InterfaceC1076610e0u
        public final void LJIIIIZZ(float f) {
            VoiceAndTextContentCellUI voiceAndTextContentCellUI = this.LIZ;
            if (!voiceAndTextContentCellUI.isTouchDrag) {
                voiceAndTextContentCellUI.isTouchDrag = true;
                C1751100vYn c1751100vYn = voiceAndTextContentCellUI.audioHelper;
                if (c1751100vYn != null) {
                    c1751100vYn.LJIILJJIL("dragProgress");
                }
            }
            this.LIZ.bindPlayProgress(f);
            this.LIZ.wavePlayProgress = Float.valueOf(f);
        }

        @Override // X.InterfaceC1076610e0u
        public final void LIZIZ(boolean z) {
            Message msg;
            CellInteract cellInteractLIZ;
            VoiceAndTextContentCellUI voiceAndTextContentCellUI = this.LIZ;
            voiceAndTextContentCellUI.isTouchDrag = false;
            if (z) {
                View contentView = voiceAndTextContentCellUI.getMHolderContext().getContentView();
                if (contentView != null && (cellInteractLIZ = this.LIZ.getMHolderContext().LIZ()) != null) {
                    cellInteractLIZ.LJJJLL(contentView);
                    return;
                }
                return;
            }
            voiceAndTextContentCellUI.clickAudioMessage("click");
            VoiceAndTextState mState = this.LIZ.getMState();
            if (mState == null || (msg = mState.getMsg()) == null) {
                return;
            }
            C576790Md0.LJIIIZ(msg, this.LIZ.getMHolderContext().getContext());
        }

        @Override // X.InterfaceC1076610e0u
        public final void LJIIJ(float f) {
            Integer playIcon;
            VoiceAndTextContentCellUI voiceAndTextContentCellUI = this.LIZ;
            voiceAndTextContentCellUI.isTouchDrag = false;
            voiceAndTextContentCellUI.wavePlayProgress = Float.valueOf(f);
            this.LIZ.bindPlayProgress(f);
            Message msg = null;
            if (f <= 0.0f) {
                VoiceAndTextContentCellUI voiceAndTextContentCellUI2 = this.LIZ;
                C1751100vYn c1751100vYn = voiceAndTextContentCellUI2.audioHelper;
                if (c1751100vYn != null) {
                    VoiceAndTextState mState = voiceAndTextContentCellUI2.getMState();
                    if (mState != null) {
                        msg = mState.getMsg();
                    }
                    c1751100vYn.LJIIZILJ(msg, 0.0f);
                }
            } else if (f >= 1.0f) {
                VoiceAndTextContentCellUI voiceAndTextContentCellUI3 = this.LIZ;
                VoiceAndTextState mState2 = voiceAndTextContentCellUI3.getMState();
                if (mState2 != null) {
                    playIcon = mState2.getPlayIcon();
                } else {
                    playIcon = null;
                }
                voiceAndTextContentCellUI3.refreshPlayStatus(playIcon, null, 1.0f, Boolean.TRUE);
                this.LIZ.curPlayStatus = AudioPlayStatus.DEFAULT;
            } else {
                VoiceAndTextContentCellUI voiceAndTextContentCellUI4 = this.LIZ;
                C1751100vYn c1751100vYn2 = voiceAndTextContentCellUI4.audioHelper;
                if (c1751100vYn2 != null) {
                    VoiceAndTextState mState3 = voiceAndTextContentCellUI4.getMState();
                    if (mState3 != null) {
                        msg = mState3.getMsg();
                    }
                    c1751100vYn2.LJIIZILJ(msg, f);
                }
            }
            C1866710yZG.onEventV3("audio_progress_bar_click");
        }
    };

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id._4zu_res_0x7f0ac8b9;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    private final void unRegisterVisibilityCallback() {
        C20556115Oy c20556115Oy = this.voiceTextContentViewStub;
        if (c20556115Oy != null) {
            c20556115Oy.l = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        unRegisterVisibilityCallback();
    }

    @Override // X.InterfaceC575060MaD
    public void dismissPopView() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            cellInteractLIZ.LJJIIZ();
        }
    }

    private final boolean blockAudioPlay() {
        if (PlatformAbility.LIZIZ.getLive().isLiveTalkRoomFloatWindowShowing()) {
            UIUtils.displayToast(getMHolderContext().getContext(), R.string.__res_0x7f1143b8);
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        C1751100vYn c1751100vYn = this.audioHelper;
        if (c1751100vYn != null) {
            c1751100vYn.LJIILLIIL(this.audioCallBack);
        }
        C1719100ujB c1719100ujB = this.audioTouchHelper;
        if (c1719100ujB != null) {
            C1751330vZA c1751330vZA = this.touchCallback;
            if (c1719100ujB.LIZ.contains(c1751330vZA)) {
                c1719100ujB.LIZ.remove(c1751330vZA);
            }
        }
    }

    private final float measureVoiceTimeText() {
        String durationString = getDurationString(Float.valueOf(1.0f));
        DuxTextView duxTextView = this.voiceTimeView;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceTimeView");
            duxTextView = null;
        }
        TextPaint paint = duxTextView.getPaint();
        if (paint != null) {
            return paint.measureText(durationString);
        }
        return 0.0f;
    }

    private final boolean enableRenderBubble() {
        Message msg;
        boolean zBooleanValue;
        Boolean boolIsSelf;
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        VoiceAndTextState mState = getMState();
        Message msg2 = null;
        if (mState != null) {
            msg = mState.getMsg();
        } else {
            msg = null;
        }
        String strLJFF = ChatBubbleHelper.LJFF(msg);
        if (strLJFF == null || strLJFF.length() == 0) {
            return false;
        }
        VoiceAndTextState mState2 = getMState();
        if (mState2 != null && Intrinsics.areEqual(mState2.getShowMsgBubble(), Boolean.TRUE)) {
            return true;
        }
        VoiceAndTextState mState3 = getMState();
        if (mState3 != null) {
            msg2 = mState3.getMsg();
        }
        String strLJII = ChatBubbleHelper.LJII(msg2);
        if (strLJII == null) {
            return false;
        }
        LruCache<String, NinePatchDrawable> lruCache2 = C1748160vU3.LIZ;
        VoiceAndTextState mState4 = getMState();
        if (mState4 != null && (boolIsSelf = mState4.isSelf()) != null) {
            zBooleanValue = boolIsSelf.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (C1748160vU3.LIZJ(strLJII, zBooleanValue) != null) {
            return true;
        }
        return false;
    }

    private final void initClickListener() {
        getMHolderContext().LIZLLL(new C0MFH() { // from class: X.0vZ7
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Message msg;
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                VoiceAndTextState mState = this.a.getMState();
                if (mState != null) {
                    msg = mState.getMsg();
                } else {
                    msg = null;
                }
                C1724700usD.LJIILJJIL(msg);
                this.a.clickAudioMessage("setOnClickListener");
            }
        });
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        boolean z = false;
        if (cellInteractLIZ != null && cellInteractLIZ.isWallpaperFinalSet()) {
            z = true;
        }
        VoiceWaveProgress voiceWaveProgress = null;
        if (z) {
            getMHolderContext().LIZIZ(null);
        } else {
            getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        }
        VoiceWaveProgress voiceWaveProgress2 = this.voiceWaveView;
        if (voiceWaveProgress2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceWaveView");
        } else {
            voiceWaveProgress = voiceWaveProgress2;
        }
        voiceWaveProgress.setListener(this.waveListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void modifyVoiceIconParams() {
        /*
            r7 = this;
            com.ss.android.ugc.exview.ImImageView r0 = r7.voiceIconView
            java.lang.String r6 = "voiceIconView"
            r4 = 0
            if (r0 != 0) goto Lb
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r4
        Lb:
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            boolean r0 = r3 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r0 == 0) goto L6e
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            if (r3 == 0) goto L53
            X.0MlK r0 = r7.getMHolderContext()
            android.content.Context r5 = r0.getContext()
            X.05I4 r0 = r7.getMState()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextState r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextState) r0
            r2 = 0
            if (r0 == 0) goto L62
            java.lang.Boolean r1 = r0.getShowMsgBubble()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L62
            android.util.LruCache<java.lang.Long, X.0vU1> r0 = com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper.LIZ
            X.05I4 r0 = r7.getMState()
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextState r0 = (com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextState) r0
            if (r0 == 0) goto L60
            com.bytedance.im.core.model.Message r0 = r0.getMsg()
        L42:
            java.lang.String r0 = com.ss.android.ugc.aweme.im.business.chatbgandbubble.bubble.ChatBubbleHelper.LJFF(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L62
        L4c:
            int r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJI(r5, r2)
            r3.setMarginStart(r0)
        L53:
            com.ss.android.ugc.exview.ImImageView r0 = r7.voiceIconView
            if (r0 != 0) goto L5e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
        L5a:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, r3)
            return
        L5e:
            r4 = r0
            goto L5a
        L60:
            r0 = r4
            goto L42
        L62:
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1.LIZ()
            if (r0 == 0) goto L6b
            r2 = 12
            goto L4c
        L6b:
            r2 = 16
            goto L4c
        L6e:
            r3 = r4
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextContentCellUI.modifyVoiceIconParams():void");
    }

    private final void registerVisibilityCallback() {
        ListLogicApi listLogicApi;
        if (this.listLogicApi == null) {
            if (IMExperienceOpt.LIZ(3)) {
                Context context = getMHolderContext().getContext();
                if (context != null) {
                    listLogicApi = (ListLogicApi) RipsDslKt.getRipsService(context, ListLogicApi.class, RipsScene.ChatRoom);
                } else {
                    listLogicApi = null;
                }
                this.listLogicApi = listLogicApi;
            } else {
                Context context2 = getMHolderContext().getContext();
                if (context2 != null) {
                    RipsDslKt.getRipsService(context2, ListLogicApi.class, RipsScene.ChatRoom);
                }
            }
        }
        C20556115Oy c20556115Oy = this.voiceTextContentViewStub;
        if (c20556115Oy != null) {
            c20556115Oy.l = new ALambdaS918S0100000_34(this, 619);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        Message msg;
        if (this.audioHelper == null) {
            this.audioHelper = (C1751100vYn) InjectionViewModelKt.LIZIZ(getMHolderContext().getContext(), "audio_helper");
        }
        if (this.audioTouchHelper == null) {
            this.audioTouchHelper = (C1719100ujB) InjectionViewModelKt.LIZIZ(getMHolderContext().getContext(), "audio_touch_helper");
        }
        C1751100vYn c1751100vYn = this.audioHelper;
        if (c1751100vYn != null) {
            c1751100vYn.LIZ(this.audioCallBack);
        }
        C1719100ujB c1719100ujB = this.audioTouchHelper;
        if (c1719100ujB != null) {
            C1751330vZA c1751330vZA = this.touchCallback;
            if (!c1719100ujB.LIZ.contains(c1751330vZA)) {
                c1719100ujB.LIZ.add(c1751330vZA);
            }
        }
        C1746440vRH c1746440vRHLJ = C1746440vRH.LJ();
        VoiceAndTextState mState = getMState();
        if (mState != null) {
            msg = mState.getMsg();
        } else {
            msg = null;
        }
        c1746440vRHLJ.LJI(msg);
    }

    public final void scrollToBottomIfNeed() {
        ListLogicApi listLogicApi;
        Long lValueOf;
        Long lValueOf2;
        ListLogicApi listLogicApi2;
        Message msg;
        if (IMExperienceOpt.LIZ(3) && (listLogicApi = this.listLogicApi) != null && listLogicApi.getInBottom()) {
            ListLogicApi listLogicApi3 = this.listLogicApi;
            if (listLogicApi3 != null) {
                lValueOf = Long.valueOf(listLogicApi3.realGetLastInBottomOrderIndex());
            } else {
                lValueOf = null;
            }
            VoiceAndTextState mState = getMState();
            if (mState != null && (msg = mState.getMsg()) != null) {
                lValueOf2 = Long.valueOf(msg.getOrderIndex());
            } else {
                lValueOf2 = null;
            }
            if (Intrinsics.areEqual(lValueOf, lValueOf2) && (listLogicApi2 = this.listLogicApi) != null) {
                listLogicApi2.scrollToBottom("voice_to_text", true, null, -1);
            }
        }
    }

    private final float getTargetWidthWithoutText() {
        boolean zAreEqual;
        VoiceAndTextState mState = getMState();
        if (mState != null) {
            zAreEqual = Intrinsics.areEqual(mState.getShowMsgBubble(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        float fIntValue = 0.0f;
        VoiceWaveProgress voiceWaveProgress = null;
        if (zAreEqual && enableRenderBubble()) {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            float fLIZIZ = DuxUnitExtensionKt.LIZIZ(context, 49.0f);
            VoiceWaveProgress voiceWaveProgress2 = this.voiceWaveView;
            if (voiceWaveProgress2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceWaveView");
            } else {
                voiceWaveProgress = voiceWaveProgress2;
            }
            float fM896getWaveWidth = fLIZIZ + voiceWaveProgress.m896getWaveWidth() + measureVoiceTimeText();
            Integer num = this.maxWidth;
            if (num != null) {
                fIntValue = num.intValue();
            }
            return Math.min(fM896getWaveWidth, fIntValue);
        }
        Context context2 = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        float fLIZIZ2 = DuxUnitExtensionKt.LIZIZ(context2, 73.0f);
        VoiceWaveProgress voiceWaveProgress3 = this.voiceWaveView;
        if (voiceWaveProgress3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceWaveView");
        } else {
            voiceWaveProgress = voiceWaveProgress3;
        }
        float fM896getWaveWidth2 = fLIZIZ2 + voiceWaveProgress.m896getWaveWidth() + measureVoiceTimeText();
        Integer num2 = this.maxWidth;
        if (num2 != null) {
            fIntValue = num2.intValue();
        }
        return Math.min(fM896getWaveWidth2, fIntValue);
    }

    private final void updateContentLayout() {
        String uuid;
        Number numberValueOf;
        float fFloatValue;
        Message msg;
        C1751100vYn c1751100vYn = this.audioHelper;
        Pair<Float, Float> pairLIZLLL = null;
        if (c1751100vYn != null) {
            VoiceAndTextState mState = getMState();
            if (mState != null && (msg = mState.getMsg()) != null) {
                uuid = msg.getUuid();
            } else {
                uuid = null;
            }
            AudioTextStatus audioTextStatusLJFF = c1751100vYn.LJFF(uuid);
            if (audioTextStatusLJFF != null) {
                int i = C1751020vYf.LIZ[audioTextStatusLJFF.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        changeContentLayout((int) this.withOutTextWidth, (int) (this.withOutTextHeight + this.loadingHeight));
                        return;
                    }
                } else {
                    C20556115Oy c20556115Oy = this.voiceTextContentViewStub;
                    if (c20556115Oy != null && (pairLIZLLL = c20556115Oy.LIZLLL()) != null) {
                        numberValueOf = Float.valueOf(pairLIZLLL.getFirst().floatValue());
                    } else {
                        numberValueOf = 0;
                    }
                    int iMax = Math.max(numberValueOf.intValue(), (int) this.withOutTextWidth);
                    if (pairLIZLLL != null) {
                        fFloatValue = pairLIZLLL.getSecond().floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    changeContentLayout(iMax, ((int) Math.max(fFloatValue, this.loadingHeight)) + ((int) this.withOutTextHeight));
                    return;
                }
            }
        }
        changeContentLayout((int) this.withOutTextWidth, (int) this.withOutTextHeight);
    }

    private final void updateItemViewLayoutParams() {
        Message msg;
        AudioContent content;
        float fIntValue;
        VoiceAndTextState mState;
        Boolean boolIsSelf;
        AudioContent content2;
        LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
        VoiceAndTextState mState2 = getMState();
        VoiceWaveProgress voiceWaveProgress = null;
        if (mState2 != null) {
            msg = mState2.getMsg();
        } else {
            msg = null;
        }
        Integer numLJI = ChatBubbleHelper.LJI(msg);
        if (numLJI != null && enableRenderBubble()) {
            DuxTextView duxTextView = this.voiceTimeView;
            if (duxTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceTimeView");
                duxTextView = null;
            }
            duxTextView.setTextColor(numLJI.intValue());
            VoiceAndTextState mState3 = getMState();
            if (mState3 != null) {
                content = mState3.getContent();
            } else {
                content = null;
            }
            if (content != null && (mState = getMState()) != null && (boolIsSelf = mState.isSelf()) != null) {
                boolean zBooleanValue = boolIsSelf.booleanValue();
                VoiceWaveProgress voiceWaveProgress2 = this.voiceWaveView;
                if (voiceWaveProgress2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("voiceWaveView");
                    voiceWaveProgress2 = null;
                }
                VoiceAndTextState mState4 = getMState();
                if (mState4 != null) {
                    content2 = mState4.getContent();
                } else {
                    content2 = null;
                }
                voiceWaveProgress2.LIZ(content2, zBooleanValue, numLJI);
            }
            updateVoiceTextLayout();
            Drawable voiceIcon = getVoiceIcon(true, numLJI);
            ImImageView imImageView = this.voiceIconView;
            if (imImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceIconView");
                imImageView = null;
            }
            imImageView.setImageDrawable(voiceIcon);
            ImImageView imImageView2 = this.voiceIconView;
            if (imImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceIconView");
                imImageView2 = null;
            }
            IMViewExtKt.LIZJ(imImageView2, 0);
            IMViewExtKt.setTopMargin(imImageView2, 0);
            IMViewExtKt.setBottomMargin(imImageView2, 0);
            ConstraintLayout constraintLayout = this.voiceContainerView;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceContainerView");
                constraintLayout = null;
            }
            float f = 32;
            IMExtKt.setHeight(constraintLayout, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            VoiceWaveProgress voiceWaveProgress3 = this.voiceWaveView;
            if (voiceWaveProgress3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceWaveView");
                voiceWaveProgress3 = null;
            }
            IMExtKt.setHeight(voiceWaveProgress3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            DuxTextView duxTextView2 = this.voiceTimeView;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceTimeView");
                duxTextView2 = null;
            }
            duxTextView2.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            duxTextView2.requestLayout();
            IMViewExtKt.LJIIIIZZ(duxTextView2, 0);
            this.withOutTextHeight = ZoomUtils.LJI(getMHolderContext().getContext(), 32);
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            float fLIZIZ = DuxUnitExtensionKt.LIZIZ(context, 49.0f);
            VoiceWaveProgress voiceWaveProgress4 = this.voiceWaveView;
            if (voiceWaveProgress4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceWaveView");
            } else {
                voiceWaveProgress = voiceWaveProgress4;
            }
            float fM896getWaveWidth = fLIZIZ + voiceWaveProgress.m896getWaveWidth() + measureVoiceTimeText();
            Integer num = this.maxWidth;
            if (num != null) {
                fIntValue = num.intValue();
            } else {
                fIntValue = 0.0f;
            }
            this.withOutTextWidth = Math.min(fM896getWaveWidth, fIntValue);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateVoiceTextLayout() {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextContentCellUI.updateVoiceTextLayout():void");
    }

    public final void resetViewLayoutParamslayout() {
        float fIntValue;
        ImImageView imImageView = this.voiceIconView;
        VoiceWaveProgress voiceWaveProgress = null;
        if (imImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceIconView");
            imImageView = null;
        }
        float f = 12;
        IMViewExtKt.LIZJ(imImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        float f2 = 14;
        IMViewExtKt.setTopMargin(imImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        IMViewExtKt.setBottomMargin(imImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        ConstraintLayout constraintLayout = this.voiceContainerView;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceContainerView");
            constraintLayout = null;
        }
        float f3 = 56;
        IMExtKt.setHeight(constraintLayout, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        C20556115Oy c20556115Oy = this.voiceTextContentViewStub;
        if (c20556115Oy != null) {
            IMViewExtKt.setTopMargin(c20556115Oy.getParentView(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        C20556115Oy c20556115Oy2 = this.voiceTextContentViewStub;
        if (c20556115Oy2 != null && ((Boolean) IMfixaudioEmoji2TextUISetting.LIZ.getValue()).booleanValue()) {
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            IMMsgTextView iMMsgTextView = c20556115Oy2.f;
            if (iMMsgTextView != null) {
                iMMsgTextView.LJ(iRoundToInt, 0, iRoundToInt, 0);
            }
        }
        DuxTextView duxTextView = this.voiceTimeView;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceTimeView");
            duxTextView = null;
        }
        IMViewExtKt.LJIIIIZZ(duxTextView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        VoiceWaveProgress voiceWaveProgress2 = this.voiceWaveView;
        if (voiceWaveProgress2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceWaveView");
            voiceWaveProgress2 = null;
        }
        IMExtKt.setHeight(voiceWaveProgress2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        DuxTextView duxTextView2 = this.voiceTimeView;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceTimeView");
            duxTextView2 = null;
        }
        duxTextView2.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        duxTextView2.requestLayout();
        this.withOutTextHeight = ZoomUtils.LJI(getMHolderContext().getContext(), 56);
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float fLIZIZ = DuxUnitExtensionKt.LIZIZ(context, 73.0f);
        VoiceWaveProgress voiceWaveProgress3 = this.voiceWaveView;
        if (voiceWaveProgress3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceWaveView");
        } else {
            voiceWaveProgress = voiceWaveProgress3;
        }
        float fM896getWaveWidth = fLIZIZ + voiceWaveProgress.m896getWaveWidth() + measureVoiceTimeText();
        Integer num = this.maxWidth;
        if (num != null) {
            fIntValue = num.intValue();
        } else {
            fIntValue = 0.0f;
        }
        this.withOutTextWidth = Math.min(fM896getWaveWidth, fIntValue);
    }

    public final boolean canTouchDrag(AudioPlayStatus audioPlayStatus) {
        if (audioPlayStatus != AudioPlayStatus.PLAY_PROGRESS && audioPlayStatus != AudioPlayStatus.PLAY_PAUSE) {
            return false;
        }
        return true;
    }

    private final boolean isDownStatus(AudioPlayStatus audioPlayStatus) {
        if (audioPlayStatus != AudioPlayStatus.DOWN_START && audioPlayStatus != AudioPlayStatus.DOWN_PROGRESS && audioPlayStatus != AudioPlayStatus.DOWN_COMPLETE && audioPlayStatus != AudioPlayStatus.DOWN_ERROR) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC575060MaD
    public void showPopView(View v) {
        Function1<View, Unit> textClickSelectAllListener;
        Intrinsics.checkNotNullParameter(v, "v");
        VoiceAndTextState mState = getMState();
        if (mState != null && (textClickSelectAllListener = mState.getTextClickSelectAllListener()) != null) {
            textClickSelectAllListener.invoke(v);
        }
    }

    private final void startAudioToLoadingAnimation(final float f) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.removeAllUpdateListeners();
            InterpolatorC827910WTa interpolatorC827910WTa = C0MYU.LIZ;
            valueAnimatorOfFloat.setInterpolator(C0MYU.LIZ);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS6S0100001_34(this, f, 2));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0vYg
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    animation.end();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Function1<Boolean, Unit> notifyVisibleCallback;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    VoiceAndTextContentCellUI voiceAndTextContentCellUI = this.a;
                    C20556115Oy c20556115Oy = voiceAndTextContentCellUI.voiceTextContentViewStub;
                    if (c20556115Oy != null) {
                        c20556115Oy.LJI(voiceAndTextContentCellUI.loadingHeight);
                    }
                    VoiceAndTextState mState = this.a.getMState();
                    if (mState != null && (notifyVisibleCallback = mState.getNotifyVisibleCallback()) != null) {
                        notifyVisibleCallback.invoke(Boolean.TRUE);
                    }
                    this.a.isTextLoading = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Function1<Boolean, Unit> notifyVisibleCallback;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    VoiceAndTextContentCellUI voiceAndTextContentCellUI = this.a;
                    boolean z = false;
                    voiceAndTextContentCellUI.isTextLoading = false;
                    AudioTextStatus audioTextStatus = voiceAndTextContentCellUI.curTextStatus;
                    if (audioTextStatus == AudioTextStatus.TEXT_COMPLETE) {
                        voiceAndTextContentCellUI.startAudioToTextAnimation(true);
                    } else if (audioTextStatus == AudioTextStatus.TEXT_ERROR || audioTextStatus == AudioTextStatus.TEXT_ERROR_TOAST) {
                        voiceAndTextContentCellUI.changeContentLayout((int) f, (int) voiceAndTextContentCellUI.withOutTextHeight);
                        VoiceAndTextContentCellUI voiceAndTextContentCellUI2 = this.a;
                        C20556115Oy c20556115Oy = voiceAndTextContentCellUI2.voiceTextContentViewStub;
                        if (c20556115Oy != null) {
                            if (voiceAndTextContentCellUI2.curTextStatus == AudioTextStatus.TEXT_ERROR_TOAST) {
                                z = true;
                            }
                            c20556115Oy.LJFF(z);
                        }
                        VoiceAndTextState mState = this.a.getMState();
                        if (mState != null && (notifyVisibleCallback = mState.getNotifyVisibleCallback()) != null) {
                            notifyVisibleCallback.invoke(Boolean.FALSE);
                        }
                    }
                    this.a.scrollToBottomIfNeed();
                }
            });
            InterpolatorC827910WTa interpolatorC827910WTa2 = C0MYU.LIZ;
            valueAnimatorOfFloat.setDuration(100L);
            valueAnimatorOfFloat.start();
        }
    }

    public final void startAudioToTextAnimation(final boolean z) {
        Function1<Boolean, Unit> notifyVisibleCallback;
        C20556115Oy c20556115Oy;
        if (!IMExperienceOpt.LIZ(3) && (c20556115Oy = this.voiceTextContentViewStub) != null) {
            c20556115Oy.LJ();
        }
        VoiceAndTextState mState = getMState();
        if (mState != null && (notifyVisibleCallback = mState.getNotifyVisibleCallback()) != null) {
            notifyVisibleCallback.invoke(Boolean.TRUE);
        }
        TimonTransmit.android_view_View_post(getMMyView(), new Runnable() { // from class: X.0vZM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.doAudioToTextAnimation(z);
            }
        });
    }

    private final String getDurationString(Float f) {
        long j;
        AudioContent content;
        if (f != null && !Intrinsics.areEqual(f, 0.0f)) {
            VoiceAndTextState mState = getMState();
            if (mState != null && (content = mState.getContent()) != null) {
                j = content.duration;
            } else {
                j = 0;
            }
            float fFloatValue = j * f.floatValue();
            if (((Boolean) ABIMVoiceLengthOptSetting.LIZ.getValue()).booleanValue() && fFloatValue > 0.0f && fFloatValue < 1000.0f) {
                fFloatValue = 1000.0f;
            }
            int i = (int) (fFloatValue / 1000);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            int i2 = GeneralNewVoiceViewHolder.s5;
            sb.append("\"");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('0');
        int i3 = GeneralNewVoiceViewHolder.s5;
        sb2.append("\"");
        return StringBuilderCache.release(sb2);
    }

    public final void bindPlayProgress(float f) {
        Integer textColor;
        Message msg;
        VoiceWaveProgress voiceWaveProgress = this.voiceWaveView;
        DuxTextView duxTextView = null;
        if (voiceWaveProgress == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceWaveView");
            voiceWaveProgress = null;
        }
        voiceWaveProgress.setPlayProgress(f);
        VoiceAndTextState mState = getMState();
        if (mState != null && (textColor = mState.getTextColor()) != null) {
            int iIntValue = textColor.intValue();
            VoiceAndTextState mState2 = getMState();
            if (mState2 != null && Intrinsics.areEqual(mState2.getShowMsgBubble(), Boolean.TRUE) && enableRenderBubble()) {
                LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
                VoiceAndTextState mState3 = getMState();
                if (mState3 != null) {
                    msg = mState3.getMsg();
                } else {
                    msg = null;
                }
                Integer numLJI = ChatBubbleHelper.LJI(msg);
                if (numLJI != null) {
                    iIntValue = numLJI.intValue();
                }
            }
            DuxTextView duxTextView2 = this.voiceTimeView;
            if (duxTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceTimeView");
                duxTextView2 = null;
            }
            duxTextView2.setTextColor(iIntValue);
        }
        DuxTextView duxTextView3 = this.voiceTimeView;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceTimeView");
        } else {
            duxTextView = duxTextView3;
        }
        duxTextView.setText(getDurationString(Float.valueOf(f)));
    }

    public final void doAudioToTextAnimation(boolean z) {
        Pair<Float, Float> pairLIZLLL;
        C20556115Oy c20556115Oy;
        if (IMExperienceOpt.LIZ(3) && (c20556115Oy = this.voiceTextContentViewStub) != null) {
            c20556115Oy.LJ();
        }
        C20556115Oy c20556115Oy2 = this.voiceTextContentViewStub;
        if (c20556115Oy2 != null && (pairLIZLLL = c20556115Oy2.LIZLLL()) != null) {
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            floatRef.element = this.withOutTextWidth;
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            float f = this.withOutTextHeight;
            floatRef2.element = f;
            if (z) {
                floatRef2.element = f + this.loadingHeight;
            }
            final float fFloatValue = pairLIZLLL.getFirst().floatValue();
            final float fFloatValue2 = pairLIZLLL.getSecond().floatValue() + this.withOutTextHeight;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.removeAllUpdateListeners();
            InterpolatorC827910WTa interpolatorC827910WTa = C0MYU.LIZ;
            valueAnimatorOfFloat.setInterpolator(interpolatorC827910WTa);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS218S0100000_34(this, 7));
            valueAnimatorOfFloat.removeAllListeners();
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0vZG
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    animation.end();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.scrollToBottomIfNeed();
                }
            });
            valueAnimatorOfFloat.setDuration(220L);
            if (fFloatValue <= floatRef.element && fFloatValue2 <= floatRef2.element) {
                valueAnimatorOfFloat.start();
                return;
            }
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.removeAllUpdateListeners();
            valueAnimatorOfFloat2.setInterpolator(interpolatorC827910WTa);
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0MlI
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    int i;
                    int i2;
                    Rect paddingInfo;
                    int iIntValue;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue3 = ((Float) animatedValue).floatValue();
                    float f2 = fFloatValue;
                    float f3 = floatRef.element;
                    if (f2 <= f3) {
                        i = (int) f3;
                    } else {
                        i = (int) (((f2 - f3) * fFloatValue3) + f3);
                    }
                    float f4 = fFloatValue2;
                    float f5 = floatRef2.element;
                    if (f4 <= f5) {
                        i2 = (int) f5;
                    } else {
                        i2 = (int) (((f4 - f5) * fFloatValue3) + f5);
                    }
                    VoiceContainerUI voiceContainerUI = (VoiceContainerUI) this.getMHolderContext().LJFF(VoiceContainerUI.class);
                    Pair<Integer, Integer> contentLayout = null;
                    if (voiceContainerUI != null) {
                        paddingInfo = voiceContainerUI.getPaddingInfo();
                    } else {
                        paddingInfo = null;
                    }
                    VoiceContainerUI voiceContainerUI2 = (VoiceContainerUI) this.getMHolderContext().LJFF(VoiceContainerUI.class);
                    if (voiceContainerUI2 != null) {
                        contentLayout = voiceContainerUI2.getContentLayout();
                    }
                    int iIntValue2 = 0;
                    if (contentLayout != null) {
                        iIntValue = contentLayout.getSecond().intValue();
                        iIntValue2 = contentLayout.getFirst().intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (paddingInfo != null) {
                        iIntValue = (iIntValue - paddingInfo.top) - paddingInfo.bottom;
                        iIntValue2 = (iIntValue2 - paddingInfo.left) - paddingInfo.right;
                    }
                    this.changeContentLayout(Math.max(i, iIntValue2), Math.max(i2, iIntValue));
                }
            });
            valueAnimatorOfFloat2.setDuration(220L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(valueAnimatorOfFloat2);
            animatorSet.play(valueAnimatorOfFloat).after(50L);
            animatorSet.start();
        }
    }

    public final void updateTextStatusWithNotify(AudioTextStatus audioTextStatus) {
        Function1<Boolean, Unit> notifyVisibleCallback;
        Function1<Boolean, Unit> notifyVisibleCallback2;
        int i = C1751020vYf.LIZ[audioTextStatus.ordinal()];
        boolean z = false;
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4) {
                    if (this.curTextStatus == AudioTextStatus.TEXT_START) {
                        if (!this.isTextLoading) {
                            changeContentLayout((int) this.withOutTextWidth, (int) this.withOutTextHeight);
                            C20556115Oy c20556115Oy = this.voiceTextContentViewStub;
                            if (c20556115Oy != null) {
                                if (audioTextStatus == AudioTextStatus.TEXT_ERROR_TOAST) {
                                    z = true;
                                }
                                c20556115Oy.LJFF(z);
                            }
                            VoiceAndTextState mState = getMState();
                            if (mState != null && (notifyVisibleCallback2 = mState.getNotifyVisibleCallback()) != null) {
                                notifyVisibleCallback2.invoke(Boolean.FALSE);
                            }
                        }
                    } else {
                        changeContentLayout((int) this.withOutTextWidth, (int) this.withOutTextHeight);
                        C20556115Oy c20556115Oy2 = this.voiceTextContentViewStub;
                        if (c20556115Oy2 != null) {
                            if (audioTextStatus == AudioTextStatus.TEXT_ERROR_TOAST) {
                                z = true;
                            }
                            c20556115Oy2.LJFF(z);
                        }
                        VoiceAndTextState mState2 = getMState();
                        if (mState2 != null && (notifyVisibleCallback = mState2.getNotifyVisibleCallback()) != null) {
                            notifyVisibleCallback.invoke(Boolean.FALSE);
                        }
                    }
                }
            } else {
                startAudioToLoadingAnimation(this.withOutTextWidth);
            }
        } else if (this.curTextStatus == AudioTextStatus.TEXT_START) {
            if (!this.isTextLoading) {
                startAudioToTextAnimation(true);
            }
        } else {
            startAudioToTextAnimation(false);
        }
        this.curTextStatus = audioTextStatus;
    }

    public final void clickAudioMessage(String str) {
        Message msg;
        AudioContent audioContent;
        Message msg2;
        AudioContent audioContent2;
        Message msg3;
        Message msg4;
        float fFloatValue;
        AudioContent audioContent3;
        Message msg5;
        Message msg6;
        boolean z;
        Message msg7;
        CellInteract cellInteractLIZ;
        VoiceToTextCellLogic voiceToTextCellLogic;
        if (blockAudioPlay()) {
            return;
        }
        C1751100vYn c1751100vYn = this.audioHelper;
        if (c1751100vYn != null) {
            c1751100vYn.LIZLLL.LJII = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clickAudioMessage ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        VoiceAndTextState mState = getMState();
        Object contentObj = null;
        if (mState != null && mState.getMsg() != null) {
            VoiceAndTextState mState2 = getMState();
            if (mState2 != null) {
                msg = mState2.getMsg();
            } else {
                msg = null;
            }
            EventBusWrapper.post(new C1707580uQb(msg, "chat", null));
            EventBusWrapper.post(new C962140b2H());
            InterfaceC581950MlK mHolderContext = getMHolderContext();
            if (mHolderContext != null && (cellInteractLIZ = mHolderContext.LIZ()) != null && (voiceToTextCellLogic = (VoiceToTextCellLogic) cellInteractLIZ.LJIJI(VoiceToTextCellLogic.class)) != null) {
                voiceToTextCellLogic.hideToTextButton(true);
            }
            C1751100vYn c1751100vYn2 = this.audioHelper;
            if (c1751100vYn2 != null) {
                VoiceAndTextState mState3 = getMState();
                if (mState3 != null && (msg7 = mState3.getMsg()) != null && C1746570vRU.LIZLLL(msg7)) {
                    z = true;
                } else {
                    z = false;
                }
                c1751100vYn2.LJIILIIL.LJI = z;
            }
            int i = C1751020vYf.LIZIZ[this.curPlayStatus.ordinal()];
            String str2 = "audio";
            if (i != 6 && i != 7) {
                if (i != 8) {
                    C1730830v26.LIZ();
                    C1751100vYn c1751100vYn3 = this.audioHelper;
                    if (c1751100vYn3 != null) {
                        VoiceAndTextState mState4 = getMState();
                        if (mState4 != null) {
                            msg6 = mState4.getMsg();
                        } else {
                            msg6 = null;
                        }
                        c1751100vYn3.LJIJJ(msg6, str);
                    }
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("event_type", "play");
                    VoiceAndTextState mState5 = getMState();
                    if (mState5 != null && (msg5 = mState5.getMsg()) != null) {
                        contentObj = msg5.getContentObj();
                    }
                    if ((contentObj instanceof AudioContent) && (audioContent3 = (AudioContent) contentObj) != null && audioContent3.isAINewVoice()) {
                        c1849320y7D.LJIL(1, "is_ai");
                        String str3 = audioContent3.audioContentType;
                        if (str3 != null) {
                            str2 = str3;
                        }
                        c1849320y7D.LJJIFFI("ai_message_type", str2);
                    }
                    C1866710yZG.LJFF("audio_message_play", c1849320y7D.builder());
                    return;
                }
                C1751100vYn c1751100vYn4 = this.audioHelper;
                if (c1751100vYn4 != null) {
                    VoiceAndTextState mState6 = getMState();
                    if (mState6 != null) {
                        msg4 = mState6.getMsg();
                    } else {
                        msg4 = null;
                    }
                    VoiceWaveProgress voiceWaveProgress = this.voiceWaveView;
                    if (voiceWaveProgress == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("voiceWaveView");
                        voiceWaveProgress = null;
                    }
                    Float playProgress = voiceWaveProgress.getPlayProgress();
                    if (playProgress != null) {
                        fFloatValue = playProgress.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    c1751100vYn4.LJIIZILJ(msg4, fFloatValue);
                }
                C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D2.LJJIFFI("event_type", "resume");
                VoiceAndTextState mState7 = getMState();
                if (mState7 != null && (msg3 = mState7.getMsg()) != null) {
                    contentObj = msg3.getContentObj();
                }
                if ((contentObj instanceof AudioContent) && (audioContent2 = (AudioContent) contentObj) != null && audioContent2.isAINewVoice()) {
                    c1849320y7D2.LJIL(1, "is_ai");
                    String str4 = audioContent2.audioContentType;
                    if (str4 != null) {
                        str2 = str4;
                    }
                    c1849320y7D2.LJJIFFI("ai_message_type", str2);
                }
                C1866710yZG.LJFF("audio_message_play", c1849320y7D2.builder());
                return;
            }
            C1751100vYn c1751100vYn5 = this.audioHelper;
            if (c1751100vYn5 != null) {
                c1751100vYn5.LJIILL();
            }
            C1849320y7D c1849320y7D3 = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D3.LJJIFFI("event_type", "pause");
            VoiceAndTextState mState8 = getMState();
            if (mState8 != null && (msg2 = mState8.getMsg()) != null) {
                contentObj = msg2.getContentObj();
            }
            if ((contentObj instanceof AudioContent) && (audioContent = (AudioContent) contentObj) != null && audioContent.isAINewVoice()) {
                c1849320y7D3.LJIL(1, "is_ai");
                String str5 = audioContent.audioContentType;
                if (str5 != null) {
                    str2 = str5;
                }
                c1849320y7D3.LJJIFFI("ai_message_type", str2);
            }
            C1866710yZG.LJFF("audio_message_play", c1849320y7D3.builder());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._40i_res_0x7f0ac8d5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.voiceIconView = (ImImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._40g_res_0x7f0ac8d3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.voiceLoadingView = (CircleProgressTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._401_res_0x7f0ac8e8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.voiceWaveView = (VoiceWaveProgress) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id._40p_res_0x7f0ac8dc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.voiceTimeView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.sjq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.voiceContainerView = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._40n_res_0x7f0ac8da);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ViewStub viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        int iLJII = getMHolderContext().LJII();
        if (iLJII != 1) {
            if (iLJII != 2) {
                if (iLJII != 3) {
                    i = R.id.c_b_res_0x7f0a1945;
                } else {
                    i = R.id.hng;
                }
            } else {
                i = R.id.sjl;
            }
        } else {
            i = R.id.qd7;
        }
        this.voiceTextContentViewStub = new C20556115Oy(viewStub, this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, i));
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.maxWidth = Integer.valueOf(C1743720vMt.LIZ(0, context, false));
        this.loadingHeight = ZoomUtils.LJI(getMHolderContext().getContext(), 45);
        this.withOutTextHeight = ZoomUtils.LJI(getMHolderContext().getContext(), 56);
        if (ABIMExperienceOptPart1.LIZ()) {
            this.withOutTextHeight = ZoomUtils.LJI(getMHolderContext().getContext(), 48);
            ImImageView imImageView = this.voiceIconView;
            ViewGroup.LayoutParams layoutParams = null;
            if (imImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceIconView");
                imImageView = null;
            }
            ViewGroup.LayoutParams layoutParams2 = imImageView.getLayoutParams();
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams4.topMargin = ZoomUtils.LJI(getMHolderContext().getContext(), 10);
                marginLayoutParams4.bottomMargin = ZoomUtils.LJI(getMHolderContext().getContext(), 10);
                marginLayoutParams4.leftMargin = ZoomUtils.LJI(getMHolderContext().getContext(), 12);
                ImImageView imImageView2 = this.voiceIconView;
                if (imImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("voiceIconView");
                    imImageView2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imImageView2, marginLayoutParams4);
            }
            VoiceWaveProgress voiceWaveProgress = this.voiceWaveView;
            if (voiceWaveProgress == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceWaveView");
                voiceWaveProgress = null;
            }
            ViewGroup.LayoutParams layoutParams3 = voiceWaveProgress.getLayoutParams();
            if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginLayoutParams3.height = ZoomUtils.LJI(getMHolderContext().getContext(), 48);
                VoiceWaveProgress voiceWaveProgress2 = this.voiceWaveView;
                if (voiceWaveProgress2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("voiceWaveView");
                    voiceWaveProgress2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(voiceWaveProgress2, marginLayoutParams3);
            }
            DuxTextView duxTextView = this.voiceTimeView;
            if (duxTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceTimeView");
                duxTextView = null;
            }
            ViewGroup.LayoutParams layoutParams4 = duxTextView.getLayoutParams();
            if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                marginLayoutParams2.height = ZoomUtils.LJI(getMHolderContext().getContext(), 48);
                DuxTextView duxTextView2 = this.voiceTimeView;
                if (duxTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("voiceTimeView");
                    duxTextView2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, marginLayoutParams2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._40n_res_0x7f0ac8da);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.getLayoutParams();
            }
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = ZoomUtils.LJI(getMHolderContext().getContext(), 48);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, marginLayoutParams);
            }
        }
    }

    private final Drawable getVoiceIcon(boolean z, Integer num) {
        int i;
        if (num != null && enableRenderBubble()) {
            if (z) {
                i = R.drawable.im_new_play_icon_svg;
            } else {
                i = R.drawable.im_new_stop_icon_svg;
            }
            VectorDrawableCompat vectorDrawableCompatCreate = VectorDrawableCompat.create(getItemView().getContext().getResources(), i, getItemView().getContext().getTheme());
            if (vectorDrawableCompatCreate != null) {
                vectorDrawableCompatCreate.setTint(num.intValue());
            }
            return vectorDrawableCompatCreate;
        }
        return null;
    }

    public final void changeContentLayout(int i, int i2) {
        ConstraintLayout constraintLayout = this.voiceContainerView;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceContainerView");
            constraintLayout = null;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
            layoutParams.height = i2;
        }
        ConstraintLayout constraintLayout3 = this.voiceContainerView;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceContainerView");
        } else {
            constraintLayout2 = constraintLayout3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams);
        updateVoiceTextLayout();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1721, itemView, false, -1);
        Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewLIZIZ;
        this.rootView = linearLayout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return linearLayout;
    }

    private final Integer getLineOrTextColor(boolean z, VoiceAndTextState voiceAndTextState) {
        boolean zAreEqual;
        Integer lineColor;
        Integer textColor;
        Message msg;
        VoiceAndTextState mState = getMState();
        if (mState != null) {
            zAreEqual = Intrinsics.areEqual(mState.getShowMsgBubble(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        Message msg2 = null;
        if (zAreEqual && enableRenderBubble()) {
            LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
            VoiceAndTextState mState2 = getMState();
            if (mState2 != null) {
                msg = mState2.getMsg();
            } else {
                msg = null;
            }
            lineColor = ChatBubbleHelper.LJI(msg);
            if (lineColor == null) {
                lineColor = voiceAndTextState.getLineColor();
            }
        } else {
            lineColor = voiceAndTextState.getLineColor();
        }
        VoiceAndTextState mState3 = getMState();
        if (mState3 != null && Intrinsics.areEqual(mState3.getShowMsgBubble(), Boolean.TRUE) && enableRenderBubble()) {
            LruCache<Long, C1748140vU1> lruCache2 = ChatBubbleHelper.LIZ;
            VoiceAndTextState mState4 = getMState();
            if (mState4 != null) {
                msg2 = mState4.getMsg();
            }
            textColor = ChatBubbleHelper.LJI(msg2);
            if (textColor == null) {
                textColor = voiceAndTextState.getTextColor();
            }
        } else {
            textColor = voiceAndTextState.getTextColor();
        }
        if (!z) {
            return textColor;
        }
        return lineColor;
    }

    public final void updatePlayStatus(AudioPlayStatus audioPlayStatus, C1751290vZ6 c1751290vZ6) {
        String uuid;
        Integer playIcon;
        C1719100ujB c1719100ujB;
        Integer playIcon2;
        Integer pauseIcon;
        Integer playIcon3;
        Integer playIcon4;
        Message msg;
        AudioPlayStatus audioPlayStatus2 = this.curPlayStatus;
        String str = c1751290vZ6.LIZIZ;
        VoiceAndTextState mState = getMState();
        if (mState != null && (msg = mState.getMsg()) != null) {
            uuid = msg.getUuid();
        } else {
            uuid = null;
        }
        if (Intrinsics.areEqual(str, uuid)) {
            this.curPlayStatus = audioPlayStatus;
            float f = 0.0f;
            switch (C1751020vYf.LIZIZ[audioPlayStatus.ordinal()]) {
                case 1:
                    if (audioPlayStatus2 != AudioPlayStatus.DOWN_PROGRESS && audioPlayStatus2 != AudioPlayStatus.DOWN_COMPLETE) {
                        refreshPlayStatus(null, Double.valueOf(0.0d), 1.0f, null);
                        break;
                    }
                    break;
                case 2:
                    refreshPlayStatus(null, Double.valueOf(0.0d), 1.0f, null);
                    break;
                case 3:
                    if (c1751290vZ6.LJFF) {
                        refreshPlayStatus(null, Double.valueOf(100.0d), 1.0f, null);
                        break;
                    } else {
                        VoiceAndTextState mState2 = getMState();
                        if (mState2 != null) {
                            playIcon2 = mState2.getPlayIcon();
                        } else {
                            playIcon2 = null;
                        }
                        refreshPlayStatus(playIcon2, null, 1.0f, Boolean.TRUE);
                        break;
                    }
                case 4:
                case 5:
                case 6:
                case 7:
                    VoiceAndTextState mState3 = getMState();
                    if (mState3 != null) {
                        pauseIcon = mState3.getPauseIcon();
                    } else {
                        pauseIcon = null;
                    }
                    C1751420vZJ c1751420vZJ = c1751290vZ6.LJ;
                    if (c1751420vZJ != null) {
                        f = c1751420vZJ.LIZLLL;
                    }
                    refreshPlayStatus(pauseIcon, null, f, Boolean.FALSE);
                    break;
                case 8:
                    VoiceAndTextState mState4 = getMState();
                    if (mState4 != null) {
                        playIcon3 = mState4.getPlayIcon();
                    } else {
                        playIcon3 = null;
                    }
                    C1751420vZJ c1751420vZJ2 = c1751290vZ6.LJ;
                    if (c1751420vZJ2 != null) {
                        f = c1751420vZJ2.LIZLLL;
                    }
                    refreshPlayStatus(playIcon3, null, f, Boolean.TRUE);
                    if (ABIMAudioPlayAccessibilityFixSetting.LIZ()) {
                        View contentView = getMHolderContext().getContentView();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b55));
                        sb.append(' ');
                        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
                        C1435805cv.LIZIZ(contentView, StringBuilderCache.release(sb));
                        break;
                    }
                    break;
                case 9:
                case 10:
                case 11:
                case 12:
                    this.curPlayStatus = AudioPlayStatus.DEFAULT;
                    VoiceAndTextState mState5 = getMState();
                    if (mState5 != null) {
                        playIcon4 = mState5.getPlayIcon();
                    } else {
                        playIcon4 = null;
                    }
                    refreshPlayStatus(playIcon4, null, 1.0f, Boolean.TRUE);
                    break;
            }
        } else if (!isDownStatus(this.curPlayStatus)) {
            AudioPlayStatus audioPlayStatus3 = this.curPlayStatus;
            AudioPlayStatus audioPlayStatus4 = AudioPlayStatus.DEFAULT;
            if (audioPlayStatus3 != audioPlayStatus4) {
                this.curPlayStatus = audioPlayStatus4;
                VoiceAndTextState mState6 = getMState();
                if (mState6 != null) {
                    playIcon = mState6.getPlayIcon();
                } else {
                    playIcon = null;
                }
                refreshPlayStatus(playIcon, null, 1.0f, Boolean.TRUE);
            }
        }
        if (audioPlayStatus2 != this.curPlayStatus) {
            if ((canTouchDrag(audioPlayStatus2) || canTouchDrag(this.curPlayStatus)) && (c1719100ujB = this.audioTouchHelper) != null) {
                c1719100ujB.LIZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((VoiceAndTextState) c05i4, i, (List<? extends Object>) list);
    }

    public final void bindOptStatus(Integer num, Double d, Boolean bool) {
        Message msg;
        CircleProgressTextView circleProgressTextView = null;
        if (num != null) {
            modifyVoiceIconParams();
            ImImageView imImageView = this.voiceIconView;
            if (imImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceIconView");
                imImageView = null;
            }
            ViewExtensionKt.LJI(imImageView);
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                LruCache<Long, C1748140vU1> lruCache = ChatBubbleHelper.LIZ;
                VoiceAndTextState mState = getMState();
                if (mState != null) {
                    msg = mState.getMsg();
                } else {
                    msg = null;
                }
                Drawable voiceIcon = getVoiceIcon(zBooleanValue, ChatBubbleHelper.LJI(msg));
                if (voiceIcon != null) {
                    ImImageView imImageView2 = this.voiceIconView;
                    if (imImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("voiceIconView");
                        imImageView2 = null;
                    }
                    imImageView2.setImageDrawable(voiceIcon);
                } else {
                    ImImageView imImageView3 = this.voiceIconView;
                    if (imImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("voiceIconView");
                        imImageView3 = null;
                    }
                    imImageView3.setImageResource(num.intValue());
                }
            } else {
                ImImageView imImageView4 = this.voiceIconView;
                if (imImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("voiceIconView");
                    imImageView4 = null;
                }
                imImageView4.setImageResource(num.intValue());
            }
        } else {
            ImImageView imImageView5 = this.voiceIconView;
            if (imImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceIconView");
                imImageView5 = null;
            }
            C1707880uR5.LJ(imImageView5);
        }
        if (d != null) {
            CircleProgressTextView circleProgressTextView2 = this.voiceLoadingView;
            if (circleProgressTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceLoadingView");
                circleProgressTextView2 = null;
            }
            ViewExtensionKt.LJI(circleProgressTextView2);
            CircleProgressTextView circleProgressTextView3 = this.voiceLoadingView;
            if (circleProgressTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("voiceLoadingView");
            } else {
                circleProgressTextView = circleProgressTextView3;
            }
            circleProgressTextView.setProgress(d.doubleValue());
            return;
        }
        CircleProgressTextView circleProgressTextView4 = this.voiceLoadingView;
        if (circleProgressTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("voiceLoadingView");
        } else {
            circleProgressTextView = circleProgressTextView4;
        }
        ViewExtensionKt.LJFF(circleProgressTextView);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextState r10, int r11, java.util.List<? extends java.lang.Object> r12) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextContentCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice.VoiceAndTextState, int, java.util.List):void");
    }

    public final void refreshPlayStatus(Integer num, Double d, float f, Boolean bool) {
        long j;
        AudioContent content;
        CellInteract cellInteractLIZ;
        VoiceUnreadCellLogic voiceUnreadCellLogic;
        bindOptStatus(num, d, bool);
        bindPlayProgress(f);
        if (this.enableUpdateAudioMsg && (cellInteractLIZ = getMHolderContext().LIZ()) != null && (voiceUnreadCellLogic = (VoiceUnreadCellLogic) cellInteractLIZ.LJIJI(VoiceUnreadCellLogic.class)) != null) {
            voiceUnreadCellLogic.updateUnreadState();
        }
        if (ABIMAudioPlayAccessibilityFixSetting.LIZ()) {
            VoiceAndTextState mState = getMState();
            if (mState != null && (content = mState.getContent()) != null) {
                j = content.duration;
            } else {
                j = 0;
            }
            int i = (int) (j / 1000);
            View contentView = getMHolderContext().getContentView();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append(" 秒的语音消息,");
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
            C1435805cv.LIZIZ(contentView, StringBuilderCache.release(sb));
        }
    }
}
