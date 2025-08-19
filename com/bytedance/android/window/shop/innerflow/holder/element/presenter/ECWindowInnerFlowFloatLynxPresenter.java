package com.bytedance.android.window.shop.innerflow.holder.element.presenter;

import X.C0NZK;
import X.C0NZP;
import X.C0NZQ;
import X.C610860Nqr;
import X.C619770OCm;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.view.MotionEvent;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.innerflow.ECWindowInnerFlowViewModel;
import com.bytedance.android.window.shop.innerflow.holder.element.presenter.ECWindowInnerFlowFloatLynxPresenter;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowInnerFlowFloatLynxPresenter extends QPresenter {
    public final List<String> a = new ArrayList();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 763));
    public final C0NZK c = new IECJsEventSubscriber() { // from class: X.0NZK
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            String strOptString;
            String strOptString2;
            String strOptString3;
            String strOptString4;
            Intrinsics.checkNotNullParameter(params, "params");
            if (!((ArrayList) this.LIZ.a).contains(params.optString("tag"))) {
                JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(params.optString("module"));
                List<String> list = this.LIZ.a;
                String strOptString5 = params.optString("tag");
                Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                ((ArrayList) list).add(strOptString5);
                Context context = this.LIZ.getQContext().context();
                Fragment fragment = this.LIZ.getQContext().getFragment();
                if (jSONObjectOrNull != null) {
                    strOptString = jSONObjectOrNull.optString("data");
                } else {
                    strOptString = null;
                }
                JSONObject jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull(strOptString);
                if (jSONObjectOrNull != null) {
                    strOptString2 = jSONObjectOrNull.optString("name");
                } else {
                    strOptString2 = null;
                }
                C0NZ9 c0nz9 = new C0NZ9(jSONObjectOrNull, this.LIZ, context, fragment, jSONObjectOrNull2, strOptString2) { // from class: X.0NZJ
                    public final /* synthetic */ JSONObject i;
                    public final /* synthetic */ ECWindowInnerFlowFloatLynxPresenter j;

                    @Override // X.C0NZF
                    public final void LIZ(JSONObject params2) {
                        Intrinsics.checkNotNullParameter(params2, "params");
                    }

                    @Override // X.C0NZ9, androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        super.onStateChanged(lifecycleOwner, event);
                    }

                    @Override // X.C0NZF
                    public final void LIZIZ(JSONObject params2) {
                        String strOptString6;
                        Intrinsics.checkNotNullParameter(params2, "params");
                        JSONObject jSONObject = this.i;
                        if (jSONObject != null) {
                            strOptString6 = jSONObject.optString("name");
                        } else {
                            strOptString6 = null;
                        }
                        C0NZB.LIZ(strOptString6);
                        ((ArrayList) this.j.a).remove(params2.optString("tag"));
                    }

                    @Override // X.C0NZ9, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.inn5.hol.el.pre.ECWindowInnerFlowFloatLynxPresenter$jsShowFollowToastEventSubscriber$1$onReceiveJsEvent$1", "com_bytedance_android_window_shop_innerflow_holder_element_presenter_ECWindowInnerFlowFloatLynxPresenter$jsShowFollowToastEventSubscriber$1$onReceiveJsEvent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    {
                        DialogFragment dialogFragment;
                        if (fragment instanceof DialogFragment) {
                            dialogFragment = (DialogFragment) fragment;
                        } else {
                            dialogFragment = null;
                        }
                    }
                };
                if (jSONObjectOrNull != null) {
                    strOptString3 = jSONObjectOrNull.optString("module_url");
                } else {
                    strOptString3 = null;
                }
                Pair[] pairArr = new Pair[2];
                if (jSONObjectOrNull != null) {
                    strOptString4 = jSONObjectOrNull.optString("data");
                } else {
                    strOptString4 = null;
                }
                pairArr[0] = TuplesKt.to("data", strOptString4);
                pairArr[1] = TuplesKt.to("metaInfo", this.LIZ.U());
                c0nz9.LIZJ(strOptString3, MapsKt__MapsKt.mapOf(pairArr), null);
            }
        }
    };
    public final C0NZQ d = new IECJsEventSubscriber() { // from class: X.0NZQ
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            EventBusWrapper.post(new C405630Foc(params.optInt("follow_status")));
        }
    };

    public final ECWindowInnerFlowViewModel V() {
        return (ECWindowInnerFlowViewModel) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.store.create_float_lynx_container", this.c);
        ECLiveHybridUtil.unregisterJsEventSubscriber("ecom.shop.follow_status_update", this.d);
    }

    public final Map<String, Object> U() {
        C0NZP c0nzp = V().a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ECWindowInnerFlowViewModel eCWindowInnerFlowViewModelV = V();
        String[] strArr = {"author_id", "sec_author_id", "entrance_location", "enter_from", "shop_name", "is_preview", "follow_status", "search_params", "store_source_page", "store_source_method", "store_group_type", "shop_id", "sec_shop_id", "token", "pass_through_api"};
        eCWindowInnerFlowViewModelV.getClass();
        ArrayList arrayList = new ArrayList(15);
        for (int i = 0; i < 15; i++) {
            String key = strArr[i];
            C0NZP c0nzp2 = eCWindowInnerFlowViewModelV.a;
            c0nzp2.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            String str = c0nzp2.LIZ.get(key);
            if (str == null) {
                str = "";
            }
            arrayList.add(TuplesKt.to(key, str));
        }
        MapsKt.toMap(arrayList, linkedHashMap);
        linkedHashMap.put("inner_flow_type", String.valueOf(V().a.LIZJ));
        linkedHashMap.put("store_type", "window");
        c0nzp.getClass();
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(c0nzp.LIZ.get("pass_through_hybrid"));
        if (jSONObjectOrNull == null) {
            jSONObjectOrNull = new JSONObject();
        }
        linkedHashMap.put("pass_through_hybrid", jSONObjectOrNull);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        V().d.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 345));
    }

    public final Map T(int i, String str, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C619770OCm c619770OCm = (C619770OCm) obj;
            if (Intrinsics.areEqual(c619770OCm.LIZLLL, str) && c619770OCm.LJ == i) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            linkedHashMap.put(((C619770OCm) next).LIZLLL, next);
        }
        return linkedHashMap;
    }

    public final void W(C619770OCm c619770OCm, String str, String str2, int i, String str3) {
        if (c619770OCm != null) {
            c619770OCm.LJI++;
            SchedulerUtilKt.io2main(C610860Nqr.LIZJ(c619770OCm)).subscribe();
        } else {
            SchedulerUtilKt.io2main(C610860Nqr.LIZ(new C619770OCm(i, str, ECUserService.INSTANCE.getCurrentSecUserId(), 0L, str2, str3, 1))).subscribe();
        }
    }
}
