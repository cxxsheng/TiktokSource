package com.ss.android.ugc.aweme.feed.cache.loader.store.provider;

import X.C03QN;
import X.C703102i2;
import X.InterfaceC1240020iGT;
import X.InterfaceC1240340iGz;
import X.InterfaceC1240360iH1;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCachePrePickExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS36S0200100_27;
import kotlin.jvm.internal.ALambdaS500S0200000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class FeedCacheProvider implements InterfaceC1240360iH1, InterfaceC1240020iGT {
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final InterfaceC1240340iGz LJ;
    public final Set<String> LJFF;
    public final List<String> LJI;
    public String[] LJII;
    public long LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // X.InterfaceC1240400iH5
    public final void LJIILIIL(String str) {
    }

    @Override // X.InterfaceC1240400iH5
    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1240400iH5
    public final ProviderDataChannel LJIIIZ() {
        return ProviderDataChannel.CACHE_REQUEST;
    }

    @Override // X.InterfaceC1240020iGT
    public final long LLFII() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1240020iGT
    public final int LLII() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1240020iGT
    public final String getProvider() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1240020iGT
    public final void LLFF() throws IOException {
        LJI(new String[0]);
    }

    public final String[] LIZJ() {
        return ((Keva) this.LJIIIZ.getValue()).getStringArray("cacheIds", null);
    }

    @Override // X.InterfaceC1240020iGT
    public final List<String> recycle() {
        List<String> list = CollectionsKt___CollectionsKt.toList(this.LJI);
        ((ArrayList) this.LJI).clear();
        return list;
    }

    @Override // X.InterfaceC1240400iH5
    public final boolean LIZLLL() {
        List mutableList;
        String[] strArrLIZJ = LIZJ();
        if (strArrLIZJ != null && (mutableList = ArraysKt___ArraysKt.toMutableList(strArrLIZJ)) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!(mutableList instanceof Collection) || !mutableList.isEmpty()) {
                Iterator it = mutableList.iterator();
                while (it.hasNext()) {
                    String strLJFF = LJFF(jCurrentTimeMillis, (String) it.next(), false);
                    if (strLJFF != null && strLJFF.length() > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC1240360iH1
    public final List<String> LJIIJJI() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String[] strArrLIZJ = LIZJ();
        if (strArrLIZJ != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : strArrLIZJ) {
                String strLJFF = LJFF(jCurrentTimeMillis, str, false);
                if (strLJFF != null) {
                    arrayList.add(strLJFF);
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // X.InterfaceC1240020iGT
    public final long LLI() {
        String str;
        String[] strArrLIZJ = LIZJ();
        if (strArrLIZJ != null && (str = (String) ArraysKt___ArraysKt.firstOrNull(strArrLIZJ)) != null && str.length() != 0) {
            return Long.parseLong((String) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null).get(1));
        }
        return -1L;
    }

    @Override // X.InterfaceC1240020iGT
    public final List<Aweme> LLIIII() {
        List mutableList;
        String[] strArrLIZJ = LIZJ();
        if (strArrLIZJ != null && (mutableList = ArraysKt___ArraysKt.toMutableList(strArrLIZJ)) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            Iterator it = mutableList.iterator();
            while (it.hasNext()) {
                Aweme awemeLJFF = this.LJ.LJFF(LJFF(jCurrentTimeMillis, (String) it.next(), false));
                if (awemeLJFF != null) {
                    arrayList.add(awemeLJFF);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    @Override // X.InterfaceC1240020iGT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> LIZ() {
        /*
            r9 = this;
            java.lang.String[] r0 = r9.LJII
            if (r0 != 0) goto Lc
            java.lang.String[] r0 = r9.LIZJ()
            if (r0 == 0) goto L43
            r9.LJII = r0
        Lc:
            java.util.List r1 = kotlin.collections.ArraysKt.toList(r0)
            if (r1 == 0) goto L43
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L21:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r0 = ":"
            java.lang.String[] r4 = new java.lang.String[]{r0}
            r5 = 0
            r7 = 6
            r8 = 0
            r6 = r5
            java.util.List r0 = kotlin.text.StringsKt.split$default(r3, r4, r5, r6, r7, r8)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            r2.add(r0)
            goto L21
        L43:
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L47:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.loader.store.provider.FeedCacheProvider.LIZ():java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1240400iH5
    public final String LJIIL() throws IOException {
        List mutableList;
        String[] strArrLIZJ = LIZJ();
        if (strArrLIZJ != null && (mutableList = ArraysKt___ArraysKt.toMutableList(strArrLIZJ)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append(" pickCache: cacheIds: ");
            sb.append(mutableList);
            StringBuilderCache.release(sb);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (C03QN.LIZ(mutableList, new ALambdaS36S0200100_27(objectRef, (Ref.ObjectRef<String>) this, (FeedCacheProvider) jCurrentTimeMillis, 1L))) {
                LJI((String[]) mutableList.toArray(new String[0]));
            }
            String str = (String) objectRef.element;
            if (str != null) {
                if (!FeedCachePrePickExp.LIZ()) {
                    this.LJFF.add(str);
                }
                return str;
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC1240020iGT
    public final int LLIFFJFJJ() {
        List mutableList;
        String[] strArrLIZJ = LIZJ();
        if (strArrLIZJ != null && (mutableList = ArraysKt___ArraysKt.toMutableList(strArrLIZJ)) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = this.LIZIZ;
            int i2 = 0;
            if (!(mutableList instanceof Collection) || !mutableList.isEmpty()) {
                Iterator it = mutableList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    String strLJFF = LJFF(jCurrentTimeMillis, (String) it.next(), false);
                    if (strLJFF != null && strLJFF.length() > 0 && (i3 = i3 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
                i2 = i3;
            }
            return i - i2;
        }
        return this.LIZIZ;
    }

    public static List LJ(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object orNull = CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null), 0);
            if (orNull != null) {
                arrayList.add(orNull);
            }
        }
        return arrayList;
    }

    public final void LJI(String[] strArr) throws IOException {
        this.LJII = strArr;
        ((Keva) this.LJIIIZ.getValue()).storeStringArray("cacheIds", strArr);
        String strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(strArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" updateCacheIds: ");
        sb.append(strJoinToString$default);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZ);
        sb2.append(" updateCacheIds: ");
        sb2.append(strJoinToString$default);
        StringBuilderCache.release(sb2);
    }

    @Override // X.InterfaceC1240020iGT
    public final void LL(final String str) throws IOException {
        List mutableList;
        if (str != null && str.length() != 0) {
            String[] strArr = this.LJII;
            if (strArr != null) {
                for (String str2 : strArr) {
                    if (!StringsKt__StringsJVMKt.startsWith$default(str2, str, false, 2, null)) {
                    }
                }
                return;
            }
            String[] strArrLIZJ = LIZJ();
            if (strArrLIZJ != null && (mutableList = ArraysKt___ArraysKt.toMutableList(strArrLIZJ)) != null && C03QN.LIZ(mutableList, new Function1<String, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.loader.store.provider.FeedCacheProvider$clear$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(String str3) {
                    String it = str3;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(StringsKt__StringsJVMKt.startsWith$default(it, str, false, 2, null));
                }
            })) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clear cache id: ");
                sb.append(str);
                StringBuilderCache.release(sb);
                LJI((String[]) mutableList.toArray(new String[0]));
            }
        }
    }

    @Override // X.InterfaceC1240020iGT
    public final void LLF(final boolean z) throws IOException {
        List mutableList;
        String[] strArrLIZJ = LIZJ();
        if (strArrLIZJ != null && (mutableList = ArraysKt___ArraysKt.toMutableList(strArrLIZJ)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tidyExpireData ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(mutableList, null, null, null, 0, null, null, 63, null));
            StringBuilderCache.release(sb);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (C03QN.LIZ(mutableList, new Function1<String, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.loader.store.provider.FeedCacheProvider$tidyExpireData$isRemoved$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(String str) {
                    String it = str;
                    Intrinsics.checkNotNullParameter(it, "it");
                    String strLJFF = this.this$0.LJFF(jCurrentTimeMillis, it, z);
                    boolean z2 = false;
                    if (strLJFF != null && strLJFF.length() > 0) {
                        z2 = true;
                    }
                    Boolean boolValueOf = Boolean.valueOf(!z2);
                    FeedCacheProvider feedCacheProvider = this.this$0;
                    if (boolValueOf.booleanValue()) {
                        ((ArrayList) feedCacheProvider.LJI).add(it);
                    }
                    return boolValueOf;
                }
            })) {
                LJI((String[]) mutableList.toArray(new String[0]));
            }
        }
    }

    @Override // X.InterfaceC1240020iGT
    public final List<Aweme> LLFZ(int i) {
        List mutableList;
        Aweme awemeLJFF;
        String[] strArrLIZJ = LIZJ();
        if (strArrLIZJ != null && (mutableList = ArraysKt___ArraysKt.toMutableList(strArrLIZJ)) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            Iterator it = mutableList.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                String strLJFF = LJFF(jCurrentTimeMillis, (String) it.next(), true);
                if (i2 < i && !this.LJ.LJII(strLJFF, false) && (awemeLJFF = this.LJ.LJFF(strLJFF)) != null) {
                    i2++;
                    arrayList.add(awemeLJFF);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1240400iH5
    public final FeedItemList LJIIJ(String str) throws IOException {
        int iAreEqual;
        LogPbBean logPbBean;
        String aid;
        String[] strArrLIZJ;
        List mutableList;
        String aid2;
        String aid3 = null;
        if (str == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadCache: token: ");
        sb.append(str);
        StringBuilderCache.release(sb);
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Aweme awemeLJFF = this.LJ.LJFF((String) it.next());
            if (awemeLJFF != null) {
                arrayList.add(awemeLJFF);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (true) {
            iAreEqual = 0;
            if (!it2.hasNext()) {
                break;
            }
            Aweme aweme = (Aweme) it2.next();
            String aid4 = aweme.getAid();
            if (aid4 != null && aid4.length() != 0 && !CollectionsKt___CollectionsKt.contains(this.LJFF, aweme.getAid()) && (aid2 = aweme.getAid()) != null) {
                arrayList2.add(aid2);
            }
        }
        if ((!arrayList2.isEmpty()) && (strArrLIZJ = LIZJ()) != null && (mutableList = ArraysKt___ArraysKt.toMutableList(strArrLIZJ)) != null) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                final String str2 = (String) it3.next();
                C03QN.LIZ(mutableList, new Function1<String, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.loader.store.provider.FeedCacheProvider$loadCache$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(String str3) {
                        String item = str3;
                        Intrinsics.checkNotNullParameter(item, "item");
                        return Boolean.valueOf(StringsKt__StringsJVMKt.startsWith$default(item, str2, false, 2, null));
                    }
                });
            }
            LJI((String[]) mutableList.toArray(new String[0]));
            this.LJFF.addAll(arrayList2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("toBeRemoved: ");
            sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, null, 63, null));
            StringBuilderCache.release(sb2);
        }
        this.LJIIIIZZ = System.currentTimeMillis();
        FeedItemList feedItemList = new FeedItemList();
        feedItemList.setItems(arrayList);
        Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (aweme2 != null) {
            logPbBean = aweme2.logPb;
        } else {
            logPbBean = null;
        }
        feedItemList.setLogPb(logPbBean);
        feedItemList.setHasMore(1);
        InterfaceC1240340iGz interfaceC1240340iGz = this.LJ;
        Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        feedItemList.setRequestId(interfaceC1240340iGz.LIZ(aid));
        InterfaceC1240340iGz interfaceC1240340iGz2 = this.LJ;
        Aweme aweme4 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (aweme4 != null) {
            aid3 = aweme4.getAid();
        }
        Map<String, Object> mapLIZJ = interfaceC1240340iGz2.LIZJ(aid3);
        if (mapLIZJ != null) {
            iAreEqual = Intrinsics.areEqual(mapLIZJ.get("isRefreshClear"), Boolean.TRUE);
        }
        feedItemList.setRefreshClear(iAreEqual);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("loadCache: requestId: ");
        sb3.append(feedItemList.getRequestId());
        sb3.append(" refreshClear: ");
        sb3.append(feedItemList.getRefreshClear());
        StringBuilderCache.release(sb3);
        return feedItemList;
    }

    @Override // X.InterfaceC1240020iGT
    public final int LLD(int i, List keepRosters) throws IOException {
        List mutableList;
        Intrinsics.checkNotNullParameter(keepRosters, "keepRosters");
        ArrayList arrayList = (ArrayList) keepRosters;
        arrayList.addAll(this.LJFF);
        String[] strArrLIZJ = LIZJ();
        if (strArrLIZJ == null || (mutableList = ArraysKt___ArraysKt.toMutableList(strArrLIZJ)) == null) {
            return 0;
        }
        if (mutableList.size() <= i) {
            int size = mutableList.size();
            arrayList.addAll(LJ(mutableList));
            return size;
        }
        List listSubList = mutableList.subList(0, i);
        LJI((String[]) listSubList.toArray(new String[0]));
        arrayList.addAll(LJ(listSubList));
        return listSubList.size();
    }

    public final String LJFF(long j, String str, boolean z) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        String str2 = (String) listSplit$default.get(0);
        if (j - Long.parseLong((String) listSplit$default.get(1)) > this.LIZJ * 3600000 || !this.LJ.LJII(str2, z)) {
            return null;
        }
        return str2;
    }

    @Override // X.InterfaceC1240020iGT
    public final void LLFFF(Aweme aweme, List<String> list, String str, Map<String, ? extends Object> map) throws IOException {
        List mutableList;
        ArrayList arrayList = new ArrayList();
        if (aweme != null) {
            String id = aweme.getAid();
            Intrinsics.checkNotNull(id);
            Intrinsics.checkNotNullParameter(id, "id");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(id);
            sb.append(':');
            sb.append(System.currentTimeMillis());
            String strRelease = StringBuilderCache.release(sb);
            if (arrayList.size() < this.LIZIZ && arrayList.add(strRelease)) {
                this.LJ.LJI(str, aweme, map);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null) {
            C03QN.LIZ(list, new ALambdaS36S0200100_27(this, (FeedCacheProvider) jCurrentTimeMillis, (long) arrayList, (List<String>) 0));
        }
        String[] strArrLIZJ = LIZJ();
        if (strArrLIZJ != null && (mutableList = ArraysKt___ArraysKt.toMutableList(strArrLIZJ)) != null) {
            C03QN.LIZ(mutableList, new ALambdaS500S0200000_27(this, (FeedCacheProvider) arrayList, (List<String>) 19));
            ((ArrayList) this.LJI).addAll(mutableList);
        }
        LJI((String[]) arrayList.toArray(new String[0]));
    }

    public FeedCacheProvider(String depName, int i, long j, String str, C703102i2 dataDepository) {
        Intrinsics.checkNotNullParameter(depName, "depName");
        Intrinsics.checkNotNullParameter(dataDepository, "dataDepository");
        this.LIZ = depName;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = str;
        this.LJ = dataDepository;
        this.LJFF = new LinkedHashSet();
        this.LJI = new ArrayList();
        this.LJIIIIZZ = -1L;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 143));
    }
}
