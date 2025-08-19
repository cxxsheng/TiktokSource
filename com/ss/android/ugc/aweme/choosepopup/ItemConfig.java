package com.ss.android.ugc.aweme.choosepopup;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class ItemConfig implements Serializable {

    @Expose(deserialize = false, serialize = false)
    public final transient Integer a;

    @Expose(deserialize = false, serialize = false)
    public final transient Function0<Boolean> b;

    @SerializedName("click_event")
    public final EventConfig clickEvent;

    @SerializedName("handler_data")
    public final Map<String, Object> handlerData;

    @SerializedName("handler_name")
    public final String handlerName;

    @SerializedName("icon_dark")
    public final UrlModel iconDark;

    @SerializedName("icon_light")
    public final UrlModel iconLight;

    @SerializedName("is_normal_shot")
    public final Boolean isNormalShot;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("subtitle")
    public final String subtitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final Function0<Boolean> getAction() {
        return this.b;
    }

    public final EventConfig getClickEvent() {
        return this.clickEvent;
    }

    public final Map<String, Object> getHandlerData() {
        return this.handlerData;
    }

    public final String getHandlerName() {
        return this.handlerName;
    }

    public final UrlModel getIconDark() {
        return this.iconDark;
    }

    public final UrlModel getIconLight() {
        return this.iconLight;
    }

    public final Integer getIconRes() {
        return this.a;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Boolean isNormalShot() {
        return this.isNormalShot;
    }

    public ItemConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public final UrlModel getIcon() {
        if (TiktokSkinHelper.isNightMode()) {
            return this.iconDark;
        }
        return this.iconLight;
    }

    public ItemConfig(UrlModel urlModel, UrlModel urlModel2, String str, String str2, String str3, Boolean bool, EventConfig eventConfig, String str4, Map<String, ? extends Object> map, Integer num, Function0<Boolean> function0) {
        this.iconLight = urlModel;
        this.iconDark = urlModel2;
        this.title = str;
        this.subtitle = str2;
        this.schema = str3;
        this.isNormalShot = bool;
        this.clickEvent = eventConfig;
        this.handlerName = str4;
        this.handlerData = map;
        this.a = num;
        this.b = function0;
    }
}
