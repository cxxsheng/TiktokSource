package com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume;

import X.AbstractC1665450tKe;
import X.C1339490kqu;
import X.C1340330ksG;
import X.C1665280tKN;
import X.C21629519e6;
import X.C418520GMl;
import X.InterfaceC1653220t0v;
import X.InterfaceC1654620t3B;
import X.InterfaceC1665310tKQ;
import X.InterfaceC1665460tKf;
import X.InterfaceC1666960tN5;
import X.InterfaceC1667750tOM;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoReplyStruct;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStructExtKt;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.ugc.aweme.SharePostInfo;
import com.ss.ugc.aweme.TextInteractionStickerStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedInteractStickerManager {
    public static final String LJIIZILJ;
    public static final String LJIJ;
    public static final String LJIJI;
    public static final String LJIJJ;
    public static final String LJIJJLI;
    public final InterfaceC1665460tKf LIZ;
    public Aweme LIZIZ;
    public InterfaceC1666960tN5 LIZJ;
    public InterfaceC1654620t3B LIZLLL;
    public C1665280tKN LJ;
    public IPlayerManager LJFF;
    public InterfaceC1653220t0v LJI;
    public InterfaceC1667750tOM LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public long LJIIJ;
    public InterfaceC1665310tKQ LJIIJJI;
    public String LJIIL;
    public AbstractC1665450tKe LJIILIIL;
    public String LJIILJJIL;
    public InteractStickerParams.InteractSceneType LJIILL;
    public String LJIILLIIL;

    public final void LIZJ() {
        ToolsLogUtil.e(C418520GMl.LIZIZ, "[FeedInteractStickerManager#clearData]");
        AbstractC1665450tKe abstractC1665450tKe = this.LJIILIIL;
        if (abstractC1665450tKe == null) {
            return;
        }
        abstractC1665450tKe.LJIJJLI();
    }

    public final InteractStickerParams LJFF() {
        AbstractC1665450tKe abstractC1665450tKe = this.LJIILIIL;
        if (abstractC1665450tKe != null) {
            return abstractC1665450tKe.LJJ();
        }
        return null;
    }

    static {
        new Object() { // from class: X.0tKg
        };
        LJIIZILJ = "information";
        LJIJ = "com.android.information";
        LJIJI = "com.apple.quicktime.information";
        LJIJJ = "com.bytedance.info";
        LJIJJLI = "interaction_stickers";
    }

    public final void LIZIZ() {
        String logExtra;
        String pageFrom;
        long jLongValue;
        VideoReplyStruct videoReplyStruct;
        AwemeRawAd awemeRawAdLIZIZ;
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        InteractStickerParams interactStickerParams = new InteractStickerParams();
        interactStickerParams.LJIILJJIL = this.LIZJ;
        interactStickerParams.LJIILIIL = this.LIZLLL;
        interactStickerParams.LJIILL = this.LJII;
        interactStickerParams.LJIILLIIL = this.LJIIJJI;
        interactStickerParams.LJIJI = this.LJ;
        interactStickerParams.LIZJ = C1340330ksG.LIZLLL(this.LIZIZ);
        interactStickerParams.LIZLLL = C1340330ksG.LIZJ(this.LIZIZ);
        interactStickerParams.LJIIJJI = this.LJIIIIZZ;
        interactStickerParams.LJ = this.LJIIIZ;
        interactStickerParams.LJFF = this.LJIIJ;
        Aweme aweme = this.LIZIZ;
        String requestId = null;
        if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            logExtra = awemeRawAdLIZIZ3.getLogExtra();
        } else {
            logExtra = null;
        }
        interactStickerParams.LJI = logExtra;
        Aweme aweme2 = this.LIZIZ;
        if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
            pageFrom = awemeRawAdLIZIZ2.getPageFrom();
        } else {
            pageFrom = null;
        }
        interactStickerParams.LJII = pageFrom;
        Aweme aweme3 = this.LIZIZ;
        if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        interactStickerParams.LJIIIIZZ = jLongValue;
        Aweme aweme4 = this.LIZIZ;
        Intrinsics.checkNotNull(aweme4);
        interactStickerParams.LJIIIZ = C1339490kqu.LIZIZ(aweme4);
        Aweme aweme5 = this.LIZIZ;
        if (aweme5 != null) {
            videoReplyStruct = aweme5.getVideoReplyStruct();
        } else {
            videoReplyStruct = null;
        }
        interactStickerParams.LJIJJ = videoReplyStruct;
        interactStickerParams.LJIJJLI = LJ(this.LIZIZ);
        Aweme aweme6 = this.LIZIZ;
        if (aweme6 != null) {
            requestId = aweme6.getRequestId();
        }
        interactStickerParams.LJIIJ = requestId;
        interactStickerParams.LJIIL = false;
        interactStickerParams.LJJI = this.LJIIL;
        interactStickerParams.LJJ = this.LJIILLIIL;
        if (Intrinsics.areEqual("record_inspire_detail", this.LJIILJJIL) || Intrinsics.areEqual("recent_delete", this.LJIILJJIL)) {
            interactStickerParams.LJIL = InteractStickerParams.InteractSceneType.VIEW;
        }
        InteractStickerParams.InteractSceneType interactSceneType = this.LJIILL;
        if (interactSceneType != null) {
            interactStickerParams.LJIL = interactSceneType;
        }
        AbstractC1665450tKe abstractC1665450tKe = this.LJIILIIL;
        if (abstractC1665450tKe != null) {
            abstractC1665450tKe.LJIJI(interactStickerParams);
        }
    }

    public final void LIZ() {
        Aweme aweme;
        SharePostInfo sharePostInfo;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FeedInteractStickerManager#bindAwemeStickersData] aweme id: ");
        Aweme aweme2 = this.LIZIZ;
        String aid = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        sb.append(aid);
        ToolsLogUtil.e(c418520GMl, StringBuilderCache.release(sb));
        Aweme aweme3 = this.LIZIZ;
        if (aweme3 != null && aweme3.getInteractStickerStructs() != null) {
            Aweme aweme4 = this.LIZIZ;
            Intrinsics.checkNotNull(aweme4);
            ArrayList<InteractStickerStruct> arrayList = new ArrayList<>(aweme4.getInteractStickerStructs());
            Function1<InteractStickerStruct, Boolean> interactStickerFilter = this.LIZ.getInteractStickerFilter();
            if (interactStickerFilter != null) {
                ArrayList<InteractStickerStruct> arrayList2 = new ArrayList<>();
                Iterator<InteractStickerStruct> it = arrayList.iterator();
                while (it.hasNext()) {
                    InteractStickerStruct next = it.next();
                    Intrinsics.checkNotNull(next);
                    if (interactStickerFilter.invoke(next).booleanValue()) {
                        arrayList2.add(next);
                    }
                }
                arrayList = arrayList2;
            }
            Aweme aweme5 = this.LIZIZ;
            if (aweme5 != null && aweme5.isProhibited() && ((aweme = this.LIZIZ) == null || (sharePostInfo = aweme.sharePostInfo) == null || !sharePostInfo.needShareBackup)) {
                arrayList = new ArrayList<>();
            }
            if (CollectionUtils.isEmpty(arrayList)) {
                if (this.LJIILIIL != null) {
                    LJIIIIZZ(new ArrayList<>());
                    return;
                }
                return;
            }
            if (this.LJIILIIL == null) {
                AbstractC1665450tKe abstractC1665450tKeLLJJJIL = this.LIZ.LLJJJIL();
                this.LJIILIIL = abstractC1665450tKeLLJJJIL;
                if (abstractC1665450tKeLLJJJIL != null) {
                    abstractC1665450tKeLLJJJIL.LJJIIZI(this.LIZIZ);
                }
                AbstractC1665450tKe abstractC1665450tKe = this.LJIILIIL;
                if (abstractC1665450tKe != null) {
                    abstractC1665450tKe.LJJI();
                }
                LIZIZ();
            }
            if (PhotosService.LIZIZ.LJIIL(this.LIZIZ) && !C21629519e6.LJJJZ(this.LIZIZ) && !C21629519e6.LJJJLIIL(this.LIZIZ)) {
                ArrayList arrayList3 = new ArrayList();
                Iterator<InteractStickerStruct> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    InteractStickerStruct next2 = it2.next();
                    if (next2.isGlobalStickerStruct()) {
                        arrayList3.add(next2);
                    }
                }
                ArrayList<InteractStickerStruct> arrayList4 = new ArrayList<>(arrayList3);
                LJIIL(arrayList4);
                LJIIIIZZ(arrayList4);
                return;
            }
            LJIIL(arrayList);
            LJIIIIZZ(arrayList);
            return;
        }
        if (this.LJIILIIL != null) {
            LJIIIIZZ(new ArrayList<>());
        }
    }

    public final void LJIIJJI(Aweme aweme) {
        this.LIZIZ = aweme;
        AbstractC1665450tKe abstractC1665450tKe = this.LJIILIIL;
        if (abstractC1665450tKe != null) {
            abstractC1665450tKe.LJJIIZI(aweme);
        }
    }

    public FeedInteractStickerManager(InterfaceC1665460tKf widgetFactory) {
        Intrinsics.checkNotNullParameter(widgetFactory, "widgetFactory");
        this.LIZ = widgetFactory;
        this.LJIIIIZZ = true;
        this.LJIIJ = -1L;
        this.LJIILLIIL = "";
    }

    public final void LJIIJ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        AbstractC1665450tKe abstractC1665450tKe = this.LJIILIIL;
        if (abstractC1665450tKe != null) {
            abstractC1665450tKe.LJJIIZ(new ALambdaS864S0100000_33(block, (Function0<Unit>) 990));
        }
    }

    public final boolean LIZLLL(String str) {
        Aweme aweme;
        List<TextExtraStruct> textExtra;
        Object next;
        if (!TextUtils.isEmpty(str) && (aweme = this.LIZIZ) != null && (textExtra = aweme.getTextExtra()) != null) {
            Iterator<T> it = textExtra.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((TextExtraStruct) next).getHashTagName(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            TextExtraStruct textExtraStruct = (TextExtraStruct) next;
            if (textExtraStruct != null) {
                return textExtraStruct.isCommerce();
            }
        }
        return false;
    }

    public final void LJIIIIZZ(ArrayList<InteractStickerStruct> arrayList) {
        AbstractC1665450tKe abstractC1665450tKe;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FeedInteractStickerManager#putAwemeStickerDataToDataCenterImpl] structs.size ");
        sb.append(arrayList.size());
        ToolsLogUtil.e(c418520GMl, StringBuilderCache.release(sb));
        if (ABManager.getInstance().getBooleanValue(true, "interact_sticker_feed_clear_switch", 31744, true) && (abstractC1665450tKe = this.LJIILIIL) != null) {
            abstractC1665450tKe.LJIJJLI();
        }
        AbstractC1665450tKe abstractC1665450tKe2 = this.LJIILIIL;
        if (abstractC1665450tKe2 != null) {
            abstractC1665450tKe2.LJIJJ(arrayList, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r2.getUserId() == null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        r0 = r2.getUserId();
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            java.lang.String r5 = ""
            if (r6 != 0) goto L5
            return r5
        L5:
            java.util.List r0 = r6.getTextExtra()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 == 0) goto L10
            return r5
        L10:
            java.util.concurrent.CopyOnWriteArrayList r1 = new java.util.concurrent.CopyOnWriteArrayList     // Catch: java.lang.Exception -> L4e
            r1.<init>()     // Catch: java.lang.Exception -> L4e
            java.util.List r0 = r6.getTextExtra()     // Catch: java.lang.Exception -> L4e
            if (r0 != 0) goto L1f
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Exception -> L4e
        L1f:
            r1.addAll(r0)     // Catch: java.lang.Exception -> L4e
            java.util.Iterator r3 = r1.iterator()     // Catch: java.lang.Exception -> L4e
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Exception -> L4e
        L2b:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Exception -> L4e
            if (r0 == 0) goto L69
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Exception -> L4e
            com.ss.android.ugc.aweme.model.TextExtraStruct r2 = (com.ss.android.ugc.aweme.model.TextExtraStruct) r2     // Catch: java.lang.Exception -> L4e
            if (r2 == 0) goto L2b
            int r1 = r2.getSubtype()     // Catch: java.lang.Exception -> L4e
            r0 = 2
            if (r1 != r0) goto L2b
            java.lang.String r0 = r2.getUserId()     // Catch: java.lang.Exception -> L4e
            if (r0 == 0) goto L69
            java.lang.String r0 = r2.getUserId()     // Catch: java.lang.Exception -> L4e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> L4e
            return r0
        L4e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.st.inf2.int3.con9.fee42"
            java.lang.String r2 = "gawcom1usid"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.0GMl r2 = X.C418520GMl.LIZIZ
            java.lang.String r1 = "[FeedInteractStickerManager#getAwemeCommentUserId] aweme id: "
            java.lang.String r0 = r6.getAid()
            java.lang.String r0 = O.O.C(r1, r0)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.e(r2, r0)
        L69:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager.LJ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    public final void LJIIIZ(ArrayList<InteractStickerStruct> arrayList) {
        Integer numValueOf;
        AbstractC1665450tKe abstractC1665450tKe;
        List<InteractStickerStruct> arrayList2;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[FeedInteractStickerManager#putVideoStickerDataToDataCenterImpl] data.size ");
        if (arrayList != null) {
            numValueOf = Integer.valueOf(arrayList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ToolsLogUtil.e(c418520GMl, StringBuilderCache.release(sb));
        if (arrayList != null && (!arrayList.isEmpty()) && (abstractC1665450tKe = this.LJIILIIL) != null) {
            Aweme aweme = this.LIZIZ;
            if (aweme == null || (arrayList2 = aweme.getInteractStickerStructs()) == null) {
                arrayList2 = new ArrayList<>();
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            LJIIL(arrayList3);
            abstractC1665450tKe.LJIJJ(arrayList3, arrayList);
        }
    }

    public final void LJIIL(List<? extends InteractStickerStruct> list) {
        List<TextInteractionStickerStruct> textInteraction;
        String hashtagName;
        for (InteractStickerStruct interactStickerStruct : list) {
            int type = interactStickerStruct.getType();
            if (type != 9) {
                if (type == 13 && (textInteraction = interactStickerStruct.getTextInteraction()) != null) {
                    Iterator<T> it = textInteraction.iterator();
                    while (it.hasNext()) {
                        HashtagStruct hashtagStruct = ((TextInteractionStickerStruct) it.next()).hashtagInfo;
                        if (hashtagStruct != null) {
                            hashtagStruct.setCommerce(LIZLLL(hashtagStruct.getHashtagName()));
                        }
                    }
                }
            } else {
                HashtagStruct hashtagInfo = interactStickerStruct.getHashtagInfo();
                if (hashtagInfo != null) {
                    HashtagStruct hashtagInfo2 = interactStickerStruct.getHashtagInfo();
                    if (hashtagInfo2 != null) {
                        hashtagName = hashtagInfo2.getHashtagName();
                    } else {
                        hashtagName = null;
                    }
                    hashtagInfo.setCommerce(LIZLLL(hashtagName));
                }
            }
        }
    }

    public final void LJI(InteractStickerStruct interactStickerStruct) {
        String str;
        String str2;
        String str3;
        String str4;
        VideoReplyStruct videoReplyStruct;
        C1665280tKN c1665280tKN;
        C1665280tKN c1665280tKN2;
        C1665280tKN c1665280tKN3;
        C1665280tKN c1665280tKN4;
        InteractStickerParams interactStickerParamsLJFF = LJFF();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Long lValueOf = null;
        if (interactStickerParamsLJFF != null && (c1665280tKN4 = interactStickerParamsLJFF.LJIJI) != null) {
            str = c1665280tKN4.LIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (interactStickerParamsLJFF != null && (c1665280tKN3 = interactStickerParamsLJFF.LJIJI) != null) {
            str2 = c1665280tKN3.LIZJ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        if (interactStickerParamsLJFF != null && (c1665280tKN2 = interactStickerParamsLJFF.LJIJI) != null) {
            str3 = c1665280tKN2.LIZLLL;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", str3);
        if (interactStickerParamsLJFF != null && (c1665280tKN = interactStickerParamsLJFF.LJIJI) != null) {
            str4 = c1665280tKN.LIZIZ;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str4);
        if (interactStickerParamsLJFF != null && (videoReplyStruct = interactStickerParamsLJFF.LJIJJ) != null) {
            lValueOf = Long.valueOf(videoReplyStruct.getCommentId());
        }
        eventMapBuilderNewBuilder.appendParam("reply_comment_id", String.valueOf(lValueOf));
        eventMapBuilderNewBuilder.appendParam("reply_user_id", LJ(this.LIZIZ));
        eventMapBuilderNewBuilder.appendParam("comment_sticker_type", InteractStickerStructExtKt.LIZ(interactStickerStruct));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_sticker_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager", "com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager", "mobCommentStickerShow", "(Lcom/ss/android/ugc/aweme/sticker/data/InteractStickerStruct;)V", "0");
    }

    public final void LJII(InteractStickerStruct interactStickerStruct) {
        C1665280tKN c1665280tKN;
        String str;
        String str2;
        String str3;
        String str4;
        String hashtagId;
        String hashtagName;
        int i;
        String str5;
        String str6;
        String str7;
        InteractStickerParams interactStickerParamsLJFF = LJFF();
        String str8 = null;
        if (interactStickerParamsLJFF != null) {
            c1665280tKN = interactStickerParamsLJFF.LJIJI;
        } else {
            c1665280tKN = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (c1665280tKN != null) {
            str = c1665280tKN.LIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (c1665280tKN != null) {
            str2 = c1665280tKN.LIZIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        if (c1665280tKN != null) {
            str3 = c1665280tKN.LIZJ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str3);
        if (c1665280tKN != null) {
            str4 = c1665280tKN.LIZLLL;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", str4);
        HashtagStruct hashtagInfo = interactStickerStruct.getHashtagInfo();
        if (hashtagInfo != null) {
            hashtagId = hashtagInfo.getHashtagId();
        } else {
            hashtagId = null;
        }
        eventMapBuilderNewBuilder.appendParam("tag_id", hashtagId);
        HashtagStruct hashtagInfo2 = interactStickerStruct.getHashtagInfo();
        if (hashtagInfo2 != null) {
            hashtagName = hashtagInfo2.getHashtagName();
        } else {
            hashtagName = null;
        }
        eventMapBuilderNewBuilder.appendParam("tag_name", hashtagName);
        if (interactStickerStruct.getType() == 12) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_nearby_tag", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tag_prop_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager", "com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager", "mobHashtagStickerShow", "(Lcom/ss/android/ugc/aweme/sticker/data/InteractStickerStruct;)V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        if (c1665280tKN != null) {
            str5 = c1665280tKN.LIZ;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder2.appendParam("enter_from", str5);
        if (c1665280tKN != null) {
            str6 = c1665280tKN.LIZIZ;
        } else {
            str6 = null;
        }
        eventMapBuilderNewBuilder2.appendParam("author_id", str6);
        if (c1665280tKN != null) {
            str7 = c1665280tKN.LIZJ;
        } else {
            str7 = null;
        }
        eventMapBuilderNewBuilder2.appendParam("group_id", str7);
        if (c1665280tKN != null) {
            str8 = c1665280tKN.LIZLLL;
        }
        eventMapBuilderNewBuilder2.appendParam("log_pb", str8);
        eventMapBuilderNewBuilder2.appendParam("at_cnt", 0);
        eventMapBuilderNewBuilder2.appendParam("tag_cnt", 1);
        eventMapBuilderNewBuilder2.appendParam("enter_method", "prop");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hashtag_at_sticker_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager", "com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager", "mobHashtagStickerShow", "(Lcom/ss/android/ugc/aweme/sticker/data/InteractStickerStruct;)V", "0");
    }

    public final void LJIILIIL(String modeName, boolean z) {
        Intrinsics.checkNotNullParameter(modeName, "modeName");
        AbstractC1665450tKe abstractC1665450tKe = this.LJIILIIL;
        if (abstractC1665450tKe != null) {
            abstractC1665450tKe.LJJIJIIJIL(modeName, z);
        }
    }
}
