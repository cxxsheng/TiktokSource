package com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui;

import X.C0XNL;
import X.C1719250ujQ;
import X.C1729240uzX;
import X.C1833630xhu;
import X.C1866920yZb;
import X.InterfaceC1718360uhz;
import X.InterfaceC1718630uiQ;
import X.RunnableC1729200uzT;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioPermissionOptSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioPermissionPreRequestFixSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordIconNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class AudioRecordIconNew extends InputChannelItemView implements View.OnTouchListener {
    public final String k;
    public InterfaceC1718630uiQ l;

    /* renamed from: m, reason: collision with root package name */
    public AudioUiApi f10448m;
    public C1719250ujQ n;
    public MotionEvent o;
    public float p;
    public Boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10449t;
    public final C1729240uzX u;
    public boolean v;
    public RunnableC1729200uzT w;

    public final InterfaceC1718360uhz getMPanelHeightChangeListener() {
        return this.u;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        RunnableC1729200uzT runnableC1729200uzT = this.w;
        if (runnableC1729200uzT != null) {
            TimonTransmit.android_view_View_removeCallbacks(this, runnableC1729200uzT);
        }
    }

    public final boolean LJIIL() {
        Boolean bool = this.q;
        if (bool != null) {
            return bool.booleanValue();
        }
        return C1833630xhu.LIZIZ(getContext());
    }

    public final void LJIILIIL() {
        RemoteImageView mIcon;
        RemoteImageView mIcon2 = getMIcon();
        if (mIcon2 != null && !mIcon2.isSelected() && (mIcon = getMIcon()) != null) {
            mIcon.setSelected(true);
        }
    }

    public final void LJIILJJIL() {
        RemoteImageView mIcon;
        RemoteImageView mIcon2 = getMIcon();
        if (mIcon2 != null && mIcon2.isSelected() && (mIcon = getMIcon()) != null) {
            mIcon.setSelected(false);
        }
    }

    public final void setRecordIconClickListener(InterfaceC1718630uiQ interfaceC1718630uiQ) {
        this.l = interfaceC1718630uiQ;
    }

    public final void setAudioChannel(C1719250ujQ channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.n = channel;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void setStateViewNew(AudioUiApi audioUiApi) {
        this.f10448m = audioUiApi;
        if (audioUiApi != null) {
            audioUiApi.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView
    public final void LIZLLL(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        IMLog.i("initView");
        super.LIZLLL(conversationId);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
    }

    public final void LJIIJ(MotionEvent motionEvent) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, new int[2]);
        AudioUiApi audioUiApi = this.f10448m;
        if (audioUiApi != null) {
            audioUiApi.onTouch(this, motionEvent, r1[0], r1[1], this.p, this.k);
        }
    }

    public final void setAudioStatus(boolean z) {
        this.s = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioStatus() called with: isAudioStatus = ");
        sb.append(z);
        IMLog.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.au.ui.AudioRecordIconNew", "com_ss_android_ugc_aweme_im_business_chat_feature_audio_ui_AudioRecordIconNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean LJIIJJI(MotionEvent motionEvent) {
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
        sb.append(LJIIL());
        IMLog.i(StringBuilderCache.release(sb));
        if (((Boolean) ABIMAudioPermissionPreRequestFixSetting.LIZ.getValue()).booleanValue()) {
            return true;
        }
        if (motionEvent != null && motionEvent.getAction() == 0) {
            this.r = false;
        }
        if (!LJIIL() && !this.r) {
            this.r = true;
            Context context = getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            }
            C1833630xhu.LIZ(activity, "bpea-im_audio_record_icon_new", new Callback() { // from class: X.0uzV
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    Boolean bool = (Boolean) obj;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("request audio permission, ");
                    sb2.append(bool);
                    IMLog.i(StringBuilderCache.release(sb2));
                    this.LIZ.q = bool;
                }
            });
        }
        return LJIIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0uzX] */
    public AudioRecordIconNew(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = "AudioRecordIconNew";
        this.u = new InterfaceC1718360uhz() { // from class: X.0uzX
            @Override // X.InterfaceC1718360uhz
            public final void LIZ(float f) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ.p);
                sb.append(", ");
                sb.append(f);
                IMLog.i(StringBuilderCache.release(sb));
                AudioRecordIconNew audioRecordIconNew = this.LIZ;
                if (f != audioRecordIconNew.p) {
                    audioRecordIconNew.p = f;
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [X.0uzT] */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Integer numValueOf;
        Float fValueOf;
        Float fValueOf2;
        boolean zLJII;
        StringBuilder sb = StringBuilderCache.get();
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
        sb.append(LJIIL());
        IMLog.i(StringBuilderCache.release(sb));
        if (view == null || motionEvent == null || C1866920yZb.LIZ(getContext())) {
            return true;
        }
        if (!ABIMAudioPermissionOptSetting.LIZ() && !this.s && !LJIIJJI(motionEvent)) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            if (!this.s) {
                C1719250ujQ c1719250ujQ = this.n;
                if (c1719250ujQ != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    zLJII = c1719250ujQ.LJII(context, null);
                } else {
                    zLJII = false;
                }
                this.f10449t = zLJII;
            } else {
                this.f10449t = true;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onTouchOpt,action=");
        sb2.append(action);
        sb2.append(" mHasPerformedLongPress=");
        sb2.append(this.v);
        IMLog.LIZ(StringBuilderCache.release(sb2));
        if (!this.f10449t || (ABIMAudioPermissionOptSetting.LIZ() && !this.s && !LJIIJJI(motionEvent))) {
            return true;
        }
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        if (this.v) {
                            LJIIJ(motionEvent);
                        }
                        RunnableC1729200uzT runnableC1729200uzT = this.w;
                        if (runnableC1729200uzT != null) {
                            TimonTransmit.android_view_View_removeCallbacks(this, runnableC1729200uzT);
                        }
                        this.v = false;
                        return true;
                    }
                } else if (this.v) {
                    LJIIJ(motionEvent);
                    return true;
                }
            } else if (!this.v) {
                RunnableC1729200uzT runnableC1729200uzT2 = this.w;
                if (runnableC1729200uzT2 != null) {
                    TimonTransmit.android_view_View_removeCallbacks(this, runnableC1729200uzT2);
                }
                RemoteImageView mIcon = getMIcon();
                if (mIcon != null) {
                    mIcon.setSelected(!mIcon.isSelected());
                }
                InterfaceC1718630uiQ interfaceC1718630uiQ = this.l;
                if (interfaceC1718630uiQ != null) {
                    interfaceC1718630uiQ.onClick(5);
                    return true;
                }
            } else {
                LJIIJ(motionEvent);
                return true;
            }
        } else {
            this.v = false;
            this.o = MotionEvent.obtain(motionEvent);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("checkForLongClick,source=");
            sb3.append("down");
            sb3.append(",mPendingCheckForLongPress=");
            sb3.append(this.w);
            sb3.append(",delay=");
            sb3.append(200L);
            IMLog.LIZ(StringBuilderCache.release(sb3));
            if (this.w == null) {
                this.w = new Runnable() { // from class: X.0uzT
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r12 = this;
                            com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordIconNew r6 = r12.a
                            r6.getClass()
                            com.ss.android.ugc.aweme.im.service.utils.IMLog r0 = com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ
                            boolean r0 = r6.s
                            r2 = 1
                            r4 = 0
                            if (r0 != 0) goto L3f
                            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.ABIMAudioPermissionPreRequestFixSetting.LIZ
                            java.lang.Object r0 = r0.getValue()
                            java.lang.Boolean r0 = (java.lang.Boolean) r0
                            boolean r0 = r0.booleanValue()
                            if (r0 == 0) goto L42
                            boolean r0 = r6.LJIIL()
                            if (r0 != 0) goto L35
                            android.content.Context r3 = r6.getContext()
                            boolean r0 = r3 instanceof android.app.Activity
                            if (r0 == 0) goto L40
                            android.app.Activity r3 = (android.app.Activity) r3
                        L2b:
                            X.0uzW r1 = new X.0uzW
                            r1.<init>()
                            java.lang.String r0 = "bpea-im_audio_record_icon_new"
                            X.C1833630xhu.LIZ(r3, r0, r1)
                        L35:
                            boolean r0 = r6.LJIIL()
                            if (r0 != 0) goto L42
                        L3b:
                            com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordIconNew r0 = r12.a
                            r0.v = r2
                        L3f:
                            return
                        L40:
                            r3 = 0
                            goto L2b
                        L42:
                            r0 = 2
                            int[] r1 = new int[r0]
                            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r6, r1)
                            com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi r5 = r6.f10448m
                            if (r5 == 0) goto L3b
                            android.view.MotionEvent r7 = r6.o
                            r0 = r1[r4]
                            float r8 = (float) r0
                            r0 = r1[r2]
                            float r9 = (float) r0
                            float r10 = r6.p
                            java.lang.String r11 = r6.k
                            r5.onTouch(r6, r7, r8, r9, r10, r11)
                            goto L3b
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1729200uzT.run():void");
                    }
                };
            }
            TimonTransmit.android_view_View_postDelayed(this, this.w, 200L);
        }
        return true;
    }
}
