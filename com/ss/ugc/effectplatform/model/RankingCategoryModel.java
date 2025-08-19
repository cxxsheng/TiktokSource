package com.ss.ugc.effectplatform.model;

import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class RankingCategoryModel implements Serializable {
    public UrlModel icon;
    public String id;
    public String key;
    public String name;
    public String[] tags;
    public Integer type;

    public UrlModel getIcon() {
        return this.icon;
    }

    public String getId() {
        return this.id;
    }

    public String getKey() {
        return this.key;
    }

    public String getName() {
        return this.name;
    }

    public String[] getTags() {
        return this.tags;
    }

    public Integer getType() {
        return this.type;
    }

    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder("RankingCategoryModel(id='");
        sb.append(getId());
        sb.append("', name='");
        sb.append(getName());
        sb.append("', icon=");
        sb.append(getIcon());
        sb.append(", key='");
        sb.append(getKey());
        sb.append("', type=");
        sb.append(getType());
        sb.append(", tags=");
        String[] tags = getTags();
        if (tags == null) {
            string = null;
        } else {
            string = Arrays.toString(tags);
            Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
        }
        sb.append((Object) string);
        sb.append(')');
        return sb.toString();
    }

    public void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public void setTags(String[] strArr) {
        this.tags = strArr;
    }

    public void setType(Integer num) {
        this.type = num;
    }

    public void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public void setKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.key = str;
    }

    public void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public RankingCategoryModel(String id, String name, UrlModel urlModel, String key, Integer num, String[] strArr) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(key, "key");
        this.id = id;
        this.name = name;
        this.icon = urlModel;
        this.key = key;
        this.type = num;
        this.tags = strArr;
    }
}
