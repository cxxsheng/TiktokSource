package com.bytedance.ies.ugc.aweme.classroom.course.video.resolution;

import X.C20263714Am;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.ttvideoengine.Resolution;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ResolutionUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(61));
    public static final List<IEPVideoResolution> LIZIZ;
    public static final HashMap<String, Resolution> LIZJ;
    public static final IEPVideoResolution LIZLLL;

    static {
        IEPVideoResolution iEPVideoResolution = IEPVideoResolution.SuperHigh;
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new IEPVideoResolution[]{IEPVideoResolution.Standard, IEPVideoResolution.High, iEPVideoResolution, IEPVideoResolution.ExtremelyHigh});
        HashMap<String, Resolution> map = new HashMap<>();
        LIZJ = map;
        LIZLLL = iEPVideoResolution;
        map.put("360p", Resolution.Standard);
        map.put("480p", Resolution.High);
        map.put("720p", Resolution.SuperHigh);
        map.put("1080p", Resolution.ExtremelyHigh);
    }

    public static String LIZ(Long l) {
        if (l == null || l.longValue() <= 0) {
            return null;
        }
        l.longValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ep_classroom_course_resolution_");
        sb.append(l);
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(IEPVideoResolution resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        switch (C20263714Am.LIZ[resolution.ordinal()]) {
            case 2:
                return "流畅";
            case 3:
                return "标清";
            case 4:
                return "高清";
            case 5:
                return "超清";
            case 6:
                return "4k";
            case 7:
                return "2k";
            default:
                return "自动";
        }
    }

    public static int LIZJ(IEPVideoResolution resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        switch (C20263714Am.LIZ[resolution.ordinal()]) {
            case 2:
                return 360;
            case 3:
                return 480;
            case 4:
                return OpenOptimizeTakePhotoMaxW.OPTION_W;
            case 5:
                return 1080;
            case 6:
                return 4;
            case 7:
                return 2;
            default:
                return -1;
        }
    }
}
