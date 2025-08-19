package com.ss.android.ugc.aweme.service;

import X.C1220840hlX;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewpager.AsyncQListDataSource;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.service.IPersonalDataService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes45.dex */
public final class PersonalDataService implements IPersonalDataService {
    public static volatile PersonalDataService LIZ;

    public static PersonalDataService LIZIZ() {
        if (LIZ == null) {
            synchronized (PersonalDataService.class) {
                if (LIZ == null) {
                    LIZ = new PersonalDataService();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0hlX] */
    @Override // com.ss.android.ugc.aweme.profile.service.IPersonalDataService
    public final C1220840hlX LIZ(Aweme aweme, String str, List list, String enterFrom, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new ILandscapeDataSource(aweme, str, list, enterFrom, z, z2) { // from class: X.0hlX
            public final Aweme LIZ;
            public final String LIZIZ;
            public final List<Aweme> LIZJ;
            public final String LIZLLL;
            public boolean LJ;
            public boolean LJFF;
            public FeedItemList LJI;
            public final String LJII;
            public long LJIIIIZZ;
            public LandscapeListData LJIIIZ;
            public LandscapeListData LJIIJ;

            @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
            public final Object getKey() {
                return "PersonalLandscape";
            }

            @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
            public final LandscapeListData getInputListData() {
                return this.LJIIIZ;
            }

            @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
            public final LandscapeListData getOutputListData() {
                return this.LJIIJ;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
            public final boolean hasMore() {
                return this.LJ;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
            public final boolean hasPre() {
                return this.LJFF;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
            public final AsyncQListDataSource getAsyncQListDataSource() {
                return ILandscapeDataSource.DefaultImpls.getAsyncQListDataSource(this);
            }

            @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
            public final void setInputListData(LandscapeListData landscapeListData) {
                this.LJIIIZ = landscapeListData;
            }

            @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
            public final void setOutputListData(LandscapeListData landscapeListData) {
                this.LJIIJ = landscapeListData;
            }

            public static List LIZJ(List list2) {
                if (list2 != null && !list2.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list2) {
                        Aweme aweme2 = (Aweme) obj;
                        if (!C21629519e6.LJJJIL(aweme2) && !LongerVideoSizeUtils.LIZJ(aweme2)) {
                            arrayList.add(obj);
                        }
                    }
                    return arrayList;
                }
                return list2;
            }

            @Override // com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource
            public final boolean checkItemValid(Aweme aweme2) {
                String authorUid;
                if (C21629519e6.LJJJIL(aweme2) || LongerVideoSizeUtils.LIZJ(aweme2)) {
                    return false;
                }
                String authorUid2 = null;
                if (aweme2 != null) {
                    authorUid = aweme2.getAuthorUid();
                } else {
                    authorUid = null;
                }
                Aweme aweme3 = this.LIZ;
                if (aweme3 != null) {
                    authorUid2 = aweme3.getAuthorUid();
                }
                if (!Intrinsics.areEqual(authorUid, authorUid2)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.LIZIZ, "output") && PrivacyPermissionService.LIZIZ.LIZ(aweme2)) {
                    return false;
                }
                if (Intrinsics.areEqual(this.LIZIZ, "privacy_album") && PrivacyPermissionService.LIZIZ.LJFF(aweme2)) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
            public final Object loadLatest(Continuation<? super List<? extends QModel>> continuation) throws JSONException {
                FeedItemList feedItemListLIZLLL = LIZLLL(2, LJ(2));
                this.LJFF = feedItemListLIZLLL.isForwardHasMore();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadLatest result hasPre: ");
                sb.append(this.LJFF);
                StringBuilderCache.release(sb);
                List listLIZJ = LIZJ(feedItemListLIZLLL.getItems());
                if (listLIZJ != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
                    Iterator it = listLIZJ.iterator();
                    while (it.hasNext()) {
                        arrayList.add(LongerVideoProxyService.landscapeService().createLandscapeFeedItem((Aweme) it.next()));
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
            public final Object loadMore(Continuation<? super List<? extends QModel>> continuation) throws JSONException {
                FeedItemList feedItemListLIZLLL = LIZLLL(4, LJ(4));
                this.LJ = feedItemListLIZLLL.isHasMore();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadMore result hasMore: ");
                sb.append(this.LJ);
                StringBuilderCache.release(sb);
                List listLIZJ = LIZJ(feedItemListLIZLLL.getItems());
                if (listLIZJ != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
                    Iterator it = listLIZJ.iterator();
                    while (it.hasNext()) {
                        arrayList.add(LongerVideoProxyService.landscapeService().createLandscapeFeedItem((Aweme) it.next()));
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource
            public final Object refresh(Continuation<? super List<? extends QModel>> continuation) throws JSONException {
                FeedItemList feedItemListLIZLLL = LIZLLL(1, LJ(1));
                this.LJ = feedItemListLIZLLL.isHasMore();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refresh result hasMore: ");
                sb.append(this.LJ);
                sb.append(" hasPre: ");
                sb.append(this.LJFF);
                StringBuilderCache.release(sb);
                List listLIZJ = LIZJ(feedItemListLIZLLL.getItems());
                if (listLIZJ != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
                    Iterator it = listLIZJ.iterator();
                    while (it.hasNext()) {
                        arrayList.add(LongerVideoProxyService.landscapeService().createLandscapeFeedItem((Aweme) it.next()));
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C2262601DaR LJ(int r22) {
                /*
                    r21 = this;
                    r0 = 1
                    r6 = r22
                    if (r6 != r0) goto L87
                    r9 = 20
                L7:
                    r1 = r21
                    if (r6 != r0) goto L13
                    long r4 = r1.LJIIIIZZ
                    r0 = 1000(0x3e8, float:1.401E-42)
                    long r2 = (long) r0
                    long r4 = r4 + r2
                    r1.LJIIIIZZ = r4
                L13:
                    r2 = 2
                    if (r6 != r2) goto L80
                    com.ss.android.ugc.aweme.feed.model.FeedItemList r0 = r1.LJI
                    if (r0 == 0) goto L80
                    long r16 = r0.getMinCursor()
                L1e:
                    long r18 = java.lang.System.currentTimeMillis()
                L22:
                    X.1DaR r3 = new X.1DaR
                    java.lang.String r2 = r1.LIZIZ
                    if (r2 == 0) goto L2f
                    int r0 = r2.hashCode()
                    switch(r0) {
                        case -1741312354: goto L75;
                        case -1005512447: goto L6f;
                        case 3321751: goto L65;
                        case 1955610360: goto L5a;
                        default: goto L2f;
                    }
                L2f:
                    r4 = 0
                L30:
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LIZ
                    r11 = 0
                    if (r0 == 0) goto L58
                    java.lang.String r5 = r0.getAuthorUid()
                L39:
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LIZ
                    if (r0 == 0) goto L56
                    com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
                    if (r0 == 0) goto L56
                    java.lang.String r6 = r0.getSecUid()
                L47:
                    long r7 = r1.LJIIIIZZ
                    com.ss.android.ugc.aweme.feed.model.FeedItemList r10 = r1.LJI
                    r12 = 0
                    java.lang.String r13 = r1.LJII
                    r14 = -1
                    r20 = r12
                    r3.<init>(r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r16, r18, r20)
                    return r3
                L56:
                    r6 = r11
                    goto L47
                L58:
                    r5 = r11
                    goto L39
                L5a:
                    java.lang.String r0 = "privacy_album"
                    boolean r0 = r2.equals(r0)
                    if (r0 == 0) goto L2f
                    r4 = 10
                    goto L30
                L65:
                    java.lang.String r0 = "like"
                    boolean r0 = r2.equals(r0)
                    if (r0 == 0) goto L2f
                    r4 = 2
                    goto L30
                L6f:
                    java.lang.String r0 = "output"
                    r2.equals(r0)
                    goto L2f
                L75:
                    java.lang.String r0 = "collection"
                    boolean r0 = r2.equals(r0)
                    if (r0 == 0) goto L2f
                    r4 = 16
                    goto L30
                L80:
                    r16 = -1
                    if (r6 == r2) goto L1e
                    r18 = -1
                    goto L22
                L87:
                    r9 = 12
                    goto L7
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1220840hlX.LJ(int):X.1DaR");
            }

            /* JADX WARN: Removed duplicated region for block: B:113:0x0224  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x00c4  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00d4  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0113  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x01a2  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x01a5  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.ss.android.ugc.aweme.feed.model.FeedItemList LIZLLL(int r23, X.C2262601DaR r24) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 557
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1220840hlX.LIZLLL(int, X.1DaR):com.ss.android.ugc.aweme.feed.model.FeedItemList");
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                long createTime;
                Aweme aweme2;
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                this.LIZ = aweme;
                this.LIZIZ = str;
                this.LIZJ = list;
                this.LIZLLL = enterFrom;
                this.LJ = z;
                this.LJFF = z2;
                this.LJII = "2";
                if (list != 0 && (aweme2 = (Aweme) CollectionsKt___CollectionsKt.last((List) list)) != null) {
                    createTime = aweme2.getCreateTime();
                } else if (aweme != null) {
                    createTime = aweme.getCreateTime();
                } else {
                    createTime = 0;
                }
                this.LJIIIIZZ = createTime * 1000;
            }
        };
    }
}
