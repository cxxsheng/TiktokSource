package com.ss.android.ugc.aweme.share.improve.channel;

import X.C20673215oF;
import X.C20693015rR;
import X.C20693115rS;
import X.C817760Vvn;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.AbstractChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CopyLinkChannelV2 extends AbstractChannel {
    @Override // X.InterfaceC1094210eTI
    public final boolean LIZIZ(C20673215oF content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0859a2;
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
        return "copy";
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11804e);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }
}
