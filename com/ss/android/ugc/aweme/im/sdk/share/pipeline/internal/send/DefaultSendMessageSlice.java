package com.ss.android.ugc.aweme.im.sdk.share.pipeline.internal.send;

import X.C1743640vMl;
import X.C1847130y3g;
import X.C1847140y3h;
import X.C579520MhP;
import X.C580100MiL;
import X.InterfaceC2397151Ily;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultSendMessageSlice implements SendSliceFactory<BaseContent> {
    public static volatile DefaultSendMessageSlice LIZ;

    public static DefaultSendMessageSlice LJ() {
        if (LIZ == null) {
            synchronized (DefaultSendMessageSlice.class) {
                if (LIZ == null) {
                    LIZ = new DefaultSendMessageSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory
    public final boolean LIZ(C579520MhP<BaseContent> input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return true;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<C579520MhP<BaseContent>, C579520MhP<BaseContent>> LIZLLL() {
        return C580100MiL.LIZ(C1847140y3h.LIZ, C1743640vMl.LIZ);
    }
}
