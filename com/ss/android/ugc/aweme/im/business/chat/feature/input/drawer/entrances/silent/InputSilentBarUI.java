package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent;

import X.C0K0I;
import X.C1707880uR5;
import X.C1711260uWX;
import X.C1711310uWc;
import X.C1718680uiV;
import X.C1718790uig;
import X.C1722330uoO;
import X.C1AK7;
import X.InterfaceC1728110uxi;
import Y.AObjectS171S0100000_34;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.input.silent.ThreadSilentServiceManager;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS210S1100000_34;
import kotlin.jvm.internal.ALambdaS32S1110000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class InputSilentBarUI extends NestedRipsUI<InputSilentBarLogic, C1718680uiV> implements SilentBarApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public View inputSilentLayout;
    public Drawable inputSilentLayoutBg;
    public DmtTextView inputSilentTv;
    public final int originRootBG;
    public final ReadOnlyProperty panelApi$delegate;
    public final SessionInfo sessionInfo;
    public final SilentServiceManager silentServiceManager;
    public final ReadOnlyProperty singleUserInfoServiceLogic$delegate;
    public final ThreadSilentServiceManager threadSilentServiceManager;
    public View uiView;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1ad9;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.silent.SilentBarApi
    public LiveData<C1718680uiV> exposeState() {
        return getUiState();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1718680uiV initialState() {
        return new C1718680uiV(0);
    }

    private final AbsUserInfoServiceLogic getSingleUserInfoServiceLogic() {
        return (AbsUserInfoServiceLogic) this.singleUserInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final PanelApi getPanelApi() {
        return (PanelApi) this.panelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void adjustWallpaper() {
        View view = this.uiView;
        if (view != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.__res_0x7f060eb0));
        }
    }

    private final void checkRootColor() {
        if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
            adjustWallpaper();
        } else {
            resetToNoWallpaper();
        }
    }

    private final void resetToNoWallpaper() {
        Drawable drawable;
        View view = this.uiView;
        if (view != null) {
            Context context = view.getContext();
            if (context != null) {
                drawable = context.getDrawable(this.originRootBG);
            } else {
                drawable = null;
            }
            view.setBackground(drawable);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InputSilentBarUI.class, "panelApi", "getPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/panel/PanelApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InputSilentBarUI.class, "singleUserInfoServiceLogic", "getSingleUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1718680uiV provideInitialState() {
        boolean z;
        boolean z2;
        MutableLiveData<C1711260uWX> mutableLiveData;
        C1711260uWX value;
        MutableLiveData<C1711310uWc> mutableLiveData2;
        C1711310uWc value2;
        ThreadSilentServiceManager threadSilentServiceManager;
        MutableLiveData<C1711260uWX> mutableLiveData3;
        C1711260uWX value3;
        SilentServiceManager silentServiceManager;
        MutableLiveData<C1711310uWc> mutableLiveData4;
        C1711310uWc value4;
        boolean z3 = true;
        if (this.sessionInfo.getChatType() == 3 && (silentServiceManager = this.silentServiceManager) != null && (mutableLiveData4 = silentServiceManager.d) != null && (value4 = mutableLiveData4.getValue()) != null && value4.LIZ) {
            z = true;
        } else {
            z = false;
        }
        if (this.sessionInfo.getChatType() == 10 && (threadSilentServiceManager = this.threadSilentServiceManager) != null && (mutableLiveData3 = threadSilentServiceManager.k) != null && (value3 = mutableLiveData3.getValue()) != null && value3.LIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str = null;
        if (z) {
            SilentServiceManager silentServiceManager2 = this.silentServiceManager;
            if (silentServiceManager2 != null && (mutableLiveData2 = silentServiceManager2.d) != null && (value2 = mutableLiveData2.getValue()) != null) {
                str = value2.LIZIZ;
            }
        } else {
            ThreadSilentServiceManager threadSilentServiceManager2 = this.threadSilentServiceManager;
            if (threadSilentServiceManager2 != null && (mutableLiveData = threadSilentServiceManager2.k) != null && (value = mutableLiveData.getValue()) != null) {
                str = value.LIZIZ;
            }
        }
        if (!z && !z2) {
            z3 = false;
        }
        return new C1718680uiV(z3, str);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        AbsUserInfoServiceLogic singleUserInfoServiceLogic;
        C1AK7<IMUser> c1ak7LJIJ;
        MutableLiveData<C1711260uWX> mutableLiveData;
        MutableLiveData<C1711310uWc> mutableLiveData2;
        super.onAttach();
        if (this.sessionInfo.isGroupChat()) {
            SilentServiceManager silentServiceManager = this.silentServiceManager;
            if (silentServiceManager != null && (mutableLiveData2 = silentServiceManager.d) != null) {
                mutableLiveData2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0I(new ALambdaS918S0100000_34(this, 296)));
                return;
            }
            return;
        }
        if (this.sessionInfo.isThreadChat()) {
            ThreadSilentServiceManager threadSilentServiceManager = this.threadSilentServiceManager;
            if (threadSilentServiceManager == null || (mutableLiveData = threadSilentServiceManager.k) == null) {
                return;
            }
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0I(new ALambdaS918S0100000_34(this, 298)));
            return;
        }
        if (!this.sessionInfo.isSingleChat() || (singleUserInfoServiceLogic = getSingleUserInfoServiceLogic()) == null || (c1ak7LJIJ = singleUserInfoServiceLogic.LJIJ()) == null) {
            return;
        }
        c1ak7LJIJ.LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34((Function1) new ALambdaS918S0100000_34(this, 300), 35));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.uiView = super.onCreateView(parent);
        checkRootColor();
        View view = this.uiView;
        Intrinsics.checkNotNull(view);
        return view;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Drawable background;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.inputSilentLayout = myView;
        DmtTextView dmtTextView = null;
        if (myView instanceof LinearLayout) {
            background = myView.getBackground();
        } else {
            background = null;
        }
        this.inputSilentLayoutBg = background;
        if (C1722330uoO.LIZ(Boolean.valueOf(this.sessionInfo.getFromHalfScreen()), this.sessionInfo.getConversationId())) {
            View view = this.inputSilentLayout;
            if ((view instanceof LinearLayout) && view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.__res_0x7f060004));
            }
        }
        View view2 = this.inputSilentLayout;
        if (view2 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.lyi);
        }
        this.inputSilentTv = dmtTextView;
    }

    public final void switchSilent(boolean z, String str) {
        C1718790uig.LIZ(this, new ALambdaS32S1110000_34(this, z, str, 1));
    }

    public final void setSilentLayoutVisibility(boolean z, String str) {
        if (z) {
            C1718790uig.LIZ(this, new ALambdaS210S1100000_34(this, str, 2));
        } else {
            if (!getViewInstalled()) {
                return;
            }
            C1707880uR5.LIZLLL(getMyView());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InputSilentBarUI(InterfaceC1728110uxi ripsContext, DisplayTiming displayTiming) {
        DisplayTiming displayTiming2 = displayTiming;
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        super(ripsContext, false, true, TaskPriority.Low, TaskPriority.Low, displayTiming2 == null ? DisplayTiming.Lazy : displayTiming2);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.panelApi$delegate = getInjectionAware().LJIIIZ(this, PanelApi.class, null);
        this.silentServiceManager = (SilentServiceManager) getInjectionAware().LIZ(SilentServiceManager.class, null);
        this.threadSilentServiceManager = (ThreadSilentServiceManager) getInjectionAware().LIZ(ThreadSilentServiceManager.class, null);
        this.singleUserInfoServiceLogic$delegate = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.originRootBG = R.color.__res_0x7f060040;
    }
}
