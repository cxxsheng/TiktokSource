package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.AbstractC1712730uYu;
import X.AbstractC1746400vRD;
import X.C0MXM;
import X.C1710830uVq;
import X.C1712500uYX;
import X.C1715240ucx;
import X.C1715560udT;
import X.C1715640udb;
import X.C1730700v1t;
import X.C1746320vR5;
import X.C1746440vRH;
import X.C559610LqO;
import X.C577270Mdm;
import X.C770560U4l;
import X.ComponentCallbacksC1715610udY;
import X.InterfaceC1728110uxi;
import X.RunnableC1744890vOm;
import Y.ACallableS19S1100000_34;
import android.content.Context;
import android.os.Handler;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.groupinvite.GroupInviteCardStateManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.preload.CellHolderPreloader;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.preload.CellHolderPreloader2;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ConversationCellSmartPredictHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.StoryVideoPreloadHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMPreloadWithRedDot;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ReleaseResourceServiceLogic extends RipsServiceLogic {
    public final SessionInfo c;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        Object orNull;
        super.onDestroy();
        HashMap<String, RunnableC1744890vOm> map = C1746440vRH.LJ().LIZJ;
        if (map != null) {
            Iterator<Map.Entry<String, RunnableC1744890vOm>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC1746400vRD abstractC1746400vRD = (AbstractC1746400vRD) it.next().getValue();
                if (abstractC1746400vRD != null) {
                    abstractC1746400vRD.LJJIFFI(null);
                }
            }
        }
        HashMap<String, RunnableC1744890vOm> map2 = C1746320vR5.LIZJ().LIZJ;
        if (map2 != null) {
            Iterator<Map.Entry<String, RunnableC1744890vOm>> it2 = map2.entrySet().iterator();
            while (it2.hasNext()) {
                AbstractC1746400vRD abstractC1746400vRD2 = (AbstractC1746400vRD) it2.next().getValue();
                if (abstractC1746400vRD2 != null) {
                    abstractC1746400vRD2.LJJIFFI(null);
                }
            }
        }
        ((LinkedHashMap) C1730700v1t.LIZ).clear();
        ((LinkedHashMap) C1730700v1t.LIZIZ).clear();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getBullet().clearBulletCache(this.c.getConversationId());
        C770560U4l.LIZJ.evictAll();
        platformAbility.getEnterprise().LIZLLL();
        IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
        int chatRoomId = this.c.getChatRoomId();
        String cid = this.c.getConversationId();
        this.c.getEnterFrom();
        Intrinsics.checkNotNullParameter(cid, "cid");
        IMModuleTag iMModuleTag2 = IMModuleTag.PRELOAD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBaseChatPanelDestroy clear data cid=");
        sb.append(cid);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb), null);
        ImPreloadHelper.LIZJ.remove(Integer.valueOf(chatRoomId));
        ImPreloadHelper.LIZLLL.remove(cid);
        ImPreloadHelper.LJI.remove(cid);
        ImPreloadHelper.LJ.remove(cid);
        Iterator it3 = ImPreloadHelper.LIZLLL().iterator();
        while (it3.hasNext()) {
            ((AbstractC1712730uYu) it3.next()).LJI(chatRoomId, cid);
        }
        C1715240ucx.LIZIZ.remove(cid);
        Map<String, ConcurrentHashSet<Integer>> map3 = C1715240ucx.LIZJ;
        if (map3 != null) {
            map3.remove(cid);
        }
        CellHolderPreloader.LIZ();
        ((IImHandler) CellHolderPreloader2.LIZIZ.getValue()).removeCallbacksAndMessages(null);
        CellHolderPreloader2.LIZJ.clear();
        C1710830uVq c1710830uVq = C1710830uVq.LIZ;
        IMModuleTag iMModuleTag3 = IMModuleTag.CHAT_PROFILE_CELL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("contextMap size = ");
        ConcurrentHashMap<Thread, Context> concurrentHashMap = C1710830uVq.LIZJ;
        sb2.append(concurrentHashMap.size());
        IMLog2.LIZ(iMModuleTag3, StringBuilderCache.release(sb2), null);
        concurrentHashMap.clear();
        C1710830uVq.LIZLLL = 100;
        boolean z = ConversationCellSmartPredictHelper.LIZ;
        ConcurrentHashMap<String, Long> concurrentHashMap2 = ConversationCellSmartPredictHelper.LIZJ;
        if (concurrentHashMap2.containsKey(cid)) {
            ConversationCellSmartPredictHelper.LJII++;
            concurrentHashMap2.remove(cid);
        }
        C1712500uYX.LIZIZ.getClass();
        C1712500uYX.LIZLLL = null;
        ImPreloadHelper.LJFF = null;
        Lazy<StoryVideoPreloadHelper> lazy = StoryVideoPreloadHelper.LIZJ;
        C0MXM.LIZ().LIZLLL();
        GroupInviteCardStateManager.LIZJ.getClass();
        ((CompositeDisposable) GroupInviteCardStateManager.LIZLLL.getValue()).clear();
        if (AbIMPreloadWithRedDot.LIZ()) {
            ComponentCallbacksC1715610udY componentCallbacksC1715610udY = ComponentCallbacksC1715610udY.a;
            final String cid2 = this.c.getConversationId();
            Intrinsics.checkNotNullParameter(cid2, "cid");
            CopyOnWriteArrayList<String> copyOnWriteArrayList = ComponentCallbacksC1715610udY.f;
            copyOnWriteArrayList.add(cid2);
            ConcurrentHashMap<String, C1715640udb> concurrentHashMap3 = ComponentCallbacksC1715610udY.e;
            if (concurrentHashMap3.size() > 20 && (orNull = CollectionsKt___CollectionsKt.getOrNull(copyOnWriteArrayList, 0)) != null) {
                C1715640udb c1715640udbRemove = concurrentHashMap3.remove(orNull);
                if (c1715640udbRemove != null) {
                    c1715640udbRemove.LIZIZ.LIZIZ();
                    C1715560udT c1715560udT = c1715640udbRemove.LIZ;
                    c1715560udT.LIZ();
                    ((LinkedHashMap) c1715560udT.LIZJ).clear();
                }
                copyOnWriteArrayList.remove(orNull);
            }
            C1715640udb c1715640udb = concurrentHashMap3.get(cid2);
            if (c1715640udb != null) {
                ImTask.callInBackground("IMPreloadManager_leaveChat", new ACallableS19S1100000_34(c1715640udb, cid2, 14));
                ThreadUtils.LIZJ(2000L, new Runnable() { // from class: X.0udm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (Intrinsics.areEqual(ComponentCallbacksC1715610udY.g, cid2)) {
                            ComponentCallbacksC1715610udY.g = null;
                        }
                    }
                });
            }
        }
        String conversationId = this.c.getConversationId();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ImPerfMonitor.ImPerfData imPerfDataLJIJ = ImPerfMonitor.LJIJ(conversationId);
        FpsTracer fpsTracer = imPerfDataLJIJ.LIZLLL;
        if (fpsTracer != null) {
            fpsTracer.stop();
        }
        FpsTracer fpsTracer2 = imPerfDataLJIJ.LJ;
        if (fpsTracer2 != null) {
            fpsTracer2.stop();
        }
        QmiHandler.removeCallbacks2((Handler) imPerfDataLJIJ.LJFF.getValue(), imPerfDataLJIJ.LJI);
        Set<String> set = C559610LqO.LIZ;
        C559610LqO.LIZIZ(this.c.getConversationId());
        C577270Mdm.LIZJ((Context) getInjectionAware().get(Context.class, null), this.c.getConversationId());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReleaseResourceServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onHidden(boolean z) {
        super.onHidden(z);
        Set<String> set = C559610LqO.LIZ;
        C559610LqO.LIZIZ(this.c.getConversationId());
        C577270Mdm.LIZJ((Context) getInjectionAware().get(Context.class, null), this.c.getConversationId());
    }
}
