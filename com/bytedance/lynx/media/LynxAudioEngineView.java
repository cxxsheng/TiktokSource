package com.bytedance.lynx.media;

import X.C2343901GiH;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.lynx.media.playable.IVideoEnginePlayable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.utils.ContextUtils;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LynxAudioEngineView extends AbsMediaEngineView<C2343901GiH> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxAudioEngineView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1GiH] */
    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C2343901GiH createView(final Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        TraceEvent.beginSection("LynxAudioEngineView.createView");
        ?? r1 = new LynxMediaEngineBaseView(context) { // from class: X.1GiH
            public boolean c;

            @Override // com.bytedance.lynx.media.LynxMediaEngineBaseView
            public final void LJFF() {
                this.c = false;
            }

            @Override // com.bytedance.lynx.media.LynxMediaEngineBaseView
            public final boolean LIZLLL() {
                return this.c;
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                new LinkedHashMap();
                super(context);
            }

            @Override // com.bytedance.lynx.media.LynxMediaEngineBaseView
            public final void LIZJ(InterfaceC2343931GiK interfaceC2343931GiK) {
                IVideoEnginePlayable mediaView = getMediaView();
                if (mediaView != null) {
                    LLog.i("LynxAudioEngineLayout", "invoke prepare");
                    mediaView.LJII(interfaceC2343931GiK);
                    this.c = true;
                }
            }

            @Override // com.bytedance.lynx.media.LynxMediaEngineBaseView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.ly.med.LynxAudioEngineLayout", "com_bytedance_lynx_media_LynxAudioEngineLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // com.bytedance.lynx.media.LynxMediaEngineBaseView
            public void setPlayParams(Map<String, ? extends Object> params) {
                Boolean bool;
                Intrinsics.checkNotNullParameter(params, "params");
                IVideoEnginePlayable mediaView = getMediaView();
                final Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                AbstractC2350441Gsp abstractC2350441Gsp = new AbstractC2350441Gsp(context2) { // from class: X.1Gss
                    public final C2350521Gsx LJFF;

                    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
                    public final void LJIIL(FrameLayout parentLayout) {
                        Intrinsics.checkNotNullParameter(parentLayout, "parentLayout");
                    }

                    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
                    public final void initialize() {
                        C2350521Gsx delegate = this.LJFF;
                        Intrinsics.checkNotNullParameter(delegate, "delegate");
                        this.LIZIZ = delegate;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context2);
                        Intrinsics.checkNotNullParameter(context2, "context");
                        this.LJFF = new C2350521Gsx(context2);
                    }

                    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
                    public final void LIZ(InterfaceC2343931GiK interfaceC2343931GiK) {
                        if (interfaceC2343931GiK != null) {
                            interfaceC2343931GiK.LIZ(3, null, 0, "requestPortraitFullScreen not supported");
                        }
                    }

                    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
                    public final void LIZLLL(InterfaceC2343931GiK interfaceC2343931GiK) {
                        if (interfaceC2343931GiK != null) {
                            interfaceC2343931GiK.LIZ(3, null, 0, "enterFullScreen not supported");
                        }
                    }

                    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
                    public final void LJIIJ(InterfaceC2343931GiK interfaceC2343931GiK) {
                        if (interfaceC2343931GiK != null) {
                            interfaceC2343931GiK.LIZ(3, null, 0, "exitFullScreen not supported");
                        }
                    }

                    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
                    public final void LJIIIZ(InterfaceC2343931GiK interfaceC2343931GiK) {
                        if (!this.LJFF.LIZJ()) {
                            if (interfaceC2343931GiK != null) {
                                interfaceC2343931GiK.LIZ(7, null, -1, "player is not prepared");
                            }
                        } else {
                            this.LJFF.LJFF();
                            if (interfaceC2343931GiK != null) {
                                interfaceC2343931GiK.LIZ(0, null, 0, null);
                            }
                        }
                    }

                    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
                    public final void LJII(InterfaceC2343931GiK interfaceC2343931GiK) {
                        C2350521Gsx c2350521Gsx = this.LJFF;
                        if (!c2350521Gsx.LIZIZ()) {
                            LLog.i("AudioMediaView", "Failed to trigger prepare due to not properly initialized");
                        } else if (c2350521Gsx.g) {
                            LLog.i("AudioMediaView", "Failed to trigger prepare due to already called");
                        } else {
                            c2350521Gsx.b.LJI(false);
                            LLog.i("AudioMediaView", "Do trigger prepare in video controller");
                            if (!c2350521Gsx.g) {
                                c2350521Gsx.g = true;
                            }
                        }
                        if (interfaceC2343931GiK != null) {
                            interfaceC2343931GiK.LIZ(0, null, 0, null);
                        }
                        LLog.i("TTVideoEngineAudioPlayable", "Trigger prepare in MediaPlayable instance");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:161:0x0238  */
                    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJFF(java.util.Map<java.lang.String, ? extends java.lang.Object> r24) {
                        /*
                            Method dump skipped, instructions count: 672
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2350471Gss.LJFF(java.util.Map):void");
                    }

                    @Override // com.bytedance.lynx.media.playable.IVideoEnginePlayable
                    public final void LJI(long j, boolean z2, InterfaceC2343931GiK interfaceC2343931GiK) {
                        if (!this.LJFF.LIZJ()) {
                            if (interfaceC2343931GiK != null) {
                                interfaceC2343931GiK.LIZ(7, null, -1, "player is not prepared");
                                return;
                            }
                            return;
                        }
                        C2350521Gsx c2350521Gsx = this.LJFF;
                        int i = (int) j;
                        if (c2350521Gsx.LIZIZ()) {
                            C2350571Gt2 c2350571Gt2 = c2350521Gsx.b;
                            if (c2350571Gt2.a != null) {
                                WeakHandler weakHandler = c2350571Gt2.f4928t;
                                if (weakHandler != null) {
                                    QmiHandler.removeMessages2(weakHandler, 201);
                                }
                                c2350571Gt2.k = i;
                                c2350571Gt2.a.seekTo(i, c2350571Gt2.r);
                            }
                        }
                        if (z2) {
                            this.LJFF.LJFF();
                        } else {
                            this.LJFF.LIZLLL();
                        }
                        if (interfaceC2343931GiK != null) {
                            interfaceC2343931GiK.LIZ(0, null, 0, null);
                        }
                    }
                };
                abstractC2350441Gsp.initialize();
                LLog.i("LynxAudioEngineLayout", "mediaView trigger initialize");
                abstractC2350441Gsp.LJFF(params);
                setMediaView(abstractC2350441Gsp);
                Object obj = params.get("auto_prepare");
                if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null && bool.booleanValue()) {
                    IVideoEnginePlayable mediaView2 = getMediaView();
                    if (mediaView2 != null) {
                        mediaView2.LJII(null);
                    }
                    this.c = true;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Trigger prepare for mediaView ");
                    sb.append(getMediaView());
                    LLog.i("LynxAudioEngineLayout", StringBuilderCache.release(sb));
                }
                if (mediaView != null) {
                    mediaView.destroy();
                }
            }
        };
        LynxContext lynxContext = ContextUtils.toLynxContext(context);
        if (lynxContext != null) {
            setMGenericResourceFetcher(lynxContext.getGenericResourceFetcher());
            if (getMGenericResourceFetcher() != null) {
                z = true;
            } else {
                z = false;
            }
            setMEnableGenericFetcher(z);
        }
        setMTag("x-audio-ng");
        TraceEvent.endSection("LynxAudioEngineView.createView");
        return r1;
    }
}
