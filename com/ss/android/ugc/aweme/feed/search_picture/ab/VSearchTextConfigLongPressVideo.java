package com.ss.android.ugc.aweme.feed.search_picture.ab;

import X.AbstractC1218190hhG;
import X.C1218200hhH;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("v_search_text_config_long_press_video")
/* loaded from: classes20.dex */
public final class VSearchTextConfigLongPressVideo extends AbstractC1218190hhG {
    public static final VSearchTextConfigLongPressVideo LIZ = new VSearchTextConfigLongPressVideo();

    @Group(isDefault = true, value = "默认无配置")
    public static final String[] LIZIZ = new String[0];
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(356));

    @Override // X.AbstractC1218190hhG
    public final ArrayList<C1218200hhH> LIZJ() {
        return (ArrayList) LIZJ.getValue();
    }
}
