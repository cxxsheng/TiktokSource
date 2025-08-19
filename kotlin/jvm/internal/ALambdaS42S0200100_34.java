package kotlin.jvm.internal;

import X.C1631820sSP;
import X.C1733080v5j;
import X.C1740410vHY;
import X.C1741020vIX;
import X.C1741410vJA;
import X.C1741550vJO;
import X.C1752000vaF;
import X.C1752030vaI;
import X.C1838840xqJ;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C399800FfD;
import X.InterfaceC1742070vKE;
import X.RunnableC504100Jj3;
import Y.AConsumerS121S0100000_34;
import Y.AContinuationS300S0200000_12;
import android.os.SystemClock;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiViewModel;
import com.ss.android.ugc.aweme.emoji.aiemoji.model.AIEmojiAddResponse;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.store.detail.ResourceDetailPreloadHelper;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.ImTaskQueueManager;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.QueueType;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.sharedalbum.SharedAlbumVideoViewHolder;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.EncryptModel;
import com.ss.android.ugc.aweme.im.service.model.AwemeEmojiReplyResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public class ALambdaS42S0200100_34 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS42S0200100_34 aLambdaS42S0200100_34, Object obj) {
        ((Function1) aLambdaS42S0200100_34.l0).invoke((String) obj);
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ch.kb removeTask cost ");
        sb.append(System.currentTimeMillis() - aLambdaS42S0200100_34.j2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ConcurrentHashMap<QueueType, CopyOnWriteArrayList<Runnable>> concurrentHashMap = ImTaskQueueManager.LIZ;
        ImTaskQueueManager.LIZIZ(QueueType.QUEUE_MEDIA_COMPILE_SCENE, (RunnableC504100Jj3) aLambdaS42S0200100_34.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS42S0200100_34 aLambdaS42S0200100_34, Object obj) {
        String playUrl;
        C1752000vaF c1752000vaF = (C1752000vaF) obj;
        if (c1752000vaF != null && c1752000vaF.LJFF()) {
            C1752030vaI c1752030vaI = ((SharedAlbumVideoViewHolder) aLambdaS42S0200100_34.l1).l;
            EncryptModel encryptModelLIZIZ = c1752000vaF.LIZIZ();
            if (encryptModelLIZIZ != null) {
                playUrl = encryptModelLIZIZ.getPlayUrl();
            } else {
                playUrl = null;
            }
            c1752030vaI.LJI = playUrl;
            ((SharedAlbumVideoViewHolder) aLambdaS42S0200100_34.l1).l.getClass();
            ((Function0) aLambdaS42S0200100_34.l0).invoke();
            SharedAlbumVideoViewHolder sharedAlbumVideoViewHolder = (SharedAlbumVideoViewHolder) aLambdaS42S0200100_34.l1;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS42S0200100_34.j2;
            sharedAlbumVideoViewHolder.getClass();
            C1838840xqJ.LIZIZ.LIZLLL().LIZ(jElapsedRealtime, "0", true);
        } else {
            ((SharedAlbumVideoViewHolder) aLambdaS42S0200100_34.l1).l.LJI = "";
            C1838840xqJ.LIZIZ.LIZLLL().LIZ(SystemClock.elapsedRealtime() - aLambdaS42S0200100_34.j2, ProfileManager.VERSION, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS42S0200100_34 aLambdaS42S0200100_34, Object obj) {
        final List list = (List) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload completed, size: ");
        sb.append(list.size());
        IMLog.i(StringBuilderCache.release(sb));
        if (((AIEmojiViewModel) aLambdaS42S0200100_34.l1).f9689t) {
            IMLog.LIZJ("cancelAddEmoji upload");
        } else {
            IMLog.i("requestAddAIEmoji");
            AIEmojiViewModel aIEmojiViewModel = (AIEmojiViewModel) aLambdaS42S0200100_34.l1;
            Intrinsics.checkNotNull(list);
            final Function1 function1 = (Function1) aLambdaS42S0200100_34.l0;
            final long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS42S0200100_34.j2;
            aIEmojiViewModel.getClass();
            Disposable disposableSubscribe = EmojiApiUtil.LIZ.addAIEmoji(new C399800FfD(list), aIEmojiViewModel.w).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new Function1<AIEmojiAddResponse, Unit>() { // from class: com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiViewModel$requestAddAIEmoji$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AIEmojiAddResponse aIEmojiAddResponse) {
                    Integer numValueOf;
                    List<Emoji> stickerList;
                    AIEmojiAddResponse aIEmojiAddResponse2 = aIEmojiAddResponse;
                    C1741550vJO c1741550vJO = new C1741550vJO(aIEmojiAddResponse2, list, Long.valueOf(jCurrentTimeMillis));
                    Resources resourcesLJJLIIIJLLLLLLLZ = aIEmojiAddResponse2.LJJLIIIJLLLLLLLZ();
                    if (resourcesLJJLIIIJLLLLLLLZ != null && !CollectionUtils.isEmpty(resourcesLJJLIIIJLLLLLLLZ.getStickerList())) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("add sticker, size: ");
                        List<Emoji> stickerList2 = resourcesLJJLIIIJLLLLLLLZ.getStickerList();
                        Resources resources = null;
                        if (stickerList2 != null) {
                            numValueOf = Integer.valueOf(stickerList2.size());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb2.append(", status: ");
                        sb2.append(aIEmojiAddResponse2.LJJLIIIJLJLI());
                        IMLog.i(StringBuilderCache.release(sb2));
                        Iterator<Resources> it = C1741020vIX.LIZ.LIZIZ().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Resources next = it.next();
                            if (next.getId() == resourcesLJJLIIIJLLLLLLLZ.getId()) {
                                resources = next;
                                break;
                            }
                        }
                        Resources resources2 = resources;
                        if (resources2 == null) {
                            C1741020vIX.LIZ.LIZ(aIEmojiAddResponse2.LJJLIIIJLLLLLLLZ());
                        } else {
                            List<Emoji> stickerList3 = resourcesLJJLIIIJLLLLLLLZ.getStickerList();
                            if (stickerList3 != null && (stickerList = resources2.getStickerList()) != null) {
                                stickerList.addAll(0, stickerList3);
                            }
                            C1741020vIX c1741020vIX = C1741020vIX.LIZ;
                            List<Emoji> list2 = resources2.getStickerList();
                            if (list2 == null) {
                                list2 = CollectionsKt__CollectionsKt.emptyList();
                            }
                            synchronized (c1741020vIX) {
                                Intrinsics.checkNotNullParameter(list2, "list");
                                LinkedHashMap<Resources, List<Emoji>> linkedHashMap = C1741020vIX.LIZIZ;
                                if (linkedHashMap.containsKey(resources2) || C1741020vIX.LIZJ.contains(resources2)) {
                                    if (list2.isEmpty()) {
                                        c1741020vIX.LJI(resources2);
                                        Lazy lazy = ResourceDetailPreloadHelper.LIZ;
                                        ResourceDetailPreloadHelper.LIZ(Long.valueOf(resources2.getId()));
                                    } else {
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                        for (Map.Entry<Resources, List<Emoji>> entry : linkedHashMap.entrySet()) {
                                            if (resources2.getId() == entry.getKey().getId()) {
                                                linkedHashMap2.put(resources2, list2);
                                            } else {
                                                linkedHashMap2.put(entry.getKey(), entry.getValue());
                                            }
                                        }
                                        LinkedList linkedList = new LinkedList();
                                        Iterator<Resources> it2 = C1741020vIX.LIZJ.iterator();
                                        while (it2.hasNext()) {
                                            Resources next2 = it2.next();
                                            if (resources2.getId() == next2.getId()) {
                                                linkedList.add(resources2);
                                            } else {
                                                linkedList.add(next2);
                                            }
                                        }
                                        LinkedHashMap<Resources, List<Emoji>> linkedHashMap3 = C1741020vIX.LIZIZ;
                                        linkedHashMap3.clear();
                                        linkedHashMap3.putAll(linkedHashMap2);
                                        LinkedList<Resources> linkedList2 = C1741020vIX.LIZJ;
                                        linkedList2.clear();
                                        linkedList2.addAll(linkedList);
                                        Iterator<InterfaceC1742070vKE> it3 = C1741020vIX.LIZLLL.iterator();
                                        while (it3.hasNext()) {
                                            it3.next().LIZ(new C1740410vHY(new C1741410vJA(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(resources2.getId())))));
                                        }
                                    }
                                }
                            }
                        }
                        Task.call(new Callable() { // from class: X.0vI5
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                C1740370vHU.LIZIZ(C1741020vIX.LIZ.LIZIZ());
                                return Unit.INSTANCE;
                            }
                        }, ThreadPoolHelper.getIOExecutor()).continueWith(new AContinuationS300S0200000_12(function1, c1741550vJO, 0), Task.UI_THREAD_EXECUTOR);
                    } else {
                        IMLog.LIZJ("add no sticker");
                        function1.invoke(c1741550vJO);
                    }
                    return Unit.INSTANCE;
                }
            }, 3), new AConsumerS121S0100000_34(new ALambdaS896S0100000_12(function1, (Function1<? super Long, Unit>) 262), 3));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            aIEmojiViewModel.h.add(disposableSubscribe);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS42S0200100_34 aLambdaS42S0200100_34, Object obj) {
        boolean z;
        String str;
        BaseResponse.ServerTimeExtra serverTimeExtra;
        List<String> emojiList;
        C1631820sSP c1631820sSP = (C1631820sSP) obj;
        int size = 0;
        if (c1631820sSP.LIZ != null) {
            Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS42S0200100_34.l0;
            if (!booleanRef.element) {
                booleanRef.element = true;
                long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS42S0200100_34.j2;
                IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("queryAwemeRecEmoji cost: ");
                sb.append(jCurrentTimeMillis);
                sb.append(", success=");
                sb.append(!c1631820sSP.LIZLLL());
                sb.append(",isOnNext=");
                sb.append(c1631820sSP.LJ());
                sb.append(", isOnComplete=");
                if (c1631820sSP.LIZ == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                String strRelease = StringBuilderCache.release(sb);
                String message = null;
                IMLog2.LIZ(iMModuleTag, strRelease, null);
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJIJJLI(jCurrentTimeMillis, "duration");
                c1849320y7D.LJJIFFI("source", ((C1733080v5j) aLambdaS42S0200100_34.l1).LJ);
                AwemeEmojiReplyResponse awemeEmojiReplyResponse = (AwemeEmojiReplyResponse) c1631820sSP.LIZJ();
                if (awemeEmojiReplyResponse != null && (emojiList = awemeEmojiReplyResponse.getEmojiList()) != null) {
                    size = emojiList.size();
                }
                c1849320y7D.LJIL(size, "data_count");
                c1849320y7D.LJJIFFI("aweme_id", ((C1733080v5j) aLambdaS42S0200100_34.l1).LIZ);
                c1849320y7D.LJIL(1 ^ (c1631820sSP.LIZLLL() ? 1 : 0), "success");
                BaseResponse baseResponse = (BaseResponse) c1631820sSP.LIZJ();
                if (baseResponse != null && (serverTimeExtra = baseResponse.extra) != null) {
                    str = serverTimeExtra.logid;
                } else {
                    str = null;
                }
                c1849320y7D.LJJIFFI("log_id", str);
                if (c1631820sSP.LIZLLL()) {
                    Throwable thLIZIZ = c1631820sSP.LIZIZ();
                    if (thLIZIZ != null) {
                        message = thLIZIZ.getMessage();
                    }
                    c1849320y7D.LJJIFFI("error_msg", message);
                }
                C1866710yZG.LJFF("im_aweme_rec_emoji_tech", c1849320y7D.builder());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS42S0200100_34) (LINE:67239943) kotlin.jvm.internal.ALambdaS42S0200100_34.l1 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS42S0200100_34(Function1 function1, Function1<? super String, Unit> function12, long j, RunnableC504100Jj3 runnableC504100Jj3) {
        Object obj;
        super(1);
        this.$t = runnableC504100Jj3;
        this.l0 = function1;
        this.j2 = function12;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS42S0200100_34) (LINE:67305472) kotlin.jvm.internal.ALambdaS42S0200100_34.$t int, block:B:2:0x0000 */
    public ALambdaS42S0200100_34(AIEmojiViewModel aIEmojiViewModel, AIEmojiViewModel aIEmojiViewModel2, Function1<? super C1741550vJO, Unit> function1, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = aIEmojiViewModel;
        this.l0 = aIEmojiViewModel2;
        this.j2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS42S0200100_34(Ref.BooleanRef booleanRef, long j, C1733080v5j c1733080v5j, int i) {
        super(1);
        this.$t = i;
        this.l0 = booleanRef;
        this.j2 = j;
        this.l1 = c1733080v5j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS42S0200100_34) (LINE:67436551) kotlin.jvm.internal.ALambdaS42S0200100_34.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS42S0200100_34(SharedAlbumVideoViewHolder sharedAlbumVideoViewHolder, SharedAlbumVideoViewHolder sharedAlbumVideoViewHolder2, long j, Function0<Unit> function0) {
        Object obj;
        super(1);
        this.$t = function0;
        this.l1 = sharedAlbumVideoViewHolder;
        this.j2 = sharedAlbumVideoViewHolder2;
        this.l0 = obj;
    }
}
