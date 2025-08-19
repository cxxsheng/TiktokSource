package com.bytedance.android.ug.expore.widget.action;

import X.AbstractC1113390eyE;
import X.AbstractC464630I3u;
import X.C1112940exV;
import X.C1113350eyA;
import X.C1116990f42;
import X.C1117000f43;
import X.C1118070f5m;
import X.C1118080f5n;
import X.C1118100f5p;
import X.C1118120f5r;
import X.C398180Fcb;
import X.InterfaceC1117050f48;
import X.InterfaceC464590I3q;
import android.content.Context;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.bytedance.android.ug.expore.widget.action.FriendFakeIconWidgetAction;
import com.bytedance.android.ug.expore.widget.experiment.FriendDialogShowCountExperiment;
import com.bytedance.android.ug.expore.widget.experiment.FriendDialogShowIntervalExperiment;
import com.bytedance.android.ug.expore.widget.experiment.FriendFakeIconExperiment;
import com.bytedance.android.ug.legacy.api.experiment.FamiliarDesktopIconStyleExperiment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.FakeIconType;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.example.ug.explore.api.widget.utils.RomStatusUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FriendFakeIconWidgetAction extends AbstractC1113390eyE {
    public static final FriendFakeIconWidgetAction g = new FriendFakeIconWidgetAction();
    public static final C1118070f5m h = new C398180Fcb() { // from class: X.0f5m
        {
            FriendFakeIconWidgetAction friendFakeIconWidgetAction = FriendFakeIconWidgetAction.g;
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIJJI(Context context, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Keva keva = C1118080f5n.LIZ;
            C1118080f5n.LIZLLL(FakeIconType.FRIEND, System.currentTimeMillis());
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIJ(Context context, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            FakeIconType fakeIconType = FakeIconType.FRIEND;
            Intrinsics.checkNotNullParameter(fakeIconType, "fakeIconType");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C1118140f5t.LIZ(fakeIconType);
            eventMapBuilderNewBuilder.appendParam("icon_type", "friend_icon");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("icon_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.util.WidgetMobUtil", "com.bytedance.android.ug.expore.widget.util.WidgetMobUtil", "mobIconClick", "(Lcom/example/ug/explore/api/widget/FakeIconType;)V", "0");
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZJ(Context context, int i2, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (((Number) FamiliarDesktopIconStyleExperiment.LIZ.getValue()).intValue() == 3) {
                super.LIZJ(context, i2, bundle);
            }
            FakeIconType fakeIconType = FakeIconType.FRIEND;
            Intrinsics.checkNotNullParameter(fakeIconType, "fakeIconType");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C1118140f5t.LIZ(fakeIconType);
            eventMapBuilderNewBuilder.appendParam("icon_type", "friend_icon");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("icon_remove", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.util.WidgetMobUtil", "com.bytedance.android.ug.expore.widget.util.WidgetMobUtil", "mobIconRemove", "(Lcom/example/ug/explore/api/widget/FakeIconType;)V", "0");
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LJIIIZ(android.content.Context r10, android.os.Bundle r11, int[] r12) throws android.content.res.Resources.NotFoundException {
            /*
                r9 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                java.lang.String r0 = "widgetIds"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                int r7 = r12.length
                r6 = 0
                r5 = 0
            Ld:
                if (r5 >= r7) goto Le2
                r4 = r12[r5]
                r2 = 1
                if (r11 == 0) goto L84
                java.lang.String r0 = "need_update_red_point_count"
                boolean r0 = r11.getBoolean(r0)
                if (r0 != r2) goto L54
                com.example.ug.explore.api.widget.utils.AppWidgetUtils r0 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZ
                r0.getClass()
                com.example.ug.explore.api.widget.utils.InstallStatusUtil r1 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZIZ()
                com.example.ug.explore.api.widget.AppWidgetKey r0 = com.example.ug.explore.api.widget.AppWidgetKey.FRIEND_WIDGET
                r1.getClass()
                boolean r0 = com.example.ug.explore.api.widget.utils.InstallStatusUtil.LJIIIIZZ(r0)
                if (r0 == 0) goto L4b
                kotlin.Lazy r0 = com.bytedance.android.ug.expore.widget.experiment.FriendFakeIconExperiment.LIZ
                java.lang.Object r0 = r0.getValue()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                if (r0 != r2) goto L4b
                java.lang.String r0 = "update_red_point_count"
                int r1 = r11.getInt(r0)
                if (r1 <= 0) goto L4e
                com.bytedance.android.ug.expore.widget.action.FriendFakeIconWidgetAction r0 = com.bytedance.android.ug.expore.widget.action.FriendFakeIconWidgetAction.g
                r0.LJJJIL(r1, r4, r10)
            L4b:
                int r5 = r5 + 1
                goto Ld
            L4e:
                com.bytedance.android.ug.expore.widget.action.FriendFakeIconWidgetAction r0 = com.bytedance.android.ug.expore.widget.action.FriendFakeIconWidgetAction.g
                r0.LJJJ(r4, r10)
                goto L4b
            L54:
                java.lang.String r0 = "clear_red_point_count"
                boolean r0 = r11.getBoolean(r0)
                if (r0 != r2) goto L84
                com.example.ug.explore.api.widget.utils.AppWidgetUtils r0 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZ
                r0.getClass()
                com.example.ug.explore.api.widget.utils.InstallStatusUtil r1 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZIZ()
                com.example.ug.explore.api.widget.AppWidgetKey r0 = com.example.ug.explore.api.widget.AppWidgetKey.FRIEND_WIDGET
                r1.getClass()
                boolean r0 = com.example.ug.explore.api.widget.utils.InstallStatusUtil.LJIIIIZZ(r0)
                if (r0 == 0) goto L4b
                kotlin.Lazy r0 = com.bytedance.android.ug.expore.widget.experiment.FriendFakeIconExperiment.LIZ
                java.lang.Object r0 = r0.getValue()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                if (r0 != r2) goto L4b
                com.bytedance.android.ug.expore.widget.action.FriendFakeIconWidgetAction r0 = com.bytedance.android.ug.expore.widget.action.FriendFakeIconWidgetAction.g
                r0.LJJJ(r4, r10)
                goto L4b
            L84:
                com.bytedance.android.ug.expore.widget.action.FriendFakeIconWidgetAction r3 = com.bytedance.android.ug.expore.widget.action.FriendFakeIconWidgetAction.g
                boolean r0 = r3.f
                if (r0 == 0) goto Ld1
                int[] r1 = new int[r2]
                r0 = 53
                r1[r6] = r0
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.notice.api.NoticeManager.LIZ
                int r8 = com.ss.android.ugc.aweme.notice.api.NoticeManager.LJI(r1)
                com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(r6)
                com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService r0 = r0.getExperimentService()
                r0.LJJLIIIJILLIZJL()
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "the red badge count of friend widget is "
                r1.append(r0)
                r1.append(r8)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r2 = 4
                java.lang.String r1 = "DesktopWidgetAction"
                com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r1, r0)
                com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.ITeenModeBusinessService r0 = com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl.LIZLLL()
                boolean r0 = r0.isTeenModeOn()
                if (r0 == 0) goto Lca
                java.lang.String r0 = "set count 0 for teen mode"
                com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r1, r0)
            Lc6:
                r3.LJJJ(r4, r10)
                goto L4b
            Lca:
                if (r8 <= 0) goto Lc6
                r3.LJJJIL(r8, r4, r10)
                goto L4b
            Ld1:
                android.widget.RemoteViews r2 = new android.widget.RemoteViews
                java.lang.String r1 = r10.getPackageName()
                r0 = 2131558435(0x7f0d0023, float:1.8742186E38)
                r2.<init>(r1, r0)
                r3.LJJJI(r4, r6, r10)
                goto L4b
            Le2:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1118070f5m.LJIIIZ(android.content.Context, android.os.Bundle, int[]):void");
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIIIZZ(int i2, Context context, Bundle bundle, String addWidgetType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
            if (((Number) FamiliarDesktopIconStyleExperiment.LIZ.getValue()).intValue() == 3) {
                super.LJIIIIZZ(i2, context, bundle, addWidgetType);
            }
        }
    };
    public static final Function0<String> i = AFLambdaS300S0000000_4.get$arr$(91);

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i2, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return h;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.FRIEND_WIDGET;
    }

    public final void LJJJ(int i2, Context context) {
        CrashlyticsWrapper.log(4, "FriendFakeIconWidgetActionNew", "FriendFakeIconWidgetActionNew clear red dot, count");
        new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d0023).setViewVisibility(R.id.a3, 4);
        LJJJI(i2, 0, context);
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final List<AbstractC464630I3u> LJIL(AppWidgetKey key, Bundle bundle) throws NumberFormatException {
        boolean z;
        Object objEmptyList;
        String strLIZ;
        boolean z2;
        boolean z3;
        int iIntValue;
        int iIntValue2;
        int iLIZJ;
        boolean z4;
        boolean z5;
        C1118120f5r c1118120f5r;
        C1118120f5r c1118120f5r2;
        C1118120f5r c1118120f5r3;
        Intrinsics.checkNotNullParameter(key, "key");
        if (((Number) FamiliarDesktopIconStyleExperiment.LIZ.getValue()).intValue() == 3) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return super.LJIL(key, bundle);
        }
        C1118100f5p.LIZ.getClass();
        Map<String, C1118120f5r> mapLIZ = C1118100f5p.LIZ().LIZ();
        if (mapLIZ != null && (c1118120f5r3 = mapLIZ.get(FakeIconType.FRIEND.getType())) != null) {
            objEmptyList = Integer.valueOf(c1118120f5r3.LJ());
        } else {
            objEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        FakeIconType fakeIconType = FakeIconType.FRIEND;
        Map<String, C1118120f5r> mapLIZ2 = C1118100f5p.LIZ().LIZ();
        if (mapLIZ2 == null || (c1118120f5r2 = mapLIZ2.get(fakeIconType.getType())) == null || (strLIZ = c1118120f5r2.LIZ()) == null) {
            strLIZ = "";
        }
        if (!C1116990f42.LJFF.LIZ(strLIZ)) {
            CrashlyticsWrapper.log(5, "FriendFakeIconWidgetActionNew", "gecko is not enable, install friend fakeIcon false, return");
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Keva keva = C1118080f5n.LIZ;
        Intrinsics.checkNotNullParameter(fakeIconType, "fakeIconType");
        Keva keva2 = C1118080f5n.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fakeIconType.getType());
        sb.append("key_everyday_enter_count");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1118080f5n.LIZ());
        sb2.append(C1118080f5n.LIZJ(fakeIconType) + 1);
        keva2.storeString(strRelease, StringBuilderCache.release(sb2));
        int iLIZJ2 = C1118080f5n.LIZJ(fakeIconType);
        boolean z6 = !PopViewManager.LJFF().isEmpty();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("try install friend fakeIcon, showTime: ");
        sb3.append(objEmptyList);
        sb3.append(", enterCount: ");
        sb3.append(iLIZJ2);
        sb3.append(", hasShowingPopView: ");
        sb3.append(z6);
        CrashlyticsWrapper.log(4, "FriendFakeIconWidgetActionNew", StringBuilderCache.release(sb3));
        if ((objEmptyList instanceof Integer) && iLIZJ2 == ((Number) objEmptyList).intValue() && !z6) {
            if (((Number) FriendFakeIconExperiment.LIZ.getValue()).intValue() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zIsLogin = AccountProxyService.userService().isLogin();
            int newFriendCount = AccountProxyService.userService().getCurUser().getNewFriendCount();
            int intValue = 20;
            try {
                intValue = SettingsManager.getInstance().getIntValue("android_friend_count_config", 20);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.w.set17.fri17", "gva", "java/lang/Exception", ProfileManager.VERSION);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("check FriendFakeIconWidgetActionNew widget is sceneEnable, friendCount: ");
            sb4.append(newFriendCount);
            sb4.append("settingFriendCount: ");
            sb4.append(intValue);
            sb4.append(", isLogin: ");
            sb4.append(zIsLogin);
            CrashlyticsWrapper.log(4, "FriendFakeIconWidgetActionNew", StringBuilderCache.release(sb4));
            if (intValue < newFriendCount && zIsLogin) {
                z3 = true;
            } else {
                z3 = false;
            }
            AppWidgetUtils.LIZ.getRomStatus().getClass();
            boolean zLJI = RomStatusUtil.LJI();
            Lazy lazy = FriendDialogShowIntervalExperiment.LIZ;
            if (((Number) lazy.getValue()).intValue() < 0) {
                iIntValue = 0;
            } else {
                iIntValue = ((Number) lazy.getValue()).intValue();
            }
            Lazy lazy2 = FriendDialogShowCountExperiment.LIZ;
            if (((Number) lazy2.getValue()).intValue() < 0) {
                iIntValue2 = 0;
            } else {
                iIntValue2 = ((Number) lazy2.getValue()).intValue();
            }
            C1118100f5p.LIZ.getClass();
            Map<String, C1118120f5r> mapLIZ3 = C1118100f5p.LIZ().LIZ();
            if (mapLIZ3 != null && (c1118120f5r = mapLIZ3.get("friend")) != null) {
                iLIZJ = c1118120f5r.LIZJ();
            } else {
                iLIZJ = 0;
            }
            Keva keva3 = C1118080f5n.LIZ;
            FakeIconType fakeIconType2 = FakeIconType.FRIEND;
            int iLIZIZ = C1118080f5n.LIZIZ(fakeIconType2);
            Intrinsics.checkNotNullParameter(fakeIconType2, "fakeIconType");
            Keva keva4 = C1118080f5n.LIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(fakeIconType2.getType());
            sb5.append("key_last_dialog_show_time");
            long j = keva4.getLong(StringBuilderCache.release(sb5), 0L);
            InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey = AppWidgetKey.FRIEND_WIDGET;
            installStatusUtilLIZIZ.getClass();
            boolean zLJIIIIZZ = InstallStatusUtil.LJIIIIZZ(appWidgetKey);
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            AppWidgetUtils.LIZIZ().getClass();
            int length = InstallStatusUtil.LJ(applicationContext, appWidgetKey).length;
            InstallStatusUtil installStatusUtilLIZIZ2 = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey2 = AppWidgetKey.SEARCH_WORDS_WITH_TOOLS_WIDGET;
            installStatusUtilLIZIZ2.getClass();
            int length2 = InstallStatusUtil.LJ(applicationContext, appWidgetKey2).length;
            AppWidgetUtils.LIZIZ().getClass();
            int length3 = length2 + InstallStatusUtil.LJ(applicationContext, appWidgetKey2).length;
            InstallStatusUtil installStatusUtilLIZIZ3 = AppWidgetUtils.LIZIZ();
            AppWidgetKey appWidgetKey3 = AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2;
            installStatusUtilLIZIZ3.getClass();
            int length4 = length + length3 + InstallStatusUtil.LJ(applicationContext, appWidgetKey3).length;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("checkout FriendFakeIconWidgetActionNew widget is freqEnable, isInstall: ");
            sb6.append(zLJIIIIZZ);
            sb6.append(", hasInstallWidgetCount: ");
            sb6.append(length4);
            sb6.append(", widgetMaxInstallCount: ");
            sb6.append(iLIZJ);
            sb6.append(", dialogShowCount: ");
            sb6.append(iLIZIZ);
            sb6.append(", guideDialogShowCount: ");
            sb6.append(iIntValue2);
            sb6.append(", lastDialogShowTime: ");
            sb6.append(j);
            sb6.append(", guideDialogShowInterval: ");
            sb6.append(iIntValue);
            CrashlyticsWrapper.log(4, "FriendFakeIconWidgetActionNew", StringBuilderCache.release(sb6));
            if (!zLJIIIIZZ && length4 < iLIZJ && iLIZIZ < iIntValue2 && System.currentTimeMillis() - j >= iIntValue * 1000) {
                z4 = true;
            } else {
                z4 = false;
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("check FriendFakeIconWidgetActionNew widget is can show, experimentEnable: ");
            sb7.append(z2);
            sb7.append(", sceneEnable: ");
            sb7.append(z3);
            sb7.append(", systemEnable: ");
            sb7.append(zLJI);
            sb7.append(", freqEnable: ");
            sb7.append(z4);
            CrashlyticsWrapper.log(4, "FriendFakeIconWidgetActionNew", StringBuilderCache.release(sb7));
            if (z2 && z3 && zLJI && z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            C1112940exV c1112940exV = new C1112940exV();
            c1112940exV.LIZ(key);
            c1112940exV.LIZIZ = new InterfaceC1117050f48() { // from class: X.0f5o
                @Override // X.InterfaceC1117050f48
                public final void LIZ(Bundle bundle2) {
                }

                @Override // X.InterfaceC1117050f48
                public final void LIZJ(Bundle bundle2) {
                    FakeIconType fakeIconType3 = FakeIconType.FRIEND;
                    Intrinsics.checkNotNullParameter(fakeIconType3, "fakeIconType");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    C1118140f5t.LIZ(fakeIconType3);
                    eventMapBuilderNewBuilder.appendParam("icon_type", "friend_icon");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("icon_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.util.WidgetMobUtil", "com.bytedance.android.ug.expore.widget.util.WidgetMobUtil", "mobIconShow", "(Lcom/example/ug/explore/api/widget/FakeIconType;)V", "0");
                }

                @Override // X.InterfaceC1117050f48
                public final void LIZIZ(Bundle bundle2) {
                    Keva keva5 = C1118080f5n.LIZ;
                    FakeIconType fakeIconType3 = FakeIconType.FRIEND;
                    C1118080f5n.LIZLLL(fakeIconType3, System.currentTimeMillis());
                    Intrinsics.checkNotNullParameter(fakeIconType3, "fakeIconType");
                    Keva keva6 = C1118080f5n.LIZ;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(fakeIconType3.getType());
                    sb8.append("key_show_count");
                    keva6.storeInt(StringBuilderCache.release(sb8), C1118080f5n.LIZIZ(fakeIconType3) + 1);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    if (C1118130f5s.LIZ[fakeIconType3.ordinal()] == 1) {
                        eventMapBuilderNewBuilder.appendParam("popup_type", "friend_pop");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("icon_popup_show", eventMapBuilderNewBuilder.builder(), "com.bytedance.android.ug.expore.widget.util.WidgetMobUtil", "com.bytedance.android.ug.expore.widget.util.WidgetMobUtil", "mobIconPopupShow", "(Lcom/example/ug/explore/api/widget/FakeIconType;)V", "0");
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            };
            return CollectionsKt__CollectionsJVMKt.listOf(new C1117000f43(new C1113350eyA(c1112940exV)));
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL(int r7, int r8, android.content.Context r9) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "FriendFakeIconWidgetActionNew show red dot, count: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 4
            java.lang.String r0 = "FriendFakeIconWidgetActionNew"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
            android.widget.RemoteViews r5 = new android.widget.RemoteViews
            java.lang.String r1 = r9.getPackageName()
            r0 = 2131558435(0x7f0d0023, float:1.8742186E38)
            r5.<init>(r1, r0)
            r4 = 0
            r1 = 10
            r0 = 1
            if (r0 > r7) goto Lbe
            if (r7 >= r1) goto Lbe
            r0 = 1
        L2b:
            java.lang.String r2 = "getDrawable(...)"
            if (r0 == 0) goto L63
            android.content.Context r0 = com.bytedance.android.ug.UGFileUtilsKt.getContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131231016(0x7f080128, float:1.8078101E38)
            android.graphics.drawable.Drawable r3 = r1.getDrawable(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            r2 = 0
            int r1 = r3.getIntrinsicWidth()
            int r0 = r3.getIntrinsicHeight()
            android.graphics.Bitmap r1 = androidx.core.graphics.drawable.DrawableKt.toBitmap(r3, r1, r0, r2)
            java.lang.String r0 = java.lang.String.valueOf(r7)
            android.graphics.Bitmap r1 = X.C10952049z.LIZ(r1, r0)
        L56:
            r0 = 2131361857(0x7f0a0041, float:1.8343478E38)
            r5.setImageViewBitmap(r0, r1)
            r5.setViewVisibility(r0, r4)
            r6.LJJJI(r8, r7, r9)
            return
        L63:
            r0 = 100
            if (r1 > r7) goto Lbc
            if (r7 >= r0) goto L91
            android.content.Context r0 = com.bytedance.android.ug.UGFileUtilsKt.getContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131251745(0x7f085221, float:1.8120145E38)
            android.graphics.drawable.Drawable r3 = r1.getDrawable(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            r2 = 0
            int r1 = r3.getIntrinsicWidth()
            int r0 = r3.getIntrinsicHeight()
            android.graphics.Bitmap r1 = androidx.core.graphics.drawable.DrawableKt.toBitmap(r3, r1, r0, r2)
            java.lang.String r0 = java.lang.String.valueOf(r7)
            android.graphics.Bitmap r1 = X.C10952049z.LIZ(r1, r0)
            goto L56
        L91:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r7 > r0) goto Lbc
            android.content.Context r0 = com.bytedance.android.ug.UGFileUtilsKt.getContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131251746(0x7f085222, float:1.8120147E38)
            android.graphics.drawable.Drawable r3 = r1.getDrawable(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            r2 = 0
            int r1 = r3.getIntrinsicWidth()
            int r0 = r3.getIntrinsicHeight()
            android.graphics.Bitmap r1 = androidx.core.graphics.drawable.DrawableKt.toBitmap(r3, r1, r0, r2)
            java.lang.String r0 = "99+"
            android.graphics.Bitmap r1 = X.C10952049z.LIZ(r1, r0)
            goto L56
        Lbc:
            r1 = 0
            goto L56
        Lbe:
            r0 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.action.FriendFakeIconWidgetAction.LJJJIL(int, int, android.content.Context):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJI(int r18, int r19, android.content.Context r20) {
        /*
            r17 = this;
            X.0f5p r0 = X.C1118100f5p.LIZ
            r0.getClass()
            X.0f5q r0 = X.C1118100f5p.LIZ()
            java.util.Map r1 = r0.LIZ()
            r14 = 0
            if (r1 == 0) goto L10e
            com.example.ug.explore.api.widget.FakeIconType r0 = com.example.ug.explore.api.widget.FakeIconType.FRIEND
            java.lang.String r0 = r0.getType()
            java.lang.Object r5 = r1.get(r0)
            X.0f5r r5 = (X.C1118120f5r) r5
        L1c:
            java.lang.String r12 = ""
            if (r5 == 0) goto L26
            java.lang.String r4 = r5.LIZ()
            if (r4 != 0) goto L27
        L26:
            r4 = r12
        L27:
            com.ss.android.ugc.aweme.task.core.api.ITaskService r0 = com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl.LJJII()
            java.lang.String r0 = r0.LJIJ()
            com.example.ug.explore.api.widget.AppWidgetKey r0 = X.C1117860f5R.LIZIZ(r0)
            java.lang.String r3 = "FriendFakeIconWidgetActionNew"
            r6 = r20
            if (r0 == 0) goto Lcc
            java.lang.String r1 = r0.getValue()
            com.example.ug.explore.api.widget.AppWidgetKey r0 = com.example.ug.explore.api.widget.AppWidgetKey.FRIEND_WIDGET
            java.lang.String r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lcc
            r0 = 2131236627(0x7f081713, float:1.8089482E38)
            android.graphics.drawable.Drawable r2 = androidx.core.content.ContextCompat.getDrawable(r6, r0)
            if (r2 == 0) goto L10b
            int r1 = r2.getIntrinsicWidth()
            int r0 = r2.getIntrinsicHeight()
            android.graphics.Bitmap r8 = androidx.core.graphics.drawable.DrawableKt.toBitmap(r2, r1, r0, r14)
        L5e:
            if (r5 == 0) goto L66
            java.lang.String r0 = r5.LIZLLL()
            if (r0 != 0) goto L68
        L66:
            java.lang.String r0 = "snssdk1128://aweme/familiar"
        L68:
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.net.Uri$Builder r2 = r0.buildUpon()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "fake_icon"
            android.net.Uri$Builder r0 = r2.appendQueryParameter(r1, r0)
            android.net.Uri r0 = r0.build()
            java.lang.String r11 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r0)
            if (r8 == 0) goto Lcb
            com.example.ug.explore.api.widget.AppWidgetKey r7 = com.example.ug.explore.api.widget.AppWidgetKey.FRIEND_WIDGET
            if (r5 == 0) goto L91
            java.lang.String r9 = r5.LIZIZ()
            if (r9 != 0) goto L93
        L91:
            java.lang.String r9 = "抖音朋友"
        L93:
            if (r19 <= 0) goto L99
            java.lang.String r12 = java.lang.String.valueOf(r19)
        L99:
            kotlin.jvm.functions.Function0<java.lang.String> r0 = com.bytedance.android.ug.expore.widget.action.FriendFakeIconWidgetAction.i
            java.lang.Object r13 = r0.invoke()
            java.lang.String r13 = (java.lang.String) r13
            r16 = 768(0x300, float:1.076E-42)
            r10 = r18
            r5 = r17
            r15 = r14
            android.widget.RemoteViews r0 = X.AbstractC1113390eyE.LJJIL(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            X.C464620I3t.LJ(r10, r0, r14)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "FriendFakeIconWidgetActionNew update, iconName: FriendFakeIconWidgetActionNew, iconImageFileName: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", schema: "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 4
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r3, r1)
        Lcb:
            return
        Lcc:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r4)
            if (r0 == 0) goto Lf4
            X.0f42 r2 = X.C1116990f42.LJFF
            boolean r0 = r2.LIZ(r4)
            if (r0 == 0) goto Lf4
            r1 = 5
            java.lang.String r0 = "FriendFakeIconWidgetActionNew iconImageFileName exists on gecko."
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r3, r0)
            android.graphics.drawable.Drawable r2 = r2.LIZJ(r4)
            if (r2 == 0) goto L10b
            int r1 = r2.getIntrinsicWidth()
            int r0 = r2.getIntrinsicHeight()
            android.graphics.Bitmap r8 = androidx.core.graphics.drawable.DrawableKt.toBitmap(r2, r1, r0, r14)
            goto L5e
        Lf4:
            r0 = 2131230840(0x7f080078, float:1.8077744E38)
            android.graphics.drawable.Drawable r2 = androidx.core.content.ContextCompat.getDrawable(r6, r0)
            if (r2 == 0) goto L10b
            int r1 = r2.getIntrinsicWidth()
            int r0 = r2.getIntrinsicHeight()
            android.graphics.Bitmap r8 = androidx.core.graphics.drawable.DrawableKt.toBitmap(r2, r1, r0, r14)
            goto L5e
        L10b:
            r8 = r14
            goto L5e
        L10e:
            r5 = r14
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.expore.widget.action.FriendFakeIconWidgetAction.LJJJI(int, int, android.content.Context):void");
    }
}
