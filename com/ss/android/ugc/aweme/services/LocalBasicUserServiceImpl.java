package com.ss.android.ugc.aweme.services;

import X.C115F;
import X.C115H;
import X.C115O;
import X.C115P;
import X.C115T;
import X.C19312810aJ;
import X.C2385271IIw;
import X.C556160Lkp;
import Y.ACallableS23S1100000_38;
import Y.ACallableS2S1101000_38;
import Y.ACallableS425S0100000_38;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService;
import com.ss.android.ugc.aweme.framework.services.LocalBasicUserService;
import com.ss.android.ugc.aweme.framework.storage.entity.LocalBasicUser;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.storage.util.LocalBasicUserStorage;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes33.dex */
public final class LocalBasicUserServiceImpl implements ILocalBasicUserService {
    public static volatile LocalBasicUserServiceImpl singletonServiceImplInstanceOfSPI;

    public static LocalBasicUserServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (LocalBasicUserServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new LocalBasicUserServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void registerUpdateDatabaseFollowStatusTask() {
        Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.services.LocalBasicUserServiceImpl.registerUpdateDatabaseFollowStatusTask.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                IUserService iUserService = C556160Lkp.LIZ;
                iUserService.LJJIII(new Observer() { // from class: com.ss.android.ugc.aweme.services.LocalBasicUserServiceImpl.registerUpdateDatabaseFollowStatusTask.1.1
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(FollowStatus followStatus) {
                        if (followStatus.getSecUserId() == null) {
                            ALog.e("LocalBasicUserServiceImpl", "user secUid is null in FollowStatus while updating user follow status.");
                            return;
                        }
                        for (SceneType sceneType : SceneType.values()) {
                            LocalBasicUserService localBasicUserService = LocalBasicUserService.INSTANCE;
                            String secUserId = followStatus.getSecUserId();
                            Intrinsics.checkNotNullExpressionValue(secUserId, "getSecUserId(...)");
                            localBasicUserService.updateUserFollowStatus(secUserId, followStatus.getFollowStatus(), sceneType);
                        }
                        if (followStatus.getFollowStatus() == 0) {
                            for (SceneType sceneType2 : SceneType.values()) {
                                LocalBasicUserService localBasicUserService2 = LocalBasicUserService.INSTANCE;
                                String secUserId2 = followStatus.getSecUserId();
                                Intrinsics.checkNotNullExpressionValue(secUserId2, "getSecUserId(...)");
                                localBasicUserService2.updateUserRemarkName(secUserId2, "", sceneType2);
                            }
                        }
                    }
                });
                iUserService.LJJJJZI(new Observer() { // from class: com.ss.android.ugc.aweme.services.LocalBasicUserServiceImpl.registerUpdateDatabaseFollowStatusTask.1.2
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(C19312810aJ c19312810aJ) {
                        if (c19312810aJ != null && c19312810aJ.LIZJ != 1) {
                            LocalBasicUserService.INSTANCE.deleteUser(c19312810aJ.LIZIZ, SceneType.FOLLOWER_LIST);
                        }
                    }
                });
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void dealLocalBasicUserTaskOnAppLaunch() {
        C115T c115t = C115T.a;
        ALog.i("LocalBasicUserDatabaseOperate", "LocalBasicUserAccountObserver");
        AccountProxyService.userService().addUserChangeListener(c115t);
    }

    public static ILocalBasicUserService createILocalBasicUserServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILocalBasicUserService.class, z);
        if (serviceFromMap != null) {
            return (ILocalBasicUserService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void cleanUserListCache(SceneType sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        LocalBasicUserStorage.LIZ.LIZIZ(sceneType);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public int getFetchStatus(SceneType sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        return C115H.LIZJ(sceneType);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void updateCacheFollowStatus(final List<? extends User> list) {
        Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.services.LocalBasicUserServiceImpl.updateCacheFollowStatus.1
            @Override // java.util.concurrent.Callable
            public final Unit call() {
                List<User> list2 = list;
                if (list2 != null) {
                    for (User user : list2) {
                        if (StringUtilsKt.isNonNullOrEmpty(user.getSecUid())) {
                            for (SceneType sceneType : SceneType.values()) {
                                LocalBasicUserService localBasicUserService = LocalBasicUserService.INSTANCE;
                                String secUid = user.getSecUid();
                                if (secUid == null) {
                                    secUid = "";
                                }
                                localBasicUserService.updateUserFollowStatus(secUid, user.getFollowStatus(), sceneType);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                return null;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public String convertChineseToPinyin(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Intrinsics.checkNotNull(str);
        return C115F.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public String convertChineseToPinyinInitial(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Intrinsics.checkNotNull(str);
        return C115F.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public String getLocalBasicUserDisplayName(LocalBasicUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LocalBasicUser.Companion.getClass();
        return UserNameUtils.LIZIZ(C115O.LIZ(user), "");
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public String getLocalBasicUserRemarkName(LocalBasicUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LocalBasicUser.Companion.getClass();
        return UserNameUtils.LIZLLL(C115O.LIZ(user));
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void initUserListCache(SceneType sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        if (C115H.LIZJ(sceneType) != 3) {
            LocalBasicUserStorage localBasicUserStorage = LocalBasicUserStorage.LIZ;
            Task.callInBackground(new ACallableS425S0100000_38(sceneType, 8));
        }
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void fetchAndUpdateDb(SceneType sceneType, int i) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        C115H.LIZ(sceneType, i);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void deleteUser(String secUid, SceneType sceneType) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Task.callInBackground(new ACallableS23S1100000_38(secUid, sceneType, 0));
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void registerFetchBasicUserStatusChanged(SceneType sceneType, Observer<Integer> fetchBasicUserStatusChangedListener) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(fetchBasicUserStatusChangedListener, "fetchBasicUserStatusChangedListener");
        boolean z = C115H.LIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) C115H.LIZJ;
        Object arrayList = linkedHashMap.get(sceneType);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(sceneType, arrayList);
        }
        ((List) arrayList).add(fetchBasicUserStatusChangedListener);
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public List<LocalBasicUser> searchUserList(String keyWord, SceneType sceneType) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        C115H.LJFF(sceneType, 11);
        try {
            List<LocalBasicUser> listLIZJ = C115P.LIZJ(keyWord, LocalBasicUserStorage.LIZ.LJ(sceneType));
            C115H.LJFF(sceneType, 13);
            return listLIZJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.uti.sea241", "seausli", "java/lang/Throwable", ProfileManager.VERSION);
            C115H.LJFF(sceneType, 12);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void unregisterFetchBasicUserStatusChanged(SceneType sceneType, Observer<Integer> fetchBasicUserStatusChangedListener) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(fetchBasicUserStatusChangedListener, "fetchBasicUserStatusChangedListener");
        boolean z = C115H.LIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) C115H.LIZJ;
        Object arrayList = linkedHashMap.get(sceneType);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(sceneType, arrayList);
        }
        List list = (List) arrayList;
        if (list.contains(fetchBasicUserStatusChangedListener)) {
            list.remove(fetchBasicUserStatusChangedListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void updateUserFollowStatus(String secUid, int i, SceneType sceneType) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Task.callInBackground(new ACallableS2S1101000_38(sceneType, secUid, i, 1));
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public void updateUserRemarkName(final String secUid, final String remarkName, final SceneType sceneType) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(remarkName, "remarkName");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Task.callInBackground(new Callable() { // from class: X.115I
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                final String lowerCase;
                final String lowerCase2;
                LocalBasicUserStorage localBasicUserStorage = LocalBasicUserStorage.LIZ;
                final String remarkName2 = remarkName;
                final String secUid2 = secUid;
                SceneType sceneType2 = sceneType;
                Intrinsics.checkNotNullParameter(remarkName2, "remarkName");
                Intrinsics.checkNotNullParameter(secUid2, "secUid");
                Intrinsics.checkNotNullParameter(sceneType2, "sceneType");
                try {
                    String strLIZ = C115F.LIZ(remarkName2);
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    lowerCase = strLIZ.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String strLIZIZ = C115F.LIZIZ(remarkName2);
                    Locale locale2 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                    lowerCase2 = strLIZIZ.toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    LocalBasicUserStorage.LJII(sceneType2, new Function1<List<LocalBasicUser>, Unit>() { // from class: com.ss.android.ugc.aweme.storage.util.LocalBasicUserStorage$updateUserRemarkName$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<LocalBasicUser> list) {
                            List<LocalBasicUser> userList = list;
                            Intrinsics.checkNotNullParameter(userList, "userList");
                            String str = secUid2;
                            String str2 = remarkName2;
                            String str3 = lowerCase;
                            String str4 = lowerCase2;
                            for (LocalBasicUser localBasicUser : userList) {
                                if (TextUtils.equals(localBasicUser.getSecUid(), str)) {
                                    localBasicUser.setRemarkName(str2);
                                    localBasicUser.setRemarkNamePinYin(str3);
                                    localBasicUser.setRemarkNamePinYinInitial(str4);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.uti.loc11", "uusrem10na", "java/lang/Throwable", ProfileManager.VERSION);
                    C1678780tg9.LIZIZ(sceneType2.getValue(), 12, th.getMessage(), null);
                    C1678780tg9.LIZ("LocalBasicUserDatabaseUpdate", 12, th.getMessage(), 1, 0, 0, th);
                }
                if (C115G.LIZ[sceneType2.ordinal()] == 1) {
                    LocalBasicUserStorage.LJI().LIZJ(secUid2, remarkName2, lowerCase, lowerCase2);
                    ALog.i("LocalBasicUserDatabaseOperate", "finish to update user remark name.");
                    return Unit.INSTANCE;
                }
                throw new NoWhenBranchMatchedException();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.framework.services.ILocalBasicUserService
    public String convertPinyinToChinese(String str, String pinYin, String initialLetters, String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (str == null || str.length() == 0 || pinYin == null || pinYin.length() == 0 || initialLetters == null || initialLetters.length() == 0) {
            return keyword;
        }
        Intrinsics.checkNotNullParameter(str, "str");
        Intrinsics.checkNotNullParameter(pinYin, "pinYin");
        Intrinsics.checkNotNullParameter(initialLetters, "initialLetters");
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) keyword, false, 2, (Object) null)) {
            return keyword;
        }
        String strLIZ = C115F.LIZ(keyword);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strLIZ.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) initialLetters, lowerCase, 0, false, 6, (Object) null);
        int i2 = 0;
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) pinYin, lowerCase, 0, false, 6, (Object) null);
        if (iIndexOf$default2 != -1) {
            int length = str.length();
            i2 = 0;
            int i3 = 0;
            while (i < length) {
                String strLIZJ = C2385271IIw.LIZJ(str.charAt(i));
                Intrinsics.checkNotNullExpressionValue(strLIZJ, "toPinyin(...)");
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String lowerCase2 = strLIZJ.toLowerCase(locale2);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                int length2 = lowerCase2.length() + i3;
                if (i3 >= iIndexOf$default2 && i3 < lowerCase.length() + iIndexOf$default2) {
                    sb.append(str.charAt(i));
                } else if (length2 > iIndexOf$default2 && length2 <= lowerCase.length() + iIndexOf$default2) {
                    sb.append(str.charAt(i));
                } else if (i3 + 1 > iIndexOf$default2 || iIndexOf$default2 >= length2) {
                    i++;
                    i3 = length2;
                } else {
                    sb.append(str.charAt(i));
                }
                i2++;
                i++;
                i3 = length2;
            }
        }
        if (iIndexOf$default != -1 && iIndexOf$default < str.length() && lowerCase.length() > i2) {
            String strSubstring = str.substring(iIndexOf$default, Math.min(str.length(), lowerCase.length() + iIndexOf$default));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        if (TextUtils.isEmpty(sb.toString())) {
            return lowerCase;
        }
        String string = sb.toString();
        Intrinsics.checkNotNull(string);
        return string;
    }
}
