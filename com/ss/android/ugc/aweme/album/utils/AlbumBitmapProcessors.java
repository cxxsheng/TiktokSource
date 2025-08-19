package com.ss.android.ugc.aweme.album.utils;

import X.C0L1K;
import X.C1775860wCj;
import X.C1776430wDe;
import android.graphics.Bitmap;
import com.facebook.imagepipeline.request.Postprocessor;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

/* loaded from: classes9.dex */
public final class AlbumBitmapProcessors {
    public static final /* synthetic */ int LIZ = 0;

    public static final class RotateProcessors {
        public static final C1776430wDe LIZ = new C1776430wDe(new C0L1K(0, Bitmap.Config.ARGB_8888));
        public static final C1776430wDe LIZIZ = new C1776430wDe(new C0L1K(90, Bitmap.Config.ARGB_8888));
        public static final C1776430wDe LIZJ = new C1776430wDe(new C0L1K(180, Bitmap.Config.ARGB_8888));
        public static final C1776430wDe LIZLLL = new C1776430wDe(new C0L1K(270, Bitmap.Config.ARGB_8888));
        public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(139));
    }

    public static final class TopBottomBlackProcessors {
        public static final C1776430wDe LIZ = new C1776430wDe(new C1775860wCj(null));
        public static final C1776430wDe LIZIZ = new C1776430wDe(new C1775860wCj(new C0L1K(90, Bitmap.Config.RGB_565)));
        public static final C1776430wDe LIZJ = new C1776430wDe(new C1775860wCj(new C0L1K(180, Bitmap.Config.RGB_565)));
        public static final C1776430wDe LIZLLL = new C1776430wDe(new C1775860wCj(new C0L1K(270, Bitmap.Config.RGB_565)));
        public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(140));
    }

    public static Postprocessor LIZ(int i) {
        Postprocessor postprocessor = (Postprocessor) ((Map) RotateProcessors.LJ.getValue()).get(Integer.valueOf(i));
        if (postprocessor == null) {
            return RotateProcessors.LIZ;
        }
        return postprocessor;
    }
}
