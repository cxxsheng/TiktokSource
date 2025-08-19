package com.ss.android.ugc.aweme.sharer;

import X.C20673215oF;
import X.C20693015rR;
import X.C20693115rS;
import X.InterfaceC1094210eTI;
import android.content.Context;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class ForwardChannel extends AbstractChannel {
    public final InterfaceC1094210eTI a;

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final int LIZLLL() {
        return this.a.LIZLLL();
    }

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return this.a.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final float LJIIL() {
        return this.a.LJIIL();
    }

    @Override // X.InterfaceC1094210eTI
    public String key() {
        return this.a.key();
    }

    @Override // X.InterfaceC1094210eTI
    public String label() {
        return this.a.label();
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public boolean s2() {
        return this.a.s2();
    }

    public ForwardChannel(InterfaceC1094210eTI channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.a = channel;
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final boolean isInstalled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a.isInstalled(context);
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    public final void LJII(boolean z, RemoteImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        this.a.LJII(z, imageView);
    }

    @Override // X.InterfaceC1094210eTI
    public boolean LIZIZ(C20673215oF content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a.LIZIZ(content, context);
    }

    @Override // X.InterfaceC1094210eTI
    public boolean LJIIJJI(C20693115rS content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a.LJIIJJI(content, context);
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJIILIIL(C20693015rR content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a.LJIILIIL(content, context);
    }
}
