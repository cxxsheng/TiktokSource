package com.ss.android.ugc.aweme.base.module.player.newplayer.mask;

import X.C1167820gO1;
import X.C1181120gjT;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.base.module.player.widget.tag.SearchVideoTagModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.o.common.view.ViewGroupStub;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SMaskTopLeftModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SMaskTopLeftModule";
    }

    public SMaskTopLeftModule() {
        super(null, R.id.xd_, null, null, 13);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C1181120gjT.LIZ("SMaskTopLeftModule", "[presenter]");
        return new QPresenter() { // from class: X.0Xne
            public String a = "custom_tag";

            /* JADX WARN: Removed duplicated region for block: B:76:0x01b1  */
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r15) {
                /*
                    Method dump skipped, instructions count: 455
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C863670Xne.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.mutableListOf(new SearchVideoTagModule());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[visibility] model:");
        if (qModel != null) {
            numValueOf = Integer.valueOf(qModel.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1181120gjT.LIZ("SMaskTopLeftModule", StringBuilderCache.release(sb));
        if (qModel == null) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCreateView] ");
        sb.append(viewGroup);
        C1181120gjT.LIZ("SMaskTopLeftModule", StringBuilderCache.release(sb));
        if (viewGroup == null) {
            return new FrameLayout(context);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.xd_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroupStub viewGroupStub = (ViewGroupStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(viewGroupStub, "<this>");
        viewGroupStub.setLayoutInflater(new C1167820gO1(viewGroupStub.getContext()));
        ViewGroup viewGroupLIZ = viewGroupStub.LIZ();
        Intrinsics.checkNotNullExpressionValue(viewGroupLIZ, "inflate(...)");
        return viewGroupLIZ;
    }
}
