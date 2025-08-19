package com.ss.android.ugc.aweme.user;

import X.C0VHP;
import X.C0VM7;
import X.C0VMP;
import X.C0VMS;
import X.C0VMU;
import X.C0VMW;
import X.C0VVW;
import X.C0VVX;
import X.C1277010jE8;
import X.C800580VLx;
import X.C800590VLy;
import X.C800620VMb;
import X.C818850VxY;
import X.RunnableC499440JbX;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.lark.EnterpriseUserKeva;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginSuccessThreadPart2Experiment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.user.UserManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS195S1100000_19;
import kotlin.jvm.internal.ALambdaS293S0300000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes13.dex */
public final class UserManager implements WeakHandler.IHandler {
    public static final String c;
    public final List<IAccountUserService.IAccountUserChangeListener> a = new CopyOnWriteArrayList();
    public final WeakHandler b;

    public final String LIZJ() {
        C0VMP c0vmp = C0VMP.LJIIIIZZ;
        return C0VMP.LJIIIIZZ.LIZJ();
    }

    public final boolean LJ() {
        return !LJFF(LIZJ());
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        sb.append("/aweme/v1/check/in/");
        c = StringBuilderCache.release(sb);
    }

    public UserManager() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "UserManager_<init>_mHandler");
        this.b = weakHandler;
    }

    public final User LIZIZ() {
        C0VMP c0vmp = C0VMP.LJIIIIZZ;
        C0VMP c0vmp2 = C0VMP.LJIIIIZZ;
        String strLIZJ = c0vmp2.LIZJ();
        c0vmp2.LJFF.lock();
        try {
            User userLJFF = c0vmp2.LIZLLL.LJFF(strLIZJ);
            if (userLJFF == null) {
                userLJFF = c0vmp2.LIZ(c0vmp2.LIZJ());
            }
            return userLJFF;
        } finally {
            c0vmp2.LJFF.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e A[Catch: all -> 0x005a, TRY_LEAVE, TryCatch #0 {all -> 0x005a, blocks: (B:9:0x0022, B:11:0x002c, B:13:0x0036, B:15:0x003e), top: B:21:0x0022 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0VVW LIZLLL() {
        /*
            X.0VMP r3 = X.C0VMP.LJIIIIZZ
            java.lang.String r4 = r3.LIZJ()
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            r2 = 1
            if (r0 == 0) goto L1d
            X.0VMc r0 = X.C800630VMc.LIZ
            r0.getClass()
            int r0 = X.C800630VMc.LIZIZ
            r0 = r0 & 1
            if (r0 != r2) goto L1d
            X.0VVW r1 = X.C0VVW.LJIIIZ
            return r1
        L1d:
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r3.LJFF
            r0.lock()
            X.0VMV r0 = r3.LJ     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r1 = r0.LJFF(r4)     // Catch: java.lang.Throwable -> L5a
            X.0VVW r1 = (X.C0VVW) r1     // Catch: java.lang.Throwable -> L5a
            if (r1 != 0) goto L54
            X.0VMU r0 = r3.LIZLLL     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r1 = r0.LJFF(r4)     // Catch: java.lang.Throwable -> L5a
            com.ss.android.ugc.aweme.profile.model.User r1 = (com.ss.android.ugc.aweme.profile.model.User) r1     // Catch: java.lang.Throwable -> L5a
            if (r1 == 0) goto L3e
            X.0VVW r0 = X.C0VVW.LJIIIZ     // Catch: java.lang.Throwable -> L5a
            X.0VVW r1 = X.C0VVX.LIZ(r1)     // Catch: java.lang.Throwable -> L5a
            if (r1 != 0) goto L54
        L3e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r0 = "getLocalUser is null, uid = "
            r1.append(r0)     // Catch: java.lang.Throwable -> L5a
            r1.append(r4)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L5a
            r0 = -1
            X.C0VHP.LJIIIZ(r2, r2, r0, r1)     // Catch: java.lang.Throwable -> L5a
            X.0VVW r1 = X.C0VVW.LJIIIZ     // Catch: java.lang.Throwable -> L5a
        L54:
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r3.LJFF
            r0.unlock()
            return r1
        L5a:
            r1 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r3.LJFF
            r0.unlock()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.user.UserManager.LIZLLL():X.0VVW");
    }

    public final void LJI() {
        this.b.post(new RunnableC499440JbX(new ALambdaS544S0200000_19(this, (UserManager) new ArrayList(this.a), (List<? extends IAccountUserService.IAccountUserChangeListener>) 92)));
        LIZ(LIZJ());
        C800590VLy.LIZ.erase(C800590VLy.LIZ());
        C800580VLx.LIZ.erase(C800580VLx.LIZ());
        Keva.getRepo("aweme_verify_info").clear();
        Keva.getRepo("password_status").clear();
    }

    public static boolean LJFF(String str) {
        if (str == null || str.length() == 0 || TextUtils.equals(str, "0")) {
            return true;
        }
        return false;
    }

    public final void LIZ(final String str) {
        if (LJFF(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call delete user ");
        sb.append(str);
        AccountLog.LIZIZ(StringBuilderCache.release(sb));
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0VL2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C0VMP c0vmp = C0VMP.LJIIIIZZ;
                    String str2 = str;
                    Intrinsics.checkNotNull(str2);
                    c0vmp.LIZIZ(str2);
                    Lazy lazy = EnterpriseUserKeva.LIZ;
                    String uid = str;
                    Intrinsics.checkNotNullParameter(uid, "uid");
                    EnterpriseUserKeva.LJFF(uid, "");
                    AccountLog.LIZIZ("delete user[" + str + ']');
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.us.UserManager$delete$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(final User user) {
        C0VMP c0vmp = C0VMP.LJIIIIZZ;
        c0vmp.getClass();
        Intrinsics.checkNotNullParameter(user, "user");
        c0vmp.LJI.lock();
        try {
            String uid = user.getUid();
            if (uid == null) {
                uid = "";
            }
            c0vmp.LJ(uid);
            C0VVW c0vvw = C0VVW.LJIIIZ;
            C0VVW c0vvwLIZ = C0VVX.LIZ(user);
            try {
                IMProxy.get().getContactService().LJJL(user);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.us.ca.use43", "saus", "java/lang/Throwable", ProfileManager.VERSION);
            }
            C0VMU c0vmu = c0vmp.LIZLLL;
            synchronized (c0vmu) {
                c0vmu.LIZJ = true;
                c0vmu.LIZIZ = uid;
                c0vmu.LIZ = user;
            }
            c0vmp.LJ.LJIIIZ(c0vvwLIZ, uid);
            c0vmp.LJI.unlock();
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0VMO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String uid2;
                    UserManager userManager = this.a;
                    User user2 = user;
                    userManager.getClass();
                    try {
                        C0VMP c0vmp2 = C0VMP.LJIIIIZZ;
                        c0vmp2.LIZLLL.LIZJ();
                        c0vmp2.LJ.LIZJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("save user[");
                        sb.append(user2.getUid());
                        sb.append(']');
                        AccountLog.LIZIZ(StringBuilderCache.release(sb));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.us.use48", "fluus", "java/lang/Exception", ProfileManager.VERSION);
                        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("saveUserAsync has some exception -");
                        if (user2 == null || (uid2 = user2.getUid()) == null) {
                            uid2 = "";
                        }
                        sb2.append(uid2);
                        sb2.append(", ex=");
                        sb2.append(e.getStackTrace());
                        eventJsonBuilderNewBuilder.addValuePair("errorDesc", StringBuilderCache.release(sb2));
                        eventJsonBuilderNewBuilder.addValuePair("errorCode", (Integer) 2);
                        TerminalMonitor.monitorStatusRate("monitor_save_user", 1, eventJsonBuilderNewBuilder.build());
                        EnsureManager.ensureNotReachHere(e);
                    }
                }
            });
        } catch (Throwable th2) {
            c0vmp.LJI.unlock();
            throw th2;
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        if (i == 113) {
            Object obj = msg.obj;
            if (obj instanceof ApiServerException) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check in failed:");
                sb.append(((ApiServerException) obj).getErrorMsg());
                AccountLog.LIZIZ(StringBuilderCache.release(sb));
                return;
            }
        }
        if (i == 112) {
            Object obj2 = msg.obj;
            if (!(obj2 instanceof User)) {
                return;
            }
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            Object obj3 = msg.obj;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            LJIIJ((User) obj2, ((User) obj3).getUpdateUserFrom());
            return;
        }
        if (i != 127) {
            return;
        }
        Object obj4 = msg.obj;
        if (obj4 instanceof User) {
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            Object obj5 = msg.obj;
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            LJIIJ((User) obj4, ((User) obj5).getUpdateUserFrom());
            return;
        }
        AccountLog.LIZIZ("account correct error when request profile/self");
        C0VM7.LIZ.getClass();
        String strLIZ = C0VM7.LIZ();
        String str = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId != null) {
            str = curUserId;
        }
        C0VMW.LIZIZ(strLIZ, str, "account_user_sync_error_correct", "profile/self request error", false);
        C0VMW.LIZJ();
    }

    public final void LJII(User user, User user2) {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notify user update ");
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(' ');
        sb.append(user2.getUid());
        StringBuilderCache.release(sb);
        this.b.post(new RunnableC499440JbX(new ALambdaS293S0300000_19(this, user, user2, 16)));
    }

    public final void LJIIIZ(User user, boolean z) {
        String uid;
        String str = "";
        if (user != null && !TextUtils.isEmpty(user.getUid())) {
            User userLIZIZ = LIZIZ();
            String str2 = String.format("update cur user: oldUser(%s-%b) newUser(%s-%b)", Arrays.copyOf(new Object[]{userLIZIZ.getUid(), Boolean.valueOf(userLIZIZ.isPhoneBinded()), user.getUid(), Boolean.valueOf(user.isPhoneBinded())}, 4));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            AccountLog.LIZ(6, "AccountAlogHelper-UserStore", str2);
            if (!user.isPhoneBinded()) {
                String stackTraceString = Log.getStackTraceString(new Exception());
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                AccountLog.LIZ(6, "AccountAlogHelper-UserStore", stackTraceString);
            }
            C0VMP c0vmp = C0VMP.LJIIIIZZ;
            String uid2 = user.getUid();
            if (uid2 != null) {
                str = uid2;
            }
            synchronized (c0vmp) {
                c0vmp.LIZJ = str;
                c0vmp.LIZ.edit().putString("latest_logged_in_uid_list", str).apply();
            }
            C0VMS.LJ(user.getIsSyncToutiao() ? 1 : 0);
            LJIIIIZZ(user);
            if (z) {
                if (!AccountLoginSuccessThreadPart2Experiment.LIZIZ()) {
                    this.b.post(new RunnableC499440JbX(new ALambdaS544S0200000_19(this, user, 89)));
                } else {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new UserManager$notifyUserLoginInMainThread$1(this, user, null), 2, null);
                }
            } else {
                this.b.post(new RunnableC499440JbX(new ALambdaS293S0300000_19(this, userLIZIZ, user, 15)));
            }
            String str3 = "null";
            if (Intrinsics.areEqual(user.getUid(), c0vmp.LIZLLL())) {
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("errorCode", (Integer) 0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("save user success: ");
                String uid3 = user.getUid();
                if (uid3 == null) {
                    uid3 = "null";
                }
                sb.append(uid3);
                eventJsonBuilderNewBuilder.addValuePair("errorDesc", StringBuilderCache.release(sb));
                TerminalMonitor.monitorStatusRate("monitor_save_user", 0, eventJsonBuilderNewBuilder.build());
                EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder2.addValuePair("errorCode", (Integer) 0);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("save user success: ");
                String uid4 = user.getUid();
                if (uid4 != null) {
                    str3 = uid4;
                }
                sb2.append(str3);
                eventJsonBuilderNewBuilder2.addValuePair("errorDesc", StringBuilderCache.release(sb2));
                Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder2.build()), "toString(...)");
                return;
            }
            EventJsonBuilder eventJsonBuilderNewBuilder3 = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder3.addValuePair("errorCode", (Integer) 3);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("save user failed: user.uid = ");
            String uid5 = user.getUid();
            if (uid5 == null) {
                uid5 = "null";
            }
            sb3.append(uid5);
            sb3.append(", getLastUid = ");
            sb3.append(c0vmp.LIZLLL());
            eventJsonBuilderNewBuilder3.addValuePair("errorDesc", StringBuilderCache.release(sb3));
            TerminalMonitor.monitorStatusRate("monitor_save_user", 1, eventJsonBuilderNewBuilder3.build());
            EventJsonBuilder eventJsonBuilderNewBuilder4 = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder4.addValuePair("errorCode", (Integer) 3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("save user failed: user.uid = ");
            String uid6 = user.getUid();
            if (uid6 != null) {
                str3 = uid6;
            }
            sb4.append(str3);
            sb4.append(", getLastUid = ");
            sb4.append(c0vmp.LIZLLL());
            eventJsonBuilderNewBuilder4.addValuePair("errorDesc", StringBuilderCache.release(sb4));
            Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder4.build()), "toString(...)");
            return;
        }
        AccountLog.LIZIZ("set empty user");
        EventJsonBuilder eventJsonBuilderNewBuilder5 = EventJsonBuilder.newBuilder();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("empty user -");
        if (user != null && (uid = user.getUid()) != null) {
            str = uid;
        }
        sb5.append(str);
        eventJsonBuilderNewBuilder5.addValuePair("errorDesc", StringBuilderCache.release(sb5));
        eventJsonBuilderNewBuilder5.addValuePair("errorCode", (Integer) 1);
        TerminalMonitor.monitorStatusRate("monitor_save_user", 1, eventJsonBuilderNewBuilder5.build());
    }

    public final void LJIIJ(User user, String str) {
        AccountLog.LIZJ("UserManager", "upd user start");
        if (user != null && !TextUtils.isEmpty(user.getUid())) {
            User userLIZIZ = LIZIZ();
            String str2 = String.format("update cur user: oldUser(%s-%b) newUser(%s-%b)", Arrays.copyOf(new Object[]{LIZIZ().getUid(), Boolean.valueOf(LIZIZ().isPhoneBinded()), user.getUid(), Boolean.valueOf(user.isPhoneBinded())}, 4));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            AccountLog.LIZ(6, "AccountAlogHelper-UserStore", str2);
            if (!user.isPhoneBinded()) {
                String stackTraceString = Log.getStackTraceString(new Exception());
                Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                AccountLog.LIZ(6, "AccountAlogHelper-UserStore", stackTraceString);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update user [");
            sb.append(userLIZIZ.getUid());
            sb.append("][");
            sb.append(user.getUid());
            sb.append(']');
            AccountLog.LIZIZ(StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(user.getUid())) {
                C0VMP c0vmp = C0VMP.LJIIIIZZ;
                if (!TextUtils.equals(c0vmp.LIZLLL(), user.getUid())) {
                    String uid = user.getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    synchronized (c0vmp) {
                        c0vmp.LIZJ = uid;
                        c0vmp.LIZ.edit().putString("latest_logged_in_uid_list", uid).apply();
                    }
                }
            }
            if (!Intrinsics.areEqual(user.getUid(), userLIZIZ.getUid())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("old uid is ");
                sb2.append(userLIZIZ.getUid());
                sb2.append(", new uid is ");
                sb2.append(user.getUid());
                C0VHP.LIZLLL(0, 0, StringBuilderCache.release(sb2));
            } else {
                C0VHP.LIZLLL(0, 0, "");
            }
            C0VMS.LJ(user.getIsSyncToutiao() ? 1 : 0);
            LJIIIIZZ(user);
            C0VMW.LIZ(str);
            ALambdaS293S0300000_19 aLambdaS293S0300000_19 = new ALambdaS293S0300000_19(userLIZIZ, user, this, 17);
            Nunki nunki = C818850VxY.LIZ;
            if (nunki.LJIIIIZZ && nunki.LJII) {
                if (!C800620VMb.LIZ()) {
                    aLambdaS293S0300000_19.invoke();
                    return;
                } else {
                    C1277010jE8.LIZLLL(aLambdaS293S0300000_19, new ALambdaS195S1100000_19("userinfo_update", aLambdaS293S0300000_19, 14));
                    return;
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("nunki is not working!!!hasInit:");
            sb3.append(nunki.LJII);
            NunkiLog.LIZIZ(StringBuilderCache.release(sb3));
            aLambdaS293S0300000_19.invoke();
            return;
        }
        AccountLog.LIZJ("UserManager", "call update user, but user is null");
        C0VHP.LIZLLL(1, -1000, "User is null");
        EnsureManager.ensureNotReachHere();
    }
}
