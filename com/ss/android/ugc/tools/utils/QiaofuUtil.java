package com.ss.android.ugc.tools.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Body;

/* loaded from: classes2.dex */
public final class QiaofuUtil {
    public static final /* synthetic */ int LIZ = 0;

    public interface ReportAlogInfoApi {
        @GET("/botapi/collections")
        Observable<Unit> featureCollection();

        @POST("/api/internalReport/failupload")
        Observable<Unit> reportAlogFail(@Body QiaofuModel qiaofuModel);

        @POST("/api/internalReport/taskqueue")
        Observable<Unit> reportAlogInfo(@Body QiaofuModel qiaofuModel);
    }

    public static final class QiaofuModel {
        public final String aid;
        public final String did;
        public final boolean isManual;
        public final String mr;
        public final String os;
        public final String tag;

        public final QiaofuModel copy(String str, String str2, String str3, String str4, String str5, boolean z) {
            return new QiaofuModel(str, str2, str3, str4, str5, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof QiaofuModel)) {
                return false;
            }
            QiaofuModel qiaofuModel = (QiaofuModel) obj;
            return Intrinsics.areEqual(this.os, qiaofuModel.os) && Intrinsics.areEqual(this.tag, qiaofuModel.tag) && Intrinsics.areEqual(this.did, qiaofuModel.did) && Intrinsics.areEqual(this.aid, qiaofuModel.aid) && Intrinsics.areEqual(this.mr, qiaofuModel.mr) && this.isManual == qiaofuModel.isManual;
        }

        public int hashCode() {
            String str = this.os;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.tag;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.did;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.aid;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.mr;
            return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + (this.isManual ? 1231 : 1237);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("QiaofuModel(os=");
            sb.append(this.os);
            sb.append(", tag=");
            sb.append(this.tag);
            sb.append(", did=");
            sb.append(this.did);
            sb.append(", aid=");
            sb.append(this.aid);
            sb.append(", mr=");
            sb.append(this.mr);
            sb.append(", isManual=");
            sb.append(this.isManual);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getAid() {
            return this.aid;
        }

        public final String getDid() {
            return this.did;
        }

        public final String getMr() {
            return this.mr;
        }

        public final String getOs() {
            return this.os;
        }

        public final String getTag() {
            return this.tag;
        }

        public final boolean isManual() {
            return this.isManual;
        }

        public QiaofuModel(String str, String str2, String str3, String str4, String str5, boolean z) {
            this.os = str;
            this.tag = str2;
            this.did = str3;
            this.aid = str4;
            this.mr = str5;
            this.isManual = z;
        }
    }
}
