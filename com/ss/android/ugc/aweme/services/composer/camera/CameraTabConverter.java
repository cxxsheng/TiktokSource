package com.ss.android.ugc.aweme.services.composer.camera;

import X.C739390Ssg;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CameraTabConverter {
    public static final CameraTabConverter INSTANCE = new CameraTabConverter();
    public static final Map<String, Integer> modeWithTab = MapsKt__MapsKt.mapOf(TuplesKt.to("images", 11), TuplesKt.to("split", 12), TuplesKt.to("snap", 8), TuplesKt.to("template", 5), TuplesKt.to("live", 2), TuplesKt.to("aigc", 18), TuplesKt.to("shoot", 3), TuplesKt.to("inspire", 19));
    public static final Map<String, String> modeWithTag = MapsKt__MapsKt.mapOf(TuplesKt.to("images", C739390Ssg.LIZJ(R.string.__res_0x7f110e56)), TuplesKt.to("split", C739390Ssg.LIZJ(R.string.__res_0x7f11744a)), TuplesKt.to("snap", C739390Ssg.LIZJ(R.string.__res_0x7f117443)), TuplesKt.to("template", C739390Ssg.LIZJ(R.string.__res_0x7f11743c)), TuplesKt.to("live", C739390Ssg.LIZJ(R.string.__res_0x7f11743a)), TuplesKt.to("15_second", C739390Ssg.LIZJ(R.string.__res_0x7f117428)), TuplesKt.to("60_second", C739390Ssg.LIZJ(R.string.__res_0x7f11742a)), TuplesKt.to("3_min", C739390Ssg.LIZJ(R.string.__res_0x7f117429)), TuplesKt.to("gif", C739390Ssg.LIZJ(R.string.__res_0x7f117439)), TuplesKt.to(UGCMonitor.TYPE_PHOTO, C739390Ssg.LIZJ(R.string.__res_0x7f117445)), TuplesKt.to("photo_m", C739390Ssg.LIZJ(R.string.__res_0x7f117446)), TuplesKt.to(UGCMonitor.TYPE_VIDEO, C739390Ssg.LIZJ(R.string.__res_0x7f11742f)), TuplesKt.to("text", C739390Ssg.LIZJ(R.string.__res_0x7f11744f)), TuplesKt.to("now", C739390Ssg.LIZJ(R.string.__res_0x7f11743f)), TuplesKt.to("aigc", C739390Ssg.LIZJ(R.string.__res_0x7f117423)), TuplesKt.to("inspire", CameraShootMode.SHOOT_MODE_INSPIRE.getUiTag()), TuplesKt.to("creation_album", C739390Ssg.LIZJ(R.string.__res_0x7f11749d)), TuplesKt.to("social_text", C739390Ssg.LIZJ(R.string.__res_0x7f11749e)));

    public final boolean containsMode(String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return modeWithTag.containsKey(mode);
    }

    public final String getTabTag(String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        return modeWithTag.get(mode);
    }

    public final int getTab(String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Integer num = modeWithTab.get(mode);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
