package com.ss.android.ugc.aweme.im.sdk.hello;

import X.C1737690vDA;
import X.C556801zX;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

/* loaded from: classes29.dex */
public final class RecResponseData {
    public static ConcurrentHashMap<String, C1737690vDA> LIZ;
    public static List<String> LIZIZ;
    public static final C556801zX LIZJ = new C556801zX("RecResponseData", AFLambdaS332S0000000_34.get$arr$(650));

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_scene_rec_hello_conversation_repo_name");
        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }
}
