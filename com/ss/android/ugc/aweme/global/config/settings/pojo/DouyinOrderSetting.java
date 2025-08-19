package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class DouyinOrderSetting {

    @SerializedName("abtest")
    public List<String> abtest;

    @SerializedName("homepage_cdn")
    public String homepageCdn;

    @SerializedName("homepage_left")
    public String homepageLeft;

    @SerializedName("mallTopTabIconConfig")
    public Map mallTopTabIconConfig;

    @SerializedName("origin_mall")
    public String originMallSchema;

    @SerializedName("schema")
    public String schema;

    @SerializedName("slide_order_schema")
    public String slideOrderSchema;

    @SerializedName("slide_order_title")
    public String slideOrderTitle;

    @SerializedName("storageKeys")
    public List<String> storageKeys;

    @SerializedName("xtab")
    public String xtab;

    public List<String> getAbtest() throws NullValueException {
        List<String> list = this.abtest;
        if (list != null) {
            return list;
        }
        throw new NullValueException();
    }

    public String getHomepageCdn() throws NullValueException {
        String str = this.homepageCdn;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getHomepageLeft() throws NullValueException {
        String str = this.homepageLeft;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Object getMallTopTabIconConfig() throws NullValueException {
        Map map = this.mallTopTabIconConfig;
        if (map != null) {
            return map;
        }
        throw new NullValueException();
    }

    public String getOriginMallSchema() throws NullValueException {
        String str = this.originMallSchema;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getSchema() throws NullValueException {
        String str = this.schema;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getSlideOrderSchema() throws NullValueException {
        String str = this.slideOrderSchema;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getSlideOrderTitle() throws NullValueException {
        String str = this.slideOrderTitle;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public List<String> getStorageKeys() throws NullValueException {
        List<String> list = this.storageKeys;
        if (list != null) {
            return list;
        }
        throw new NullValueException();
    }

    public String getXtab() throws NullValueException {
        String str = this.xtab;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
