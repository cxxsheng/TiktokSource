package com.ss.android.ugc.aweme.notification.general.view.rips;

import X.C1350505Ae;
import X.C1475005jF;
import X.C15AA;
import X.C15AD;
import X.C15AJ;
import X.C205154159h;
import X.InterfaceC1728110uxi;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.notification.disturb.NoticeSettingActivity;
import com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTitleUI;
import com.ss.android.ugc.aweme.notification.general.view.rips.logic.GeneralNoticeTitleUILogic;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeConfigStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeSubscribeStruct;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes37.dex */
public final class GeneralNoticeTitleUI extends NestedRipsUI<GeneralNoticeTitleUILogic, C15AA> {
    public C15AD generalNoticeParams;
    public View iconView;
    public DmtTextView mCenterTitleBar;
    public ImageView mFoldSettingIv;
    public ImageView mIvBack;
    public ConstraintLayout mLayoutTitle;
    public DmtTextView mLeftTv;
    public DmtTextView mRightTitleBar;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d212b;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    @Deprecated(message = "rips3可以不用覆写这个函数，只要相应的State有默认参数即可", replaceWith = @ReplaceWith(expression = "provideInitialState", imports = {}))
    public C15AA initialState() {
        return new C15AA(this.generalNoticeParams.LJFF, Boolean.FALSE, 496);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C15AA provideInitialState() {
        return new C15AA(this.generalNoticeParams.LJFF, Boolean.FALSE, 496);
    }

    public final void exeBackEvent() {
        Context context = getMyView().getContext();
        if ((context instanceof Activity) && context != null) {
            ((Activity) context).finish();
        }
    }

    private final void refreshTitleSettingCommon() {
        String string;
        CharSequence text;
        if (C205154159h.LIZ(this.generalNoticeParams.LIZIZ)) {
            DmtTextView dmtTextView = this.mRightTitleBar;
            if (dmtTextView != null) {
                dmtTextView.setText(R.string.__res_0x7f110ba4);
            }
        } else {
            DmtTextView dmtTextView2 = this.mRightTitleBar;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(R.string.__res_0x7f110ba2);
            }
        }
        DmtTextView dmtTextView3 = this.mRightTitleBar;
        if (dmtTextView3 != null) {
            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMyView().getContext(), R.color.TextPrimary));
        }
        DmtTextView dmtTextView4 = this.mRightTitleBar;
        if (dmtTextView4 != null && (text = dmtTextView4.getText()) != null) {
            string = text.toString();
        } else {
            string = null;
        }
        C1350505Ae.LIZIZ(dmtTextView4, string);
    }

    private final void observeUIState() {
        RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTitleUI.observeUIState.1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C15AA) obj).c;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C15AA) obj).c = (String) obj2;
            }
        }).observe(getLifecycleOwner(), new C1475005jF(new ALambdaS912S0100000_28(this, 297)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTitleUI.observeUIState.3
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C15AA) obj).f;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C15AA) obj).f = (Boolean) obj2;
            }
        }).observe(getLifecycleOwner(), new C1475005jF(new ALambdaS886S0100000_2(this, 310)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTitleUI.observeUIState.5
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C15AA) obj).e;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C15AA) obj).e = (Boolean) obj2;
            }
        }).observe(getLifecycleOwner(), new C1475005jF(new ALambdaS925S0100000_41(this, 75)));
        if (this.generalNoticeParams.LIZLLL) {
            DmtTextView dmtTextView = this.mLeftTv;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
        } else {
            RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTitleUI.observeUIState.7
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Integer.valueOf(((C15AA) obj).h);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((C15AA) obj).h = ((Number) obj2).intValue();
                }
            }).observe(getLifecycleOwner(), new C1475005jF(new ALambdaS912S0100000_28(this, 298)));
        }
        RipsLiveDataDslKt.LIZIZ(getUiState(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.notification.general.view.rips.GeneralNoticeTitleUI.observeUIState.9
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C15AA) obj).g);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C15AA) obj).g = ((Boolean) obj2).booleanValue();
            }
        }).observe(getLifecycleOwner(), new C1475005jF(new ALambdaS886S0100000_2(this, 309)));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView(myView);
        observeUIState();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GeneralNoticeTitleUI(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        DisplayTiming displayTiming = DisplayTiming.WithFirstFrame;
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.High, displayTiming);
        this.generalNoticeParams = (C15AD) getInjectionAware().get(C15AD.class, null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object obj = getInjectionAware().get(Context.class, null);
        if (!(obj instanceof FragmentActivity)) {
            obj = null;
        }
        Context context = (Context) obj;
        if (context != null) {
            boolean z = C15AJ.LIZ;
            View viewLIZ = C15AJ.LIZ((Activity) context, layoutResource(), new ALambdaS566S0200000_41(parent, this, 77));
            if (viewLIZ != null) {
                return viewLIZ;
            }
        }
        return super.onCreateView(parent);
    }

    public final void refreshTitle(final boolean z) {
        int i;
        if (C205154159h.LIZ(this.generalNoticeParams.LIZIZ)) {
            return;
        }
        View view = this.iconView;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        DmtTextView dmtTextView = this.mRightTitleBar;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new View.OnClickListener() { // from class: X.15AB
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, C15AB.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(C15AB c15ab, View view2) {
                    boolean z2;
                    boolean zBooleanValue;
                    ArrayList arrayList;
                    List<NoticeConfigStruct> list;
                    String str;
                    SparseArray<NoticeSubscribeStruct> sparseArray;
                    Boolean bool;
                    c15ab.getClass();
                    Context context = c15ab.a.getMyView().getContext();
                    GeneralNoticeTitleUI generalNoticeTitleUI = c15ab.a;
                    C15AD c15ad = generalNoticeTitleUI.generalNoticeParams;
                    String strRelease = c15ad.LJIIJ;
                    int i2 = c15ad.LIZ;
                    C15AA c15aa = (C15AA) generalNoticeTitleUI.getUiState().getValue();
                    if (c15aa != null) {
                        z2 = c15aa.i;
                    } else {
                        z2 = false;
                    }
                    GeneralNoticeTitleUI generalNoticeTitleUI2 = c15ab.a;
                    boolean z3 = generalNoticeTitleUI2.generalNoticeParams.LJIIIIZZ;
                    C15AA c15aa2 = (C15AA) generalNoticeTitleUI2.getUiState().getValue();
                    if (c15aa2 != null && (bool = c15aa2.d) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z);
                    C15AA c15aa3 = (C15AA) c15ab.a.getUiState().getValue();
                    String simpleName = null;
                    if (c15aa3 != null && (sparseArray = c15aa3.a) != null) {
                        GeneralNoticeTitleUI generalNoticeTitleUI3 = c15ab.a;
                        arrayList = new ArrayList(sparseArray.size());
                        int size = sparseArray.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            NoticeSubscribeStruct noticeSubscribeStructValueAt = sparseArray.valueAt(i3);
                            noticeSubscribeStructValueAt.d = Integer.valueOf(generalNoticeTitleUI3.generalNoticeParams.LIZ);
                            arrayList.add(noticeSubscribeStructValueAt);
                        }
                    } else {
                        arrayList = null;
                    }
                    C15AA c15aa4 = (C15AA) c15ab.a.getUiState().getValue();
                    if (c15aa4 != null) {
                        list = c15aa4.b;
                    } else {
                        list = null;
                    }
                    C15AA c15aa5 = (C15AA) c15ab.a.getUiState().getValue();
                    if (c15aa5 != null) {
                        str = c15aa5.c;
                    } else {
                        str = null;
                    }
                    if (context != null && arrayList != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("start:");
                        sb.append(arrayList);
                        CrashlyticsWrapper.log("NoticeDisturbActivity", StringBuilderCache.release(sb));
                        Intent intent = new Intent();
                        intent.setClass(context, NoticeSettingActivity.class);
                        if (strRelease == null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("general_notice_");
                            sb2.append(i2);
                            strRelease = StringBuilderCache.release(sb2);
                        }
                        intent.putExtra("session_id", strRelease);
                        intent.putExtra("group", i2);
                        intent.putExtra("folded", z2);
                        intent.putExtra("can_set_dnd", z3);
                        intent.putExtra("pinned", zBooleanValue);
                        if (boolValueOf != null) {
                            intent.putExtra("do_not_disturb", boolValueOf.booleanValue());
                        }
                        intent.putParcelableArrayListExtra("subscribe_struct_list", new ArrayList<>(arrayList));
                        if (list != null) {
                            intent.putParcelableArrayListExtra("option_struct_list", new ArrayList<>(list));
                        }
                        if (str != null) {
                            intent.putExtra("account_type", str);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(System.currentTimeMillis());
                            sb3.append(",2,");
                            sb3.append(c15ab.toString());
                            sb3.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb3.append(simpleName);
                            sb3.append(',');
                            sb3.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb3.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.gen.v.ri.GeneralNoticeTitleUI$refreshTitle$1", "com_ss_android_ugc_aweme_notification_general_view_rips_GeneralNoticeTitleUI$refreshTitle$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [T, kotlin.Unit] */
    private final void initView(View view) {
        DmtTextView dmtTextView;
        this.mLayoutTitle = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mb8);
        this.mCenterTitleBar = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title_bar);
        this.mRightTitleBar = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.text_right);
        this.mIvBack = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        this.mLeftTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.opv);
        this.mFoldSettingIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m2z);
        this.iconView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.iv_disturb);
        if (C205154159h.LIZ(this.generalNoticeParams.LIZIZ)) {
            DmtTextView dmtTextView2 = this.mRightTitleBar;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(8);
            }
        } else if (this.generalNoticeParams.LJIILIIL && (dmtTextView = this.mRightTitleBar) != null) {
            dmtTextView.setVisibility(8);
        }
        ImageView imageView = this.mIvBack;
        Intrinsics.checkNotNull(imageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3274));
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        if (imageView2 != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        } else {
            imageView2 = null;
        }
        this.mIvBack = imageView2;
        refreshTitle(this.generalNoticeParams.LJIIIZ);
        refreshTitleSettingCommon();
    }
}
