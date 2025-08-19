package com.ss.android.ugc.aweme.commerce.sdk.mall.message;

import X.C1FB3;
import X.C1FB8;
import X.C1FBC;
import Y.AConsumerS137S0100000_50;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleMessage;
import com.ss.android.ugc.aweme.commerce.sdk.mall.message.MallMessageCenter;
import com.ss.android.ugc.aweme.commerce.sdk.mall.message.handler.MallTabMessageHandler;
import com.ss.android.ugc.aweme.commerce.sdk.mall.message.messagedeleagete.MallMessageDelegateV1;
import com.ss.android.ugc.aweme.commerce.sdk.mall.message.messagedeleagete.UpdateSceneEnum;
import com.ss.android.ugc.aweme.commerce.service.mallmessage.model.MallMessageInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MallMessageCenter implements C1FBC, IAccountService.ILoginOrLogoutListener {
    public static final MallMessageCenter a;
    public static final ConcurrentHashMap<String, ConcurrentLinkedQueue<String>> b;
    public static String c;
    public static final Lazy d;
    public static volatile boolean e;
    public static boolean f;
    public static boolean g;
    public static final MallMessageDelegateV1 h;
    public static final C1FB8 i;
    public static final List<C1FB3> j;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "MallMessageCenter";
    }

    static {
        MallMessageCenter mallMessageCenter = new MallMessageCenter();
        a = mallMessageCenter;
        b = new ConcurrentHashMap<>();
        c = "";
        d = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(300));
        h = new MallMessageDelegateV1(mallMessageCenter);
        i = new C1FB8(mallMessageCenter);
        j = new ArrayList();
    }

    public final void LJFF() {
        IAccountUserService iAccountUserServiceUserService;
        String curUserId;
        f = false;
        g = false;
        h.LIZIZ.LIZIZ.clear();
        i.LIZIZ.LIZIZ.clear();
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null && (iAccountUserServiceUserService = iAccountServiceLIZLLL.userService()) != null && (curUserId = iAccountUserServiceUserService.getCurUserId()) != null) {
            c = curUserId;
        }
    }

    public static void LIZLLL() {
        Unit unit;
        Map<String, ?> all;
        try {
            Keva keva = (Keva) d.getValue();
            if (keva != null && (all = keva.getAll()) != null) {
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof Object[]) {
                        for (Object obj : (Object[]) value) {
                            if (obj instanceof String) {
                                LIZIZ(entry.getKey(), (String) obj);
                            }
                        }
                    }
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.mes.mal8", "glocsto2me", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e2);
            Result.m1866constructorimpl(ResultKt.createFailure(e2));
        }
    }

    public final void LJ() {
        if (e) {
            return;
        }
        e = true;
        ((ArrayList) j).add(MallTabMessageHandler.LIZ);
        LJFF();
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null) {
            iAccountServiceLIZLLL.addLoginOrLogoutListener(this);
        }
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().observeOn(Schedulers.io()).subscribe(new AConsumerS137S0100000_50(new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.message.MallMessageCenter$initEnv$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    try {
                        MallMessageCenter mallMessageCenter = MallMessageCenter.a;
                        Keva keva = (Keva) MallMessageCenter.d.getValue();
                        if (keva != null) {
                            keva.clear();
                        }
                        for (Map.Entry<String, ConcurrentLinkedQueue<String>> entry : MallMessageCenter.b.entrySet()) {
                            MallMessageCenter mallMessageCenter2 = MallMessageCenter.a;
                            Keva keva2 = (Keva) MallMessageCenter.d.getValue();
                            if (keva2 != null) {
                                keva2.storeStringArray(entry.getKey(), (String[]) entry.getValue().toArray(new String[0]));
                            }
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.mes.MallMessageCenter$initEnv$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e2);
                        Result.m1866constructorimpl(ResultKt.createFailure(e2));
                    }
                }
                return Unit.INSTANCE;
            }
        }, 31));
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
            LIZLLL();
            return;
        }
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        if (iOExecutor == null) {
            return;
        }
        iOExecutor.execute(new Runnable() { // from class: X.1FBB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MallMessageCenter mallMessageCenter = MallMessageCenter.a;
                MallMessageCenter.LIZLLL();
            }
        });
    }

    public static String LIZJ(MallBubbleMessage mallBubbleMessage) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c);
        sb.append('_');
        sb.append(mallBubbleMessage.getMsgType());
        sb.append('_');
        sb.append(mallBubbleMessage.getMsgSubType());
        return StringBuilderCache.release(sb);
    }

    public static void LIZIZ(String str, String str2) {
        ConcurrentLinkedQueue<String> concurrentLinkedQueue;
        if (str2 != null) {
            try {
                if (str2.length() != 0 && str != null && str.length() != 0) {
                    ConcurrentHashMap<String, ConcurrentLinkedQueue<String>> concurrentHashMap = b;
                    if (concurrentHashMap.containsKey(str)) {
                        concurrentLinkedQueue = concurrentHashMap.get(str);
                        if (concurrentLinkedQueue != null) {
                            if (concurrentLinkedQueue.contains(str2)) {
                                return;
                            }
                            if (concurrentLinkedQueue.size() >= 10) {
                                concurrentLinkedQueue.poll();
                            }
                            concurrentLinkedQueue.offer(str2);
                        } else {
                            concurrentLinkedQueue = null;
                        }
                    } else {
                        concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                        concurrentLinkedQueue.offer(str2);
                        concurrentHashMap.put(str, concurrentLinkedQueue);
                    }
                    Result.m1866constructorimpl(concurrentLinkedQueue);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.mes.mal8", "ametca", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e2);
                Result.m1866constructorimpl(ResultKt.createFailure(e2));
            }
        }
    }

    @Override // X.C1FBC
    public final void LIZ(MallMessageInfo mallMessageInfo, MallBubbleMessage originalMessage, UpdateSceneEnum scene) {
        Intrinsics.checkNotNullParameter(originalMessage, "originalMessage");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Iterator it = ((ArrayList) j).iterator();
        while (it.hasNext()) {
            ((C1FB3) it.next()).LIZ(mallMessageInfo, originalMessage);
        }
        if (scene == UpdateSceneEnum.BACKLOG) {
            h.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i2, boolean z, int i3, User user) {
        if (z) {
            LJFF();
        }
    }
}
