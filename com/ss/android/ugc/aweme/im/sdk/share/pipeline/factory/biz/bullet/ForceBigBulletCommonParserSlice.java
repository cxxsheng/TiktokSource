package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.bullet;

import X.AbstractC579560MhT;
import X.C1847130y3g;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.setting.MlbbBulletSetting;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ForceBigBulletCommonParserSlice extends AbstractC579560MhT {
    public static volatile ForceBigBulletCommonParserSlice LIZIZ;

    public static ForceBigBulletCommonParserSlice LJI() {
        if (LIZIZ == null) {
            synchronized (ForceBigBulletCommonParserSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ForceBigBulletCommonParserSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.AbstractC579130Mgm
    public final String LJ() {
        return "bullet_big_content_parser";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (TextUtils.equals("web", input.getItemType()) || TextUtils.equals("aweme", input.getItemType()) || TextUtils.equals("poi", input.getItemType()) || !Intrinsics.areEqual(input.getItemType(), "game_share_invite") || !((Boolean) MlbbBulletSetting.LIZ.getValue()).booleanValue() || TextUtils.equals("personal_karaoke", input.getItemType())) {
            return true;
        }
        return false;
    }
}
