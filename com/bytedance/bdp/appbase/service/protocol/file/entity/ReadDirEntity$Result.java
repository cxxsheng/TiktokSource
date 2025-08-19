package com.bytedance.bdp.appbase.service.protocol.file.entity;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ReadDirEntity$Result extends BaseResult {
    public List<String> LIZIZ;

    public final List<String> getFileList() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.file.entity.BaseResult
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result(type=");
        sb.append(this.type);
        sb.append(", fileList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setFileList(List<String> list) {
        this.LIZIZ = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadDirEntity$Result(ResultType type) {
        super(type);
        Intrinsics.checkNotNullParameter(type, "type");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReadDirEntity$Result(ResultType type, List<String> fileList) {
        this(type);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(fileList, "fileList");
        this.LIZIZ = fileList;
    }
}
