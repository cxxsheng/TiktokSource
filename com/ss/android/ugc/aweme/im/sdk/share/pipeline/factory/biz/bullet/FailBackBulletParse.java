package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.bullet;

import X.AbstractC579560MhT;
import X.C1748690vUu;
import X.C1847130y3g;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FailBackBulletParse extends AbstractC579560MhT {
    public static volatile FailBackBulletParse LIZIZ;

    public static FailBackBulletParse LJI() {
        if (LIZIZ == null) {
            synchronized (FailBackBulletParse.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FailBackBulletParse();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.AbstractC579130Mgm
    public final String LJ() {
        return "bullet_fail_back";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return C1748690vUu.LIZ(input.getExtras().getString("im_extra"));
    }
}
