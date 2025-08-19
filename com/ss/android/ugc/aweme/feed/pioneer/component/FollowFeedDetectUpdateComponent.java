package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.C039G;
import X.C03WC;
import X.C0O4K;
import X.C0UOV;
import X.C140P;
import X.C140Z;
import X.C20136513js;
import X.C20206113v6;
import X.C20234613zh;
import X.C2127808Fd;
import X.InterfaceC20137713k4;
import Y.AConsumerS127S0100000_40;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.feed.pioneer.impl.FollowFeedDataContextImpl;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedListWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes36.dex */
public final class FollowFeedDetectUpdateComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection j;
    public long d = -1;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;

    static {
        ArrayList arrayList = new ArrayList(2);
        j = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, FollowPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return j;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowFeedDetectUpdateComponent";
    }

    public final InterfaceC20137713k4 LJIJJLI() {
        C140P c140p = (C140P) LJIIJ(C140P.class);
        if (c140p != null) {
            return c140p.gZ0();
        }
        return null;
    }

    public final void LJJ() {
        FollowFeedDataContextImpl dataContext;
        FollowFeedList followFeedListLIZJ;
        List<FollowFeed> items;
        this.d = System.currentTimeMillis();
        this.e = false;
        InterfaceC20137713k4 interfaceC20137713k4LJIJJLI = LJIJJLI();
        if (interfaceC20137713k4LJIJJLI != null && (dataContext = interfaceC20137713k4LJIJJLI.getDataContext()) != null && (followFeedListLIZJ = dataContext.LIZJ()) != null && (items = followFeedListLIZJ.getItems()) != null && LJIJ(items) > 0) {
            this.e = true;
        }
    }

    public final void LJIIZILJ() {
        FollowFeedDataContextImpl dataContext;
        FollowFeedList followFeedListLIZJ;
        List<FollowFeed> items;
        int currentPosition;
        String aid;
        FollowFeedDataContextImpl dataContext2;
        FollowFeedList followFeedListLIZJ2;
        FollowFeedDataContextImpl dataContext3;
        String aid2;
        C20234613zh feedContext;
        IFeedDataContext iFeedDataContextFeedDataContext;
        Aweme currentItem;
        C20234613zh feedContext2;
        IFeedDataContext iFeedDataContextFeedDataContext2;
        InterfaceC20137713k4 interfaceC20137713k4LJIJJLI = LJIJJLI();
        if (interfaceC20137713k4LJIJJLI != null && (dataContext = interfaceC20137713k4LJIJJLI.getDataContext()) != null && (followFeedListLIZJ = dataContext.LIZJ()) != null && (items = followFeedListLIZJ.getItems()) != null) {
            InterfaceC20137713k4 interfaceC20137713k4LJIJJLI2 = LJIJJLI();
            if (interfaceC20137713k4LJIJJLI2 != null && (feedContext2 = interfaceC20137713k4LJIJJLI2.getFeedContext()) != null && (iFeedDataContextFeedDataContext2 = feedContext2.feedDataContext()) != null) {
                currentPosition = iFeedDataContextFeedDataContext2.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            InterfaceC20137713k4 interfaceC20137713k4LJIJJLI3 = LJIJJLI();
            if (interfaceC20137713k4LJIJJLI3 != null && (feedContext = interfaceC20137713k4LJIJJLI3.getFeedContext()) != null && (iFeedDataContextFeedDataContext = feedContext.feedDataContext()) != null && (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) != null) {
                aid = currentItem.getAid();
            } else {
                aid = null;
            }
            int iLJIJ = LJIJ(items);
            if (currentPosition < iLJIJ) {
                HashSet<String> hashSet = new HashSet<>();
                int size = items.size();
                while (iLJIJ < size) {
                    Aweme aweme = items.get(iLJIJ).getAweme();
                    if (aweme != null && (aid2 = aweme.getAid()) != null) {
                        hashSet.add(aid2);
                    }
                    iLJIJ++;
                }
                C2127808Fd c2127808Fd = new C2127808Fd();
                DeleteParams deleteParams = c2127808Fd.LIZ;
                deleteParams.LIZ = 1;
                deleteParams.LIZIZ = 4;
                deleteParams.LIZJ = currentPosition;
                deleteParams.LIZLLL = aid;
                deleteParams.LJFF = hashSet;
                DeleteParams deleteParamsLIZ = c2127808Fd.LIZ();
                InterfaceC20137713k4 interfaceC20137713k4LJIJJLI4 = LJIJJLI();
                if (interfaceC20137713k4LJIJJLI4 != null && (dataContext3 = interfaceC20137713k4LJIJJLI4.getDataContext()) != null) {
                    Intrinsics.checkNotNull(deleteParamsLIZ);
                    dataContext3.LIZ(deleteParamsLIZ);
                }
                InterfaceC20137713k4 interfaceC20137713k4LJIJJLI5 = LJIJJLI();
                if (interfaceC20137713k4LJIJJLI5 != null && (dataContext2 = interfaceC20137713k4LJIJJLI5.getDataContext()) != null && (followFeedListLIZJ2 = dataContext2.LIZJ()) != null) {
                    followFeedListLIZJ2.setLevel(1);
                }
                this.i = true;
                Fragment fragment = this.b;
                if (fragment instanceof C140Z) {
                    ((C140Z) fragment).VE();
                }
            }
        }
    }

    public static int LJIJ(List list) {
        int size = list.size();
        for (int i = 1; i < size; i++) {
            if (((FollowFeed) list.get(i - 1)).isFromSort() && !((FollowFeed) list.get(i)).isFromSort()) {
                return i;
            }
        }
        return -1;
    }

    @Subscribe
    public final void onFollowUpdateEvent(C0UOV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C20136513js.LIZJ && this.e && !this.f && !this.h) {
            LJIL(2, 0);
            this.h = true;
            LJIIZILJ();
        }
    }

    public static void LJIL(int i, int i2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", i);
        eventMapBuilderNewBuilder.appendParam("result", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_detect_update_finish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedDetectUpdateComponent", "com.ss.android.ugc.aweme.feed.pioneer.component.FollowFeedDetectUpdateComponent", "mobDetectFinish", "(II)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        FollowFeedDataContextImpl dataContext;
        PublishSubject<FollowFeedListWrapper> publishSubject;
        Disposable disposableSubscribe;
        FollowFeedDataContextImpl dataContext2;
        PublishSubject<FollowFeedListWrapper> publishSubject2;
        Disposable disposableSubscribe2;
        C20206113v6 c20206113v6LIZJ;
        PublishSubject publishSubjectLIZLLL;
        Disposable disposableSubscribe3;
        if (i == 101) {
            EventBusWrapper.register(this);
            InterfaceC20137713k4 interfaceC20137713k4LJIJJLI = LJIJJLI();
            if (interfaceC20137713k4LJIJJLI != null && (c20206113v6LIZJ = interfaceC20137713k4LJIJJLI.LIZJ()) != null && (publishSubjectLIZLLL = c20206113v6LIZJ.LIZLLL()) != null && (disposableSubscribe3 = publishSubjectLIZLLL.subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 83), 33))) != null) {
                C03WC.LIZIZ(disposableSubscribe3, this.b);
            }
            InterfaceC20137713k4 interfaceC20137713k4LJIJJLI2 = LJIJJLI();
            if (interfaceC20137713k4LJIJJLI2 != null && (dataContext2 = interfaceC20137713k4LJIJJLI2.getDataContext()) != null && (publishSubject2 = dataContext2.LIZIZ) != null && (disposableSubscribe2 = publishSubject2.subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 84), 33))) != null) {
                C03WC.LIZIZ(disposableSubscribe2, this.b);
            }
            InterfaceC20137713k4 interfaceC20137713k4LJIJJLI3 = LJIJJLI();
            if (interfaceC20137713k4LJIJJLI3 != null && (dataContext = interfaceC20137713k4LJIJJLI3.getDataContext()) != null && (publishSubject = dataContext.LIZJ) != null && (disposableSubscribe = publishSubject.subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 85), 33))) != null) {
                C03WC.LIZIZ(disposableSubscribe, this.b);
                return;
            }
            return;
        }
        if (i == 102) {
            EventBusWrapper.unregister(this);
        }
    }
}
