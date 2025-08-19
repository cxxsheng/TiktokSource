package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.aweme;

import X.AbstractC1845090y0O;
import X.C1724620us5;
import X.C1847130y3g;
import X.C579520MhP;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MusicIdBeforeSendSlice extends AbstractC1845090y0O<ShareAwemeContent> {
    public static volatile MusicIdBeforeSendSlice LIZIZ;

    public static MusicIdBeforeSendSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (MusicIdBeforeSendSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MusicIdBeforeSendSlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return input.LIZ instanceof ShareAwemeContent;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<ShareAwemeContent> input, C1847130y3g shareContext) {
        String str;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        String str2 = "";
        String string = shareContext.LIZJ.getExtras().getString("music_id", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (!TextUtils.isEmpty(string) && (map = shareContext.LIZ.LJIJI) != null) {
            map.put("music_id", string);
        }
        C1724620us5 c1724620us5 = shareContext.LIZ;
        Map<String, String> map2 = c1724620us5.LJIJI;
        if (map2 == null || (str = map2.get("message_click_btn")) == null) {
            str = "";
        }
        HashMap map3 = new HashMap();
        String str3 = c1724620us5.LIZ;
        if (str3 == null) {
            str3 = "";
        }
        map3.put("message_enter_from", str3);
        String str4 = c1724620us5.LIZIZ;
        if (str4 != null) {
            str2 = str4;
        }
        map3.put("message_enter_method", str2);
        map3.put("message_click_btn", str);
    }
}
