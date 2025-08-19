package com.ss.android.ugc.aweme.teen.base.utils;

import X.C2226908hE;
import X.C2227308hI;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountVerifyInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ModelExtKt {
    public static final boolean LJII(User user) {
        Intrinsics.checkNotNullParameter(user, "<this>");
        if (user.getMinorBlockStatus() == 1) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIIIZZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.getUserDigg() == 1) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "<this>");
        if (user.getMinorSubscribeStatus() == 1) {
            return true;
        }
        return false;
    }

    public static final long diggCount(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null) {
            return statistics.getDiggCount();
        }
        return 0L;
    }

    public static final AccountVerifyInfo getUserVerifyInfo(User user) {
        Intrinsics.checkNotNullParameter(user, "<this>");
        return AccountProxyService.accountPrivilegesService().getAccountVerifyInfoFromUser(user, AFLambdaS391S0000000_33.get$arr$(244));
    }

    public static final UrlModel LIZJ(User user) {
        if (user == null) {
            return null;
        }
        if (user.getAvatarMedium() != null) {
            return user.getAvatarMedium();
        }
        if (user == null) {
            return null;
        }
        if (user.getAvatarThumb() != null) {
            return user.getAvatarThumb();
        }
        if (user == null || user.getAvatarLarger() == null) {
            return null;
        }
        return user.getAvatarLarger();
    }

    public static final <T> SparseArray<T> LIZ(SparseArray<T> sparseArray, T t2) {
        Intrinsics.checkNotNullParameter(sparseArray, "<this>");
        if (t2 == null) {
            return sparseArray;
        }
        sparseArray.append(sparseArray.size(), t2);
        return sparseArray;
    }

    public static boolean LIZLLL(float f, float f2) {
        if (Math.abs(f - f2) < 0.01f) {
            return true;
        }
        return false;
    }

    public static final <T> void LJ(SparseArray<T> sparseArray, Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(sparseArray, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            action.invoke(sparseArray.valueAt(i));
        }
    }

    public static final C2226908hE LIZIZ(int i, User user) {
        String uri;
        List<String> urlList;
        UrlModel urlModelLJI = LJI(i, user);
        if (urlModelLJI == null || (((uri = urlModelLJI.getUri()) == null || uri.length() == 0) && ((urlList = urlModelLJI.getUrlList()) == null || urlList.isEmpty()))) {
            return new C2226908hE("error_image", CollectionsKt__CollectionsJVMKt.listOf("error_image"));
        }
        C2226908hE c2226908hELIZ = C2227308hI.LIZ(urlModelLJI);
        Intrinsics.checkNotNull(c2226908hELIZ);
        return c2226908hELIZ;
    }

    public static final UserVerify LJFF(int i, User user) {
        if (user != null) {
            return new UserVerify(LJI(i, user), null, null, -1, null, user.getAccountCertInfoStruct());
        }
        return new UserVerify(LJI(i, user), null, null, -1, null, null);
    }

    public static final UrlModel LJI(int i, User user) {
        if (user != null && user.getMinorHeadAuditStatus() == 1) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return LIZJ(user);
                            }
                            return user.avatar300x300;
                        }
                        return user.avatar168x168;
                    }
                    return user.getAvatarMedium();
                }
                return user.getAvatarLarger();
            }
            return user.getAvatarThumb();
        }
        return null;
    }

    public static final void LJIIL(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (z) {
            AwemeStatistics statistics = aweme.getStatistics();
            if (statistics != null) {
                statistics.setCollectCount(statistics.getCollectCount() + 1);
            }
            aweme.teenCollectStatus = 1;
            return;
        }
        AwemeStatistics statistics2 = aweme.getStatistics();
        if (statistics2 != null) {
            statistics2.setCollectCount(statistics2.getCollectCount() - 1);
        }
        aweme.teenCollectStatus = 0;
    }

    public static final void LJIILIIL(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (z) {
            AwemeStatistics statistics = aweme.getStatistics();
            if (statistics != null) {
                statistics.setDiggCount(statistics.getDiggCount() + 1);
            }
            aweme.setUserDigg(1);
            return;
        }
        AwemeStatistics statistics2 = aweme.getStatistics();
        if (statistics2 != null) {
            statistics2.setDiggCount(statistics2.getDiggCount() - 1);
        }
        aweme.setUserDigg(0);
    }

    public static final int LJIIJ(List<Aweme> list, List<? extends Aweme> list2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String aid = ((Aweme) it.next()).getAid();
            if (aid == null) {
                aid = "";
            }
            arrayList.add(aid);
        }
        HashSet hashSet = new HashSet(arrayList);
        if (list2 != null) {
            for (Aweme aweme : list2) {
                if (!CollectionsKt___CollectionsKt.contains(hashSet, aweme.getAid())) {
                    list.add(aweme);
                }
            }
        }
        return list.size() - hashSet.size();
    }

    public static final void LJIIJJI(Bundle bundle, String key, Object obj) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj instanceof Integer) {
            bundle.putInt(key, ((Number) obj).intValue());
            return;
        }
        if (obj instanceof Float) {
            bundle.putFloat(key, ((Number) obj).floatValue());
            return;
        }
        if (obj instanceof Boolean) {
            bundle.putBoolean(key, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(key, (String) obj);
            return;
        }
        if (obj instanceof Character) {
            bundle.putChar(key, ((Character) obj).charValue());
            return;
        }
        if (obj instanceof Serializable) {
            bundle.putSerializable(key, (Serializable) obj);
            return;
        }
        if (obj instanceof Parcelable) {
            bundle.putParcelable(key, (Parcelable) obj);
        } else if (obj instanceof Long) {
            bundle.putLong(key, ((Number) obj).longValue());
        } else {
            if (!(obj instanceof Double)) {
                return;
            }
            bundle.putDouble(key, ((Number) obj).doubleValue());
        }
    }

    public static final int getIntEnhance(BaseBundle baseBundle, String str, int i) {
        Object objCreateFailure;
        if (baseBundle == null) {
            return i;
        }
        Object obj = baseBundle.get(str);
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return i;
        }
        try {
            objCreateFailure = Integer.valueOf(Integer.parseInt((String) obj));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.ba.ut.mod3", "gint3enh", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num == null) {
            return i;
        }
        return num.intValue();
    }
}
