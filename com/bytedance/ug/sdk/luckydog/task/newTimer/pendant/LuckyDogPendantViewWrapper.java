package com.bytedance.ug.sdk.luckydog.task.newTimer.pendant;

import X.C1139700fef;
import X.C1222370ho0;
import X.C20473814xB;
import X.C20476014xX;
import X.C20479514y6;
import X.C20489114ze;
import X.InterfaceC20481314yO;
import X.InterfaceC20488614zZ;
import X.InterfaceC204970152f;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.AbsLuckyDogPendantView;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantState;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt;
import com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LuckyDogPendantViewWrapper extends EmptyLifecycleCallback implements InterfaceC20481314yO, InterfaceC204970152f {
    public int a;
    public C20473814xB b;
    public String c;
    public JSONObject d;
    public volatile boolean g;
    public InterfaceC20488614zZ i;
    public LuckyTimerStatus e = LuckyTimerStatus.TASK_TIME_CREATED;
    public final ConcurrentHashMap<FrameLayout, AbsLuckyDogPendantView> f = new ConcurrentHashMap<>();
    public boolean h = true;

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
    }

    @Override // X.InterfaceC204970152f
    public final void onAccountBindUpdate() {
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", "onAccountBindUpdate() called;");
    }

    @Override // X.InterfaceC20481314yO
    public final void LIZLLL() {
        if (!this.g) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "releasePendant() 没init初始化，return");
            return;
        }
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", "releasePendant() called");
        if (!this.f.isEmpty()) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "releasePendant()");
            UIExtKt.ensureMainThread(new ALambdaS554S0200000_29(this, new ArrayList(this.f.values()), 13));
            this.f.clear();
        }
        LifecycleSDK.unRegisterAppLifecycleCallback(this);
    }

    public final void LJIJI() {
        C1139700fef c1139700fefLJ;
        int iLJI;
        C20489114ze c20489114zeLIZLLL;
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", "refreshPendantView() called;");
        C20473814xB c20473814xB = this.b;
        if (c20473814xB != null && (c20489114zeLIZLLL = c20473814xB.LIZLLL()) != null && c20489114zeLIZLLL.LJFF() && !LuckyDogApiConfigManager.INSTANCE.isLogin()) {
            Iterator<Map.Entry<FrameLayout, AbsLuckyDogPendantView>> it = this.f.entrySet().iterator();
            while (it.hasNext()) {
                AbsLuckyDogPendantView.refreshPendantView$default(it.next().getValue(), PendantState.NEED_LOGIN, 0, 2, null);
            }
        } else {
            if (this.e == LuckyTimerStatus.TASK_TIME_END) {
                Iterator<Map.Entry<FrameLayout, AbsLuckyDogPendantView>> it2 = this.f.entrySet().iterator();
                while (it2.hasNext()) {
                    AbsLuckyDogPendantView.refreshPendantView$default(it2.next().getValue(), PendantState.FINISHED, 0, 2, null);
                }
                return;
            }
            C20473814xB c20473814xB2 = this.b;
            if (c20473814xB2 != null && (c1139700fefLJ = c20473814xB2.LJ()) != null && (iLJI = c1139700fefLJ.LJI()) > 0) {
                Iterator<Map.Entry<FrameLayout, AbsLuckyDogPendantView>> it3 = this.f.entrySet().iterator();
                while (it3.hasNext()) {
                    it3.next().getValue().refreshPendantView(PendantState.COUNT_DOWN, iLJI - this.a);
                }
                return;
            }
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "refreshPendantView() targetS为0了，不进行更新");
        }
    }

    @Override // X.InterfaceC20481314yO
    public final void LJIILIIL(C1222370ho0 c1222370ho0) {
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", "hidePendant() called;");
        if (!this.g) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "hidePendant() 没init初始化，return");
        } else {
            UIExtKt.ensureMainThread(new ALambdaS566S0200000_41(this, c1222370ho0, 71));
        }
    }

    @Override // X.InterfaceC204970152f
    public final void onAccountRefresh(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAccountRefresh() called isLogin = ");
        sb.append(z);
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", StringBuilderCache.release(sb));
        LJIJI();
    }

    @Override // X.InterfaceC20481314yO
    public final void LJI(float f) {
        if (!this.g) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "updateTime() 没init初始化，return");
            return;
        }
        this.a = (int) f;
        LuckyTimerStatus luckyTimerStatus = this.e;
        LuckyTimerStatus luckyTimerStatus2 = LuckyTimerStatus.TASK_TIME_END;
        boolean z = true;
        if (luckyTimerStatus == luckyTimerStatus2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updatePendantAckedTime !isInit() isPendantFinished = ");
            if (this.e != luckyTimerStatus2) {
                z = false;
            }
            sb.append(z);
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", StringBuilderCache.release(sb));
            return;
        }
        LJIJI();
    }

    public final FrameLayout LJIJ(Activity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        try {
            Window window = activity.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.pen1.LuckyDogPendantViewWrapper", "gacroo", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", th.getLocalizedMessage());
            return null;
        }
    }

    @Override // X.InterfaceC20481314yO
    public final void LJIILJJIL(LuckyTimerStatus luckyTimerStatus) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateTimerStatus() called; status = ");
        sb.append(luckyTimerStatus);
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", StringBuilderCache.release(sb));
        if (!this.g) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "updateTimerStatus() 没init初始化，return");
            return;
        }
        this.e = luckyTimerStatus;
        int i = C20479514y6.LIZ[luckyTimerStatus.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4) {
                    LuckyDogLogger.i("LuckyDogPendantViewWrapper", "updateTimerStatus() 其他状态，不需要处理");
                    return;
                }
                LuckyDogLogger.i("LuckyDogPendantViewWrapper", "updateTimerStatus() 任务过期");
                Context appContext = LuckyDogApiConfigManager.INSTANCE.getAppContext();
                if (appContext == null || !LifecycleSDK.isAppForeground()) {
                    return;
                }
                ToastUtil.showToast(appContext, appContext.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11560b));
                return;
            }
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "updateTimerStatus() 任务完成");
            LJIJI();
            return;
        }
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", "updateTimerStatus() 展示倒计时状态");
        LJIJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cf  */
    @Override // X.InterfaceC20481314yO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final java.lang.String r17, final X.C1222370ho0 r18) {
        /*
            r16 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "showPendant() called; scene = "
            r1.append(r0)
            r15 = r17
            r1.append(r15)
            java.lang.String r0 = ", extra = "
            r1.append(r0)
            r11 = r18
            r1.append(r11)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r9 = "LuckyDogPendantViewWrapper"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r9, r0)
            r10 = r16
            boolean r0 = r10.g
            r8 = 0
            r3 = 1
            r4 = 0
            if (r0 != 0) goto L4d
            com.google.gson.Gson r0 = X.C1155680g4R.LIZ
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r0 = "scene"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r15)
            r2[r4] = r0
            java.lang.String r1 = "task_key"
            java.lang.String r0 = r10.c
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r3] = r0
            java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r2)
            java.lang.String r1 = "LuckyDogTimerComponent"
            java.lang.String r0 = "showPendant onCall, 没init初始化，return"
            X.C1155680g4R.LIZJ(r1, r0, r2, r8)
            return
        L4d:
            if (r11 == 0) goto L7c
            org.json.JSONObject r1 = r11.LIZIZ
            if (r1 == 0) goto L7c
            java.lang.String r0 = "cross_pendant"
            org.json.JSONObject r2 = r1.optJSONObject(r0)
            if (r2 == 0) goto L91
            java.lang.String r0 = "position"
            java.lang.String r5 = r2.optString(r0)
            if (r5 == 0) goto L91
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Throwable -> L7e
            r1.<init>()     // Catch: java.lang.Throwable -> L7e
            java.lang.Class<X.14zO> r0 = X.C20487514zO.class
            java.lang.Object r1 = r1.fromJson(r5, r0)     // Catch: java.lang.Throwable -> L7e
            java.lang.String r0 = "Gson().fromJson(\n       …ss.java\n                )"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)     // Catch: java.lang.Throwable -> L7e
            X.14zO r1 = (X.C20487514zO) r1     // Catch: java.lang.Throwable -> L7e
            android.widget.FrameLayout$LayoutParams r12 = X.C20486714zG.LIZ(r1)     // Catch: java.lang.Throwable -> L7e
            if (r12 == 0) goto L91
            goto La3
        L7c:
            r2 = r8
            goto L91
        L7e:
            r7 = move-exception
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "1"
            java.lang.String r1 = "c.b.ug.sd.luc.ta.newTimer.pen1.LuckyDogPendantViewWrapper"
            java.lang.String r0 = "pap"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r1, r0, r6, r5)
            java.lang.String r0 = r7.getLocalizedMessage()
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r9, r0)
        L91:
            X.14xB r0 = r10.b
            if (r0 == 0) goto L9f
            X.14ze r0 = r0.LIZLLL()
            if (r0 == 0) goto L9f
            X.14zO r8 = r0.LJIIIZ()
        L9f:
            android.widget.FrameLayout$LayoutParams r12 = X.C20486714zG.LIZ(r8)
        La3:
            kotlin.jvm.internal.Ref$IntRef r13 = new kotlin.jvm.internal.Ref$IntRef
            r13.<init>()
            r1 = -1
            if (r2 == 0) goto Lb1
            java.lang.String r0 = "view_index"
            int r1 = r2.optInt(r0, r1)
        Lb1:
            r13.element = r1
            kotlin.jvm.internal.Ref$ObjectRef r14 = new kotlin.jvm.internal.Ref$ObjectRef
            r14.<init>()
            if (r2 == 0) goto Lcf
            java.lang.String r0 = "style"
            int r0 = r2.optInt(r0, r4)
            if (r0 != r3) goto Lcf
            com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle r0 = com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle.ALL_RADIUS
        Lc4:
            r14.element = r0
            com.bytedance.ug.sdk.luckydog.task.newTimer.pendant.LuckyDogPendantViewWrapper$showPendant$1 r9 = new com.bytedance.ug.sdk.luckydog.task.newTimer.pendant.LuckyDogPendantViewWrapper$showPendant$1
            r9.<init>()
            com.bytedance.ug.sdk.luckydog.task.pendant.UIExtKt.ensureMainThread(r9)
            return
        Lcf:
            com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle r0 = com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle.NORMAL
            goto Lc4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.task.newTimer.pendant.LuckyDogPendantViewWrapper.LIZIZ(java.lang.String, X.0ho0):void");
    }

    @Override // X.InterfaceC20481314yO
    public final void LJIIJ(C20473814xB c20473814xB, JSONObject jSONObject, InterfaceC20488614zZ interfaceC20488614zZ) {
        float fOptLong;
        int iLIZ;
        C1139700fef c1139700fefLJ;
        String strLJFF;
        if (this.g) {
            LuckyDogLogger.i("LuckyDogPendantViewWrapper", "init() called; 已经初始化，return");
            return;
        }
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", "init() called; ");
        this.g = true;
        this.b = c20473814xB;
        this.c = c20473814xB.LJFF();
        this.d = jSONObject;
        this.i = interfaceC20488614zZ;
        LifecycleSDK.registerAppLifecycleCallback(this);
        LIZLLL();
        try {
            SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lucky_cache_increment_");
            C20473814xB c20473814xB2 = this.b;
            if (c20473814xB2 != null) {
                strLJFF = c20473814xB2.LJFF();
            } else {
                strLJFF = null;
            }
            sb.append(strLJFF);
            fOptLong = new JSONObject(sharePrefHelper.getPref(StringBuilderCache.release(sb), "")).optLong("cache_timer_interval", 0L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.newTimer.pen1.LuckyDogPendantViewWrapper", "getCacheIncTime", "java/lang/Exception", ProfileManager.VERSION);
            fOptLong = 0.0f;
        }
        int i = (int) fOptLong;
        C20473814xB c20473814xB3 = this.b;
        if (c20473814xB3 != null && (c1139700fefLJ = c20473814xB3.LJ()) != null) {
            iLIZ = c1139700fefLJ.LIZ();
        } else {
            iLIZ = 0;
        }
        this.a = iLIZ + i;
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", "init() finish");
        C20476014xX.LIZ(this);
    }
}
