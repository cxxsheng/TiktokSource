package com.ss.android.ugc.aweme.contact.permission.delegate;

import X.AbstractC19349810gH;
import X.C102Q;
import X.C103E;
import X.C1124250fFk;
import X.C1146020for;
import X.C1148410fsi;
import X.C1148430fsk;
import X.C19348810g7;
import X.C19349210gB;
import X.C19349510gE;
import X.C19354610h3;
import X.C19354710h4;
import X.C19354910h6;
import X.C19355010h7;
import X.C19355210h9;
import X.C19356310hK;
import X.C19356410hL;
import X.C19440210ur;
import X.C19440310us;
import X.C194855115e;
import X.C194857115g;
import X.C537970Kwa;
import X.C781430UeI;
import X.InterfaceC19353310gq;
import X.InterfaceC19355710hE;
import X.InterfaceC19356110hI;
import X.InterfaceC821140W2z;
import Y.ADListenerS719S0100000_38;
import android.app.Activity;
import android.content.SharedPreferences;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.contactsKit.internal.AutoGrantUidPermissionHelper;
import com.bytedance.contactsKit.internal.PermissionDelegate;
import com.bytedance.contactsKit.internal.util.CommonUtilsKt;
import com.bytedance.contactsKit.service.param.ContactsInitParams;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.contact.experiment.CheckRequestContactPermissionShowedDialogIntervalThreshold;
import com.ss.android.ugc.aweme.contact.experiment.ContactsNoDidRevertUidPermissionSettings;
import com.ss.android.ugc.aweme.contact.permission.delegate.ContactPermissionDelegate;
import com.ss.android.ugc.aweme.dialogdefine.DialogTag;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.permission.PermissionStateReporter;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS69S0010000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ContactPermissionDelegate {
    public static final ContactPermissionDelegate LIZ = new ContactPermissionDelegate();

    public static int LIZ() {
        if (LIZLLL()) {
            if (C19440310us.LIZIZ()) {
                return 3;
            }
            return 2;
        }
        if (((Boolean) ContactsNoDidRevertUidPermissionSettings.LIZ.getValue()).booleanValue()) {
            LJII(false);
            return 1;
        }
        return 1;
    }

    public static void LIZJ() {
        RelationLog.i("ContactPermissionDelegate", "initCompleteContactPermissionWhenColdLaunch");
        boolean zLIZIZ = C103E.LIZIZ();
        boolean zLIZ = C103E.LIZ();
        if (!zLIZIZ) {
            if (!C537970Kwa.LIZ.getBoolean("disable_launch_grant_uid_permission", false) && AutoGrantUidPermissionHelper.LIZLLL(null)) {
                C19354710h4.LIZ("on_cold_launch", "normal_path_use_new_strategy");
            }
            C19440210ur.LIZJ(C19356310hK.LIZ());
            LIZIZ(new InterfaceC19355710hE() { // from class: X.10h0
                @Override // X.InterfaceC19355710hE
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC19355710hE
                public final void onNoPermission() {
                }

                @Override // X.InterfaceC19355710hE
                public final void LIZ() {
                    C19440310us.LIZ.getClass();
                    SharedPreferences sharedPreferencesLIZ = C19440210ur.LIZ();
                    if ((sharedPreferencesLIZ == null || !sharedPreferencesLIZ.getBoolean("key_has_granted_any_uid_permission", false)) && C1381380lwT.LIZ() && AccountProxyService.userService().isLogin()) {
                        if (C537970Kwa.LIZ.getBoolean("disable_launch_grant_uid_permission", false)) {
                            ALog.i("contact_request_permission", "code launch, did permission is grant, but auto grant uid permission is disable, skip");
                            return;
                        }
                        ContactPermissionDelegate.LIZ.getClass();
                        Keva keva = C102Q.LIZ;
                        C19440310us.LJ(true);
                        C102Q.LIZ(true);
                        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                        eventJsonBuilderNewBuilder.addValuePair("action", "request permission");
                        eventJsonBuilderNewBuilder.addValuePair("result", "success. cold launch auto grant Uid permission. from only Did permission state to full permission state");
                        ALog.i("contact_request_permission", eventJsonBuilderNewBuilder.toString());
                        C19354710h4.LIZ("on_cold_launch", "old_strategy");
                    }
                }
            });
            return;
        }
        C19355210h9 c19355210h9 = new C19355210h9(AFLambdaS396S0000000_38.get$arr$(152), new ALambdaS69S0010000_38(zLIZ, 1));
        C194855115e.LIZ("ContactsKit.onColdLaunch");
        AutoGrantUidPermissionHelper.LJ("on_cold_launch", c19355210h9);
        C19440210ur.LIZJ(C19356310hK.LIZ());
    }

    public static boolean LIZLLL() {
        Boolean bool;
        AFLambdaS336S0000000_38 aFLambdaS336S0000000_38 = AFLambdaS336S0000000_38.get$arr$(172);
        if (!CommonUtilsKt.LIZ()) {
            C194855115e.LIZIZ("isDeviceContactsAccessible: config is invalid!!");
            ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
            if (contactsInitParamsLIZ != null) {
                bool = contactsInitParamsLIZ.LIZJ;
            } else {
                bool = null;
            }
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                return false;
            }
            throw new RuntimeException("isDeviceContactsAccessible: config is invalid!!");
        }
        if (aFLambdaS336S0000000_38 != null) {
            return ((Boolean) aFLambdaS336S0000000_38.invoke()).booleanValue();
        }
        return C19356310hK.LIZ();
    }

    public static void LJII(boolean z) {
        Keva keva = C102Q.LIZ;
        C19440310us.LJ(z);
        C102Q.LIZ(z);
        Task.callInBackground(new Callable() { // from class: X.10hA
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ContactPermissionDelegate.LIZ.getClass();
                if (C1381380lwT.LIZ()) {
                    C19440310us.LIZLLL(null, false);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(InterfaceC19355710hE callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        int iLIZ = LIZ();
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                if (iLIZ == 3) {
                    callBack.LIZIZ();
                    return;
                }
                return;
            }
            callBack.LIZ();
            return;
        }
        callBack.onNoPermission();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJFF(final C19354910h6 request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Activity activity = request.LIZ;
        final AbstractDialog abstractDialogLIZ = C1148430fsk.LIZ(activity, request.LIZJ, new C1148410fsi() { // from class: X.10gr
            @Override // X.C1148410fsi
            public final void LIZ() {
            }

            @Override // X.C1148410fsi
            public final void LIZIZ() {
                ContactPermissionDelegate.LIZ.getClass();
                ContactPermissionDelegate.LJII(true);
                InterfaceC19353310gq interfaceC19353310gq = request.LJ;
                if (interfaceC19353310gq != null) {
                    interfaceC19353310gq.onSuccess();
                }
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("action", "request permission");
                eventJsonBuilderNewBuilder.addValuePair("result", "success. from only Did permission state to full permission state");
                ALog.i("contact_request_permission", eventJsonBuilderNewBuilder.toString());
            }

            @Override // X.C1148410fsi
            public final void LIZLLL() {
                ContactPermissionDelegate.LIZ.getClass();
                ContactPermissionDelegate.LJII(false);
                InterfaceC19353310gq interfaceC19353310gq = request.LJ;
                if (interfaceC19353310gq != null) {
                    interfaceC19353310gq.onFail();
                }
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("action", "request permission");
                eventJsonBuilderNewBuilder.addValuePair("result", "fail. user refuse to grant Uid permission. stay only Did permission state");
                ALog.e("contact_request_permission", eventJsonBuilderNewBuilder.toString());
            }
        });
        if (activity instanceof LifecycleOwner) {
            C19348810g7 c19348810g7 = new C19348810g7((LifecycleOwner) activity);
            c19348810g7.LIZ = DialogTag.DIALOG_UID_CONTACT_PERMISSION;
            c19348810g7.LIZJ = new AbstractC19349810gH() { // from class: X.10gD
                @Override // X.InterfaceC19349710gG
                public final void LIZJ(C19349510gE dialogContext) {
                    Intrinsics.checkNotNullParameter(dialogContext, "dialogContext");
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(abstractDialogLIZ, new ADListenerS719S0100000_38(dialogContext, 0));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(abstractDialogLIZ);
                }
            };
            C19349210gB.LIZ.LIZJ(new C19349510gE(c19348810g7));
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(abstractDialogLIZ);
    }

    public static void LJI(final C19354910h6 request) {
        final FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(request, "request");
        Activity activity = request.LIZ;
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            final C1146020for c1146020for = request.LIZJ;
            C1124250fFk.LIZ("contact_notify_show", c1146020for);
            LJ(fragmentActivity, request.LIZIZ, new Function2<Boolean, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.contact.permission.delegate.ContactPermissionDelegate$requestPermissionFromNoneToComplete$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
                    boolean zBooleanValue = bool.booleanValue();
                    boolean zBooleanValue2 = bool2.booleanValue();
                    C102Q.LIZ(zBooleanValue);
                    if (zBooleanValue) {
                        PermissionStateReporter.LIZ().LIZIZ();
                        C1124250fFk.LIZ("contact_notify_auth", c1146020for);
                        InterfaceC19353310gq interfaceC19353310gq = request.LJ;
                        if (interfaceC19353310gq != null) {
                            interfaceC19353310gq.onSuccess();
                        }
                        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                        eventJsonBuilderNewBuilder.addValuePair("action", "request permission");
                        eventJsonBuilderNewBuilder.addValuePair("result", "success. from none permission state to full permission state");
                        ALog.i("contact_request_permission", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder.build()));
                    } else {
                        ((InterfaceC821140W2z) C781430UeI.LIZ(fragmentActivity, InterfaceC821140W2z.class)).LIZIZ();
                        if (!ActivityCompat.shouldShowRequestPermissionRationale(fragmentActivity, "android.permission.READ_CONTACTS")) {
                            if (!zBooleanValue2 && request.LJFF) {
                                C19356410hL.LIZ(fragmentActivity, c1146020for, null);
                            }
                        } else if (request.LJI) {
                            C19356410hL.LIZIZ(fragmentActivity);
                        }
                        InterfaceC19353310gq interfaceC19353310gq2 = request.LJ;
                        if (interfaceC19353310gq2 != null) {
                            interfaceC19353310gq2.onFail();
                        }
                        EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
                        eventJsonBuilderNewBuilder2.addValuePair("action", "request permission");
                        eventJsonBuilderNewBuilder2.addValuePair("result", "fail. user refuse to grant did permission. stay none permission state");
                        ALog.e("contact_request_permission", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder2.build()));
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LJ(Activity activity, TokenCert cert, final Function2 callback) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C19355010h7 c19355010h7 = new C19355010h7();
        c19355010h7.LIZIZ = new ALambdaS485S0200000_12(activity, cert, 74);
        c19355010h7.LIZ = new InterfaceC19356110hI() { // from class: X.0Ftm
            @Override // X.InterfaceC19356110hI
            public final void onFail() {
                callback.invoke(Boolean.FALSE, Boolean.valueOf(LIZ()));
            }

            @Override // X.InterfaceC19356110hI
            public final void onSuccess() {
                callback.invoke(Boolean.TRUE, Boolean.valueOf(LIZ()));
            }

            public final boolean LIZ() {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Lazy lazy = CheckRequestContactPermissionShowedDialogIntervalThreshold.LIZ;
                long jLongValue = ((Number) CheckRequestContactPermissionShowedDialogIntervalThreshold.LIZ.getValue()).longValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interval=");
                sb.append(jCurrentTimeMillis2);
                sb.append(", threshold=");
                sb.append(jLongValue);
                ALog.i("requestDidPermission", StringBuilderCache.release(sb));
                if (jCurrentTimeMillis2 >= jLongValue) {
                    return true;
                }
                return false;
            }
        };
        C19354610h3 c19354610h3 = new C19354610h3(activity, c19355010h7);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactsKit.requestPermission: ");
        sb.append(c19354610h3);
        C194855115e.LIZ(StringBuilderCache.release(sb));
        if (!CommonUtilsKt.LIZ()) {
            C194855115e.LIZIZ("requestPermission: config is invalid!!");
            ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
            if (contactsInitParamsLIZ != null) {
                bool = contactsInitParamsLIZ.LIZJ;
            } else {
                bool = null;
            }
            if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
                InterfaceC19356110hI interfaceC19356110hI = c19354610h3.LIZ;
                if (interfaceC19356110hI != null) {
                    ActivityCompat.shouldShowRequestPermissionRationale(activity, "android.permission.READ_CONTACTS");
                    interfaceC19356110hI.onFail();
                    return;
                }
                return;
            }
            throw new RuntimeException("requestPermission: config is invalid!!");
        }
        PermissionDelegate.LIZIZ(c19354610h3);
    }
}
