package com.ss.android.ugc.aweme.share;

import O.O;
import X.C0TEN;
import X.C1776250wDM;
import X.C1G59;
import X.C2274291DtI;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1387300m61;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC746150T8o;
import android.app.Activity;
import android.util.TypedValue;
import android.view.Window;
import android.view.WindowManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.im.service.event.CloseHalfChatEvent;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.share.PublishIMShareComponent;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes10.dex */
public final class PublishIMShareComponent extends LogicComponent<InterfaceC1387300m61> implements InterfaceC1387300m61, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final PublishIMShareComponent b;
    public final PublishData c;
    public final MutableLiveData<Boolean> d;
    public String e;
    public final String f;
    public final C680160QfL g;
    public Integer h;
    public final String i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.i;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PublishIMShareComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PublishIMShareComponent.class, "coverApi", "getCoverApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/cover/imagespublishcover/ImagesPublishCoverApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        Integer numValueOf;
        Window window;
        WindowManager.LayoutParams attributes;
        super.onCreate();
        EventBusWrapper.safeRegisterOnCreate(this, this);
        Activity activityLJIJI = IMExtKt.LJIJI(C2274291DtI.LJFF(this));
        if (activityLJIJI != null && (window = activityLJIJI.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            numValueOf = Integer.valueOf(attributes.softInputMode);
        } else {
            numValueOf = null;
        }
        this.h = numValueOf;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveChatCloseEvent(CloseHalfChatEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PublishIMShareComponent_onReceiveChatCloseEvent");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0S7T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Window window;
                PublishIMShareComponent publishIMShareComponent = this.a;
                Integer num = publishIMShareComponent.h;
                if (num != null) {
                    int iIntValue = num.intValue();
                    Activity activityLJIJI = IMExtKt.LJIJI(C2274291DtI.LJFF(publishIMShareComponent));
                    if (activityLJIJI != null && (window = activityLJIJI.getWindow()) != null) {
                        window.setSoftInputMode(iIntValue);
                    }
                }
            }
        }, 500L);
    }

    public PublishIMShareComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = ((PublishPageParams) C680170QfM.LIZ(diContainer, PublishPageParams.class).getValue(this, j[0])).a;
        this.d = new MutableLiveData<>();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.f = string;
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC746150T8o.class);
        this.i = "PublishIMShareComponent";
    }

    @Override // X.InterfaceC1387300m61
    public final void S6(boolean z) {
        String str;
        if (z) {
            str = "click_download_icon";
        } else {
            str = "click_share_icon";
        }
        this.e = str;
        LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
        builder.LJJJZ();
        builder.LJJJLL();
        builder.LJJJLZIJ();
        builder.LJJLIIIIJ(false);
        builder.LJJLI(false);
        builder.LJJL(Boolean.FALSE);
        builder.needShieldPublishPrivateCell(Boolean.TRUE);
        builder.LJJLIIIJ(false);
        builder.LJJJJLL();
        builder.LJJJJL();
        builder.LJIIIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        builder.LJFF();
        builder.LJJLIIIJLLLLLLLZ();
        builder.LJIIIIZZ("edit_share_btn");
        builder.LJII("video_post_page");
        builder.LIZLLL(R.style.__res_0x7f120a70);
        builder.LJI(this.d);
        builder.LJJLIIIJJIZ(this.e);
        builder.LJJLIIIJILLIZJL(new ALambdaS955S0100000_18(this, 1));
        try {
            CommonFeedServiceImpl.LJJJ().LJJIJIIJIL(C2274291DtI.LJ(this), new LongPressDialogConfig(builder));
            if (C0TEN.LJIIZILJ(this.c)) {
                CreativeMonitorExperiment.LJII("story_send_message", new ALambdaS901S0100000_17(this, 113));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.pub41", "opimlonpre9di", "java/lang/Exception", ProfileManager.VERSION);
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ(this), "打开面板失败");
            C1G59.LJI(C1776250wDM.LIZIZ, O.C("StoryEditBottomBarScene >>> showLongPressDialog error : ", e.getMessage()));
        }
    }
}
