package com.bytedance.timon.network.header.sampling.config;

import com.bytedance.timon.network.api.model.BaseNetworkMatchConfig;
import com.bytedance.timon.network.api.model.PathMatchType;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes21.dex */
public final class HeaderSamplingConfig {

    @SerializedName("condition")
    public final Condition condition;

    @SerializedName("global")
    public final Global global;

    @SerializedName("header_key")
    public final String headerKey;

    @SerializedName("http_sampling_enable")
    public final boolean httpSamplingEnable;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.httpSamplingEnable), this.headerKey, this.global, this.condition};
    }

    public final HeaderSamplingConfig copy(boolean z, String str, Global global, Condition condition) {
        return new HeaderSamplingConfig(z, str, global, condition);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HeaderSamplingConfig) {
            return CheckNpe.checkEqual(((HeaderSamplingConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HeaderSamplingConfig:%s,%s,%s,%s", getObjects());
    }

    public static final class Condition {

        @SerializedName("mode")
        public final Mode mode;

        @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
        public final List<HeaderSamplingPathConfig> path;

        private Object[] getObjects() {
            return new Object[]{this.path, this.mode};
        }

        public final Condition copy(List<HeaderSamplingPathConfig> list, Mode mode) {
            return new Condition(list, mode);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Condition) {
                return CheckNpe.checkEqual(((Condition) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("HeaderSamplingConfig$Condition:%s,%s", getObjects());
        }

        public final Mode getMode() {
            return this.mode;
        }

        public final List<HeaderSamplingPathConfig> getPath() {
            return this.path;
        }

        public Condition() {
            this(CollectionsKt__CollectionsKt.emptyList(), new Mode(UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE));
        }

        public Condition(List<HeaderSamplingPathConfig> list, Mode mode) {
            this.path = list;
            this.mode = mode;
        }
    }

    public static final class Global {

        @SerializedName("category")
        public final String category;

        @SerializedName("ratio")
        public final int ratio;

        private Object[] getObjects() {
            return new Object[]{this.category, Integer.valueOf(this.ratio)};
        }

        public final Global copy(String str, int i) {
            return new Global(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Global) {
                return CheckNpe.checkEqual(((Global) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("HeaderSamplingConfig$Global:%s,%s", getObjects());
        }

        public final String getCategory() {
            return this.category;
        }

        public final int getRatio() {
            return this.ratio;
        }

        public Global() {
            this("", UserPublishActiveness.INVALID_VALUE);
        }

        public Global(String str, int i) {
            this.category = str;
            this.ratio = i;
        }
    }

    public static final class HeaderSamplingPathConfig extends BaseNetworkMatchConfig {

        @SerializedName("ratio")
        public final int ratio;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.ratio)};
        }

        public final HeaderSamplingPathConfig copy(int i) {
            return new HeaderSamplingPathConfig(i);
        }

        @Override // com.bytedance.timon.network.api.model.BaseNetworkMatchConfig
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof HeaderSamplingPathConfig) {
                return CheckNpe.checkEqual(((HeaderSamplingPathConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        @Override // com.bytedance.timon.network.api.model.BaseNetworkMatchConfig
        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("HeaderSamplingConfig$HeaderSamplingPathConfig:%s", getObjects());
        }

        public final int getRatio() {
            return this.ratio;
        }

        public HeaderSamplingPathConfig() {
            this(0);
        }

        public HeaderSamplingPathConfig(int i) {
            super("", CollectionsKt__CollectionsKt.emptyList(), PathMatchType.PathMatchTypeAllEqual);
            this.ratio = i;
        }
    }

    public static final class Mode {

        @SerializedName("app_status")
        public final int appStatus;

        @SerializedName("has_agreed_privacy")
        public final int hasAgreedPrivacy;

        @SerializedName("is_basic_mode")
        public final int isBasicMode;

        @SerializedName("is_silent_mode")
        public final int isSilentMode;

        @SerializedName("is_teen_mode")
        public final int isTeenMode;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.isBasicMode), Integer.valueOf(this.isTeenMode), Integer.valueOf(this.hasAgreedPrivacy), Integer.valueOf(this.isSilentMode), Integer.valueOf(this.appStatus)};
        }

        public final Mode copy(int i, int i2, int i3, int i4, int i5) {
            return new Mode(i, i2, i3, i4, i5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Mode) {
                return CheckNpe.checkEqual(((Mode) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("HeaderSamplingConfig$Mode:%s,%s,%s,%s,%s", getObjects());
        }

        public final int getAppStatus() {
            return this.appStatus;
        }

        public final int getHasAgreedPrivacy() {
            return this.hasAgreedPrivacy;
        }

        public final int isBasicMode() {
            return this.isBasicMode;
        }

        public final int isSilentMode() {
            return this.isSilentMode;
        }

        public final int isTeenMode() {
            return this.isTeenMode;
        }

        public Mode() {
            this(UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE);
        }

        public Mode(int i, int i2, int i3, int i4, int i5) {
            this.isBasicMode = i;
            this.isTeenMode = i2;
            this.hasAgreedPrivacy = i3;
            this.isSilentMode = i4;
            this.appStatus = i5;
        }
    }

    public final Condition getCondition() {
        return this.condition;
    }

    public final Global getGlobal() {
        return this.global;
    }

    public final String getHeaderKey() {
        return this.headerKey;
    }

    public final boolean getHttpSamplingEnable() {
        return this.httpSamplingEnable;
    }

    public HeaderSamplingConfig() {
        this(false, "x-tt-sampling", new Global("", UserPublishActiveness.INVALID_VALUE), new Condition(CollectionsKt__CollectionsKt.emptyList(), new Mode(UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE)));
    }

    public HeaderSamplingConfig(boolean z, String str, Global global, Condition condition) {
        this.httpSamplingEnable = z;
        this.headerKey = str;
        this.global = global;
        this.condition = condition;
    }
}
