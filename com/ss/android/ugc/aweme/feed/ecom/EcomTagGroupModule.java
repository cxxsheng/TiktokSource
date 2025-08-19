package com.ss.android.ugc.aweme.feed.ecom;

import X.C405390FoE;
import X.C793150UxC;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.ecom.friend.EcomTagFriendModule;
import com.ss.android.ugc.aweme.feed.ecom.store.EcomTagStoreModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class EcomTagGroupModule extends QUIModule {
    public static final /* synthetic */ int a = 0;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "tag";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "EcomTagGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    public EcomTagGroupModule() {
        super(R.id._4jn_res_0x7f0ac62e);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new EcomTagFriendModule());
        arrayList.add(new EcomTagStoreModule());
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return C793150UxC.LIZIZ(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C793150UxC.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        VideoItemParams videoItemParams;
        QUIAction qUIAction;
        VideoItemParams videoItemParams2;
        Aweme aweme;
        User author;
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        boolean z = qModel instanceof VideoItemParams;
        String nickname = null;
        if (z) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null && C405390FoE.LIZIZ(aweme2)) {
            qUIAction = QUIAction.REPLACE;
        } else {
            qUIAction = QUIAction.HIDE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleConflict, nickname: ");
        if (z && (videoItemParams2 = (VideoItemParams) qModel) != null && (aweme = videoItemParams2.getAweme()) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        sb.append(", action: ");
        sb.append(qUIAction);
        sb.append(", cur module: ");
        sb.append(this);
        sb.append(", conflictModule: ");
        sb.append(CollectionsKt___CollectionsKt.getOrNull(conflictModule, 0));
        sb.append(", size: ");
        sb.append(conflictModule.size());
        ALog.i("EcomTagGroupModule", StringBuilderCache.release(sb));
        return qUIAction;
    }
}
