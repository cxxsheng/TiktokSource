package com.ss.android.ugc.aweme.following.utils;

import X.C0G0B;
import X.C1116200f2l;
import X.C1116270f2s;
import X.C1116280f2t;
import X.C1116290f2u;
import X.C1116300f2v;
import X.C411080FxP;
import X.C464620I3t;
import X.InterfaceC2247141Cqb;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.following.model.FollowWidgetUpdateResponse;
import com.ss.android.ugc.aweme.following.repository.FollowWidgetUpdateApi;
import com.ss.android.ugc.aweme.following.ui.widget.FollowUpdateSmallAction;
import com.ss.android.ugc.aweme.following.utils.FollowUpdateWidgetManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS95S0110000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FollowUpdateWidgetManager {
    public static final FollowUpdateWidgetManager LIZ = new FollowUpdateWidgetManager();
    public static final C1116270f2s LIZIZ = new IAccountUserService.IAccountUserChangeListener() { // from class: X.0f2s
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "FollowUpdateWidgetManager";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User newUser) {
            Intrinsics.checkNotNullParameter(newUser, "newUser");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
            FollowUpdateWidgetManager.LIZ.LIZJ();
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
            FollowUpdateWidgetManager.LIZ.LIZJ();
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User oldUser, User newUser) {
            Intrinsics.checkNotNullParameter(oldUser, "oldUser");
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            FollowUpdateWidgetManager.LIZ.LIZJ();
        }
    };
    public static final C1116290f2u LIZJ = new TeenModeStatusListener() { // from class: X.0f2u
        @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
        public final void onReceiveServerStatus(boolean z) {
            FollowUpdateWidgetManager.LIZ.LIZJ();
        }

        @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
        public final void onTeenModeStatusChange(boolean z) {
            FollowUpdateWidgetManager.LIZ.LIZJ();
        }
    };
    public static final C1116280f2t LIZLLL = new InterfaceC2247141Cqb() { // from class: X.0f2t
        @Override // X.InterfaceC2247141Cqb
        public final void onMainActivityResumed() {
        }

        @Override // X.InterfaceC2247141Cqb
        public final void onAppEnterBackGround() {
            FollowUpdateWidgetManager.LIZ.LIZJ();
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
        @Override // X.InterfaceC2247141Cqb
        public final void onAppEnterForeground() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                FollowUpdateWidgetManager.LIZ.LIZJ();
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
    };

    public static Bitmap LIZLLL() {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.drawable.__res_0x7f080082);
        if (!bitmapDecodeResource.isMutable()) {
            bitmapDecodeResource = bitmapDecodeResource.copy(Bitmap.Config.ARGB_8888, true);
        }
        Intrinsics.checkNotNull(bitmapDecodeResource);
        return bitmapDecodeResource;
    }

    public final void LIZJ() {
        CrashlyticsWrapper.log("FollowUpdateWidgetManager", "force update");
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey = AppWidgetKey.HOMEPAGE_FOLLOW_SMALL_WIDGET;
        installStatusUtilLIZIZ.getClass();
        if (InstallStatusUtil.LJIIIIZZ(appWidgetKey)) {
            LJFF(null, true);
        }
        InstallStatusUtil installStatusUtilLIZIZ2 = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey2 = AppWidgetKey.HOMEPAGE_FOLLOW_BIG_WIDGET;
        installStatusUtilLIZIZ2.getClass();
        if (InstallStatusUtil.LJIIIIZZ(appWidgetKey2)) {
            LJFF(null, false);
        }
    }

    public final boolean LIZ(boolean z) {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            LJI("teen_mode", null, z);
            return false;
        }
        if (!AccountProxyService.userService().isLogin()) {
            LJI("un_login", null, z);
            return false;
        }
        return true;
    }

    public final void LJ(Intent intent, boolean z) {
        String str;
        String action;
        String action2;
        StringBuilder sb = StringBuilderCache.get();
        if (z) {
            str = "small widget";
        } else {
            str = "big widget";
        }
        sb.append(str);
        sb.append(" onReceive: ");
        if (intent == null || (action = intent.getAction()) == null) {
            action = "null";
        }
        sb.append(action);
        CrashlyticsWrapper.log("FollowUpdateWidgetManager", StringBuilderCache.release(sb));
        if (intent != null && (action2 = intent.getAction()) != null) {
            int iHashCode = action2.hashCode();
            if (iHashCode != -689938766) {
                if (iHashCode == 1619576947 && action2.equals("android.appwidget.action.APPWIDGET_UPDATE")) {
                    LJFF(intent, z);
                    return;
                }
                return;
            }
            if (!action2.equals("android.appwidget.action.APPWIDGET_UPDATE_OPTIONS")) {
                return;
            }
            LJFF(intent, z);
        }
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [T, io.reactivex.disposables.Disposable] */
    public final void LJFF(Intent intent, boolean z) {
        String str;
        Observable<FollowWidgetUpdateResponse> followWidgetUpdate;
        if (!LIZ(z)) {
            CrashlyticsWrapper.log("FollowUpdateWidgetManager", "not in normal status");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        if (z) {
            str = "small widget";
        } else {
            str = "big widget";
        }
        sb.append(str);
        sb.append(": updateWidgets");
        StringBuilderCache.release(sb);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (z) {
                FollowUpdateSmallAction.f.getClass();
                FollowWidgetUpdateApi.LIZ.getClass();
                FollowWidgetUpdateApi followWidgetUpdateApiLIZ = C411080FxP.LIZ();
                C1116300f2v c1116300f2v = new C1116300f2v();
                c1116300f2v.LIZ.LIZ = 3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("user_count", String.valueOf(c1116300f2v.LIZ.LIZ));
                followWidgetUpdate = followWidgetUpdateApiLIZ.getFollowWidgetUpdate(linkedHashMap);
            } else {
                C1116200f2l.f.getClass();
                FollowWidgetUpdateApi.LIZ.getClass();
                FollowWidgetUpdateApi followWidgetUpdateApiLIZ2 = C411080FxP.LIZ();
                C1116300f2v c1116300f2v2 = new C1116300f2v();
                c1116300f2v2.LIZ.LIZ = 4;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("user_count", String.valueOf(c1116300f2v2.LIZ.LIZ));
                followWidgetUpdate = followWidgetUpdateApiLIZ2.getFollowWidgetUpdate(linkedHashMap2);
            }
            callResult.value = C0G0B.LIZ(followWidgetUpdate).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS95S0110000_25(intent, z, 4), 49), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(348), 49), new Action() { // from class: X.0f2y
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }, new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(349), 49));
        }
        callScope.getCallResult();
    }

    public static List LIZIZ(final int i, final int i2, List urlModels) {
        Intrinsics.checkNotNullParameter(urlModels, "urlModels");
        ArrayList arrayList = new ArrayList();
        Iterator it = urlModels.iterator();
        while (it.hasNext()) {
            final UrlModel urlModel = (UrlModel) it.next();
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0L6E
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<Bitmap> it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                    lightenImageRequestBuilderLoad.resize(i, i2);
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.LJJIIZI = ThreadPoolHelper.getBackgroundExecutor();
                    final int i3 = i;
                    final int i4 = i2;
                    lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener(it2, i3, i4) { // from class: X.0L6F
                        public final /* synthetic */ ObservableEmitter<Bitmap> a;

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            ObservableEmitter<Bitmap> observableEmitter = this.a;
                            if (bitmap == null) {
                                bitmap = FollowUpdateWidgetManager.LIZLLL();
                            }
                            observableEmitter.onNext(bitmap);
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            this.a.onNext(FollowUpdateWidgetManager.LIZLLL());
                        }
                    });
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            arrayList.add(observableCreate);
        }
        return arrayList;
    }

    public static void LJI(String type, FollowWidgetUpdateResponse followWidgetUpdateResponse, boolean z) {
        AppWidgetKey appWidgetKey;
        Intrinsics.checkNotNullParameter(type, "type");
        Bundle bundle = new Bundle();
        bundle.putString("operation", type);
        if (followWidgetUpdateResponse != null) {
            bundle.putSerializable("follow_widget_update_response", followWidgetUpdateResponse);
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (z) {
            appWidgetKey = AppWidgetKey.HOMEPAGE_FOLLOW_SMALL_WIDGET;
        } else {
            appWidgetKey = AppWidgetKey.HOMEPAGE_FOLLOW_BIG_WIDGET;
        }
        C464620I3t.LIZJ(applicationContext, bundle, appWidgetKey);
    }
}
