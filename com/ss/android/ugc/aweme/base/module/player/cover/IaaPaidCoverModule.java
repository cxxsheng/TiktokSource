package com.ss.android.ugc.aweme.base.module.player.cover;

import X.AbstractC868010Xue;
import X.C1181120gjT;
import X.C868020Xuf;
import X.InterfaceC863410XnE;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule;
import com.ss.android.ugc.aweme.base.module.priority.SearchPriorityName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class IaaPaidCoverModule extends SearchPriorityModule {
    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "cover";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "IaaPaidCoverModule";
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final SearchPriorityModule.SearchEntry LJJII() {
        return SearchPriorityModule.SearchEntry.VIDEO_COVER_SUB_MODULE;
    }

    public IaaPaidCoverModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new IaaPaidCoverPresenter();
    }

    @Override // X.C0Y2U
    public final int priority() {
        return SearchPriorityName.VIDEO_COVER_PAID_IAA.getPriority();
    }

    @Override // com.ss.android.ugc.aweme.base.module.priority.SearchPriorityModule
    public final int LJJIFFI(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        if ((qModel instanceof SearchCardParams) && (searchCardParams = (SearchCardParams) qModel) != null && (aweme = searchCardParams.f8617m) != null) {
            AbstractC868010Xue abstractC868010XueLIZIZ = C868020Xuf.LIZIZ(-1L, aweme);
            if (abstractC868010XueLIZIZ instanceof InterfaceC863410XnE) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[entryVisibility] visible. iaaType:");
                sb.append(abstractC868010XueLIZIZ);
                sb.append(" aweme: ");
                sb.append(aweme.getDesc());
                C1181120gjT.LIZLLL("IaaPaidCoverModule", StringBuilderCache.release(sb));
                return 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[entryVisibility] gone. iaaType:");
            sb2.append(abstractC868010XueLIZIZ);
            sb2.append(" aweme: ");
            sb2.append(aweme.getDesc());
            C1181120gjT.LIZLLL("IaaPaidCoverModule", StringBuilderCache.release(sb2));
            return 8;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d3111);
    }
}
