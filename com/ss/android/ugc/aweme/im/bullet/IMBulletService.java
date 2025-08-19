package com.ss.android.ugc.aweme.im.bullet;

import X.C1708270uRi;
import X.C1745990vQY;
import X.C1746000vQZ;
import X.C1802810wuC;
import X.C1866710yZG;
import X.C1990807kF;
import X.InterfaceC1745860vQL;
import X.ViewOnAttachStateChangeListenerC2323161Fpv;
import android.content.Context;
import android.net.Uri;
import android.util.LruCache;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.im.core.proto.ImDynamicPatch;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.bullet.abmock.ABImBulletHunterRefactorExp;
import com.ss.android.ugc.aweme.im.bullet.abmock.IMBulletMobRate;
import com.ss.android.ugc.aweme.im.bullet.abmock.IMBulletScrollFpsOptimize;
import com.ss.android.ugc.aweme.im.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.im.bullet.api.IContainerView;
import com.ss.android.ugc.aweme.im.bullet.bean.BulletCacheData;
import com.ss.android.ugc.aweme.im.bullet.bean.ClientData;
import com.ss.android.ugc.aweme.im.bullet.bean.MessageInfo;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes29.dex */
public final class IMBulletService implements IBulletService {
    public static volatile IMBulletService LIZ;

    public static IMBulletService LJIILJJIL() {
        if (LIZ == null) {
            synchronized (IMBulletService.class) {
                if (LIZ == null) {
                    LIZ = new IMBulletService();
                }
            }
        }
        return LIZ;
    }

