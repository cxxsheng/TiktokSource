package com.ss.android.ugc.aweme.hotspot.hotsearch.comment;

import X.C374370EfI;
import X.C847670X7a;
import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.IEzPagingConfig;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.HotViewPointItem;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;

/* loaded from: classes14.dex */
public final class HotSearchViewPointViewModel extends EzListViewModel<Long, HotViewPointItem> {
    public final String d;
    public final HashMap<String, String> e;
    public final String f;
    public final Lazy g;
    public HotSearchCommentParam h;
    public final HotSearchViewPointPagingSource i;

    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel
    public final IEzPagingConfig<Long, HotViewPointItem> providePagingConfig() {
        return new EzPagingConfig(8, 8, this.i);
    }

    public HotSearchViewPointViewModel() {
        super(new C374370EfI(CollectionsKt__CollectionsKt.emptyList(), new C847670X7a(), false, false, false, false, false));
        this.d = "/aweme/v1/hotspot/discussion/llm/viewpoint/";
        this.e = new HashMap<>();
        this.f = "discussion_2nd_page";
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 459));
        this.i = new HotSearchViewPointPagingSource(this);
    }
}
