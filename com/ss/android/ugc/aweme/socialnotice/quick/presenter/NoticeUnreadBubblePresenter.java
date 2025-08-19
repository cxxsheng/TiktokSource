package com.ss.android.ugc.aweme.socialnotice.quick.presenter;

import X.C1364920lVv;
import X.C205160159n;
import X.C2241141Cgv;
import X.C2241241Ch5;
import X.C512380JwP;
import Y.ACListenerS59S0200000_48;
import Y.AObjectS183S0100000_48;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.socialnotice.event.NewNoticePopupEventManager;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.BaseNoticeVM;
import com.ss.android.ugc.aweme.socialnotice.quick.vm.NoticeUnreadBubbleVM;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.UnreadMsgBubbleView;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes44.dex */
public final class NoticeUnreadBubblePresenter extends BaseNoticePresenter<NoticeUnreadBubbleVM> {
    public static final /* synthetic */ KProperty<Object>[] h;
    public UnreadMsgBubbleView c;
    public final C1364920lVv d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final boolean U() {
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NoticeUnreadBubblePresenter.class, "singleContentApi", "getSingleContentApi()Lcom/ss/android/ugc/aweme/socialnotice/quick/exposeapi/NoticeSingleContentApi;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
    }

    public NoticeUnreadBubblePresenter() {
        super(NoticeUnreadBubbleVM.class);
        C205160159n.LIZIZ();
        this.d = new C1364920lVv(this);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 534));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 533));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 532));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNotificationIndicatorEvent(NotificationIndicator event) {
        Intrinsics.checkNotNullParameter(event, "event");
        T().hl1();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter
    public final void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        UnreadMsgBubbleView unreadMsgBubbleView = this.c;
        if (unreadMsgBubbleView != null) {
            unreadMsgBubbleView.D1(NewNoticePopupEventManager.ActionType.DISAPPEAR_OTHER);
        }
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void W(C2241141Cgv nContext) {
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        UnreadMsgBubbleView unreadMsgBubbleView = (UnreadMsgBubbleView) getQuery().find(R.id.sdl).viewNullable();
        if (unreadMsgBubbleView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(unreadMsgBubbleView, new ACListenerS59S0200000_48(nContext, this, 8));
        } else {
            unreadMsgBubbleView = null;
        }
        this.c = unreadMsgBubbleView;
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter
    public final void V(C2241141Cgv nContext) {
        String qualifiedName;
        MutableLiveData<?> mutableLiveDataPutIfAbsent;
        Intrinsics.checkNotNullParameter(nContext, "nContext");
        T().cl1(getQContext().lifecycleOwner(), new AObjectS183S0100000_48(this, 96));
        BaseNoticeVM baseNoticeVM = (BaseNoticeVM) this.g.getValue();
        LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C2241241Ch5.class);
        AObjectS183S0100000_48 aObjectS183S0100000_48 = new AObjectS183S0100000_48(this, 97);
        if (lifecycleOwner != null && (qualifiedName = orCreateKotlinClass.getQualifiedName()) != null) {
            ConcurrentHashMap<String, MutableLiveData<?>> concurrentHashMapZk1 = baseNoticeVM.Zk1();
            MutableLiveData<?> mutableLiveData = concurrentHashMapZk1.get(qualifiedName);
            if (mutableLiveData == null && (mutableLiveDataPutIfAbsent = concurrentHashMapZk1.putIfAbsent(qualifiedName, (mutableLiveData = new MutableLiveData<>()))) != null) {
                mutableLiveData = mutableLiveDataPutIfAbsent;
            }
            mutableLiveData.observe(lifecycleOwner, new C512380JwP(new ALambdaS932S0100000_48(aObjectS183S0100000_48, 440)));
        }
    }
}
