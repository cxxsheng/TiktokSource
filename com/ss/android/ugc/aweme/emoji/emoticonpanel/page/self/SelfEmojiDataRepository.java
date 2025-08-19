package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self;

import X.C1739920vGl;
import X.C1740710vI2;
import X.C1740940vIP;
import X.C1741500vJJ;
import X.C1741580vJR;
import X.C2177331A3c;
import X.CallableC1741470vJG;
import X.InterfaceC1741560vJP;
import Y.AConsumerS121S0100000_34;
import Y.AFunctionS466S0100000_34;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.emoji.experiment.SelfEmojiDataCursorCheckOpt;
import com.ss.android.ugc.aweme.emoji.experiment.SelfEmojiDataOptSetting;
import com.ss.android.ugc.aweme.emoji.experiment.SelfEmojiPageLoadSetting;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.EmojiResources;
import com.ss.android.ugc.aweme.emoji.model.EmojiResourcesResponse;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class SelfEmojiDataRepository implements InterfaceC1741560vJP {
    public static volatile boolean c;
    public static boolean e;
    public static boolean g;
    public static String l;
    public static final SelfEmojiDataRepository a = new SelfEmojiDataRepository();
    public static int b = -1;
    public static volatile int d = -1;
    public static final boolean f = ((Boolean) SelfEmojiDataOptSetting.LIZ.getValue()).booleanValue();
    public static final List<InterfaceC1741560vJP> h = new ArrayList();
    public static final int i = SelfEmojiPageLoadSetting.LIZ().LIZ();
    public static final int j = SelfEmojiPageLoadSetting.LIZ().LIZJ();
    public static int k = -1;

    /* renamed from: m, reason: collision with root package name */
    public static final CopyOnWriteArrayList<Emoji> f9692m = new CopyOnWriteArrayList<>();

    public static void LIZIZ() {
        int i2 = i + 1;
        CopyOnWriteArrayList<Emoji> copyOnWriteArrayList = f9692m;
        if (copyOnWriteArrayList.size() > i2) {
            copyOnWriteArrayList.subList(0, i2);
        }
    }

    public static String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SELF_EMOJIS");
        sb.append(C1740940vIP.LIZLLL());
        return StringBuilderCache.release(sb);
    }

    public static boolean LJI() {
        if (System.currentTimeMillis() - C1739920vGl.LIZ().LIZ.getLong("key_self_emoji_cache_time", 0L) < 7776000000L) {
            return true;
        }
        return false;
    }

    public final int LJFF() {
        if (d < 0) {
            d = C1739920vGl.LIZ().LIZ.getInt("key_self_emoji_count", 0);
        }
        return d;
    }

    public final boolean LJII() {
        if (Math.max(f9692m.size(), LJFF()) >= i) {
            return true;
        }
        return false;
    }

    public static void LJIIIZ() {
        if (NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            if (!C1740940vIP.LJ()) {
                return;
            }
            if (b != 3 || (g && f)) {
                LJIIIIZZ(false);
                return;
            }
            return;
        }
        Task.call(CallableC1741470vJG.a, Task.BACKGROUND_EXECUTOR).continueWith((Continuation) C1741580vJR.a, Task.UI_THREAD_EXECUTOR);
    }

    public static void LJIIJ(int i2) {
        d = i2;
        C1739920vGl.LIZ().LIZ.edit().putInt("key_self_emoji_count", i2).commit();
    }

    @Override // X.InterfaceC1741560vJP
    public final void onGetSelfEmojis(List<Emoji> list) {
        LIZIZ();
        Iterator it = ((ArrayList) h).iterator();
        while (it.hasNext()) {
            ((InterfaceC1741560vJP) it.next()).onGetSelfEmojis(f9692m);
        }
    }

    @Override // X.InterfaceC1741560vJP
    public final void r0(List<Emoji> list) {
        LIZIZ();
        Iterator it = ((ArrayList) h).iterator();
        while (it.hasNext()) {
            ((InterfaceC1741560vJP) it.next()).r0(f9692m);
        }
    }

    public static List LIZLLL(boolean z) {
        Long lValueOf;
        ArrayList arrayList = new ArrayList();
        if (z) {
            CopyOnWriteArrayList<Emoji> copyOnWriteArrayList = f9692m;
            if (CollectionUtils.isEmpty(copyOnWriteArrayList)) {
                copyOnWriteArrayList.addAll(C2177331A3c.LIZJ(Emoji.class, LJ()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refreshSelfEmojis: 读本地数据, size = ");
                sb.append(copyOnWriteArrayList.size());
                sb.append(", first Uri = ");
                Emoji emoji = (Emoji) CollectionsKt___CollectionsKt.firstOrNull((List) copyOnWriteArrayList);
                if (emoji != null) {
                    lValueOf = Long.valueOf(emoji.getId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                IMLog.i("SelfEmojiDataRepository", StringBuilderCache.release(sb));
            }
        }
        arrayList.addAll(f9692m);
        return arrayList;
    }

    public static void LJIIIIZZ(final boolean z) {
        final C1741500vJJ c1741500vJJ = new C1741500vJJ();
        if (b == 0) {
            return;
        }
        if (c && (z || !f)) {
            return;
        }
        final int size = 0;
        if (!z) {
            g = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmoticonSourceManager 收藏表情数据网络拉取，isLoadMore=");
        sb.append(z);
        IMLog.i("SelfEmojiDataRepository", StringBuilderCache.release(sb));
        b = 0;
        c1741500vJJ.LIZJ();
        if (z) {
            size = f9692m.size();
        }
        EmojiApiUtil.LIZ.getSelfPageEmojis(size, j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS466S0100000_34(new Function1<EmojiResourcesResponse, Integer>() { // from class: com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository$loadMoreSelfEmojiByPage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Integer invoke(EmojiResourcesResponse emojiResourcesResponse) {
                String str;
                List listLIZJ;
                EmojiResourcesResponse rsp = emojiResourcesResponse;
                Intrinsics.checkNotNullParameter(rsp, "rsp");
                c1741500vJJ.LIZ();
                String updateVersion = rsp.getUpdateVersion();
                boolean zIsComplete = rsp.isComplete();
                try {
                    BaseResponse.ServerTimeExtra serverTimeExtra = rsp.extra;
                    if (serverTimeExtra != null) {
                        str = serverTimeExtra.logid;
                    } else {
                        str = null;
                    }
                    if (rsp.status_code != 0) {
                        if (!z) {
                            CopyOnWriteArrayList<Emoji> copyOnWriteArrayList = SelfEmojiDataRepository.f9692m;
                            copyOnWriteArrayList.clear();
                            SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
                            copyOnWriteArrayList.addAll(C2177331A3c.LIZJ(Emoji.class, SelfEmojiDataRepository.LJ()));
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("EmoticonSourceManager getSelfPageEmojis complete,sDataStatus=fail,logId=");
                        sb2.append(str);
                        IMLog.i("SelfEmojiDataRepository", StringBuilderCache.release(sb2));
                        c1741500vJJ.LIZIZ("self_fetch_new", "self emoji response is wrong", false);
                        SelfEmojiDataRepository selfEmojiDataRepository2 = SelfEmojiDataRepository.a;
                        return 1;
                    }
                    SelfEmojiDataRepository selfEmojiDataRepository3 = SelfEmojiDataRepository.a;
                    SelfEmojiDataRepository.c = zIsComplete;
                    SelfEmojiDataRepository.k = rsp.getStickerEnableStatus();
                    SelfEmojiDataRepository.LJIIJ(rsp.getTotalCount());
                    if (!z) {
                        if (SelfEmojiDataRepository.l == null) {
                            SelfEmojiDataRepository.l = C1739920vGl.LIZ().LIZ.getString("key_self_emoji_version", "");
                        }
                        if (StringsKt__StringsJVMKt.equals(SelfEmojiDataRepository.l, updateVersion, true) && SelfEmojiDataRepository.LJI()) {
                            CopyOnWriteArrayList<Emoji> copyOnWriteArrayList2 = SelfEmojiDataRepository.f9692m;
                            copyOnWriteArrayList2.clear();
                            copyOnWriteArrayList2.addAll(C2177331A3c.LIZJ(Emoji.class, SelfEmojiDataRepository.LJ()));
                            if (!copyOnWriteArrayList2.isEmpty()) {
                                c1741500vJJ.LIZIZ("self_fetch_new", null, true);
                                return 3;
                            }
                        } else {
                            C1739920vGl.LIZ().LIZ.edit().putLong("key_self_emoji_cache_time", System.currentTimeMillis()).commit();
                            C1739920vGl.LIZ().LIZ.edit().putString("key_self_emoji_version", updateVersion).commit();
                        }
                    }
                    List<EmojiResources> resources = rsp.getResources();
                    if (resources != null && (!resources.isEmpty())) {
                        for (EmojiResources emojiResources : resources) {
                            if (1 == emojiResources.getPackageType()) {
                                SelfEmojiDataRepository selfEmojiDataRepository4 = SelfEmojiDataRepository.a;
                                List<String> forbiddenStickerIds = rsp.getForbiddenStickerIds();
                                List<Emoji> stickers = emojiResources.getStickers();
                                Intrinsics.checkNotNullExpressionValue(stickers, "getStickers(...)");
                                listLIZJ = SelfEmojiDataRepository.LIZJ(forbiddenStickerIds, stickers);
                                ArrayList arrayList = new ArrayList();
                                if (z) {
                                    if (((Boolean) SelfEmojiDataCursorCheckOpt.LIZ.getValue()).booleanValue() && size != SelfEmojiDataRepository.f9692m.size()) {
                                        IMLog.i("SelfEmojiDataRepository", "EmoticonSourceManager cursor not match");
                                        SelfEmojiDataRepository.c = false;
                                        c1741500vJJ.LIZIZ("self_fetch_new", "data range fail", false);
                                        return 1;
                                    }
                                    arrayList.addAll(SelfEmojiDataRepository.f9692m);
                                    arrayList.addAll(listLIZJ);
                                    C2177331A3c.LJ(SelfEmojiDataRepository.LJ(), arrayList);
                                } else {
                                    arrayList.addAll(listLIZJ);
                                    C2177331A3c.LJ(SelfEmojiDataRepository.LJ(), arrayList);
                                }
                            }
                        }
                        listLIZJ = null;
                    } else {
                        listLIZJ = null;
                    }
                    if (listLIZJ != null) {
                        if (!z) {
                            SelfEmojiDataRepository.f9692m.clear();
                        }
                        SelfEmojiDataRepository.f9692m.addAll(listLIZJ);
                    }
                    c1741500vJJ.LIZIZ("self_fetch_new", null, true);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("EmoticonSourceManager getSelfPageEmojis complete,sDataStatus=success,logId=");
                    sb3.append(str);
                    IMLog.i("SelfEmojiDataRepository", StringBuilderCache.release(sb3));
                    SelfEmojiDataRepository selfEmojiDataRepository5 = SelfEmojiDataRepository.a;
                    return 3;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.em.emo1.pag.self.SelfEmojiDataRepository$loadMoreSelfEmojiByPage$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    SelfEmojiDataRepository selfEmojiDataRepository6 = SelfEmojiDataRepository.a;
                    SelfEmojiDataRepository.c = false;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    c1741500vJJ.LIZIZ("self_fetch_new", e2.getMessage(), false);
                    return 1;
                }
            }
        }, 2)).subscribe(new AConsumerS121S0100000_34(new ALambdaS41S0010000_34(z, 0), 10), new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(c1741500vJJ, 15), 10));
    }

    public static List LIZJ(List list, List list2) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                Emoji emoji = (Emoji) it.next();
                String videoId = emoji.getVideoId();
                if (videoId == null || videoId.length() == 0 || !list.contains(videoId)) {
                    arrayList.add(emoji);
                }
            }
            return arrayList;
        }
        return list2;
    }

    @Override // X.InterfaceC1741560vJP
    public final void C3(String str, List list, boolean z) {
        LIZIZ();
        Iterator it = ((ArrayList) h).iterator();
        while (it.hasNext()) {
            ((InterfaceC1741560vJP) it.next()).C3(str, f9692m, z);
        }
    }

    @Override // X.InterfaceC1741560vJP
    public final void LLZZ(String str, List list, boolean z) {
        LIZIZ();
        Iterator it = ((ArrayList) h).iterator();
        while (it.hasNext()) {
            ((InterfaceC1741560vJP) it.next()).LLZZ(str, f9692m, z);
        }
    }

    @Override // X.InterfaceC1741560vJP
    public final void l(String str, List list, boolean z) {
        LIZIZ();
        Iterator it = ((ArrayList) h).iterator();
        while (it.hasNext()) {
            ((InterfaceC1741560vJP) it.next()).l(str, f9692m, z);
        }
    }

    @Override // X.InterfaceC1741560vJP
    public final void p(String str, boolean z, List list, List list2) {
        LIZIZ();
        Iterator it = ((ArrayList) h).iterator();
        while (it.hasNext()) {
            ((InterfaceC1741560vJP) it.next()).p(str, z, f9692m, list2);
        }
    }

    @Override // X.InterfaceC1741560vJP
    public final void y3(List<Emoji> list, Emoji emoji, boolean z, String str) {
        LIZIZ();
        Iterator it = ((ArrayList) h).iterator();
        while (it.hasNext()) {
            ((InterfaceC1741560vJP) it.next()).y3(f9692m, emoji, z, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r9, java.lang.String r10, java.util.List r11, boolean r12) {
        /*
            r8 = this;
            java.lang.String r0 = "emojiList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r3 = 1
            LIZLLL(r3)
            if (r12 != 0) goto L14
            X.0vJN r0 = new X.0vJN
            r0.<init>(r9, r10, r11, r12)
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZIZ(r0)
            return
        L14:
            r4 = 0
            if (r9 == r3) goto L8c
            r0 = 2
            if (r9 == r0) goto L47
            r0 = 3
            if (r9 == r0) goto L2c
            r0 = 5
            if (r9 == r0) goto L8c
            r0 = 6
            if (r9 == r0) goto L8c
        L23:
            X.0vJN r0 = new X.0vJN
            r0.<init>(r9, r10, r11, r12)
            com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZIZ(r0)
            return
        L2c:
            int r1 = r8.LJFF()
            int r0 = r11.size()
            int r1 = r1 - r0
            LJIIJ(r1)
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.emoji.model.Emoji> r1 = com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository.f9692m
            r1.removeAll(r11)
            java.lang.String r0 = LJ()
            X.C2177331A3c.LJ(r0, r1)
            com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository.g = r3
            goto L23
        L47:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r7 = r11.iterator()
        L50:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L76
            java.lang.Object r5 = r7.next()
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.emoji.model.Emoji> r0 = com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository.f9692m
            java.util.Iterator r2 = r0.iterator()
        L60:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L50
            java.lang.Object r1 = r2.next()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r0 == 0) goto L60
            if (r1 == 0) goto L50
            r6.add(r1)
            goto L50
        L76:
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.emoji.model.Emoji> r1 = com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository.f9692m
            java.util.Set r0 = kotlin.collections.CollectionsKt.toSet(r6)
            r1.removeAll(r0)
            r1.addAll(r4, r6)
            java.lang.String r0 = LJ()
            X.C2177331A3c.LJ(r0, r1)
            com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository.g = r3
            goto L23
        L8c:
            int r1 = r8.LJFF()
            int r0 = r11.size()
            int r1 = r1 + r0
            LJIIJ(r1)
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.emoji.model.Emoji> r1 = com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository.f9692m
            r1.removeAll(r11)
            r1.addAll(r4, r11)
            java.lang.String r0 = LJ()
            X.C2177331A3c.LJ(r0, r1)
            com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository.g = r3
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository.LIZ(int, java.lang.String, java.util.List, boolean):void");
    }
}
