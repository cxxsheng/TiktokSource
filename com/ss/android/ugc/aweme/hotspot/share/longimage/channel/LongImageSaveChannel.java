package com.ss.android.ugc.aweme.hotspot.share.longimage.channel;

import X.C20673215oF;
import X.C20693015rR;
import X.C20693115rS;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.AbstractChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LongImageSaveChannel extends AbstractChannel {
    @Override // X.InterfaceC1094210eTI
    public final boolean LIZIZ(C20673215oF content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f082537;
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJIIJJI(C20693115rS content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJIILIIL(C20693015rR content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1094210eTI
    public final String key() {
        return "save_local";
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        return "保存图片";
    }
}
