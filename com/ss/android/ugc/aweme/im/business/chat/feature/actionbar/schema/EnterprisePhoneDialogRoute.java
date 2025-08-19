package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C1726020uuL;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class EnterprisePhoneDialogRoute extends BaseActionbarRoute {
    public static final C1726020uuL Companion = new Object() { // from class: X.0uuL
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return super.checkMustHadParam();
    }

    private final List<OfflineInfo.Phone> getPhoneList(Bundle bundle) {
        String str;
        List arrayList;
        String string = bundle.getString("phone_list");
        if (string == null) {
            str = "";
        } else {
            str = string;
        }
        IMLog.i("phoneJsonArray=".concat(str));
        try {
            arrayList = (List) GsonUtil.LJFF(string, new TypeToken<List<OfflineInfo.Phone>>() { // from class: X.0uuK
            }.getType());
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.sc.ent93", "gpholi", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("EnterprisePhoneDialogRoute phoneList parse error:", e);
            arrayList = new ArrayList();
        }
        IMLog.i("phoneList.size=" + arrayList.size());
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        Activity activity;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.FALSE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterprisePhoneDialogRoute url=");
        sb.append(url);
        IMLog.i(StringBuilderCache.release(sb));
        View viewFindViewById = null;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        HashMap map = new HashMap();
        map.put("position_tag", bundle.getString("position_tag"));
        map.put("m_key", bundle.getString("sec_uid"));
        map.put("enterprise_tab_extra", bundle.getString("enterprise_tab_extra"));
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        JSONObject jSONObjectLJJIII = platformAbility.getEnterprise().LJJIII();
        platformAbility.getEnterprise().LJIJJLI();
        map.put("gscenario", jSONObjectLJJIII);
        Boolean bool = Boolean.TRUE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c73904.d84095", bool);
        btmItemBuilder.setAddBtmChain(true);
        btmItemBuilder.setBtmChainLength(platformAbility.getEnterprise().LJ());
        if (activity != null) {
            viewFindViewById = activity.findViewById(R.id.cuo);
        }
        btmItemBuilder.withView(viewFindViewById);
        platformAbility.getEnterprise().LJIILLIIL(activity, getPhoneList(bundle), map, btmItemBuilder.build());
        return bool;
    }
}
