package com.ss.android.ugc.aweme.feed.lpp2fastspeed;

import X.C0UMS;
import X.C1669300tQr;
import X.HandlerC1669650tRQ;
import X.InterfaceC1669370tQy;
import X.InterfaceC1669660tRR;
import X.InterfaceC1669670tRS;
import X.InterfaceC2195308c8;
import android.content.Context;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPP2FastSpeedConfig;
import com.ss.android.ugc.aweme.feed.lpp2fastspeed.LPPToFastSpeedHelper;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LPPToFastSpeedHelper implements View.OnTouchListener {
    public final VideoItemParams a;
    public final Scene b;
    public final InterfaceC1669670tRS c;
    public final Lazy d;
    public boolean e;
    public MotionEvent f;
    public float g;
    public float h;
    public boolean i;
    public boolean j;
    public final Integer[] k;
    public final HandlerC1669650tRQ l;

    /* renamed from: m, reason: collision with root package name */
    public final C1669300tQr f9912m;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Scene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scene[] $VALUES;
        public static final Scene FEED;
        public static final Scene PANEL;

        public static EnumEntries<Scene> getEntries() {
            return $ENTRIES;
        }

        public static Scene[] values() {
            return (Scene[]) $VALUES.clone();
        }

        static {
            Scene scene = new Scene("FEED", 0);
            FEED = scene;
            Scene scene2 = new Scene("PANEL", 1);
            PANEL = scene2;
            Scene[] sceneArr = {scene, scene2};
            $VALUES = sceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        }

        public static Scene valueOf(String str) {
            return (Scene) Enum.valueOf(Scene.class, str);
        }

        public Scene(String str, int i) {
        }
    }

    public final void LIZ() {
        this.e = false;
        this.i = false;
        InterfaceC1669660tRR interfaceC1669660tRR = (InterfaceC1669660tRR) this.d.getValue();
        if (interfaceC1669660tRR != null) {
            interfaceC1669660tRR.LLFII();
        }
        QmiHandler.removeCallbacksAndMessages2(this.l, null);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent event) {
        Float fValueOf;
        View rootView;
        InterfaceC1669660tRR interfaceC1669660tRR;
        Intrinsics.checkNotNullParameter(event, "event");
        this.f = event;
        if (event.getActionMasked() == 0) {
            this.g = event.getX();
            this.h = event.getY();
        }
        boolean z = true;
        if (this.b == Scene.PANEL && event.getActionMasked() == 0) {
            LIZ();
            int iLIZ = C0UMS.LIZ();
            HandlerC1669650tRQ handlerC1669650tRQ = this.l;
            long j = iLIZ;
            handlerC1669650tRQ.sendMessageDelayed(Message.obtain(handlerC1669650tRQ, 0), j);
            HandlerC1669650tRQ handlerC1669650tRQ2 = this.l;
            handlerC1669650tRQ2.sendMessageDelayed(Message.obtain(handlerC1669650tRQ2, 1), LPP2FastSpeedConfig.LIZIZ() + j);
            return true;
        }
        if (this.b == Scene.FEED && !this.j && !this.i) {
            return false;
        }
        if (event.getActionMasked() != 1 && event.getActionMasked() != 3) {
            z = false;
        }
        if (this.i) {
            InterfaceC2195308c8 interfaceC2195308c8 = this.a.mFeedUGView;
            if (interfaceC2195308c8 != null && (rootView = interfaceC2195308c8.getRootView()) != null && (interfaceC1669660tRR = (InterfaceC1669660tRR) this.d.getValue()) != null) {
                interfaceC1669660tRR.LLIZ(event, rootView);
            }
        } else if (z) {
            LIZ();
            this.c.LIZ("actionFinished");
        }
        if (event.getActionMasked() != 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFeedLongPressLayoutTouch: ");
            sb.append(MotionEvent.actionToString(event.getActionMasked()));
            sb.append(", cur y: ");
            MotionEvent motionEvent = this.f;
            if (motionEvent != null) {
                fValueOf = Float.valueOf(motionEvent.getY());
            } else {
                fValueOf = null;
            }
            sb.append(fValueOf);
            sb.append(", speedMode: ");
            sb.append(this.i);
            StringBuilderCache.release(sb);
        }
        if (z) {
            InterfaceC1669660tRR interfaceC1669660tRR2 = (InterfaceC1669660tRR) this.d.getValue();
            if (interfaceC1669660tRR2 != null) {
                interfaceC1669660tRR2.LLFII();
            }
            this.i = false;
            this.j = false;
            this.f = null;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.ss.android.ugc.aweme.feed.lpp2fastspeed.LPPToFastSpeedHelper$fastSpeedTriggerConfig$1] */
    public LPPToFastSpeedHelper(VideoItemParams videoItemParams, Scene scene, InterfaceC1669670tRS stateCallBack) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(stateCallBack, "stateCallBack");
        this.a = videoItemParams;
        this.b = scene;
        this.c = stateCallBack;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 328));
        this.k = new Integer[]{0, 2};
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.0tRQ
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                View rootView;
                String str;
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                if (i != 0) {
                    if (i == 1) {
                        LPPToFastSpeedHelper lPPToFastSpeedHelper = this.r;
                        InterfaceC2195308c8 interfaceC2195308c8 = lPPToFastSpeedHelper.a.mFeedUGView;
                        if (interfaceC2195308c8 != null) {
                            rootView = interfaceC2195308c8.getRootView();
                        } else {
                            rootView = null;
                        }
                        MotionEvent motionEvent = lPPToFastSpeedHelper.f;
                        if (rootView != null && motionEvent != null) {
                            if (lPPToFastSpeedHelper.b == LPPToFastSpeedHelper.Scene.FEED) {
                                str = "long_press_after_press";
                            } else {
                                str = "long_press_stop_after_press";
                            }
                            C1669300tQr c1669300tQr = lPPToFastSpeedHelper.f9912m;
                            c1669300tQr.LJI = str;
                            c1669300tQr.LJ = 0;
                            InterfaceC1669660tRR interfaceC1669660tRR = (InterfaceC1669660tRR) lPPToFastSpeedHelper.d.getValue();
                            if (interfaceC1669660tRR != null) {
                                interfaceC1669660tRR.O(lPPToFastSpeedHelper.f9912m);
                            }
                            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), lPPToFastSpeedHelper.g, lPPToFastSpeedHelper.h, motionEvent.getMetaState());
                            motionEventObtain.setAction(0);
                            Intrinsics.checkNotNull(motionEventObtain);
                            InterfaceC1669660tRR interfaceC1669660tRR2 = (InterfaceC1669660tRR) lPPToFastSpeedHelper.d.getValue();
                            if (interfaceC1669660tRR2 != null) {
                                interfaceC1669660tRR2.LLIZ(motionEventObtain, rootView);
                            }
                            lPPToFastSpeedHelper.i = true;
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.r.c.LIZIZ();
            }
        };
        QmiHandler.setName2(transmitHandler, "LPPToFastSpeedHelper_<init>_handler");
        this.l = (HandlerC1669650tRQ) transmitHandler;
        C1669300tQr c1669300tQr = new C1669300tQr(new InterfaceC1669370tQy() { // from class: com.ss.android.ugc.aweme.feed.lpp2fastspeed.LPPToFastSpeedHelper$fastSpeedTriggerConfig$1
            @Override // X.InterfaceC1669370tQy
            public final void LIZ() {
                LPPToFastSpeedHelper lPPToFastSpeedHelper = this.LIZ;
                if (!lPPToFastSpeedHelper.e) {
                    lPPToFastSpeedHelper.e = true;
                    lPPToFastSpeedHelper.c.LIZ("onCancelRunnable");
                }
            }

            @Override // X.InterfaceC1669370tQy
            public final void LIZIZ(boolean z) {
                String str;
                if (z) {
                    this.LIZ.f9912m.LJI = "long_press_after_press_locking";
                    return;
                }
                LPPToFastSpeedHelper lPPToFastSpeedHelper = this.LIZ;
                if (lPPToFastSpeedHelper.b == LPPToFastSpeedHelper.Scene.FEED) {
                    str = "long_press_after_press";
                } else {
                    str = "long_press_stop_after_press";
                }
                lPPToFastSpeedHelper.f9912m.LJI = str;
            }

            @Override // X.InterfaceC1669370tQy
            public final void LIZJ(boolean z) {
                PopupToast popupToastLIZLLL;
                if (z) {
                    this.LIZ.c.LIZJ();
                    return;
                }
                Context context = this.LIZ.a.fragment.getContext();
                if (context == null || (popupToastLIZLLL = DuxToastV2.INSTANCE.LIZLLL(context, "当前作品不支持倍速播放", true, AFLambdaS378S0000000_20.get$arr$(130))) == null) {
                    return;
                }
                popupToastLIZLLL.makeShow(3000, 48);
            }
        });
        c1669300tQr.LIZJ = true;
        c1669300tQr.LIZLLL = true;
        c1669300tQr.LJFF = false;
        this.f9912m = c1669300tQr;
    }
}
