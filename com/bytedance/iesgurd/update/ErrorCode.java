package com.bytedance.iesgurd.update;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* loaded from: classes26.dex */
public enum ErrorCode {
    UNEXPECTED(-999),
    DOWNLOAD(100),
    DOWNLOAD_CHECK(101),
    DOWNLOAD_OTHER(102),
    UNZIP(CameraPositionSearchWaitTime.DEFAULT),
    MERGE_PATCH(300),
    MERGE_PATCH_CHECK(301),
    MERGE_PATCH_LOCK(302),
    MERGE_PATCH_NO_LOCAL(303),
    BYTE_PATCH_LOCK(310),
    DECOMPRESS_ZSTD(400),
    DECOMPRESS_ZSTD_CHECK(401),
    RENAME_SINGLE(410),
    RENAME(LivePhotoEditExperiments.DEFAULT);

    public final int code;

    public final int getCode() {
        return this.code;
    }

    ErrorCode(int i) {
        this.code = i;
    }
}
