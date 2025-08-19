package com.ss.android.ugc.aweme.ad.feed.feedback;

import X.AbstractC1080320e6t;
import X.C1544500qBZ;
import X.C1550650qLU;
import X.C1553870qQg;
import X.C1554000qQt;
import X.C1554480qRf;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerPopUpStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerPopUpHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS294S0300000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdHintPersonalRecommendService implements IAdHintPersonalRecommendService {
    public static JSONObject LIZ;
    public static boolean LIZIZ;
    public static volatile AdHintPersonalRecommendService LIZJ;

    public static AdHintPersonalRecommendService LJFF() {
        if (LIZJ == null) {
            synchronized (AdHintPersonalRecommendService.class) {
                if (LIZJ == null) {
                    LIZJ = new AdHintPersonalRecommendService();
                }
            }
        }
        return LIZJ;
    }

    public static IAdHintPersonalRecommendService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdHintPersonalRecommendService.class, false);
        if (serviceFromMap != null) {
            return (IAdHintPersonalRecommendService) serviceFromMap;
        }
        return LJFF();
    }

    public static String LJI() {
        String deviceId;
        if (AccountProxyService.userService().isLogin()) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNull(curUserId);
            return curUserId;
        }
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && (deviceId = iHostContextDepend.getDeviceId()) != null) {
            return deviceId;
        }
        return "0";
    }

    public static void LJIIIIZZ(Context context) {
        JSONObject jSONObject = LIZ;
        if (jSONObject != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(context, "recommend_when_dislike_many_times", 1).storeString("main_info_body", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.feedback.IAdHintPersonalRecommendService
    public final void LIZJ(boolean z) {
        Activity currentActivity;
        LIZIZ = z;
        if (!z || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            return;
        }
        LJII(currentActivity);
        String strLJI = LJI();
        JSONObject jSONObject = LIZ;
        if (jSONObject != null && jSONObject.has(strLJI)) {
            jSONObject.remove(strLJI);
            LJIIIIZZ(currentActivity);
        }
    }

    public static void LJII(Context context) {
        Object objCreateFailure;
        if (LIZ != null) {
            return;
        }
        try {
            objCreateFailure = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(context, "recommend_when_dislike_many_times", 1).getString("main_info_body", "{}"));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.fee2.adh8", "loi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        JSONObject jSONObject = new JSONObject();
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = jSONObject;
        }
        LIZ = (JSONObject) objCreateFailure;
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.feedback.IAdHintPersonalRecommendService
    public final void LIZ(AwemeRawAd awemeRawAd) throws JSONException {
        Activity currentActivity;
        if (ABManager.getInstance().getIntValue(true, "dislike_hint_recommend_time", 31744, -1) <= -1 || awemeRawAd == null || awemeRawAd.getAdSwitchStatus() == 1 || !awemeRawAd.isHardAd() || LIZIZ || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            return;
        }
        LJII(currentActivity);
        String strLJI = LJI();
        JSONObject jSONObject = LIZ;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(strLJI);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("dislike_count", jSONObjectOptJSONObject.optInt("dislike_count") + 1);
            jSONObject.put(strLJI, jSONObjectOptJSONObject);
            LJIIIIZZ(currentActivity);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.feedback.IAdHintPersonalRecommendService
    public final boolean LIZIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        Activity currentActivity;
        boolean z;
        if (aweme == null || !AwemeAdRankUtilsKt.LIZ(aweme) || ABManager.getInstance().getIntValue(true, "dislike_hint_recommend_time", 31744, -1) <= -1 || LIZIZ || (((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getAdSwitchStatus() == 1) || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null)) {
            return false;
        }
        LJII(currentActivity);
        String strLJI = LJI();
        JSONObject jSONObject = LIZ;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(strLJI);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("dislike_count") + 1;
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("show_hint_stamp_key");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            if (ABManager.getInstance().getIntValue(true, "dislike_hint_recommend_time", 31744, -1) <= iOptInt) {
                z = true;
            } else {
                z = false;
            }
            int length = jSONArrayOptJSONArray.length();
            if (z) {
                if (length != 0) {
                    if (length != 1 && length != 2) {
                        if (length > 2) {
                            if (System.currentTimeMillis() - JSONArrayProtectorUtils.getLong(jSONArrayOptJSONArray, length - 1) >= 2592000000L) {
                                return true;
                            }
                        }
                    } else if (System.currentTimeMillis() - JSONArrayProtectorUtils.getLong(jSONArrayOptJSONArray, length - 1) >= 172800000) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [T, com.bytedance.ies.android.rifle.loader.IRifleContainerPopUpHandler] */
    /* JADX WARN: Type inference failed for: r12v4 */
    @Override // com.ss.android.ugc.aweme.ad.feed.feedback.IAdHintPersonalRecommendService
    public final void LIZLLL(Aweme aweme, Function1<? super String, Unit> successCallback) throws JSONException {
        final Activity currentActivity;
        Bundle bundleLIZIZ;
        IRifleContainerHandler iRifleContainerHandlerLJIJJLI;
        C1553870qQg c1553870qQgLIZIZ;
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        if (aweme == null || !AwemeAdRankUtilsKt.LIZ(aweme) || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            return;
        }
        String strLJI = LJI();
        LJII(currentActivity);
        JSONObject jSONObject = LIZ;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(strLJI);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("show_hint_stamp_key");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            int length = jSONArrayOptJSONArray.length();
            IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
            ?? r12 = 0;
            if (iAdHybridServiceLIZ != null && (c1553870qQgLIZIZ = iAdHybridServiceLIZ.LIZIZ(aweme)) != null) {
                bundleLIZIZ = c1553870qQgLIZIZ.LIZIZ();
            } else {
                bundleLIZIZ = null;
            }
            C1554480qRf c1554480qRf = new C1554480qRf(new C1554000qQt(null, null, "aweme://lynxview_popup/?popup_enter_type=bottom&close_by_gesture=1&mask_color=80808099&close_by_mask=1&radius=12&height=314&use_bdx=1&dynamic=1&channel=ad_lynx_feed_card&bundle=popup%2FdislikeAdFeedbackPopup%2Ftemplate.js"), (String) null, (String) null);
            final ALambdaS294S0300000_20 aLambdaS294S0300000_20 = new ALambdaS294S0300000_20((Context) currentActivity, (Context) aweme, (Aweme) successCallback, (Function1<? super String, Unit>) 10);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with("aweme://lynxview_popup/?popup_enter_type=bottom&close_by_gesture=1&mask_color=80808099&close_by_mask=1&radius=12&height=314&use_bdx=1&dynamic=1&channel=ad_lynx_feed_card&bundle=popup%2FdislikeAdFeedbackPopup%2Ftemplate.js", new ContainerPopUpStrategy() { // from class: X.0qjE
                @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                public final Context getContext() {
                    return currentActivity;
                }
            });
            rifleLoaderBuilderWith.LJIILL = new OnContainerCloseCallback() { // from class: X.0qjD
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback
                public final void onClosed() {
                    IRifleContainerPopUpHandler iRifleContainerPopUpHandler = objectRef.element;
                    if (iRifleContainerPopUpHandler != null) {
                        iRifleContainerPopUpHandler.dismiss();
                    }
                }
            };
            C1550650qLU c1550650qLU = new C1550650qLU(currentActivity);
            c1550650qLU.LJIIJ = rifleLoaderBuilderWith;
            c1550650qLU.LIZJ = bundleLIZIZ;
            c1550650qLU.LIZIZ = "aweme://lynxview_popup/?popup_enter_type=bottom&close_by_gesture=1&mask_color=80808099&close_by_mask=1&radius=12&height=314&use_bdx=1&dynamic=1&channel=ad_lynx_feed_card&bundle=popup%2FdislikeAdFeedbackPopup%2Ftemplate.js";
            c1550650qLU.LJ = c1554480qRf;
            IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
            if (iAdContainerServiceLIZIZ != null) {
                iRifleContainerHandlerLJIJJLI = iAdContainerServiceLIZIZ.LJIJJLI(c1550650qLU);
            } else {
                iRifleContainerHandlerLJIJJLI = null;
            }
            if (iRifleContainerHandlerLJIJJLI instanceof IRifleContainerPopUpHandler) {
                r12 = (IRifleContainerPopUpHandler) iRifleContainerHandlerLJIJJLI;
            }
            objectRef.element = r12;
            if (r12 != 0) {
                r12.show(new AbstractC1080320e6t() { // from class: X.0qjB
                    @Override // X.AbstractC1080320e6t
                    public final BottomSheetBehavior.BottomSheetCallback LIZ() {
                        final Ref.ObjectRef<IRifleContainerPopUpHandler> objectRef2 = objectRef;
                        return new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0qjC
                            @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View bottomSheet, float f) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            }

                            @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View bottomSheet, int i) {
                                IRifleContainerPopUpHandler iRifleContainerPopUpHandler;
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                if (i == 5 && (iRifleContainerPopUpHandler = objectRef2.element) != null) {
                                    iRifleContainerPopUpHandler.dismiss();
                                }
                            }
                        };
                    }

                    @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                    public final void onClose(IBulletUIComponent component) {
                        Intrinsics.checkNotNullParameter(component, "component");
                        aLambdaS294S0300000_20.invoke();
                    }
                });
            }
            jSONObjectOptJSONObject.put("dislike_count", 0);
            if (length > 2) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            jSONArrayOptJSONArray.put(System.currentTimeMillis());
            jSONObjectOptJSONObject.put("show_hint_stamp_key", jSONArrayOptJSONArray);
            jSONObject.put(strLJI, jSONObjectOptJSONObject);
            LJIIIIZZ(currentActivity);
        }
    }
}
