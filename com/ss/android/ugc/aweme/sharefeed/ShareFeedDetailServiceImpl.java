package com.ss.android.ugc.aweme.sharefeed;

import X.C1084900eEH;
import X.C1084920eEJ;
import X.C893080Ytz;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShareFeedDetailServiceImpl implements IShareFeedDetailService {
    public static volatile ShareFeedDetailServiceImpl LIZ;

    public static ShareFeedDetailServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (ShareFeedDetailServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ShareFeedDetailServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService
    public final int getActionCacheCount() {
        return C1084900eEH.h;
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService
    public final int getFriendCacheCount() {
        return C1084900eEH.g;
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService
    public final List<IMContact> LIZIZ(String str) {
        String first;
        List<IMContact> list;
        if (str != null) {
            Pair<String, ? extends List<? extends IMContact>> pair = C1084900eEH.f;
            if (pair != null) {
                first = pair.getFirst();
            } else {
                first = null;
            }
            if (Intrinsics.areEqual(str, first)) {
                Pair<String, ? extends List<? extends IMContact>> pair2 = C1084900eEH.f;
                if (pair2 != null) {
                    list = (List) pair2.getSecond();
                } else {
                    list = null;
                }
                C1084900eEH.f = null;
                return list;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService
    public final List<IMContact> LIZLLL(String str) {
        String first;
        List<IMContact> second;
        if (str != null) {
            Pair<String, ? extends List<IMContact>> pair = C1084900eEH.e;
            if (pair != null) {
                first = pair.getFirst();
            } else {
                first = null;
            }
            if (Intrinsics.areEqual(str, first)) {
                Pair<String, ? extends List<IMContact>> pair2 = C1084900eEH.e;
                if (pair2 != null) {
                    second = pair2.getSecond();
                } else {
                    second = null;
                }
                C1084900eEH.e = null;
                C1084900eEH.f = null;
                if (second != null) {
                    IMProxy.get().getShareService().LJIIJ();
                }
                return second;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService
    public final void LJ(Context context) {
        FragmentActivity fragmentActivity;
        LifecycleOwner lifecycleOwnerLIZ;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        C1084900eEH c1084900eEH = C1084900eEH.a;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (lifecycleOwnerLIZ = C893080Ytz.LIZ(fragmentActivity)) != null && (lifecycle = lifecycleOwnerLIZ.getLifecycle()) != null) {
            lifecycle.addObserver(c1084900eEH);
        }
        Map<Context, CopyOnWriteArrayList<C1084920eEJ>> map = C1084900eEH.b;
        if (map != null) {
            ((LinkedHashMap) map).clear();
        }
        Map<Context, CopyOnWriteArrayList<C1084920eEJ>> map2 = C1084900eEH.c;
        if (map2 != null) {
            ((LinkedHashMap) map2).clear();
        }
        C1084900eEH.d = null;
        C1084900eEH.g = 0;
        C1084900eEH.h = 0;
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService
    public final View LJI(Context context) {
        boolean z;
        Context context2;
        View view;
        Intrinsics.checkNotNullParameter(context, "context");
        C1084920eEJ c1084920eEJ = C1084900eEH.d;
        if (c1084920eEJ != null && !c1084920eEJ.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return null;
        }
        C1084920eEJ c1084920eEJ2 = C1084900eEH.d;
        if (c1084920eEJ2 != null && (view = c1084920eEJ2.LIZ) != null) {
            context2 = view.getContext();
        } else {
            context2 = null;
        }
        if (!Intrinsics.areEqual(context, context2)) {
            return null;
        }
        C1084920eEJ c1084920eEJ3 = C1084900eEH.d;
        if (c1084920eEJ3 != null) {
            c1084920eEJ3.LIZIZ = true;
        }
        C1084920eEJ c1084920eEJ4 = C1084900eEH.d;
        if (c1084920eEJ4 == null) {
            return null;
        }
        return c1084920eEJ4.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService
    public final View LIZJ(Context context) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(context, "context");
        Map<Context, CopyOnWriteArrayList<C1084920eEJ>> map = C1084900eEH.b;
        if (map == null || (copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) map).get(context)) == null) {
            return null;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C1084920eEJ c1084920eEJ = (C1084920eEJ) it.next();
            if (c1084920eEJ.LIZ.getParent() == null && !c1084920eEJ.LIZIZ) {
                C1084900eEH.g++;
                c1084920eEJ.LIZIZ = true;
                return c1084920eEJ.LIZ;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sharePlatformApi.IShareFeedDetailService
    public final View LJFF(Context context) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(context, "context");
        Map<Context, CopyOnWriteArrayList<C1084920eEJ>> map = C1084900eEH.c;
        if (map == null || (copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) map).get(context)) == null) {
            return null;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C1084920eEJ c1084920eEJ = (C1084920eEJ) it.next();
            if (c1084920eEJ.LIZ.getParent() == null && !c1084920eEJ.LIZIZ) {
                C1084900eEH.h++;
                c1084920eEJ.LIZIZ = true;
                return c1084920eEJ.LIZ;
            }
        }
        return null;
    }
}
