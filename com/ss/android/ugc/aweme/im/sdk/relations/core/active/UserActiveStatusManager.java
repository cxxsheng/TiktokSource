package com.ss.android.ugc.aweme.im.sdk.relations.core.active;

import X.C0FF8;
import X.C0USB;
import X.C1723450uqC;
import X.C1724860usT;
import X.C1724880usV;
import X.C1724890usW;
import X.C1730050v0q;
import X.C1754050vdY;
import X.C1760770voO;
import X.C1838840xqJ;
import X.C1853550yE2;
import X.C1854230yF8;
import X.C1854250yFA;
import X.C1854260yFB;
import X.C1854320yFH;
import X.C1854350yFK;
import X.C195900iQ;
import X.C20433714qi;
import X.C23606096r;
import X.C539460Kyz;
import X.C568800MCl;
import X.InterfaceC1754380ve5;
import X.InterfaceC1848380y5h;
import X.InterfaceC1854380yFN;
import X.InterfaceC530330KkG;
import Y.AConsumerS123S0100000_36;
import android.content.Context;
import android.os.Handler;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.ImActiveOfflineExp;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApi;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.abtest.UserActiveStatusConfigSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.UserActiveStatusSceneSwitchSettings;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.def.UserActiveReportScene;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.UserActiveStatusReporter;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.UserActiveStatusRepository;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.ActiveResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS0S0600100_36;
import kotlin.jvm.internal.ALambdaS12S0202000_34;
import kotlin.jvm.internal.ALambdaS3S0500100_36;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class UserActiveStatusManager {
    public static boolean LIZLLL;
    public static volatile long LJIIL;
    public static final UserActiveStatusManager LIZ = new UserActiveStatusManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(335));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(647));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(646));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(645));
    public static final boolean LJI = true;
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(648));
    public static final C1854250yFA LJIIIIZZ = new C1854250yFA();
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(649));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(650));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(677));

    public static C1854230yF8 LJIILIIL() {
        return (C1854230yF8) LJFF.getValue();
    }

    public static UserActiveStatusRepository LJIIZILJ() {
        return (UserActiveStatusRepository) LJIIJ.getValue();
    }

    @JvmStatic
    public static final boolean LJIL() {
        return LJIILIIL().LIZIZ();
    }

    @JvmStatic
    public static final boolean LJIJJ() {
        if (LJIILIIL().LIZ && C568800MCl.LJ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIJJLI() {
        long jLongValue;
        C1854350yFK c1854350yFKLIZ = UserActiveStatusConfigSettings.LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jCurrentTimeMillis + jLongValue;
        if (LJIILIIL().LIZ && !PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON() && LJIIL > 0 && j - LJIIL > c1854350yFKLIZ.LJI() * 1000 * c1854350yFKLIZ.LIZJ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final Pair<Boolean, String> LJJIII(long j) {
        return C23606096r.LIZ(j, LJIILIIL().LIZJ);
    }

    @JvmStatic
    public static final Pair<Boolean, String> LJJIFFI(long j) {
        if (!LJIILIIL().LIZIZ()) {
            return new Pair<>(Boolean.FALSE, null);
        }
        return C23606096r.LIZ(j, LJIILIIL().LIZJ);
    }

    @JvmStatic
    public static final void LIZJ(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        UserActiveStatusRepository userActiveStatusRepositoryLJIIZILJ = LJIIZILJ();
        userActiveStatusRepositoryLJIIZILJ.getClass();
        userActiveStatusRepositoryLJIIZILJ.LIZJ().remove(secUid);
        InterfaceC530330KkG interfaceC530330KkG = userActiveStatusRepositoryLJIIZILJ.LJ;
        if (interfaceC530330KkG != null) {
            interfaceC530330KkG.eH0(UserActiveFetchScene.LOCAL_UPDATE, SetsKt__SetsKt.mutableSetOf(secUid));
        }
    }

    public static void LJ(InterfaceC1848380y5h interfaceC1848380y5h) {
        CommonNetApiUtil.LIZ.getPrivateActiveSettingResponse().subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(interfaceC1848380y5h, 387), 61), new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(interfaceC1848380y5h, 388), 61));
    }

    public static Long LJIIJJI(IMUser iMUser) {
        String secUid;
        if (!LJIILIIL().LIZIZ() || iMUser == null || iMUser.getFollowStatus() != 2 || (secUid = iMUser.getSecUid()) == null) {
            return null;
        }
        Long lLIZIZ = LJIIZILJ().LIZIZ(secUid);
        LIZIZ(lLIZIZ, secUid);
        return lLIZIZ;
    }

    @JvmStatic
    public static final Pair<Boolean, String> LJIILJJIL(String secUid) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        if (!LJIILIIL().LIZIZ()) {
            return new Pair<>(Boolean.FALSE, null);
        }
        Long lLJIIJ = LJIIJ(secUid);
        if (lLJIIJ != null) {
            jLongValue = lLJIIJ.longValue();
        } else {
            jLongValue = 0;
        }
        return LJJIFFI(jLongValue);
    }

    @JvmStatic
    public static final Pair<Boolean, String> LJIILL(String secUid) {
        long jLongValue;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        UserActiveStatusRepository userActiveStatusRepositoryLJIIZILJ = LJIIZILJ();
        userActiveStatusRepositoryLJIIZILJ.getClass();
        C1853550yE2 c1853550yE2 = (C1853550yE2) ((ConcurrentHashMap) userActiveStatusRepositoryLJIIZILJ.LIZLLL.getValue()).get(secUid);
        if (c1853550yE2 != null && (lValueOf = Long.valueOf(c1853550yE2.LIZ)) != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        return LJJIII(jLongValue);
    }

    public static boolean LJJ(String str) {
        if (!LJIILIIL().LIZIZ()) {
            return false;
        }
        if (str == null) {
            str = "";
        }
        Long lLJIIJ = LJIIJ(str);
        if (lLJIIJ == null) {
            return false;
        }
        long jLongValue = lLJIIJ.longValue();
        C1854350yFK config = LJIILIIL().LIZJ;
        Intrinsics.checkNotNullParameter(config, "config");
        if (C539460Kyz.LIZ() - (jLongValue + (config.LIZIZ() * 1000)) > 0) {
            return false;
        }
        return true;
    }

    public static void LJJIIJZLJL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!LJI) {
            return;
        }
        C1854260yFB c1854260yFB = (C1854260yFB) LJII.getValue();
        c1854260yFB.getClass();
        IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("解注册监听: key: ");
        sb.append(key);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        c1854260yFB.a.remove(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Long LJIIJ(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        if (!LJIILIIL().LIZIZ()) {
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = secUid;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "UserActiveStatusManager-getCacheOfUserActive";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS888S0100000_4(objectRef, (Ref.ObjectRef<CharSequence>) 299));
        IMUser iMUser = (IMUser) objectRef.element;
        if (iMUser != null && iMUser.getFollowStatus() != 2) {
            return null;
        }
        Long lLIZIZ = LJIIZILJ().LIZIZ(secUid);
        LIZIZ(lLIZIZ, secUid);
        return lLIZIZ;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowEvent(FollowStatus event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LJI) {
            return;
        }
        String userId = event.getUserId();
        String secUserId = event.getSecUserId();
        if (secUserId != null && secUserId.length() != 0) {
            LJJIJIIJI(secUserId, event);
            return;
        }
        if (userId == null || userId.length() == 0) {
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = userId;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "CommonListUserActiveViewModel-onFollowSuccess";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS920S0100000_36(event, 389));
    }

    @JvmStatic
    public static final Pair LJJII(long j) {
        if (!LJIILIIL().LIZIZ()) {
            return new Pair(Boolean.FALSE, null);
        }
        C1854350yFK config = LJIILIIL().LIZJ;
        Intrinsics.checkNotNullParameter(config, "config");
        long jLIZ = C539460Kyz.LIZ() - (j + (config.LIZIZ() * 1000));
        if (jLIZ <= 0) {
            return new Pair(Boolean.TRUE, C23606096r.LIZIZ(R.string.__res_0x7f111283, null));
        }
        if (jLIZ <= 3600000) {
            long j2 = jLIZ / 60000;
            if (j2 == 0) {
                j2 = 1;
            }
            return new Pair(Boolean.FALSE, C23606096r.LIZIZ(R.string.__res_0x7f1112a4, Long.valueOf(j2)));
        }
        if (jLIZ < 21600000) {
            return new Pair(Boolean.FALSE, C23606096r.LIZIZ(R.string.__res_0x7f1112a3, Long.valueOf(jLIZ / 3600000)));
        }
        return new Pair(Boolean.FALSE, null);
    }

    public static void LIZ(Set filteredUserList, IMUser user) {
        String secUid;
        Intrinsics.checkNotNullParameter(filteredUserList, "filteredUserList");
        Intrinsics.checkNotNullParameter(user, "user");
        if (!C568800MCl.LJI(user) && user.getFollowStatus() == 2 && (secUid = user.getSecUid()) != null && secUid.length() != 0) {
            String secUid2 = user.getSecUid();
            if (secUid2 == null) {
                secUid2 = "";
            }
            filteredUserList.add(C1724860usT.LIZIZ(secUid2));
        }
    }

    public static Long LJIIL(String secUid, String from) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(from, "from");
        if (!LJIILIIL().LIZIZ()) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCacheOfUserActiveWithoutControl: secUid: ");
        sb.append(secUid);
        sb.append(", from: ");
        sb.append(from);
        IMLog.i(StringBuilderCache.release(sb));
        return LJIIZILJ().LIZIZ(secUid);
    }

    @JvmStatic
    public static final Pair<Boolean, String> LJIILLIIL(String secUid, String from) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(from, "from");
        if (!LJIILIIL().LIZIZ()) {
            return new Pair<>(Boolean.FALSE, null);
        }
        Long lLJIIL = LJIIL(secUid, from);
        if (lLJIIL != null) {
            jLongValue = lLJIIL.longValue();
        } else {
            jLongValue = 0;
        }
        return LJJIFFI(jLongValue);
    }

    public static void LJJIIJ(String key, InterfaceC530330KkG updateCallback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        if (!LJI) {
            return;
        }
        C1854260yFB c1854260yFB = (C1854260yFB) LJII.getValue();
        c1854260yFB.getClass();
        IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("注册监听: key: ");
        sb.append(key);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        c1854260yFB.a.put(key, updateCallback);
    }

    public static void LJJIJIIJI(String str, FollowStatus followStatus) {
        if (str == null) {
            return;
        }
        if (followStatus.getFollowStatus() != 2) {
            LIZJ(str);
        } else {
            LJII(UserActiveFetchScene.FEED_FOLLOW_PULL, SetsKt__SetsKt.mutableSetOf(C1724860usT.LIZIZ(str)), new C1760770voO(), true);
        }
    }

    @JvmStatic
    public static final void LJJIJIIJIL(boolean z, boolean z2) {
        boolean z3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserActiveStatusManager updateUserActiveStatusPrivacy: ");
        sb.append(z);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        C1754050vdY.LJ().LIZ.storeBoolean("enable_active_by_privacy", z);
        if (LJIILIIL().LIZ != z) {
            LJIILIIL().LIZ = z;
            z3 = true;
        } else {
            z3 = false;
        }
        LJJIJ("updateUserActiveStatusPrivacy", false, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager$updateUserActiveStatusPrivacy$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        });
        if (z3 || z2) {
            EventBusWrapper.post(new C0USB(z));
            if (C195900iQ.LIZ) {
                LJIIIIZZ.eH0(UserActiveFetchScene.LOCAL_CONFIG_CHANGE, new LinkedHashSet());
            }
        }
    }

    public static void LIZIZ(Long l, String str) {
        boolean z;
        if (l != null) {
            l.longValue();
            if (((Boolean) ImActiveOfflineExp.LIZ.getValue()).booleanValue() && LJI) {
                if (C539460Kyz.LIZ() - l.longValue() < LJIILIIL().LIZJ.LIZIZ() * 1000) {
                    z = true;
                } else {
                    z = false;
                }
                Lazy lazy = LIZIZ;
                Object obj = ((ConcurrentHashMap) lazy.getValue()).get(str);
                if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                    if (!z) {
                        ((CopyOnWriteArraySet) LIZJ.getValue()).add(str);
                        ((ConcurrentHashMap) lazy.getValue()).put(str, Boolean.valueOf(z));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("用户下线，secUid=");
                        sb.append(str);
                        IMLog.LIZ(StringBuilderCache.release(sb));
                        if (!LIZLLL) {
                            Lazy lazy2 = LJ;
                            if (!QmiHandler.hasMessages2((Handler) lazy2.getValue(), 1)) {
                                LIZLLL = true;
                                ((Handler) lazy2.getValue()).sendEmptyMessageDelayed(1, 500L);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                } else if (!z) {
                    return;
                }
                if (Intrinsics.areEqual(obj, Boolean.valueOf(z))) {
                    return;
                }
                ((ConcurrentHashMap) lazy.getValue()).put(str, Boolean.valueOf(z));
            }
        }
    }

    public static GroupActiveInfo LJIIIZ(UserActiveFetchScene fetchScene, String str) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Intrinsics.checkNotNullParameter(fetchScene, "fetchScene");
        if (str == null || !LJIILIIL().LIZIZ()) {
            return null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
        if (c1838840xqJ.LIZJ().LJIIJ(conversationLJII)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversation is invalid: ");
            if (conversationLJII != null) {
                boolValueOf = Boolean.valueOf(conversationLJII.isMember());
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            sb.append(", ");
            sb.append(c1838840xqJ.LIZJ().LJII(conversationLJII));
            sb.append(", ");
            if (conversationLJII != null) {
                boolValueOf2 = Boolean.valueOf(conversationLJII.isDissolved());
            } else {
                boolValueOf2 = null;
            }
            sb.append(boolValueOf2);
            IMLog.i("UserActiveStatusManager", StringBuilderCache.release(sb));
            return null;
        }
        UserActiveStatusRepository userActiveStatusRepositoryLJIIZILJ = LJIIZILJ();
        String key = C1724880usV.LIZ(fetchScene, str);
        userActiveStatusRepositoryLJIIZILJ.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        return userActiveStatusRepositoryLJIIZILJ.LIZ().get(key);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030 A[PHI: r0
      0x0030: PHI (r0v5 java.lang.String) = (r0v4 java.lang.String), (r0v8 java.lang.String) binds: [B:14:0x002d, B:7:0x001a] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJIJ(com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene r2, java.lang.String r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "fetchScene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r3)
            java.lang.String r1 = ""
            if (r0 == 0) goto L1d
            if (r3 != 0) goto L10
            r3 = r1
        L10:
            kotlin.Pair r0 = LJIILJJIL(r3)
            java.lang.Object r0 = r0.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L30
        L1c:
            return r1
        L1d:
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r4)
            if (r0 == 0) goto L1c
            com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo r0 = LJIIIZ(r2, r4)
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.getToastContent()
            if (r0 != 0) goto L30
            return r1
        L30:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager.LJIJ(com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene, java.lang.String, java.lang.String):java.lang.String");
    }

    @JvmStatic
    public static final int LJIJI(String str, Boolean bool, boolean z) {
        if (str == null) {
            return 0;
        }
        if (bool != null) {
            return bool.booleanValue() ? 1 : 0;
        }
        if (!z) {
            return LJIILJJIL(str).getFirst().booleanValue() ? 1 : 0;
        }
        GroupActiveInfo groupActiveInfoLJIIIZ = LJIIIZ(UserActiveFetchScene.SESSION_PULL, str);
        if (groupActiveInfoLJIIIZ != null) {
            return groupActiveInfoLJIIIZ.getOnline() ? 1 : 0;
        }
        return 0;
    }

    @JvmStatic
    public static final void LIZLLL(final String groupId, final InterfaceC1854380yFN callback, final boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserActiveStatusManager groupId: ");
        sb.append(groupId);
        sb.append(", ");
        sb.append(LJIILIIL());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        if (groupId != null && groupId.length() != 0) {
            if (!LJIILIIL().LIZIZ()) {
                callback.ML(new IllegalStateException("User active fetch disabled"));
                return;
            }
            final UserActiveStatusRepository userActiveStatusRepositoryLJIIZILJ = LJIIZILJ();
            userActiveStatusRepositoryLJIIZILJ.getClass();
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Task.call(new Callable() { // from class: X.0yFE
                @Override // java.util.concurrent.Callable
                public final Object call() throws NumberFormatException {
                    long j;
                    UserActiveStatusRepository userActiveStatusRepository = userActiveStatusRepositoryLJIIZILJ;
                    String str = groupId;
                    InterfaceC1854380yFN interfaceC1854380yFN = callback;
                    boolean z2 = z;
                    userActiveStatusRepository.getClass();
                    if (str.length() == 0) {
                        interfaceC1854380yFN.ML(new IllegalArgumentException("groupId cannot be empty"));
                    } else if (userActiveStatusRepository.LIZ == null) {
                        interfaceC1854380yFN.ML(new IllegalStateException("internalConfig invalid"));
                    } else {
                        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                        long j2 = Long.parseLong(str);
                        Disposable disposable = userActiveStatusRepository.LJIIIZ;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        Observable<Long> observableObserveOn = Observable.interval(0L, 5L, TimeUnit.MINUTES).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread());
                        if (z2) {
                            j = Long.MAX_VALUE;
                        } else {
                            j = 1;
                        }
                        userActiveStatusRepository.LJIIIZ = observableObserveOn.take(j).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS3S0500100_36(userActiveStatusRepository, (UserActiveStatusRepository) j2, (long) concurrentHashMap2, (ConcurrentHashMap<String, Long>) linkedHashSet, (Set<String>) interfaceC1854380yFN, (InterfaceC1854380yFN) concurrentHashMap, (ConcurrentHashMap<String, GroupActiveInfo>) 0), 62));
                    }
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
            return;
        }
        callback.ML(new IllegalArgumentException("groupId cannot be empty"));
    }

    public static UserActiveComponent LJIIIIZZ(UserActiveFetchScene scene, String key, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!LJI) {
            return null;
        }
        C1854260yFB c1854260yFB = (C1854260yFB) LJII.getValue();
        c1854260yFB.getClass();
        InterfaceC530330KkG userActiveComponent = c1854260yFB.a.get(key);
        if (userActiveComponent == null && z) {
            userActiveComponent = new UserActiveComponent(scene, key);
            c1854260yFB.a.put(key, userActiveComponent);
            IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("创建UserActiveComponent: ");
            sb.append(scene.getValue());
            sb.append(", key: ");
            sb.append(key);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        if (!(userActiveComponent instanceof UserActiveComponent)) {
            return null;
        }
        return (UserActiveComponent) userActiveComponent;
    }

    public static void LJJIIZI(long j, long j2, String secUid) {
        InterfaceC530330KkG interfaceC530330KkG;
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        UserActiveStatusRepository userActiveStatusRepositoryLJIIZILJ = LJIIZILJ();
        userActiveStatusRepositoryLJIIZILJ.getClass();
        C1853550yE2 c1853550yE2 = userActiveStatusRepositoryLJIIZILJ.LIZJ().get(secUid);
        userActiveStatusRepositoryLJIIZILJ.LIZJ().put(secUid, new C1853550yE2(j, j2));
        if (userActiveStatusRepositoryLJIIZILJ.LJFF) {
            if ((c1853550yE2 != null && c1853550yE2.LIZ == j) || (interfaceC530330KkG = userActiveStatusRepositoryLJIIZILJ.LJ) == null) {
                return;
            }
            interfaceC530330KkG.eH0(UserActiveFetchScene.LOCAL_UPDATE, SetsKt__SetsKt.mutableSetOf(secUid));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJJIIZ(Map map, Map map2, UserActiveFetchScene scene) {
        InterfaceC530330KkG interfaceC530330KkG;
        Intrinsics.checkNotNullParameter(scene, "scene");
        UserActiveStatusRepository userActiveStatusRepositoryLJIIZILJ = LJIIZILJ();
        userActiveStatusRepositoryLJIIZILJ.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            C1853550yE2 c1853550yE2 = userActiveStatusRepositoryLJIIZILJ.LIZJ().get(entry.getKey());
            userActiveStatusRepositoryLJIIZILJ.LIZJ().put(entry.getKey(), entry.getValue());
            if (c1853550yE2 == null || c1853550yE2.LIZ != ((C1853550yE2) entry.getValue()).LIZ) {
                linkedHashSet.add(entry.getKey());
            }
        }
        for (Map.Entry entry2 : ((LinkedHashMap) map2).entrySet()) {
            String strLIZ = C1724880usV.LIZ(scene, (String) entry2.getKey());
            GroupActiveInfo groupActiveInfo = userActiveStatusRepositoryLJIIZILJ.LIZ().get(strLIZ);
            ((GroupActiveInfo) entry2.getValue()).setFetchTime(jCurrentTimeMillis);
            userActiveStatusRepositoryLJIIZILJ.LIZ().put(strLIZ, entry2.getValue());
            if (!Intrinsics.areEqual(groupActiveInfo, entry2.getValue())) {
                linkedHashSet.add(strLIZ);
            }
        }
        if (userActiveStatusRepositoryLJIIZILJ.LJFF && (!linkedHashSet.isEmpty()) && (interfaceC530330KkG = userActiveStatusRepositoryLJIIZILJ.LJ) != null) {
            interfaceC530330KkG.eH0(UserActiveFetchScene.LOCAL_UPDATE, linkedHashSet);
        }
    }

    public static void LJJIJ(String str, boolean z, BDNetworkTagContextProviderAdapter provider) {
        C1854230yF8 c1854230yF8;
        if (PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateInternalConfig from = ");
        sb.append(str);
        sb.append(", isColdUp = ");
        sb.append(z);
        sb.append(", config=");
        sb.append(LJIILIIL());
        IMLog.i("UserActiveStatusManager", StringBuilderCache.release(sb));
        UserActiveStatusReporter userActiveStatusReporter = (UserActiveStatusReporter) LJIIIZ.getValue();
        C1854230yF8 config = LJIILIIL();
        userActiveStatusReporter.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(provider, "provider");
        IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateConfig config=");
        sb2.append(config);
        sb2.append(", isColdUp=");
        sb2.append(z);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
        if (config.LIZJ() && ((c1854230yF8 = userActiveStatusReporter.a) == null || !c1854230yF8.LIZJ())) {
            userActiveStatusReporter.a = config.LIZ();
            if (z) {
                userActiveStatusReporter.LIZIZ(UserActiveReportScene.COLD_UP, provider);
            } else {
                userActiveStatusReporter.LJ(true);
            }
        } else {
            userActiveStatusReporter.a = config.LIZ();
            if (!config.LIZJ()) {
                userActiveStatusReporter.LIZLLL();
            }
        }
        UserActiveStatusRepository userActiveStatusRepositoryLJIIZILJ = LJIIZILJ();
        C1854230yF8 config2 = LJIILIIL();
        userActiveStatusRepositoryLJIIZILJ.getClass();
        Intrinsics.checkNotNullParameter(config2, "config");
        userActiveStatusRepositoryLJIIZILJ.LIZ = config2.LIZ();
    }

    @JvmStatic
    public static final void LJII(final UserActiveFetchScene fetchScene, final Set<C1724890usW> idList, final InterfaceC1854380yFN callback, boolean z) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(fetchScene, "fetchScene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserActiveStatusManager fetchUserActiveStatus scene: ");
        sb.append(fetchScene.getValue());
        sb.append(", ");
        if (idList != null) {
            numValueOf = Integer.valueOf(idList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(LJIILIIL());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        if (idList != null && !idList.isEmpty()) {
            if (!LJIILIIL().LIZIZ() && !z) {
                callback.ML(new IllegalStateException("User active fetch disabled ignore false"));
                return;
            }
            final UserActiveStatusRepository userActiveStatusRepositoryLJIIZILJ = LJIIZILJ();
            userActiveStatusRepositoryLJIIZILJ.getClass();
            Intrinsics.checkNotNullParameter(idList, "idList");
            Task.call(new Callable() { // from class: X.0yFD
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    UserActiveFetchScene userActiveFetchScene;
                    Long lValueOf;
                    boolean z2;
                    final UserActiveStatusRepository userActiveStatusRepository = userActiveStatusRepositoryLJIIZILJ;
                    final UserActiveFetchScene userActiveFetchScene2 = fetchScene;
                    Set<C1724890usW> set = idList;
                    final InterfaceC1854380yFN interfaceC1854380yFN = callback;
                    userActiveStatusRepository.getClass();
                    if (set != null && !set.isEmpty()) {
                        if (userActiveStatusRepository.LIZ == null) {
                            interfaceC1854380yFN.ML(new IllegalStateException("internalConfig invalid"));
                        } else {
                            int i = C1854330yFI.LIZ[userActiveFetchScene2.ordinal()];
                            if (i != 1 && i != 2) {
                                if (i != 3) {
                                    userActiveFetchScene = userActiveFetchScene2;
                                } else {
                                    userActiveFetchScene = UserActiveFetchScene.LONG_PRESS_PULL;
                                }
                            } else {
                                userActiveFetchScene = UserActiveFetchScene.SHARE_PULL;
                            }
                            long jLIZ = C539460Kyz.LIZ();
                            final ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                            final ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                            final ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
                            ArrayList arrayList = new ArrayList();
                            for (C1724890usW c1724890usW : set) {
                                if (c1724890usW.LIZ == IMEnum.ConversationType.GROUP_CHAT) {
                                    GroupActiveInfo groupActiveInfo = userActiveStatusRepository.LIZ().get(C1724880usV.LIZ(userActiveFetchScene2, c1724890usW.LIZIZ));
                                    if (groupActiveInfo != null) {
                                        boolean online = groupActiveInfo.getOnline();
                                        long fetchTime = groupActiveInfo.getFetchTime();
                                        if (online) {
                                            if (jLIZ - fetchTime < ((Number) userActiveStatusRepository.LJII.getValue()).intValue()) {
                                                IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("缓存未过期 key:");
                                                sb2.append(C1724880usV.LIZ(userActiveFetchScene2, c1724890usW.LIZIZ));
                                                sb2.append(", fetchTime: ");
                                                sb2.append(Long.valueOf(groupActiveInfo.getFetchTime()));
                                                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
                                                concurrentHashMap2.put(c1724890usW.LIZIZ, groupActiveInfo);
                                            }
                                        } else if (jLIZ - fetchTime < ((Number) userActiveStatusRepository.LJIIIIZZ.getValue()).intValue()) {
                                            IMModuleTag iMModuleTag2 = IMModuleTag.ACTIVE_STATUS;
                                            StringBuilder sb22 = StringBuilderCache.get();
                                            sb22.append("缓存未过期 key:");
                                            sb22.append(C1724880usV.LIZ(userActiveFetchScene2, c1724890usW.LIZIZ));
                                            sb22.append(", fetchTime: ");
                                            sb22.append(Long.valueOf(groupActiveInfo.getFetchTime()));
                                            IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb22), null);
                                            concurrentHashMap2.put(c1724890usW.LIZIZ, groupActiveInfo);
                                        }
                                    }
                                    IMModuleTag iMModuleTag3 = IMModuleTag.ACTIVE_STATUS;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("缓存过期 key:");
                                    sb3.append(C1724880usV.LIZ(userActiveFetchScene2, c1724890usW.LIZIZ));
                                    sb3.append(", fetchTime: ");
                                    if (groupActiveInfo != null) {
                                        lValueOf = Long.valueOf(groupActiveInfo.getFetchTime());
                                    } else {
                                        lValueOf = null;
                                    }
                                    sb3.append(lValueOf);
                                    IMLog2.LIZ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                                    arrayList.add(c1724890usW);
                                } else if (userActiveFetchScene2 != UserActiveFetchScene.FRONTIER_REFRESH && userActiveFetchScene2 != UserActiveFetchScene.SESSION_GUIDE_ONLINE) {
                                    String str = c1724890usW.LIZIZ;
                                    if (c1724890usW.LIZJ == 2) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        C1853550yE2 c1853550yE2 = userActiveStatusRepository.LIZJ().get(str);
                                        if (c1853550yE2 != null) {
                                            if (jLIZ - c1853550yE2.LIZIZ >= ((Number) userActiveStatusRepository.LJI.getValue()).intValue()) {
                                                long j = jLIZ - c1853550yE2.LIZ;
                                                C1854230yF8 c1854230yF8 = userActiveStatusRepository.LIZ;
                                                if (c1854230yF8 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("internalConfig");
                                                    c1854230yF8 = null;
                                                }
                                                if (j < c1854230yF8.LIZJ.LJI() * 1000) {
                                                }
                                            }
                                            concurrentHashMap.put(str, Long.valueOf(c1853550yE2.LIZ));
                                        }
                                        arrayList.add(c1724890usW);
                                    } else {
                                        C1853550yE2 c1853550yE22 = (C1853550yE2) ((ConcurrentHashMap) userActiveStatusRepository.LIZLLL.getValue()).get(str);
                                        if (c1853550yE22 != null) {
                                            if (jLIZ - c1853550yE22.LIZIZ >= ((Number) userActiveStatusRepository.LJI.getValue()).intValue()) {
                                                long j2 = jLIZ - c1853550yE22.LIZ;
                                                C1854230yF8 c1854230yF82 = userActiveStatusRepository.LIZ;
                                                if (c1854230yF82 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("internalConfig");
                                                    c1854230yF82 = null;
                                                }
                                                if (j2 < c1854230yF82.LIZJ.LJI() * 1000) {
                                                }
                                            }
                                            concurrentHashMap3.put(str, Long.valueOf(c1853550yE22.LIZ));
                                        }
                                        arrayList.add(c1724890usW);
                                    }
                                } else {
                                    arrayList.add(c1724890usW);
                                }
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("fetchUserActiveStatusInternal scene=");
                            sb4.append(userActiveFetchScene2.getValue());
                            sb4.append(": net = ");
                            sb4.append(arrayList.size());
                            sb4.append(", follow_each = ");
                            sb4.append(concurrentHashMap.size());
                            sb4.append(", group = ");
                            sb4.append(concurrentHashMap2.size());
                            sb4.append(", not_friend = ");
                            sb4.append(concurrentHashMap3.size());
                            IMLog.i(StringBuilderCache.release(sb4));
                            if (arrayList.isEmpty()) {
                                interfaceC1854380yFN.bF(new C1733480v6N(concurrentHashMap, concurrentHashMap2, concurrentHashMap3));
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                ArrayList arrayListSubList = arrayList;
                                while (true) {
                                    int iMin = Math.min(arrayListSubList.size(), 50);
                                    if (iMin <= 0) {
                                        break;
                                    }
                                    ArrayList arrayList3 = new ArrayList();
                                    ArrayList arrayList4 = new ArrayList();
                                    for (C1724890usW c1724890usW2 : arrayListSubList.subList(0, iMin)) {
                                        if (c1724890usW2.LIZ == IMEnum.ConversationType.GROUP_CHAT) {
                                            arrayList4.add(c1724890usW2.LIZIZ);
                                        } else {
                                            arrayList3.add(c1724890usW2.LIZIZ);
                                        }
                                    }
                                    String value = userActiveFetchScene.getValue();
                                    BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.UserActiveStatusRepository$fetchUserActiveStatusInternal$observable$1
                                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                                        public final int triggerType() {
                                            return 1;
                                        }
                                    };
                                    CommonNetApi commonNetApi = CommonNetApiUtil.LIZ;
                                    Observable<ActiveResponse> observableSubscribeOn = CommonNetApiUtil.LIZ.pullUserActiveStatus((String) BDNetworkTagManager.getInstance().buildBDNetworkTag(bDNetworkTagContextProviderAdapter).second, value, UExKt.LIZLLL(arrayList3), UExKt.LIZLLL(arrayList4)).subscribeOn(ImThreadManager.LIZLLL());
                                    Context contextLIZJ = C1740710vI2.LIZJ();
                                    Intrinsics.checkNotNullExpressionValue(contextLIZJ, "app(...)");
                                    if (NetworkUtils.isNetworkAvailable(contextLIZJ)) {
                                        Intrinsics.checkNotNull(observableSubscribeOn);
                                        arrayList2.add(observableSubscribeOn);
                                    }
                                    if (iMin == arrayListSubList.size()) {
                                        break;
                                    }
                                    arrayListSubList = arrayListSubList.subList(iMin, arrayListSubList.size());
                                }
                                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                                IMLog.i("fetchUserActiveStatusInternal observableList=" + arrayList2.size());
                                long jLIZ2 = C539460Kyz.LIZ();
                                Observable.concatEager(arrayList2).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS0S0600100_36(userActiveStatusRepository, (UserActiveStatusRepository) jLIZ2, (long) userActiveFetchScene2, (UserActiveFetchScene) concurrentHashMap, (ConcurrentHashMap<String, Long>) linkedHashSet, (Set<String>) concurrentHashMap2, (ConcurrentHashMap<String, GroupActiveInfo>) concurrentHashMap3, (ConcurrentHashMap<String, Long>) 1), 62), new AConsumerS123S0100000_36((Function1) new ALambdaS3S0500100_36(concurrentHashMap, (ConcurrentHashMap<String, Long>) concurrentHashMap2, (ConcurrentHashMap<String, GroupActiveInfo>) concurrentHashMap3, (ConcurrentHashMap<String, Long>) interfaceC1854380yFN, (InterfaceC1854380yFN) jLIZ2, (long) userActiveFetchScene2, (UserActiveFetchScene) 1), 62), new Action() { // from class: X.0yFF
                                    @Override // io.reactivex.functions.Action
                                    public final void run() {
                                        InterfaceC530330KkG interfaceC530330KkG;
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("fetchUserActiveStatusInternal onComplete: ");
                                        sb5.append(concurrentHashMap.size());
                                        sb5.append(", ");
                                        sb5.append(concurrentHashMap2.size());
                                        sb5.append(", ");
                                        sb5.append(concurrentHashMap3.size());
                                        IMLog.i(StringBuilderCache.release(sb5));
                                        interfaceC1854380yFN.bF(new C1733480v6N(concurrentHashMap, concurrentHashMap2, concurrentHashMap3));
                                        UserActiveStatusRepository userActiveStatusRepository2 = userActiveStatusRepository;
                                        UserActiveFetchScene userActiveFetchScene3 = userActiveFetchScene2;
                                        userActiveStatusRepository2.getClass();
                                        if (userActiveFetchScene3 != null && (userActiveFetchScene3 == UserActiveFetchScene.LONG_PRESS_PULL || userActiveFetchScene3 == UserActiveFetchScene.SHARE_PULL)) {
                                            EventBusWrapper.post(new Object() { // from class: X.0yFQ
                                            });
                                        }
                                        if (!linkedHashSet.isEmpty()) {
                                            UserActiveStatusRepository userActiveStatusRepository3 = userActiveStatusRepository;
                                            if (userActiveStatusRepository3.LJFF && (interfaceC530330KkG = userActiveStatusRepository3.LJ) != null) {
                                                interfaceC530330KkG.eH0(userActiveFetchScene2, linkedHashSet);
                                            }
                                        }
                                    }
                                });
                            }
                        }
                    } else {
                        interfaceC1854380yFN.ML(new IllegalArgumentException("Friend list cannot be empty"));
                    }
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
            return;
        }
        callback.ML(new IllegalArgumentException("Friend list cannot be empty"));
    }

    public static void LJJI(int i, List list, InterfaceC1754380ve5 interfaceC1754380ve5, int i2, int i3) {
        String strLJIIJJI;
        InterfaceC1754380ve5 interfaceC1754380ve52 = interfaceC1754380ve5;
        List list2 = list;
        if ((i3 & 2) != 0) {
            list2 = null;
        }
        if ((i3 & 4) != 0) {
            interfaceC1754380ve52 = null;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        String str = "";
        CommonNetApi commonNetApi = CommonNetApiUtil.LIZ;
        try {
            strLJIIJJI = GsonUtil.LJIIJJI(list2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.StringExtensionsKt", "praseListToJsonString", "java/lang/Exception", ProfileManager.VERSION);
            strLJIIJJI = "";
        }
        if (strLJIIJJI != null) {
            str = strLJIIJJI;
        }
        commonNetApi.sendPrivateActiveUpdateRequest(i, str, i2, 0).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS12S0202000_34(interfaceC1754380ve52, (InterfaceC1754380ve5) 0, i, (int) list2, (List<String>) 1), 61), new AConsumerS123S0100000_36((Function1) new ALambdaS918S0100000_34(interfaceC1754380ve52, 854), 61));
    }

    @JvmStatic
    public static final ActiveFetchHeartbeatChannel LJFF(UserActiveFetchScene fetchScene, Set<C1724890usW> set, InterfaceC1854380yFN callback, boolean z, boolean z2) {
        Integer numValueOf;
        ActiveFetchHeartbeatChannel activeFetchHeartbeatChannel;
        Intrinsics.checkNotNullParameter(fetchScene, "fetchScene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserActiveStatusManager fetchUserActiveStatus user: ");
        sb.append(fetchScene.getValue());
        sb.append(", ");
        if (set != null) {
            numValueOf = Integer.valueOf(set.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(LJIILIIL());
        sb.append(", ");
        sb.append(z);
        sb.append(", ");
        sb.append(z2);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        if (set != null && !set.isEmpty()) {
            if (!LJIILIIL().LIZIZ() && !z) {
                callback.ML(new IllegalStateException("User active fetch disabled"));
                return null;
            }
            int i = C1854320yFH.LIZ[fetchScene.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            HashMap<String, Double> map = UserActiveStatusSceneSwitchSettings.LIZ;
                            UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.USER_HEADER_HEARTBEAT;
                            if (((Number) UserActiveStatusSceneSwitchSettings.LIZIZ.getValue()).longValue() > 0 && UserActiveStatusSceneSwitchSettings.LIZ(userActiveFetchScene)) {
                                activeFetchHeartbeatChannel = new ActiveFetchHeartbeatChannel(userActiveFetchScene, LJIILIIL(), callback, z);
                            }
                        }
                        LJII(fetchScene, CollectionsKt___CollectionsKt.toMutableSet(set), callback, false);
                        return null;
                    }
                    activeFetchHeartbeatChannel = new ActiveFetchHeartbeatChannel(UserActiveFetchScene.SOCIAL_HEARTBEAT, LJIILIIL(), callback, z);
                } else {
                    activeFetchHeartbeatChannel = new ActiveFetchHeartbeatChannel(UserActiveFetchScene.CHAT_HEARTBEAT, LJIILIIL(), callback, z);
                }
            } else {
                activeFetchHeartbeatChannel = new ActiveFetchHeartbeatChannel(UserActiveFetchScene.SESSION_HEARTBEAT, LJIILIIL(), callback, z);
            }
            activeFetchHeartbeatChannel.LJ(CollectionsKt___CollectionsKt.toMutableSet(set), z2);
            return activeFetchHeartbeatChannel;
        }
        callback.ML(new IllegalArgumentException("Friend list cannot be empty"));
        return null;
    }
}
