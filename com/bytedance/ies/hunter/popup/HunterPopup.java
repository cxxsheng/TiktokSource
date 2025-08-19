package com.bytedance.ies.hunter.popup;

import X.C1561890qdc;
import X.C1561920qdf;
import X.C1683010tmy;
import X.C1802810wuC;
import X.C1AVL;
import X.C2272111Dpm;
import X.C2322641Fp5;
import X.C2322871FpS;
import X.C2322911FpW;
import X.C543870LEo;
import X.C786480UmR;
import X.InterfaceC1534830pvy;
import Y.ARunnableS12S0200100_50;
import Y.ARunnableS175S0200000_44;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.service.base.IBulletPopupFragment;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.ability.IHunterLifecycle;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.HunterUri;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.AFLambdaS480S0000000_19;
import kotlin.jvm.internal.ALambdaS114S0110000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class HunterPopup implements JsEventSubscriber {
    public static final Companion Companion = new Companion();
    public HunterContext a;
    public BottomSheetBehavior.BottomSheetCallback b;
    public WeakReference<View> c;
    public List<? extends IHunterAbility> d;
    public final HunterPopup$lifeCycle$1 e = new C543870LEo() { // from class: com.bytedance.ies.hunter.popup.HunterPopup$lifeCycle$1
        @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
        public final void onLoadSuccess(IBulletUIComponent component) {
            Intrinsics.checkNotNullParameter(component, "component");
            HunterPopup hunterPopup = this.a;
            List<? extends IHunterAbility> list = hunterPopup.d;
            if (list != null) {
                if (hunterPopup.a == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                }
                C2272111Dpm.LIZ(list, AFLambdaS410S0000000_50.get$arr$(41));
            }
        }

        @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
        public final void onOpen(IBulletUIComponent component) {
            String strContainerID;
            AbsPopupFragment absPopupFragment;
            View popupContainerView;
            IBulletPopupFragment iBulletPopupFragment;
            Intrinsics.checkNotNullParameter(component, "component");
            HunterContext hunterContext = this.a.a;
            if (hunterContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                hunterContext = null;
            }
            if (!(component instanceof IBulletPopupFragment) || (iBulletPopupFragment = (IBulletPopupFragment) component) == null || (strContainerID = iBulletPopupFragment.containerID()) == null) {
                strContainerID = "";
            }
            hunterContext.LJIIJ = strContainerID;
            if ((component instanceof AbsPopupFragment) && (absPopupFragment = (AbsPopupFragment) component) != null && (popupContainerView = absPopupFragment.getPopupContainerView()) != null) {
                this.a.c = new WeakReference<>(popupContainerView);
            }
        }

        @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
        public final void onClose(IBulletUIComponent component) {
            View view;
            Intrinsics.checkNotNullParameter(component, "component");
            HunterPopup hunterPopup = this.a;
            List<? extends IHunterAbility> list = hunterPopup.d;
            if (list != null) {
                if (hunterPopup.a == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                }
                C2272111Dpm.LIZ(list, AFLambdaS410S0000000_50.get$arr$(40));
            }
            WeakReference<View> weakReference = this.a.c;
            if (weakReference != null && (view = weakReference.get()) != null) {
                HunterPopup hunterPopup2 = this.a;
                BottomSheetBehavior.BottomSheetCallback bottomSheetCallback = hunterPopup2.b;
                if (bottomSheetCallback != null) {
                    bottomSheetCallback.onStateChanged(view, 5);
                }
                BottomSheetBehavior.BottomSheetCallback bottomSheetCallback2 = hunterPopup2.b;
                if (bottomSheetCallback2 != null) {
                    bottomSheetCallback2.onBottomSheetDismissed();
                }
            }
            EventCenter.unregisterJsEventSubscriber("hunterPopupStateChange", this.a);
        }

        @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
        public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            HunterPopup hunterPopup = this.a;
            List<? extends IHunterAbility> list = hunterPopup.d;
            if (list != null) {
                if (hunterPopup.a == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                }
                C2272111Dpm.LIZ(list, new ALambdaS934S0100000_50(throwable, 84));
            }
        }
    };

    public final void LIZIZ() {
        String str;
        String strRelease;
        JSONObject jSONObject;
        Uri uriLJFF;
        String strLIZJ;
        HunterProcessParams hunterProcessParams = new HunterProcessParams();
        LIZ(new ALambdaS934S0100000_50(hunterProcessParams, 85));
        LIZ(new ALambdaS934S0100000_50(this, 86));
        HunterContext hunterContext = this.a;
        Map<String, ? extends Object> map = null;
        if (hunterContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
            hunterContext = null;
        }
        C2322911FpW c2322911FpW = hunterContext.LIZJ;
        if (c2322911FpW != null) {
            str = c2322911FpW.LIZJ;
        } else {
            str = null;
        }
        String str2 = "";
        if (str == null) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{\"__serverData\": ");
            sb.append(c2322911FpW.LIZJ);
            sb.append('}');
            strRelease = StringBuilderCache.release(sb);
        }
        HunterContext hunterContext2 = this.a;
        if (hunterContext2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
            hunterContext2 = null;
        }
        IHunterUri iHunterUri = hunterContext2.LJIIL;
        if (iHunterUri != null && (strLIZJ = iHunterUri.LIZJ("initial_data")) != null) {
            str2 = strLIZJ;
        }
        LynxInitDataWrapper lynxInitDataWrapperFromString = LynxInitDataWrapper.Companion.fromString(strRelease);
        HunterUtilsKt.LIZLLL(lynxInitDataWrapperFromString, str2, AFLambdaS480S0000000_19.get$arr$(3));
        if (c2322911FpW != null) {
            try {
                JSONObject jSONObject2 = c2322911FpW.LIZ;
                if (jSONObject2 != null) {
                    HunterContext hunterContext3 = this.a;
                    if (hunterContext3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                        hunterContext3 = null;
                    }
                    C2322871FpS c2322871FpS = hunterContext3.LJFF;
                    if (c2322871FpS != null) {
                        jSONObject = c2322871FpS.LIZ;
                    } else {
                        jSONObject = null;
                    }
                    jSONObject2.put("container_perf", jSONObject);
                    lynxInitDataWrapperFromString.put("__clientData", jSONObject2);
                }
                JSONObject jSONObject3 = c2322911FpW.LIZIZ;
                if (jSONObject3 != null) {
                    lynxInitDataWrapperFromString.put("__storageData", jSONObject3);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.hu.po.hun12", "losc", "java/lang/Throwable", ProfileManager.VERSION);
                th.getMessage();
            }
        }
        Bundle bundle = new Bundle();
        LIZ(new ALambdaS934S0100000_50(lynxInitDataWrapperFromString, 87));
        LIZ(new ALambdaS934S0100000_50(bundle, 88));
        LIZ(new ALambdaS934S0100000_50(hunterProcessParams, 89));
        final HunterLoadParams hunterLoadParams = new HunterLoadParams();
        LIZ(new ALambdaS934S0100000_50(hunterLoadParams, 90));
        HunterContext hunterContext4 = this.a;
        if (hunterContext4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
            hunterContext4 = null;
        }
        for (Context baseContext = hunterContext4.LIZ; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof Activity) {
                BulletSdk bulletSdk = BulletSdk.INSTANCE;
                HunterContext hunterContext5 = this.a;
                if (hunterContext5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                    hunterContext5 = null;
                }
                IHunterUri iHunterUri2 = hunterContext5.LJIIL;
                if (iHunterUri2 == null || (uriLJFF = iHunterUri2.getUri()) == null) {
                    HunterContext hunterContext6 = this.a;
                    if (hunterContext6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                        hunterContext6 = null;
                    }
                    uriLJFF = hunterContext6.LIZIZ;
                }
                Integer num = 0;
                if (TextUtils.equals(uriLJFF.getHost(), "hunter_popup") && num != null && num.intValue() == 0) {
                    uriLJFF = HunterUtilsKt.LJFF(uriLJFF, "lynxview_popup");
                }
                RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                routerOpenConfig.setBundle(bundle);
                routerOpenConfig.setLynxInitData(lynxInitDataWrapperFromString);
                routerOpenConfig.setUiLifecycleListener(this.e);
                HunterContext hunterContext7 = this.a;
                if (hunterContext7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                    hunterContext7 = null;
                }
                HunterDynamicData hunterDynamicData = hunterContext7.LJIILIIL;
                if (hunterDynamicData != null) {
                    map = hunterDynamicData.LJI;
                }
                routerOpenConfig.setGlobalProps(map);
                routerOpenConfig.setOpenListener(new InterfaceC1534830pvy() { // from class: com.bytedance.ies.hunter.popup.HunterPopup$loadSchema$9$1
                    @Override // X.InterfaceC1534830pvy
                    public final void LIZ(Uri uri) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                    }

                    @Override // X.InterfaceC1534830pvy
                    public final void LIZIZ(Uri uri, Uri convertedUri, boolean z) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(convertedUri, "convertedUri");
                        this.LIZ.LIZ(new ALambdaS114S0110000_50(hunterLoadParams, z, 1));
                    }
                });
                bulletSdk.open(baseContext, uriLJFF, routerOpenConfig, "default_bid");
                return;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                return;
            }
        }
    }

    public final void LIZ(Function1<? super IHunterLifecycle, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        List<? extends IHunterAbility> list = this.d;
        if (list != null) {
            if (this.a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
            }
            C2272111Dpm.LIZ(list, action);
        }
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        String strOptStringOrNull;
        XReadableMap params;
        String strOptStringOrNull2;
        WeakReference<View> weakReference;
        View view;
        String strOptStringOrNull3;
        View view2;
        BottomSheetBehavior.BottomSheetCallback bottomSheetCallback;
        WeakReference<View> weakReference2;
        View view3;
        BottomSheetBehavior.BottomSheetCallback bottomSheetCallback2;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        XReadableMap params2 = jsEvent.getParams();
        if (params2 != null && (strOptStringOrNull = XCollectionsKt.optStringOrNull(params2, "containerID", "")) != null) {
            HunterContext hunterContext = this.a;
            if (hunterContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                hunterContext = null;
            }
            if (TextUtils.equals(strOptStringOrNull, hunterContext.LJIIJ) && (params = jsEvent.getParams()) != null && (strOptStringOrNull2 = XCollectionsKt.optStringOrNull(params, "state", "")) != null) {
                int iHashCode = strOptStringOrNull2.hashCode();
                if (iHashCode != -1383228885) {
                    int i = 3;
                    if (iHashCode != -1364013995) {
                        if (iHashCode == 115029 && strOptStringOrNull2.equals("top") && (weakReference2 = this.c) != null && (view3 = weakReference2.get()) != null && (bottomSheetCallback2 = this.b) != null) {
                            bottomSheetCallback2.onStateChanged(view3, 3);
                            return;
                        }
                        return;
                    }
                    if (!strOptStringOrNull2.equals("center")) {
                        return;
                    }
                    XReadableMap params3 = jsEvent.getParams();
                    if (params3 == null || (strOptStringOrNull3 = XCollectionsKt.optStringOrNull(params3, "type", "")) == null) {
                        strOptStringOrNull3 = "";
                    }
                    if (strOptStringOrNull3 != LiveAudienceAvatarConfig.DEFAULT) {
                        i = 4;
                    }
                    WeakReference<View> weakReference3 = this.c;
                    if (weakReference3 == null || (view2 = weakReference3.get()) == null || (bottomSheetCallback = this.b) == null) {
                        return;
                    }
                    bottomSheetCallback.onStateChanged(view2, i);
                    return;
                }
                if (!strOptStringOrNull2.equals("bottom") || (weakReference = this.c) == null || (view = weakReference.get()) == null) {
                    return;
                }
                BottomSheetBehavior.BottomSheetCallback bottomSheetCallback3 = this.b;
                if (bottomSheetCallback3 != null) {
                    bottomSheetCallback3.onStateChanged(view, 5);
                }
                BottomSheetBehavior.BottomSheetCallback bottomSheetCallback4 = this.b;
                if (bottomSheetCallback4 == null) {
                    return;
                }
                bottomSheetCallback4.onBottomSheetDismissed();
            }
        }
    }

    public static final class Companion {
        @JvmStatic
        public final void showPopup(Context context, Uri uri, RouteIntent routeIntent, HunterDynamicData hunterDynamicData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            showPopup(context, uri, routeIntent, hunterDynamicData, null);
        }

        @JvmStatic
        public final void showPopup(Context context, Uri uri, RouteIntent routeIntent, HunterDynamicData hunterDynamicData, BottomSheetBehavior.BottomSheetCallback bottomSheetCallback) {
            HunterConfig hunterConfig;
            Integer num;
            JSONObject jSONObject;
            String str;
            Uri uri2;
            ArrayList arrayList;
            List<? extends IHunterAbility> list;
            Intent extra;
            Bundle extras;
            Function0<Unit> function0;
            HunterDynamicData hunterDynamicData2 = hunterDynamicData;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            if (!C1561920qdf.LIZIZ && (function0 = C1561920qdf.LIZ) != null) {
                function0.invoke();
            }
            HunterContext hunterContext = null;
            if (routeIntent != null && (extra = routeIntent.getExtra()) != null && (extras = extra.getExtras()) != null) {
                int i = extras.getInt("sessionId");
                if (hunterDynamicData2 == null) {
                    C1AVL c1avlLIZ = C1683010tmy.LIZ.LIZ(i);
                    if (c1avlLIZ != null) {
                        hunterDynamicData2 = c1avlLIZ.LIZ;
                    } else {
                        hunterDynamicData2 = null;
                    }
                }
                C1AVL c1avlLIZ2 = C1683010tmy.LIZ.LIZ(i);
                if (c1avlLIZ2 != null) {
                    hunterConfig = c1avlLIZ2.LIZIZ;
                } else {
                    hunterConfig = null;
                }
            } else {
                hunterConfig = null;
            }
            HunterPopup hunterPopup = new HunterPopup();
            hunterPopup.b = bottomSheetCallback;
            if (hunterDynamicData2 != null) {
                num = hunterDynamicData2.LJII;
            } else {
                num = null;
            }
            C2322911FpW c2322911FpW = new C2322911FpW(null);
            if (hunterDynamicData2 == null || (jSONObject = hunterDynamicData2.LIZIZ) == null) {
                jSONObject = new JSONObject();
            }
            c2322911FpW.LIZ = jSONObject;
            if (hunterDynamicData2 != null) {
                str = hunterDynamicData2.LIZ;
            } else {
                str = null;
            }
            c2322911FpW.LIZJ = str;
            c2322911FpW.LIZIZ = new JSONObject();
            C2322871FpS c2322871FpS = new C2322871FpS();
            if (hunterConfig == null) {
                hunterConfig = new HunterConfig(null, null, null, null, false, null, null, NitaOptAB.OPEN_ALL);
            }
            hunterConfig.LJII = 2;
            HunterContext hunterContext2 = new HunterContext(context, uri, c2322911FpW, hunterConfig, c2322871FpS, num);
            hunterContext2.LJIIL = new HunterUri(hunterContext2.LIZIZ);
            hunterContext2.LJIILIIL = hunterDynamicData2;
            hunterPopup.a = hunterContext2;
            C2322871FpS c2322871FpS2 = hunterContext2.LJFF;
            if (c2322871FpS2 != null) {
                c2322871FpS2.LJ(null, "timestamp_start_business");
                HunterContext hunterContext3 = hunterPopup.a;
                if (hunterContext3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                    hunterContext3 = null;
                }
                c2322871FpS2.LIZLLL(hunterContext3);
            }
            HunterContext hunterContext4 = hunterPopup.a;
            if (hunterContext4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                hunterContext4 = null;
            }
            HunterContext hunterContext5 = hunterPopup.a;
            if (hunterContext5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                hunterContext5 = null;
            }
            IHunterUri iHunterUri = hunterContext5.LJIIL;
            if (iHunterUri != null) {
                uri2 = iHunterUri.getUri();
            } else {
                uri2 = null;
            }
            String strLIZ = C1561890qdc.LIZ(uri2);
            hunterContext4.getClass();
            Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
            hunterContext4.LJIIIIZZ = strLIZ;
            EventCenter.registerJsEventSubscriber("hunterPopupStateChange", hunterPopup);
            HunterContext hunterContext6 = hunterPopup.a;
            if (hunterContext6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                hunterContext6 = null;
            }
            hunterPopup.d = C2322641Fp5.LIZ(hunterContext6);
            HunterContext hunterContext7 = hunterPopup.a;
            if (hunterContext7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                hunterContext7 = null;
            }
            IHunterUri iHunterUri2 = hunterContext7.LJIIL;
            if (iHunterUri2 != null && (list = hunterPopup.d) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((IHunterAbility) it.next()).processRawSchema(iHunterUri2);
                }
            }
            List<? extends IHunterAbility> list2 = hunterPopup.d;
            if (list2 != null) {
                arrayList = new ArrayList();
                for (Object obj : list2) {
                    IHunterAbility iHunterAbility = (IHunterAbility) obj;
                    HunterContext hunterContext8 = hunterPopup.a;
                    if (hunterContext8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                        hunterContext8 = null;
                    }
                    if (iHunterAbility.matchRules(hunterContext8)) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            C1802810wuC.LIZJ(new ARunnableS175S0200000_44(arrayList, hunterPopup, 3));
            hunterPopup.d = arrayList;
            if (hunterPopup.a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
            }
            C2272111Dpm.LIZ(arrayList, new ALambdaS934S0100000_50(hunterPopup, 83));
            HunterContext hunterContext9 = hunterPopup.a;
            if (hunterContext9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                hunterContext9 = null;
            }
            List<C786480UmR> list3 = hunterContext9.LJIIJJI;
            if (list3 != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = ((ArrayList) list3).iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((C786480UmR) next).LIZIZ.getCount() > 0) {
                        arrayList2.add(next);
                    }
                }
                if (!arrayList2.isEmpty() && !C1561920qdf.LJI.LIZIZ) {
                    Schedulers.io().scheduleDirect(new ARunnableS12S0200100_50(arrayList2, System.currentTimeMillis(), hunterPopup, 2));
                    return;
                }
            }
            HunterContext hunterContext10 = hunterPopup.a;
            if (hunterContext10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
                hunterContext10 = null;
            }
            C2322871FpS c2322871FpS3 = hunterContext10.LJFF;
            if (c2322871FpS3 != null) {
                c2322871FpS3.LJI("load_schema_latch_record", "");
            }
            HunterContext hunterContext11 = hunterPopup.a;
            if (hunterContext11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
            } else {
                hunterContext = hunterContext11;
            }
            C2322871FpS c2322871FpS4 = hunterContext.LJFF;
            if (c2322871FpS4 != null) {
                c2322871FpS4.LJFF(0L);
            }
            hunterPopup.LIZIZ();
        }
    }
}
