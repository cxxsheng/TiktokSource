package com.ss.android.ugc.aweme.innerpush.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("inner_push_exit_upload")
/* loaded from: classes44.dex */
public final class InnerPushExitInfoSettings {
    public static final InnerPushExitInfoSettings INSTANCE = new InnerPushExitInfoSettings();

    @Group(isDefault = true, value = "默认")
    public static final ExitConfig DEFAULT = new ExitConfig();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(348));

    public static final class ExitConfig {

        @SerializedName("group_tag")
        public List<InnerPushExitInfo> groupTagExitInfo;

        @SerializedName("template_tag")
        public List<InnerPushExitInfo> templateTagExitInfo;

        @SerializedName("type_tag")
        public List<InnerPushExitInfo> typeTagExitInfo;

        public final List<InnerPushExitInfo> getGroupTagExitInfo() {
            return this.groupTagExitInfo;
        }

        public final List<InnerPushExitInfo> getTemplateTagExitInfo() {
            return this.templateTagExitInfo;
        }

        public final List<InnerPushExitInfo> getTypeTagExitInfo() {
            return this.typeTagExitInfo;
        }

        public final void setGroupTagExitInfo(List<InnerPushExitInfo> list) {
            this.groupTagExitInfo = list;
        }

        public final void setTemplateTagExitInfo(List<InnerPushExitInfo> list) {
            this.templateTagExitInfo = list;
        }

        public final void setTypeTagExitInfo(List<InnerPushExitInfo> list) {
            this.typeTagExitInfo = list;
        }
    }

    public final ExitConfig getDEFAULT() {
        return DEFAULT;
    }

    public final ExitConfig getValue() {
        return (ExitConfig) value$delegate.getValue();
    }
}
