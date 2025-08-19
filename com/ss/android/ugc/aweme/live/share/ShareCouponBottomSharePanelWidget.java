package com.ss.android.ugc.aweme.live.share;

import X.C1484250ocO;
import X.C1677430tdy;
import X.C1FZO;
import X.C2343671Ghu;
import X.C404930FnU;
import X.C513001sT;
import X.InterfaceC1677460te1;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewPriority;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class ShareCouponBottomSharePanelWidget implements ISharePanelBottomOfTitleViewService {
    public static volatile ShareCouponBottomSharePanelWidget LIZ;

    public static ShareCouponBottomSharePanelWidget LIZIZ() {
        if (LIZ == null) {
            synchronized (ShareCouponBottomSharePanelWidget.class) {
                if (LIZ == null) {
                    LIZ = new ShareCouponBottomSharePanelWidget();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService
    public final SharePanelBottomOfTitleViewPriority getPriority() {
        return SharePanelBottomOfTitleViewPriority.DEFAULT;
    }

    @Override // com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService
    public final SharePanelBottomOfTitleViewTag getTag() {
        return SharePanelBottomOfTitleViewTag.LIVE_LIFE_SERVICE;
    }

    @Override // com.ss.android.ugc.aweme.share.bottomoftitle.ISharePanelBottomOfTitleViewService
    public final View LIZ(SharePackage sharePackage, Context context, final Dialog dialog) {
        Object obj;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        C1484250ocO c1484250ocO;
        String strLIZ;
        String strLJJIII;
        Map<String, Object> mapLIZIZ;
        String strLJFF;
        Map<String, Object> mapLIZIZ2;
        String strLJFF2;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C1677430tdy c1677430tdy = new C1677430tdy(context);
        ViewGroup.LayoutParams layoutParams = c1677430tdy.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            float f = 16;
            marginLayoutParams.leftMargin = (int) C1FZO.LIZIZ(f);
            marginLayoutParams.rightMargin = (int) C1FZO.LIZIZ(f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1677430tdy, layoutParams);
        Object obj2 = sharePackage.getExtras().get("share_info");
        if (((obj2 != null && (obj2 instanceof String) && (strOptString = (String) obj2) != null) || ((obj = sharePackage.getExtras().get("custom_params")) != null && (obj instanceof String) && ((CharSequence) obj).length() > 0 && (jSONObjectOptJSONObject = new JSONObject((String) obj).optJSONObject("local_life_params")) != null && (strOptString = jSONObjectOptJSONObject.optString("share_info")) != null)) && (c1484250ocO = (C1484250ocO) GsonUtil.fromJson(strOptString, C1484250ocO.class)) != null) {
            C404930FnU c404930FnULIZ = c1484250ocO.LIZ();
            if (c404930FnULIZ != null) {
                strLIZ = c404930FnULIZ.LIZ();
            } else {
                strLIZ = null;
            }
            Pair pair = new Pair(c1484250ocO, strLIZ);
            Pair pair2 = new Pair(pair.getFirst(), new JSONObject((String) pair.getSecond()));
            C1484250ocO c1484250ocO2 = (C1484250ocO) pair2.getFirst();
            Object second = pair2.getSecond();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C404930FnU c404930FnULIZ2 = c1484250ocO2.LIZ();
            if (c404930FnULIZ2 != null && (mapLIZIZ2 = c404930FnULIZ2.LIZIZ()) != null && (strLJFF2 = C513001sT.LJFF(mapLIZIZ2, "assign_record_id")) != null) {
                linkedHashMap.put("assign_record_id", strLJFF2);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(LiveLocalLifeViewModel.f11070O);
            linkedHashMap2.put("room_id", liveLocalLifeRoomInfoLJFF.getRoomId());
            linkedHashMap2.put("anchor_id", liveLocalLifeRoomInfoLJFF.getAnchorId());
            linkedHashMap2.put("enter_from", "live");
            linkedHashMap2.put("enter_from_merge", liveLocalLifeRoomInfoLJFF.getEnterFromMerge());
            linkedHashMap2.put("enter_method", liveLocalLifeRoomInfoLJFF.getEnterMethod());
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(liveLocalLifeRoomInfoLJFF.getClickMethod())) {
                linkedHashMap2.put("click_method", liveLocalLifeRoomInfoLJFF.getClickMethod());
            }
            linkedHashMap2.put("life_share_id", liveLocalLifeRoomInfoLJFF.getLifeShareId());
            C404930FnU c404930FnULIZ3 = c1484250ocO2.LIZ();
            if (c404930FnULIZ3 != null && (mapLIZIZ = c404930FnULIZ3.LIZIZ()) != null && (strLJFF = C513001sT.LJFF(mapLIZIZ, "head_enter_method")) != null) {
                linkedHashMap2.put("head_enter_method", strLJFF);
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("extra_log", linkedHashMap2);
            linkedHashMap3.put("collect_coupon_params", linkedHashMap);
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            linkedHashMap4.put("share_play_card_data", second);
            linkedHashMap4.put("extra_params", linkedHashMap3);
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            linkedHashMap5.put("share_panel_play_info", linkedHashMap4);
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            C2343671Ghu c2343671Ghu = (C2343671Ghu) SettingsManager.getInstance().getValueSafely("live_local_life_settings", C2343671Ghu.class, null);
            if (c2343671Ghu == null || (strLJJIII = c2343671Ghu.LJJIII()) == null) {
                strLJJIII = "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fwebcast%2Ffalcon%2Fdouyin%2Fmp_live_lynx_entry_coupon%2Fshare_panel_coupon%2Findex%2Ftemplate.js";
            }
            linkedHashMap6.put("url", strLJJIII);
            linkedHashMap6.put("data", linkedHashMap5);
            c1677430tdy.setData(linkedHashMap6);
            c1677430tdy.setActionListener(new InterfaceC1677460te1() { // from class: X.1Gcp
                @Override // X.InterfaceC1677460te1
                public final void close() {
                    if (dialog.isShowing()) {
                        dialog.dismiss();
                    }
                }
            });
        }
        return c1677430tdy;
    }
}
