package com.ss.android.ugc.aweme.collect.component;

import X.C0XNL;
import X.C1002310c54;
import X.C207521162i;
import X.C943303fg;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class DitoPoiCollectLabelLayout extends BaseDitoView<C943303fg> {
    public Map<Integer, View> v;
    public final DitoLabelAdapter w;
    public final Set<String> x;

    public final DitoLabelAdapter getAdapter() {
        return this.w;
    }

    public final Set<String> getLabelShowMap() {
        return this.x;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        super.onCreate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d28e5, this);
        ((RecyclerView) LJJJJZI(R.id.n6l)).setAdapter(this.w);
        ((RecyclerView) LJJJJZI(R.id.n6l)).addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Rs
            public final int a = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 8.0f);

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int itemCount;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (adapter != null && (itemCount = adapter.getItemCount()) > 0) {
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    if (childAdapterPosition == 0) {
                        outRect.left = this.a;
                    } else {
                        if (childAdapterPosition != itemCount - 1) {
                            return;
                        }
                        outRect.right = this.a;
                    }
                }
            }
        });
        DitoLabelAdapter ditoLabelAdapter = this.w;
        ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(this, 161);
        ditoLabelAdapter.getClass();
        ditoLabelAdapter.b = aLambdaS926S0100000_42;
        DitoLabelAdapter ditoLabelAdapter2 = this.w;
        ALambdaS926S0100000_42 aLambdaS926S0100000_422 = new ALambdaS926S0100000_42(this, 162);
        ditoLabelAdapter2.getClass();
        ditoLabelAdapter2.c = aLambdaS926S0100000_422;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        String str;
        DitoLabelData ditoLabelDataLIZJ;
        List<DitoLabelGroup> labelGroups;
        Object next;
        super.LJJJJI();
        C943303fg model = getModel();
        if (model != null && model.LIZJ() != null) {
            this.x.clear();
            ((ArrayList) this.w.a).clear();
            Object obj = getDitoViewModel().z.get("shortcut_selector_json");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            List list = (List) GsonProtectorUtils.fromJson(getDitoViewModel().n, str, new TypeToken<List<? extends DitoLabel>>() { // from class: X.0BDn
            }.getType());
            C943303fg model2 = getModel();
            if (model2 != null && (ditoLabelDataLIZJ = model2.LIZJ()) != null && (labelGroups = ditoLabelDataLIZJ.getLabelGroups()) != null) {
                for (DitoLabelGroup ditoLabelGroup : labelGroups) {
                    ((ArrayList) this.w.a).add(ditoLabelGroup);
                    List<DitoLabel> items = ditoLabelGroup.getItems();
                    if (items != null) {
                        for (DitoLabel ditoLabel : items) {
                            if (list != null) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        next = it.next();
                                        if (Intrinsics.areEqual(ditoLabel.getText(), ((DitoLabel) next).getText())) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                DitoLabel ditoLabel2 = (DitoLabel) next;
                                if (ditoLabel2 != null) {
                                    ditoLabelGroup.setDefaultSelect(ditoLabel2.getLabelValue());
                                }
                            }
                        }
                    }
                }
            }
            this.w.notifyDataSetChanged();
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.03yn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a, iArr);
                    this.a.getDataCenter().LJJJJZ(1, "update_collect_top_bg").setValue(new JSONObject().put("margin", iArr[1] + this.a.getHeight()));
                }
            });
        }
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.v).get(Integer.valueOf(R.id.n6l));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n6l);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(R.id.n6l), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.DitoPoiCollectLabelLayout", "com_ss_android_ugc_aweme_collect_component_DitoPoiCollectLabelLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoPoiCollectLabelLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
        this.w = new DitoLabelAdapter();
        this.x = new LinkedHashSet();
    }

    public final void LJJJLIIL(int i, int i2, String str) {
        Object obj = getDitoViewModel().z.get("enter_from");
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str2 = "";
        if (obj == null) {
            obj = "";
        }
        if (i2 == 1) {
            str2 = "has_service";
        }
        if (i2 == 2) {
            str2 = "poi_class_l2";
        }
        C1002310c54.LIZJ("collection_poi_filter_operation", MapsKt__MapsKt.mapOf(TuplesKt.to("operation_type", str), TuplesKt.to("quick_filter_type", str2), TuplesKt.to("quick_filter_rank", String.valueOf(i)), TuplesKt.to("enter_from", "collection_poi"), TuplesKt.to("enter_method", "click_full_list"), TuplesKt.to("previous_enter_from", obj), TuplesKt.to("filter_option", C207521162i.LJFF(getDitoViewModel())), TuplesKt.to("sort_option", C207521162i.LJIIIIZZ(getDitoViewModel()))));
    }
}
