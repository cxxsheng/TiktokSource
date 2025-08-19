package com.ss.android.ugc.aweme.music.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("tool_music_player_refactor")
/* loaded from: classes13.dex */
public final class MusicPlayerRefactor {

    @Group(isDefault = true)
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(777));

    public static boolean LIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return ((ArrayList) LIZIZ.getValue()).contains(str);
    }
}
