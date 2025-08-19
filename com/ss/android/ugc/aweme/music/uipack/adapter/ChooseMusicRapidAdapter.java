package com.ss.android.ugc.aweme.music.uipack.adapter;

import X.AbstractC1344790kzS;
import X.AbstractC2258921DMx;
import X.AnonymousClass0573;
import X.C05R1;
import X.C05R5;
import X.C05WP;
import X.C05WQ;
import X.C0B8P;
import X.C0B8Q;
import X.C0B8S;
import X.C0ZGB;
import X.C1242504mq;
import X.C1242604mr;
import X.C1255404ov;
import X.C1344860kzZ;
import X.C1AI9;
import X.C1DMO;
import X.C1DMQ;
import X.C1DMR;
import X.C1DMS;
import X.C1DO0;
import X.C1DOC;
import X.C1DOD;
import X.C1DOE;
import X.C1DOF;
import X.C1DOG;
import X.C1DOL;
import X.C1DOO;
import X.C1DOR;
import X.C1DOU;
import X.C1DOV;
import X.C1DOX;
import X.C1DP7;
import X.C1DPD;
import X.C1DPE;
import X.C1DQS;
import X.C2251901CyH;
import X.C2258811DMm;
import X.C2259071DNm;
import X.C2259181DNx;
import X.C2259191DNy;
import X.C2259201DNz;
import X.C2259241DOd;
import X.C2259261DOf;
import X.C2259331DOm;
import X.C2259371DOq;
import X.C287520B8p;
import X.C288120BAx;
import X.C288840BDr;
import X.C532600Knv;
import X.C962360b2d;
import X.InterfaceC1235104le;
import X.InterfaceC1235204lf;
import X.InterfaceC1255504ow;
import X.InterfaceC1255704oy;
import X.InterfaceC1333590khO;
import X.InterfaceC1344760kzP;
import X.InterfaceC2258831DMo;
import X.InterfaceC2259281DOh;
import X.InterfaceC2259321DOl;
import X.InterfaceC2259411DOu;
import X.InterfaceC286400B4h;
import X.InterfaceC287460B8j;
import X.InterfaceC288830BDq;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.util.FontName;
import com.bytedance.memoryx.StringBuilderCache;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.choosemusic.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.Banner;
import com.ss.android.ugc.aweme.music.choosemusic.history.MusicSearchHistory;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.adapter.bean.TabBean;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.ttm.player.MediaPlayer;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ChooseMusicRapidAdapter extends AbstractC2258921DMx<Object> {
    public final boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC2259321DOl f11380m;
    public MusicBuzModel n;
    public AbstractC1344790kzS o;
    public RecyclerView p;
    public C288840BDr q;
    public C05R5 r;
    public final C2259371DOq s;

    /* renamed from: t, reason: collision with root package name */
    public final C2259331DOm f11381t;
    public C2251901CyH u;
    public View v;

    public ChooseMusicRapidAdapter() {
        this(false);
    }

    @Override // X.AbstractC2258921DMx, X.C1D2B
    public final int getBasicItemCount() {
        List<T> list = this.i;
        if (list == 0) {
            return super.getBasicItemCount();
        }
        return list.size();
    }

    @Override // X.C1D2A, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        AbstractC1344790kzS abstractC1344790kzS = this.o;
        if (abstractC1344790kzS != null) {
            abstractC1344790kzS.LJIILIIL(holder);
        }
    }

    @Override // X.C1D2A, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        AbstractC1344790kzS abstractC1344790kzS = this.o;
        if (abstractC1344790kzS != null) {
            abstractC1344790kzS.LJIILJJIL(holder);
        }
    }

    public final void LLLLLJLJLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.v = view;
        C2251901CyH c2251901CyH = this.u;
        if (c2251901CyH != null) {
            View view2 = c2251901CyH.itemView;
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
            DmtStatusView dmtStatusView = (DmtStatusView) view2;
            DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
            builderNewBuilder.setEmptyView(view);
            dmtStatusView.setBuilder(builderNewBuilder);
        }
    }

    @Override // X.C1D2A, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.p = recyclerView;
        AbstractC1344790kzS abstractC1344790kzS = this.o;
        if (abstractC1344790kzS != null) {
            abstractC1344790kzS.LJFF(recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.p = null;
        AbstractC1344790kzS abstractC1344790kzS = this.o;
        if (abstractC1344790kzS != null) {
            abstractC1344790kzS.LJIIIIZZ(recyclerView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        InterfaceC1333590khO interfaceC1333590khO;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if ((holder instanceof InterfaceC1333590khO) && (interfaceC1333590khO = (InterfaceC1333590khO) holder) != null) {
            interfaceC1333590khO.onViewRecycled();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1DOq] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1DOm] */
    public ChooseMusicRapidAdapter(boolean z) {
        this.k = z;
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(419));
        this.s = new InterfaceC286400B4h() { // from class: X.1DOq
            @Override // X.InterfaceC286400B4h
            public final void LIZ(MusicSearchHistory history, C288120BAx viewHolder) {
                Intrinsics.checkNotNullParameter(history, "history");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
                if (interfaceC2259321DOl != null) {
                    interfaceC2259321DOl.Dy(history, viewHolder);
                }
            }

            @Override // X.InterfaceC286400B4h
            public final void LIZIZ(MusicSearchHistory history, C288120BAx viewHolder) {
                Intrinsics.checkNotNullParameter(history, "history");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
                if (interfaceC2259321DOl != null) {
                    interfaceC2259321DOl.uv(history, viewHolder);
                }
            }

            @Override // X.InterfaceC286400B4h
            public final void LIZJ(MusicSearchHistory history, C288120BAx viewHolder) {
                Intrinsics.checkNotNullParameter(history, "history");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
                if (interfaceC2259321DOl != null) {
                    interfaceC2259321DOl.ml(history, viewHolder);
                }
            }
        };
        this.f11381t = new InterfaceC287460B8j() { // from class: X.1DOm
            @Override // X.InterfaceC287460B8j
            public final void dismissKeyBoard() {
                InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
                if (interfaceC2259321DOl != null) {
                    interfaceC2259321DOl.dismissKeyBoard();
                }
            }

            @Override // X.InterfaceC287460B8j
            public final void f3(boolean z2) {
                InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
                if (interfaceC2259321DOl != null) {
                    interfaceC2259321DOl.f3(z2);
                }
            }

            @Override // X.InterfaceC287460B8j
            public final void LIZ(SearchSugEntity searchSug, C287520B8p viewHolder) {
                Intrinsics.checkNotNullParameter(searchSug, "searchSug");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
                if (interfaceC2259321DOl != null) {
                    interfaceC2259321DOl.Ag(searchSug, viewHolder);
                }
            }

            @Override // X.InterfaceC287460B8j
            public final void LIZIZ(SearchSugEntity searchSug, C287520B8p viewHolder) {
                Intrinsics.checkNotNullParameter(searchSug, "searchSug");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
                if (interfaceC2259321DOl != null) {
                    interfaceC2259321DOl.mA(searchSug, viewHolder);
                }
            }
        };
    }

    @Override // X.C1D2A, X.C1D2B
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        this.u = (C2251901CyH) super.onCreateFooterViewHolder(viewGroup);
        View view = this.v;
        if (view != null) {
            if (view.getParent() != null) {
                ViewParent parent = view.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
            }
            C2251901CyH c2251901CyH = this.u;
            Intrinsics.checkNotNull(c2251901CyH);
            View view2 = c2251901CyH.itemView;
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
            DmtStatusView dmtStatusView = (DmtStatusView) view2;
            DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
            builderNewBuilder.setEmptyView(view);
            dmtStatusView.setBuilder(builderNewBuilder);
        }
        C2251901CyH c2251901CyH2 = this.u;
        Intrinsics.checkNotNull(c2251901CyH2);
        return c2251901CyH2;
    }

    public final C1DOR LLLLLJIL(MusicBuzModel music) {
        String str;
        Intrinsics.checkNotNullParameter(music, "music");
        RecyclerView recyclerView = this.p;
        if (recyclerView != null && (recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager2).findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                while (true) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                    if ((viewHolderFindViewHolderForAdapterPosition instanceof C1DOR) && music.getMusicType() == MusicBuzModel.MusicType.LOCAL) {
                        String localPath = music.getLocalPath();
                        C1DOR c1dor = (C1DOR) viewHolderFindViewHolderForAdapterPosition;
                        C532600Knv c532600Knv = c1dor.c;
                        if (c532600Knv != null) {
                            str = c532600Knv.LJII;
                        } else {
                            str = null;
                        }
                        if (Intrinsics.areEqual(localPath, str)) {
                            return c1dor;
                        }
                    }
                    if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                        break;
                    }
                    iFindFirstVisibleItemPosition++;
                }
            }
        }
        return null;
    }

    public final ChooseMusicGeneralViewHolder LLLLLILLIL(MusicBuzModel music) {
        int iIndexOf;
        MusicBuzModel musicBuzModel;
        ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder;
        LinkedList<MusicBuzModel> linkedList;
        int iIndexOf2;
        Intrinsics.checkNotNullParameter(music, "music");
        RecyclerView recyclerView = this.p;
        if (recyclerView != null) {
            if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager2).findLastVisibleItemPosition();
                if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                    while (true) {
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                        if (viewHolderFindViewHolderForAdapterPosition instanceof ChooseMusicGeneralViewHolder) {
                            ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder2 = (ChooseMusicGeneralViewHolder) viewHolderFindViewHolderForAdapterPosition;
                            if (Intrinsics.areEqual(chooseMusicGeneralViewHolder2.E, music)) {
                                return chooseMusicGeneralViewHolder2;
                            }
                        }
                        if (viewHolderFindViewHolderForAdapterPosition instanceof C1DOU) {
                            C1DOU c1dou = (C1DOU) viewHolderFindViewHolderForAdapterPosition;
                            c1dou.getClass();
                            RecyclerView recyclerView2 = c1dou.c;
                            int itemCount = c1dou.g.getItemCount();
                            if (itemCount >= 0) {
                                int i = 0;
                                while (true) {
                                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(i);
                                    if (viewHolderFindViewHolderForAdapterPosition2 instanceof ChooseMusicGeneralViewHolder) {
                                        ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder3 = (ChooseMusicGeneralViewHolder) viewHolderFindViewHolderForAdapterPosition2;
                                        if (Intrinsics.areEqual(chooseMusicGeneralViewHolder3.E, music)) {
                                            return chooseMusicGeneralViewHolder3;
                                        }
                                    }
                                    if (i == itemCount) {
                                        break;
                                    }
                                    i++;
                                }
                            }
                            C1DOG c1dog = c1dou.b;
                            if (c1dog != null && (linkedList = c1dog.LIZ) != null && (iIndexOf2 = linkedList.indexOf(music)) != -1) {
                                c1dou.g.notifyItemChanged(iIndexOf2);
                            }
                        } else if (viewHolderFindViewHolderForAdapterPosition instanceof C1DOV) {
                            C1DOV c1dov = (C1DOV) viewHolderFindViewHolderForAdapterPosition;
                            c1dov.getClass();
                            C2259181DNx c2259181DNx = c1dov.e;
                            if (c2259181DNx != null) {
                                musicBuzModel = c2259181DNx.LIZ;
                            } else {
                                musicBuzModel = null;
                            }
                            if (Intrinsics.areEqual(musicBuzModel, music) && (chooseMusicGeneralViewHolder = c1dov.d) != null) {
                                return chooseMusicGeneralViewHolder;
                            }
                        }
                        if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                            break;
                        }
                        iFindFirstVisibleItemPosition++;
                    }
                }
            }
            List<T> list = this.i;
            if (list != 0 && (iIndexOf = list.indexOf(music)) != -1) {
                notifyItemChanged(iIndexOf);
            }
        }
        return null;
    }

    @Override // X.C1D2B
    public final int getBasicItemViewType(int i) {
        InterfaceC2259321DOl interfaceC2259321DOl;
        List<T> list = this.i;
        if (list != 0) {
            Object obj = list.get(i);
            if (obj instanceof C2259201DNz) {
                if (((C2259201DNz) obj).LIZ) {
                    return 257;
                }
                return 256;
            }
            if (obj instanceof TabBean) {
                if (IMusicExternalServiceKt.LIZ().LJIIIZ().LJIIIIZZ() && (interfaceC2259321DOl = this.f11380m) != null && interfaceC2259321DOl.enableLocalAudio()) {
                    return MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID;
                }
                return 512;
            }
            if (obj instanceof MusicBuzModel) {
                return CameraPositionConfigMaxFrameSize.DEFAULT;
            }
            if (obj instanceof C0ZGB) {
                AbstractC1344790kzS abstractC1344790kzS = this.o;
                if (abstractC1344790kzS == null) {
                    return 0;
                }
                return abstractC1344790kzS.LIZLLL((C0ZGB) obj, i);
            }
            if (obj instanceof MusicSearchHistory) {
                return 1024;
            }
            if (obj instanceof C1DMQ) {
                return 1025;
            }
            if (obj instanceof C1DMS) {
                return 1026;
            }
            if (obj instanceof C962360b2d) {
                return 1041;
            }
            if (obj instanceof C1DMR) {
                return 1027;
            }
            if (obj instanceof SearchSugEntity) {
                return 1040;
            }
            if (obj instanceof C1DMO) {
                return 1056;
            }
            if (obj instanceof C2259071DNm) {
                return OpenOptimizeTakePhotoMaxH.OPTION_H;
            }
            if (obj instanceof C1DOG) {
                return 1536;
            }
            if (obj instanceof C1DO0) {
                return 1792;
            }
            if (obj instanceof C2259181DNx) {
                return 2048;
            }
            if (obj instanceof C1DOE) {
                return 2304;
            }
            if (obj instanceof C1DOF) {
                return 4096;
            }
            if (obj instanceof C532600Knv) {
                return 4352;
            }
            if (obj instanceof C1DOC) {
                return 4608;
            }
            if (obj instanceof C1DOD) {
                return 4864;
            }
            if (obj instanceof C2259191DNy) {
                return MessageConstant.CommandId.COMMAND_BASE;
            }
            C1DQS c1dqs = (C1DQS) this.l.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("choose_music getBasicItemViewType unknown Item type position ");
            sb.append(i);
            c1dqs.e(StringBuilderCache.release(sb));
            return 0;
        }
        C1DQS c1dqs2 = (C1DQS) this.l.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("choose_music getBasicItemViewType data is null position ");
        sb2.append(i);
        c1dqs2.e(StringBuilderCache.release(sb2));
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.1DP2] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1DP3] */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.1DOo] */
    /* JADX WARN: Type inference failed for: r0v41, types: [X.1DOQ] */
    /* JADX WARN: Type inference failed for: r0v44, types: [X.1DOW] */
    /* JADX WARN: Type inference failed for: r0v47, types: [X.1DOn] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1DOs] */
    /* JADX WARN: Type inference failed for: r0v53, types: [X.1DP8] */
    /* JADX WARN: Type inference failed for: r0v56, types: [X.1DOZ] */
    /* JADX WARN: Type inference failed for: r0v60, types: [X.1DOj] */
    /* JADX WARN: Type inference failed for: r0v63, types: [X.1DPB] */
    /* JADX WARN: Type inference failed for: r0v69, types: [X.1DOM] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1DOt] */
    @Override // X.C1D2B
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        ChooseMusicGeneralViewHolder.StyleConfig styleConfig;
        ChooseMusicGeneralViewHolder.StyleConfig styleConfig2;
        RecyclerView.ViewHolder viewHolderLJII;
        AbstractC1344790kzS abstractC1344790kzS = this.o;
        if (abstractC1344790kzS != null && (viewHolderLJII = abstractC1344790kzS.LJII(viewGroup, i, this)) != null) {
            return viewHolderLJII;
        }
        switch (i) {
            case 256:
                if (this.q == null) {
                    Intrinsics.checkNotNull(viewGroup);
                    Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e48, viewGroup, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    this.q = new C288840BDr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new InterfaceC288830BDq() { // from class: X.1DOs
                        @Override // X.InterfaceC288830BDq
                        public final void LIZIZ() {
                            InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
                            if (interfaceC2259321DOl != null) {
                                interfaceC2259321DOl.Kh();
                            }
                        }

                        @Override // X.InterfaceC288830BDq
                        public final void LIZ(C2259071DNm musicCollectionItem) {
                            Intrinsics.checkNotNullParameter(musicCollectionItem, "musicCollectionItem");
                            InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
                            if (interfaceC2259321DOl != null) {
                                interfaceC2259321DOl.pj(musicCollectionItem, "change_music_page");
                            }
                        }
                    });
                }
                C288840BDr c288840BDr = this.q;
                Intrinsics.checkNotNull(c288840BDr);
                return c288840BDr;
            case 257:
                if (this.r == null) {
                    Intrinsics.checkNotNull(viewGroup);
                    Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e49, viewGroup, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                    this.r = new C05R5(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new C05R1() { // from class: X.1DOt
                        @Override // X.C05R1
                        public final void LIZIZ() {
                            InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
                            if (interfaceC2259321DOl != null) {
                                interfaceC2259321DOl.Kh();
                            }
                        }

                        @Override // X.C05R1
                        public final void LIZ(C2259071DNm musicCollectionItem) {
                            Intrinsics.checkNotNullParameter(musicCollectionItem, "musicCollectionItem");
                            InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
                            if (interfaceC2259321DOl != null) {
                                interfaceC2259321DOl.pj(musicCollectionItem, "change_music_page");
                            }
                        }
                    });
                }
                C05R5 c05r5 = this.r;
                Intrinsics.checkNotNull(c05r5);
                return c05r5;
            case 512:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e5b, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
                return new C0B8P(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, new C0B8Q() { // from class: X.1DP2
                    @Override // X.C0B8Q
                    public final void A(TabBean.TabItem index) {
                        Intrinsics.checkNotNullParameter(index, "index");
                        InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
                        if (interfaceC2259321DOl != null) {
                            interfaceC2259321DOl.A(index);
                        }
                    }
                });
            case MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID /* 513 */:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e5c, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
                return new C0B8S(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, new C0B8Q() { // from class: X.1DP3
                    @Override // X.C0B8Q
                    public final void A(TabBean.TabItem index) {
                        Intrinsics.checkNotNullParameter(index, "index");
                        InterfaceC2259321DOl interfaceC2259321DOl = this.LIZ.f11380m;
                        if (interfaceC2259321DOl != null) {
                            interfaceC2259321DOl.A(index);
                        }
                    }
                });
            case CameraPositionConfigMaxFrameSize.DEFAULT /* 768 */:
                Intrinsics.checkNotNull(viewGroup);
                View viewLIZ = C1344860kzZ.LIZ(viewGroup);
                InterfaceC2259321DOl interfaceC2259321DOl = this.f11380m;
                if (interfaceC2259321DOl == null || (styleConfig = interfaceC2259321DOl.j()) == null) {
                    styleConfig = new ChooseMusicGeneralViewHolder.StyleConfig();
                }
                return new ChooseMusicGeneralViewHolder(viewLIZ, styleConfig, new InterfaceC1344760kzP() { // from class: X.1DOY
                    @Override // X.InterfaceC1344760kzP
                    public final boolean LIZ(MusicBuzModel buzModel) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        return Intrinsics.areEqual(buzModel, this.LIZ.n);
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final int LIZJ(MusicBuzModel buzModel) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            return interfaceC2259321DOl2.Hy(buzModel);
                        }
                        return -1;
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final boolean LJJLIIIJLLLLLLLZ(MusicBuzModel buzModel) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            return interfaceC2259321DOl2.LJJLIIIJLLLLLLLZ(buzModel);
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final void LIZIZ(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.C(buzModel, viewHolder);
                        }
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final void LIZLLL(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.V(buzModel, viewHolder);
                        }
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final void LJ(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.H0(buzModel, viewHolder);
                        }
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final void LJII(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.LLLLIILLL(buzModel, viewHolder);
                        }
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final void LJFF(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, C1344750kzO c1344750kzO) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.yx(buzModel, viewHolder, c1344750kzO);
                        }
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final void LJI(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, Integer num) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.sU(buzModel, viewHolder, num);
                        }
                    }

                    @Override // X.InterfaceC1344760kzP
                    public final void LJIIIIZZ(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, int i2, int i3) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.n0(buzModel, i2, i3);
                        }
                    }
                }, this.o);
            case 1024:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e50, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
                return new C288120BAx(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, this.k, this.s);
            case 1025:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e51, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, "inflate(...)");
                return new C1242504mq(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, this.k, new InterfaceC1235104le() { // from class: X.1DP0
                    @Override // X.InterfaceC1235104le
                    public final void onClick() {
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.DK();
                        }
                    }
                });
            case 1026:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e53, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, "inflate(...)");
                return new C1242604mr(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, this.k, new InterfaceC1235204lf() { // from class: X.1DP1
                    @Override // X.InterfaceC1235204lf
                    public final void onClick() {
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.Oc();
                        }
                    }
                });
            case 1027:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e52, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8, "inflate(...)");
                return new C2258811DMm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8);
            case 1040:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e54, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9, "inflate(...)");
                return new C287520B8p(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate9, this.f11381t);
            case 1041:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e56, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate10, "inflate(...)");
                return new C1AI9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate10, new InterfaceC2258831DMo() { // from class: X.1DOr
                    @Override // X.InterfaceC2258831DMo
                    public final void LIZ(C1DMK sugWord) {
                        Intrinsics.checkNotNullParameter(sugWord, "sugWord");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.nO(sugWord);
                        }
                    }

                    @Override // X.InterfaceC2258831DMo
                    public final void LIZIZ(C1DMK sugWord) {
                        Intrinsics.checkNotNullParameter(sugWord, "sugWord");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.aV(sugWord);
                        }
                    }
                });
            case 1056:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e4f, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate11, "inflate(...)");
                return new C2259241DOd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate11, new C1DPD() { // from class: X.1DOo
                    @Override // X.C1DPD
                    public final void LIZ(C1DMO correctBean, C2259241DOd viewHolder) {
                        Intrinsics.checkNotNullParameter(correctBean, "correctBean");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.Tj(correctBean.LIZIZ);
                        }
                    }
                });
            case OpenOptimizeTakePhotoMaxH.OPTION_H /* 1280 */:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e4a, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate12, "inflate(...)");
                return new C05WP(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate12, new C05WQ() { // from class: X.1DOQ
                    @Override // X.C05WQ
                    public final void LIZ(C2259071DNm musicCollectionItem) {
                        Intrinsics.checkNotNullParameter(musicCollectionItem, "musicCollectionItem");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.pj(musicCollectionItem, "change_music_page");
                        }
                    }
                });
            case 1536:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e42, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate13, "inflate(...)");
                return new C1DOU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate13, new InterfaceC2259281DOh() { // from class: X.1DOW
                    @Override // X.InterfaceC2259281DOh
                    public final ChooseMusicGeneralViewHolder.StyleConfig j() {
                        ChooseMusicGeneralViewHolder.StyleConfig styleConfigJ;
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 == null || (styleConfigJ = interfaceC2259321DOl2.j()) == null) {
                            return new ChooseMusicGeneralViewHolder.StyleConfig();
                        }
                        return styleConfigJ;
                    }

                    @Override // X.InterfaceC2259281DOh
                    public final boolean LIZ(MusicBuzModel buzModel) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        return Intrinsics.areEqual(buzModel, this.LIZ.n);
                    }

                    @Override // X.InterfaceC2259281DOh
                    public final boolean LJJLIIIJLLLLLLLZ(MusicBuzModel buzModel) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            return interfaceC2259321DOl2.LJJLIIIJLLLLLLLZ(buzModel);
                        }
                        return false;
                    }

                    @Override // X.InterfaceC2259281DOh
                    public final void LJI(C1DOG cardBean, C1DOU cardViewHolder) {
                        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
                        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.pP(cardBean, cardViewHolder);
                        }
                    }

                    @Override // X.InterfaceC2259281DOh
                    public final void LIZLLL(MusicBuzModel buzModel, C1DOG cardBean, C1DOU cardViewHolder) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
                        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.E9(buzModel, cardBean, cardViewHolder);
                        }
                    }

                    @Override // X.InterfaceC2259281DOh
                    public final void LIZIZ(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, C1DOG cardBean, C1DOU cardViewHolder) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
                        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.Y5(buzModel, viewHolder, cardBean, cardViewHolder);
                        }
                    }

                    @Override // X.InterfaceC2259281DOh
                    public final void LIZJ(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, C1DOG cardBean, C1DOU cardViewHolder) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
                        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.ab(buzModel, viewHolder, cardBean, cardViewHolder);
                        }
                    }

                    @Override // X.InterfaceC2259281DOh
                    public final void LJ(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, C1DOG cardBean, C1DOU cardViewHolder) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
                        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.Rr(buzModel, viewHolder, cardBean, cardViewHolder);
                        }
                    }

                    @Override // X.InterfaceC2259281DOh
                    public final void LJFF(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, C1DOG cardBean, C1DOU cardViewHolder) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
                        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.Pb(buzModel, viewHolder, cardBean, cardViewHolder);
                        }
                    }

                    @Override // X.InterfaceC2259281DOh
                    public final void LJII(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder viewHolder, C1DOG cardBean, C1DOU cardViewHolder) {
                        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        Intrinsics.checkNotNullParameter(cardBean, "cardBean");
                        Intrinsics.checkNotNullParameter(cardViewHolder, "cardViewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.ua(buzModel, viewHolder, cardBean, cardViewHolder);
                        }
                    }
                });
            case 1792:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e40, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate14, "inflate(...)");
                return new C2259261DOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate14, new C1DP7() { // from class: X.1DOn
                    @Override // X.C1DP7
                    public final void LIZ(C1DO0 bannerBean, Banner banner, int i2) {
                        Intrinsics.checkNotNullParameter(bannerBean, "bannerBean");
                        Intrinsics.checkNotNullParameter(banner, "banner");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.O5(bannerBean, banner, i2);
                        }
                    }

                    @Override // X.C1DP7
                    public final void LIZIZ(C1DO0 bannerBean, Banner banner, int i2) {
                        Intrinsics.checkNotNullParameter(bannerBean, "bannerBean");
                        Intrinsics.checkNotNullParameter(banner, "banner");
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.vt(bannerBean, banner, i2);
                        }
                    }
                });
            case 2048:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e41, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate15, "inflate(...)");
                return new C1DOV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate15, new C1DOX(this));
            case 2304:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e58, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate16, "inflate(...)");
                final ?? r0 = new C1DPE() { // from class: X.1DP8
                    @Override // X.C1DPE
                    public final void LIZ() {
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.UC();
                        }
                    }
                };
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate16, r0) { // from class: X.1DP9
                    public final FrameLayout a;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate16);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate16, "itemView");
                        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate16, R.id.xn__res_0x7f0a9ab0), "findViewById(...)");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate16, R.id.cgo);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        this.a = frameLayout;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new DebounceOnClickListener() { // from class: X.1DPA
                            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                            public final void doClick(View view) {
                                C1DPE c1dpe = r0;
                                if (c1dpe != null) {
                                    c1dpe.LIZ();
                                }
                            }
                        });
                    }
                };
            case 4096:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e59, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate17, "inflate(...)");
                return new C1255404ov(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate17, new InterfaceC1255504ow() { // from class: X.1DOZ
                    @Override // X.InterfaceC1255504ow
                    public final void LIZ() {
                        Object next;
                        C1DOF c1dof;
                        InterfaceC2259321DOl interfaceC2259321DOl2 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl2 != null) {
                            interfaceC2259321DOl2.eP();
                        }
                        Collection collection = this.LIZ.i;
                        Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
                        Iterator it = collection.iterator();
                        do {
                            next = null;
                            if (!it.hasNext()) {
                                break;
                            } else {
                                next = it.next();
                            }
                        } while (!(next instanceof C1DOF));
                        if ((next instanceof C1DOF) && (c1dof = (C1DOF) next) != null) {
                            c1dof.LIZ = !c1dof.LIZ;
                        }
                        this.LIZ.notifyDataSetChanged();
                    }
                });
            case 4352:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e4e, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate18, "inflate(...)");
                InterfaceC2259321DOl interfaceC2259321DOl2 = this.f11380m;
                if (interfaceC2259321DOl2 == null || (styleConfig2 = interfaceC2259321DOl2.j()) == null) {
                    styleConfig2 = new ChooseMusicGeneralViewHolder.StyleConfig();
                }
                return new C1DOR(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate18, styleConfig2, new InterfaceC2259411DOu() { // from class: X.1DOj
                    @Override // X.InterfaceC2259411DOu
                    public final MusicBuzModel LIZJ() {
                        return this.LIZ.n;
                    }

                    @Override // X.InterfaceC2259411DOu
                    public final void LIZ(C532600Knv localAudioItemBean, C1DOR chooseMusicLocalMediaViewHolder) {
                        Intrinsics.checkNotNullParameter(localAudioItemBean, "localAudioItemBean");
                        Intrinsics.checkNotNullParameter(chooseMusicLocalMediaViewHolder, "chooseMusicLocalMediaViewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl3 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl3 != null) {
                            interfaceC2259321DOl3.jn(localAudioItemBean, chooseMusicLocalMediaViewHolder);
                        }
                    }

                    @Override // X.InterfaceC2259411DOu
                    public final void LIZIZ(C532600Knv localAudioItemBean, C1DOR chooseMusicLocalMediaViewHolder) {
                        Intrinsics.checkNotNullParameter(localAudioItemBean, "localAudioItemBean");
                        Intrinsics.checkNotNullParameter(chooseMusicLocalMediaViewHolder, "chooseMusicLocalMediaViewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl3 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl3 != null) {
                            interfaceC2259321DOl3.x7(localAudioItemBean, chooseMusicLocalMediaViewHolder);
                        }
                    }

                    @Override // X.InterfaceC2259411DOu
                    public final void LIZLLL(C532600Knv localAudioItemBean, C1DOR chooseMusicLocalMediaViewHolder) {
                        Intrinsics.checkNotNullParameter(localAudioItemBean, "localAudioItemBean");
                        Intrinsics.checkNotNullParameter(chooseMusicLocalMediaViewHolder, "chooseMusicLocalMediaViewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl3 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl3 != null) {
                            interfaceC2259321DOl3.mx(localAudioItemBean, chooseMusicLocalMediaViewHolder);
                        }
                    }

                    @Override // X.InterfaceC2259411DOu
                    public final void LJ(C532600Knv localAudioItemBean, C1DOR chooseMusicLocalMediaViewHolder) {
                        Intrinsics.checkNotNullParameter(localAudioItemBean, "localAudioItemBean");
                        Intrinsics.checkNotNullParameter(chooseMusicLocalMediaViewHolder, "chooseMusicLocalMediaViewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl3 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl3 != null) {
                            interfaceC2259321DOl3.wE(localAudioItemBean, chooseMusicLocalMediaViewHolder);
                        }
                    }

                    @Override // X.InterfaceC2259411DOu
                    public final void LJFF(C532600Knv localAudioItemBean, C1DOR chooseMusicLocalMediaViewHolder) {
                        Intrinsics.checkNotNullParameter(localAudioItemBean, "localAudioItemBean");
                        Intrinsics.checkNotNullParameter(chooseMusicLocalMediaViewHolder, "chooseMusicLocalMediaViewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl3 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl3 != null) {
                            interfaceC2259321DOl3.ZT(localAudioItemBean, chooseMusicLocalMediaViewHolder);
                        }
                    }

                    @Override // X.InterfaceC2259411DOu
                    public final void LJI(C532600Knv localAudioItemBean, C1DOR chooseMusicLocalMediaViewHolder) {
                        Intrinsics.checkNotNullParameter(localAudioItemBean, "localAudioItemBean");
                        Intrinsics.checkNotNullParameter(chooseMusicLocalMediaViewHolder, "chooseMusicLocalMediaViewHolder");
                        InterfaceC2259321DOl interfaceC2259321DOl3 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl3 != null) {
                            interfaceC2259321DOl3.YK(localAudioItemBean, chooseMusicLocalMediaViewHolder);
                        }
                    }
                });
            case 4608:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e5a, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate19, "inflate(...)");
                return new AnonymousClass0573(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate19, new InterfaceC1255704oy() { // from class: X.1DPB
                    @Override // X.InterfaceC1255704oy
                    public final void LIZ() {
                        InterfaceC2259321DOl interfaceC2259321DOl3 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl3 != null) {
                            interfaceC2259321DOl3.F2();
                        }
                    }
                });
            case 4864:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e36, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate20, "inflate(...)");
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate20) { // from class: X.0cpD
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate20);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate20, "itemView");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate20, R.id.content);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        ((DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setFontType(FontName.REGULAR);
                    }
                };
            case MessageConstant.CommandId.COMMAND_BASE /* 12288 */:
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e45, viewGroup, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate21, "inflate(...)");
                return new C1DOL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate21, new C1DOO() { // from class: X.1DOM
                    @Override // X.C1DOO
                    public final void LIZ(C2259071DNm musicCollectionItem) {
                        Intrinsics.checkNotNullParameter(musicCollectionItem, "musicCollectionItem");
                        InterfaceC2259321DOl interfaceC2259321DOl3 = this.LIZ.f11380m;
                        if (interfaceC2259321DOl3 != null) {
                            interfaceC2259321DOl3.pj(musicCollectionItem, "change_music_page");
                        }
                    }
                });
            default:
                C1DQS c1dqs = (C1DQS) this.l.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("choose_music onCreateBasicViewHolder unknown type ");
                sb.append(i);
                c1dqs.e(StringBuilderCache.release(sb));
                Intrinsics.checkNotNull(null);
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:249:0x0676  */
    @Override // X.C1D2B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r18, int r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1946
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.uipack.adapter.ChooseMusicRapidAdapter.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
