package com.ss.android.ugc.vcd;

import X.C0VGP;
import X.C0VLQ;
import X.C0X1W;
import X.C400101aG;
import X.C808130VgG;
import X.C808400Vgh;
import X.C808420Vgj;
import X.C808440Vgl;
import X.C808490Vgq;
import X.C808510Vgs;
import X.C808680Vh9;
import X.InterfaceC808540Vgv;
import Y.AContinuationS668S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.vcd.DmtLoadingDialog;
import com.ss.android.ugc.vcd.VcdApiImpl;
import com.ss.android.ugc.vcd.VcdCallbackManager;
import com.ss.android.ugc.vcd.guide.VcdAccountDialog;
import com.ss.android.ugc.vcd.guide.VcdRelationDialog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes13.dex */
public final class VcdApiImpl implements IVcdApi {
    public static volatile VcdApiImpl LJFF;
    public boolean LIZIZ;
    public long LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(952));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(981));

    public interface VcdRetrofit {
        @FormUrlEncoded
        @POST("aweme/v1/aweme/hotsoon/bar/report/")
        Task<Object> reportGuide(@Field("action") int i);

        @GET("aweme/v1/aweme/hotsoon/regular/bar/")
        Task<C808400Vgh> requestGuide(@Query(Scene.SCENE_SERVICE) int i);
    }

    public static VcdApiImpl LJIIJJI() {
        if (LJFF == null) {
            synchronized (VcdApiImpl.class) {
                if (LJFF == null) {
                    LJFF = new VcdApiImpl();
                }
            }
        }
        return LJFF;
    }

    public static boolean LJIIL() {
        String registerFrom;
        User curUser = C808130VgG.LIZ().getCurUser();
        if (curUser != null && (registerFrom = curUser.getRegisterFrom()) != null) {
            return StringsKt__StringsJVMKt.equals(registerFrom, "hotsoon", true);
        }
        return false;
    }

    @Override // com.ss.android.ugc.vcd.IVcdApi
    public final boolean LIZIZ() {
        if (!LJIIL()) {
            return true;
        }
        User curUser = C808130VgG.LIZ().getCurUser();
        if (curUser != null) {
            if (curUser.getAwemeHotsoonAuthRelation() <= 0) {
                C808510Vgs.LIZ.getClass();
                if (!C808510Vgs.LIZIZ) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static void LJIILIIL(InterfaceC808540Vgv interfaceC808540Vgv) {
        if (interfaceC808540Vgv != null) {
            interfaceC808540Vgv.onSuccess();
        }
        VcdCallbackManager.LIZJ();
    }

    @Override // com.ss.android.ugc.vcd.IVcdApi
    public final void LJ(Context context) {
        if (context != null) {
            DmtToast.makePositiveToast(context, R.string.__res_0x7f11b64e).show();
        }
    }

    @Override // com.ss.android.ugc.vcd.IVcdApi
    public final void reportGuide(int i) {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((VcdRetrofit) value).reportGuide(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0Vgm] */
    @Override // com.ss.android.ugc.vcd.IVcdApi
    public final void LIZJ(final C808440Vgl param) throws NumberFormatException {
        long j;
        Intrinsics.checkNotNullParameter(param, "param");
        int i = 0;
        if (System.currentTimeMillis() - this.LIZJ >= TimeUnit.SECONDS.toMillis(10L)) {
            this.LIZIZ = false;
        }
        AccountProxyService.vcdService().getClass();
        if (!C400101aG.LIZIZ()) {
            InterfaceC808540Vgv interfaceC808540Vgv = param.LIZLLL;
            if (interfaceC808540Vgv != null) {
                interfaceC808540Vgv.onFailed(-1, "");
                return;
            }
            return;
        }
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        this.LIZJ = System.currentTimeMillis();
        String str = param.LIZIZ;
        if (!TextUtils.isEmpty(str) && str != null) {
            try {
                j = Long.parseLong(str);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.vc.vcd2", "patlon", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        } else {
            j = 0;
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : param.LIZ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) obj;
            if (i > 0) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(str2);
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Object value = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((C0VLQ) value).LIZJ(Long.valueOf(j), Boolean.valueOf(param.LIZJ), string, new C0VGP() { // from class: X.0Vgm
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                this.c.LIZIZ = false;
                InterfaceC808540Vgv interfaceC808540Vgv2 = param.LIZLLL;
                if (interfaceC808540Vgv2 != null) {
                    interfaceC808540Vgv2.onSuccess();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x003c  */
            @Override // X.AbstractC795540V2n
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(com.bytedance.sdk.account.api.call.BaseApiResponse r3, int r4) {
                /*
                    r2 = this;
                    com.ss.android.ugc.vcd.VcdApiImpl r1 = r2.c
                    r0 = 0
                    r1.LIZIZ = r0
                    if (r4 != 0) goto L13
                    if (r3 == 0) goto L3f
                    org.json.JSONObject r1 = r3.result
                    if (r1 == 0) goto L3f
                    java.lang.String r0 = "error_code"
                    int r4 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r1, r0)
                L13:
                    r1 = 0
                    if (r3 == 0) goto L3c
                    java.lang.String r0 = r3.errorMsg
                    if (r0 == 0) goto L2e
                    boolean r0 = kotlin.text.StringsKt.isBlank(r0)
                    if (r0 != 0) goto L2e
                    if (r3 == 0) goto L24
                    java.lang.String r1 = r3.errorMsg
                L24:
                    X.0Vgl r0 = r2
                    X.0Vgv r0 = r0.LIZLLL
                    if (r0 == 0) goto L2d
                    r0.onFailed(r4, r1)
                L2d:
                    return
                L2e:
                    if (r3 == 0) goto L3c
                    org.json.JSONObject r1 = r3.result
                    if (r1 == 0) goto L3c
                    java.lang.String r0 = "message"
                    java.lang.String r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r1, r0)
                    if (r1 != 0) goto L24
                L3c:
                    java.lang.String r1 = ""
                    goto L24
                L3f:
                    r4 = -1
                    goto L13
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C808450Vgm.LIZLLL(com.bytedance.sdk.account.api.call.BaseApiResponse, int):void");
            }
        });
    }

    @Override // com.ss.android.ugc.vcd.IVcdApi
    public final void LJIIIZ(int i, Function1<? super C808400Vgh, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        User curUser = C808130VgG.LIZ().getCurUser();
        if (curUser.getAwemeHotsoonAuth() > 0 && curUser.getAwemeHotsoonAuthRelation() > 0) {
            callback.invoke(null);
            return;
        }
        AccountProxyService.vcdService().getClass();
        if (!C400101aG.LIZIZ()) {
            callback.invoke(null);
            return;
        }
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((VcdRetrofit) value).requestGuide(i).continueWith(new AContinuationS668S0100000_19((Function1) callback, 36), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.vcd.IVcdApi
    public final void LJIIJ(int i, Function1<? super C808400Vgh, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        User curUser = C808130VgG.LIZ().getCurUser();
        if (curUser == null) {
            callback.invoke(null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VcdUtils showTips 当前授权状态accountAuth=");
        sb.append(curUser.getAwemeHotsoonAuth());
        sb.append("  relationAuth=");
        sb.append(curUser.getAwemeHotsoonAuthRelation());
        ALog.i("VcdProject", StringBuilderCache.release(sb));
        if (LJIIL()) {
            if (curUser.getAwemeHotsoonAuth() != 0 && LIZIZ()) {
                callback.invoke(null);
                return;
            } else {
                Vcd.LIZ().LJIIIZ(i, callback);
                return;
            }
        }
        callback.invoke(null);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, android.app.Dialog, com.ss.android.ugc.vcd.DmtLoadingDialog] */
    @Override // com.ss.android.ugc.vcd.IVcdApi
    public final void LIZLLL(Context context, final InterfaceC808540Vgv callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        User curUser = C808130VgG.LIZ().getCurUser();
        if (curUser == null) {
            callback.onFailed(-2, "账号为空，请登录");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VcdUtils authorize 当前授权状态accountAuth=");
        sb.append(curUser.getAwemeHotsoonAuth());
        sb.append("  relationAuth=");
        sb.append(curUser.getAwemeHotsoonAuthRelation());
        ALog.i("VcdProject", StringBuilderCache.release(sb));
        InterfaceC808540Vgv interfaceC808540Vgv = new InterfaceC808540Vgv() { // from class: X.0Vgk
            @Override // X.InterfaceC808540Vgv
            public final void onSuccess() {
                long jIntValue;
                Integer numLIZLLL;
                C808510Vgs.LIZ.getClass();
                C808510Vgs.LIZIZ = true;
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "VcdMainUtils2$tryToAuthorize$callbackWrapper$1_onSuccess");
                final Ref.ObjectRef<DmtLoadingDialog> objectRef2 = objectRef;
                final InterfaceC808540Vgv interfaceC808540Vgv2 = callback;
                Runnable runnable = new Runnable() { // from class: X.0Vgn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0X1W.LIZ(objectRef2.element);
                        interfaceC808540Vgv2.onSuccess();
                        EventBusWrapper.post(new C808350Vgc(true));
                    }
                };
                C808100VgD c808100VgDLIZ = C351601Hz.LIZ();
                if (c808100VgDLIZ != null && (numLIZLLL = c808100VgDLIZ.LIZLLL()) != null) {
                    jIntValue = numLIZLLL.intValue();
                } else {
                    jIntValue = PageSessionHandleDelay.DEFAULT;
                }
                transmitHandler.postDelayed(runnable, jIntValue);
            }

            @Override // X.InterfaceC808540Vgv
            public final void onFailed(int i, String str) {
                C0X1W.LIZ(objectRef.element);
                callback.onFailed(i, str);
                EventBusWrapper.post(new C808350Vgc(false));
            }
        };
        if (context != null) {
            ?? dmtLoadingDialog = new DmtLoadingDialog(context, context.getString(R.string.__res_0x7f11854f));
            objectRef.element = dmtLoadingDialog;
            C0X1W.LIZJ(dmtLoadingDialog);
        }
        if (curUser.getAwemeHotsoonAuth() == 0) {
            IVcdApi iVcdApiLIZ = Vcd.LIZ();
            IVcdApi.LIZ.getClass();
            iVcdApiLIZ.LJFF(interfaceC808540Vgv, "", C808490Vgq.LIZIZ, false);
        } else {
            if (curUser.getAwemeHotsoonAuthRelation() == 0) {
                IVcdApi iVcdApiLIZ2 = Vcd.LIZ();
                IVcdApi.LIZ.getClass();
                iVcdApiLIZ2.LJFF(interfaceC808540Vgv, "", C808490Vgq.LIZJ, false);
                return;
            }
            interfaceC808540Vgv.onSuccess();
        }
    }

    @Override // com.ss.android.ugc.vcd.IVcdApi
    public final void LIZ(Activity activity, C808420Vgj c808420Vgj, Function1<? super C808680Vh9, Unit> function1) {
        LJIILJJIL(activity, c808420Vgj, function1);
    }

    @Override // com.ss.android.ugc.vcd.IVcdApi
    public final VcdRelationDialog LJI(FragmentActivity fragmentActivity, C808420Vgj c808420Vgj, Function1 function1) {
        return LJIILJJIL(fragmentActivity, c808420Vgj, function1);
    }

    public static VcdRelationDialog LJIILJJIL(Activity activity, C808420Vgj c808420Vgj, Function1 function1) {
        if (activity == null) {
            return null;
        }
        VcdRelationDialog.Companion.getClass();
        if (VcdRelationDialog.SHOWING) {
            return null;
        }
        AccountProxyService.vcdService().getClass();
        if (!C400101aG.LIZIZ()) {
            return null;
        }
        if (function1 != null) {
            try {
                Lazy lazy = VcdCallbackManager.LIZ;
                ((CopyOnWriteArrayList) VcdCallbackManager.LIZ.getValue()).addIfAbsent(function1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.vc.vcd2", "rea1srel1di", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        VcdRelationDialog vcdRelationDialog = new VcdRelationDialog(activity, c808420Vgj);
        C0X1W.LIZJ(vcdRelationDialog);
        return vcdRelationDialog;
    }

    @Override // com.ss.android.ugc.vcd.IVcdApi
    public final void LJII(Activity activity, C808420Vgj c808420Vgj, C808400Vgh c808400Vgh, Function1<? super C808680Vh9, Unit> callback) {
        if (activity != null) {
            VcdAccountDialog.Companion.getClass();
            if (!VcdAccountDialog.SHOWING) {
                AccountProxyService.vcdService().getClass();
                if (C400101aG.LIZIZ()) {
                    try {
                        Lazy lazy = VcdCallbackManager.LIZ;
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        ((CopyOnWriteArrayList) VcdCallbackManager.LIZ.getValue()).addIfAbsent(callback);
                        C0X1W.LIZJ(new VcdAccountDialog(activity, c808420Vgj, c808400Vgh));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.vc.vcd2", "rea1sacc1di", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.vcd.IVcdApi
    public final void LJFF(final InterfaceC808540Vgv interfaceC808540Vgv, String str, List scopes, boolean z) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        User curUser = C808130VgG.LIZ().getCurUser();
        final boolean zContains = scopes.contains("account");
        if (scopes.size() == 1 && zContains && curUser.getAwemeHotsoonAuth() > 0) {
            LJIILIIL(interfaceC808540Vgv);
            return;
        }
        final boolean zContains2 = scopes.contains("relation");
        if (scopes.size() == 1 && zContains2 && curUser.getAwemeHotsoonAuthRelation() > 0) {
            LJIILIIL(interfaceC808540Vgv);
            return;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        String str2 = "";
        if (!NetworkUtils.isNetworkAvailable(applicationContext)) {
            String string = applicationContext.getString(R.string.network_unavailable);
            if (interfaceC808540Vgv != null) {
                interfaceC808540Vgv.onFailed(-1, string);
            }
            Lazy lazy = VcdCallbackManager.LIZ;
            if (string != null) {
                str2 = string;
            }
            VcdCallbackManager.LIZIZ(-1, str2);
            return;
        }
        AccountProxyService.vcdService().getClass();
        if (!C400101aG.LIZIZ()) {
            String string2 = applicationContext.getString(R.string.network_unavailable);
            if (interfaceC808540Vgv != null) {
                interfaceC808540Vgv.onFailed(-1, string2);
            }
            Lazy lazy2 = VcdCallbackManager.LIZ;
            if (string2 != null) {
                str2 = string2;
            }
            VcdCallbackManager.LIZIZ(-1, str2);
            return;
        }
        LIZJ(new C808440Vgl(new InterfaceC808540Vgv() { // from class: X.0Vgo
            @Override // X.InterfaceC808540Vgv
            public final void onSuccess() {
                C808130VgG.LIZ().queryUser("VcdApiImpl_authorize_onSuccess");
                User curUser2 = C808130VgG.LIZ().getCurUser();
                if (zContains) {
                    curUser2.setAwemeHotsoonAuth(1);
                }
                if (zContains2) {
                    curUser2.setAwemeHotsoonAuthRelation(1);
                }
                VcdApiImpl vcdApiImpl = this;
                InterfaceC808540Vgv interfaceC808540Vgv2 = interfaceC808540Vgv;
                vcdApiImpl.getClass();
                VcdApiImpl.LJIILIIL(interfaceC808540Vgv2);
            }

            @Override // X.InterfaceC808540Vgv
            public final void onFailed(int i, String str3) {
                VcdApiImpl vcdApiImpl = this;
                InterfaceC808540Vgv interfaceC808540Vgv2 = interfaceC808540Vgv;
                vcdApiImpl.getClass();
                if (interfaceC808540Vgv2 != null) {
                    interfaceC808540Vgv2.onFailed(i, str3);
                }
                Lazy lazy3 = VcdCallbackManager.LIZ;
                if (str3 == null) {
                    str3 = "";
                }
                VcdCallbackManager.LIZIZ(i, str3);
            }
        }, str, scopes, z));
    }

    @Override // com.ss.android.ugc.vcd.IVcdApi
    public final void LJIIIIZZ(Activity activity, C808400Vgh c808400Vgh, String reportFrom, Function1<? super C808680Vh9, Unit> function1) {
        C808420Vgj c808420Vgj;
        C808420Vgj c808420Vgj2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(reportFrom, "reportFrom");
        User curUser = C808130VgG.LIZ().getCurUser();
        if (curUser == null) {
            return;
        }
        ALambdaS492S0200000_19 aLambdaS492S0200000_19 = new ALambdaS492S0200000_19(activity, (Activity) function1, (Function1<? super C808680Vh9, Unit>) 123);
        if (LJIIL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VcdUtils dialog 当前授权状态accountAuth=");
            sb.append(curUser.getAwemeHotsoonAuth());
            sb.append("  relationAuth=");
            sb.append(curUser.getAwemeHotsoonAuthRelation());
            ALog.i("VcdProject", StringBuilderCache.release(sb));
            if (curUser.getAwemeHotsoonAuth() == 0) {
                if (c808400Vgh == null || (c808420Vgj2 = c808400Vgh.LIZ()) == null) {
                    c808420Vgj2 = new C808420Vgj(null, "", "", "", "", null, null, null, null);
                }
                c808420Vgj2.LJII = reportFrom;
                Vcd.LIZ().LJII(activity, c808420Vgj2, null, aLambdaS492S0200000_19);
                return;
            }
            if (curUser.getAwemeHotsoonAuthRelation() != 0) {
                return;
            }
            if (c808400Vgh == null || (c808420Vgj = c808400Vgh.LJI()) == null) {
                c808420Vgj = new C808420Vgj(null, "", "", "", "", null, null, null, null);
            }
            c808420Vgj.LJII = reportFrom;
            Vcd.LIZ().LIZ(activity, c808420Vgj, aLambdaS492S0200000_19);
        }
    }
}
