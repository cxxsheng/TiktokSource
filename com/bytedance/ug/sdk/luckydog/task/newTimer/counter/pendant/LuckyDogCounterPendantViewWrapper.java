package com.bytedance.ug.sdk.luckydog.task.newTimer.counter.pendant;

import X.AbstractC20489414zh;
import X.C1222370ho0;
import X.C1234470i7W;
import X.C20473914xC;
import X.C20476014xX;
import X.C20484114yq;
import X.C20487514zO;
import X.C20489014zd;
import X.InterfaceC20481214yN;
import X.InterfaceC20488214zV;
import X.InterfaceC20488614zZ;
import X.InterfaceC204970152f;
import X.RunnableC20487414zN;
import X.RunnableC20487714zQ;
import X.RunnableC20487814zR;
import X.RunnableC20487914zS;
import X.RunnableC20488014zT;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.CounterPendantState;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.bytedance.ug.sdk.luckydog.task.newTimer.counter.pendant.LuckyDogCounterPendantViewWrapper;
import com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterPendantHideFrom;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTaskSourceType;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTaskStatus;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTimerStatus;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LuckyDogCounterPendantViewWrapper implements InterfaceC20481214yN, InterfaceC204970152f {
    public final RunnableC20488014zT A;
    public final RunnableC20487814zR B;
    public C20473914xC a;
    public JSONObject d;
    public volatile boolean f;
    public InterfaceC20488614zZ q;
    public InterfaceC20488214zV r;
    public final TransmitHandler s;

    /* renamed from: t, reason: collision with root package name */
    public int f8133t;
    public int u;
    public CounterPendantState v;
    public LuckyCounterTimerStatus w;
    public final RunnableC20487914zS x;
    public final RunnableC20487714zQ y;
    public final RunnableC20487414zN z;
    public final AtomicBoolean b = new AtomicBoolean(true);
    public int c = 10;
    public final ConcurrentHashMap<FrameLayout, AbstractC20489414zh> e = new ConcurrentHashMap<>();
    public LuckyCounterTaskSourceType g = LuckyCounterTaskSourceType.SCHEMA;
    public final AtomicBoolean h = new AtomicBoolean(false);
    public final AtomicBoolean i = new AtomicBoolean(false);
    public final AtomicBoolean j = new AtomicBoolean(false);
    public CounterPendantState k = CounterPendantState.UNKNOW;
    public final AtomicBoolean l = new AtomicBoolean(false);

    /* renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f8132m = new AtomicBoolean(false);
    public final AtomicBoolean n = new AtomicBoolean(false);
    public final AtomicBoolean o = new AtomicBoolean(false);
    public final AtomicBoolean p = new AtomicBoolean(false);

    @Override // X.InterfaceC204970152f
    public final void onAccountBindUpdate() {
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", "onAccountBindUpdate() called;");
    }

    @Override // X.InterfaceC20481214yN
    public final void LIZLLL() {
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", "releasePendant() called");
        if (!this.f) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "releasePendant() 没init初始化，return");
        } else if (!this.e.isEmpty()) {
            UIExtKt.ensureMainThread(new ALambdaS566S0200000_41(this, new ArrayList(this.e.keySet()), 70));
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.14zS] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.14zQ] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.14zN] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.14zT] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.14zR] */
    public LuckyDogCounterPendantViewWrapper() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyDogCounterPendantViewWrapper_<init>_mHandler");
        this.s = transmitHandler;
        this.u = 3;
        this.x = new Runnable() { // from class: X.14zS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.n.set(false);
                this.a.LJIIJJI(CounterPendantState.PENDANT_STATE_FINISH_FOLD);
            }
        };
        this.y = new Runnable() { // from class: X.14zQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.o.set(false);
                this.a.LJIIJJI(CounterPendantState.PENDANT_STATE_DESTROYED);
            }
        };
        this.z = new Runnable() { // from class: X.14zN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LuckyDogLogger.i("LuckyDogPendantViewWrapper", "引导展示完成 刷新pendant切换到其他状态");
                this.a.j.set(true);
                this.a.p.set(false);
                LuckyDogCounterPendantViewWrapper luckyDogCounterPendantViewWrapper = this.a;
                CounterPendantState counterPendantState = luckyDogCounterPendantViewWrapper.v;
                if (counterPendantState != null) {
                    luckyDogCounterPendantViewWrapper.LJIIJJI(counterPendantState);
                    this.a.v = null;
                } else {
                    luckyDogCounterPendantViewWrapper.LJIIJJI(CounterPendantState.UNKNOW);
                }
            }
        };
        this.A = new Runnable() { // from class: X.14zT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.l.set(false);
                this.a.LJIIJJI(CounterPendantState.PENDANT_STATE_TIMING_FOLD);
            }
        };
        this.B = new Runnable() { // from class: X.14zR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.f8132m.set(false);
                this.a.LJIIJJI(CounterPendantState.PENDANT_STATE_COUNTING_FOLD);
            }
        };
    }

    public final void LJIIJJI(CounterPendantState counterPendantState) {
        UIExtKt.ensureMainThread(new ALambdaS566S0200000_41(this, counterPendantState, 69));
    }

    public final void LIZJ(CounterPendantState counterPendantState) {
        int i = 0;
        if (StringsKt__StringsKt.contains$default((CharSequence) counterPendantState.getStr(), (CharSequence) "TIMING", false, 2, (Object) null)) {
            int i2 = this.c - this.f8133t;
            if (i2 >= 0) {
                i = i2;
            }
        } else {
            i = -1;
        }
        Iterator<Map.Entry<FrameLayout, AbstractC20489414zh>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZ(counterPendantState, i);
        }
    }

    public final FrameLayout LJ(Activity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        try {
            Window window = activity.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.counter.pen1.LuckyDogCounterPendantViewWrapper", "gacroo", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", th.getLocalizedMessage());
            return null;
        }
    }

    public final void LJFF(String str) {
        if (!TextUtils.isEmpty(str)) {
            boolean zOpenSchema = LuckyDogSDK.openSchema(LuckyDogApiConfigManager.INSTANCE.getAppContext(), str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("跳转结果 res = ");
            sb.append(zOpenSchema);
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", StringBuilderCache.release(sb));
            LJIILIIL("reward", zOpenSchema);
        }
        InterfaceC20488614zZ interfaceC20488614zZ = this.q;
        if (interfaceC20488614zZ != null) {
            interfaceC20488614zZ.LJIIJJI();
        }
    }

    @Override // X.InterfaceC204970152f
    public final void onAccountRefresh(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAccountRefresh() called isLogin = ");
        sb.append(z);
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", StringBuilderCache.release(sb));
        if (!this.f) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "releasePendant() 没init初始化，return");
        } else {
            LJIIJJI(CounterPendantState.UNKNOW);
        }
    }

    public static FrameLayout.LayoutParams LIZ(C20487514zO c20487514zO) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 19;
        if (c20487514zO == null) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "analyseLayoutParams() position 为空，走默认;");
            return layoutParams;
        }
        int iLJ = c20487514zO.LJ();
        int iLIZLLL = c20487514zO.LIZLLL();
        int iLIZ = c20487514zO.LIZ();
        int iLIZIZ = c20487514zO.LIZIZ();
        if (iLJ != -1) {
            layoutParams.gravity = 48;
            iLIZ = 0;
        } else if (iLIZ != -1) {
            layoutParams.gravity = 80;
            iLJ = 0;
        } else {
            layoutParams.gravity = 17;
            iLJ = 0;
            iLIZ = 0;
        }
        if (iLIZIZ != -1) {
            layoutParams.gravity |= 3;
            iLIZLLL = 0;
        } else if (iLIZLLL != -1) {
            layoutParams.gravity |= 5;
            iLIZIZ = 0;
        } else {
            layoutParams.gravity |= 3;
            iLIZIZ = 0;
            iLIZLLL = 0;
        }
        Activity topActivity = LifecycleSDK.getTopActivity();
        layoutParams.setMargins((int) UIUtils.dip2Px(topActivity, iLIZIZ), (int) UIUtils.dip2Px(topActivity, iLJ), (int) UIUtils.dip2Px(topActivity, iLIZLLL), (int) UIUtils.dip2Px(topActivity, iLIZ));
        return layoutParams;
    }

    @Override // X.InterfaceC20481214yN
    public final void LJI(float f) {
        if (!this.f) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "没init初始化，return");
            return;
        }
        if (this.i.get()) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "任务已经完成, 不再接受计时进度变更");
            return;
        }
        InterfaceC20488214zV interfaceC20488214zV = this.r;
        if (interfaceC20488214zV != null && interfaceC20488214zV.LIZLLL()) {
            LJIIL(CounterPendantState.PENDANT_STATE_COUNTING_UNFOLD);
            this.f8133t = (int) f;
            if (this.k == CounterPendantState.PENDANT_STATE_GUIDE) {
                this.v = CounterPendantState.PENDANT_STATE_TIMING_UNFOLD;
                LuckyDogLogger.i("LuckyDogPendantViewWrapper", "正在展示引导 不更新挂件UI");
            } else if (this.h.get() && this.k != CounterPendantState.PENDANT_STATE_TIMING_UNFOLD) {
                LJIIJJI(CounterPendantState.PENDANT_STATE_TIMING_FOLD);
            } else {
                LJIIJJI(CounterPendantState.PENDANT_STATE_TIMING_UNFOLD);
            }
        }
    }

    @Override // X.InterfaceC20481214yN
    public final void LJII(LuckyCounterTimerStatus luckyCounterTimerStatus) {
        InterfaceC20488214zV interfaceC20488214zV;
        if (!this.f) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "没init初始化，return");
            return;
        }
        if (this.i.get()) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "任务已经完成, 不再接受计时状态变更");
            return;
        }
        int i = C20484114yq.LIZIZ[luckyCounterTimerStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (this.w != luckyCounterTimerStatus) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("忽略不消费的计时状态变更: ");
                    sb.append(luckyCounterTimerStatus);
                    LuckyDogLogger.i("LuckyDogPendantViewWrapper", StringBuilderCache.release(sb));
                }
            } else {
                LuckyDogLogger.i("LuckyDogPendantViewWrapper", "接收计时补报通知, 判断是否刷新挂件计次态UI");
                CounterPendantState counterPendantState = this.k;
                if (counterPendantState == CounterPendantState.PENDANT_STATE_COUNTING_UNFOLD || counterPendantState == CounterPendantState.PENDANT_STATE_COUNTING_FOLD) {
                    LJIIJJI(counterPendantState);
                }
            }
        } else {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "接收计时上报完成通知, 判断是否刷新挂件计次态UI");
            this.f8133t = 0;
            if (this.k == CounterPendantState.PENDANT_STATE_GUIDE) {
                this.v = CounterPendantState.PENDANT_STATE_COUNTING_UNFOLD;
                LuckyDogLogger.i("LuckyDogPendantViewWrapper", "正在展示引导 不更新挂件UI");
                return;
            }
            this.h.set(false);
            InterfaceC20488214zV interfaceC20488214zV2 = this.r;
            if ((interfaceC20488214zV2 != null && interfaceC20488214zV2.LJI()) || ((interfaceC20488214zV = this.r) != null && interfaceC20488214zV.LIZLLL())) {
                LJIIL(CounterPendantState.PENDANT_STATE_TIMING_UNFOLD);
                LJIIJJI(CounterPendantState.PENDANT_STATE_COUNTING_UNFOLD);
            }
        }
        this.w = luckyCounterTimerStatus;
    }

    @Override // X.InterfaceC20481214yN
    public final void LJIIIIZZ(LuckyCounterTaskStatus luckyCounterTaskStatus) {
        InterfaceC20488614zZ interfaceC20488614zZ;
        if (!this.f) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "没init初始化，return");
            return;
        }
        if (this.i.get()) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "任务已经完成, 不再接受任务状态变更");
            return;
        }
        int i = C20484114yq.LIZJ[luckyCounterTaskStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("忽略不消费的任务状态变更: ");
                        sb.append(luckyCounterTaskStatus);
                        LuckyDogLogger.i("LuckyDogPendantViewWrapper", StringBuilderCache.release(sb));
                        return;
                    }
                    LuckyDogLogger.i("LuckyDogPendantViewWrapper", "updateTaskStatus() 任务最后一次任务上报失败");
                    return;
                }
                if (!this.i.get()) {
                    this.i.set(true);
                }
                if (this.k == CounterPendantState.PENDANT_STATE_GUIDE) {
                    this.j.set(true);
                }
                CounterPendantState counterPendantState = this.k;
                CounterPendantState counterPendantState2 = CounterPendantState.PENDANT_STATE_FINISH_UNFOLD;
                if (counterPendantState != counterPendantState2) {
                    LJIIL(null);
                    LJIIJJI(counterPendantState2);
                }
                if (!this.e.isEmpty() || (interfaceC20488614zZ = this.q) == null) {
                    return;
                }
                interfaceC20488614zZ.LJIIJJI();
                return;
            }
            InterfaceC20488614zZ interfaceC20488614zZ2 = this.q;
            if (interfaceC20488614zZ2 == null) {
                return;
            }
            interfaceC20488614zZ2.LJIIJJI();
            return;
        }
        Context appContext = LuckyDogApiConfigManager.INSTANCE.getAppContext();
        if (appContext != null && LifecycleSDK.isAppForeground()) {
            ToastUtil.showToast(appContext, appContext.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11560b));
        }
        InterfaceC20488614zZ interfaceC20488614zZ3 = this.q;
        if (interfaceC20488614zZ3 == null) {
            return;
        }
        interfaceC20488614zZ3.LJIIJJI();
    }

    public final void LJIIL(CounterPendantState counterPendantState) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleFoldCallbackRemove onCall, state:");
        sb.append(counterPendantState);
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", StringBuilderCache.release(sb));
        if (counterPendantState != null) {
            int i = C20484114yq.LJ[counterPendantState.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("忽略不消费的state:");
                    sb2.append(counterPendantState);
                    LuckyDogLogger.d("LuckyDogPendantViewWrapper", StringBuilderCache.release(sb2));
                    return;
                }
                LuckyDogLogger.i("LuckyDogPendantViewWrapper", "删除折叠Timing展开态挂件的runnable");
                this.l.set(false);
                QmiHandler.removeCallbacks2(this.s, this.A);
                return;
            }
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "删除折叠计次展开态挂件的runnable");
            this.f8132m.set(false);
            QmiHandler.removeCallbacks2(this.s, this.B);
            return;
        }
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", "清除所有delay的runnable");
        this.n.set(false);
        QmiHandler.removeCallbacks2(this.s, this.x);
        this.o.set(false);
        QmiHandler.removeCallbacks2(this.s, this.y);
        this.p.set(false);
        QmiHandler.removeCallbacks2(this.s, this.z);
        this.f8132m.set(false);
        QmiHandler.removeCallbacks2(this.s, this.B);
        this.l.set(false);
        QmiHandler.removeCallbacks2(this.s, this.A);
    }

    public final void LJIILIIL(String str, boolean z) {
        String strOptString;
        String strOptString2;
        int iLJIIIZ;
        int iLIZ;
        float fLIZJ;
        int i;
        C1234470i7W c1234470i7WLIZJ;
        try {
            JSONObject jSONObject = this.d;
            String strLIZLLL = null;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("activity_id");
            } else {
                strOptString = null;
            }
            JSONObject jSONObject2 = this.d;
            if (jSONObject2 != null) {
                strOptString2 = jSONObject2.optString("cross_token");
            } else {
                strOptString2 = null;
            }
            C20473914xC c20473914xC = this.a;
            if (c20473914xC != null) {
                strLIZLLL = c20473914xC.LIZLLL();
            }
            C20473914xC c20473914xC2 = this.a;
            if (c20473914xC2 != null) {
                iLJIIIZ = c20473914xC2.LJIIIZ();
            } else {
                iLJIIIZ = 0;
            }
            C20473914xC c20473914xC3 = this.a;
            if (c20473914xC3 != null) {
                iLIZ = c20473914xC3.LIZ();
            } else {
                iLIZ = 0;
            }
            C20473914xC c20473914xC4 = this.a;
            if (c20473914xC4 != null && (c1234470i7WLIZJ = c20473914xC4.LIZJ()) != null) {
                fLIZJ = c1234470i7WLIZJ.LIZJ();
            } else {
                fLIZJ = 0.0f;
            }
            float f = this.f8133t;
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            LuckyDogEventHelper.LIZIZ(strOptString, strLIZLLL, strOptString2, str, iLJIIIZ, iLIZ, fLIZJ, f, i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.counter.pen1.LuckyDogCounterPendantViewWrapper", "sendPendantClickEvent", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogPendantViewWrapper", th.getLocalizedMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    @Override // X.InterfaceC20481214yN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final java.lang.String r15, final X.C1222370ho0 r16) {
        /*
            r14 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "showPendant() called; scene = "
            r1.append(r0)
            r10 = r15
            r1.append(r10)
            java.lang.String r0 = ", extra = "
            r1.append(r0)
            r9 = r16
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r6 = "LuckyDogPendantViewWrapper"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r6, r0)
            r8 = r14
            boolean r0 = r8.f
            if (r0 != 0) goto L2b
            java.lang.String r0 = "没init初始化，return"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r6, r0)
            return
        L2b:
            r7 = 0
            if (r9 == 0) goto L5b
            org.json.JSONObject r1 = r9.LIZIZ
            if (r1 == 0) goto L5b
            java.lang.String r0 = "cross_pendant"
            org.json.JSONObject r4 = r1.optJSONObject(r0)
            if (r4 == 0) goto L70
            java.lang.String r0 = "position"
            java.lang.String r2 = r4.optString(r0)
            if (r2 == 0) goto L70
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Throwable -> L5d
            r1.<init>()     // Catch: java.lang.Throwable -> L5d
            java.lang.Class<X.14zO> r0 = X.C20487514zO.class
            java.lang.Object r1 = r1.fromJson(r2, r0)     // Catch: java.lang.Throwable -> L5d
            java.lang.String r0 = "Gson().fromJson(positionStr, Position::class.java)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)     // Catch: java.lang.Throwable -> L5d
            X.14zO r1 = (X.C20487514zO) r1     // Catch: java.lang.Throwable -> L5d
            android.widget.FrameLayout$LayoutParams r11 = LIZ(r1)     // Catch: java.lang.Throwable -> L5d
            if (r11 == 0) goto L70
            goto L82
        L5b:
            r4 = r7
            goto L70
        L5d:
            r5 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ug.sd.luc.ta.newTimer.counter.pen1.LuckyDogCounterPendantViewWrapper"
            java.lang.String r0 = "pap"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
            java.lang.String r0 = r5.getLocalizedMessage()
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r6, r0)
        L70:
            X.14xC r0 = r8.a
            if (r0 == 0) goto L7e
            X.14zd r0 = r0.LJII()
            if (r0 == 0) goto L7e
            X.14zO r7 = r0.LJIIJ()
        L7e:
            android.widget.FrameLayout$LayoutParams r11 = LIZ(r7)
        L82:
            r12 = -1
            if (r4 == 0) goto L8b
            java.lang.String r0 = "view_index"
            int r12 = r4.optInt(r0, r12)
        L8b:
            if (r4 == 0) goto La2
            java.lang.String r1 = "style"
            r0 = 0
            int r1 = r4.optInt(r1, r0)
            r0 = 1
            if (r1 != r0) goto La2
            com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle r13 = com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle.ALL_RADIUS
        L99:
            com.bytedance.ug.sdk.luckydog.task.newTimer.counter.pendant.LuckyDogCounterPendantViewWrapper$showPendant$1 r7 = new com.bytedance.ug.sdk.luckydog.task.newTimer.counter.pendant.LuckyDogCounterPendantViewWrapper$showPendant$1
            r7.<init>()
            com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt.ensureMainThread(r7)
            return
        La2:
            com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle r13 = com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle.NORMAL
            goto L99
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.task.newTimer.counter.pendant.LuckyDogCounterPendantViewWrapper.LIZIZ(java.lang.String, X.0ho0):void");
    }

    @Override // X.InterfaceC20481214yN
    public final void LJIIJ(String str, C1222370ho0 c1222370ho0, LuckyCounterPendantHideFrom luckyCounterPendantHideFrom) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hidePendant() called; scene: ");
        sb.append(str);
        sb.append(", extra: ");
        sb.append(c1222370ho0);
        sb.append(", from: ");
        sb.append(luckyCounterPendantHideFrom);
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", StringBuilderCache.release(sb));
        if (!this.f) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "没init初始化，return");
            return;
        }
        LJIIL(CounterPendantState.PENDANT_STATE_COUNTING_UNFOLD);
        LJIIL(CounterPendantState.PENDANT_STATE_TIMING_UNFOLD);
        if (C20484114yq.LIZ[luckyCounterPendantHideFrom.ordinal()] != 1) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "忽略不消费的隐藏挂件场景");
        } else {
            this.f8133t = 0;
        }
        UIExtKt.ensureMainThread(new ALambdaS566S0200000_41(this, c1222370ho0, 68));
    }

    @Override // X.InterfaceC20481214yN
    public final synchronized void LJIIIZ(C20473914xC c20473914xC, LuckyCounterTaskSourceType luckyCounterTaskSourceType, JSONObject jSONObject, InterfaceC20488614zZ interfaceC20488614zZ, InterfaceC20488214zV interfaceC20488214zV) {
        int iLIZJ;
        int iIntValue;
        C20489014zd c20489014zdLJII;
        Integer numValueOf;
        if (this.f) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "initCounterPendant() called; 已经初始化，return");
            return;
        }
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", "init() called; ");
        this.f = true;
        this.a = c20473914xC;
        C1234470i7W c1234470i7WLIZJ = c20473914xC.LIZJ();
        if (c1234470i7WLIZJ != null) {
            iLIZJ = c1234470i7WLIZJ.LIZJ();
        } else {
            iLIZJ = 10;
        }
        this.c = iLIZJ;
        this.d = jSONObject;
        this.q = interfaceC20488614zZ;
        this.r = interfaceC20488214zV;
        this.g = luckyCounterTaskSourceType;
        C20473914xC c20473914xC2 = this.a;
        if (c20473914xC2 == null || (c20489014zdLJII = c20473914xC2.LJII()) == null || (numValueOf = Integer.valueOf(c20489014zdLJII.LJFF())) == null || numValueOf.intValue() <= 0) {
            iIntValue = 3;
        } else {
            iIntValue = numValueOf.intValue();
        }
        this.u = iIntValue;
        LIZLLL();
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", "init() finish");
        C20476014xX.LIZ(this);
    }
}
