package kotlin.jvm.internal;

import X.C1581080r8Z;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ALambdaS0S3110100_32 extends Lambda implements Function1 {
    public final int $t;
    public long j5;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S3110100_32 aLambdaS0S3110100_32, Object obj) {
        String str;
        String str2;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        Map<String, String> map = ((C1581080r8Z) aLambdaS0S3110100_32.l3).LIZLLL;
        if (map != null && (str2 = map.get("emoji_id")) != null) {
            sendEvent.put("emoji_id", str2);
        }
        sendEvent.put("entrance_type", aLambdaS0S3110100_32.s2);
        if (aLambdaS0S3110100_32.z4) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        sendEvent.put("is_memory", str);
        String str3 = aLambdaS0S3110100_32.s0;
        if (str3 == null) {
            str3 = "";
        }
        sendEvent.put("detail_message", str3);
        sendEvent.put("click_duration", String.valueOf(System.currentTimeMillis() - aLambdaS0S3110100_32.j5));
        sendEvent.put(MiPushMessage.KEY_CONTENT, aLambdaS0S3110100_32.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S3110100_32 aLambdaS0S3110100_32, Object obj) {
        String str;
        String strJoinToString$default;
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.put("entrance_type", aLambdaS0S3110100_32.s2);
        if (aLambdaS0S3110100_32.z4) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        sendEvent.put("is_memory", str);
        String str2 = aLambdaS0S3110100_32.s0;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        sendEvent.put("detail_message", str2);
        sendEvent.put("click_duration", String.valueOf(System.currentTimeMillis() - aLambdaS0S3110100_32.j5));
        sendEvent.put(MiPushMessage.KEY_CONTENT, aLambdaS0S3110100_32.s1);
        String str4 = ((FusionEmoji) aLambdaS0S3110100_32.l3).d;
        if (str4 == null) {
            str4 = "";
        }
        sendEvent.put("fusion", str4);
        List<String> list = ((FusionEmoji) aLambdaS0S3110100_32.l3).h;
        if (list != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, "|", null, null, 0, null, null, 62, null)) != null) {
            str3 = strJoinToString$default;
        }
        sendEvent.put("original_emoji_list", str3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3110100_32(C1581080r8Z c1581080r8Z, String str, boolean z, String str2, long j, String str3, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1581080r8Z;
        this.s2 = str;
        this.z4 = z;
        this.s0 = str2;
        this.j5 = j;
        this.s1 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S3110100_32(String str, boolean z, String str2, long j, String str3, FusionEmoji fusionEmoji, int i) {
        super(1);
        this.$t = i;
        this.s2 = str;
        this.z4 = z;
        this.s0 = str2;
        this.j5 = j;
        this.s1 = str3;
        this.l3 = fusionEmoji;
    }
}
