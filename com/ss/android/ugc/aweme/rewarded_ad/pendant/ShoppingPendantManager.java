package com.ss.android.ugc.aweme.rewarded_ad.pendant;

import X.C1126060fIf;
import X.C1129430fO6;
import X.C1129770fOe;
import X.C1129790fOg;
import X.C1130820fQL;
import X.C1130850fQO;
import X.C1130880fQR;
import X.C1130920fQV;
import X.C1131020fQf;
import X.C1131030fQg;
import X.C1131050fQi;
import X.C1131080fQl;
import X.C1131220fQz;
import X.InterfaceC1126030fIc;
import X.InterfaceC1128650fMq;
import X.InterfaceC1128660fMr;
import X.InterfaceC1130900fQT;
import X.InterfaceC1131130fQq;
import Y.ACListenerS62S0100000_25;
import Y.AConsumerS112S0100000_25;
import android.R;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant.config.FloatStaySide;
import com.ss.android.ugc.pendant.config.PendantState;
import com.ss.android.ugc.pendant.config.PendantType;
import com.ss.android.ugc.pendant_base.pipeline.DefaultAnimationPipeline;
import com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS248S0300000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class ShoppingPendantManager implements Observer, ByteXGenericLifecycleObserver {
    public static final String j = ShoppingPendantManager.class.getSimpleName();
    public static volatile ShoppingPendantManager k;
    public boolean a;
    public WeakReference<Activity> c;
    public InterfaceC1131130fQq d;
    public IPendant g;
    public C1131220fQz i;
    public long b = System.currentTimeMillis();
    public int e = 60;
    public int f = 60;
    public final MutableLiveData<C1131030fQg> h = new MutableLiveData<>();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws JSONException {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        IPendant iPendant = this.g;
        if (iPendant != null) {
            iPendant.stopPendantCount();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        IPendant iPendant = this.g;
        if (iPendant != null) {
            iPendant.startPendantCount();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() throws JSONException {
        ComponentCallbacks2 componentCallbacks2;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", System.currentTimeMillis() - this.b);
        LIZIZ("page_stay_duration", jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("duration", 0L);
        LIZIZ("live_stay_duration", jSONObject2);
        this.h.removeObserver(this);
        IPendant iPendant = this.g;
        if (iPendant != null) {
            iPendant.release();
        }
        this.g = null;
        WeakReference<Activity> weakReference = this.c;
        if (weakReference != null) {
            componentCallbacks2 = (Activity) weakReference.get();
        } else {
            componentCallbacks2 = null;
        }
        if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        if (k != null) {
            synchronized (Reflection.getOrCreateKotlinClass(ShoppingPendantManager.class)) {
                k = null;
            }
        }
    }

    public final void LIZ(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getShoppingPendantInfo activity=");
        sb.append(activity);
        C1131050fQi.LIZIZ(StringBuilderCache.release(sb));
        ShoppingPendantApi.LIZ(null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(this, activity, 41), 103), new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(activity, this, 42), 103));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Activity activity;
        BasePendantPresenter basePendantPresenter;
        IPendant iPendant;
        C1131030fQg c1131030fQg = (C1131030fQg) obj;
        WeakReference<Activity> weakReference = this.c;
        if (weakReference != null && (activity = weakReference.get()) != null && c1131030fQg != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updatePendant: activity=");
            sb.append(activity);
            sb.append(" pendantData=");
            String json = GsonProtectorUtils.toJson(new Gson(), c1131030fQg);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            sb.append(json);
            C1131050fQi.LIZIZ(StringBuilderCache.release(sb));
            C1130920fQV c1130920fQV = PendantState.Companion;
            int iLJII = c1131030fQg.LJII();
            c1130920fQV.getClass();
            boolean z = false;
            for (PendantState pendantState : PendantState.values()) {
                if (pendantState.ordinal() == iLJII) {
                    PendantState pendantState2 = PendantState.UNKNOWN;
                    if (pendantState == pendantState2) {
                        IPendant iPendant2 = this.g;
                        if (iPendant2 != null) {
                            iPendant2.updatePendantState(pendantState2, true);
                            return;
                        }
                        return;
                    }
                    if (Intrinsics.areEqual(c1131030fQg.LJIILIIL, "init")) {
                        if (this.g == null) {
                            C1130850fQO c1130850fQO = new C1130850fQO(null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0, 524287);
                            c1130850fQO.LIZLLL = true;
                            PendantType pendantType = PendantType.COUNT_DOWN;
                            Intrinsics.checkNotNullParameter(pendantType, "<set-?>");
                            c1130850fQO.LIZ = pendantType;
                            c1130850fQO.LIZJ = this.e;
                            FloatStaySide floatStaySide = FloatStaySide.SideAuto;
                            Intrinsics.checkNotNullParameter(floatStaySide, "<set-?>");
                            c1130850fQO.LJ = floatStaySide;
                            c1130850fQO.LJFF = UIUtils.getScreenWidth(activity) - UIUtils.dip2Px(activity, 104.0f);
                            c1130850fQO.LJI = UIUtils.getScreenHeight(activity) - UIUtils.dip2Px(activity, 192.0f);
                            c1130850fQO.LJII = UIUtils.dip2Px(activity, 12.0f);
                            c1130850fQO.LJIIIIZZ = UIUtils.dip2Px(activity, 12.0f);
                            c1130850fQO.LJIIIZ = UIUtils.dip2Px(activity, 22.0f);
                            c1130850fQO.LJIIJ = UIUtils.dip2Px(activity, 22.0f);
                            c1130850fQO.LJIILL = new ACListenerS62S0100000_25(this, 27);
                            C1129430fO6 c1129430fO6 = new C1129430fO6(c1130850fQO, new C1130820fQL(), new C1131020fQf(this, activity), new C1129770fOe(), new DefaultAnimationPipeline());
                            String TAG = j;
                            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                            this.g = c1129430fO6.LIZ(TAG);
                            ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
                            IPendant iPendant3 = this.g;
                            if (iPendant3 != null) {
                                Intrinsics.checkNotNull(viewGroup);
                                iPendant3.createView(viewGroup, null);
                            }
                            final C1131220fQz c1131220fQz = this.i;
                            if (c1131220fQz != null) {
                                TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.0fQk
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c1131220fQz.LIZIZ();
                                    }
                                }, 500L);
                            }
                        }
                        z = true;
                    } else {
                        C1131080fQl c1131080fQlLIZ = c1131030fQg.LIZ();
                        if (c1131080fQlLIZ != null && c1131080fQlLIZ.LIZ()) {
                            IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                            if (iGoldBoosterServiceLIZ != null) {
                                JsonObject jsonObject = (JsonObject) GsonProtectorUtils.parse(new JsonParser(), c1131030fQg.LJIIL);
                                if (jsonObject != null) {
                                    jsonObject.addProperty(Scene.SCENE_SERVICE, "shopping_gold_excitation_ad");
                                } else {
                                    jsonObject = null;
                                }
                                iGoldBoosterServiceLIZ.showLynxPopupWithShowOnSuccess(activity, String.valueOf(jsonObject), true, new ALambdaS248S0300000_25(this, activity, c1131030fQg, 13));
                            }
                        } else {
                            LIZJ(activity, c1131030fQg);
                        }
                        IPendant iPendant4 = this.g;
                        if (iPendant4 != null) {
                            String strLJIIIZ = c1131030fQg.LJIIIZ();
                            if (strLJIIIZ == null) {
                                strLJIIIZ = "";
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("playPendantReceiveRewardAnim activity=");
                            sb2.append(activity);
                            sb2.append(" centerText=");
                            sb2.append(strLJIIIZ);
                            C1131050fQi.LIZIZ(StringBuilderCache.release(sb2));
                            if ((iPendant4 instanceof BasePendantPresenter) && (basePendantPresenter = (BasePendantPresenter) iPendant4) != null) {
                                InterfaceC1128650fMq interfaceC1128650fMq = basePendantPresenter.b().LJ;
                                String string = activity.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1182da);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                C1129790fOg c1129790fOg = new C1129790fOg(true, false, string, strLJIIIZ, null, -1, 77);
                                InterfaceC1130900fQT topView = basePendantPresenter.getTopView();
                                Intrinsics.checkNotNull(topView, "null cannot be cast to non-null type com.ss.android.ugc.pendant.view.ICountTimeView");
                                interfaceC1128650fMq.LJIJI(c1129790fOg, (InterfaceC1128660fMr) topView, null);
                            }
                        }
                    }
                    int i = C1130880fQR.LIZ[pendantState.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3 || (iPendant = this.g) == null) {
                                return;
                            }
                            iPendant.updatePendantState(pendantState, z);
                            return;
                        }
                        IPendant iPendant5 = this.g;
                        if (iPendant5 != null) {
                            iPendant5.updateCoolDownTimeStamp(c1131030fQg.LJ());
                        }
                        IPendant iPendant6 = this.g;
                        if (iPendant6 == null) {
                            return;
                        }
                        iPendant6.updatePendantState(pendantState, z);
                        return;
                    }
                    if (c1131030fQg.LJIIIIZZ() > 0 && c1131030fQg.LJIIIIZZ() != this.e) {
                        int iLJIIIIZZ = c1131030fQg.LJIIIIZZ();
                        this.e = iLJIIIIZZ;
                        this.f = iLJIIIIZZ;
                        IPendant iPendant7 = this.g;
                        if (iPendant7 != null) {
                            iPendant7.updateTotalCount(TimeUnit.SECONDS.toMillis(iLJIIIIZZ));
                        }
                    }
                    IPendant iPendant8 = this.g;
                    if (iPendant8 != null) {
                        iPendant8.updatePendantState(pendantState, z);
                    }
                    IPendant iPendant9 = this.g;
                    if (iPendant9 == null) {
                        return;
                    }
                    iPendant9.startPendantCount();
                    return;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
    }

    public static void LIZIZ(String str, JSONObject jSONObject) {
        C1131050fQi.LIZIZ("sendLog: " + str + ' ' + jSONObject);
        jSONObject.put(Scene.SCENE_SERVICE, "SHOPPING_DY_LITE");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.rewarded_ad.pendant.ShoppingPendantManager", "com.ss.android.ugc.aweme.rewarded_ad.pendant.ShoppingPendantManager", "sendLog", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    public static void LIZJ(Activity activity, C1131030fQg c1131030fQg) {
        InterfaceC1126030fIc toastService;
        C1126060fIf c1126060fIfLIZ;
        String strLJFF = c1131030fQg.LJFF();
        if (strLJFF != null && strLJFF.length() > 0) {
            if (c1131030fQg.LIZLLL() > 0) {
                int iLIZIZ = c1131030fQg.LIZIZ();
                int iLIZLLL = c1131030fQg.LIZLLL();
                String strLJFF2 = c1131030fQg.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showNewMediumRewardToast: goldNum=");
                sb.append(iLIZIZ);
                sb.append(", expNum=");
                sb.append(iLIZLLL);
                sb.append(", msg=");
                sb.append(strLJFF2);
                C1131050fQi.LIZIZ(StringBuilderCache.release(sb));
                IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                if (iGoldBoosterServiceLIZ != null && (toastService = iGoldBoosterServiceLIZ.getToastService()) != null && (c1126060fIfLIZ = toastService.LIZ()) != null) {
                    if (strLJFF2 == null) {
                        strLJFF2 = "";
                    }
                    c1126060fIfLIZ.LIZ(iLIZIZ, iLIZLLL, strLJFF2);
                    return;
                }
                return;
            }
            String strLJFF3 = c1131030fQg.LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showGoldToast: activity=");
            sb2.append(activity);
            sb2.append(" msg=");
            sb2.append(strLJFF3);
            C1131050fQi.LIZIZ(StringBuilderCache.release(sb2));
            GoldBoosterDowngradeImpl.LIZ().showGoldToast(activity, strLJFF3);
        }
    }
}
