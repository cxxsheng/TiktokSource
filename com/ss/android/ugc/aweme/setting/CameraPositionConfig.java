package com.ss.android.ugc.aweme.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CameraPositionConfig {
    public static final CameraPositionConfig INSTANCE = new CameraPositionConfig();
    public static final Config DEFAULT = new Config("aweme://hunter_lynxview?channel=lynx_shoot_position&bundle=pages%2Fcreate%2Ftemplate.js&surl=https%3A%2F%2Flf-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Flynx_shoot_position%2Fpages%2Fcreate%2Ftemplate.js&settings_key=shoot_position_config&should_full_screen=1&block_back_press=1&disable_swipe=1&status_font_mode=dark&font_scale=1", "aweme://hunter_lynxview?channel=ulike_lynx_share&bundle=pages%2Fshoot_position%2Ftemplate.js&hide_nav_bar=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fulike%2Flynx_share%2Fulike_lynx_share%2Fpages%2Fshoot_position%2Ftemplate.js&should_full_screen=1&hide_status_bar=0&use_bdx=1&enable_prefetch=1&dynamic=3&sync_download=1&block_back_press=1&history_idx=1&template_bundle_strategy=async_thread_decode", "为给用户提供丰富多元的拍摄灵感，可颂和抖音共同推出机位玩法，欢迎你来体验！\n为提升你挂载的机位准确性、进而提高发布内容的曝光量，我们可能会对你挂载的机位进行修改、编辑、更新等合理优化。如有疑问，可通过我们公示的反馈渠道进行联系。");
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(659));

    public static final class Config {

        @SerializedName("shoot_position_create_schema")
        public final String createPageSchema;

        @SerializedName("shoot_position_detail_schema")
        public final String detailPageSchema;

        @SerializedName("shoot_position_rule_config")
        public final String noticeContent;

        public final Config copy(String str, String str2, String str3) {
            return new Config(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return Intrinsics.areEqual(this.createPageSchema, config.createPageSchema) && Intrinsics.areEqual(this.detailPageSchema, config.detailPageSchema) && Intrinsics.areEqual(this.noticeContent, config.noticeContent);
        }

        public int hashCode() {
            String str = this.createPageSchema;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.detailPageSchema;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.noticeContent;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(createPageSchema=");
            sb.append(this.createPageSchema);
            sb.append(", detailPageSchema=");
            sb.append(this.detailPageSchema);
            sb.append(", noticeContent=");
            sb.append(this.noticeContent);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getCreatePageSchema() {
            return this.createPageSchema;
        }

        public final String getDetailPageSchema() {
            return this.detailPageSchema;
        }

        public final String getNoticeContent() {
            return this.noticeContent;
        }

        public Config() {
            this("aweme://hunter_lynxview?channel=lynx_shoot_position&bundle=pages%2Fcreate%2Ftemplate.js&surl=https%3A%2F%2Flf-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Flynx_shoot_position%2Fpages%2Fcreate%2Ftemplate.js&settings_key=shoot_position_config&should_full_screen=1&block_back_press=1&disable_swipe=1&status_font_mode=dark&font_scale=1", "aweme://hunter_lynxview?channel=ulike_lynx_share&bundle=pages%2Fshoot_position%2Ftemplate.js&hide_nav_bar=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fulike%2Flynx_share%2Fulike_lynx_share%2Fpages%2Fshoot_position%2Ftemplate.js&should_full_screen=1&hide_status_bar=0&use_bdx=1&enable_prefetch=1&dynamic=3&sync_download=1&block_back_press=1&history_idx=1&template_bundle_strategy=async_thread_decode", "为给用户提供丰富多元的拍摄灵感，可颂和抖音共同推出机位玩法，欢迎你来体验！\n为提升你挂载的机位准确性、进而提高发布内容的曝光量，我们可能会对你挂载的机位进行修改、编辑、更新等合理优化。如有疑问，可通过我们公示的反馈渠道进行联系。");
        }

        public Config(String str, String str2, String str3) {
            this.createPageSchema = str;
            this.detailPageSchema = str2;
            this.noticeContent = str3;
        }
    }

    public final Config getDEFAULT() {
        return DEFAULT;
    }

    public final Config getConfig() {
        return (Config) config$delegate.getValue();
    }
}
