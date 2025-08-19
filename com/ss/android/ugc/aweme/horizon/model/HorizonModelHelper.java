package com.ss.android.ugc.aweme.horizon.model;

import X.C0G0D;
import X.C1326000kV9;
import X.C13TW;
import X.C158500cO;
import X.C2226908hE;
import X.InterfaceC20076613aD;
import android.text.TextUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonModelHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(447));

    public static String LIZJ(ImageUrlStruct imageUrlStruct) {
        String uri;
        Video video;
        VideoUrlModel playAddr;
        if (imageUrlStruct == null || (video = imageUrlStruct.video) == null || (playAddr = video.getPlayAddr()) == null || (uri = playAddr.getUri()) == null) {
            uri = "";
        }
        TextUtils.isEmpty(uri);
        return uri;
    }

    public static InterfaceC20076613aD LIZLLL(ImageUrlStruct imageUrlStruct) {
        if (imageUrlStruct != null && imageUrlStruct.video != null) {
            Video video = imageUrlStruct.video;
            Intrinsics.checkNotNull(video);
            return new C13TW(video, null, null);
        }
        return C1326000kV9.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2226908hE LIZ(com.ss.ugc.aweme.ImageUrlStruct r5) {
        /*
            if (r5 == 0) goto L57
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.horizon.model.HorizonModelHelper.LIZ
            java.lang.Object r2 = r0.getValue()
            com.ss.android.ugc.aweme.services.video.IAVPublishService r2 = (com.ss.android.ugc.aweme.services.video.IAVPublishService) r2
            java.lang.String r1 = "horizon_model_helper"
            java.lang.String r0 = r5.uri
            java.lang.String r2 = r2.getLocalImagePath(r1, r0, r5)
            if (r2 == 0) goto L54
            int r0 = r2.length()
            r4 = 1
            r3 = 0
            if (r0 <= 0) goto L54
            r0 = 1
            if (r0 == 0) goto L54
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "file://"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r2 == 0) goto L54
            java.util.List<java.lang.String> r1 = r5.urlList
            if (r1 == 0) goto L4d
            boolean r0 = r1.isEmpty()
            r4 = r4 ^ r0
            if (r4 == 0) goto L4d
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r1)
            if (r1 == 0) goto L4d
            r1.set(r3, r2)
        L45:
            X.08hE r2 = new X.08hE
            java.lang.String r0 = r5.uri
            r2.<init>(r0, r1)
            return r2
        L4d:
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r2)
            if (r1 == 0) goto L54
            goto L45
        L54:
            java.util.List<java.lang.String> r1 = r5.urlList
            goto L45
        L57:
            X.08hE r2 = new X.08hE
            java.lang.String r1 = ""
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r2.<init>(r1, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.horizon.model.HorizonModelHelper.LIZ(com.ss.ugc.aweme.ImageUrlStruct):X.08hE");
    }

    public static InterfaceC20076613aD LJ(CommonHorizonStruct commonHorizonStruct) {
        ImageUrlStruct urlStruct;
        int awemeType;
        Integer numValueOf;
        List<ImageUrlStruct> list;
        if (commonHorizonStruct != null && (urlStruct = commonHorizonStruct.getUrlStruct()) != null) {
            Video video = urlStruct.video;
            if (video == null) {
                return C1326000kV9.a;
            }
            Pair[] pairArr = new Pair[7];
            Aweme aweme = commonHorizonStruct.getAweme();
            if (aweme != null) {
                awemeType = aweme.getAwemeType();
            } else {
                awemeType = 68;
            }
            pairArr[0] = TuplesKt.to("aweme_type", Integer.valueOf(awemeType));
            Aweme aweme2 = commonHorizonStruct.getAweme();
            Integer numValueOf2 = null;
            if (aweme2 != null) {
                numValueOf = Integer.valueOf(aweme2.mediaType);
            } else {
                numValueOf = null;
            }
            pairArr[1] = TuplesKt.to("media_type", Integer.valueOf(C0G0D.LJI(numValueOf)));
            pairArr[2] = TuplesKt.to("clip_type", Integer.valueOf(urlStruct.clipType));
            pairArr[3] = TuplesKt.to("clip_index", Integer.valueOf(urlStruct.index));
            Aweme aweme3 = commonHorizonStruct.getAweme();
            if (aweme3 != null && (list = aweme3.images) != null) {
                numValueOf2 = Integer.valueOf(list.size());
            }
            pairArr[4] = TuplesKt.to("clip_cnt", Integer.valueOf(C0G0D.LJI(numValueOf2)));
            pairArr[5] = TuplesKt.to("is_dynamic_content", GeckoXAdapter.INVALID_BUCKET_ID);
            String enterFrom = commonHorizonStruct.getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            pairArr[6] = TuplesKt.to("enter_from", enterFrom);
            return new C13TW(video, commonHorizonStruct.getAweme(), MapsKt__MapsKt.hashMapOf(pairArr));
        }
        return C1326000kV9.a;
    }

    public static C2226908hE LIZIZ(ImageUrlStruct imageUrlStruct, boolean z) {
        if (C158500cO.LIZ) {
            if (z) {
                return LIZ(imageUrlStruct);
            }
            if (imageUrlStruct != null) {
                return new C2226908hE(imageUrlStruct.uri, imageUrlStruct.urlList);
            }
            return new C2226908hE("", CollectionsKt__CollectionsKt.emptyList());
        }
        return LIZ(imageUrlStruct);
    }
}
