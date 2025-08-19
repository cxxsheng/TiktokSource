package com.ss.android.ugc.aweme.services.external.miniapp;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MiniAppVideoPublishResult {
    public final String anchorAppId;
    public final boolean anchorAttach;
    public final ContentScene contentScene;
    public final ContentType contentType;
    public final String creationId;
    public final String groupId;
    public final String resultMsg;
    public final ResultType resultType;
    public final String usedStickerId;

    public final MiniAppVideoPublishResult copy(String creationId, ResultType resultType, String resultMsg, boolean z, String usedStickerId, String str, String str2, ContentType contentType, ContentScene contentScene) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
        Intrinsics.checkNotNullParameter(usedStickerId, "usedStickerId");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(contentScene, "contentScene");
        return new MiniAppVideoPublishResult(creationId, resultType, resultMsg, z, usedStickerId, str, str2, contentType, contentScene);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniAppVideoPublishResult)) {
            return false;
        }
        MiniAppVideoPublishResult miniAppVideoPublishResult = (MiniAppVideoPublishResult) obj;
        return Intrinsics.areEqual(this.creationId, miniAppVideoPublishResult.creationId) && this.resultType == miniAppVideoPublishResult.resultType && Intrinsics.areEqual(this.resultMsg, miniAppVideoPublishResult.resultMsg) && this.anchorAttach == miniAppVideoPublishResult.anchorAttach && Intrinsics.areEqual(this.usedStickerId, miniAppVideoPublishResult.usedStickerId) && Intrinsics.areEqual(this.anchorAppId, miniAppVideoPublishResult.anchorAppId) && Intrinsics.areEqual(this.groupId, miniAppVideoPublishResult.groupId) && this.contentType == miniAppVideoPublishResult.contentType && this.contentScene == miniAppVideoPublishResult.contentScene;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.creationId.hashCode() * 31) + this.resultType.hashCode()) * 31) + this.resultMsg.hashCode()) * 31) + (this.anchorAttach ? 1231 : 1237)) * 31) + this.usedStickerId.hashCode()) * 31;
        String str = this.anchorAppId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.groupId;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.contentType.hashCode()) * 31) + this.contentScene.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppVideoPublishResult(creationId=");
        sb.append(this.creationId);
        sb.append(", resultType=");
        sb.append(this.resultType);
        sb.append(", resultMsg=");
        sb.append(this.resultMsg);
        sb.append(", anchorAttach=");
        sb.append(this.anchorAttach);
        sb.append(", usedStickerId=");
        sb.append(this.usedStickerId);
        sb.append(", anchorAppId=");
        sb.append(this.anchorAppId);
        sb.append(", groupId=");
        sb.append(this.groupId);
        sb.append(", contentType=");
        sb.append(this.contentType);
        sb.append(", contentScene=");
        sb.append(this.contentScene);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ContentScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ContentScene[] $VALUES;
        public static final ContentScene Daily = new ContentScene("Daily", 0, "daily");
        public static final ContentScene Normal = new ContentScene("Normal", 1, LiveAudienceAvatarConfig.DEFAULT);
        public final String value;

        public static final /* synthetic */ ContentScene[] $values() {
            return new ContentScene[]{Daily, Normal};
        }

        public static EnumEntries<ContentScene> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ContentScene[] values() {
            return (ContentScene[]) $VALUES.clone();
        }

        static {
            ContentScene[] contentSceneArr$values = $values();
            $VALUES = contentSceneArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(contentSceneArr$values);
        }

        public static ContentScene valueOf(String str) {
            return (ContentScene) Enum.valueOf(ContentScene.class, str);
        }

        public ContentScene(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ContentType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ContentType[] $VALUES;
        public static final Companion Companion;
        public final String value;
        public static final ContentType Video = new ContentType("Video", 0, UGCMonitor.TYPE_VIDEO);
        public static final ContentType Image = new ContentType("Image", 1, "image");
        public static final ContentType VideoImage = new ContentType("VideoImage", 2, "video_image");
        public static final ContentType Other = new ContentType("Other", 3, "other");

        public static final /* synthetic */ ContentType[] $values() {
            return new ContentType[]{Video, Image, VideoImage, Other};
        }

        public static EnumEntries<ContentType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ContentType[] values() {
            return (ContentType[]) $VALUES.clone();
        }

        static {
            ContentType[] contentTypeArr$values = $values();
            $VALUES = contentTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(contentTypeArr$values);
            Companion = new Companion();
        }

        public static ContentType valueOf(String str) {
            return (ContentType) Enum.valueOf(ContentType.class, str);
        }

        public static final class Companion {
            public final ContentType parse(int i) {
                if (i != 0) {
                    if (i != 10) {
                        if (i != 200) {
                            return ContentType.Other;
                        }
                        return ContentType.VideoImage;
                    }
                    return ContentType.Image;
                }
                return ContentType.Video;
            }
        }

        public ContentType(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public final String getAnchorAppId() {
        return this.anchorAppId;
    }

    public final boolean getAnchorAttach() {
        return this.anchorAttach;
    }

    public final ContentScene getContentScene() {
        return this.contentScene;
    }

    public final ContentType getContentType() {
        return this.contentType;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getResultMsg() {
        return this.resultMsg;
    }

    public final ResultType getResultType() {
        return this.resultType;
    }

    public final String getUsedStickerId() {
        return this.usedStickerId;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ResultType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ResultType[] $VALUES;
        public static final ResultType Success = new ResultType("Success", 0);
        public static final ResultType Cancel = new ResultType("Cancel", 1);
        public static final ResultType Failed = new ResultType("Failed", 2);

        public static final /* synthetic */ ResultType[] $values() {
            return new ResultType[]{Success, Cancel, Failed};
        }

        public static EnumEntries<ResultType> getEntries() {
            return $ENTRIES;
        }

        public static ResultType[] values() {
            return (ResultType[]) $VALUES.clone();
        }

        static {
            ResultType[] resultTypeArr$values = $values();
            $VALUES = resultTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(resultTypeArr$values);
        }

        public static ResultType valueOf(String str) {
            return (ResultType) Enum.valueOf(ResultType.class, str);
        }

        public ResultType(String str, int i) {
        }
    }

    public MiniAppVideoPublishResult(String creationId, ResultType resultType, String resultMsg, boolean z, String usedStickerId, String str, String str2, ContentType contentType, ContentScene contentScene) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(resultMsg, "resultMsg");
        Intrinsics.checkNotNullParameter(usedStickerId, "usedStickerId");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(contentScene, "contentScene");
        this.creationId = creationId;
        this.resultType = resultType;
        this.resultMsg = resultMsg;
        this.anchorAttach = z;
        this.usedStickerId = usedStickerId;
        this.anchorAppId = str;
        this.groupId = str2;
        this.contentType = contentType;
        this.contentScene = contentScene;
    }
}
