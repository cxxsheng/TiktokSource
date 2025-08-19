package com.ss.android.ugc.aweme.closefriends;

import android.view.View;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentPageEnterParamsBuilder extends MomentFeedPageParam {
    public List<? extends Aweme> awemeList;
    public View viewToAnim;
    public View viewToAnimAvatar;
    public View viewToAnimContent;

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final View getViewToAnim() {
        return this.viewToAnim;
    }

    public final View getViewToAnimAvatar() {
        return this.viewToAnimAvatar;
    }

    public final View getViewToAnimContent() {
        return this.viewToAnimContent;
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        this.awemeList = list;
    }

    public final void setViewToAnim(View view) {
        this.viewToAnim = view;
    }

    public final void setViewToAnimAvatar(View view) {
        this.viewToAnimAvatar = view;
    }

    public final void setViewToAnimContent(View view) {
        this.viewToAnimContent = view;
    }

    public MomentPageEnterParamsBuilder(Function1<? super MomentPageEnterParamsBuilder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(this);
    }
}
