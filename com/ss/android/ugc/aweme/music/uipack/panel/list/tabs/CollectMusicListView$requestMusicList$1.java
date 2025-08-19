package com.ss.android.ugc.aweme.music.uipack.panel.list.tabs;

import X.C1DTI;
import X.InterfaceC538890Ky4;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CollectMusicListView$requestMusicList$1 implements InterfaceC538890Ky4 {
    public final /* synthetic */ CollectMusicListView LIZ;

    @Override // X.InterfaceC538890Ky4
    public final void q() {
        ThreadExtensionKt.postOnUIThread(0L, new ALambdaS879S0100000_48(this.LIZ, 354));
    }

    @Override // X.InterfaceC538890Ky4
    public final void r() {
        ThreadExtensionKt.postOnUIThread(0L, new ALambdaS879S0100000_48(this.LIZ, 352));
    }

    @Override // X.InterfaceC538890Ky4
    public final void s() {
        ThreadExtensionKt.postOnUIThread(0L, new ALambdaS879S0100000_48(this.LIZ, 353));
    }

    public CollectMusicListView$requestMusicList$1(CollectMusicListView collectMusicListView) {
        this.LIZ = collectMusicListView;
    }

    @Override // X.InterfaceC538890Ky4
    public final void onRefreshResult(final List<MusicBuzModel> musicList, final boolean z) {
        Intrinsics.checkNotNullParameter(musicList, "musicList");
        final CollectMusicListView collectMusicListView = this.LIZ;
        ThreadExtensionKt.postOnUIThread(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.CollectMusicListView$requestMusicList$1$onRefreshResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String mid;
                int iLLLLLL;
                String mid2;
                Music music;
                Music music2;
                MusicBuzModel musicBuzModelLLLLLJLJLL;
                Music music3;
                RecyclerView mRvwMusicContainer = collectMusicListView.getMRvwMusicContainer();
                if (mRvwMusicContainer != null) {
                    mRvwMusicContainer.setVisibility(0);
                }
                ViewGroup viewGroup = collectMusicListView.C;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                RecyclerView mRvwMusicContainer2 = collectMusicListView.getMRvwMusicContainer();
                if (mRvwMusicContainer2 != null) {
                    mRvwMusicContainer2.setNestedScrollingEnabled(true);
                }
                C1DTI adapter = collectMusicListView.getAdapter();
                if (adapter != null) {
                    adapter.LLLLLLLZIL();
                }
                C1DTI adapter2 = collectMusicListView.getAdapter();
                if (adapter2 != null) {
                    adapter2.setData(musicList);
                }
                C1DTI adapter3 = collectMusicListView.getAdapter();
                String mid3 = null;
                if (adapter3 != null && (musicBuzModelLLLLLJLJLL = adapter3.LLLLLJLJLL()) != null && (music3 = musicBuzModelLLLLLJLJLL.getMusic()) != null) {
                    mid = music3.getMid();
                } else {
                    mid = null;
                }
                MusicBuzModel currentSelectMusic = collectMusicListView.getCurrentSelectMusic();
                if (currentSelectMusic != null && (music2 = currentSelectMusic.getMusic()) != null) {
                    mid3 = music2.getMid();
                }
                if (!Intrinsics.areEqual(mid, mid3)) {
                    C1DTI adapter4 = collectMusicListView.getAdapter();
                    int i = -1;
                    if (adapter4 != null) {
                        MusicBuzModel currentSelectMusic2 = collectMusicListView.getCurrentSelectMusic();
                        if (currentSelectMusic2 == null || (music = currentSelectMusic2.getMusic()) == null || (mid2 = music.getMid()) == null) {
                            mid2 = "";
                        }
                        iLLLLLL = adapter4.LLLLLL(mid2);
                    } else {
                        iLLLLLL = -1;
                    }
                    C1DTI adapter5 = collectMusicListView.getAdapter();
                    if (adapter5 != null) {
                        adapter5.r = iLLLLLL;
                    }
                    C1DTI adapter6 = collectMusicListView.getAdapter();
                    if (adapter6 != null) {
                        C1DTI adapter7 = collectMusicListView.getAdapter();
                        if (adapter7 != null) {
                            i = adapter7.r;
                        }
                        adapter6.LLLLLLLLL(i, false);
                    }
                }
                C1DTI adapter8 = collectMusicListView.getAdapter();
                if (adapter8 != null) {
                    adapter8.setShowFooter(true);
                }
                if (!z) {
                    C1DTI adapter9 = collectMusicListView.getAdapter();
                    if (adapter9 != null) {
                        adapter9.LLLLL();
                    }
                    C1DTI adapter10 = collectMusicListView.getAdapter();
                    if (adapter10 != null) {
                        adapter10.setShowFooter(false);
                    }
                } else {
                    C1DTI adapter11 = collectMusicListView.getAdapter();
                    if (adapter11 != null) {
                        adapter11.resetLoadMoreState();
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
