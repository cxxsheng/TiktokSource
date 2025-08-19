package com.bytedance.android.livesdk.utils;

import X.C0LYD;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.room.enterprocess.IEnterProcessorService;
import com.bytedance.android.live.room.enterprocess.IFeedBizInterceptor;
import com.bytedance.android.live.room.enterprocess.IInteractionBizInterceptor;
import com.bytedance.android.live.room.enterprocess.IRoomBizInterceptor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService;
import com.bytedance.android.livesdk.interactivity.api.exitroom.ICloseInterceptorService;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.saas.ILiveSDKSaasService;
import com.bytedance.android.livesdk.saas.OptionalFeatures;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomFlushInfo;
import com.bytedance.android.openlive.realtime.IUserRealtimeSignalFeature;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class SaaSEmptyStub {

    /* loaded from: classes6.dex */
    public static final class IUserRealtimeSignalFeatureStub implements IUserRealtimeSignalFeature {
        @Override // com.bytedance.android.openlive.realtime.IUserRealtimeSignalFeature
        public final Interceptor getDislikeInterceptor() {
            return new Interceptor() { // from class: com.bytedance.android.livesdk.utils.SaaSEmptyStub$IUserRealtimeSignalFeatureStub$dislikeInterceptor$1
                @Override // com.bytedance.retrofit2.intercept.Interceptor
                public final SsResponse intercept(Interceptor.Chain chain) {
                    return chain.proceed(chain.request());
                }
            };
        }

        @Override // com.bytedance.android.openlive.realtime.IUserRealtimeSignalFeature
        public final Interceptor getFeedApiInterceptor() {
            return new Interceptor() { // from class: com.bytedance.android.livesdk.utils.SaaSEmptyStub$IUserRealtimeSignalFeatureStub$feedApiInterceptor$1
                @Override // com.bytedance.retrofit2.intercept.Interceptor
                public final SsResponse intercept(Interceptor.Chain chain) {
                    return chain.proceed(chain.request());
                }
            };
        }

        @Override // com.bytedance.android.openlive.realtime.IUserRealtimeSignalFeature
        public final C0LYD getCenter() {
            return new C0LYD() { // from class: X.0LYC
                @Override // X.C0LYD
                public final void LIZ(C1585860rGH realtimeSignal) {
                    Intrinsics.checkNotNullParameter(realtimeSignal, "realtimeSignal");
                }
            };
        }
    }

    public SaaSEmptyStub() {
        ServiceManager.registerService(ICloseInterceptorService.class, new ICloseInterceptorService() { // from class: X.05xN
            @Override // com.bytedance.android.livesdk.interactivity.api.exitroom.ICloseInterceptorService
            public final InterfaceC1562805xP createNewQuitRoomShowInterceptor() {
                return null;
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.exitroom.ICloseInterceptorService
            public final InterfaceC1530505sC createQuitRoomGuideController() {
                return null;
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.exitroom.ICloseInterceptorService
            public final List<Long> cleanUgCouponInfo() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.exitroom.ICloseInterceptorService
            public final List<InterfaceC1525205rL> provideCloseRoomInterceptors(Context ctx, Room room, Bundle bundle) {
                Intrinsics.checkNotNullParameter(ctx, "ctx");
                Intrinsics.checkNotNullParameter(room, "room");
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.exitroom.ICloseInterceptorService
            public final boolean showNewVerRoomQuitDialog(Context context, DataCenter dataCenter, Runnable afterInterceptRunnable, InterfaceC1562805xP interfaceC1562805xP, C04R9 c04r9, Function0<Unit> function0) {
                Intrinsics.checkNotNullParameter(afterInterceptRunnable, "afterInterceptRunnable");
                Intrinsics.checkNotNullParameter(null, "interceptor");
                return false;
            }
        });
        ServiceManager.registerService(IEnterGuideService.class, new IEnterGuideService() { // from class: X.05xM
            public String a = "";

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final InterfaceC1562205xJ createAuthActionRoutine() {
                return null;
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final Widget createCouponDialogWidget(Context context) {
                return null;
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final void ensureNewAuthGuideManagerInitialized() {
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final void firstEnterLiveRoom() {
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final InterfaceC1562305xK getGotoLiveTabHelper() {
                return null;
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final boolean getHasShownSlideUpGuideInSingleContainer() {
                return false;
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final C05DF getKeyRoomInfoBizController() {
                return null;
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final InterfaceC1562405xL getRoomBizController() {
                return null;
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final long getSlideTaskGuideDuration() {
                return 0L;
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final void initSlideTask(Function1<? super Boolean, Boolean> function1) {
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final Boolean isCouponNeedShow(Widget widget) {
                return null;
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final void prepareEnterRoomGuide(WidgetManager widgetManager, Context context, Lifecycle lifecycle, Room room, boolean z, int i, Widget widget) {
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final void setHasShownSlideUpGuideInSingleContainer(boolean z) {
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final void taskManagerReleaseAction() {
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final void taskManagerReset() {
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final String getNewAuthReportOneClickLoginStatus() {
                return this.a;
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final void closeBottomGuide(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final Widget createSlideTaskWidget(List<InterfaceC1525205rL> closeRoomInterceptorList) {
                Intrinsics.checkNotNullParameter(closeRoomInterceptorList, "closeRoomInterceptorList");
                return null;
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final Widget createUgCouponWidget(C04R9 mRoomLogger) {
                Intrinsics.checkNotNullParameter(mRoomLogger, "mRoomLogger");
                return null;
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final boolean isBottomGuideShowing(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return false;
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final void setNewAuthReportOneClickLoginStatus(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.a = str;
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final C06RZ getAudienceToolbarMoreLoader(Context context, C1792506tM dataCenter) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                return null;
            }

            @Override // com.bytedance.android.livesdk.interactivity.api.enterroom.IEnterGuideService
            public final Observable<Boolean> checkXTFollowSync(Context context, String userId) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(userId, "userId");
                Observable<Boolean> observable = Single.just(Boolean.FALSE).toObservable();
                Intrinsics.checkNotNullExpressionValue(observable, "toObservable(...)");
                return observable;
            }
        });
        ServiceManager.registerService(IEnterProcessorService.class, new IEnterProcessorService() { // from class: X.05wL
            @Override // com.bytedance.android.live.room.enterprocess.IEnterProcessorService
            public final IFeedBizInterceptor feedBizInterceptor() {
                return new IFeedBizInterceptor() { // from class: X.04dN
                    @Override // com.bytedance.android.live.room.enterprocess.IFeedBizInterceptor
                    public final void processHandleIntent(Bundle bundle, Bundle bundle2) {
                    }

                    @Override // com.bytedance.android.live.room.enterprocess.IFeedBizInterceptor
                    public final void processInstantiateItem(int i, Intent intent, Bundle bundle, Bundle bundle2) {
                    }

                    @Override // com.bytedance.android.live.room.enterprocess.IFeedBizInterceptor
                    public final void processOnDestroy(Room room, int i, boolean z) {
                    }

                    @Override // com.bytedance.android.live.room.enterprocess.IFeedBizInterceptor
                    public final void processPageSelected(int i, int i2, int i3, Room room, Bundle bundle) {
                    }

                    @Override // com.bytedance.android.live.room.enterprocess.IFeedBizInterceptor
                    public final void processSaveBackRoomInfo(Room room, Bundle bundle, Bundle bundle2, RoomFlushInfo roomFlushInfo) {
                    }

                    @Override // com.bytedance.android.live.room.enterprocess.IFeedBizInterceptor
                    public final void processSetup(String str, String str2, Bundle bundle, Bundle bundle2, Lifecycle lifecycle) {
                    }

                    @Override // com.bytedance.android.live.room.enterprocess.IFeedBizInterceptor
                    public final void processStartFirstRoomRunnable(Bundle bundle, Bundle bundle2) {
                    }

                    @Override // com.bytedance.android.live.room.enterprocess.IFeedBizInterceptor
                    public final int processStatusBarHeight(int i, Intent intent, Bundle bundle) {
                        return i;
                    }

                    @Override // com.bytedance.android.live.room.enterprocess.IFeedBizInterceptor
                    public final void processEnterRoomParam(long j, Bundle enterRoomParam) {
                        Intrinsics.checkNotNullParameter(enterRoomParam, "enterRoomParam");
                    }

                    @Override // com.bytedance.android.live.room.enterprocess.IFeedBizInterceptor
                    public final void onActivityStateChanged(boolean z, LifecycleOwner source, Lifecycle.Event event) {
                        Intrinsics.checkNotNullParameter(source, "source");
                        Intrinsics.checkNotNullParameter(event, "event");
                    }

                    @Override // com.bytedance.android.live.room.enterprocess.IFeedBizInterceptor
                    public final void processLogShow(int i, Bundle bundle, Map<String, String> outputLogMap, RoomFlushInfo roomFlushInfo, Room room) {
                        Intrinsics.checkNotNullParameter(outputLogMap, "outputLogMap");
                    }
                };
            }

            @Override // com.bytedance.android.live.room.enterprocess.IEnterProcessorService
            public final IInteractionBizInterceptor interactionBizInterceptor() {
                return new IInteractionBizInterceptor() { // from class: X.05wK
                    @Override // com.bytedance.android.live.room.enterprocess.IInteractionBizInterceptor
                    public final void doDiggActionWithToken(Context context) {
                    }

                    @Override // com.bytedance.android.live.room.enterprocess.IInteractionBizInterceptor
                    public final void processContinueAfterWidgetLoaded() {
                    }

                    @Override // com.bytedance.android.live.room.enterprocess.IInteractionBizInterceptor
                    public final void processPrepareWidget(Context context, WidgetManager widgetManager, MiddlewareRoomContext roomContext) {
                        Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
                        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
                    }

                    @Override // com.bytedance.android.live.room.enterprocess.IInteractionBizInterceptor
                    public final void processFetchRoomState(Room room, Bundle bundle, DataCenter dataCenter, HashMap<String, String> enterRoomParams, HashMap<String, String> outAdLiveParams, C18486075t c18486075t, Boolean[] isSpecialAdRef) {
                        Intrinsics.checkNotNullParameter(enterRoomParams, "enterRoomParams");
                        Intrinsics.checkNotNullParameter(outAdLiveParams, "outAdLiveParams");
                        Intrinsics.checkNotNullParameter(isSpecialAdRef, "isSpecialAdRef");
                    }
                };
            }

            @Override // com.bytedance.android.live.room.enterprocess.IEnterProcessorService
            public final IRoomBizInterceptor roomBizInterceptor() {
                return new IRoomBizInterceptor() { // from class: X.05wM
                    @Override // com.bytedance.android.live.room.enterprocess.IRoomBizInterceptor
                    public final void processOnCreate(Bundle bundle, DataCenter dataCenter) {
                    }

                    @Override // com.bytedance.android.live.room.enterprocess.IRoomBizInterceptor
                    public final void processShowInteractionFragment(Bundle bundle, DataCenter dataCenter, Room room) {
                    }

                    @Override // com.bytedance.android.live.room.enterprocess.IRoomBizInterceptor
                    public final List<IRoomLifecycleObserver> getExtraLifecycleObserverV2(AbstractC904960ZVj roomBaseSession) {
                        Intrinsics.checkNotNullParameter(roomBaseSession, "roomBaseSession");
                        return CollectionsKt__CollectionsKt.emptyList();
                    }

                    @Override // com.bytedance.android.live.room.enterprocess.IRoomBizInterceptor
                    public final void processFetchRoomState(DataCenter dataCenter, HashMap<String, String> enterRoomParams, C18486075t eventParams, Boolean[] isSpecialAdRef) {
                        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                        Intrinsics.checkNotNullParameter(enterRoomParams, "enterRoomParams");
                        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                        Intrinsics.checkNotNullParameter(isSpecialAdRef, "isSpecialAdRef");
                    }
                };
            }
        });
        ServiceManager.registerService(IUserRealtimeSignalFeature.class, new IUserRealtimeSignalFeatureStub());
        ServiceManager.registerService(ILiveSDKSaasService.class, new ILiveSDKSaasService() { // from class: X.0oef
            @Override // com.bytedance.android.livesdk.saas.ILiveSDKSaasService
            public final /* synthetic */ InterfaceC1456810nu8 createLiveServiceApiImpl() {
                ILiveSDKSaasService.CC.$default$createLiveServiceApiImpl(this);
                return null;
            }

            @Override // com.bytedance.android.livesdk.saas.ILiveSDKSaasService
            public final /* synthetic */ Map saasCopyableDebugItems() {
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // com.bytedance.android.livesdk.saas.ILiveSDKSaasService
            public final /* synthetic */ boolean supportFeature(OptionalFeatures optionalFeatures) {
                return ILiveSDKSaasService.CC.$default$supportFeature(this, optionalFeatures);
            }
        });
    }
}
