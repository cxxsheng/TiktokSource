package com.bytedance.android.ug.legacy.bargain;

import O.O;
import X.C1522770pcW;
import X.C1690690tzM;
import X.C1FR7;
import X.C871930Y2i;
import Y.ACallableS392S0100000_4;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.ui.seekbar.PlayerControllerVideoStatusEvent;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes47.dex */
public final class BargainCountdownTaskManager {
    public static volatile CountDownTimer LIZJ;
    public static volatile List<C1522770pcW> LIZLLL;
    public static volatile List<C1522770pcW> LJ;
    public static volatile C1522770pcW LJFF;
    public static boolean LJIIIIZZ;
    public static boolean LJIIIZ;
    public static volatile Long LJIIJ;
    public static boolean LJIIJJI;
    public static Keva LJIILIIL;
    public static final BargainCountdownTaskManager LIZ = new BargainCountdownTaskManager();
    public static final CopyOnWriteArrayList<C1FR7> LIZIZ = new CopyOnWriteArrayList<>();
    public static final ConcurrentHashMap<String, Long> LJI = new ConcurrentHashMap<>();
    public static final CopyOnWriteArraySet<String> LJII = new CopyOnWriteArraySet<>();
    public static String LJIIL = "";

    public static void LIZIZ() {
        CountDownTimer countDownTimer = LIZJ;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        LIZJ = null;
    }

