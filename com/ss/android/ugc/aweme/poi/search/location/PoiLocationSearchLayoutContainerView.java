package com.ss.android.ugc.aweme.poi.search.location;

import X.C08NB;
import X.C0OEW;
import X.C0XNL;
import X.C1002310c54;
import X.C1220130hkO;
import X.C16JZ;
import X.C16K1;
import X.C1903760zX1;
import X.C1EPU;
import X.C20796316Ji;
import X.C20796716Jm;
import X.InterfaceC20795916Je;
import X.InterfaceC20796216Jh;
import X.InterfaceC20797816Jx;
import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.bean.SearchTab;
import com.ss.android.ugc.aweme.poi.model.LifeGovernNotice;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiListBanner;
import com.ss.android.ugc.aweme.poi.search.PoiListBannerView;
import com.ss.android.ugc.aweme.poi.search.searchbar.PoiSearchBarView;
import com.ss.android.ugc.aweme.poi.search.utils.PoiSearchDialogParams;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiLocationSearchLayoutContainerView extends FrameLayout implements C16K1, C16JZ, InterfaceC20795916Je, InterfaceC20797816Jx, C08NB, InterfaceC20796216Jh {
    public final int a;
    public final PoiSearchBarView b;
    public final FrameLayout c;
    public final PoiListBannerView d;
    public final SparseArray<C20796316Ji> e;
    public PoiSearchDialogParams f;
    public String g;
    public boolean h;
    public int i;
    public boolean j;
    public String k;
    public Activity l;

    /* renamed from: m, reason: collision with root package name */
    public final C1EPU f11744m;
    public boolean n;
    public InterfaceC20796216Jh o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PoiLocationSearchLayoutContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC20795916Je
    public final void LJIIJ(String str) {
    }

    @Override // X.InterfaceC20795916Je
    public final void LJIILIIL(LifeGovernNotice lifeGovernNotice) {
    }

    @Override // X.C16JZ
    public PoiStruct getSelectPoi() {
        return null;
    }

    @Override // X.InterfaceC20797816Jx
    public final void LJIIIZ() {
        hideIme();
    }

    public final int getPosition() {
        return this.a;
    }

    @Override // X.C16JZ
    public final void LJI() {
        LIZLLL(true);
    }

    @Override // X.C16JZ
    public final void onPageDestroy() {
        this.f11744m.getClass();
    }

    @Override // X.C16K1
    public final void LIZ() {
        this.g = this.b.getText();
        C20796316Ji c20796316Ji = this.e.get(this.i);
        if (c20796316Ji != null) {
            String str = this.g;
            C20796716Jm c20796716Jm = c20796316Ji.f4281t;
            if (c20796716Jm != null) {
                c20796716Jm.LIZIZ(str);
            }
        }
    }

    @Override // X.C16K1
    public final void LIZIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
        C1903760zX1.LIZIZ("enter_text_poi", eventMapBuilderNewBuilder.builder());
    }

    @Override // X.C16JZ
    public String getCurrentLogId() {
        C20796316Ji c20796316Ji = this.e.get(this.i);
        if (c20796316Ji != null) {
            return c20796316Ji.getLogId();
        }
        return null;
    }

    public final int getOpenGpsGuideCode() {
        C20796316Ji c20796316Ji = this.e.get(this.i);
        if (c20796316Ji != null) {
            return c20796316Ji.u;
        }
        return -1;
    }

    @Override // X.C16JZ
    public String getPoiSearchRegionType() {
        C20796316Ji c20796316Ji = this.e.get(this.i);
        if (c20796316Ji != null) {
            return c20796316Ji.getPoiSearchRegionType();
        }
        return null;
    }

    @Override // X.C16JZ
    public final void hideIme() {
        Activity activity = this.l;
        if (activity != null) {
            PoiSearchBarView poiSearchBarView = this.b;
            poiSearchBarView.getClass();
            C1220130hkO.LIZJ(activity, poiSearchBarView.e);
            poiSearchBarView.e.clearFocus();
        }
    }

    @Override // X.C16JZ
    public final void onPageSelected() {
        if (this.h) {
            Editable text = this.b.e.getText();
            if (text != null) {
                text.clear();
            }
            LIZLLL(false);
            this.h = false;
        }
    }

    public void setActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.l = activity;
    }

    public final void setFmpEventListener(InterfaceC20796216Jh listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.o = listener;
    }

    @Override // X.InterfaceC20796216Jh
    public final void LJFF(int i) {
        InterfaceC20796216Jh interfaceC20796216Jh = this.o;
        if (interfaceC20796216Jh != null && this.i == i) {
            interfaceC20796216Jh.LJFF(this.a);
        }
    }

    @Override // X.InterfaceC20796216Jh
    public final void LJIILL(int i) {
        InterfaceC20796216Jh interfaceC20796216Jh = this.o;
        if (interfaceC20796216Jh != null && this.i == i) {
            interfaceC20796216Jh.LJIILL(this.a);
        }
    }

    @Override // X.InterfaceC20796216Jh
    public final void LJIJ(int i) {
        InterfaceC20796216Jh interfaceC20796216Jh = this.o;
        if (interfaceC20796216Jh != null && this.i == i) {
            interfaceC20796216Jh.LJIJ(this.a);
        }
    }

    @Override // X.C16K1
    public final void LIZJ(boolean z) {
        if (z) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
            C1903760zX1.LIZIZ("click_text_box_poi", eventMapBuilderNewBuilder.builder());
        }
    }

    @Override // X.C16K1
    public final void LIZLLL(boolean z) {
        this.g = this.b.getText();
        C20796316Ji c20796316Ji = this.e.get(this.i);
        if (c20796316Ji != null) {
            c20796316Ji.LJIIJJI(this.g, z);
        }
    }

    @Override // X.C16K1
    public final void LJ(int i) {
        String poiSearchRegionType;
        LIZLLL(!LJIILLIIL(i));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "slide");
        C20796316Ji c20796316Ji = this.e.get(this.i);
        if (c20796316Ji != null) {
            poiSearchRegionType = c20796316Ji.getPoiSearchRegionType();
        } else {
            poiSearchRegionType = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_region_type", poiSearchRegionType);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("search_poi_tab_change", mapBuilder);
    }

    @Override // X.InterfaceC20795916Je
    public final void LJII(List<Integer> scopes) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        boolean z = true;
        if (scopes.size() <= 1) {
            z = false;
        }
        C0OEW c0oew = InterfaceC20795916Je.s1;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int i = this.i;
        c0oew.getClass();
        this.b.LIZIZ(C0OEW.LIZ(context, i, scopes), z);
    }

    @Override // X.InterfaceC20795916Je
    public final void LJIIL(PoiListBanner poiListBanner) {
        PoiSearchDialogParams poiSearchDialogParams;
        String creationId;
        if (!this.n && (poiSearchDialogParams = this.f) != null && poiSearchDialogParams.isFromPublishView() && poiListBanner != null) {
            PoiListBannerView poiListBannerView = this.d;
            SearchTab searchTab = SearchTab.Location;
            PoiSearchDialogParams poiSearchDialogParams2 = this.f;
            if (poiSearchDialogParams2 != null) {
                creationId = poiSearchDialogParams2.getCreationId();
            } else {
                creationId = null;
            }
            poiListBannerView.D1(poiListBanner, searchTab, creationId);
            this.d.setVisibility(0);
            this.n = true;
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.loc2.PoiLocationSearchLayoutContainerView", "com_ss_android_ugc_aweme_poi_search_location_PoiLocationSearchLayoutContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setNotShowNoMyLocation(boolean z) {
        this.j = z;
        if (this.e.size() > 0) {
            int size = this.e.size();
            for (int i = 0; i < size; i++) {
                this.e.valueAt(i).setNotShowNoMyLocationInner(z);
            }
        }
    }

    public final void setPoiActivityTitle(String poiActivityTitle) {
        Intrinsics.checkNotNullParameter(poiActivityTitle, "poiActivityTitle");
        this.k = poiActivityTitle;
        if (this.e.size() > 0) {
            int size = this.e.size();
            for (int i = 0; i < size; i++) {
                this.e.valueAt(i).setPoiActivityTitleInner(poiActivityTitle);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0024 A[PHI: r7
      0x0024: PHI (r7v3 boolean) = (r7v1 boolean), (r7v0 boolean) binds: [B:23:0x0038, B:18:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C08NB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.ss.android.ugc.aweme.poi.model.PoiStruct r10) {
        /*
            r9 = this;
            X.16JS r2 = new X.16JS
            r1 = 0
            if (r10 == 0) goto L3f
            java.lang.String r3 = r10.poiId
        L7:
            com.ss.android.ugc.aweme.poi.bean.SearchTab r4 = com.ss.android.ugc.aweme.poi.bean.SearchTab.Location
            r5 = 1
            if (r10 == 0) goto L3d
            int r0 = r10.spuCount
        Le:
            r7 = 1
            if (r0 <= 0) goto L3b
            if (r10 == 0) goto L1d
            java.lang.String r0 = r10.searchRightConf
            if (r0 == 0) goto L1d
            int r0 = r0.length()
            if (r0 != 0) goto L3b
        L1d:
            r6 = 1
        L1e:
            if (r10 == 0) goto L37
            boolean r0 = r10.isCps
            if (r0 != r5) goto L37
        L24:
            java.lang.String r1 = r10.searchRightConf
        L26:
            boolean r8 = X.C041T.LIZ(r1)
            r2.<init>(r3, r4, r5, r6, r7, r8)
            java.lang.String r1 = r2.LIZ
            org.json.JSONObject r0 = r2.toJson()
            X.C1002310c54.LIZLLL(r1, r0)
            return
        L37:
            r7 = 0
            if (r10 == 0) goto L26
            goto L24
        L3b:
            r6 = 0
            goto L1e
        L3d:
            r0 = 0
            goto Le
        L3f:
            r3 = r1
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.search.location.PoiLocationSearchLayoutContainerView.LJIIIIZZ(com.ss.android.ugc.aweme.poi.model.PoiStruct):void");
    }

    public final void LJIILJJIL(PoiSearchDialogParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.f = params;
        this.b.LIZIZ(null, false);
        this.b.setOnHideImmListener(this);
        this.b.setPoiSearchBarCallback(this);
        if (params.isFromLive() || params.isFromNewLive() || params.isFromHalfScreenPanel()) {
            this.b.setHint(getContext().getString(R.string.__res_0x7f1169d4));
            if (params.isFromNewLive() || params.isFromHalfScreenPanel()) {
                PoiSearchBarView poiSearchBarView = this.b;
                poiSearchBarView.g.setVisibility(8);
                ViewGroup.LayoutParams layoutParams = poiSearchBarView.f.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = DimensUtilKt.getDp(16);
                LinearLayout linearLayout = poiSearchBarView.f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, linearLayout.getLayoutParams());
            }
        }
        LJIILLIIL(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILLIIL(int r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.poi.search.utils.PoiSearchDialogParams r2 = r5.f
            r4 = 0
            if (r2 == 0) goto L51
            r5.i = r6
            android.widget.FrameLayout r0 = r5.c
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
            android.util.SparseArray<X.16Ji> r0 = r5.e
            java.lang.Object r3 = r0.get(r6)
            X.16Ji r3 = (X.C20796316Ji) r3
            if (r3 != 0) goto L3d
            if (r6 == 0) goto L5c
            r1 = 2
            if (r6 == r1) goto L52
            r1 = 3
            if (r6 != r1) goto L51
            X.16Ji r3 = new X.16Ji
            android.content.Context r0 = r5.getContext()
            r3.<init>(r0, r2, r1, r5)
        L27:
            r3.setHideImmListener(r5)
            java.lang.String r0 = r5.k
            r3.setPoiActivityTitleInner(r0)
            boolean r0 = r5.j
            r3.setNotShowNoMyLocationInner(r0)
            android.util.SparseArray<X.16Ji> r0 = r5.e
            r0.put(r6, r3)
            r3.setFmpEventListener(r5)
            r4 = 1
        L3d:
            android.widget.FrameLayout r0 = r5.c
            r0.addView(r3)
            X.1EPU r2 = r5.f11744m
            r3.c = r2
            X.0kiO r1 = r3.b
            boolean r0 = r1 instanceof X.C161P
            if (r0 == 0) goto L4e
            r1.x = r2
        L4e:
            r3.setOnItemClickListener(r5)
        L51:
            return r4
        L52:
            X.16Ji r3 = new X.16Ji
            android.content.Context r0 = r5.getContext()
            r3.<init>(r0, r2, r1, r5)
            goto L27
        L5c:
            boolean r0 = r2.isFromLive()
            if (r0 == 0) goto L7a
            r1 = 4
        L63:
            boolean r0 = r2.isFromNewLive()
            if (r0 != 0) goto L6f
            boolean r0 = r2.isFromHalfScreenPanel()
            if (r0 == 0) goto L70
        L6f:
            r1 = 6
        L70:
            X.16Ji r3 = new X.16Ji
            android.content.Context r0 = r5.getContext()
            r3.<init>(r0, r2, r1, r5)
            goto L27
        L7a:
            r1 = 0
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.search.location.PoiLocationSearchLayoutContainerView.LJIILLIIL(int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0024 A[PHI: r7
      0x0024: PHI (r7v3 boolean) = (r7v1 boolean), (r7v0 boolean) binds: [B:23:0x0038, B:18:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C08NB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(int r10, com.ss.android.ugc.aweme.poi.model.PoiStruct r11) {
        /*
            r9 = this;
            X.16JS r2 = new X.16JS
            r1 = 0
            if (r11 == 0) goto L3f
            java.lang.String r3 = r11.poiId
        L7:
            com.ss.android.ugc.aweme.poi.bean.SearchTab r4 = com.ss.android.ugc.aweme.poi.bean.SearchTab.Location
            r5 = 0
            if (r11 == 0) goto L3d
            int r0 = r11.spuCount
        Le:
            r7 = 1
            if (r0 <= 0) goto L3b
            if (r11 == 0) goto L1d
            java.lang.String r0 = r11.searchRightConf
            if (r0 == 0) goto L1d
            int r0 = r0.length()
            if (r0 != 0) goto L3b
        L1d:
            r6 = 1
        L1e:
            if (r11 == 0) goto L37
            boolean r0 = r11.isCps
            if (r0 != r7) goto L37
        L24:
            java.lang.String r1 = r11.searchRightConf
        L26:
            boolean r8 = X.C041T.LIZ(r1)
            r2.<init>(r3, r4, r5, r6, r7, r8)
            java.lang.String r1 = r2.LIZ
            org.json.JSONObject r0 = r2.toJson()
            X.C1002310c54.LIZLLL(r1, r0)
            return
        L37:
            r7 = 0
            if (r11 == 0) goto L26
            goto L24
        L3b:
            r6 = 0
            goto L1e
        L3d:
            r0 = 0
            goto Le
        L3f:
            r3 = r1
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.search.location.PoiLocationSearchLayoutContainerView.LJIIJJI(int, com.ss.android.ugc.aweme.poi.model.PoiStruct):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PoiLocationSearchLayoutContainerView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = 0;
        this.e = new SparseArray<>();
        this.g = "";
        this.h = true;
        this.f11744m = new C1EPU(SearchTab.Location);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d28b9, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_e_res_0x7f0a84cd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_g_res_0x7f0a84cf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (PoiSearchBarView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_f_res_0x7f0a84ce);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (PoiListBannerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
