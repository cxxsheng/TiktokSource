package com.ss.android.ugc.aweme.base.module.anchor;

import X.C0Y1T;
import X.C0Y1Z;
import X.C865220Xq9;
import X.InterfaceC862490Xlk;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.module.SearchBaseCustomModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PoiStrongAnchorContentModule extends SearchBaseCustomModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PoiStrongAnchorContentModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new PoiStrongAnchorContentPresenter();
    }

    public PoiStrongAnchorContentModule(int i) {
        super(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C0Y1Z<?> c0y1zLIZ;
        C865220Xq9 c865220Xq9;
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        NormalAnchorInfo normalAnchorInfo;
        InterfaceC862490Xlk interfaceC862490Xlk;
        if ((qModel instanceof InterfaceC862490Xlk) && (interfaceC862490Xlk = (InterfaceC862490Xlk) qModel) != null) {
            c0y1zLIZ = interfaceC862490Xlk.LIZ();
        } else {
            c0y1zLIZ = null;
        }
        if (c0y1zLIZ instanceof C865220Xq9) {
            c865220Xq9 = (C865220Xq9) c0y1zLIZ;
        } else {
            c865220Xq9 = null;
        }
        if (c865220Xq9 == null) {
            return 8;
        }
        Data data = c865220Xq9.LIZJ;
        if (!(data instanceof Aweme) || (aweme = (Aweme) data) == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) == null || !C0Y1T.LIZLLL(normalAnchorInfo)) {
            return 8;
        }
        return 0;
    }

    public static final class PoiStrongAnchorContentPresenter extends QPresenter {
        public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 23));

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:117:0x0250  */
        /* JADX WARN: Removed duplicated region for block: B:120:0x026b  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x0286  */
        /* JADX WARN: Removed duplicated region for block: B:130:0x02be  */
        /* JADX WARN: Removed duplicated region for block: B:133:0x02c8  */
        /* JADX WARN: Removed duplicated region for block: B:141:0x0388  */
        /* JADX WARN: Removed duplicated region for block: B:147:0x03a3  */
        /* JADX WARN: Removed duplicated region for block: B:148:0x03a6  */
        /* JADX WARN: Removed duplicated region for block: B:149:0x03ad  */
        /* JADX WARN: Removed duplicated region for block: B:150:0x03b0  */
        /* JADX WARN: Removed duplicated region for block: B:151:0x03b3  */
        /* JADX WARN: Removed duplicated region for block: B:152:0x03b6  */
        /* JADX WARN: Removed duplicated region for block: B:156:0x03c5  */
        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r23) {
            /*
                Method dump skipped, instructions count: 1058
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.anchor.PoiStrongAnchorContentModule.PoiStrongAnchorContentPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d31d7, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
