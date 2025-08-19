package com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui;

import X.C0XNL;
import X.C1719250ujQ;
import X.C1833630xhu;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.view.DrawableCenterTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioPermissionOptSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordBarNew;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AudioRecordBarNew extends DrawableCenterTextView implements View.OnTouchListener {
    public final String a;
    public AudioUiApi b;
    public C1719250ujQ c;
    public boolean d;
    public boolean e;
    public boolean f;

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void setStateViewNew(AudioUiApi audioUiApi) {
        this.b = audioUiApi;
        if (audioUiApi != null) {
            audioUiApi.setVisibility(0);
        }
    }

    @Override // com.bytedance.common.utility.view.DrawableCenterTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.au.ui.AudioRecordBarNew", "com_ss_android_ugc_aweme_im_business_chat_feature_audio_ui_AudioRecordBarNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean LIZ(MotionEvent motionEvent) {
        Integer numValueOf;
        Float fValueOf;
        Float fValueOf2;
        StringBuilder sb = StringBuilderCache.get();
        Activity activity = null;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ");
        if (motionEvent != null) {
            fValueOf = Float.valueOf(motionEvent.getX());
        } else {
            fValueOf = null;
        }
        sb.append(fValueOf);
        sb.append(", ");
        if (motionEvent != null) {
            fValueOf2 = Float.valueOf(motionEvent.getY());
        } else {
            fValueOf2 = null;
        }
        sb.append(fValueOf2);
        sb.append(", ");
        sb.append(this.d);
        IMLog.i(StringBuilderCache.release(sb));
        if (motionEvent != null && motionEvent.getAction() == 0) {
            this.e = false;
        }
        if (!this.d && !this.e) {
            this.e = true;
            Context context = getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            }
            C1833630xhu.LIZ(activity, "bpea-im_audio_record_icon_new", new Callback() { // from class: X.0uzU
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    Boolean bool = (Boolean) obj;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("request audio permission, ");
                    sb2.append(bool);
                    IMLog.i(StringBuilderCache.release(sb2));
                    AudioRecordBarNew audioRecordBarNew = this.LIZ;
                    Intrinsics.checkNotNull(bool);
                    audioRecordBarNew.d = bool.booleanValue();
                }
            });
        }
        return this.d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioRecordBarNew(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        Integer numValueOf;
        Float fValueOf;
        Float fValueOf2;
        boolean zLJII;
        StringBuilder sb = StringBuilderCache.get();
        if (view != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", ");
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ");
        if (motionEvent != null) {
            fValueOf = Float.valueOf(motionEvent.getX());
        } else {
            fValueOf = null;
        }
        sb.append(fValueOf);
        sb.append(", ");
        if (motionEvent != null) {
            fValueOf2 = Float.valueOf(motionEvent.getY());
        } else {
            fValueOf2 = null;
        }
        sb.append(fValueOf2);
        sb.append(", ");
        sb.append(this.f);
        sb.append(", ");
        sb.append(this.d);
        IMLog.i(StringBuilderCache.release(sb));
        if (view == null || motionEvent == null) {
            return true;
        }
        if (!ABIMAudioPermissionOptSetting.LIZ() && !LIZ(motionEvent)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            C1719250ujQ c1719250ujQ = this.c;
            if (c1719250ujQ != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                zLJII = c1719250ujQ.LJII(context, null);
            } else {
                zLJII = false;
            }
            this.f = zLJII;
        }
        if (!this.f) {
            return false;
        }
        if (ABIMAudioPermissionOptSetting.LIZ() && !LIZ(motionEvent)) {
            return true;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, new int[2]);
        AudioUiApi audioUiApi = this.b;
        if (audioUiApi != null) {
            audioUiApi.onTouch(this, motionEvent, r1[0], r1[1], 0.0f, this.a);
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioRecordBarNew(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "AudioRecordBarNew";
        IMLog.i("init");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        this.d = C1833630xhu.LIZIZ(context);
    }
}
