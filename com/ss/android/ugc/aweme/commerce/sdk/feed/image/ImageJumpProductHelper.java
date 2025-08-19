package com.ss.android.ugc.aweme.commerce.sdk.feed.image;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageExtraStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.NavigatorInfoStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS436S0000000_23;
import kotlin.jvm.internal.AFLambdaS437S0000000_24;

/* loaded from: classes18.dex */
public final class ImageJumpProductHelper {
    public static Aweme LIZ;
    public static final Function2<String, String, Unit> LIZIZ = AFLambdaS437S0000000_24.get$arr$(9);
    public static final Function2<String, Float, Unit> LIZJ = AFLambdaS436S0000000_23.get$arr$(31);

    public static String LIZ(Aweme aweme) {
        List<ImageUrlStruct> list;
        int i;
        NavigatorInfoStruct navigatorInfoStruct;
        if (aweme != null && (list = aweme.images) != null && (i = aweme.photosCurPos) >= 0 && i < list.size()) {
            ImageExtraStruct imageExtraStruct = list.get(i).imageExtra;
            if (imageExtraStruct != null && (navigatorInfoStruct = imageExtraStruct.navigatorInfo) != null) {
                for (LynxFrame lynxFrame : LynxFrame.values()) {
                    if (lynxFrame.ordinal() == navigatorInfoStruct.navigatorType) {
                        return lynxFrame.getReportName();
                    }
                }
            } else {
                return LynxFrame.PRODUCT.getReportName();
            }
        }
        return "other";
    }
}
