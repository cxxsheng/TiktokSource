package com.ss.android.ugc.aweme.school.detail.holders;

import X.AbstractC1054300dQv;
import X.AbstractC1055390dSg;
import X.AbstractC858890Xfw;
import X.C0XKJ;
import X.C1053950dQM;
import X.C1068620do1;
import X.C1078350e3i;
import X.C1078400e3n;
import X.C1093670eSQ;
import X.C858850Xfs;
import X.C871240Xzr;
import X.InterfaceC1052840dOZ;
import X.InterfaceC850150XGo;
import Y.ACListenerS42S0100000_4;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.SimpleShopSeedingModel;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.school.detail.data.model.SchoolDetailFlowParam;
import com.ss.android.ugc.aweme.school.detail.fullfeed.SchoolFlowFeedDataExt;
import com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder;
import com.ss.android.ugc.aweme.school.detail.ui.card.SchoolFlowCardBottomView;
import com.ss.android.ugc.aweme.school.detail.ui.card.SchoolFlowCardDescView;
import com.ss.android.ugc.aweme.school.detail.ui.card.SchoolFlowCardHeaderView;
import com.ss.android.ugc.aweme.school.detail.ui.card.SchoolFlowCardPoiView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class SchoolDetailFlowCommonHolder extends EzViewHolder<C858850Xfs> implements InterfaceC1052840dOZ {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f11980t = 0;
    public final int a;
    public Aweme b;
    public C0XKJ c;
    public C1078400e3n d;
    public Fragment e;
    public FrameLayout g;
    public ICommentInputManager p;
    public View r;
    public C1068620do1 s;
    public String f = "";
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 809));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 686));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 685));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 690));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 688));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11981m = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 687));
    public final Rect n = new Rect();
    public final int[] o = new int[2];
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 646));

    public void LIZLLL() {
    }

    @Override // X.InterfaceC1052840dOZ
    public final void h() {
    }

    public View j2() {
        return null;
    }

    public Boolean l2() {
        return null;
    }

    public DetailFeedRouter m2(DetailFeedRouter router) {
        Intrinsics.checkNotNullParameter(router, "router");
        return router;
    }

    public void q2() {
    }

    @Override // X.InterfaceC1052840dOZ
    public final void seek(float f) {
    }

    public void stopPlay() {
    }

    @Override // X.InterfaceC1052840dOZ
    public final boolean LLIL() {
        return Intrinsics.areEqual(l2(), Boolean.TRUE);
    }

    public final AbstractC858890Xfw k2() {
        return (AbstractC858890Xfw) this.q.getValue();
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onDestroy() {
        ICommentInputManager iCommentInputManager = this.p;
        if (iCommentInputManager != null) {
            iCommentInputManager.destroy();
        }
        super.onDestroy();
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public void onCreate() {
        Fragment fragment;
        super.onCreate();
        LifecycleOwner parent = getParent();
        if (parent instanceof Fragment) {
            fragment = (Fragment) parent;
        } else {
            fragment = null;
        }
        this.e = fragment;
        if (fragment != null) {
            this.c = (C0XKJ) ViewModelProviders.of(fragment).get(C0XKJ.class);
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                this.d = (C1078400e3n) ViewModelProviders.of(activity).get(C1078400e3n.class);
            }
        }
        Fragment fragment2 = this.e;
        if (fragment2 != null) {
            AbstractC1055390dSg abstractC1055390dSg = new AbstractC1055390dSg() { // from class: X.0e3f
                @Override // X.AbstractC1055390dSg
                public final String LJ() {
                    return "school_detail";
                }

                @Override // X.AbstractC1055390dSg
                public final InterfaceC1052840dOZ LIZ() {
                    return this.LIZ;
                }

                @Override // X.AbstractC1055390dSg
                public final Aweme LIZIZ() {
                    return this.LIZ.b;
                }

                @Override // X.AbstractC1055390dSg
                public final Integer LIZJ() {
                    return 2;
                }
            };
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            hashCode();
            CommentInputManager commentInputManagerLLJLLIL = commentServiceLLLL.LLJLLIL(fragment2, abstractC1055390dSg, CommentPublishScene.SCHOOL_STORY, null);
            this.p = commentInputManagerLLJLLIL;
            if (commentInputManagerLLJLLIL != null) {
                commentInputManagerLLJLLIL.LJIILJJIL();
                commentInputManagerLLJLLIL.LIZJ(new AbstractC1054300dQv() { // from class: X.0e3g
                    @Override // X.AbstractC1054300dQv
                    public final void LJFF(CommentResponse commentResponse) {
                        Object value = this.LIZ.j.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        ((SchoolFlowCardBottomView) value).LIZIZ();
                    }
                });
                commentInputManagerLLJLLIL.build();
            }
            this.s = new C1068620do1(getContext(), fragment2, this);
        }
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public void onViewAttachedToWindow() {
        super.onViewAttachedToWindow();
        if (!Intrinsics.areEqual(this.f, "")) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("school_detail_content_show", h2(null).builder(), "com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder", "com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder", "sendShowMobEvent", "()V", "0");
        }
        C1068620do1 c1068620do1 = this.s;
        if (c1068620do1 != null) {
            C1093670eSQ c1093670eSQ = new C1093670eSQ(c1068620do1.j, 0, c1068620do1.l);
            c1068620do1.e = c1093670eSQ;
            c1093670eSQ.LIZIZ(c1068620do1.b.getActivity(), c1068620do1.b);
        }
    }

    @Override // X.InterfaceC1052840dOZ
    public final boolean LLILLIZIL(C1053950dQM c1053950dQM) {
        q2();
        return true;
    }

    @Override // X.InterfaceC1052840dOZ
    public final boolean B(C1053950dQM c1053950dQM) {
        if (Intrinsics.areEqual(l2(), Boolean.TRUE)) {
            stopPlay();
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public void onViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onViewCreated(itemView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(itemView, new View.OnLongClickListener() { // from class: X.0Xzs
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC871250Xzs.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC871250Xzs viewOnLongClickListenerC871250Xzs, View view) {
                Fragment fragment;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC871250Xzs.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.de.hol1.SchoolDetailFlowCommonHolder$onViewCreated$1", "com_ss_android_ugc_aweme_school_detail_holders_SchoolDetailFlowCommonHolder$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                viewOnLongClickListenerC871250Xzs.getClass();
                if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                    if (ComplianceServiceProvider.businessService().isGuestMode()) {
                        ComplianceServiceProvider.businessService().showExitGuestModeDialog(viewOnLongClickListenerC871250Xzs.a.getContext());
                    } else {
                        SchoolDetailFlowCommonHolder schoolDetailFlowCommonHolder = viewOnLongClickListenerC871250Xzs.a;
                        Aweme aweme = schoolDetailFlowCommonHolder.b;
                        if (aweme != null && (fragment = schoolDetailFlowCommonHolder.e) != null) {
                            C1090860eNt c1090860eNt = new C1090860eNt(schoolDetailFlowCommonHolder.getContext(), aweme, fragment, "school_detail");
                            Bundle bundle = c1090860eNt.LJII;
                            if (bundle != null) {
                                bundle.putString("action_page", "search_result_all_cover");
                            }
                            ShareProxyService.shareService().showSocialActionsPanel(c1090860eNt);
                        }
                    }
                }
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        ViewExtensionFunctionsKt.onDebounceClick(500L, itemView, new ALambdaS908S0100000_24(this, 600));
    }

    public SchoolDetailFlowCommonHolder(int i) {
        this.a = i;
    }

    public EventMapBuilder h2(Integer num) {
        String uid;
        String aid;
        User author;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.b;
        String str = "";
        if (aweme == null || (author = aweme.getAuthor()) == null || (uid = author.getUid()) == null) {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        Aweme aweme2 = this.b;
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            str = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        eventMapBuilderNewBuilder.appendParam("content_type", this.f);
        if (num != null) {
            eventMapBuilderNewBuilder.appendParam("pic_click_position", num.intValue());
        }
        i2(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    public final void i2(EventMapBuilder eventMapBuilder) {
        String schoolId;
        String schoolId2;
        String str;
        SchoolDetailFlowParam schoolDetailFlowParam;
        SchoolDetailFlowParam schoolDetailFlowParam2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        User curUser = AccountProxyService.userService().getCurUser();
        C1078400e3n c1078400e3n = this.d;
        String schoolName = null;
        if (c1078400e3n != null && (schoolDetailFlowParam2 = c1078400e3n.b) != null) {
            schoolId = schoolDetailFlowParam2.getSchoolId();
        } else {
            schoolId = null;
        }
        eventMapBuilder.appendParam("school_detail_id", schoolId);
        C1078400e3n c1078400e3n2 = this.d;
        if (c1078400e3n2 != null && (schoolDetailFlowParam = c1078400e3n2.b) != null) {
            schoolName = schoolDetailFlowParam.getSchoolName();
        }
        eventMapBuilder.appendParam("school_detail_name", schoolName);
        String str2 = "";
        if (curUser == null || (schoolId2 = curUser.getSchoolId()) == null) {
            schoolId2 = "";
        }
        eventMapBuilder.appendParam("user_school_id", schoolId2);
        if (curUser != null && (str = curUser.schoolName) != null) {
            str2 = str;
        }
        eventMapBuilder.appendParam("user_school_name", str2);
    }

    public final void p2(int i) {
        InterfaceC850150XGo<Long, C858850Xfs> paging;
        String aid;
        SchoolDetailFlowParam schoolDetailFlowParam;
        String eventType;
        SchoolDetailFlowParam schoolDetailFlowParam2;
        Integer numValueOf;
        String str = "";
        String schoolId = null;
        if (!Intrinsics.areEqual(this.f, "")) {
            if (Intrinsics.areEqual(this.f, "pic")) {
                numValueOf = Integer.valueOf(i + 1);
            } else {
                numValueOf = null;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("school_detail_content_click", h2(numValueOf).builder(), "com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder", "com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder", "sendClickMobEvent", "(I)V", "0");
        }
        C1078350e3i.LIZIZ(getContext(), "enter_inside_player", "from_inside_player");
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(getContext());
        C0XKJ c0xkj = this.c;
        if (c0xkj != null) {
            paging = c0xkj.getPaging();
        } else {
            paging = null;
        }
        detailFeedRouterBuildRoute.dataExtension(SchoolFlowFeedDataExt.class, paging);
        m2(detailFeedRouterBuildRoute);
        Bundle bundle = new Bundle();
        Aweme aweme = this.b;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        bundle.putString("id", aid);
        bundle.putString("refer", "school_detail_player");
        bundle.putString("video_from", "school_detail_player");
        C1078400e3n c1078400e3n = this.d;
        if (c1078400e3n != null && (schoolDetailFlowParam2 = c1078400e3n.b) != null) {
            schoolId = schoolDetailFlowParam2.getSchoolId();
        }
        bundle.putString("school_id", schoolId);
        bundle.putInt("photos_position", i);
        HashMap map = new HashMap();
        C1078400e3n c1078400e3n2 = this.d;
        if (c1078400e3n2 != null && (schoolDetailFlowParam = c1078400e3n2.b) != null && (eventType = schoolDetailFlowParam.getEventType()) != null) {
            str = eventType;
        }
        map.put("previous_page", str);
        bundle.putSerializable("feed_param_log_extra", map);
        detailFeedRouterBuildRoute.withParam(bundle);
        detailFeedRouterBuildRoute.open();
        FollowStatisticsServiceImpl.LJJI().LJIJJ(this.b, "school_detail");
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final View createView(Context context, LayoutInflater layoutInflater, ViewGroup parent) throws Throwable {
        int i;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (TiktokSkinHelper.isNightMode()) {
            i = -15329245;
        } else {
            i = -1;
        }
        if (!SettingsManager.getInstance().getBooleanValue("school_nightmode_fix_downgrade", false) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.BGPrimary) != i) {
            TiktokSkinHelper.supportResourceNightMode(context.getResources(), true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d4599, parent, false);
        this.g = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.content);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, this.a, parent, false);
        FrameLayout frameLayout2 = this.g;
        if (frameLayout2 != null && frameLayout2.getChildCount() > 0 && (frameLayout = this.g) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        FrameLayout frameLayout3 = this.g;
        if (frameLayout3 != null) {
            frameLayout3.addView(this.r);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    /* renamed from: o2, reason: merged with bridge method [inline-methods] */
    public void onBind(C858850Xfs item, int i, List<? extends Object> list) throws JSONException {
        boolean z;
        AwemeStatus status;
        Aweme aweme;
        FollowFeedTagLayout2 followFeedTagLayout2;
        FollowFeedTagLayout2 followFeedTagLayout22;
        String requestId;
        C1093670eSQ c1093670eSQ;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        this.b = item.LIZ;
        C1068620do1 c1068620do1 = this.s;
        if (c1068620do1 != null && (c1093670eSQ = c1068620do1.e) != null) {
            c1093670eSQ.LJFF();
        }
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        SchoolFlowCardHeaderView schoolFlowCardHeaderView = (SchoolFlowCardHeaderView) value;
        schoolFlowCardHeaderView.i = this.b;
        schoolFlowCardHeaderView.LIZ();
        Object value2 = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((SchoolFlowCardDescView) value2).LIZ(this.b, item, new ALambdaS855S0100000_24(this, 689));
        Object value3 = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((SchoolFlowCardBottomView) value3).LIZ(this.b, this.e, this.s);
        Object value4 = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        SchoolFlowCardPoiView schoolFlowCardPoiView = (SchoolFlowCardPoiView) value4;
        schoolFlowCardPoiView.g = this.b;
        JSONObject jSONObject = new JSONObject();
        SimpleShopSeedingModel simpleShopSeedingModelLJIIIIZZ = null;
        try {
            Aweme aweme2 = schoolFlowCardPoiView.g;
            if (aweme2 != null) {
                requestId = aweme2.getRequestId();
            } else {
                requestId = null;
            }
            jSONObject.put("request_id", requestId);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.de.ui.car.sch21", "bipoitagv", "org/json/JSONException", ProfileManager.VERSION);
        }
        FollowFeedTagLayout2 followFeedTagLayout23 = schoolFlowCardPoiView.a;
        if (followFeedTagLayout23 != null) {
            followFeedTagLayout23.setVisibility(0);
        }
        FollowFeedTagLayout2 followFeedTagLayout24 = schoolFlowCardPoiView.a;
        if (followFeedTagLayout24 != null) {
            followFeedTagLayout24.setPageType(0);
        }
        FollowFeedTagLayout2 followFeedTagLayout25 = schoolFlowCardPoiView.a;
        if (followFeedTagLayout25 != null) {
            followFeedTagLayout25.setFollowPageType(schoolFlowCardPoiView.i);
        }
        Aweme aweme3 = schoolFlowCardPoiView.g;
        if (aweme3 != null && (followFeedTagLayout22 = schoolFlowCardPoiView.a) != null) {
            Context context = schoolFlowCardPoiView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            followFeedTagLayout22.LJ(aweme3, (Activity) context, schoolFlowCardPoiView.h, jSONObject);
        }
        FollowFeedTagLayout2 followFeedTagLayout26 = schoolFlowCardPoiView.a;
        if (followFeedTagLayout26 != null) {
            followFeedTagLayout26.r = new ACListenerS42S0100000_4(schoolFlowCardPoiView, 492);
        }
        if (StringsKt__StringsJVMKt.equals("poi_page", schoolFlowCardPoiView.h, true) && (followFeedTagLayout2 = schoolFlowCardPoiView.a) != null) {
            followFeedTagLayout2.LJFF();
        }
        Aweme aweme4 = schoolFlowCardPoiView.g;
        if (aweme4 != null && (status = aweme4.getStatus()) != null && status.isWithGoods() && (aweme = schoolFlowCardPoiView.g) != null && aweme.getPromotion() != null) {
            z = true;
        } else {
            z = false;
        }
        Aweme aweme5 = schoolFlowCardPoiView.g;
        if (aweme5 != null) {
            simpleShopSeedingModelLJIIIIZZ = AwemeUtilKt.LJIIIIZZ(aweme5);
        }
        if (z) {
            TextView textView = schoolFlowCardPoiView.b;
            if (textView != null) {
                textView.setVisibility(8);
            }
            View view = schoolFlowCardPoiView.c;
            if (view != null) {
                view.setVisibility(8);
            }
        } else if (simpleShopSeedingModelLJIIIIZZ != null && !TextUtils.isEmpty(simpleShopSeedingModelLJIIIIZZ.getTitle())) {
            TextView textView2 = schoolFlowCardPoiView.b;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            View view2 = schoolFlowCardPoiView.c;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            TextView textView3 = schoolFlowCardPoiView.f;
            if (textView3 != null) {
                textView3.setText(simpleShopSeedingModelLJIIIIZZ.getTitle());
            }
            if (!TextUtils.isEmpty(simpleShopSeedingModelLJIIIIZZ.getSeedTag())) {
                TextView textView4 = schoolFlowCardPoiView.d;
                if (textView4 != null) {
                    textView4.setVisibility(0);
                }
                View view3 = schoolFlowCardPoiView.e;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                TextView textView5 = schoolFlowCardPoiView.d;
                if (textView5 != null) {
                    textView5.setText(simpleShopSeedingModelLJIIIIZZ.getSeedTag());
                }
            } else {
                TextView textView6 = schoolFlowCardPoiView.d;
                if (textView6 != null) {
                    textView6.setVisibility(8);
                }
                View view4 = schoolFlowCardPoiView.e;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
            }
        } else {
            TextView textView7 = schoolFlowCardPoiView.b;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            View view5 = schoolFlowCardPoiView.c;
            if (view5 != null) {
                view5.setVisibility(8);
            }
        }
        Object value5 = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
        ((View) value5).setVisibility(8);
        Object value6 = this.f11981m.getValue();
        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
        ((View) value6).setVisibility(0);
        ViewUtils.LJIILJJIL(!(this instanceof C871240Xzr), this.g);
    }
}
