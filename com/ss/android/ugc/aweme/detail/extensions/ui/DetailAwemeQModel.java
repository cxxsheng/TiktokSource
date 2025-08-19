package com.ss.android.ugc.aweme.detail.extensions.ui;

import X.C1690760tzT;
import X.InterfaceC2178708Ys;
import X.InterfaceC2178808Yt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DetailAwemeQModel implements QModel, InterfaceC2178808Yt {
    public final Aweme a;
    public final Aweme b;
    public final String c;
    public final C1690760tzT d;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // X.InterfaceC2178808Yt
    public final InterfaceC2178708Ys LIZLLL() {
        return this.d;
    }

    public final Aweme getAweme() {
        return this.a;
    }

    public DetailAwemeQModel(Aweme aweme, Aweme aweme2, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = aweme;
        this.b = aweme2;
        this.c = str;
        this.d = new C1690760tzT(this);
    }
}
