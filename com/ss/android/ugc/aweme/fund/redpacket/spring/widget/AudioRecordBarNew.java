package com.ss.android.ugc.aweme.fund.redpacket.spring.widget;

import X.C0MRZ;
import X.C0XNL;
import X.C1245740iPh;
import X.C1751860va1;
import X.C1833630xhu;
import X.C1IIQ;
import X.InterfaceC1751380vZF;
import X.InterfaceC1751910va6;
import X.InterfaceC1752940vbl;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.media.MediaRecorder;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.mediarecorder.MediaRecorderEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.spring.widget.AudioRecordBarNew;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioTextStatus;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AudioRecordBarNew extends AppCompatImageView implements View.OnTouchListener {
    public boolean a;
    public boolean b;
    public float c;
    public boolean d;
    public boolean e;
    public InterfaceC1751910va6 f;
    public final C1751860va1 g;

    public final boolean getSlideUpState() {
        return this.b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final long getRecordingTime() {
        C1IIQ c1iiq = this.g.LJ;
        if (c1iiq.LIZLLL) {
            return SystemClock.uptimeMillis() - c1iiq.LJ;
        }
        return 0L;
    }

    public final void LIZJ() {
        InterfaceC1751910va6 interfaceC1751910va6;
        if (!this.a) {
            return;
        }
        C1245740iPh.LIZ().LJII("aweme_im_record_audio", "stop record audio", false);
        this.a = false;
        if (this.b && (interfaceC1751910va6 = this.f) != null) {
            interfaceC1751910va6.LJ();
        }
        C1751860va1 c1751860va1 = this.g;
        final boolean z = this.b;
        final C1IIQ c1iiq = c1751860va1.LJ;
        if (!c1iiq.LIZLLL) {
            C0MRZ.LIZJ("RedPacketAudioRecordManager", "stop already stopped");
            return;
        }
        C0MRZ.LIZJ("RedPacketAudioRecordManager", "stop");
        c1iiq.LIZLLL = false;
        TransmitHandler transmitHandler = c1iiq.LJII;
        if (transmitHandler == null) {
            return;
        }
        Intrinsics.checkNotNull(transmitHandler);
        transmitHandler.post(new Runnable() { // from class: X.1IIS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1IIQ c1iiq2 = c1iiq;
                boolean z2 = z;
                c1iiq2.LIZ.LIZ(false);
                try {
                    MediaRecorder mediaRecorder = c1iiq2.LIZJ;
                    if (mediaRecorder != null) {
                        mediaRecorder.setOnErrorListener(null);
                        MediaRecorderEntry.Companion.stop(mediaRecorder, TokenCert.Companion.with("bpea-im_audio_record_stop"));
                        mediaRecorder.reset();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.spr.w.red3", "rea1sto", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJI(e, false, false, 12);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("stop exception = ");
                    sb.append(StackTraceUtils.getStackTraceString(e));
                    C0MRZ.LIZIZ("RedPacketAudioRecordManager", StringBuilderCache.release(sb));
                }
                long jUptimeMillis = SystemClock.uptimeMillis() - c1iiq2.LJ;
                if (jUptimeMillis < 1000) {
                    C0MRZ.LIZJ("RedPacketAudioRecordManager", "< mMinDuration");
                    File file = c1iiq2.LJFF;
                    if (file != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    C1IIV c1iiv = c1iiq2.LIZ;
                    AudioRecordStatus audioRecordStatus = AudioRecordStatus.RRCORD_ERROR;
                    C1751630vZe c1751630vZe = new C1IIU().LIZ;
                    c1751630vZe.LIZLLL = -1;
                    c1iiv.LIZIZ(audioRecordStatus, c1751630vZe);
                    return;
                }
                C0MRZ.LIZJ("RedPacketAudioRecordManager", "isCancel: " + z2);
                if (z2) {
                    File file2 = c1iiq2.LJFF;
                    if (file2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    }
                    C1IIV c1iiv2 = c1iiq2.LIZ;
                    AudioRecordStatus audioRecordStatus2 = AudioRecordStatus.RECORD_CANCEL;
                    C1IIU c1iiu = new C1IIU();
                    c1iiu.LIZ.getClass();
                    c1iiv2.LIZIZ(audioRecordStatus2, c1iiu.LIZ);
                    return;
                }
                C1IIV c1iiv3 = c1iiq2.LIZ;
                AudioRecordStatus audioRecordStatus3 = AudioRecordStatus.RECORD_COMPLETE;
                C1IIU c1iiu2 = new C1IIU();
                c1iiu2.LIZ.getClass();
                c1iiu2.LIZ.LIZ = c1iiq2.LJFF;
                Long lValueOf = Long.valueOf(jUptimeMillis);
                C1751630vZe c1751630vZe2 = c1iiu2.LIZ;
                c1751630vZe2.LIZIZ = lValueOf;
                c1iiv3.LIZIZ(audioRecordStatus3, c1751630vZe2);
            }
        });
    }

    public final void setRecordCallBack(InterfaceC1751910va6 callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.f = callBack;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.spr.w.AudioRecordBarNew", "com_ss_android_ugc_aweme_fund_redpacket_spring_widget_AudioRecordBarNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!z && this.a) {
            this.b = true;
            LIZJ();
            InterfaceC1751910va6 interfaceC1751910va6 = this.f;
            if (interfaceC1751910va6 != null) {
                interfaceC1751910va6.LJFF();
            }
            invalidate();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWindowFocusChanged: ");
        sb.append(z);
        C0MRZ.LIZJ("AudioRecordBarNew", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioRecordBarNew(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00da  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.redpacket.spring.widget.AudioRecordBarNew.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0va5] */
    public AudioRecordBarNew(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        C1751860va1 c1751860va1 = new C1751860va1(new InterfaceC1752940vbl() { // from class: X.0va5
            @Override // X.InterfaceC1752940vbl
            public final void LIZ() {
                AudioRecordBarNew audioRecordBarNew = this.LIZ;
                if (audioRecordBarNew.a) {
                    audioRecordBarNew.b = false;
                    audioRecordBarNew.LIZJ();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyCountDownFinish: ");
                sb.append(audioRecordBarNew.a);
                C0MRZ.LIZJ("AudioRecordBarNew", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1752940vbl
            public final void setVolumeLevel(float f) {
                InterfaceC1751910va6 interfaceC1751910va6 = this.LIZ.f;
                if (interfaceC1751910va6 != null) {
                    interfaceC1751910va6.setVolumeLevel(f);
                }
            }
        });
        this.g = c1751860va1;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        this.d = C1833630xhu.LIZIZ(context);
        InterfaceC1751380vZF interfaceC1751380vZF = new InterfaceC1751380vZF() { // from class: X.0va4
            @Override // X.InterfaceC1751380vZF
            public final void LIZJ(AudioPlayStatus status, C1751290vZ6 info) {
                Intrinsics.checkNotNullParameter(status, "status");
                Intrinsics.checkNotNullParameter(info, "info");
            }

            @Override // X.InterfaceC1751380vZF
            public final boolean LIZLLL(AudioTextStatus status, String str) {
                Intrinsics.checkNotNullParameter(status, "status");
                return false;
            }

            @Override // X.InterfaceC1751380vZF
            public final void LIZIZ(AudioRecordStatus status, C1751630vZe info) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(status, "status");
                Intrinsics.checkNotNullParameter(info, "info");
                int i2 = C1726740uvV.LIZ[status.ordinal()];
                if (i2 != 1) {
                    String strLIZJ = "";
                    int iIntValue = -1;
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 == 4) {
                                AudioRecordBarNew audioRecordBarNew = this.LIZ;
                                if (audioRecordBarNew.a) {
                                    audioRecordBarNew.b = true;
                                    audioRecordBarNew.LIZJ();
                                }
                                Context context2 = audioRecordBarNew.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context2);
                                duxAlertDialogBuilder.message(audioRecordBarNew.getContext().getString(R.string.__res_0x7f113b58));
                                duxAlertDialogBuilder.title(audioRecordBarNew.getContext().getString(R.string.__res_0x7f113b57));
                                duxAlertDialogBuilder.verticalButton();
                                String string = audioRecordBarNew.getContext().getString(R.string.__res_0x7f114284);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, string, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                                duxAlertDialogBuilder.show();
                                InterfaceC1751910va6 interfaceC1751910va6 = this.LIZ.f;
                                if (interfaceC1751910va6 != null) {
                                    interfaceC1751910va6.LIZ(-1, "");
                                }
                            }
                        } else {
                            InterfaceC1751910va6 interfaceC1751910va62 = this.LIZ.f;
                            if (interfaceC1751910va62 != null) {
                                interfaceC1751910va62.LJ();
                            }
                        }
                    } else {
                        Integer num = info.LIZLLL;
                        if (num != null && num.intValue() == -1 && !this.LIZ.b) {
                            strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f113b62);
                            DuxToast.showText(this.LIZ.getContext(), strLIZJ);
                        }
                        InterfaceC1751910va6 interfaceC1751910va63 = this.LIZ.f;
                        if (interfaceC1751910va63 != null) {
                            if (num != null) {
                                iIntValue = num.intValue();
                            }
                            interfaceC1751910va63.LIZ(iIntValue, strLIZJ);
                        }
                    }
                } else {
                    InterfaceC1751910va6 interfaceC1751910va64 = this.LIZ.f;
                    if (interfaceC1751910va64 != null) {
                        interfaceC1751910va64.LIZLLL(info);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRecordNotify: ");
                sb.append(status);
                C0MRZ.LIZJ("AudioRecordBarNew", StringBuilderCache.release(sb));
            }
        };
        if (!c1751860va1.LIZIZ.contains(interfaceC1751380vZF)) {
            c1751860va1.LIZIZ.add(interfaceC1751380vZF);
        }
    }
}
