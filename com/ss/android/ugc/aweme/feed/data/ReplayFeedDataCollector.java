package com.ss.android.ugc.aweme.feed.data;

import X.C0XNU;
import X.C0XNV;
import X.C0XNY;
import X.C1020950cZ8;
import X.C1240930iHw;
import X.C788130Up6;
import X.InterfaceC1024010ce4;
import X.InterfaceC1665400tKZ;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.replay.business.viewinfo.model.CustomLogDetailInfo;
import com.bytedance.android.replay.business.viewinfo.model.CustomStateDetailInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ReplayFeedDataCollector extends C0XNU {
    public final String LIZJ = "feed_data_stream";
    public final boolean LIZLLL = false;

    @Override // X.C0XNU
    public final boolean LIZ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return true;
    }

    @Override // X.C0XNU
    public final void LJ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.C0XNU
    public final void LJIIIZ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.C0XNU
    public final boolean LJIIJJI(C0XNV param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return true;
    }

    @Override // X.C0XNU
    public final String LJFF() {
        return this.LIZJ;
    }

    @Override // X.C0XNU
    public final boolean LJII() {
        return this.LIZLLL;
    }

    @Override // X.C0XNU
    public final List<CustomLogDetailInfo> LJI() {
        List<FeedDataOperation> listLIZ;
        ArrayList arrayList = new ArrayList();
        InterfaceC1024010ce4 interfaceC1024010ce4LIZ = C1020950cZ8.LIZ("homepage_hot");
        ArrayList arrayList2 = new ArrayList();
        if (interfaceC1024010ce4LIZ != null && (listLIZ = interfaceC1024010ce4LIZ.LIZ()) != null) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                arrayList3.add(FormatExtensionKtKt.toJSONString(it.next()));
            }
            arrayList2.addAll(CollectionsKt___CollectionsKt.toList(arrayList3));
        }
        arrayList.add(new CustomLogDetailInfo("homepage_hot", arrayList2));
        C1240930iHw c1240930iHw = C1240930iHw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" upload feed data opertions size ");
        sb.append(arrayList2.size());
        c1240930iHw.debug("ReplayFeedDataCollector", StringBuilderCache.release(sb));
        return arrayList;
    }

    @Override // X.C0XNU
    public final List<CustomStateDetailInfo> LJIIIIZZ() {
        LifecycleOwner lifecycleOwner;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CustomStateDetailInfo("feed_list_type", "recommend"));
        try {
            ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
            if (mainActivity instanceof LifecycleOwner) {
                lifecycleOwner = (LifecycleOwner) mainActivity;
            } else {
                lifecycleOwner = null;
            }
            if (lifecycleOwner != null) {
                C788130Up6.LIZ.getClass();
                InterfaceC1665400tKZ interfaceC1665400tKZ = (InterfaceC1665400tKZ) C788130Up6.LJFF(InterfaceC1665400tKZ.class, lifecycleOwner);
                if (interfaceC1665400tKZ != null) {
                    arrayList.add(new CustomStateDetailInfo("feed_list", CollectionsKt___CollectionsKt.joinToString$default(new ArrayList(interfaceC1665400tKZ.v3()), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(289), 30, null)));
                    arrayList.add(new CustomStateDetailInfo("feed_list_count", Integer.valueOf(interfaceC1665400tKZ.Ie1())));
                    arrayList.add(new CustomStateDetailInfo("feed_list_current_index", Integer.valueOf(interfaceC1665400tKZ.getCurrentPosition())));
                    Aweme currentItem = interfaceC1665400tKZ.getCurrentItem();
                    if (currentItem != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(currentItem.getAid());
                        sb.append(',');
                        sb.append(currentItem.getPosition());
                        sb.append(',');
                        sb.append(currentItem.holderType);
                        sb.append(',');
                        sb.append(currentItem.getAwemeType());
                        sb.append(',');
                        sb.append(currentItem.duration);
                        arrayList.add(new CustomStateDetailInfo("current_aweme", StringBuilderCache.release(sb)));
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.dat.ReplayFeedDataCollector", "getStateInfo", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th, "ReplayFeedDataCollector");
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @Override // X.C0XNU
    public final boolean LJIIL(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (ActivityStack.getMainActivity() != null) {
            return true;
        }
        return false;
    }
}
