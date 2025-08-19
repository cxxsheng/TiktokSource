package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@ABKey("im_push_guide_unification")
/* loaded from: classes38.dex */
public final class ImPushGuideUnificationExp {

    @Group(isDefault = true, value = "对照组")
    public static final ImPushGuideUnificationExpConfig LIZ = new ImPushGuideUnificationExpConfig(0, 0, 0, true, true, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(174));

    public static final class ImPushGuideUnificationExpConfig {

        @SerializedName("different_styles_avoid")
        public final boolean different_styles_avoid;

        @SerializedName("display_day")
        public final int display_day;

        @SerializedName("exit_long_day")
        public final int exit_long_day;

        @SerializedName("exit_short_day")
        public final int exit_short_day;

        @SerializedName("msg_tab_banner_use_psort")
        public final boolean msg_tab_banner_use_psort;

        @SerializedName("notice_use_psort")
        public final boolean notice_use_psort;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.display_day), Integer.valueOf(this.exit_short_day), Integer.valueOf(this.exit_long_day), Boolean.valueOf(this.notice_use_psort), Boolean.valueOf(this.msg_tab_banner_use_psort), Boolean.valueOf(this.different_styles_avoid)};
        }

        public final ImPushGuideUnificationExpConfig copy(int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
            return new ImPushGuideUnificationExpConfig(i, i2, i3, z, z2, z3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ImPushGuideUnificationExpConfig) {
                return CheckNpe.checkEqual(((ImPushGuideUnificationExpConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ImPushGuideUnificationExp$ImPushGuideUnificationExpConfig:%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final boolean getDifferent_styles_avoid() {
            return this.different_styles_avoid;
        }

        public final int getDisplay_day() {
            return this.display_day;
        }

        public final int getExit_long_day() {
            return this.exit_long_day;
        }

        public final int getExit_short_day() {
            return this.exit_short_day;
        }

        public final boolean getMsg_tab_banner_use_psort() {
            return this.msg_tab_banner_use_psort;
        }

        public final boolean getNotice_use_psort() {
            return this.notice_use_psort;
        }

        public ImPushGuideUnificationExpConfig() {
            this(0, 0, 0, true, true, false);
        }

        public ImPushGuideUnificationExpConfig(int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
            this.display_day = i;
            this.exit_short_day = i2;
            this.exit_long_day = i3;
            this.notice_use_psort = z;
            this.msg_tab_banner_use_psort = z2;
            this.different_styles_avoid = z3;
        }
    }

    public static boolean LIZ() {
        return LIZIZ().getDifferent_styles_avoid();
    }

    public static ImPushGuideUnificationExpConfig LIZIZ() {
        return (ImPushGuideUnificationExpConfig) LIZIZ.getValue();
    }
}
