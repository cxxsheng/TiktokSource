package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.aweme;

import X.AbstractC1845090y0O;
import X.C1724620us5;
import X.C1847130y3g;
import X.C579520MhP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AwemeCategroyDaSlice extends AbstractC1845090y0O<BaseContent> {
    public static volatile AwemeCategroyDaSlice LIZIZ;

    public static AwemeCategroyDaSlice LJFF() {
        if (LIZIZ == null) {
            synchronized (AwemeCategroyDaSlice.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AwemeCategroyDaSlice();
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
        String str2;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Aweme awemeExtractAwemeFromSharePackage = platformAbility.getShare().extractAwemeFromSharePackage(shareContext.LIZJ);
        String str3 = "";
        if (awemeExtractAwemeFromSharePackage != null) {
            shareContext.LIZ.LJJIJIIJI = String.valueOf(awemeExtractAwemeFromSharePackage.categoryDa);
            C1724620us5 c1724620us5 = shareContext.LIZ;
            boolean zIsStory = awemeExtractAwemeFromSharePackage.isStory();
            String str4 = ProfileManager.VERSION;
            if (!zIsStory) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            c1724620us5.LJJIIZI = str2;
            C1724620us5 c1724620us52 = shareContext.LIZ;
            if (awemeExtractAwemeFromSharePackage.is24Story != 1) {
                str4 = "0";
            }
            c1724620us52.LJJIJ = str4;
            c1724620us52.LJJIJIIJIL = platformAbility.getPrivacy().LJI(awemeExtractAwemeFromSharePackage);
            Map<String, String> map = shareContext.LIZ.LJJII;
            if (map != null) {
                platformAbility.getFamiliar().LJIIJ();
                String aid = awemeExtractAwemeFromSharePackage.getAid();
                if (aid == null) {
                    aid = "";
                }
                map.put("group_id", aid);
            }
            Map<String, String> map2 = shareContext.LIZ.LJJIFFI;
            if (map2 != null) {
                platformAbility.getFamiliar().LJIIJ();
                String aid2 = awemeExtractAwemeFromSharePackage.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
                map2.put("group_id", aid2);
            }
            Map<String, String> map3 = shareContext.LIZ.LJJIFFI;
            if (map3 != null) {
                platformAbility.getFamiliar().LJII();
                String aid3 = awemeExtractAwemeFromSharePackage.getAid();
                if (aid3 == null) {
                    aid3 = "";
                }
                map3.put("aweme_id", aid3);
            }
            Map<String, String> map4 = shareContext.LIZ.LJJIFFI;
            if (map4 != null) {
                String string = shareContext.LIZJ.getExtras().getString("postscript_enter_method");
                if (string == null) {
                    string = "";
                }
                map4.put("postscript_enter_method", string);
            }
            Map<String, String> map5 = shareContext.LIZ.LJJII;
            if (map5 != null) {
                String string2 = shareContext.LIZJ.getExtras().getString("postscript_enter_method");
                if (string2 == null) {
                    string2 = "";
                }
                map5.put("postscript_enter_method", string2);
            }
        }
        Map<String, String> map6 = input.LIZJ;
        C1724620us5 c1724620us53 = shareContext.LIZ;
        Map<String, String> map7 = c1724620us53.LJIJI;
        if (map7 == null || (str = map7.get("message_click_btn")) == null) {
            str = "";
        }
        HashMap map8 = new HashMap();
        String str5 = c1724620us53.LIZ;
        if (str5 == null) {
            str5 = "";
        }
        map8.put("message_enter_from", str5);
        String str6 = c1724620us53.LIZIZ;
        if (str6 != null) {
            str3 = str6;
        }
        map8.put("message_enter_method", str3);
        map8.put("message_click_btn", str);
        map6.putAll(map8);
    }
}
