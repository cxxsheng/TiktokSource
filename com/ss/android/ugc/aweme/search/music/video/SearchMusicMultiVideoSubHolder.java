package com.ss.android.ugc.aweme.search.music.video;

import X.C0JY2;
import X.C0Y11;
import X.C873610Y8u;
import X.C885400Yhb;
import X.InterfaceC549410LZw;
import X.InterfaceC872300Y3t;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS295S0300000_21;
import kotlin.jvm.internal.ALambdaS55S0500000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchMusicMultiVideoSubHolder extends SearchMultiVideoAladdinCard implements InterfaceC549410LZw {
    public static final /* synthetic */ int p = 0;
    public MusicModel l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12145m;
    public final Lazy n;
    public final Lazy o;

    @Override // X.InterfaceC549410LZw
    public final void LIZ(int i, View view, Aweme aweme, List<? extends Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
    }

    @Override // X.InterfaceC549410LZw
    public final void LIZJ(int i, View view, Aweme aweme, List<? extends Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
    }

    @Override // X.InterfaceC1220630hlC
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard
    public final RecyclerView LJIIZILJ() {
        return (RecyclerView) this.f12145m.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard
    public final SearchMultiVideoSubHolder LJIJ() {
        return (SearchMultiVideoSubHolder) this.o.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchMusicMultiVideoSubHolder(C885400Yhb viewHolder, InterfaceC872300Y3t containerStatusProvider, C0JY2 c0jy2, C0Y11 c0y11, C873610Y8u c873610Y8u) {
        super(viewHolder, containerStatusProvider, c0y11);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(containerStatusProvider, "containerStatusProvider");
        this.f12145m = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(viewHolder, 996));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS55S0500000_21(viewHolder, this, c0jy2, c873610Y8u, c0y11, 0));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS295S0300000_21(this, c0y11, containerStatusProvider, 14));
    }
}
