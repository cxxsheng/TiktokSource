package com.ss.android.ugc.aweme.share.improve.channel;

import X.C1092180eQ1;
import X.C20673215oF;
import X.C20693015rR;
import X.C20693115rS;
import X.InterfaceC1094210eTI;
import android.content.Context;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public abstract class PureLogicChannel implements InterfaceC1094210eTI {
    @Override // X.InterfaceC1094210eTI
    public final boolean LIZIZ(C20673215oF content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJIIJJI(C20693115rS content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final float LJIIL() {
        return 0.34f;
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJIILIIL(C20693015rR content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean s2() {
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public int LIZLLL() {
        return LJIIJ();
    }

    @Override // X.InterfaceC1094210eTI
    public final String LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return "";
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean isInstalled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1094210eTI
    public void LJII(boolean z, RemoteImageView remoteImageView) {
        C1092180eQ1.LIZ(this, remoteImageView, z);
    }
}
