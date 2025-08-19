package com.ss.android.ugc.aweme.account.credential;

import X.C0VWM;
import X.C0VWT;
import X.C10W6;
import X.C807340Vez;
import X.C807370Vf2;
import X.C807380Vf3;
import X.C807390Vf4;
import X.C807500VfF;
import X.InterfaceC370550EXy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes13.dex */
public final class AccountCredentialPopManager {
    public static final ConcurrentHashMap<String, C807370Vf2> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LIZIZ = new ConcurrentHashMap<>();
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;

    public static C807380Vf3 LIZ() {
        String uid;
        ConcurrentHashMap<String, C807370Vf2> concurrentHashMap = LIZ;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            uid = curUser.getUid();
        } else {
            uid = null;
        }
        C807370Vf2 c807370Vf2 = concurrentHashMap.get(uid);
        if (c807370Vf2 == null) {
            return null;
        }
        return c807370Vf2.LIZLLL();
    }

    public static boolean LIZIZ() {
        String uid;
        List<C807390Vf4> listLIZJ;
        C0VWM c0vwmShouldShow;
        Boolean boolValueOf;
        Integer numValueOf;
        ConcurrentHashMap<String, C807370Vf2> concurrentHashMap = LIZ;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            uid = curUser.getUid();
        } else {
            uid = null;
        }
        C807370Vf2 c807370Vf2 = concurrentHashMap.get(uid);
        boolean z = false;
        if (c807370Vf2 != null && (listLIZJ = c807370Vf2.LIZJ()) != null && (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty())) {
            for (C807390Vf4 c807390Vf4 : listLIZJ) {
                String strLJ = c807390Vf4.LJ();
                if (strLJ == null) {
                    strLJ = "";
                }
                C0VWT c0vwtLIZ = C807340Vez.LIZ(strLJ, "pop_type");
                if (c0vwtLIZ != null) {
                    c0vwmShouldShow = c0vwtLIZ.shouldShow();
                } else {
                    c0vwmShouldShow = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isAllPopTaskFinished,it.taskId is ");
                sb.append(c807390Vf4.LJ());
                sb.append(",result?.show is ");
                if (c0vwmShouldShow != null) {
                    boolValueOf = Boolean.valueOf(c0vwmShouldShow.LIZ);
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append(",result?.errorCode is ");
                if (c0vwmShouldShow != null) {
                    numValueOf = Integer.valueOf(c0vwmShouldShow.LIZLLL);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
                if (c0vwmShouldShow == null || c0vwmShouldShow.LIZ || c0vwmShouldShow.LIZLLL != 1) {
                    z = true;
                    break;
                }
            }
        }
        return !z;
    }

    public static void LJ() {
        String uid;
        List<C807390Vf4> listLIZJ;
        C0VWM c0vwmShouldShow;
        Object next;
        User userLIZJ = C10W6.LIZJ();
        if (userLIZJ == null || (uid = userLIZJ.getUid()) == null) {
            uid = "";
        }
        ConcurrentHashMap<String, Boolean> concurrentHashMap = LIZIZ;
        C807370Vf2 c807370Vf2 = LIZ.get(uid);
        boolean z = false;
        if (c807370Vf2 != null && (listLIZJ = c807370Vf2.LIZJ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZJ) {
                List<C807500VfF> listLIZLLL = ((C807390Vf4) obj).LIZLLL();
                if (listLIZLLL != null) {
                    Iterator<T> it = listLIZLLL.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C807500VfF) next).LIZJ(), "personal_homepage")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C807500VfF c807500VfF = (C807500VfF) next;
                    if (c807500VfF != null && c807500VfF.LJ()) {
                        arrayList.add(obj);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    String strLJ = ((C807390Vf4) it2.next()).LJ();
                    if (strLJ == null) {
                        strLJ = "";
                    }
                    C0VWT c0vwtLIZ = C807340Vez.LIZ(strLJ, "pop_type");
                    if (c0vwtLIZ != null && (c0vwmShouldShow = c0vwtLIZ.shouldShow()) != null && c0vwmShouldShow.LIZ) {
                        z = true;
                        break;
                    }
                }
            }
        }
        concurrentHashMap.put(uid, Boolean.valueOf(z));
        EventBusWrapper.post(new Object() { // from class: X.0VfC
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("主页弹窗状态更新：有弹窗 ");
        sb.append(LIZIZ.get(uid));
        LIZJ(StringBuilderCache.release(sb));
    }

    public static void LIZJ(String str) {
        AccountLog.LIZJ("CredentialPop", str);
    }

    public static void LIZLLL(String requestScene, InterfaceC370550EXy interfaceC370550EXy) {
        Intrinsics.checkNotNullParameter(requestScene, "requestScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(requestScene);
        sb.append(" 加载弹窗数据");
        LIZJ(StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AccountCredentialPopManager$requestLoadPopRule$1(interfaceC370550EXy, requestScene, null), 2, null);
    }
}
