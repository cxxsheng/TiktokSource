package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class PageConfig {
    public final String LIZ;
    public final List<RegisterModuleConfig> LIZIZ;

    public static final class RegisterModuleConfig implements Serializable {

        @SerializedName("module_config")
        public Object moduleConfig;

        @SerializedName("module_id")
        public String moduleId;

        @SerializedName("module_type")
        public String moduleType;

        public final Object getModuleConfig() {
            return this.moduleConfig;
        }

        public final String getModuleId() {
            return this.moduleId;
        }

        public final String getModuleType() {
            return this.moduleType;
        }

        public RegisterModuleConfig() {
            this("", "", null);
        }

        public final void setModuleConfig(Object obj) {
            this.moduleConfig = obj;
        }

        public final void setModuleId(String str) {
            this.moduleId = str;
        }

        public final void setModuleType(String str) {
            this.moduleType = str;
        }

        public RegisterModuleConfig(String str, String str2, Object obj) {
            this.moduleType = str;
            this.moduleId = str2;
            this.moduleConfig = obj;
        }
    }

    public PageConfig(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.LIZ = identifier;
        this.LIZIZ = new ArrayList();
    }

    public final void LIZ(String moduleType, String moduleId) {
        Intrinsics.checkNotNullParameter(moduleType, "moduleType");
        Intrinsics.checkNotNullParameter(moduleId, "moduleId");
        ((ArrayList) this.LIZIZ).add(new RegisterModuleConfig(moduleType, moduleId, null));
    }
}
