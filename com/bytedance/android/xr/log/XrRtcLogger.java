package com.bytedance.android.xr.log;

import X.InterfaceC1822570xQ4;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrSuccessSetting;
import com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi;
import com.bytedance.android.xrtc.host.alog.XrAlogImpl;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class XrRtcLogger implements InterfaceC1822570xQ4 {
    public static final XrRtcLogger LIZ = new XrRtcLogger();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(169));

    @Override // X.InterfaceC1822570xQ4
    public final void tag() {
    }

    public final void LIZJ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        IXQAlogApi iXQAlogApiLIZ = XrAlogImpl.LIZ();
        if (iXQAlogApiLIZ != null) {
            iXQAlogApiLIZ.LJFF(tag, str, true);
        }
    }

    public final void LJI(String tag, String str) {
        IXQAlogApi iXQAlogApiLIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (XrSuccessSetting.LIZ().LJI() == 0) {
            IXQAlogApi iXQAlogApiLIZ2 = XrAlogImpl.LIZ();
            if (iXQAlogApiLIZ2 != null) {
                iXQAlogApiLIZ2.LJ(tag, str, true);
                return;
            }
            return;
        }
        if (XrSuccessSetting.LIZ().LJI() != 1 || (iXQAlogApiLIZ = XrAlogImpl.LIZ()) == null) {
            return;
        }
        iXQAlogApiLIZ.LJFF(tag, str, true);
    }

    public final void LIZLLL(String str, String tag, String str2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        IXQAlogApi iXQAlogApiLIZ = XrAlogImpl.LIZ();
        if (iXQAlogApiLIZ != null) {
            iXQAlogApiLIZ.LJII(tag, str2);
        }
    }

    public final void LJFF(String tag, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        IXQAlogApi iXQAlogApiLIZ = XrAlogImpl.LIZ();
        if (iXQAlogApiLIZ != null) {
            iXQAlogApiLIZ.LJI(tag, str, true);
        }
    }

    public final void LJ(String str, String tag, String str2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            str = "noRoomID";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(str);
        sb.append("] ");
        sb.append(str2);
        LIZJ(tag, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1822570xQ4
    public final void LIZIZ(String str, String tag, String str2) {
        boolean z;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            str = "noRoomID";
        }
        if (XrSuccessSetting.LIZ().LJI() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(str);
            sb.append("] ");
            sb.append(str2);
            LJI(tag, StringBuilderCache.release(sb));
            return;
        }
        if (XrSuccessSetting.LIZ().LJI() != 1) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('[');
        sb2.append(str);
        sb2.append("] ");
        sb2.append(str2);
        LIZJ(tag, StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC1822570xQ4
    public final void LIZ(String str, String tag, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (str == null || str.length() == 0) {
            str = "noRoomID";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(str);
        sb.append("] ");
        sb.append(str2);
        LJFF(tag, StringBuilderCache.release(sb), th);
    }
}
