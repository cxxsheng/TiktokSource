package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment;

import X.C1035830cx8;
import X.C1036850cym;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.FeedMedia;
import com.ss.android.ugc.aweme.comment.model.MediaItem;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedTopPageNumberUIModule extends QUIModule {
    public final CommentFeedFragment a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentFeedTopPageNumberUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new CommentFeedTopPagerNumberPresenter(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedTopPageNumberUIModule(CommentFeedFragment fragment) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C1035830cx8 c1035830cx8;
        boolean z;
        String str;
        List<? extends Comment> list;
        Comment comment;
        List<CommentImageStruct> imageList;
        FeedMedia feedMedia;
        List<MediaItem> media;
        C1036850cym c1036850cym;
        String str2 = null;
        if ((qModel instanceof C1036850cym) && (c1036850cym = (C1036850cym) qModel) != null) {
            c1035830cx8 = c1036850cym.c;
        } else {
            c1035830cx8 = null;
        }
        if (c1035830cx8 != null && c1035830cx8.LJJIIJ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return 8;
        }
        if (c1035830cx8 != null) {
            str = c1035830cx8.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "BROWSE")) {
            List<? extends Comment> list2 = c1035830cx8.LIZLLL;
            if (list2 != null && list2.size() == 1) {
                return 8;
            }
            List<FeedMedia> list3 = c1035830cx8.LJ;
            if (list3 != null && (feedMedia = (FeedMedia) CollectionsKt___CollectionsKt.getOrNull(list3, c1035830cx8.LJIIIZ)) != null && (media = feedMedia.getMedia()) != null && media.size() == 1) {
                return 8;
            }
        } else {
            if (c1035830cx8 != null) {
            }
            if (!Intrinsics.areEqual(str2, "BROWSE") && !Intrinsics.areEqual(c1035830cx8.LIZJ, "preview_image_comment") && (list = c1035830cx8.LIZLLL) != null && (comment = (Comment) CollectionsKt___CollectionsKt.getOrNull(list, c1035830cx8.LJIIIZ)) != null && (imageList = comment.getImageList()) != null && imageList.size() == 1) {
                return 8;
            }
            return super.visibility(qModel);
        }
        str2 = c1035830cx8.LIZ;
        if (!Intrinsics.areEqual(str2, "BROWSE")) {
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d043a, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
