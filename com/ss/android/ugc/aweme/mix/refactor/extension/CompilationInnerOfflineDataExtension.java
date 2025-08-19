package com.ss.android.ugc.aweme.mix.refactor.extension;

import X.C0M0H;
import com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CompilationInnerOfflineDataExtension extends CommonDataExtension<FeedParam, List<? extends Aweme>> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean enableWhenNoNet() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasLatest() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public boolean hasMore() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public List<Aweme> initData() {
        return (List) getInjectData();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension
    public C0M0H getDetailDataConfig() {
        C0M0H c0m0h = new C0M0H();
        c0m0h.LIZLLL = true;
        return c0m0h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.data.CommonDataExtension
    public Object doRefresh(Continuation<? super List<? extends Aweme>> continuation) {
        CompilationPageParam compilationPageParam;
        PARAM feedParam = getFeedParam();
        String mixId = null;
        if ((feedParam instanceof CompilationPageParam) && (compilationPageParam = (CompilationPageParam) feedParam) != null) {
            MixVideoParam mixParam = compilationPageParam.getMixParam();
            if (mixParam != null) {
                mixId = mixParam.getMixId();
            }
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            List listLJIIZILJ = OfflineActiveDownloadManager.LJIIZILJ();
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) listLJIIZILJ).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (Intrinsics.areEqual(((Aweme) next).getMixId(), mixId)) {
                    arrayList.add(next);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
