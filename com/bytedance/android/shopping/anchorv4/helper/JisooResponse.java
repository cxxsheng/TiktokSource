package com.bytedance.android.shopping.anchorv4.helper;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class JisooResponse {
    public static final Lazy<Field> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(312));

    @SerializedName("output")
    public final List<String> LIZ;

    @SerializedName("_createdAt")
    public final String LIZIZ;

    @SerializedName("_updatedAt")
    public final String LIZJ;
    public PackResponseDTO LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JisooResponse)) {
            return false;
        }
        JisooResponse jisooResponse = (JisooResponse) obj;
        return Intrinsics.areEqual(this.LIZ, jisooResponse.LIZ) && Intrinsics.areEqual(this.LIZIZ, jisooResponse.LIZIZ) && Intrinsics.areEqual(this.LIZJ, jisooResponse.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JisooResponse(output=");
        sb.append(this.LIZ);
        sb.append(", createdAt=");
        sb.append(this.LIZIZ);
        sb.append(", updatedAt=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public JisooResponse() {
        this(null, null, null);
    }

    public final PackResponseDTO LIZ() {
        List<String> list;
        String str;
        if (this.LIZLLL == null && (list = this.LIZ) != null && (!list.isEmpty()) && (str = (String) CollectionsKt___CollectionsKt.getOrNull(this.LIZ, 0)) != null) {
            try {
                PackParsedDTO packParsedDTO = (PackParsedDTO) GsonUtil.fromJson(str, PackParsedDTO.class);
                AnchorV4HeadV2VO headerV2 = packParsedDTO.getHeaderV2();
                if (headerV2 != null) {
                    headerV2.setLocalIsFromJisoo(true);
                }
                PackResponseDTO packResponseDTO = new PackResponseDTO();
                Field value = LJ.getValue();
                if (value != null) {
                    value.set(packResponseDTO, packParsedDTO);
                }
                this.LIZLLL = packResponseDTO;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.h.jis1", "gpac1res1dto", "java/lang/Throwable", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(th);
            }
        }
        return this.LIZLLL;
    }

    public JisooResponse(List<String> list, String str, String str2) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
