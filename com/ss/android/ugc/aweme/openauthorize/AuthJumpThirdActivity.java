package com.ss.android.ugc.aweme.openauthorize;

import X.C0LIT;
import X.C0LJ9;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19925912r0;
import X.C19927012rB;
import X.C20203813uj;
import X.C535900KtF;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.openauthorize.AuthJumpThirdActivity;
import com.ss.android.ugc.aweme.openplatform.entity.ClientKeyScopesResponse;
import com.ss.android.ugc.aweme.openplatform.network.AuthApi;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.ALambdaS977S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class AuthJumpThirdActivity extends Activity {
    public static final C20203813uj Companion = new Object() { // from class: X.13uj
    };
    public final Lazy appIdentity$delegate;
    public String appName;
    public final Lazy clientKey$delegate;
    public String confirmedUrl;
    public C19927012rB scanResponse;
    public final Lazy token$delegate;
    public final String TAG = "AUTH_AuthJumpThirdActivity";
    public ArrayList<String> requiredScopes = new ArrayList<>();

    public boolean com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class STATUS {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ STATUS[] $VALUES;
        public static final STATUS FAIL;
        public static final STATUS SUCCESS;
        public final int value;

        public static EnumEntries<STATUS> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static STATUS[] values() {
            return (STATUS[]) $VALUES.clone();
        }

        static {
            STATUS status = new STATUS("SUCCESS", 0, 1);
            SUCCESS = status;
            STATUS status2 = new STATUS("FAIL", 1, 0);
            FAIL = status2;
            STATUS[] statusArr = {status, status2};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static STATUS valueOf(String str) {
            return (STATUS) Enum.valueOf(STATUS.class, str);
        }

        public STATUS(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final String getAppName() {
        return this.appName;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    private final void startRequestJumpThird() throws Throwable {
        requestQrState(getToken(), new ALambdaS871S0100000_40(this, 206));
    }

    public final String getAppIdentity() {
        return (String) this.appIdentity$delegate.getValue();
    }

    public final String getClientKey() {
        return (String) this.clientKey$delegate.getValue();
    }

    public final String getToken() {
        return (String) this.token$delegate.getValue();
    }

    public AuthJumpThirdActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.token$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 563));
        this.appIdentity$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 561));
        this.clientKey$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 562));
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        INVOKESPECIAL_com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        startRequestJumpThird();
    }

    public final void toast(String str) {
        DmtToast.makeNeutralToast(this, str).show();
    }

    public static void com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AuthJumpThirdActivity authJumpThirdActivity) {
        com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(authJumpThirdActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(authJumpThirdActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ope18.AuthJumpThirdActivity", "com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(AuthJumpThirdActivity authJumpThirdActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(authJumpThirdActivity);
        authJumpThirdActivity.com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity__onResume$___twin___();
    }

    public static void com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(AuthJumpThirdActivity authJumpThirdActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(authJumpThirdActivity);
        authJumpThirdActivity.com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(AuthJumpThirdActivity authJumpThirdActivity) {
        authJumpThirdActivity.com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(authJumpThirdActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ope18.AuthJumpThirdActivity", "com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final void reqAppLink(String str) {
        AuthApi.LIZ.getClass();
        C0LJ9.LIZ().getAppLink(str, 1128, 2).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new SingleObserver<C19925912r0>() { // from class: X.12qz
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.confirmedQrCodeUrl(AuthJumpThirdActivity.STATUS.FAIL.getValue(), this.a.getToken());
                String str2 = this.a.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reqAppLink fail error: ");
                sb.append(e);
                C535900KtF.LIZJ(str2, StringBuilderCache.release(sb), null);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C19925912r0 c19925912r0) {
                String strLIZ;
                C19925912r0 t2 = c19925912r0;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (t2.LIZJ() == 0) {
                    if (!this.a.isFinishing() && (strLIZ = t2.LIZ()) != null && (!StringsKt__StringsKt.isBlank(strLIZ))) {
                        this.a.showJumpThirdDialog(t2.LIZ(), t2.LIZIZ(), new ALambdaS924S0100000_40(this.a, BuildConfig.VERSION_CODE));
                        return;
                    }
                    return;
                }
                this.a.confirmedQrCodeUrl(AuthJumpThirdActivity.STATUS.FAIL.getValue(), this.a.getToken());
                String str2 = this.a.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reqAppLink success errorNo: ");
                sb.append(t2.LIZJ());
                sb.append(" errorTips: ");
                sb.append(t2.LIZLLL());
                C535900KtF.LIZJ(str2, StringBuilderCache.release(sb), null);
            }
        });
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope18.AuthJumpThirdActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    private final void requestQrState(final String str, final Function0<Unit> function0) throws Throwable {
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0VcM
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<C19927012rB> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                HashMap map = new HashMap();
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                map.put("token", str2);
                BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/open/scan_qrcode/", map, new AbsApiCall<CommonRequestResponse>() { // from class: X.0VcJ
                    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                    public final void onResponse(BaseApiResponse baseApiResponse) {
                        List<C0VTE> list;
                        JSONObject jSONObject = null;
                        if (baseApiResponse != null) {
                            try {
                                jSONObject = baseApiResponse.result;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.n.PassportAuthApi$scanQrCode$2$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                        C19927012rB c19927012rB = (C19927012rB) GsonUtil.fromJson(String.valueOf(jSONObject), C19927012rB.class);
                        if (c19927012rB != null) {
                            ArrayList arrayList = new ArrayList();
                            if (baseApiResponse != null && (list = baseApiResponse.headers) != null) {
                                for (C0VTE c0vte : list) {
                                    String str3 = c0vte.LIZ;
                                    if (str3 != null) {
                                        arrayList.add(new Pair(str3, c0vte.LIZIZ));
                                    }
                                }
                            }
                            c19927012rB.LJ = arrayList;
                            emitter.onSuccess(c19927012rB);
                            return;
                        }
                        emitter.onError(new Exception("parse response error"));
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        singleCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C19927012rB>() { // from class: X.12r2
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.confirmedQrCodeUrl(AuthJumpThirdActivity.STATUS.FAIL.getValue(), this.a.getToken());
                String str2 = this.a.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestQrState fail error: ");
                sb.append(e);
                C535900KtF.LIZJ(str2, StringBuilderCache.release(sb), null);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C19927012rB c19927012rB) {
                C19926412r5 c19926412r5LJFF;
                Map<String, String> mapLIZJ;
                Set<String> setKeySet;
                Integer numValueOf;
                Integer numValueOf2;
                C19927012rB t2 = c19927012rB;
                Intrinsics.checkNotNullParameter(t2, "t");
                String strLIZIZ = null;
                if (Intrinsics.areEqual(t2.LIZIZ(), "error")) {
                    String str2 = this.a.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("requestQrState fail errorNo: ");
                    C19926312r4 c19926312r4LIZ = t2.LIZ();
                    if (c19926312r4LIZ != null) {
                        numValueOf = Integer.valueOf(c19926312r4LIZ.LIZLLL());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(" errorTips: ");
                    sb.append(t2.LIZIZ());
                    C535900KtF.LIZJ(str2, StringBuilderCache.release(sb), null);
                    C19926312r4 c19926312r4LIZ2 = t2.LIZ();
                    if (c19926312r4LIZ2 != null && (numValueOf2 = Integer.valueOf(c19926312r4LIZ2.LIZLLL())) != null && numValueOf2.intValue() == 1073) {
                        AuthJumpThirdActivity authJumpThirdActivity = this.a;
                        String string = authJumpThirdActivity.getString(R.string.__res_0x7f11653d);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        authJumpThirdActivity.toast(string);
                    }
                    this.a.confirmedQrCodeUrl(AuthJumpThirdActivity.STATUS.FAIL.getValue(), this.a.getToken());
                    return;
                }
                AuthJumpThirdActivity authJumpThirdActivity2 = this.a;
                C19926312r4 c19926312r4LIZ3 = t2.LIZ();
                if (c19926312r4LIZ3 != null) {
                    strLIZIZ = c19926312r4LIZ3.LIZIZ();
                }
                authJumpThirdActivity2.confirmedUrl = strLIZIZ;
                C19926312r4 c19926312r4LIZ4 = t2.LIZ();
                if (c19926312r4LIZ4 != null && (c19926412r5LJFF = c19926312r4LIZ4.LJFF()) != null && (mapLIZJ = c19926412r5LJFF.LIZJ()) != null && (setKeySet = mapLIZJ.keySet()) != null) {
                    AuthJumpThirdActivity authJumpThirdActivity3 = this.a;
                    Iterator<T> it = setKeySet.iterator();
                    while (it.hasNext()) {
                        authJumpThirdActivity3.requiredScopes.add(it.next());
                    }
                }
                this.a.scanResponse = t2;
                function0.invoke();
            }
        });
    }

    public final void confirmedQrCodeUrl(final int i, final String token) {
        List<Pair<String, String>> list;
        Object next;
        C19927012rB c19927012rB = this.scanResponse;
        final String str = null;
        if (c19927012rB != null && (list = c19927012rB.LJ) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((Pair) next).getFirst(), "x-tt-passport-auth-state")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Pair pair = (Pair) next;
            if (pair != null) {
                str = (String) pair.getSecond();
            }
        }
        final String string = this.requiredScopes.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Intrinsics.checkNotNullParameter(token, "token");
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0VcP
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<C19927012rB> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                HashMap map = new HashMap();
                map.put("decision", String.valueOf(i));
                map.put("token", token);
                map.put("scopes", string);
                HashMap map2 = new HashMap();
                String str2 = str;
                if (str2 != null) {
                    map2.put("x-tt-passport-auth-state", str2);
                }
                BDAccountDelegate.getCommonRequestProxy().LIZ("/passport/open/confirm_qrcode/", map2, map, new AbsApiCall<CommonRequestResponse>() { // from class: X.0VcN
                    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                    public final void onResponse(BaseApiResponse baseApiResponse) {
                        JSONObject jSONObject = null;
                        if (baseApiResponse != null) {
                            try {
                                jSONObject = baseApiResponse.result;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.n.PassportAuthApi$confirmQrCode$1$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                        C19927012rB c19927012rB2 = (C19927012rB) GsonUtil.fromJson(String.valueOf(jSONObject), C19927012rB.class);
                        if (c19927012rB2 != null) {
                            emitter.onSuccess(c19927012rB2);
                            return;
                        }
                        emitter.onError(new Exception("parse response error"));
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        singleCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C19927012rB>() { // from class: X.12r3
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                String str2 = this.a.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("confirmedQrCodeUrl fail error: ");
                sb.append(e);
                C535900KtF.LIZJ(str2, StringBuilderCache.release(sb), null);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C19927012rB c19927012rB2) {
                Integer numValueOf;
                C19927012rB t2 = c19927012rB2;
                Intrinsics.checkNotNullParameter(t2, "t");
                C19926312r4 c19926312r4LIZ = t2.LIZ();
                if (c19926312r4LIZ != null && (numValueOf = Integer.valueOf(c19926312r4LIZ.LIZLLL())) != null && (numValueOf.intValue() == 1071 || numValueOf.intValue() == 1070)) {
                    AuthJumpThirdActivity authJumpThirdActivity = this.a;
                    String string2 = authJumpThirdActivity.getString(R.string.__res_0x7f116547);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    authJumpThirdActivity.toast(string2);
                }
                C535900KtF.LJ(this.a.TAG, String.valueOf(t2));
            }
        });
        finish();
    }

    public static boolean com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(AuthJumpThirdActivity authJumpThirdActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), authJumpThirdActivity.getClass().getName(), null);
        }
        return authJumpThirdActivity.com_ss_android_ugc_aweme_openauthorize_AuthJumpThirdActivity__onKeyDown$___twin___(i, keyEvent);
    }

    public final void getScopeList(final String str, final String str2, final Function0<Unit> function0) {
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0VcU
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<ClientKeyScopesResponse> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                HashMap map = new HashMap();
                String str3 = str;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                map.put("client_key", str3);
                String str5 = str2;
                if (str5 != null) {
                    str4 = str5;
                }
                map.put("app_identity", str4);
                BDAccountDelegate.getCommonRequestProxy().LJI("/passport/open/get_client_scopes/", map, new AbsApiCall<CommonRequestResponse>() { // from class: X.0VcT
                    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                    public final void onResponse(BaseApiResponse baseApiResponse) {
                        JSONObject jSONObject = null;
                        if (baseApiResponse != null) {
                            try {
                                jSONObject = baseApiResponse.result;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.n.PassportAuthApi$getClientScopes$1$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                        ClientKeyScopesResponse clientKeyScopesResponse = (ClientKeyScopesResponse) GsonUtil.fromJson(String.valueOf(jSONObject), ClientKeyScopesResponse.class);
                        if (clientKeyScopesResponse != null) {
                            emitter.onSuccess(clientKeyScopesResponse);
                            return;
                        }
                        emitter.onError(new Exception("parse response error"));
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        singleCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<ClientKeyScopesResponse>() { // from class: X.12r1
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.confirmedQrCodeUrl(AuthJumpThirdActivity.STATUS.FAIL.getValue(), this.a.getToken());
                String str3 = this.a.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getScopeList fail error: ");
                sb.append(e);
                C535900KtF.LIZJ(str3, StringBuilderCache.release(sb), null);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(ClientKeyScopesResponse clientKeyScopesResponse) {
                List<ClientKeyScopesResponse.DataBean.ScopesBean> scopes;
                ClientKeyScopesResponse t2 = clientKeyScopesResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (Intrinsics.areEqual(t2.message, "error")) {
                    String str3 = this.a.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getScopeList fail errorNo: ");
                    sb.append(t2.error_code);
                    sb.append(" errorTips: ");
                    sb.append(t2.message);
                    C535900KtF.LIZJ(str3, StringBuilderCache.release(sb), null);
                    this.a.confirmedQrCodeUrl(AuthJumpThirdActivity.STATUS.FAIL.getValue(), this.a.getToken());
                    return;
                }
                ClientKeyScopesResponse.DataBean data = t2.getData();
                if (data != null && (scopes = data.getScopes()) != null) {
                    AuthJumpThirdActivity authJumpThirdActivity = this.a;
                    Function0<Unit> function02 = function0;
                    Iterator<T> it = scopes.iterator();
                    while (it.hasNext()) {
                        if (TextUtils.equals(((ClientKeyScopesResponse.DataBean.ScopesBean) it.next()).getName(), "jump.third_app")) {
                            authJumpThirdActivity.setAppName(t2.getData().getAppName());
                            function02.invoke();
                            return;
                        }
                    }
                }
                this.a.finish();
            }
        });
    }

    public final void showJumpThirdDialog(final String str, String str2, final Function1<? super STATUS, Unit> function1) {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("即将跳转到");
        sb.append(this.appName);
        duxAlertDialogBuilder.title(StringBuilderCache.release(sb));
        duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f116515, new ALambdaS977S0100000_40(function1, (Function1<? super Integer, Unit>) 22));
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f11653a, new Function2<DialogInterface, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.openauthorize.AuthJumpThirdActivity.showJumpThirdDialog.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(DialogInterface dialogInterface, Integer num) {
                DialogInterface dialog = dialogInterface;
                num.intValue();
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                AuthJumpThirdActivity authJumpThirdActivity = AuthJumpThirdActivity.this;
                if (ToolUtils.isInstalledApp(authJumpThirdActivity, authJumpThirdActivity.getAppIdentity())) {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                        C0LIT.LIZIZ(intent);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(AuthJumpThirdActivity.this, intent);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope18.AuthJumpThirdActivity$showJumpThirdDialog$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        String str3 = AuthJumpThirdActivity.this.TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("jump Third APP fail ");
                        sb2.append(e);
                        C535900KtF.LIZJ(str3, StringBuilderCache.release(sb2), null);
                    }
                } else {
                    DmtToast.makeNeutralToast(AuthJumpThirdActivity.this, R.string.__res_0x7f116530).show();
                }
                dialog.dismiss();
                function1.invoke(STATUS.SUCCESS);
                return Unit.INSTANCE;
            }
        });
        duxAlertDialogBuilder.cancelable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
    }
}
