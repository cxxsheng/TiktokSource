package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder;

import X.C1035520cwd;
import X.C1035830cx8;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedVHBottomUIModule extends QUIModule {
    public final View a;
    public final CommentFeedFragment b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentFeedVHBottomUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QPresenter() { // from class: X.0cwa
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                View view = this.a.a;
                view.setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f080827));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CommentFeedVHContentUIModule(this.b));
        arrayList.add(new CommentFeedVHPublishTagUIModule(this.b));
        arrayList.add(new CommentFeedVHDiggUIModule(this.b));
        arrayList.add(new CommentFeedVHLivePhotoTagUIModule(this.b));
        arrayList.add(new CommentFeedVHNameUIModule(this.b));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C1035520cwd c1035520cwd;
        C1035830cx8 c1035830cx8;
        String str = null;
        if ((qModel instanceof C1035520cwd) && (c1035520cwd = (C1035520cwd) qModel) != null && (c1035830cx8 = c1035520cwd.c) != null) {
            str = c1035830cx8.LIZ;
        }
        if (Intrinsics.areEqual(str, "BROWSE")) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedVHBottomUIModule(View bottomContainer, CommentFeedFragment fragment) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(bottomContainer, "bottomContainer");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = bottomContainer;
        this.b = fragment;
    }
}
