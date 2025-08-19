package com.ss.android.ugc.aweme.im.sdk.chat.preload.realtimeupdate.handler;

import X.C03WO;
import X.C1729080uzH;
import X.C1729600v07;
import X.C1733160v5r;
import X.C1733170v5s;
import X.C1754270vdu;
import Y.AActionS416S0200000_34;
import Y.AConsumerS121S0100000_34;
import Y.AFunctionS466S0100000_34;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.RealTimeUpdateSetting;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.MsgCardCheckAndUpdateHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.RealTimeUpdateUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareBaseMixContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePlayletContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.playlet.api.PlayletDetailApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS158S1100000_33;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public final class PlayletInfoCheckAndUpdateHandler extends C1733160v5r {
    public final MsgCardCheckAndUpdateHelper LIZIZ;
    public final PlayletDetailApi LIZJ;

    @Override // X.C1733160v5r, X.InterfaceC1714930ucS
    public final boolean LIZJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return C1729600v07.LJJIL(message);
    }

    public PlayletInfoCheckAndUpdateHandler(MsgCardCheckAndUpdateHelper manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZIZ = manager;
        this.LIZJ = PlayletDetailApi.Companion.LIZ(PlayletDetailApi.LIZ);
    }

    @Override // X.C1733160v5r, X.InterfaceC1714930ucS
    public final C1733170v5s LIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = null;
        if (!C1729600v07.LJJIL(msg)) {
            return null;
        }
        Object contentObj = msg.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(msg, true);
        }
        if (contentObj instanceof SharePlayletContent) {
            obj = contentObj;
        }
        return new C1733170v5s(msg, (BaseContent) obj);
    }

    public final void LJI(List<C1733170v5s> list) {
        if (!RealTimeUpdateSetting.LIZ()) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Message message = ((C1733170v5s) it.next()).LIZ;
            RealTimeUpdateUtil.LJIIIIZZ(message, "l:playlet_info_update_time");
            this.LIZIZ.LIZIZ.setValue(message);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, java.util.List] */
    @Override // X.C1733160v5r, X.InterfaceC1714930ucS
    public final Disposable LIZIZ(List<C1733170v5s> list) {
        SharePlayletContent sharePlayletContent;
        String seriesId;
        ShareBaseMixContent shareBaseMixContent;
        SharePlayletContent sharePlayletContent2;
        Intrinsics.checkNotNullParameter(list, "list");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ArrayList arrayList = new ArrayList();
        Iterator<C1733170v5s> it = list.iterator();
        while (true) {
            String seriesId2 = null;
            if (!it.hasNext()) {
                break;
            }
            C1733170v5s next = it.next();
            C1733170v5s checkContent = next;
            Intrinsics.checkNotNullParameter(checkContent, "checkContent");
            if (LIZJ(checkContent.LIZ)) {
                if (this.LIZ.contains(checkContent.LIZ.getUuid())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mQueryTasks contains uuid, msgId=");
                    sb.append(checkContent.LIZ.getMsgId());
                    IMLog.i("PlayletInfoCheckHandler", StringBuilderCache.release(sb));
                } else {
                    if (!C1733160v5r.LJ(checkContent.LIZ, "l:playlet_info_update_time")) {
                        BaseContent baseContent = checkContent.LIZIZ;
                        if ((baseContent instanceof SharePlayletContent) && (sharePlayletContent2 = (SharePlayletContent) baseContent) != null) {
                            seriesId2 = sharePlayletContent2.getSeriesId();
                        }
                        LinkedHashMap<String, Object> linkedHashMap = C03WO.LIZ;
                        if (seriesId2 == null) {
                            seriesId2 = "";
                        }
                        if (!linkedHashMap.containsKey(seriesId2)) {
                        }
                    }
                    arrayList.add(next);
                }
            }
        }
        ?? list2 = CollectionsKt___CollectionsKt.toList(arrayList);
        objectRef.element = list2;
        int size = list2.size();
        boolean z = C1729080uzH.LIZ;
        if (size >= 20) {
            objectRef.element = ((List) objectRef.element).subList(0, 20);
        }
        if (((List) objectRef.element).isEmpty()) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (C1733170v5s c1733170v5s : (Iterable) objectRef.element) {
            BaseContent baseContent2 = c1733170v5s.LIZIZ;
            if ((baseContent2 instanceof SharePlayletContent) && (sharePlayletContent = (SharePlayletContent) baseContent2) != null && (seriesId = sharePlayletContent.getSeriesId()) != null && seriesId.length() != 0) {
                linkedHashSet.add(seriesId);
                LIZLLL(c1733170v5s.LIZ);
                BaseContent baseContent3 = c1733170v5s.LIZIZ;
                if ((baseContent3 instanceof SharePlayletContent) && (shareBaseMixContent = (ShareBaseMixContent) baseContent3) != null) {
                    shareBaseMixContent.getTitle();
                }
                RealTimeUpdateUtil.LJI(c1733170v5s.LIZ, "playlet", seriesId);
            }
        }
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10));
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            arrayList2.add(this.LIZJ.getPlayletInfo(str).subscribeOn(ImThreadManager.LIZLLL()).map(new AFunctionS466S0100000_34(new ALambdaS158S1100000_33(objectRef, (Ref.ObjectRef<List<C1733170v5s>>) str, (String) 4), 14)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 808), 95), new AConsumerS121S0100000_34(new ALambdaS507S0200000_34(this, (PlayletInfoCheckAndUpdateHandler) objectRef, (Ref.ObjectRef<List<C1733170v5s>>) 106), 95), new AActionS416S0200000_34(this, objectRef, 3)));
        }
        return null;
    }
}
