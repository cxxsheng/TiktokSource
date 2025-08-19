package com.ss.android.ugc.aweme.ml.video.panel.viewmodel;

import X.AbstractC850240XGx;
import X.C0XH2;
import X.C0XIK;
import X.C0XK7;
import X.C850470XHu;
import X.C850490XHw;
import X.InterfaceC850420XHp;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.IEzPagingConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.AwemeListResp;
import com.ss.android.ugc.aweme.ml.video.panel.source.EpisodeAwemeListSource;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FrameViewModel extends AbstractC850240XGx<C850470XHu, Aweme> {
    public static final /* synthetic */ int i = 0;

    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel
    public final IEzPagingConfig<C850470XHu, Aweme> providePagingConfig() {
        String str = this.d;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = this.e;
        if (str3 != null) {
            str2 = str3;
        }
        return new EzPagingConfig(10, 10, new EpisodeAwemeListSource(str, str2, new ALambdaS851S0100000_20(this, 556)));
    }

    @Override // X.AbstractC850240XGx
    public final boolean bl1(int i2) {
        EpisodeInfoStructNew episodeInfoStructNew;
        List<Aweme> data = getData().getData();
        Iterator<Aweme> it = data.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            LVideoBriefStruct lVideoBriefStruct = it.next().lvideoBrief;
            if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && episodeInfoStructNew.rank == i2) {
                if (i3 < 0 || i3 >= data.size()) {
                    return false;
                }
                return true;
            }
            i3++;
        }
        return false;
    }

    @Override // X.AbstractC850240XGx
    public final void cl1(FragmentActivity lifecycleOwner, boolean z) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (!dl1(lifecycleOwner, z)) {
            refresh(!z);
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [Key, X.0XHu] */
    /* JADX WARN: Type inference failed for: r2v3, types: [Key, X.0XHu] */
    public final boolean dl1(LifecycleOwner lifecycleOwner, boolean z) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        boolean z2 = false;
        if (z) {
            return false;
        }
        InterfaceC850420XHp interfaceC850420XHpLIZ = C0XIK.LIZ((FragmentActivity) lifecycleOwner);
        String str = this.d;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        AwemeListResp awemeListRespO00 = interfaceC850420XHpLIZ.o00(this.f + 1, str);
        Collection collection = getPaging().LIZJ().LIZIZ;
        if (awemeListRespO00 != null) {
            List<Aweme> awemeList = awemeListRespO00.getAwemeList();
            if (awemeList == null) {
                awemeList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (awemeList.size() > ((ArrayList) collection).size()) {
                String str3 = this.d;
                if (str3 == null) {
                    str3 = "";
                }
                ?? LJIIJ = C850490XHw.LJIIJ(awemeListRespO00, str3, 10);
                String str4 = this.d;
                if (str4 != null) {
                    str2 = str4;
                }
                ?? LIZLLL = C850490XHw.LIZLLL(awemeListRespO00, str2, 10);
                C0XH2 c0xh2R = getPaging().r();
                c0xh2R.LIZIZ = LJIIJ;
                c0xh2R.LIZ = LIZLLL;
                C0XK7 c0xk7LIZJ = getPaging().LIZJ();
                List<Aweme> awemeList2 = awemeListRespO00.getAwemeList();
                if (awemeList2 == null) {
                    awemeList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                if (awemeListRespO00.getMinCursor() > 0) {
                    z2 = true;
                }
                c0xk7LIZJ.LIZIZ(null, awemeList2, z2, awemeListRespO00.getHasMore());
                return true;
            }
        }
        return false;
    }
}
