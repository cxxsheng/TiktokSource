package com.ss.android.ugc.aweme.account.business.network.errorhandler;

import X.AbstractC798930VFo;
import X.C0V73;
import X.C0VO9;
import X.C800460VLl;
import Y.ACListenerS546S0100000_19;
import Y.ACallableS400S0100000_13;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.text.format.DateUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.JsonUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.errorhandler.AccountRemovalInProgressErrorHandler;
import com.ss.android.ugc.aweme.account.experiment.PassportErrorInterceptRefactorExp;
import com.ss.android.ugc.aweme.account.network.AccountApiInModule;
import com.ss.android.ugc.aweme.account.shared.writer.AccountWriterHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class AccountRemovalInProgressErrorHandler extends C0V73 {
    public final long LIZIZ;
    public final String LIZJ;
    public final Lazy LIZLLL;

    public final void LJI() {
        C0VO9.LIZJ(new Runnable() { // from class: X.0VHx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZLLL(R.string.__res_0x7f11549a);
            }
        });
    }

    @Override // X.C0V73
    public final boolean LIZ() {
        Context context = this.LIZ.getContext();
        if (context != null) {
            Locale locale = Locale.US;
            String string = context.getString(R.string.__res_0x7f11548b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Object[] objArr = new Object[1];
            long j = this.LIZIZ;
            String str = "";
            if (j > 0) {
                try {
                    String dateTime = DateUtils.formatDateTime(context, j * 1000, 65540);
                    Intrinsics.checkNotNull(dateTime);
                    str = dateTime;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.n.err.acc24", "gdamon2yestr", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
                }
            }
            objArr[0] = str;
            String str2 = String.format(locale, string, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            Locale locale2 = Locale.US;
            String string2 = context.getString(R.string.__res_0x7f11548a);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str3 = String.format(locale2, string2, Arrays.copyOf(new Object[]{context.getString(R.string.__res_0x7f110fb2), context.getString(R.string.__res_0x7f11b4da)}, 2));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            DmtDialog.Builder builder = new DmtDialog.Builder(context);
            builder.setTitle(str2);
            builder.setMessage(str3);
            builder.setNegativeButton(R.string.__res_0x7f11b4da, new ACListenerS546S0100000_19(this, 16));
            builder.setPositiveButton(R.string.__res_0x7f110fb2, new DialogInterface.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.network.errorhandler.AccountRemovalInProgressErrorHandler$handle$1$dmtDialog$2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    Dialog dialog = (Dialog) this.a.LIZLLL.getValue();
                    if (dialog != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dialog);
                    }
                    final AccountRemovalInProgressErrorHandler accountRemovalInProgressErrorHandler = this.a;
                    String str4 = accountRemovalInProgressErrorHandler.LIZJ;
                    final ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19(accountRemovalInProgressErrorHandler, 183);
                    if (PassportErrorInterceptRefactorExp.LIZ()) {
                        BDAccountDelegate.createBDAccountApi(AppContextManager.INSTANCE.getApplicationContext()).LJIIIZ(str4, new AbstractC798930VFo() { // from class: X.0VFv
                            @Override // X.AbstractC795540V2n
                            public final void LJFF(BaseApiResponse baseApiResponse) {
                                C795340V1t c795340V1t = (C795340V1t) baseApiResponse;
                                if (c795340V1t != null && c795340V1t.LIZ != null) {
                                    BaseAccountFlowFragment baseAccountFlowFragment = accountRemovalInProgressErrorHandler.LIZ;
                                    Scene scene = Scene.LOGIN;
                                    Step stepEV = baseAccountFlowFragment.EV();
                                    C810030VjK userInfo = c795340V1t.LIZ;
                                    Intrinsics.checkNotNullExpressionValue(userInfo, "userInfo");
                                    C0V6R.LJFF(baseAccountFlowFragment, scene, stepEV, userInfo);
                                } else {
                                    accountRemovalInProgressErrorHandler.LJI();
                                }
                                aLambdaS850S0100000_19.invoke();
                            }

                            @Override // X.AbstractC795540V2n
                            public final void LIZLLL(BaseApiResponse baseApiResponse, int i2) {
                                accountRemovalInProgressErrorHandler.LJI();
                                aLambdaS850S0100000_19.invoke();
                            }
                        });
                        return;
                    }
                    try {
                        AccountApiInModule.Api api = AccountApiInModule.LIZIZ;
                        C800460VLl.LJ().LJIILIIL();
                        Call<String> callLoginDuringRemoval = api.loginDuringRemoval(str4, 1);
                        if (callLoginDuringRemoval != null) {
                            callLoginDuringRemoval.enqueue(new Callback<String>() { // from class: X.0VHv
                                @Override // com.bytedance.retrofit2.Callback
                                public final void onFailure(Call<String> call, Throwable th) {
                                    accountRemovalInProgressErrorHandler.LJI();
                                    aLambdaS850S0100000_19.invoke();
                                }

                                @Override // com.bytedance.retrofit2.Callback
                                public final void onResponse(Call<String> call, final SsResponse<String> ssResponse) {
                                    final AccountRemovalInProgressErrorHandler accountRemovalInProgressErrorHandler2 = accountRemovalInProgressErrorHandler;
                                    final Function0<Unit> function0 = aLambdaS850S0100000_19;
                                    C0VO9.LIZ(new Runnable() { // from class: X.0VHu
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            JSONObject jSONObject;
                                            String strBody;
                                            try {
                                                SsResponse<String> ssResponse2 = ssResponse;
                                                if (ssResponse2 != null) {
                                                    strBody = ssResponse2.body();
                                                } else {
                                                    strBody = null;
                                                }
                                                jSONObject = new JSONObject(String.valueOf(strBody));
                                            } catch (JSONException e2) {
                                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.n.err.AccountRemovalInProgressErrorHandler$handleRemovalProgress$2$onResponse$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                                EnsureManager.ensureNotReachHere(e2, "aweme-account-throwable");
                                                jSONObject = null;
                                            }
                                            String strQueryString = JsonUtils.queryString(jSONObject, "message", null);
                                            if (jSONObject != null && jSONObject.has("message") && !TextUtils.equals(strQueryString, "error")) {
                                                try {
                                                    C810030VjK c810030VjKLIZ = C0V2W.LIZ(jSONObject);
                                                    AccountRemovalInProgressErrorHandler accountRemovalInProgressErrorHandler3 = accountRemovalInProgressErrorHandler2;
                                                    SsResponse<String> ssResponse3 = ssResponse;
                                                    accountRemovalInProgressErrorHandler3.getClass();
                                                    AccountRemovalInProgressErrorHandler.LJFF(ssResponse3);
                                                    BaseAccountFlowFragment baseAccountFlowFragment = accountRemovalInProgressErrorHandler2.LIZ;
                                                    Scene scene = Scene.LOGIN;
                                                    Step stepEV = baseAccountFlowFragment.EV();
                                                    Intrinsics.checkNotNull(c810030VjKLIZ);
                                                    C0V6R.LJFF(baseAccountFlowFragment, scene, stepEV, c810030VjKLIZ);
                                                } catch (Exception e3) {
                                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ac.bu.n.err.AccountRemovalInProgressErrorHandler$handleRemovalProgress$2$onResponse$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                                    EnsureManager.ensureNotReachHere(e3, "aweme-account-throwable");
                                                    accountRemovalInProgressErrorHandler2.LJI();
                                                }
                                                function0.invoke();
                                                return;
                                            }
                                            accountRemovalInProgressErrorHandler2.LJI();
                                            function0.invoke();
                                        }
                                    });
                                }
                            });
                            return;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.n.acc4", "logdur2rem8", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e2, "aweme-account-throwable");
                    }
                    accountRemovalInProgressErrorHandler.LJI();
                    aLambdaS850S0100000_19.invoke();
                }
            });
            builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0VHw
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    this.a.LIZ.GV();
                }
            });
            Task.call(new ACallableS400S0100000_13(builder.create(), 0), Task.UI_THREAD_EXECUTOR);
        }
        return true;
    }

    public static void LJFF(SsResponse ssResponse) {
        Object obj;
        Object next;
        String value;
        List listSplit$default;
        List listSplit$default2;
        if (ssResponse == null) {
            return;
        }
        List<Header> listHeaders = ssResponse.raw().headers("sessionid");
        if (listHeaders != null) {
            if (listHeaders.size() > 0) {
                int i = AccountWriterHelper.LIZ;
                Header header = listHeaders.get(0);
                if (header != null) {
                    header.getValue();
                    return;
                }
                return;
            }
            return;
        }
        List<Header> listHeaders2 = ssResponse.raw().headers("set-cookie");
        if (listHeaders2 != null) {
            Iterator<T> it = listHeaders2.iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    String value2 = ((Header) next).getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) value2, (CharSequence) "sessionid", false, 2, (Object) null)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Header header2 = (Header) next;
            if (header2 != null && (value = header2.getValue()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) value, new String[]{";"}, false, 0, 6, (Object) null)) != null) {
                Iterator it2 = listSplit$default.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (StringsKt__StringsKt.contains$default((CharSequence) next2, (CharSequence) "sessionid", false, 2, (Object) null)) {
                        obj = next2;
                        break;
                    }
                }
                String str = (String) obj;
                if (str != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"="}, false, 0, 6, (Object) null)) != null && listSplit$default2.size() >= 2) {
                    int i2 = AccountWriterHelper.LIZ;
                    listSplit$default2.get(1);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountRemovalInProgressErrorHandler(BaseAccountFlowFragment fragment, long j, String token) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(token, "token");
        this.LIZIZ = j;
        this.LIZJ = token;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(fragment, 184));
    }
}
