package com.ss.android.ugc.aweme.compliance.protection.teenmode.presenter;

import X.AbstractC1445805eX;
import X.C0V36;
import X.C1314950kDK;
import X.C1315200kDj;
import X.C690302fy;
import X.InterfaceC1313670kBG;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.MinorSettingRespV2;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.TeenageModeApi;
import com.ss.android.ugc.aweme.compliance.protection.viewmodel.api.TeenNewUserOutApi;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS21S1201000_28;
import kotlin.jvm.internal.ALambdaS22S1101000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes22.dex */
public final class TeenagerModePresenter {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ = "TeenagerModePresenter";
    public final TeenageModeApi LIZIZ;
    public InterfaceC1313670kBG LIZJ;

    public TeenagerModePresenter() {
        TeenageModeApi.LIZ.getClass();
        this.LIZIZ = C1314950kDK.LIZ();
    }

    public final void LIZ(Integer num, String password, String str) {
        Intrinsics.checkNotNullParameter(password, "password");
        ALog.i(this.LIZ, "check teenage password");
        if (num != null) {
            String str2 = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new check teenage password, enterFrom");
            sb.append(num);
            ALog.i(str2, StringBuilderCache.release(sb));
        }
        if (str != null) {
            MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, str));
        }
        final String strLIZ = C1315200kDj.LIZ(password);
        this.LIZIZ.checkTeenagePassword(strLIZ, num).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<BaseResponse>() { // from class: X.0kBH
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(BaseResponse t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                ALog.i(this.a.LIZ, "check teenage password success");
                C690302fy.LIZ.saveLastCheckedPassword(strLIZ);
                InterfaceC1313670kBG interfaceC1313670kBG = this.a.LIZJ;
                if (interfaceC1313670kBG != null) {
                    interfaceC1313670kBG.onSuccess();
                }
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                String errorMsg;
                Intrinsics.checkNotNullParameter(e, "e");
                String str3 = this.a.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("check teenage password error ");
                sb2.append(e.getMessage());
                ALog.i(str3, StringBuilderCache.release(sb2));
                if (e instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) e;
                    if (TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                        errorMsg = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11891f);
                    } else {
                        errorMsg = apiServerException.getErrorMsg();
                    }
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), errorMsg).show();
                } else {
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11891f).show();
                }
                InterfaceC1313670kBG interfaceC1313670kBG = this.a.LIZJ;
                if (interfaceC1313670kBG != null) {
                    interfaceC1313670kBG.onFailed();
                }
            }
        });
    }

    public final void LIZJ(int i, String str, Function0<Unit> function0) {
        char c;
        String str2;
        String str3 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateTeenageDid, status:");
        sb.append(i);
        sb.append(", from:");
        sb.append(str);
        C0V36.LIZ(str3, StringBuilderCache.release(sb));
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        if (i == 0) {
            c = 3;
        } else {
            c = 1;
        }
        if (zIsLogin || i == 0) {
            str2 = "";
        } else {
            Lazy lazy = TeenageEERefactorExp.LIZ;
            if (((Boolean) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(201), AFLambdaS326S0000000_28.get$arr$(202))).booleanValue() || (str2 = (String) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(203), AFLambdaS326S0000000_28.get$arr$(204))) == null) {
                return;
            }
        }
        if (c == 3) {
            C690302fy.LIZ.getLastExitInfo();
        } else {
            new Pair("", "");
        }
        final ALambdaS21S1201000_28 aLambdaS21S1201000_28 = new ALambdaS21S1201000_28(this, (TeenagerModePresenter) function0, (Function0<Unit>) i, (int) str, (String) 1);
        final ALambdaS22S1101000_28 aLambdaS22S1101000_28 = new ALambdaS22S1101000_28(this, i, str, 0);
        TeenNewUserOutApi.LIZIZ(i, str2, null, 12).subscribeOn(Schedulers.io()).subscribe(new AbstractC1445805eX<MinorSettingRespV2>() { // from class: X.05gI
            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                aLambdaS22S1101000_28.invoke(e);
            }

            @Override // io.reactivex.Observer
            public final void onNext(Object t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                aLambdaS21S1201000_28.invoke(t2);
            }
        });
    }

    public final void LIZIZ(String str, int i, final int i2, final Function0 function0) {
        final String strLIZ;
        Observable<MinorSettingRespV2> timeLockStatus;
        String str2 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMinorSettingsV2, type:");
        sb.append(i);
        sb.append(", status:");
        sb.append(i2);
        sb.append(' ');
        C0V36.LIZ(str2, StringBuilderCache.release(sb));
        Lazy lazy = TeenageEERefactorExp.LIZ;
        String str3 = (String) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(199), AFLambdaS326S0000000_28.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
        if (str != null) {
            strLIZ = C1315200kDj.LIZ(str);
        } else {
            strLIZ = null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (i != 0) {
            if (i != 1) {
                return;
            }
            objectRef.element = "/aweme/v1/minor/user/mode/";
            if (TextUtils.equals(str3, "fast_entrance")) {
                Lazy lazy2 = TeenNewUserOutApi.LIZ;
                timeLockStatus = TeenNewUserOutApi.LIZIZ(i2, strLIZ, 1, 8);
            } else {
                timeLockStatus = TeenNewUserOutApi.LIZIZ(i2, strLIZ, null, 12);
            }
        } else {
            objectRef.element = "/aweme/v1/minor/user/screen/management/";
            timeLockStatus = this.LIZIZ.setTimeLockStatus(i2, strLIZ);
        }
        timeLockStatus.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<MinorSettingRespV2>() { // from class: X.0kDO
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                String message;
                int errorCode;
                String errorMsg;
                Intrinsics.checkNotNullParameter(e, "e");
                String str4 = this.a.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setMinorSettingsV2 error:");
                sb2.append(e.getMessage());
                C0V36.LIZ(str4, StringBuilderCache.release(sb2));
                if (e instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) e;
                    message = apiServerException.getErrorMsg();
                    if (TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                        errorMsg = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11891f);
                    } else {
                        errorMsg = apiServerException.getErrorMsg();
                    }
                    errorCode = apiServerException.getErrorCode();
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), errorMsg).show();
                } else {
                    message = e.getMessage();
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11891f).show();
                    errorCode = -1;
                }
                InterfaceC1313670kBG interfaceC1313670kBG = this.a.LIZJ;
                if (interfaceC1313670kBG != null) {
                    interfaceC1313670kBG.onFailed();
                }
                if (Intrinsics.areEqual(objectRef.element, "/aweme/v1/minor/user/mode/")) {
                    boolean z = TeenMonitorManager.LIZ;
                    TeenMonitorManager.LIZLLL(errorCode, i2, 2, message, "enter_from");
                } else {
                    boolean z2 = TeenMonitorManager.LIZ;
                    TeenMonitorManager.LJIIJJI(objectRef.element, -1, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("expect_status", Integer.valueOf(i2))), null);
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(MinorSettingRespV2 minorSettingRespV2) {
                Function0<Unit> function02;
                int iIntValue;
                MinorSettingRespV2 t2 = minorSettingRespV2;
                Intrinsics.checkNotNullParameter(t2, "t");
                String str4 = this.a.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setMinorSettingsV2 success, action:");
                sb2.append(t2.LJJLIIIJLJLI());
                C0V36.LIZ(str4, StringBuilderCache.release(sb2));
                if (i2 == 0) {
                    C690302fy.LIZ.saveLastCheckedPassword(strLIZ);
                }
                Integer numLJJLIIIJLJLI = t2.LJJLIIIJLJLI();
                if ((numLJJLIIIJLJLI == null || numLJJLIIIJLJLI.intValue() != 0) && (function02 = function0) != null) {
                    function02.invoke();
                } else {
                    SettingServiceImpl.LIZ().getQuickTeenSettingValue();
                    InterfaceC1313670kBG interfaceC1313670kBG = this.a.LIZJ;
                    if (interfaceC1313670kBG != null) {
                        interfaceC1313670kBG.onSuccess();
                    }
                }
                Integer numLJJLIIIJLJLI2 = t2.LJJLIIIJLJLI();
                if (numLJJLIIIJLJLI2 != null) {
                    iIntValue = numLJJLIIIJLJLI2.intValue();
                } else {
                    iIntValue = 0;
                }
                if (Intrinsics.areEqual(objectRef.element, "/aweme/v1/minor/user/mode/")) {
                    boolean z = TeenMonitorManager.LIZ;
                    TeenMonitorManager.LIZLLL(t2.status_code, i2, 2, t2.message, "enter_from");
                } else {
                    boolean z2 = TeenMonitorManager.LIZ;
                    TeenMonitorManager.LJIIJJI(objectRef.element, t2.status_code, MapsKt__MapsKt.mapOf(TuplesKt.to("expect_status", Integer.valueOf(i2)), TuplesKt.to("resp_action", Integer.valueOf(iIntValue))), null);
                }
            }
        });
    }
}
