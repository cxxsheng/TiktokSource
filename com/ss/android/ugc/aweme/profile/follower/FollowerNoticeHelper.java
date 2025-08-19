package com.ss.android.ugc.aweme.profile.follower;

import X.C0W44;
import X.C471360ITr;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.follower.FollowerNoticeHelper;
import com.ss.android.ugc.aweme.profile.follower.api.FollowerNoticeApi;
import com.ss.android.ugc.aweme.profile.follower.api.FollowerNoticeMarkReadApi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ProfileNewFollowerNotice;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS26S2000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;

/* loaded from: classes13.dex */
public final class FollowerNoticeHelper {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static WeakReference<C0W44> LIZJ;
    public static final AtomicInteger LIZLLL = new AtomicInteger(0);
    public static final AtomicLong LJ = new AtomicLong(0);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Scene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scene[] $VALUES;
        public static final Scene DEFAULT;
        public static final Scene FRONTIER;
        public final int VALUE;

        public static EnumEntries<Scene> getEntries() {
            return $ENTRIES;
        }

        public final int getVALUE() {
            return this.VALUE;
        }

        public static Scene[] values() {
            return (Scene[]) $VALUES.clone();
        }

        static {
            Scene scene = new Scene("DEFAULT", 0, 0);
            DEFAULT = scene;
            Scene scene2 = new Scene("FRONTIER", 1, 1);
            FRONTIER = scene2;
            Scene[] sceneArr = {scene, scene2};
            $VALUES = sceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        }

        public static Scene valueOf(String str) {
            return (Scene) Enum.valueOf(Scene.class, str);
        }

        public Scene(String str, int i, int i2) {
            this.VALUE = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UpdateCountScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UpdateCountScene[] $VALUES;
        public static final UpdateCountScene ACCOUNT_CHANGE;
        public static final UpdateCountScene FETCH_NOTICE;
        public static final UpdateCountScene MARK_READ;
        public static final UpdateCountScene PROFILE_SELF;
        public final int VALUE;

        public static EnumEntries<UpdateCountScene> getEntries() {
            return $ENTRIES;
        }

        public final int getVALUE() {
            return this.VALUE;
        }

        public static UpdateCountScene[] values() {
            return (UpdateCountScene[]) $VALUES.clone();
        }

        static {
            UpdateCountScene updateCountScene = new UpdateCountScene("PROFILE_SELF", 0, 0);
            PROFILE_SELF = updateCountScene;
            UpdateCountScene updateCountScene2 = new UpdateCountScene("FETCH_NOTICE", 1, 1);
            FETCH_NOTICE = updateCountScene2;
            UpdateCountScene updateCountScene3 = new UpdateCountScene("MARK_READ", 2, 2);
            MARK_READ = updateCountScene3;
            UpdateCountScene updateCountScene4 = new UpdateCountScene("ACCOUNT_CHANGE", 3, 3);
            ACCOUNT_CHANGE = updateCountScene4;
            UpdateCountScene[] updateCountSceneArr = {updateCountScene, updateCountScene2, updateCountScene3, updateCountScene4};
            $VALUES = updateCountSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(updateCountSceneArr);
        }

        public static UpdateCountScene valueOf(String str) {
            return (UpdateCountScene) Enum.valueOf(UpdateCountScene.class, str);
        }

        public UpdateCountScene(String str, int i, int i2) {
            this.VALUE = i2;
        }
    }

    public static int LIZIZ() {
        return LIZLLL.get();
    }

