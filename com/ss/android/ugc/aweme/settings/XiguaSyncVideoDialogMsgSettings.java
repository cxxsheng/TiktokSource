package com.ss.android.ugc.aweme.settings;

import X.C765500Tth;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("publish_main_video_sync_tips_config")
/* loaded from: classes11.dex */
public final class XiguaSyncVideoDialogMsgSettings {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final VideoOriginContentConfig LIZLLL;

    @Group(isDefault = true, value = "默认文案")
    public static final XiguaVideoSyncTipsConfig LJ;

    public static final class VideoOriginContentConfig {

        @SerializedName("link")
        public final String link;

        @SerializedName("link_text")
        public final String linkText;

        @SerializedName("text")
        public final String text;

        private Object[] getObjects() {
            return new Object[]{this.text, this.linkText, this.link};
        }

        public final VideoOriginContentConfig copy(String text, String linkText, String link) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(linkText, "linkText");
            Intrinsics.checkNotNullParameter(link, "link");
            return new VideoOriginContentConfig(text, linkText, link);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof VideoOriginContentConfig) {
                return CheckNpe.checkEqual(((VideoOriginContentConfig) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("XiguaSyncVideoDialogMsgSettings$VideoOriginContentConfig:%s,%s,%s", getObjects());
        }

        public final String getLink() {
            return this.link;
        }

        public final String getLinkText() {
            return this.linkText;
        }

        public final String getText() {
            return this.text;
        }

        public VideoOriginContentConfig() {
            this(XiguaSyncVideoDialogMsgSettings.LIZIZ, XiguaSyncVideoDialogMsgSettings.LIZJ, "https://m-doc.toutiao.com/article?Id=254");
        }

        public VideoOriginContentConfig(String text, String linkText, String link) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(linkText, "linkText");
            Intrinsics.checkNotNullParameter(link, "link");
            this.text = text;
            this.linkText = linkText;
            this.link = link;
        }
    }

    public static final class XiguaVideoSyncTipsConfig {

        @SerializedName("video_origin")
        public final VideoOriginContentConfig videoOrigin;

        @SerializedName("video_sync")
        public final String videoSync;

        public final XiguaVideoSyncTipsConfig copy(String str, VideoOriginContentConfig videoOriginContentConfig) {
            return new XiguaVideoSyncTipsConfig(str, videoOriginContentConfig);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof XiguaVideoSyncTipsConfig)) {
                return false;
            }
            XiguaVideoSyncTipsConfig xiguaVideoSyncTipsConfig = (XiguaVideoSyncTipsConfig) obj;
            return Intrinsics.areEqual(this.videoSync, xiguaVideoSyncTipsConfig.videoSync) && Intrinsics.areEqual(this.videoOrigin, xiguaVideoSyncTipsConfig.videoOrigin);
        }

        public int hashCode() {
            String str = this.videoSync;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            VideoOriginContentConfig videoOriginContentConfig = this.videoOrigin;
            return iHashCode + (videoOriginContentConfig != null ? videoOriginContentConfig.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("XiguaVideoSyncTipsConfig(videoSync=");
            sb.append(this.videoSync);
            sb.append(", videoOrigin=");
            sb.append(this.videoOrigin);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final VideoOriginContentConfig getVideoOrigin() {
            return this.videoOrigin;
        }

        public final String getVideoSync() {
            return this.videoSync;
        }

        public XiguaVideoSyncTipsConfig() {
            this(XiguaSyncVideoDialogMsgSettings.LIZ, XiguaSyncVideoDialogMsgSettings.LIZLLL);
        }

        public XiguaVideoSyncTipsConfig(String str, VideoOriginContentConfig videoOriginContentConfig) {
            this.videoSync = str;
            this.videoOrigin = videoOriginContentConfig;
        }
    }

    static {
        String string = C765500Tth.LIZIZ().getResources().getString(R.string.__res_0x7f11b984);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZ = string;
        String string2 = C765500Tth.LIZIZ().getResources().getString(R.string.__res_0x7f11b979);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        LIZIZ = string2;
        String string3 = C765500Tth.LIZIZ().getResources().getString(R.string.__res_0x7f11b978);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        LIZJ = string3;
        VideoOriginContentConfig videoOriginContentConfig = new VideoOriginContentConfig(string2, string3, "https://m-doc.toutiao.com/article?Id=254");
        LIZLLL = videoOriginContentConfig;
        LJ = new XiguaVideoSyncTipsConfig(string, videoOriginContentConfig);
    }
}
