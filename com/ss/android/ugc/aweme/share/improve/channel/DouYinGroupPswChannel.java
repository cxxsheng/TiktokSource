package com.ss.android.ugc.aweme.share.improve.channel;

import X.C20673215oF;
import X.C20693015rR;
import X.C20693115rS;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.AbstractChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class DouYinGroupPswChannel extends AbstractChannel {
    @Override // X.InterfaceC1094210eTI
    public final boolean LIZIZ(C20673215oF content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0859f4;
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJIIJJI(C20693115rS content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJIILIIL(C20693015rR content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final String key() {
        return "douyin_group_psw";
    }

    @Override // X.InterfaceC1094210eTI
    public String label() {
        return "抖音群口令";
    }
}
