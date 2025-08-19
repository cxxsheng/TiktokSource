package com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter;

import X.C0G0D;
import X.C1348700l5l;
import X.C1693090u3E;
import X.C1695730u7U;
import Y.AObserverS238S0100000_4;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoHighLight;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes45.dex */
public final class HistoryReportPresenter extends C1348700l5l {
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 480));
    public int v;

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        LJJJIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJIL() {
        Aweme aweme;
        String str;
        String str2;
        long j;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && aweme.isCopyRightLongVideo()) {
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            Long lValueOf = null;
            if (lVideoBriefStruct != null) {
                LVideoHighLight lVideoHighLight = lVideoBriefStruct.highLightInfo;
                EpisodeInfoStructNew episodeInfoStructNew = lVideoBriefStruct.episodeInfo;
                AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
                if (albumInfoStruct != null && (str = albumInfoStruct.albumId) != null && episodeInfoStructNew != null && (str2 = episodeInfoStructNew.episodeId) != null) {
                    int i = episodeInfoStructNew.seq;
                    Ref.LongRef longRef = new Ref.LongRef();
                    longRef.element = this.v;
                    Ref.IntRef intRef = new Ref.IntRef();
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    String str3 = "";
                    objectRef.element = "";
                    if (C1693090u3E.LJII(aweme) && C1695730u7U.LJJIII(this.h)) {
                        long j2 = longRef.element;
                        if (lVideoHighLight != null) {
                            j = lVideoHighLight.startTimeMsec;
                        } else {
                            j = 0;
                        }
                        longRef.element = j2 + j;
                    }
                    if (C1695730u7U.LJJIII(this.h)) {
                        if (lVideoHighLight != null) {
                            lValueOf = Long.valueOf(lVideoHighLight.startTimeMsec);
                        }
                        intRef.element = (int) C0G0D.LJII(lValueOf);
                        T t2 = str3;
                        if (lVideoHighLight != null) {
                            String str4 = lVideoHighLight.highlightEpisodeId;
                            t2 = str3;
                            if (str4 != null) {
                                t2 = str4;
                            }
                        }
                        objectRef.element = t2;
                    }
                    BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(getQContext().lifecycleOwner()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new HistoryReportPresenter$submitWatchedHistory$1$1(str, str2, i, longRef, this, intRef, objectRef, aweme, null), 2, null);
                }
            }
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        ((FeedItemFragmentVM) this.u.getValue()).p1.observe(fragment, new Observer() { // from class: X.03Ad
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }
        });
        ((FeedItemFragmentVM) this.u.getValue()).v2.observe(fragment, new AObserverS238S0100000_4(this, 70));
        ((FeedItemFragmentVM) this.u.getValue()).f.observe(fragment, new AObserverS238S0100000_4(this, 71));
    }
}
