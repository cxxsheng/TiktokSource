package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment;

import X.C1035480cwZ;
import X.C1035830cx8;
import X.C1036850cym;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPreviewEdit;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedBottomUIModule extends QUIModule {
    public final ViewGroup a;
    public final CommentFeedFragment b;
    public final C1036850cym c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentFeedBottomUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    public final boolean LJIIZILJ() {
        String str;
        C1035830cx8 c1035830cx8;
        if (CommentFeatureSettingsForPreviewEdit.LIZ()) {
            C1036850cym c1036850cym = this.c;
            if (c1036850cym != null && (c1035830cx8 = c1036850cym.c) != null) {
                str = c1035830cx8.LIZJ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "preview_image_comment") && C1035480cwZ.LIZJ(this.c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        C1036850cym c1036850cym;
        ArrayList arrayList = new ArrayList();
        if (LJIIZILJ() || ((c1036850cym = this.c) != null && C1035480cwZ.LIZIZ(c1036850cym))) {
            if (LJIIZILJ()) {
                arrayList.add(new CommentFeedBottomImageEditUIModule(this.b));
            }
            C1036850cym c1036850cym2 = this.c;
            if (c1036850cym2 != null && C1035480cwZ.LIZIZ(c1036850cym2)) {
                arrayList.add(new CommentFeedBottomPreviewNextUIModule(this.b));
            }
            return arrayList;
        }
        arrayList.add(new CommentFeedBottomInputUIModule(this.b));
        arrayList.add(new CommentFeedBottomDividerUIModule(this.b));
        arrayList.add(new CommentFeedBottomPinchBackUIModule(this.b));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C1036850cym c1036850cym;
        C1035830cx8 c1035830cx8;
        C1036850cym c1036850cym2;
        C1035830cx8 c1035830cx82;
        String str = null;
        if (qModel instanceof C1036850cym) {
            c1036850cym = (C1036850cym) qModel;
            if (c1036850cym != null && (c1035830cx82 = c1036850cym.c) != null) {
                str = c1035830cx82.LIZ;
            }
        } else {
            c1036850cym = null;
        }
        if ((!Intrinsics.areEqual(str, "BROWSE") || LJIIZILJ() || ((c1036850cym2 = this.c) != null && C1035480cwZ.LIZIZ(c1036850cym2))) && (c1036850cym == null || (c1035830cx8 = c1036850cym.c) == null || !c1035830cx8.LJIJJLI)) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedBottomUIModule(ViewGroup bottomView, CommentFeedFragment fragment, C1036850cym c1036850cym) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(bottomView, "bottomView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = bottomView;
        this.b = fragment;
        this.c = c1036850cym;
    }
}
