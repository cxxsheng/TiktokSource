package com.ss.android.ugc.aweme.im.group.impl.open.schema;

import X.C0FQE;
import X.C1832610xgG;
import X.C1834780xjl;
import X.C943590aYM;
import X.InterfaceC1833420xhZ;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.group.impl.business.create.api.CreateGroupApi;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateActivity;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateRouteAction;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.CreatePublicGroupSchemaHandler;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.CreatePublicGroupSchemaParams;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParams;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CreatePublicGroupSchemaHandler implements InterfaceC1833420xhZ {
    public PopupToast LIZ;
    public Disposable LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((CreatePublicGroupSchemaHandler$mainThreadHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.im.group.impl.open.schema.CreatePublicGroupSchemaHandler$mainThreadHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CreatePublicGroupSchemaHandler$mainThreadHandler$2_invoke");
            return transmitHandler;
        }
    });

    public static void LIZIZ(Context context, CreatePublicGroupSchemaParams createPublicGroupSchemaParams, GroupActionCheckResponse groupActionCheckResponse) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Intent intent = new Intent(context, (Class<?>) PublicGroupCreateActivity.class);
        Bundle bundleLIZ = C943590aYM.LIZ(createPublicGroupSchemaParams);
        if (groupActionCheckResponse != null) {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            bundleLIZ.putString("key_preload", strValueOf);
            HashMap<String, GroupActionCheckResponse> map = C1832610xgG.LIZ;
            map.clear();
            map.put(strValueOf, groupActionCheckResponse);
        }
        intent.putExtras(bundleLIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0xhI] */
    @Override // X.InterfaceC1833420xhZ
    public final void LIZ(final Context context, SchemaParams schemaParams, final C1834780xjl callback) throws Throwable {
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (schemaParams instanceof CreatePublicGroupSchemaParams) {
            ((Handler) this.LIZJ.getValue()).postDelayed(new Runnable() { // from class: X.0xhg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                    if (validTopActivity != null) {
                        final CreatePublicGroupSchemaHandler createPublicGroupSchemaHandler = this.a;
                        createPublicGroupSchemaHandler.LIZ = DuxToast.showDoubleBallLoadingToast(validTopActivity, "加载中", new DuxToast.onLoadingCancelListener() { // from class: X.0xhh
                            @Override // com.bytedance.dux.toast.DuxToast.onLoadingCancelListener
                            public final void LIZ(PopupToast popupToast) {
                                popupToast.dismiss();
                                Disposable disposable = createPublicGroupSchemaHandler.LIZIZ;
                                if (disposable != null) {
                                    disposable.dispose();
                                }
                            }
                        });
                    }
                    PopupToast popupToast = this.a.LIZ;
                    if (popupToast != null) {
                        popupToast.LIZ();
                    }
                }
            }, 500L);
            final CreatePublicGroupSchemaParams createPublicGroupSchemaParams = (CreatePublicGroupSchemaParams) schemaParams;
            final ?? r2 = new SingleObserver<Unit>() { // from class: X.0xhI
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.LIZIZ = d;
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    PopupToast popupToast = this.a.LIZ;
                    if (popupToast != null) {
                        popupToast.dismiss();
                    }
                    QmiHandler.removeCallbacksAndMessages2((Handler) this.a.LIZJ.getValue(), null);
                    callback.onError(e.toString());
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(Unit t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    PopupToast popupToast = this.a.LIZ;
                    if (popupToast != null) {
                        popupToast.dismiss();
                    }
                    QmiHandler.removeCallbacksAndMessages2((Handler) this.a.LIZJ.getValue(), null);
                    callback.onSuccess();
                }
            };
            int i = createPublicGroupSchemaParams.checkSource;
            Integer num = createPublicGroupSchemaParams.groupType;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                PublicGroupCreateRouteAction.Companion.getClass();
                if (C0FQE.LIZIZ().getOnlyCreateServiceGroup()) {
                    iIntValue = 1900;
                } else {
                    iIntValue = 1000;
                }
            }
            CreateGroupApi.LIZ.getClass();
            Single.fromObservable(CreateGroupApi.Companion.LIZ().getGroupActionCheck(1, Integer.valueOf(i), Integer.valueOf(iIntValue), null, null, null)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<GroupActionCheckResponse>() { // from class: X.0xh3
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    SingleObserver<Unit> singleObserver = r2;
                    if (singleObserver != null) {
                        singleObserver.onSubscribe(d);
                    }
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) throws IllegalAccessException, SecurityException, IllegalArgumentException {
                    Intrinsics.checkNotNullParameter(e, "e");
                    SingleObserver<Unit> singleObserver = r2;
                    if (singleObserver != null) {
                        singleObserver.onError(e);
                    }
                    IMLog2.LIZJ(IMModuleTag.GROUP_CREATE, e.toString());
                    CreatePublicGroupSchemaHandler createPublicGroupSchemaHandler = this;
                    Context context2 = context;
                    CreatePublicGroupSchemaParams createPublicGroupSchemaParams2 = createPublicGroupSchemaParams;
                    createPublicGroupSchemaHandler.getClass();
                    CreatePublicGroupSchemaHandler.LIZIZ(context2, createPublicGroupSchemaParams2, null);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(GroupActionCheckResponse groupActionCheckResponse) throws IllegalAccessException, SecurityException, IllegalArgumentException {
                    GroupActionCheckResponse response = groupActionCheckResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    SingleObserver<Unit> singleObserver = r2;
                    if (singleObserver != null) {
                        singleObserver.onSuccess(Unit.INSTANCE);
                    }
                    if (response.LJJLIIJ() != null) {
                        C1383105Ms.LIZ = response.LJJLIIJ();
                    }
                    C1833240xhH c1833240xhH = PublicGroupCreateRouteAction.Companion;
                    Context context2 = context;
                    Bundle bundleLIZ = C943590aYM.LIZ(createPublicGroupSchemaParams);
                    c1833240xhH.getClass();
                    if (!C1833240xhH.LJFF(context2, bundleLIZ, response)) {
                        CreatePublicGroupSchemaHandler createPublicGroupSchemaHandler = this;
                        Context context3 = context;
                        CreatePublicGroupSchemaParams createPublicGroupSchemaParams2 = createPublicGroupSchemaParams;
                        createPublicGroupSchemaHandler.getClass();
                        CreatePublicGroupSchemaHandler.LIZIZ(context3, createPublicGroupSchemaParams2, response);
                    }
                }
            });
            return;
        }
        callback.onError("schemaParams is not a CreatePublicGroupSchemaParams");
    }
}
