package com.ss.android.ugc.aweme.poi.anchor.settings;

import X.C041T;
import android.os.Build;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.poi.anchor.ab.PoiVideoChannelPrefetch;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("poi_video_settings")
/* loaded from: classes33.dex */
public final class PoiVideoSetting {
    public static final PoiVideoSetting LIZ = new PoiVideoSetting();
    public static final List<PublishPageItem> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new PublishPageItem[]{new PublishPageItem("poiList", "lynx", "aweme://lynxview/?bundle=pages%2FpromotionList%2Ftemplate.js&channel=douyin_mp_publish_lynx_store_promotion&enable_fluency_collection=1&dynamic=1&hide_nav_bar=1&should_full_screen=1&trans_status_bar=0&experimental_adjust_pan=1&experimental_fix_status_bar=1&bdhm_bid=local_life_user_fe_video&enable_code_cache=1&requestAtConstructor=0&enableSnapshot=1&worktopAB=2&enableNoLocationPermission=0&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fdouyin_mp_publish_lynx_store_promotion%2Fpages%2FpromotionList%2Ftemplate.js"), new PublishPageItem("productList", "h5", "aweme://webview/?enable_prefetch=1&hybrid_sdk_version=bullet&use_bdx=1&awe_falcon=sh&url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Fpoi_mwa%2Fpublish_promotion%2F%3Fforce_theme%3Dlight%26status_bar_color%3DFFFFFF%26status_font_dark%3D1%26loading_bgcolor%3DFFFFFF%26font_scale%3D1.0%26hide_nav_bar%3D1%26enable_prefetch%3D1%26is_new_path%3D1")});
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(491));

    public static Boolean LIZJ() {
        PoiVideoSettingEntity poiVideoSettingEntityLJFF = LJFF();
        if (poiVideoSettingEntityLJFF != null) {
            return poiVideoSettingEntityLJFF.LJ();
        }
        return null;
    }

    public static PoiVideoSettingEntity LJFF() {
        return (PoiVideoSettingEntity) LIZJ.getValue();
    }

    public static VideoPredownloadGeckoConfig LJI() {
        PoiVideoSettingEntity poiVideoSettingEntityLJFF = LJFF();
        if (poiVideoSettingEntityLJFF != null) {
            return poiVideoSettingEntityLJFF.LJIILL();
        }
        return null;
    }

    public static String LJIIIZ() {
        String strLJIIJ;
        PoiVideoSettingEntity poiVideoSettingEntityLJFF = LJFF();
        if (poiVideoSettingEntityLJFF == null || (strLJIIJ = poiVideoSettingEntityLJFF.LJIIJ()) == null) {
            return "aweme://lynxview/?bundle=pages%2FpromotionList%2Ftemplate.js&channel=douyin_mp_publish_lynx_store_promotion&dynamic=1&hide_nav_bar=1&block_back_press=1&should_full_screen=1&trans_status_bar=0&experimental_adjust_pan=1&experimental_fix_status_bar=1&container_bg_color=app_theme&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fdouyin_mp_publish_lynx_store_promotion%2Fpages%2FpromotionList%2Ftemplate.js";
        }
        return strLJIIJ;
    }

    public static boolean LIZ() {
        Boolean boolLIZ;
        PoiVideoSettingEntity poiVideoSettingEntityLJFF = LJFF();
        if (poiVideoSettingEntityLJFF == null || (boolLIZ = poiVideoSettingEntityLJFF.LIZ()) == null || boolLIZ.booleanValue() || Build.VERSION.SDK_INT != 23) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Boolean boolLIZIZ;
        PoiVideoSettingEntity poiVideoSettingEntityLJFF = LJFF();
        if (poiVideoSettingEntityLJFF != null && (boolLIZIZ = poiVideoSettingEntityLJFF.LIZIZ()) != null) {
            return boolLIZIZ.booleanValue();
        }
        return true;
    }

    public static boolean LJII() {
        Boolean boolLJI;
        PoiVideoSettingEntity poiVideoSettingEntityLJFF = LJFF();
        if (poiVideoSettingEntityLJFF != null && (boolLJI = poiVideoSettingEntityLJFF.LJI()) != null) {
            return boolLJI.booleanValue();
        }
        return true;
    }

    public static List LJIIIIZZ() {
        PoiVideoSettingEntity poiVideoSettingEntityLJFF;
        List<PublishPageItem> listLJIIIZ;
        PoiVideoSettingEntity poiVideoSettingEntityLJFF2 = LJFF();
        if (poiVideoSettingEntityLJFF2 != null && poiVideoSettingEntityLJFF2.LJIIIZ() != null && (poiVideoSettingEntityLJFF = LJFF()) != null && (listLJIIIZ = poiVideoSettingEntityLJFF.LJIIIZ()) != null && listLJIIIZ.size() > 0) {
            PoiVideoSettingEntity poiVideoSettingEntityLJFF3 = LJFF();
            if (poiVideoSettingEntityLJFF3 == null) {
                return null;
            }
            return poiVideoSettingEntityLJFF3.LJIIIZ();
        }
        return LIZIZ;
    }

    public static String LJIIJ() {
        String strLJIIJJI;
        PoiVideoSettingEntity poiVideoSettingEntityLJFF = LJFF();
        if (poiVideoSettingEntityLJFF != null) {
            strLJIIJJI = poiVideoSettingEntityLJFF.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        if (C041T.LIZ(strLJIIJJI)) {
            PoiVideoSettingEntity poiVideoSettingEntityLJFF2 = LJFF();
            if (poiVideoSettingEntityLJFF2 == null) {
                return null;
            }
            return poiVideoSettingEntityLJFF2.LJIIJJI();
        }
        return "aweme://lynxview/?bundle=pages%2FtitleBar%2Ftemplate.js&channel=douyin_mp_publish_lynx_store_promotion&enable_fluency_collection=1&dynamic=1&hide_nav_bar=1&should_full_screen=1&trans_status_bar=0&experimental_adjust_pan=1&experimental_fix_status_bar=1&bdhm_bid=local_life_user_fe_video&worktopAB=2&serverUserTypeAB=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fdouyin_mp_publish_lynx_store_promotion%2Fpages%2FtitleBar%2Ftemplate.js";
    }

    public static String[] LIZLLL() {
        PoiVideoSettingEntity poiVideoSettingEntityLJFF;
        VideoPredownloadGeckoConfig videoPredownloadGeckoConfigLJIILL;
        List<String> appLaunchSchemaList;
        ArrayList arrayList = new ArrayList();
        arrayList.add(LJIIIZ());
        arrayList.add(LJIIJ());
        List<PublishPageItem> listLJIIIIZZ = LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            for (PublishPageItem publishPageItem : listLJIIIIZZ) {
                if (Intrinsics.areEqual(publishPageItem.getType(), "lynx")) {
                    arrayList.add(publishPageItem.getSchema());
                }
            }
        }
        if (PoiVideoChannelPrefetch.LIZIZ == 1 && (poiVideoSettingEntityLJFF = LJFF()) != null && (videoPredownloadGeckoConfigLJIILL = poiVideoSettingEntityLJFF.LJIILL()) != null && (appLaunchSchemaList = videoPredownloadGeckoConfigLJIILL.getAppLaunchSchemaList()) != null) {
            arrayList.addAll(appLaunchSchemaList);
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static String[] LJ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(LJIIIZ());
        arrayList.add(LJIIJ());
        List<PublishPageItem> listLJIIIIZZ = LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            for (PublishPageItem publishPageItem : listLJIIIIZZ) {
                if (Intrinsics.areEqual(publishPageItem.getType(), "lynx")) {
                    arrayList.add(publishPageItem.getSchema());
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }
}
