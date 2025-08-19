package com.ss.android.ugc.aweme.helper.imagex.experiment;

import X.C09IS;
import X.C09IT;
import X.C2385331IJc;
import android.util.DisplayMetrics;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.PictureSizeSwitch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;

@ABKey("image_shrink_config")
/* loaded from: classes49.dex */
public final class SearchImageShrinkExperiment {

    @Group(isDefault = true, value = "默认值")
    public static final C2385331IJc LIZ = new Object() { // from class: X.1IJc

        @SerializedName("general_search_cover_width_single")
        public int LIZ;

        @SerializedName("general_search_cover_height_single")
        public int LIZIZ;

        @SerializedName("general_search_avatar_width_single")
        public int LIZJ;

        @SerializedName("general_search_avatar_height_single")
        public int LIZLLL;

        @SerializedName("general_search_cover_width_double")
        public int LJ;

        @SerializedName("general_search_cover_height_double")
        public int LJFF;

        @SerializedName("general_search_avatar_width_double")
        public int LJI;

        @SerializedName("general_search_avatar_height_double")
        public int LJII;

        @SerializedName("visual_search_cover_width")
        public int LJIIIIZZ;

        @SerializedName("visual_search_cover_height")
        public int LJIIIZ;

        @SerializedName("visual_search_avatar_width")
        public int LJIIJ;

        @SerializedName("visual_search_avatar_height")
        public int LJIIJJI;

        public final int LIZ() {
            return this.LJII;
        }

        public final int LIZIZ() {
            return this.LJI;
        }

        public final int LIZJ() {
            return this.LIZLLL;
        }

        public final int LIZLLL() {
            return this.LIZJ;
        }

        public final int LJ() {
            return this.LJFF;
        }

        public final int LJFF() {
            return this.LJ;
        }

        public final int LJI() {
            return this.LIZIZ;
        }

        public final int LJII() {
            return this.LIZ;
        }

        public final int LJIIIIZZ() {
            return this.LJIIJJI;
        }

        public final int LJIIIZ() {
            return this.LJIIJ;
        }

        public final int LJIIJ() {
            return this.LJIIIZ;
        }

        public final int LJIIJJI() {
            return this.LJIIIIZZ;
        }
    };
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(360));
    public static final String LIZJ = LIZ(LIZIZ().LIZLLL(), LIZIZ().LIZJ());
    public static final String LIZLLL = LIZ(LIZIZ().LJII(), LIZIZ().LJI());
    public static final String LJ = LIZ(LIZIZ().LIZIZ(), LIZIZ().LIZ());
    public static final String LJFF = LIZ(LIZIZ().LJFF(), LIZIZ().LJ());
    public static final String LJI = LIZ(LIZIZ().LJIIIZ(), LIZIZ().LJIIIIZZ());
    public static final String LJII = LIZ(LIZIZ().LJIIJJI(), LIZIZ().LJIIJ());

    public static C2385331IJc LIZIZ() {
        return (C2385331IJc) LIZIZ.getValue();
    }

    public static String LIZ(int i, int i2) {
        if (i > 0 && i2 > 0) {
            if (PictureSizeSwitch.INSTANCE.isSwitchMode()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i * 2);
                sb.append('_');
                sb.append(i2 * 2);
                return StringBuilderCache.release(sb);
            }
            DisplayMetrics displayMetrics = C09IS.LIZ;
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            float fLIZ = C09IT.LIZ(appContextManager.getApplicationContext(), i, 1);
            float fLIZ2 = C09IT.LIZ(appContextManager.getApplicationContext(), i2, 1);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((int) fLIZ);
            sb2.append('_');
            sb2.append((int) fLIZ2);
            return StringBuilderCache.release(sb2);
        }
        return "";
    }
}
