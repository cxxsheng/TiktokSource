package com.ss.android.ugc.aweme.im.innerstream.impl.provider;

import X.C1729600v07;
import X.C1731290v2q;
import X.C1731650v3Q;
import X.C1731730v3Y;
import X.C1737120vCF;
import X.C1737140vCH;
import X.C196200iT;
import X.C196300iU;
import X.C2019207op;
import X.C2264421DdN;
import X.C575280MaZ;
import X.C576640Mcl;
import X.C775680UOd;
import X.ComponentCallbacks2C1729540v01;
import X.InterfaceC1731670v3S;
import android.text.TextPaint;
import android.widget.TextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.IMAbAwemeDetailOptimize;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryOptExperiment;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.ImDiggOperater;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class IMAwemeIdBaseProvider implements IIMAwemeIdProvider {
    public final Message a;
    public final List<Message> b;
    public final boolean c;
    public final long d;
    public final Lazy e;
    public InterfaceC1731670v3S f;
    public int g;
    public long h;
    public boolean i;
    public boolean j;
    public final Lazy k;
    public final int[] l;

    /* renamed from: m, reason: collision with root package name */
    public long f10640m;
    public final List<Message> n;

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LJIIIIZZ() {
    }

    public void LJIIZILJ(List<Message> list) {
        throw null;
    }

    public void LJIJ(List<Message> list) {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final Message LJFF() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final boolean LJIIJJI() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final List<Message> LJI() {
        return LJIJI();
    }

    public boolean LJIL() {
        boolean z = C196200iT.LIZ;
        return C196200iT.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final Long getCurrentShowIndex() {
        return Long.valueOf(this.f10640m);
    }

    public final List<Message> LJIJI() {
        return (List) this.k.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public void unregister() {
        LJIJI().clear();
        this.f = null;
        this.g = 0;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final C2264421DdN LJIIIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.a);
        List<C1731730v3Y> listLJIILLIIL = LJIILLIIL(arrayList);
        boolean z = true;
        if (!(!arrayList.isEmpty()) || !(!LJIJI().isEmpty()) || LJIJI().indexOf(CollectionsKt___CollectionsKt.last((List) arrayList)) >= LJIJI().size() - 1) {
            z = false;
        }
        return new C2264421DdN(listLJIILLIIL, new ArrayList(), CollectionsKt__CollectionsKt.emptyList(), z, SetsKt__SetsKt.emptySet());
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void refresh() {
        boolean z = true;
        if (this.g != 0) {
            return;
        }
        this.g = 1;
        List listLJIJJ = LJIJJ(1, this.d, LJIL());
        this.g = 0;
        if (!(!listLJIJJ.isEmpty()) || !(!LJIJI().isEmpty()) || this.h == ((Message) CollectionsKt___CollectionsKt.last(listLJIJJ)).getIndex()) {
            z = false;
        }
        C2264421DdN c2264421DdNLJIJJLI = LJIJJLI(listLJIJJ, z, false);
        InterfaceC1731670v3S interfaceC1731670v3S = this.f;
        if (interfaceC1731670v3S != null) {
            interfaceC1731670v3S.onIMRefreshResult(c2264421DdNLJIJJLI);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public void LIZIZ(long j) {
        this.f10640m = j;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public Message LJIIJ(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LIZ(long j) {
        if (this.g != 0) {
            return;
        }
        this.g = 3;
        List listLJIJJ = LJIJJ(3, j, false);
        this.g = 0;
        LJIIZILJ(listLJIJJ);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LIZJ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (AwemePreloadMemoryOptExperiment.LIZ().LIZ()) {
            ComponentCallbacks2C1729540v01.a.LIZIZ(aid);
        } else {
            AwemePreloadMemoryCacheModel.a.LIZJ(aid);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LJII(long j) {
        if (this.g != 0) {
            return;
        }
        this.g = 2;
        List listLJIJJ = LJIJJ(2, j, false);
        this.g = 0;
        LJIJ(listLJIJJ);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LLIIIZ(Aweme aweme) {
        if (aweme != null) {
            if (AwemePreloadMemoryOptExperiment.LIZ().LIZ()) {
                ComponentCallbacks2C1729540v01.a.LIZJ(aweme);
            } else {
                AwemePreloadMemoryCacheModel.LJ(aweme);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final Message LJIILIIL(String msgIndex) {
        Object next;
        Intrinsics.checkNotNullParameter(msgIndex, "msgIndex");
        Iterator<T> it = LJIJI().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(String.valueOf(((Message) next).getIndex()), msgIndex)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (Message) next;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final Message LJIILJJIL(String uuid) {
        Object next;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Iterator<T> it = LJIJI().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Message) next).getUuid(), uuid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (Message) next;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void deleteItem(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        ((HashSet) this.e.getValue()).add(aid);
        if (C775680UOd.LIZIZ) {
            C1731650v3Q c1731650v3Q = C1731650v3Q.LIZ;
            List<Message> listLJIJI = LJIJI();
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(aid);
            c1731650v3Q.getClass();
            String strLIZJ = C1731650v3Q.LIZJ(listLJIJI, longOrNull, aid);
            if (strLIZJ != null) {
                LIZJ(strLIZJ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public void LJ(InterfaceC1731670v3S callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f = callback;
        IMLog.i("preloadOnInit");
        if (this.g == 0) {
            this.g = 4;
            List listLJIJJ = LJIJJ(4, this.d, LJIL());
            this.g = 0;
            if ((!listLJIJJ.isEmpty()) && (!LJIJI().isEmpty()) && this.h != ((Message) CollectionsKt___CollectionsKt.last(listLJIJJ)).getIndex()) {
                z = true;
            } else {
                z = false;
            }
            C2264421DdN c2264421DdNLJIJJLI = LJIJJLI(listLJIJJ, z, true);
            int size = c2264421DdNLJIJJLI.LIZJ.size();
            for (int i = 0; i < size; i++) {
                if (LJIL()) {
                    Long l = c2264421DdNLJIJJLI.LIZJ.get(i).LJIIJ;
                    long j = this.d;
                    if (l != null && l.longValue() == j) {
                        if (!C196300iU.LIZ && C775680UOd.LIZIZ) {
                            refresh();
                            return;
                        }
                        return;
                    }
                } else {
                    if (c2264421DdNLJIJJLI.LIZJ.get(i).LIZIZ == this.d) {
                        if (!C196300iU.LIZ) {
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
            IMLog.i("onIMRegisterResult");
            InterfaceC1731670v3S interfaceC1731670v3S = this.f;
            if (interfaceC1731670v3S == null) {
                return;
            }
            interfaceC1731670v3S.onIMRegisterResult(c2264421DdNLJIJJLI);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final Message LJIIL(Aweme aweme) {
        String aid;
        Long longOrNull;
        Object next;
        Object next2;
        if (aweme == null) {
            return null;
        }
        if (C1737140vCH.LIZJ(aweme)) {
            aid = aweme.getRepostGroupId();
        } else {
            aid = aweme.getAid();
        }
        if (aid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(aid)) != null) {
            long jLongValue = longOrNull.longValue();
            Iterator<T> it = LJIJI().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((Message) next).getIndex() == jLongValue) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Message message = (Message) next;
            if (message != null) {
                IMLog.LIZIZ("IMAwemeIdProviderV2", "found in aweme cache list by index ");
                return message;
            }
            Iterator<T> it2 = LJIJI().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (Intrinsics.areEqual(C1729600v07.LJIIIIZZ((Message) next2), aweme.getAid())) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            Message message2 = (Message) next2;
            if (message2 != null) {
                IMLog.LIZIZ("IMAwemeIdProviderV2", "found in aweme cache list by aid");
                return message2;
            }
            IMLog iMLog = IMLog.LIZ;
            return null;
        }
        IMLog.LIZIZ("IMAwemeIdProviderV2", "index not found");
        return null;
    }

    public final List<C1731730v3Y> LJIILLIIL(List<Message> list) {
        C1731730v3Y c1731730v3Y;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Message message : list) {
                arrayList.add(new Pair(message, C576640Mcl.LIZ(message)));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Pair it2 = (Pair) next;
                C1731650v3Q c1731650v3Q = C1731650v3Q.LIZ;
                this.a.getMsgId();
                c1731650v3Q.getClass();
                Intrinsics.checkNotNullParameter(it2, "it");
                Message message2 = (Message) it2.getFirst();
                BaseContent baseContent = (BaseContent) it2.getSecond();
                if (baseContent instanceof ShareAwemeContent) {
                    String itemId = ((ShareAwemeContent) baseContent).getItemId();
                    if (itemId != null && itemId.length() != 0) {
                        arrayList2.add(next);
                    }
                } else if (baseContent instanceof RefContent) {
                    String itemId2 = ((RefContent) baseContent).getItemId();
                    if (itemId2 != null && itemId2.length() != 0) {
                        arrayList2.add(next);
                    }
                } else if (baseContent instanceof CommentShareContent) {
                    String awemeId = ((CommentShareContent) baseContent).getAwemeId();
                    if (awemeId != null && awemeId.length() != 0) {
                        arrayList2.add(next);
                    }
                } else if (baseContent instanceof ChapterShareContent) {
                    String awemeId2 = ((ChapterShareContent) baseContent).getAwemeId();
                    if (awemeId2 != null && awemeId2.length() != 0) {
                        arrayList2.add(next);
                    }
                } else if (baseContent instanceof LightInteractiveReplyContent) {
                    String itemId3 = ((LightInteractiveReplyContent) baseContent).getItemId();
                    if (itemId3 != null && itemId3.length() != 0) {
                        arrayList2.add(next);
                    }
                } else if (baseContent instanceof ImBulletViewContent) {
                    String itemId4 = ((ImBulletViewContent) baseContent).getItemId();
                    if (itemId4 != null && itemId4.length() != 0) {
                        arrayList2.add(next);
                    }
                } else {
                    if (C1731290v2q.LJIIJJI(message2)) {
                        List<Integer> list2 = C575280MaZ.LIZ;
                        if (C575280MaZ.LJI(message2)) {
                        }
                    }
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Pair it4 = (Pair) it3.next();
                C1731650v3Q c1731650v3Q2 = C1731650v3Q.LIZ;
                this.a.getMsgId();
                c1731650v3Q2.getClass();
                Intrinsics.checkNotNullParameter(it4, "it");
                if (it4.getSecond() instanceof ShareAwemeContent) {
                    Object second = it4.getSecond();
                    Intrinsics.checkNotNull(second, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent");
                    String itemId5 = ((ShareAwemeContent) second).getItemId();
                    if (itemId5 == null) {
                        itemId5 = "";
                    }
                    long index = ((Message) it4.getFirst()).getIndex();
                    int msgType = ((Message) it4.getFirst()).getMsgType();
                    Object second2 = it4.getSecond();
                    Intrinsics.checkNotNull(second2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent");
                    String createId = ((ShareAwemeContent) second2).getCreateId();
                    Object second3 = it4.getSecond();
                    Intrinsics.checkNotNull(second3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent");
                    String profileUid = ((ShareAwemeContent) second3).getProfileUid();
                    Object second4 = it4.getSecond();
                    Intrinsics.checkNotNull(second4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent");
                    String profileSecUid = ((ShareAwemeContent) second4).getProfileSecUid();
                    C2019207op c2019207op = IMAbAwemeDetailOptimize.LIZ;
                    boolean zLIZ = IMAbAwemeDetailOptimize.LIZ((Message) it4.getFirst());
                    Object second5 = it4.getSecond();
                    Intrinsics.checkNotNull(second5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent");
                    c1731730v3Y = new C1731730v3Y(itemId5, index, false, msgType, createId, profileUid, profileSecUid, zLIZ, ((ShareAwemeContent) second5).getShareId(), Long.valueOf(((Message) it4.getFirst()).getOrderIndex()), 0, 2176);
                } else if (it4.getSecond() instanceof CommentShareContent) {
                    Object second6 = it4.getSecond();
                    Intrinsics.checkNotNull(second6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent");
                    String awemeId3 = ((CommentShareContent) second6).getAwemeId();
                    if (awemeId3 == null) {
                        awemeId3 = "";
                    }
                    long index2 = ((Message) it4.getFirst()).getIndex();
                    C2019207op c2019207op2 = IMAbAwemeDetailOptimize.LIZ;
                    c1731730v3Y = new C1731730v3Y(awemeId3, index2, false, 0, null, null, null, IMAbAwemeDetailOptimize.LIZ((Message) it4.getFirst()), null, Long.valueOf(((Message) it4.getFirst()).getOrderIndex()), 0, 2812);
                } else if (it4.getSecond() instanceof ChapterShareContent) {
                    Object second7 = it4.getSecond();
                    Intrinsics.checkNotNull(second7, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ChapterShareContent");
                    String awemeId4 = ((ChapterShareContent) second7).getAwemeId();
                    if (awemeId4 == null) {
                        awemeId4 = "";
                    }
                    long index3 = ((Message) it4.getFirst()).getIndex();
                    C2019207op c2019207op3 = IMAbAwemeDetailOptimize.LIZ;
                    c1731730v3Y = new C1731730v3Y(awemeId4, index3, false, 0, null, null, null, IMAbAwemeDetailOptimize.LIZ((Message) it4.getFirst()), null, Long.valueOf(((Message) it4.getFirst()).getOrderIndex()), 0, 2812);
                } else if (it4.getSecond() instanceof LightInteractiveReplyContent) {
                    Object second8 = it4.getSecond();
                    Intrinsics.checkNotNull(second8, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent");
                    String itemId6 = ((LightInteractiveReplyContent) second8).getItemId();
                    if (itemId6 == null) {
                        itemId6 = "";
                    }
                    long index4 = ((Message) it4.getFirst()).getIndex();
                    C2019207op c2019207op4 = IMAbAwemeDetailOptimize.LIZ;
                    c1731730v3Y = new C1731730v3Y(itemId6, index4, false, 0, null, null, null, IMAbAwemeDetailOptimize.LIZ((Message) it4.getFirst()), null, Long.valueOf(((Message) it4.getFirst()).getOrderIndex()), 0, 2812);
                } else if (it4.getSecond() instanceof RefContent) {
                    Object second9 = it4.getSecond();
                    Intrinsics.checkNotNull(second9, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent");
                    String itemId7 = ((RefContent) second9).getItemId();
                    if (itemId7 == null) {
                        itemId7 = "";
                    }
                    long index5 = ((Message) it4.getFirst()).getIndex();
                    C2019207op c2019207op5 = IMAbAwemeDetailOptimize.LIZ;
                    c1731730v3Y = new C1731730v3Y(itemId7, index5, false, 0, null, null, null, IMAbAwemeDetailOptimize.LIZ((Message) it4.getFirst()), null, Long.valueOf(((Message) it4.getFirst()).getOrderIndex()), 0, 2812);
                } else if (it4.getSecond() instanceof ImBulletViewContent) {
                    Object second10 = it4.getSecond();
                    Intrinsics.checkNotNull(second10, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent");
                    String itemId8 = ((ImBulletViewContent) second10).getItemId();
                    if (itemId8 == null) {
                        itemId8 = "";
                    }
                    long index6 = ((Message) it4.getFirst()).getIndex();
                    int msgType2 = ((Message) it4.getFirst()).getMsgType();
                    C2019207op c2019207op6 = IMAbAwemeDetailOptimize.LIZ;
                    boolean zLIZ2 = IMAbAwemeDetailOptimize.LIZ((Message) it4.getFirst());
                    Object second11 = it4.getSecond();
                    Intrinsics.checkNotNull(second11, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent");
                    c1731730v3Y = new C1731730v3Y(itemId8, index6, false, msgType2, null, null, null, zLIZ2, ((ImBulletViewContent) second11).getShareId(), Long.valueOf(((Message) it4.getFirst()).getOrderIndex()), 0, 2288);
                } else if (it4.getSecond() instanceof ShareCloseFriendContent) {
                    Object second12 = it4.getSecond();
                    Intrinsics.checkNotNull(second12, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCloseFriendContent");
                    String itemId9 = ((ShareCloseFriendContent) second12).getItemId();
                    if (itemId9 == null) {
                        itemId9 = "";
                    }
                    long index7 = ((Message) it4.getFirst()).getIndex();
                    C2019207op c2019207op7 = IMAbAwemeDetailOptimize.LIZ;
                    c1731730v3Y = new C1731730v3Y(itemId9, index7, false, 0, null, null, null, IMAbAwemeDetailOptimize.LIZ((Message) it4.getFirst()), null, Long.valueOf(((Message) it4.getFirst()).getOrderIndex()), 0, 2812);
                } else {
                    String uuid = ((Message) it4.getFirst()).getUuid();
                    Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
                    long index8 = ((Message) it4.getFirst()).getIndex();
                    int msgType3 = ((Message) it4.getFirst()).getMsgType() + 10000;
                    C2019207op c2019207op8 = IMAbAwemeDetailOptimize.LIZ;
                    c1731730v3Y = new C1731730v3Y(uuid, index8, true, msgType3, null, null, null, IMAbAwemeDetailOptimize.LIZ((Message) it4.getFirst()), null, Long.valueOf(((Message) it4.getFirst()).getOrderIndex()), 0, 2800);
                }
                Message msg = (Message) it4.getFirst();
                boolean z = ImDiggOperater.LIZ;
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (ImDiggOperater.LIZ) {
                    String msgId = String.valueOf(msg.getMsgId());
                    String convId = String.valueOf(msg.getConversationShortId());
                    Intrinsics.checkNotNullParameter(msgId, "msgId");
                    Intrinsics.checkNotNullParameter(convId, "convId");
                    c1731730v3Y.LJII = new C1737120vCF(IIMAwemeIdProvider.DiggScene.IM_CHAT, msgId, convId, "");
                }
                arrayList3.add(c1731730v3Y);
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                Object next2 = it5.next();
                if (!((HashSet) this.e.getValue()).contains(((C1731730v3Y) next2).LIZ)) {
                    arrayList4.add(next2);
                }
            }
            return arrayList4;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LJIILL(int i, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1731650v3Q c1731650v3Q = C1731650v3Q.LIZ;
        List<Message> listLJIJI = LJIJI();
        c1731650v3Q.getClass();
        C1731650v3Q.LIZIZ(i, aweme, listLJIJI);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LIZLLL(final TextView textView, long j) {
        Object next;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Iterator<T> it = LJIJI().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Message) next).getIndex() == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        final Message message = (Message) next;
        TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.0LmG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<Integer> list = C575280MaZ.LIZ;
                Message message2 = message;
                TextPaint paint = textView.getPaint();
                Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                String strLJ = C575280MaZ.LJ(message2, paint, null);
                textView.setTextSize(14.0f);
                textView.setText(strLJ);
                textView.requestLayout();
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r8 != 4) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0081 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List LJIJJ(int r8, long r9, boolean r11) {
        /*
            r7 = this;
            java.util.List r0 = r7.LJIJI()
            int r0 = r0.size()
            if (r0 > 0) goto L10
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        L10:
            java.util.List r0 = r7.LJIJI()
            java.util.Iterator r6 = r0.iterator()
            r3 = 0
            r2 = 0
        L1a:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lcd
            java.lang.Object r0 = r6.next()
            int r1 = r2 + 1
            if (r2 >= 0) goto L2b
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L2b:
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            if (r11 == 0) goto Lbb
            long r4 = r0.getOrderIndex()
            int r0 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r0 != 0) goto Lc5
        L37:
            if (r2 < 0) goto Lcd
            java.util.List r0 = r7.LJIJI()
            int r4 = r0.size()
            r0 = 1
            if (r8 == r0) goto L5c
            r0 = 2
            if (r8 == r0) goto L53
            r0 = 3
            if (r8 == r0) goto L73
            r0 = 4
            if (r8 == r0) goto L5c
        L4d:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        L53:
            if (r2 == 0) goto L4d
            int r0 = r2 + (-7)
            int r1 = java.lang.Math.max(r3, r0)
            goto L7f
        L5c:
            int r0 = r2 + (-3)
            int r1 = java.lang.Math.max(r3, r0)
            int r0 = r1 + 7
            int r2 = java.lang.Math.min(r0, r4)
            int r0 = r2 + (-7)
            int r0 = java.lang.Math.max(r3, r0)
            int r1 = java.lang.Math.min(r1, r0)
            goto L7f
        L73:
            int r0 = r4 + (-1)
            if (r2 == r0) goto L4d
            int r1 = r2 + 1
            int r0 = r1 + 7
            int r2 = java.lang.Math.min(r0, r4)
        L7f:
            if (r1 < 0) goto L4d
            if (r2 < 0) goto L4d
            java.util.List r0 = r7.LJIJI()
            java.util.List r0 = r0.subList(r1, r2)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r0.iterator()
        L94:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lc8
            java.lang.Object r3 = r4.next()
            r1 = r3
            com.bytedance.im.core.model.Message r1 = (com.bytedance.im.core.model.Message) r1
            kotlin.Lazy r0 = r7.e
            java.lang.Object r2 = r0.getValue()
            java.util.HashSet r2 = (java.util.HashSet) r2
            long r0 = r1.getIndex()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L94
            r5.add(r3)
            goto L94
        Lbb:
            long r4 = r0.getIndex()
            int r0 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r0 != 0) goto Lc5
            goto L37
        Lc5:
            r2 = r1
            goto L1a
        Lc8:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r5)
            return r0
        Lcd:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMAwemeIdBaseProvider.LJIJJ(int, long, boolean):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2264421DdN LJIJJLI(java.util.List<com.bytedance.im.core.model.Message> r14, boolean r15, boolean r16) {
        /*
            r13 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "packResponse: "
            r1.append(r0)
            if (r14 == 0) goto L99
            int r0 = r14.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L13:
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.util.List r8 = r13.LJIILLIIL(r14)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.LinkedHashSet r12 = new java.util.LinkedHashSet
            r12.<init>()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r7 = r8.iterator()
            r3 = 0
            r6 = 0
        L32:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L9c
            java.lang.Object r2 = r7.next()
            int r5 = r6 + 1
            if (r6 >= 0) goto L43
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L43:
            r4 = r2
            X.0v3Y r4 = (X.C1731730v3Y) r4
            if (r16 == 0) goto L8c
            X.0v3Q r0 = X.C1731650v3Q.LIZ
            r0.getClass()
            java.lang.String r0 = "imAweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r4.LIZJ
            if (r0 != 0) goto L6a
            X.0Ub9 r0 = com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryOptExperiment.LIZ()
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L7d
            X.0v01 r1 = X.ComponentCallbacks2C1729540v01.a
            java.lang.String r0 = r4.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LIZ(r0)
            if (r0 == 0) goto L8c
        L6a:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1731650v3Q.LIZ(r4)
            if (r0 == 0) goto L7b
            r9.add(r0)
            boolean r0 = X.C1737140vCH.LIZJ(r0)
            if (r0 == 0) goto L7b
            r4.LJIIIIZZ = r3
        L7b:
            r6 = r5
            goto L32
        L7d:
            com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel r1 = com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel.a
            java.lang.String r0 = r4.LIZ
            if (r0 != 0) goto L85
            java.lang.String r0 = ""
        L85:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LIZ(r0)
            if (r0 == 0) goto L8c
            goto L6a
        L8c:
            r4.LJIIIIZZ = r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            r12.add(r0)
            r10.add(r2)
            goto L7b
        L99:
            r0 = 0
            goto L13
        L9c:
            if (r16 == 0) goto Laa
            int r4 = r10.size()
            int r1 = r9.size()
            if (r4 != 0) goto Lb1
            if (r1 != 0) goto Lb1
        Laa:
            X.1DdN r7 = new X.1DdN
            r11 = r15
            r7.<init>(r8, r9, r10, r11, r12)
            return r7
        Lb1:
            float r0 = (float) r1
            double r2 = (double) r0
            int r4 = r4 + r1
            double r0 = (double) r4
            r4 = 0
            double r0 = r0 + r4
            double r2 = r2 / r0
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "cache_rate"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            java.lang.String r0 = "im_aweme_detail_cache_rate"
            X.C1866710yZG.LJFF(r0, r1)
            goto Laa
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMAwemeIdBaseProvider.LJIJJLI(java.util.List, boolean, boolean):X.1DdN");
    }

    public IMAwemeIdBaseProvider(Message startMessage, List<Message> originMessages, int[] iArr, boolean z, boolean z2) {
        long index;
        Intrinsics.checkNotNullParameter(startMessage, "startMessage");
        Intrinsics.checkNotNullParameter(originMessages, "originMessages");
        this.a = startMessage;
        this.b = originMessages;
        this.c = z2;
        if (LJIL()) {
            index = startMessage.getOrderIndex();
        } else {
            index = startMessage.getIndex();
        }
        this.d = index;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(262));
        this.h = -1L;
        this.i = true;
        this.j = true;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(564));
        iArr = iArr == null ? C575280MaZ.LIZJ : iArr;
        this.l = iArr;
        List<Integer> list = C575280MaZ.LIZ;
        List<Message> listLIZ = C575280MaZ.LIZ(originMessages, iArr, (z || !C575280MaZ.LIZIZ.contains(Integer.valueOf(startMessage.getMsgType()))) ? null : startMessage);
        this.n = listLIZ;
        LJIJI().clear();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            LJIJI().addAll(CollectionsKt___CollectionsKt.reversed(listLIZ));
            this.h = ((Message) CollectionsKt___CollectionsKt.last((List) LJIJI())).getIndex();
        }
        this.i = true;
    }
}
