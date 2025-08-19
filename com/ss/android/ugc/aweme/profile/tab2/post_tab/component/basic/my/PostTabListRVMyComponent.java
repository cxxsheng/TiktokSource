package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.my;

import X.C098S;
import X.C1406380man;
import X.C19287610Rb;
import X.C19292310Sw;
import X.C19305510Xy;
import X.C19451010wb;
import X.C19512111Fk;
import X.C1D09;
import X.C1DZD;
import X.C21629419e5;
import X.C21629519e6;
import X.C2262381Da5;
import X.C2262741Daf;
import X.InterfaceC19288210Rh;
import X.InterfaceC19509511Ek;
import X.InterfaceC2248511Cso;
import X.InterfaceC2262811Dam;
import X.InterfaceC2262851Daq;
import X.InterfaceC2263351Dbe;
import X.InterfaceC2263461Dbp;
import X.InterfaceC2263481Dbr;
import X.InterfaceC2263551Dby;
import android.text.TextUtils;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Objects;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.event.MomentPostType;
import com.ss.android.ugc.aweme.experiment.ProfileFixVisitMyselfLoadMoreRefresh;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import com.ss.android.ugc.aweme.profile.PostSerialType;
import com.ss.android.ugc.aweme.profile.model.ProfileStoryStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab.presenter.RecyclerViewPresenter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes44.dex */
public final class PostTabListRVMyComponent extends PostTabListRVComponent {
    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabListRVMyComponent";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent
    public final void initAdapter() {
        super.initAdapter();
        ProfileViewModel profileViewModelLJIIZILJ = LJIIZILJ();
        if (profileViewModelLJIIZILJ != null) {
            profileViewModelLJIIZILJ.ml1();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent
    public final void initData() {
        super.initData();
        PandaLog.LIZLLL("PostTabFragment2TAG", "initData() preloadViewHolder");
        InterfaceC2263351Dbe interfaceC2263351Dbe = (InterfaceC2263351Dbe) LIZJ(InterfaceC2263351Dbe.class);
        if (interfaceC2263351Dbe != null) {
            interfaceC2263351Dbe.yK();
        }
        InterfaceC2263551Dby interfaceC2263551Dby = (InterfaceC2263551Dby) LIZJ(InterfaceC2263551Dby.class);
        if (interfaceC2263551Dby != null) {
            interfaceC2263551Dby.initData();
        }
        InterfaceC2263481Dbr interfaceC2263481Dbr = (InterfaceC2263481Dbr) LIZJ(InterfaceC2263481Dbr.class);
        if (interfaceC2263481Dbr != null) {
            interfaceC2263481Dbr.Fw();
        }
        InterfaceC2263461Dbp interfaceC2263461Dbp = (InterfaceC2263461Dbp) LIZJ(InterfaceC2263461Dbp.class);
        if (interfaceC2263461Dbp != null) {
            interfaceC2263461Dbp.initData();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent, X.InterfaceC2262521DaJ
    public final void showEmptyView() {
        InterfaceC19509511Ek interfaceC19509511Ek;
        super.showEmptyView();
        if (LJIJJLI() && this.f11874m != null && (interfaceC19509511Ek = (InterfaceC19509511Ek) LIZJ(InterfaceC19509511Ek.class)) != null) {
            interfaceC19509511Ek.n50(this.k, LJIIZILJ(), this.b);
            interfaceC19509511Ek.q10(this.k, this.b);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent, X.InterfaceC2263231DbS, X.InterfaceC2262521DaJ
    public final void t1() {
        super.t1();
        InterfaceC19509511Ek interfaceC19509511Ek = (InterfaceC19509511Ek) LIZJ(InterfaceC19509511Ek.class);
        if (interfaceC19509511Ek == null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "swap");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("post_draft_ability_is_null", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.my.PostTabListRVMyComponent", "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.my.PostTabListRVMyComponent", "swapAdapter", "()V", "0");
        }
        C19305510Xy.LIZ("PostTabMyFragment <swapAdapter>");
        if (interfaceC19509511Ek != null) {
            interfaceC19509511Ek.N21(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent, X.InterfaceC2262521DaJ
    public final void Ax0() {
        super.Ax0();
        if (this.k == null || LJIIZILJ() == null || this.k == null) {
            return;
        }
        InterfaceC19509511Ek interfaceC19509511Ek = (InterfaceC19509511Ek) LIZJ(InterfaceC19509511Ek.class);
        if (interfaceC19509511Ek != null) {
            interfaceC19509511Ek.n50(this.k, LJIIZILJ(), this.b);
            interfaceC19509511Ek.q10(this.k, this.b);
        }
        PostAwemeAdapter postAwemeAdapter = this.k;
        if (postAwemeAdapter != null && !Objects.equal(postAwemeAdapter.C1, null)) {
            postAwemeAdapter.y2 = true;
            postAwemeAdapter.C1 = null;
            postAwemeAdapter.setShowFooter(true);
            postAwemeAdapter.LLZZZZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006b  */
    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent, X.InterfaceC2262521DaJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showLoadEmpty() {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.my.PostTabListRVMyComponent.showLoadEmpty():void");
    }

    @Subscribe(sticky = true)
    public final void onMomentPostEvent(C1406380man event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ == MomentPostType.PUBLISH) {
            onVideoEvent(new C21629419e5(15, event.LIZ));
        } else {
            onVideoEvent(new C21629419e5(2, event.LIZ.getAid()));
        }
        EventBus.getDefault().removeStickyEvent(event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent
    public final void LJJIII(final List<Aweme> list) {
        int i;
        final int iLLLZL;
        final List list2;
        C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
        if (c2262381Da5LJIIJ != null) {
            i = c2262381Da5LJIIJ.LJJIIJ;
        } else {
            i = 0;
        }
        if (!((Boolean) ProfileFixVisitMyselfLoadMoreRefresh.LIZ.getValue()).booleanValue() ? i <= 1 : !(i > 1 || !Intrinsics.areEqual(C19287610Rb.LIZLLL(this.b), Boolean.TRUE))) {
            PostAwemeAdapter postAwemeAdapter = this.k;
            if (postAwemeAdapter != null) {
                iLLLZL = postAwemeAdapter.LLLZL();
            } else {
                iLLLZL = 0;
            }
            PostAwemeAdapter postAwemeAdapter2 = this.k;
            if (postAwemeAdapter2 != null) {
                list2 = postAwemeAdapter2.mItems;
            } else {
                list2 = null;
            }
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list2, list, iLLLZL) { // from class: X.0G73
                public final List<Aweme> a;
                public final List<Aweme> b;
                public final int c;

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getNewListSize() {
                    int size;
                    List<Aweme> list3 = this.b;
                    if (list3 != null) {
                        size = list3.size();
                    } else {
                        size = 0;
                    }
                    return size + this.c;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    int size;
                    List<Aweme> list3 = this.a;
                    if (list3 != null) {
                        size = list3.size();
                    } else {
                        size = 0;
                    }
                    return size + this.c;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int i2, int i3) {
                    return LIZ(i2, i3);
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int i2, int i3) {
                    return LIZ(i2, i3);
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final Object getChangePayload(int i2, int i3) {
                    return super.getChangePayload(i2, i3);
                }

                public final boolean LIZ(int i2, int i3) {
                    Aweme aweme;
                    Aweme aweme2;
                    String aid;
                    String aid2;
                    String aid3;
                    Aweme aweme3;
                    Aweme aweme4;
                    String aid4;
                    String aid5;
                    String aid6;
                    int i4 = this.c;
                    String aid7 = null;
                    if (i4 > 0) {
                        if (i2 >= i4 && i3 >= i4) {
                            List<Aweme> list3 = this.a;
                            if (list3 != null) {
                                aweme3 = list3.get(i2 - i4);
                            } else {
                                aweme3 = null;
                            }
                            List<Aweme> list4 = this.b;
                            if (list4 != null) {
                                aweme4 = list4.get(i3 - this.c);
                            } else {
                                aweme4 = null;
                            }
                            if (aweme3 != null) {
                                aid4 = aweme3.getAid();
                            } else {
                                aid4 = null;
                            }
                            if (!TextUtils.isEmpty(aid4)) {
                                if (aweme4 != null) {
                                    aid5 = aweme4.getAid();
                                } else {
                                    aid5 = null;
                                }
                                if (!TextUtils.isEmpty(aid5)) {
                                    if (aweme3 != null) {
                                        aid6 = aweme3.getAid();
                                    } else {
                                        aid6 = null;
                                    }
                                    if (aweme4 != null) {
                                        aid7 = aweme4.getAid();
                                    }
                                    if (Intrinsics.areEqual(aid6, aid7)) {
                                        if (aweme4 == null || aweme4.postUnreadNoticeInfo == null) {
                                            if (aweme3 == null || aweme3.creatorDiagnose == null) {
                                                if (aweme4 == null || aweme4.creatorDiagnose == null) {
                                                    return true;
                                                }
                                                return false;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        if (i2 < i4 && i3 < i4) {
                            return true;
                        }
                        return false;
                    }
                    List<Aweme> list5 = this.a;
                    if (list5 != null) {
                        aweme = list5.get(i2);
                    } else {
                        aweme = null;
                    }
                    List<Aweme> list6 = this.b;
                    if (list6 != null) {
                        aweme2 = list6.get(i3);
                    } else {
                        aweme2 = null;
                    }
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (!TextUtils.isEmpty(aid)) {
                        if (aweme2 != null) {
                            aid2 = aweme2.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (!TextUtils.isEmpty(aid2)) {
                            if (aweme != null) {
                                aid3 = aweme.getAid();
                            } else {
                                aid3 = null;
                            }
                            if (aweme2 != null) {
                                aid7 = aweme2.getAid();
                            }
                            if (Intrinsics.areEqual(aid3, aid7)) {
                                if (aweme2 == null || aweme2.postUnreadNoticeInfo == null) {
                                    if (aweme == null || aweme.creatorDiagnose == null) {
                                        if (aweme2 == null || aweme2.creatorDiagnose == null) {
                                            return true;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.a = list2;
                    this.b = list;
                    this.c = iLLLZL;
                }
            });
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            PostAwemeAdapter postAwemeAdapter3 = this.k;
            if (postAwemeAdapter3 != null) {
                diffResultCalculateDiff.dispatchUpdatesTo(postAwemeAdapter3);
            }
            PostAwemeAdapter postAwemeAdapter4 = this.k;
            if (postAwemeAdapter4 != null) {
                postAwemeAdapter4.mItems = list;
            }
            InterfaceC2262851Daq interfaceC2262851DaqLJJ = LJJ();
            if (interfaceC2262851DaqLJJ != null) {
                interfaceC2262851DaqLJJ.mo0(false);
                return;
            }
            return;
        }
        PostAwemeAdapter postAwemeAdapter5 = this.k;
        if (postAwemeAdapter5 == null) {
            return;
        }
        postAwemeAdapter5.setData(list);
    }

    @Subscribe
    public final void onUpdatePostTabEvent(C19451010wb event) {
        boolean z;
        Collection collection;
        Intrinsics.checkNotNullParameter(event, "event");
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        if (c19512111Fk.getPostCacheSerialType().isStaggerLayoutSupported()) {
            boolean z2 = true;
            if (event.LIZ == 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUpdatePostTabEvent() tryRefreshList, fragment: ");
                sb.append(this);
                PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
                RecyclerViewPresenter recyclerViewPresenter = this.j;
                recyclerViewPresenter.getClass();
                if (c19512111Fk.getPostCacheSerialType() == PostSerialType.STAGGER_LAYOUT) {
                    z = true;
                } else {
                    z = false;
                }
                if (recyclerViewPresenter.LJIIJ == PostLayoutType.single) {
                    recyclerViewPresenter.LJIIJJI();
                } else if (z) {
                    if (!recyclerViewPresenter.LIZLLL()) {
                        recyclerViewPresenter.LJIIL(0);
                    }
                } else if (recyclerViewPresenter.LIZLLL()) {
                    recyclerViewPresenter.LJIIIIZZ();
                }
                PostAwemeAdapter postAwemeAdapterLJI = recyclerViewPresenter.LJI();
                if (postAwemeAdapterLJI != null && (collection = postAwemeAdapterLJI.mItems) != null && !collection.isEmpty()) {
                    z2 = false;
                }
                recyclerViewPresenter.LJIILIIL(z2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent, X.InterfaceC2262521DaJ
    public final void xK0(List<? extends Aweme> list) {
        Aweme aweme;
        String aid;
        C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
        if (c2262381Da5LJIIJ != null && (aweme = c2262381Da5LJIIJ.LJJII) != null && aweme.getVideo() != null) {
            Intrinsics.checkNotNull(list);
            for (Aweme aweme2 : list) {
                if (aweme2 != null && aweme2.getAid() != null) {
                    String aid2 = aweme2.getAid();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid2, aid) && aweme2.getVideo() != null) {
                        Video video = aweme2.getVideo();
                        if (video != null) {
                            Intrinsics.checkNotNull(aweme);
                            Video video2 = aweme.getVideo();
                            Intrinsics.checkNotNull(video2);
                            video.setCover(video2.getCover());
                        }
                        Video video3 = aweme2.getVideo();
                        if (video3 != null) {
                            Intrinsics.checkNotNull(aweme);
                            Video video4 = aweme.getVideo();
                            Intrinsics.checkNotNull(video4);
                            video3.setOptimizedCover(video4.getOptimizedCover());
                        }
                        Video video5 = aweme2.getVideo();
                        if (video5 != null) {
                            Intrinsics.checkNotNull(aweme);
                            Video video6 = aweme.getVideo();
                            Intrinsics.checkNotNull(video6);
                            video5.setDynamicCover(video6.getDynamicCover());
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent
    public final void LJJIIZI(C21629419e5 c21629419e5) {
        C2262381Da5 c2262381Da5LJIIJ;
        int i;
        Boolean boolValueOf;
        Aweme aweme;
        Aweme aweme2;
        List<Aweme> items;
        if (c21629419e5 != null) {
            int i2 = c21629419e5.LIZ;
            String str = null;
            User user = null;
            String str2 = null;
            if (i2 != 2) {
                if (i2 != 15) {
                    if (i2 == 58 && (c21629419e5.LIZIZ instanceof Aweme) && LJIJJLI()) {
                        C2262741Daf c2262741DafLJJIFFI = LJJIFFI();
                        if (c2262741DafLJJIFFI != null) {
                            user = c2262741DafLJJIFFI.LIZ;
                        }
                        Intrinsics.checkNotNull(user);
                        ProfileStoryStruct profileStoryStruct = user.getProfileStoryStruct();
                        if (profileStoryStruct == null) {
                            profileStoryStruct = new ProfileStoryStruct();
                        }
                        profileStoryStruct.setTimeToLiveStoryStatus(0);
                        user.setProfileStoryStruct(profileStoryStruct);
                        if (user.getPrivateAwemeCount() == 0) {
                            user.setPrivateAwemeCount(1);
                        }
                        if (AccountProxyService.userService().getCurUser().getPrivateAwemeCount() == 0) {
                            AccountProxyService.userService().getCurUser().setPrivateAwemeCount(1);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setUser(), myProfile: ");
                        sb.append(LJIJJLI());
                        sb.append(", hashCode: ");
                        sb.append(hashCode());
                        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
                        C2262741Daf c2262741DafLJJIFFI2 = LJJIFFI();
                        if (c2262741DafLJJIFFI2 != null) {
                            c2262741DafLJJIFFI2.LIZ = user;
                        }
                        C2262741Daf c2262741DafLJJIFFI3 = LJJIFFI();
                        if (c2262741DafLJJIFFI3 != null) {
                            c2262741DafLJJIFFI3.LIZIZ = user.getUid();
                        }
                        C2262741Daf c2262741DafLJJIFFI4 = LJJIFFI();
                        if (c2262741DafLJJIFFI4 != null) {
                            c2262741DafLJJIFFI4.LIZJ = user.getSecUid();
                        }
                        C1DZD c1dzdPy = py();
                        if (c1dzdPy != null) {
                            String strLIZJ = C19292310Sw.LIZJ(LJJJ(), user);
                            Intrinsics.checkNotNullExpressionValue(strLIZJ, "getTabNameUtils(...)");
                            c1dzdPy.setTabName(strLIZJ);
                        }
                        LJJIIJZLJL();
                        return;
                    }
                    return;
                }
                if (!LJIJJLI() || this.k == null) {
                    return;
                }
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                Object obj = c21629419e5.LIZIZ;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                Aweme awemeLLIIIZ = iAwemeServiceLJIJI.LLIIIZ((Aweme) obj);
                if (awemeLLIIIZ == null || PrivacyPermissionService.LIZIZ.LIZ(awemeLLIIIZ) || C1D09.LIZIZ.LIZ().LJIIIIZZ(awemeLLIIIZ) || c21629419e5.LJIIJJI) {
                    return;
                }
                if (C21629519e6.LJIJI(awemeLLIIIZ)) {
                    C2262381Da5 c2262381Da5LJIIJ2 = LJIIJ();
                    if (c2262381Da5LJIIJ2 != null) {
                        c2262381Da5LJIIJ2.LJJIII = true;
                        return;
                    }
                    return;
                }
                if (awemeLLIIIZ.getStoryGroup() != null) {
                    Aweme awemeM838clone = awemeLLIIIZ.m838clone();
                    Intrinsics.checkNotNullExpressionValue(awemeM838clone, "clone(...)");
                    awemeM838clone.setStoryGroup(null);
                    awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(awemeM838clone);
                    Intrinsics.checkNotNull(awemeLLIIIZ);
                }
                C2262381Da5 c2262381Da5LJIIJ3 = LJIIJ();
                if (c2262381Da5LJIIJ3 != null) {
                    c2262381Da5LJIIJ3.LJJIFFI = c21629419e5;
                }
                C2262381Da5 c2262381Da5LJIIJ4 = LJIIJ();
                if (c2262381Da5LJIIJ4 != null) {
                    c2262381Da5LJIIJ4.LJJII = awemeLLIIIZ;
                }
                C2262381Da5 c2262381Da5LJIIJ5 = LJIIJ();
                if (c2262381Da5LJIIJ5 != null) {
                    c2262381Da5LJIIJ5.LJJI = true;
                }
                EventBus.getDefault().removeStickyEvent(c21629419e5);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateAwemeList() fragment: , myProfile: ");
                sb2.append(LJIJJLI());
                sb2.append(", hashCode: ");
                sb2.append(hashCode());
                PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb2));
                AbsPostAwemeModel absPostAwemeModelOT = oT();
                if (absPostAwemeModelOT != null && absPostAwemeModelOT.getItems() != null && (items = absPostAwemeModelOT.getItems()) != null) {
                    i = 0;
                    for (Aweme aweme3 : items) {
                        if (!aweme3.isTop() && !C21629519e6.LJIILLIIL(aweme3)) {
                            break;
                        } else {
                            i++;
                        }
                    }
                } else {
                    i = 0;
                }
                C2262381Da5 c2262381Da5LJIIJ6 = LJIIJ();
                if (c2262381Da5LJIIJ6 == null || c2262381Da5LJIIJ6.LJJII == null) {
                    return;
                }
                InterfaceC2262811Dam interfaceC2262811DamQK0 = QK0();
                if (interfaceC2262811DamQK0 != null) {
                    C2262381Da5 c2262381Da5LJIIJ7 = LJIIJ();
                    if (c2262381Da5LJIIJ7 != null) {
                        aweme2 = c2262381Da5LJIIJ7.LJJII;
                    } else {
                        aweme2 = null;
                    }
                    boolValueOf = Boolean.valueOf(interfaceC2262811DamQK0.j4(i, aweme2));
                } else {
                    boolValueOf = null;
                }
                if (!C098S.LIZIZ(boolValueOf)) {
                    return;
                }
                if (absPostAwemeModelOT != null) {
                    C2262381Da5 c2262381Da5LJIIJ8 = LJIIJ();
                    if (c2262381Da5LJIIJ8 != null) {
                        aweme = c2262381Da5LJIIJ8.LJJII;
                    } else {
                        aweme = null;
                    }
                    C2262741Daf c2262741DafLJJIFFI5 = LJJIFFI();
                    if (c2262741DafLJJIFFI5 != null) {
                        str2 = c2262741DafLJJIFFI5.LIZIZ;
                    }
                    absPostAwemeModelOT.LJIIJJI(aweme, str2);
                }
                InterfaceC2248511Cso interfaceC2248511Cso = (InterfaceC2248511Cso) LIZJ(InterfaceC2248511Cso.class);
                if (interfaceC2248511Cso != null) {
                    interfaceC2248511Cso.S11(false, true);
                }
                LJJII();
                InterfaceC19288210Rh interfaceC19288210RhIZ0 = iZ0();
                if (interfaceC19288210RhIZ0 == null) {
                    return;
                }
                interfaceC19288210RhIZ0.LJ(LJJJ(), 0, false);
                return;
            }
            if (!LJIJJLI()) {
                return;
            }
            Object obj2 = c21629419e5.LIZIZ;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            String str3 = (String) obj2;
            if (!isViewValid() || TextUtils.isEmpty(str3)) {
                return;
            }
            Aweme awemeLJIIJJI = C21629519e6.LJIIJJI(str3);
            if ((C21629519e6.LJJLIIIJLJLI(awemeLJIIJJI) || C21629519e6.LJIJI(awemeLJIIJJI)) && (c2262381Da5LJIIJ = LJIIJ()) != null) {
                c2262381Da5LJIIJ.LJJIII = true;
            }
            AbsPostAwemeModel absPostAwemeModelOT2 = oT();
            if (absPostAwemeModelOT2 == null) {
                return;
            }
            C2262741Daf c2262741DafLJJIFFI6 = LJJIFFI();
            if (c2262741DafLJJIFFI6 != null) {
                str = c2262741DafLJJIFFI6.LIZIZ;
            }
            absPostAwemeModelOT2.LJIILL(awemeLJIIJJI, str);
            absPostAwemeModelOT2.LJIJJ(awemeLJIIJJI, c21629419e5.LJIILJJIL, c21629419e5.LJIILIIL);
        }
    }
}
