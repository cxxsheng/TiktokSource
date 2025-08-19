package com.ss.android.ugc.aweme.im.sdk.notification.reform;

import X.AbstractC2246591Cpi;
import X.C112J;
import X.C112K;
import X.C1740710vI2;
import X.C2246621Cpl;
import X.InterfaceC19823112aQ;
import X.InterfaceC2246651Cpo;
import android.app.Activity;
import android.content.DialogInterface;
import android.view.ViewGroup;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.IMNotificationManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.banner.CallingBannerInfo;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.banner.CallingBannerView;
import com.ss.android.ugc.aweme.im.sdk.notification.reform.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.notification.trigger.XrHighTrigger;
import com.ss.android.ugc.aweme.im.sdk.notification.trigger.XrLowTrigger;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.banner.IBannerWindow;
import com.ss.android.ugc.aweme.innerpush.api.model.event.OldNotificationPushEvent;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import java.lang.ref.WeakReference;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

@Deprecated(message = "不再新增业务，新增站内push参考https://bytedance.larkoffice.com/docx/AYj6dKVj7ookdoxVbUUcJKVunAc")
/* loaded from: classes44.dex */
public final class NotificationManager {
    public static volatile WeakReference<InterfaceC2246651Cpo> LIZ;
    public static volatile NotificationWindow LIZIZ;
    public static volatile NotificationWindow LIZJ;
    public static DialogInterface.OnDismissListener LIZLLL;

    public static AbstractC2246591Cpi LIZJ() {
        InterfaceC2246651Cpo interfaceC2246651Cpo;
        WeakReference<InterfaceC2246651Cpo> weakReference = LIZ;
        if (weakReference != null && (interfaceC2246651Cpo = weakReference.get()) != null) {
            return interfaceC2246651Cpo.LIZIZ();
        }
        return null;
    }

    public static void LJ(String str) {
        IMLog2.LJIIJ(IMModuleTag.XR_INNER_PUSH, str, null);
    }

    public static boolean LIZLLL(boolean z) {
        com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationWindow notificationWindow;
        InterfaceC2246651Cpo interfaceC2246651Cpo;
        WeakReference<InterfaceC2246651Cpo> weakReference = LIZ;
        if (weakReference == null || (interfaceC2246651Cpo = weakReference.get()) == null || !interfaceC2246651Cpo.isShowing()) {
            if (!z) {
                return false;
            }
            IMNotificationManager iMNotificationManager = IMNotificationManager.LIZJ;
            iMNotificationManager.getClass();
            if (!InnerPushService.createIInnerPushServicebyMonsterPlugin(false).isInnerPushShowing() && ((notificationWindow = iMNotificationManager.LIZ) == null || !notificationWindow.a)) {
                return false;
            }
        }
        return true;
    }

