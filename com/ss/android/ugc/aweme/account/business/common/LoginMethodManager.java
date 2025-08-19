package com.ss.android.ugc.aweme.account.business.common;

import X.C00CT;
import X.C0VIH;
import X.C800460VLl;
import Y.AComparatorS72S0000000_19;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.account.business.experiment.AccountColdStartANRSettings;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.CommonUserInfo;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS70S1000000_19;
import kotlin.jvm.internal.ALambdaS89S0110000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes13.dex */
public final class LoginMethodManager {
    public static final LoginMethodManager LIZ = new LoginMethodManager();
    public static final int LIZIZ;
    public static List<BaseLoginMethod> LIZJ;
    public static final Map<String, PhoneNumberUtil.PhoneNumber> LIZLLL;
    public static volatile boolean LJ;

    public static void LIZJ() {
        Task.callInBackground(new Callable() { // from class: X.0VIG
            @Override // java.util.concurrent.Callable
            public final Object call() {
                LoginMethodManager.LIZJ = SequencesKt___SequencesKt.toMutableList(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.sortedWith(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(LoginMethodManager.LIZJ), AFLambdaS377S0000000_19.get$arr$(135)), new AComparatorS72S0000000_19(19)), LoginMethodManager.LIZIZ), AFLambdaS377S0000000_19.get$arr$(136)));
                ((C0VII) C783220UhB.LIZ(AppContextManager.INSTANCE.getApplicationContext(), C0VII.class)).LIZLLL(GsonProtectorUtils.toJson(new Gson(), LoginMethodManager.LIZJ));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\n***** Methods saved (");
                sb.append(LoginMethodManager.LIZJ.size());
                sb.append(") ***** ");
                AccountLog.LIZJ("LoginMethodManager", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        });
    }

    public static boolean LJIIIIZZ() {
        return C0VIH.LIZ(AppContextManager.INSTANCE.getApplicationContext());
    }

    static {
        int i = C00CT.LIZ;
        LIZIZ = C00CT.LIZ;
        LIZJ = new ArrayList();
        LIZLLL = new ConcurrentHashMap();
    }

    @JvmStatic
    public static final BaseLoginMethod LIZLLL() {
        LIZ.getClass();
        if (LJIIIIZZ()) {
            List<BaseLoginMethod> list = LIZJ;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (true ^ ((BaseLoginMethod) obj).isEmpty()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            Object next = null;
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Date expires = ((BaseLoginMethod) next).getExpires();
                    do {
                        Object next2 = it.next();
                        Date expires2 = ((BaseLoginMethod) next2).getExpires();
                        if (expires.compareTo(expires2) < 0) {
                            next = next2;
                            expires = expires2;
                        }
                    } while (it.hasNext());
                }
            }
            BaseLoginMethod baseLoginMethod = (BaseLoginMethod) next;
            if (baseLoginMethod == null || baseLoginMethod.isExpired() || baseLoginMethod == null) {
                return new BaseLoginMethod("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L));
            }
            return baseLoginMethod;
        }
        return new BaseLoginMethod("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L));
    }

    public static BaseLoginMethod LJII() {
        Object next;
        LoginMethodName methodName = LoginMethodName.DEFAULT;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        LIZ.getClass();
        if (!LJIIIIZZ()) {
            return new BaseLoginMethod("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L));
        }
        List<BaseLoginMethod> list = LIZJ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((BaseLoginMethod) obj).getLoginMethodName() != methodName) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                Date expires = ((BaseLoginMethod) next).getExpires();
                do {
                    Object next2 = it.next();
                    Date expires2 = ((BaseLoginMethod) next2).getExpires();
                    if (expires.compareTo(expires2) < 0) {
                        next = next2;
                        expires = expires2;
                    }
                } while (it.hasNext());
            }
        }
        BaseLoginMethod baseLoginMethod = (BaseLoginMethod) next;
        if (baseLoginMethod != null) {
            return baseLoginMethod;
        }
        return new BaseLoginMethod("", LoginMethodName.DEFAULT, new CommonUserInfo("", "", ""), new Date(System.currentTimeMillis() + 2592000000L));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0065 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ() {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.common.LoginMethodManager.LIZ():java.util.List");
    }

