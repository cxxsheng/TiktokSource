package com.ss.android.ugc.aweme.poi.anchor.poi.flavor;

import X.AnonymousClass1689;
import X.C0CW3;
import X.C1002310c54;
import X.C1029690cnE;
import X.C1140260ffZ;
import X.C1354850lFg;
import X.C168Y;
import X.C16A4;
import X.C16AX;
import X.C16B1;
import X.C1907590zdC;
import X.C193I;
import X.C207688168t;
import X.C207699169e;
import X.C207702169h;
import X.C207707169m;
import X.C207715169u;
import X.C207716169v;
import X.C20774016At;
import X.C777240UUd;
import X.C998680bzD;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ad.locallife.FeedAdsLocalLifeMobServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.poi.ExpandAnchorEvent;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.DcmInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiFeedAnchor extends PoiAnchor<PoiFeedViewController, C207716169v> {
    public final ViewGroup I;

    /* renamed from: J, reason: collision with root package name */
    public C1907590zdC f11662J;

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIJIIJIL() throws JSONException {
        LJJJJLI("leave");
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final C16B1 LJJJ() {
        return new C207716169v(this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final IEvent LJIIZILJ() {
        return new C1029690cnE((PoiViewModel) LJJIFFI());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJIJI() {
        ((PoiFeedViewController) LJJI()).l.LIZLLL(0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIL() {
        ((PoiFeedViewController) LJJI()).l.LJIIJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor
    public final boolean LJJJJJL() {
        return ((PoiFeedViewController) LJJI()).l.e;
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor, com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        C1907590zdC c1907590zdC = this.f11662J;
        if (c1907590zdC != null) {
            c1907590zdC.LIZJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor, com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public final void LJ() throws JSONException {
        super.LJ();
        ((PoiFeedViewController) LJJI()).k.LIZJ();
        C1907590zdC c1907590zdC = this.f11662J;
        if (c1907590zdC != null) {
            c1907590zdC.LIZJ();
        }
        LJJJJLI("slide");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final AnonymousClass1689 LJJIZ() {
        return new PoiFeedViewController(this.D, this.a, this.I, this, (PoiViewModel) LJJIFFI(), LJIJJ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor
    public final C777240UUd LJJJJJ() {
        Integer numValueOf;
        C207699169e c207699169e = ((PoiFeedViewController) LJJI()).k;
        c207699169e.getClass();
        C20774016At c20774016At = c207699169e.f;
        if (c20774016At != null) {
            numValueOf = Integer.valueOf(c20774016At.LIZ);
        } else {
            numValueOf = null;
        }
        return new C777240UUd(numValueOf, c207699169e.j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor, com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public final void LIZLLL() {
        PoiItemAnchorInfo poiItemAnchorInfoFl1;
        super.LIZLLL();
        if (this.D != null) {
            Aweme aweme = this.n;
            if (aweme == null) {
                aweme = ((C207707169m) LJJIFFI()).d;
            }
            ViewGroup viewGroup = this.a;
            Window window = this.D.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            C1907590zdC c1907590zdC = new C1907590zdC("life_poi_anchor", viewGroup, window, 0L, 0, 0.0f, false, null, false, 2040);
            this.f11662J = c1907590zdC;
            C998680bzD c998680bzD = C998680bzD.LIZ;
            ViewGroup viewGroup2 = this.a;
            Activity activity = this.D;
            String str = this.b;
            c998680bzD.getClass();
            C998680bzD.LIZ(viewGroup2, activity, aweme, c1907590zdC, str, "feed");
        }
        PoiViewModel poiViewModel = (PoiViewModel) LJJIFFI();
        if (TextUtils.equals(poiViewModel.e, "dou_discount_video_page") || ((poiItemAnchorInfoFl1 = poiViewModel.fl1()) != null && poiItemAnchorInfoFl1.getExtendTime() == 0)) {
            LJIJI();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor, com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIJ() {
        Map<String, String> trackerData;
        Integer numValueOf;
        PoiViewModel poiViewModel;
        MutableLiveData<C207715169u> mutableLiveData;
        C207715169u value;
        DcmInfo dcmInfo;
        FeedParam feedParamLJJ;
        PoiFeedParam poiFeedParam;
        VideoItemParams videoItemParams = this.c;
        String dcm = null;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null && (poiFeedParam = feedParamLJJ.getPoiFeedParam()) != null) {
            trackerData = poiFeedParam.getTrackerData();
        } else {
            trackerData = null;
        }
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null) {
            numValueOf = Integer.valueOf(videoItemParams2.LJIJ() + 1);
        } else {
            numValueOf = null;
        }
        C207688168t c207688168t = new C207688168t("life_anchor_entrance_show");
        c207688168t.LJI(LJJIFFI(), "poi_view_model");
        c207688168t.LJFF(new C1354850lFg(this.D, ((C207707169m) LJJIFFI()).d, ((C207707169m) LJJIFFI()).e));
        c207688168t.LJI(this.D, "activity");
        c207688168t.LJI(LJIJJ(), "poi_event_helper");
        c207688168t.LJI("old", "anchor_frame");
        c207688168t.LJI(new C0CW3(numValueOf, trackerData), "life_mall_deps");
        c207688168t.LIZJ();
        FeedAdsLocalLifeMobServiceImpl.LJ().LIZLLL(((C207707169m) LJJIFFI()).d);
        if (C193I.LJIIJ(this.n, this.b)) {
            LJJJJLL("anchor_ad_entrance_show");
        }
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL().isSearchAddGeneralMobForVideo() && Intrinsics.areEqual("search_result", ((C207707169m) LJJIFFI()).e)) {
            C207688168t c207688168t2 = new C207688168t("general_show");
            c207688168t2.LJI(LJJIFFI(), "poi_view_model");
            c207688168t2.LJFF(new C1354850lFg(this.D, ((C207707169m) LJJIFFI()).d, ((C207707169m) LJJIFFI()).e));
            c207688168t2.LJI(this.D, "activity");
            c207688168t2.LJI(LJIJJ(), "poi_event_helper");
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d11415", null);
            btmItemBuilder.withPageFinder(PageFinder.via((View) this.a));
            c207688168t2.LJI(btmItemBuilder.obtainEventBtmParams(), "btm_id");
            Aweme aweme = ((C207707169m) LJJIFFI()).d;
            if (aweme != null && (dcmInfo = aweme.getDcmInfo()) != null) {
                dcm = dcmInfo.getDcm();
            }
            c207688168t2.LJI(dcm, "dcm");
            VM vmLJJIFFI = LJJIFFI();
            if ((vmLJJIFFI instanceof PoiViewModel) && (poiViewModel = (PoiViewModel) vmLJJIFFI) != null && (mutableLiveData = poiViewModel.j) != null && (value = mutableLiveData.getValue()) != null && value.LJIIJJI != null) {
                c207688168t2.LJ(1, "if_new_type");
            }
            if (this.e == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                c207688168t2.LJI("title_toast", "show_from");
            }
            PhotosService.LIZIZ.LJJLIIIJJIZ(this.d, new PoiFeedAnchor$mobGeneralShow$1(c207688168t2));
            c207688168t2.LJI(((C207707169m) LJJIFFI()).d, "aweme");
            c207688168t2.LJI(((C207707169m) LJJIFFI()).e, "event_type");
            c207688168t2.LJI(((C207707169m) LJJIFFI()).b, "request_id");
            c207688168t2.LIZJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor, com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIIZ() {
        Map<String, String> trackerData;
        Integer numValueOf;
        Object obj;
        C207702169h c207702169h;
        C207702169h c207702169h2;
        PoiViewModel poiViewModel;
        MutableLiveData<C207715169u> mutableLiveData;
        C207715169u value;
        DcmInfo dcmInfo;
        FeedParam feedParamLJJ;
        PoiFeedParam poiFeedParam;
        super.LJJIIZ();
        VideoItemParams videoItemParams = this.c;
        String dcm = null;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null && (poiFeedParam = feedParamLJJ.getPoiFeedParam()) != null) {
            trackerData = poiFeedParam.getTrackerData();
        } else {
            trackerData = null;
        }
        VideoItemParams videoItemParams2 = this.c;
        if (videoItemParams2 != null) {
            numValueOf = Integer.valueOf(videoItemParams2.LJIJ() + 1);
        } else {
            numValueOf = null;
        }
        C207688168t c207688168t = new C207688168t("life_anchor_entrance_click");
        c207688168t.LJI(LJJIFFI(), "poi_view_model");
        c207688168t.LJFF(new C1354850lFg(this.D, ((C207707169m) LJJIFFI()).d, ((C207707169m) LJJIFFI()).e));
        c207688168t.LJI(this.D, "activity");
        c207688168t.LJI(LJIJJ(), "poi_event_helper");
        c207688168t.LJI("old", "anchor_frame");
        c207688168t.LJI(new C0CW3(numValueOf, trackerData), "life_mall_deps");
        String str = "button";
        if (((PoiFeedViewController) LJJI()).d.kl1() || ((PoiFeedViewController) LJJI()).d.jl1()) {
            c207688168t.LJ(((PoiFeedViewController) LJJI()).j, "is_anchor_icon_change");
            if (((PoiFeedViewController) LJJI()).d.jl1()) {
                if (((C207707169m) LJJIFFI()).i || ((c207702169h2 = ((PoiFeedViewController) LJJI()).i) != null && c207702169h2.s)) {
                    obj = "button";
                } else {
                    obj = "anchor";
                }
                c207688168t.LJI(obj, "icon_click_area");
                C207702169h c207702169h3 = ((PoiFeedViewController) LJJI()).i;
                if (c207702169h3 != null && c207702169h3.s && (c207702169h = ((PoiFeedViewController) LJJI()).i) != null) {
                    c207702169h.s = false;
                }
            }
        }
        c207688168t.LIZJ();
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL().isSearchAddGeneralMobForVideo() && Intrinsics.areEqual("search_result", ((C207707169m) LJJIFFI()).e)) {
            C207688168t c207688168t2 = new C207688168t("general_click");
            c207688168t2.LJI(((C207707169m) LJJIFFI()).e, "event_type");
            c207688168t2.LJI(((C207707169m) LJJIFFI()).b, "request_id");
            c207688168t2.LJFF(new C1354850lFg(this.D, ((C207707169m) LJJIFFI()).d, ((C207707169m) LJJIFFI()).e));
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d11415", null);
            btmItemBuilder.withPageFinder(PageFinder.via((View) this.a));
            c207688168t2.LJI(btmItemBuilder.obtainEventBtmParams(), "btm_id");
            Aweme aweme = ((C207707169m) LJJIFFI()).d;
            if (aweme != null && (dcmInfo = aweme.getDcmInfo()) != null) {
                dcm = dcmInfo.getDcm();
            }
            c207688168t2.LJI(dcm, "dcm");
            VM vmLJJIFFI = LJJIFFI();
            if ((vmLJJIFFI instanceof PoiViewModel) && (poiViewModel = (PoiViewModel) vmLJJIFFI) != null && (mutableLiveData = poiViewModel.j) != null && (value = mutableLiveData.getValue()) != null && value.LJIIJJI != null) {
                c207688168t2.LJ(1, "if_new_type");
            }
            if (this.e == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                c207688168t2.LJI("title_toast", "show_from");
            }
            PhotosService.LIZIZ.LJJLIIIJJIZ(this.d, new PoiFeedAnchor$mobGeneralClick$1(c207688168t2));
            c207688168t2.LJI(((C207707169m) LJJIFFI()).d, "aweme");
            c207688168t2.LJI(LJJIFFI(), "poi_view_model");
            c207688168t2.LJI(this.D, "activity");
            c207688168t2.LJI(LJIJJ(), "poi_event_helper");
            if (((PoiFeedViewController) LJJI()).d.kl1() || ((PoiFeedViewController) LJJI()).d.jl1()) {
                c207688168t2.LJ(((PoiFeedViewController) LJJI()).j, "is_anchor_icon_change");
                if (((PoiFeedViewController) LJJI()).d.jl1()) {
                    if (!((C207707169m) LJJIFFI()).i) {
                        str = "anchor";
                    }
                    c207688168t2.LJI(str, "icon_click_area");
                }
            }
            c207688168t2.LIZJ();
            if (C193I.LJIIJ(this.n, this.b)) {
                LJJJJLL("anchor_ad_entrance_click");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor
    public final JSONObject LJJJJ(Aweme aweme) {
        return super.LJJJJ(aweme);
    }

    @Subscribe
    public final void onReceiverExpandAnchor(ExpandAnchorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.C16CL
    public final void LIZIZ(Object obj) {
        super.LIZIZ(obj);
        if (obj instanceof VideoItemParams) {
            PoiViewModel poiViewModel = (PoiViewModel) LJJIFFI();
            obj.getClass();
            poiViewModel.ll1(null, poiViewModel.d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJII(int i) {
        C207699169e c207699169e = ((PoiFeedViewController) LJJI()).k;
        C20774016At c20774016At = c207699169e.f;
        if (c20774016At == null) {
            if (i == 1 || i == -1) {
                c207699169e.h = true;
                return;
            }
            return;
        }
        if (!c20774016At.LIZJ) {
            return;
        }
        if (i != 1 && i != -1) {
            return;
        }
        c207699169e.LJ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIII(C16AX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1140260ffZ) {
            ((C207716169v) LJJIFFI()).onLiveStatusEvent(((C1140260ffZ) event).LIZJ);
        } else {
            ((PoiFeedViewController) LJJI()).l.LJ(((C207707169m) LJJIFFI()).Zk1(event));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIIJ(float f) {
        C207699169e c207699169e = ((PoiFeedViewController) LJJI()).k;
        C20774016At c20774016At = c207699169e.f;
        if (c20774016At != null && c20774016At.LIZJ) {
            float f2 = c207699169e.g;
            DuxPopoverLayout view = c207699169e.c.getView();
            if ((view != null && view.getVisibility() == 0) || f2 == -1.0f) {
                return;
            }
            if (f2 != -2.0f && f < f2) {
                return;
            }
            c207699169e.LJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJLI(String reason) throws JSONException {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!LJJIIJZLJL()) {
            C16A4 c16a4 = ((PoiFeedViewController) LJJI()).l.g;
            Long lValueOf = null;
            if (c16a4 != null) {
                boolValueOf = Boolean.valueOf(c16a4.LIZIZ);
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && !this.f11659m) {
                this.f11659m = true;
                JSONObject jSONObject = new JSONObject();
                if (((PoiFeedViewController) LJJI()).l.e) {
                    jSONObject.put("status", "success");
                    C16A4 c16a42 = ((PoiFeedViewController) LJJI()).l.g;
                    if (c16a42 != null) {
                        lValueOf = Long.valueOf(c16a42.LIZJ);
                    }
                    jSONObject.put("show_time", lValueOf);
                } else {
                    jSONObject.put("status", "fail");
                    jSONObject.put("fail_reason", reason);
                }
                C1029690cnE c1029690cnELJIJJ = LJIJJ();
                c1029690cnELJIJJ.getClass();
                PoiViewModel poiViewModel = c1029690cnELJIJJ.LJI;
                c1029690cnELJIJJ.LIZ(poiViewModel.d, poiViewModel.e, new C168Y("", jSONObject));
                C1002310c54.LIZLLL("life_anchor_text_type_show_status", jSONObject);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLL(java.lang.String r8) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.n
            if (r0 == 0) goto Ld9
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Ld9
            java.lang.Long r0 = r0.getCreativeId()
            if (r0 == 0) goto Ld9
            r0.longValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.n
            java.lang.String r6 = "anchor_type"
            java.lang.String r5 = ""
            if (r0 == 0) goto Le1
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto Le1
            java.lang.String r1 = r0.getLogExtra()
            if (r1 == 0) goto Le1
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L34
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L34
            java.lang.String r4 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r6)     // Catch: java.lang.Throwable -> L34
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L34
            goto L47
        L34:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.an.p.fla4.poi220"
            java.lang.String r2 = "senadm"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r4)
        L47:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto Ldf
            r4 = r5
        L4e:
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r2 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.n
            r3 = 0
            if (r0 == 0) goto Ldc
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        L5b:
            java.lang.String r0 = "anchor"
            X.12Zc r2 = r2.LJ(r0, r1, r8, r3)
            java.lang.String r1 = r7.b
            java.lang.String r0 = "enter_from"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.n
            if (r0 == 0) goto L72
            java.lang.String r1 = r0.getAuthorUid()
            if (r1 != 0) goto L73
        L72:
            r1 = r5
        L73:
            java.lang.String r0 = "author_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.n
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L88
            java.lang.String r1 = r0.getId()
            if (r1 != 0) goto L89
        L88:
            r1 = r5
        L89:
            java.lang.String r0 = "anchor_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.n
            if (r0 == 0) goto L99
            java.lang.String r0 = r0.getGroupId()
            if (r0 == 0) goto L99
            r5 = r0
        L99:
            java.lang.String r0 = "group_id"
            r2.LIZJ(r5, r0)
            r2.LIZJ(r4, r6)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.n
            if (r0 == 0) goto Lda
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lda
            int r0 = r0.getStock_type()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        Lb3:
            java.lang.String r0 = "stock_type"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.n
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lca
            com.ss.android.ugc.aweme.commercialize.model.AdEventData r0 = r0.getAdEventData()
            if (r0 == 0) goto Lca
            java.lang.String r3 = r0.getHardtosoft()
        Lca:
            java.lang.String r0 = "hardtosoft"
            r2.LIZJ(r3, r0)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "feed_anchor_ad"
            r2.LIZLLL(r0, r1)
            r2.LJIIIZ()
        Ld9:
            return
        Lda:
            r1 = r3
            goto Lb3
        Ldc:
            r1 = r3
            goto L5b
        Ldf:
            if (r4 != 0) goto L4e
        Le1:
            r4 = r5
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.flavor.PoiFeedAnchor.LJJJJLL(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.poi.PoiAnchor, com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) {
        super.LJIILLIIL(jSONObject, aweme);
        EventBusWrapper.register(this);
        getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.169I
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public void onDestroy() {
                this.a.getLifecycle().removeObserver(this);
                EventBusWrapper.unregister(this.a);
                C1907590zdC c1907590zdC = this.a.f11662J;
                if (c1907590zdC != null) {
                    c1907590zdC.LIZJ();
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiFeedAnchor(ViewGroup parent, ViewGroup viewGroup, Activity activity, String eventType) {
        super(parent, activity, eventType);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.I = viewGroup;
    }
}
