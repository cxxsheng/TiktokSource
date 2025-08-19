package com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.handler;

import X.C1729080uzH;
import X.C1729600v07;
import X.C1733160v5r;
import X.C1733170v5s;
import X.C1754270vdu;
import Y.AConsumerS121S0100000_34;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.MsgCardCheckAndUpdateHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.RealTimeUpdateUtil;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareBaseMixContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCompilationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePlayletContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public final class AwemeCoverCheckAndUpdateHandler extends C1733160v5r {
    public final MsgCardCheckAndUpdateHelper LIZIZ;

    public AwemeCoverCheckAndUpdateHandler(MsgCardCheckAndUpdateHelper manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZIZ = manager;
    }

    @Override // X.C1733160v5r, X.InterfaceC1714930ucS
    public final boolean LIZJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!C1729600v07.LJJIZ(message) && !C1729600v07.LJJIJLIJ(message) && !C1729600v07.LJJIL(message)) {
            return false;
        }
        return true;
    }

    @Override // X.C1733160v5r, X.InterfaceC1714930ucS
    public final C1733170v5s LIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = null;
        if (C1729600v07.LJJIZ(msg)) {
            Object contentObj = msg.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(msg, true);
            }
            if (contentObj instanceof ShareUserContent) {
                obj = contentObj;
            }
            return new C1733170v5s(msg, (BaseContent) obj);
        }
        if (C1729600v07.LJJIJLIJ(msg)) {
            Object contentObj2 = msg.getContentObj();
            if (contentObj2 == null) {
                contentObj2 = C1754270vdu.LIZIZ().LJLIL(msg, true);
            }
            if (contentObj2 instanceof ShareCompilationContent) {
                obj = contentObj2;
            }
            return new C1733170v5s(msg, (BaseContent) obj);
        }
        if (!C1729600v07.LJJIL(msg)) {
            return null;
        }
        Object contentObj3 = msg.getContentObj();
        if (contentObj3 == null) {
            contentObj3 = C1754270vdu.LIZIZ().LJLIL(msg, true);
        }
        if (contentObj3 instanceof SharePlayletContent) {
            obj = contentObj3;
        }
        return new C1733170v5s(msg, (BaseContent) obj);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.util.List] */
    @Override // X.C1733160v5r, X.InterfaceC1714930ucS
    public final Disposable LIZIZ(List<C1733170v5s> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ArrayList arrayList = new ArrayList();
        for (C1733170v5s c1733170v5s : list) {
            C1733170v5s checkContent = c1733170v5s;
            Intrinsics.checkNotNullParameter(checkContent, "checkContent");
            if (LIZJ(checkContent.LIZ)) {
                if (this.LIZ.contains(checkContent.LIZ.getUuid())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mQueryTasks contains uuid, msgId=");
                    sb.append(checkContent.LIZ.getMsgId());
                    IMLog.i("AwemeCoverCheckAndUpdateHandler", StringBuilderCache.release(sb));
                } else if (C1733160v5r.LJ(checkContent.LIZ, "l:aweme_cover_info_update_time")) {
                    arrayList.add(c1733170v5s);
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
        String strValueOf = null;
        for (C1733170v5s c1733170v5s2 : (Iterable) objectRef.element) {
            List listLJI = LJI(c1733170v5s2, Boolean.TRUE);
            if (listLJI != null && !listLJI.isEmpty()) {
                linkedHashSet.addAll(listLJI);
                LIZLLL(c1733170v5s2.LIZ);
            }
            strValueOf = String.valueOf(c1733170v5s2.LIZ.getConversationShortId());
        }
        IMLog.i("RealTimeUpdateUtil", linkedHashSet.toString());
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        return CommonNetApiUtil.LJFF("", strValueOf, linkedHashSet).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS507S0200000_34(this, (AwemeCoverCheckAndUpdateHandler) objectRef, (Ref.ObjectRef<List<C1733170v5s>>) 85), 63), new AConsumerS121S0100000_34(new ALambdaS507S0200000_34(this, (AwemeCoverCheckAndUpdateHandler) objectRef, (Ref.ObjectRef<List<C1733170v5s>>) 86), 63));
    }

    public static List LJI(C1733170v5s c1733170v5s, Boolean bool) {
        BaseContent baseContent;
        String strRelease;
        Message message;
        String string;
        Message message2;
        String string2;
        if (c1733170v5s != null) {
            baseContent = c1733170v5s.LIZIZ;
        } else {
            baseContent = null;
        }
        String str = "";
        if (baseContent instanceof ShareUserContent) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("awemecover_user_");
                ShareUserContent shareUserContent = (ShareUserContent) baseContent;
                sb.append(shareUserContent.getSecUid());
                String strRelease2 = StringBuilderCache.release(sb);
                List<String> awemeIdList = shareUserContent.getAwemeIdList();
                if (awemeIdList != null && (string2 = awemeIdList.toString()) != null) {
                    str = string2;
                }
                shareUserContent.getName();
                if (c1733170v5s != null) {
                    message2 = c1733170v5s.LIZ;
                } else {
                    message2 = null;
                }
                RealTimeUpdateUtil.LJI(message2, strRelease2, str);
            }
            ShareUserContent shareUserContent2 = (ShareUserContent) baseContent;
            List<String> awemeIdList2 = shareUserContent2.getAwemeIdList();
            if (awemeIdList2 == null || awemeIdList2.size() != 3) {
                return null;
            }
            return shareUserContent2.getAwemeIdList();
        }
        if (!(baseContent instanceof ShareBaseMixContent)) {
            return null;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            ShareBaseMixContent shareBaseMixContent = (ShareBaseMixContent) baseContent;
            if (shareBaseMixContent instanceof SharePlayletContent) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("playlet_");
                sb2.append(((SharePlayletContent) baseContent).getSeriesId());
                strRelease = StringBuilderCache.release(sb2);
            } else if (!(shareBaseMixContent instanceof ShareCompilationContent)) {
                strRelease = "";
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("compilation_");
                sb3.append(((ShareCompilationContent) baseContent).getCompilationId());
                strRelease = StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("awemecover_");
            sb4.append(strRelease);
            String strRelease3 = StringBuilderCache.release(sb4);
            List<String> awemeIdList3 = shareBaseMixContent.getAwemeIdList();
            if (awemeIdList3 != null && (string = awemeIdList3.toString()) != null) {
                str = string;
            }
            shareBaseMixContent.getTitle();
            if (c1733170v5s != null) {
                message = c1733170v5s.LIZ;
            } else {
                message = null;
            }
            RealTimeUpdateUtil.LJI(message, strRelease3, str);
        }
        ShareBaseMixContent shareBaseMixContent2 = (ShareBaseMixContent) baseContent;
        List<String> awemeIdList4 = shareBaseMixContent2.getAwemeIdList();
        if (awemeIdList4 == null || awemeIdList4.size() != 3) {
            return null;
        }
        return shareBaseMixContent2.getAwemeIdList();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(java.util.List<X.C1733170v5s> r19, java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r20, java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.AwemeFilter> r21) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.handler.AwemeCoverCheckAndUpdateHandler.LJII(java.util.List, java.util.List, java.util.List):void");
    }
}
