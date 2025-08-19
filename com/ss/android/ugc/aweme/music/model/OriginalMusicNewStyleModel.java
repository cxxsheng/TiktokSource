package com.ss.android.ugc.aweme.music.model;

import X.AbstractC1023460cdB;
import X.C1008460cEz;
import X.C10W6;
import X.C1337670kny;
import X.C931360aEd;
import X.InterfaceC410620Fwf;
import android.os.Message;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.musicdsp.FoldMusicInfo;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class OriginalMusicNewStyleModel extends AbstractC1023460cdB<MDMediaStruct, OriginalMusicList> {
    public static final Companion Companion = new Companion();
    public MDMediaStruct mCurrExpendFoldMusic;
    public MDMediaStruct mCurrInPlayListFoldMusic;
    public PerformanceInfoList performanceInfo;
    public final MusicModelChartMergeHelper mChartMergeHelper = new MusicModelChartMergeHelper();
    public List<FoldMediaLoadOption> mOptions = CollectionsKt__CollectionsJVMKt.listOf(new FoldMediaLoadOption(1, 0, 10));

    public static final class Companion {
    }

    @Override // X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        return false;
    }

    public final PerformanceInfoList LJIILIIL() {
        return this.performanceInfo;
    }

    @Override // X.C0G80
    public final Object getData() {
        return this.mData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        MediaPageStruct mediaPageStruct;
        Integer hasMore;
        MediaPageStruct mediaPageStruct2;
        Integer hasMore2;
        OriginalMusicList originalMusicList = (OriginalMusicList) this.mData;
        if (originalMusicList != null && (mediaPageStruct2 = originalMusicList.foldMediaList) != null && (hasMore2 = mediaPageStruct2.getHasMore()) != null && hasMore2.intValue() == 1) {
            return true;
        }
        OriginalMusicList originalMusicList2 = (OriginalMusicList) this.mData;
        if (originalMusicList2 != null && (mediaPageStruct = originalMusicList2.foldCooperationMediaList) != null && (hasMore = mediaPageStruct.getHasMore()) != null && hasMore.intValue() == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    @Override // X.AbstractC1023460cdB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.musicdsp.MDMediaStruct> getItems() {
        /*
            r10 = this;
            T r0 = r10.mData
            com.ss.android.ugc.aweme.music.model.OriginalMusicList r0 = (com.ss.android.ugc.aweme.music.model.OriginalMusicList) r0
            r8 = 0
            if (r0 != 0) goto L8
            return r8
        L8:
            com.ss.android.ugc.aweme.music.model.MusicModelChartMergeHelper r2 = r10.mChartMergeHelper
            com.ss.android.ugc.aweme.music.model.MediaPageStruct r0 = r0.foldMediaList
            if (r0 == 0) goto L6d
            java.util.List r5 = r0.getMediaList()
        L12:
            T r0 = r10.mData
            com.ss.android.ugc.aweme.music.model.OriginalMusicList r0 = (com.ss.android.ugc.aweme.music.model.OriginalMusicList) r0
            if (r0 == 0) goto L6a
            java.util.List<com.ss.android.ugc.aweme.music.model.FoldMediaStruct> r1 = r0.foldChartMediaList
            com.ss.android.ugc.aweme.music.model.MediaPageStruct r0 = r0.foldCooperationMediaList
            if (r0 == 0) goto L6b
            java.util.List r9 = r0.getMediaList()
        L22:
            r2.getClass()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            if (r5 == 0) goto Lf0
            r4 = 1
            r3 = 0
            if (r1 == 0) goto L76
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r2 = r1.iterator()
        L39:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6f
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.music.model.FoldMediaStruct r0 = (com.ss.android.ugc.aweme.music.model.FoldMediaStruct) r0
            com.ss.android.ugc.aweme.musicdsp.MDMediaStruct r0 = r0.getMainMedia()
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.musicdsp.MDMusic r0 = r0.getMusic()
            if (r0 == 0) goto L39
            java.util.List r0 = r0.getMusicChartRanks()
            if (r0 == 0) goto L39
            java.lang.Object r0 = r0.get(r3)
            com.ss.android.ugc.aweme.music.model.MusicChartRankInfo r0 = (com.ss.android.ugc.aweme.music.model.MusicChartRankInfo) r0
            if (r0 == 0) goto L39
            boolean r0 = r0.checkInfo()
            if (r0 != r4) goto L39
            r8.add(r1)
            goto L39
        L6a:
            r1 = r8
        L6b:
            r9 = r8
            goto L22
        L6d:
            r5 = r8
            goto L12
        L6f:
            java.util.List r0 = com.ss.android.ugc.aweme.music.model.MusicModelChartMergeHelper.LIZIZ(r8)
            r7.addAll(r0)
        L76:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r5.iterator()
        L7f:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lab
            java.lang.Object r4 = r5.next()
            r3 = r4
            com.ss.android.ugc.aweme.music.model.FoldMediaStruct r3 = (com.ss.android.ugc.aweme.music.model.FoldMediaStruct) r3
            if (r8 == 0) goto La7
            java.util.Iterator r2 = r8.iterator()
        L92:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La7
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.music.model.FoldMediaStruct r0 = (com.ss.android.ugc.aweme.music.model.FoldMediaStruct) r0
            boolean r0 = com.ss.android.ugc.aweme.music.model.MusicModelChartMergeHelper.LIZ(r0, r3)
            if (r0 == 0) goto L92
            if (r1 != 0) goto L7f
        La7:
            r6.add(r4)
            goto L7f
        Lab:
            java.util.List r0 = com.ss.android.ugc.aweme.music.model.MusicModelChartMergeHelper.LIZIZ(r6)
            r7.addAll(r0)
            if (r9 == 0) goto Lf0
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r9.iterator()
        Lbd:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Le9
            java.lang.Object r4 = r5.next()
            r3 = r4
            com.ss.android.ugc.aweme.music.model.FoldMediaStruct r3 = (com.ss.android.ugc.aweme.music.model.FoldMediaStruct) r3
            if (r8 == 0) goto Le5
            java.util.Iterator r2 = r8.iterator()
        Ld0:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Le5
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.music.model.FoldMediaStruct r0 = (com.ss.android.ugc.aweme.music.model.FoldMediaStruct) r0
            boolean r0 = com.ss.android.ugc.aweme.music.model.MusicModelChartMergeHelper.LIZ(r0, r3)
            if (r0 == 0) goto Ld0
            if (r1 != 0) goto Lbd
        Le5:
            r6.add(r4)
            goto Lbd
        Le9:
            java.util.List r0 = com.ss.android.ugc.aweme.music.model.MusicModelChartMergeHelper.LIZIZ(r6)
            r7.addAll(r0)
        Lf0:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.model.OriginalMusicNewStyleModel.getItems():java.util.List");
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 3) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        Object obj2 = params[2];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        LJIIJJI((String) obj, (String) obj2, this.mOptions);
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Object obj;
        resetLoadingStatus(message);
        Object obj2 = null;
        if (message != null) {
            obj = message.obj;
        } else {
            obj = null;
        }
        if (obj instanceof Exception) {
            Object obj3 = message.obj;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type java.lang.Exception");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj3);
            List<InterfaceC410620Fwf> list = this.mNotifyListeners;
            if (list != null) {
                for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                    Object obj4 = message.obj;
                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type java.lang.Exception");
                    interfaceC410620Fwf.onFailed((Exception) obj4);
                }
                return;
            }
            return;
        }
        if (!needInterceptHandleData()) {
            if (message != null) {
                obj2 = message.obj;
            }
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.model.OriginalMusicList");
            handleData((OriginalMusicList) obj2);
            List<InterfaceC410620Fwf> list2 = this.mNotifyListeners;
            if (list2 != null) {
                Iterator<InterfaceC410620Fwf> it = list2.iterator();
                while (it.hasNext()) {
                    it.next().onSuccess();
                }
            }
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        List<MDMediaStruct> items = getItems();
        if (items != null && ((ArrayList) items).isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Object obj = params[1];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = params[2];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            LJIIJJI((String) obj, (String) obj2, this.mOptions);
            return;
        }
        this.performanceInfo = null;
        this.mOptions = CollectionsKt__CollectionsKt.listOf((Object[]) new FoldMediaLoadOption[]{new FoldMediaLoadOption(1, 0, 10), new FoldMediaLoadOption(3, 0, 10)});
        Object obj3 = params[1];
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
        Object obj4 = params[2];
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
        LJIIJJI((String) obj3, (String) obj4, this.mOptions);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJJ(MDMediaStruct mDMediaStruct) {
        boolean z;
        String foldMusicType;
        OriginalMusicList originalMusicList;
        MediaPageStruct mediaPageStruct;
        List<FoldMediaStruct> mediaList;
        FoldMusicInfo foldMusicInfo;
        FoldMusicInfo foldMusicInfo2;
        List<FoldMediaStruct> list;
        FoldMusicInfo foldMusicInfo3;
        FoldMusicInfo foldMusicInfo4;
        MediaPageStruct mediaPageStruct2;
        List<FoldMediaStruct> mediaList2;
        FoldMusicInfo foldMusicInfo5;
        FoldMusicInfo foldMusicInfo6;
        FoldMusicInfo foldMusicInfo7;
        MDMediaStruct mDMediaStruct2;
        FoldMusicInfo foldMusicInfo8;
        FoldMusicInfo foldMusicInfo9 = mDMediaStruct.getFoldMusicInfo();
        if (foldMusicInfo9 != null && foldMusicInfo9.isExpend()) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        if (Intrinsics.areEqual(mDMediaStruct, this.mCurrInPlayListFoldMusic) && (mDMediaStruct2 = this.mCurrInPlayListFoldMusic) != null && (foldMusicInfo8 = mDMediaStruct2.getFoldMusicInfo()) != null && z2 == foldMusicInfo8.isExpend()) {
            return;
        }
        if (Intrinsics.areEqual(mDMediaStruct, this.mCurrInPlayListFoldMusic)) {
            MDMediaStruct mDMediaStruct3 = this.mCurrExpendFoldMusic;
            if (mDMediaStruct3 != null && (foldMusicInfo7 = mDMediaStruct3.getFoldMusicInfo()) != null) {
                foldMusicInfo7.setExpend(z2);
                return;
            }
            return;
        }
        FoldMusicInfo foldMusicInfo10 = mDMediaStruct.getFoldMusicInfo();
        if (foldMusicInfo10 != null) {
            foldMusicType = foldMusicInfo10.getFoldMusicType();
        } else {
            foldMusicType = null;
        }
        if (Intrinsics.areEqual(foldMusicType, "音乐")) {
            OriginalMusicList originalMusicList2 = (OriginalMusicList) this.mData;
            if (originalMusicList2 != null && (mediaPageStruct2 = originalMusicList2.foldMediaList) != null && (mediaList2 = mediaPageStruct2.getMediaList()) != null) {
                for (FoldMediaStruct foldMediaStruct : mediaList2) {
                    if (Intrinsics.areEqual(mDMediaStruct, foldMediaStruct.getMainMedia())) {
                        MDMediaStruct mDMediaStruct4 = this.mCurrExpendFoldMusic;
                        if (mDMediaStruct4 != null && (foldMusicInfo6 = mDMediaStruct4.getFoldMusicInfo()) != null) {
                            foldMusicInfo6.setExpend(false);
                        }
                        MDMediaStruct mainMedia = foldMediaStruct.getMainMedia();
                        if (mainMedia != null && (foldMusicInfo5 = mainMedia.getFoldMusicInfo()) != null) {
                            foldMusicInfo5.setExpend(z2);
                        }
                        this.mCurrExpendFoldMusic = foldMediaStruct.getMainMedia();
                    }
                }
            }
            OriginalMusicList originalMusicList3 = (OriginalMusicList) this.mData;
            if (originalMusicList3 == null || (list = originalMusicList3.foldChartMediaList) == null) {
                return;
            }
            for (FoldMediaStruct foldMediaStruct2 : list) {
                if (Intrinsics.areEqual(mDMediaStruct, foldMediaStruct2.getMainMedia())) {
                    MDMediaStruct mDMediaStruct5 = this.mCurrExpendFoldMusic;
                    if (mDMediaStruct5 != null && (foldMusicInfo4 = mDMediaStruct5.getFoldMusicInfo()) != null) {
                        foldMusicInfo4.setExpend(false);
                    }
                    MDMediaStruct mainMedia2 = foldMediaStruct2.getMainMedia();
                    if (mainMedia2 != null && (foldMusicInfo3 = mainMedia2.getFoldMusicInfo()) != null) {
                        foldMusicInfo3.setExpend(z2);
                    }
                    this.mCurrExpendFoldMusic = foldMediaStruct2.getMainMedia();
                }
            }
            return;
        }
        if (!Intrinsics.areEqual(foldMusicType, "合作") || (originalMusicList = (OriginalMusicList) this.mData) == null || (mediaPageStruct = originalMusicList.foldMediaList) == null || (mediaList = mediaPageStruct.getMediaList()) == null) {
            return;
        }
        for (FoldMediaStruct foldMediaStruct3 : mediaList) {
            if (Intrinsics.areEqual(mDMediaStruct, foldMediaStruct3.getMainMedia())) {
                MDMediaStruct mDMediaStruct6 = this.mCurrExpendFoldMusic;
                if (mDMediaStruct6 != null && (foldMusicInfo2 = mDMediaStruct6.getFoldMusicInfo()) != null) {
                    foldMusicInfo2.setExpend(false);
                }
                MDMediaStruct mainMedia3 = foldMediaStruct3.getMainMedia();
                if (mainMedia3 != null && (foldMusicInfo = mainMedia3.getFoldMusicInfo()) != null) {
                    foldMusicInfo.setExpend(z2);
                }
                this.mCurrExpendFoldMusic = foldMediaStruct3.getMainMedia();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIL(MDMediaStruct mDMediaStruct) {
        String foldMusicType;
        OriginalMusicList originalMusicList;
        MediaPageStruct mediaPageStruct;
        List<FoldMediaStruct> mediaList;
        FoldMusicInfo foldMusicInfo;
        List<FoldMediaStruct> list;
        FoldMusicInfo foldMusicInfo2;
        MediaPageStruct mediaPageStruct2;
        List<FoldMediaStruct> mediaList2;
        FoldMusicInfo foldMusicInfo3;
        FoldMusicInfo foldMusicInfo4;
        FoldMusicInfo foldMusicInfo5;
        FoldMusicInfo foldMusicInfo6;
        MDMediaStruct mDMediaStruct2;
        FoldMusicInfo foldMusicInfo7;
        if (mDMediaStruct != null && (foldMusicInfo6 = mDMediaStruct.getFoldMusicInfo()) != null && foldMusicInfo6.isMainData() && (mDMediaStruct2 = this.mCurrInPlayListFoldMusic) != null && (foldMusicInfo7 = mDMediaStruct2.getFoldMusicInfo()) != null) {
            foldMusicInfo7.setInPlayList(false);
        }
        if (Intrinsics.areEqual(mDMediaStruct, this.mCurrInPlayListFoldMusic)) {
            MDMediaStruct mDMediaStruct3 = this.mCurrInPlayListFoldMusic;
            if (mDMediaStruct3 != null && (foldMusicInfo5 = mDMediaStruct3.getFoldMusicInfo()) != null) {
                foldMusicInfo5.setInPlayList(true);
                return;
            }
            return;
        }
        if (mDMediaStruct != null && (foldMusicInfo4 = mDMediaStruct.getFoldMusicInfo()) != null) {
            foldMusicType = foldMusicInfo4.getFoldMusicType();
        } else {
            foldMusicType = null;
        }
        if (Intrinsics.areEqual(foldMusicType, "音乐")) {
            OriginalMusicList originalMusicList2 = (OriginalMusicList) this.mData;
            if (originalMusicList2 != null && (mediaPageStruct2 = originalMusicList2.foldMediaList) != null && (mediaList2 = mediaPageStruct2.getMediaList()) != null) {
                Iterator<T> it = mediaList2.iterator();
                while (it.hasNext()) {
                    List<MDMediaStruct> subMediaList = ((FoldMediaStruct) it.next()).getSubMediaList();
                    if (subMediaList != null) {
                        for (MDMediaStruct mDMediaStruct4 : subMediaList) {
                            if (Intrinsics.areEqual(mDMediaStruct, mDMediaStruct4)) {
                                MDMediaStruct mDMediaStruct5 = this.mCurrInPlayListFoldMusic;
                                if (mDMediaStruct5 != null && (foldMusicInfo3 = mDMediaStruct5.getFoldMusicInfo()) != null) {
                                    foldMusicInfo3.setInPlayList(false);
                                }
                                FoldMusicInfo foldMusicInfo8 = mDMediaStruct4.getFoldMusicInfo();
                                if (foldMusicInfo8 != null) {
                                    foldMusicInfo8.setInPlayList(true);
                                }
                                this.mCurrInPlayListFoldMusic = mDMediaStruct4;
                                return;
                            }
                        }
                    }
                }
            }
            OriginalMusicList originalMusicList3 = (OriginalMusicList) this.mData;
            if (originalMusicList3 != null && (list = originalMusicList3.foldChartMediaList) != null) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    List<MDMediaStruct> subMediaList2 = ((FoldMediaStruct) it2.next()).getSubMediaList();
                    if (subMediaList2 != null) {
                        for (MDMediaStruct mDMediaStruct6 : subMediaList2) {
                            if (Intrinsics.areEqual(mDMediaStruct, mDMediaStruct6)) {
                                MDMediaStruct mDMediaStruct7 = this.mCurrInPlayListFoldMusic;
                                if (mDMediaStruct7 != null && (foldMusicInfo2 = mDMediaStruct7.getFoldMusicInfo()) != null) {
                                    foldMusicInfo2.setInPlayList(false);
                                }
                                FoldMusicInfo foldMusicInfo9 = mDMediaStruct6.getFoldMusicInfo();
                                if (foldMusicInfo9 != null) {
                                    foldMusicInfo9.setInPlayList(true);
                                }
                                this.mCurrInPlayListFoldMusic = mDMediaStruct6;
                                return;
                            }
                        }
                    }
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(foldMusicType, "合作") && (originalMusicList = (OriginalMusicList) this.mData) != null && (mediaPageStruct = originalMusicList.foldCooperationMediaList) != null && (mediaList = mediaPageStruct.getMediaList()) != null) {
            Iterator<T> it3 = mediaList.iterator();
            while (it3.hasNext()) {
                List<MDMediaStruct> subMediaList3 = ((FoldMediaStruct) it3.next()).getSubMediaList();
                if (subMediaList3 != null) {
                    for (MDMediaStruct mDMediaStruct8 : subMediaList3) {
                        if (Intrinsics.areEqual(mDMediaStruct, mDMediaStruct8)) {
                            MDMediaStruct mDMediaStruct9 = this.mCurrInPlayListFoldMusic;
                            if (mDMediaStruct9 != null && (foldMusicInfo = mDMediaStruct9.getFoldMusicInfo()) != null) {
                                foldMusicInfo.setInPlayList(false);
                            }
                            FoldMusicInfo foldMusicInfo10 = mDMediaStruct8.getFoldMusicInfo();
                            if (foldMusicInfo10 != null) {
                                foldMusicInfo10.setInPlayList(true);
                            }
                            this.mCurrInPlayListFoldMusic = mDMediaStruct8;
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    @Override // X.C0G80
    /* renamed from: LJIILL, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleData(com.ss.android.ugc.aweme.music.model.OriginalMusicList r20) {
        /*
            Method dump skipped, instructions count: 1000
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.model.OriginalMusicNewStyleModel.handleData(com.ss.android.ugc.aweme.music.model.OriginalMusicList):void");
    }

    public final void LJIIJJI(final String str, final String str2, List<FoldMediaLoadOption> list) {
        if (C10W6.LJIIIZ()) {
            return;
        }
        final String strLJI = C931360aEd.LJI(list);
        if (strLJI == null) {
            strLJI = "";
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: com.ss.android.ugc.aweme.music.model.OriginalMusicNewStyleModel$fetchList$1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C1337670kny.LIZIZ.LJIIJ(str, str2, strLJI);
            }
        }, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIZILJ(String id, MusicModel.CollectionType type, boolean z) {
        int i;
        String str;
        boolean zAreEqual;
        List<FoldMediaStruct> list;
        MediaPageStruct mediaPageStruct;
        List<FoldMediaStruct> mediaList;
        MediaPageStruct mediaPageStruct2;
        List<FoldMediaStruct> mediaList2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == MusicModel.CollectionType.NOT_COLLECTED) {
            i = 0;
        } else {
            i = 1;
        }
        ArrayList arrayList = new ArrayList();
        OriginalMusicList originalMusicList = (OriginalMusicList) this.mData;
        if (originalMusicList != null && (mediaPageStruct2 = originalMusicList.foldMediaList) != null && (mediaList2 = mediaPageStruct2.getMediaList()) != null) {
            for (FoldMediaStruct foldMediaStruct : mediaList2) {
                MDMediaStruct mainMedia = foldMediaStruct.getMainMedia();
                if (mainMedia != null) {
                    arrayList.add(mainMedia);
                }
                List<MDMediaStruct> subMediaList = foldMediaStruct.getSubMediaList();
                if (subMediaList != null) {
                    arrayList.addAll(subMediaList);
                }
            }
        }
        OriginalMusicList originalMusicList2 = (OriginalMusicList) this.mData;
        if (originalMusicList2 != null && (mediaPageStruct = originalMusicList2.foldCooperationMediaList) != null && (mediaList = mediaPageStruct.getMediaList()) != null) {
            for (FoldMediaStruct foldMediaStruct2 : mediaList) {
                MDMediaStruct mainMedia2 = foldMediaStruct2.getMainMedia();
                if (mainMedia2 != null) {
                    arrayList.add(mainMedia2);
                }
                List<MDMediaStruct> subMediaList2 = foldMediaStruct2.getSubMediaList();
                if (subMediaList2 != null) {
                    arrayList.addAll(subMediaList2);
                }
            }
        }
        OriginalMusicList originalMusicList3 = (OriginalMusicList) this.mData;
        if (originalMusicList3 != null && (list = originalMusicList3.foldChartMediaList) != null) {
            for (FoldMediaStruct foldMediaStruct3 : list) {
                MDMediaStruct mainMedia3 = foldMediaStruct3.getMainMedia();
                if (mainMedia3 != null) {
                    arrayList.add(mainMedia3);
                }
                List<MDMediaStruct> subMediaList3 = foldMediaStruct3.getSubMediaList();
                if (subMediaList3 != null) {
                    arrayList.addAll(subMediaList3);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            MDMediaStruct mDMediaStruct = (MDMediaStruct) next;
            if (z) {
                zAreEqual = Intrinsics.areEqual(mDMediaStruct.getId(), id);
            } else {
                MDMusic music = mDMediaStruct.getMusic();
                if (music != null) {
                    str = music.mid;
                } else {
                    str = null;
                }
                zAreEqual = Intrinsics.areEqual(str, id);
            }
            if (zAreEqual) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            MDMusic music2 = ((MDMediaStruct) it2.next()).getMusic();
            if (music2 != null) {
                music2.collectStatus = i;
            }
        }
    }
}
