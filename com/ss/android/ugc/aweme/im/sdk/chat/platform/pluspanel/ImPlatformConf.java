package com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel;

import X.C1726380uuv;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.List;

/* loaded from: classes29.dex */
public final class ImPlatformConf extends BaseResponse {

    @SerializedName("dynamic_conv_setting_item_list")
    public List<Object> dynamicConvSettingItemList;

    @SerializedName("last_update_time")
    public Long lastUpdateTime;

    @SerializedName("menu_item_list")
    public List<C1726380uuv> menuItemList;

    @SerializedName("plus_panel_list")
    public List<PlusPanelStruct> plus_panel_list;

    @SerializedName("type")
    public Integer type;

    public final List<Object> getDynamicConvSettingItemList() {
        return this.dynamicConvSettingItemList;
    }

    public final Long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public final List<C1726380uuv> getMenuItemList() {
        return this.menuItemList;
    }

    public final List<PlusPanelStruct> getPlus_panel_list() {
        return this.plus_panel_list;
    }

    public final Integer getType() {
        return this.type;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImPlatformConf(plus_panel_list=");
        sb.append(this.plus_panel_list);
        sb.append(", menuItemList=");
        sb.append(this.menuItemList);
        sb.append(", dynamicConvSettingItemList=");
        sb.append(this.dynamicConvSettingItemList);
        sb.append(", lastUpdateTime=");
        sb.append(this.lastUpdateTime);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setDynamicConvSettingItemList(List<Object> list) {
        this.dynamicConvSettingItemList = list;
    }

    public final void setLastUpdateTime(Long l) {
        this.lastUpdateTime = l;
    }

    public final void setMenuItemList(List<C1726380uuv> list) {
        this.menuItemList = list;
    }

    public final void setPlus_panel_list(List<PlusPanelStruct> list) {
        this.plus_panel_list = list;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final String getData(int i) {
        if (i == ConfType.PANEL.getType()) {
            return GsonProtectorUtils.toJson(new Gson(), this.plus_panel_list);
        }
        if (i == ConfType.MENU.getType()) {
            return GsonProtectorUtils.toJson(new Gson(), this.menuItemList);
        }
        if (i == ConfType.CONVSETTING.getType()) {
            return GsonProtectorUtils.toJson(new Gson(), this.dynamicConvSettingItemList);
        }
        return "";
    }

    public final void setData(String str) {
        try {
            Integer num = this.type;
            int type = ConfType.PANEL.getType();
            if (num != null && num.intValue() == type) {
                this.plus_panel_list = (List) GsonUtil.LJFF(str, new TypeToken<List<? extends PlusPanelStruct>>() { // from class: X.0uqu
                }.getType());
                return;
            }
            int type2 = ConfType.MENU.getType();
            if (num != null && num.intValue() == type2) {
                this.menuItemList = (List) GsonUtil.LJFF(str, new TypeToken<List<? extends C1726380uuv>>() { // from class: X.0uqv
                }.getType());
                return;
            }
            int type3 = ConfType.CONVSETTING.getType();
            if (num != null && num.intValue() == type3) {
                this.dynamicConvSettingItemList = (List) GsonUtil.LJFF(str, new TypeToken<List<Object>>() { // from class: X.08Be
                }.getType());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.pla.plu10.imp20", "sed", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
    }
}
