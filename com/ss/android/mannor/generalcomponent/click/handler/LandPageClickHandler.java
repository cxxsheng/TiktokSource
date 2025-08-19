package com.ss.android.mannor.generalcomponent.click.handler;

import X.AbstractC21490618wn;
import X.C1558200qXf;
import X.C1558270qXm;
import X.C1569370qpg;
import X.C1569390qpi;
import X.C21390618gf;
import X.C21490718wo;
import X.C21502618yj;
import X.C927150a7q;
import android.content.Context;
import com.ss.android.mannor_data.model.AdData;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class LandPageClickHandler extends AbstractC21490618wn {
    @Override // X.AbstractC21490618wn
    public boolean meetCondition(AdData adData, Context context) {
        String strLIZIZ;
        C1569370qpg c1569370qpgLIZ;
        Intrinsics.checkNotNullParameter(adData, "adData");
        String webUrl = adData.getWebUrl();
        String nativeSiteConfig = adData.getNativeSiteConfig();
        if (nativeSiteConfig != null && (c1569370qpgLIZ = C1569390qpi.LIZ(nativeSiteConfig)) != null) {
            strLIZIZ = c1569370qpgLIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if ((webUrl == null || webUrl.length() == 0) && (strLIZIZ == null || strLIZIZ.length() == 0)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC21490618wn
    public boolean realHandle(C21490718wo clickDataModel, Context context) {
        String webUrl;
        String strLIZIZ;
        String downloadUrl;
        String appName;
        String appIcon;
        String packageName;
        C1569370qpg c1569370qpgLIZ;
        String type;
        Long creativeId;
        Long adId;
        String appData;
        String nativeSiteAdInfo;
        List<String> listLIZ;
        String siteId;
        String webUrl2;
        String webTitle;
        String openUrl;
        String str;
        String str2;
        Long creativeId2;
        Long groupId;
        JSONObject jSONObject;
        String nativeSiteConfig;
        AdData adData;
        String nativeSiteConfig2;
        C1569370qpg c1569370qpgLIZ2;
        Boolean boolInvoke;
        Intrinsics.checkNotNullParameter(clickDataModel, "clickDataModel");
        Function1<C21490718wo, Boolean> action = getAction();
        JSONObject jSONObject2 = null;
        if (action != null && (boolInvoke = action.invoke(clickDataModel)) != null) {
            return boolInvoke.booleanValue();
        }
        AdData adData2 = clickDataModel.LIZIZ;
        if (adData2 == null) {
            webUrl = null;
        } else {
            webUrl = adData2.getWebUrl();
        }
        AdData adData3 = clickDataModel.LIZIZ;
        if (adData3 != null && (nativeSiteConfig2 = adData3.getNativeSiteConfig()) != null && (c1569370qpgLIZ2 = C1569390qpi.LIZ(nativeSiteConfig2)) != null) {
            strLIZIZ = c1569370qpgLIZ2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        int mDownloadMode = 0;
        if (context == null || ((webUrl == null || webUrl.length() == 0) && (strLIZIZ == null || strLIZIZ.length() == 0))) {
            return false;
        }
        AdData adData4 = clickDataModel.LIZIZ;
        if (adData4 == null) {
            downloadUrl = null;
        } else {
            downloadUrl = adData4.getDownloadUrl();
        }
        String strLIZ = C927150a7q.LIZ(downloadUrl);
        AdData adData5 = clickDataModel.LIZIZ;
        if (adData5 == null) {
            appName = null;
        } else {
            appName = adData5.getAppName();
        }
        String strLIZ2 = C927150a7q.LIZ(appName);
        AdData adData6 = clickDataModel.LIZIZ;
        if (adData6 == null) {
            appIcon = null;
        } else {
            appIcon = adData6.getAppIcon();
        }
        String strLIZ3 = C927150a7q.LIZ(appIcon);
        if (strLIZ3 == null && ((adData = clickDataModel.LIZIZ) == null || (strLIZ3 = adData.getAvatarUrl()) == null)) {
            strLIZ3 = "";
        }
        AdData adData7 = clickDataModel.LIZIZ;
        if (adData7 == null) {
            packageName = null;
        } else {
            packageName = adData7.getPackageName();
        }
        String strLIZ4 = C927150a7q.LIZ(packageName);
        AdData adData8 = clickDataModel.LIZIZ;
        if (adData8 != null && (nativeSiteConfig = adData8.getNativeSiteConfig()) != null) {
            c1569370qpgLIZ = C1569390qpi.LIZ(nativeSiteConfig);
        } else {
            c1569370qpgLIZ = null;
        }
        C1558200qXf c1558200qXf = new C1558200qXf();
        AdData adData9 = clickDataModel.LIZIZ;
        if (adData9 == null) {
            type = null;
        } else {
            type = adData9.getType();
        }
        c1558200qXf.LIZIZ(type);
        AdData adData10 = clickDataModel.LIZIZ;
        if (adData10 == null) {
            creativeId = null;
        } else {
            creativeId = adData10.getCreativeId();
        }
        c1558200qXf.LJ(String.valueOf(creativeId));
        AdData adData11 = clickDataModel.LIZIZ;
        if (adData11 == null) {
            adId = null;
        } else {
            adId = adData11.getAdId();
        }
        c1558200qXf.LIZ(String.valueOf(adId));
        c1558200qXf.LJII(clickDataModel.LIZLLL);
        c1558200qXf.LIZJ(strLIZ3);
        c1558200qXf.LIZLLL(strLIZ2);
        AdData adData12 = clickDataModel.LIZIZ;
        if (adData12 == null) {
            appData = null;
        } else {
            appData = adData12.getAppData();
        }
        c1558200qXf.LIZ.getLynxData().LJ = appData;
        c1558200qXf.LJIIIZ(strLIZ4);
        c1558200qXf.LJFF(strLIZ);
        AdData adData13 = clickDataModel.LIZIZ;
        if (adData13 != null) {
            mDownloadMode = adData13.getMDownloadMode();
        }
        c1558200qXf.LIZ.getDownloadData().LJII = mDownloadMode;
        AdData adData14 = clickDataModel.LIZIZ;
        if (adData14 == null) {
            nativeSiteAdInfo = null;
        } else {
            nativeSiteAdInfo = adData14.getNativeSiteAdInfo();
        }
        c1558200qXf.LIZ.getLynxData().LIZJ = nativeSiteAdInfo;
        c1558200qXf.LIZ.getLynxData().LIZIZ = strLIZIZ;
        if (c1569370qpgLIZ == null) {
            listLIZ = null;
        } else {
            listLIZ = c1569370qpgLIZ.LIZ();
        }
        c1558200qXf.LJI(listLIZ);
        AdData adData15 = clickDataModel.LIZIZ;
        if (adData15 == null) {
            siteId = null;
        } else {
            siteId = adData15.getSiteId();
        }
        c1558200qXf.LIZ.getLynxData().LIZLLL = siteId;
        AdData adData16 = clickDataModel.LIZIZ;
        if (adData16 == null) {
            webUrl2 = null;
        } else {
            webUrl2 = adData16.getWebUrl();
        }
        c1558200qXf.LJIIJJI(webUrl2);
        AdData adData17 = clickDataModel.LIZIZ;
        if (adData17 == null) {
            webTitle = null;
        } else {
            webTitle = adData17.getWebTitle();
        }
        c1558200qXf.LJIIJ(webTitle);
        AdData adData18 = clickDataModel.LIZIZ;
        if (adData18 == null) {
            openUrl = null;
        } else {
            openUrl = adData18.getOpenUrl();
        }
        c1558200qXf.LJIIIIZZ(openUrl);
        boolean zLIZ = C1558270qXm.LIZ(c1558200qXf.LIZ, context);
        if (zLIZ) {
            C21390618gf clickMobParams = getClickMobParams();
            if (clickMobParams == null) {
                str = null;
            } else {
                str = clickMobParams.LIZ;
            }
            C21390618gf clickMobParams2 = getClickMobParams();
            if (clickMobParams2 == null) {
                str2 = null;
            } else {
                str2 = clickMobParams2.LIZIZ;
            }
            AdData adData19 = clickDataModel.LIZIZ;
            if (adData19 == null) {
                creativeId2 = null;
            } else {
                creativeId2 = adData19.getCreativeId();
            }
            String strValueOf = String.valueOf(creativeId2);
            String str3 = clickDataModel.LIZLLL;
            AdData adData20 = clickDataModel.LIZIZ;
            if (adData20 == null) {
                groupId = null;
            } else {
                groupId = adData20.getGroupId();
            }
            String strValueOf2 = String.valueOf(groupId);
            C21390618gf clickMobParams3 = getClickMobParams();
            if (clickMobParams3 == null) {
                jSONObject = null;
            } else {
                jSONObject = clickMobParams3.LIZLLL;
            }
            C21390618gf clickMobParams4 = getClickMobParams();
            if (clickMobParams4 != null) {
                jSONObject2 = clickMobParams4.LIZJ;
            }
            C21502618yj.LIZ("open_url_h5", str, "umeng", str2, strValueOf, str3, strValueOf2, jSONObject, jSONObject2);
        }
        return zLIZ;
    }
}
