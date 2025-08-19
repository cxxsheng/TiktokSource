package com.ss.android.ugc.aweme.poi.photodraweeview.indicator;

import X.AnonymousClass1664;
import X.C0XNL;
import X.C1002310c54;
import X.C1490070olm;
import X.C165W;
import X.C167H;
import X.C16GV;
import X.C20787816Gb;
import X.C790550Ut0;
import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoPreviewModel;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class GoodsDetailPreviewDecorateView extends C16GV implements AnonymousClass1664 {
    public C20787816Gb k;
    public C790550Ut0 l;

    @Override // X.C16GV, com.bytedance.photodraweeview.IIndicatorView
    public final void Ey(TransitionPagerAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoodsDetailPreviewDecorateView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C16GV, com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionBegin(int i) {
        C790550Ut0 c790550Ut0;
        super.onTransitionBegin(i);
        if (i == 0 && (c790550Ut0 = this.l) != null) {
            c790550Ut0.LIZ("animation_start");
        }
    }

    @Override // X.C16GV, com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionEnd(int i) {
        super.onTransitionEnd(i);
        if (i == 0) {
            C790550Ut0 c790550Ut0 = this.l;
            if (c790550Ut0 != null) {
                c790550Ut0.LIZ("animation_end");
            }
            C790550Ut0 c790550Ut02 = this.l;
            if (c790550Ut02 != null) {
                c790550Ut02.LIZIZ();
            }
        }
    }

    @Override // X.C16GV, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho1.ind1.GoodsDetailPreviewDecorateView", "com_ss_android_ugc_aweme_poi_photodraweeview_indicator_GoodsDetailPreviewDecorateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AnonymousClass1664
    public final void LIZIZ(int i) {
        int size;
        String traceSessionId;
        Integer numValueOf;
        AlbumPageInfo albumPageInfo;
        List<PhotoData> photoData;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        String str;
        AlbumPageInfo albumPageInfo2;
        List<PhotoData> photoData2;
        C20787816Gb c20787816Gb = this.k;
        if (c20787816Gb != null && (albumPageInfo2 = c20787816Gb.LIZJ) != null && (photoData2 = albumPageInfo2.getPhotoData()) != null) {
            size = photoData2.size();
        } else {
            size = 0;
        }
        if (i >= size) {
            return;
        }
        PhotoPreviewModel model = getModel();
        if (model == null || (traceSessionId = model.getTraceSessionId()) == null) {
            traceSessionId = "";
        }
        C20787816Gb c20787816Gb2 = this.k;
        String str2 = null;
        if (c20787816Gb2 != null && (map2 = c20787816Gb2.LJIIIZ) != null && (str = map2.get("tab_order")) != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(str));
        } else {
            numValueOf = null;
        }
        C20787816Gb c20787816Gb3 = this.k;
        if (c20787816Gb3 != null && (map = c20787816Gb3.LJIIIZ) != null) {
            str2 = map.get("tab_name");
        }
        C20787816Gb c20787816Gb4 = this.k;
        if (c20787816Gb4 != null && (albumPageInfo = c20787816Gb4.LIZJ) != null && (photoData = albumPageInfo.getPhotoData()) != null) {
            photoData.get(i);
        }
        C1490070olm.LIZIZ(traceSessionId, numValueOf, str2, i);
        LJFF(i);
    }

    public final void LJFF(int i) {
        String traceSessionId;
        Integer numValueOf;
        AlbumPageInfo albumPageInfo;
        List<PhotoData> photoData;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        String str;
        PhotoPreviewModel model = getModel();
        if (model == null || (traceSessionId = model.getTraceSessionId()) == null) {
            traceSessionId = "";
        }
        C20787816Gb c20787816Gb = this.k;
        String str2 = null;
        if (c20787816Gb != null && (map2 = c20787816Gb.LJIIIZ) != null && (str = map2.get("tab_order")) != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(str));
        } else {
            numValueOf = null;
        }
        C20787816Gb c20787816Gb2 = this.k;
        if (c20787816Gb2 != null && (map = c20787816Gb2.LJIIIZ) != null) {
            str2 = map.get("tab_name");
        }
        C20787816Gb c20787816Gb3 = this.k;
        if (c20787816Gb3 != null && (albumPageInfo = c20787816Gb3.LIZJ) != null && (photoData = albumPageInfo.getPhotoData()) != null) {
            photoData.get(i);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        JSONObject jSONObjectLJ = C167H.LJ(traceSessionId);
        if (jSONObjectLJ != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C1490070olm.LIZ(eventMapBuilderNewBuilder, jSONObjectLJ);
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C1490070olm.LIZ(eventMapBuilderNewBuilder, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.al.uti.cus14", "mspoipicope1", "org/json/JSONException", ProfileManager.VERSION);
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", "album_page");
        eventMapBuilderNewBuilder.appendParam("enter_method", "slide_album_pic");
        eventMapBuilderNewBuilder.appendParam("tab_order", numValueOf);
        eventMapBuilderNewBuilder.appendParam("tab_name", str2);
        eventMapBuilderNewBuilder.appendParam("pic_location", i);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("show_poi_pic_operation", mapBuilder);
    }

    @Override // X.C16GV, com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i, boolean z) {
        super.onPageSelected(i, z);
    }

    @Override // X.C16GV, com.bytedance.photodraweeview.IIndicatorView
    public final void Gp(int i, TransitionPagerAdapter<?> adapter) {
        C165W c165w;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if ((adapter instanceof C165W) && (c165w = (C165W) adapter) != null) {
            c165w.u = new ALambdaS926S0100000_42(this, 403);
        }
    }

    @Override // X.C16GV
    public final void LIZLLL(PhotoPreviewModel model, C20787816Gb data, PoiPreviewDialog poiPreviewDialog) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(data, "data");
        LIZJ(model, poiPreviewDialog);
        this.k = data;
        this.l = data.LJIIIIZZ;
        poiPreviewDialog.setOnPoiPageSelectedListener(this);
        if (data.LIZIZ == 0) {
            LJFF(data.LJIILIIL);
        }
    }
}
