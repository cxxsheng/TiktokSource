package com.ss.android.ugc.aweme.im.sdk.service;

import X.C0HDD;
import X.C21629519e6;
import X.InterfaceC21593319Vw;
import Y.AConsumerS128S0100000_41;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.awemepushapi.FailedType;
import com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class FeedPushGuideServiceImpl implements InterfaceC21593319Vw {
    public static final FeedPushGuideServiceImpl LIZ = new FeedPushGuideServiceImpl();
    public static int LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static double LJ;
    public static String LJFF;
    public static String LJI;
    public static IPushPermissionGuideData LJII;
    public static String LJIIIIZZ;
    public static final Lazy LJIIIZ;

    @Override // X.InterfaceC21593319Vw
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC21593319Vw
    public final void LJI() {
    }

    @Override // X.InterfaceC21593319Vw
    public final void LJIIIIZZ() {
        LIZJ = true;
    }

    @Override // X.InterfaceC21593319Vw
    public final void LJIIIZ() {
        LIZIZ = 2;
    }

    @Override // X.InterfaceC21593319Vw
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC21593319Vw
    public final void dispose() {
    }

    @Override // X.InterfaceC21593319Vw
    public final void enable() {
    }

    @Override // X.InterfaceC21593319Vw
    public final IPushPermissionGuideData LIZJ() {
        return LJII;
    }

    @Override // X.InterfaceC21593319Vw
    public final int getVisibleType() {
        return LIZIZ;
    }

    public static PushGuide LJIIJJI() {
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        String str = LJIIIIZZ;
        pushGuideManager.getClass();
        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ(str);
        if (pushGuideLJIIJ != null) {
            pushGuideLJIIJ.LIZ = LJ;
            String str2 = LJFF;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            pushGuideLJIIJ.LJ = str2;
            pushGuideLJIIJ.LJIIZILJ(LJI);
        }
        return pushGuideLJIIJ;
    }

    @Override // X.InterfaceC21593319Vw
    public final void LJ() {
        String strLJJLIIIJJI;
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        PushGuide pushGuideLJIIJJI = LJIIJJI();
        IPushPermissionGuideData iPushPermissionGuideData = LJII;
        if (iPushPermissionGuideData != null) {
            strLJJLIIIJJI = iPushPermissionGuideData.LJJLIIIJJI();
        } else {
            strLJJLIIIJJI = null;
        }
        PushGuideManager.LJIILJJIL(pushGuideManager, pushGuideLJIIJJI, "close", 1, null, null, strLJJLIIIJJI, null, 88);
    }

    @Override // X.InterfaceC21593319Vw
    public final void LJII() {
        String strLJJLIIIJJI;
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        PushGuide pushGuideLJIIJJI = LJIIJJI();
        IPushPermissionGuideData iPushPermissionGuideData = LJII;
        if (iPushPermissionGuideData != null) {
            strLJJLIIIJJI = iPushPermissionGuideData.LJJLIIIJJI();
        } else {
            strLJJLIIIJJI = null;
        }
        PushGuideManager.LJIILJJIL(pushGuideManager, pushGuideLJIIJJI, "show", 1, null, null, strLJJLIIIJJI, null, 88);
    }

    static {
        new CompositeDisposable();
        LJFF = "";
        LJI = "";
        LJIIIIZZ = "personal_homepage";
        LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(262));
    }

    @Override // X.InterfaceC21593319Vw
    public final Observable<IPushPermissionGuideData> LIZIZ() {
        Observable observableDoOnError;
        if (LIZLLL) {
            observableDoOnError = Observable.error(new Exception("is requesting"));
        } else {
            LIZLLL = true;
            observableDoOnError = Observable.create(new ObservableOnSubscribe() { // from class: X.15Co
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<IPushPermissionGuideData> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    PushService.createIPushApibyMonsterPlugin(false).tryLoadPushPermissionGuideData(PermissionScene.SCENE_PLAY_SELF_VIDEO, PermissionType.PERMISSION_TYPE_CUSTOMIZED, new IBasePushPermissionLoadStrategy<IPushPermissionGuideData>() { // from class: X.15Cu
                        @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
                        public final PermissionType getPermissionType() {
                            return IBasePushPermissionLoadStrategy.DefaultImpls.getPermissionType(this);
                        }

                        @Override // com.ss.android.ugc.awemepushapi.IBasePushPermissionLoadStrategy
                        public final IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> getPushPermissionUIComponentLoadListener() {
                            final ObservableEmitter<IPushPermissionGuideData> observableEmitter = it;
                            return new IPushPermissionUIGuideLoadListener<IPushPermissionGuideData>() { // from class: X.15DB
                                @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                                public final void onLoadSucceed(IPushPermissionGuideData uiComponent) {
                                    Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
                                    observableEmitter.onNext(uiComponent);
                                }

                                @Override // com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener
                                public final void onLoadFailed(FailedType failedType) {
                                    Intrinsics.checkNotNullParameter(failedType, "failedType");
                                    observableEmitter.tryOnError(new Exception(failedType.getReason()));
                                }
                            };
                        }
                    }, null);
                }
            }).doOnNext(new AConsumerS128S0100000_41((Function1) AFLambdaS401S0000000_42.get$arr$(71), 38)).doOnError(new AConsumerS128S0100000_41((Function1) AFLambdaS401S0000000_42.get$arr$(72), 38));
        }
        Observable<IPushPermissionGuideData> observableObserveOn = observableDoOnError.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // X.InterfaceC21593319Vw
    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LJIIIIZZ = enterFrom;
    }

    @Override // X.InterfaceC21593319Vw
    public final boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!C21629519e6.LJJJJLL(aweme) || PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
            return false;
        }
        if (C0HDD.LIZJ(AppContextManager.INSTANCE.getApplicationContext())) {
            if (LIZJ) {
                LIZIZ = 2;
            }
            return false;
        }
        if (LIZIZ == 2) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC21593319Vw
    public final void LJFF(Context context) {
        String strLJIIIIZZ;
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap<String, Object> map = new HashMap<>();
        PushGuide pushGuideLJIIJJI = LJIIJJI();
        if (pushGuideLJIIJJI != null) {
            map.put("selection_type", pushGuideLJIIJJI.LJIIJ());
            map.put("self_video", 1);
        }
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        IPushPermissionGuideData iPushPermissionGuideData = LJII;
        PushGuide pushGuideLJIIJJI2 = LJIIJJI();
        if (pushGuideLJIIJJI2 != null) {
            strLJIIIIZZ = pushGuideLJIIJJI2.LJIIIIZZ();
        } else {
            strLJIIIIZZ = null;
        }
        iPushApiCreateIPushApibyMonsterPlugin.tryOpenNotificationPermission(iPushPermissionGuideData, strLJIIIIZZ, (String) null, map, (IPushPermissionRequestCallback) null);
        PushGuideManager.LJII(PushGuideManager.LIZ, (Map) LJIIIZ.getValue());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("label", "social_friend_only_receive_push_range");
        eventMapBuilderNewBuilder.appendParam("to_status", "on");
        eventMapBuilderNewBuilder.appendParam("self_video", 1);
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.service.FeedPushGuideServiceImpl", "com.ss.android.ugc.aweme.im.sdk.service.FeedPushGuideServiceImpl", "changePushSetting", "()V", "0");
    }
}
