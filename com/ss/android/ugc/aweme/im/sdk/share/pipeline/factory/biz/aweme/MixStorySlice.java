package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.aweme;

import X.AbstractC1845090y0O;
import X.C1724620us5;
import X.C1847130y3g;
import X.C579520MhP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MixStorySlice extends AbstractC1845090y0O<BaseContent> {
    public static volatile MixStorySlice LIZIZ;

    public static MixStorySlice LJFF() {
        if (LIZIZ == null) {
            synchronized (MixStorySlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MixStorySlice();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (PlatformAbility.LIZIZ.getShare().extractAwemeFromSharePackage(shareContext.LIZJ) != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1845090y0O
    public final void LJ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        String str;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Aweme awemeExtractAwemeFromSharePackage = platformAbility.getShare().extractAwemeFromSharePackage(shareContext.LIZJ);
        if (awemeExtractAwemeFromSharePackage != null) {
            shareContext.LIZ.LJJIJIIJI = String.valueOf(awemeExtractAwemeFromSharePackage.categoryDa);
            C1724620us5 c1724620us5 = shareContext.LIZ;
            boolean zIsStory = awemeExtractAwemeFromSharePackage.isStory();
            String str2 = ProfileManager.VERSION;
            if (!zIsStory) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            c1724620us5.LJJIIZI = str;
            C1724620us5 c1724620us52 = shareContext.LIZ;
            if (awemeExtractAwemeFromSharePackage.is24Story != 1) {
                str2 = "0";
            }
            c1724620us52.LJJIJ = str2;
            c1724620us52.LJJIJIIJIL = platformAbility.getPrivacy().LJI(awemeExtractAwemeFromSharePackage);
            Map<String, String> map = shareContext.LIZ.LJJII;
            if (map != null) {
                String aid = awemeExtractAwemeFromSharePackage.getAid();
                if (aid == null) {
                    aid = "";
                }
                map.put("group_id", aid);
            }
        }
    }
}
