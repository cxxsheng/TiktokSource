package com.ss.android.ugc.aweme.feed.quick.uimodule.function;

import X.C791410UuO;
import X.C814930VrE;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class FeedReplyModule extends FeedBasicModeModule {
    public static final int b = UnitUtils.dp2px(6.0d);
    public static final int c = UnitUtils.dp2px(5.5d);
    public static final int d = UnitUtils.dp2px(10.0d);
    public final int a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public QIPresenter presenter() {
        return new C814930VrE();
    }

    public FeedReplyModule(int i) {
        super(i);
        this.a = 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public int visibility(QModel qModel) {
        if (qModel == null) {
            return this.a;
        }
        return C791410UuO.LIZIZ(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C791410UuO.LIZ(context);
    }
}
