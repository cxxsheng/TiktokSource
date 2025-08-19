package com.ss.android.ugc.aweme.ml.video.channel.newarch.layout;

import X.C1B4Q;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout.ElementPacker;
import com.ss.android.ugc.aweme.experiment.JXNewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CacheSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLFirstVideoCardPreloadExperiments;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheFromType;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes42.dex */
public final class MLChannelLayoutConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(476));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(475));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(472));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(558));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(473));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(474));

    public static C1B4Q LIZ() {
        return (C1B4Q) LIZ.getValue();
    }

    public static C1B4Q LIZIZ(LayoutStrategySource source) {
        C1B4Q c1b4q;
        Intrinsics.checkNotNullParameter(source, "source");
        int iLIZ = PageLayoutSetting.LIZLLL().LIZ();
        if (iLIZ == 2) {
            c1b4q = new C1B4Q() { // from class: X.1B4e
                public final int LIZLLL = 4;

                @Override // X.C1B4Q
                public final int LJIIJJI() {
                    return this.LIZLLL;
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy
                public final List<ElementPacker> LIZJ() {
                    return CollectionsKt__CollectionsKt.emptyList();
                }

                @Override // X.C1B4Q
                public final List<C2Model> LJIIL() {
                    int screenWidth = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
                    ArrayList arrayList = new ArrayList();
                    int i = 0;
                    do {
                        C1B7R c1b7r = new C1B7R(0.5625f);
                        c1b7r.b = Integer.valueOf(screenWidth);
                        arrayList.add(c1b7r);
                        i++;
                    } while (i < 4);
                    return arrayList;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C1B4Q
                public final List<Aweme> LJI(List<? extends Aweme> awemeList) {
                    Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                    Iterator it = awemeList.iterator();
                    while (it.hasNext()) {
                        C1702050uHg.LIZJ((Aweme) it.next(), ProfileManager.VERSION);
                    }
                    return awemeList;
                }

                @Override // X.C1B4Q
                public final List<Aweme> LJIIIZ(List<? extends Aweme> awemes, CacheFromType fromType) {
                    Intrinsics.checkNotNullParameter(awemes, "awemes");
                    Intrinsics.checkNotNullParameter(fromType, "fromType");
                    List<Aweme> listLJIIIZ = super.LJIIIZ(awemes, fromType);
                    if (MLFirstVideoCardPreloadExperiments.LIZ()) {
                        Iterator<T> it = listLJIIIZ.iterator();
                        while (it.hasNext()) {
                            CardUIUtilsKt.LJII((Aweme) it.next());
                        }
                    }
                    return listLJIIIZ;
                }
            };
        } else if (iLIZ == 3) {
            c1b4q = new C1B4Q() { // from class: X.1B4b
                public final int LIZLLL = 8;

                @Override // X.C1B4Q
                public final int LJIIJJI() {
                    return this.LIZLLL;
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy
                public final List<ElementPacker> LIZJ() {
                    return CollectionsKt__CollectionsKt.emptyList();
                }

                @Override // X.C1B4Q
                public final List<C2Model> LJIIL() {
                    ArrayList arrayList = new ArrayList();
                    int i = 0;
                    if (!C1B5F.LIZIZ()) {
                        if (!JXNewUserFirstLaunchOptAB.LIZIZ()) {
                            arrayList.add(new C1B7R(1.3333334f));
                            arrayList.add(new C1B7R(0.75f));
                            arrayList.add(new C1B7R(0.75f));
                            arrayList.add(new C1B7R(1.3333334f));
                            do {
                                arrayList.add(new C1B7R(0.75f));
                                i++;
                            } while (i < 4);
                        }
                    } else {
                        do {
                            arrayList.add(new C1B7R(1.3333334f));
                            arrayList.add(new C1B7R(0.75f));
                            arrayList.add(new C1B7R(1.3333334f));
                            arrayList.add(new C1B7R(0.75f));
                            i++;
                        } while (i < 6);
                    }
                    return arrayList;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C1B4Q
                public final List<Aweme> LJI(List<? extends Aweme> awemeList) {
                    Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                    Iterator it = awemeList.iterator();
                    while (it.hasNext()) {
                        C1702050uHg.LIZJ((Aweme) it.next(), GeckoXAdapter.INVALID_BUCKET_ID);
                    }
                    return awemeList;
                }
            };
        } else if (iLIZ == 0) {
            c1b4q = new C1B4Q() { // from class: X.1B4a
                public boolean LIZLLL = true;
                public Aweme LJ;
                public final int LJFF;

                @Override // X.C1B4Q
                public final int LJIIJJI() {
                    return this.LJFF;
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy
                public final void LIZIZ() {
                    this.LIZLLL = true;
                    super.LIZIZ();
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy
                public final List<ElementPacker> LIZJ() {
                    return CollectionsKt__CollectionsJVMKt.listOf(new C2203111B4g());
                }

                {
                    int i;
                    if (IPadUIService.LIZ.getInstance().isPad()) {
                        i = 18;
                    } else {
                        i = 6;
                    }
                    this.LJFF = i;
                }

                @Override // X.C1B4Q
                public final List<C2Model> LJIIL() {
                    int i;
                    ArrayList arrayList = new ArrayList();
                    if (C1B5F.LIZIZ()) {
                        i = 24;
                    } else {
                        i = 8;
                    }
                    int i2 = 0;
                    do {
                        arrayList.add(new C1B7R(0.75f));
                        i2++;
                    } while (i2 < i);
                    return arrayList;
                }

                @Override // X.C1B4Q
                public final List<Aweme> LJFF(List<? extends Aweme> awemeList) {
                    Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                    List<Aweme> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) awemeList);
                    if (this.LIZLLL) {
                        this.LIZLLL = false;
                        Aweme aweme = this.LJ;
                        if (aweme != null) {
                            mutableList.add(0, aweme);
                        }
                    }
                    return mutableList;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C1B4Q
                public final List<Aweme> LJIIJ(List<? extends Aweme> awemes) {
                    Intrinsics.checkNotNullParameter(awemes, "awemes");
                    if (IPadUIService.LIZ.getInstance().LJ().LJIIIZ()) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : awemes) {
                            ChanFeedVideoStruct chanFeedVideoStruct = ((Aweme) obj).chanFeedVideo;
                            if (chanFeedVideoStruct != null && chanFeedVideoStruct.smallCardUrl != null) {
                                arrayList2.add(obj);
                            }
                        }
                        for (Aweme aweme : CollectionsKt___CollectionsKt.take(arrayList2, PageLayoutSetting.LJ())) {
                            ChanFeedVideoStruct chanFeedVideoStruct2 = aweme.chanFeedVideo;
                            if (chanFeedVideoStruct2 != null) {
                                chanFeedVideoStruct2.type = GeckoXAdapter.INVALID_BUCKET_ID;
                            }
                            arrayList.add(aweme);
                        }
                        return arrayList;
                    }
                    return awemes;
                }

                @Override // X.C1B4Q
                public final List<Aweme> LJI(List<? extends Aweme> awemeList) {
                    Object next;
                    String aid;
                    ChanFeedVideoStruct chanFeedVideoStruct;
                    Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                    ArrayList arrayList = new ArrayList();
                    if (this.LIZLLL) {
                        Iterator<T> it = awemeList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                Aweme aweme = (Aweme) next;
                                if (Intrinsics.areEqual(C1702050uHg.LIZIZ(aweme), ProfileManager.VERSION) && (chanFeedVideoStruct = aweme.chanFeedVideo) != null && chanFeedVideoStruct.bigCardUrl != null) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        this.LJ = (Aweme) next;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : awemeList) {
                            Aweme aweme2 = (Aweme) obj;
                            String aid2 = aweme2.getAid();
                            Aweme aweme3 = this.LJ;
                            if (aweme3 != null) {
                                aid = aweme3.getAid();
                            } else {
                                aid = null;
                            }
                            if (!Intrinsics.areEqual(aid2, aid) && !Intrinsics.areEqual(C1702050uHg.LIZIZ(aweme2), ProfileManager.VERSION)) {
                                arrayList2.add(obj);
                            }
                        }
                        arrayList.addAll(arrayList2);
                        return arrayList;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : awemeList) {
                        if (!Intrinsics.areEqual(C1702050uHg.LIZIZ((Aweme) obj2), ProfileManager.VERSION)) {
                            arrayList3.add(obj2);
                        }
                    }
                    arrayList.addAll(arrayList3);
                    return arrayList;
                }
            };
        } else if (iLIZ == 1) {
            c1b4q = new C1B4Q() { // from class: X.1B4c
                public Aweme LJ;
                public boolean LIZLLL = true;
                public final int LJFF = 5;

                @Override // X.C1B4Q
                public final int LJIIJJI() {
                    return this.LJFF;
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy
                public final void LIZIZ() {
                    super.LIZIZ();
                    this.LIZLLL = true;
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy
                public final List<ElementPacker> LIZJ() {
                    return CollectionsKt__CollectionsJVMKt.listOf(new C2203111B4g());
                }

                @Override // X.C1B4Q
                public final List<C2Model> LJIIL() {
                    int i;
                    int screenWidth = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
                    if (C1688500tvp.LIZ()) {
                        i = 9;
                    } else if (C1688500tvp.LIZIZ()) {
                        i = 13;
                    } else {
                        i = 6;
                    }
                    ArrayList arrayList = new ArrayList();
                    C1B7Q c1b7q = new C1B7Q();
                    c1b7q.b = Integer.valueOf(screenWidth);
                    arrayList.add(c1b7q);
                    int i2 = 0;
                    do {
                        arrayList.add(new C1B7R(0.75f));
                        i2++;
                    } while (i2 < i);
                    return arrayList;
                }

                @Override // X.C1B4Q
                public final List<Aweme> LJFF(List<? extends Aweme> awemeList) {
                    Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                    List<Aweme> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) awemeList);
                    if (this.LIZLLL) {
                        this.LIZLLL = false;
                        Aweme aweme = this.LJ;
                        if (aweme != null) {
                            C1702050uHg.LIZJ(aweme, ProfileManager.VERSION);
                            mutableList.add(0, aweme);
                        }
                    }
                    return mutableList;
                }

                @Override // X.C1B4Q
                public final boolean LJIIIIZZ(List<? extends Aweme> awemes) {
                    Intrinsics.checkNotNullParameter(awemes, "awemes");
                    if ((!awemes.isEmpty()) && C1688430tvi.LIZJ((Aweme) CollectionsKt___CollectionsKt.first((List) awemes))) {
                        return true;
                    }
                    return false;
                }

                @Override // X.C1B4Q
                public final List<Aweme> LJI(List<? extends Aweme> awemeList) {
                    Object next;
                    String aid;
                    ChanFeedVideoStruct chanFeedVideoStruct;
                    Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                    ArrayList arrayList = new ArrayList();
                    if (this.LIZLLL) {
                        Iterator<T> it = awemeList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                Aweme aweme = (Aweme) next;
                                if (Intrinsics.areEqual(C1702050uHg.LIZIZ(aweme), ProfileManager.VERSION) || ((chanFeedVideoStruct = aweme.chanFeedVideo) != null && chanFeedVideoStruct.bigCardUrl != null)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        this.LJ = (Aweme) next;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : awemeList) {
                            Aweme aweme2 = (Aweme) obj;
                            String aid2 = aweme2.getAid();
                            Aweme aweme3 = this.LJ;
                            if (aweme3 != null) {
                                aid = aweme3.getAid();
                            } else {
                                aid = null;
                            }
                            if (!Intrinsics.areEqual(aid2, aid) && !Intrinsics.areEqual(C1702050uHg.LIZIZ(aweme2), ProfileManager.VERSION)) {
                                arrayList2.add(obj);
                            }
                        }
                        arrayList.addAll(arrayList2);
                        return arrayList;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : awemeList) {
                        if (!Intrinsics.areEqual(C1702050uHg.LIZIZ((Aweme) obj2), ProfileManager.VERSION)) {
                            arrayList3.add(obj2);
                        }
                    }
                    arrayList.addAll(arrayList3);
                    return arrayList;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C1B4Q
                public final List<Aweme> LJIIJ(List<? extends Aweme> awemes) {
                    Object next;
                    String aid;
                    ChanFeedVideoStruct chanFeedVideoStruct;
                    Intrinsics.checkNotNullParameter(awemes, "awemes");
                    if (C1688500tvp.LIZJ()) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = awemes.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(C1702050uHg.LIZIZ((Aweme) next), ProfileManager.VERSION)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (next == null) {
                            Iterator it2 = awemes.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    ChanFeedVideoStruct chanFeedVideoStruct2 = ((Aweme) next).chanFeedVideo;
                                    if (chanFeedVideoStruct2 != null && chanFeedVideoStruct2.bigCardUrl != null) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                        }
                        Aweme aweme = (Aweme) next;
                        if (aweme != null) {
                            ChanFeedVideoStruct chanFeedVideoStruct3 = aweme.chanFeedVideo;
                            if (chanFeedVideoStruct3 != null) {
                                chanFeedVideoStruct3.type = ProfileManager.VERSION;
                            }
                            arrayList.add(aweme);
                            if (MLFirstVideoCardPreloadExperiments.LIZ()) {
                                CardUIUtilsKt.LJII(aweme);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : awemes) {
                            Aweme aweme2 = (Aweme) obj;
                            String aid2 = aweme2.getAid();
                            if (aweme != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            if (!Intrinsics.areEqual(aid2, aid) && (chanFeedVideoStruct = aweme2.chanFeedVideo) != null && chanFeedVideoStruct.smallCardUrl != null) {
                                arrayList2.add(obj);
                            }
                        }
                        for (Aweme aweme3 : CollectionsKt___CollectionsKt.take(arrayList2, PageLayoutSetting.LJ() - 1)) {
                            ChanFeedVideoStruct chanFeedVideoStruct4 = aweme3.chanFeedVideo;
                            if (chanFeedVideoStruct4 != null) {
                                chanFeedVideoStruct4.type = GeckoXAdapter.INVALID_BUCKET_ID;
                            }
                            arrayList.add(aweme3);
                        }
                        return arrayList;
                    }
                    return awemes;
                }

                /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
                
                    r2 = r9.iterator();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:15:0x004a, code lost:
                
                    if (r2.hasNext() == false) goto L59;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
                
                    r6 = r2.next();
                    r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
                
                    if (com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LIZLLL(r1) == false) goto L63;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
                
                    r0 = r1.chanFeedVideo;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
                
                    if (r0 == null) goto L64;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
                
                    if (r0.bigCardUrl == null) goto L65;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:42:0x00a9, code lost:
                
                    r6 = null;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C1B4Q
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> LJIIIZ(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r11, com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheFromType r12) {
                    /*
                        r10 = this;
                        java.lang.String r0 = "awemes"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                        java.lang.String r0 = "fromType"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                        java.util.ArrayList r4 = new java.util.ArrayList
                        r4.<init>()
                        X.1B4l r0 = com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt.LIZ()
                        int r1 = r0.LJIL()
                        r0 = 4
                        if (r1 != r0) goto Lab
                        r9 = r11
                    L1b:
                        java.util.Iterator r2 = r9.iterator()
                    L1f:
                        boolean r0 = r2.hasNext()
                        java.lang.String r3 = "1"
                        r8 = 1
                        r7 = 0
                        if (r0 == 0) goto L42
                        java.lang.Object r6 = r2.next()
                        r1 = r6
                        com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
                        boolean r0 = com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LIZLLL(r1)
                        if (r0 == 0) goto L1f
                        java.lang.String r0 = X.C1702050uHg.LIZIZ(r1)
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
                        if (r0 == 0) goto L1f
                        if (r6 != 0) goto L61
                    L42:
                        java.util.Iterator r2 = r9.iterator()
                    L46:
                        boolean r0 = r2.hasNext()
                        if (r0 == 0) goto La9
                        java.lang.Object r6 = r2.next()
                        r1 = r6
                        com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
                        boolean r0 = com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LIZLLL(r1)
                        if (r0 == 0) goto L46
                        com.ss.ugc.aweme.ChanFeedVideoStruct r0 = r1.chanFeedVideo
                        if (r0 == 0) goto L46
                        com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.bigCardUrl
                        if (r0 == 0) goto L46
                    L61:
                        com.ss.android.ugc.aweme.feed.model.Aweme r6 = (com.ss.android.ugc.aweme.feed.model.Aweme) r6
                        if (r6 == 0) goto L77
                        com.ss.ugc.aweme.ChanFeedVideoStruct r0 = r6.chanFeedVideo
                        if (r0 == 0) goto L6b
                        r0.type = r3
                    L6b:
                        r4.add(r6)
                        boolean r0 = com.ss.android.ugc.aweme.ml.video.channel.experiment.MLFirstVideoCardPreloadExperiments.LIZ()
                        if (r0 == 0) goto L77
                        com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LJII(r6)
                    L77:
                        java.util.ArrayList r5 = new java.util.ArrayList
                        r5.<init>()
                        java.util.Iterator r3 = r9.iterator()
                    L80:
                        boolean r0 = r3.hasNext()
                        if (r0 == 0) goto Lb1
                        java.lang.Object r2 = r3.next()
                        r1 = r2
                        com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
                        boolean r0 = com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LIZLLL(r1)
                        if (r0 == 0) goto L80
                        java.lang.String r1 = r1.getAid()
                        if (r6 == 0) goto La7
                        java.lang.String r0 = r6.getAid()
                    L9d:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 != 0) goto L80
                        r5.add(r2)
                        goto L80
                    La7:
                        r0 = r7
                        goto L9d
                    La9:
                        r6 = r7
                        goto L61
                    Lab:
                        java.util.List r9 = X.C1B4Q.LJIILIIL(r11)
                        goto L1b
                    Lb1:
                        int r0 = com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting.LJ()
                        int r0 = r0 - r8
                        java.util.List r0 = kotlin.collections.CollectionsKt.take(r5, r0)
                        java.util.Iterator r3 = r0.iterator()
                    Lbe:
                        boolean r0 = r3.hasNext()
                        if (r0 == 0) goto Ld6
                        java.lang.Object r2 = r3.next()
                        com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
                        com.ss.ugc.aweme.ChanFeedVideoStruct r1 = r2.chanFeedVideo
                        if (r1 == 0) goto Ld2
                        java.lang.String r0 = "-1"
                        r1.type = r0
                    Ld2:
                        r4.add(r2)
                        goto Lbe
                    Ld6:
                        return r11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2203071B4c.LJIIIZ(java.util.List, com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheFromType):java.util.List");
                }
            };
        } else if (iLIZ == 4) {
            c1b4q = new C1B4Q() { // from class: X.1B4S
                public boolean LIZLLL = true;
                public final int LJ = 8;

                @Override // X.C1B4Q
                public final int LJIIJJI() {
                    return this.LJ;
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy
                public final void LIZIZ() {
                    super.LIZIZ();
                    this.LIZLLL = true;
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy
                public final List<ElementPacker> LIZJ() {
                    return CollectionsKt__CollectionsKt.emptyList();
                }

                @Override // X.C1B4Q
                public final List<C2Model> LJIIL() {
                    int screenWidth = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
                    ArrayList arrayList = new ArrayList();
                    C1B7Q c1b7q = new C1B7Q();
                    c1b7q.b = Integer.valueOf(screenWidth);
                    arrayList.add(c1b7q);
                    arrayList.add(new C1B7R(1.3333334f));
                    arrayList.add(new C1B7R(0.75f));
                    arrayList.add(new C1B7R(0.75f));
                    arrayList.add(new C1B7R(1.3333334f));
                    int i = 0;
                    do {
                        arrayList.add(new C1B7R(0.75f));
                        i++;
                    } while (i < 3);
                    return arrayList;
                }

                @Override // X.C1B4Q
                public final boolean LJIIIIZZ(List<? extends Aweme> awemes) {
                    boolean zLIZJ;
                    Intrinsics.checkNotNullParameter(awemes, "awemes");
                    Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) awemes);
                    if (aweme != null) {
                        zLIZJ = C1688430tvi.LIZJ(aweme);
                    } else {
                        zLIZJ = false;
                    }
                    boolean zLIZIZ = CacheSetting.LIZ().LIZIZ();
                    if (!zLIZJ && !zLIZIZ) {
                        return false;
                    }
                    return true;
                }

                @Override // X.C1B4Q
                public final List<Aweme> LJI(List<? extends Aweme> awemeList) {
                    String str;
                    Intrinsics.checkNotNullParameter(awemeList, "awemeList");
                    if (awemeList.isEmpty()) {
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                    Iterator<T> it = awemeList.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        String str2 = GeckoXAdapter.INVALID_BUCKET_ID;
                        if (!zHasNext) {
                            break;
                        }
                        Aweme aweme = (Aweme) it.next();
                        ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
                        if (chanFeedVideoStruct != null && (str = chanFeedVideoStruct.type) != null) {
                            str2 = str;
                        }
                        aweme.putOtherParams("ML_VIDEO_ORIGIN_TYPE", str2);
                    }
                    ArrayList arrayList = new ArrayList();
                    Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.first((List) awemeList);
                    if (this.LIZLLL && Intrinsics.areEqual(C1702050uHg.LIZIZ(aweme2), ProfileManager.VERSION)) {
                        arrayList.add(aweme2);
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : awemeList) {
                            if (!Intrinsics.areEqual(((Aweme) obj).getAid(), aweme2.getAid())) {
                                arrayList2.add(obj);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            Aweme aweme3 = (Aweme) it2.next();
                            C1702050uHg.LIZJ(aweme3, GeckoXAdapter.INVALID_BUCKET_ID);
                            arrayList3.add(aweme3);
                        }
                        arrayList.addAll(arrayList3);
                    } else {
                        ArrayList arrayList4 = new ArrayList();
                        for (Aweme aweme4 : awemeList) {
                            if (Intrinsics.areEqual(C1702050uHg.LIZ(aweme4), ProfileManager.VERSION)) {
                                C1702050uHg.LIZJ(aweme4, GeckoXAdapter.INVALID_BUCKET_ID);
                                ChanFeedVideoStruct chanFeedVideoStruct2 = aweme4.chanFeedVideo;
                                if (chanFeedVideoStruct2 == null || chanFeedVideoStruct2.smallCardUrl == null) {
                                    C1B47.LIZ(18, Integer.valueOf(aweme4.getAwemeType()), aweme4.getAid());
                                } else {
                                    arrayList4.add(aweme4);
                                }
                            } else if (aweme4 != null) {
                                arrayList4.add(aweme4);
                            }
                        }
                        arrayList.addAll(arrayList4);
                    }
                    this.LIZLLL = false;
                    return arrayList;
                }

                @Override // X.C1B4Q
                public final List<Aweme> LJIIIZ(List<? extends Aweme> awemes, CacheFromType fromType) {
                    String strLIZIZ;
                    ChanFeedVideoStruct chanFeedVideoStruct;
                    Intrinsics.checkNotNullParameter(awemes, "awemes");
                    Intrinsics.checkNotNullParameter(fromType, "fromType");
                    List<Aweme> listLJIIIZ = super.LJIIIZ(awemes, fromType);
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIZ, 10));
                    for (Aweme aweme : listLJIIIZ) {
                        String strLIZ = C1702050uHg.LIZ(aweme);
                        if (!Intrinsics.areEqual(strLIZ, C1702050uHg.LIZIZ(aweme)) && (chanFeedVideoStruct = aweme.chanFeedVideo) != null) {
                            chanFeedVideoStruct.type = strLIZ;
                        }
                        arrayList.add(aweme);
                    }
                    if (fromType == CacheFromType.FILTER_REPEAT) {
                        Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                        if (aweme2 != null) {
                            strLIZIZ = C1702050uHg.LIZIZ(aweme2);
                        } else {
                            strLIZIZ = null;
                        }
                        if (!Intrinsics.areEqual(strLIZIZ, ProfileManager.VERSION)) {
                            return CollectionsKt__CollectionsKt.emptyList();
                        }
                    }
                    return arrayList;
                }
            };
        } else {
            c1b4q = new C1B4Q() { // from class: X.1B4d
                public final int LIZLLL = 5;

                @Override // X.C1B4Q
                public final int LJIIJJI() {
                    return this.LIZLLL;
                }

                @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy
                public final List<ElementPacker> LIZJ() {
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new ElementPacker[]{new ElementPacker() { // from class: X.1B4f
                        public final int LIZIZ;
                        public final KClass<? extends ElementPacker> LIZJ;
                        public final boolean LIZLLL;

                        @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout.ElementPacker
                        public final boolean LIZJ() {
                            return this.LIZLLL;
                        }

                        @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout.ElementPacker
                        public final KClass<? extends ElementPacker> LIZLLL() {
                            return this.LIZJ;
                        }

                        @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout.ElementPacker
                        public final int LJ() {
                            return this.LIZIZ;
                        }

                        @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout.ElementPacker
                        public final void LJFF() {
                            C1B47.LIZ(2, null, "");
                        }

                        {
                            int i;
                            if (PageLayoutSetting.LIZLLL().LIZ() == -1) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            this.LIZIZ = i;
                            this.LIZJ = Reflection.getOrCreateKotlinClass(C2203111B4g.class);
                            this.LIZLLL = true;
                        }

                        @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout.ElementPacker
                        public final boolean LIZIZ(Aweme item) {
                            Intrinsics.checkNotNullParameter(item, "item");
                            return Intrinsics.areEqual(C1702050uHg.LIZIZ(item), ProfileManager.VERSION);
                        }

                        @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout.ElementPacker
                        public final void LJI(Aweme item) {
                            Intrinsics.checkNotNullParameter(item, "item");
                            if (!C942350aWM.LJ(item)) {
                                C1B47.LIZ(1, null, "");
                                C1702050uHg.LIZJ(item, ProfileManager.VERSION);
                                AwemeService.LJIJI().LLIIIZ(item);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.layout.ElementPacker
                        public final boolean LIZ(Aweme item) {
                            ChanFeedVideoStruct chanFeedVideoStruct;
                            int iIntValue;
                            int iIntValue2;
                            int width;
                            int height;
                            UrlModel urlModel;
                            Integer height2;
                            UrlModel urlModel2;
                            Integer width2;
                            Intrinsics.checkNotNullParameter(item, "item");
                            if (C942350aWM.LJ(item) || (chanFeedVideoStruct = item.chanFeedVideo) == null || chanFeedVideoStruct.bigCardUrl == null) {
                                return false;
                            }
                            if (chanFeedVideoStruct != null && (urlModel2 = chanFeedVideoStruct.bigCardUrl) != null && (width2 = urlModel2.getWidth()) != null) {
                                iIntValue = width2.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            ChanFeedVideoStruct chanFeedVideoStruct2 = item.chanFeedVideo;
                            if (chanFeedVideoStruct2 != null && (urlModel = chanFeedVideoStruct2.bigCardUrl) != null && (height2 = urlModel.getHeight()) != null) {
                                iIntValue2 = height2.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            if (iIntValue <= iIntValue2) {
                                return false;
                            }
                            Video video = item.getVideo();
                            if (video != null) {
                                width = video.getWidth();
                            } else {
                                width = 0;
                            }
                            Video video2 = item.getVideo();
                            if (video2 != null) {
                                height = video2.getHeight();
                            } else {
                                height = 0;
                            }
                            if (width < height) {
                                return false;
                            }
                            return true;
                        }
                    }, new C2203111B4g()});
                }

                @Override // X.C1B4Q
                public final List<C2Model> LJIIL() {
                    int screenWidth = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
                    ArrayList arrayList = new ArrayList();
                    C1B7Q c1b7q = new C1B7Q();
                    c1b7q.b = Integer.valueOf(screenWidth);
                    arrayList.add(c1b7q);
                    int i = 0;
                    do {
                        arrayList.add(new C1B7R(0.75f));
                        i++;
                    } while (i < 6);
                    return arrayList;
                }

                @Override // X.C1B4Q
                public final int LJII() {
                    int size;
                    Object next;
                    int iLJ;
                    LinkedBlockingQueue<Aweme> linkedBlockingQueue;
                    Iterator<T> it = LIZLLL().iterator();
                    while (true) {
                        size = 0;
                        if (it.hasNext()) {
                            next = it.next();
                            if (next.getClass() == C2203111B4g.class) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    ElementPacker elementPacker = (ElementPacker) next;
                    if (elementPacker != null && (linkedBlockingQueue = elementPacker.LIZ) != null) {
                        size = linkedBlockingQueue.size();
                    }
                    if (PageLayoutSetting.LIZLLL().LJ() <= 0) {
                        iLJ = 1;
                    } else {
                        iLJ = PageLayoutSetting.LIZLLL().LJ();
                    }
                    return (size / iLJ) + 1;
                }

                @Override // X.C1B4Q
                public final boolean LJIIIIZZ(List<? extends Aweme> awemes) {
                    Intrinsics.checkNotNullParameter(awemes, "awemes");
                    if ((!awemes.isEmpty()) && C1688430tvi.LIZJ((Aweme) CollectionsKt___CollectionsKt.first((List) awemes))) {
                        return true;
                    }
                    return false;
                }

                /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
                
                    r3 = r10.iterator();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
                
                    if (r3.hasNext() == false) goto L63;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
                
                    r2 = r3.next();
                    r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:17:0x005a, code lost:
                
                    if (com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt.LIZLLL(r1) == false) goto L67;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
                
                    r0 = r1.chanFeedVideo;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
                
                    if (r0 == null) goto L68;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
                
                    if (r0.bigCardUrl == null) goto L69;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
                
                    r8 = r2;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
                
                    r6 = r8;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r6v0 */
                /* JADX WARN: Type inference failed for: r6v2 */
                /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
                @Override // X.C1B4Q
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> LJIIIZ(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r10, com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheFromType r11) {
                    /*
                        Method dump skipped, instructions count: 314
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2203081B4d.LJIIIZ(java.util.List, com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheFromType):java.util.List");
                }
            };
        }
        c1b4q.LIZJ = source;
        return c1b4q;
    }
}
