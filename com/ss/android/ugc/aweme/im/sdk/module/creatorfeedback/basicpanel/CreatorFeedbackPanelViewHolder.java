package com.ss.android.ugc.aweme.im.sdk.module.creatorfeedback.basicpanel;

import X.C08XN;
import X.C1034740cvN;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20459414ur;
import X.C20459714uu;
import X.C20588415aZ;
import X.C2227308hI;
import X.CountDownTimerC20587615aR;
import X.InterfaceC1216840hf5;
import X.InterfaceC20602115cm;
import X.ViewTreeObserverOnGlobalLayoutListenerC1216860hf7;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS53S0100000_16;
import Y.ACListenerS79S0100000_42;
import Y.ATListenerS647S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioAttributes;
import android.os.Vibrator;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.forms.DuxFormEditText;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.module.creatorfeedback.AudioRecordBarNew;
import com.ss.android.ugc.aweme.im.sdk.module.creatorfeedback.CreatorAudioPlayerView;
import com.ss.android.ugc.aweme.im.sdk.module.creatorfeedback.FansAvatarQueueView;
import com.ss.android.ugc.aweme.im.sdk.module.creatorfeedback.basicpanel.CreatorFeedbackPanelViewHolder;
import com.ss.android.ugc.aweme.im.service.model.FansDiggInfoResponse;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class CreatorFeedbackPanelViewHolder {
    public final Context LIZ;
    public final View LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public int LJJIFFI;
    public int LJJII;
    public int LJJIII;
    public CountDownTimerC20587615aR LJJIIJ;
    public String LJJIIJZLJL;
    public String LJJIIZ;
    public String LJJIIZI;
    public ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 LJJIJ;
    public int LJJIJIIJI;
    public int LJJIJIIJIL;
    public boolean LJJIJIL;
    public boolean LJJIJL;
    public boolean LJJIJLIJ;
    public final CompositeDisposable LJJIL;

    public final AudioRecordBarNew LIZIZ() {
        Object value = this.LJIILLIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AudioRecordBarNew) value;
    }

    public final AppCompatImageButton LIZJ() {
        Object value = this.LJIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AppCompatImageButton) value;
    }

    public final DuxButton LIZLLL() {
        Object value = this.LJIIIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxButton) value;
    }

    public final DuxTextView LJ() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    public final DuxFormEditText LJFF() {
        Object value = this.LJIIZILJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxFormEditText) value;
    }

    public final ConstraintLayout LJI() {
        Object value = this.LJIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    public final ConstraintLayout LJII() {
        Object value = this.LJIJJLI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    public final ConstraintLayout LJIIIIZZ() {
        Object value = this.LJIJJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    public final ConstraintLayout LJIIIZ() {
        Object value = this.LJJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    public final ConstraintLayout LJIIJ() {
        Object value = this.LJJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    public final CreatorAudioPlayerView LJIIJJI() {
        Object value = this.LJIILIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CreatorAudioPlayerView) value;
    }

    public final void LJIILL() {
        DuxBasicPanel duxBasicPanel = C08XN.LIZ;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismiss();
        }
        Context context = this.LIZ;
        DuxToast.showToast(context, context.getString(R.string.__res_0x7f113e23), (Drawable) null);
    }

    public final void LJIILLIIL() {
        File file;
        C20459414ur.onCreatorSendThanksEvent();
        C20459714uu.onCreatorSendThanksEvent();
        C20588415aZ c20588415aZ = LIZIZ().d;
        if (c20588415aZ != null && (file = c20588415aZ.LIZIZ.LJFF) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        this.LJJIIJZLJL = null;
        DuxBasicPanel duxBasicPanel = C08XN.LIZ;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismiss();
        }
        Context context = this.LIZ;
        DuxToast.showToast(context, context.getString(R.string.__res_0x7f113e24), (Drawable) null);
    }

    public final void LIZ(boolean z) {
        if (z) {
            LIZLLL().setEnabled(true);
            LIZLLL().setAlpha(1.0f);
        } else {
            LIZLLL().setEnabled(false);
            LIZLLL().setAlpha(0.34f);
        }
    }

    public final void LJIIL(boolean z) {
        if (z) {
            Object value = this.LJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((View) value).setBackground(ContextCompat.getDrawable(this.LIZ, R.drawable.im_bg_feedback_audio_item));
            Object value2 = this.LJFF.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((View) value2).setBackground(ContextCompat.getDrawable(this.LIZ, R.drawable.im_bg_feedback_audio_item_transparent));
            return;
        }
        Object value3 = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((View) value3).setBackground(ContextCompat.getDrawable(this.LIZ, R.drawable.im_bg_feedback_audio_item_transparent));
        Object value4 = this.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        ((View) value4).setBackground(ContextCompat.getDrawable(this.LIZ, R.drawable.im_bg_feedback_audio_item));
    }

    public CreatorFeedbackPanelViewHolder(Context context, View container) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = context;
        this.LIZIZ = container;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 359));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 361));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 350));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 351));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 368));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 347));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 358));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 355));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 354));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 360));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 349));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 369));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 352));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 353));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 348));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 362));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 357));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 356));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 365));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 364));
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 363));
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 367));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 366));
        this.LJJIFFI = -1;
        this.LJJII = 5;
        this.LJJIII = -1;
        this.LJJIIZ = "";
        this.LJJIIZI = "";
        this.LJJIL = new CompositeDisposable();
    }

    public final void LJIILJJIL(int i, FansDiggInfoResponse fansDiggInfoResponse) {
        boolean z;
        if (fansDiggInfoResponse == null) {
            return;
        }
        this.LJJIFFI = i;
        if (i != 5) {
            if (i != 6) {
                if (i == 7) {
                    LIZ(true);
                    LJIIJJI().setAudioSwitchSelected(false);
                    Object value = this.LJIJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((View) value).setVisibility(8);
                    LJFF().setVisibility(8);
                    Object value2 = this.LJIJI.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    ((View) value2).setVisibility(0);
                    LJIIL(true);
                    this.LJJII = 7;
                    Object value3 = this.LIZJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("给 ");
                    sb.append(fansDiggInfoResponse.LJJLIIIJLJLI());
                    sb.append(" 天内赞过你的铁粉送上语音感谢");
                    ((TextView) value3).setText(StringBuilderCache.release(sb));
                    LJIIJJI().setPlayTimeText(LJ().getText().toString());
                    return;
                }
                return;
            }
            Editable text = LJFF().getText();
            if (text != null && text.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            LIZ(!z);
            if (LJIIJJI().LIZ()) {
                LJIIJJI().LIZIZ();
            }
            Object value4 = this.LJIJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            ((View) value4).setVisibility(8);
            LJFF().setVisibility(0);
            Object value5 = this.LJIJI.getValue();
            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
            ((View) value5).setVisibility(8);
            LJIIL(false);
            Object value6 = this.LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("给 ");
            sb2.append(fansDiggInfoResponse.LJJLIIIJLJLI());
            sb2.append(" 天内赞过你的铁粉送上感谢吧");
            ((TextView) value6).setText(StringBuilderCache.release(sb2));
            return;
        }
        LJ().setText("0''");
        if (this.LJJIIJ == null) {
            this.LJJIIJ = new CountDownTimerC20587615aR(this, fansDiggInfoResponse);
        }
        Object value7 = this.LJIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
        ((View) value7).setVisibility(0);
        LJFF().setVisibility(8);
        Object value8 = this.LJIJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
        ((View) value8).setVisibility(8);
        LJIIL(true);
        LIZ(false);
        this.LJJII = 5;
        Object value9 = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("给 ");
        sb3.append(fansDiggInfoResponse.LJJLIIIJLJLI());
        sb3.append(" 天内赞过你的铁粉送上语音感谢");
        ((TextView) value9).setText(StringBuilderCache.release(sb3));
    }

    public final void LJIILIIL(int i, final FansDiggInfoResponse fansDiggInfoResponse) {
        Window window;
        List<User> listLJJLIIIJLLLLLLLZ;
        String strRelease;
        Activity activity;
        final int i2 = 0;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        Object value = this.LJIILL.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value, new ACListenerS42S0100000_4(this, 364));
                        LJIIIZ().setVisibility(0);
                        LJIIJ().setVisibility(8);
                        LJII().setVisibility(8);
                        LJI().setVisibility(8);
                        String str = this.LJJIIZ;
                        String string = this.LIZ.getString(R.string.__res_0x7f113e1c);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        C1034740cvN.LIZJ(str, string, "show");
                        this.LJJIJLIJ = true;
                        return;
                    }
                    return;
                }
                Object value2 = this.LJIIJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value2, new ACListenerS53S0100000_16(this, 83));
                LJI().setVisibility(0);
                LJII().setVisibility(8);
                LJIIJ().setVisibility(8);
                LJIIIZ().setVisibility(8);
                return;
            }
            Object value3 = this.LJIILJJIL.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value3, new ACListenerS42S0100000_4(this, 363));
            LJII().setVisibility(0);
            LJI().setVisibility(8);
            LJIIJ().setVisibility(8);
            LJIIIZ().setVisibility(8);
            String str2 = this.LJJIIZ;
            String string2 = this.LIZ.getString(R.string.__res_0x7f113e18);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            C1034740cvN.LIZJ(str2, string2, "show");
            this.LJJIJL = true;
            return;
        }
        Object value4 = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value4, new ACListenerS18S0200000_4(this, fansDiggInfoResponse, CameraPositionSearchWaitTime.DEFAULT));
        Object value5 = this.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value5, new ACListenerS18S0200000_4(this, fansDiggInfoResponse, 201));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZJ(), new ACListenerS79S0100000_42(this, 33));
        LJFF().addTextChangedListener(new TextWatcher() { // from class: X.15ZE
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                if (charSequence == null) {
                    return;
                }
                if (charSequence.length() > 0) {
                    this.a.LJJIJIIJIL = 1;
                }
                if (charSequence.length() == 0) {
                    this.a.LIZ(false);
                    return;
                }
                if (charSequence.length() > 30) {
                    this.a.LIZ(true);
                    DuxFormEditText duxFormEditTextLJFF = this.a.LJFF();
                    String strSubstring = charSequence.toString().substring(0, 30);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    duxFormEditTextLJFF.setText(strSubstring);
                    this.a.LJFF().setSelection(30);
                    Context context = this.a.LIZ;
                    DuxToast.showToast(context, context.getString(R.string.__res_0x7f113e15), (Drawable) null);
                    return;
                }
                this.a.LIZ(true);
            }
        });
        Object value6 = this.LJIIJJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value6, new ACListenerS33S0200000_20(fansDiggInfoResponse, this, 69));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LIZIZ(), new ATListenerS647S0100000_42(this, 8));
        LIZIZ().setRecordCallBack(new InterfaceC20602115cm() { // from class: X.15aQ
            @Override // X.InterfaceC20602115cm
            public final void LIZ() {
                CountDownTimerC20587615aR countDownTimerC20587615aR = this.LIZ.LJJIIJ;
                if (countDownTimerC20587615aR != null) {
                    countDownTimerC20587615aR.cancel();
                }
                Context context = this.LIZ.LIZ;
                DuxToast.showToast(context, context.getString(R.string.__res_0x7f113e14), (Drawable) null);
            }

            @Override // X.InterfaceC20602115cm
            public final void LIZIZ() {
                CreatorFeedbackPanelViewHolder creatorFeedbackPanelViewHolder = this.LIZ;
                creatorFeedbackPanelViewHolder.LJJIIJZLJL = null;
                FansDiggInfoResponse fansDiggInfoResponse2 = fansDiggInfoResponse;
                creatorFeedbackPanelViewHolder.LJ().setText("0''");
                if (creatorFeedbackPanelViewHolder.LJJIIJ == null) {
                    creatorFeedbackPanelViewHolder.LJJIIJ = new CountDownTimerC20587615aR(creatorFeedbackPanelViewHolder, fansDiggInfoResponse2);
                }
            }

            @Override // X.InterfaceC20602115cm
            public final void onRecordStart() {
                Vibrator vibrator = (Vibrator) ContextCompat.getSystemService(this.LIZ.LIZ, Vibrator.class);
                if (vibrator != null) {
                    vibrator.vibrate(100L, new AudioAttributes.Builder().setContentType(4).setUsage(5).build());
                }
                CountDownTimerC20587615aR countDownTimerC20587615aR = this.LIZ.LJJIIJ;
                if (countDownTimerC20587615aR != null) {
                    CallbackContextCarrier.captureAndSet(countDownTimerC20587615aR);
                    countDownTimerC20587615aR.start();
                }
            }

            @Override // X.InterfaceC20602115cm
            public final void LIZJ(String str3) {
                CreatorFeedbackPanelViewHolder creatorFeedbackPanelViewHolder = this.LIZ;
                creatorFeedbackPanelViewHolder.LJJIJIIJI = 1;
                creatorFeedbackPanelViewHolder.LJJIIJZLJL = str3;
                CountDownTimerC20587615aR countDownTimerC20587615aR = creatorFeedbackPanelViewHolder.LJJIIJ;
                if (countDownTimerC20587615aR != null) {
                    countDownTimerC20587615aR.cancel();
                }
                this.LIZ.LJIILJJIL(7, fansDiggInfoResponse);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZLLL(), new ACListenerS79S0100000_42(this, 34));
        Object value7 = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value7, new View.OnClickListener() { // from class: X.0FTB
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C0FTB.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C0FTB c0ftb, View view) {
                String simpleName;
                c0ftb.getClass();
                C16ET c16etLIZ = C1726060uuP.LIZ(C243900qA.LIZ, "creator_feedback_fans_list");
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getSocialNotice().LJJIL();
                c16etLIZ.LIZJ.putExtra("enter_from", "message");
                c16etLIZ.LIZJ.putExtra("sec_userid", platformAbility.getAccount().getCurSecUserId());
                c16etLIZ.LIZIZ();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c0ftb.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.cre3.bas98.CreatorFeedbackPanelViewHolder$initListener$9", "com_ss_android_ugc_aweme_im_sdk_module_creatorfeedback_basicpanel_CreatorFeedbackPanelViewHolder$initListener$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Context context = this.LIZ;
        View view = this.LIZIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            window = activity.getWindow();
        } else {
            window = null;
        }
        ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf7 = new ViewTreeObserverOnGlobalLayoutListenerC1216860hf7(context, view, window, null);
        this.LJJIJ = viewTreeObserverOnGlobalLayoutListenerC1216860hf7;
        viewTreeObserverOnGlobalLayoutListenerC1216860hf7.r = new InterfaceC1216840hf5() { // from class: X.15aS
            @Override // X.InterfaceC1216840hf5
            public final void onClosed() {
                UnitExtensionKt.setMargins(this.LIZ.LJIIJ(), 0, 0, 0, 0);
            }

            @Override // X.InterfaceC1216840hf5
            public final void onOpened(final int i3) {
                ConstraintLayout constraintLayoutLJIIJ = this.LIZ.LJIIJ();
                final CreatorFeedbackPanelViewHolder creatorFeedbackPanelViewHolder = this.LIZ;
                TimonTransmit.android_view_View_postDelayed(constraintLayoutLJIIJ, new Runnable() { // from class: X.15aT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        UnitExtensionKt.setMargins(creatorFeedbackPanelViewHolder.LJIIJ(), 0, 0, 0, i3);
                    }
                }, 1L);
            }
        };
        LJIIJ().setVisibility(0);
        LJII().setVisibility(8);
        LJI().setVisibility(8);
        LJIIIZ().setVisibility(8);
        if (fansDiggInfoResponse != null && (listLJJLIIIJLLLLLLLZ = fansDiggInfoResponse.LJJLIIIJLLLLLLLZ()) != null) {
            if (listLJJLIIIJLLLLLLLZ.size() >= 3 && fansDiggInfoResponse.getDiggCount() >= 3) {
                Object value8 = this.LJI.getValue();
                Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
                ((View) value8).setVisibility(0);
                int diggCount = fansDiggInfoResponse.getDiggCount();
                Object value9 = this.LJIIIIZZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
                TextView textView = (TextView) value9;
                if (diggCount < 10000) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(diggCount);
                    sb.append(" 人");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    int i3 = diggCount / 10000;
                    if (i3 >= 100) {
                        strRelease = "99万+ 人";
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(i3);
                        sb2.append(" 万人");
                        strRelease = StringBuilderCache.release(sb2);
                    }
                }
                textView.setText(strRelease);
                Object value10 = this.LJII.getValue();
                Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
                ((FansAvatarQueueView) value10).configAvatarSize(DuxAvatar.AvatarSize.DP_16, 3);
                for (Object obj : listLJJLIIIJLLLLLLLZ) {
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    User user = (User) obj;
                    if (i2 < 3) {
                        LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(C2227308hI.LIZ(user.getAvatarThumb()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_callerId(lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load, "CreatorFeedback");
                        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.loadBitmap(new DummyImageLoadListener() { // from class: X.15aV
                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onFailed(Throwable th) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onCompleted(final Bitmap bitmap) {
                                if (bitmap != null) {
                                    final CreatorFeedbackPanelViewHolder creatorFeedbackPanelViewHolder = this.a;
                                    final int i5 = i2;
                                    C580930Mjg.LIZIZ(new Runnable() { // from class: X.15aW
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Object value11 = creatorFeedbackPanelViewHolder.LJII.getValue();
                                            Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
                                            ViewGroup viewGroup = (ViewGroup) value11;
                                            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
                                            int i6 = 2 - i5;
                                            viewGroup.getClass();
                                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i6);
                                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type com.bytedance.dux.avatar.DuxAvatar");
                                            ((DuxAvatar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getContentImageView().setImageDrawable(bitmapDrawable);
                                        }
                                    });
                                }
                            }
                        });
                    }
                    i2 = i4;
                }
            } else {
                Object value11 = this.LJI.getValue();
                Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
                ((View) value11).setVisibility(8);
            }
        }
        if (this.LJJIII == 100) {
            LJIILJJIL(5, fansDiggInfoResponse);
        } else {
            LJIILJJIL(6, fansDiggInfoResponse);
        }
        String enterFrom = this.LJJIIZ;
        String enterMethod = this.LJJIIZI;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", enterFrom);
        c1849320y7D.LJJIFFI("enter_method", enterMethod);
        C1866710yZG.LJFF("feedback_to_fans_edit", c1849320y7D.builder());
        this.LJJIJIL = true;
    }
}
