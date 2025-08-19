package kotlin.jvm.internal;

import X.AbstractC311190C1q;
import X.C0AZ5;
import X.C0AZ8;
import X.C0CB7;
import X.C12M5;
import X.C2572309vq;
import X.C267220ASn;
import X.C273610AhA;
import X.C309430Bxq;
import X.C941030aUE;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes51.dex */
public class ALambdaS7S0101100_5 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0101100_5 aLambdaS7S0101100_5, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int iLJ = C309430Bxq.LJ();
        int i = aLambdaS7S0101100_5.i1;
        long j = aLambdaS7S0101100_5.j2;
        Intrinsics.checkNotNull(c12m5);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIIJ(iLJ, 1, i, j, c12m5);
        C0AZ5 viewInterface = ((AbstractC311190C1q) aLambdaS7S0101100_5.l0).getViewInterface();
        if (viewInterface != null) {
            DATA data = c12m5.LIZJ;
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse");
            viewInterface.onGetDynamicEmojiListSuccess((ITalkRoomEmojiListResponse) data);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0101100_5 aLambdaS7S0101100_5, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int iLJ = C309430Bxq.LJ();
        int i = aLambdaS7S0101100_5.i1;
        long j = aLambdaS7S0101100_5.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIII(iLJ, 1, i, j, th);
        C0AZ5 viewInterface = ((AbstractC311190C1q) aLambdaS7S0101100_5.l0).getViewInterface();
        if (viewInterface != null) {
            Intrinsics.checkNotNull(th);
            viewInterface.onGetDynamicEmojiListFailure(th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S0101100_5 aLambdaS7S0101100_5, Object obj) {
        C2572309vq c2572309vq;
        Map<Long, RoomLinkerContent> map;
        int size;
        String idString;
        Integer numValueOf;
        Integer numValueOf2;
        String interactId;
        Integer numValueOf3;
        Boolean boolValueOf;
        IBaseUser user;
        String idString2;
        Integer numValueOf4;
        Integer numValueOf5;
        String interactId2;
        Integer numValueOf6;
        Boolean boolValueOf2;
        IBaseUser user2;
        Collection<? extends LinkPlayerInfo> collectionEmptyList;
        String idString3;
        List<IAnchorLinkUserBridge> list;
        Collection<? extends LinkPlayerInfo> collectionEmptyList2;
        List<IAnchorLinkUserBridge> list2;
        String idString4;
        C941030aUE c941030aUE = (C941030aUE) obj;
        LinkPkUserInfoCenter linkPkUserInfoCenter = (LinkPkUserInfoCenter) aLambdaS7S0101100_5.l0;
        linkPkUserInfoCenter.f5981m = false;
        if (c941030aUE != null && (c2572309vq = (C2572309vq) c941030aUE.data) != null && (map = c2572309vq.LIZIZ) != null) {
            int i = aLambdaS7S0101100_5.i1;
            long j = aLambdaS7S0101100_5.j2;
            linkPkUserInfoCenter.d.clear();
            for (Map.Entry<Long, RoomLinkerContent> entry : map.entrySet()) {
                Long key = entry.getKey();
                RoomLinkerContent value = entry.getValue();
                if (i == 2) {
                    CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList = linkPkUserInfoCenter.d;
                    if (value != null && (list2 = value.linkedUsers) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            IAnchorLinkUserBridge iAnchorLinkUserBridge = (IAnchorLinkUserBridge) obj2;
                            if (iAnchorLinkUserBridge.getStatus() == 2) {
                                IBaseUser user3 = iAnchorLinkUserBridge.getUser();
                                if (user3 != null) {
                                    idString4 = user3.getIdString();
                                } else {
                                    idString4 = null;
                                }
                                if (!Intrinsics.areEqual(idString4, LinkPkUserInfoCenter.LJIIJ())) {
                                    arrayList.add(obj2);
                                }
                            }
                        }
                        collectionEmptyList2 = C267220ASn.LJII(arrayList, key, ((C2572309vq) c941030aUE.data).LIZIZ);
                    } else {
                        collectionEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    copyOnWriteArrayList.addAll(collectionEmptyList2);
                }
                long roomId = linkPkUserInfoCenter.LJIILJJIL().getRoomId();
                if (key == null || key.longValue() != roomId) {
                    if (i == 2) {
                        linkPkUserInfoCenter.e.clear();
                        CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList2 = linkPkUserInfoCenter.e;
                        if (value != null && (list = value.linkedUsers) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj3 : list) {
                                if (((IAnchorLinkUserBridge) obj3).getStatus() == 2) {
                                    arrayList2.add(obj3);
                                }
                            }
                            collectionEmptyList = C267220ASn.LJII(arrayList2, key, ((C2572309vq) c941030aUE.data).LIZIZ);
                        } else {
                            collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        copyOnWriteArrayList2.addAll(collectionEmptyList);
                        Iterator<LinkPlayerInfo> it = linkPkUserInfoCenter.e.iterator();
                        while (it.hasNext()) {
                            LinkPlayerInfo next = it.next();
                            if (next.getUser() != null) {
                                IBaseUser user4 = next.getUser();
                                if (user4 != null) {
                                    idString3 = user4.getIdString();
                                } else {
                                    idString3 = null;
                                }
                                if (!Intrinsics.areEqual(idString3, LinkPkUserInfoCenter.LJIIJ())) {
                                    linkPkUserInfoCenter.d.add(next);
                                }
                            }
                            Iterator<LinkPlayerInfo> it2 = linkPkUserInfoCenter.i.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                LinkPlayerInfo next2 = it2.next();
                                if (LinkPkUserInfoCenter.LJJI(next2, next)) {
                                    if (next2 == null) {
                                    }
                                }
                            }
                            Intrinsics.checkNotNull(next);
                            linkPkUserInfoCenter.LIZIZ(next);
                        }
                    }
                }
            }
            if (linkPkUserInfoCenter.r.booleanValue() && C273610AhA.LIZ.getValue().booleanValue()) {
                String str = linkPkUserInfoCenter.b;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("queryAllOnlineList  mGuestOnlineUserList = ");
                sb.append(linkPkUserInfoCenter.e);
                sb.append(", mOnlineUserList = ");
                sb.append(linkPkUserInfoCenter.d);
                sb.append(", getGuestAnchorId = ");
                sb.append(LinkPkUserInfoCenter.LJIIJ());
                ALogger.w(str, StringBuilderCache.release(sb));
            }
            CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList3 = linkPkUserInfoCenter.d;
            CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList4 = linkPkUserInfoCenter.e;
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C0CB7.LIZ(linkedHashMap);
            int size2 = -1;
            if (copyOnWriteArrayList3 != null) {
                size = copyOnWriteArrayList3.size();
            } else {
                size = -1;
            }
            linkedHashMap.put("list_size", Integer.valueOf(size));
            if (copyOnWriteArrayList4 != null) {
                size2 = copyOnWriteArrayList4.size();
            }
            linkedHashMap.put("target_list_size", Integer.valueOf(size2));
            linkedHashMap.put("duration", Long.valueOf(jCurrentTimeMillis));
            StringBuilder sb2 = new StringBuilder();
            if (copyOnWriteArrayList3 != null) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList3, 10));
                Iterator<LinkPlayerInfo> it3 = copyOnWriteArrayList3.iterator();
                while (it3.hasNext()) {
                    LinkPlayerInfo next3 = it3.next();
                    if (next3 == null) {
                        next3 = null;
                    }
                    arrayList3.add(next3);
                }
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) it4.next();
                    sb2.append("[uid=");
                    if (iLinkPlayerInfoBridge != null && (user2 = iLinkPlayerInfoBridge.getUser()) != null) {
                        idString2 = user2.getIdString();
                    } else {
                        idString2 = null;
                    }
                    sb2.append(idString2);
                    sb2.append(", pos=");
                    if (iLinkPlayerInfoBridge != null) {
                        numValueOf4 = Integer.valueOf(iLinkPlayerInfoBridge.getUserPositionFlex());
                    } else {
                        numValueOf4 = null;
                    }
                    sb2.append(numValueOf4);
                    sb2.append(", silence=");
                    if (iLinkPlayerInfoBridge != null) {
                        numValueOf5 = Integer.valueOf(iLinkPlayerInfoBridge.getSilenceStatus());
                    } else {
                        numValueOf5 = null;
                    }
                    sb2.append(numValueOf5);
                    sb2.append(", linkId=");
                    if (iLinkPlayerInfoBridge != null) {
                        interactId2 = iLinkPlayerInfoBridge.getInteractId();
                    } else {
                        interactId2 = null;
                    }
                    sb2.append(interactId2);
                    sb2.append(", linkType=");
                    if (iLinkPlayerInfoBridge != null) {
                        numValueOf6 = Integer.valueOf(iLinkPlayerInfoBridge.getLinkType());
                    } else {
                        numValueOf6 = null;
                    }
                    sb2.append(numValueOf6);
                    sb2.append(", background=");
                    if (iLinkPlayerInfoBridge != null) {
                        boolValueOf2 = Boolean.valueOf(iLinkPlayerInfoBridge.isBackground());
                    } else {
                        boolValueOf2 = null;
                    }
                    sb2.append(boolValueOf2);
                    sb2.append(", ");
                    if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getLinkedListUserInfo() != null) {
                        sb2.append(iLinkPlayerInfoBridge.getLinkedListUserInfo());
                        sb2.append(", ");
                    }
                    sb2.append("] ");
                }
            }
            sb2.append("}");
            if (copyOnWriteArrayList4 != null) {
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList4, 10));
                Iterator<LinkPlayerInfo> it5 = copyOnWriteArrayList4.iterator();
                while (it5.hasNext()) {
                    LinkPlayerInfo next4 = it5.next();
                    if (next4 == null) {
                        next4 = null;
                    }
                    arrayList4.add(next4);
                }
                Iterator it6 = arrayList4.iterator();
                while (it6.hasNext()) {
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) it6.next();
                    sb2.append("[uid=");
                    if (iLinkPlayerInfoBridge2 != null && (user = iLinkPlayerInfoBridge2.getUser()) != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    sb2.append(idString);
                    sb2.append(", pos=");
                    if (iLinkPlayerInfoBridge2 != null) {
                        numValueOf = Integer.valueOf(iLinkPlayerInfoBridge2.getUserPositionFlex());
                    } else {
                        numValueOf = null;
                    }
                    sb2.append(numValueOf);
                    sb2.append(", silence=");
                    if (iLinkPlayerInfoBridge2 != null) {
                        numValueOf2 = Integer.valueOf(iLinkPlayerInfoBridge2.getSilenceStatus());
                    } else {
                        numValueOf2 = null;
                    }
                    sb2.append(numValueOf2);
                    sb2.append(", linkId=");
                    if (iLinkPlayerInfoBridge2 != null) {
                        interactId = iLinkPlayerInfoBridge2.getInteractId();
                    } else {
                        interactId = null;
                    }
                    sb2.append(interactId);
                    sb2.append(", linkType=");
                    if (iLinkPlayerInfoBridge2 != null) {
                        numValueOf3 = Integer.valueOf(iLinkPlayerInfoBridge2.getLinkType());
                    } else {
                        numValueOf3 = null;
                    }
                    sb2.append(numValueOf3);
                    sb2.append(", background=");
                    if (iLinkPlayerInfoBridge2 != null) {
                        boolValueOf = Boolean.valueOf(iLinkPlayerInfoBridge2.isBackground());
                    } else {
                        boolValueOf = null;
                    }
                    sb2.append(boolValueOf);
                    sb2.append(", ");
                    if (iLinkPlayerInfoBridge2 != null && iLinkPlayerInfoBridge2.getLinkedListUserInfo() != null) {
                        sb2.append(iLinkPlayerInfoBridge2.getLinkedListUserInfo());
                        sb2.append(", ");
                    }
                    sb2.append("] ");
                }
            }
            sb2.append("}");
            linkedHashMap.put("msg_content", sb2.toString());
            linkedHashMap.put("event_name", "online_list_request");
            LiveTraceLogger.inst().LJIIJJI("ttlive_link", linkedHashMap);
            Iterator it7 = ((ArrayList) linkPkUserInfoCenter.o).iterator();
            while (it7.hasNext()) {
                C0AZ8 c0az8 = (C0AZ8) it7.next();
                if (c0az8 != null) {
                    c0az8.LJIIJ(linkPkUserInfoCenter.d);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0101100_5(LinkPkUserInfoCenter linkPkUserInfoCenter, int i, long j, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = linkPkUserInfoCenter;
        this.i1 = i;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0101100_5(int i, long j, AbstractC311190C1q abstractC311190C1q, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.j2 = j;
        this.l0 = abstractC311190C1q;
    }
}
