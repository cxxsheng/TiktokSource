package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.image;

import android.app.Activity;
import android.content.Context;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.service.plug.image.fresco.BdpImageServiceImpl;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.photodraweeview.transition.TransitionPhotoDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.GalleryPreviewParams;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpCustomImageServiceImpl extends BdpImageServiceImpl {

    public static final class a {
    }

    public static final class b implements IPoiService.LongClickListener {
        public final /* synthetic */ BdpImageService.OnLongClickListener LIZ;

        public b(BdpImageService.OnLongClickListener onLongClickListener) {
            this.LIZ = onLongClickListener;
        }

        @Override // com.ss.android.ugc.aweme.poi.service.IPoiService.LongClickListener
        public final void LIZ(TransitionPhotoDraweeView imageView, String imageUri, File file, int i) {
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            Intrinsics.checkNotNullParameter(imageUri, "imageUri");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imageUri: ");
            sb.append(imageUri);
            sb.append(", pos: ");
            sb.append(i);
            sb.append(", onMainThread: ");
            sb.append(BdpPool.isOnMain());
            BdpLogger.d("media_BdpCustomImageServiceImpl", StringBuilderCache.release(sb));
            BdpImageService.OnLongClickListener onLongClickListener = this.LIZ;
            Context context = imageView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            onLongClickListener.onLongClick((Activity) context, imageView, file, imageUri, i);
        }
    }

    @Override // com.bytedance.bdp.service.plug.image.fresco.BdpImageServiceImpl, com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService
    public final boolean startImagePreviewActivity(Activity activity, String str, List<Pair<String, BdpNetHeaders>> list, int i, BdpImageService.OnLongClickListener onLongClickListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        b bVar = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                arrayList.add(pair.getFirst());
                BdpNetHeaders bdpNetHeaders = (BdpNetHeaders) pair.getSecond();
                if (bdpNetHeaders != null) {
                    linkedHashMap.put(pair.getFirst(), MapsKt__MapsKt.toMutableMap(bdpNetHeaders.toMap(true, true)));
                }
            }
        }
        Integer numValueOf = Integer.valueOf(R.style.__res_0x7f120a22);
        if (onLongClickListener != null) {
            bVar = new b(onLongClickListener);
        }
        BdpPool.runOnMain(new ALambdaS538S0200000_13(activity, new GalleryPreviewParams(arrayList, null, linkedHashMap, false, false, true, i, true, numValueOf, null, null, bVar, null, null, null, null, null, null, 259072, null), 48));
        return true;
    }
}
