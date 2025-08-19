package com.ss.android.ugc.aweme.feed.avatar_entrance.impl;

import X.C1BMV;
import X.C855730Xaq;
import X.InterfaceC1017703rg;
import Y.AComparatorS55S0000000_1;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.avatar_entrance.FeedAvatarEntranceIdentify;
import com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory;
import com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAvatarEntranceImpl implements IFeedAvatarEntranceService {
    public static volatile FeedAvatarEntranceImpl LIZJ;
    public final HashMap<String, List<InterfaceC1017703rg>> LIZ = new HashMap<>();
    public final List<IFeedAvatarEntranceFactory> LIZIZ;

    public static FeedAvatarEntranceImpl LJIIIIZZ() {
        if (LIZJ == null) {
            synchronized (FeedAvatarEntranceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new FeedAvatarEntranceImpl();
                }
            }
        }
        return LIZJ;
    }

    public static IFeedAvatarEntranceService LJII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedAvatarEntranceService.class, false);
        if (serviceFromMap != null) {
            return (IFeedAvatarEntranceService) serviceFromMap;
        }
        return LJIIIIZZ();
    }

    public FeedAvatarEntranceImpl() {
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_avatar_entrance_IFeedAvatarEntranceFactory = MonsterSingleTon.com_ss_android_ugc_aweme_feed_avatar_entrance_IFeedAvatarEntranceFactory(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_avatar_entrance_IFeedAvatarEntranceFactory, "getServices(...)");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) setCom_ss_android_ugc_aweme_feed_avatar_entrance_IFeedAvatarEntranceFactory);
        ArrayList arrayList = new ArrayList();
        for (Object obj : mutableList) {
            if (((IFeedAvatarEntranceFactory) obj).isEnable()) {
                arrayList.add(obj);
            }
        }
        this.LIZIZ = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS55S0000000_1(17));
    }

    public static String LJIIIZ(FeedAvatarEntranceIdentify feedAvatarEntranceIdentify) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_avatar_entrance_");
        String lowerCase = feedAvatarEntranceIdentify.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        sb.append(lowerCase);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService
    public final boolean LIZIZ(FeedAvatarEntranceIdentify feedAvatarEntranceIdentify) {
        if (feedAvatarEntranceIdentify == null || C855730Xaq.LIZJ.LIZ(1, LJIIIZ(feedAvatarEntranceIdentify)) != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService
    public final IFeedAvatarEntranceFactory LIZJ(String eventType) {
        Object next;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Iterator<T> it = this.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((IFeedAvatarEntranceFactory) next).LIZIZ(eventType)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (IFeedAvatarEntranceFactory) next;
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService
    public final FeedAvatarEntranceIdentify LIZLLL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String eventType = videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        IFeedAvatarEntranceFactory iFeedAvatarEntranceFactoryLIZJ = LIZJ(eventType);
        if (iFeedAvatarEntranceFactoryLIZJ == null || iFeedAvatarEntranceFactoryLIZJ.LIZ(videoItemParams) == 8) {
            return null;
        }
        return iFeedAvatarEntranceFactoryLIZJ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService
    public final IFeedAvatarEntranceFactory LJFF(FeedAvatarEntranceIdentify identify) {
        Object next;
        Intrinsics.checkNotNullParameter(identify, "identify");
        Iterator<T> it = this.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((IFeedAvatarEntranceFactory) next).LJFF() == identify) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (IFeedAvatarEntranceFactory) next;
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService
    public final void LIZ(FeedAvatarEntranceIdentify identify, C1BMV listener) {
        Intrinsics.checkNotNullParameter(identify, "identify");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LIZ.containsKey(identify.name())) {
            this.LIZ.put(identify.name(), new ArrayList());
        }
        List<InterfaceC1017703rg> list = this.LIZ.get(identify.name());
        if (list != null) {
            list.add(listener);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService
    public final void LJ(FeedAvatarEntranceIdentify identify, boolean z) {
        Intrinsics.checkNotNullParameter(identify, "identify");
        C855730Xaq.LIZJ.LIZLLL(z ? 1 : 0, LJIIIZ(identify));
        List<InterfaceC1017703rg> list = this.LIZ.get(identify.name());
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1017703rg) it.next()).LIZ(z);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceService
    public final void LJI(FeedAvatarEntranceIdentify identify, C1BMV listener) {
        Intrinsics.checkNotNullParameter(identify, "identify");
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<InterfaceC1017703rg> list = this.LIZ.get(identify.name());
        if (list == null || !list.contains(listener)) {
            return;
        }
        list.remove(listener);
    }
}
