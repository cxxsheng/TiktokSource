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
public final class PoiEcomStrongAnchorContentModule extends SearchBaseCustomModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PoiEcomStrongAnchorContentModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new PoiEcomStrongAnchorContentPresenter();
    }

    public PoiEcomStrongAnchorContentModule(int i) {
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
        Aweme aweme2;
        SearchExtraStruct searchExtraStruct2;
        NormalAnchorInfo doubleColumnNormalAnchorInfo;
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
        if (c865220Xq9.LJI) {
            Data data = c865220Xq9.LIZJ;
            if (!(data instanceof Aweme) || (aweme2 = (Aweme) data) == null || (searchExtraStruct2 = aweme2.getSearchExtraStruct()) == null || (doubleColumnNormalAnchorInfo = searchExtraStruct2.getDoubleColumnNormalAnchorInfo()) == null || !C0Y1T.LIZJ(doubleColumnNormalAnchorInfo)) {
                return 8;
            }
            return 0;
        }
        Data data2 = c865220Xq9.LIZJ;
        if (!(data2 instanceof Aweme) || (aweme = (Aweme) data2) == null || (searchExtraStruct = aweme.getSearchExtraStruct()) == null || (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) == null || !C0Y1T.LIZJ(normalAnchorInfo)) {
            return 8;
        }
        return 0;
    }

    public static final class PoiEcomStrongAnchorContentPresenter extends QPresenter {
        public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 22));

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:100:0x01b3  */
        /* JADX WARN: Removed duplicated region for block: B:103:0x01ce  */
        /* JADX WARN: Removed duplicated region for block: B:106:0x01e9  */
        /* JADX WARN: Removed duplicated region for block: B:113:0x0221  */
        /* JADX WARN: Removed duplicated region for block: B:116:0x022a  */
        /* JADX WARN: Removed duplicated region for block: B:124:0x02bc  */
        /* JADX WARN: Removed duplicated region for block: B:140:0x03b4  */
        /* JADX WARN: Removed duplicated region for block: B:155:0x03e4  */
        /* JADX WARN: Removed duplicated region for block: B:158:0x03ee  */
        /* JADX WARN: Removed duplicated region for block: B:161:0x03f6  */
        /* JADX WARN: Removed duplicated region for block: B:164:0x0400  */
        /* JADX WARN: Removed duplicated region for block: B:167:0x0408  */
        /* JADX WARN: Removed duplicated region for block: B:170:0x0429  */
        /* JADX WARN: Removed duplicated region for block: B:173:0x0431 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:176:0x0441  */
        /* JADX WARN: Removed duplicated region for block: B:177:0x0443  */
        /* JADX WARN: Removed duplicated region for block: B:180:0x044a  */
        /* JADX WARN: Removed duplicated region for block: B:182:0x0458  */
        /* JADX WARN: Removed duplicated region for block: B:183:0x045b  */
        /* JADX WARN: Removed duplicated region for block: B:184:0x045e  */
        /* JADX WARN: Removed duplicated region for block: B:188:0x046d  */
        /* JADX WARN: Removed duplicated region for block: B:189:0x0470  */
        /* JADX WARN: Removed duplicated region for block: B:190:0x0473  */
        /* JADX WARN: Removed duplicated region for block: B:191:0x0476  */
        /* JADX WARN: Removed duplicated region for block: B:192:0x0479  */
        /* JADX WARN: Removed duplicated region for block: B:196:0x0489  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x01a5  */
        /* JADX WARN: Type inference failed for: r13v5 */
        /* JADX WARN: Type inference failed for: r13v6, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r13v7 */
        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r25) {
            /*
                Method dump skipped, instructions count: 1567
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.module.anchor.PoiEcomStrongAnchorContentModule.PoiEcomStrongAnchorContentPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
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
