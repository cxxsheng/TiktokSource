package com.ss.android.ugc.aweme.viewbinder;

import X.C1141870fiA;
import X.C1142210fii;
import X.C1142230fik;
import X.C964290b5k;
import android.app.Dialog;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialog;
import com.ss.android.ugc.aweme.utils.PolarisUtilsKt;
import com.ss.android.ugc.aweme.viewbinder.EcommerceDownload;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class EcommerceDownload {
    public final Dialog LIZ;
    public final C1141870fiA LIZIZ;
    public final Function0<Unit> LIZJ;
    public int LIZLLL;
    public Long LJ;

    public final void LIZIZ() {
        C964290b5k c964290b5kLJIIJ;
        String strLIZIZ;
        List<C1142230fik> listLJI;
        String strLIZIZ2;
        ArrayList<String> arrayList = new ArrayList<>();
        this.LJ = Long.valueOf(System.currentTimeMillis());
        C1142210fii c1142210fiiLJIIIIZZ = this.LIZIZ.LJIIIIZZ();
        if (c1142210fiiLJIIIIZZ != null && (strLIZIZ2 = c1142210fiiLJIIIIZZ.LIZIZ()) != null) {
            arrayList.add(strLIZIZ2);
        }
        C1142210fii c1142210fiiLJIIIIZZ2 = this.LIZIZ.LJIIIIZZ();
        if (c1142210fiiLJIIIIZZ2 != null && (listLJI = c1142210fiiLJIIIIZZ2.LJI()) != null) {
            Iterator<C1142230fik> it = listLJI.iterator();
            while (it.hasNext()) {
                String strLIZ = it.next().LIZ();
                if (strLIZ != null) {
                    arrayList.add(strLIZ);
                }
            }
        }
        C1142210fii c1142210fiiLJIIIIZZ3 = this.LIZIZ.LJIIIIZZ();
        if (c1142210fiiLJIIIIZZ3 != null && (c964290b5kLJIIJ = c1142210fiiLJIIIIZZ3.LJIIJ()) != null && (strLIZIZ = c964290b5kLJIIJ.LIZIZ()) != null) {
            arrayList.add(strLIZIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startImageDownload is called, urlList = ");
        sb.append(arrayList);
        sb.append(", ecommerceInfo is ");
        sb.append(this.LIZIZ.LJIIIIZZ());
        ALog.d("EcommerceDownload", StringBuilderCache.release(sb));
        LIZ(0, arrayList);
    }

    public EcommerceDownload(BigRedPacketDialog dialog, C1141870fiA data) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = dialog;
        this.LIZIZ = data;
        this.LIZJ = null;
    }

    public final void LIZ(final int i, final ArrayList<String> arrayList) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadImage is called, index is ");
        sb.append(i);
        ALog.d("EcommerceDownload", StringBuilderCache.release(sb));
        if (i >= arrayList.size()) {
            Long l = this.LJ;
            if (l != null) {
                long jLongValue = l.longValue();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("time_duration", System.currentTimeMillis() - jLongValue);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ecommerce_images_download_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.viewbinder.EcommerceDownload", "com.ss.android.ugc.aweme.viewbinder.EcommerceDownload", "downloadImage", "(ILjava/util/ArrayList;)V", "0");
            }
            ALog.d("EcommerceDownload", "Images has downloaded. Dialog is ready to show");
            PolarisUtilsKt.LIZ(new ALambdaS851S0100000_20(this, 811));
            return;
        }
        String str = arrayList.get(i);
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        String str2 = str;
        if (!TextUtils.isEmpty(FrescoHelper.getImageFilePath(str2))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Image is cached, url = ");
            sb2.append(str2);
            ALog.d("EcommerceDownload", StringBuilderCache.release(sb2));
            LIZ(i + 1, arrayList);
            return;
        }
        FrescoHelper.LJIJI(str2, new BaseRequestListener() { // from class: X.0fil
            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestCancellation(String str3) {
                this.LIZ.LIZ(i + 1, arrayList);
            }

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestSuccess(ImageRequest imageRequest, String str3, boolean z) {
                EcommerceDownload ecommerceDownload = this.LIZ;
                ecommerceDownload.LIZLLL = 0;
                ecommerceDownload.LIZ(i + 1, arrayList);
            }

            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestFailure(ImageRequest imageRequest, String str3, Throwable th, boolean z) {
                EcommerceDownload ecommerceDownload = this.LIZ;
                int i2 = ecommerceDownload.LIZLLL;
                if (i2 < 2) {
                    ecommerceDownload.LIZLLL = i2 + 1;
                    ecommerceDownload.LIZ(i, arrayList);
                } else {
                    ecommerceDownload.LIZ(i + 1, arrayList);
                }
            }
        });
    }
}
