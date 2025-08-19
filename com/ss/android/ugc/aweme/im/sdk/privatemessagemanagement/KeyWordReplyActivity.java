package com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement;

import X.C0BP9;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1321704zc;
import X.C1831510xeU;
import X.C23556094t;
import X.InterfaceC1847080y3b;
import Y.ACListenerS242S0200000_6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.ATListenerS616S0100000_6;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.LeadingMarginSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.api.KeyWordReplyListResponse;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.api.PrivateChatManagementApi;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.AddKeyWordReplyItem;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.KeyWordReplyInfo;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.KeyWordReplyStatusEnum;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class KeyWordReplyActivity extends BaseImSlideActivity {
    public static final /* synthetic */ int l = 0;
    public Map<Integer, View> d = new LinkedHashMap();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 683));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 682));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 680));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 681));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 679));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 158));
    public C0BP9 k;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "KeyWordReplyActivity";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.pri16.KeyWordReplyActivity", "com_ss_android_ugc_aweme_im_sdk_privatemessagemanagement_KeyWordReplyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.pri16.KeyWordReplyActivity", "com_ss_android_ugc_aweme_im_sdk_privatemessagemanagement_KeyWordReplyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void onRefresh() {
        if (PlatformAbility.LIZIZ.getNetwork().LJIIJJI(this)) {
            final C23556094t c23556094t = (C23556094t) this.j.getValue();
            Boolean value = c23556094t.b.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                c23556094t.b.setValue(bool);
                PrivateChatManagementApi.LIZ.getClass();
                C1831510xeU.LIZJ(PrivateChatManagementApi.Companion.LIZIZ.getValue().getKeyWordReplyList(), new ApiObserver<KeyWordReplyListResponse>() { // from class: X.0xeW
                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        super.onError(e);
                        C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114529, 0, 12);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZJ(com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.api.KeyWordReplyListResponse r5) {
                        /*
                            r4 = this;
                            com.ss.android.ugc.aweme.base.api.BaseResponse r5 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r5
                            X.094t r0 = r1
                            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.b
                            java.lang.Boolean r0 = java.lang.Boolean.FALSE
                            r1.setValue(r0)
                            r1 = 1
                            r3 = 0
                            if (r5 == 0) goto L26
                            int r0 = r5.status_code
                            if (r0 != 0) goto L1b
                            X.094t r0 = r1
                            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.api.KeyWordReplyListResponse> r0 = r0.a
                            r0.setValue(r5)
                            return
                        L1b:
                            java.lang.String r0 = r5.status_msg
                            if (r0 == 0) goto L26
                            int r0 = r0.length()
                            if (r0 <= 0) goto L26
                            goto L27
                        L26:
                            r1 = 0
                        L27:
                            r2 = 12
                            if (r1 == 0) goto L35
                            android.content.Context r1 = X.C1740710vI2.LIZJ()
                            java.lang.String r0 = r5.status_msg
                            X.C1745020vOz.LJIIIIZZ(r1, r0, r3, r2)
                            return
                        L35:
                            android.content.Context r1 = X.C1740710vI2.LIZJ()
                            r0 = 2131838249(0x7f114529, float:1.9309716E38)
                            X.C1745020vOz.LJII(r1, r0, r3, r2)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1831530xeW.LIZJ(java.lang.Object):void");
                    }
                }, null);
                return;
            }
            return;
        }
        IMLog.i("onRefresh network is not available");
        ((View) this.h.getValue()).setVisibility(8);
        ((DmtStatusView) this.f.getValue()).showError(true);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.d).get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.d.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0BP9] */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = KeyWordReplyActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1655);
        this.k = new BaseAdapter<KeyWordReplyInfo>() { // from class: X.0BP9
            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final int getBasicItemViewType(int i) {
                if (this.mItems.get(i) instanceof AddKeyWordReplyItem) {
                    return 1;
                }
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (i != 0) {
                    if (i != 1) {
                        int i2 = C0BPA.g;
                        return C0BGM.LIZ(parent);
                    }
                    int i3 = C23554094r.b;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a6a, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C23554094r(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                int i4 = C0BPA.g;
                return C0BGM.LIZ(parent);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                String replyText;
                if (viewHolder instanceof C0BPA) {
                    final C0BPA c0bpa = (C0BPA) viewHolder;
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    KeyWordReplyInfo keyWordReplyInfo = (KeyWordReplyInfo) obj;
                    c0bpa.getClass();
                    Intrinsics.checkNotNullParameter(keyWordReplyInfo, "keyWordReplyInfo");
                    c0bpa.e = keyWordReplyInfo;
                    c0bpa.f = i;
                    Integer numValueOf = Integer.valueOf(keyWordReplyInfo.getStatus());
                    int value = KeyWordReplyStatusEnum.Reviewing.getValue();
                    if (numValueOf != null && numValueOf.intValue() == value) {
                        c0bpa.d = 40.0f;
                        c0bpa.c.setVisibility(0);
                        c0bpa.c.setText(c0bpa.itemView.getResources().getString(R.string.__res_0x7f114385));
                        c0bpa.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0bpa.itemView.getContext(), R.color.__res_0x7f060198));
                        c0bpa.c.setBackground(ContextCompat.getDrawable(c0bpa.itemView.getContext(), R.drawable.im_key_word_reply_list_review_state_bg));
                    } else {
                        int value2 = KeyWordReplyStatusEnum.UnPass.getValue();
                        if (numValueOf != null && numValueOf.intValue() == value2) {
                            c0bpa.d = 40.0f;
                            c0bpa.c.setVisibility(0);
                            c0bpa.c.setText(c0bpa.itemView.getResources().getString(R.string.__res_0x7f114382));
                            c0bpa.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0bpa.itemView.getContext(), R.color.__res_0x7f060156));
                            c0bpa.c.setBackground(ContextCompat.getDrawable(c0bpa.itemView.getContext(), R.drawable.im_key_word_reply_list_review_fail_bg));
                        } else {
                            c0bpa.d = 0.0f;
                            c0bpa.c.setVisibility(8);
                        }
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    KeyWordReplyInfo keyWordReplyInfo2 = c0bpa.e;
                    if (keyWordReplyInfo2 != null && (replyText = keyWordReplyInfo2.getReplyText()) != null) {
                        spannableStringBuilder.append((CharSequence) replyText);
                    }
                    spannableStringBuilder.setSpan(new LeadingMarginSpan.Standard(UnitUtils.dp2px(c0bpa.d), 0), 0, 1, 17);
                    c0bpa.a.setText(spannableStringBuilder);
                    List<String> keyWordList = keyWordReplyInfo.getKeyWordList();
                    String strRelease = "";
                    if (keyWordList != null) {
                        for (String str : keyWordList) {
                            if (TextUtils.isEmpty(strRelease)) {
                                strRelease = str;
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strRelease);
                                sb.append(" | ");
                                sb.append(str);
                                strRelease = StringBuilderCache.release(sb);
                            }
                        }
                    }
                    c0bpa.b.setText(strRelease);
                    View itemView = c0bpa.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS42S0100000_4(c0bpa, 601));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c0bpa.itemView, new View.OnLongClickListener() { // from class: X.0BGJ
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                return LIZ(this, view);
                            }
                            OperateMonitor.onLongClick(view, C0BGJ.class.getName());
                            return LIZ(this, view);
                        }

                        public static boolean LIZ(C0BGJ c0bgj, View view) throws Resources.NotFoundException {
                            String simpleName;
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(",3,");
                                    sb2.append(c0bgj.toString());
                                    sb2.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb2.append(simpleName);
                                    sb2.append(',');
                                    sb2.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb2.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.pri16.ada.KeyWordReplyViewHolder$initListener$2", "com_ss_android_ugc_aweme_im_sdk_privatemessagemanagement_adapter_KeyWordReplyViewHolder$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            C0BPA c0bpa2 = c0bpa;
                            c0bpa2.getClass();
                            AlertDialogHelper alertDialogHelper = new AlertDialogHelper(c0bpa2.itemView.getContext());
                            C0BGK c0bgk = new C0BGK();
                            String string = c0bpa2.itemView.getResources().getString(R.string.__res_0x7f113e56);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            C0BGL c0bgl = new C0BGL(5, string);
                            Map<Integer, C0BGL> map = c0bgk.LIZ;
                            int i2 = c0bgk.LIZIZ;
                            c0bgk.LIZIZ = i2 + 1;
                            map.put(Integer.valueOf(i2), c0bgl);
                            alertDialogHelper.setItems((CharSequence[]) ((ArrayList) c0bgk.LIZ()).toArray(new String[0]), new ACListenerS242S0200000_6(c0bpa2, c0bgk, 32));
                            alertDialogHelper.show();
                            if (Boolean.TRUE != null) {
                                return true;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    });
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c0bpa.itemView, new ATListenerS616S0100000_6(c0bpa, 14));
                    return;
                }
                if (viewHolder instanceof C23554094r) {
                    ((C23554094r) viewHolder).a = i;
                }
            }
        };
        ((RecyclerView) this.g.getValue()).setLayoutManager(new WrapLinearLayoutManager(this));
        ((RecyclerView) this.g.getValue()).setAdapter(this.k);
        ((C23556094t) this.j.getValue()).b.observe(this, new C1321704zc(new ALambdaS911S0100000_27(this, 50)));
        ((C23556094t) this.j.getValue()).a.observe(this, new C1321704zc(new ALambdaS920S0100000_36(this, 337)));
        DmtStatusView dmtStatusView = (DmtStatusView) this.f.getValue();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f113da2, R.string.__res_0x7f113da1, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 2861));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        ((ImTextTitleBar) this.e.getValue()).setTitle(R.string.__res_0x7f11437d);
        ((ImTextTitleBar) this.e.getValue()).setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xeY
            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                this.LIZ.finish();
            }
        });
        onRefresh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), KeyWordReplyActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("KeyWordReplyActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == 1) {
            onRefresh();
        }
        SceneContextTracker.pop(zPush);
    }
}
