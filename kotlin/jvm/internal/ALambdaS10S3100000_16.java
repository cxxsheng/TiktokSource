package kotlin.jvm.internal;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionMob;
import com.ss.android.ugc.aweme.shortvideo.scan.permission.RecordPermissionMob;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS10S3100000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S3100000_16 aLambdaS10S3100000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS10S3100000_16.s0);
        Lazy lazy = CreativePermissionMob.LIZ;
        CreativePermissionMob.LIZ(creativeMobEvent, (Context) aLambdaS10S3100000_16.l3);
        boolean zLJ = CreativePermissionManager.LJ(1, (Context) aLambdaS10S3100000_16.l3);
        String str2 = ProfileManager.VERSION;
        if (!zLJ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("camera", str);
        if (!CreativePermissionManager.LIZLLL(1, (Context) aLambdaS10S3100000_16.l3)) {
            str2 = "0";
        }
        creativeMobEvent.appendParam("mic", str2);
        creativeMobEvent.appendParam("tab_name", aLambdaS10S3100000_16.s2);
        String str3 = aLambdaS10S3100000_16.s1;
        if (str3 != null) {
            creativeMobEvent.appendParam("exit_layer", str3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S3100000_16 aLambdaS10S3100000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS10S3100000_16.s0);
        Lazy lazy = RecordPermissionMob.LIZ;
        RecordPermissionMob.LIZ(creativeMobEvent, (Context) aLambdaS10S3100000_16.l3);
        boolean zLJ = CreativePermissionManager.LJ(1, (Context) aLambdaS10S3100000_16.l3);
        String str2 = ProfileManager.VERSION;
        if (!zLJ) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("camera", str);
        if (!CreativePermissionManager.LIZLLL(1, (Context) aLambdaS10S3100000_16.l3)) {
            str2 = "0";
        }
        creativeMobEvent.appendParam("mic", str2);
        creativeMobEvent.appendParam("tab_name", aLambdaS10S3100000_16.s2);
        String str3 = aLambdaS10S3100000_16.s1;
        if (str3 != null) {
            creativeMobEvent.appendParam("exit_layer", str3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S3100000_16(String str, Context context, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = context;
        this.s2 = str2;
        this.s1 = str3;
    }
}
