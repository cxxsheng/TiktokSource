package com.bytedance.android.shopping.anchorv4.dto;

import X.C328770Cnw;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLogPbData;
import com.bytedance.android.shopping.anchorv4.dto.adapter.PackResponseDTOAdapterFactory;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.dto.meta.PageMeta;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

@JsonAdapter(PackResponseDTOAdapterFactory.class)
/* loaded from: classes53.dex */
public class PackResponseDTO extends CommerceBaseResponse implements ChunkReadingReportSensitive {
    public transient ChunkReadingReport a;

    @SerializedName("bdturing")
    public String bdturing;

    @SerializedName("chunk_count")
    public Integer chunkCount;

    @SerializedName("chunk_index")
    public Integer chunkIndex;
    public boolean fromCache;

    @SerializedName("log_pb")
    public PromotionLogPbData logPb;

    @SerializedName("mini")
    public boolean mini;

    @SerializedName("promotion_v3")
    public PackParsedDTO parsedDTO;
    public final C328770Cnw status = new C328770Cnw(0);
    public long timestamp;

    public final String getBdturing() {
        return this.bdturing;
    }

    public final Integer getChunkCount() {
        return this.chunkCount;
    }

    public final Integer getChunkIndex() {
        return this.chunkIndex;
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive
    public ChunkReadingReport getChunkReadingReport() {
        return this.a;
    }

    public final boolean getFromCache() {
        return this.fromCache;
    }

    public final PromotionLogPbData getLogPb() {
        return this.logPb;
    }

    public final boolean getMini() {
        return this.mini;
    }

    public final PackParsedDTO getParsedDTO() {
        return this.parsedDTO;
    }

    public final C328770Cnw getStatus() {
        return this.status;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final boolean isMini() {
        return this.mini;
    }

    public final boolean isChunk() {
        return this.status.LIZLLL;
    }

    public final boolean isHitCache() {
        return this.status.LIZIZ;
    }

    public final boolean isTraxex() {
        return this.status.LJFF;
    }

    public final void markAsRefresh() {
        this.status.LIZJ = true;
    }

    public final void markAsTraxex() {
        this.status.LJFF = true;
    }

    public final boolean isHitCacheOrMini() {
        if (!this.mini && !this.status.LIZIZ) {
            return false;
        }
        return true;
    }

    public final boolean hasMultipleChunks() {
        Integer num;
        if (isChunk() && (num = this.chunkCount) != null && num.intValue() > 1) {
            return true;
        }
        return false;
    }

    public final boolean isFirstChunk() {
        Integer num;
        if (hasMultipleChunks() && (num = this.chunkIndex) != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    public final boolean isSecondChunk() {
        Integer num;
        if (hasMultipleChunks() && (num = this.chunkIndex) != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final void updatePdpBcmParams() {
        CommonMeta commonMeta;
        PageMeta pageMeta;
        PageMeta pageMeta2;
        PackParsedDTO packParsedDTO = this.parsedDTO;
        LinkedTreeMap<String, Object> trackMeta = null;
        if (packParsedDTO != null && (pageMeta2 = packParsedDTO.getPageMeta()) != null) {
            commonMeta = pageMeta2.getCommonMeta();
        } else {
            commonMeta = null;
        }
        PackParsedDTO packParsedDTO2 = this.parsedDTO;
        if (packParsedDTO2 != null && (pageMeta = packParsedDTO2.getPageMeta()) != null) {
            trackMeta = pageMeta.getTrackMeta();
        }
        if (commonMeta != null) {
            Map<String, Object> pdpBcmParams = commonMeta.getPdpBcmParams();
            if (Intrinsics.areEqual(commonMeta.getOptRespSize(), Boolean.TRUE) && trackMeta != null && pdpBcmParams != null) {
                if (TypeIntrinsics.isMutableMap(pdpBcmParams)) {
                    pdpBcmParams.putAll(trackMeta);
                } else {
                    HashMap map = new HashMap(pdpBcmParams.size() + trackMeta.size());
                    map.putAll(pdpBcmParams);
                    map.putAll(trackMeta);
                    pdpBcmParams = map;
                }
                commonMeta.setPdpBcmParams(pdpBcmParams);
            }
        }
    }

    public final void setBdturing(String str) {
        this.bdturing = str;
    }

    public final void setChunkCount(Integer num) {
        this.chunkCount = num;
    }

    public final void setChunkIndex(Integer num) {
        this.chunkIndex = num;
    }

    public final void setFromCache(boolean z) {
        this.fromCache = z;
    }

    public final void setLogPb(PromotionLogPbData promotionLogPbData) {
        this.logPb = promotionLogPbData;
    }

    public final void setMini(boolean z) {
        this.mini = z;
    }

    public final void setParsedDTO(PackParsedDTO packParsedDTO) {
        this.parsedDTO = packParsedDTO;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void makeTimestamp(long j) {
        this.status.LIZ = j;
    }

    public final void markAsHitCache(boolean z) {
        this.status.LIZIZ = z;
    }

    public final void markAsChunk(String chunkId) {
        Intrinsics.checkNotNullParameter(chunkId, "chunkId");
        C328770Cnw c328770Cnw = this.status;
        c328770Cnw.LIZLLL = true;
        c328770Cnw.LJ = chunkId;
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive
    public void setChunkReadingReport(ChunkReadingReport o) {
        Intrinsics.checkNotNullParameter(o, "o");
        this.a = o.copy();
    }
}
