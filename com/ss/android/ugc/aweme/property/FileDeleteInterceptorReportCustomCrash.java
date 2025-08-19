package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

@ABKey("file_delete_interceptor_report_custom_crash")
/* loaded from: classes53.dex */
public final class FileDeleteInterceptorReportCustomCrash {

    @Group(isDefault = true)
    public static final Config LIZ = new Config(false, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(754));

    public static final class Config {

        @SerializedName("enable")
        public final boolean enable;

        @SerializedName("file_pattern_path_list")
        public final List<String> filePatternPathList;

        public final Config copy(boolean z, List<String> list) {
            return new Config(z, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.enable == config.enable && Intrinsics.areEqual(this.filePatternPathList, config.filePatternPathList);
        }

        public int hashCode() {
            int i = (this.enable ? 1231 : 1237) * 31;
            List<String> list = this.filePatternPathList;
            return i + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(enable=");
            sb.append(this.enable);
            sb.append(", filePatternPathList=");
            sb.append(this.filePatternPathList);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final boolean getEnable() {
            return this.enable;
        }

        public final List<String> getFilePatternPathList() {
            return this.filePatternPathList;
        }

        public Config() {
            this(false, CollectionsKt__CollectionsKt.emptyList());
        }

        public Config(boolean z, List<String> list) {
            this.enable = z;
            this.filePatternPathList = list;
        }
    }
}
