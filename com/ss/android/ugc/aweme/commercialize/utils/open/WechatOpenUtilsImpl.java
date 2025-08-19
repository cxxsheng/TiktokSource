package com.ss.android.ugc.aweme.commercialize.utils.open;

import X.C1548480qHz;
import X.C1548490qI0;
import X.C1672940tWj;
import X.C19808012Vf;
import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.discover.model.WeChatMiniAppStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ImageProductData;
import com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo;
import com.ss.android.ugc.aweme.main.service.IWechatOpenUtils;

/* loaded from: classes35.dex */
public final class WechatOpenUtilsImpl implements IWechatOpenUtils {
    public static WechatOpenUtilsImpl LJII() {
        return new WechatOpenUtilsImpl();
    }

    public static IWechatOpenUtils LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IWechatOpenUtils.class, false);
        if (serviceFromMap != null) {
            return (IWechatOpenUtils) serviceFromMap;
        }
        return new WechatOpenUtilsImpl();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    @Override // com.ss.android.ugc.aweme.main.service.IWechatOpenUtils
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            r7 = this;
            r6 = 0
            if (r8 != 0) goto L4
            return r6
        L4:
            com.ss.android.ugc.aweme.profile.model.User r0 = r8.getAuthor()
            if (r0 == 0) goto L11
            boolean r0 = r0.isAdFake()
            if (r0 != 0) goto L11
            return r6
        L11:
            com.bytedance.ies.android.base.runtime.depend.IHostContextDepend r0 = X.C1544500qBZ.LIZLLL
            if (r0 == 0) goto L8a
            android.content.Context r5 = r0.getApplicationContext()
            if (r5 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            if (r1 != 0) goto L22
            return r6
        L22:
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r8.images
            r4 = 1
            if (r0 == 0) goto L3c
            int r0 = r0.size()
            int r0 = r0 - r4
            com.ss.android.ugc.aweme.feed.model.ImageProductData r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJ(r0, r8)
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo r3 = r0.LJ()
            java.lang.String r2 = r0.LIZJ()
            if (r3 != 0) goto L46
        L3c:
            com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo r3 = r1.getWeChatMiniAppInfo()
            java.lang.String r2 = r1.getOpenUrl()
            if (r3 == 0) goto L8a
        L46:
            boolean r0 = X.C19809712Vw.LIZ(r5)
            if (r0 == 0) goto L8a
            boolean r0 = r8.isAd()
            if (r0 == 0) goto L8a
            boolean r0 = r1.isUseOpenUrl()
            if (r0 == 0) goto L75
            java.lang.String r0 = r3.getWcMiniAppSdkUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L75
            android.content.Intent r1 = new android.content.Intent
            r1.<init>()
            android.net.Uri r0 = android.net.Uri.parse(r2)
            r1.setData(r0)
            boolean r0 = com.ss.android.common.util.ToolUtils.isInstalledApp(r5, r1)
            if (r0 != 0) goto L75
            return r4
        L75:
            java.lang.String r0 = r3.getUserName()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L8a
            java.lang.String r0 = r3.getPath()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L8a
            r6 = 1
        L8a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.utils.open.WechatOpenUtilsImpl.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    @Override // com.ss.android.ugc.aweme.main.service.IWechatOpenUtils
    public final boolean LJFF(Context context, AwemeRawAd awemeRawAd) {
        return C19808012Vf.LIZJ(context, null, awemeRawAd, null, null);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IWechatOpenUtils
    public final boolean LIZIZ(Context context, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        WeChatMiniAppInfo weChatMiniAppInfo;
        String str = C19808012Vf.LIZ;
        if (context != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            ImageProductData imageProductDataLJJ = CommonAdDataBaseUtils.LJJ(C1672940tWj.LIZ, aweme);
            if ((imageProductDataLJJ == null || (weChatMiniAppInfo = imageProductDataLJJ.LJ()) == null) && (weChatMiniAppInfo = awemeRawAdLIZIZ.getWeChatMiniAppInfo()) == null) {
                return false;
            }
            if (weChatMiniAppInfo.getWcOpenMethod() == 3) {
                return C19808012Vf.LIZ(context, null, awemeRawAdLIZIZ, weChatMiniAppInfo, null);
            }
            return C19808012Vf.LIZIZ(context, null, awemeRawAdLIZIZ, weChatMiniAppInfo, null);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.main.service.IWechatOpenUtils
    public final boolean LJ(Context context, WeChatMiniAppStruct weChatMiniAppStruct) {
        String username;
        String path;
        Integer wcSkipType = null;
        if (weChatMiniAppStruct != null) {
            username = weChatMiniAppStruct.getUsername();
            path = weChatMiniAppStruct.getPath();
            wcSkipType = weChatMiniAppStruct.getWcSkipType();
        } else {
            username = null;
            path = null;
        }
        String str = C19808012Vf.LIZ;
        if (context != null && username != null && path != null && wcSkipType != null && wcSkipType.intValue() == 2) {
            return C19808012Vf.LIZLLL(context, username, path, 0, null, null);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.main.service.IWechatOpenUtils
    public final boolean LIZ(Context context, int i, String str, String str2) {
        return C19808012Vf.LIZLLL(context, str, str2, i, null, null);
    }

    @Override // com.ss.android.ugc.aweme.main.service.IWechatOpenUtils
    public final boolean LIZLLL(Context context, String str, String str2, int i, C1548480qHz c1548480qHz, C1548490qI0 c1548490qI0) {
        return C19808012Vf.LIZLLL(context, str, str2, i, c1548480qHz, c1548490qI0);
    }
}
