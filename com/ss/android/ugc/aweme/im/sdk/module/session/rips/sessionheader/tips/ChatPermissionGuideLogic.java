package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C1754050vdY;
import X.C1854520yFb;
import X.C1856440yIh;
import Y.AConsumerS123S0100000_36;
import Y.AObjectS173S0100000_36;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.ChatSettingManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.SimplePriorityLogic;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public final class ChatPermissionGuideLogic extends SimplePriorityLogic<C1856440yIh> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final int CHAT_PERMISSION_BAR;
    public boolean clickExit;
    public final Observer<Boolean> exposureObserver;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public final Handler handler;
    public boolean isNobody;
    public int showCount;
    public final MutableLiveData<Boolean> visibleLiveData;

    public final boolean getClickExit() {
        return this.clickExit;
    }

    @Override // com.ss.android.ugc.aweme.rips.SimplePriorityLogic
    public boolean shouldShow() {
        return needShowBar();
    }

    private final boolean isNobody() {
        return C1754050vdY.LJ().LJIIIIZZ().LJI();
    }

    public final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        this.visibleLiveData.setValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onStop() {
        super.onStop();
        this.visibleLiveData.setValue(Boolean.FALSE);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS394S0000000_36.get$arr$(116));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(AFLambdaS394S0000000_36.get$arr$(117));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChatPermissionGuideLogic.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final boolean needHideBar() {
        if (this.isNobody && !this.clickExit && this.showCount < 3) {
            return false;
        }
        return true;
    }

    private final boolean needShowBar() {
        if (this.isNobody && !this.clickExit && this.showCount < 3) {
            return true;
        }
        return false;
    }

    public final void cancelExposureCount() {
        setState(AFLambdaS394S0000000_36.get$arr$(114));
        if (this.showCount >= 3) {
            C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 637), true);
            C1854520yFb.LIZ(new ALambdaS867S0100000_36(this, 638), true);
            setState(AFLambdaS394S0000000_36.get$arr$(115));
            requestCheckPriority();
            return;
        }
        QmiHandler.removeMessages2(this.handler, this.CHAT_PERMISSION_BAR);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        this.isNobody = isNobody();
        if (needShowBar()) {
            ChatSettingManager.LJIIIIZZ = false;
            tryForceModifyChatPermission();
            C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 639), true);
            C1854520yFb.LIZ(new ALambdaS867S0100000_36(this, 640), true);
        }
    }

    public final void startExposureCount() {
        if (needHideBar()) {
            return;
        }
        setState(AFLambdaS394S0000000_36.get$arr$(118));
        Message messageObtainMessage = this.handler.obtainMessage(this.CHAT_PERMISSION_BAR);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        QmiHandler.removeMessages2(this.handler, this.CHAT_PERMISSION_BAR);
        this.handler.sendMessageDelayed(messageObtainMessage, PageSessionHandleDelay.DEFAULT);
    }

    public final void tryForceModifyChatPermission() {
        if (!isNobody()) {
            return;
        }
        ChatPermission chatPermissionLJIIIIZZ = C1754050vdY.LJ().LJIIIIZZ();
        Intrinsics.checkNotNullExpressionValue(chatPermissionLJIIIIZZ, "getChatPermission(...)");
        setFriendPermission(chatPermissionLJIIIIZZ);
        Observable<BaseResponse> observableLIZIZ = PlatformAbility.LIZIZ.getSettings().LIZIZ(chatPermissionLJIIIIZZ);
        if (observableLIZIZ != null) {
            observableLIZIZ.observeOn(AndroidSchedulers.mainThread()).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(chatPermissionLJIIIIZZ, 308), 56), new AConsumerS123S0100000_36((Function1) AFLambdaS383S0000000_25.get$arr$(413), 56));
        }
    }

    public final void setClickExit(boolean z) {
        this.clickExit = z;
    }

    private final void setFriendPermission(ChatPermission chatPermission) {
        chatPermission.LJIIJ(false);
        chatPermission.LJIIJJI(false);
        chatPermission.LJIIIIZZ(true);
        chatPermission.LJII(false);
        chatPermission.LJIIIZ(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatPermissionGuideLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.CHAT_PERMISSION_BAR = 1000001;
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
        this.visibleLiveData = new MutableLiveData<>(Boolean.FALSE);
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0vjK
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    this.r.showCount++;
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ChatPermissionGuideLogic_<init>");
        this.handler = transmitHandler;
        this.exposureObserver = new AObjectS173S0100000_36(this, 47);
    }
}
