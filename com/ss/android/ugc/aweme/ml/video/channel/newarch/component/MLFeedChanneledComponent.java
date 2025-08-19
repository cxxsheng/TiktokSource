package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C0LTN;
import X.C0ME3;
import X.C1702050uHg;
import X.C1972707hK;
import X.C1B8J;
import X.C20201113uI;
import X.C21331418Td;
import X.C882420Ycn;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLUGFeatureExp;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.repository.filter.DataFilterManager;
import com.ss.android.ugc.aweme.ml.video.channel.tab.MLFeedPreloadRepository;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.VideoSafetyControl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes6.dex */
public final class MLFeedChanneledComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(466));
    public final HashMap<String, Integer> c;

    public MLFeedChanneledComponent() {
        new DataFilterManager("0", true);
        this.c = new HashMap<>();
    }

    public final List<Aweme> LJJIIJZLJL() {
        MLViewChannelResponse mLViewChannelResponse;
        int i;
        ChanFeedVideoStruct chanFeedVideoStruct;
        ChanFeedVideoStruct chanFeedVideoStruct2;
        if (MLFeedPreloadRepository.LIZIZ() && (mLViewChannelResponse = MLFeedPreloadRepository.LJIIIIZZ) != null) {
            List<Aweme> feedList = mLViewChannelResponse.getFeedList();
            int i2 = 0;
            if (feedList != null && !feedList.isEmpty()) {
                String str = MLFeedPreloadRepository.LJFF;
                String str2 = MLFeedPreloadRepository.LJI;
                List<Aweme> feedList2 = mLViewChannelResponse.getFeedList();
                if (feedList2 != null) {
                    for (Aweme aweme : feedList2) {
                        if (Intrinsics.areEqual(aweme.getAuthorUid(), str2) && (chanFeedVideoStruct2 = aweme.chanFeedVideo) != null) {
                            chanFeedVideoStruct2.source = "same_author";
                        }
                        if (Intrinsics.areEqual(aweme.getGroupId(), str) && (chanFeedVideoStruct = aweme.chanFeedVideo) != null) {
                            chanFeedVideoStruct.source = "just_watched";
                        }
                    }
                }
                List<Aweme> feedList3 = mLViewChannelResponse.getFeedList();
                Intrinsics.checkNotNull(feedList3);
                List<Aweme> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) feedList3);
                ArrayList arrayList = new ArrayList();
                for (Object obj : mutableList) {
                    if (Intrinsics.areEqual(C1702050uHg.LIZIZ((Aweme) obj), ProfileManager.VERSION)) {
                        arrayList.add(obj);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadChanneledData, transform size = ");
                sb.append(mutableList.size());
                C21331418Td.LIZIZ(StringBuilderCache.release(sb));
                ArrayList arrayList2 = new ArrayList();
                this.c.clear();
                for (Object obj2 : mutableList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme2 = (Aweme) obj2;
                    HashMap<String, Integer> map = this.c;
                    String aid = aweme2.getAid();
                    String str3 = GeckoXAdapter.INVALID_BUCKET_ID;
                    if (aid == null) {
                        aid = GeckoXAdapter.INVALID_BUCKET_ID;
                    }
                    map.put(aid, Integer.valueOf(i2));
                    String aid2 = aweme2.getAid();
                    if (aid2 != null) {
                        str3 = aid2;
                    }
                    VideoSafetyControl videoSafetyControl = aweme2.videoSafetyCheckControl;
                    if (videoSafetyControl != null) {
                        i = videoSafetyControl.potentialRiskLevel;
                    } else {
                        i = -1;
                    }
                    arrayList2.add(new C20201113uI(str3, i, 0, 0, null, null));
                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                    String requestId = aweme2.getRequestId();
                    LogPbBean logPbBean = new LogPbBean();
                    logPbBean.setImprId(aweme2.getRequestId());
                    c882420Ycn.LJII(logPbBean, requestId);
                    i2 = i3;
                }
                if (!mutableList.isEmpty()) {
                    return mutableList;
                }
            }
        }
        return null;
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        BuildersKt__Builders_commonKt.launch$default(LJIILIIL().LLJIJIL(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MLFeedChanneledComponent$onViewCreated$1(this, null), 2, null);
        if (MLUGFeatureExp.LIZ()) {
            C0ME3 c0me3LJIILIIL = LJIILIIL();
            c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C0LTN.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS897S0100000_13(this, 583));
        }
    }
}
