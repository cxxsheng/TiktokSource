package com.ss.android.ugc.aweme.discover.commodity;

import X.C0ZJR;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.discover.commodity.SearchGridCommodityFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public /* synthetic */ class SearchGridCommodityFragment$initPresenter$2$2 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public SearchGridCommodityFragment$initPresenter$2$2(Object obj) {
        super(1, obj, SearchGridCommodityFragment.class, "processCardFindSimilarEntrance", "processCardFindSimilarEntrance(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, X.0YSk] */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final JSONObject jSONObject) {
        final String strOptString;
        String strOptString2;
        final String strOptString3;
        final SearchGridCommodityFragment searchGridCommodityFragment = (SearchGridCommodityFragment) this.receiver;
        searchGridCommodityFragment.getClass();
        String strLJJI = null;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("product_id");
            strOptString2 = jSONObject.optString("search_id");
            strOptString3 = jSONObject.optString("search_result_id");
        } else {
            strOptString = null;
            strOptString2 = null;
            strOptString3 = null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (strOptString != null && strOptString.length() != 0 && strOptString2 != null && strOptString2.length() != 0 && strOptString3 != null && strOptString3.length() != 0) {
            C0ZJR c0zjrFX = searchGridCommodityFragment.fX();
            if (c0zjrFX != null) {
                strLJJI = c0zjrFX.LJJI();
            }
            if (Intrinsics.areEqual(strOptString2, strLJJI)) {
                objectRef.element = new ByteXGenericLifecycleObserver() { // from class: X.0YSk
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_RESUME) {
                            onResume();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                    public final void onResume() {
                        View view = searchGridCommodityFragment.getView();
                        if (view != null) {
                            final SearchGridCommodityFragment searchGridCommodityFragment2 = searchGridCommodityFragment;
                            final String str = strOptString;
                            final String str2 = strOptString3;
                            final JSONObject jSONObject2 = jSONObject;
                            final Ref.ObjectRef<LifecycleObserver> objectRef2 = objectRef;
                            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0YSm
                                public CallbackRunnable _d_p;

                                /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void run() throws org.json.JSONException {
                                    /*
                                        Method dump skipped, instructions count: 419
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC878730YSm.run():void");
                                }
                            }, 20L);
                        }
                    }
                };
                searchGridCommodityFragment.getLifecycle().addObserver((LifecycleObserver) objectRef.element);
            }
        }
    }
}
