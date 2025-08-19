package com.ss.android.ugc.aweme.sidebar.service;

import X.C0XHP;
import X.C0XPC;
import X.C0XSH;
import X.C849850XFk;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.experiment.ShowTwoListInSettingsExp;
import com.ss.android.ugc.aweme.sidebar.IHomeSideBarDefaultData;
import com.ss.android.ugc.aweme.sidebar.SideBarConst$ModuleUiType;
import com.ss.android.ugc.aweme.sidebar.diff.IHomeSideBarDiffService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes14.dex */
public final class HomeSideBarDiffServiceImpl implements IHomeSideBarDiffService {
    public static volatile HomeSideBarDiffServiceImpl LIZ;

    public static HomeSideBarDiffServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (HomeSideBarDiffServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new HomeSideBarDiffServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.diff.IHomeSideBarDiffService
    public final String LIZ() {
        return "homepage_home";
    }

    @Override // com.ss.android.ugc.aweme.sidebar.diff.IHomeSideBarDiffService
    public final boolean enableLeftSideBar() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.diff.IHomeSideBarDiffService
    public final C0XPC LIZJ() {
        IHomeSideBarDefaultData iHomeSideBarDefaultDataLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeSideBarDefaultData.class, false);
        if (serviceFromMap != null) {
            iHomeSideBarDefaultDataLIZIZ = (IHomeSideBarDefaultData) serviceFromMap;
        } else {
            iHomeSideBarDefaultDataLIZIZ = HomeSideBarDefaultDataImpl.LIZIZ();
        }
        return new C0XPC(0, iHomeSideBarDefaultDataLIZIZ.LIZ(), null, null, null, null, null, "default", 1, null, null);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.diff.IHomeSideBarDiffService
    public final C0XPC LIZIZ() {
        List listListOf;
        if (((Boolean) ShowTwoListInSettingsExp.LIZ.getValue()).booleanValue()) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C849850XFk[]{C0XSH.LIZ(), C0XSH.LIZLLL(), C0XSH.LIZIZ(), C0XSH.LIZJ()});
        } else {
            C849850XFk[] c849850XFkArr = new C849850XFk[5];
            c849850XFkArr[0] = C0XSH.LIZ();
            c849850XFkArr[1] = C0XSH.LIZLLL();
            c849850XFkArr[2] = C0XSH.LIZIZ();
            c849850XFkArr[3] = C0XSH.LIZJ();
            String value = SideBarConst$ModuleUiType.VERTICAL_LIST.getValue();
            C0XHP[] c0xhpArr = new C0XHP[2];
            c0xhpArr[0] = new C0XHP("personal_info_collection", "personal_info_collection_component", false, false, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushMessage.KEY_TITLE, "个人信息收集清单"), TuplesKt.to("left_icon", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("light", "https://p6.douyinpic.com/aweme-server-static-resource/profile_gerenxinxi_light.png~tplv-obj.image"), TuplesKt.to("dark", "https://p6.douyinpic.com/aweme-server-static-resource/profile_gerenxinxi_dark.png~tplv-obj.image"))), TuplesKt.to("schema", "https://api.amemv.com/ucenter_web/app/aweme/personal_information_v2?append_common_params=1&hide_nav_bar=1")));
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to(MiPushMessage.KEY_TITLE, "第三方信息共享清单");
            pairArr[1] = TuplesKt.to("left_icon", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("light", "https://p6.douyinpic.com/aweme-server-static-resource/profile_disanfang_light.png~tplv-obj.image"), TuplesKt.to("dark", "https://p6.douyinpic.com/aweme-server-static-resource/profile_disanfang_dark.png~tplv-obj.image")));
            String thirdPartyList = ComplianceBusinessServiceImpl.LIZ().getThirdPartyList();
            if (thirdPartyList == null) {
                thirdPartyList = "https://aweme.snssdk.com/falcon/douyin/agreements/?aid=6765318474873964556&hide_nav_bar=1&hide_nav_bar=1";
            }
            pairArr[2] = TuplesKt.to("schema", thirdPartyList);
            c0xhpArr[1] = new C0XHP("partner_list", "profile_partner_list_component", false, false, MapsKt__MapsKt.mutableMapOf(pairArr));
            c849850XFkArr[4] = new C849850XFk(value, "", null, CollectionsKt__CollectionsKt.mutableListOf(c0xhpArr), false, 0, "", "", 0);
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) c849850XFkArr);
        }
        return new C0XPC(0, listListOf, null, null, null, null, null, "profile_default", 0, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_notification", "homepage_profile"}), null);
    }
}
