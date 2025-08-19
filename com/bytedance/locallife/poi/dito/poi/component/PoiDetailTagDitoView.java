package com.bytedance.locallife.poi.dito.poi.component;

import X.C054E;
import X.C0XNL;
import X.C1015280cPz;
import X.C1018920cVr;
import X.C1908990zfS;
import X.C1909230zfq;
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
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.poi.dito.poi.entity.PoiDetailTagData;
import com.bytedance.locallife.poi.dito.poi.entity.PoiTag;
import com.bytedance.locallife.poi.dito.poi.entity.PoiTagOptionType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiDetailTagDitoView extends BaseDitoView<C1908990zfS> {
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

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIJ() {
        PoiDetailTagData poiDetailTagDataLIZJ;
        List<PoiTag> poiTagDataList;
        super.LJJIJ();
        C1908990zfS model = getModel();
        if (model != null && (poiDetailTagDataLIZJ = model.LIZJ()) != null && (poiTagDataList = poiDetailTagDataLIZJ.getPoiTagDataList()) != null) {
            LJJJJIZL(this.A, poiTagDataList, this.B);
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        View viewLIZ;
        FrameLayout frameLayout;
        C1018920cVr c1018920cVr;
        super.onCreate();
        Object obj = getDitoViewModel().A.get("inflater_manager");
        RecyclerView recyclerView = null;
        if ((obj instanceof C1018920cVr) && (c1018920cVr = (C1018920cVr) obj) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            viewLIZ = c1018920cVr.LIZ(context, R.layout.__res_0x7f0d2d0f, this);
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
        getDataCenter().LJLILLLLZI().observe(this, new AObjectS174S0100000_37(this, 33));
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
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
        super.LJJIL();
        Object obj = getDitoViewModel().A.get("poi_bundle");
        String selectedTabId3 = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.v = poiBundle;
        Object obj2 = getDitoViewModel().A.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        } else {
            poiDetail = null;
        }
        this.w = poiDetail;
        C1908990zfS model = getModel();
        if (model != null && (poiDetailTagDataLIZJ = model.LIZJ()) != null && (poiTagDataList = poiDetailTagDataLIZJ.getPoiTagDataList()) != null && !poiTagDataList.isEmpty() && !this.x) {
            this.x = true;
            String displayText = poiTagDataList.get(0).getDisplayText();
            String str3 = "";
            if (displayText == null) {
                displayText = "";
            }
            this.D = displayText;
            this.E = poiTagDataList.get(0).getOptionType();
            C1908990zfS model2 = getModel();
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
                        C1908990zfS model3 = getModel();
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
                            this.F = LJJJJJ(i);
                        } else {
                            i++;
                        }
                    } else {
                        i = 0;
                        C1909230zfq c1909230zfq = new C1909230zfq();
                        C1908990zfS model4 = getModel();
                        if (model4 != null && (poiDetailTagDataLIZJ2 = model4.LIZJ()) != null) {
                            selectedTabId3 = poiDetailTagDataLIZJ2.getSelectedTabId();
                        }
                        c1909230zfq.LJ("selected_tab_id", selectedTabId3);
                        PoiBundle poiBundle2 = this.v;
                        if (poiBundle2 == null || (str = poiBundle2.from) == null) {
                            str = "";
                        }
                        c1909230zfq.LJ("enter_from", str);
                        PoiBundle poiBundle3 = this.v;
                        if (poiBundle3 != null && (str2 = poiBundle3.poiId) != null) {
                            str3 = str2;
                        }
                        c1909230zfq.LJ("poi_id", str3);
                        Map<String, String> map = c1909230zfq.LIZ;
                        Intrinsics.checkNotNullExpressionValue(map, "builder.builder()");
                        C1015280cPz.LIZJ("poi_city_tab_error", map);
                    }
                }
            } else {
                i = 0;
            }
            getDitoViewModel().A.put("city_tab_rank", Integer.valueOf(i));
            getDitoViewModel().A.put("city_tab_name", this.D);
            getDitoViewModel().A.put("city_tab_option_type", Integer.valueOf(this.E));
            int size2 = poiTagDataList.size();
            Boolean[] boolArr = new Boolean[size2];
            for (int i2 = 0; i2 < size2; i2++) {
                boolArr[i2] = Boolean.FALSE;
            }
            this.B = boolArr;
            C054E c054e = new C054E(i, this.z, poiTagDataList, new ALambdaS974S0100000_37(this, 13));
            this.A = new CenterLayoutManager(getContext());
            RecyclerView recyclerView = this.z;
            if (recyclerView != null) {
                recyclerView.setAdapter(c054e);
            }
            RecyclerView recyclerView2 = this.z;
            if (recyclerView2 != null) {
                recyclerView2.setLayoutManager(this.A);
            }
            RecyclerView recyclerView3 = this.z;
            if (recyclerView3 != null) {
                recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0XYO
                    public final int a = (int) UIUtils.dip2Px(HostServiceUtilsKt.LJJII().getApplicationContext(), 12.0f);
                    public final int b = (int) UIUtils.dip2Px(HostServiceUtilsKt.LJJII().getApplicationContext(), 8.0f);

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
                recyclerView5.addOnScrollListener(new ASListenerS11S0200000_37(this, poiTagDataList, 0));
            }
        }
    }

    public final String LJJJJJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(PoiDetailTagDitoView.class.getName());
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.p.com3.PoiDetailTagDitoView", "com_bytedance_locallife_poi_dito_poi_component_PoiDetailTagDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        this.F = LJJJJJ(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJIZL(androidx.recyclerview.widget.LinearLayoutManager r9, java.util.List<com.bytedance.locallife.poi.dito.poi.entity.PoiTag> r10, java.lang.Boolean[] r11) {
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
            if (r2 < 0) goto Lba
            int r0 = r10.size()
            if (r3 >= r0) goto Lba
            if (r2 > r3) goto Lba
            if (r2 > r3) goto Lba
        L1a:
            com.ss.android.ugc.aweme.poi.model.PoiBundle r5 = r8.v
            if (r5 == 0) goto Laf
            if (r2 < 0) goto Lb1
            int r0 = r11.length
            if (r2 >= r0) goto Laf
            r0 = r11[r2]
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Laf
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r11[r2] = r0
            X.167p r1 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJIILL()
            com.bytedance.locallife.model.poi.resp.PoiDetail r0 = r8.w
            r7 = 0
            if (r0 == 0) goto Lb8
            java.lang.String r0 = r0.getCityCode()
        L3c:
            boolean r0 = r1.LIZ(r0)
            if (r0 == 0) goto Lb5
            java.lang.String r6 = "1"
        L44:
            X.0zfq r4 = new X.0zfq
            r4.<init>()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "poi_page"
            r4.LJ(r1, r0)
            java.lang.String r1 = r5.sessionId
            java.lang.String r0 = "poi_enter_id"
            r4.LJ(r0, r1)
            java.lang.String r1 = r5.poiId
            java.lang.String r0 = "poi_id"
            r4.LJ(r0, r1)
            com.bytedance.locallife.model.poi.resp.PoiDetail r0 = r8.w
            if (r0 == 0) goto L66
            java.lang.String r7 = r0.getBackendType()
        L66:
            java.lang.String r0 = "poi_backend_type"
            r4.LJ(r0, r7)
            java.lang.String r0 = "poi_device_samecity"
            r4.LJ(r0, r6)
            int r1 = r2 + 1
            java.lang.String r0 = "tab_order"
            r4.LIZ(r1, r0)
            java.lang.Object r0 = r10.get(r2)
            com.bytedance.locallife.poi.dito.poi.entity.PoiTag r0 = (com.bytedance.locallife.poi.dito.poi.entity.PoiTag) r0
            java.lang.String r1 = r0.getDisplayText()
            java.lang.String r0 = "tab_name"
            r4.LJ(r0, r1)
            java.lang.String r1 = r5.from
            java.lang.String r0 = "poi_enter_page"
            r4.LJ(r0, r1)
            java.lang.String r1 = r5.enterMethod
            if (r1 != 0) goto L97
            java.lang.String r1 = r5.clickMethod
            if (r1 != 0) goto L97
            java.lang.String r1 = ""
        L97:
            java.lang.String r0 = "poi_enter_method"
            r4.LJ(r0, r1)
            java.lang.String r1 = "tab_type"
            java.lang.String r0 = "feed_tab"
            r4.LJ(r1, r0)
            java.util.Map<java.lang.String, java.lang.String> r1 = r4.LIZ
            java.lang.String r0 = "builder.builder()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "show_tab"
            X.C1015280cPz.LIZJ(r0, r1)
        Laf:
            if (r2 == r3) goto Lba
        Lb1:
            int r2 = r2 + 1
            goto L1a
        Lb5:
            java.lang.String r6 = "0"
            goto L44
        Lb8:
            r0 = r7
            goto L3c
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.dito.poi.component.PoiDetailTagDitoView.LJJJJIZL(androidx.recyclerview.widget.LinearLayoutManager, java.util.List, java.lang.Boolean[]):void");
    }
}
