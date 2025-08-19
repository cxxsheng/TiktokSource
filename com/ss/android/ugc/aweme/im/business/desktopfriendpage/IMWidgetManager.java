package com.ss.android.ugc.aweme.im.business.desktopfriendpage;

import X.C0FF8;
import X.C1740710vI2;
import X.C1754050vdY;
import X.C1853250yDY;
import X.C20456814uR;
import X.C470940ISb;
import X.C552500Lev;
import X.C555240LjL;
import X.C559630LqQ;
import X.InterfaceC552700LfF;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class IMWidgetManager implements InterfaceC552700LfF {
    public static final IMWidgetManager LIZ;
    public static String LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final C555240LjL LJI;
    public static String LJII;
    public static final Lazy LJIIIIZZ;

    public static FriendWidgetInfoManager LIZLLL() {
        return (FriendWidgetInfoManager) LJFF.getValue();
    }

    public static boolean LJ() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    static {
        IMWidgetManager iMWidgetManager = new IMWidgetManager();
        LIZ = iMWidgetManager;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(241));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS310S0000000_13.get$arr$(242));
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS310S0000000_13.get$arr$(ReportExperiment.MASK_REPORT));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(238));
        LJI = new C555240LjL(iMWidgetManager, LJ());
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(239));
        EventBusWrapper.register(iMWidgetManager);
        LJII();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII() {
        /*
            boolean r0 = LJ()
            java.lang.String r5 = "key_im_widget_alive_switch"
            r3 = 0
            if (r0 != 0) goto L17
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager.LJIIIIZZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.keva.Keva r0 = (com.bytedance.keva.Keva) r0
            if (r0 == 0) goto L16
            r0.storeBoolean(r5, r3)
        L16:
            return
        L17:
            X.0vdY r0 = X.C1754050vdY.LJ()
            com.bytedance.keva.Keva r1 = r0.LIZ
            java.lang.String r0 = "key_im_widget_alive_enable"
            boolean r4 = r1.getBoolean(r0, r3)
            if (r4 == 0) goto L45
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.IMWidgetAliveNoticeSetting.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0LjK r0 = (X.C555230LjK) r0
            java.lang.Boolean r0 = r0.LIZ()
            r2 = 1
            if (r0 == 0) goto L3a
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L45
        L3a:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            int[] r0 = LJFF(r0)
            int r0 = r0.length
            if (r0 != 0) goto L46
        L45:
            r2 = 0
        L46:
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager.LJIIIIZZ
            java.lang.Object r0 = r1.getValue()
            com.bytedance.keva.Keva r0 = (com.bytedance.keva.Keva) r0
            if (r0 == 0) goto L54
            boolean r3 = r0.getBoolean(r5, r3)
        L54:
            java.lang.Object r0 = r1.getValue()
            com.bytedance.keva.Keva r0 = (com.bytedance.keva.Keva) r0
            if (r0 == 0) goto L5f
            r0.storeBoolean(r5, r2)
        L5f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "initKaSwitch, enable="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", switch="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", lastSwitch="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager.LJII():void");
    }

    public static int[] LJFF(Context context) {
        int[] appWidgetIds;
        Class<?> clsLJ = PlatformAbility.LIZIZ.getUg().LJ();
        if (clsLJ == null) {
            return new int[0];
        }
        try {
            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
            if (appWidgetManager == null || (appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, clsLJ))) == null) {
                return new int[0];
            }
            return appWidgetIds;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.desktopfriendpage.imw", "gwidids", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            IMLog.e("widget_manager", th);
            return new int[0];
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onUserUpdate(C1853250yDY event) {
        String secUid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (IMExtensionsKt.isNonNullOrEmpty(event.LIZIZ)) {
            secUid = event.LIZIZ;
        } else {
            IMUser iMUser = event.LIZJ;
            if (iMUser != null) {
                secUid = iMUser.getSecUid();
            } else {
                secUid = null;
            }
        }
        if (!LIZLLL().LJIILL(secUid)) {
            return;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = secUid;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "widget-update";
        IMUserRepository.LJIILJJIL(userRequestParam, AFLambdaS367S0000000_13.get$arr$(126));
    }

    @Override // X.InterfaceC552700LfF
    public final void LIZ(String updateSource) {
        Intrinsics.checkNotNullParameter(updateSource, "updateSource");
        boolean zLIZ = C470940ISb.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateWidget:");
        sb.append(LJII);
        sb.append(", ");
        sb.append(updateSource);
        sb.append(", ");
        sb.append(zLIZ);
        IMLog.i(StringBuilderCache.release(sb));
        if (LJII == null && (Intrinsics.areEqual(updateSource, "teen_mode_on") || Intrinsics.areEqual(updateSource, "teen_mode_off"))) {
            return;
        }
        LJII = updateSource;
        Context contextLIZJ = C1740710vI2.LIZJ();
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(contextLIZJ);
        if (appWidgetManager != null) {
            for (int i : LJFF(contextLIZJ)) {
                Lazy lazy = IMFriendsWidgetProviderCompanion.LIZ;
                IMFriendsWidgetProviderCompanion.LIZ(contextLIZJ, appWidgetManager, i, updateSource, LJ());
            }
        }
    }

    public static void LJI(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!LJ()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Message message = (Message) obj;
            if (C20456814uR.LIZJ(message) && !message.isSelf() && LJI.LIZ(message.getSecSender()) && LIZLLL().LJIILLIIL(message.getSecSender())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String secSender = ((Message) it.next()).getSecSender();
            if (secSender == null) {
                secSender = "";
            }
            arrayList2.add(secSender);
        }
        Set<String> set = CollectionsKt___CollectionsKt.toSet(arrayList2);
        if (!set.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceiveMessage, ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(set, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            sb.append('}');
            IMLog.i(StringBuilderCache.release(sb));
            LIZLLL().LIZLLL(set);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // X.InterfaceC552700LfF
    public final void LIZIZ(String updateSource) {
        Context contextLIZJ;
        AppWidgetManager appWidgetManager;
        Intrinsics.checkNotNullParameter(updateSource, "updateSource");
        try {
            boolean z = true;
            if (LJFF(C1740710vI2.LIZJ()).length == 0) {
                IMLog.LIZJ("refreshWidgetInfoAndUpdateWidget, widget is not installed");
            }
            if (!LIZLLL().LJIIIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refreshWidgetInfoAndUpdateWidget：");
                sb.append(LIZLLL().LJIIIZ());
                sb.append(", ");
                sb.append(updateSource);
                sb.append(", ");
                sb.append((Object) null);
                IMLog.i(StringBuilderCache.release(sb));
                if (!Intrinsics.areEqual((Object) null, Boolean.TRUE)) {
                    FriendWidgetInfoManager friendWidgetInfoManagerLIZLLL = LIZLLL();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(updateSource);
                    sb2.append("_state_change");
                    friendWidgetInfoManagerLIZLLL.LJ(StringBuilderCache.release(sb2));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(updateSource);
                sb3.append("_state_invalid");
                LIZ(StringBuilderCache.release(sb3));
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("refreshWidgetInfoAndUpdateWidget：");
            sb4.append(updateSource);
            IMLog.i(StringBuilderCache.release(sb4));
            C555240LjL c555240LjL = LJI;
            if (c555240LjL.LIZLLL == 0) {
                c555240LjL.LIZLLL = C1754050vdY.LJ().LIZIZ.getLong("key_friend_widget_version", 0L);
            }
            if (c555240LjL.LIZLLL == C1740710vI2.LJII()) {
                z = false;
            }
            long jLJII = C1740710vI2.LJII();
            if (jLJII != c555240LjL.LIZLLL) {
                C1754050vdY.LJ().LIZIZ.storeLong("key_friend_widget_version", jLJII);
            }
            if (z && (appWidgetManager = AppWidgetManager.getInstance((contextLIZJ = C1740710vI2.LIZJ()))) != null) {
                for (int i : LJFF(C1740710vI2.LIZJ())) {
                    Lazy lazy = IMFriendsWidgetProviderCompanion.LIZ;
                    IMFriendsWidgetProviderCompanion.LIZ(contextLIZJ, appWidgetManager, i, "version_update", LJ());
                }
            }
            switch (updateSource.hashCode()) {
                case -1296559976:
                    if (!updateSource.equals("teen_mode_off")) {
                        LIZLLL().LIZIZ(updateSource);
                        break;
                    }
                    LIZLLL().LJFF(updateSource);
                    break;
                case -619685212:
                    if (!updateSource.equals("user_change")) {
                        LIZLLL().LIZIZ(updateSource);
                        break;
                    }
                    LIZLLL().LJFF(updateSource);
                    break;
                case -355378050:
                    if (!updateSource.equals("user_logout")) {
                        LIZLLL().LIZIZ(updateSource);
                        break;
                    }
                    LIZLLL().LJ(updateSource);
                    LIZ(updateSource);
                    break;
                case 650912150:
                    if (!updateSource.equals("teen_mode_on")) {
                        LIZLLL().LIZIZ(updateSource);
                        break;
                    }
                    LIZLLL().LJ(updateSource);
                    LIZ(updateSource);
                    break;
                case 1928198645:
                    if (!updateSource.equals("user_login")) {
                        LIZLLL().LIZIZ(updateSource);
                        break;
                    }
                    LIZLLL().LJFF(updateSource);
                    break;
                default:
                    LIZLLL().LIZIZ(updateSource);
                    break;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.desktopfriendpage.imw", "refwidianduwid", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
    }

    @Override // X.InterfaceC552700LfF
    public final void LIZJ(int i, String updateSource) {
        String strLJIIZILJ;
        Intrinsics.checkNotNullParameter(updateSource, "updateSource");
        if (LJII == null && (Intrinsics.areEqual(updateSource, "teen_mode_on") || Intrinsics.areEqual(updateSource, "teen_mode_off"))) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(updateSource);
        sb.append("wid_");
        sb.append(i);
        LJII = StringBuilderCache.release(sb);
        Context contextLIZJ = C1740710vI2.LIZJ();
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(contextLIZJ);
        if (appWidgetManager != null) {
            Lazy lazy = IMFriendsWidgetProviderCompanion.LIZ;
            IMFriendsWidgetProviderCompanion.LIZ(contextLIZJ, appWidgetManager, i, updateSource, LJ());
        }
        C552500Lev c552500LevLJII = LIZLLL().LJII(i);
        if (c552500LevLJII != null && (strLJIIZILJ = c552500LevLJII.LJIIZILJ()) != null) {
            LJI.LIZJ(strLJIIZILJ);
        }
    }
}
