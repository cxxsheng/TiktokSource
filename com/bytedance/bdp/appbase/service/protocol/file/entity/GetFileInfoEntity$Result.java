package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GetFileInfoEntity$Result extends BaseResult {
    public List<GetFileInfoEntity$FileInfo> LIZIZ;

    public final List<GetFileInfoEntity$FileInfo> getFileInfoList() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetFileInfoEntity.Result(type=");
        sb.append(this.type);
        sb.append(", fileInfoList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setFileInfoList(List<GetFileInfoEntity$FileInfo> list) {
        this.LIZIZ = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetFileInfoEntity$Result(ResultType type) {
        super(type);
        Intrinsics.checkNotNullParameter(type, "type");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetFileInfoEntity$Result(ResultType type, List<GetFileInfoEntity$FileInfo> fileInfoList) {
        this(type);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(fileInfoList, "fileInfoList");
        this.LIZIZ = fileInfoList;
    }
}
