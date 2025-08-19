package com.ss.android.ugc.aweme.plugin.xground.player.api.settings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@NoCache
@ABKey("cloud_game_llama_config")
/* loaded from: classes17.dex */
public final class CloudGameLLamaConfig {
    public static final CloudGameLLamaConfig INSTANCE = new CloudGameLLamaConfig();

    @Group(isDefault = true, value = "默认值")
    public static final Config LIZ = new Config();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(786));

    public static final class Config {

        @SerializedName("java_so_compat_config")
        public JavaSoCompatConfig javaSoCompatConfig;

        @SerializedName("llama_so")
        public LLamaSo lLamaSo;

        public final JavaSoCompatConfig getJavaSoCompatConfig() {
            return this.javaSoCompatConfig;
        }

        public final LLamaSo getLLamaSo() {
            return this.lLamaSo;
        }
    }

    public static final class JavaSoCompatConfig {

        @SerializedName("java_llama_version")
        public final String javaLLamaVersion = "";

        @SerializedName("min_supported_so")
        public final String minSupportedSo = "";

        public final String getJavaLLamaVersion() {
            return this.javaLLamaVersion;
        }

        public final String getMinSupportedSo() {
            return this.minSupportedSo;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("javaLLamaVersion=");
            sb.append(this.javaLLamaVersion);
            sb.append(", minSupportedSo=");
            sb.append(this.minSupportedSo);
            return StringBuilderCache.release(sb);
        }
    }

    public static final class LLamaSo {

        @SerializedName("url")
        public final String url = "";

        @SerializedName("download_first_frame_delay")
        public final int downloadFirstFrameDelay = 5;

        @SerializedName("md5")
        public final String md5 = "";

        @SerializedName("version_name")
        public final String versionName = "";

        public final int getDownloadFirstFrameDelay() {
            return this.downloadFirstFrameDelay;
        }

        public final String getMd5() {
            return this.md5;
        }

        public final String getUrl() {
            return this.url;
        }

        public final String getVersionName() {
            return this.versionName;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("url=");
            sb.append(this.url);
            sb.append(", downloadFirstFrameDelay=");
            sb.append(this.downloadFirstFrameDelay);
            sb.append(", md5=");
            sb.append(this.md5);
            sb.append(", versionName=");
            sb.append(this.versionName);
            return StringBuilderCache.release(sb);
        }
    }

    public final Config getValue() {
        return (Config) LIZIZ.getValue();
    }
}
