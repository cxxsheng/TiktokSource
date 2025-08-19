package com.ss.android.ugc.aweme.ml.video.panel.viewmodel;

import X.AbstractC850240XGx;
import X.C0XH2;
import X.C0XIK;
import X.C0XK7;
import X.C850470XHu;
import X.C850490XHw;
import X.InterfaceC850420XHp;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.bytedance.ies.ezlist.paging.IEzPagingConfig;
import com.ss.android.ugc.aweme.lvideo.EpisodeInfoList;
import com.ss.android.ugc.aweme.lvideo.EpisodeListResp;
import com.ss.android.ugc.aweme.lvideo.PageResponse;
import com.ss.android.ugc.aweme.ml.video.panel.LvEpisodeApi;
import com.ss.android.ugc.aweme.ml.video.panel.source.BasePageDataSource;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SeqViewModel extends AbstractC850240XGx<C850470XHu, EpisodeInfoStructNew> {
    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel
    public final IEzPagingConfig<C850470XHu, EpisodeInfoStructNew> providePagingConfig() {
        final String str = this.d;
        if (str == null) {
            str = "";
        }
        final ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(this, 557);
        return new EzPagingConfig(100, 100, new BasePageDataSource<EpisodeInfoStructNew, EpisodeListResp>(str, aLambdaS851S0100000_20) { // from class: X.0XHt
            public final Function0<Integer> b;

            @Override // com.ss.android.ugc.aweme.ml.video.panel.source.BasePageDataSource
            public final int LIZ() {
                return 100;
            }

            @Override // com.ss.android.ugc.aweme.ml.video.panel.source.BasePageDataSource
            public final Object LIZLLL(PageResponse pageResponse) {
                List<EpisodeInfoStructNew> episodeList = ((EpisodeListResp) pageResponse).getEpisodeList();
                if (episodeList == null) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                return episodeList;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(str);
                Intrinsics.checkNotNullParameter(str, "albumId");
                Intrinsics.checkNotNullParameter(aLambdaS851S0100000_20, "initCursorGetter");
                this.b = aLambdaS851S0100000_20;
            }

            @Override // com.ss.android.ugc.aweme.ml.video.panel.source.BasePageDataSource
            public final Object LIZIZ(C850470XHu c850470XHu, Continuation<? super EpisodeListResp> continuation) {
                return LvEpisodeApi.LIZ().queryEpiSeqList(c850470XHu.LIZ, c850470XHu.LIZIZ, c850470XHu.LIZJ, continuation);
            }

            @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
            public final Object refresh(C0XH1<C850470XHu> c0xh1, Continuation<? super EzPagingResult<C850470XHu, EpisodeInfoStructNew>> continuation) {
                return BasePageDataSource.LIZJ(this, new C850470XHu(this.a, Math.max(0, this.b.invoke().intValue() - 50), 100), 0, continuation);
            }
        });
    }

    @Override // X.AbstractC850240XGx
    public final boolean bl1(int i) {
        List<EpisodeInfoStructNew> data = getData().getData();
        Iterator<EpisodeInfoStructNew> it = data.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next().rank == i) {
                if (i2 < 0 || i2 >= data.size()) {
                    return false;
                }
                return true;
            }
            i2++;
        }
        return false;
    }

    @Override // X.AbstractC850240XGx
    public final void cl1(FragmentActivity lifecycleOwner, boolean z) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (!dl1(this, lifecycleOwner)) {
            refresh(!z);
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [Key, X.0XHu] */
    /* JADX WARN: Type inference failed for: r2v3, types: [Key, X.0XHu] */
    public static boolean dl1(SeqViewModel seqViewModel, FragmentActivity lifecycleOwner) {
        seqViewModel.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        InterfaceC850420XHp interfaceC850420XHpLIZ = C0XIK.LIZ(lifecycleOwner);
        String str = seqViewModel.d;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        EpisodeInfoList episodeInfoListHi1 = interfaceC850420XHpLIZ.hi1(seqViewModel.f + 1, str);
        Collection collection = seqViewModel.getPaging().LIZJ().LIZIZ;
        boolean z = false;
        if (episodeInfoListHi1 != null) {
            List<EpisodeInfoStructNew> episodeList = episodeInfoListHi1.getEpisodeList();
            if (episodeList == null) {
                episodeList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (episodeList.size() > ((ArrayList) collection).size()) {
                String str3 = seqViewModel.d;
                if (str3 == null) {
                    str3 = "";
                }
                ?? LJIIJ = C850490XHw.LJIIJ(episodeInfoListHi1, str3, 100);
                String str4 = seqViewModel.d;
                if (str4 != null) {
                    str2 = str4;
                }
                ?? LIZLLL = C850490XHw.LIZLLL(episodeInfoListHi1, str2, 100);
                C0XH2 c0xh2R = seqViewModel.getPaging().r();
                c0xh2R.LIZIZ = LJIIJ;
                c0xh2R.LIZ = LIZLLL;
                C0XK7 c0xk7LIZJ = seqViewModel.getPaging().LIZJ();
                List<EpisodeInfoStructNew> episodeList2 = episodeInfoListHi1.getEpisodeList();
                if (episodeList2 == null) {
                    episodeList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                if (episodeInfoListHi1.getMinCursor() > 0) {
                    z = true;
                }
                c0xk7LIZJ.LIZIZ(null, episodeList2, z, episodeInfoListHi1.getHasMore());
                return true;
            }
            return false;
        }
        return false;
    }
}
