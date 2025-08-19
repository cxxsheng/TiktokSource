package com.ss.android.ugc.aweme.request;

import X.InterfaceC1392410mEG;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

/* loaded from: classes24.dex */
public final class BeautyPanelDataStrategy {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(340));

    public final boolean LIZ(int i, boolean z) {
        int i2 = ((Keva) this.LIZ.getValue()).getInt("last_beauty_group", -1);
        if (z) {
            if (i2 == -1) {
                InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BeautyPanelDataStrategy need clear, last:");
                sb.append(i2);
                sb.append(" now:");
                sb.append(i);
                sb.append(", from online to experiment");
                CKBeautyLog.LIZ(StringBuilderCache.release(sb));
                return true;
            }
            if (i2 != i) {
                InterfaceC1392410mEG interfaceC1392410mEG2 = CKBeautyLog.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BeautyPanelDataStrategy need clear, last:");
                sb2.append(i2);
                sb2.append(" now:");
                sb2.append(i);
                sb2.append(", from experiment to experiment");
                CKBeautyLog.LIZ(StringBuilderCache.release(sb2));
                return true;
            }
            InterfaceC1392410mEG interfaceC1392410mEG3 = CKBeautyLog.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("BeautyPanelDataStrategy not need clear, last:");
            sb3.append(i2);
            sb3.append(" now:");
            sb3.append(i);
            sb3.append(", always experiment");
            CKBeautyLog.LIZ(StringBuilderCache.release(sb3));
            return false;
        }
        if (i2 != -1) {
            InterfaceC1392410mEG interfaceC1392410mEG4 = CKBeautyLog.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("BeautyPanelDataStrategy not need clear, last:");
            sb4.append(i2);
            sb4.append(" now:");
            sb4.append(i);
            sb4.append(", from experiment to online");
            CKBeautyLog.LIZ(StringBuilderCache.release(sb4));
            return false;
        }
        InterfaceC1392410mEG interfaceC1392410mEG5 = CKBeautyLog.LIZ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("BeautyPanelDataStrategy not need clear, last:");
        sb5.append(i2);
        sb5.append(" now:");
        sb5.append(i);
        sb5.append(", always online ");
        CKBeautyLog.LIZ(StringBuilderCache.release(sb5));
        return false;
    }
}
