package com.bytedance.ug.sdk.luckydog.task.pendant;

import X.C1127650fLE;
import X.C1158070g8I;
import X.C1222370ho0;
import X.C20486514zE;
import X.InterfaceC1158080g8J;
import X.InterfaceC20481514yQ;
import X.InterfaceC20483814yn;
import X.RunnableC20484714yw;
import X.RunnableC20487614zP;
import android.R;
import android.app.Activity;
import android.text.TextUtils;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.AbsLuckyDogPendantView;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantModel;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantState;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle;
import com.bytedance.ug.sdk.luckydog.task.AppActivateTimerManager;
import com.bytedance.ug.sdk.luckydog.task.newTimer.ReShowCallback;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class LuckyDogPendantManager extends EmptyLifecycleCallback implements InterfaceC1158080g8J {
    public static volatile PendantModel a;
    public static final ConcurrentHashMap<FrameLayout, AbsLuckyDogPendantView> b;
    public static final TransmitHandler c;
    public static RunnableC20484714yw d;
    public static boolean e;
    public static final RunnableC20487614zP f;
    public static boolean g;
    public static final C1158070g8I h;
    public static boolean i;
    public static String j;
    public static C1222370ho0 k;
    public static InterfaceC20483814yn l;

    /* renamed from: m, reason: collision with root package name */
    public static boolean f8135m;
    public static final AtomicBoolean n;
    public static final String o;
    public static final LuckyDogPendantManager p;

    @Override // X.InterfaceC1158080g8J
    public final String getTaskKey() {
        return o;
    }

    public final boolean isInit() {
        String crossToken;
        PendantModel pendantModel = a;
        if (pendantModel != null) {
            crossToken = pendantModel.getCrossToken();
        } else {
            crossToken = null;
        }
        return LJIJJ(crossToken);
    }

    public final boolean LJIJJLI() {
        PendantModel pendantModel = a;
        if (pendantModel == null || pendantModel.getTargetTs() - pendantModel.getAckedTs() > 0) {
            return false;
        }
        return true;
    }

    static {
        LuckyDogPendantManager luckyDogPendantManager = new LuckyDogPendantManager();
        p = luckyDogPendantManager;
        b = new ConcurrentHashMap<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyDogPendantManager_<clinit>_mHandler");
        c = transmitHandler;
        f = RunnableC20487614zP.a;
        h = new C1158070g8I();
        j = "";
        n = new AtomicBoolean(false);
        o = "key_old_pendant";
        LifecycleSDK.registerAppLifecycleCallback(luckyDogPendantManager);
    }

    public final void LIZLLL() {
        ConcurrentHashMap<FrameLayout, AbsLuckyDogPendantView> concurrentHashMap = b;
        if (!concurrentHashMap.isEmpty()) {
            LuckyDogLogger.i("LuckyDogPendantManager", "releasePendant()");
            QmiHandler.removeCallbacks2(c, f);
            UIExtKt.ensureMainThread(new ALambdaS872S0100000_41(new ArrayList(concurrentHashMap.values()), 132));
            concurrentHashMap.clear();
            a = null;
            e = false;
            InterfaceC20481514yQ interfaceC20481514yQ = (InterfaceC20481514yQ) C1127650fLE.LIZ(InterfaceC20481514yQ.class);
            if (interfaceC20481514yQ != null) {
                interfaceC20481514yQ.LIZ(this);
            }
            n.set(false);
        }
    }

    public final void LJIL() {
        Integer numValueOf;
        Integer numValueOf2;
        Boolean requireLogin;
        int iIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshPendantView, pendantModel.ts = ");
        PendantModel pendantModel = a;
        if (pendantModel != null) {
            numValueOf = Integer.valueOf(pendantModel.getTargetTs());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", pendantModel.ackedTs = ");
        PendantModel pendantModel2 = a;
        if (pendantModel2 != null) {
            numValueOf2 = Integer.valueOf(pendantModel2.getAckedTs());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        LuckyDogLogger.i("LuckyDogPendantManager", StringBuilderCache.release(sb));
        PendantModel pendantModel3 = a;
        if (pendantModel3 != null) {
            requireLogin = pendantModel3.getRequireLogin();
        } else {
            requireLogin = null;
        }
        if (Intrinsics.areEqual(requireLogin, Boolean.TRUE) && !LuckyDogApiConfigManager.INSTANCE.isLogin()) {
            Iterator<Map.Entry<FrameLayout, AbsLuckyDogPendantView>> it = b.entrySet().iterator();
            while (it.hasNext()) {
                AbsLuckyDogPendantView.refreshPendantView$default(it.next().getValue(), PendantState.NEED_LOGIN, 0, 2, null);
            }
            return;
        }
        PendantModel pendantModel4 = a;
        if (pendantModel4 != null) {
            if (p.LJIJJLI()) {
                Iterator<Map.Entry<FrameLayout, AbsLuckyDogPendantView>> it2 = b.entrySet().iterator();
                while (it2.hasNext()) {
                    AbsLuckyDogPendantView.refreshPendantView$default(it2.next().getValue(), PendantState.FINISHED, 0, 2, null);
                }
                if (!g) {
                    AppActivateTimerManager.getInstance().checkUpload(false);
                    TransmitHandler transmitHandler = c;
                    RunnableC20487614zP runnableC20487614zP = f;
                    Integer exitDuration = pendantModel4.getExitDuration();
                    if (exitDuration != null) {
                        iIntValue = exitDuration.intValue();
                    } else {
                        iIntValue = 60;
                    }
                    transmitHandler.postDelayed(runnableC20487614zP, iIntValue * 1000);
                    g = true;
                    return;
                }
                return;
            }
            Iterator<Map.Entry<FrameLayout, AbsLuckyDogPendantView>> it3 = b.entrySet().iterator();
            while (it3.hasNext()) {
                it3.next().getValue().refreshPendantView(PendantState.COUNT_DOWN, pendantModel4.getTargetTs() - pendantModel4.getAckedTs());
            }
        }
    }

    @Override // X.InterfaceC1158080g8J
    public final boolean LJIILLIIL(String str) {
        i = true;
        return e;
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        if (LJIJJLI()) {
            LIZLLL();
        }
    }

    public static boolean LJIJJ(String str) {
        String crossToken;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        PendantModel pendantModel = a;
        if (pendantModel != null) {
            crossToken = pendantModel.getCrossToken();
        } else {
            crossToken = null;
        }
        return StringsKt__StringsJVMKt.equals$default(str, crossToken, false, 2, null);
    }

    public final void LJIJI(FrameLayout frameLayout) {
        AbsLuckyDogPendantView absLuckyDogPendantView;
        d = null;
        ConcurrentHashMap<FrameLayout, AbsLuckyDogPendantView> concurrentHashMap = b;
        if (concurrentHashMap.get(frameLayout) != null && (absLuckyDogPendantView = concurrentHashMap.get(frameLayout)) != null) {
            absLuckyDogPendantView.setVisibility(8);
        }
        C20486514zE.LIZJ.LIZJ(1);
    }

    public final FrameLayout LJIJ(Activity activity) {
        try {
            Window window = activity.getWindow();
            Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
            return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), R.id.content);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.ta.pen1.LuckyDogPendantManager", "gacroo", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJJIFFI(int i2) {
        LuckyDogLogger.i("LuckyDogPendantManager", "updatePendantAckedTime");
        if (isInit() && !LJIJJLI()) {
            PendantModel pendantModel = a;
            if (pendantModel != null) {
                pendantModel.setAckedTs(i2);
            }
            LJIL();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePendantAckedTime !isInit() isPendantFinished = ");
        sb.append(LJIJJLI());
        LuckyDogLogger.i("LuckyDogPendantManager", StringBuilderCache.release(sb));
    }

    public final synchronized void LJJ(boolean z, ReShowCallback reShowCallback) {
        l = reShowCallback;
        f8135m = z;
    }

    @Override // X.InterfaceC1158080g8J
    public final void LJIIIZ(String str, C1222370ho0 c1222370ho0) {
        JSONObject jSONObject;
        Object objOpt;
        if (c1222370ho0 != null && (jSONObject = c1222370ho0.LIZIZ) != null && (objOpt = jSONObject.opt("root")) != null && (objOpt instanceof FrameLayout)) {
            p.LJIJI((FrameLayout) objOpt);
        }
    }

    @Override // X.InterfaceC1158080g8J
    public final void LIZIZ(String str, C1222370ho0 c1222370ho0) {
        JSONObject jSONObject;
        Object objOpt;
        j = str;
        k = c1222370ho0;
        if (c1222370ho0 != null && (jSONObject = c1222370ho0.LIZIZ) != null && (objOpt = jSONObject.opt("root")) != null) {
            Object objOpt2 = jSONObject.opt("params");
            int iOptInt = jSONObject.optInt("viewIndex", -1);
            Object objOpt3 = jSONObject.opt("style");
            if (objOpt3 != null && (objOpt3 instanceof PendantStyle) && (objOpt instanceof FrameLayout)) {
                if (objOpt2 == null) {
                    p.LJJI((FrameLayout) objOpt, null, iOptInt, (PendantStyle) objOpt3);
                } else {
                    if (!(objOpt2 instanceof FrameLayout.LayoutParams)) {
                        return;
                    }
                    p.LJJI((FrameLayout) objOpt, (FrameLayout.LayoutParams) objOpt2, iOptInt, (PendantStyle) objOpt3);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a7 A[Catch: all -> 0x01ab, TRY_LEAVE, TryCatch #0 {all -> 0x01ab, blocks: (B:75:0x01a7, B:72:0x0199, B:74:0x019f), top: B:96:0x0199 }] */
    /* JADX WARN: Type inference failed for: r0v82, types: [X.14yw] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(final android.widget.FrameLayout r18, android.widget.FrameLayout.LayoutParams r19, final int r20, final com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle r21) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckydog.task.pendant.LuckyDogPendantManager.LJJI(android.widget.FrameLayout, android.widget.FrameLayout$LayoutParams, int, com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle):void");
    }
}