    @JvmStatic
    public static final Task<List<BaseLoginMethod>> LJFF(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Task<List<BaseLoginMethod>> taskCall = Task.call(new Callable() { // from class: X.0VIF
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (LoginMethodManager.LJ) {
                    return LoginMethodManager.LIZJ;
                }
                if (LoginMethodManager.LJ) {
                    return LoginMethodManager.LIZJ;
                }
                LoginMethodManager.LIZ.getClass();
                LoginMethodManager.LIZJ = LoginMethodManager.LIZ();
                LoginMethodManager.LJ = true;
                return LoginMethodManager.LIZJ;
            }
        }, executor);
        Intrinsics.checkNotNullExpressionValue(taskCall, "call(...)");
        return taskCall;
    }

    @JvmStatic
    public static final void LJIIIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (CollectionsKt__MutableCollectionsKt.removeAll((List) LIZJ, (Function1) new ALambdaS70S1000000_19(uid, 33))) {
            LIZ.getClass();
            LIZJ();
        }
    }

    @JvmStatic
    public static final void LJIIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upd loginMethod by userId:");
        sb.append(str);
        AccountLog.LIZJ("LoginMethodManager", StringBuilderCache.release(sb));
    }

    public static void LJIILIIL(final String str) {
        Executor executor;
        if (str != null && str.length() != 0) {
            if (((Boolean) AccountColdStartANRSettings.LIZ.getValue()).booleanValue()) {
                executor = Task.BACKGROUND_EXECUTOR;
            } else {
                executor = Task.UI_THREAD_EXECUTOR;
            }
            Intrinsics.checkNotNull(executor);
            LJFF(executor).continueWith(new Continuation() { // from class: X.0VHi
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    if (C0VO9.LJ(task) && (!LoginMethodManager.LIZJ.isEmpty())) {
                        List<BaseLoginMethod> list = LoginMethodManager.LIZJ;
                        String str2 = str;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (TextUtils.equals(((BaseLoginMethod) obj).getUid(), str2)) {
                                arrayList.add(obj);
                            }
                        }
                        String str3 = str;
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((BaseLoginMethod) it.next()).updateExpires(str3);
                        }
                        LoginMethodManager.LIZ.getClass();
                        LoginMethodManager.LIZJ();
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @JvmStatic
    public static final List LJ(boolean z) {
        if (!z) {
            LIZ.getClass();
            if (!LJIIIIZZ()) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        List<BaseLoginMethod> list = LIZJ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            BaseLoginMethod baseLoginMethod = (BaseLoginMethod) obj;
            if (!baseLoginMethod.isExpiredWithExpirationTime(7776000000L) && !baseLoginMethod.isEmpty()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS72S0000000_19(20));
    }

    @JvmStatic
    public static final void LJIIJJI(BaseLoginMethod loginMethod) {
        Intrinsics.checkNotNullParameter(loginMethod, "loginMethod");
        if (LIZJ.isEmpty() && loginMethod.isEmpty()) {
            AccountLog.LIZJ("LoginMethodManager", "saveLastLoginMethod loginMethod is empty and login method is empty");
            return;
        }
        if (Intrinsics.areEqual(loginMethod.getUid(), C800460VLl.LIZLLL()) && ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return;
        }
        CollectionsKt__MutableCollectionsKt.removeAll((List) LIZJ, (Function1) new ALambdaS89S0110000_19(loginMethod, loginMethod instanceof TPLoginMethod, 0));
        LIZJ.add(loginMethod);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Adding method: ");
        sb.append(loginMethod.getLoginMethodName());
        sb.append(", UID: ");
        sb.append(loginMethod.getUid());
        AccountLog.LIZJ("LoginMethodManager", StringBuilderCache.release(sb));
        LIZ.getClass();
        LIZJ();
    }

    @JvmStatic
    public static final void LJIILJJIL(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        List<BaseLoginMethod> list = LIZJ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((BaseLoginMethod) obj).getUid(), user.getUid())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((BaseLoginMethod) it.next()).updateUserInfo(user);
        }
        LIZ.getClass();
        LIZJ();
    }

    public static final void LIZIZ(List<BaseLoginMethod> list, BaseLoginMethod baseLoginMethod) {
        PhoneLoginMethod phoneLoginMethod;
        LIZ.getClass();
        if (!(baseLoginMethod instanceof PhoneLoginMethod) || (phoneLoginMethod = (PhoneLoginMethod) baseLoginMethod) == null || phoneLoginMethod.getPhoneNumber().getNationalNumber() > 0 || baseLoginMethod.getLoginMethodName() == LoginMethodName.PHONE_ONE_KEY) {
            ((ArrayList) list).add(baseLoginMethod);
        }
    }

    public static BaseLoginMethod LJIIJ(Gson gson, JsonElement jsonElement, Class cls) {
        try {
            return (BaseLoginMethod) GsonProtectorUtils.fromJson(gson, jsonElement, cls);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.com.log12", "safpa", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            return null;
        }
    }
}
