package com.bytedance.android.xr.business.chat.controller;

import X.AbstractC1362090lRM;
import X.C1737240vCR;
import X.C1815710xF0;
import X.C1821070xNe;
import X.C1821080xNf;
import X.C1821090xNg;
import X.C1821130xNk;
import X.C1822330xPg;
import X.C1822560xQ3;
import X.InterfaceC1362000lRD;
import X.InterfaceC1740140vH7;
import X.InterfaceC1812150x9G;
import X.InterfaceC1815200xEB;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes31.dex */
public final class XrEmojiController implements InterfaceC1740140vH7 {
    public static final C1821090xNg LJII = new C1821090xNg(12, 280, 188, 540);
    public static final C1821090xNg LJIIIIZZ = new C1821090xNg(188, 540, 12, 280);
    public static volatile XrEmojiController LJIIIZ;
    public AbstractC1362090lRM<Emoji> LIZ;
    public InterfaceC1812150x9G LIZIZ;
    public volatile List<Emoji> LIZLLL;
    public final C1821070xNe LIZJ = new C1821070xNe();
    public volatile List<Emoji> LJ = new ArrayList();
    public final List<String> LJFF = new ArrayList();
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(55));

    public final void LIZLLL() {
        boolean z;
        List<String> arrayList;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadAndFetchResources isHitCached: ");
        if (this.LIZLLL != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEmojiManager", StringBuilderCache.release(sb), 1);
        EmojiServiceProxy.get().LJJIL();
        C1737240vCR c1737240vCR = C1737240vCR.LIZ;
        c1737240vCR.addInteractiveObserver(this);
        List<Emoji> list = this.LIZLLL;
        if (list == null || list.isEmpty()) {
            EmojiServiceProxy.get().LJJIL();
            if (c1737240vCR.getInteractiveResource() != null) {
                EmojiServiceProxy.get().LJJIL();
                this.LIZLLL = CollectionsKt___CollectionsKt.toMutableList((Collection) c1737240vCR.getInteractiveEmojiShowData());
            }
        }
        if (this.LIZLLL != null && (!r0.isEmpty())) {
            LJII();
            if (((IXrConfigFetchApi) this.LJI.getValue()).LJJIJ()) {
                C1821130xNk c1821130xNkLIZ = C1821130xNk.LJIILJJIL.LIZ();
                if (c1821130xNkLIZ == null || (arrayList = c1821130xNkLIZ.LIZLLL()) == null) {
                    arrayList = new ArrayList<>();
                }
                AbstractC1362090lRM<Emoji> abstractC1362090lRM = this.LIZ;
                if (abstractC1362090lRM != null) {
                    List<Emoji> list2 = this.LJ;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = ((ArrayList) list2).iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (CollectionsKt___CollectionsKt.contains(arrayList, ((Emoji) next).getDisplayName())) {
                            arrayList2.add(next);
                        }
                    }
                    abstractC1362090lRM.setData(arrayList2);
                }
            } else {
                C1821130xNk c1821130xNkLIZ2 = C1821130xNk.LJIILJJIL.LIZ();
                if (c1821130xNkLIZ2 != null && c1821130xNkLIZ2.LIZJ() == 0) {
                    AbstractC1362090lRM<Emoji> abstractC1362090lRM2 = this.LIZ;
                    if (abstractC1362090lRM2 != null) {
                        List<Emoji> list3 = this.LJ;
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = ((ArrayList) list3).iterator();
                        while (it2.hasNext()) {
                            Object next2 = it2.next();
                            if (((Emoji) next2).getResourceType() == 1) {
                                arrayList3.add(next2);
                            }
                        }
                        abstractC1362090lRM2.setData(arrayList3);
                    }
                } else {
                    AbstractC1362090lRM<Emoji> abstractC1362090lRM3 = this.LIZ;
                    if (abstractC1362090lRM3 != null) {
                        abstractC1362090lRM3.setData(this.LJ);
                    }
                }
            }
            AbstractC1362090lRM<Emoji> abstractC1362090lRM4 = this.LIZ;
            if (abstractC1362090lRM4 != null) {
                abstractC1362090lRM4.notifyDataSetChanged();
            }
        }
    }

    public final void LJIIIIZZ() {
        List<String> arrayList;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrEmojiManager", "updateInteractiveEmojiData", 1);
        EmojiServiceProxy.get().LJJIL();
        C1737240vCR c1737240vCR = C1737240vCR.LIZ;
        if (c1737240vCR.getInteractiveResource() != null) {
            EmojiServiceProxy.get().LJJIL();
            this.LIZLLL = CollectionsKt___CollectionsKt.toMutableList((Collection) c1737240vCR.getInteractiveEmojiShowData());
            LJII();
            if (((IXrConfigFetchApi) this.LJI.getValue()).LJJIJ()) {
                C1821130xNk c1821130xNkLIZ = C1821130xNk.LJIILJJIL.LIZ();
                if (c1821130xNkLIZ == null || (arrayList = c1821130xNkLIZ.LIZLLL()) == null) {
                    arrayList = new ArrayList<>();
                }
                AbstractC1362090lRM<Emoji> abstractC1362090lRM = this.LIZ;
                if (abstractC1362090lRM != null) {
                    List<Emoji> list = this.LJ;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (CollectionsKt___CollectionsKt.contains(arrayList, ((Emoji) next).getDisplayName())) {
                            arrayList2.add(next);
                        }
                    }
                    abstractC1362090lRM.setData(arrayList2);
                    return;
                }
                return;
            }
            C1821130xNk c1821130xNkLIZ2 = C1821130xNk.LJIILJJIL.LIZ();
            if (c1821130xNkLIZ2 != null && c1821130xNkLIZ2.LIZJ() == 0) {
                AbstractC1362090lRM<Emoji> abstractC1362090lRM2 = this.LIZ;
                if (abstractC1362090lRM2 != null) {
                    List<Emoji> list2 = this.LJ;
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = ((ArrayList) list2).iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (((Emoji) next2).getResourceType() == 1) {
                            arrayList3.add(next2);
                        }
                    }
                    abstractC1362090lRM2.setData(arrayList3);
                    return;
                }
                return;
            }
            AbstractC1362090lRM<Emoji> abstractC1362090lRM3 = this.LIZ;
            if (abstractC1362090lRM3 != null) {
                abstractC1362090lRM3.setData(this.LJ);
            }
        }
    }

    public final void LJII() {
        ArrayList arrayList;
        InterfaceC1815200xEB interfaceC1815200xEBLIZLLL;
        List listLIZJ;
        ((ArrayList) this.LJ).clear();
        List<Emoji> list = this.LIZLLL;
        if (list != null) {
            ((ArrayList) this.LJ).addAll(list);
        }
        if (((ArrayList) this.LJFF).size() == 0 && (interfaceC1815200xEBLIZLLL = C1815710xF0.LIZJ.LIZLLL("xr_sp_normal")) != null && (listLIZJ = interfaceC1815200xEBLIZLLL.LIZJ(String.class)) != null) {
            ((ArrayList) this.LJFF).addAll(listLIZJ);
        }
        if (((ArrayList) this.LJFF).size() == 0) {
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrEmojiManager", "sortEmojiList xrRecentUseEmojiList.size = 0", 1);
            return;
        }
        List<Emoji> list2 = this.LJ;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = ((ArrayList) list2).iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((Emoji) it.next()).getId()));
        }
        Iterator it2 = ((ArrayList) this.LJFF).iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (CollectionsKt___CollectionsKt.contains(arrayList2, StringsKt__StringNumberConversionsKt.toLongOrNull(str))) {
                Iterator it3 = ((ArrayList) this.LJ).iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object next = it3.next();
                        long id = ((Emoji) next).getId();
                        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
                        if (longOrNull != null && id == longOrNull.longValue()) {
                            if (next != null) {
                                ((ArrayList) this.LJ).remove(next);
                                ((ArrayList) this.LJ).add(0, next);
                            }
                        }
                    }
                }
            }
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = new StringBuilder("sortEmojiList xrShowEmojiList=");
        List<Emoji> list3 = this.LJ;
        if (list3 != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator it4 = ((ArrayList) list3).iterator();
            while (it4.hasNext()) {
                arrayList.add(Long.valueOf(((Emoji) it4.next()).getId()));
            }
        } else {
            arrayList = null;
        }
        sb.append(arrayList);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEmojiManager", sb.toString(), 1);
    }

    public final Emoji LIZJ(String displayName) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        List<Emoji> list = this.LIZLLL;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual(((Emoji) obj).getDisplayName(), displayName)) {
                    arrayList.add(obj);
                }
            }
            return (Emoji) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        }
        return null;
    }

    @Override // X.InterfaceC1740140vH7
    public final void LJFF(HashMap<String, LinkedHashMap<Resources, List<Emoji>>> map) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadEmojiData emojiData = ");
        sb.append(Integer.valueOf(map.size()));
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEmojiManager", StringBuilderCache.release(sb), 1);
        if (map.containsKey("INTERACTIVE")) {
            LJIIIIZZ();
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEmojiManager", "downloadInteractionEmojis", 1);
            EmojiServiceProxy.get().LJJIL();
            C1737240vCR.LIZ.tryDownloadInteractiveResource();
        }
    }

    @Override // X.InterfaceC1740140vH7
    public final void LJ(List<String> list, List<String> list2) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadEmojiData emojiData = ");
        sb.append(Integer.valueOf(((ArrayList) list2).size()));
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEmojiManager", StringBuilderCache.release(sb), 1);
        if (((ArrayList) list2).contains("INTERACTIVE")) {
            LJIIIIZZ();
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEmojiManager", "downloadInteractionEmojis", 1);
            EmojiServiceProxy.get().LJJIL();
            C1737240vCR.LIZ.tryDownloadInteractiveResource();
        }
    }

    @Override // X.InterfaceC1740140vH7
    public final void LIZ(int i, Resources resources, List<Emoji> list) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("emojiType = ");
        sb.append(i);
        sb.append(", onDownloadResourcesComplete");
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEmojiManager", StringBuilderCache.release(sb), 1);
        if (i == 8) {
            LJIIIIZZ();
            AbstractC1362090lRM<Emoji> abstractC1362090lRM = this.LIZ;
            if (abstractC1362090lRM != null) {
                abstractC1362090lRM.notifyDataSetChanged();
            }
        }
    }

    public final void LIZIZ(Context context, AbstractC1362090lRM<Emoji> xrEmojiAdapter, InterfaceC1812150x9G xrEmojiShowListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xrEmojiAdapter, "xrEmojiAdapter");
        Intrinsics.checkNotNullParameter(xrEmojiShowListener, "xrEmojiShowListener");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            arrayList.add(new Emoji());
            i++;
        } while (i < 5);
        xrEmojiAdapter.setData(arrayList);
        this.LIZ = xrEmojiAdapter;
        this.LIZIZ = xrEmojiShowListener;
        xrEmojiAdapter.b = new InterfaceC1362000lRD() { // from class: X.0xAs
            /* JADX WARN: Removed duplicated region for block: B:37:0x00cd  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00df  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x0106  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0109  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0111 A[PHI: r5
              0x0111: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v7 java.lang.String) binds: [B:53:0x010e, B:25:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
            @Override // X.InterfaceC1362000lRD
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.bytedance.android.xr.widget.MayaAsyncImageView r15, java.lang.Object... r16) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 312
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1813150xAs.LIZ(com.bytedance.android.xr.widget.MayaAsyncImageView, java.lang.Object[]):void");
            }
        };
    }

    public final void LJI(Context context, long j, String secUid, Emoji emoji) {
        Activity activity;
        C1821090xNg c1821090xNg;
        int i;
        double d;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (C1822330xPg.LIZ(activity)) {
            c1821090xNg = LJIIIIZZ;
        } else {
            c1821090xNg = LJII;
        }
        int iDip2Px = (int) UIUtils.dip2Px(context, c1821090xNg.LIZ);
        int iDip2Px2 = (int) UIUtils.dip2Px(context, c1821090xNg.LIZIZ);
        int iDip2Px3 = (int) UIUtils.dip2Px(context, c1821090xNg.LIZJ);
        int iDip2Px4 = (int) UIUtils.dip2Px(context, c1821090xNg.LIZLLL);
        C1821070xNe c1821070xNe = this.LIZJ;
        c1821070xNe.getClass();
        int iDip2Px5 = (int) UIUtils.dip2Px(context, 92.0f);
        int iDip2Px6 = (int) UIUtils.dip2Px(context, 92.0f);
        int i2 = (int) (3 + (c1821070xNe.LIZ * 0.25d));
        if (1 <= i2) {
            int i3 = 1;
            C1821080xNf c1821080xNf = null;
            while (true) {
                Random.Default r0 = Random.Default;
                int iNextInt = r0.nextInt(iDip2Px, iDip2Px2);
                int iNextInt2 = r0.nextInt(iDip2Px3, iDip2Px4);
                int iDip2Px7 = (iDip2Px2 - iDip2Px) - ((int) UIUtils.dip2Px(context, 92.0f));
                int iDip2Px8 = (iDip2Px4 - iDip2Px3) - ((int) UIUtils.dip2Px(context, 92.0f));
                Iterator it = ((ArrayList) c1821070xNe.LIZIZ).iterator();
                double d2 = 0.0d;
                while (it.hasNext()) {
                    C1821090xNg c1821090xNg2 = (C1821090xNg) it.next();
                    int i4 = c1821090xNg2.LIZ;
                    int i5 = c1821090xNg2.LIZIZ;
                    int i6 = 0;
                    if (iNextInt < i4) {
                        i = i4 - iNextInt;
                    } else if (iNextInt > i5) {
                        i = iNextInt - i5;
                    } else {
                        i = 0;
                    }
                    int i7 = c1821090xNg2.LIZJ;
                    int i8 = c1821090xNg2.LIZLLL;
                    if (iNextInt2 < i7) {
                        i6 = i7 - iNextInt2;
                    } else if (iNextInt2 > i8) {
                        i6 = iNextInt2 - i8;
                    }
                    int i9 = i + i6;
                    int i10 = iDip2Px7 + iDip2Px8;
                    if (i9 != 0) {
                        d = ((i10 - i9) * 10000) / i10;
                    } else {
                        d = 100000.0d;
                    }
                    d2 += d;
                }
                double dAbs = d2 + ((Math.abs(iNextInt - 0) + Math.abs(iNextInt2 - 0)) * c1821070xNe.LIZ);
                if (c1821080xNf == null || dAbs < c1821080xNf.LIZJ) {
                    c1821080xNf = new C1821080xNf(iNextInt, dAbs, iNextInt2);
                }
                if (i3 == i2) {
                    break;
                } else {
                    i3++;
                }
            }
            int i11 = c1821080xNf.LIZ;
            int i12 = iDip2Px5 / 2;
            int i13 = c1821080xNf.LIZIZ;
            int i14 = iDip2Px6 / 2;
            C1821090xNg c1821090xNg3 = new C1821090xNg(i11 - i12, i11 + i12, i13 - i14, i13 + i14);
            ((ArrayList) c1821070xNe.LIZIZ).add(c1821090xNg3);
            c1821070xNe.LIZ++;
            InterfaceC1812150x9G interfaceC1812150x9G = this.LIZIZ;
            if (interfaceC1812150x9G != null) {
                interfaceC1812150x9G.LIZ((c1821090xNg3.LIZ + c1821090xNg3.LIZIZ) / 2, (c1821090xNg3.LIZJ + c1821090xNg3.LIZLLL) / 2, j, secUid, emoji);
            }
        }
    }
}
