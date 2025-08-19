package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creategroup;

import X.C1708080uRP;
import X.C1862220yS1;
import X.C1863840yUd;
import X.C1863850yUe;
import X.C196400iV;
import X.C515000K1n;
import X.InterfaceC1728110uxi;
import X.InterfaceC1863330yTo;
import X.RunnableC1008710cFO;
import Y.AObjectS173S0100000_36;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class CreateGroupImageUI extends BasicTitleBarUI<CreateGroupLogic, C1708080uRP> implements CreateGroupApi {
    public final int displayPosition;
    public boolean hasObserveRecord;
    public AppCompatImageView mEntranceCreateGroupChat;
    public static final C1863850yUe Companion = new Object() { // from class: X.0yUe
    };
    public static final int POSITION_LEFT = 1;
    public static final int POSITION_CENTER_RIGHT = 3;
    public static final int POSITION_RIGHT = 2;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1851;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final int getDisplayPosition() {
        return this.displayPosition;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        this.hasObserveRecord = false;
        EventBusWrapper.unregister(this);
    }

    private final void observeVideoRecordState() {
        FragmentActivity fragmentActivity;
        LiveData<Boolean> liveDataVideoRecordFragmentState;
        if (this.hasObserveRecord) {
            return;
        }
        AppCompatImageView appCompatImageView = this.mEntranceCreateGroupChat;
        Context context = null;
        if (appCompatImageView != null) {
            context = appCompatImageView.getContext();
        }
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (liveDataVideoRecordFragmentState = PlatformAbility.LIZIZ.getAwemeMain().videoRecordFragmentState()) != null) {
            this.hasObserveRecord = true;
            liveDataVideoRecordFragmentState.observe(fragmentActivity, new C515000K1n(new ALambdaS509S0200000_36(fragmentActivity, this, 56)));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoRecordFragmentStart(C1862220yS1 c1862220yS1) {
        observeVideoRecordState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.BasicTitleBarUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.mtz);
        T t2 = 0;
        if (appCompatImageView != null) {
            if (IMMessageTabBigFontOpt.LIZ()) {
                appCompatImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                ZoomUtils.LIZ(32.0f, 32.0f, appCompatImageView);
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            List<Integer> list = ZoomUtils.LIZ;
            if (!C196400iV.LIZ) {
                zLIZ = false;
            } else {
                zLIZ = PlatformAbility.LIZIZ.getFont().LJI().LIZ();
            }
            if (zLIZ) {
                float f = 44;
                myView.setMinimumHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                TimonTransmit.android_view_View_post(myView, new RunnableC1008710cFO(appCompatImageView, myView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }
            ?? r1 = Unit.INSTANCE;
            callResult.value = r1;
            callScope.setHasMatched(true);
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = r1;
            }
            callScope.getCallResult();
        } else {
            appCompatImageView = null;
        }
        this.mEntranceCreateGroupChat = appCompatImageView;
        if (appCompatImageView != null) {
            appCompatImageView.setVisibility(0);
        }
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            CallResult callResult2 = callScope2.getCallResult();
            AppCompatImageView appCompatImageView2 = this.mEntranceCreateGroupChat;
            if (appCompatImageView2 != null) {
                appCompatImageView2.setImageResource(R.drawable.im_ic_navbar_plus);
                t2 = Unit.INSTANCE;
            }
            callResult2.value = t2;
        }
        callScope2.getCallResult();
        AppCompatImageView appCompatImageView3 = this.mEntranceCreateGroupChat;
        if (appCompatImageView3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(appCompatImageView3, new View.OnTouchListener() { // from class: X.07ij
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    Integer numValueOf;
                    if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
                        if (numValueOf.intValue() == 0) {
                            if (view != null) {
                                view.setAlpha(0.75f);
                                return false;
                            }
                            return false;
                        }
                        if ((numValueOf.intValue() != 1 && numValueOf.intValue() != 3) || view == null) {
                            return false;
                        }
                        view.setAlpha(1.0f);
                        return false;
                    }
                    return false;
                }
            });
        }
        AppCompatImageView appCompatImageView4 = this.mEntranceCreateGroupChat;
        if (appCompatImageView4 != null) {
            ViewExtensionKt.LIZJ(appCompatImageView4, new ALambdaS920S0100000_36(this, 317));
        }
        InterfaceC1863330yTo messagesViewModel = getMessagesViewModel();
        if (messagesViewModel != null) {
            messagesViewModel.Mk1(new AObjectS173S0100000_36(this, 51));
        }
        EventBusWrapper.register(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateGroupImageUI(InterfaceC1728110uxi ripsContext, int i) {
        super(ripsContext, DisplayTiming.WithFirstFrame);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.displayPosition = i;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.creategroup.CreateGroupApi
    public void createGroupClick(View view, String str) {
        C1863840yUd.LIZ(CreateGroupLogic.Companion, (Context) getInjectionAware().get(Context.class, null), "left_corner", null, 12);
    }
}
