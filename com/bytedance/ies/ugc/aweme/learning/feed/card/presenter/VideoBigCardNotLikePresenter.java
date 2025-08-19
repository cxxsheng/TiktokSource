package com.bytedance.ies.ugc.aweme.learning.feed.card.presenter;

import X.C10FX;
import X.C14N3;
import X.C1AHQ;
import X.C1AIX;
import X.C1BKR;
import X.C414000G5b;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class VideoBigCardNotLikePresenter extends C10FX {
    public final C1AIX b;
    public final int c;
    public final Lazy d;
    public C14N3 e;

    @Override // X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C14N3 c14n3 = this.e;
        if (c14n3 != null) {
            c14n3.unbind();
        }
    }

    @Override // X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Aweme awemeLIZIZ;
        super.onBind(qModel);
        this.e = C1BKR.LIZIZ.getFeedService().LIZ(getQuery().find(R.id.olk).view(), this.b);
        int i = this.c;
        if (i >= ((ArrayList) ((C1AHQ) this.d.getValue()).d).size()) {
            awemeLIZIZ = null;
        } else {
            awemeLIZIZ = ((C414000G5b) ((ArrayList) ((C1AHQ) this.d.getValue()).d).get(i)).LIZIZ();
        }
        C14N3 c14n3 = this.e;
        if (c14n3 != null) {
            c14n3.bind(awemeLIZIZ, 0);
        }
    }

    public VideoBigCardNotLikePresenter(C1AIX vhContext, int i) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.b = vhContext;
        this.c = i;
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS877S0100000_46(this, 63));
    }
}
