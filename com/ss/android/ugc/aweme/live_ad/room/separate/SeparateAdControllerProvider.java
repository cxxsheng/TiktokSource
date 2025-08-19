package com.ss.android.ugc.aweme.live_ad.room.separate;

import X.C12IT;
import X.C19H7;
import X.C936340aMf;
import X.InterfaceC1447630nfK;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.room.state.UserState;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.live_ad.ab.LiveRequestCouponOptAB;
import com.ss.android.ugc.aweme.live_ad.experiment.Live303QcpxToastDelayAB;
import com.ss.android.ugc.aweme.live_ad.experiment.Live304QcpxToastDelayAB;
import com.ss.android.ugc.aweme.live_ad.room.separate.SeparateAdControllerProvider;
import com.ss.android.ugc.aweme.live_ad.utils.CouponFetchModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SeparateAdControllerProvider implements ILiveMergeRoomControllerProvider {
    public static final SeparateAdControllerProvider INSTANCE = new SeparateAdControllerProvider();
    public static final C19H7 roomControllerCache = new LruCache<String, ILiveRoomController>() { // from class: X.19H7
        @Override // android.util.LruCache
        public final void entryRemoved(boolean z, String str, ILiveRoomController iLiveRoomController, ILiveRoomController iLiveRoomController2) {
            String str2 = str;
            super.entryRemoved(z, str2, iLiveRoomController, iLiveRoomController2);
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("out of cache capacity, roomId = ");
                sb.append(str2);
                C936340aMf.LIZ("SeparateAdControllerProvider", StringBuilderCache.release(sb));
            }
        }
    };

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public String businessType() {
        return "SeparateAdControllerProvider";
    }

    public final void clearRoomControllerCache() {
        roomControllerCache.evictAll();
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public InterfaceC1447630nfK getStartLivePreviewController() {
        return new InterfaceC1447630nfK() { // from class: X.19H9
            @Override // X.InterfaceC1447630nfK
            public final void LIZ(C2344331Giy handler) {
                Intrinsics.checkNotNullParameter(handler, "handler");
            }

            @Override // X.InterfaceC1447630nfK
            public final void LIZIZ(UserState userState) {
                Intrinsics.checkNotNullParameter(userState, "userState");
            }

            @Override // X.InterfaceC1447630nfK
            public final void onContextAttached(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1447630nfK
            public final void onCreate() {
            }

            @Override // X.InterfaceC1447630nfK
            public final void onDestroy() {
            }

            @Override // X.InterfaceC1447630nfK
            public final void onDestroyView() {
            }

            @Override // X.InterfaceC1447630nfK
            public final void onStart() {
            }

            @Override // X.InterfaceC1447630nfK
            public final void onStop() {
            }

            @Override // X.InterfaceC1447630nfK
            public final void onViewCreated() {
            }
        };
    }

    public final ILiveRoomController catchController(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        return roomControllerCache.get(roomId);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public void substituteClearLiveRoomController(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        substituteClearLiveRoomController(roomId, uniqueKey, ILiveRoomControllerProvider.ProviderSource.DEFAULT);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider
    public ILiveRoomController getController(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        return getController(roomId, uniqueKey, ILiveRoomControllerProvider.ProviderSource.DEFAULT);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider
    public void substituteClearLiveRoomController(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (bool = (Boolean) liveService.getLiveSettingValue("live_room_controller_remove_switch", Boolean.TRUE)) == null || bool.booleanValue()) {
            roomControllerCache.remove(roomId);
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomControllerProvider
    public ILiveRoomController getController(final String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        C19H7 c19h7 = roomControllerCache;
        ILiveRoomController iLiveRoomController = c19h7.get(roomId);
        if (iLiveRoomController != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hit cache, roomId = ");
            sb.append(roomId);
            C936340aMf.LIZ("SeparateAdControllerProvider", StringBuilderCache.release(sb));
            return iLiveRoomController;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("miss cache, generate new controller, roomId = ");
        sb2.append(roomId);
        C936340aMf.LIZ("SeparateAdControllerProvider", StringBuilderCache.release(sb2));
        C12IT c12it = new C12IT(roomId) { // from class: X.18Fc
            public final C18FW g;
            public boolean h;

            @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final String businessType() {
                return "SeparateAdRoomController";
            }

            @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onWidgetLoadFinished() {
                ILiveMergeRoomController.DefaultImpls.onWidgetLoadFinished(this);
                LJIILIIL(false);
            }

            @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onExitRoom() {
                ILiveMergeRoomController.DefaultImpls.onExitRoom(this);
                C18FW c18fw = this.g;
                c18fw.LJ = true;
                Runnable runnable = c18fw.LIZLLL;
                if (runnable != null) {
                    ThreadUtils.LIZ(runnable);
                }
                this.h = false;
            }

            @Override // X.AbstractC19830212bZ, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onP0WidgetLoadFinished() {
                ILiveMergeRoomController.DefaultImpls.onP0WidgetLoadFinished(this);
                if (((Boolean) LiveRequestCouponOptAB.LIZ.getValue()).booleanValue()) {
                    LJIILIIL(true);
                }
            }

            {
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                this.g = new C18FW();
            }

            @Override // X.C12IT, com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
            public final void onContextAttached(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                super.onContextAttached(context);
                if (C21295118Fe.LIZ == null && (context.getApplicationContext() instanceof Application)) {
                    C21295118Fe.LIZ = Integer.valueOf(context.hashCode());
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                    ((Application) applicationContext).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.18Ff
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityCreated(Activity activity, Bundle bundle) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityDestroyed(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityResumed(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter(outState, "outState");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStarted(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStopped(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityPaused(Activity activity) {
                            Application application;
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            int iHashCode = activity.hashCode();
                            Integer num = C21295118Fe.LIZ;
                            if (num != null && iHashCode == num.intValue() && activity.isFinishing()) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("clear controllers cache of ");
                                sb3.append(activity.getLocalClassName());
                                C936340aMf.LIZ("SeparateControllerWatcher", StringBuilderCache.release(sb3));
                                SeparateAdControllerProvider.INSTANCE.clearRoomControllerCache();
                                C21295118Fe.LIZ = null;
                                Context applicationContext2 = activity.getApplicationContext();
                                if ((applicationContext2 instanceof Application) && (application = (Application) applicationContext2) != null) {
                                    application.unregisterActivityLifecycleCallbacks(this);
                                }
                            }
                        }
                    });
                }
                this.g.LIZIZ = context;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.Object, java.lang.String] */
            /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.Object, java.lang.String] */
            /* JADX WARN: Type inference failed for: r0v51, types: [X.18FX] */
            public final void LJIILIIL(final boolean z) {
                if (LJIIIIZZ()) {
                    if ((!LJIIIIZZ() || !LJI().isAnchor()) && !this.h) {
                        C18FW c18fw = this.g;
                        IRoomState iRoomStateLJI = LJI();
                        c18fw.getClass();
                        Intrinsics.checkNotNullParameter(iRoomStateLJI, "<set-?>");
                        c18fw.LIZ = iRoomStateLJI;
                        final C18FW c18fw2 = this.g;
                        c18fw2.getClass();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Live requestCoupon isOptimized: ");
                        sb3.append(z);
                        sb3.append(' ');
                        AdALogHelper.LJIIIIZZ("CouponFetcher", StringBuilderCache.release(sb3));
                        if (c18fw2.LIZ != null && !c18fw2.LIZJ) {
                            String str = "";
                            if (!c18fw2.LIZIZ().getExtra().getBoolean("EXTRA_BOOL_FROM_AD")) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("Live requestCouponForNotAD isOptimized: ");
                                sb4.append(z);
                                sb4.append(' ');
                                AdALogHelper.LJIIIIZZ("CouponFetcher", StringBuilderCache.release(sb4));
                                if (!c18fw2.LIZJ) {
                                    try {
                                        String str2 = c18fw2.LIZIZ().getEnterRoomParams().get("live_ad_business_extra_params");
                                        if (str2 != null) {
                                            str = str2;
                                        }
                                        JSONObject jSONObject = new JSONObject(str);
                                        final String strOptString = jSONObject.optString("qpon_token");
                                        if (!TextUtils.isEmpty(strOptString)) {
                                            CouponFetchModel.Api api = CouponFetchModel.LIZ;
                                            String strOptString2 = jSONObject.optString("request_id");
                                            String strOptString3 = jSONObject.optString("qpon_biz_tag");
                                            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                            CouponFetchModel.LIZIZ(strOptString, strOptString2, strOptString3, c18fw2.LIZIZ().getRoomAnchorId(), new C18EY() { // from class: X.18FX
                                                @Override // X.C18EY
                                                public final void LIZ(int i, final C18EX c18ex) throws JSONException {
                                                    boolean z2;
                                                    String strLIZ;
                                                    C18FW c18fw3 = c18fw2;
                                                    if (i != 0 && i != 300) {
                                                        z2 = false;
                                                    } else {
                                                        z2 = true;
                                                    }
                                                    c18fw3.LIZJ = z2;
                                                    if (i == 0) {
                                                        if (c18ex != null) {
                                                            strLIZ = c18ex.LIZ();
                                                        } else {
                                                            strLIZ = null;
                                                        }
                                                        if (!TextUtils.isEmpty(strLIZ)) {
                                                            C18FW c18fw4 = c18fw2;
                                                            if (!c18fw4.LJ) {
                                                                c18fw4.LIZJ(strOptString, false, z);
                                                                final C18FW c18fw5 = c18fw2;
                                                                Runnable runnable = new Runnable() { // from class: X.18FY
                                                                    public CallbackRunnable _d_p;

                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        Context applicationContext;
                                                                        Context context = c18fw5.LIZIZ;
                                                                        String strLIZ2 = null;
                                                                        if (context != null) {
                                                                            applicationContext = context.getApplicationContext();
                                                                        } else {
                                                                            applicationContext = null;
                                                                        }
                                                                        C18EX c18ex2 = c18ex;
                                                                        if (c18ex2 != null) {
                                                                            strLIZ2 = c18ex2.LIZ();
                                                                        }
                                                                        DmtToast.makeNeutralToast(applicationContext, strLIZ2).show();
                                                                    }
                                                                };
                                                                c18fw5.LIZLLL = runnable;
                                                                ThreadUtils.LIZJ(1000L, runnable);
                                                            }
                                                        }
                                                    }
                                                }
                                            });
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.cou.cou8", "requestCouponForNotAD", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            } else {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("Live requestCouponForAd isOptimized: ");
                                sb5.append(z);
                                sb5.append(' ');
                                AdALogHelper.LJIIIIZZ("CouponFetcher", StringBuilderCache.release(sb5));
                                try {
                                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                    objectRef.element = "";
                                    String string = c18fw2.LIZIZ().getExtra().getString("live_ads_params");
                                    if (string == null) {
                                        string = "{}";
                                    }
                                    JSONObject jSONObjectOptJSONObject = new JSONObject(string).optJSONObject(MiPushMessage.KEY_EXTRA);
                                    if (jSONObjectOptJSONObject == null) {
                                        jSONObjectOptJSONObject = new JSONObject();
                                    }
                                    ?? OptString = jSONObjectOptJSONObject.optString("coupon_token");
                                    Intrinsics.checkNotNullExpressionValue(OptString, "optString(...)");
                                    objectRef.element = OptString;
                                    String str3 = c18fw2.LIZIZ().getEnterRoomParams().get("live_ad_business_extra_params");
                                    if (str3 != null) {
                                        str = str3;
                                    }
                                    JSONObject jSONObject2 = new JSONObject(str);
                                    if (TextUtils.isEmpty((CharSequence) objectRef.element)) {
                                        ?? OptString2 = jSONObject2.optString("live_ad_coupon_token");
                                        Intrinsics.checkNotNullExpressionValue(OptString2, "optString(...)");
                                        objectRef.element = OptString2;
                                    }
                                    if (!TextUtils.isEmpty((CharSequence) objectRef.element)) {
                                        CouponFetchModel.Api api2 = CouponFetchModel.LIZ;
                                        CouponFetchModel.LIZ((String) objectRef.element, jSONObject2.optString("request_id"), jSONObject2.optString("creative_id"), c18fw2.LIZIZ().getRoomId(), c18fw2.LIZ(), new C18EY() { // from class: X.18FZ
                                            @Override // X.C18EY
                                            public final void LIZ(int i, final C18EX c18ex) throws JSONException {
                                                boolean z2;
                                                String strLIZ;
                                                long jLongValue;
                                                C18FW c18fw3 = c18fw2;
                                                if (i != 0 && i != 300) {
                                                    z2 = false;
                                                } else {
                                                    z2 = true;
                                                }
                                                c18fw3.LIZJ = z2;
                                                if (i == 0) {
                                                    if (c18ex != null) {
                                                        strLIZ = c18ex.LIZ();
                                                    } else {
                                                        strLIZ = null;
                                                    }
                                                    if (!TextUtils.isEmpty(strLIZ)) {
                                                        C18FW c18fw4 = c18fw2;
                                                        if (!c18fw4.LJ) {
                                                            c18fw4.LIZJ(objectRef.element, true, z);
                                                            final C18FW c18fw5 = c18fw2;
                                                            Runnable runnable = new Runnable() { // from class: X.18Fa
                                                                public CallbackRunnable _d_p;

                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    String strLIZ2;
                                                                    C21294818Fb c21294818Fb = C21294818Fb.LIZIZ;
                                                                    IRoomState iRoomStateLIZIZ = c18fw5.LIZIZ();
                                                                    Context context = c18fw5.LIZIZ;
                                                                    C18EX c18ex2 = c18ex;
                                                                    if (c18ex2 != null) {
                                                                        strLIZ2 = c18ex2.LIZ();
                                                                    } else {
                                                                        strLIZ2 = null;
                                                                    }
                                                                    c21294818Fb.LIZ(iRoomStateLIZIZ, context, strLIZ2);
                                                                }
                                                            };
                                                            c18fw5.LIZLLL = runnable;
                                                            if (Intrinsics.areEqual(C21296618Ft.LIZJ(c18fw5.LIZIZ()), "live_cell")) {
                                                                jLongValue = ((Number) Live304QcpxToastDelayAB.LIZ.getValue()).longValue();
                                                            } else {
                                                                jLongValue = ((Number) Live303QcpxToastDelayAB.LIZ.getValue()).longValue();
                                                            }
                                                            ThreadUtils.LIZJ(jLongValue, runnable);
                                                        }
                                                    }
                                                }
                                            }
                                        });
                                    }
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.liv9.cou.cou8", "requestCouponForAd", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                        this.h = true;
                    }
                }
            }
        };
        if (!StringsKt__StringsKt.isBlank(roomId)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("put into cache, roomId = ");
            sb3.append(roomId);
            C936340aMf.LIZ("SeparateAdControllerProvider", StringBuilderCache.release(sb3));
            c19h7.put(roomId, c12it);
            return c12it;
        }
        C936340aMf.LIZ("SeparateAdControllerProvider", "illegal roomId");
        return c12it;
    }
}
