package com.ss.android.ugc.aweme.challenge.ui;

import X.C414150G5q;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HottestChallengeDetailDouyinAwemeListProvider extends BaseChallengeDetailDouyinAwemeListProvider {
    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function5 getSpanGroupIndex() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanGroupIndex(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function5 getSpanIndex() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanIndex(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ Function1 getSpanSize() {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$getSpanSize(this);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailDouyinAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.MultiTypeDetailAwemeListProvider, com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment.DetailAwemeListProvider
    public /* bridge */ /* synthetic */ View onCreateHeaderView(ViewGroup viewGroup) {
        return DetailAwemeListFragment.DetailAwemeListProvider.CC.$default$onCreateHeaderView(this, viewGroup);
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.BaseChallengeDetailDouyinAwemeListProvider
    public C414150G5q getChallengeAwemeModel() {
        C414150G5q c414150G5q = new C414150G5q();
        c414150G5q.c = 1;
        return c414150G5q;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HottestChallengeDetailDouyinAwemeListProvider(ChallengeDetailParam detailParam) {
        super(detailParam);
        Intrinsics.checkNotNullParameter(detailParam, "detailParam");
    }
}
