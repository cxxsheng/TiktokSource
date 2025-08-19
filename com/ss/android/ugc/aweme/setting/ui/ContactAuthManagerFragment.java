package com.ss.android.ugc.aweme.setting.ui;

import X.C0HAM;
import X.C0W28;
import X.C0W2K;
import X.C0W32;
import X.C0W3K;
import X.C0XNL;
import X.C1146250fpE;
import X.C19343610fH;
import X.C2397761Imx;
import X.C776802tv;
import X.InterfaceC19353310gq;
import X.InterfaceC817150Vuo;
import X.InterfaceC820910W2c;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.ISettingControlItemDialog;
import com.ss.android.ugc.aweme.setting.ItemData;
import com.ss.android.ugc.aweme.setting.ab.SystemAuthSettingExplainTextSettings;
import com.ss.android.ugc.aweme.setting.ui.ContactAuthManagerFragment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS123S0101000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ContactAuthManagerFragment extends AmeBaseFragment implements View.OnClickListener, InterfaceC817150Vuo {
    public ButtonTitleBar c;
    public CommonItemView d;
    public CommonItemView e;
    public CommonItemView f;
    public NestedScrollView g;
    public final InterfaceC820910W2c h = C2397761Imx.LIZIZ.getLoadingController();
    public final List<Integer> j;
    public final CompositeDisposable k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f12284m;
    public boolean n;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/ContactAuthManagerFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ContactAuthManagerFragment";
    }

    @Override // X.InterfaceC817150Vuo
    public final void onEndBtnClick(View view) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.h.LIZJ();
        this.k.clear();
    }

    public ContactAuthManagerFragment() {
        C19343610fH c19343610fH = C19343610fH.LIZIZ;
        this.j = c19343610fH.LIZLLL().LIZLLL().LJ();
        this.k = new CompositeDisposable();
        this.f12284m = c19343610fH.LIZLLL().LIZLLL().LIZJ();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C19343610fH c19343610fH = C19343610fH.LIZIZ;
        if (c19343610fH.LIZIZ().LIZ() && !this.f12284m) {
            CommonItemView commonItemView = this.e;
            if (commonItemView != null) {
                commonItemView.setVisibility(0);
            }
        } else {
            CommonItemView commonItemView2 = this.e;
            if (commonItemView2 != null) {
                commonItemView2.setVisibility(8);
            }
        }
        int iLJIIIZ = c19343610fH.LJIIIZ();
        if (iLJIIIZ == 0) {
            iLJIIIZ = 3;
        }
        this.l = iLJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactAuthManagerFragment, upload frequency, current=");
        sb.append(this.l);
        RelationLog.i("relation_contact", StringBuilderCache.release(sb));
        wV(this.l);
    }

    @Override // X.InterfaceC817150Vuo
    public final void onBackClick(View view) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.h.LIZIZ(getContext());
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            uV(this, view);
        } else {
            OperateMonitor.onClick(view, ContactAuthManagerFragment.class.getName());
            uV(this, view);
        }
    }

    public final void vV(final int i) {
        Disposable disposableSubscribe = Observable.fromCallable(new Callable() { // from class: X.0W2q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C2397761Imx.LIZIZ.setPushSettingItem("contact_upload_frequency", i);
            }
        }).map(new AFunctionS452S0100000_19((Function1) AFLambdaS362S0000000_9.get$arr$(332), 29)).onErrorReturnItem(Boolean.FALSE).doOnSubscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 583), 209)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS123S0101000_19(this, i, 5), 209));
        if (disposableSubscribe != null) {
            this.k.add(disposableSubscribe);
        }
    }

    public final void wV(int i) {
        if (i != -1024) {
            if (i != -1) {
                CommonItemView commonItemView = this.e;
                if (commonItemView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append(" 天");
                    commonItemView.setRightText(StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            CommonItemView commonItemView2 = this.e;
            if (commonItemView2 == null) {
                return;
            }
            commonItemView2.setRightText(getString(R.string.__res_0x7f117e76));
            return;
        }
        CommonItemView commonItemView3 = this.e;
        if (commonItemView3 != null) {
            commonItemView3.setRightText(null);
        }
        C0W28.LIZJ("contact_privacy_setting", "contact_upload_frequency");
        C0W28.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (ButtonTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zub);
        this.d = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mes);
        this.e = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.md__res_0x7f0a53d7);
        CommonItemView commonItemView = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l_t);
        Intent intent = null;
        if (commonItemView != null) {
            if (C19343610fH.LIZIZ.LIZLLL().LIZ()) {
                commonItemView.setLeftTextOnly(getString(R.string.__res_0x7f117e7f));
            }
        } else {
            commonItemView = null;
        }
        this.f = commonItemView;
        this.g = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eye);
        ButtonTitleBar buttonTitleBar = this.c;
        if (buttonTitleBar != null) {
            buttonTitleBar.setTitle(R.string.__res_0x7f117e7e);
        }
        ButtonTitleBar buttonTitleBar2 = this.c;
        if (buttonTitleBar2 != null) {
            buttonTitleBar2.setOnTitleBarClickListener(this);
        }
        CommonItemView commonItemView2 = this.d;
        if (commonItemView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView2, this);
        }
        CommonItemView commonItemView3 = this.e;
        if (commonItemView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView3, this);
        }
        CommonItemView commonItemView4 = this.f;
        if (commonItemView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView4, this);
        }
        if (!this.n) {
            this.n = true;
            C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
            NestedScrollView nestedScrollView = this.g;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                intent = activity.getIntent();
            }
            c2397761Imx.landingFromSearch(this, nestedScrollView, intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void uV(final ContactAuthManagerFragment contactAuthManagerFragment, View view) {
        Integer numValueOf;
        FragmentActivity activity;
        Context context;
        int i;
        String strLIZJ;
        FragmentActivity activity2;
        Dialog dialog;
        String simpleName = null;
        if (!contactAuthManagerFragment.h.isLoading()) {
            if (view != null) {
                numValueOf = Integer.valueOf(view.getId());
            } else {
                numValueOf = null;
            }
            if (numValueOf != null && numValueOf.intValue() == R.id.mes) {
                TrackerAttributionWrapper.LIZLLL("sync_contact_list", "com.ss.android.ugc.aweme.setting.ui.ContactAuthManagerFragment", "com.ss.android.ugc.aweme.setting.ui.ContactAuthManagerFragment", "com_ss_android_ugc_aweme_setting_ui_ContactAuthManagerFragment__onClick$___twin___", "(Landroid/view/View;)V", "0");
                Activity activity3 = contactAuthManagerFragment.getActivity();
                if (activity3 == null) {
                    activity3 = ActivityStack.getTopActivity();
                }
                C0W3K c0w3kLIZIZ = C19343610fH.LIZIZ.LIZIZ();
                Intrinsics.checkNotNull(activity3);
                TokenCert tokenCertWith = TokenCert.Companion.with("bpea-contact_request_permission_when_sync_data_in_setting_page");
                C1146250fpE c1146250fpE = new C1146250fpE();
                c1146250fpE.LIZJ("contact_privacy_setting");
                c1146250fpE.LJ("default");
                C0W32 c0w32 = new C0W32(activity3, tokenCertWith, c1146250fpE.LIZ());
                c0w32.LIZLLL = 2;
                c0w32.LJFF = true;
                c0w32.LJI = false;
                c0w32.LJ = new InterfaceC19353310gq() { // from class: X.0W3b
                    @Override // X.InterfaceC19353310gq
                    public final void onFail() {
                    }

                    @Override // X.InterfaceC19353310gq
                    public final void onSuccess() {
                        CommonItemView commonItemView;
                        ContactAuthManagerFragment contactAuthManagerFragment2 = this.LIZ;
                        contactAuthManagerFragment2.getClass();
                        InterfaceC1161740gED interfaceC1161740gEDLJIILJJIL = C19343610fH.LIZIZ.LJIILJJIL();
                        C821170W3c c821170W3c = new C821170W3c();
                        c821170W3c.LIZ = true;
                        c821170W3c.LIZIZ = 3;
                        c821170W3c.LIZJ = "contact_privacy_setting";
                        c821170W3c.LIZLLL = new ALambdaS850S0100000_19(contactAuthManagerFragment2, 564);
                        c821170W3c.LJ = new ALambdaS903S0100000_19(contactAuthManagerFragment2, 585);
                        c821170W3c.LJFF = new ALambdaS850S0100000_19(contactAuthManagerFragment2, 565);
                        interfaceC1161740gEDLJIILJJIL.LIZ(new C821200W3f(c821170W3c));
                        ContactAuthManagerFragment contactAuthManagerFragment3 = this.LIZ;
                        if (!contactAuthManagerFragment3.f12284m && (commonItemView = contactAuthManagerFragment3.e) != null) {
                            commonItemView.setVisibility(0);
                        }
                    }
                };
                c0w3kLIZIZ.LJI(c0w32.LIZ());
            } else if (numValueOf != null) {
                if (numValueOf.intValue() == R.id.md__res_0x7f0a53d7) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "contact_privacy_setting");
                    eventMapBuilderNewBuilder.appendParam("event_type", "show");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("set_sync_period", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.ContactAuthManagerFragment", "com.ss.android.ugc.aweme.setting.ui.ContactAuthManagerFragment", "com_ss_android_ugc_aweme_setting_ui_ContactAuthManagerFragment__onClick$___twin___", "(Landroid/view/View;)V", "0");
                    if (contactAuthManagerFragment.getActivity() != null && ((activity2 = contactAuthManagerFragment.getActivity()) == null || !activity2.isFinishing())) {
                        if (contactAuthManagerFragment.l == -1024) {
                            C0W28.LIZ("contact_privacy_setting", "contact_upload_frequency");
                            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                            Context context2 = contactAuthManagerFragment.getContext();
                            if (context2 == null) {
                                context2 = AppContextManager.INSTANCE.getApplicationContext();
                            }
                            DuxToastV2.makeShowSystemToast$default(duxToastV2, context2, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
                        } else {
                            ArrayList arrayList = new ArrayList();
                            FragmentActivity activity4 = contactAuthManagerFragment.getActivity();
                            if (activity4 != null) {
                                simpleName = null;
                                final ISettingControlItemDialog iSettingControlItemDialogCreateSettingControlItemDialog = C2397761Imx.LIZIZ.createSettingControlItemDialog(activity4, contactAuthManagerFragment.l, arrayList, null, null, null);
                                String string = contactAuthManagerFragment.getString(R.string.__res_0x7f117e6e);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                iSettingControlItemDialogCreateSettingControlItemDialog.setHeader(string);
                                final FragmentActivity fragmentActivityRequireActivity = contactAuthManagerFragment.requireActivity();
                                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.setting.ui.ContactAuthManagerFragment$setDialogItemData$onItemClickListener$1
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        ViewEventTracker.onViewClick(view2);
                                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                            LIZ(this, view2);
                                        } else {
                                            OperateMonitor.onClick(view2, ContactAuthManagerFragment$setDialogItemData$onItemClickListener$1.class.getName());
                                            LIZ(this, view2);
                                        }
                                    }

                                    public static void LIZ(ContactAuthManagerFragment$setDialogItemData$onItemClickListener$1 contactAuthManagerFragment$setDialogItemData$onItemClickListener$1, View view2) {
                                        Dialog dialog2;
                                        String simpleName2 = null;
                                        if (!contactAuthManagerFragment$setDialogItemData$onItemClickListener$1.a.h.isLoading()) {
                                            Object obj = iSettingControlItemDialogCreateSettingControlItemDialog;
                                            if ((obj instanceof Dialog) && (dialog2 = (Dialog) obj) != null) {
                                                dialog2.dismiss();
                                            }
                                            if (view2.getId() == -1) {
                                                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                                eventMapBuilderNewBuilder2.appendParam("enter_from", "contact_privacy_setting");
                                                eventMapBuilderNewBuilder2.appendParam("event_type", "click");
                                                eventMapBuilderNewBuilder2.appendParam("sync_period", "pause_sync");
                                                TrackerAttributionWrapper.mobClickHelperOnEventV3("set_sync_period", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.setting.ui.ContactAuthManagerFragment", "com.ss.android.ugc.aweme.setting.ui.ContactAuthManagerFragment$setDialogItemData$onItemClickListener$1", "com_ss_android_ugc_aweme_setting_ui_ContactAuthManagerFragment$setDialogItemData$onItemClickListener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                                                ContactAuthManagerFragment contactAuthManagerFragment2 = contactAuthManagerFragment$setDialogItemData$onItemClickListener$1.a;
                                                if (contactAuthManagerFragment2.l == -1) {
                                                    contactAuthManagerFragment2.vV(view2.getId());
                                                } else {
                                                    C0W2K c0w2k = new C0W2K(fragmentActivityRequireActivity);
                                                    String string2 = fragmentActivityRequireActivity.getString(R.string.__res_0x7f117de3);
                                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                                    c0w2k.LIZIZ(string2);
                                                    String string3 = fragmentActivityRequireActivity.getString(R.string.__res_0x7f117de2);
                                                    if (string3 != null) {
                                                        c0w2k.LIZJ = string3;
                                                    }
                                                    c0w2k.LJI = R.drawable.__res_0x7f085855;
                                                    String string4 = fragmentActivityRequireActivity.getString(R.string.__res_0x7f117baf);
                                                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                                    c0w2k.LIZLLL = string4;
                                                    c0w2k.LJFF = new ALambdaS492S0200000_19(contactAuthManagerFragment$setDialogItemData$onItemClickListener$1.a, view2, 103);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c0w2k.LIZ());
                                                }
                                            } else {
                                                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                                                eventMapBuilderNewBuilder3.appendParam("enter_from", "contact_privacy_setting");
                                                eventMapBuilderNewBuilder3.appendParam("event_type", "click");
                                                eventMapBuilderNewBuilder3.appendParam("sync_period", view2.getId() + "_days");
                                                TrackerAttributionWrapper.mobClickHelperOnEventV3("set_sync_period", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.setting.ui.ContactAuthManagerFragment", "com.ss.android.ugc.aweme.setting.ui.ContactAuthManagerFragment$setDialogItemData$onItemClickListener$1", "com_ss_android_ugc_aweme_setting_ui_ContactAuthManagerFragment$setDialogItemData$onItemClickListener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                                                contactAuthManagerFragment$setDialogItemData$onItemClickListener$1.a.vV(view2.getId());
                                            }
                                        }
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                String strLIZ = v2.LIZ();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(System.currentTimeMillis());
                                                sb.append(",2,");
                                                sb.append(contactAuthManagerFragment$setDialogItemData$onItemClickListener$1.toString());
                                                sb.append(',');
                                                if (view2 != null) {
                                                    simpleName2 = view2.getClass().getSimpleName();
                                                }
                                                sb.append(simpleName2);
                                                sb.append(',');
                                                sb.append(strLIZ);
                                                C0XNL.LIZJ.LIZ(sb.toString());
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.ContactAuthManagerFragment$setDialogItemData$onItemClickListener$1", "com_ss_android_ugc_aweme_setting_ui_ContactAuthManagerFragment$setDialogItemData$onItemClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                };
                                Iterator<T> it = contactAuthManagerFragment.j.iterator();
                                while (it.hasNext()) {
                                    int iIntValue = ((Number) it.next()).intValue();
                                    ItemData.Builder builder = new ItemData.Builder();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(iIntValue);
                                    sb.append((char) 22825);
                                    builder.withTitle(StringBuilderCache.release(sb));
                                    builder.withViewId(iIntValue);
                                    builder.withItemValue(iIntValue);
                                    builder.withItemOnClickListener(onClickListener);
                                    arrayList.add(builder.build());
                                }
                                ItemData.Builder builder2 = new ItemData.Builder();
                                String string2 = contactAuthManagerFragment.getString(R.string.__res_0x7f117e76);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                builder2.withTitle(string2);
                                builder2.withViewId(-1);
                                builder2.withItemValue(-1);
                                builder2.withItemOnClickListener(onClickListener);
                                arrayList.add(builder2.build());
                                if ((iSettingControlItemDialogCreateSettingControlItemDialog instanceof Dialog) && (dialog = (Dialog) iSettingControlItemDialogCreateSettingControlItemDialog) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                                }
                            }
                        }
                    }
                } else if (numValueOf.intValue() == R.id.l_t) {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("enter_from", "contact_privacy_setting");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_contact_privacy", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.setting.ui.ContactAuthManagerFragment", "com.ss.android.ugc.aweme.setting.ui.ContactAuthManagerFragment", "com_ss_android_ugc_aweme_setting_ui_ContactAuthManagerFragment__onClick$___twin___", "(Landroid/view/View;)V", "0");
                    if (!C776802tv.LIZ()) {
                        C0HAM.LJFF(contactAuthManagerFragment.requireActivity());
                    } else if (contactAuthManagerFragment.getActivity() != null && (((activity = contactAuthManagerFragment.getActivity()) == null || !activity.isFinishing()) && (context = contactAuthManagerFragment.getContext()) != null)) {
                        C0W2K c0w2k = new C0W2K(context);
                        C19343610fH c19343610fH = C19343610fH.LIZIZ;
                        if (c19343610fH.LIZLLL().LIZ()) {
                            i = R.string.__res_0x7f117e7f;
                        } else {
                            i = R.string.__res_0x7f117e7e;
                        }
                        String string3 = contactAuthManagerFragment.getString(i);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        c0w2k.LIZIZ(string3);
                        if (c19343610fH.LIZLLL().LIZ() && c19343610fH.LIZIZ().LIZLLL() == 1) {
                            strLIZJ = SystemAuthSettingExplainTextSettings.LIZ().LJFF();
                            if (strLIZJ == null) {
                                strLIZJ = "开启后，可以帮助你和通讯录中的朋友在抖音找到彼此。";
                            }
                        } else {
                            strLIZJ = SystemAuthSettingExplainTextSettings.LIZ().LIZJ();
                            if (strLIZJ == null) {
                                strLIZJ = "关闭后，将无法为你推荐通讯录好友。";
                            }
                        }
                        c0w2k.LIZJ = strLIZJ;
                        String string4 = contactAuthManagerFragment.getString(R.string.__res_0x7f117efd);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        c0w2k.LIZLLL = string4;
                        c0w2k.LJI = R.drawable.__res_0x7f08584f;
                        c0w2k.LJFF = new ALambdaS903S0100000_19(contactAuthManagerFragment, 584);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(c0w2k.LIZ());
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(contactAuthManagerFragment.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.ContactAuthManagerFragment", "com_ss_android_ugc_aweme_setting_ui_ContactAuthManagerFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32db, viewGroup, false);
    }
}
