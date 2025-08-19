package com.ss.android.ugc.aweme.legoImp.task.kmp.basic_ability;

import X.C846303Cg;
import com.bytedance.kmp.common.url.IUrlParser;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class KmpUrlParserServiceImpl implements IUrlParser {
    public static volatile KmpUrlParserServiceImpl LIZ;

    public static KmpUrlParserServiceImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (KmpUrlParserServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new KmpUrlParserServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.kmp.common.url.IUrlParser
    public final C846303Cg parse(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new C846303Cg(url);
    }
}
