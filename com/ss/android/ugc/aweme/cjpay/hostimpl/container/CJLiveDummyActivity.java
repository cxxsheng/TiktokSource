package com.ss.android.ugc.aweme.cjpay.hostimpl.container;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C19788312Nq;
import X.RunnableC19788012Nn;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.cjpay.hostimpl.container.CJLiveDummyActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.live.LiveDummyActivity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS66S1300000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class CJLiveDummyActivity extends LiveDummyActivity {
    public RunnableC19788012Nn a;
    public final Object b = new Object();
    public String c = "";
    public long d = PageSessionHandleDelay.DEFAULT;
    public String e = "";
    public String f = "";
    public final C19788312Nq g = new JsEventSubscriber() { // from class: X.12Nq
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CJLiveDummyActivity$addFragmentAction$1_onReceiveJsEvent_handler");
            final CJLiveDummyActivity cJLiveDummyActivity = this.a;
            transmitHandler.post(new Runnable() { // from class: X.12Np
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RunnableC19788012Nn runnableC19788012Nn = cJLiveDummyActivity.a;
                    if (runnableC19788012Nn != null) {
                        runnableC19788012Nn.run();
                    }
                }
            });
        }
    };

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.live.LiveDummyActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        EventCenter.unregisterJsEventSubscriber("half_screen_popup_ready", this.g);
        EventCenter.unregisterJsEventSubscriber("wallet_half_screen_popup_closed", this.g);
        String str = this.e;
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            EventCenter.unregisterJsEventSubscriber(str, this.g);
        }
        String str2 = this.f;
        if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
            EventCenter.unregisterJsEventSubscriber(str2, this.g);
        }
    }

    @Override // com.ss.android.ugc.aweme.live.LiveDummyActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.con.cjl", "com_ss_android_ugc_aweme_cjpay_hostimpl_container_CJLiveDummyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.cjp.hos1.con.cjl", "com_ss_android_ugc_aweme_cjpay_hostimpl_container_CJLiveDummyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static boolean c4(String str) {
        try {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"wallet_popup_url", "popup_entry", "bill_detail_url", "phone_popup_url"});
            Uri uri = Uri.parse(str);
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                if (uri.getQueryParameter((String) it.next()) != null) {
                    return true;
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.con.cjl", "iswal1halscrpop", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.live.LiveDummyActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String str;
        String string;
        String string2;
        String name = CJLiveDummyActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        try {
            Bundle extras = getIntent().getExtras();
            str = "";
            if (extras == null || (string = extras.getString("original_scheme", "")) == null) {
                string = "";
            }
            this.c = string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.con.cjl", "com_ss_android_ugc_aweme_cjpay_hostimpl_container_CJLiveDummyActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (c4(string)) {
            if (this.c.length() > 0) {
                Uri uri = Uri.parse(this.c);
                String queryParameter = uri.getQueryParameter("cj_delay_load_time");
                if (queryParameter != null && (!StringsKt__StringsKt.isBlank(queryParameter))) {
                    this.d = Long.parseLong(queryParameter);
                }
                String queryParameter2 = uri.getQueryParameter("cj_second_page_ready_event");
                if (queryParameter2 != null && (!StringsKt__StringsKt.isBlank(queryParameter2))) {
                    this.e = queryParameter2;
                }
                String queryParameter3 = uri.getQueryParameter("cj_second_page_close_event");
                if (queryParameter3 != null && (true ^ StringsKt__StringsKt.isBlank(queryParameter3))) {
                    this.f = queryParameter3;
                }
            }
            String str2 = this.e;
            if (StringsKt__StringsKt.isBlank(str2)) {
                str2 = "half_screen_popup_ready";
            }
            EventCenter.registerJsEventSubscriber(str2, this.g);
            String str3 = this.f;
            if (StringsKt__StringsKt.isBlank(str3)) {
                str3 = "wallet_half_screen_popup_closed";
            }
            EventCenter.registerJsEventSubscriber(str3, this.g);
            Bundle extras2 = getIntent().getExtras();
            if (extras2 != null && (string2 = extras2.getString("origin_scheme", "")) != null) {
                str = string2;
            }
            Uri uri2 = Uri.parse(this.c);
            Intrinsics.checkNotNull(uri2);
            a4(uri2, new ALambdaS66S1300000_39(this, this, bundle, str, 1));
            return;
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        super.onCreate(bundle);
    }

    @Override // com.ss.android.ugc.aweme.live.LiveDummyActivity
    public final void addNewFragment(Fragment fragment, boolean z) {
        if (c4(this.c)) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CJLiveDummyActivity_addNewFragment_handler");
            this.a = new RunnableC19788012Nn(this, fragment, z);
            Runnable runnable = new Runnable() { // from class: X.12No
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RunnableC19788012Nn runnableC19788012Nn = this.a.a;
                    if (runnableC19788012Nn != null) {
                        runnableC19788012Nn.run();
                    }
                }
            };
            long j = this.d;
            if (j <= 0) {
                j = 0;
            }
            transmitHandler.postDelayed(runnable, j);
            return;
        }
        super.addNewFragment(fragment, z);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), CJLiveDummyActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065 A[Catch: all -> 0x00da, TryCatch #0 {all -> 0x00da, blocks: (B:3:0x0002, B:5:0x000a, B:7:0x0010, B:10:0x001e, B:12:0x0030, B:14:0x0042, B:15:0x004c, B:19:0x0057, B:38:0x00c2, B:27:0x008f, B:22:0x0065, B:24:0x006d, B:26:0x008a, B:28:0x0095, B:30:0x009d, B:32:0x00a3, B:34:0x00ad, B:36:0x00b3, B:39:0x00d4, B:37:0x00bc), top: B:47:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d A[Catch: all -> 0x00da, TryCatch #0 {all -> 0x00da, blocks: (B:3:0x0002, B:5:0x000a, B:7:0x0010, B:10:0x001e, B:12:0x0030, B:14:0x0042, B:15:0x004c, B:19:0x0057, B:38:0x00c2, B:27:0x008f, B:22:0x0065, B:24:0x006d, B:26:0x008a, B:28:0x0095, B:30:0x009d, B:32:0x00a3, B:34:0x00ad, B:36:0x00b3, B:39:0x00d4, B:37:0x00bc), top: B:47:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095 A[Catch: all -> 0x00da, TryCatch #0 {all -> 0x00da, blocks: (B:3:0x0002, B:5:0x000a, B:7:0x0010, B:10:0x001e, B:12:0x0030, B:14:0x0042, B:15:0x004c, B:19:0x0057, B:38:0x00c2, B:27:0x008f, B:22:0x0065, B:24:0x006d, B:26:0x008a, B:28:0x0095, B:30:0x009d, B:32:0x00a3, B:34:0x00ad, B:36:0x00b3, B:39:0x00d4, B:37:0x00bc), top: B:47:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c2 A[Catch: all -> 0x00da, TryCatch #0 {all -> 0x00da, blocks: (B:3:0x0002, B:5:0x000a, B:7:0x0010, B:10:0x001e, B:12:0x0030, B:14:0x0042, B:15:0x004c, B:19:0x0057, B:38:0x00c2, B:27:0x008f, B:22:0x0065, B:24:0x006d, B:26:0x008a, B:28:0x0095, B:30:0x009d, B:32:0x00a3, B:34:0x00ad, B:36:0x00b3, B:39:0x00d4, B:37:0x00bc), top: B:47:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a4(android.net.Uri r9, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r10) {
        /*
            r8 = this;
            java.lang.String r4 = "1"
            X.12EF r0 = X.C12EF.a     // Catch: java.lang.Throwable -> Lda
            java.lang.String r3 = r0.LIZJ(r9)     // Catch: java.lang.Throwable -> Lda
            if (r3 != 0) goto L10
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> Lda
            r10.invoke(r0)     // Catch: java.lang.Throwable -> Lda
            return
        L10:
            java.lang.String r2 = com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt.host(r3)     // Catch: java.lang.Throwable -> Lda
            java.lang.String r0 = "entry"
            java.lang.String r7 = com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt.getQueryParameter(r3, r0)     // Catch: java.lang.Throwable -> Lda
            if (r7 != 0) goto L1e
            java.lang.String r7 = ""
        L1e:
            java.lang.String r1 = "bill_detail_popup"
            java.lang.String r0 = "bill_list_popup"
            java.lang.String[] r0 = new java.lang.String[]{r1, r0}     // Catch: java.lang.Throwable -> Lda
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)     // Catch: java.lang.Throwable -> Lda
            boolean r0 = r0.contains(r7)     // Catch: java.lang.Throwable -> Lda
            if (r0 != 0) goto L56
            com.bytedance.ies.abmock.SettingsManager r6 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> Lda
            java.lang.Class<X.03Ty> r5 = X.C892303Ty.class
            X.03Ty r1 = X.C892403Tz.LIZ     // Catch: java.lang.Throwable -> Lda
            java.lang.String r0 = "wallet_short_to_long_config"
            java.lang.Object r1 = r6.getValueSafely(r0, r5, r1)     // Catch: java.lang.Throwable -> Lda
            X.03Ty r1 = (X.C892303Ty) r1     // Catch: java.lang.Throwable -> Lda
            if (r1 != 0) goto L4c
            X.03Ty r1 = new X.03Ty     // Catch: java.lang.Throwable -> Lda
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lda
            r0.<init>()     // Catch: java.lang.Throwable -> Lda
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lda
        L4c:
            X.C892403Tz.LIZ = r1     // Catch: java.lang.Throwable -> Lda
            boolean r0 = r1.LIZ(r7)     // Catch: java.lang.Throwable -> Lda
            if (r0 != 0) goto L56
            r1 = 0
            goto L57
        L56:
            r1 = 1
        L57:
            java.lang.String r0 = "cj_short_2_long"
            java.lang.String r0 = com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt.getQueryParameter(r3, r0)     // Catch: java.lang.Throwable -> Lda
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)     // Catch: java.lang.Throwable -> Lda
            if (r0 != 0) goto L65
            if (r1 == 0) goto Lc2
        L65:
            java.lang.String r0 = "annie_redirect"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)     // Catch: java.lang.Throwable -> Lda
            if (r0 == 0) goto L95
            com.bytedance.android.anniex.assemble.AnnieX r2 = com.bytedance.android.anniex.assemble.AnnieX.INSTANCE     // Catch: java.lang.Throwable -> Lda
            android.app.Application r1 = r8.getApplication()     // Catch: java.lang.Throwable -> Lda
            java.lang.String r0 = "getApplication(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> Lda
            r2.getClass()     // Catch: java.lang.Throwable -> Lda
            com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor r1 = com.bytedance.android.anniex.assemble.AnnieX.LJFF(r1)     // Catch: java.lang.Throwable -> Lda
            X.0pyl r0 = new X.0pyl     // Catch: java.lang.Throwable -> Lda
            r0.<init>()     // Catch: java.lang.Throwable -> Lda
            boolean r0 = r1.redirect(r3, r0)     // Catch: java.lang.Throwable -> Lda
            if (r0 != 0) goto L8f
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> Lda
            r10.invoke(r0)     // Catch: java.lang.Throwable -> Lda
        L8f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lda
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lda
            goto Leb
        L95:
            java.lang.String r0 = "webcast_redirect"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)     // Catch: java.lang.Throwable -> Lda
            if (r0 == 0) goto Lc2
            X.1F5J r2 = X.C1483450ob6.LIZIZ(r3)     // Catch: java.lang.Throwable -> Lda
            if (r2 == 0) goto Lbc
            java.lang.Class<com.bytedance.android.live.browser.IBrowserService> r0 = com.bytedance.android.live.browser.IBrowserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)     // Catch: java.lang.Throwable -> Lda
            com.bytedance.android.live.browser.IBrowserService r0 = (com.bytedance.android.live.browser.IBrowserService) r0     // Catch: java.lang.Throwable -> Lda
            if (r0 == 0) goto Ld4
            X.0jtS r1 = r0.createRedirectProcessor()     // Catch: java.lang.Throwable -> Lda
            if (r1 == 0) goto Ld4
            X.0qm1 r0 = new X.0qm1     // Catch: java.lang.Throwable -> Lda
            r0.<init>()     // Catch: java.lang.Throwable -> Lda
            r1.LIZ(r2, r0)     // Catch: java.lang.Throwable -> Lda
            goto L8f
        Lbc:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> Lda
            r10.invoke(r0)     // Catch: java.lang.Throwable -> Lda
            goto L8f
        Lc2:
            java.lang.String r0 = "cj_enable_popup_event"
            java.lang.String r0 = com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt.getQueryParameter(r3, r0)     // Catch: java.lang.Throwable -> Lda
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)     // Catch: java.lang.Throwable -> Lda
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> Lda
            r10.invoke(r0)     // Catch: java.lang.Throwable -> Lda
            goto L8f
        Ld4:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> Lda
            r10.invoke(r0)     // Catch: java.lang.Throwable -> Lda
            return
        Lda:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.s.a.u.aw.cjp.hos1.con.cjl"
            java.lang.String r0 = "enableCJPopupEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r0)
        Leb:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto Lf6
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r10.invoke(r0)
        Lf6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.cjpay.hostimpl.container.CJLiveDummyActivity.a4(android.net.Uri, kotlin.jvm.functions.Function1):void");
    }
}
