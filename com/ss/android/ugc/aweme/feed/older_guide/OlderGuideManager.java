package com.ss.android.ugc.aweme.feed.older_guide;

import X.C09E0;
import X.C0LNW;
import X.C112J;
import X.C112K;
import X.C1EI3;
import X.C2269631Dlm;
import X.C2277021Dxh;
import X.C2283081EHv;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class OlderGuideManager {
    public static Map<String, SameGuideShown> LIZJ;
    public static Integer LJFF;
    public static final OlderGuideManager LIZ = new OlderGuideManager();
    public static boolean LIZIZ = true;
    public static final C1EI3 LIZLLL = new TypeToken<Map<String, SameGuideShown>>() { // from class: X.1EI3
    };
    public static final SameGuideShown LJ = new SameGuideShown(0, 0, false);

    public static final class SameGuideShown {

        @SerializedName("count")
        public int count;

        @SerializedName("done")
        public boolean done;

        @SerializedName("last_time")
        public long lastTime;

        private Object[] getObjects() {
            return new Object[]{Long.valueOf(this.lastTime), Integer.valueOf(this.count), Boolean.valueOf(this.done)};
        }

        public final SameGuideShown copy(long j, int i, boolean z) {
            return new SameGuideShown(j, i, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SameGuideShown) {
                return CheckNpe.checkEqual(((SameGuideShown) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("OlderGuideManager$SameGuideShown:%s,%s,%s", getObjects());
        }

        public final int getCount() {
            return this.count;
        }

        public final boolean getDone() {
            return this.done;
        }

        public final long getLastTime() {
            return this.lastTime;
        }

        public SameGuideShown() {
            this(0L, 0, false);
        }

        public final void setCount(int i) {
            this.count = i;
        }

        public final void setDone(boolean z) {
            this.done = z;
        }

        public final void setLastTime(long j) {
            this.lastTime = j;
        }

        public SameGuideShown(long j, int i, boolean z) {
            this.lastTime = j;
            this.count = i;
            this.done = z;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            r7 = 0
            r6 = 1
            if (r0 != 0) goto L2f
            java.lang.String r0 = "checkUserConfig -- user not login"
            LJIIIZ(r8, r0)
            r5 = 0
        L12:
            r7 = r5
            if (r7 != 0) goto L2e
        L15:
            com.ss.android.ugc.aweme.feed.older_guide.OlderGuideSetting r0 = X.C2269631Dlm.LIZ()
            java.util.List r0 = r0.getGuideHopper()
            if (r0 != 0) goto L23
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L23:
            java.lang.String r1 = "user"
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L5b
            LJIIJ(r1)
        L2e:
            return r7
        L2f:
            r5 = 1
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r0 = r0.isTeenModeON()
            if (r0 == 0) goto L41
            java.lang.String r0 = "checkUserConfig -- user teen mode is on"
            LJIIIZ(r8, r0)
            r5 = 0
            goto L12
        L41:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto L12
            long r3 = r0.getAgeStage()
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L12
            java.lang.String r0 = "checkUserConfig -- user is under the age limit"
            LJIIIZ(r8, r0)
            goto L15
        L5b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager.LJ():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0085 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ() {
        /*
            r8 = this;
            r7 = 1
            java.lang.String r0 = LJII(r7)
            com.bytedance.keva.Keva r5 = com.bytedance.keva.Keva.getRepo(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.util.Map r6 = LJIIIIZZ(r5)
            java.lang.String r4 = "COMMENT"
            java.lang.Object r3 = r6.get(r4)
            if (r3 != 0) goto L23
            com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager$SameGuideShown r3 = new com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager$SameGuideShown
            r1 = 0
            r0 = 0
            r3.<init>(r1, r0, r0)
            r6.put(r4, r3)
        L23:
            com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager$SameGuideShown r3 = (com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager.SameGuideShown) r3
            boolean r0 = r3.getDone()
            r3 = 0
            if (r0 == 0) goto L4f
            java.lang.String r0 = "checkKeva -- has done comment"
            LJIIIZ(r8, r0)
            r4 = 0
        L32:
            r3 = r4
            if (r3 != 0) goto L4e
        L35:
            com.ss.android.ugc.aweme.feed.older_guide.OlderGuideSetting r0 = X.C2269631Dlm.LIZ()
            java.util.List r0 = r0.getGuideHopper()
            if (r0 != 0) goto L43
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L43:
            java.lang.String r1 = "spin_keva"
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L85
            LJIIJ(r1)
        L4e:
            return r3
        L4f:
            r4 = 1
            java.util.Calendar r1 = java.util.Calendar.getInstance()
            r0 = 5
            int r1 = r1.get(r0)
            java.lang.String r0 = "LAST_SHOW_SPIN_COUNT"
            int r2 = r5.getInt(r0, r3)
            java.lang.String r0 = "LAST_SHOW_SPIN_DATE"
            int r0 = r5.getInt(r0, r1)
            if (r0 != r1) goto L32
            com.ss.android.ugc.aweme.feed.older_guide.OlderGuideSetting r0 = X.C2269631Dlm.LIZ()
            int r0 = r0.getSpinGuideCount()
            if (r0 > r2) goto L32
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkKeva -- count is over: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            LJIIIZ(r8, r0)
            goto L35
        L85:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager.LIZIZ():boolean");
    }

    public static String LJII(boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("older_guide_repo_name_");
            sb.append(AccountProxyService.userService().getCurUserId());
            return StringBuilderCache.release(sb);
        }
        return "older_guide_repo_name";
    }

    public static void LJIIJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("type", type);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("guide_masking_avoid", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager", "com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager", "mobAvoid$common_feed_release", "(Ljava/lang/String;)V", "0");
    }

    public static Map LJIIIIZZ(Keva keva) {
        Object obj = null;
        try {
            if (LIZJ == null) {
                Object objFromJson = C09E0.LIZ().fromJson(keva.getString("same_older_guide_shown", "{}"), LIZLLL.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                LIZJ = (Map) objFromJson;
            }
            Map<String, SameGuideShown> map = LIZJ;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sameGuideShowList");
                return null;
            }
            return map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.old11.old12", "gsamgusli", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Object obj2 = (Void) obj;
            if (obj2 != null) {
                return (Map) obj2;
            }
            return new LinkedHashMap();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            r4 = this;
            boolean r0 = r5.isAd()
            r3 = 0
            r2 = 1
            if (r0 != 0) goto L2e
            r1 = 1
            boolean r0 = r5.isLive()
            if (r0 != r2) goto L4a
            java.lang.String r0 = "checkAwemeConfig -- aweme is live"
            LJIIIZ(r4, r0)
        L14:
            com.ss.android.ugc.aweme.feed.older_guide.OlderGuideSetting r0 = X.C2269631Dlm.LIZ()
            java.util.List r0 = r0.getGuideHopper()
            if (r0 != 0) goto L22
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L22:
            java.lang.String r1 = "aweme"
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L4e
            LJIIJ(r1)
        L2d:
            return r3
        L2e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkAwemeConfig -- aweme is ad: "
            r1.append(r0)
            boolean r0 = r5.isAd()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            LJIIIZ(r4, r0)
            r1 = 0
        L4a:
            r3 = r1
            if (r3 != 0) goto L2d
            goto L14
        L4e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public final void LJI(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doneSomeConsumption(type: ");
        sb.append(type);
        sb.append(')');
        LJIIIZ(this, StringBuilderCache.release(sb));
        Keva repo = Keva.getRepo(LJII(true));
        Intrinsics.checkNotNull(repo);
        Map mapLJIIIIZZ = LJIIIIZZ(repo);
        Object sameGuideShown = mapLJIIIIZZ.get(type);
        if (sameGuideShown == null) {
            sameGuideShown = new SameGuideShown(0L, 0, false);
            mapLJIIIIZZ.put(type, sameGuideShown);
        }
        ((SameGuideShown) sameGuideShown).setDone(true);
        repo.storeString("same_older_guide_shown", GsonProtectorUtils.toJson(C09E0.LIZ(), mapLJIIIIZZ));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager r11) {
        /*
            r10 = this;
            r9 = 0
            r8 = 1
            if (r11 != 0) goto L27
            java.lang.String r0 = "checkSpinDialog -- manager is null"
            LJIIIZ(r10, r0)
            r1 = 0
        La:
            r9 = r1
            if (r9 != 0) goto L26
        Ld:
            com.ss.android.ugc.aweme.feed.older_guide.OlderGuideSetting r0 = X.C2269631Dlm.LIZ()
            java.util.List r0 = r0.getGuideHopper()
            if (r0 != 0) goto L1b
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L1b:
            java.lang.String r1 = "spin_dialog"
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto Lb1
            LJIIJ(r1)
        L26:
            return r9
        L27:
            r1 = 1
            r0 = 1
            boolean r7 = r11.isOlderGuideShowing(r0)
            r0 = 1
            boolean r6 = r11.isSwipeUpGuideShowing(r0)
            r0 = 1
            boolean r5 = r11.isLoginPanelShowing(r0)
            r0 = 1
            boolean r4 = r11.isDownloadDialogShowing(r0)
            r0 = 1
            boolean r3 = r11.isSharePanelShowing(r0)
            r0 = 1
            boolean r2 = r11.isDownloadedVideoShareDialogShowing(r0)
            if (r7 != 0) goto L7b
            if (r6 != 0) goto L7b
            if (r5 != 0) goto L7b
            if (r4 != 0) goto L7b
            if (r3 != 0) goto L7b
            if (r2 != 0) goto L7b
            com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger r0 = com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger.LIZ
            java.util.List r0 = com.bytedance.ies.popviewmanager.PopViewManager.LJI(r0)
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L67
            java.lang.String r0 = "checkSpinDialog -- enterHomeTrigger's list isn't empty"
            LJIIIZ(r10, r0)
            r1 = 0
            goto La
        L67:
            com.ss.android.ugc.aweme.main.manager.AppForegroundTrigger r0 = com.ss.android.ugc.aweme.main.manager.AppForegroundTrigger.LIZ
            java.util.List r0 = com.bytedance.ies.popviewmanager.PopViewManager.LJI(r0)
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto La
            java.lang.String r0 = "checkSpinDialog -- appForegroundTrigger's list isn't empty"
            LJIIIZ(r10, r0)
            goto Ld
        L7b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkSpinDialog -- "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", "
            r1.append(r0)
            r1.append(r6)
            r1.append(r0)
            r1.append(r5)
            r1.append(r0)
            r1.append(r4)
            r1.append(r0)
            r1.append(r3)
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            LJIIIZ(r10, r0)
            r1 = 0
            goto La
        Lb1:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager.LIZLLL(com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager):boolean");
    }

    public static void LJIIIZ(OlderGuideManager olderGuideManager, String msg) {
        olderGuideManager.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final boolean LIZJ(int i, String str) {
        Integer num;
        int spinGuideInterval = C2269631Dlm.LIZ().getSpinGuideInterval();
        if (Intrinsics.areEqual(str, "homepage_familiar") && (num = LJFF) != null) {
            Intrinsics.checkNotNull(num);
            if (i < num.intValue() + spinGuideInterval) {
                Integer num2 = LJFF;
                Intrinsics.checkNotNull(num2);
                if (i > num2.intValue() - spinGuideInterval) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkLastSpin -- ");
                    sb.append(LJFF);
                    sb.append(", ");
                    sb.append(i);
                    LJIIIZ(this, StringBuilderCache.release(sb));
                    List<String> guideHopper = C2269631Dlm.LIZ().getGuideHopper();
                    if (guideHopper == null) {
                        guideHopper = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (!guideHopper.contains("last_spin")) {
                        LJIIJ("last_spin");
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.feed.older_guide.OlderGuideConfig LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme r19, com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager r20) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.older_guide.OlderGuideManager.LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager):com.ss.android.ugc.aweme.feed.older_guide.OlderGuideConfig");
    }

    public static void LJFF(OlderGuideManager olderGuideManager, ViewGroup viewGroup, DialogShowingManager dialogShowingManager) {
        olderGuideManager.getClass();
        if (viewGroup != null && dialogShowingManager != null) {
            C2283081EHv.LIZIZ(viewGroup, dialogShowingManager, true, true, false, false, 48);
        }
    }

    public final void LJIIJJI(String str, Fragment fragment, OlderGuideConfig guideConfig, ViewGroup viewGroup, FeedViewPagerContext feedViewPagerContext, View view) {
        Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
        if (fragment != null && viewGroup != null && feedViewPagerContext != null) {
            C112K c112k = C112J.LIZJ;
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C112J c112jLIZ = C112K.LIZ(c112k, context, new C2277021Dxh(fragment, viewGroup, view, feedViewPagerContext));
            Bundle bundle = new Bundle();
            bundle.putParcelable("GUIDE_CONFIG", guideConfig);
            bundle.putString("enter_from", str);
            OlderGuideTrigger olderGuideTrigger = OlderGuideTrigger.LIZ;
            olderGuideTrigger.getClass();
            PopViewManager.LJIIIIZZ(fragment, new String[]{C0LNW.LIZ(olderGuideTrigger)}, new ALambdaS878S0100000_47(bundle, 185));
            PopViewManager.LJIIJJI(c112jLIZ, olderGuideTrigger);
            LJIIIZ(this, "show -- hasTriggered");
            Keva repo = Keva.getRepo(LJII(true));
            Intrinsics.checkNotNull(repo);
            Map mapLJIIIIZZ = LJIIIIZZ(repo);
            String strType = guideConfig.type();
            Object sameGuideShown = mapLJIIIIZZ.get(strType);
            if (sameGuideShown == null) {
                sameGuideShown = new SameGuideShown(0L, 0, false);
                mapLJIIIIZZ.put(strType, sameGuideShown);
            }
            SameGuideShown sameGuideShown2 = (SameGuideShown) sameGuideShown;
            sameGuideShown2.setLastTime(System.currentTimeMillis());
            sameGuideShown2.setCount(sameGuideShown2.getCount() + 1);
            Gson gsonLIZ = C09E0.LIZ();
            Map<String, SameGuideShown> map = LIZJ;
            if (map == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sameGuideShowList");
                map = null;
            }
            repo.storeString("same_older_guide_shown", GsonProtectorUtils.toJson(gsonLIZ, map));
            repo.storeLong("last_older_guide_show_time", sameGuideShown2.getLastTime());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show(");
        sb.append(guideConfig);
        sb.append(", ");
        sb.append(viewGroup);
        sb.append(", ");
        sb.append(feedViewPagerContext);
        sb.append(", ");
        sb.append(view);
        sb.append(") failed");
        LJIIIZ(this, StringBuilderCache.release(sb));
        LJIIJ("view");
    }
}