    public static List LIZJ() {
        String curUserId;
        IAccountUserService iAccountUserServiceUserService;
        try {
            IAccountService iAccountService = AccountProxyService.get();
            if (iAccountService != null && (iAccountUserServiceUserService = iAccountService.userService()) != null) {
                curUserId = iAccountUserServiceUserService.getCurUserId();
            } else {
                curUserId = null;
            }
            if (Intrinsics.areEqual(curUserId, "0")) {
                return null;
            }
            return (List) new Gson().fromJson(LIZLLL().getString(O.C("hasUploadCountDownList", curUserId), ""), new TypeToken<List<C1522770pcW>>() { // from class: X.0pCE
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.bar1.bar7", "ghauptafke", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("bargain_count_down", "read countDownList from keva error.");
            return null;
        }
    }

    public static Keva LIZLLL() {
        IAccountUserService iAccountUserServiceUserService;
        String curUserId;
        IAccountService iAccountService = AccountProxyService.get();
        String strName = null;
        if (iAccountService != null) {
            iAccountUserServiceUserService = iAccountService.userService();
        } else {
            iAccountUserServiceUserService = null;
        }
        if (iAccountUserServiceUserService == null || (curUserId = iAccountUserServiceUserService.getCurUserId()) == null) {
            curUserId = "0";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BargainCountdownProgress");
        sb.append(curUserId);
        String strRelease = StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(LJIIL, "0")) {
            LJIIL = curUserId;
            LJIILIIL = Keva.getRepo(strRelease);
        } else if (!Intrinsics.areEqual(LJIIL, curUserId)) {
            LJIILIIL = Keva.getRepo(strRelease);
            LJIIL = curUserId;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("currentUid = ");
        sb2.append(LJIIL);
        sb2.append(" currentKeva = ");
        Keva keva = LJIILIIL;
        if (keva != null) {
            strName = keva.name();
        }
        sb2.append(strName);
        StringBuilderCache.release(sb2);
        Keva keva2 = LJIILIIL;
        if (keva2 == null) {
            Keva repo = Keva.getRepo(strRelease);
            Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
            return repo;
        }
        return keva2;
    }

    public static List LJ() {
        String curUserId;
        IAccountUserService iAccountUserServiceUserService;
        try {
            IAccountService iAccountService = AccountProxyService.get();
            if (iAccountService != null && (iAccountUserServiceUserService = iAccountService.userService()) != null) {
                curUserId = iAccountUserServiceUserService.getCurUserId();
            } else {
                curUserId = null;
            }
            if (Intrinsics.areEqual(curUserId, "0")) {
                return null;
            }
            return (List) new Gson().fromJson(LIZLLL().getString(O.C("countDownList", curUserId), ""), new TypeToken<List<C1522770pcW>>() { // from class: X.0pCF
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.bar1.bar7", "gtasfke", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("bargain_count_down", "read countDownList from keva error.");
            return null;
        }
    }

    public static void LJI() {
        String curUserId;
        IAccountUserService iAccountUserServiceUserService;
        ConcurrentHashMap<String, Long> concurrentHashMap = LJI;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        Set<Map.Entry<String, Long>> setEntrySet = concurrentHashMap.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Keva kevaLIZLLL = LIZLLL();
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            kevaLIZLLL.storeLong(str, ((Number) value).longValue());
        }
        IAccountService iAccountService = AccountProxyService.get();
        if (iAccountService != null && (iAccountUserServiceUserService = iAccountService.userService()) != null) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        } else {
            curUserId = null;
        }
        if (Intrinsics.areEqual(curUserId, "0")) {
            return;
        }
        Keva kevaLIZLLL2 = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("countDownList");
        sb.append(curUserId);
        kevaLIZLLL2.storeString(StringBuilderCache.release(sb), GsonProtectorUtils.toJson(new Gson(), LIZLLL));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.List, java.util.List<X.0pcW>] */
    public static void LIZ() {
        LIZIZ();
        LJFF = null;
        if (!AccountService.LIZLLL().userService().isLogin()) {
            ALog.e("bargain_count_down", "observeAwemeStatus: User is not login.");
            return;
        }
        CopyOnWriteArrayList<C1FR7> copyOnWriteArrayList = LIZIZ;
        if (copyOnWriteArrayList.isEmpty()) {
            LJIIJ = null;
            ALog.e("bargain_count_down", "TaskManager autoCountDown: observers is empty");
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = LIZLLL;
        objectRef.element = r0;
        if (r0 == 0) {
            ALog.e("bargain_count_down", "TaskManager autoCountDown: no task");
            LJIIJ = null;
            Iterator<C1FR7> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().LJFF();
            }
            return;
        }
        if (r0.isEmpty()) {
            ALog.e("bargain_count_down", "TaskManager autoCountDown: 所有任务已完成");
            LJIIJ = null;
            Iterator<C1FR7> it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                it2.next().LJFF();
            }
            return;
        }
        Task.call(new ACallableS392S0100000_4(new ALambdaS881S0100000_50(objectRef, (Ref.ObjectRef<List<C1522770pcW>>) 67), 31), Task.BACKGROUND_EXECUTOR);
    }

    public static void LJII(String taskKey) {
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        ArrayList arrayList = new ArrayList();
        String[] stringArray = LIZLLL().getStringArray("UploadedList", new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, stringArray);
        arrayList.add(taskKey);
        LIZLLL().storeStringArray("UploadedList", (String[]) arrayList.toArray(new String[0]));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPlayerControllerVideoStatusEvent(PlayerControllerVideoStatusEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZJ;
        if (i == 1) {
            LJIIIZ = true;
            LIZIZ();
        } else {
            if (i != 2) {
                return;
            }
            LJIIIZ = false;
            if (LJIIIIZZ || LIZIZ.isEmpty()) {
                return;
            }
            LIZ();
        }
    }

    public static void LJFF(C1522770pcW task) {
        String curUserId;
        IAccountUserService iAccountUserServiceUserService;
        List<C1522770pcW> list;
        Intrinsics.checkNotNullParameter(task, "task");
        LJ = new ArrayList();
        List listLIZJ = LIZJ();
        if (listLIZJ != null && (list = LJ) != null) {
            ((ArrayList) list).addAll(listLIZJ);
        }
        List<C1522770pcW> list2 = LJ;
        if (list2 != null) {
            ((ArrayList) list2).add(task);
        }
        IAccountService iAccountService = AccountProxyService.get();
        if (iAccountService != null && (iAccountUserServiceUserService = iAccountService.userService()) != null) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        } else {
            curUserId = null;
        }
        if (Intrinsics.areEqual(curUserId, "0")) {
            return;
        }
        Keva kevaLIZLLL = LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasUploadCountDownList");
        sb.append(curUserId);
        kevaLIZLLL.storeString(StringBuilderCache.release(sb), GsonProtectorUtils.toJson(new Gson(), LJ));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoPlayerStatus(C871930Y2i event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZJ;
        if (i != 0) {
            if (i != 8) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6) {
                            String sourceId = event.LJFF;
                            if (sourceId == null || StringsKt__StringsKt.isBlank(sourceId)) {
                                sourceId = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJJII().getSourceId();
                                if (sourceId != null && !StringsKt__StringsKt.isBlank(sourceId)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("TaskManager event: use player manager id ");
                                    sb.append(sourceId);
                                    StringBuilderCache.release(sb);
                                } else {
                                    return;
                                }
                            }
                            LJII.add(sourceId);
                            LJIIIIZZ = true;
                            LIZIZ();
                            Iterator<C1FR7> it = LIZIZ.iterator();
                            while (it.hasNext()) {
                                it.next().LJI();
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    String str = event.LJFF;
                    if (str != null && !StringsKt__StringsKt.isBlank(str) && !LJIIIZ) {
                        LJIIIZ = true;
                        LIZIZ();
                        return;
                    }
                    return;
                }
            } else {
                String str2 = event.LJFF;
                if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                    if (event.LIZLLL) {
                        LJIIIZ = true;
                        LIZIZ();
                        return;
                    } else {
                        LJIIIZ = false;
                        LIZ();
                        return;
                    }
                }
                return;
            }
        }
        String sourceId2 = event.LJFF;
        if (sourceId2 == null || StringsKt__StringsKt.isBlank(sourceId2)) {
            sourceId2 = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJJII().getSourceId();
            if (sourceId2 != null && !StringsKt__StringsKt.isBlank(sourceId2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TaskManager event: use player manager id ");
                sb2.append(sourceId2);
                StringBuilderCache.release(sb2);
            } else {
                ALog.e("bargain_count_down", "TaskManager event: sourceId is null");
                return;
            }
        }
        if (LJII.contains(sourceId2)) {
            LJIIIIZZ = true;
            LIZIZ();
            Iterator<C1FR7> it2 = LIZIZ.iterator();
            while (it2.hasNext()) {
                it2.next().LJI();
            }
            return;
        }
        LJIIIIZZ = false;
        LJIIIZ = false;
        LIZ();
    }
}
