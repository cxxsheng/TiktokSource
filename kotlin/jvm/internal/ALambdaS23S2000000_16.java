package kotlin.jvm.internal;

import X.C0T70;
import X.C683960QlT;
import X.C687760Qrb;
import X.C692320Qyx;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.live.LiveTabMobHelper;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionMob;
import com.ss.android.ugc.aweme.shortvideo.scan.mob.ScanMobHelper;
import com.ss.android.ugc.aweme.shortvideo.scan.permission.RecordPermissionMob;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS23S2000000_16 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("music_id", aLambdaS23S2000000_16.s1);
        creativeMobEvent.appendParam("status", "checkError");
        creativeMobEvent.appendParam("msg", aLambdaS23S2000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        Bundle bundle = (Bundle) obj;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putString("image_template_id", aLambdaS23S2000000_16.s0);
        bundle.putString("image_template_model", aLambdaS23S2000000_16.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("url", aLambdaS23S2000000_16.s1);
        creativeMobEvent.appendParam("decription", aLambdaS23S2000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS23S2000000_16.s1);
        creativeMobEvent.appendParam("music_id", aLambdaS23S2000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS23S2000000_16.s1);
        creativeMobEvent.appendParam("music_id", aLambdaS23S2000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("creation_id", aLambdaS23S2000000_16.s0);
        creativeMobEvent.appendParam("music_id", aLambdaS23S2000000_16.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("storage_state", aLambdaS23S2000000_16.s1);
        creativeMobEvent.appendParam("enter_from", aLambdaS23S2000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("error_msg", "byte bench init error!");
        creativeMobEvent.appendParam("key", aLambdaS23S2000000_16.s0);
        creativeMobEvent.appendParam("bytebench_config", aLambdaS23S2000000_16.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS23S2000000_16.s1);
        creativeMobEvent.appendParam("creation_id", aLambdaS23S2000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_source", "upload");
        creativeMobEvent.appendParam("content_type", "mv");
        creativeMobEvent.appendParam("upload_type", "multiple_content");
        creativeMobEvent.appendParam("shoot_way", aLambdaS23S2000000_16.s1);
        creativeMobEvent.appendParam("album_location", aLambdaS23S2000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str2 = aLambdaS23S2000000_16.s1;
        if (C687760Qrb.LIZLLL(str2)) {
            str = "fast_shoot";
        } else if (C687760Qrb.LJ(str2)) {
            str = "multi_video_record";
        } else {
            str = "unknown";
        }
        creativeMobEvent.appendParam("record_type", str);
        creativeMobEvent.appendParam("camera_direction", aLambdaS23S2000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = C683960QlT.LIZIZ;
        if (j <= 0) {
            j = LiveTabMobHelper.LIZLLL;
        }
        creativeMobEvent.appendParam("duration", jCurrentTimeMillis - j);
        creativeMobEvent.appendParam("shoot_way", aLambdaS23S2000000_16.s1);
        creativeMobEvent.appendParam("enter_from", aLambdaS23S2000000_16.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Lazy lazy = CreativePermissionMob.LIZ;
        creativeMobEvent.appendParam("landing_type", CreativePermissionMob.LIZIZ(aLambdaS23S2000000_16.s1));
        creativeMobEvent.appendParam("permission_type", aLambdaS23S2000000_16.s1);
        creativeMobEvent.appendParam("permission_result", aLambdaS23S2000000_16.s0);
        creativeMobEvent.appendParam("login_status", CreativeLoginDSLKt.LJI());
        C0T70.LIZIZ(creativeMobEvent, "is_teen_mode", ProfileManager.VERSION, C692320Qyx.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", ScanMobHelper.LIZIZ()), TuplesKt.to("popup_type", aLambdaS23S2000000_16.s0));
        String str = aLambdaS23S2000000_16.s1;
        if (str != null) {
            mapMutableMapOf.put("tab_name", str);
        }
        creativeMobEvent.appendParam(mapMutableMapOf);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Lazy lazy = RecordPermissionMob.LIZ;
        creativeMobEvent.appendParam("landing_type", RecordPermissionMob.LIZIZ(aLambdaS23S2000000_16.s1));
        creativeMobEvent.appendParam("permission_type", aLambdaS23S2000000_16.s1);
        creativeMobEvent.appendParam("click_type", aLambdaS23S2000000_16.s0);
        creativeMobEvent.appendParam("login_status", CreativeLoginDSLKt.LJI());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Lazy lazy = RecordPermissionMob.LIZ;
        creativeMobEvent.appendParam("landing_type", RecordPermissionMob.LIZIZ(aLambdaS23S2000000_16.s1));
        creativeMobEvent.appendParam("permission_type", aLambdaS23S2000000_16.s1);
        creativeMobEvent.appendParam("permission_result", aLambdaS23S2000000_16.s0);
        creativeMobEvent.appendParam("login_status", CreativeLoginDSLKt.LJI());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS23S2000000_16 aLambdaS23S2000000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "album_panel"), TuplesKt.to("shoot_way", aLambdaS23S2000000_16.s0), TuplesKt.to("content_type", "reality"), TuplesKt.to("album_mode", "single"));
        String str = aLambdaS23S2000000_16.s1;
        if (str != null) {
            mapMutableMapOf.put("tab_name", str);
        }
        creativeMobEvent.appendParam(mapMutableMapOf);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS23S2000000_16(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                case 2: goto L5;
                case 3: goto Lf;
                case 4: goto Lf;
                case 5: goto L5;
                case 6: goto L5;
                case 7: goto Lf;
                case 8: goto Lf;
                case 9: goto Lf;
                case 10: goto Lf;
                case 11: goto L5;
                case 12: goto Lf;
                case 13: goto Lf;
                case 14: goto Lf;
                case 15: goto L5;
                case 16: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS23S2000000_16.<init>(java.lang.String, java.lang.String, int):void");
    }
}
