package com.ss.android.ugc.aweme.discover.adapter.music;

import X.C554780Lib;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.music.model.MusicTag;
import com.ss.android.ugc.aweme.music.service.ISearchMusicDependService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class SearchMusicDepentServiceImpl implements ISearchMusicDependService {
    public static SearchMusicDepentServiceImpl LIZIZ() {
        return new SearchMusicDepentServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.music.service.ISearchMusicDependService
    public final void LIZ(RecyclerView recyclerView, List<MusicTag> musicTags, boolean z, View.OnClickListener onClickListener) {
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicTags, "musicTags");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        recyclerView.setVisibility(0);
        if (recyclerView.getAdapter() == null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
            recyclerView.setAdapter(new C554780Lib(onClickListener, recyclerView));
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05TG
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildAdapterPosition(view) != 0) {
                        outRect.left = (int) UIUtils.dip2Px(view.getContext(), 4.0f);
                    }
                }
            });
        }
        if (recyclerView.getAdapter() != null) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.adapter.SearchMusicTagAdapter");
            C554780Lib c554780Lib = (C554780Lib) adapter;
            c554780Lib.getClass();
            c554780Lib.d = z;
            ((ArrayList) c554780Lib.c).clear();
            if (musicTags.size() < 3) {
                ((ArrayList) c554780Lib.c).addAll(musicTags);
            } else {
                ((ArrayList) c554780Lib.c).addAll(musicTags.subList(0, 3));
            }
            c554780Lib.notifyDataSetChanged();
            RecyclerView.LayoutManager layoutManager = c554780Lib.b.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.scrollToPosition(0);
            }
        }
    }
}
