package com.bytedance.dataplatform;

import android.text.TextUtils;
import com.bytedance.dataplatform.client.ClientDataSource;
import java.io.Serializable;
import java.lang.reflect.Type;

/* loaded from: classes23.dex */
public class ExperimentEntity implements Serializable {
    public ClientDataSource clientDataSource;
    public Object defaultValue;
    public String description;
    public String key;
    public String[] option;
    public Type type;

    public ClientDataSource getClientDataSource() {
        return this.clientDataSource;
    }

    public Object getDefaultValue() {
        return this.defaultValue;
    }

    public String getDescription() {
        return this.description;
    }

    public String getKey() {
        return this.key;
    }

    public String[] getOption() {
        return this.option;
    }

    public Type getType() {
        return this.type;
    }

    public int hashCode() {
        if (TextUtils.isEmpty(this.key)) {
            return 0;
        }
        return this.key.hashCode();
    }

    public ExperimentEntity withClientDataSource(ClientDataSource clientDataSource) {
        this.clientDataSource = clientDataSource;
        return this;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof ExperimentEntity) && TextUtils.equals(this.key, ((ExperimentEntity) obj).key)) {
            return true;
        }
        return false;
    }

    public ExperimentEntity(String str, Type type, Object obj, String str2, String... strArr) {
        this.key = str;
        this.description = str2;
        this.option = strArr;
        this.type = type;
        this.defaultValue = obj;
    }
}
