package com.ss.android.ugc.aweme.poi.photopage.view;

import X.C0XNL;
import X.C0XUD;
import X.C16H1;
import X.C20788216Gf;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.photopage.model.TabInfo;
import com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiAlbumTagLayout extends LinearLayout {
    public int a;
    public List<TabInfo> b;
    public FlowLayout c;
    public final LinearLayout d;
    public final PoiAlbumHorizontalTag e;
    public final View f;
    public final Map<String, Boolean> g;

    public final FlowLayout getFlowTagContainer() {
        return this.c;
    }

    public final String LJ() {
        TabInfo tabInfo;
        String tabId;
        TabInfo tabInfo2;
        String tabId2;
        int i = this.a;
        if (i == -1) {
            List<TabInfo> list = this.b;
            if (list == null || (tabInfo2 = (TabInfo) CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null || (tabId2 = tabInfo2.getTabId()) == null) {
                return "";
            }
            return tabId2;
        }
        List<TabInfo> list2 = this.b;
        if (list2 == null || (tabInfo = (TabInfo) CollectionsKt___CollectionsKt.getOrNull(list2, i)) == null || (tabId = tabInfo.getTabId()) == null) {
            return "";
        }
        return tabId;
    }

    public final void setFlowTagContainer(FlowLayout flowLayout) {
        this.c = flowLayout;
    }

    public final void LIZ(boolean z) {
        if (z) {
            View view = this.f;
            if (view != null) {
                view.setBackground(ResUtilKt.getDrawable(R.drawable.__res_0x7f084c5e));
                return;
            }
            return;
        }
        View view2 = this.f;
        if (view2 == null) {
            return;
        }
        view2.setBackground(new ColorDrawable(-1));
    }

    public final void LJI(boolean z) {
        if (z) {
            FlowLayout flowLayout = this.c;
            if (flowLayout != null) {
                flowLayout.setVisibility(8);
            }
            PoiAlbumHorizontalTag poiAlbumHorizontalTag = this.e;
            if (poiAlbumHorizontalTag != null) {
                poiAlbumHorizontalTag.setVisibility(0);
                return;
            }
            return;
        }
        FlowLayout flowLayout2 = this.c;
        if (flowLayout2 != null) {
            flowLayout2.setVisibility(0);
        }
        PoiAlbumHorizontalTag poiAlbumHorizontalTag2 = this.e;
        if (poiAlbumHorizontalTag2 == null) {
            return;
        }
        poiAlbumHorizontalTag2.setVisibility(4);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho28.v.PoiAlbumTagLayout", "com_ss_android_ugc_aweme_poi_photopage_view_PoiAlbumTagLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(boolean z) {
        FlowLayout flowLayout;
        int size;
        String tabId;
        TabInfo tabInfo;
        if (z && (flowLayout = this.c) != null) {
            Rect rect = new Rect();
            flowLayout.getGlobalVisibleRect(rect);
            int childCount = flowLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(flowLayout, i);
                Rect rect2 = new Rect();
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getGlobalVisibleRect(rect2);
                List<TabInfo> list = this.b;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                if (i < size && rect.contains(rect2)) {
                    List<TabInfo> list2 = this.b;
                    if (list2 == null || (tabInfo = list2.get(i)) == null || (tabId = tabInfo.getTabId()) == null) {
                        tabId = "";
                    }
                    LIZLLL(i, tabId);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiAlbumTagLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.g = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2953, this);
        this.c = (FlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i_7_res_0x7f0a3fd3);
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rk4);
        this.e = (PoiAlbumHorizontalTag) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ahh);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tj__res_0x7f0a80b7);
        setOrientation(1);
    }

    public final void LIZJ(int i, Function1<? super Integer, Unit> function1) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        PoiAlbumTagItemView poiAlbumTagItemView;
        PoiAlbumTagItemView poiAlbumTagItemView2;
        int i2 = this.a;
        this.a = i;
        function1.invoke(Integer.valueOf(i));
        FlowLayout flowLayout = this.c;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = null;
        if (flowLayout != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(flowLayout, i2);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof PoiAlbumTagItemView) && (poiAlbumTagItemView2 = (PoiAlbumTagItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
            poiAlbumTagItemView2.setBackground(poiAlbumTagItemView2.j);
            poiAlbumTagItemView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(poiAlbumTagItemView2.getContext(), R.color.__res_0x7f06023b));
        }
        FlowLayout flowLayout2 = this.c;
        if (flowLayout2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(flowLayout2, this.a);
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof PoiAlbumTagItemView) && (poiAlbumTagItemView = (PoiAlbumTagItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2) != null) {
            poiAlbumTagItemView.setBackground(poiAlbumTagItemView.i);
            poiAlbumTagItemView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(poiAlbumTagItemView.getContext(), R.color.__res_0x7f06023a));
        }
        C20788216Gf.LJIIIZ((C16H1) C0XUD.LIZ(getContext(), C16H1.class), i2, this.a);
    }

    public final void LIZLLL(int i, String str) {
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        Rect rect = new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
        Rect rect2 = new Rect();
        getGlobalVisibleRect(rect2);
        if (!rect.intersect(rect2)) {
            return;
        }
        if (((LinkedHashMap) this.g).get(str) == null || Intrinsics.areEqual(((LinkedHashMap) this.g).get(str), Boolean.FALSE)) {
            C16H1 c16h1 = (C16H1) C0XUD.LIZ(getContext(), C16H1.class);
            if (c16h1 != null) {
                C20788216Gf.LJIIIIZZ(c16h1, i);
            }
            this.g.put(str, Boolean.TRUE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        r1 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final java.util.List<com.ss.android.ugc.aweme.poi.photopage.model.TabInfo> r9, java.lang.String r10, boolean r11, final boolean r12, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r13) {
        /*
            r8 = this;
            java.lang.String r0 = "tabs"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "onTabClick"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r8.b = r9
            java.util.Iterator r2 = r9.iterator()
            r4 = 0
            r1 = 0
        L12:
            boolean r0 = r2.hasNext()
            r3 = -1
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.poi.photopage.model.TabInfo r0 = (com.ss.android.ugc.aweme.poi.photopage.model.TabInfo) r0
            java.lang.String r0 = r0.getTabId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            if (r0 == 0) goto L80
            if (r1 != r3) goto L2c
        L2b:
            r1 = 0
        L2c:
            r8.a = r1
            java.util.Iterator r7 = r9.iterator()
        L32:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r6 = r7.next()
            int r5 = r4 + 1
            if (r4 >= 0) goto L43
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L43:
            com.ss.android.ugc.aweme.poi.photopage.model.TabInfo r6 = (com.ss.android.ugc.aweme.poi.photopage.model.TabInfo) r6
            com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumTagItemView r2 = new com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumTagItemView
            android.content.Context r1 = r8.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.<init>(r1)
            r2.setData(r6)
            int r0 = r8.a
            if (r4 != r0) goto L6d
            android.graphics.drawable.Drawable r0 = r2.i
            r2.setBackground(r0)
            android.content.Context r1 = r2.getContext()
            r0 = 2131100218(0x7f06023a, float:1.7812811E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.setTextColor(r0)
        L6d:
            Y.ACListenerS1S0201000_2 r1 = new Y.ACListenerS1S0201000_2
            r0 = 41
            r1.<init>(r4, r8, r13, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout r0 = r8.c
            if (r0 == 0) goto L7e
            r0.addView(r2)
        L7e:
            r4 = r5
            goto L32
        L80:
            int r1 = r1 + 1
            goto L12
        L83:
            if (r11 != 0) goto Ld4
            com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout r1 = r8.c
            if (r1 == 0) goto L91
            X.08W5 r0 = new X.08W5
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        L91:
            X.08W7 r0 = new X.08W7
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r8, r0)
            com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumHorizontalTag r4 = r8.e
            if (r4 == 0) goto Ld3
            kotlin.jvm.internal.ALambdaS475S0200000_2 r1 = new kotlin.jvm.internal.ALambdaS475S0200000_2
            r0 = 44
            r1.<init>(r8, r13, r0)
            X.05An r0 = r4.b
            if (r0 == 0) goto Laa
            r0.b = r9
        Laa:
            X.05An r0 = r4.b
            if (r0 == 0) goto Lb0
            r0.d = r1
        Lb0:
            androidx.recyclerview.widget.RecyclerView r0 = r4.a
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIIZ(r0)
            androidx.recyclerview.widget.RecyclerView r2 = r4.a
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r0 = -2
            r1.<init>(r3, r0)
            r4.addView(r2, r1)
            int r0 = r8.a
            r4.setSelectedPos(r0)
            com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumHorizontalTag r2 = r8.e
            if (r2 == 0) goto Ld3
            kotlin.jvm.internal.ALambdaS477S0200000_4 r1 = new kotlin.jvm.internal.ALambdaS477S0200000_4
            r0 = 104(0x68, float:1.46E-43)
            r1.<init>(r9, r8, r0)
            r2.setOnItemExposed(r1)
        Ld3:
            return
        Ld4:
            com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout r1 = r8.c
            if (r1 == 0) goto Le0
            X.08j3 r0 = new X.08j3
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
        Le0:
            android.widget.LinearLayout r1 = r8.d
            if (r1 == 0) goto L91
            r0 = 8
            r1.setVisibility(r0)
            goto L91
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumTagLayout.LJFF(java.util.List, java.lang.String, boolean, boolean, kotlin.jvm.functions.Function1):void");
    }
}
