package com.ss.android.ugc.aweme.tools.music.proxy;

import X.C1AO7;
import X.C1AO8;
import X.C1AOE;
import X.C1DSA;
import X.C1DWK;
import X.InterfaceC1344650kzE;
import X.InterfaceC13449058a;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.panel.list.adapter.MusicPanelCollectAdapter;
import com.ss.android.ugc.aweme.music.uipack.panel.list.adapter.MusicPanelListItemViewHolder;
import com.ss.android.ugc.aweme.music.uipack.view.MusicUIPackImageTextView;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class CollectMusicItemAdapterProxy implements C1AO8 {
    public final MusicPanelCollectAdapter LIZ;

    @Override // X.C1AO8
    public final void LJJJJL() {
        this.LIZ.LLLLL();
    }

    @Override // X.C1AO8
    public final void LJJJJLI() {
        this.LIZ.resetLoadMoreState();
    }

    @Override // X.C1AO8
    public final void LJJJJZI() {
        this.LIZ.o = -1;
    }

    @Override // X.C1AO8
    public final int LJJL() {
        return this.LIZ.o;
    }

    @Override // X.C1AO8
    public final void showLoadMoreLoading() {
        this.LIZ.showLoadMoreLoading();
    }

    @Override // X.C1AO8
    public final MusicPanelCollectAdapter LJJJLL() {
        MusicPanelCollectAdapter musicPanelCollectAdapter = this.LIZ;
        musicPanelCollectAdapter.getClass();
        Intrinsics.checkNotNull(musicPanelCollectAdapter, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.Adapter<*>");
        return musicPanelCollectAdapter;
    }

    @Override // X.C1AO8
    public final void LJJLI() {
        MusicPanelCollectAdapter musicPanelCollectAdapter = this.LIZ;
        if (musicPanelCollectAdapter.s.isRunning()) {
            musicPanelCollectAdapter.s.cancel();
        }
    }

    @Override // X.C1AO8
    public final void LJJJLZIJ() {
        final MusicPanelCollectAdapter musicPanelCollectAdapter = this.LIZ;
        musicPanelCollectAdapter.getClass();
        musicPanelCollectAdapter.u = 1;
        ((ArrayList) musicPanelCollectAdapter.f11403t).clear();
        musicPanelCollectAdapter.s.cancel();
        musicPanelCollectAdapter.s.removeAllListeners();
        RecyclerView recyclerView = musicPanelCollectAdapter.p;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.1DS5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView.LayoutManager layoutManager;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                    MusicPanelCollectAdapter musicPanelCollectAdapter2 = musicPanelCollectAdapter;
                    RecyclerView recyclerView2 = musicPanelCollectAdapter2.p;
                    if (recyclerView2 != null) {
                        layoutManager = recyclerView2.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    musicPanelCollectAdapter2.f11402m = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
                    musicPanelCollectAdapter.getClass();
                    int i = musicPanelCollectAdapter.f11402m;
                    for (int i2 = 0; i2 < i; i2++) {
                        MusicPanelCollectAdapter musicPanelCollectAdapter3 = musicPanelCollectAdapter;
                        RecyclerView recyclerView3 = musicPanelCollectAdapter3.p;
                        if (recyclerView3 != null) {
                            viewHolderFindViewHolderForAdapterPosition = recyclerView3.findViewHolderForAdapterPosition(i2);
                        } else {
                            viewHolderFindViewHolderForAdapterPosition = null;
                        }
                        int i3 = (i2 - 1) * 175;
                        musicPanelCollectAdapter3.getClass();
                        if (viewHolderFindViewHolderForAdapterPosition instanceof MusicPanelListItemViewHolder) {
                            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(((MusicPanelListItemViewHolder) viewHolderFindViewHolderForAdapterPosition).b, PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.5f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.5f, 1.0f));
                            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
                            objectAnimatorOfPropertyValuesHolder.setDuration(700L);
                            objectAnimatorOfPropertyValuesHolder.setStartDelay(i3);
                            ((ArrayList) musicPanelCollectAdapter3.f11403t).add(objectAnimatorOfPropertyValuesHolder);
                        }
                    }
                    final MusicPanelCollectAdapter musicPanelCollectAdapter4 = musicPanelCollectAdapter;
                    musicPanelCollectAdapter4.s.playTogether(musicPanelCollectAdapter4.f11403t);
                    musicPanelCollectAdapter4.s.start();
                    TimonTransmit.android_animation_Animator_addListener(musicPanelCollectAdapter4.s, new AnimatorListenerAdapter() { // from class: X.1DS6
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            MusicPanelCollectAdapter musicPanelCollectAdapter5 = musicPanelCollectAdapter4;
                            musicPanelCollectAdapter5.u = 3;
                            musicPanelCollectAdapter5.s.end();
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            musicPanelCollectAdapter4.u++;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            MusicPanelCollectAdapter musicPanelCollectAdapter5 = musicPanelCollectAdapter4;
                            if (musicPanelCollectAdapter5.u >= 3) {
                                return;
                            }
                            musicPanelCollectAdapter5.s.start();
                        }
                    });
                }
            });
        }
    }

    @Override // X.C1AO8
    public final void LJJJJJL(boolean z) {
        this.LIZ.setShowFooter(z);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1AOK] */
    public CollectMusicItemAdapterProxy(final C1AOE onItemClickListener) {
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        this.LIZ = new MusicPanelCollectAdapter(new InterfaceC13449058a() { // from class: X.1AOK
            @Override // X.InterfaceC13449058a
            public final void LIZ(int i, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                onItemClickListener.LIZ(i, view);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1DS8] */
    public final void LIZ(final C1AO7 c1ao7) {
        MusicPanelCollectAdapter musicPanelCollectAdapter = this.LIZ;
        final ?? r1 = new C1DSA() { // from class: X.1DS8
            @Override // X.C1DSA
            public final void loadMore() {
                InterfaceC1367050lZM interfaceC1367050lZM = c1ao7;
                if (interfaceC1367050lZM != null) {
                    interfaceC1367050lZM.loadMore();
                }
            }
        };
        musicPanelCollectAdapter.getClass();
        musicPanelCollectAdapter.g = new InterfaceC1344650kzE() { // from class: X.1DS7
            @Override // X.InterfaceC1344650kzE
            public final void loadMore() {
                r1.loadMore();
            }
        };
    }

    @Override // X.C1AO8
    public final AVMusic LJJJJZ(int i) {
        MusicBuzModel musicBuzModel;
        List<T> list = this.LIZ.i;
        if (list == 0 || (musicBuzModel = (MusicBuzModel) CollectionsKt___CollectionsKt.getOrNull(list, i)) == null) {
            return null;
        }
        return C1DWK.LIZ(musicBuzModel);
    }

    @Override // X.C1AO8
    public final void LJJJLIIL(int i) {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        MusicPanelCollectAdapter musicPanelCollectAdapter = this.LIZ;
        int i2 = musicPanelCollectAdapter.o;
        if (i2 >= 0) {
            RecyclerView recyclerView = musicPanelCollectAdapter.p;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof MusicPanelListItemViewHolder) {
                MusicPanelListItemViewHolder musicPanelListItemViewHolder = (MusicPanelListItemViewHolder) viewHolderFindViewHolderForAdapterPosition;
                MusicUIPackImageTextView musicUIPackImageTextView = musicPanelListItemViewHolder.b;
                if (musicUIPackImageTextView != null) {
                    musicUIPackImageTextView.LIZ(1.0f);
                }
                MusicUIPackImageTextView musicUIPackImageTextView2 = musicPanelListItemViewHolder.b;
                if (musicUIPackImageTextView2 != null) {
                    musicUIPackImageTextView2.LJI(false);
                }
            } else {
                musicPanelCollectAdapter.notifyItemChanged(musicPanelCollectAdapter.o);
            }
        }
        musicPanelCollectAdapter.o = i;
    }

    @Override // X.C1AO8
    public final void setData(List<? extends AVMusic> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        MusicPanelCollectAdapter musicPanelCollectAdapter = this.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C1DWK.LIZIZ((AVMusic) it.next()));
        }
        musicPanelCollectAdapter.setData(arrayList);
    }

    @Override // X.C1AO8
    public final void LJJJJLL(int i) {
        boolean z;
        MusicUIPackImageTextView musicUIPackImageTextView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        MusicPanelCollectAdapter musicPanelCollectAdapter = this.LIZ;
        int itemCount = musicPanelCollectAdapter.getItemCount() - 1;
        int i2 = musicPanelCollectAdapter.n;
        if (i2 >= 0 && i2 <= itemCount) {
            z = true;
        } else {
            z = false;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = null;
        if (z) {
            RecyclerView recyclerView = musicPanelCollectAdapter.p;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            if (viewHolderFindViewHolderForAdapterPosition instanceof MusicPanelListItemViewHolder) {
                MusicUIPackImageTextView musicUIPackImageTextView2 = ((MusicPanelListItemViewHolder) viewHolderFindViewHolderForAdapterPosition).b;
                if (musicUIPackImageTextView2 != null) {
                    musicUIPackImageTextView2.LJ(false);
                }
            } else {
                musicPanelCollectAdapter.notifyItemChanged(musicPanelCollectAdapter.n);
            }
        }
        musicPanelCollectAdapter.n = i;
        if (i < musicPanelCollectAdapter.getItemCount()) {
            RecyclerView recyclerView2 = musicPanelCollectAdapter.p;
            if (recyclerView2 != null) {
                viewHolderFindViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(musicPanelCollectAdapter.n);
            }
            if ((viewHolderFindViewHolderForAdapterPosition2 instanceof MusicPanelListItemViewHolder) && (musicUIPackImageTextView = ((MusicPanelListItemViewHolder) viewHolderFindViewHolderForAdapterPosition2).b) != null) {
                musicUIPackImageTextView.LJ(true);
            }
        }
    }

    @Override // X.C1AO8
    public final void LJJJZ(int i, Function1<? super AVMusic, Unit> afterTransform) {
        Intrinsics.checkNotNullParameter(afterTransform, "afterTransform");
        this.LIZ.LLLLLILLIL(i, new ALambdaS930S0100000_46(afterTransform, 764));
    }
}
