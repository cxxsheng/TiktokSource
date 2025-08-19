package com.ss.android.ugc.aweme.backflow.command;

import X.C01HD;
import X.C01HE;
import X.C0H53;
import X.C0WH6;
import X.C1128270fME;
import X.C1155710g4U;
import X.C1351030l9W;
import X.C20648415kF;
import X.C20706415tb;
import X.C20706515tc;
import X.C20707215tj;
import X.C20716515vE;
import X.C20716715vG;
import X.C459930Hu0;
import X.C818910Vxe;
import X.InterfaceC1350750l94;
import X.InterfaceC20694015rb;
import X.InterfaceC2137908Ja;
import Y.ACallableS429S0100000_42;
import Y.AContinuationS192S0300000_42;
import Y.AObjectS144S0100000_4;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.backflow.command.CommandObserver;
import com.ss.android.ugc.aweme.backflow.command.ShareCommandUtils;
import com.ss.android.ugc.aweme.backflow.command.task.ToolsPluginServiceTask;
import com.ss.android.ugc.aweme.backflow.command.utils.RecordStage;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.pad_impl.business.ug.PadBusinessUGServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class CommandObserver implements GenericLifecycleObserver {
    public static volatile CommandObserver j;
    public static boolean k = true;
    public static boolean l = true ^ PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();

    /* renamed from: m, reason: collision with root package name */
    public static InterfaceC1350750l94 f8614m;
    public static final AtomicBoolean n;
    public C1351030l9W a;
    public C20706415tb b;
    public boolean c;
    public ClipData d;
    public String e;
    public ClipboardManager f;
    public boolean g;
    public AObjectS144S0100000_4 h;
    public final C20706515tc i = new InterfaceC2137908Ja() { // from class: X.15tc
        @Override // X.InterfaceC2137908Ja
        public final void Uj(Aweme aweme) {
            CommandObserver commandObserver = this.a;
            C1351030l9W c1351030l9W = commandObserver.a;
            if (c1351030l9W != null) {
                Intrinsics.checkNotNull(c1351030l9W);
                c1351030l9W.LJI.putBoolean("key_clear_clip_board", true);
                C1351030l9W c1351030l9W2 = commandObserver.a;
                Intrinsics.checkNotNull(c1351030l9W2);
                c1351030l9W2.LIZ();
            }
            C20706415tb c20706415tb = commandObserver.b;
            if (c20706415tb != null) {
                Intrinsics.checkNotNull(c20706415tb);
                c20706415tb.LIZ();
            }
        }
    };

    public final String LIZIZ() {
        if (this.c) {
            return "cold";
        }
        return "hot";
    }

    static {
        new AtomicBoolean(false);
        n = new AtomicBoolean(false);
        new AtomicBoolean(false);
    }

    public final void onStart() {
        long j2;
        C1128270fME c1128270fME = C1128270fME.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        RecordStage recordStage = RecordStage.START_INIT;
        c1128270fME.getClass();
        C1128270fME.LJIJI(jCurrentTimeMillis, recordStage, null);
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        this.c = k;
        HashMap map = new HashMap(1);
        map.put("is_cold_start", Boolean.valueOf(this.c));
        C1155710g4U.LIZ("start to reflow", map);
        Bundle bundle = new Bundle();
        if (!this.c && Build.VERSION.SDK_INT > 28) {
            j2 = 1000;
        } else {
            j2 = 0;
        }
        Task.delay(j2).continueWithTask(new AContinuationS192S0300000_42(this, applicationContext, bundle, 0), Task.BACKGROUND_EXECUTOR);
    }

    public static boolean LIZ(Bundle bundle) {
        HashMap map = new HashMap(1);
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            k = false;
            map.put("msg", "withOutPolicy");
            C1155710g4U.LIZ("check can reflow", map);
            CrashlyticsWrapper.log(4, "CommandObserver", "withOutPolicy, return");
            return false;
        }
        l = false;
        if (bundle.getBoolean("backflow_check_banobserver", true)) {
            ActivityStack.getTopActivity();
        }
        if (bundle.getBoolean("backflow_check_isguestmodeon", true) && ComplianceServiceProvider.businessService().isGuestMode()) {
            k = false;
            map.put("msg", "guest mode on");
            C1155710g4U.LIZ("check can reflow", map);
            CrashlyticsWrapper.log(4, "CommandObserver", "guest mode on, return");
            return false;
        }
        if (bundle.getBoolean("backflow_check_isdeeplink", true) && C20716515vE.LIZIZ) {
            k = false;
            map.put("msg", "isDeeplink");
            C1155710g4U.LIZ("check can reflow", map);
            CrashlyticsWrapper.log(4, "CommandObserver", "isDeeplink, return");
            return false;
        }
        if (bundle.getBoolean("backflow_check_iscanshow", true) && !C20716515vE.LIZ) {
            k = false;
            map.put("msg", "isCanShow false");
            C1155710g4U.LIZ("check can reflow", map);
            CrashlyticsWrapper.log(4, "CommandObserver", "isCanShow false, return");
            return false;
        }
        if (bundle.getBoolean("backflow_check_isteenmodeon", true) && ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            k = false;
            map.put("msg", "isTeenModeON");
            C1155710g4U.LIZ("check can reflow", map);
            CrashlyticsWrapper.log(4, "CommandObserver", "isCanShow isTeenModeON, return");
            return false;
        }
        if (!bundle.getBoolean("backflow_check_orientation_landscape", true) || !C459930Hu0.LIZ() || PadBusinessUGServiceImpl.LIZLLL().LIZ()) {
            return true;
        }
        k = false;
        map.put("msg", "orientation_landscape");
        C1155710g4U.LIZ("check can reflow", map);
        CrashlyticsWrapper.log(4, "CommandObserver", "orientation_landscape, return");
        return false;
    }

    public final void LJI(final String str, final String str2) {
        if (!C0WH6.LIZ(str)) {
            k = false;
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("reflowtime", "sms");
        ShareCommandUtils.LIZ.getClass();
        if (ShareCommandUtils.LJI(str, "sms_invite_code", str2, bundle)) {
            return;
        }
        Worker.postWorker(new Runnable() { // from class: X.15te
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CommandObserver commandObserver = this.a;
                commandObserver.LIZJ(new Bundle(), str, "sms_invite_code", str2, commandObserver.LIZIZ(), false);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.15tZ] */
    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        boolean zPush = SceneContextTracker.push(this, "onStateChanged", "business");
        try {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            final ?? r0 = new Object() { // from class: X.15tZ
                public final void LIZ(Lifecycle.Event event2) {
                    FragmentActivity fragmentActivity;
                    FragmentActivity fragmentActivity2;
                    AObjectS144S0100000_4 aObjectS144S0100000_4;
                    Intrinsics.checkNotNullParameter(event2, "event");
                    int i = AnonymousClass0989.LIZ[event2.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i == 5) {
                                        CommandObserver commandObserver = this.LIZ;
                                        commandObserver.getClass();
                                        if (ActivityStack.getTopActivity() instanceof IMainActivity) {
                                            Activity topActivity = ActivityStack.getTopActivity();
                                            if ((topActivity instanceof FragmentActivity) && (fragmentActivity2 = (FragmentActivity) topActivity) != null && (aObjectS144S0100000_4 = commandObserver.h) != null) {
                                                C2002107m4.dl1(fragmentActivity2, aObjectS144S0100000_4);
                                            }
                                        }
                                        ShareCommandUtils.LIZ.getClass();
                                        CoroutineScopeKt.cancel$default(ShareCommandUtils.LIZIZ, null, 1, null);
                                        return;
                                    }
                                    return;
                                }
                                this.LIZ.getClass();
                                C20716515vE.LIZ = true;
                                C20716515vE.LIZIZ = false;
                                CrashlyticsWrapper.log("CommandObserver", "dispatchLifecycleEvent: : application onStop");
                                return;
                            }
                            if (!CommandObserver.l) {
                                return;
                            }
                            CrashlyticsWrapper.log("CommandObserver", "dispatchLifecycleEvent: application onResume");
                            this.LIZ.onStart();
                            return;
                        }
                        if (CommandObserver.l) {
                            return;
                        }
                        CrashlyticsWrapper.log("CommandObserver", "dispatchLifecycleEvent: application onStart");
                        this.LIZ.onStart();
                        return;
                    }
                    CommandObserver commandObserver2 = this.LIZ;
                    commandObserver2.getClass();
                    if (!(ActivityStack.getTopActivity() instanceof IMainActivity)) {
                        return;
                    }
                    Activity topActivity2 = ActivityStack.getTopActivity();
                    if (!(topActivity2 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) topActivity2) == null) {
                        return;
                    }
                    commandObserver2.h = C2002107m4.Zk1(fragmentActivity, fragmentActivity, commandObserver2.i);
                }
            };
            Intrinsics.checkNotNull(new Object(r0) { // from class: X.15th
            });
            r0.LIZ(event);
        } finally {
            SceneContextTracker.pop(zPush);
        }
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [X.15rP, X.15rb] */
    public final void LJFF(final Context context, final Bundle bundle) {
        C01HD c01hd;
        boolean booleanValue;
        Integer cache = C818910Vxe.LIZ.LJIIJ().getCache();
        if (cache != null && cache.intValue() == 0) {
            k = false;
            CrashlyticsWrapper.log(4, "CommandObserver", "getPicQrcodeRecognitionSwitch == 0, return");
            return;
        }
        C0H53 c0h53 = C0H53.LIZ;
        boolean z = this.c;
        c0h53.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" getAlbumChangedStatus false, observerAdapter = ");
        sb.append(C0H53.LIZJ);
        sb.append(" , changed = ");
        sb.append(C0H53.LIZIZ);
        CrashlyticsWrapper.log("UGClipboardUtils", StringBuilderCache.release(sb));
        if (!C0H53.LIZJ) {
            CrashlyticsWrapper.log("UGClipboardUtils", " getAlbumChangedStatus true");
        } else {
            boolean z2 = C0H53.LIZIZ;
            C0H53.LIZIZ = false;
            if (!z && !z2) {
                CrashlyticsWrapper.log(4, "CommandObserver", "CommandGalleryObserver getAlbumChangedStatus false, return");
                return;
            }
        }
        ShareCommandUtils shareCommandUtils = ShareCommandUtils.LIZ;
        boolean z3 = this.c;
        shareCommandUtils.getClass();
        C01HD c01hd2 = C01HE.LIZIZ;
        if (c01hd2 != null) {
            c01hd = c01hd2;
        } else {
            c01hd = C01HE.LIZ;
        }
        boolean zLIZIZ = c01hd.LIZIZ();
        if (z3) {
            if (c01hd2 == null) {
                c01hd2 = C01HE.LIZ;
            }
            zLIZIZ = c01hd2.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("canUseAlbum, coldStart, result = ");
            sb2.append(zLIZIZ);
            CrashlyticsWrapper.log(4, "CommandObserver", StringBuilderCache.release(sb2));
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("canUseAlbum, hotStart, result = ");
            sb3.append(zLIZIZ);
            CrashlyticsWrapper.log(4, "CommandObserver", StringBuilderCache.release(sb3));
        }
        if (!zLIZIZ) {
            CrashlyticsWrapper.log(4, "CommandObserver", "canUseAlbum false, return");
            return;
        }
        CrashlyticsWrapper.log(4, "CommandObserver", "start getFancyImageCode");
        C1128270fME c1128270fME = C1128270fME.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        RecordStage recordStage = RecordStage.BEFORE_READ_ALBUM;
        c1128270fME.getClass();
        C1128270fME.LJIJI(jCurrentTimeMillis, recordStage, null);
        final ?? r5 = new InterfaceC20694015rb() { // from class: X.15rP
            /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
            @Override // X.InterfaceC20694015rb
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(int r13, java.lang.String r14) throws org.json.JSONException {
                /*
                    r12 = this;
                    java.lang.String r0 = "code"
                    r7 = r14
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    com.ss.android.ugc.aweme.qrcode.handler.ScanResult r1 = new com.ss.android.ugc.aweme.qrcode.handler.ScanResult
                    com.ss.android.ugc.aweme.qrcode.handler.ScanFrom r0 = com.ss.android.ugc.aweme.qrcode.handler.ScanFrom.SCAN_COLD_START
                    r6 = -1
                    r5 = r13
                    r1.<init>(r7, r5, r0, r6)
                    com.ss.android.ugc.aweme.qrcode.presenter.IQrCodeService r0 = com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl.LJIIJJI()
                    boolean r0 = r0.LJFF(r1)
                    if (r0 == 0) goto L24
                    org.json.JSONObject r1 = new org.json.JSONObject
                    r1.<init>()
                    r0 = 15
                    X.C20648415kF.LIZIZ(r0, r1)
                    return
                L24:
                    r0 = 5
                    r4 = 4
                    if (r5 != r0) goto L5a
                    boolean r0 = X.C818800VxT.LIZIZ(r7)
                    if (r0 == 0) goto L61
                    java.lang.String r8 = "video_qr_code"
                L30:
                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                    java.lang.String r3 = "CommandObserver"
                    if (r0 != 0) goto L64
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "getFancyImageCode#onDecodeResult: "
                    r1.append(r0)
                    r1.append(r7)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r4, r3, r0)
                    com.ss.android.ugc.aweme.backflow.command.CommandObserver r4 = r12.LIZ
                    java.lang.String r9 = r4.e
                    r11 = 0
                    java.lang.String r10 = r4.LIZIZ()
                    android.os.Bundle r6 = r2
                    r4.LIZLLL(r5, r6, r7, r8, r9, r10, r11)
                    return
                L5a:
                    if (r5 == r0) goto L61
                    if (r5 == r4) goto L61
                    java.lang.String r8 = "pic"
                    goto L30
                L61:
                    java.lang.String r8 = "video"
                    goto L30
                L64:
                    org.json.JSONObject r5 = new org.json.JSONObject
                    r5.<init>()
                    java.lang.String r2 = "aweme_qrcode_image_token_recognition"
                    org.json.JSONObject r1 = new org.json.JSONObject
                    r1.<init>()
                    java.lang.String r0 = "status"
                    r1.put(r0, r6)
                    r0 = 0
                    com.bytedance.apm.ApmAgent.monitorEvent(r2, r1, r5, r0)
                    kotlin.Lazy r0 = com.bytedance.android.ug.debugtools.DebugToastUtils.LIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "当前上报的事件是 "
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r0 = ",状态 "
                    r1.append(r0)
                    r1.append(r6)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.bytedance.android.ug.debugtools.DebugToastUtils.LIZIZ(r0)
                    java.lang.String r0 = "getFancyImageCode#onDecodeResult, code isEmpty"
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r4, r3, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20692815rP.LIZ(int, java.lang.String):void");
            }
        };
        boolean zIsUserAgreePrivacyPolicy = PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("auto_read_storage", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac.ex.aut40", "genaautreasto2", "java/lang/Throwable", ProfileManager.VERSION);
            booleanValue = true;
        }
        boolean zHasReadPermission = UGFileUtilsKt.hasReadPermission(context);
        if (booleanValue && zHasReadPermission && zIsUserAgreePrivacyPolicy) {
            IExternalService.Companion companion = IExternalService.Companion;
            if (companion.getOrNull() == null) {
                Lazy<ToolsPluginServiceTask> lazy = ToolsPluginServiceTask.LIZIZ;
                lazy.getValue().LIZ = new C20707215tj() { // from class: X.15td
                    @Override // X.C20707215tj
                    public final void LIZ() {
                        Context context2 = context;
                        InterfaceC20694015rb interfaceC20694015rb = r5;
                        IExternalService orNull = IExternalService.Companion.getOrNull();
                        if (orNull != null) {
                            orNull.asyncService(context2, "fancy_share", new C20716715vG(context2, interfaceC20694015rb));
                        }
                    }
                };
                ToolsPluginServiceTask value = lazy.getValue();
                value.getClass();
                Task.callInBackground(new ACallableS429S0100000_42(value, 26));
                return;
            }
            IExternalService orNull = companion.getOrNull();
            if (orNull == null) {
                return;
            }
            orNull.asyncService(context, "fancy_share", new C20716715vG(context, r5));
            return;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("reflow_errCode", "forbidden_gallery_error");
        eventJsonBuilderNewBuilder.addValuePair("privacyEnable", Boolean.valueOf(zIsUserAgreePrivacyPolicy));
        eventJsonBuilderNewBuilder.addValuePair("galleryEnable", Boolean.valueOf(zHasReadPermission));
        eventJsonBuilderNewBuilder.addValuePair("autoReadEnable", Boolean.valueOf(booleanValue));
        eventJsonBuilderNewBuilder.addValuePair("report_status", Boolean.TRUE);
        TerminalMonitor.monitorStatusRate("aweme_reflow_open_success_rate", 3, eventJsonBuilderNewBuilder.build());
        C20648415kF.LIZIZ(1, new JSONObject());
    }

    public final boolean LJII(final Bundle params, final String str, final String reflowTime) throws JSONException {
        Intrinsics.checkNotNullParameter(reflowTime, "reflowTime");
        Intrinsics.checkNotNullParameter(params, "params");
        if (str == null || str.length() == 0) {
            return false;
        }
        String[] strArrLJFF = C20716515vE.LJFF(str, reflowTime);
        final String str2 = strArrLJFF[0];
        final String str3 = strArrLJFF[1];
        ArrayList<String> stringArrayList = params.getStringArrayList("support_backflow_type");
        if (stringArrayList != null && !CollectionsKt___CollectionsKt.contains(stringArrayList, str3)) {
            return false;
        }
        ShareCommandUtils.LIZ.getClass();
        if (ShareCommandUtils.LJI(str2, str3, str, params)) {
            return false;
        }
        final boolean zAreEqual = Intrinsics.areEqual(reflowTime, "search");
        Task.callInBackground(new Callable() { // from class: X.15tf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                CommandObserver commandObserver = this.a;
                String str4 = str2;
                String str5 = str3;
                String str6 = str;
                boolean z = zAreEqual;
                commandObserver.LIZJ(params, str4, str5, str6, reflowTime, z);
                return null;
            }
        });
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJ(java.lang.String r19, android.os.Bundle r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.backflow.command.CommandObserver.LJ(java.lang.String, android.os.Bundle, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LIZJ(Bundle bundle, String str, String str2, String str3, String str4, boolean z) {
        C1155710g4U.LIZ("  start show command dialog", null);
        bundle.putBoolean("key_clear_clip_board", true);
        LIZLLL(0, bundle, str, str2, str3, str4, z);
        CrashlyticsWrapper.log(4, "CommandObserver", "handle clipboard message");
    }

    public final void LIZLLL(int i, Bundle bundle, String str, String str2, String str3, String str4, boolean z) {
        C1351030l9W c1351030l9W = this.a;
        if (c1351030l9W != null) {
            Intrinsics.checkNotNull(c1351030l9W);
            if (!c1351030l9W.LJII) {
                return;
            }
        }
        CrashlyticsWrapper.log(4, "CommandObserver", "goToShowCommandDialog");
        C1351030l9W c1351030l9W2 = new C1351030l9W(i, bundle, str, str2, str3, str4, z);
        this.a = c1351030l9W2;
        Intrinsics.checkNotNull(c1351030l9W2);
        c1351030l9W2.LIZ();
    }
}
