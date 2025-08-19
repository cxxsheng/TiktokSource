package com.ss.android.ugc.aweme.im.hometab;

import X.C1754210vdo;
import X.C1BKW;
import X.C1BNM;
import X.C1BUP;
import X.C20640315iw;
import X.C788130Up6;
import X.InterfaceC1863300yTl;
import X.InterfaceC2208031BNe;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultIMDouyinOnlyFlavorService;
import com.ss.android.ugc.aweme.homepage.ILegouMessageServiceDefaultImpl;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.IMMsgListEventPitaya;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.preload.sessionlist.SessionListOptimizeHelper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NotificationHomeTab extends C1BUP implements InterfaceC2208031BNe {
    public final Lazy c;
    public final Lazy d;

    @Override // X.C1BUP, X.InterfaceC2307941FFl
    public final boolean LJIIL() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // X.C1BUP, X.InterfaceC2307941FFl
    public final boolean LJIJJLI() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    @Override // X.C1BUP, X.C1BN7
    public final boolean isDarkMode() {
        if (TiktokSkinHelper.isNightMode()) {
            ILegouMessageServiceDefaultImpl.LJIJ().LJIILL();
            return true;
        }
        return false;
    }

    @Override // X.C1BUP, X.C1BN7
    public final String title() {
        String strLIZJ = DefaultIMDouyinOnlyFlavorService.LJI().LIZJ(this.a);
        if (!TextUtils.isEmpty(strLIZJ)) {
            Intrinsics.checkNotNull(strLIZJ);
            return strLIZJ;
        }
        return super.title();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    @Override // X.C1BUP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL() {
        /*
            r10 = this;
            X.1BNM r0 = r10.a
            android.content.Context r5 = r0.LIZIZ
            if (r5 == 0) goto L63
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.experiment.ImLandingDsTypeExperiment.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.experiment.ImLandingDsTypeExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 2
            r6 = 0
            if (r1 != r0) goto L63
            java.lang.String r0 = "landing_ds_filter_user"
            com.bytedance.keva.Keva r3 = com.bytedance.keva.Keva.getRepo(r0)
            java.lang.String r0 = "last_fans_group_click_time"
            r1 = 0
            long r7 = r3.getLong(r0, r1)
            java.lang.String r0 = "last_service_notice_click_time"
            long r1 = r3.getLong(r0, r1)
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 < 0) goto L43
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r7
        L35:
            r1 = 604800000(0x240c8400, double:2.988109026E-315)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L63
            android.content.pm.PackageManager r1 = r5.getPackageManager()
            if (r1 == 0) goto L63
            goto L49
        L43:
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r1
            goto L35
        L49:
            java.lang.String r0 = "my.maya.android"
            android.content.pm.PackageInfo r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r1, r0, r6)     // Catch: java.lang.Exception -> L52
            if (r0 == 0) goto L63
            goto L67
        L52:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ho.ex.iml3"
            java.lang.String r2 = "isjutdswhclmstab"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "get packageinfo error"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
        L63:
            super.LJIILJJIL()
            goto L9e
        L67:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.homepage.experiment.ImLandingDsTypeExperiment.LIZ
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r0 = "snssdk1349://notification"
            android.net.Uri r1 = android.net.Uri.parse(r0)
            java.lang.String r0 = "android.intent.action.VIEW"
            r2.<init>(r0, r1)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r5, r2)
            java.lang.String r3 = "duoshan_jump"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "message"
            r2.appendParam(r1, r0)
            java.lang.String r1 = "enter_method"
            java.lang.String r0 = "landing"
            r2.appendParam(r1, r0)
            java.util.Map r4 = r2.builder()
            java.lang.String r5 = "com.ss.android.ugc.aweme.homepage.experiment.ImLandingDsTypeExperiment"
            java.lang.String r6 = "com.ss.android.ugc.aweme.homepage.experiment.ImLandingDsTypeExperiment"
            java.lang.String r7 = "jumpToDuoshan"
            java.lang.String r8 = "(Landroid/content/Context;)V"
            java.lang.String r9 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r3, r4, r5, r6, r7, r8, r9)
        L9e:
            X.13qA r1 = X.C20175513qA.LIZ()
            r0 = 4
            r1.LIZIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.hometab.NotificationHomeTab.LJIILJJIL():void");
    }

    @Override // X.C1BUP
    public final void LJJJJL(Bundle bundle) {
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIIIZZ(InterfaceC2208031BNe.class, this);
    }

    @Override // X.C1BUP, X.C1BN7
    public final void LIZ(Bundle bundle) {
        super.LIZ(bundle);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Object obj = this.a.LIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC2208031BNe.class, this, (LifecycleOwner) obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationHomeTab(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(560));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(561));
    }

    @Override // X.C1BUP, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        return ((C20640315iw) IMProxy.get().getMobService()).LJIJJ(publicMobParams.LIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_method", publicMobParams.LIZIZ)), false);
    }

    @Override // X.C1BUP
    public final void LJJJJLI(MotionEvent motionEvent, View view) {
        C1754210vdo c1754210vdo;
        C1754210vdo c1754210vdo2;
        super.LJJJJLI(motionEvent, view);
        if (motionEvent != null && motionEvent.getAction() == 0 && Intrinsics.areEqual(tabId(), "homepage_notification")) {
            AhaUtil.Companion.activity().getClass();
            Activity mainActivity = ActivityStack.getMainActivity();
            if (mainActivity != null) {
                InterfaceC1863300yTl mobService = IMProxy.get().getMobService();
                long jCurrentTimeMillis = System.currentTimeMillis();
                mobService.getClass();
                MessageListPerfMonitor messageListPerfMonitor = MessageListPerfMonitor.LIZ;
                if (jCurrentTimeMillis <= 0) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                WeakReference<Fragment> weakReference = MessageListPerfMonitor.LJFF;
                if ((weakReference == null || weakReference.get() == null) && (c1754210vdo = MessageListPerfMonitor.LIZIZ.get(MessageListPerfMonitor.LJIILJJIL(messageListPerfMonitor))) != null) {
                    c1754210vdo.LIZ = jCurrentTimeMillis;
                }
                if (((Boolean) IMMsgListEventPitaya.LIZ.getValue()).booleanValue() && (c1754210vdo2 = MessageListPerfMonitor.LIZIZ.get(MessageListPerfMonitor.LJIILJJIL(messageListPerfMonitor))) != null) {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    c1754210vdo2.LJJII = Boolean.valueOf(platformAbility.getPitaya().LIZJ(platformAbility.getPitaya().LIZIZ()));
                }
                IMProxy.get().getPerformanceService().getClass();
                SessionListOptimizeHelper.LJ(mainActivity);
            }
        }
    }
}
