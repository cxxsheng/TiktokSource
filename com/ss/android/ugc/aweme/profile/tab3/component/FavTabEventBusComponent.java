package com.ss.android.ugc.aweme.profile.tab3.component;

import X.AbstractC1040360d4R;
import X.C098S;
import X.C0M4D;
import X.C0O4K;
import X.C1078750e4M;
import X.C10JJ;
import X.C10QY;
import X.C1672530tW4;
import X.C1695870u7i;
import X.C19452410wp;
import X.C1DXR;
import X.C1DZ7;
import X.C1DZN;
import X.C21629419e5;
import X.C21629519e6;
import X.C2261671DXm;
import X.C2261691DXo;
import X.C2263631Dc6;
import X.C2263821DcP;
import X.C407650Frs;
import X.C415090G9g;
import X.C880910YaM;
import X.InterfaceC2262671DaY;
import X.InterfaceC2263211DbQ;
import X.InterfaceC561830Lty;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.friends.model.FriendStatusChangeEvent;
import com.ss.android.ugc.aweme.profile.experiment.ProfileCoverDiggTintExp;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class FavTabEventBusComponent extends AbsTabComponent {
    public static final /* synthetic */ Collection j;
    public boolean h;
    public final Set<String> e = new HashSet();
    public boolean f = true;
    public String g = "";
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));

    static {
        ArrayList arrayList = new ArrayList(5);
        j = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(103, 0, TabPageState.HANDLE_HAS_MORE, false, "handleHasMore"));
        arrayList.add(new C0O4K(104, 0, TabPageState.SHOW_LOAD_MORE_LOADING, false, "showLoadMoreLoading"));
        arrayList.add(new C0O4K(105, 0, TabPageState.ON_RESUME, false, "onResume"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return j;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "FavTabEventBusComponent";
    }

    public final void LJIIJ() {
        Boolean boolIsMyProfile;
        C2261671DXm awemeAdapter;
        InterfaceC2262671DaY interfaceC2262671DaY;
        DmtStatusView statusView;
        InterfaceC2263211DbQ interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
        Boolean boolValueOf = null;
        if (interfaceC2263211DbQ != null) {
            C1DZN c1dznJq = interfaceC2263211DbQ.jq();
            boolean z = false;
            if (c1dznJq != null && (boolIsMyProfile = c1dznJq.isMyProfile()) != null && boolIsMyProfile.booleanValue() && c1dznJq != null && (awemeAdapter = c1dznJq.getAwemeAdapter()) != null) {
                List<T> list = awemeAdapter.mItems;
                HashSet hashSet = new HashSet();
                if (list != 0 && list.size() > 0) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        Aweme aweme = (Aweme) it.next();
                        if (aweme != null && aweme.isLike() && aweme.getAid() != null) {
                            if (!((HashSet) this.e).contains(aweme.getAid()) && aweme.getAuthor() != null) {
                                User author = aweme.getAuthor();
                                Intrinsics.checkNotNull(author);
                                if (author.isBlock) {
                                }
                            }
                        }
                        it.remove();
                        if (aweme != null) {
                            hashSet.add(aweme.getAid());
                        }
                        z = true;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("syncData(), existRemove is ");
                sb.append(z);
                sb.append(", mUndiggAidSet size is ");
                sb.append(((HashSet) this.e).size());
                C1DZ7.LIZ(StringBuilderCache.release(sb));
                if (z) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("notifyDataSetChanged() called in syncData(), removed aids = ");
                    sb2.append(hashSet);
                    C1DZ7.LIZ(StringBuilderCache.release(sb2));
                    awemeAdapter.notifyDataSetChanged();
                }
                ((HashSet) this.e).clear();
                InterfaceC561830Lty interfaceC561830Lty = (InterfaceC561830Lty) LIZJ(InterfaceC561830Lty.class);
                if (interfaceC561830Lty != null && (statusView = interfaceC561830Lty.getStatusView()) != null) {
                    boolValueOf = Boolean.valueOf(statusView.isShowingError());
                }
                if (!C098S.LIZIZ(boolValueOf) && awemeAdapter.getItemCount() == 0 && (interfaceC2262671DaY = this.d) != null) {
                    interfaceC2262671DaY.showEmptyView();
                }
            }
        }
    }

    @Subscribe
    public final void onBatchManageEvent(C10JJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIIJ();
    }

    @Subscribe
    public final void onAntiCrawlerEvent(C2263631Dc6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C2263821DcP.LIZIZ.LJIIJJI(event.LIZ)) {
            EventBusWrapper.cancelEventDelivery(event);
            InterfaceC2263211DbQ interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
            if (interfaceC2263211DbQ != null) {
                interfaceC2263211DbQ.tryRefreshList();
            }
        }
    }

    @Subscribe
    public final void onFollowStatusUpdate(FollowStatus followStatus) {
        C1DZN c1dznJq;
        C2261671DXm awemeAdapter;
        InterfaceC2263211DbQ interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
        if (interfaceC2263211DbQ != null && (c1dznJq = interfaceC2263211DbQ.jq()) != null && (awemeAdapter = c1dznJq.getAwemeAdapter()) != null) {
            awemeAdapter.LLLZIIL(followStatus);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAckSuccessfulEvent(C1078750e4M event) {
        C1DZN c1dznJq;
        Boolean boolIsMyProfile;
        InterfaceC2263211DbQ interfaceC2263211DbQ;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC2263211DbQ interfaceC2263211DbQ2 = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
        if (interfaceC2263211DbQ2 != null && (c1dznJq = interfaceC2263211DbQ2.jq()) != null && (boolIsMyProfile = c1dznJq.isMyProfile()) != null && boolIsMyProfile.booleanValue() && event.LIZ == 2 && (interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class)) != null) {
            interfaceC2263211DbQ.tryRefreshList();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onWeakPostRefreshEvent(C415090G9g event) {
        C1DZN c1dznJq;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC2263211DbQ interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
        if (interfaceC2263211DbQ == null || (c1dznJq = interfaceC2263211DbQ.jq()) == null || !Intrinsics.areEqual(c1dznJq.isMyProfile(), Boolean.TRUE)) {
            return;
        }
        C2261671DXm awemeAdapter = c1dznJq.getAwemeAdapter();
        if ((awemeAdapter instanceof C2261671DXm) && awemeAdapter != null) {
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            List<C407650Frs> list = event.LIZ;
            int iLLLZLL = awemeAdapter.LLLZLL();
            c2261691DXo.getClass();
            C2261691DXo.LJIIZILJ(awemeAdapter, list, iLLLZLL);
        }
    }

    public final boolean LJIIIZ(Aweme aweme) {
        InterfaceC2263211DbQ interfaceC2263211DbQ;
        C1DZN c1dznJq;
        C2261671DXm awemeAdapter;
        List<T> list;
        if (aweme != null && (interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class)) != null && (c1dznJq = interfaceC2263211DbQ.jq()) != null && (awemeAdapter = c1dznJq.getAwemeAdapter()) != null && (list = awemeAdapter.mItems) != 0) {
            for (T t2 : list) {
                if (t2 != null && TextUtils.equals(aweme.getAid(), t2.getAid())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onDetailSwipeBackEvent(C880910YaM event) {
        InterfaceC2263211DbQ interfaceC2263211DbQ;
        C1DZN c1dznJq;
        RecyclerView recyclerViewLJIJI;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        boolean zBooleanValue = false;
        if (interfaceC2262671DaY == null || interfaceC2262671DaY.LJJJ() != event.LIZIZ || (interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class)) == null || (c1dznJq = interfaceC2263211DbQ.jq()) == null || (recyclerViewLJIJI = c1dznJq.LJIJI()) == null || (fragment = this.b) == null) {
            return;
        }
        C19452410wp c19452410wp = C19452410wp.LIZ;
        Boolean boolIsMyProfile = c1dznJq.isMyProfile();
        if (boolIsMyProfile != null) {
            zBooleanValue = boolIsMyProfile.booleanValue();
        }
        ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(c1dznJq, 386);
        c19452410wp.getClass();
        C19452410wp.LIZ(event, fragment, recyclerViewLJIJI, zBooleanValue, aLambdaS932S0100000_48);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFriendStatusChangeEvent(FriendStatusChangeEvent event) {
        C1DZN c1dznJq;
        C2261671DXm awemeAdapter;
        String authorUid;
        Aweme aweme;
        User author;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC2263211DbQ interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
        if (interfaceC2263211DbQ != null && (c1dznJq = interfaceC2263211DbQ.jq()) != null && (awemeAdapter = c1dznJq.getAwemeAdapter()) != null && awemeAdapter.mItems != null) {
            List<T> list = awemeAdapter.mItems;
            int iLIZ = event.LIZ();
            String strLIZIZ = event.LIZIZ();
            Intrinsics.checkNotNull(list);
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Aweme aweme2 = (Aweme) list.get(i);
                if (aweme2 != null) {
                    authorUid = aweme2.getAuthorUid();
                } else {
                    authorUid = null;
                }
                if (TextUtils.equals(authorUid, strLIZIZ) && (aweme = (Aweme) list.get(i)) != null && (author = aweme.getAuthor()) != null) {
                    author.newFriendType = iLIZ;
                }
            }
            awemeAdapter.setData(list);
        }
    }

    @Subscribe
    public final void onPrivateModelEvent(C1672530tW4 privateModelEvent) {
        C1DZN c1dznJq;
        Collection collection;
        Intrinsics.checkNotNullParameter(privateModelEvent, "privateModelEvent");
        InterfaceC2263211DbQ interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
        if (interfaceC2263211DbQ != null && (c1dznJq = interfaceC2263211DbQ.jq()) != null) {
            Boolean boolIsMyProfile = c1dznJq.isMyProfile();
            if (boolIsMyProfile != null) {
                boolIsMyProfile.booleanValue();
            }
            C2261671DXm awemeAdapter = c1dznJq.getAwemeAdapter();
            if (awemeAdapter != null && privateModelEvent.LIZIZ != null && (collection = awemeAdapter.mItems) != null) {
                Intrinsics.checkNotNull(collection);
                int size = collection.size();
                for (int i = 0; i < size; i++) {
                    List<T> list = awemeAdapter.mItems;
                    Intrinsics.checkNotNull(list);
                    Aweme aweme = (Aweme) list.get(i);
                    if (aweme.getAid() != null && Intrinsics.areEqual(aweme.getAid(), privateModelEvent.LIZIZ.getAid())) {
                        aweme.setStatus(privateModelEvent.LIZIZ.getStatus());
                        awemeAdapter.notifyItemChanged(i);
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onUpdateWhoCanSeeMyLikeListModeEvent(X.C0W2J r4) {
        /*
            r3 = this;
            java.lang.Class<X.1DbQ> r0 = X.InterfaceC2263211DbQ.class
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = r3.LIZJ(r0)
            X.1DbQ r0 = (X.InterfaceC2263211DbQ) r0
            r2 = 0
            if (r0 == 0) goto L40
            X.1DZN r1 = r0.jq()
            if (r1 == 0) goto L40
            java.lang.Boolean r0 = r1.isMyProfile()
            if (r0 == 0) goto L49
            boolean r0 = r0.booleanValue()
        L1b:
            X.1DXm r1 = r1.getAwemeAdapter()
        L1f:
            if (r0 == 0) goto L40
            java.lang.Class<X.0Lty> r0 = X.InterfaceC561830Lty.class
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = r3.LIZJ(r0)
            X.0Lty r0 = (X.InterfaceC561830Lty) r0
            if (r0 == 0) goto L2f
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r2 = r0.getStatusView()
        L2f:
            if (r1 == 0) goto L41
            int r0 = r1.getItemCount()
            if (r0 == 0) goto L41
            if (r2 == 0) goto L41
            r0 = 4
            r2.setVisibility(r0)
            r2.reset()
        L40:
            return
        L41:
            X.1DaY r0 = r3.d
            if (r0 == 0) goto L40
            r0.showEmptyView()
            return
        L49:
            r0 = 0
            if (r1 != 0) goto L1b
            r1 = r2
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab3.component.FavTabEventBusComponent.onUpdateWhoCanSeeMyLikeListModeEvent(X.0W2J):void");
    }

    @Subscribe(sticky = true)
    public final void onVideoEvent(C21629419e5 event) {
        C1DZN c1dznJq;
        boolean zBooleanValue;
        Boolean boolValueOf;
        C1DZN c1dznJq2;
        C2261671DXm awemeAdapter;
        List<T> list;
        String aid;
        InterfaceC2263211DbQ interfaceC2263211DbQ;
        C1DZN c1dznJq3;
        C2261671DXm awemeAdapter2;
        int iLJJJ;
        Collection collection;
        List<T> list2;
        InterfaceC2262671DaY interfaceC2262671DaY;
        final String str;
        final String str2;
        InterfaceC2263211DbQ interfaceC2263211DbQ2;
        C1DZN c1dznJq4;
        C2261671DXm awemeAdapter3;
        final int iLJIJ;
        final RecyclerView recyclerViewLJIJI;
        C1DXR c1dxr;
        SmartImageView smartImageView;
        boolean zBooleanValue2;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i != 13 && (i == 74 || i != 75)) {
            return;
        }
        String aid2 = null;
        boolean z = true;
        int i2 = -1;
        int i3 = 0;
        if (i != 13) {
            if (i == 75) {
                C19452410wp.LIZ.getClass();
                if (!C19452410wp.LIZIZ() && (interfaceC2262671DaY = this.d) != null && interfaceC2262671DaY.LJJJ() == event.LJI) {
                    Object obj = event.LIZIZ;
                    if ((obj instanceof String) && (str = (String) obj) != null && (str2 = event.LJJIIZI) != null && (interfaceC2263211DbQ2 = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class)) != null && (c1dznJq4 = interfaceC2263211DbQ2.jq()) != null && (awemeAdapter3 = c1dznJq4.getAwemeAdapter()) != null && (iLJIJ = awemeAdapter3.LJIJ(str)) >= 0 && (recyclerViewLJIJI = c1dznJq4.LJIJI()) != null && !Intrinsics.areEqual(str2, this.g)) {
                        this.g = str2;
                        if (recyclerViewLJIJI.getLayoutManager() instanceof C0M4D) {
                            C2261691DXo.LIZ.getClass();
                            if (C2261691DXo.LJIILLIIL(recyclerViewLJIJI, iLJIJ)) {
                                Boolean boolIsMyProfile = c1dznJq4.isMyProfile();
                                if (boolIsMyProfile != null) {
                                    zBooleanValue2 = boolIsMyProfile.booleanValue();
                                } else {
                                    zBooleanValue2 = false;
                                }
                                EventBusWrapper.post(new C10QY(zBooleanValue2));
                                C0M4D c0m4d = (C0M4D) recyclerViewLJIJI.getLayoutManager();
                                if (c0m4d != null) {
                                    c0m4d.scrollToPositionWithOffset(iLJIJ, 0);
                                }
                            }
                        }
                        if (ViewCompat.isLaidOut(recyclerViewLJIJI) && !recyclerViewLJIJI.isLayoutRequested()) {
                            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerViewLJIJI.findViewHolderForAdapterPosition(iLJIJ);
                            if ((viewHolderFindViewHolderForAdapterPosition instanceof ProfileAwemeHolder) && (c1dxr = (C1DXR) ((AbstractC1040360d4R) viewHolderFindViewHolderForAdapterPosition).h2(C1DXR.class)) != null && (smartImageView = c1dxr.LJIIIIZZ) != null) {
                                SlidesStaggerScaleAnimStore.LJII(str2, str, smartImageView, false, true, null);
                                return;
                            }
                            return;
                        }
                        recyclerViewLJIJI.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.10wt
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                                C1DXR c1dxr2;
                                SmartImageView smartImageView2;
                                view.removeOnLayoutChangeListener(this);
                                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = recyclerViewLJIJI.findViewHolderForAdapterPosition(iLJIJ);
                                if ((viewHolderFindViewHolderForAdapterPosition2 instanceof ProfileAwemeHolder) && (c1dxr2 = (C1DXR) ((AbstractC1040360d4R) viewHolderFindViewHolderForAdapterPosition2).h2(C1DXR.class)) != null && (smartImageView2 = c1dxr2.LJIIIIZZ) != null) {
                                    LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                                    SlidesStaggerScaleAnimStore.LJII(str2, str, smartImageView2, false, true, null);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC2263211DbQ interfaceC2263211DbQ3 = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
        if (interfaceC2263211DbQ3 != null && (c1dznJq = interfaceC2263211DbQ3.jq()) != null) {
            Boolean boolIsMyProfile2 = c1dznJq.isMyProfile();
            if (boolIsMyProfile2 != null) {
                zBooleanValue = boolIsMyProfile2.booleanValue();
            } else {
                zBooleanValue = false;
                if (c1dznJq == null) {
                    return;
                }
            }
            C2261671DXm awemeAdapter4 = c1dznJq.getAwemeAdapter();
            if (awemeAdapter4 != null) {
                if (ProfileCoverDiggTintExp.LIZ()) {
                    Object obj2 = event.LIZIZ;
                    if ((obj2 instanceof String) && obj2 != null && (collection = awemeAdapter4.mItems) != null) {
                        Iterator it = collection.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (Intrinsics.areEqual(((Aweme) next).getAid(), obj2)) {
                                if (next != null && (list2 = awemeAdapter4.mItems) != 0) {
                                    awemeAdapter4.notifyItemChanged(list2.indexOf(next) + awemeAdapter4.LLLZLL());
                                }
                            }
                        }
                    }
                }
                if (!zBooleanValue) {
                    return;
                }
                Object obj3 = event.LIZIZ;
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                String str3 = (String) obj3;
                Aweme awemeById = AwemeService.LJIJI().getAwemeById(str3);
                if (awemeById == null) {
                    IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                    InterfaceC2262671DaY interfaceC2262671DaY2 = this.d;
                    if (interfaceC2262671DaY2 != null) {
                        iLJJJ = interfaceC2262671DaY2.LJJJ();
                    } else {
                        iLJJJ = 2;
                    }
                    awemeById = iAwemeServiceLJIJI.LJIIIIZZ(iLJJJ, str3);
                }
                if (C21629519e6.LJIJI(awemeById)) {
                    return;
                }
                if (C1695870u7i.LIZ(awemeById)) {
                    InterfaceC2263211DbQ interfaceC2263211DbQ4 = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
                    if (interfaceC2263211DbQ4 != null) {
                        interfaceC2263211DbQ4.tryRefreshList();
                        return;
                    }
                    return;
                }
                if (awemeById != null) {
                    if (!awemeById.isLike()) {
                        boolean zAdd = ((HashSet) this.e).add(str3);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onVideoEvent, add aid ");
                        sb.append(str3);
                        sb.append(" into mUndiggAidSet, result is ");
                        sb.append(zAdd);
                        C1DZ7.LIZ(StringBuilderCache.release(sb));
                    } else {
                        ((HashSet) this.e).remove(str3);
                    }
                    if (awemeById.isForwardAweme() && awemeById.getForwardItem() != null) {
                        Aweme forwardItem = awemeById.getForwardItem();
                        Intrinsics.checkNotNull(forwardItem);
                        forwardItem.setUserDigg(awemeById.getUserDigg());
                        awemeById = forwardItem;
                    }
                    if (awemeById.getUserDigg() != 0) {
                        if (!LJIIIZ(awemeById) && (interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class)) != null && (c1dznJq3 = interfaceC2263211DbQ.jq()) != null && (awemeAdapter2 = c1dznJq3.getAwemeAdapter()) != null) {
                            Collection collection2 = awemeAdapter2.mItems;
                            if (collection2 == null || collection2.isEmpty()) {
                                InterfaceC561830Lty interfaceC561830Lty = (InterfaceC561830Lty) LIZJ(InterfaceC561830Lty.class);
                                if (interfaceC561830Lty != null) {
                                    interfaceC561830Lty.SS0();
                                }
                                awemeAdapter2.setData(new ArrayList());
                            }
                            List<T> list3 = awemeAdapter2.mItems;
                            if (list3 != 0) {
                                list3.add(0, awemeById);
                            }
                            InterfaceC2263211DbQ interfaceC2263211DbQ5 = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
                            if (interfaceC2263211DbQ5 != null) {
                                interfaceC2263211DbQ5.onItemInserted(awemeAdapter2.mItems, 0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                Fragment fragment = this.b;
                if (fragment != null) {
                    boolValueOf = Boolean.valueOf(fragment.isResumed());
                } else {
                    boolValueOf = null;
                }
                if (C098S.LIZIZ(boolValueOf) && LJIIIZ(awemeById)) {
                    InterfaceC2263211DbQ interfaceC2263211DbQ6 = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
                    if (interfaceC2263211DbQ6 != null && (c1dznJq2 = interfaceC2263211DbQ6.jq()) != null && (awemeAdapter = c1dznJq2.getAwemeAdapter()) != null && (list = awemeAdapter.mItems) != 0) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            String aid3 = ((Aweme) it2.next()).getAid();
                            if (awemeById != null) {
                                aid = awemeById.getAid();
                            } else {
                                aid = null;
                            }
                            if (Intrinsics.areEqual(aid3, aid)) {
                                i2 = i3;
                                break;
                            }
                            i3++;
                        }
                        List<T> list4 = awemeAdapter.mItems;
                        if (list4 != 0) {
                            list4.remove(awemeById);
                        }
                        InterfaceC2263211DbQ interfaceC2263211DbQ7 = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
                        if (interfaceC2263211DbQ7 != null) {
                            interfaceC2263211DbQ7.onItemDeleted(i2);
                        }
                    } else {
                        z = false;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handle cancel digg in favorite list for aid ");
                    if (awemeById != null) {
                        aid2 = awemeById.getAid();
                    }
                    sb2.append(aid2);
                    sb2.append(", result is ");
                    sb2.append(z);
                    C1DZ7.LIZ(StringBuilderCache.release(sb2));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0163  */
    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run(int r8, com.ss.android.ugc.aweme.profile.tab.TabPageState r9, android.os.Bundle r10, X.C039G r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab3.component.FavTabEventBusComponent.run(int, com.ss.android.ugc.aweme.profile.tab.TabPageState, android.os.Bundle, X.039G, boolean):void");
    }
}
