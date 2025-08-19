package com.ss.android.ugc.aweme.discover.mob;

import X.C0YYL;
import X.C0ZHL;
import X.C1972707hK;
import X.C888150Ym2;
import X.C898070Z4w;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.discover.model.EntityPaths;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.aweme.DcmInfo;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class MobUtilsKt {
    public static final Map<String, Object> LIZJ(FeedModel feedModel) {
        JsonObject asJsonObject;
        Intrinsics.checkNotNullParameter(feedModel, "<this>");
        JsonObject log = feedModel.getLog();
        if (log != null && (asJsonObject = log.getAsJsonObject("pass_through")) != null) {
            Type type = new TypeToken<Map<String, Object>>() { // from class: X.088I
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            Object objFromJson = GsonProtectorUtils.fromJson(C898070Z4w.LIZ, asJsonObject, type);
            Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            Map<String, Object> mapAsMutableMap = TypeIntrinsics.asMutableMap(objFromJson);
            FormatExtensionKtKt.LIZ(mapAsMutableMap);
            return mapAsMutableMap;
        }
        return null;
    }

    public static final void LIZ(BaseSearchResultMobEvent<?> baseSearchResultMobEvent, ItemMobParam itemMobParam) {
        Intrinsics.checkNotNullParameter(baseSearchResultMobEvent, "<this>");
        if (itemMobParam == null) {
            return;
        }
        baseSearchResultMobEvent.LJJIIJ(itemMobParam.LJJLJLI);
        baseSearchResultMobEvent.LJJIJIIJI(itemMobParam.LJII);
        baseSearchResultMobEvent.LJJLIIIJL(itemMobParam.LJIILLIIL);
        baseSearchResultMobEvent.LJJLIIJ(Integer.valueOf(itemMobParam.LJIIZILJ));
    }

    public static final ItemMobParam LIZIZ(CachalotContext cachalotContext, int i, JSONObject jSONObject, LogPbBean logPbBean) {
        String str;
        String str2;
        String strLIZ;
        String strOptString;
        Map<String, Object> dcmExtra;
        Fragment fragment;
        PageConfig pageConfig;
        String str3;
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        SearchCommonMobParam searchCommonMobParam = (SearchCommonMobParam) cachalotContext.LIZLLL(SearchCommonMobParam.class);
        String str4 = "";
        if (searchCommonMobParam == null) {
            str = "";
            str2 = "";
        } else {
            str2 = searchCommonMobParam.LIZ;
            str = searchCommonMobParam.LIZIZ;
        }
        if (logPbBean == null) {
            logPbBean = new LogPbBean();
        }
        String imprId = logPbBean.getImprId();
        if (imprId == null) {
            imprId = "";
        }
        String strLJFF = C1972707hK.LIZ.LJFF(imprId);
        String strLIZ2 = C0YYL.LIZ(cachalotContext);
        if (strLIZ2 == null) {
            strLIZ2 = "";
        }
        C0ZHL c0zhl = (C0ZHL) cachalotContext.LIZLLL(C0ZHL.class);
        if (c0zhl != null && (pageConfig = c0zhl.LJ) != null && (str3 = pageConfig.LIZ) != null) {
            str4 = str3;
        }
        DcmInfo dcmInfo = null;
        if (c0zhl != null && (fragment = c0zhl.LIZIZ) != null) {
            strLIZ = C888150Ym2.LIZ(fragment);
        } else {
            strLIZ = null;
        }
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        itemMobParam.LJII = strLIZ2;
        itemMobParam.LIZ = false;
        itemMobParam.LJIIZILJ(str2);
        itemMobParam.LJIILJJIL = imprId;
        Intrinsics.checkNotNull(strLJFF);
        itemMobParam.LJIILL(strLJFF);
        itemMobParam.LJIILL = logPbBean;
        itemMobParam.LJIIZILJ = i;
        itemMobParam.LJIJ(str);
        itemMobParam.LIZLLL = str4;
        itemMobParam.LJ = str4;
        itemMobParam.LJIJJLI(AFLambdaS353S0000000_1.get$arr$(138));
        EntityPaths.Companion.getClass();
        if (jSONObject != null && (strOptString = jSONObject.optString("entity_paths")) != null) {
            try {
                Object objFromJson = C898070Z4w.LIZ.fromJson(strOptString, EntityPaths.class);
                DcmInfo dcmInfo2 = ((EntityPaths) objFromJson).getDcmInfo();
                if (dcmInfo2 != null && (dcmExtra = dcmInfo2.getDcmExtra()) != null) {
                    FormatExtensionKtKt.LIZ(dcmExtra);
                }
                EntityPaths entityPaths = (EntityPaths) objFromJson;
                if (entityPaths != null) {
                    dcmInfo = entityPaths.getDcmInfo();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mo.ent73", "f", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        itemMobParam.LJJZZIII = dcmInfo;
        itemMobParam.LJJLJLI = strLIZ;
        return itemMobParam;
    }
}