    public static void LIZ(AbstractC2246591Cpi abstractC2246591Cpi) {
        ViewGroup viewGroupLJIJJLI;
        ComponentActivity componentActivity;
        C112J c112jLIZ;
        if (abstractC2246591Cpi.c) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doRealNotificationShow ");
            sb.append(abstractC2246591Cpi);
            sb.append(" to dismiss");
            LJ(StringBuilderCache.release(sb));
            abstractC2246591Cpi.LJIIIZ();
            return;
        }
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("doRealNotificationShow ");
            sb2.append(abstractC2246591Cpi);
            sb2.append(": current activity null");
            LJ(StringBuilderCache.release(sb2));
            return;
        }
        if (abstractC2246591Cpi.LJFF()) {
            viewGroupLJIJJLI = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityLJ.getWindow());
        } else {
            viewGroupLJIJJLI = com.ss.android.ugc.aweme.im.NotificationManager.LIZ().LJIJJLI(activityLJ, LIZLLL);
        }
        if (viewGroupLJIJJLI == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("doRealNotificationShow ");
            sb3.append(abstractC2246591Cpi);
            sb3.append(": decorView null");
            LJ(StringBuilderCache.release(sb3));
            return;
        }
        AbstractC2246591Cpi abstractC2246591CpiLIZJ = LIZJ();
        if (abstractC2246591CpiLIZJ != null && abstractC2246591CpiLIZJ.b) {
            LIZJ();
        }
        EventBus.getDefault().post(new OldNotificationPushEvent());
        NotificationWindow notificationWindow = new NotificationWindow(viewGroupLJIJJLI);
        LIZ = new WeakReference<>(notificationWindow);
        if ((activityLJ instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activityLJ) != null && (c112jLIZ = C112K.LIZ(C112J.LIZJ, componentActivity, componentActivity)) != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("trigger xr show by popview manager, force=");
            sb4.append(abstractC2246591Cpi.LJII());
            LJ(StringBuilderCache.release(sb4));
            notificationWindow.LIZIZ = abstractC2246591Cpi;
            notificationWindow.LIZJ = LIZLLL;
            if (abstractC2246591Cpi.LJII()) {
                LIZIZ = notificationWindow;
            } else {
                LIZJ = notificationWindow;
            }
            if (abstractC2246591Cpi.LJII()) {
                XrHighTrigger trigger = XrHighTrigger.LIZ;
                InterfaceC19823112aQ interfaceC19823112aQ = new InterfaceC19823112aQ() { // from class: X.1Cph
                    @Override // X.InterfaceC19823112aQ
                    public final void onTriggerStart() {
                    }

                    @Override // X.InterfaceC19823112aQ
                    public final void onTriggerEnd(AbstractC19822712aM endReason) {
                        Intrinsics.checkNotNullParameter(endReason, "endReason");
                        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).mobAccessPopViewMonitor(true, true, endReason.LIZIZ);
                    }
                };
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                PopViewManagerDelegate.LJJ(c112jLIZ, trigger, interfaceC19823112aQ);
                return;
            }
            C2246621Cpl.LIZ = true;
            PopViewManager.LJIIL(c112jLIZ, XrLowTrigger.LIZ, new InterfaceC19823112aQ() { // from class: X.1Cpg
                @Override // X.InterfaceC19823112aQ
                public final void onTriggerStart() {
                }

                @Override // X.InterfaceC19823112aQ
                public final void onTriggerEnd(AbstractC19822712aM endReason) {
                    Intrinsics.checkNotNullParameter(endReason, "endReason");
                    C2246621Cpl.LIZ = false;
                    InnerPushService.createIInnerPushServicebyMonsterPlugin(false).mobAccessPopViewMonitor(true, false, endReason.LIZIZ);
                }
            });
            return;
        }
        notificationWindow.LJFF(abstractC2246591Cpi);
    }

    public static void LIZIZ(final AbstractC2246591Cpi abstractC2246591Cpi) {
        if (abstractC2246591Cpi.c) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doRealNotificationShow ");
            sb.append(abstractC2246591Cpi);
            sb.append(" to dismiss");
            LJ(StringBuilderCache.release(sb));
            abstractC2246591Cpi.LJIIIZ();
            return;
        }
        if (C1740710vI2.LJ() == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("doRealNotificationShow ");
            sb2.append(abstractC2246591Cpi);
            sb2.append(": current activity null");
            LJ(StringBuilderCache.release(sb2));
            return;
        }
        final CallingBannerView callingBannerView = new CallingBannerView();
        BannerWindowConfig bannerWindowConfig = new BannerWindowConfig(callingBannerView, null, abstractC2246591Cpi.a);
        bannerWindowConfig.setShowDuration((int) abstractC2246591Cpi.LIZJ());
        bannerWindowConfig.setCanSlideUp(false);
        callingBannerView.setActionListener(new ALambdaS903S0100000_19(abstractC2246591Cpi, 502));
        CallingBannerInfo callingBannerInfo = new CallingBannerInfo(abstractC2246591Cpi);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("showCallingPushBannerWindow ");
        sb3.append(abstractC2246591Cpi);
        LJ(StringBuilderCache.release(sb3));
        final IBannerWindow callingPushBannerWindow = InnerPushService.createIInnerPushServicebyMonsterPlugin(false).getCallingPushBannerWindow(bannerWindowConfig, callingBannerInfo);
        abstractC2246591Cpi.g = System.currentTimeMillis();
        InterfaceC2246651Cpo interfaceC2246651Cpo = new InterfaceC2246651Cpo() { // from class: X.1Cpj
            @Override // X.InterfaceC2246651Cpo
            public final String LIZJ() {
                return "";
            }

            @Override // X.InterfaceC2246651Cpo
            public final AbstractC2246591Cpi LIZIZ() {
                return abstractC2246591Cpi;
            }

            @Override // X.InterfaceC2246651Cpo
            public final boolean isShowing() {
                return callingPushBannerWindow.isShowing();
            }

            @Override // X.InterfaceC2246651Cpo
            public final void LIZ(Function0 function0, boolean z) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("hideNotification ");
                sb4.append(abstractC2246591Cpi);
                sb4.append(": animation = ");
                sb4.append(z);
                NotificationManager.LJ(StringBuilderCache.release(sb4));
                callingBannerView.setActionListener(null);
                BaseBannerView.dismiss$default(callingBannerView, false, z, new ALambdaS879S0100000_48(abstractC2246591Cpi, 317), 1, null);
                if (function0 != null) {
                    function0.invoke();
                }
            }
        };
        abstractC2246591Cpi.d = interfaceC2246651Cpo;
        LIZ = new WeakReference<>(interfaceC2246651Cpo);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(X.AbstractC2246591Cpi r12) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.reform.NotificationManager.LJFF(X.1Cpi):void");
    }
}
