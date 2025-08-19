package com.ss.android.ugc.aweme.feed.avatar_entrance.quick;

import X.C03CG;
import X.C1BMR;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory;
import com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService;
import com.ss.android.ugc.aweme.feed.avatar_entrance.impl.FeedAvatarEntranceImpl;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAvatarEntranceModule extends FeedBasicModeModule {
    public static final /* synthetic */ int d = 0;
    public final int a;
    public final String b;
    public final IFeedAvatarEntranceService c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedAvatarEntranceModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C1BMR();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        IFeedAvatarEntranceFactory iFeedAvatarEntranceFactoryLIZJ;
        QUIModule qUIModuleLIZLLL;
        IFeedAvatarEntranceService iFeedAvatarEntranceService = this.c;
        if (iFeedAvatarEntranceService == null || (iFeedAvatarEntranceFactoryLIZJ = iFeedAvatarEntranceService.LIZJ(this.b)) == null || (qUIModuleLIZLLL = iFeedAvatarEntranceFactoryLIZJ.LIZLLL(this.a)) == null) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(qUIModuleLIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            if (videoItemParams != null) {
                if (ScreenUtils.getScreenHeight(videoItemParams.feedItemFragment.getContext()) <= 1792) {
                    return 8;
                }
            } else {
                return 0;
            }
        } else if (videoItemParams == null) {
            return 0;
        }
        if (videoItemParams.LJFF() == null) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C03CG.LIZ(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedAvatarEntranceModule(int i, String eventType) {
        super(R.id.bd2);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.a = i;
        this.b = eventType;
        IFeedAvatarEntranceService iFeedAvatarEntranceServiceLJII = FeedAvatarEntranceImpl.LJII();
        this.c = iFeedAvatarEntranceServiceLJII == null ? null : iFeedAvatarEntranceServiceLJII;
    }
}
