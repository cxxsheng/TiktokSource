package com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel;

import X.AbstractC2325091Ft2;
import X.C02H1;
import X.C0DZ4;
import X.C1018970cVw;
import X.C1020000cXb;
import X.C1366520lYV;
import X.C1B7M;
import X.C20665315my;
import X.C21284318Ba;
import X.C21324518Qm;
import X.C2301701EwP;
import X.C2324221Frd;
import X.C2324781FsX;
import X.C2324911Fsk;
import X.C2324921Fsl;
import X.C2325021Fsv;
import X.C2325081Ft1;
import X.C2325111Ft4;
import X.C2325231FtG;
import X.C2325511Fti;
import X.C2325971FuS;
import X.C2376871HuM;
import X.C678490Qce;
import X.C965800b8B;
import X.InterfaceC2325031Fsw;
import X.InterfaceC2325711Fu2;
import Y.AConsumerS131S0100000_44;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.net.ICartNetAPI;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.net.configdata.GetDataOpType;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomTrackEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.ExtRequestInfo;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import com.ss.android.ugc.aweme.commerce.sdk.async.DisposableScope;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS267S0300000_44;
import kotlin.jvm.internal.ALambdaS42S0500000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class ShoppingGuideViewModel extends QStateViewModel<C2325231FtG> {
    public final /* synthetic */ DisposableScope e;
    public final Keva f;
    public final InterfaceC2325711Fu2 g;
    public final MutableLiveData<Integer> h;
    public InterfaceC2325031Fsw i;

    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.e.LIZ(disposable);
        return disposable;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ((CompositeDisposable) this.e.LIZ.getValue()).clear();
    }

    public final void bl1() {
        Observable<C21284318Ba> observableObserveOn;
        Disposable disposableSubscribe;
        ICartNetAPI.LIZ.getClass();
        ICartNetAPI value = ICartNetAPI.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Observable<C21284318Ba> observableSubscribeOn = value.getCartNum().subscribeOn(Schedulers.io());
        if (observableSubscribeOn != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 56), 22), new AConsumerS131S0100000_44((Function1) AFLambdaS397S0000000_39.get$arr$(198), 22))) != null) {
            Intrinsics.checkNotNullParameter(this, "disposableScope");
            add(disposableSubscribe);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C2324221Frd, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, ShoppingGuideViewModel.class, "observeAction", "observeAction(Lcom/ss/android/ugc/aweme/commerce/sdk/assistant/viewmodel/ShoppingGuideEvent$ActionEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2324221Frd c2324221Frd) {
            invoke2(c2324221Frd);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C2324221Frd p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ShoppingGuideViewModel shoppingGuideViewModel = (ShoppingGuideViewModel) this.receiver;
            shoppingGuideViewModel.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observeAction type: ");
            sb.append(p0.LIZ);
            sb.append(" params: ");
            sb.append(p0.LIZJ);
            sb.append(" data:");
            sb.append(p0.LIZIZ);
            C2324781FsX.LIZ("ShoppingGuideAction", StringBuilderCache.release(sb));
            shoppingGuideViewModel.cl1(p0.LIZ, p0.LIZIZ, p0.LIZJ, p0.LIZLLL);
        }
    }

    public ShoppingGuideViewModel(Keva keva, InterfaceC2325711Fu2 interfaceC2325711Fu2) {
        super(new C2325231FtG(0));
        this.e = new DisposableScope();
        this.f = keva;
        this.g = interfaceC2325711Fu2;
        C1B7M.LIZ(this, Reflection.getOrCreateKotlinClass(C2324221Frd.class), Dispatchers.getMain(), new AnonymousClass1(this));
        this.h = new MutableLiveData<>();
    }

    public final void el1(Context context, String sessionId) throws JSONException {
        Object objCreateFailure;
        Observable<C965800b8B> observableSubscribeOn;
        Observable<C965800b8B> observableObserveOn;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        String strLIZJ = C2325021Fsv.LIZJ(this);
        String strLJFF = C2325021Fsv.LJFF(this);
        String strLIZIZ = C2325021Fsv.LIZIZ(this);
        if (this.f != null) {
            try {
                Gson gsonLIZIZ = DataUtil.LIZIZ();
                Keva keva = this.f;
                Intrinsics.checkNotNullParameter(keva, "keva");
                String string = keva.getString("commerce_key_llm_homepage_static_data", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                objCreateFailure = (C965800b8B) gsonLIZIZ.fromJson(string, C965800b8B.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ass1.vie1.sho24", "infoca", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            C965800b8B c965800b8B = (C965800b8B) objCreateFailure;
            if (c965800b8B != null) {
                dl1(context, c965800b8B);
            }
        }
        C2325971FuS.LJFF(C2325021Fsv.LIZLLL(this), "request_static_start");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C2325511Fti c2325511Fti = new C2325511Fti();
        c2325511Fti.LJ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("session_id", sessionId);
        jSONObject.put("page_name", C2325021Fsv.LJ(this));
        jSONObject.put("api_name", "static");
        c2325511Fti.LIZJ(jSONObject);
        InterfaceC2325711Fu2 interfaceC2325711Fu2 = this.g;
        if (interfaceC2325711Fu2 != null) {
            Observable<C965800b8B> staticData = interfaceC2325711Fu2.getStaticData(new C21324518Qm(GetDataOpType.HOME.getValue(), sessionId, strLIZJ, null, new ExtRequestInfo(strLJFF, strLIZIZ)));
            if (staticData != null && (observableSubscribeOn = staticData.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS42S0500000_44(intRef, (Ref.IntRef) objectRef, (Ref.ObjectRef<String>) c2325511Fti, (C2325511Fti) this, (ShoppingGuideViewModel) context, (Context) 0), 22), new AConsumerS131S0100000_44((Function1) new ALambdaS267S0300000_44(intRef, (Ref.IntRef) objectRef, (Ref.ObjectRef<String>) c2325511Fti, (C2325511Fti) 9), 22))) != null) {
                add(disposableSubscribe);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, X.1AAE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dl1(android.content.Context r18, X.C965800b8B r19) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel.dl1(android.content.Context, X.0b8B):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void cl1(String str, C2301701EwP c2301701EwP, Map<String, ? extends Object> map, View view) {
        Object obj;
        List<Object> list;
        String strLJIILL;
        Map<String, ? extends Object> mapLIZ;
        Object obj2;
        List<Object> list2;
        Object objCreateFailure;
        Object obj3;
        String strLJIILL2;
        Map<String, Object> mapEmptyMap;
        int iLJFF;
        Object obj4;
        String strLJIILL3;
        Map<String, Object> mapEmptyMap2;
        C2324911Fsk c2324911Fsk;
        C2324921Fsl c2324921Fsl;
        String strLJIILL4;
        Map<String, Object> mapEmptyMap3;
        int iLJFF2;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        String strLJIILL5;
        Map<String, Object> map2;
        Object obj9;
        String string;
        boolean z = true;
        String strLJIILL6 = null;
        switch (str.hashCode()) {
            case -1812683614:
                if (str.equals("clear_history")) {
                    C1B7M.LIZJ(this, C2325111Ft4.LIZ);
                    break;
                }
                break;
            case -907987547:
                if (str.equals("scheme") && map != null && (obj8 = map.get("scheme")) != null && (strLJIILL5 = C0DZ4.LJIILL(obj8)) != null) {
                    C02H1 c02h1 = new C02H1(strLJIILL5);
                    if (c2301701EwP != null && (map2 = c2301701EwP.LJIIIZ) != null && (obj9 = map2.get("event_data")) != null && (string = obj9.toString()) != null) {
                        ((ArrayList) c02h1.LIZIZ).add(new C2376871HuM("event_data", string));
                    }
                    SmartRouter.buildRoute(view.getContext(), c02h1.LIZ()).open();
                    break;
                }
                break;
            case 100358090:
                if (str.equals("input")) {
                    if (map == null || (obj7 = map.get(MiPushMessage.KEY_CONTENT)) == null || (strLJIILL4 = C0DZ4.LJIILL(obj7)) == null) {
                        strLJIILL4 = "";
                    }
                    if (map == null || (obj6 = map.get("biz_extra")) == null || (mapEmptyMap3 = C1020000cXb.LIZ(obj6)) == null) {
                        mapEmptyMap3 = MapsKt__MapsKt.emptyMap();
                    }
                    if (map != null && (obj5 = map.get("keyboard_active")) != null) {
                        iLJFF2 = C0DZ4.LJFF(obj5, 0);
                    } else {
                        iLJFF2 = 0;
                    }
                    if (iLJFF2 != 1) {
                        z = false;
                    }
                    C1B7M.LIZJ(this, new C678490Qce(strLJIILL4, mapEmptyMap3, z));
                    break;
                }
                break;
            case 110621003:
                if (str.equals("track") && map != null && (obj4 = map.get("event_name")) != null && (strLJIILL3 = C0DZ4.LJIILL(obj4)) != null) {
                    Object obj10 = map.get("params");
                    if (obj10 == null || (mapEmptyMap2 = C1020000cXb.LIZ(obj10)) == null) {
                        mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                    }
                    if (c2301701EwP != null && (c2324921Fsl = c2301701EwP.LJFF) != null) {
                        c2324911Fsk = c2324921Fsl.LIZ;
                    } else {
                        c2324911Fsk = null;
                    }
                    EcomTrackEvent ecomTrackEvent = new EcomTrackEvent(strLJIILL3, mapEmptyMap2, c2324911Fsk);
                    view.getContext();
                    ecomTrackEvent.LIZJ(this, null, null);
                    break;
                }
                break;
            case 825853265:
                if (str.equals("send_query") && map != null && (obj3 = map.get("query")) != null && (strLJIILL2 = C0DZ4.LJIILL(obj3)) != null) {
                    Object obj11 = map.get("biz_extra");
                    if (obj11 == null || (mapEmptyMap = C1020000cXb.LIZ(obj11)) == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    Object obj12 = map.get("query_type");
                    if (obj12 != null) {
                        strLJIILL6 = C0DZ4.LJIILL(obj12);
                    }
                    Object obj13 = map.get("interrupt");
                    if (obj13 != null) {
                        iLJFF = C0DZ4.LJFF(obj13, 0);
                    } else {
                        iLJFF = 0;
                    }
                    if (iLJFF != 1) {
                        z = false;
                    }
                    C1B7M.LIZJ(this, new C2325081Ft1(strLJIILL2, strLJIILL6, mapEmptyMap, z));
                    break;
                }
                break;
            case 1047499619:
                if (str.equals("show_popover") && map != null && (obj2 = map.get("popover_list")) != null) {
                    if (obj2 instanceof String) {
                        JSONArray jSONArrayLIZ = C20665315my.LIZ((String) obj2);
                        if (jSONArrayLIZ != null) {
                            list2 = BtmExtKt.toList(jSONArrayLIZ);
                        }
                    } else if (obj2 instanceof List) {
                        list2 = (List) obj2;
                    }
                    if (list2 != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            try {
                                objCreateFailure = (C1018970cVw) DataUtil.LIZIZ().fromJson(DataUtil.LIZIZ().toJson(it.next()), C1018970cVw.class);
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ass1.vie1.sho24", "hact", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                                arrayList.add(objCreateFailure);
                            }
                        }
                        C1B7M.LIZJ(this, new C1366520lYV(view, arrayList));
                        break;
                    }
                }
                break;
            case 1240347383:
                if (str.equals("new_session")) {
                    C1B7M.LIZJ(this, new AbstractC2325091Ft2() { // from class: X.1Ft3
                    });
                    break;
                }
                break;
            case 1839650614:
                if (str.equals("action_group") && map != null && (obj = map.get("actions")) != null) {
                    if (obj instanceof String) {
                        JSONArray jSONArrayLIZ2 = C20665315my.LIZ((String) obj);
                        if (jSONArrayLIZ2 != null) {
                            list = BtmExtKt.toList(jSONArrayLIZ2);
                        }
                    } else if (obj instanceof List) {
                        list = (List) obj;
                    }
                    if (list != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj14 : list) {
                            if (obj14 instanceof Map) {
                                arrayList2.add(obj14);
                            }
                        }
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            Map map3 = (Map) it2.next();
                            Object obj15 = map3.get("action_type");
                            if (obj15 != null && (strLJIILL = C0DZ4.LJIILL(obj15)) != null) {
                                Object obj16 = map3.get("action_params");
                                if (obj16 != null) {
                                    mapLIZ = C1020000cXb.LIZ(obj16);
                                } else {
                                    mapLIZ = null;
                                }
                                cl1(strLJIILL, c2301701EwP, mapLIZ, view);
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
