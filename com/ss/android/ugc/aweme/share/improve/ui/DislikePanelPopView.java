package com.ss.android.ugc.aweme.share.improve.ui;

import X.AnonymousClass0124;
import X.C039S;
import X.C090100Fk;
import X.C1220130hkO;
import X.C14HE;
import X.C16EP;
import X.C2002107m4;
import X.C920003bv;
import X.InterfaceC2137908Ja;
import X.InterfaceC2285111EPq;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.PopupWindow;
import androidx.core.app.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.dislike.api.DislikeApiImpl;
import com.ss.android.ugc.aweme.dislike.filter.RecommendFeedFilterHelper;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.share.improve.ui.DislikePanelPopView;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes40.dex */
public final class DislikePanelPopView {
    public boolean LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public String LIZLLL;

    public DislikePanelPopView() {
        String str = C090100Fk.LIZ;
        this.LIZIZ = C090100Fk.LIZ;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS342S0000000_44.get$arr$(883));
        this.LIZLLL = "click";
    }

    public final void LIZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("close_method", this.LIZLLL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_bar_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.ui.DislikePanelPopView", "com.ss.android.ugc.aweme.share.improve.ui.DislikePanelPopView", "mobDislikeBarClose", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void LIZIZ(final Context context, final Aweme aweme, int i, final String eventType, final String enterMethod) {
        PopupWindow popupWindow;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Activity activityLIZ = C1220130hkO.LIZ(context);
        Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Activity activityLIZ2 = C1220130hkO.LIZ(context);
        Intrinsics.checkNotNull(activityLIZ2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C2002107m4.Yk1((FragmentActivity) activityLIZ, (ComponentActivity) activityLIZ2, new InterfaceC2137908Ja() { // from class: X.086d
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC2137908Ja
            public final void Uj(Aweme aweme2) {
                objectRef.element = aweme2;
            }
        });
        this.LIZLLL = "click";
        if (i != 0) {
            if (i == 2) {
                EventBusWrapper.post(new C039S(aweme, eventType));
            }
        } else {
            EventBusWrapper.post(new DeleteAwemeEvent(aweme, eventType, enterMethod));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_method", enterMethod);
        SchoolService schoolService = SchoolService.INSTANCE;
        if (schoolService.LJIILL()) {
            if (schoolService.LJIILJJIL(aweme)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("new_school", str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(C16EP.LIZ(eventType));
        linkedHashMap.put("channel_id", StringBuilderCache.release(sb));
        Activity activity = null;
        DislikeApiImpl.LIZ(aweme, eventType, enterMethod, null, "long_press", 2, null);
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn() && AccountProxyService.userService().isLogin()) {
            Activity activityLIZ3 = C1220130hkO.LIZ(context);
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            Intrinsics.checkNotNull(activityLIZ3);
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activityLIZ3, new NoticeBiz() { // from class: X.19Dd
            });
            if (context instanceof Activity) {
                activity = (Activity) context;
            }
            if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                builder.setAnchorView(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                int yOffset = builder.getYOffset();
                int i2 = C14HE.LJIIL;
                C920003bv.LIZ.getClass();
                builder.setYOffset(yOffset + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIIZ(activityLIZ3), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            builder.setLeftTitle(this.LIZIZ);
            builder.setLeftIcon(ContextCompat.getDrawable(context, R.drawable.__res_0x7f082b93));
            String str2 = AnonymousClass0124.LIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "<get-value>(...)");
            if (str2.length() > 0) {
                builder.setRightTextAttrs(new ALambdaS888S0100000_4(context, 684));
            }
            builder.setRightIconAttrs(new ALambdaS888S0100000_4(context, 685));
            builder.setCallback(new InterfaceC2285111EPq() { // from class: X.19P3
                @Override // X.InterfaceC2285111EPq
                public final void LIZLLL(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZJ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    if (!this.LIZ.LIZ) {
                        CommonFeedServiceImpl.LJJJ().LJJIJIL();
                        RecommendFeedFilterHelper.LIZ.LJ(aweme);
                    }
                    this.LIZ.LIZ(eventType, enterMethod);
                }
            });
            builder.setOutsideTouchable(true);
            final DuxPopupNotice duxPopupNoticeBuild = builder.build();
            Object objOriginImpl = duxPopupNoticeBuild.originImpl();
            if ((objOriginImpl instanceof PopupWindow) && (popupWindow = (PopupWindow) objOriginImpl) != null) {
                popupWindow.setTouchInterceptor(new View.OnTouchListener() { // from class: X.19P4
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        if (motionEvent.getAction() == 4) {
                            DislikePanelPopView dislikePanelPopView = this.a;
                            dislikePanelPopView.getClass();
                            dislikePanelPopView.LIZLLL = "auto";
                            this.a.LIZ(eventType, enterMethod);
                            view.performClick();
                        }
                        return false;
                    }
                });
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxPopupNoticeBuild.originView(), new View.OnClickListener() { // from class: X.05FS
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C05FS.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C05FS c05fs, View view) {
                    c05fs.a.LIZ = true;
                    C840490WrM.LIZ(context, aweme, eventType, enterMethod, objectRef.element, 32);
                    DuxPopupNotice popupNoticeDelegate = duxPopupNoticeBuild.builder().getPopupNoticeDelegate();
                    String simpleName = null;
                    if (popupNoticeDelegate != null) {
                        popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                    eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.ui.DislikePanelPopView", "com.ss.android.ugc.aweme.share.improve.ui.DislikePanelPopView$showGuide$3$2", "com_ss_android_ugc_aweme_share_improve_ui_DislikePanelPopView$showGuide$3$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(c05fs.toString());
                            sb2.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.imp.ui.DislikePanelPopView$showGuide$3$2", "com_ss_android_ugc_aweme_share_improve_ui_DislikePanelPopView$showGuide$3$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            duxPopupNoticeBuild.show();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
            eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.ui.DislikePanelPopView", "com.ss.android.ugc.aweme.share.improve.ui.DislikePanelPopView", "showGuide", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;I)V", "0");
            return;
        }
        DuxToast.showText(context, "反馈成功");
        CommonFeedServiceImpl.LJJJ().LJJIJIL();
        RecommendFeedFilterHelper.LIZ.LJ(aweme);
    }
}
