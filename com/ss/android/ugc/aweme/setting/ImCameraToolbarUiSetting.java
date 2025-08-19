package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_camera_toolbar_margin_setting")
/* loaded from: classes24.dex */
public final class ImCameraToolbarUiSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final ConfigDataList DEFAULT;
    public static final ImCameraToolbarUiSetting INSTANCE = new ImCameraToolbarUiSetting();
    public static final Lazy marginConfigList$delegate;

    public static final class ConfigDataList {

        @SerializedName("config_data_list")
        public List<ConfigInfo> dataList;

        public final ConfigDataList copy(List<ConfigInfo> list) {
            return new ConfigDataList(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ConfigDataList) && Intrinsics.areEqual(this.dataList, ((ConfigDataList) obj).dataList);
        }

        public int hashCode() {
            List<ConfigInfo> list = this.dataList;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ConfigDataList(dataList=");
            sb.append(this.dataList);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<ConfigInfo> getDataList() {
            return this.dataList;
        }

        public ConfigDataList() {
            this(null);
        }

        public final void setDataList(List<ConfigInfo> list) {
            this.dataList = list;
        }

        public ConfigDataList(List<ConfigInfo> list) {
            this.dataList = list;
        }
    }

    public static final class ConfigInfo {

        @SerializedName("margin")
        public final Integer margin;

        @SerializedName("shoot_way")
        public final String shootWay;

        public final ConfigInfo copy(String str, Integer num) {
            return new ConfigInfo(str, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConfigInfo)) {
                return false;
            }
            ConfigInfo configInfo = (ConfigInfo) obj;
            return Intrinsics.areEqual(this.shootWay, configInfo.shootWay) && Intrinsics.areEqual(this.margin, configInfo.margin);
        }

        public int hashCode() {
            String str = this.shootWay;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.margin;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ConfigInfo(shootWay=");
            sb.append(this.shootWay);
            sb.append(", margin=");
            sb.append(this.margin);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getMargin() {
            return this.margin;
        }

        public final String getShootWay() {
            return this.shootWay;
        }

        public ConfigInfo() {
            this("", 0);
        }

        public ConfigInfo(String str, Integer num) {
            this.shootWay = str;
            this.margin = num;
        }
    }

    private final ConfigDataList getMarginConfigList() {
        return (ConfigDataList) marginConfigList$delegate.getValue();
    }

    public final int getImStoryConfig() {
        Object next;
        Integer margin;
        List<ConfigInfo> dataList = getMarginConfigList().getDataList();
        if (dataList != null) {
            Iterator<T> it = dataList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((ConfigInfo) next).getShootWay(), "im_shoot")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ConfigInfo configInfo = (ConfigInfo) next;
            if (configInfo != null && (margin = configInfo.getMargin()) != null) {
                return margin.intValue();
            }
            return 0;
        }
        return 0;
    }

    static {
        ConfigDataList configDataList = new ConfigDataList(null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ConfigInfo("im_shoot", 120));
        arrayList.add(new ConfigInfo("im_album", 120));
        arrayList.add(new ConfigInfo("group_ensemble", 130));
        configDataList.setDataList(arrayList);
        DEFAULT = configDataList;
        marginConfigList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(503));
    }

    public final int getImOtherMargin(String shootWay) {
        Object next;
        Integer margin;
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        List<ConfigInfo> dataList = getMarginConfigList().getDataList();
        if (dataList != null) {
            Iterator<T> it = dataList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((ConfigInfo) next).getShootWay(), shootWay)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ConfigInfo configInfo = (ConfigInfo) next;
            if (configInfo != null && (margin = configInfo.getMargin()) != null) {
                return margin.intValue();
            }
            return 0;
        }
        return 0;
    }
}
