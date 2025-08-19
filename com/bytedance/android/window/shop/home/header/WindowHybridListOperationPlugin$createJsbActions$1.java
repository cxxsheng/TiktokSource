package com.bytedance.android.window.shop.home.header;

import X.C0NJL;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin;
import com.bytedance.android.window.shop.widget.ECShopRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowHybridListOperationPlugin$createJsbActions$1 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public WindowHybridListOperationPlugin$createJsbActions$1(Object obj) {
        super(1, obj, WindowHybridListOperationPlugin.class, "handleHeaderStateTransform", "handleHeaderStateTransform(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JSONObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        WindowHybridListOperationPlugin windowHybridListOperationPlugin = (WindowHybridListOperationPlugin) this.receiver;
        if (windowHybridListOperationPlugin.b.getLifecycle().getCurrentState().compareTo(Lifecycle.State.RESUMED) >= 0 && ECWindowJsbPlugin.LJI(windowHybridListOperationPlugin.c.i.getSecAuthorId(), p0)) {
            String strOptString = p0.optString("mode");
            Intrinsics.checkNotNull(strOptString);
            C0NJL c0njl = new C0NJL(strOptString, windowHybridListOperationPlugin.c.i.getSecAuthorId());
            ECHybridRecyclerView recyclerView = windowHybridListOperationPlugin.d.getRecyclerView();
            final JSONObject params = ECHybridGsonUtilKt.toJSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("sec_author_id", windowHybridListOperationPlugin.c.i.getSecAuthorId()), TuplesKt.to("mode", c0njl.LIZ)));
            Intrinsics.checkNotNullParameter(recyclerView, "<this>");
            Intrinsics.checkNotNullParameter(params, "params");
            ViewGroup viewGroup = recyclerView;
            while (true) {
                if ((viewGroup instanceof RecyclerView) || viewGroup == null) {
                    break;
                }
                ViewParent parent = viewGroup.getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                } else {
                    viewGroup = null;
                }
                if (viewGroup instanceof RecyclerView) {
                    final RecyclerView recyclerView2 = (RecyclerView) viewGroup;
                    if (recyclerView2 != null) {
                        if (recyclerView2 instanceof ECHybridRecyclerView) {
                            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0NJJ
                                public CallbackRunnable _d_p;
                                public final /* synthetic */ String b = "ecom.window.card_state_transform";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    List<C0NBV> listLIZLLL = C0NJI.LIZLLL((ECHybridRecyclerView) recyclerView2);
                                    String eventName = this.b;
                                    JSONObject jSONObject = params;
                                    for (ECLynxCardHolder eCLynxCardHolder : listLIZLLL) {
                                        eCLynxCardHolder.getClass();
                                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                                        ECLynxCard lynxCard = eCLynxCardHolder.getLynxCard();
                                        if (lynxCard != null) {
                                            lynxCard.sendEventByJSON(eventName, jSONObject);
                                        }
                                    }
                                }
                            });
                        } else if (recyclerView2 instanceof ECShopRecyclerView) {
                            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0NJK
                                public CallbackRunnable _d_p;
                                public final /* synthetic */ String b = "ecom.window.card_state_transform";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    List<ECLynxCard> listLJ = C0NJI.LJ((ECShopRecyclerView) recyclerView2);
                                    String str = this.b;
                                    JSONObject jSONObject = params;
                                    Iterator<T> it = listLJ.iterator();
                                    while (it.hasNext()) {
                                        ((ECLynxCard) it.next()).sendEventByJSON(str, jSONObject);
                                    }
                                }
                            });
                        }
                    }
                }
            }
            EventBusWrapper.post(c0njl);
        }
    }
}
