package com.ss.android.ugc.aweme.mobile.v3.ui;

import X.AbstractC819390VyQ;
import X.C10QB;
import X.C1362860lSb;
import X.C19295510Uc;
import X.C819330VyK;
import X.InterfaceC1180430giM;
import X.ViewTreeObserverOnGlobalLayoutListenerC1186150gra;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.mobile.EditProfileActivityV3;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class EditProfileWithStoryFragment extends AbstractC819390VyQ {
    public Map<Integer, View> j = new LinkedHashMap();
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 533));

    @Override // X.AbstractC819390VyQ
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2aa8;
    }

    @Override // X.AbstractC819390VyQ, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mobile/v3/ui/EditProfileWithStoryFragment";
    }

    @Override // X.AbstractC819390VyQ, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EditProfileWithStoryFragment";
    }

    public final boolean FV() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.j.clear();
    }

    @Override // X.AbstractC819390VyQ
    public final void uV() {
        if (!C19295510Uc.LIZIZ(this)) {
            return;
        }
        super.uV();
        FrescoHelper.LJIIJJI(AccountProxyService.userService().getCurUser().getAvatarMedium(), (RemoteImageView) _$_findCachedViewById(R.id.iv_avatar));
        TextView textView = (TextView) _$_findCachedViewById(R.id._2_q_res_0x7f0abdd6);
        if (textView != null) {
            textView.setText(R.string.__res_0x7f116d0f);
        }
        EV();
    }

    @Override // X.AbstractC819390VyQ
    public final void saveNickname() {
        Editable text;
        AppCompatEditText appCompatEditText = (AppCompatEditText) _$_findCachedViewById(R.id.hym);
        if (appCompatEditText != null) {
            text = appCompatEditText.getText();
        } else {
            text = null;
        }
        String strValueOf = String.valueOf(text);
        String str = C819330VyK.LIZ(getActivity()).LIZ;
        if (str == null) {
            str = "";
        }
        if (StringsKt__StringsKt.isBlank(strValueOf)) {
            if (!StringsKt__StringsKt.isBlank(str)) {
                C819330VyK.LIZ(getActivity()).LIZ = null;
            }
        } else if (!Intrinsics.areEqual(strValueOf, AccountProxyService.userService().getCurUser().getNickname())) {
            C819330VyK.LIZ(getActivity()).LIZ = strValueOf;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void EV() {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileWithStoryFragment.EV():void");
    }

    public final View _$_findCachedViewById(int i) {
        if (this.j == null) {
            this.j = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.j.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.j.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC819390VyQ
    public final void vV(String str) {
        if (!C19295510Uc.LIZIZ(this)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(str);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Fresco.getImagePipeline().evictFromCache(uri);
        FrescoHelper.bindImage((RemoteImageView) _$_findCachedViewById(R.id.iv_avatar), uri.toString());
        TextView textView = (TextView) _$_findCachedViewById(R.id._2_q_res_0x7f0abdd6);
        if (textView != null) {
            textView.setText(R.string.__res_0x7f116d0f);
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.v_x_res_0x7f0a921b);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id._2_q_res_0x7f0abdd6);
        if (textView2 != null) {
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.ConstTextInverse));
        }
        EV();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void GV(int r18) {
        /*
            r17 = this;
            java.lang.String r8 = "set_bio_response"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r7 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            com.ss.android.ugc.aweme.account.service.ILoginService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.loginService()
            java.lang.String r0 = r0.LJJIIZ()
            java.lang.String r6 = "enter_from"
            r7.appendParam(r6, r0)
            com.ss.android.ugc.aweme.account.service.ILoginService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.loginService()
            java.lang.String r0 = r0.LJJJJI()
            java.lang.String r3 = "enter_method"
            r7.appendParam(r3, r0)
            java.lang.String r2 = "bio_type"
            java.lang.String r5 = "pic_username"
            r7.appendParam(r2, r5)
            java.lang.String r1 = "status"
            r4 = r18
            r7.appendParam(r1, r4)
            java.util.Map r9 = r7.builder()
            java.lang.String r10 = "com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileWithStoryFragment"
            java.lang.String r11 = "com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileWithStoryFragment"
            java.lang.String r12 = "setBioResult"
            java.lang.String r13 = "(I)V"
            java.lang.String r14 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r8, r9, r10, r11, r12, r13, r14)
            r9 = r17
            boolean r0 = r9.d
            r8 = 1
            if (r0 == 0) goto Lb8
            r0 = 2131375911(0x7f0a3727, float:1.8371983E38)
            android.view.View r0 = r9._$_findCachedViewById(r0)
            androidx.appcompat.widget.AppCompatEditText r0 = (androidx.appcompat.widget.AppCompatEditText) r0
            if (r0 == 0) goto Lb6
            android.text.Editable r0 = r0.getText()
        L55:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r0 = r0.toString()
            int r0 = r0.length()
            if (r0 <= 0) goto Lb8
        L67:
            java.lang.String r10 = "set_bio_result"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r7 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            com.ss.android.ugc.aweme.account.service.ILoginService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.loginService()
            java.lang.String r0 = r0.LJJIIZ()
            r7.appendParam(r6, r0)
            com.ss.android.ugc.aweme.account.service.ILoginService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.loginService()
            java.lang.String r0 = r0.LJJJJI()
            r7.appendParam(r3, r0)
            r7.appendParam(r2, r5)
            r7.appendParam(r1, r4)
            r0 = 2131403883(0x7f0aa46b, float:1.8428717E38)
            android.view.View r0 = r9._$_findCachedViewById(r0)
            android.widget.CompoundButton r0 = (android.widget.CompoundButton) r0
            if (r0 == 0) goto Lb3
            boolean r0 = r0.isChecked()
            if (r0 != r8) goto Lb3
            java.lang.String r1 = "1"
        L9c:
            java.lang.String r0 = "is_select"
            r7.appendParam(r0, r1)
            java.util.Map r11 = r7.builder()
            java.lang.String r12 = "com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileWithStoryFragment"
            java.lang.String r13 = "com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileWithStoryFragment"
            java.lang.String r14 = "setBioResult"
            java.lang.String r15 = "(I)V"
            java.lang.String r16 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r10, r11, r12, r13, r14, r15, r16)
            return
        Lb3:
            java.lang.String r1 = "0"
            goto L9c
        Lb6:
            r0 = 0
            goto L55
        Lb8:
            boolean r0 = r9.d
            if (r0 == 0) goto Lbf
            java.lang.String r5 = "pic"
            goto L67
        Lbf:
            java.lang.String r5 = "username"
            goto L67
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileWithStoryFragment.GV(int):void");
    }

    @Override // X.AbstractC819390VyQ
    public final void AV(Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5;
        View view_$_findCachedViewById;
        TextView textView = (TextView) _$_findCachedViewById(R.id._2h3_res_0x7f0ab94e);
        C10QB c10qb = C10QB.LIZIZ;
        c10qb.adaptProfileActionBtnStyle(getContext(), textView);
        c10qb.setNewUserEditPageTitle((TextView) _$_findCachedViewById(R.id.gk_));
        ACListenerS42S0100000_4 aCListenerS42S0100000_4 = new ACListenerS42S0100000_4(this, 427);
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.iv_avatar);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, aCListenerS42S0100000_4);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id._2_q_res_0x7f0abdd6);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, aCListenerS42S0100000_4);
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id._2h3_res_0x7f0ab94e);
        if (view_$_findCachedViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, new ACListenerS40S0100000_2(this, 3193));
        }
        ((TextView) _$_findCachedViewById(R.id.hym)).addTextChangedListener(new TextWatcher() { // from class: X.0VyV
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                this.a.EV();
            }
        });
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.m68);
        if (view_$_findCachedViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById5, new ACListenerS40S0100000_2(this, 3194));
        }
        EditProfileActivityV3 editProfileActivityV3ZV = zV();
        if (editProfileActivityV3ZV != null) {
            editProfileActivityV3ZV.X3(_$_findCachedViewById(R.id.hym), true);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", AccountProxyService.loginService().LJJIIZ());
        eventMapBuilderNewBuilder.appendParam("enter_method", AccountProxyService.loginService().LJJJJI());
        eventMapBuilderNewBuilder.appendParam("bio_type", "pic_username");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("set_bio_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileWithStoryFragment", "com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileWithStoryFragment", "init", "(Landroid/os/Bundle;)V", "0");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.hym), new View.OnClickListener() { // from class: X.08PX
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C08PX.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C08PX c08px, View view) {
                String simpleName;
                c08px.getClass();
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", AccountProxyService.loginService().LJJIIZ());
                eventMapBuilderNewBuilder2.appendParam("enter_method", AccountProxyService.loginService().LJJJJI());
                eventMapBuilderNewBuilder2.appendParam("bio_type", "username");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_bio", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileWithStoryFragment", "com.ss.android.ugc.aweme.mobile.v3.ui.EditProfileWithStoryFragment$init$4", "com_ss_android_ugc_aweme_mobile_v3_ui_EditProfileWithStoryFragment$init$4__onClick$___twin___", "(Landroid/view/View;)V", "0");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c08px.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mob4.v3.ui.EditProfileWithStoryFragment$init$4", "com_ss_android_ugc_aweme_mobile_v3_ui_EditProfileWithStoryFragment$init$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        C1362860lSb.LIZIZ(0.75f, _$_findCachedViewById(R.id.iv_avatar));
        EV();
        Context context = getContext();
        if (context != null && (view_$_findCachedViewById = _$_findCachedViewById(R.id.dr8)) != null) {
            ViewTreeObserverOnGlobalLayoutListenerC1186150gra viewTreeObserverOnGlobalLayoutListenerC1186150gra = new ViewTreeObserverOnGlobalLayoutListenerC1186150gra(context, view_$_findCachedViewById);
            viewTreeObserverOnGlobalLayoutListenerC1186150gra.h = new InterfaceC1180430giM() { // from class: X.0VyU
                @Override // X.InterfaceC1180430giM
                public final void onClosed() {
                    if (!C19295510Uc.LIZIZ(this.LIZ)) {
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams6 = null;
                    if (this.LIZ.FV()) {
                        View view_$_findCachedViewById6 = this.LIZ._$_findCachedViewById(R.id.gk2);
                        if (view_$_findCachedViewById6 != null) {
                            layoutParams6 = view_$_findCachedViewById6.getLayoutParams();
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams6;
                        if (marginLayoutParams != null) {
                            marginLayoutParams.bottomMargin = PandaViewUtils.LJIIL(20.0f);
                        }
                    } else {
                        View view_$_findCachedViewById7 = this.LIZ._$_findCachedViewById(R.id.gk2);
                        if (view_$_findCachedViewById7 != null) {
                            layoutParams6 = view_$_findCachedViewById7.getLayoutParams();
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams6;
                        if (marginLayoutParams2 != null) {
                            marginLayoutParams2.bottomMargin = PandaViewUtils.LJIIL(40.0f);
                        }
                    }
                    if (this.LIZ.FV() && this.LIZ.isVisible()) {
                        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                        alphaAnimation.setDuration(300L);
                        View view_$_findCachedViewById8 = this.LIZ._$_findCachedViewById(R.id.gk_);
                        if (view_$_findCachedViewById8 != null) {
                            view_$_findCachedViewById8.startAnimation(alphaAnimation);
                        }
                        View view_$_findCachedViewById9 = this.LIZ._$_findCachedViewById(R.id.gk_);
                        if (view_$_findCachedViewById9 != null) {
                            view_$_findCachedViewById9.setVisibility(0);
                        }
                        View view_$_findCachedViewById10 = this.LIZ._$_findCachedViewById(R.id.gk__res_0x7f0a2ec4);
                        if (view_$_findCachedViewById10 != null) {
                            view_$_findCachedViewById10.startAnimation(alphaAnimation);
                        }
                        View view_$_findCachedViewById11 = this.LIZ._$_findCachedViewById(R.id.gk__res_0x7f0a2ec4);
                        if (view_$_findCachedViewById11 != null) {
                            view_$_findCachedViewById11.setVisibility(0);
                        }
                        EditProfileActivityV3 editProfileActivityV3ZV2 = this.LIZ.zV();
                        if (editProfileActivityV3ZV2 != null) {
                            editProfileActivityV3ZV2.c4("");
                        }
                    }
                    ConstraintLayout constraintLayout = (ConstraintLayout) this.LIZ._$_findCachedViewById(R.id.dr8);
                    if (constraintLayout != null) {
                        ConstraintSet constraintSet = new ConstraintSet();
                        constraintSet.clone(constraintLayout);
                        constraintSet.clear(R.id.dm9);
                        constraintSet.constrainHeight(R.id.dm9, -2);
                        constraintSet.connect(R.id.dm9, 4, 0, 4);
                        constraintSet.connect(R.id.dm9, 6, 0, 6);
                        constraintSet.connect(R.id.dm9, 7, 0, 7);
                        constraintSet.applyTo(constraintLayout);
                    }
                }

                @Override // X.InterfaceC1180430giM
                public final void onOpened(int i) {
                    if (!C19295510Uc.LIZIZ(this.LIZ)) {
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams6 = null;
                    if (this.LIZ.FV()) {
                        View view_$_findCachedViewById6 = this.LIZ._$_findCachedViewById(R.id.gk2);
                        if (view_$_findCachedViewById6 != null) {
                            layoutParams6 = view_$_findCachedViewById6.getLayoutParams();
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams6;
                        if (marginLayoutParams != null) {
                            marginLayoutParams.bottomMargin = PandaViewUtils.LJIIL(8.0f);
                        }
                        EditProfileActivityV3 editProfileActivityV3ZV2 = this.LIZ.zV();
                        if (editProfileActivityV3ZV2 != null) {
                            String string = this.LIZ.getString(R.string.__res_0x7f116f76);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            editProfileActivityV3ZV2.c4(string);
                        }
                        View view_$_findCachedViewById7 = this.LIZ._$_findCachedViewById(R.id.gk_);
                        if (view_$_findCachedViewById7 != null) {
                            view_$_findCachedViewById7.setVisibility(8);
                        }
                        View view_$_findCachedViewById8 = this.LIZ._$_findCachedViewById(R.id.gk__res_0x7f0a2ec4);
                        if (view_$_findCachedViewById8 != null) {
                            view_$_findCachedViewById8.setVisibility(8);
                        }
                    } else {
                        View view_$_findCachedViewById9 = this.LIZ._$_findCachedViewById(R.id.gk2);
                        if (view_$_findCachedViewById9 != null) {
                            layoutParams6 = view_$_findCachedViewById9.getLayoutParams();
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams6;
                        if (marginLayoutParams2 != null) {
                            marginLayoutParams2.bottomMargin = PandaViewUtils.LJIIL(15.0f);
                        }
                    }
                    ConstraintLayout constraintLayout = (ConstraintLayout) this.LIZ._$_findCachedViewById(R.id.dr8);
                    if (constraintLayout != null) {
                        ConstraintSet constraintSet = new ConstraintSet();
                        constraintSet.clone(constraintLayout);
                        constraintSet.clear(R.id.dm9);
                        constraintSet.constrainHeight(R.id.dm9, -2);
                        constraintSet.connect(R.id.dm9, 3, R.id.jj5, 4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        constraintSet.connect(R.id.dm9, 6, 0, 6);
                        constraintSet.connect(R.id.dm9, 7, 0, 7);
                        constraintSet.applyTo(constraintLayout);
                    }
                }
            };
            viewTreeObserverOnGlobalLayoutListenerC1186150gra.LIZIZ();
        }
        if (FV()) {
            int iLJIIL = PandaViewUtils.LJIIL(20.0f);
            CV(this, _$_findCachedViewById(R.id.gk_), iLJIIL);
            CV(this, _$_findCachedViewById(R.id.gk__res_0x7f0a2ec4), iLJIIL);
            CV(this, _$_findCachedViewById(R.id.jj5), iLJIIL);
            CV(this, _$_findCachedViewById(R.id._2h3_res_0x7f0ab94e), iLJIIL);
            View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.jj5);
            ViewGroup.LayoutParams layoutParams6 = null;
            if (view_$_findCachedViewById6 != null) {
                layoutParams = view_$_findCachedViewById6.getLayoutParams();
            } else {
                layoutParams = null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = PandaViewUtils.LJIIL(18.0f);
            }
            View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.g_1_res_0x7f0a3342);
            if (view_$_findCachedViewById7 != null) {
                layoutParams2 = view_$_findCachedViewById7.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin = PandaViewUtils.LJIIL(25.0f);
            }
            View view_$_findCachedViewById8 = _$_findCachedViewById(R.id.iv_avatar);
            int iLJIIL2 = PandaViewUtils.LJIIL(104.0f);
            if (view_$_findCachedViewById8 != null && (layoutParams5 = view_$_findCachedViewById8.getLayoutParams()) != null) {
                layoutParams5.width = iLJIIL2;
                layoutParams5.height = iLJIIL2;
            }
            View view_$_findCachedViewById9 = _$_findCachedViewById(R.id.v_x_res_0x7f0a921b);
            int iLJIIL3 = PandaViewUtils.LJIIL(104.0f);
            if (view_$_findCachedViewById9 != null && (layoutParams4 = view_$_findCachedViewById9.getLayoutParams()) != null) {
                layoutParams4.width = iLJIIL3;
                layoutParams4.height = iLJIIL3;
            }
            View view_$_findCachedViewById10 = _$_findCachedViewById(R.id._35r_res_0x7f0ac35d);
            int iLJIIL4 = PandaViewUtils.LJIIL(27.0f);
            if (view_$_findCachedViewById10 != null && (layoutParams3 = view_$_findCachedViewById10.getLayoutParams()) != null) {
                layoutParams3.width = iLJIIL4;
                layoutParams3.height = iLJIIL4;
            }
            View view_$_findCachedViewById11 = _$_findCachedViewById(R.id.gk2);
            if (view_$_findCachedViewById11 != null) {
                layoutParams6 = view_$_findCachedViewById11.getLayoutParams();
            }
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams6;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.bottomMargin = PandaViewUtils.LJIIL(20.0f);
            }
        }
    }

    @Override // X.AbstractC819390VyQ, X.C108Q
    public final void onUserUpdateFailed(Exception exc, int i) {
        super.onUserUpdateFailed(exc, i);
        GV(0);
    }

    public static void CV(EditProfileWithStoryFragment editProfileWithStoryFragment, View view, int i) {
        ViewGroup.LayoutParams layoutParams;
        editProfileWithStoryFragment.getClass();
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginStart(i);
            marginLayoutParams.setMarginEnd(i);
        }
    }

    @Override // X.AbstractC819390VyQ, X.C108Q
    public final void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        super.onUserInfoReviewResult(i, user, toast, z, i2);
        GV(1);
    }
}
