package com.ss.android.ugc.aweme.dislike.contentpref;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("content_pref_notice_config")
/* loaded from: classes37.dex */
public final class ContentPrefNoticeAb {
    public static final ContentPrefNoticeAb LIZ = new ContentPrefNoticeAb();

    @Group(isDefault = true, value = "默认配置")
    public static final ContentPrefNoticeConfig LIZIZ = new ContentPrefNoticeConfig(null, null);
    public static final Lazy LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(212));
        LIZJ = lazy;
        lazy.getValue().getClass();
        if (((ContentPrefNoticeConfig) lazy.getValue()).LIZIZ() == null) {
            new ContentPrefNoticeUI(null, null, null, null, 5);
        }
        if (((ContentPrefNoticeConfig) lazy.getValue()).LIZ() == null) {
            new ContentPrefNoticeStrategy(7, 5, 5, 2, 7, 3, 14);
        }
    }
}
