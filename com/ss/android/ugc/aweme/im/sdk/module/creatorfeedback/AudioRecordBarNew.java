package com.ss.android.ugc.aweme.im.sdk.module.creatorfeedback;

import X.C0XNL;
import X.C1245740iPh;
import X.C1833630xhu;
import X.C1IIR;
import X.C20588415aZ;
import X.C20601715ci;
import X.C20602215cn;
import X.InterfaceC1751380vZF;
import X.InterfaceC20602115cm;
import Y.ARunnableS23S0110000_52;
import Y.ARunnableS378S0100000_42;
import Y.ARunnableS388S0100000_52;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioTextStatus;
import com.ss.android.ugc.aweme.im.sdk.module.creatorfeedback.AudioRecordBarNew;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import defpackage.v2;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AudioRecordBarNew extends AppCompatImageView implements View.OnTouchListener {
    public boolean a;
    public boolean b;
    public boolean c;
    public C20588415aZ d;
    public final C20601715ci e;
    public InterfaceC20602115cm f;
    public final C20602215cn g;

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final C20588415aZ getAudioHelper() {
        if (this.d == null) {
            this.d = new C20588415aZ();
        }
        return this.d;
    }

    public final void LIZJ() {
        if (!this.c) {
            return;
        }
        C20601715ci c20601715ci = this.e;
        if (c20601715ci != null) {
            C20588415aZ audioHelper = c20601715ci.LIZ.getAudioHelper();
            if (audioHelper != null) {
                C1IIR c1iir = audioHelper.LIZIZ;
                if (!c1iir.LIZJ) {
                    IMLog.i("CreatorAudioRecordManager", "stop already stopped");
                } else {
                    IMLog.i("CreatorAudioRecordManager", "stop");
                    c1iir.LIZJ = false;
                    TransmitHandler transmitHandler = c1iir.LJII;
                    if (transmitHandler != null) {
                        transmitHandler.post(new ARunnableS23S0110000_52(c1iir, 1));
                    }
                }
            }
            c20601715ci.LIZ.g.LIZ();
        }
        C1245740iPh.LIZ().LJII("creator_record_audio", "stop record audio", false);
        this.c = false;
    }

    public final void setRecordCallBack(InterfaceC20602115cm callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.f = callBack;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(motionEvent);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.cre3.AudioRecordBarNew", "com_ss_android_ugc_aweme_im_sdk_module_creatorfeedback_AudioRecordBarNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioRecordBarNew(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        C20588415aZ audioHelper;
        Activity activity;
        if (view == null || motionEvent == null) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            this.b = false;
        }
        if (!this.a && !this.b) {
            this.b = true;
            Context context = getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            C1833630xhu.LIZ(activity, "bpea-im_audio_record_icon_new", new Callback() { // from class: X.14Nq
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    Boolean bool = (Boolean) obj;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request audio permission, ");
                    sb.append(bool);
                    IMLog.i(StringBuilderCache.release(sb));
                    AudioRecordBarNew audioRecordBarNew = this.LIZ;
                    Intrinsics.checkNotNull(bool);
                    audioRecordBarNew.a = bool.booleanValue();
                }
            });
        }
        if (!this.a) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && this.c) {
                    LIZJ();
                    clearAnimation();
                    invalidate();
                }
            } else if (this.c) {
                LIZJ();
                return false;
            }
        } else if (!this.c) {
            this.c = true;
            C1245740iPh.LIZ().LJII("creator_record_audio", "start record audio", true);
            C20601715ci c20601715ci = this.e;
            if (c20601715ci != null && (audioHelper = c20601715ci.LIZ.getAudioHelper()) != null) {
                C1IIR c1iir = audioHelper.LIZIZ;
                if (c1iir.LJI == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AudioRecordControl");
                    c1iir.LJI = pthreadHandlerThreadV2;
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                }
                if (c1iir.LJII == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(c1iir.LJI.getLooper());
                    QmiHandler.setName2(transmitHandler, "CreatorAudioRecordManager_tryInit_mHandler");
                    TransmitHandler transmitHandler2 = transmitHandler;
                    c1iir.LJII = transmitHandler2;
                    transmitHandler2.post(new ARunnableS378S0100000_42(c1iir, 3));
                }
                if (c1iir.LIZJ) {
                    IMLog.i("CreatorAudioRecordManager", "start already started");
                    return false;
                }
                IMLog.i("CreatorAudioRecordManager", "start");
                c1iir.LIZJ = true;
                TransmitHandler transmitHandler3 = c1iir.LJII;
                if (transmitHandler3 != null) {
                    transmitHandler3.post(new ARunnableS388S0100000_52(c1iir, 4));
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioRecordBarNew(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new C20588415aZ();
        this.g = new C20602215cn();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        this.a = C1833630xhu.LIZIZ(context);
        this.e = new C20601715ci(this);
        C20588415aZ c20588415aZ = this.d;
        if (c20588415aZ != null) {
            InterfaceC1751380vZF interfaceC1751380vZF = new InterfaceC1751380vZF() { // from class: X.15cj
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
                public final void LIZIZ(AudioRecordStatus status, C1751630vZe info) {
                    InterfaceC20602115cm interfaceC20602115cm;
                    String absolutePath;
                    Intrinsics.checkNotNullParameter(status, "status");
                    Intrinsics.checkNotNullParameter(info, "info");
                    if (status == AudioRecordStatus.RECORD_START) {
                        this.LIZ.g.LIZIZ();
                        InterfaceC20602115cm interfaceC20602115cm2 = this.LIZ.f;
                        if (interfaceC20602115cm2 != null) {
                            interfaceC20602115cm2.onRecordStart();
                            return;
                        }
                        return;
                    }
                    if (status == AudioRecordStatus.RECORD_COMPLETE) {
                        InterfaceC20602115cm interfaceC20602115cm3 = this.LIZ.f;
                        if (interfaceC20602115cm3 != null) {
                            File file = info.LIZ;
                            if (file != null) {
                                absolutePath = file.getAbsolutePath();
                            } else {
                                absolutePath = null;
                            }
                            interfaceC20602115cm3.LIZJ(absolutePath);
                        }
                        this.LIZ.g.LIZ();
                        return;
                    }
                    if (status != AudioRecordStatus.RRCORD_ERROR) {
                        return;
                    }
                    Integer num = info.LIZLLL;
                    if (num != null && num.intValue() == -1 && (interfaceC20602115cm = this.LIZ.f) != null) {
                        interfaceC20602115cm.LIZ();
                    }
                    InterfaceC20602115cm interfaceC20602115cm4 = this.LIZ.f;
                    if (interfaceC20602115cm4 == null) {
                        return;
                    }
                    interfaceC20602115cm4.LIZIZ();
                }
            };
            if (!c20588415aZ.LIZ.contains(interfaceC1751380vZF)) {
                c20588415aZ.LIZ.add(interfaceC1751380vZF);
            }
        }
    }
}
