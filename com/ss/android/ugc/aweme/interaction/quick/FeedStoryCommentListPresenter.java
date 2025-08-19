package com.ss.android.ugc.aweme.interaction.quick;

import X.C03CV;
import X.C1073080dvD;
import X.C2267308nk;
import X.C2267408nl;
import X.C818150VwQ;
import Y.AObserverS238S0100000_4;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.interaction.quick.view.FeedStoryCommentListTextView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.CommonCommentStruct;
import com.ss.ugc.aweme.FriendInteractionInfoStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class FeedStoryCommentListPresenter extends C818150VwQ {
    public LinearLayout a;
    public Aweme b;
    public List<Comment> c;
    public LinearLayout d;
    public DuxTextView e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(631));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(365));

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        this.b = null;
        this.c = null;
        EventBusWrapper.unregister(this);
    }

    public final void U() {
        String eventType;
        Aweme aweme;
        C03CV c03cv = C03CV.LIZIZ;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams2 = this.videoItemParams;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        } else {
            aweme = null;
        }
        c03cv.LIZ(aweme, null, eventType, "comment_detail", "show");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, android.view.View, android.widget.TextView, com.ss.android.ugc.aweme.interaction.quick.view.FeedStoryCommentListTextView] */
    public final void T() {
        List<Comment> arrayList;
        String desc;
        final int iLIZJ;
        User author;
        Aweme aweme;
        List<Comment> list = this.c;
        if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList<>();
        }
        this.c = arrayList;
        if (arrayList.isEmpty()) {
            getQuery().gone();
            return;
        }
        getQuery().visible();
        final LinearLayout linearLayout = this.a;
        if (linearLayout == 0) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        Aweme aweme2 = this.b;
        String desc2 = null;
        if (aweme2 != null) {
            desc = aweme2.getDesc();
        } else {
            desc = null;
        }
        if (StringExtKt.isNotNullOrEmpty(desc)) {
            Comment comment = new Comment();
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                author = aweme.getAuthor();
            } else {
                author = null;
            }
            comment.setUser(author);
            Aweme aweme3 = this.b;
            if (aweme3 != null) {
                desc2 = aweme3.getDesc();
            }
            comment.setText(desc2);
            comment.setCid(GeckoXAdapter.INVALID_BUCKET_ID);
            ?? feedStoryCommentListTextView = new FeedStoryCommentListTextView(getQContext().context());
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            feedStoryCommentListTextView.setMaxLines(2);
            if (truncateAt != null) {
                feedStoryCommentListTextView.setEllipsize(truncateAt);
            }
            feedStoryCommentListTextView.LJIJJLI(this.videoItemParams, comment, this.c);
            objectRef.element = feedStoryCommentListTextView;
            linearLayout.addView(feedStoryCommentListTextView);
        }
        C2267308nk c2267308nkLIZ = C2267408nl.LIZ();
        if (c2267308nkLIZ != null) {
            iLIZJ = c2267308nkLIZ.LIZJ();
        } else {
            iLIZJ = 4;
        }
        TimonTransmit.android_view_View_post(linearLayout, new Runnable() { // from class: X.08ne
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:55:0x0121  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x0166  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0173  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x0184  */
            /* JADX WARN: Removed duplicated region for block: B:91:0x01e0  */
            /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 484
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2266708ne.run():void");
            }
        });
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).s.observe(fragment, new AObserverS238S0100000_4(this, 50));
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        Aweme aweme;
        FriendInteractionInfoStruct friendInteractionInfoStruct;
        List<CommonCommentStruct> list;
        super.onBindSafe(qModel);
        VideoItemParams videoItemParams = this.videoItemParams;
        List<Comment> mutableList = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        this.b = aweme;
        if (aweme != null && (friendInteractionInfoStruct = aweme.interactiveInfo) != null && (list = friendInteractionInfoStruct.commentList) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (CommonCommentStruct commonCommentStruct : list) {
                Intrinsics.checkNotNull(commonCommentStruct);
                arrayList.add(C1073080dvD.LIZ(commonCommentStruct));
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        this.c = mutableList;
        this.a = (LinearLayout) getQuery().find(R.id.comment_container).viewNullable();
        getView();
        this.d = (LinearLayout) getQuery().find(R.id.eab).viewNullable();
        this.e = (DuxTextView) getQuery().find(R.id.d_j).viewNullable();
        ImageView imageView = (ImageView) getQuery().find(R.id.icon).viewNullable();
        if (imageView != null) {
            imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.ConstTextInverse));
        }
        T();
        EventBusWrapper.register(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009b  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCommentEvent(X.C1051100dLl r9) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.quick.FeedStoryCommentListPresenter.onCommentEvent(X.0dLl):void");
    }
}
