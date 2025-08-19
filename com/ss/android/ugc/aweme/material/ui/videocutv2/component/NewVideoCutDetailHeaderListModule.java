package com.ss.android.ugc.aweme.material.ui.videocutv2.component;

import X.AbstractC2239808jJ;
import X.C0XNL;
import X.C10OL;
import X.C1325190kTq;
import X.C1325200kTr;
import X.C1325270kTy;
import X.C1325320kU3;
import X.C1328340kYv;
import X.C555070Lj4;
import X.C869703Lg;
import X.InterfaceC1334110kiE;
import X.InterfaceC497690JWy;
import X.InterfaceC497820JXl;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detailpage.base.components.header.headerlist.BaseHeaderListModule;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.material.VideoCutDetailUtils;
import com.ss.android.ugc.aweme.material.ui.videocutv2.component.NewVideoCutDetailHeaderListModule;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy;
import com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateCollectEvent;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes22.dex */
public final class NewVideoCutDetailHeaderListModule extends BaseHeaderListModule {
    @Override // com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule
    public final int LJIJJLI() {
        return R.layout.__res_0x7f0d1087;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "NewVideoCutDetailHeaderListModule";
    }

    public NewVideoCutDetailHeaderListModule() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.detailpage.arch.components.module.BaseDetailModule
    public final AbstractC2239808jJ LJIJ() {
        return new NewVideoCutDetailInfoPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final class NewVideoCutDetailInfoPresenter extends AbstractC2239808jJ {
        public BubblePopupWindow a;
        public C1328340kYv b;

        @Override // X.AbstractC2239808jJ, androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        }

        public final C1325270kTy W() {
            return (C1325270kTy) getQContext().vmOfActivity(C1325270kTy.class);
        }

        public final C1325200kTr X() {
            return (C1325200kTr) getQContext().vmOfActivity(C1325200kTr.class);
        }

        public final LinearLayout V() {
            return (LinearLayout) getQuery().find(R.id.rwq).view();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a0() {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("from_group_id", (String) W().f.getValue());
            eventMapBuilderNewBuilder.appendParam("mv_type", "jianying");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_mv_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.material.ui.videocutv2.component.NewVideoCutDetailHeaderListModule", "com.ss.android.ugc.aweme.material.ui.videocutv2.component.NewVideoCutDetailHeaderListModule$NewVideoCutDetailInfoPresenter", "onShowCollectTips", "()V", "0");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.AbstractC2239808jJ
        public final void U() {
            ((SimpleDraweeView) getQuery().find(R.id.rv6).view()).setImageResource(R.drawable.__res_0x7f081732);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(V(), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.material.ui.videocutv2.component.NewVideoCutDetailHeaderListModule$NewVideoCutDetailInfoPresenter$initView$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, NewVideoCutDetailHeaderListModule$NewVideoCutDetailInfoPresenter$initView$2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(NewVideoCutDetailHeaderListModule$NewVideoCutDetailInfoPresenter$initView$2 newVideoCutDetailHeaderListModule$NewVideoCutDetailInfoPresenter$initView$2, View view) {
                    InterfaceC497690JWy accountService;
                    newVideoCutDetailHeaderListModule$NewVideoCutDetailInfoPresenter$initView$2.getClass();
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    String simpleName = null;
                    if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                        DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.__res_0x7f116154).show();
                    } else {
                        NewVideoCutDetailHeaderListModule.NewVideoCutDetailInfoPresenter newVideoCutDetailInfoPresenter = newVideoCutDetailHeaderListModule$NewVideoCutDetailInfoPresenter$initView$2.a;
                        final ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(newVideoCutDetailInfoPresenter, 204);
                        newVideoCutDetailInfoPresenter.getClass();
                        IFoundationAVServiceProxy iFoundationAVServiceProxyCreateIFoundationAVServiceProxybyMonsterPlugin = AVServiceProxyImpl.createIFoundationAVServiceProxybyMonsterPlugin(false);
                        if (iFoundationAVServiceProxyCreateIFoundationAVServiceProxybyMonsterPlugin != null && (accountService = iFoundationAVServiceProxyCreateIFoundationAVServiceProxybyMonsterPlugin.getAccountService()) != null) {
                            if (!accountService.isLogin()) {
                                Context context = newVideoCutDetailInfoPresenter.getQContext().context();
                                if ((context instanceof Activity) && context != null) {
                                    accountService.login(context, "", "", null, new InterfaceC497820JXl() { // from class: X.0GtS
                                        @Override // X.InterfaceC497820JXl
                                        public final void onCancel() {
                                            aLambdaS912S0100000_28.invoke(Boolean.FALSE);
                                        }

                                        @Override // X.InterfaceC497820JXl
                                        public final void onSuccess() {
                                            aLambdaS912S0100000_28.invoke(Boolean.TRUE);
                                        }
                                    });
                                } else {
                                    aLambdaS912S0100000_28.invoke(Boolean.FALSE);
                                }
                            } else {
                                aLambdaS912S0100000_28.invoke(Boolean.TRUE);
                            }
                        } else {
                            aLambdaS912S0100000_28.invoke(Boolean.FALSE);
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(newVideoCutDetailHeaderListModule$NewVideoCutDetailInfoPresenter$initView$2.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat.ui.vid42.com3.NewVideoCutDetailHeaderListModule$NewVideoCutDetailInfoPresenter$initView$2", "com_ss_android_ugc_aweme_material_ui_videocutv2_component_NewVideoCutDetailHeaderListModule$NewVideoCutDetailInfoPresenter$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", W().r);
            eventMapBuilderNewBuilder.appendParam("from_group_id", (String) W().f.getValue());
            eventMapBuilderNewBuilder.appendParam("mv_type", "jianying");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.material.ui.videocutv2.component.NewVideoCutDetailHeaderListModule", "com.ss.android.ugc.aweme.material.ui.videocutv2.component.NewVideoCutDetailHeaderListModule$NewVideoCutDetailInfoPresenter", "initView", "()V", "0");
            ((CheckableImageView) getQuery().find(R.id.rv6).view()).setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0kTv
                @Override // X.InterfaceC1334110kiE
                public final void onAnimationEnd() {
                }

                @Override // X.InterfaceC1334110kiE
                public final void onStateChange(int i) {
                    if (i == 1) {
                        this.LIZ.c0(this.LIZ.X().Yk1());
                    }
                }
            });
        }

        @Override // X.AbstractC2239808jJ
        public final void T() {
            LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
            X().b.observe(lifecycleOwner, new C869703Lg(new ALambdaS885S0100000_1(this, 204)));
            X().d.observe(lifecycleOwner, new C869703Lg(new ALambdaS885S0100000_1(this, 205)));
            X().f.observe(lifecycleOwner, new C869703Lg(new ALambdaS885S0100000_1(this, 206)));
            X().h.observe(lifecycleOwner, new C869703Lg(new ALambdaS885S0100000_1(this, 207)));
            X().j.observe(lifecycleOwner, new C869703Lg(new ALambdaS885S0100000_1(this, 208)));
            X().l.observe(lifecycleOwner, new C869703Lg(new ALambdaS885S0100000_1(this, 209)));
            X().r.observe(lifecycleOwner, new C869703Lg(new ALambdaS886S0100000_2(this, 291)));
            X().p.observe(lifecycleOwner, new C869703Lg(new ALambdaS912S0100000_28(this, 203)));
            X().n.observe(lifecycleOwner, new C869703Lg(new ALambdaS885S0100000_1(this, 210)));
            X().f3175t.observe(lifecycleOwner, new C869703Lg(new ALambdaS912S0100000_28(this, 201)));
            X().v.observe(lifecycleOwner, new C869703Lg(new ALambdaS912S0100000_28(this, 202)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void Z() {
            int i;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("from_group_id", (String) W().f.getValue());
            eventMapBuilderNewBuilder.appendParam("mv_type", "jianying");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_favourite_collection_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.material.ui.videocutv2.component.NewVideoCutDetailHeaderListModule", "com.ss.android.ugc.aweme.material.ui.videocutv2.component.NewVideoCutDetailHeaderListModule$NewVideoCutDetailInfoPresenter", "onClickCollectTips", "()V", "0");
            IExternalService.Companion companion = IExternalService.Companion;
            if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().landingProfileAfterCollecting()) {
                Context context = getQContext().context();
                if (IExternalService.Companion.getOrDefault$default(companion, null, 1, null).abTestService().profileEffectTemplateTab()) {
                    i = 22;
                } else {
                    i = 15;
                }
                C10OL.LIZ(context, i, "mv_anchor_page", "toast");
                return;
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getQContext().context(), "aweme://favorite");
            smartRouteBuildRoute.withParam("enter_from", "mv_anchor_page");
            smartRouteBuildRoute.withParam("enter_method", "toast");
            smartRouteBuildRoute.withParam("tab_name", "template");
            smartRouteBuildRoute.open();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void b0() {
            boolean zYk1 = X().Yk1();
            EventBus eventBus = EventBus.getDefault();
            C1325190kTq c1325190kTq = (C1325190kTq) X().f3175t.getValue();
            if (c1325190kTq != null && c1325190kTq.LJIL() != null) {
                long jLJIIIZ = c1325190kTq.LJIIIZ();
                Video videoLJIL = c1325190kTq.LJIL();
                Intrinsics.checkNotNull(videoLJIL);
                boolean zLJJ = c1325190kTq.LJJ();
                User userLIZ = c1325190kTq.LIZ();
                Music musicLJIIL = c1325190kTq.LJIIL();
                String strLJIJJ = c1325190kTq.LJIJJ();
                String str = "";
                if (strLJIJJ == null) {
                    strLJIJJ = "";
                }
                String strLIZJ = c1325190kTq.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                String strLJIJI = c1325190kTq.LJIJI();
                if (strLJIJI == null) {
                    strLJIJI = "";
                }
                int iLJI = c1325190kTq.LJI();
                long jLJIJJLI = c1325190kTq.LJIJJLI();
                String strLJFF = c1325190kTq.LJFF();
                if (strLJFF == null) {
                    strLJFF = "";
                }
                String strLJIIZILJ = c1325190kTq.LJIIZILJ();
                if (strLJIIZILJ != null) {
                    str = strLJIIZILJ;
                }
                eventBus.post(new TemplateCollectEvent(zYk1, new NewMvItem(13, jLJIIIZ, videoLJIL, zLJJ, null, new CutsameDataItem(userLIZ, musicLJIIL, strLJIJJ, strLIZJ, strLJIJI, iLJI, jLJIJJLI, strLJFF, str, c1325190kTq.LJIIJ(), c1325190kTq.LJIIJJI(), null, null, "not_set", "not_set", -1, null, null, null), new ArrayList(), "", false, null, null, null)));
            }
        }

        public final void c0(boolean z) {
            int i;
            int i2;
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) getQuery().find(R.id.rv6).view();
            if (z) {
                i = R.drawable.__res_0x7f084238;
            } else {
                i = R.drawable.__res_0x7f081732;
            }
            simpleDraweeView.setImageResource(i);
            TextView textView = (TextView) getQuery().find(R.id.rv7).view();
            if (z) {
                i2 = R.string.__res_0x7f110303;
            } else {
                i2 = R.string.__res_0x7f1102f9;
            }
            textView.setText(C555070Lj4.LIZIZ(i2));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void Y(User user) {
            int i;
            long jLongValue;
            String uid;
            User userLIZ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "lv_page");
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_profile");
            eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
            eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.material.ui.videocutv2.component.NewVideoCutDetailHeaderListModule", "com.ss.android.ugc.aweme.material.ui.videocutv2.component.NewVideoCutDetailHeaderListModule$NewVideoCutDetailInfoPresenter", "goToProfilePage", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
            Lazy lazy = VideoCutDetailUtils.LIZIZ;
            boolean zAreEqual = Intrinsics.areEqual(X().n.getValue(), Boolean.TRUE);
            C1325190kTq c1325190kTq = (C1325190kTq) W().b.getValue();
            if (c1325190kTq != null && c1325190kTq.LJIIJ() == 1) {
                i = 1;
            } else {
                i = 0;
            }
            int i2 = i ^ 1;
            Long l = (Long) W().d.getValue();
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            C1325190kTq c1325190kTq2 = (C1325190kTq) W().b.getValue();
            String str = "";
            if (c1325190kTq2 == null || (userLIZ = c1325190kTq2.LIZ()) == null || (uid = userLIZ.getUid()) == null) {
                uid = "";
            }
            String str2 = (String) W().f.getValue();
            if (str2 == null) {
                str2 = "";
            }
            VideoCutDetailUtils.LJIIJ("user_info", zAreEqual ? 1 : 0, i2, jLongValue, uid, str2, "", C1325320kU3.LIZLLL(getQContext().activity()), null);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getQContext().context(), "aweme://user/profile/");
            smartRouteBuildRoute.withParam("id", user.getUid());
            String secUid = user.getSecUid();
            if (secUid != null) {
                str = secUid;
            }
            smartRouteBuildRoute.withParam("sec_user_id", str);
            smartRouteBuildRoute.withParam("enter_from", "lv_page");
            Boolean isMixUser = user.getIsMixUser();
            Intrinsics.checkNotNullExpressionValue(isMixUser, "getIsMixUser(...)");
            smartRouteBuildRoute.withParam("is_mix_user", isMixUser.booleanValue());
            smartRouteBuildRoute.open();
        }
    }
}
