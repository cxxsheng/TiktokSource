package com.ss.android.ugc.aweme.emoji.emoticonpanel.panel;

import X.AbstractC1740950vIQ;
import X.C1737630vD4;
import X.C1740820vID;
import X.C1740850vIG;
import X.C1740860vIH;
import X.C1740870vII;
import X.C1740990vIU;
import X.C1741110vIg;
import X.C1741460vJF;
import X.C1741500vJJ;
import X.C1741950vK2;
import X.InterfaceC1740140vH7;
import Y.AContinuationS314S0200000_34;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.audioemoji.AudioEmojiSource;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository;
import com.ss.android.ugc.aweme.emoji.experiment.SelfEmojiPageLoadSetting;
import com.ss.android.ugc.aweme.emoji.gifemoji.model.TrendingEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.EmojiResources;
import com.ss.android.ugc.aweme.emoji.model.EmojiResourcesResponse;
import com.ss.android.ugc.aweme.emoji.smallemoji.RecentSmallEmojiRepo;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class EmoticonSourceManager {
    public static final ConcurrentHashMap<String, Integer> LJFF = new ConcurrentHashMap<>();
    public final EmojiChooseParams LIZ;
    public final InterfaceC1740140vH7 LIZIZ;
    public final Map<String, AbstractC1740950vIQ> LIZJ;
    public boolean LIZLLL;
    public int LJ;

    public final void LIZ(AbstractC1740950vIQ abstractC1740950vIQ) {
        this.LIZJ.put(abstractC1740950vIQ.LIZIZ(), abstractC1740950vIQ);
    }

    public EmoticonSourceManager(final EmojiChooseParams params, C1740820vID observer) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ = params;
        this.LIZIZ = observer;
        this.LIZJ = new LinkedHashMap();
        if (params.isBuildSelfEmojis) {
            LIZ(new AbstractC1740950vIQ(params) { // from class: X.0vJF
                public final CopyOnWriteArrayList<Emoji> LIZJ;
                public final C1741450vJE LIZLLL;

                @Override // X.AbstractC1740950vIQ
                public final String LIZIZ() {
                    return "CUSTOM_STICKER_PAGE";
                }

                @Override // X.AbstractC1740950vIQ
                public final List<Emoji> LIZ() {
                    SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
                    return SelfEmojiDataRepository.LIZLLL(false);
                }

                @Override // X.AbstractC1740950vIQ
                public final void LIZLLL() {
                    this.LIZIZ = null;
                    this.LIZJ.clear();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v0, types: [X.0vJE, java.lang.Object] */
                {
                    super(params);
                    Intrinsics.checkNotNullParameter(params, "params");
                    this.LIZJ = new CopyOnWriteArrayList<>();
                    new CopyOnWriteArrayList();
                    SelfEmojiPageLoadSetting.LIZ().getClass();
                    ?? r2 = new InterfaceC1741560vJP() { // from class: X.0vJE
                        @Override // X.InterfaceC1741560vJP
                        public final void onGetSelfEmojis(List<Emoji> list) {
                            InterfaceC1742070vKE interfaceC1742070vKE = this.a.LIZIZ;
                            if (interfaceC1742070vKE != null) {
                                interfaceC1742070vKE.LIZ(new C1740410vHY(C1741900vJx.LIZ));
                            }
                        }

                        @Override // X.InterfaceC1741560vJP
                        public final void r0(List<Emoji> list) {
                            InterfaceC1742070vKE interfaceC1742070vKE = this.a.LIZIZ;
                            if (interfaceC1742070vKE != null) {
                                interfaceC1742070vKE.LIZ(new C1740410vHY(C1741900vJx.LIZ));
                            }
                        }

                        @Override // X.InterfaceC1741560vJP
                        public final void C3(String str, List list, boolean z) {
                            InterfaceC1742070vKE interfaceC1742070vKE = this.a.LIZIZ;
                            if (interfaceC1742070vKE != null) {
                                interfaceC1742070vKE.LIZ(new C1740410vHY(C1741880vJv.LIZ));
                            }
                        }

                        @Override // X.InterfaceC1741560vJP
                        public final void LLZZ(String str, List list, boolean z) {
                            InterfaceC1742070vKE interfaceC1742070vKE = this.a.LIZIZ;
                            if (interfaceC1742070vKE != null) {
                                interfaceC1742070vKE.LIZ(new C1740410vHY(new AbstractC1741440vJD() { // from class: X.0vJz
                                }));
                            }
                        }

                        @Override // X.InterfaceC1741560vJP
                        public final void l(String str, List list, boolean z) {
                            InterfaceC1742070vKE interfaceC1742070vKE = this.a.LIZIZ;
                            if (interfaceC1742070vKE != null) {
                                interfaceC1742070vKE.LIZ(new C1740410vHY(new AbstractC1741440vJD() { // from class: X.0vJw
                                }));
                            }
                        }

                        @Override // X.InterfaceC1741560vJP
                        public final void p(String str, boolean z, List list, List list2) {
                            InterfaceC1742070vKE interfaceC1742070vKE = this.a.LIZIZ;
                            if (interfaceC1742070vKE != null) {
                                interfaceC1742070vKE.LIZ(new C1740410vHY(C1741880vJv.LIZ));
                            }
                        }

                        @Override // X.InterfaceC1741560vJP
                        public final void y3(List<Emoji> list, Emoji emoji, boolean z, String str) {
                            InterfaceC1742070vKE interfaceC1742070vKE = this.a.LIZIZ;
                            if (interfaceC1742070vKE != null) {
                                interfaceC1742070vKE.LIZ(new C1740410vHY(C1741880vJv.LIZ));
                            }
                        }
                    };
                    this.LIZLLL = r2;
                    SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
                    ArrayList arrayList = (ArrayList) SelfEmojiDataRepository.h;
                    if (!arrayList.contains(r2)) {
                        arrayList.add(r2);
                    }
                }

                @Override // X.AbstractC1740950vIQ
                public final void LJFF(C1742290vKa reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    if (Intrinsics.areEqual(reason, C1742290vKa.LIZ)) {
                        SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
                        C1741450vJE c1741450vJE = this.LIZLLL;
                        List<InterfaceC1741560vJP> list = SelfEmojiDataRepository.h;
                        TypeIntrinsics.asMutableCollection(list).remove(c1741450vJE);
                        if (((ArrayList) list).isEmpty()) {
                            IMLog.i("SelfEmojiDataRepository", "EmoticonSourceManager 收藏表情数据清理");
                            SelfEmojiDataRepository.e = false;
                            SelfEmojiDataRepository.f9692m.clear();
                        }
                    }
                }

                @Override // X.AbstractC1740950vIQ
                public final void LJI(AbstractC1741360vJ5 fetchReason) {
                    InterfaceC1742070vKE interfaceC1742070vKE;
                    Intrinsics.checkNotNullParameter(fetchReason, "fetchReason");
                    if (!Intrinsics.areEqual(fetchReason, C1741990vK6.LIZ) && !Intrinsics.areEqual(fetchReason, C1741950vK2.LIZ) && !Intrinsics.areEqual(fetchReason, C0LTS.LIZ)) {
                        if (Intrinsics.areEqual(fetchReason, C1742000vK7.LIZ)) {
                            SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
                            SelfEmojiDataRepository.LJIIIZ();
                            return;
                        } else {
                            if (!Intrinsics.areEqual(fetchReason, C1741980vK5.LIZ) || (interfaceC1742070vKE = this.LIZIZ) == null) {
                                return;
                            }
                            interfaceC1742070vKE.LIZ(new C1740410vHY(C1741910vJy.LIZ));
                            return;
                        }
                    }
                    SelfEmojiDataRepository selfEmojiDataRepository2 = SelfEmojiDataRepository.a;
                    Task.call(CallableC1741470vJG.a, Task.BACKGROUND_EXECUTOR).continueWith((Continuation) C1741580vJR.a, Task.UI_THREAD_EXECUTOR);
                }

                @Override // X.AbstractC1740950vIQ
                public final Integer LJ(ResourcesListAggregationResponse resourcesListAggregationResponse, boolean z) {
                    EmojiResourcesResponse customEmojiData;
                    int i;
                    SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
                    Long lValueOf = null;
                    if (resourcesListAggregationResponse != null) {
                        customEmojiData = resourcesListAggregationResponse.getCustomEmojiData();
                    } else {
                        customEmojiData = null;
                    }
                    int i2 = 1;
                    if (z) {
                        i = 3;
                    } else {
                        i = 1;
                    }
                    SelfEmojiDataRepository.b = i;
                    SelfEmojiDataRepository.g = false;
                    IMLog.i("SelfEmojiDataRepository", "聚合接口更新收藏表情");
                    if (z && customEmojiData != null) {
                        String updateVersion = customEmojiData.getUpdateVersion();
                        C1741500vJJ c1741500vJJ = new C1741500vJJ();
                        SelfEmojiDataRepository.c = customEmojiData.isComplete();
                        SelfEmojiDataRepository.k = customEmojiData.getStickerEnableStatus();
                        SelfEmojiDataRepository.LJIIJ(customEmojiData.getTotalCount());
                        if (SelfEmojiDataRepository.l == null) {
                            SelfEmojiDataRepository.l = C1739920vGl.LIZ().LIZ.getString("key_self_emoji_version", "");
                        }
                        if (StringsKt__StringsJVMKt.equals(SelfEmojiDataRepository.l, updateVersion, true) && SelfEmojiDataRepository.LJI()) {
                            CopyOnWriteArrayList<Emoji> copyOnWriteArrayList = SelfEmojiDataRepository.f9692m;
                            copyOnWriteArrayList.clear();
                            copyOnWriteArrayList.addAll(C2177331A3c.LIZJ(Emoji.class, SelfEmojiDataRepository.LJ()));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("refreshSelfEmojis: version一致，使用本地缓存, cacheEmojiList.size = ");
                            sb.append(copyOnWriteArrayList.size());
                            sb.append(", emojiVersion = ");
                            sb.append(updateVersion);
                            sb.append(", serverCount = ");
                            sb.append(customEmojiData.getTotalCount());
                            IMLog.i("SelfEmojiDataRepository", StringBuilderCache.release(sb));
                            if (!copyOnWriteArrayList.isEmpty()) {
                                c1741500vJJ.LIZIZ("self_fetch_new", null, true);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("refreshSelfEmojis: use local cache, first Uri = ");
                                Emoji emoji = (Emoji) CollectionsKt___CollectionsKt.firstOrNull((List) copyOnWriteArrayList);
                                if (emoji != null) {
                                    lValueOf = Long.valueOf(emoji.getId());
                                }
                                sb2.append(lValueOf);
                                IMLog.i("SelfEmojiDataRepository", StringBuilderCache.release(sb2));
                                ThreadUtils.LIZIZ(new Runnable() { // from class: X.0vJc
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        SelfEmojiDataRepository.a.onGetSelfEmojis(null);
                                    }
                                });
                            }
                        } else {
                            C1739920vGl.LIZ().LIZ.edit().putLong("key_self_emoji_cache_time", System.currentTimeMillis()).commit();
                            C1739920vGl.LIZ().LIZ.edit().putString("key_self_emoji_version", updateVersion).commit();
                        }
                        c1741500vJJ.LIZIZ("self_fetch_new", null, true);
                        List<EmojiResources> resources = customEmojiData.getResources();
                        if (resources != null && (!resources.isEmpty())) {
                            for (EmojiResources emojiResources : resources) {
                                if (1 == emojiResources.getPackageType()) {
                                    List<String> forbiddenStickerIds = customEmojiData.getForbiddenStickerIds();
                                    List<Emoji> stickers = emojiResources.getStickers();
                                    Intrinsics.checkNotNullExpressionValue(stickers, "getStickers(...)");
                                    List listLIZJ = SelfEmojiDataRepository.LIZJ(forbiddenStickerIds, stickers);
                                    boolean zLJ = C2177331A3c.LJ(SelfEmojiDataRepository.LJ(), listLIZJ);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("refreshSelfEmojis 写入文件缓存 ");
                                    sb3.append(zLJ);
                                    IMLog.i("SelfEmojiDataRepository", StringBuilderCache.release(sb3));
                                    CopyOnWriteArrayList<Emoji> copyOnWriteArrayList2 = SelfEmojiDataRepository.f9692m;
                                    copyOnWriteArrayList2.clear();
                                    copyOnWriteArrayList2.addAll(listLIZJ);
                                }
                            }
                        } else {
                            SelfEmojiDataRepository.f9692m.clear();
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("refreshSelfEmojis: 使用网络数据, size = ");
                        CopyOnWriteArrayList<Emoji> copyOnWriteArrayList3 = SelfEmojiDataRepository.f9692m;
                        sb4.append(copyOnWriteArrayList3.size());
                        sb4.append(", first Uri = ");
                        Emoji emoji2 = (Emoji) CollectionsKt___CollectionsKt.firstOrNull((List) copyOnWriteArrayList3);
                        if (emoji2 != null) {
                            lValueOf = Long.valueOf(emoji2.getId());
                        }
                        sb4.append(lValueOf);
                        IMLog.i("SelfEmojiDataRepository", StringBuilderCache.release(sb4));
                        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0vJd
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                SelfEmojiDataRepository.a.onGetSelfEmojis(null);
                            }
                        });
                    } else {
                        CopyOnWriteArrayList<Emoji> copyOnWriteArrayList4 = SelfEmojiDataRepository.f9692m;
                        if (CollectionUtils.isEmpty(copyOnWriteArrayList4)) {
                            copyOnWriteArrayList4.clear();
                            copyOnWriteArrayList4.addAll(C2177331A3c.LIZJ(Emoji.class, SelfEmojiDataRepository.LJ()));
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("refreshSelfEmojis: 网络请求报错使用本地数据, size = ");
                            sb5.append(copyOnWriteArrayList4.size());
                            sb5.append(", first Uri = ");
                            Emoji emoji3 = (Emoji) CollectionsKt___CollectionsKt.firstOrNull((List) copyOnWriteArrayList4);
                            if (emoji3 != null) {
                                lValueOf = Long.valueOf(emoji3.getId());
                            }
                            sb5.append(lValueOf);
                            IMLog.i("SelfEmojiDataRepository", StringBuilderCache.release(sb5));
                            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0vJb
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    SelfEmojiDataRepository.a.onGetSelfEmojis(null);
                                }
                            });
                        }
                        i2 = 2;
                    }
                    return Integer.valueOf(i2);
                }
            });
        }
        if (params.isBuildGifEmojis) {
            if (params.isIMScene()) {
                LIZ(new AbstractC1740950vIQ(params) { // from class: X.0vIf
                    public final String LIZJ;

                    @Override // X.AbstractC1740950vIQ
                    public final String LIZIZ() {
                        return "TRENDING";
                    }

                    @Override // X.AbstractC1740950vIQ
                    public final void LJI(AbstractC1741360vJ5 fetchReason) {
                        Intrinsics.checkNotNullParameter(fetchReason, "fetchReason");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(params);
                        Intrinsics.checkNotNullParameter(params, "params");
                        this.LIZJ = "GIF_EMOJIS";
                    }

                    @Override // X.AbstractC1740950vIQ
                    public final Integer LJ(ResourcesListAggregationResponse resourcesListAggregationResponse, boolean z) {
                        C1741380vJ7 gifEmojis;
                        if (this.LIZ.isCommentScene()) {
                            return -1;
                        }
                        if (resourcesListAggregationResponse != null) {
                            gifEmojis = resourcesListAggregationResponse.getGifEmojis();
                        } else {
                            gifEmojis = null;
                        }
                        if (z && gifEmojis != null) {
                            List<TrendingEmoji> listLIZ = gifEmojis.LIZ();
                            if (listLIZ != null && (!listLIZ.isEmpty())) {
                                Iterator<TrendingEmoji> it = listLIZ.iterator();
                                while (it.hasNext()) {
                                    it.next().setLogPb(resourcesListAggregationResponse.getLogPb());
                                }
                                IMLog.i("EmoticonSourceManager", "聚合接口更新Gif数据");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(this.LIZJ);
                                sb.append(C1740940vIP.LIZLLL());
                                C2177331A3c.LJ(StringBuilderCache.release(sb), listLIZ);
                                return 1;
                            }
                            return -1;
                        }
                        return 2;
                    }
                });
            } else {
                LIZ(new C1741110vIg(params));
            }
        }
        if (params.isBuildSmallEmojis) {
            LIZ(new AbstractC1740950vIQ(params) { // from class: X.0vIi
                @Override // X.AbstractC1740950vIQ
                public final String LIZIZ() {
                    return "STICKER";
                }

                @Override // X.AbstractC1740950vIQ
                public final Integer LJ(ResourcesListAggregationResponse resourcesListAggregationResponse, boolean z) {
                    return null;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(params);
                    Intrinsics.checkNotNullParameter(params, "params");
                }

                @Override // X.AbstractC1740950vIQ
                public final void LJI(AbstractC1741360vJ5 fetchReason) {
                    Intrinsics.checkNotNullParameter(fetchReason, "fetchReason");
                    if (this.LIZ.showLastEmoji && (fetchReason instanceof C1741990vK6)) {
                        RecentSmallEmojiRepo.LIZ().getValue();
                    }
                }
            });
        }
        if (params.enableInteractiveEmoji) {
            LIZ(new C1740850vIG(params));
        }
        if (params.isBuildAudioEmoji) {
            LIZ(new AudioEmojiSource(params));
        }
        if (params.isBuildCloneXEmoji && PlatformAbility.LIZIZ.getInteraction().LJFF()) {
            LIZ(new C1740860vIH(params));
        }
        if (C1737630vD4.LIZ(params) && params.isBuildXEmoji) {
            LIZ(new C1740870vII(params));
        }
        if (params.enableShopEmoji) {
            LIZ(new C1740990vIU(params));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonSourceManager$loadEmojiData$provider$1, java.lang.Object] */
    public final void LIZIZ(List<String> tags, boolean z, final AbstractC1740950vIQ abstractC1740950vIQ) {
        Integer num;
        C1741110vIg c1741110vIg;
        Intrinsics.checkNotNullParameter(tags, "tags");
        if (((ArrayList) tags).isEmpty()) {
            if (abstractC1740950vIQ != null) {
                abstractC1740950vIQ.LJI(C1741950vK2.LIZ);
                return;
            }
            return;
        }
        final ?? r12 = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonSourceManager$loadEmojiData$provider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadEmojiData tags:");
        sb.append(tags);
        sb.append(" isForce:");
        sb.append(z);
        sb.append(" provider:");
        sb.append((Object) r12);
        IMLog.LIZ(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        if (z) {
            arrayList2.addAll(tags);
        } else {
            for (String str : tags) {
                ConcurrentHashMap<String, Integer> concurrentHashMap = LJFF;
                Integer num2 = concurrentHashMap.get(str);
                if ((num2 == null || num2.intValue() != 1) && ((num = concurrentHashMap.get(str)) == null || num.intValue() != 3)) {
                    arrayList2.add(str);
                } else {
                    Integer num3 = concurrentHashMap.get(str);
                    if (num3 != null && num3.intValue() == 1) {
                        arrayList.add(str);
                    }
                }
            }
        }
        final String string = null;
        if (!arrayList2.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                sb2.append((String) arrayList2.get(i));
                if (i != arrayList2.size() - 1) {
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            string = sb2.toString();
        }
        if (TextUtils.isEmpty(string)) {
            if (abstractC1740950vIQ != null) {
                abstractC1740950vIQ.LJI(C1741950vK2.LIZ);
                return;
            }
            return;
        }
        final C1741500vJJ c1741500vJJ = new C1741500vJJ();
        c1741500vJJ.LJFF = string;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            LJFF.put(it.next(), 3);
        }
        if (arrayList2.contains("CUSTOM_STICKER_PAGE")) {
            AbstractC1740950vIQ abstractC1740950vIQ2 = (AbstractC1740950vIQ) ((LinkedHashMap) this.LIZJ).get("CUSTOM_STICKER_PAGE");
            if ((abstractC1740950vIQ2 instanceof C1741460vJF) && abstractC1740950vIQ2 != null) {
                SelfEmojiDataRepository.b = 0;
            }
        }
        if (arrayList2.contains("TRENDING")) {
            AbstractC1740950vIQ abstractC1740950vIQ3 = (AbstractC1740950vIQ) ((LinkedHashMap) this.LIZJ).get("TRENDING");
            if ((abstractC1740950vIQ3 instanceof C1741110vIg) && (c1741110vIg = (C1741110vIg) abstractC1740950vIQ3) != null) {
                c1741110vIg.LJI = true;
            }
        }
        Task.call(new Callable() { // from class: X.0vIR
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x00fe  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0100  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x011e  */
            /* JADX WARN: Type inference failed for: r4v1 */
            /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r4v3 */
            /* JADX WARN: Type inference failed for: r9v0 */
            /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r9v2 */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() {
                /*
                    Method dump skipped, instructions count: 347
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC1740960vIR.call():java.lang.Object");
            }
        }, Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS314S0200000_34(arrayList2, this, 3), Task.UI_THREAD_EXECUTOR);
    }
}
