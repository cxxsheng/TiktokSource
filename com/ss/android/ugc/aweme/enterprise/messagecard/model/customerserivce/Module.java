package com.ss.android.ugc.aweme.enterprise.messagecard.model.customerserivce;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class Module implements Serializable {
    public transient Map<String, Module> a;

    @SerializedName("action")
    public final Action action;
    public transient String b;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final List<String> description;

    @SerializedName("id")
    public final String id;

    @SerializedName("level_cnt")
    public final String levelCnt;

    @SerializedName("list_value")
    public final List<String> listValue;

    @SerializedName("module_type")
    public final String moduleType;

    @SerializedName("modules")
    public final List<Module> modules;

    @SerializedName("placeholder")
    public final String placeholder;

    @SerializedName("props")
    public final String props;

    @SerializedName("text")
    public final String text;

    public final Module copy(String str, String str2, String str3, Action action, String str4, List<String> list, List<Module> list2, String str5, String str6, List<String> list3) {
        return new Module(str, str2, str3, action, str4, list, list2, str5, str6, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Module)) {
            return false;
        }
        Module module = (Module) obj;
        return Intrinsics.areEqual(this.moduleType, module.moduleType) && Intrinsics.areEqual(this.text, module.text) && Intrinsics.areEqual(this.id, module.id) && Intrinsics.areEqual(this.action, module.action) && Intrinsics.areEqual(this.levelCnt, module.levelCnt) && Intrinsics.areEqual(this.description, module.description) && Intrinsics.areEqual(this.modules, module.modules) && Intrinsics.areEqual(this.placeholder, module.placeholder) && Intrinsics.areEqual(this.props, module.props) && Intrinsics.areEqual(this.listValue, module.listValue);
    }

    public int hashCode() {
        String str = this.moduleType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.id;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Action action = this.action;
        int iHashCode4 = (iHashCode3 + (action == null ? 0 : action.hashCode())) * 31;
        String str4 = this.levelCnt;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.description;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<Module> list2 = this.modules;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str5 = this.placeholder;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.props;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<String> list3 = this.listValue;
        return iHashCode9 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Module(moduleType=");
        sb.append(this.moduleType);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", levelCnt=");
        sb.append(this.levelCnt);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", modules=");
        sb.append(this.modules);
        sb.append(", placeholder=");
        sb.append(this.placeholder);
        sb.append(", props=");
        sb.append(this.props);
        sb.append(", listValue=");
        sb.append(this.listValue);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Action getAction() {
        return this.action;
    }

    public final String getApi() {
        return this.b;
    }

    public final List<String> getDescription() {
        return this.description;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLevelCnt() {
        return this.levelCnt;
    }

    public final List<String> getListValue() {
        return this.listValue;
    }

    public final String getModuleType() {
        return this.moduleType;
    }

    public final List<Module> getModules() {
        return this.modules;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final String getProps() {
        return this.props;
    }

    public final String getText() {
        return this.text;
    }

    public Module() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final Map<String, Module> getInnerModuleMap() {
        Map<String, Module> map = this.a;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("innerModulesMap");
            return null;
        }
        return map;
    }

    public final void flattenInnerModules() {
        String api;
        if (this.modules == null) {
            return;
        }
        this.a = new LinkedHashMap();
        for (Module module : this.modules) {
            if (module.id != null) {
                Action action = module.action;
                Map<String, Module> map = null;
                if (action != null) {
                    api = action.getApi();
                } else {
                    api = null;
                }
                this.b = api;
                Map<String, Module> map2 = this.a;
                if (map2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("innerModulesMap");
                } else {
                    map = map2;
                }
                map.put(module.id, module);
            }
        }
    }

    public final void setApi(String str) {
        this.b = str;
    }

    public final Module getInnerModule(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Map<String, Module> map = this.a;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("innerModulesMap");
            map = null;
        }
        return map.get(id);
    }

    public Module(String str, String str2, String str3, Action action, String str4, List<String> list, List<Module> list2, String str5, String str6, List<String> list3) {
        this.moduleType = str;
        this.text = str2;
        this.id = str3;
        this.action = action;
        this.levelCnt = str4;
        this.description = list;
        this.modules = list2;
        this.placeholder = str5;
        this.props = str6;
        this.listValue = list3;
    }
}
