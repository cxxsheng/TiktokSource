package com.bytedance.unisus.uniservice.base_bundle;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.proto.Deserializer;
import com.bytedance.unisus.proto.basebundle.BaseBundleInfo;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.NotImplementedError;

/* loaded from: classes4.dex */
public final class UnisusBaseBundleVersionInfo implements IBaseBundleVersionInfo {
    public final BaseBundleInfo info;

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo
    public String getAnnieUpdateVersionStr() {
        return this.info.annieVersionStr;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo
    public long getDownloadFinishTime() {
        return this.info.downloadFinishTime;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo
    public long getDownloadStartTime() {
        return this.info.downloadStartTime;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo
    public String getExternalVersionStr() {
        return this.info.externalVersionStr;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo
    public long getUpdateVersionInt() {
        return this.info.version;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo
    public String getUpdateVersionStr() {
        return this.info.versionStr;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo
    public boolean isUrgent() {
        return this.info.isUrgent;
    }

    public UnisusBaseBundleVersionInfo(BaseBundleInfo baseBundleInfo) {
        this.info = baseBundleInfo;
    }

    public UnisusBaseBundleVersionInfo(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferSlice;
        BaseBundleInfo baseBundleInfo = new BaseBundleInfo();
        Deserializer deserializer = new Deserializer(byteBuffer);
        ByteBuffer buffer = deserializer.getBuffer();
        int iLimit = buffer.limit();
        int iPosition = buffer.position();
        while (iPosition < iLimit) {
            int id = deserializer.readId();
            int iPosition2 = buffer.position();
            int i = id & 7;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 5) {
                            iPosition = iPosition2 + 4;
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("An operation is not implemented: ");
                            sb.append("unreachable");
                            throw new NotImplementedError(StringBuilderCache.release(sb));
                        }
                    } else {
                        int varLen = deserializer.readVarLen();
                        iPosition = buffer.position() + varLen;
                        byteBufferSlice = buffer.slice();
                        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferSlice.limit(varLen);
                        baseBundleInfo._parse(id, byteBufferSlice);
                        buffer.position(iPosition);
                    }
                } else {
                    iPosition = iPosition2 + 8;
                }
            } else {
                iPosition = iPosition2 + 1;
            }
            byteBufferSlice = buffer;
            baseBundleInfo._parse(id, byteBufferSlice);
            buffer.position(iPosition);
        }
        this(baseBundleInfo);
    }
}
