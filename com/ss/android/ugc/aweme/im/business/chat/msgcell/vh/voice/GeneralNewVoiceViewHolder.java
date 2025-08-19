package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.voice;

import X.AbstractC1707130uPs;
import X.C0MYS;
import X.C0MYU;
import X.C0MZ8;
import X.C1435805cv;
import X.C1703080uJL;
import X.C1707580uQb;
import X.C1707880uR5;
import X.C1719100ujB;
import X.C1722340uoP;
import X.C1724700usD;
import X.C1730830v26;
import X.C1740710vI2;
import X.C1746440vRH;
import X.C1746570vRU;
import X.C1750970vYa;
import X.C1751010vYe;
import X.C1751100vYn;
import X.C1751110vYo;
import X.C1751250vZ2;
import X.C1751290vZ6;
import X.C1751320vZ9;
import X.C1751420vZJ;
import X.C1751460vZN;
import X.C1849320y7D;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C20556115Oy;
import X.C539450Kyy;
import X.C575070MaE;
import X.C577040MdP;
import X.C962140b2H;
import X.InterfaceC1076610e0u;
import X.InterfaceC1702130uHo;
import X.InterfaceC1702370uIC;
import X.InterfaceC1709500uTh;
import X.InterfaceC1709710uU2;
import X.InterfaceC1719110ujC;
import X.InterfaceC1751380vZF;
import X.InterfaceC575060MaD;
import Y.ACListenerS43S0100000_6;
import Y.AUListenerS198S0100000_13;
import Y.AUListenerS218S0100000_34;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioPlayAccessibilityFixSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMVoiceLengthOptSetting;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextViewKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.voice.GeneralNewVoiceViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.voice.VoiceWaveProgress;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioTextStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressTextView;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public abstract class GeneralNewVoiceViewHolder<T extends C577040MdP<? extends AudioContent>> extends BasicViewHolder<T> implements InterfaceC575060MaD {
    public static final /* synthetic */ int s5 = 0;
    public final RecyclerView M4;
    public ConstraintLayout N4;
    public ConstraintLayout O4;
    public ViewGroup P4;
    public ImageView Q4;
    public ImageView R4;
    public CircleProgressTextView S4;
    public VoiceWaveProgress T4;
    public DmtTextView U4;
    public C1751460vZN V4;
    public C1751250vZ2 W4;
    public C20556115Oy X4;
    public ExViewStub Y4;
    public final C1722340uoP Z4;
    public AudioPlayStatus a5;
    public AudioTextStatus b5;
    public float c5;
    public final float d5;
    public final float e5;
    public int f5;
    public boolean g5;
    public boolean h5;
    public final C1751100vYn i5;
    public final C1719100ujB j5;
    public int k5;
    public final int l5;
    public final int m5;
    public InterfaceC1709500uTh n5;
    public final Lazy o5;
    public final Lazy p5;
    public final C1750970vYa q5;
    public final C1751320vZ9 r5;

    @Override // X.InterfaceC575060MaD
    public final void dismissPopView() {
        g3().dismiss();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return !C539450Kyy.LIZJ(Z2());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        super.unbind();
        C20556115Oy c20556115Oy = this.X4;
        if (c20556115Oy != null) {
            c20556115Oy.l = null;
        }
    }

    public final void o4() {
        this.a5 = AudioPlayStatus.DEFAULT;
        p4(null, Integer.valueOf(x4()));
        q4(1.0f);
        t4();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1751100vYn c1751100vYn = this.i5;
        if (c1751100vYn != null) {
            c1751100vYn.LJIILLIIL(this.q5);
        }
        C1719100ujB c1719100ujB = this.j5;
        if (c1719100ujB != null) {
            C1751320vZ9 c1751320vZ9 = this.r5;
            if (c1719100ujB.LIZ.contains(c1751320vZ9)) {
                c1719100ujB.LIZ.remove(c1751320vZ9);
            }
        }
    }

    public final int x4() {
        C4();
        T t2 = this.v2;
        if (t2 != 0 && t2.LIZIZ()) {
            return R.drawable.im_audio_play_icon_sender_opt;
        }
        if (!C1865790yXm.LJIILJJIL()) {
            return R.drawable.im_audio_play_icon_opt;
        }
        return R.drawable.im_audio_play_icon_receive_black_opt;
    }

    public final void C4() {
        ViewGroup.LayoutParams layoutParams;
        ImageView imageView = this.R4;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (imageView != null) {
            layoutParams = imageView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginStart(this.l5);
            marginLayoutParams.topMargin = this.m5;
        }
        ImageView imageView2 = this.R4;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, marginLayoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1751100vYn c1751100vYn = this.i5;
        if (c1751100vYn != null) {
            c1751100vYn.LIZ(this.q5);
        }
        C1719100ujB c1719100ujB = this.j5;
        if (c1719100ujB != null) {
            C1751320vZ9 c1751320vZ9 = this.r5;
            if (!c1719100ujB.LIZ.contains(c1751320vZ9)) {
                c1719100ujB.LIZ.add(c1751320vZ9);
            }
        }
        C1746440vRH.LJ().LJI(Z2());
    }

    public final int y4() {
        T t2 = this.v2;
        if (t2 != 0 && t2.LIZIZ()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.ConstTextInverse);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextPrimary);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0vZN] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.N4 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content_layout);
        this.O4 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4zt_res_0x7f0ac8b8);
        this.P4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pr6);
        this.Q4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4zs_res_0x7f0ac8b7);
        this.R4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._40i_res_0x7f0ac8d5);
        this.S4 = (CircleProgressTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._40g_res_0x7f0ac8d3);
        this.T4 = (VoiceWaveProgress) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._401_res_0x7f0ac8e8);
        this.U4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._40p_res_0x7f0ac8dc);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._40n_res_0x7f0ac8da);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        C20556115Oy c20556115Oy = new C20556115Oy((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, this.y);
        this.X4 = c20556115Oy;
        this.Y4 = c20556115Oy;
        final ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._40w_res_0x7f0ac8e3);
        this.V4 = new ExViewStub(viewStub) { // from class: X.0vZN
            @Override // com.ss.android.ugc.exview.ExViewStub
            public final void init(View parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
            }

            @Override // com.ss.android.ugc.exview.ExViewStub
            public final int layoutDesc() {
                return R.layout.__res_0x7f0d1cfa;
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._40t_res_0x7f0ac8e0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.W4 = new C1751250vZ2((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        C1703080uJL c1703080uJL = new C1703080uJL();
        if (this.x != null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            c1703080uJL.LIZJ(itemView);
        }
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS43S0100000_6(this, 498));
            this.V1.LJIIL(this.x);
            VoiceWaveProgress voiceWaveProgress = this.T4;
            if (voiceWaveProgress != null) {
                voiceWaveProgress.setListener(new InterfaceC1076610e0u(this) { // from class: X.0vYd
                    public final /* synthetic */ GeneralNewVoiceViewHolder<C577040MdP<? extends AudioContent>> LIZ;

                    @Override // X.InterfaceC1076610e0u
                    public final boolean LJII() {
                        GeneralNewVoiceViewHolder<C577040MdP<? extends AudioContent>> generalNewVoiceViewHolder = this.LIZ;
                        return generalNewVoiceViewHolder.r4(generalNewVoiceViewHolder.a5);
                    }

                    @Override // X.InterfaceC1076610e0u
                    public final void LIZ() {
                        GeneralNewVoiceViewHolder<C577040MdP<? extends AudioContent>> generalNewVoiceViewHolder = this.LIZ;
                        generalNewVoiceViewHolder.h5 = false;
                        generalNewVoiceViewHolder.a5 = AudioPlayStatus.PLAY_PAUSE;
                        generalNewVoiceViewHolder.p4(null, Integer.valueOf(generalNewVoiceViewHolder.x4()));
                    }

                    {
                        this.LIZ = this;
                    }

                    @Override // X.InterfaceC1076610e0u
                    public final void LJIIIIZZ(float f) {
                        GeneralNewVoiceViewHolder<C577040MdP<? extends AudioContent>> generalNewVoiceViewHolder = this.LIZ;
                        if (!generalNewVoiceViewHolder.h5) {
                            generalNewVoiceViewHolder.h5 = true;
                            C1751100vYn c1751100vYn = generalNewVoiceViewHolder.i5;
                            if (c1751100vYn != null) {
                                c1751100vYn.LJIILJJIL("dragProgress");
                            }
                        }
                        this.LIZ.q4(f);
                    }

                    @Override // X.InterfaceC1076610e0u
                    public final void LIZIZ(boolean z) {
                        GeneralNewVoiceViewHolder<C577040MdP<? extends AudioContent>> generalNewVoiceViewHolder = this.LIZ;
                        generalNewVoiceViewHolder.h5 = false;
                        if (z) {
                            View view = generalNewVoiceViewHolder.y;
                            if (view != null) {
                                generalNewVoiceViewHolder.e4(view);
                                return;
                            }
                            return;
                        }
                        generalNewVoiceViewHolder.u4("click");
                        Context context = this.LIZ.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C576790Md0.LJIIIZ(this.LIZ.Z2(), context);
                    }

                    @Override // X.InterfaceC1076610e0u
                    public final void LJIIJ(float f) {
                        GeneralNewVoiceViewHolder<C577040MdP<? extends AudioContent>> generalNewVoiceViewHolder = this.LIZ;
                        generalNewVoiceViewHolder.h5 = false;
                        generalNewVoiceViewHolder.q4(f);
                        if (f <= 0.0f) {
                            GeneralNewVoiceViewHolder<C577040MdP<? extends AudioContent>> generalNewVoiceViewHolder2 = this.LIZ;
                            C1751100vYn c1751100vYn = generalNewVoiceViewHolder2.i5;
                            if (c1751100vYn != null) {
                                c1751100vYn.LJIIZILJ(generalNewVoiceViewHolder2.Z2(), 0.0f);
                            }
                        } else if (f >= 1.0f) {
                            this.LIZ.o4();
                        } else {
                            GeneralNewVoiceViewHolder<C577040MdP<? extends AudioContent>> generalNewVoiceViewHolder3 = this.LIZ;
                            C1751100vYn c1751100vYn2 = generalNewVoiceViewHolder3.i5;
                            if (c1751100vYn2 != null) {
                                c1751100vYn2.LJIIZILJ(generalNewVoiceViewHolder3.Z2(), f);
                            }
                        }
                        C1866710yZG.onEventV3("audio_progress_bar_click");
                    }
                });
            }
        }
    }

    public final void t4() {
        boolean z;
        T t2;
        Message message;
        T t3 = this.v2;
        if (t3 != 0 && t3.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        View view = null;
        if (z || ((t2 = this.v2) != 0 && (message = t2.LIZ) != null && C1746570vRU.LIZLLL(message))) {
            C1751460vZN c1751460vZN = this.V4;
            if (c1751460vZN != null) {
                c1751460vZN.setVisibility(8);
            }
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                view = contentViewContainer.LIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.k5);
            sb.append(" 秒的语音消息,");
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
            C1435805cv.LIZIZ(view, StringBuilderCache.release(sb));
            return;
        }
        C1751460vZN c1751460vZN2 = this.V4;
        if (c1751460vZN2 != null) {
            c1751460vZN2.setVisibility(0);
        }
        ContentViewContainer contentViewContainer2 = this.x;
        if (contentViewContainer2 != null) {
            view = contentViewContainer2.LIZ;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("未播放过,");
        sb2.append(this.k5);
        sb2.append(" 秒的语音消息,");
        sb2.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(view, StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC576170Mc0
    public final boolean handleContentLongClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return e4(v);
    }

    public final boolean r4(AudioPlayStatus audioPlayStatus) {
        if (audioPlayStatus != AudioPlayStatus.PLAY_PROGRESS && audioPlayStatus != AudioPlayStatus.PLAY_PAUSE) {
            return false;
        }
        return true;
    }

    public final void E4(final boolean z) {
        C20556115Oy c20556115Oy = this.X4;
        if (c20556115Oy != null) {
            c20556115Oy.LJ();
        }
        TimonTransmit.android_view_View_post(this.itemView, new Runnable(this) { // from class: X.0vYb
            public CallbackRunnable _d_p;
            public final /* synthetic */ GeneralNewVoiceViewHolder<T> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Pair<Float, Float> pairLIZLLL;
                final GeneralNewVoiceViewHolder<T> generalNewVoiceViewHolder = this.a;
                boolean z2 = z;
                C20556115Oy c20556115Oy2 = generalNewVoiceViewHolder.X4;
                if (c20556115Oy2 != null && (pairLIZLLL = c20556115Oy2.LIZLLL()) != null) {
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    floatRef.element = generalNewVoiceViewHolder.c5;
                    final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                    float f = generalNewVoiceViewHolder.d5;
                    floatRef2.element = f;
                    if (z2) {
                        floatRef2.element = f + generalNewVoiceViewHolder.e5;
                    }
                    final float fFloatValue = pairLIZLLL.getFirst().floatValue();
                    final float fFloatValue2 = pairLIZLLL.getSecond().floatValue() + generalNewVoiceViewHolder.d5;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.removeAllUpdateListeners();
                    InterpolatorC827910WTa interpolatorC827910WTa = C0MYU.LIZ;
                    valueAnimatorOfFloat.setInterpolator(interpolatorC827910WTa);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS198S0100000_13(generalNewVoiceViewHolder, 14));
                    valueAnimatorOfFloat.removeAllListeners();
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0Bo1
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
                            RecyclerView.Adapter adapter = generalNewVoiceViewHolder.M4.getAdapter();
                            if (adapter != null) {
                                adapter.notifyItemChanged(generalNewVoiceViewHolder.getAdapterPosition());
                            }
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
                    valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0vYk
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator it) {
                            int i;
                            int i2;
                            int width;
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
                            ConstraintLayout constraintLayout = generalNewVoiceViewHolder.O4;
                            int height = 0;
                            if (constraintLayout != null) {
                                width = constraintLayout.getWidth();
                            } else {
                                width = 0;
                            }
                            int iMax = Math.max(i, width);
                            ConstraintLayout constraintLayout2 = generalNewVoiceViewHolder.O4;
                            if (constraintLayout2 != null) {
                                height = constraintLayout2.getHeight();
                            }
                            generalNewVoiceViewHolder.s4(iMax, Math.max(i2, height));
                        }
                    });
                    valueAnimatorOfFloat2.setDuration(220L);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.play(valueAnimatorOfFloat2);
                    animatorSet.play(valueAnimatorOfFloat).after(50L);
                    animatorSet.start();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void L3(ChatRoomState chatRoomState) {
        int i;
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        super.L3(chatRoomState);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.joo);
        if (chatRoomState == ChatRoomState.NORMAL) {
            i = 0;
        } else {
            i = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
    }

    public final void q4(float f) {
        VoiceWaveProgress voiceWaveProgress = this.T4;
        if (voiceWaveProgress != null) {
            voiceWaveProgress.setPlayProgress(f);
        }
        DmtTextView dmtTextView = this.U4;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(y4());
        }
        DmtTextView dmtTextView2 = this.U4;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(w4(Float.valueOf(f)));
        }
    }

    @Override // X.InterfaceC575060MaD
    public final void showPopView(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (K2()) {
            InterfaceC1702370uIC interfaceC1702370uICG3 = g3();
            InterfaceC1709500uTh interfaceC1709500uTh = this.n5;
            AbstractC1707130uPs hadesRoom = null;
            if (interfaceC1709500uTh == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textConfig");
                interfaceC1709500uTh = null;
            }
            Message messageZ2 = Z2();
            BaseContent baseContent = this.C1;
            InterfaceC1702130uHo interfaceC1702130uHo = this.H1;
            if (interfaceC1702130uHo != null) {
                hadesRoom = interfaceC1702130uHo.getHadesRoom();
            }
            interfaceC1702370uICG3.LIZLLL(v, interfaceC1709500uTh, messageZ2, baseContent, hadesRoom, null, null);
        }
    }

    public final void B4(boolean z) {
        Message message;
        if (z) {
            final C1751250vZ2 c1751250vZ2 = this.W4;
            if (c1751250vZ2 != null && c1751250vZ2.getVisibility() == 0) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.removeAllUpdateListeners();
                valueAnimatorOfFloat.setInterpolator(C0MYU.LIZ);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS218S0100000_34(c1751250vZ2, 9));
                valueAnimatorOfFloat.removeAllListeners();
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0vZE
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
                        c1751250vZ2.setVisibility(8);
                    }
                });
                valueAnimatorOfFloat.setDuration(200L);
                valueAnimatorOfFloat.start();
            }
        } else {
            C1751250vZ2 c1751250vZ22 = this.W4;
            if (c1751250vZ22 != null) {
                c1751250vZ22.setVisibility(8);
            }
        }
        C1751100vYn c1751100vYn = this.i5;
        if (c1751100vYn != null) {
            T t2 = this.v2;
            if (t2 != 0) {
                message = t2.LIZ;
            } else {
                message = null;
            }
            c1751100vYn.LJII(message);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void n4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        View view = this.v;
        if (view != null) {
            C1707880uR5.LIZLLL(view);
        }
        if (isWallpaperFinalSet()) {
            C0MZ8 c0mz8 = this.V1;
            ContentViewContainer contentViewContainer = this.x;
            c0mz8.getClass();
            C0MZ8.LJIILIIL(contentViewContainer);
            ConstraintLayout constraintLayout = this.N4;
            if (constraintLayout != null) {
                constraintLayout.setBackgroundResource(R.drawable.im_bg_msg_card_wallpaper_mask);
            }
            C1751250vZ2 c1751250vZ2 = this.W4;
            if (c1751250vZ2 != null) {
                c1751250vZ2.d = Integer.valueOf(R.drawable.im_bg_msg_card_wallpaper_mask_20);
                FrameLayout frameLayout = c1751250vZ2.a;
                if (frameLayout != null) {
                    frameLayout.setBackgroundResource(R.drawable.im_bg_msg_card_wallpaper_mask_20);
                    return;
                }
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout2 = this.N4;
        if (constraintLayout2 != null) {
            constraintLayout2.setBackgroundResource(0);
        }
        C1751250vZ2 c1751250vZ22 = this.W4;
        if (c1751250vZ22 == null) {
            return;
        }
        c1751250vZ22.d = 0;
        FrameLayout frameLayout2 = c1751250vZ22.a;
        if (frameLayout2 == null) {
            return;
        }
        frameLayout2.setBackgroundResource(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String w4(Float f) {
        long j;
        AudioContent audioContent;
        if (f != null && !Intrinsics.areEqual(f, 0.0f)) {
            T t2 = this.v2;
            if (t2 != 0 && (audioContent = (AudioContent) t2.LIZIZ) != null) {
                j = audioContent.duration;
            } else {
                j = 0;
            }
            float fFloatValue = j * f.floatValue();
            if (((Boolean) ABIMVoiceLengthOptSetting.LIZ.getValue()).booleanValue() && fFloatValue > 0.0f && fFloatValue < 1000.0f) {
                fFloatValue = 1000.0f;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append((int) (fFloatValue / 1000));
            sb.append("\"");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('0');
        sb2.append("\"");
        return StringBuilderCache.release(sb2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(msg, "msg");
        SessionInfo sessionInfo = this.n4;
        boolean z = false;
        if (sessionInfo instanceof GroupSessionInfo) {
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            if (GroupConfigsManager.LJJLIIIJJI((GroupSessionInfo) sessionInfo) && CommonExtKt.LJIILL(msg)) {
                z = true;
            }
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
        if (c0mysLIZ != null) {
            if (this.Z4 != null && msg.isSelf()) {
                if (!IMChatThemeEntranceSettings.LIZ() && (imageView = this.Q4) != null) {
                    imageView.setBackground(this.Z4);
                }
                C1751250vZ2 c1751250vZ2 = this.W4;
                if (c1751250vZ2 != null) {
                    C1722340uoP c1722340uoP = this.Z4;
                    Intrinsics.checkNotNull(c1722340uoP);
                    c1751250vZ2.e = c1722340uoP;
                    ImageView imageView2 = c1751250vZ2.c;
                    if (imageView2 != null) {
                        imageView2.setBackground(c1722340uoP);
                        return;
                    }
                    return;
                }
                return;
            }
            if (z) {
                ImageView imageView3 = this.Q4;
                if (imageView3 != null) {
                    imageView3.setBackgroundResource(c0mysLIZ.LJJIIJ);
                }
                C1751250vZ2 c1751250vZ22 = this.W4;
                if (c1751250vZ22 == null) {
                    return;
                }
                Drawable drawable = c0mysLIZ.LJJIJIIJIL;
                c1751250vZ22.e = drawable;
                ImageView imageView4 = c1751250vZ22.c;
                if (imageView4 == null) {
                    return;
                }
                imageView4.setBackground(drawable);
                return;
            }
            ImageView imageView5 = this.Q4;
            if (imageView5 != null) {
                imageView5.setBackgroundResource(c0mysLIZ.LIZ);
            }
            C1751250vZ2 c1751250vZ23 = this.W4;
            if (c1751250vZ23 == null) {
                return;
            }
            Drawable drawable2 = ContextCompat.getDrawable(this.itemView.getContext(), c0mysLIZ.LJJIJIIJI);
            c1751250vZ23.e = drawable2;
            ImageView imageView6 = c1751250vZ23.c;
            if (imageView6 == null) {
                return;
            }
            imageView6.setBackground(drawable2);
        }
    }

    public final void v4(String str) {
        boolean z;
        String uuid;
        ExViewStub exViewStub = this.Y4;
        if (exViewStub != null && exViewStub.getVisibility() == 8) {
            z = true;
        } else {
            z = false;
        }
        Message message = null;
        if (z) {
            B4(true);
            C1751100vYn c1751100vYn = this.i5;
            if (c1751100vYn != null) {
                T t2 = this.v2;
                if (t2 != 0) {
                    message = t2.LIZ;
                }
                c1751100vYn.LIZLLL.LIZIZ(message, false);
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("click_method", str);
            c1849320y7D.LJI(Boolean.FALSE, "auto");
            C1866710yZG.LJFF("audio_convert_to_text", c1849320y7D.builder());
            return;
        }
        B4(false);
        C1751100vYn c1751100vYn2 = this.i5;
        if (c1751100vYn2 != null) {
            T t3 = this.v2;
            if (t3 != 0) {
                message = t3.LIZ;
            }
            C1751110vYo c1751110vYo = c1751100vYn2.LIZLLL;
            c1751110vYo.getClass();
            if (message != null && (uuid = message.getUuid()) != null) {
                c1751110vYo.LIZLLL.remove(uuid);
            }
        }
        ExViewStub exViewStub2 = this.Y4;
        if (exViewStub2 != null) {
            exViewStub2.setVisibility(8);
        }
        s4((int) this.c5, (int) this.d5);
        C1866710yZG.onEventV3("fold_audio_text_click");
        RecyclerView.Adapter adapter = this.M4.getAdapter();
        if (adapter == null) {
            return;
        }
        adapter.notifyItemChanged(getAdapterPosition());
    }

    public final void u4(String str) {
        AudioContent audioContent;
        AudioContent audioContent2;
        float fFloatValue;
        Float playProgress;
        AudioContent audioContent3;
        if (PlatformAbility.LIZIZ.getLive().isLiveTalkRoomFloatWindowShowing()) {
            UIUtils.displayToast(this.itemView.getContext(), R.string.__res_0x7f1143b8);
            return;
        }
        C1751100vYn c1751100vYn = this.i5;
        if (c1751100vYn != null) {
            c1751100vYn.LIZLLL.LJII = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clickAudioMessage ");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        if (Z2() == null) {
            return;
        }
        EventBusWrapper.post(new C1707580uQb(Z2(), "chat", null));
        EventBusWrapper.post(new C962140b2H());
        B4(true);
        C1751100vYn c1751100vYn2 = this.i5;
        if (c1751100vYn2 != null) {
            c1751100vYn2.LJIILIIL.LJI = C1746570vRU.LIZLLL(Z2());
        }
        C1724700usD.LJIILJJIL(Z2());
        int i = C1751010vYe.LIZ[this.a5.ordinal()];
        String str2 = "audio";
        if (i != 6 && i != 7) {
            if (i != 8) {
                C1730830v26.LIZ();
                C1751100vYn c1751100vYn3 = this.i5;
                if (c1751100vYn3 != null) {
                    c1751100vYn3.LJIJJ(Z2(), str);
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("event_type", "play");
                Object contentObj = Z2().getContentObj();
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
            C1751100vYn c1751100vYn4 = this.i5;
            if (c1751100vYn4 != null) {
                Message messageZ2 = Z2();
                VoiceWaveProgress voiceWaveProgress = this.T4;
                if (voiceWaveProgress != null && (playProgress = voiceWaveProgress.getPlayProgress()) != null) {
                    fFloatValue = playProgress.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                c1751100vYn4.LJIIZILJ(messageZ2, fFloatValue);
            }
            C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D2.LJJIFFI("event_type", "resume");
            Object contentObj2 = Z2().getContentObj();
            if ((contentObj2 instanceof AudioContent) && (audioContent2 = (AudioContent) contentObj2) != null && audioContent2.isAINewVoice()) {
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
        C1751100vYn c1751100vYn5 = this.i5;
        if (c1751100vYn5 != null) {
            c1751100vYn5.LJIILL();
        }
        C1849320y7D c1849320y7D3 = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D3.LJJIFFI("event_type", "pause");
        Object contentObj3 = Z2().getContentObj();
        if ((contentObj3 instanceof AudioContent) && (audioContent = (AudioContent) contentObj3) != null && audioContent.isAINewVoice()) {
            c1849320y7D3.LJIL(1, "is_ai");
            String str5 = audioContent.audioContentType;
            if (str5 != null) {
                str2 = str5;
            }
            c1849320y7D3.LJJIFFI("ai_message_type", str2);
        }
        C1866710yZG.LJFF("audio_message_play", c1849320y7D3.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(message, baseContent, this, context, z) { // from class: X.0uX7
            public final /* synthetic */ GeneralNewVoiceViewHolder<T> LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIJJLI() {
                return true;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIJJ() {
                ExViewStub exViewStub = this.LJIIIZ.Y4;
                if (exViewStub == null || exViewStub.getVisibility() != 0) {
                    return false;
                }
                return true;
            }

            {
                Intrinsics.checkNotNull(context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        return new DefaultLongClickHandler(message, baseContent, this, context) { // from class: X.0Mb6
            public final /* synthetic */ GeneralNewVoiceViewHolder<T> LJIIIZ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.LJIIIZ.v4("long_press");
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler
            public final void LJIJJLI(Message toDeleteMessage) {
                Intrinsics.checkNotNullParameter(toDeleteMessage, "toDeleteMessage");
                super.LJIJJLI(toDeleteMessage);
                C1746440vRH.LJ().LIZJ(toDeleteMessage, "GeneralNewVoiceViewHolder.provideHandler");
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIZILJ(View v, C0MZQ c0mzq) {
                IMMsgTextView iMMsgTextView;
                String strLIZJ;
                Intrinsics.checkNotNullParameter(v, "v");
                C20556115Oy c20556115Oy = this.LJIIIZ.X4;
                if (c20556115Oy != null && (iMMsgTextView = c20556115Oy.f) != null) {
                    Message message2 = c20556115Oy.g;
                    if (message2 != null) {
                        strLIZJ = C1746570vRU.LIZJ(message2);
                    } else {
                        strLIZJ = null;
                    }
                    IMMsgTextViewKt.LIZJ(iMMsgTextView, strLIZJ, "bpea-im_text_message_long_click_copy");
                }
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIILIIL(View v, C0MZQ c0mzq) {
                String strLIZJ;
                Intrinsics.checkNotNullParameter(v, "v");
                C20556115Oy c20556115Oy = this.LJIIIZ.X4;
                if (c20556115Oy != null) {
                    Message message2 = c20556115Oy.g;
                    if (message2 != null) {
                        strLIZJ = C1746570vRU.LIZJ(message2);
                    } else {
                        strLIZJ = null;
                    }
                    if (IMExtensionsKt.isNonNullOrEmpty(strLIZJ)) {
                        Intrinsics.checkNotNull(strLIZJ);
                        C205157159k.LIZ(strLIZJ);
                    }
                }
            }

            {
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final void s4(int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout constraintLayout = this.O4;
        if (constraintLayout != null) {
            layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
                layoutParams.height = i2;
            }
        } else {
            layoutParams = null;
        }
        ConstraintLayout constraintLayout2 = this.O4;
        if (constraintLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams);
        }
    }

    public final void p4(Double d, Integer num) {
        if (num != null) {
            ImageView imageView = this.R4;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.R4;
            if (imageView2 != null) {
                imageView2.setImageResource(num.intValue());
            }
        } else {
            ImageView imageView3 = this.R4;
            if (imageView3 != null) {
                imageView3.setVisibility(4);
            }
        }
        if (d != null) {
            CircleProgressTextView circleProgressTextView = this.S4;
            if (circleProgressTextView != null) {
                circleProgressTextView.setVisibility(0);
            }
            CircleProgressTextView circleProgressTextView2 = this.S4;
            if (circleProgressTextView2 != null) {
                circleProgressTextView2.setProgress(d.doubleValue());
                return;
            }
            return;
        }
        CircleProgressTextView circleProgressTextView3 = this.S4;
        if (circleProgressTextView3 == null) {
            return;
        }
        circleProgressTextView3.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0vYa] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0vZ9] */
    public GeneralNewVoiceViewHolder(final View itemView, RecyclerView recyclerView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.M4 = recyclerView;
        this.a5 = AudioPlayStatus.DEFAULT;
        this.b5 = AudioTextStatus.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(itemView.getContext(), "getContext(...)");
        this.d5 = ZoomUtils.LJI(r1, 56);
        Intrinsics.checkNotNullExpressionValue(itemView.getContext(), "getContext(...)");
        this.e5 = ZoomUtils.LJI(r1, 45);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.l5 = ZoomUtils.LJI(context, 16);
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.m5 = ZoomUtils.LJI(context2, 16);
        this.o5 = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 550));
        new Paint();
        this.p5 = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(itemView, 551));
        this.q5 = new InterfaceC1751380vZF(this) { // from class: X.0vYa
            public final /* synthetic */ GeneralNewVoiceViewHolder<T> LIZ;

            @Override // X.InterfaceC1751380vZF
            public final void LIZIZ(AudioRecordStatus status, C1751630vZe info) {
                Intrinsics.checkNotNullParameter(status, "status");
                Intrinsics.checkNotNullParameter(info, "info");
            }

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC1751380vZF
            public final void LIZJ(final AudioPlayStatus status, final C1751290vZ6 info) {
                Intrinsics.checkNotNullParameter(status, "status");
                Intrinsics.checkNotNullParameter(info, "info");
                final GeneralNewVoiceViewHolder<T> generalNewVoiceViewHolder = this.LIZ;
                if (generalNewVoiceViewHolder.h5) {
                    return;
                }
                TimonTransmit.android_view_View_post(itemView, new Runnable() { // from class: X.0vZC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        generalNewVoiceViewHolder.F4(status, info);
                    }
                });
            }

            @Override // X.InterfaceC1751380vZF
            public final boolean LIZLLL(AudioTextStatus status, String str) {
                String uuid;
                Message message;
                Intrinsics.checkNotNullParameter(status, "status");
                boolean z = false;
                if (str != null) {
                    T t2 = this.LIZ.v2;
                    if (t2 != 0 && (message = t2.LIZ) != null) {
                        uuid = message.getUuid();
                    } else {
                        uuid = null;
                    }
                    if (Intrinsics.areEqual(str, uuid)) {
                        int i = C1751240vZ1.LIZ[status.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3 || i == 4) {
                                    GeneralNewVoiceViewHolder<T> generalNewVoiceViewHolder = this.LIZ;
                                    if (generalNewVoiceViewHolder.b5 == AudioTextStatus.TEXT_START) {
                                        if (!generalNewVoiceViewHolder.g5) {
                                            generalNewVoiceViewHolder.s4((int) generalNewVoiceViewHolder.c5, (int) generalNewVoiceViewHolder.d5);
                                            C20556115Oy c20556115Oy = this.LIZ.X4;
                                            if (c20556115Oy != null) {
                                                if (status == AudioTextStatus.TEXT_ERROR_TOAST) {
                                                    z = true;
                                                }
                                                c20556115Oy.LJFF(z);
                                            }
                                        }
                                    } else {
                                        generalNewVoiceViewHolder.s4((int) generalNewVoiceViewHolder.c5, (int) generalNewVoiceViewHolder.d5);
                                        C20556115Oy c20556115Oy2 = this.LIZ.X4;
                                        if (c20556115Oy2 != null) {
                                            if (status == AudioTextStatus.TEXT_ERROR_TOAST) {
                                                z = true;
                                            }
                                            c20556115Oy2.LJFF(z);
                                        }
                                    }
                                }
                            } else {
                                GeneralNewVoiceViewHolder<T> generalNewVoiceViewHolder2 = this.LIZ;
                                if (generalNewVoiceViewHolder2.b5 == AudioTextStatus.TEXT_START) {
                                    if (!generalNewVoiceViewHolder2.g5) {
                                        generalNewVoiceViewHolder2.E4(true);
                                    }
                                } else {
                                    generalNewVoiceViewHolder2.E4(false);
                                }
                            }
                        } else {
                            final GeneralNewVoiceViewHolder<T> generalNewVoiceViewHolder3 = this.LIZ;
                            generalNewVoiceViewHolder3.getClass();
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            if (valueAnimatorOfFloat != null) {
                                valueAnimatorOfFloat.removeAllUpdateListeners();
                                valueAnimatorOfFloat.setInterpolator(C0MYU.LIZ);
                                valueAnimatorOfFloat.addUpdateListener(new AUListenerS218S0100000_34(generalNewVoiceViewHolder3, 10));
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0vYh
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
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        GeneralNewVoiceViewHolder<C577040MdP<? extends AudioContent>> generalNewVoiceViewHolder4 = generalNewVoiceViewHolder3;
                                        C20556115Oy c20556115Oy3 = generalNewVoiceViewHolder4.X4;
                                        if (c20556115Oy3 != null) {
                                            c20556115Oy3.LJI(generalNewVoiceViewHolder4.e5);
                                        }
                                        generalNewVoiceViewHolder3.g5 = true;
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        GeneralNewVoiceViewHolder<C577040MdP<? extends AudioContent>> generalNewVoiceViewHolder4 = generalNewVoiceViewHolder3;
                                        boolean z2 = false;
                                        generalNewVoiceViewHolder4.g5 = false;
                                        AudioTextStatus audioTextStatus = generalNewVoiceViewHolder4.b5;
                                        if (audioTextStatus == AudioTextStatus.TEXT_COMPLETE) {
                                            generalNewVoiceViewHolder4.E4(true);
                                            return;
                                        }
                                        if (audioTextStatus != AudioTextStatus.TEXT_ERROR && audioTextStatus != AudioTextStatus.TEXT_ERROR_TOAST) {
                                            return;
                                        }
                                        generalNewVoiceViewHolder4.s4((int) generalNewVoiceViewHolder4.c5, (int) generalNewVoiceViewHolder4.d5);
                                        GeneralNewVoiceViewHolder<C577040MdP<? extends AudioContent>> generalNewVoiceViewHolder5 = generalNewVoiceViewHolder3;
                                        C20556115Oy c20556115Oy3 = generalNewVoiceViewHolder5.X4;
                                        if (c20556115Oy3 == null) {
                                            return;
                                        }
                                        if (generalNewVoiceViewHolder5.b5 == AudioTextStatus.TEXT_ERROR_TOAST) {
                                            z2 = true;
                                        }
                                        c20556115Oy3.LJFF(z2);
                                    }
                                });
                                InterpolatorC827910WTa interpolatorC827910WTa = C0MYU.LIZ;
                                valueAnimatorOfFloat.setDuration(100L);
                                valueAnimatorOfFloat.start();
                            }
                        }
                        this.LIZ.b5 = status;
                        return true;
                    }
                }
                return false;
            }
        };
        this.r5 = new InterfaceC1719110ujC(this) { // from class: X.0vZ9
            public final /* synthetic */ GeneralNewVoiceViewHolder<T> LIZ;

            @Override // X.InterfaceC1719110ujC
            public final boolean LJII() {
                GeneralNewVoiceViewHolder<T> generalNewVoiceViewHolder = this.LIZ;
                return generalNewVoiceViewHolder.r4(generalNewVoiceViewHolder.a5);
            }

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC1719110ujC
            public final boolean LIZ(View view, MotionEvent event) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(event, "event");
                VoiceWaveProgress voiceWaveProgress = this.LIZ.T4;
                if (voiceWaveProgress != null) {
                    return voiceWaveProgress.LJ(view, event);
                }
                return false;
            }
        };
        this.Z4 = new C1722340uoP(recyclerView, itemView, this.Q4);
        Context context3 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.i5 = (C1751100vYn) InjectionViewModelKt.LIZIZ(context3, "audio_helper");
        Context context4 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.j5 = (C1719100ujB) InjectionViewModelKt.LIZIZ(context4, "audio_touch_helper");
    }

    public final void F4(AudioPlayStatus audioPlayStatus, C1751290vZ6 c1751290vZ6) {
        String uuid;
        C1719100ujB c1719100ujB;
        int i;
        Message message;
        AudioPlayStatus audioPlayStatus2 = this.a5;
        String str = c1751290vZ6.LIZIZ;
        T t2 = this.v2;
        View view = null;
        if (t2 != 0 && (message = t2.LIZ) != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        if (Intrinsics.areEqual(str, uuid)) {
            this.a5 = audioPlayStatus;
            float f = 0.0f;
            switch (C1751010vYe.LIZ[audioPlayStatus.ordinal()]) {
                case 1:
                    if (audioPlayStatus2 != AudioPlayStatus.DOWN_PROGRESS && audioPlayStatus2 != AudioPlayStatus.DOWN_COMPLETE) {
                        p4(Double.valueOf(0.0d), null);
                        q4(1.0f);
                        t4();
                        break;
                    }
                    break;
                case 2:
                    p4(Double.valueOf(0.0d), null);
                    q4(1.0f);
                    t4();
                    break;
                case 3:
                    if (c1751290vZ6.LJFF) {
                        p4(Double.valueOf(100.0d), null);
                    } else {
                        p4(null, Integer.valueOf(x4()));
                    }
                    q4(1.0f);
                    t4();
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                    C4();
                    T t3 = this.v2;
                    if (t3 != 0 && t3.LIZIZ()) {
                        i = R.drawable.im_audio_pause_icon_sender_opt;
                    } else if (!C1865790yXm.LJIILJJIL()) {
                        i = R.drawable.im_audio_pause_icon_opt;
                    } else {
                        i = R.drawable.im_audio_pause_icon_receive_black_opt;
                    }
                    p4(null, Integer.valueOf(i));
                    C1751420vZJ c1751420vZJ = c1751290vZ6.LJ;
                    if (c1751420vZJ != null) {
                        f = c1751420vZJ.LIZLLL;
                    }
                    q4(f);
                    t4();
                    break;
                case 8:
                    p4(null, Integer.valueOf(x4()));
                    C1751420vZJ c1751420vZJ2 = c1751290vZ6.LJ;
                    if (c1751420vZJ2 != null) {
                        f = c1751420vZJ2.LIZLLL;
                    }
                    q4(f);
                    t4();
                    if (ABIMAudioPlayAccessibilityFixSetting.LIZ()) {
                        ContentViewContainer contentViewContainer = this.x;
                        if (contentViewContainer != null) {
                            view = contentViewContainer.LIZ;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b55));
                        sb.append(' ');
                        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
                        C1435805cv.LIZIZ(view, StringBuilderCache.release(sb));
                        break;
                    }
                    break;
                case 9:
                case 10:
                case 11:
                case 12:
                    o4();
                    break;
            }
        } else {
            AudioPlayStatus audioPlayStatus3 = this.a5;
            if (audioPlayStatus3 != AudioPlayStatus.DOWN_START && audioPlayStatus3 != AudioPlayStatus.DOWN_PROGRESS && audioPlayStatus3 != AudioPlayStatus.DOWN_COMPLETE && audioPlayStatus3 != AudioPlayStatus.DOWN_ERROR && audioPlayStatus3 != AudioPlayStatus.DEFAULT) {
                o4();
            }
        }
        if (audioPlayStatus2 != this.a5) {
            if ((r4(audioPlayStatus2) || r4(this.a5)) && (c1719100ujB = this.j5) != null) {
                c1719100ujB.LIZ();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02e0  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r14, int r15, java.util.List r16) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.voice.GeneralNewVoiceViewHolder.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }
}
