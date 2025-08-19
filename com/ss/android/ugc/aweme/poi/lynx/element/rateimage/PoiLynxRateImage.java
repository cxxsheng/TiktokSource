package com.ss.android.ugc.aweme.poi.lynx.element.rateimage;

import X.C165W;
import X.C16G3;
import X.C16G4;
import X.C207595165e;
import X.C790550Ut0;
import Y.ASListenerS30S0100000_42;
import android.content.Context;
import android.view.View;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.ui.image.FrescoImageView;
import com.lynx.tasm.ui.image.UIImage;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.photodraweeview.PoiMultiPreviewDialog;
import com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog;
import com.ss.android.ugc.aweme.poi.photodraweeview.indicator.LifeServiceMultiCommentLynxIndicatorView;
import com.ss.android.ugc.aweme.poi.photodraweeview.indicator.LifeServiceRateLynxIndicatorView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiLynxRateImage extends UIImage<FrescoImageView> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiLynxRateImage(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public final void open(ReadableMap params) {
        HashMap<String, Object> mapAsHashMap;
        LifeServiceRateLynxIndicatorView lifeServiceRateLynxIndicatorView;
        ArrayList<Object> arrayListAsArrayList;
        C207595165e c207595165e;
        String string;
        ArrayList<Object> arrayListAsArrayList2;
        Object next;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getBoolean("enable_multi_comments", false) && (string = params.getString("selected_rate_id")) != null) {
            int i = params.getInt("selected_material_index", 0);
            String str = "";
            String string2 = params.getString("lynx_url", "");
            ReadableArray array = params.getArray("comment_list");
            if (array != null && (arrayListAsArrayList2 = array.asArrayList()) != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<Object> it = arrayListAsArrayList2.iterator();
                while (it.hasNext()) {
                    Object next2 = it.next();
                    if (next2 instanceof String) {
                        arrayList.add(next2);
                    }
                }
                List listLJ = RatePicturePreviewDataHelper.LJ(arrayList);
                List listLIZIZ = RatePicturePreviewDataHelper.LIZIZ(listLJ);
                List<C16G3> listLIZ = RatePicturePreviewDataHelper.LIZ(0, listLJ);
                Iterator it2 = ((ArrayList) listLIZ).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((C16G3) next).LIZIZ.LIZIZ, string)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C16G3 c16g3 = (C16G3) next;
                if (c16g3 != null) {
                    C165W c165w = new C165W(listLIZIZ, null, null, null, false, null, null, null, 2046);
                    LynxContext mContext = this.mContext;
                    Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
                    PoiMultiPreviewDialog poiMultiPreviewDialog = new PoiMultiPreviewDialog(mContext, c165w, listLIZ, true, R.drawable.__res_0x7f084d2d, null, null);
                    Context context = poiMultiPreviewDialog.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    LifeServiceMultiCommentLynxIndicatorView lifeServiceMultiCommentLynxIndicatorView = new LifeServiceMultiCommentLynxIndicatorView(context);
                    lifeServiceMultiCommentLynxIndicatorView.setPosition(i);
                    lifeServiceMultiCommentLynxIndicatorView.setLynxUrl(string2);
                    lifeServiceMultiCommentLynxIndicatorView.setPerfMonitor(new C790550Ut0("poi_ugc_photo_preview_lynx"));
                    lifeServiceMultiCommentLynxIndicatorView.LIZLLL(listLIZ, c16g3);
                    poiMultiPreviewDialog.addIndicatorView(lifeServiceMultiCommentLynxIndicatorView);
                    poiMultiPreviewDialog.setOnDismiss(new ALambdaS567S0200000_42(poiMultiPreviewDialog, lifeServiceMultiCommentLynxIndicatorView, 40));
                    poiMultiPreviewDialog.addRecyclerViewOnScrollListener(new ASListenerS30S0100000_42(lifeServiceMultiCommentLynxIndicatorView, 15));
                    String string3 = params.getString("containerID");
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    poiMultiPreviewDialog.setHostContainerID(string3);
                    poiMultiPreviewDialog.setGetLynxIndicatorID(new ALambdaS873S0100000_42(lifeServiceMultiCommentLynxIndicatorView, 471));
                    poiMultiPreviewDialog.setHasMore(params.getBoolean("has_more"));
                    poiMultiPreviewDialog.setHasPrevious(params.getBoolean("has_previous"));
                    poiMultiPreviewDialog.setPreloadThreshold(params.getInt("preload_threshold", 0));
                    String string4 = params.getString("load_more");
                    if (string4 != null) {
                        str = string4;
                    }
                    poiMultiPreviewDialog.setLoadMore(str);
                    int i2 = i + c16g3.LIZ;
                    View mView = this.mView;
                    Intrinsics.checkNotNullExpressionValue(mView, "mView");
                    poiMultiPreviewDialog.showAnimated(i2, mView);
                }
            }
        }
        String string5 = params.getString("rate_id");
        int i3 = params.getInt("selected_index");
        String string6 = params.getString("lynx_url");
        String string7 = params.getString("raw_data");
        List<String> list = RatePicturePreviewDataHelper.LIZ;
        ReadableMap map = params.getMap("track_params");
        if (map != null) {
            mapAsHashMap = map.asHashMap();
        } else {
            mapAsHashMap = null;
        }
        Map mapLIZLLL = RatePicturePreviewDataHelper.LIZLLL(mapAsHashMap);
        ArrayList arrayList2 = new ArrayList();
        ArrayList<Object> arrayList3 = params.getArray("photo_list").toArrayList();
        Intrinsics.checkNotNullExpressionValue(arrayList3, "toArrayList(...)");
        ArrayList arrayList4 = new ArrayList();
        Iterator<Object> it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            Object next3 = it3.next();
            if (next3 instanceof String) {
                arrayList4.add(next3);
            }
        }
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            arrayList2.add(new C207595165e(0, 0L, (String) it4.next(), 0, 0, null, null, null, 508));
        }
        ReadableArray array2 = params.getArray("media_type_list");
        if (array2 != null && (arrayListAsArrayList = array2.asArrayList()) != null) {
            ArrayList arrayList5 = new ArrayList();
            Iterator<Object> it5 = arrayListAsArrayList.iterator();
            while (it5.hasNext()) {
                Object next4 = it5.next();
                if (next4 instanceof Double) {
                    arrayList5.add(next4);
                }
            }
            Iterator<Integer> it6 = CollectionsKt__CollectionsKt.getIndices(arrayList5).iterator();
            while (it6.hasNext()) {
                int iNextInt = ((IntIterator) it6).nextInt();
                double dDoubleValue = ((Number) arrayList5.get(iNextInt)).doubleValue();
                if (dDoubleValue == 0.0d) {
                    C207595165e c207595165e2 = (C207595165e) CollectionsKt___CollectionsKt.getOrNull(arrayList2, iNextInt);
                    if (c207595165e2 != null) {
                        c207595165e2.LIZ = 0;
                    }
                } else if (dDoubleValue == 1.0d && (c207595165e = (C207595165e) CollectionsKt___CollectionsKt.getOrNull(arrayList2, iNextInt)) != null) {
                    c207595165e.LIZ = 4;
                }
            }
        }
        boolean z = false;
        if (params.hasKey("enable_video_preview")) {
            z = params.getBoolean("enable_video_preview");
        }
        C165W c165w2 = new C165W(arrayList2, null, null, null, false, null, null, null, 2046);
        LynxContext mContext2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(mContext2, "mContext");
        PoiPreviewDialog poiPreviewDialog = new PoiPreviewDialog(mContext2, c165w2, true, R.drawable.__res_0x7f084d2d, null, null);
        if (z) {
            Context context2 = poiPreviewDialog.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C16G4 c16g4 = new C16G4(context2);
            c16g4.setRateId(string5);
            c16g4.setPosition(i3);
            c16g4.setSize(arrayList2.size());
            c16g4.setLynxUrl(string6);
            c16g4.setRawData(string7);
            c16g4.setTrackParams(mapLIZLLL);
            c16g4.setPerfMonitor(new C790550Ut0("poi_ugc_photo_preview_lynx"));
            C16G4.LIZJ(c16g4, arrayList2);
            lifeServiceRateLynxIndicatorView = c16g4;
        } else {
            Context context3 = poiPreviewDialog.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            LifeServiceRateLynxIndicatorView lifeServiceRateLynxIndicatorView2 = new LifeServiceRateLynxIndicatorView(context3);
            lifeServiceRateLynxIndicatorView2.setRateId(string5);
            lifeServiceRateLynxIndicatorView2.setPosition(i3);
            lifeServiceRateLynxIndicatorView2.setSize(arrayList2.size());
            lifeServiceRateLynxIndicatorView2.setLynxUrl(string6);
            lifeServiceRateLynxIndicatorView2.setRawData(string7);
            lifeServiceRateLynxIndicatorView2.setPerfMonitor(new C790550Ut0("poi_ugc_photo_preview_lynx"));
            lifeServiceRateLynxIndicatorView2.D1();
            lifeServiceRateLynxIndicatorView = lifeServiceRateLynxIndicatorView2;
        }
        poiPreviewDialog.addIndicatorView(lifeServiceRateLynxIndicatorView);
        View mView2 = this.mView;
        Intrinsics.checkNotNullExpressionValue(mView2, "mView");
        poiPreviewDialog.showAnimated(i3, mView2);
    }
}
