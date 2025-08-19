package com.tt.miniapp.video.event;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class VideoErrorCode2 {
    public static final Companion Companion = new Companion();
    public static final Map<Integer, ErrorInfo> ERROR_INFO_MAP = MapsKt__MapsKt.mapOf(new Pair(51, new ErrorInfo(51, "F", "Waiting for surface takes more than 5000ms", 137951)), new Pair(52, new ErrorInfo(52, "U", "The app is in the background while playing", 137952)), new Pair(53, new ErrorInfo(53, "F", "Play exception: ", 137953)), new Pair(54, new ErrorInfo(54, "F", "Waiting for render callback takes more than 5000ms", 137954)), new Pair(55, new ErrorInfo(55, "F", "Video out of sync", 137955)), new Pair(56, new ErrorInfo(56, "F", "Video no picture", 137956)), new Pair(57, new ErrorInfo(57, "F", "Video no sound", 137957)), new Pair(58, new ErrorInfo(58, "D", "Video network stall", 137958)), new Pair(59, new ErrorInfo(59, "D", "Video decode stall", 137959)), new Pair(61, new ErrorInfo(61, "F", "Bind SDK failed", 137961)), new Pair(62, new ErrorInfo(62, "F", "Search device error auth", 137962)), new Pair(63, new ErrorInfo(63, "F", "Search device unknown error", 137963)), TuplesKt.to(60, new ErrorInfo(60, "D", null, 137960)), new Pair(1, new ErrorInfo(1, "F", null, 137901)), new Pair(2, new ErrorInfo(2, "D", null, 137902)), new Pair(3, new ErrorInfo(3, "D", null, 137903)), new Pair(4, new ErrorInfo(4, "U", null, 137904)), new Pair(5, new ErrorInfo(5, "D", null, 137905)), new Pair(6, new ErrorInfo(6, "D", null, 137906)), new Pair(7, new ErrorInfo(7, "D", null, 137907)), new Pair(8, new ErrorInfo(8, "D", null, 137908)), new Pair(9, new ErrorInfo(9, "D", null, 137909)), new Pair(10, new ErrorInfo(10, "D", null, 137910)), new Pair(11, new ErrorInfo(11, "F", null, 137911)), new Pair(12, new ErrorInfo(12, "D", null, 137912)), new Pair(13, new ErrorInfo(13, "D", null, 137913)), new Pair(14, new ErrorInfo(14, "F", null, 137914)), new Pair(15, new ErrorInfo(15, "F", null, 137915)), new Pair(16, new ErrorInfo(16, "F", null, 137916)), new Pair(17, new ErrorInfo(17, "D", null, 137917)), new Pair(18, new ErrorInfo(18, "D", null, 137918)), new Pair(19, new ErrorInfo(19, "U", null, 137919)), new Pair(20, new ErrorInfo(20, "D", null, 137920)), new Pair(21, new ErrorInfo(21, "D", null, 137921)), new Pair(22, new ErrorInfo(22, "D", null, 137922)), new Pair(23, new ErrorInfo(23, "D", null, 137923)), new Pair(24, new ErrorInfo(24, "D", null, 137924)), new Pair(26, new ErrorInfo(26, "U", null, 137926)), new Pair(27, new ErrorInfo(27, "U", null, 137927)), new Pair(30, new ErrorInfo(30, "D", null, 137930)), new Pair(31, new ErrorInfo(31, "D", null, 137931)), new Pair(32, new ErrorInfo(32, "D", null, 137932)), new Pair(50, new ErrorInfo(50, "F", null, 137950)));

    public static final class ErrorInfo {
        public final int code;
        public final int innerCode;
        public String msg;
        public final String type;

        public final ErrorInfo copy(int i, String type, String str, int i2) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new ErrorInfo(i, type, str, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ErrorInfo)) {
                return false;
            }
            ErrorInfo errorInfo = (ErrorInfo) obj;
            return this.innerCode == errorInfo.innerCode && Intrinsics.areEqual(this.type, errorInfo.type) && Intrinsics.areEqual(this.msg, errorInfo.msg) && this.code == errorInfo.code;
        }

        public int hashCode() {
            int iHashCode = ((this.innerCode * 31) + this.type.hashCode()) * 31;
            String str = this.msg;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.code;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ErrorInfo(innerCode=");
            sb.append(this.innerCode);
            sb.append(", type=");
            sb.append(this.type);
            sb.append(", msg=");
            sb.append(this.msg);
            sb.append(", code=");
            sb.append(this.code);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final int getCode() {
            return this.code;
        }

        public final int getInnerCode() {
            return this.innerCode;
        }

        public final String getMsg() {
            return this.msg;
        }

        public final String getType() {
            return this.type;
        }

        public final void setMsg(String str) {
            this.msg = str;
        }

        public ErrorInfo(int i, String type, String str, int i2) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.innerCode = i;
            this.type = type;
            this.msg = str;
            this.code = i2;
        }
    }

    public static final class Companion {
        public final ErrorInfo getNewErrorInfoByErrorCode(int i) {
            return getNewErrorInfoByErrorCode(i, null);
        }

        public final ErrorInfo getNewErrorInfoByErrorCode(int i, String str) {
            Map<Integer, ErrorInfo> map = VideoErrorCode2.ERROR_INFO_MAP;
            ErrorInfo errorInfo = map.get(Integer.valueOf(i));
            if (errorInfo == null) {
                ErrorInfo errorInfo2 = map.get(50);
                Intrinsics.checkNotNull(errorInfo2);
                errorInfo = errorInfo2;
            }
            if (str != null && str.length() != 0) {
                errorInfo.setMsg(str);
            }
            return errorInfo;
        }

        /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.tt.miniapp.video.event.VideoErrorCode2.ErrorInfo getNewErrorInfoByErrNo(java.lang.Integer r4, java.lang.String r5) {
            /*
                Method dump skipped, instructions count: 750
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.video.event.VideoErrorCode2.Companion.getNewErrorInfoByErrNo(java.lang.Integer, java.lang.String):com.tt.miniapp.video.event.VideoErrorCode2$ErrorInfo");
        }
    }
}
