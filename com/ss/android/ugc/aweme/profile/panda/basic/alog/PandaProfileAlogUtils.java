package com.ss.android.ugc.aweme.profile.panda.basic.alog;

import X.C2262561DaN;
import X.C602402Gl;
import X.InterfaceC1240890iHs;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.basic.alog.data.TriggerType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PandaProfileAlogUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(544));

    public static String LIZ(User user, String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        if (user == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("user is null,");
            sb.append(topic);
            return StringBuilderCache.release(sb);
        }
        C602402Gl c602402Gl = new C602402Gl();
        String nickname = user.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        c602402Gl.LIZIZ("nick_name", nickname);
        c602402Gl.LIZIZ("uid", C2262561DaN.LIZ(user.getUid()));
        return c602402Gl.LIZ(topic);
    }

    public static void LIZIZ(TriggerType type, String msg) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(type);
        sb.append(',');
        sb.append(msg);
        ((InterfaceC1240890iHs) LIZ.getValue()).i("PANDA_Alog", StringBuilderCache.release(sb));
    }
}