    public static IBulletService LJIILIIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBulletService.class, false);
        if (serviceFromMap != null) {
            return (IBulletService) serviceFromMap;
        }
        return LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final int LIZ() {
        IMBulletScrollFpsOptimize.LIZ.getClass();
        return ((C1746000vQZ) IMBulletScrollFpsOptimize.LIZJ.getValue()).LJFF();
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final void LJII(BulletCacheData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C1745990vQY.LIZLLL(data);
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final BulletCacheData getBulletCacheData(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return C1745990vQY.LIZ(conversationId);
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final void LIZJ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        BulletCacheData bulletCacheDataRemove = C1745990vQY.LIZIZ.remove(conversationId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toDestroyData 赋值：");
        sb.append(bulletCacheDataRemove);
        IMLog.i("BulletCacheHelper", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final void LJIIL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMModuleTag iMModuleTag = IMModuleTag.BULLET_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isHunter:");
        sb.append(ABImBulletHunterRefactorExp.LIZ());
        sb.append("] ");
        sb.append(msg);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final void clearBulletCache(String scene) {
        Collection<CopyOnWriteArrayList<IContainerView>> collectionValues;
        Intrinsics.checkNotNullParameter(scene, "scene");
        BulletCacheData bulletCacheDataLIZ = C1745990vQY.LIZ(scene);
        Map<String, CopyOnWriteArrayList<IContainerView>> mapSnapshot = bulletCacheDataLIZ.getCachedContainerList().snapshot();
        if (mapSnapshot != null && (collectionValues = mapSnapshot.values()) != null) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) it.next();
                Intrinsics.checkNotNull(copyOnWriteArrayList);
                Iterator it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    ((IContainerView) it2.next()).releaseView();
                }
            }
        }
        LruCache<String, CopyOnWriteArrayList<IContainerView>> cachedContainerList = bulletCacheDataLIZ.getCachedContainerList();
        if (cachedContainerList != null) {
            cachedContainerList.evictAll();
        }
        bulletCacheDataLIZ.setPreLoadIsFull(false);
        bulletCacheDataLIZ.setCanMob(true);
        C1745990vQY.LIZLLL(bulletCacheDataLIZ);
        C1745990vQY.LIZIZ.remove(scene);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toDestroyData 赋值：");
        sb.append((Object) null);
        IMLog.i("BulletCacheHelper", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final void LJ(String conversationId) {
        Set<Map.Entry<String, CopyOnWriteArrayList<IContainerView>>> setEntrySet;
        String str;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        BulletCacheData bulletCacheDataLIZ = C1745990vQY.LIZ(conversationId);
        C1990807kF c1990807kF = IMBulletMobRate.LIZ;
        if (Random.Default.nextInt(100) < ((C1990807kF) IMBulletMobRate.LIZIZ.getValue()).LIZ() * 100) {
            BulletCacheData bulletCacheDataLIZ2 = C1745990vQY.LIZ(conversationId);
            Map<String, CopyOnWriteArrayList<IContainerView>> mapSnapshot = bulletCacheDataLIZ2.getCachedContainerList().snapshot();
            if (mapSnapshot != null && (setEntrySet = mapSnapshot.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Object value = ((Map.Entry) it.next()).getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    for (IContainerView iContainerView : (Iterable) value) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(bulletCacheDataLIZ2.getBundleInPool());
                        sb.append(iContainerView.getBundle());
                        sb.append(", ");
                        bulletCacheDataLIZ2.setBundleInPool(StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(bulletCacheDataLIZ2.getCardTypeInPool());
                        ImDynamicPatch mImDynamicPatch = iContainerView.getMImDynamicPatch();
                        if (mImDynamicPatch != null) {
                            str = mImDynamicPatch.card_type;
                        } else {
                            str = null;
                        }
                        sb2.append(str);
                        sb2.append(", ");
                        bulletCacheDataLIZ2.setCardTypeInPool(StringBuilderCache.release(sb2));
                    }
                }
            }
            Pair<Long, Long> memoryStatus = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getUtilService().getMemoryStatus();
            C1866710yZG.LJFF("im_page_pref_memory", MapsKt__MapsKt.mapOf(TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, bulletCacheDataLIZ.LJIIIZ), TuplesKt.to("awe_type", bulletCacheDataLIZ.LJIIJJI), TuplesKt.to("channel", bulletCacheDataLIZ.getChannel()), TuplesKt.to("bundle", bulletCacheDataLIZ.getBundle()), TuplesKt.to("card_type", bulletCacheDataLIZ.LJIIJ), TuplesKt.to("mem_on_enter", String.valueOf(memoryStatus.getFirst().longValue())), TuplesKt.to("mem_cur", String.valueOf(memoryStatus.getSecond().longValue())), TuplesKt.to("bundle_pool", bulletCacheDataLIZ.getBundleInPool()), TuplesKt.to("card_type_pool", bulletCacheDataLIZ.getCardTypeInPool())));
            bulletCacheDataLIZ.setBundleInPool("");
            bulletCacheDataLIZ.setCardTypeInPool("");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final IContainerView generateBulletContainerView(Context context, String scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        IMModuleTag iMModuleTag = IMModuleTag.BULLET_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#generateBulletContainerView:context is ");
        sb.append(context);
        sb.append(", scene=");
        sb.append(scene);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (ABImBulletHunterRefactorExp.LIZ()) {
            return new IMDynamicContainerView(context, scene);
        }
        return new ViewOnAttachStateChangeListenerC2323161Fpv(context, scene);
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final boolean isCacheFull(Context context, String key, String scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return C1745990vQY.LIZ(scene).isFull();
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final void LIZLLL(int i, int i2, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        BulletCacheData bulletCacheDataLIZ = C1745990vQY.LIZ(conversationId);
        if (i == 8 || i == 77) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(bulletCacheDataLIZ.LJIIIZ);
            sb.append("8,");
            bulletCacheDataLIZ.setMsgType(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(bulletCacheDataLIZ.LJIIJJI);
        sb2.append(i2);
        sb2.append(',');
        bulletCacheDataLIZ.setAweType(StringBuilderCache.release(sb2));
        bulletCacheDataLIZ.setCellCount(bulletCacheDataLIZ.LJII + 1);
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final void LJIIIIZZ(String ch, String bun, String conversationId) {
        Intrinsics.checkNotNullParameter(ch, "ch");
        Intrinsics.checkNotNullParameter(bun, "bun");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        BulletCacheData bulletCacheDataLIZ = C1745990vQY.LIZ(conversationId);
        if (bulletCacheDataLIZ.getChannel().length() + ch.length() < 1024) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(bulletCacheDataLIZ.getChannel());
            sb.append(ch);
            sb.append(',');
            bulletCacheDataLIZ.setChannel(StringBuilderCache.release(sb));
        }
        if (bulletCacheDataLIZ.getBundle().length() + bun.length() < 1024) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(bulletCacheDataLIZ.getBundle());
            sb2.append(bun);
            sb2.append(',');
            bulletCacheDataLIZ.setBundle(StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final void putBulletContainerViewToCache(Context context, IContainerView containerView, String scene) {
        String queryParameter;
        Context context2;
        View view;
        Context context3;
        View view2;
        MessageInfo messageInfo;
        String messageId;
        String queryParameter2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Uri curUri = containerView.getCurUri();
        String str = "";
        if (curUri == null || (queryParameter = curUri.getQueryParameter("channel")) == null) {
            queryParameter = "";
        }
        Uri curUri2 = containerView.getCurUri();
        if (curUri2 != null && (queryParameter2 = curUri2.getQueryParameter("bundle")) != null) {
            str = queryParameter2;
        }
        BulletCacheData bulletCacheDataLIZ = C1745990vQY.LIZ(scene);
        CopyOnWriteArrayList<IContainerView> copyOnWriteArrayList = bulletCacheDataLIZ.getCachedContainerList().get(C1745990vQY.LIZJ(str, queryParameter));
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        }
        containerView.setCacheFrom("recycle");
        copyOnWriteArrayList.add(containerView);
        ClientData mClientData = containerView.getMClientData();
        if (mClientData != null && (messageInfo = mClientData.getMessageInfo()) != null && (messageId = messageInfo.getMessageId()) != null) {
            bulletCacheDataLIZ.getMsgIdSet().put(messageId, 1);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("现在key下对应的 cacheSize为 ");
        sb.append(copyOnWriteArrayList.size());
        IMLog.i("BulletCacheHelper", StringBuilderCache.release(sb));
        IMModuleTag iMModuleTag = IMModuleTag.BULLET_CARD;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#recycleBulletContainerIfNeed:container context is ");
        if ((containerView instanceof View) && (view2 = (View) containerView) != null) {
            context2 = view2.getContext();
        } else {
            context2 = null;
        }
        sb2.append(context2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        C1745990vQY.LIZ(scene).getCachedContainerList().put(C1745990vQY.LIZJ(str, queryParameter), copyOnWriteArrayList);
        Object obj = copyOnWriteArrayList.get(0);
        if ((obj instanceof FrameLayout) && (view = (View) obj) != null && (context3 = view.getContext()) != null) {
            IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getUtilService().refreshBulletDebugInfo(context3);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final void LIZIZ(int i, int i2, ImDynamicPatch imDynamicPatch, String conversationId) {
        String str;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        BulletCacheData bulletCacheDataLIZ = C1745990vQY.LIZ(conversationId);
        if (i == 110) {
            bulletCacheDataLIZ.setBulletCount(bulletCacheDataLIZ.LJIIIIZZ + 1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(bulletCacheDataLIZ.LJIIJ);
            if (imDynamicPatch != null) {
                str = imDynamicPatch.card_type;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(',');
            bulletCacheDataLIZ.setCardType(StringBuilderCache.release(sb));
        } else {
            if (i == 8 || i == 77) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(bulletCacheDataLIZ.LJIIIZ);
                sb2.append("8,");
                bulletCacheDataLIZ.setMsgType(StringBuilderCache.release(sb2));
            }
            if (i == 21) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(bulletCacheDataLIZ.LJIIIZ);
                sb3.append("21,");
                bulletCacheDataLIZ.setMsgType(StringBuilderCache.release(sb3));
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(bulletCacheDataLIZ.LJIIJJI);
        sb4.append(i2);
        sb4.append(',');
        bulletCacheDataLIZ.setAweType(StringBuilderCache.release(sb4));
        bulletCacheDataLIZ.setCellCount(bulletCacheDataLIZ.LJII + 1);
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final void LJIIIZ(Context context, String key, InterfaceC1745860vQL containerView, String scene) {
        MessageInfo messageInfo;
        String messageId;
        View view;
        Context context2;
        MessageInfo messageInfo2;
        String messageId2;
        ClientData mClientData;
        MessageInfo messageInfo3;
        String messageId3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(scene, "scene");
        BulletCacheData bulletCacheDataLIZ = C1745990vQY.LIZ(scene);
        CopyOnWriteArrayList<IContainerView> copyOnWriteArrayList = bulletCacheDataLIZ.getCachedContainerList().get(key);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        }
        Map<String, CopyOnWriteArrayList<IContainerView>> mapSnapshot = bulletCacheDataLIZ.getCachedContainerList().snapshot();
        Intrinsics.checkNotNullExpressionValue(mapSnapshot, "snapshot(...)");
        Iterator<Map.Entry<String, CopyOnWriteArrayList<IContainerView>>> it = mapSnapshot.entrySet().iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().getValue().size();
        }
        if (size >= bulletCacheDataLIZ.getX()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cache达到上限");
            sb.append(bulletCacheDataLIZ.getX());
            sb.append("，丢弃最老的");
            IMLog.i("BulletCacheHelper", StringBuilderCache.release(sb));
            IContainerView iContainerView = (IContainerView) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(copyOnWriteArrayList);
            if (iContainerView != null && (mClientData = iContainerView.getMClientData()) != null && (messageInfo3 = mClientData.getMessageInfo()) != null && (messageId3 = messageInfo3.getMessageId()) != null) {
                bulletCacheDataLIZ.getMsgIdSet().remove(messageId3);
            }
            copyOnWriteArrayList.add(containerView);
            ClientData mClientData2 = containerView.getMClientData();
            if (mClientData2 != null && (messageInfo2 = mClientData2.getMessageInfo()) != null && (messageId2 = messageInfo2.getMessageId()) != null) {
                bulletCacheDataLIZ.getMsgIdSet().put(messageId2, 1);
            }
        } else {
            copyOnWriteArrayList.add(containerView);
            ClientData mClientData3 = containerView.getMClientData();
            if (mClientData3 != null && (messageInfo = mClientData3.getMessageInfo()) != null && (messageId = messageInfo.getMessageId()) != null) {
                bulletCacheDataLIZ.getMsgIdSet().put(messageId, 1);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("现在key下对应的 cacheSize为 ");
            sb2.append(copyOnWriteArrayList.size());
            IMLog.i("BulletCacheHelper", StringBuilderCache.release(sb2));
        }
        C1745990vQY.LIZ(scene).getCachedContainerList().put(key, copyOnWriteArrayList);
        Object obj = copyOnWriteArrayList.get(0);
        if ((obj instanceof FrameLayout) && (view = (View) obj) != null && (context2 = view.getContext()) != null) {
            IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getUtilService().refreshBulletDebugInfo(context2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final IContainerView LJIIJJI(Context context, String channel, String bundle, ClientData clientData, String scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return getBulletContainerViewInCache(context, channel, bundle, clientData, scene);
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final IContainerView getBulletContainerViewInCache(Context context, String channel, String bundle, ClientData clientData, String scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return C1745990vQY.LIZ.LIZIZ(context, bundle, channel, clientData, scene);
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final void LJIIJ(final String messageId, final String cardType, final String stage, final String timing, final String content) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(timing, "timing");
        Intrinsics.checkNotNullParameter(content, "content");
        if (ABImBulletHunterRefactorExp.LIZ()) {
            C1802810wuC.LIZJ(new Runnable() { // from class: X.0bDB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IMModuleTag iMModuleTag = IMModuleTag.BULLET_CARD;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cardType:");
                    sb.append(cardType);
                    sb.append(",[isHunter:true]  [messageId:");
                    sb.append(messageId);
                    sb.append("] [");
                    sb.append(stage);
                    sb.append(' ');
                    sb.append(timing);
                    sb.append("] [");
                    sb.append(content);
                    sb.append(']');
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                }
            });
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.BULLET_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cardType:");
        sb.append(cardType);
        sb.append(",[isHunter:false] [messageId:");
        sb.append(messageId);
        sb.append("] [");
        sb.append(stage);
        sb.append(' ');
        sb.append(timing);
        sb.append("] [");
        sb.append(content);
        sb.append(']');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final void LJI(final String messageId, final String cardType, final String stage, final String timing, final String content) {
        String str;
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(timing, "timing");
        Intrinsics.checkNotNullParameter(content, "content");
        if (ABImBulletHunterRefactorExp.LIZ()) {
            C1802810wuC.LIZJ(new Runnable() { // from class: X.0bDC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IMModuleTag iMModuleTag = IMModuleTag.BULLET_CARD;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cardType:");
                    sb.append(cardType);
                    sb.append(",[isHunter:true] [messageId:");
                    sb.append(messageId);
                    sb.append("] [");
                    sb.append(stage);
                    sb.append(' ');
                    sb.append(timing);
                    sb.append("] [");
                    sb.append(content);
                    sb.append(']');
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                }
            });
        } else {
            IMModuleTag iMModuleTag = IMModuleTag.BULLET_CARD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cardType:");
            sb.append(cardType);
            sb.append(",[isHunter:false] [messageId:");
            sb.append(messageId);
            sb.append("] [");
            sb.append(stage);
            sb.append(' ');
            sb.append(timing);
            sb.append("] [");
            sb.append(content);
            sb.append(']');
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("stage", stage);
        pairArr[1] = TuplesKt.to("timing", timing);
        pairArr[2] = TuplesKt.to("card_type", cardType);
        if (ABImBulletHunterRefactorExp.LIZ()) {
            str = "hunter";
        } else {
            str = "bullet";
        }
        pairArr[3] = TuplesKt.to("foundation_type", str);
        pairArr[4] = TuplesKt.to("did", PlatformAbility.LIZIZ.getMobEvent().LJII());
        C1866710yZG.LJFF("bullet_fatal_client", MapsKt__MapsKt.mapOf(pairArr));
    }

    @Override // com.ss.android.ugc.aweme.im.bullet.api.IBulletService
    public final IContainerView LJFF(Context context, ClientData clientData, C1708270uRi msgInfo, String channel, String bundle, String scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msgInfo, "msgInfo");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return C1745990vQY.LIZ.LIZIZ(context, bundle, channel, clientData, scene);
    }
}
