package com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush;

import X.C05CB;
import X.C15AT;
import X.C2289008rF;
import X.C979103lS;
import X.InterfaceC1728110uxi;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS178S0100000_41;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes37.dex */
public final class NoticePushGuideUI extends RipsUI<NoticePushGuideLogic, C15AT> {
    public final Context context;
    public ImageView mCloseImage;
    public RemoteImageView mIconImage;
    public View mNoticeBg;
    public View mTitleContainer;
    public TextView mTitleText;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1bfa;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    @Deprecated(message = "rips3可以不用覆写这个函数，只要相应的State有默认参数即可", replaceWith = @ReplaceWith(expression = "provideInitialState", imports = {}))
    public C15AT initialState() throws Resources.NotFoundException {
        String string = this.context.getResources().getString(R.string.__res_0x7f1148af);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new C15AT(string, false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        C979103lS.LIZ(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush.NoticePushGuideUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C15AT) obj).a);
            }
        }), getLifecycleOwner(), new AObjectS178S0100000_41(this, 1));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C15AT provideInitialState() throws Resources.NotFoundException {
        String string = this.context.getResources().getString(R.string.__res_0x7f1148af);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new C15AT(string, false);
    }

    private final void initViewAttr() {
        TextView textView = this.mTitleText;
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.context.getResources(), R.color.TextPrimary));
        }
        View view = this.mNoticeBg;
        if (view != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.context.getResources(), R.color.reverse_bgContainer));
        }
    }

    private final void initViewEvent() {
        ImageView imageView = this.mCloseImage;
        if (imageView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView, new C05CB(0.5f, 150L));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS42S0100000_4(this, 367));
        }
        View view = this.mTitleContainer;
        if (view != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new C05CB(0.5f, 150L));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 368));
        }
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush.NoticePushGuideUI.observeUIState.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C15AT) obj).a);
            }
        }).observe(getLifecycleOwner(), new C2289008rF(new ALambdaS925S0100000_41(this, 49)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush.NoticePushGuideUI.observeUIState.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C15AT) obj).b;
            }
        }).observe(getLifecycleOwner(), new C2289008rF(new ALambdaS925S0100000_41(this, 50)));
    }

    private final void initViewRefs() {
        this.mIconImage = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.iv_icon);
        this.mCloseImage = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.iv_close);
        this.mTitleText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.tv_title);
        this.mTitleContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.vx1);
        this.mNoticeBg = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMyView(), R.id.sbs);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initViewRefs();
        initViewAttr();
        initViewEvent();
        observeUIState();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticePushGuideUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.context = (Context) getInjectionAware().get(Context.class, null);
    }
}
