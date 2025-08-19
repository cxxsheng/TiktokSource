package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("setting_business_account_protocol_config")
/* loaded from: classes23.dex */
public final class BusinessAccountProtocolSettings {
    public static final BusinessAccountProtocolSettings INSTANCE = new BusinessAccountProtocolSettings();

    @Group(isDefault = true, value = "默认值")
    public static final Config[] DEFAULT = {new Config("抖音企业机构账号用户服务协议", "aweme://webview?title=%E7%94%A8%E6%88%B7%E6%9C%8D%E5%8A%A1%E5%8D%8F%E8%AE%AE&url=https%3A%2F%2Flf26-cdn-tos.draftstatic.com%2Fobj%2Fies-hotsoon-draft%2Fdouyin_agreement%2Fb482fa28-25db-4b0a-8840-2a4a1882cd35.html"), new Config("抖音企业机构账号数据处理协议", "aweme://webview?title=%E6%95%B0%E6%8D%AE%E5%A4%84%E7%90%86%E5%8D%8F%E8%AE%AE&url=https%3A%2F%2Flf9-cdn-tos.draftstatic.com%2Fobj%2Fies-hotsoon-draft%2Fdouyin_agreement%2F9bbb617d-c1e6-400f-abbc-e19e1711eeba.html")};
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(173));

    public static final class Config {
        public final String schema;
        public final String title;

        public final Config copy(String str, String str2) {
            return new Config(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return Intrinsics.areEqual(this.title, config.title) && Intrinsics.areEqual(this.schema, config.schema);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.schema;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Config(title=");
            sb.append(this.title);
            sb.append(", schema=");
            sb.append(this.schema);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getSchema() {
            return this.schema;
        }

        public final String getTitle() {
            return this.title;
        }

        public Config(String str, String str2) {
            this.title = str;
            this.schema = str2;
        }
    }

    public final Config[] getDEFAULT() {
        return DEFAULT;
    }

    public final Config[] getValue() {
        return (Config[]) value$delegate.getValue();
    }
}
