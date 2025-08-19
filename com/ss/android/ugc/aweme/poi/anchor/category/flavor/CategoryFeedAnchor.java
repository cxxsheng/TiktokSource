package com.ss.android.ugc.aweme.poi.anchor.category.flavor;

import X.AnonymousClass1689;
import X.C1002310c54;
import X.C1014680cP1;
import X.C1354850lFg;
import X.C163C;
import X.C167H;
import X.C168Y;
import X.C1690690tzM;
import X.C16A4;
import X.C16A6;
import X.C16AX;
import X.C16B1;
import X.C16BC;
import X.C1907590zdC;
import X.C207688168t;
import X.C207708169n;
import X.C207713169s;
import X.C207715169u;
import X.C998680bzD;
import X.InterfaceC1914730zoi;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.VideoScaleServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.poi.PoiOpenPageServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.category.CategoryAnchor;
import com.ss.android.ugc.aweme.poi.anchor.category.event.EventHelper;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel;
import com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.ugc.aweme.DcmInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class CategoryFeedAnchor extends CategoryAnchor {
    public final C207713169s F;
    public C1907590zdC G;

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final AnonymousClass1689<C16A6> LJJIZ() {
        return this.F;
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIJIIJIL() throws JSONException {
        LJJJI("leave");
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public final void LJ() throws JSONException {
        super.LJ();
        C1907590zdC c1907590zdC = this.G;
        if (c1907590zdC != null) {
            c1907590zdC.LIZJ();
        }
        LJJJI("slide");
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJIJI() {
        LIZLLL(0L);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIL() {
        ALog.d("Poi-Anchor", "shrinkPoiAnchor");
        LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.category.CategoryAnchor, com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public final void onDestroyView() {
        super.onDestroyView();
        C1907590zdC c1907590zdC = this.G;
        if (c1907590zdC != null) {
            c1907590zdC.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public final void LIZLLL() {
        super.LIZLLL();
        if (this.D != null) {
            ViewGroup viewGroup = this.a;
            Window window = this.D.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            C1907590zdC c1907590zdC = new C1907590zdC("life_category_anchor", viewGroup, window, 0L, 0, 0.0f, false, null, false, 2040);
            this.G = c1907590zdC;
            C998680bzD c998680bzD = C998680bzD.LIZ;
            ViewGroup viewGroup2 = this.a;
            Activity activity = this.D;
            Aweme aweme = this.n;
            String str = this.b;
            c998680bzD.getClass();
            C998680bzD.LIZ(viewGroup2, activity, aweme, c1907590zdC, str, "feed");
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.category.CategoryAnchor, com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIIZ() throws JSONException {
        PoiViewModel poiViewModel;
        MutableLiveData<C207715169u> mutableLiveData;
        C207715169u value;
        DcmInfo dcmInfo;
        super.LJJIIZ();
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL().isSearchAddGeneralMobForVideo() && Intrinsics.areEqual("search_result", LJJIFFI().e)) {
            C207688168t c207688168t = new C207688168t("general_click");
            c207688168t.LJI(LJJIFFI().e, "event_type");
            c207688168t.LJI(LJJIFFI().b, "request_id");
            c207688168t.LJFF(new C1354850lFg(this.D, LJJIFFI().d, LJJIFFI().e));
            String dcm = null;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d62355", null);
            btmItemBuilder.withPageFinder(PageFinder.via((View) this.a));
            c207688168t.LJI(btmItemBuilder.obtainEventBtmParams(), "btm_id");
            Aweme aweme = LJJIFFI().d;
            if (aweme != null && (dcmInfo = aweme.getDcmInfo()) != null) {
                dcm = dcmInfo.getDcm();
            }
            c207688168t.LJI(dcm, "dcm");
            C16B1 c16b1LJJIFFI = LJJIFFI();
            if ((c16b1LJJIFFI instanceof PoiViewModel) && (poiViewModel = (PoiViewModel) c16b1LJJIFFI) != null && (mutableLiveData = poiViewModel.j) != null && (value = mutableLiveData.getValue()) != null && value.LJIIJJI != null) {
                c207688168t.LJ(1, "if_new_type");
            }
            if (this.e == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                c207688168t.LJI("title_toast", "show_from");
            }
            PhotosService.LIZIZ.LJJLIIIJJIZ(this.d, new CategoryFeedAnchor$mobGeneralClick$1(c207688168t));
            c207688168t.LJI(LJJIFFI().d, "aweme");
            c207688168t.LJI(LJJIFFI(), "poi_view_model");
            c207688168t.LJI(this.D, "activity");
            c207688168t.LJI(LJIJJ(), "poi_event_helper");
            c207688168t.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.category.CategoryAnchor, com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIJ() throws JSONException {
        PoiViewModel poiViewModel;
        MutableLiveData<C207715169u> mutableLiveData;
        C207715169u value;
        super.LJJIJ();
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL().isSearchAddGeneralMobForVideo() && Intrinsics.areEqual("search_result", LJJIFFI().e)) {
            C207688168t c207688168t = new C207688168t("general_show");
            c207688168t.LJI(LJJIFFI(), "poi_view_model");
            c207688168t.LJFF(new C1354850lFg(this.D, LJJIFFI().d, LJJIFFI().e));
            c207688168t.LJI(this.D, "activity");
            c207688168t.LJI(LJIJJ(), "poi_event_helper");
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d62355", null);
            btmItemBuilder.withPageFinder(PageFinder.via((View) this.a));
            c207688168t.LJI(btmItemBuilder.obtainEventBtmParams(), "btm_id");
            C16B1 c16b1LJJIFFI = LJJIFFI();
            if ((c16b1LJJIFFI instanceof PoiViewModel) && (poiViewModel = (PoiViewModel) c16b1LJJIFFI) != null && (mutableLiveData = poiViewModel.j) != null && (value = mutableLiveData.getValue()) != null && value.LJIIJJI != null) {
                c207688168t.LJ(1, "if_new_type");
            }
            if (this.e == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                c207688168t.LJI("title_toast", "show_from");
            }
            PhotosService.LIZIZ.LJJLIIIJJIZ(this.d, new CategoryFeedAnchor$mobGeneralShow$1(c207688168t));
            c207688168t.LJI(LJJIFFI().d, "aweme");
            c207688168t.LJI(LJJIFFI().e, "event_type");
            c207688168t.LJI(LJJIFFI().b, "request_id");
            c207688168t.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.category.CategoryAnchor, com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor
    public final void LJJIII(C16AX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJ(LJJIFFI().Zk1(event));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new anchor event:");
        sb.append(event);
        ALog.d("Poi-Anchor", StringBuilderCache.release(sb));
    }

    public final void LJJJI(String reason) throws JSONException {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!LJJIIJZLJL()) {
            C16A4 c16a4 = this.F.k.g;
            Long lValueOf = null;
            if (c16a4 != null) {
                boolValueOf = Boolean.valueOf(c16a4.LIZIZ);
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && !this.f11659m) {
                this.f11659m = true;
                JSONObject jSONObject = new JSONObject();
                if (this.F.k.e) {
                    jSONObject.put("status", "success");
                    C16A4 c16a42 = this.F.k.g;
                    if (c16a42 != null) {
                        lValueOf = Long.valueOf(c16a42.LIZJ);
                    }
                    jSONObject.put("show_time", lValueOf);
                } else {
                    jSONObject.put("status", "fail");
                    jSONObject.put("fail_reason", reason);
                }
                EventHelper eventHelperLJIJJ = LJIJJ();
                eventHelperLJIJJ.getClass();
                JSONObject jSONObjectLIZJ = eventHelperLJIJJ.LIZJ();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectLIZJ.put(next, jSONObject.get(next));
                }
                C207708169n c207708169n = eventHelperLJIJJ.LJI;
                eventHelperLJIJJ.LIZ(c207708169n.d, c207708169n.e, new C168Y("", jSONObjectLIZJ));
                C1002310c54.LIZLLL("life_anchor_text_type_show_status", jSONObjectLIZJ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) throws JSONException {
        IPoiOpenPageService iPoiOpenPageServiceLJIIJJI;
        String str;
        AnchorInfo anchorInfo;
        JSONObject jSONObjectLIZ;
        Iterator<String> itKeys;
        JSONObject jSONObject;
        String str2;
        String enterMethodValue;
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        HashMap<String, String> map;
        String enterMethodValue2;
        FeedParam feedParamLJJ3;
        super.onClick(view);
        Activity activity = this.D;
        if (activity == null || this.n == null || (iPoiOpenPageServiceLJIIJJI = PoiOpenPageServiceImpl.LJIIJJI()) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        if (Intrinsics.areEqual(this.b, "scan")) {
            linkedHashMap.put("enter_from", this.b);
            VideoItemParams videoItemParams = this.c;
            if (videoItemParams == null || (feedParamLJJ3 = videoItemParams.LJJ()) == null || (enterMethodValue2 = feedParamLJJ3.getEnterMethodValue()) == null) {
                enterMethodValue2 = "";
            }
            linkedHashMap.put("enter_method", enterMethodValue2);
        }
        String strLJI = C163C.LJI(activity, this.c);
        if (strLJI != null) {
            linkedHashMap.put("enter_method", strLJI);
            String str3 = this.b;
            if (str3 == null) {
                str3 = "";
            }
            linkedHashMap.put("enter_from", str3);
        }
        VideoItemParams videoItemParams2 = this.c;
        Fragment fragment = null;
        String string = null;
        if (videoItemParams2 != null && (feedParamLJJ2 = videoItemParams2.LJJ()) != null && (map = feedParamLJJ2.logExtra) != null) {
            str = map.get("life_extra_info");
        } else {
            str = null;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject = new JSONObject(str);
            } else {
                jSONObject = new JSONObject();
            }
            if (Intrinsics.areEqual(this.b, "scan")) {
                VideoItemParams videoItemParams3 = this.c;
                if (videoItemParams3 != null && (feedParamLJJ = videoItemParams3.LJJ()) != null) {
                    enterMethodValue = feedParamLJJ.getEnterMethodValue();
                } else {
                    enterMethodValue = null;
                }
                jSONObject.put("ppre_method", enterMethodValue);
            }
            Aweme aweme = this.n;
            if (aweme != null && (str2 = aweme.respFrom) != null) {
                jSONObject.put("resp_from", str2);
            }
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.cat.fla4.cat13", "bulifexi", "java/lang/Exception", ProfileManager.VERSION);
        }
        linkedHashMap.put("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        String strLJII = C163C.LJII(activity, this.n, this.b);
        if (strLJII != null) {
            JSONObject jSONObject2 = new JSONObject();
            C163C.LJIIJJI(strLJII, jSONObject2);
            String str4 = (String) linkedHashMap.get("life_extra_info");
            if (str4 != null) {
                C163C.LJIIJJI(str4, jSONObject2);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            linkedHashMap.put("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        }
        String strLJIIIIZZ = C163C.LJIIIIZZ(activity, this.n, this.b);
        if (strLJIIIIZZ != null) {
            C163C.LJIIL(strLJIIIIZZ, linkedHashMap);
        }
        String str5 = this.b;
        if (LJJIFFI().al1(this.d)) {
            String strDl1 = LJJIFFI().dl1();
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = LJJIFFI().b;
            if (jSONObject4 != null && jSONObject4.has("nearby_track_params")) {
                JSONObject jSONObject5 = LJJIFFI().b;
                if (jSONObject5 != null) {
                    string = JSONObjectProtectorUtils.getString(jSONObject5, "nearby_track_params");
                }
                if (!TextUtils.isEmpty(string) && (jSONObjectLIZ = C1014680cP1.LIZ(string)) != null && (itKeys = jSONObjectLIZ.keys()) != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject3.put(next, JSONObjectProtectorUtils.getString(jSONObjectLIZ, next));
                    }
                }
            }
            String strLIZLLL = C167H.LIZLLL(MapsKt__MapsKt.hashMapOf(TuplesKt.to("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3))));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strDl1);
            sb.append("&trace_session_id=");
            sb.append(strLIZLLL);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                if (str5 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("&native_enter_from=");
                    sb2.append(str5);
                    strRelease = StringBuilderCache.release(sb2);
                }
                SmartRouter.buildRoute(activity, (((strRelease + "&native_enter_click_type=feed_anchor") + "&video_progress=" + ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition()) + "&video_full_time=" + ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration()) + "&enter_method=from_pic_detail").open();
                return;
            }
            return;
        }
        Aweme aweme2 = this.n;
        if (aweme2 != null) {
            anchorInfo = aweme2.getAnchorInfo();
        } else {
            anchorInfo = null;
        }
        Aweme aweme3 = this.n;
        final FeedItemFragmentVM feedItemFragmentVMLJIJJLI = LJIJJLI();
        final VideoItemParams videoItemParams4 = this.c;
        OnShowHeightChangeListener onShowHeightChangeListener = new OnShowHeightChangeListener(videoItemParams4, feedItemFragmentVMLJIJJLI) { // from class: X.19XZ
            public final FeedItemFragmentVM a;
            public final VideoItemParams b;
            public final VideoScalingParams c = new VideoScalingParams(0.0f, 0.0f, 0, null, 96);
            public final C21588719Uc d = new C21588719Uc(0.0f, 0.0f, PanelType.POI);

            @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
            public final void ps(float f, float f2, float f3) {
            }

            @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
            public final void XH(boolean z) {
                OnShowHeightChangeListener.DefaultImpls.onFullScreenChange(this, z);
            }

            {
                this.a = feedItemFragmentVMLJIJJLI;
                this.b = videoItemParams4;
            }

            @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
            public final void onShowHeightChange(float f, float f2) {
                MutableLiveData<VideoScalingParams> mutableLiveData;
                if (GeneralVideoScalingSettings.LIZ()) {
                    C21588719Uc c21588719Uc = this.d;
                    c21588719Uc.LIZ = f;
                    c21588719Uc.LIZIZ = f2;
                    c21588719Uc.LIZLLL = C14HE.LJIJ;
                    VideoItemParams videoItemParams5 = this.b;
                    if (videoItemParams5 != null) {
                        VideoScaleServiceImpl.LIZ().startScaleVideo(videoItemParams5, this.d);
                        return;
                    }
                    return;
                }
                VideoScalingParams videoScalingParams = this.c;
                videoScalingParams.LIZ = f;
                videoScalingParams.LIZIZ = f2;
                videoScalingParams.LIZJ = C14HE.LJIJ;
                videoScalingParams.LJFF = false;
                videoScalingParams.LJI = true;
                videoScalingParams.LIZ(PhotoScaleScene.POI);
                FeedItemFragmentVM feedItemFragmentVM = this.a;
                if (feedItemFragmentVM == null || (mutableLiveData = feedItemFragmentVM.d5) == null) {
                    return;
                }
                mutableLiveData.setValue(this.c);
            }
        };
        InterfaceC1914730zoi c16bc = new C16BC(this.c);
        Long lValueOf = Long.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition());
        Long lValueOf2 = Long.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration());
        VideoItemParams videoItemParams5 = this.c;
        if (videoItemParams5 != null) {
            fragment = videoItemParams5.fragment;
        }
        iPoiOpenPageServiceLJIIJJI.LIZLLL(activity, anchorInfo, aweme3, onShowHeightChangeListener, c16bc, Boolean.FALSE, linkedHashMap, str5, "feed_anchor", lValueOf, lValueOf2, false, fragment);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryFeedAnchor(ViewGroup parent, Activity activity, String str) {
        super(parent, activity, str);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.F = new C207713169s(parent, this, LJJIFFI(), LJIJJ());
    }
}
