package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1748690vUu;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.huawei.searchabilitymanager.client.model.AttributeSet;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FileContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("create_time")
    public Long createTime;

    @SerializedName(AttributeSet.CREATOR)
    public Long creatorUid;
    public transient String externalStorageUri;

    @SerializedName("file_id")
    public String fileId;

    @SerializedName("data_size")
    public long fileSize;

    @SerializedName("file_source_info")
    public FileSourceInfo fileSourceInfo;

    @SerializedName("format")
    public String format;
    public transient boolean getFileMetaByFileId;

    @SerializedName("name")
    public String name;

    @SerializedName("md5")
    public String originMD5;

    @SerializedName("skey")
    public String secretKey;

    @SerializedName("status")
    public Integer status;

    @SerializedName("uri")
    public String tosUri;

    public final Long getCreateTime() {
        return this.createTime;
    }

    public final Long getCreatorUid() {
        return this.creatorUid;
    }

    public final String getExternalStorageUri() {
        return this.externalStorageUri;
    }

    public final String getFileId() {
        return this.fileId;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final FileSourceInfo getFileSourceInfo() {
        return this.fileSourceInfo;
    }

    public final String getFormat() {
        return this.format;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOriginMD5() {
        return this.originMD5;
    }

    public final String getSecretKey() {
        return this.secretKey;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getTosUri() {
        return this.tosUri;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        String str = this.name;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final boolean isFileBanned() {
        Integer num = this.status;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean shouldGetMetaByFileId() {
        if (this.getFileMetaByFileId && C1748690vUu.LIZ(this.fileId)) {
            return true;
        }
        return false;
    }

    public final String getMobFileType() {
        String str = this.format;
        if (str != null && str.length() != 0) {
            String str2 = this.format;
            if (str2 == null) {
                return "";
            }
            return str2;
        }
        return "file";
    }

    public final String getMobMessageType() {
        String str = this.format;
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file_");
            sb.append(this.format);
            return StringBuilderCache.release(sb);
        }
        return "file";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[文件] ");
        sb.append(this.name);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("file");
        sharePackageLIZ.getExtras().putSerializable("file_content", this);
        sharePackageLIZ.getExtras().putString("file_external_storage_uri", this.externalStorageUri);
        sharePackageLIZ.getExtras().putString("enter_from", "system_share");
        sharePackageLIZ.getExtras().putString("enter_method", "system_share");
        return sharePackageLIZ;
    }

    public final boolean isAllSet() {
        if (StringUtilKt.isNotNullOrEmpty(this.name) && this.format != null && this.fileSize > 0 && StringUtilKt.isNotNullOrEmpty(this.originMD5) && StringUtilKt.isNotNullOrEmpty(this.secretKey) && StringUtilKt.isNotNullOrEmpty(this.tosUri)) {
            return true;
        }
        return false;
    }

    public final void setCreateTime(Long l) {
        this.createTime = l;
    }

    public final void setCreatorUid(Long l) {
        this.creatorUid = l;
    }

    public final void setExternalStorageUri(String str) {
        this.externalStorageUri = str;
    }

    public final void setFileId(String str) {
        this.fileId = str;
    }

    public final void setFileSize(long j) {
        this.fileSize = j;
    }

    public final void setFileSourceInfo(FileSourceInfo fileSourceInfo) {
        this.fileSourceInfo = fileSourceInfo;
    }

    public final void setFormat(String str) {
        this.format = str;
    }

    public final void setGetFileMetaByFileId(boolean z) {
        this.getFileMetaByFileId = z;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOriginMD5(String str) {
        this.originMD5 = str;
    }

    public final void setSecretKey(String str) {
        this.secretKey = str;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setTosUri(String str) {
        this.tosUri = str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint4RefMode(int i) {
        if (i == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[文件] ");
            sb.append(this.name);
            return StringBuilderCache.release(sb);
        }
        return "[文件]";
    }

    public static final class Companion {
        public final FileContent fromSharePackage(SharePackage sharePackage) {
            FileContent fileContent;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            Serializable serializable = sharePackage.getExtras().getSerializable("file_content");
            if (!(serializable instanceof FileContent) || (fileContent = (FileContent) serializable) == null) {
                fileContent = new FileContent();
            }
            fileContent.setExternalStorageUri(sharePackage.getExtras().getString("file_external_storage_uri"));
            return fileContent;
        }
    }
}
