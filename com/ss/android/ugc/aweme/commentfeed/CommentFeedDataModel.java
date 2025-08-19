package com.ss.android.ugc.aweme.commentfeed;

import X.C0BE3;
import X.C1035830cx8;
import X.C1036530cyG;
import X.C1036850cym;
import X.C383040EtH;
import X.InterfaceC374430EfO;
import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CommentFeedDataModel {
    public final C1036850cym LIZ;
    public final CommentFeedFragment LIZIZ;
    public InterfaceC374430EfO LIZJ;
    public final C1035830cx8 LIZLLL;

    public CommentFeedDataModel(C1036850cym c1036850cym, CommentFeedFragment fragment) {
        C1035830cx8 c1035830cx8;
        MutableLiveData<String> mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = c1036850cym;
        this.LIZIZ = fragment;
        C1036530cyG c1036530cyGLIZ = C0BE3.LIZ(fragment);
        if (c1036530cyGLIZ != null && (mutableLiveData = c1036530cyGLIZ.o) != null) {
            mutableLiveData.observe(fragment, new C383040EtH(new ALambdaS892S0100000_8(this, 137)));
        }
        if (c1036850cym != null) {
            c1035830cx8 = c1036850cym.c;
        } else {
            c1035830cx8 = null;
        }
        this.LIZLLL = c1035830cx8;
    }
}
