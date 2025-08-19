package com.ss.android.ugc.aweme.im.group.impl.business.create.publc;

import X.C0FQE;
import X.C1833240xhH;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateRouteAction;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.config.ActiveGroupOpenSchemaList;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.OpenGroupSchemaAction;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PublicGroupCreateRouteAction implements IRouteAction {
    public static final C1833240xhH Companion = new C1833240xhH();
    public Disposable disposable;
    public PopupToast loadingToast;
    public final Lazy mainThreadHandler$delegate = LazyKt__LazyJVMKt.lazy((PublicGroupCreateRouteAction$mainThreadHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateRouteAction$mainThreadHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "PublicGroupCreateRouteAction$mainThreadHandler$2_invoke");
            return transmitHandler;
        }
    });

    @JvmStatic
    public static final void checkGroupCreateAction(Context context, Bundle bundle, int i, int i2, SingleObserver<Unit> singleObserver) {
        Companion.getClass();
        C1833240xhH.LIZIZ(context, bundle, i, i2, singleObserver);
    }

    @JvmStatic
    public static final void correctParamType(Bundle bundle) {
        Companion.getClass();
        C1833240xhH.LIZJ(bundle);
    }

    @JvmStatic
    public static final void openActivity(Context context, Bundle bundle, GroupActionCheckResponse groupActionCheckResponse) {
        Companion.getClass();
        C1833240xhH.LIZLLL(context, bundle, groupActionCheckResponse);
    }

    @JvmStatic
    public static final void openPublicGroupCreatePage(Context context, Bundle bundle, SingleObserver<Unit> singleObserver) {
        Companion.getClass();
        C1833240xhH.LJ(context, bundle, singleObserver);
    }

    @JvmStatic
    public static final boolean shouldShowUnableCreatePublicGroupDialog(Context context, Bundle bundle, GroupActionCheckResponse groupActionCheckResponse) {
        Companion.getClass();
        return C1833240xhH.LJFF(context, bundle, groupActionCheckResponse);
    }

    @JvmStatic
    public static final void showReachGroupCountLimitAlertDialog(Context context, String str, String str2) {
        Companion.getClass();
        C1833240xhH.LJI(context, str, str2);
    }

    public final Handler getMainThreadHandler() {
        return (Handler) this.mainThreadHandler$delegate.getValue();
    }

    @JvmStatic
    public static final int getGroupTypFromCurrentUser() {
        Companion.getClass();
        if (C0FQE.LIZIZ().getOnlyCreateServiceGroup()) {
            return 1900;
        }
        return 1000;
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(final Context context, String str, Bundle bundle) {
        if (context == null) {
            IMLog2.LIZJ(IMModuleTag.GROUP_CREATE, "context is null");
            return null;
        }
        if (bundle == null) {
            IMLog2.LIZJ(IMModuleTag.GROUP_CREATE, "extra is null");
            return null;
        }
        if (ActiveGroupOpenSchemaList.LIZ("create_public_group")) {
            bundle.putString("target", "create_public_group");
            if (!bundle.containsKey("biz_line")) {
                bundle.putInt("biz_line", 0);
                bundle.putString("biz_scene", "default_biz_scene");
            }
            if (!bundle.containsKey("enter_from")) {
                bundle.putString("enter_from", "default_enter_from");
            }
            if (!bundle.containsKey("enter_method")) {
                bundle.putString("enter_method", "default_enter_method");
            }
            if (!bundle.containsKey("check_source")) {
                bundle.putInt("check_source", 4);
            }
            new OpenGroupSchemaAction().open(context, str, bundle);
            return Boolean.TRUE;
        }
        getMainThreadHandler().postDelayed(new Runnable() { // from class: X.0xhf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final PublicGroupCreateRouteAction publicGroupCreateRouteAction = this.a;
                publicGroupCreateRouteAction.loadingToast = DuxToast.showDoubleBallLoadingToast(context, "加载中", new DuxToast.onLoadingCancelListener() { // from class: X.0xhe
                    @Override // com.bytedance.dux.toast.DuxToast.onLoadingCancelListener
                    public final void LIZ(PopupToast popupToast) {
                        popupToast.dismiss();
                        Disposable disposable = publicGroupCreateRouteAction.disposable;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                    }
                });
                PopupToast popupToast = this.a.loadingToast;
                if (popupToast != null) {
                    popupToast.LIZ();
                }
            }
        }, 500L);
        C1833240xhH c1833240xhH = Companion;
        SingleObserver<Unit> singleObserver = new SingleObserver<Unit>() { // from class: X.0xhO
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.disposable = d;
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                PopupToast popupToast = this.a.loadingToast;
                if (popupToast != null) {
                    popupToast.dismiss();
                }
                QmiHandler.removeCallbacksAndMessages2(this.a.getMainThreadHandler(), null);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(Unit t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                PopupToast popupToast = this.a.loadingToast;
                if (popupToast != null) {
                    popupToast.dismiss();
                }
                QmiHandler.removeCallbacksAndMessages2(this.a.getMainThreadHandler(), null);
            }
        };
        c1833240xhH.getClass();
        C1833240xhH.LJ(context, bundle, singleObserver);
        return null;
    }
}
