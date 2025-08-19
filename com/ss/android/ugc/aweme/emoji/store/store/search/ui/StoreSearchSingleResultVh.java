package com.ss.android.ugc.aweme.emoji.store.store.search.ui;

import X.C0BCD;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class StoreSearchSingleResultVh extends RecyclerView.ViewHolder {
    public static final Lazy<Pair<Integer, Integer>> c = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(325));
    public static final Integer[] d = {Integer.valueOf(R.id.yer), Integer.valueOf(R.id.yes), Integer.valueOf(R.id.yev), Integer.valueOf(R.id.yew), Integer.valueOf(R.id.yex), Integer.valueOf(R.id.yey), Integer.valueOf(R.id.yez), Integer.valueOf(R.id.ye0), Integer.valueOf(R.id.ye1), Integer.valueOf(R.id.ye2), Integer.valueOf(R.id.yet), Integer.valueOf(R.id.yeu)};
    public final C0BCD a;
    public List<? extends Emoji> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreSearchSingleResultVh(View itemView, C0BCD itemClickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.a = itemClickListener;
    }
}
