package com.ss.android.ugc.aweme.familiar.snackbar;

import X.AnonymousClass1190;
import X.C194945118q;
import X.C194946118r;
import X.C19512111Fk;
import X.C2250681CwJ;
import X.C965510b7i;
import X.InterfaceC194947118s;
import Y.ACListenerS36S0200000_23;
import android.app.Activity;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.snackbar.SocialCommonSnackBarManager;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class SocialCommonSnackBarManager implements AnonymousClass1190 {
    public static final SocialCommonSnackBarManager LIZ = new SocialCommonSnackBarManager();
    public static WeakReference<C194946118r> LIZIZ;

    @Override // X.AnonymousClass1190
    public final void LIZ(final C2250681CwJ config) {
        final C965510b7i c965510b7i;
        int iDp2px;
        C194946118r c194946118r;
        Intrinsics.checkNotNullParameter(config, "config");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return;
        }
        WeakReference<C194946118r> weakReference = LIZIZ;
        if (weakReference != null && (c194946118r = weakReference.get()) != null) {
            c194946118r.LIZ();
        }
        try {
            c965510b7i = (C965510b7i) new Gson().fromJson(config.LJ, C965510b7i.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.sna6.soc34", "s", "java/lang/Exception", ProfileManager.VERSION);
            c965510b7i = null;
        }
        C194945118q c194945118q = new C194945118q(topActivity);
        c194945118q.LJIIZILJ = config.LIZLLL;
        c194945118q.LJIJJ = UnitUtils.dp2px(78);
        if (C19512111Fk.LIZIZ.isUserProfileActivity(topActivity)) {
            iDp2px = UnitUtils.dp2px(30);
        } else if (DetailFeedServiceImpl.LIZ().isDetailActivity(topActivity)) {
            iDp2px = UnitUtils.dp2px(75);
        } else if (topActivity instanceof IMainActivity) {
            iDp2px = (int) CommonFeedServiceImpl.LJJJ().LJIIZILJ(topActivity);
        } else {
            iDp2px = UnitUtils.dp2px(30);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getYOffset: activity=");
        sb.append(topActivity);
        sb.append(", yOffset=");
        sb.append(iDp2px);
        ALog.i("SocialCommonSnackBar", StringBuilderCache.release(sb));
        c194945118q.LJIILLIIL = iDp2px;
        c194945118q.LIZJ = new ALambdaS885S0100000_1(config, 125);
        c194945118q.LJJ = Integer.valueOf(R.style.__res_0x7f120b16);
        c194945118q.LIZ(R.drawable.__res_0x7f085c3f);
        c194945118q.LIZIZ(R.drawable.__res_0x7f085c40);
        String title = config.LIZ;
        Intrinsics.checkNotNullParameter(title, "title");
        c194945118q.LJ = title;
        AFLambdaS371S0000000_16 attrs = AFLambdaS371S0000000_16.get$arr$(97);
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        c194945118q.LJFF = attrs;
        AFLambdaS353S0000000_1 attrs2 = AFLambdaS353S0000000_1.get$arr$(156);
        Intrinsics.checkNotNullParameter(attrs2, "attrs");
        c194945118q.LJIIJ = attrs2;
        String title2 = config.LIZIZ;
        Intrinsics.checkNotNullParameter(title2, "title");
        c194945118q.LJIIIIZZ = title2;
        c194945118q.LJIIIZ = new ALambdaS900S0100000_16(config, 261);
        c194945118q.LJIJJLI = false;
        c194945118q.LJIL = true;
        c194945118q.LJIJ = new InterfaceC194947118s() { // from class: X.0cND
            @Override // X.InterfaceC194947118s
            public final void LIZJ(C194946118r obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }

            @Override // X.InterfaceC194947118s
            public final void LIZLLL(C194946118r obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
            }

            @Override // X.InterfaceC194947118s
            public final void LIZ(C194946118r obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                ALog.i("SocialCommonSnackBar", "on snack bar on hide");
                SocialCommonSnackBarManager.LIZIZ = null;
            }

            @Override // X.InterfaceC194947118s
            public final void LIZIZ(C194946118r obj) {
                String strLIZJ;
                Intrinsics.checkNotNullParameter(obj, "obj");
                config.getClass();
                C965510b7i c965510b7i2 = c965510b7i;
                if (c965510b7i2 != null && (strLIZJ = c965510b7i2.LIZJ()) != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
                    Map<String, String> mapLIZLLL = c965510b7i2.LIZLLL();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                    SocialCommonSnackBarManager.LIZIZ(mapLIZLLL, eventMapBuilderNewBuilder);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZJ, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.snackbar.SocialCommonSnackBarManager", "com.ss.android.ugc.aweme.familiar.snackbar.SocialCommonSnackBarManager", "mobShow", "(Lcom/ss/android/ugc/aweme/familiar/snackbar/SnackBarBuriedInfo;)V", "0");
                }
            }
        };
        C194946118r c194946118r2 = new C194946118r(c194945118q);
        PopupWindow popupWindow = c194946118r2.LIZIZ;
        if ((popupWindow instanceof PopupWindow) && popupWindow != null) {
            popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0cNE
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    ALog.i("SocialCommonSnackBar", "on PopupWindow dismiss");
                    SocialCommonSnackBarManager.LIZIZ = null;
                    config.getClass();
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c194946118r2.LIZJ, new ACListenerS36S0200000_23(c965510b7i, config, 8));
        c194946118r2.LIZIZ();
        LIZIZ = new WeakReference<>(c194946118r2);
    }

    public static void LIZIZ(Map map, EventMapBuilder eventMapBuilder) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            eventMapBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
    }
}
