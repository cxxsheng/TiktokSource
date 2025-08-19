package com.ss.android.ugc.aweme.im.business.duoshan.rips.titlebar.notice;

import X.C0UU5;
import X.C1862180yRx;
import X.C1863880yUh;
import X.C559630LqQ;
import Y.AObserverS266S0100000_36;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.notice.api.count.NoticeCountService;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS34S0001000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public final class DuoshanTopInteractiveLogic extends BasicRipsLogic<C0UU5> {
    public static final C1863880yUh Companion = new C1863880yUh();
    public static final Keva repo;
    public static final MutableLiveData<Integer> unreadCount;
    public final NoticeCountService noticeCountService;
    public Observer<Integer> observer;

    private final void removeObserveUnreadCount() {
        Observer<Integer> observer = this.observer;
        if (observer != null) {
            unreadCount.removeObserver(observer);
        }
        this.observer = null;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        removeObserveUnreadCount();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        observeUnreadCount();
        EventBusWrapper.register(this);
        Companion.getClass();
        C1863880yUh.LIZ();
    }

    private final void observeUnreadCount() {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) getInjectionAware().LIZ(LifecycleOwner.class, null);
        if (lifecycleOwner == null) {
            C559630LqQ.LJFF("lifeCycleOwner is null !", false, false, false, 14);
            return;
        }
        MutableLiveData<Integer> mutableLiveData = unreadCount;
        AObserverS266S0100000_36 aObserverS266S0100000_36 = new AObserverS266S0100000_36(this, 2);
        this.observer = aObserverS266S0100000_36;
        mutableLiveData.observe(lifecycleOwner, aObserverS266S0100000_36);
    }

    static {
        Keva repo2 = Keva.getRepo("ab_repo_cold_boot");
        repo = repo2;
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        if (PlatformAbility.LIZIZ.getAwemeNotice().LJIILJJIL()) {
            int i = repo2.getInt("duoshan_im_left_top_notice_unread_count", 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update interactive count ");
            sb.append(i);
            sb.append(", by snapshot");
            IMLog.i(StringBuilderCache.release(sb));
            mutableLiveData.postValue(Integer.valueOf(i));
        }
        unreadCount = mutableLiveData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuoshanTopInteractiveLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.noticeCountService = NoticeCountServiceImpl.LIZIZ();
    }

    public final void setState(int i) {
        C0UU5 state = getState();
        if (state != null && i == state.a) {
            return;
        }
        setState(new ALambdaS34S0001000_19(i, 24));
    }

    @Subscribe
    public final void onNotificationIndicator(C1862180yRx event) {
        Map<Integer, Integer> map;
        Intrinsics.checkNotNullParameter(event, "event");
        int iLJJIIJZLJL = PlatformAbility.LIZIZ.getSocialNotice().LJJIIJZLJL();
        if (event.LIZ == iLJJIIJZLJL || (((map = event.LIZIZ) != null && map.containsKey(Integer.valueOf(iLJJIIJZLJL))) || ((event.LIZIZ == null && this.noticeCountService.needShowNoticeCount(event.LIZ)) || event.LIZ == -999))) {
            Companion.getClass();
            C1863880yUh.LIZ();
        }
    }
}