    public static long LIZJ() {
        return LJ.get();
    }

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0W43
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "FollowerNoticeHelper";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z) {
                    boolean z2 = FollowerNoticeHelper.LIZ;
                    FollowerNoticeHelper.LJI(new ProfileNewFollowerNotice(0, 0L), Integer.valueOf(FollowerNoticeHelper.UpdateCountScene.ACCOUNT_CHANGE.getVALUE()));
                }
            }
        });
    }

    public static boolean LIZLLL() {
        if (!ABManager.getInstance().getBooleanValue(false, "new_fans_count_remind", 31744, false)) {
            return false;
        }
        return true;
    }

    public static void LJFF(User user) {
        Integer numValueOf;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilder.appendParam("show_cnt", LIZIZ());
        if (user != null) {
            numValueOf = Integer.valueOf(user.getFansCount());
        } else {
            numValueOf = null;
        }
        eventMapBuilder.appendParam("to_fans_num", numValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("relation_tab_notice_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.follower.FollowerNoticeHelper", "com.ss.android.ugc.aweme.profile.follower.FollowerNoticeHelper", "mobNoticeShow", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
    }

    public static void LIZ(Integer num, Function1 function1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchFollowerNotice scene ");
        sb.append(num);
        ALog.i("FollowerNotice", StringBuilderCache.release(sb));
        if (!LIZLLL()) {
            ALog.i("FollowerNotice", "fetchFollowerNotice failed for experiment");
        } else {
            FollowerNoticeApi.LIZ(FollowerNoticeApi.Scene.FRONTIER.getVALUE(), new ALambdaS903S0100000_19(function1, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 558), AFLambdaS377S0000000_19.get$arr$(435));
        }
    }

    public static void LJ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markFollowerNoticeRead from ");
        sb.append(str);
        sb.append(" fromPre ");
        sb.append(str2);
        ALog.i("FollowerNotice", StringBuilderCache.release(sb));
        if (!LIZLLL()) {
            ALog.i("FollowerNotice", "markFollowerNoticeRead failed for experiment");
            return;
        }
        if (!LIZ) {
            ALog.i("FollowerNotice", "markFollowerNoticeRead failed for hasCountUpdate==false");
            LIZ(Integer.valueOf(Scene.DEFAULT.getVALUE()), new ALambdaS26S2000000_19(str, str2, 5));
        } else {
            if (LIZIZ() <= 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("markFollowerNoticeRead failed for count-");
                sb2.append(LIZIZ());
                ALog.i("FollowerNotice", StringBuilderCache.release(sb2));
                return;
            }
            FollowerNoticeMarkReadApi.LIZ(new C471360ITr(str, str2), AFLambdaS377S0000000_19.get$arr$(436), AFLambdaS377S0000000_19.get$arr$(437));
        }
    }

    public static void LJI(ProfileNewFollowerNotice profileNewFollowerNotice, Integer num) {
        long jLongValue;
        Long readTime;
        Long readTime2;
        Long readTime3;
        long jLongValue2 = 0;
        if (profileNewFollowerNotice != null && (readTime3 = profileNewFollowerNotice.getReadTime()) != null) {
            jLongValue = readTime3.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue > 0 && LIZJ() > 0) {
            if (profileNewFollowerNotice != null && (readTime2 = profileNewFollowerNotice.getReadTime()) != null) {
                jLongValue2 = readTime2.longValue();
            }
            if (jLongValue2 < LIZJ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateProfileNewFollowerNotice illegal scene ");
                sb.append(num);
                sb.append(" notice?.readTime: ");
                Integer count = null;
                if (profileNewFollowerNotice != null) {
                    readTime = profileNewFollowerNotice.getReadTime();
                } else {
                    readTime = null;
                }
                sb.append(readTime);
                sb.append(" count:");
                if (profileNewFollowerNotice != null) {
                    count = profileNewFollowerNotice.getCount();
                }
                sb.append(count);
                sb.append("  local readTime:");
                sb.append(LIZJ());
                sb.append(" count:");
                sb.append(LIZIZ());
                ALog.i("FollowerNotice", StringBuilderCache.release(sb));
                return;
            }
        }
        if (profileNewFollowerNotice != null) {
            Integer count2 = profileNewFollowerNotice.getCount();
            if (count2 != null) {
                int iIntValue = count2.intValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setCount count ");
                sb2.append(iIntValue);
                sb2.append(" scene ");
                sb2.append(num);
                ALog.i("FollowerNotice", StringBuilderCache.release(sb2));
                LIZ = true;
                LIZLLL.set(iIntValue);
            }
            Long readTime4 = profileNewFollowerNotice.getReadTime();
            if (readTime4 != null) {
                long jLongValue3 = readTime4.longValue();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("setReadTime time ");
                sb3.append(jLongValue3);
                sb3.append(", current readTime ");
                AtomicLong atomicLong = LJ;
                sb3.append(atomicLong.get());
                ALog.i("FollowerNotice", StringBuilderCache.release(sb3));
                atomicLong.set(jLongValue3);
            }
        }
    }
}
