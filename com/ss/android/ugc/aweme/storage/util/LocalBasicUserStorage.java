package com.ss.android.ugc.aweme.storage.util;

import X.C115F;
import X.C115G;
import X.C115N;
import X.C115T;
import X.C1678780tg9;
import X.C1787890wW8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.framework.services.LocalBasicUserService;
import com.ss.android.ugc.aweme.framework.storage.entity.FollowerBasicUser;
import com.ss.android.ugc.aweme.framework.storage.entity.LocalBasicUser;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.storage.db.BasicUserDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS89S1000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes33.dex */
public final class LocalBasicUserStorage {
    public static final LocalBasicUserStorage LIZ = new LocalBasicUserStorage();
    public static final Lazy LIZIZ;

    static {
        C115T c115t = C115T.a;
        ALog.i("LocalBasicUserDatabaseOperate", "LocalBasicUserAccountObserver");
        AccountProxyService.userService().addUserChangeListener(c115t);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(721));
    }

    public static ConcurrentHashMap LJFF() {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ.getValue();
        String curUserId = AccountProxyService.userService().getCurUserId();
        Object concurrentHashMap2 = concurrentHashMap.get(curUserId);
        if (concurrentHashMap2 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(curUserId, (concurrentHashMap2 = new ConcurrentHashMap()))) != null) {
            concurrentHashMap2 = objPutIfAbsent;
        }
        return (ConcurrentHashMap) concurrentHashMap2;
    }

    public static C115N LJI() {
        C115N c115nLIZJ;
        synchronized (C1787890wW8.LIZ) {
            try {
                if (AccountProxyService.userService().isLogin()) {
                    String curSecUserId = AccountProxyService.userService().getCurSecUserId();
                    if (curSecUserId == null || !(!StringsKt__StringsKt.isBlank(curSecUserId))) {
                        curSecUserId = "local_basic_user_db";
                    }
                    ConcurrentHashMap<String, BasicUserDatabase> concurrentHashMap = C1787890wW8.LIZIZ;
                    BasicUserDatabase basicUserDatabaseLIZIZ = concurrentHashMap.get(curSecUserId);
                    if (basicUserDatabaseLIZIZ == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("local_basic_user_db_");
                        sb.append(curSecUserId);
                        basicUserDatabaseLIZIZ = C1787890wW8.LIZIZ(StringBuilderCache.release(sb));
                        BasicUserDatabase basicUserDatabasePutIfAbsent = concurrentHashMap.putIfAbsent(curSecUserId, basicUserDatabaseLIZIZ);
                        if (basicUserDatabasePutIfAbsent != null) {
                            basicUserDatabaseLIZIZ = basicUserDatabasePutIfAbsent;
                        }
                    }
                    BasicUserDatabase basicUserDatabase = basicUserDatabaseLIZIZ;
                    if (basicUserDatabase != null && (c115nLIZJ = basicUserDatabase.LIZJ()) != null) {
                        return c115nLIZJ;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.uti.loc49", "dbofcuus", "java/lang/Throwable", ProfileManager.VERSION);
                C1678780tg9.LIZIZ(0, 41, th.getMessage(), null);
                C1678780tg9.LIZ("LocalBasicUserDatabaseCreate", 41, th.getMessage(), 0, 0, 0, th);
            }
        }
        return new C115N() { // from class: X.115R
            @Override // X.C115N
            public final void LIZ(int i, String secUid) {
                Intrinsics.checkNotNullParameter(secUid, "secUid");
            }

            @Override // X.C115N
            public final void LIZJ(String secUid, String remarkName, String remarkNamePinYin, String remarkNamePinYinInitial) {
                Intrinsics.checkNotNullParameter(secUid, "secUid");
                Intrinsics.checkNotNullParameter(remarkName, "remarkName");
                Intrinsics.checkNotNullParameter(remarkNamePinYin, "remarkNamePinYin");
                Intrinsics.checkNotNullParameter(remarkNamePinYinInitial, "remarkNamePinYinInitial");
            }

            @Override // X.C115N
            public final int LIZLLL(String secUid) {
                Intrinsics.checkNotNullParameter(secUid, "secUid");
                return 0;
            }

            @Override // X.C115N
            public final void deleteAll() {
            }

            @Override // X.C115N
            public final List<FollowerBasicUser> getAll() {
                return null;
            }

            @Override // X.C115N
            public final List<Long> LIZIZ(List<FollowerBasicUser> list) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        };
    }

    public final synchronized void LIZIZ(SceneType sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        LJII(sceneType, AFLambdaS396S0000000_38.get$arr$(714));
    }

    public final synchronized List<LocalBasicUser> LJ(SceneType sceneType) {
        List<LocalBasicUser> listEmptyList;
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        ConcurrentHashMap concurrentHashMapLJFF = LJFF();
        Intrinsics.checkNotNullExpressionValue(concurrentHashMapLJFF, "<get-basicUserListMap>(...)");
        Object arrayList = concurrentHashMapLJFF.get(sceneType);
        if (arrayList == null && (objPutIfAbsent = concurrentHashMapLJFF.putIfAbsent(sceneType, (arrayList = new ArrayList()))) != null) {
            arrayList = objPutIfAbsent;
        }
        List list = null;
        if (((List) arrayList).isEmpty()) {
            try {
                if (C115G.LIZ[sceneType.ordinal()] == 1) {
                    LJII(sceneType, AFLambdaS396S0000000_38.get$arr$(715));
                    ALog.i("LocalBasicUserDatabaseOperate", "finish to get all user.");
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.uti.loc11", "galbas3us", "java/lang/Throwable", ProfileManager.VERSION);
                C1678780tg9.LIZIZ(sceneType.getValue(), 34, th.getMessage(), null);
                C1678780tg9.LIZ("LocalBasicUserDatabaseSelect", 34, th.getMessage(), 0, 0, 0, th);
            }
        }
        List list2 = (List) LJFF().get(sceneType);
        if (list2 != null) {
            list = CollectionsKt___CollectionsKt.toList(list2);
        }
        LIZ(sceneType, list);
        List list3 = (List) LJFF().get(sceneType);
        if (list3 == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(list3)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return listEmptyList;
    }

    public static void LJII(SceneType sceneType, Function1 function1) {
        Object obj = LJFF().get(sceneType);
        if (obj == null) {
            return;
        }
        synchronized (obj) {
            function1.invoke(obj);
        }
    }

    public static void LIZJ(String secUid, SceneType sceneType) throws JSONException {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        try {
            LJII(sceneType, new ALambdaS89S1000000_38(secUid, 12));
            if (C115G.LIZ[sceneType.ordinal()] == 1) {
                LJI().LIZLLL(secUid);
                ALog.i("LocalBasicUserDatabaseOperate", "finish to delete user by secuid.");
                return;
            }
            throw new NoWhenBranchMatchedException();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.uti.loc11", "delbsecuid", "java/lang/Throwable", ProfileManager.VERSION);
            C1678780tg9.LIZIZ(sceneType.getValue(), 22, th.getMessage(), null);
            C1678780tg9.LIZ("LocalBasicUserDatabaseDelete", 22, th.getMessage(), 1, 0, 0, th);
            throw th;
        }
    }

    public static void LIZLLL(SceneType sceneType, List list) throws Exception {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        int i = 0;
        if (list != null && !list.isEmpty()) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    LIZJ(((LocalBasicUser) it.next()).getSecUid(), sceneType);
                    i++;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.uti.loc11", "delusli", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (i == list.size()) {
                ALog.i("LocalBasicUserDatabaseOperate", "finish to delete user list.");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Delete basic user list fail. success/all=");
            sb.append(i);
            sb.append('/');
            sb.append(list.size());
            String strRelease = StringBuilderCache.release(sb);
            C1678780tg9.LIZIZ(sceneType.getValue(), 21, strRelease, null);
            C1678780tg9.LIZ("LocalBasicUserDatabaseDelete", 21, strRelease, list.size(), 0, i, null);
            throw new Exception(strRelease);
        }
    }

    public static void LIZ(SceneType sceneType, List list) throws JSONException {
        boolean z;
        User curUser = AccountProxyService.userService().getCurUser();
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z && curUser.getFollowerCount() != 0) {
            C1678780tg9.LIZIZ(sceneType.getValue(), 31, "", null);
            LocalBasicUserService.INSTANCE.fetchAndUpdateDb(sceneType, 3);
            return;
        }
        if (list == null) {
            return;
        }
        if (Math.abs(list.size() - curUser.getFollowerCount()) / list.size() > 0.05d) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("follower_count", Integer.valueOf(curUser.getFollowerCount()));
            eventJsonBuilderNewBuilder.addValuePair("read_count", Integer.valueOf(list.size()));
            C1678780tg9.LIZIZ(sceneType.getValue(), 32, "", eventJsonBuilderNewBuilder);
        }
        if (curUser.getFollowerCount() != 0 || !(!list.isEmpty())) {
            return;
        }
        C1678780tg9.LIZIZ(sceneType.getValue(), 33, "", null);
    }

    public static List LJIIIIZZ(Class cls, List list) {
        String lowerCase;
        String lowerCase2;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LocalBasicUser localBasicUser = (LocalBasicUser) it.next();
            LocalBasicUser localBasicUser2 = (LocalBasicUser) cls.newInstance();
            localBasicUser2.setAvatarThumb(localBasicUser.getAvatarThumb());
            String json = GsonProtectorUtils.toJson(new Gson(), localBasicUser.getAvatarThumb());
            String lowerCase3 = "";
            if (json == null) {
                json = "";
            }
            localBasicUser2.setAvatarThumbStr(json);
            localBasicUser2.setFollowStatus(localBasicUser.getFollowStatus());
            localBasicUser2.setNickName(localBasicUser.getNickName());
            String nickName = localBasicUser.getNickName();
            String lowerCase4 = null;
            if (nickName != null) {
                String strLIZ = C115F.LIZ(nickName);
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                lowerCase = strLIZ.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            localBasicUser2.setNickNamePinYin(lowerCase);
            String nickName2 = localBasicUser.getNickName();
            if (nickName2 != null) {
                String strLIZIZ = C115F.LIZIZ(nickName2);
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                lowerCase4 = strLIZIZ.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
            }
            localBasicUser2.setNickNamePinYinInitial(lowerCase4);
            localBasicUser2.setRemarkName(localBasicUser.getRemarkName());
            String remarkName = localBasicUser.getRemarkName();
            if (remarkName == null) {
                lowerCase2 = "";
            } else {
                String strLIZ2 = C115F.LIZ(remarkName);
                Locale locale3 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                lowerCase2 = strLIZ2.toLowerCase(locale3);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            }
            localBasicUser2.setRemarkNamePinYin(lowerCase2);
            String remarkName2 = localBasicUser.getRemarkName();
            if (remarkName2 != null) {
                String strLIZIZ2 = C115F.LIZIZ(remarkName2);
                Locale locale4 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale4, "getDefault(...)");
                lowerCase3 = strLIZIZ2.toLowerCase(locale4);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            }
            localBasicUser2.setRemarkNamePinYinInitial(lowerCase3);
            localBasicUser2.setSearchType(localBasicUser.getSearchType());
            localBasicUser2.setSignature(localBasicUser.getSignature());
            localBasicUser2.setSecUid(localBasicUser.getSecUid());
            localBasicUser2.setShortId(localBasicUser.getShortId());
            localBasicUser2.setUniqueId(localBasicUser.getUniqueId());
            localBasicUser2.setUid(localBasicUser.getUid());
            localBasicUser2.setVerificationType(localBasicUser.getVerificationType());
            localBasicUser2.setCustomVerify(localBasicUser.getCustomVerify());
            localBasicUser2.setEnterpriseVerifyReason(localBasicUser.getEnterpriseVerifyReason());
            localBasicUser2.setSecret(localBasicUser.getSecret());
            localBasicUser2.setAccountCertInfo(localBasicUser.getAccountCertInfo());
            Intrinsics.checkNotNull(localBasicUser2);
            arrayList.add(localBasicUser2);
        }
        return arrayList;
    }

    public final void LJIIIZ(List list, SceneType sceneType, boolean z) throws JSONException {
        List<LocalBasicUser> listLJ;
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        int i = 1;
        if (list != null && !list.isEmpty()) {
            try {
                if (!list.isEmpty() && (listLJ = LJ(sceneType)) != null && !listLJ.isEmpty()) {
                    LJII(sceneType, new ALambdaS511S0200000_38(list, (List<? extends LocalBasicUser>) new ArrayList(), (List<LocalBasicUser>) 162));
                }
                if (C115G.LIZ[sceneType.ordinal()] == 1) {
                    LJI().LIZIZ(LJIIIIZZ(FollowerBasicUser.class, list)).size();
                    ALog.i("LocalBasicUserDatabaseOperate", "finish to update user list.");
                    return;
                }
                throw new NoWhenBranchMatchedException();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.uti.loc11", "uusli", "java/lang/Throwable", ProfileManager.VERSION);
                if (!z) {
                    i = 2;
                }
                C1678780tg9.LIZIZ(sceneType.getValue(), 13, th.getMessage(), null);
                C1678780tg9.LIZ("LocalBasicUserDatabaseUpdate", 13, th.getMessage(), list.size(), i, list.size(), th);
                throw th;
            }
        }
    }
}
