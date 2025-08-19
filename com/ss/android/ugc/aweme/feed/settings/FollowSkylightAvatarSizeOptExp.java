package com.ss.android.ugc.aweme.feed.settings;

import X.C143Y;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("follow_skylight_avatar")
/* loaded from: classes36.dex */
public final class FollowSkylightAvatarSizeOptExp {

    @Group(isDefault = true, value = "默认配置")
    public static final C143Y LIZ;
    public static final Lazy LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final int LJ;
    public static final int LJFF;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.143Y] */
    static {
        int iLIZLLL;
        new FollowSkylightAvatarSizeOptExp();
        LIZ = new Object() { // from class: X.143Y

            @SerializedName("resolution")
            public int LIZ;

            @SerializedName("size")
            public int LIZIZ = 54;

            @SerializedName("desc_length")
            public int LIZJ = 66;

            @SerializedName("padding")
            public int LIZLLL = 26;

            public final int LIZ() {
                return this.LIZJ;
            }

            public final int LIZIZ() {
                return this.LIZLLL;
            }

            public final int LIZJ() {
                return this.LIZ;
            }

            public final int LIZLLL() {
                return this.LIZIZ;
            }
        };
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(442));
        LIZIZ = lazy;
        LIZJ = ((C143Y) lazy.getValue()).LIZJ();
        if (((C143Y) lazy.getValue()).LIZLLL() - 54 < 0) {
            iLIZLLL = 0;
        } else {
            iLIZLLL = ((C143Y) lazy.getValue()).LIZLLL() - 54;
        }
        LIZLLL = iLIZLLL;
        LJ = ((C143Y) lazy.getValue()).LIZ();
        LJFF = ((C143Y) lazy.getValue()).LIZIZ();
    }
}
