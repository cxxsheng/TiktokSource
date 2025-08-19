package com.ss.android.ugc.aweme.dito.poi.component;

import X.C054I;
import X.C0XNL;
import X.C1002310c54;
import X.C1299540joT;
import X.C1909060zfZ;
import Y.AObjectS174S0100000_37;
import Y.ASListenerS11S0200000_37;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dito.poi.entity.PoiDetailTagData;
import com.ss.android.ugc.aweme.dito.poi.entity.PoiTag;
import com.ss.android.ugc.aweme.dito.poi.entity.PoiTagOptionType;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiDetailTagDitoView extends BaseDitoView<C1909060zfZ> {
    public CenterLayoutManager A;
    public Boolean[] B;
    public int C;
    public String D;
    public int E;
    public String F;
    public View G;
    public PoiBundle v;
    public PoiDetail w;
    public boolean x;
    public FrameLayout y;
    public RecyclerView z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJIL() {
        PoiDetailTagData poiDetailTagDataLIZJ;
        List<PoiTag> poiTagDataList;
        super.LJJIL();
        C1909060zfZ model = getModel();
        if (model != null && (poiDetailTagDataLIZJ = model.LIZJ()) != null && (poiTagDataList = poiDetailTagDataLIZJ.getPoiTagDataList()) != null) {
            LJJJJZI(this.A, poiTagDataList, this.B);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        View viewLIZ;
        FrameLayout frameLayout;
        C1299540joT c1299540joT;
        super.onCreate();
        Object obj = getDitoViewModel().z.get("inflater_manager");
        RecyclerView recyclerView = null;
        if ((obj instanceof C1299540joT) && (c1299540joT = (C1299540joT) obj) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            viewLIZ = c1299540joT.LIZ(context, R.layout.__res_0x7f0d28a2, this);
        } else {
            viewLIZ = null;
        }
        addView(viewLIZ);
        this.G = viewLIZ;
        if (viewLIZ != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.tyi);
        } else {
            frameLayout = null;
        }
        this.y = frameLayout;
        if (viewLIZ != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.tyn);
        }
        this.z = recyclerView;
        getDataCenter().LJLIL().observe(this, new AObjectS174S0100000_37(this, 56));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        PoiBundle poiBundle;
        PoiDetail poiDetail;
        PoiDetailTagData poiDetailTagDataLIZJ;
        List<PoiTag> poiTagDataList;
        String selectedTabId;
        int i;
        String str;
        String str2;
        PoiDetailTagData poiDetailTagDataLIZJ2;
        String selectedTabId2;
        PoiDetailTagData poiDetailTagDataLIZJ3;
        PoiDetailTagData poiDetailTagDataLIZJ4;
        super.LJJJJI();
        Object obj = getDitoViewModel().z.get("poi_bundle");
        String selectedTabId3 = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.v = poiBundle;
        Object obj2 = getDitoViewModel().z.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        } else {
            poiDetail = null;
        }
        this.w = poiDetail;
        C1909060zfZ model = getModel();
        if (model != null && (poiDetailTagDataLIZJ = model.LIZJ()) != null && (poiTagDataList = poiDetailTagDataLIZJ.getPoiTagDataList()) != null && !poiTagDataList.isEmpty() && !this.x) {
            this.x = true;
            String displayText = poiTagDataList.get(0).getDisplayText();
            String str3 = "";
            if (displayText == null) {
                displayText = "";
            }
            this.D = displayText;
            this.E = poiTagDataList.get(0).getOptionType();
            C1909060zfZ model2 = getModel();
            if (model2 != null && (poiDetailTagDataLIZJ4 = model2.LIZJ()) != null) {
                selectedTabId = poiDetailTagDataLIZJ4.getSelectedTabId();
            } else {
                selectedTabId = null;
            }
            if (!TextUtils.isEmpty(selectedTabId)) {
                int size = poiTagDataList.size();
                i = 0;
                while (true) {
                    if (i < size) {
                        String tabId = poiTagDataList.get(i).getTabId();
                        C1909060zfZ model3 = getModel();
                        if (model3 != null && (poiDetailTagDataLIZJ3 = model3.LIZJ()) != null) {
                            selectedTabId2 = poiDetailTagDataLIZJ3.getSelectedTabId();
                        } else {
                            selectedTabId2 = null;
                        }
                        if (Intrinsics.areEqual(tabId, selectedTabId2)) {
                            this.C = i;
                            String displayText2 = poiTagDataList.get(i).getDisplayText();
                            if (displayText2 == null) {
                                displayText2 = "";
                            }
                            this.D = displayText2;
                            this.F = LJJJLIIL(i);
                        } else {
                            i++;
                        }
                    } else {
                        i = 0;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        C1909060zfZ model4 = getModel();
                        if (model4 != null && (poiDetailTagDataLIZJ2 = model4.LIZJ()) != null) {
                            selectedTabId3 = poiDetailTagDataLIZJ2.getSelectedTabId();
                        }
                        eventMapBuilderNewBuilder.appendParam("selected_tab_id", selectedTabId3);
                        PoiBundle poiBundle2 = this.v;
                        if (poiBundle2 == null || (str = poiBundle2.from) == null) {
                            str = "";
                        }
                        eventMapBuilderNewBuilder.appendParam("enter_from", str);
                        PoiBundle poiBundle3 = this.v;
                        if (poiBundle3 != null && (str2 = poiBundle3.poiId) != null) {
                            str3 = str2;
                        }
                        eventMapBuilderNewBuilder.appendParam("poi_id", str3);
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        C1002310c54.LIZJ("poi_city_tab_error", mapBuilder);
                    }
                }
            } else {
                i = 0;
            }
            getDitoViewModel().z.put("city_tab_rank", Integer.valueOf(i));
            getDitoViewModel().z.put("city_tab_name", this.D);
            getDitoViewModel().z.put("city_tab_option_type", Integer.valueOf(this.E));
            int size2 = poiTagDataList.size();
            Boolean[] boolArr = new Boolean[size2];
            for (int i2 = 0; i2 < size2; i2++) {
                boolArr[i2] = Boolean.FALSE;
            }
            this.B = boolArr;
            C054I c054i = new C054I(i, this.z, poiTagDataList, new ALambdaS974S0100000_37(this, 31));
            this.A = new CenterLayoutManager(getContext());
            RecyclerView recyclerView = this.z;
            if (recyclerView != null) {
                recyclerView.setAdapter(c054i);
            }
            RecyclerView recyclerView2 = this.z;
            if (recyclerView2 != null) {
                recyclerView2.setLayoutManager(this.A);
            }
            RecyclerView recyclerView3 = this.z;
            if (recyclerView3 != null) {
                recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Rt
                    public final int a;
                    public final int b;

                    {
                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                        this.a = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 12.0f);
                        this.b = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 8.0f);
                    }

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
                                return;
                            }
                            if (childAdapterPosition == itemCount - 1) {
                                outRect.left = this.b;
                                outRect.right = this.a;
                            } else {
                                if (childAdapterPosition == -1) {
                                    return;
                                }
                                outRect.left = this.b;
                            }
                        }
                    }
                });
            }
            RecyclerView recyclerView4 = this.z;
            if (recyclerView4 != null) {
                recyclerView4.smoothScrollToPosition(i);
            }
            RecyclerView recyclerView5 = this.z;
            if (recyclerView5 != null) {
                recyclerView5.addOnScrollListener(new ASListenerS11S0200000_37(this, poiTagDataList, 2));
            }
        }
    }

    public final String LJJJLIIL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(PoiDetailTagDitoView.class.getName());
        sb.append(i);
        return StringBuilderCache.release(sb);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.p.com3.PoiDetailTagDitoView", "com_ss_android_ugc_aweme_dito_poi_component_PoiDetailTagDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiDetailTagDitoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.D = "";
        this.E = PoiTagOptionType.All.getValue();
        this.F = LJJJLIIL(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZI(androidx.recyclerview.widget.LinearLayoutManager r9, java.util.List<com.ss.android.ugc.aweme.dito.poi.entity.PoiTag> r10, java.lang.Boolean[] r11) {
        /*
            r8 = this;
            if (r9 != 0) goto L3
            return
        L3:
            if (r11 != 0) goto L6
            return
        L6:
            int r2 = r9.findFirstVisibleItemPosition()
            int r3 = r9.findLastVisibleItemPosition()
            if (r2 < 0) goto Lb7
            int r0 = r10.size()
            if (r3 >= r0) goto Lb7
            if (r2 > r3) goto Lb7
            if (r2 > r3) goto Lb7
        L1a:
            com.ss.android.ugc.aweme.poi.model.PoiBundle r5 = r8.v
            if (r5 == 0) goto Lac
            if (r2 < 0) goto Lae
            int r0 = r11.length
            if (r2 >= r0) goto Lac
            r0 = r11[r2]
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lac
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r11[r2] = r0
            com.ss.android.ugc.aweme.poi.model.PoiDetail r0 = r8.w
            r7 = 0
            if (r0 == 0) goto Lb5
            java.lang.String r0 = r0.getCityCode()
        L38:
            boolean r0 = X.C160M.LIZJ(r0)
            if (r0 == 0) goto Lb2
            java.lang.String r6 = "1"
        L40:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "poi_page"
            r4.appendParam(r1, r0)
            java.lang.String r1 = "poi_enter_id"
            java.lang.String r0 = r5.sessionId
            r4.appendParam(r1, r0)
            java.lang.String r1 = "poi_id"
            java.lang.String r0 = r5.poiId
            r4.appendParam(r1, r0)
            com.ss.android.ugc.aweme.poi.model.PoiDetail r0 = r8.w
            if (r0 == 0) goto L61
            java.lang.String r7 = r0.getBackendType()
        L61:
            java.lang.String r0 = "poi_backend_type"
            r4.appendParam(r0, r7)
            java.lang.String r0 = "poi_device_samecity"
            r4.appendParam(r0, r6)
            int r1 = r2 + 1
            java.lang.String r0 = "tab_order"
            r4.appendParam(r0, r1)
            java.lang.Object r0 = r10.get(r2)
            com.ss.android.ugc.aweme.dito.poi.entity.PoiTag r0 = (com.ss.android.ugc.aweme.dito.poi.entity.PoiTag) r0
            java.lang.String r1 = r0.getDisplayText()
            java.lang.String r0 = "tab_name"
            r4.appendParam(r0, r1)
            java.lang.String r1 = "poi_enter_page"
            java.lang.String r0 = r5.from
            r4.appendParam(r1, r0)
            java.lang.String r1 = r5.enterMethod
            if (r1 != 0) goto L92
            java.lang.String r1 = r5.clickMethod
            if (r1 != 0) goto L92
            java.lang.String r1 = ""
        L92:
            java.lang.String r0 = "poi_enter_method"
            r4.appendParam(r0, r1)
            java.lang.String r1 = "tab_type"
            java.lang.String r0 = "feed_tab"
            r4.appendParam(r1, r0)
            java.util.Map r1 = r4.builder()
            java.lang.String r0 = "builder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "show_tab"
            X.C1002310c54.LIZJ(r0, r1)
        Lac:
            if (r2 == r3) goto Lb7
        Lae:
            int r2 = r2 + 1
            goto L1a
        Lb2:
            java.lang.String r6 = "0"
            goto L40
        Lb5:
            r0 = r7
            goto L38
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView.LJJJJZI(androidx.recyclerview.widget.LinearLayoutManager, java.util.List, java.lang.Boolean[]):void");
    }
}
