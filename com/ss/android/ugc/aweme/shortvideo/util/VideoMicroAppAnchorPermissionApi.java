package com.ss.android.ugc.aweme.shortvideo.util;

import X.C967760bBL;
import X.C977660bRJ;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.annotations.SerializedName;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class VideoMicroAppAnchorPermissionApi {
    public static final RealApi LIZ = (RealApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.API_URL_PREFIX_API).create(RealApi.class);

    public interface RealApi {
        @POST("/aweme/v1/video/permission/check/")
        Observable<VideoPermissionCheckResponse> checkPermission(@Body C967760bBL c967760bBL);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CheckResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CheckResult[] $VALUES;
        public static final CheckResult APP_NO_PERMISSION;
        public static final C977660bRJ Companion;
        public static final CheckResult SUCCESS;
        public static final CheckResult SYSTEM_ERROR;
        public static final CheckResult USER_NO_PERMISSION;
        public final int value;

        public static EnumEntries<CheckResult> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static CheckResult[] values() {
            return (CheckResult[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [X.0bRJ] */
        static {
            CheckResult checkResult = new CheckResult("SUCCESS", 0, 1);
            SUCCESS = checkResult;
            CheckResult checkResult2 = new CheckResult("APP_NO_PERMISSION", 1, 2);
            APP_NO_PERMISSION = checkResult2;
            CheckResult checkResult3 = new CheckResult("USER_NO_PERMISSION", 2, 3);
            USER_NO_PERMISSION = checkResult3;
            CheckResult checkResult4 = new CheckResult("SYSTEM_ERROR", 3, 4);
            SYSTEM_ERROR = checkResult4;
            CheckResult[] checkResultArr = {checkResult, checkResult2, checkResult3, checkResult4};
            $VALUES = checkResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(checkResultArr);
            Companion = new Object() { // from class: X.0bRJ
            };
        }

        public static CheckResult valueOf(String str) {
            return (CheckResult) Enum.valueOf(CheckResult.class, str);
        }

        public CheckResult(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public static final class VideoPermissionCheckResponse extends BaseResponse {

        @SerializedName("check_result")
        public final int a;

        @SerializedName("check_extra")
        public final String b;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VideoPermissionCheckResponse)) {
                return false;
            }
            VideoPermissionCheckResponse videoPermissionCheckResponse = (VideoPermissionCheckResponse) obj;
            return this.a == videoPermissionCheckResponse.a && Intrinsics.areEqual(this.b, videoPermissionCheckResponse.b);
        }

        public final int hashCode() {
            int i = this.a * 31;
            String str = this.b;
            return i + (str == null ? 0 : str.hashCode());
        }

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoPermissionCheckResponse(checkResult=");
            sb.append(this.a);
            sb.append(", checkExtra=");
            sb.append(this.b);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String LJJLIIIJLJLI() {
            return this.b;
        }

        public final int LJJLIIIJLLLLLLLZ() {
            return this.a;
        }

        public VideoPermissionCheckResponse() {
            this(0, null);
        }

        public VideoPermissionCheckResponse(int i, String str) {
            this.a = i;
            this.b = str;
        }
    }
}
