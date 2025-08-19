package com.ss.android.ugc.aweme.c2feed.flow.handler;

import X.C0ME3;
import X.C1231910i3O;
import X.C1BH6;
import X.C1BHF;
import X.C1BHJ;
import X.C21629519e6;
import X.C407720Frz;
import X.C551130Lci;
import X.InterfaceC2203121B4h;
import X.InterfaceC551120Lch;
import X.InterfaceC552180LeP;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2feed.helper.DataUtils;
import com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageRequestOpt;
import com.ss.android.ugc.aweme.c2page.common.c2_image.scheduler.C2ImagePriority;
import com.ss.android.ugc.aweme.c2page.common.c2_image.scheduler.C2ImageRequestScheduler;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2CoverPreloadHandlerV2 implements InterfaceC552180LeP<C1BH6, FeedItemList, C407720Frz>, C1BHF {
    public C0ME3 a;
    public int b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(110));

    @Override // X.InterfaceC552180LeP
    public final void onRequestFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    public final Pair<Integer, Integer> LIZLLL(boolean z) {
        if (z) {
            return new Pair<>(Integer.valueOf(this.b), Integer.valueOf(this.b + 3));
        }
        return new Pair<>(0, 6);
    }

    @Override // X.InterfaceC552180LeP
    public final void beforeRequest(C2FeedAbsFlow c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
        C551130Lci.LIZIZ(c2FeedAbsFlow, interfaceC551120Lch);
    }

    @Override // X.InterfaceC552180LeP
    public final void beforeLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
    }

    @Override // X.InterfaceC552180LeP
    public final void beforeRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
    }

    @Override // X.InterfaceC552180LeP
    public final void afterLoadMoreSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
        int size;
        Intrinsics.checkNotNullParameter(flow, "flow");
        LIZJ(list, true);
        int i = this.b;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        this.b = i + size;
    }

    @Override // X.InterfaceC552180LeP
    public final void afterRefreshSuccess(C2FeedAbsFlow<C1BH6, FeedItemList, C407720Frz> flow, List<Aweme> list) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        int size = 0;
        this.b = 0;
        LIZJ(list, false);
        int i = this.b;
        if (list != null) {
            size = list.size();
        }
        this.b = i + size;
    }

    @Override // X.InterfaceC1291400jbL
    /* renamed from: LIZ */
    public final void LIZIZ(C1BH6 request, C1231910i3O chunkData) {
        Integer numLIZJ;
        final boolean z;
        InterfaceC2203121B4h dataContext;
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chunkData, "chunkData");
        C2ImageRequestOpt.LIZ.getClass();
        if (C2ImageRequestOpt.LIZLLL && (numLIZJ = C2ImageRequestOpt.LIZIZ().LIZJ()) != null && numLIZJ.intValue() == 1) {
            Integer num = request.k;
            if (num != null && num.intValue() == 2) {
                z = true;
            } else {
                z = false;
            }
            C0ME3 c0me3 = this.a;
            if (c0me3 != null && (dataContext = c0me3.getDataContext()) != null) {
                Pair<Integer, Integer> pairLIZLLL = LIZLLL(z);
                Lazy lazy = DataUtils.LIZ;
                FeedItemList feedItemList = chunkData.LJ;
                List<Aweme> items = null;
                if (feedItemList != null) {
                    items = feedItemList.getItems();
                }
                int iIntValue = pairLIZLLL.getFirst().intValue();
                int iIntValue2 = pairLIZLLL.getSecond().intValue();
                final ArrayList arrayList = new ArrayList();
                if (items != null) {
                    for (Aweme aweme : items) {
                        int iIndexOf = dataContext.indexOf(aweme);
                        if (iIntValue <= iIndexOf && iIndexOf <= iIntValue2 && C21629519e6.LJJJIL(aweme) && (list = aweme.images) != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                            UrlModel urlModel = new UrlModel();
                            urlModel.setUri(imageUrlStruct.uri);
                            urlModel.setUrlList(imageUrlStruct.urlList);
                            arrayList.add(new C1BHJ(urlModel, C2ImagePriority.INNER_RES, true, iIndexOf));
                        }
                    }
                }
                C2ImageRequestOpt.LIZ.getClass();
                Task.delay(C2ImageRequestOpt.LIZIZ().LJ()).continueWith(new Continuation() { // from class: X.1BHB
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        C2ImageRequestScheduler c2ImageRequestScheduler = (C2ImageRequestScheduler) this.a.c.getValue();
                        if (c2ImageRequestScheduler != null) {
                            c2ImageRequestScheduler.LIZLLL(arrayList, MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_loadMore", String.valueOf(z)), TuplesKt.to("inner_data", "true")));
                            return Unit.INSTANCE;
                        }
                        return null;
                    }
                });
            }
        }
    }

    public final void LIZJ(List<? extends Aweme> list, final boolean z) {
        UrlModel avatarThumb;
        boolean z2;
        Pair<Integer, Integer> pairLIZLLL = LIZLLL(z);
        Lazy lazy = DataUtils.LIZ;
        int i = this.b;
        int iIntValue = pairLIZLLL.getFirst().intValue();
        int iIntValue2 = pairLIZLLL.getSecond().intValue();
        final ArrayList arrayList = new ArrayList();
        if (list != null) {
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) obj;
                int i4 = i2 + i;
                Video video = aweme.getVideo();
                UrlModel cover = null;
                if (video != null) {
                    cover = video.getCover();
                }
                boolean z3 = true;
                if (cover != null) {
                    C2ImagePriority c2ImagePriority = C2ImagePriority.IMMEDIATE_COVER;
                    if (iIntValue <= i4 && i4 <= iIntValue2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList.add(new C1BHJ(cover, c2ImagePriority, z2, i4));
                }
                User author = aweme.getAuthor();
                if (author != null && (avatarThumb = author.getAvatarThumb()) != null) {
                    C2ImagePriority c2ImagePriority2 = C2ImagePriority.IMMEDIATE_AVATAR;
                    if (iIntValue > i4 || i4 > iIntValue2) {
                        z3 = false;
                    }
                    arrayList.add(new C1BHJ(avatarThumb, c2ImagePriority2, z3, i4));
                }
                i2 = i3;
            }
        }
        Task.callInBackground(new Callable() { // from class: X.1BHA
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C2ImageRequestScheduler c2ImageRequestScheduler = (C2ImageRequestScheduler) this.a.c.getValue();
                if (c2ImageRequestScheduler != null) {
                    c2ImageRequestScheduler.LIZLLL(arrayList, MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_loadMore", String.valueOf(z)), TuplesKt.to("is_tidy", "true")));
                    return Unit.INSTANCE;
                }
                return null;
            }
        });
    }

    @Override // X.InterfaceC552180LeP
    public final void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow c2FeedAbsFlow, FeedItemList feedItemList) {
        C551130Lci.LIZ(c2FeedAbsFlow, interfaceC551120Lch);
    }

    @Override // X.InterfaceC552180LeP
    public final void processNewResponse(FeedItemList feedItemList, C2FeedAbsFlow c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
        C551130Lci.LIZJ(c2FeedAbsFlow, interfaceC551120Lch);
    }
}
