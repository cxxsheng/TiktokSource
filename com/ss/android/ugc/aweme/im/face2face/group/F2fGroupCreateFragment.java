package com.ss.android.ugc.aweme.im.face2face.group;

import X.AbstractC1376060lnt;
import X.C1376660lor;
import X.C1376750lp0;
import X.C1376850lpA;
import X.C1376980lpN;
import X.C2287408qz;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment;
import com.ss.android.ugc.aweme.im.face2face.group.model.F2fGoSettingPermissionViewModel;
import com.ss.android.ugc.aweme.im.face2face.group.model.F2fGroupCreateLocationViewModel;
import com.ss.android.ugc.aweme.im.face2face.group.ui.F2fGroupCommandInputView;
import com.ss.android.ugc.aweme.im.face2face.group.ui.F2fGroupWordInputView;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class F2fGroupCreateFragment extends Fragment implements SceneInterface {
    public static final /* synthetic */ int k = 0;
    public AbstractC1376060lnt e;
    public Disposable g;
    public C1376850lpA j;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 380));
    public final CompositeDisposable f = new CompositeDisposable();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 379));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/face2face/group/F2fGroupCreateFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "F2fGroupCreateFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        this.f.clear();
    }

    public final F2fGroupCreateLocationViewModel uV() {
        return (F2fGroupCreateLocationViewModel) this.h.getValue();
    }

    public final EnterF2fParams vV() {
        return (EnterF2fParams) this.d.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (this.j == null) {
            this.j = new C1376850lpA(this);
        }
    }

    public final void wV(int i, long j) {
        String str;
        RelationService.INSTANCE.f2fService().f2fService();
        if (C1376750lp0.LIZ.LIZLLL("verify")) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("api", "verify");
            eventMapBuilderNewBuilder.appendParam("error_code", i);
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - j);
            if (vV().isWordUiForHLG()) {
                str = "text";
            } else {
                str = "num";
            }
            eventMapBuilderNewBuilder.appendParam("type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("f2f_perf", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment", "com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment", "mobVerify", "(IJ)V", "0");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        F2fGoSettingPermissionViewModel f2fGoSettingPermissionViewModel;
        Typeface DEFAULT;
        String subTitle;
        DuxTextView subTitleView;
        String title;
        DuxTextView titleView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1376980lpN.LIZIZ();
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.c).get(Integer.valueOf(R.id.wg4));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view2 = getView();
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.wg4)) != null) {
                this.c.put(Integer.valueOf(R.id.wg4), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.0log
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String string;
                        String string2;
                        Long lSafeToLong;
                        F2fGroupCreateFragment f2fGroupCreateFragment = this.a;
                        f2fGroupCreateFragment.getClass();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", f2fGroupCreateFragment.vV().getEnterFromLog());
                        eventMapBuilderNewBuilder.appendParam("enter_method", f2fGroupCreateFragment.vV().getEnterMethodLog());
                        HashMap<String, String> extMobParams = f2fGroupCreateFragment.vV().getExtMobParams();
                        if (extMobParams != null && (string2 = FormatExtensionKtKt.getString(extMobParams, "enter_time")) != null && (lSafeToLong = ExtKt.safeToLong(string2)) != null) {
                            eventMapBuilderNewBuilder.appendParam("duration", String.valueOf(System.currentTimeMillis() - lSafeToLong.longValue()));
                        }
                        eventMapBuilderNewBuilder.appendParam("panel_type", "f2f");
                        HashMap<String, String> extMobParams2 = f2fGroupCreateFragment.vV().getExtMobParams();
                        if (extMobParams2 != null) {
                            string = FormatExtensionKtKt.getString(extMobParams2, "task_type");
                        } else {
                            string = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("task_type", string);
                        eventMapBuilderNewBuilder.appendParam("show_only_group", ProfileManager.VERSION);
                        eventMapBuilderNewBuilder.appendParam("show_follower", "0");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("im_mob_group_panel_first_frame", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment", "com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment", "logRelationPanelFirstFrame", "()V", "0");
                    }
                });
            }
        } else {
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.0log
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String string;
                    String string2;
                    Long lSafeToLong;
                    F2fGroupCreateFragment f2fGroupCreateFragment = this.a;
                    f2fGroupCreateFragment.getClass();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", f2fGroupCreateFragment.vV().getEnterFromLog());
                    eventMapBuilderNewBuilder.appendParam("enter_method", f2fGroupCreateFragment.vV().getEnterMethodLog());
                    HashMap<String, String> extMobParams = f2fGroupCreateFragment.vV().getExtMobParams();
                    if (extMobParams != null && (string2 = FormatExtensionKtKt.getString(extMobParams, "enter_time")) != null && (lSafeToLong = ExtKt.safeToLong(string2)) != null) {
                        eventMapBuilderNewBuilder.appendParam("duration", String.valueOf(System.currentTimeMillis() - lSafeToLong.longValue()));
                    }
                    eventMapBuilderNewBuilder.appendParam("panel_type", "f2f");
                    HashMap<String, String> extMobParams2 = f2fGroupCreateFragment.vV().getExtMobParams();
                    if (extMobParams2 != null) {
                        string = FormatExtensionKtKt.getString(extMobParams2, "task_type");
                    } else {
                        string = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("task_type", string);
                    eventMapBuilderNewBuilder.appendParam("show_only_group", ProfileManager.VERSION);
                    eventMapBuilderNewBuilder.appendParam("show_follower", "0");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("im_mob_group_panel_first_frame", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment", "com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment", "logRelationPanelFirstFrame", "()V", "0");
                }
            });
        }
        if (vV().isWordUiForHLG()) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.e = new F2fGroupWordInputView(context, vV());
        } else {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.e = new F2fGroupCommandInputView(context2, vV());
        }
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
        AbstractC1376060lnt abstractC1376060lnt = this.e;
        if (abstractC1376060lnt != null) {
            ((ConstraintLayout) view).addView(abstractC1376060lnt, 0, layoutParams);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.0lnv
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                return true;
            }
        });
        AbstractC1376060lnt abstractC1376060lnt2 = this.e;
        if (abstractC1376060lnt2 != null) {
            View.inflate(abstractC1376060lnt2.getContext(), abstractC1376060lnt2.getLayout(), abstractC1376060lnt2);
            NormalTitleBar titleBar = abstractC1376060lnt2.getTitleBar();
            if (titleBar != null) {
                C1376660lor.LIZ(titleBar);
                if (abstractC1376060lnt2.a.isUiForHLG()) {
                    titleBar.setTitle("");
                    ViewGroup.LayoutParams layoutParams2 = titleBar.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams.topMargin = ScreenUtils.getStatusBarHeight();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(titleBar, marginLayoutParams);
                } else {
                    titleBar.setTitle(R.string.__res_0x7f1133a3);
                }
                ImageView endBtn = titleBar.getEndBtn();
                if (endBtn != null) {
                    endBtn.setVisibility(8);
                }
            }
            if (abstractC1376060lnt2.a.isUiForHLG()) {
                EnterF2fParams.HlgParamsFor2023 hlgParamsFor2023 = abstractC1376060lnt2.a.getHlgParamsFor2023();
                if (hlgParamsFor2023 != null && (title = hlgParamsFor2023.getTitle()) != null && (titleView = abstractC1376060lnt2.getTitleView()) != null) {
                    titleView.setText(title);
                }
                EnterF2fParams.HlgParamsFor2023 hlgParamsFor20232 = abstractC1376060lnt2.a.getHlgParamsFor2023();
                if (hlgParamsFor20232 != null && (subTitle = hlgParamsFor20232.getSubTitle()) != null && (subTitleView = abstractC1376060lnt2.getSubTitleView()) != null) {
                    subTitleView.setText(subTitle);
                }
                Context context3 = abstractC1376060lnt2.getContext();
                if (context3 == null) {
                    DEFAULT = Typeface.DEFAULT;
                    Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
                } else {
                    DEFAULT = DuxFontHelper.INSTANCE.getFontSync(context3, "DouyinSansBold.otf", "dux_typeface");
                    if (DEFAULT == null) {
                        DEFAULT = Typeface.DEFAULT;
                        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
                    }
                }
                DuxTextView titleView2 = abstractC1376060lnt2.getTitleView();
                if (titleView2 != null) {
                    titleView2.setTypeface(DEFAULT);
                }
                DuxTextView subTitleView2 = abstractC1376060lnt2.getSubTitleView();
                if (subTitleView2 != null) {
                    subTitleView2.setTypeface(DEFAULT);
                }
                RelationService.INSTANCE.f2fService().f2fService();
                C1376750lp0.LIZ.LIZ(abstractC1376060lnt2.getTopContainer(), abstractC1376060lnt2.getTopBgIv(), abstractC1376060lnt2.getTitleView(), abstractC1376060lnt2.a);
            }
            abstractC1376060lnt2.LIZIZ();
            abstractC1376060lnt2.setTitleBackOnClick(new ALambdaS835S0100000_4(this, 330));
            abstractC1376060lnt2.setOnPasswordInputCompleteListener(new ALambdaS966S0100000_29(this, 16));
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (f2fGoSettingPermissionViewModel = (F2fGoSettingPermissionViewModel) ViewModelProviders.of(activity).get(F2fGoSettingPermissionViewModel.class)) != null) {
            f2fGoSettingPermissionViewModel.a.observe(getViewLifecycleOwner(), new C2287408qz(new ALambdaS888S0100000_4(this, 273)));
            f2fGoSettingPermissionViewModel.Yk1(getView(), this);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        EnterF2fParams enterF2fParamsVV = vV();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        enterF2fParamsVV.tryAddMob("params_for_activity", eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("enter_from", vV().getEnterFromLog());
        eventMapBuilderNewBuilder.appendParam("enter_method", vV().getEnterMethodLog());
        EnterF2fParams enterF2fParamsVV2 = vV();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        enterF2fParamsVV2.tryAddMob("password_type", eventMapBuilderNewBuilder);
        vV().tryAddMob("task_id", eventMapBuilderNewBuilder);
        vV().tryAddMob("task_type", eventMapBuilderNewBuilder);
        vV().tryAddMob("chat_game_type", eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("group_face_to_face_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment", "com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1301, viewGroup, false);
    }
}
