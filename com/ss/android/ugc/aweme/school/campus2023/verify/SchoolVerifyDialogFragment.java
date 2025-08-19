package com.ss.android.ugc.aweme.school.campus2023.verify;

import X.C0XNL;
import X.C1078390e3m;
import X.C1080620e7N;
import X.C1080630e7O;
import X.C1080650e7Q;
import X.C1153140g0L;
import X.C1153150g0M;
import X.C1153170g0O;
import X.C1313404yH;
import X.C1425805bJ;
import X.C1EDE;
import Y.ACListenerS26S0300000_25;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.school.api.SchoolApi;
import com.ss.android.ugc.aweme.school.model.SchoolAuthResponse;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS343S0300000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS601S0200000_25;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SchoolVerifyDialogFragment extends DuxBasicPanelFragment {
    public static final C1080630e7O Companion = new Object() { // from class: X.0e7O
    };
    public VerifySchoolButton submitButton;
    public final Lazy vm$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 375));

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/school/campus2023/verify/SchoolVerifyDialogFragment";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SchoolVerifyDialogFragment";
    }

    public final C1153140g0L getVm() {
        return (C1153140g0L) this.vm$delegate.getValue();
    }

    public final String getSchoolId() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return C1078390e3m.LIZ(activity).getSchoolId();
        }
        return null;
    }

    public final String getSchoolName() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return C1078390e3m.LIZ(activity).getSchoolName();
        }
        return null;
    }

    public final void switchToPermission() {
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_right);
        C1425805bJ c1425805bJ = new C1425805bJ();
        C1153140g0L vm = getVm();
        if (vm != null) {
            vm.a = new ALambdaS498S0200000_25(this, c1425805bJ, 47);
        }
        fragmentTransactionBeginTransaction.add(R.id.ygr, c1425805bJ);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        C1153140g0L vm2 = getVm();
        if (vm2 != null) {
            vm2.c = "location";
        }
    }

    public final void dismissWithMob(String str) {
        C1153140g0L vm = getVm();
        if (vm != null) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            vm.e = str;
        }
        dismissAllowingStateLoss();
    }

    private final void fetchDefaultSchool(final Function2<? super String, ? super String, Unit> function2) {
        boolean zLIZ;
        SchoolApi schoolApi = C1080620e7N.LIZ;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            zLIZ = AwemePermissionUtils.LIZ(activity, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"});
        } else {
            zLIZ = false;
        }
        C1080620e7N.LIZIZ(zLIZ).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS890S0100000_6(function2, (Function2<? super Boolean, ? super String, Unit>) 704), 105), new AConsumerS112S0100000_25((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment$fetchDefaultSchool$disposable$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                function2.invoke("", "");
                return Unit.INSTANCE;
            }
        }, 105));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        BasicPanelDefaultHeader basicPanelDefaultHeader;
        super.onCreate(bundle);
        Context context = getContext();
        if (context != null) {
            basicPanelDefaultHeader = new BasicPanelDefaultHeader(context, null, null, false, false, 30, null);
            BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, "", null, null, 6, null);
            basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 3652));
        } else {
            basicPanelDefaultHeader = null;
        }
        setPanelHeader(basicPanelDefaultHeader);
        setFloatHeader(true);
        setFixedPanelHeight(true);
        setOutsideClickListener(new ACListenerS40S0100000_2(this, 3653));
        setBottomSheetCallbacks(CollectionsKt__CollectionsJVMKt.listOf(new C1EDE() { // from class: X.0g0N
            @Override // X.C1EDE
            public final void LIZJ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.C1EDE
            public final void LIZLLL(View bottomSheet, int i) {
                C1153140g0L vm;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i == 5 && (vm = this.a.getVm()) != null) {
                    vm.e = "slide";
                }
            }
        }));
    }

    public final void reportShowDialog(String str) {
        String str2;
        C1153150g0M c1153150g0M;
        Integer num;
        C1153150g0M c1153150g0M2;
        C1153150g0M c1153150g0M3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1153140g0L vm = getVm();
        String str3 = null;
        if (vm != null && (c1153150g0M3 = vm.f) != null) {
            str2 = c1153150g0M3.LIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        C1153140g0L vm2 = getVm();
        if (vm2 != null && (c1153150g0M2 = vm2.f) != null) {
            str3 = c1153150g0M2.LIZIZ;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str3);
        eventMapBuilderNewBuilder.appendParam("school_detail_id", getSchoolId());
        eventMapBuilderNewBuilder.appendParam("school_detail_name", getSchoolName());
        C1153140g0L vm3 = getVm();
        if (vm3 != null && (c1153150g0M = vm3.f) != null && (num = c1153150g0M.LIZLLL) != null) {
            eventMapBuilderNewBuilder.appendParam("relation_tag", num.intValue());
        }
        if (str == null) {
            str = "empty";
        }
        eventMapBuilderNewBuilder.appendParam("school_source", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("school_selection_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment", "com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment", "reportShowDialog", "(Ljava/lang/String;)V", "0");
    }

    private final void initView(View view) {
        C1153150g0M c1153150g0M;
        MutableLiveData<String> mutableLiveData;
        String str;
        C1153150g0M c1153150g0M2;
        final VerifySchoolButton verifySchoolButton = (VerifySchoolButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cce);
        this.submitButton = verifySchoolButton;
        if (verifySchoolButton != null) {
            C1153140g0L vm = getVm();
            if (vm == null || (c1153150g0M2 = vm.f) == null || (str = c1153150g0M2.LJ) == null) {
                str = "";
            }
            verifySchoolButton.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(verifySchoolButton, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment$initView$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, SchoolVerifyDialogFragment$initView$1$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(SchoolVerifyDialogFragment$initView$1$1 schoolVerifyDialogFragment$initView$1$1, View view2) {
                    String simpleName;
                    schoolVerifyDialogFragment$initView$1$1.getClass();
                    if (!NoDoubleClickUtils.LIZ(view2, 500L) && !verifySchoolButton.getLoading()) {
                        VerifySchoolButton verifySchoolButton2 = verifySchoolButton;
                        verifySchoolButton2.z = verifySchoolButton2.getIcon();
                        RotatingDrawable rotatingDrawable = new RotatingDrawable(ContextCompat.getDrawable(verifySchoolButton2.getContext(), R.drawable.__res_0x7f0816c3));
                        rotatingDrawable.start();
                        verifySchoolButton2.y = verifySchoolButton2.getText();
                        verifySchoolButton2.setText("确认中");
                        verifySchoolButton2.setIcon(rotatingDrawable);
                        verifySchoolButton2.A = true;
                        C1153170g0O c1153170g0O = new C1153170g0O();
                        c1153170g0O.LIZ = SystemClock.elapsedRealtime();
                        if (!C1080650e7Q.LIZ().getNeedLocation()) {
                            this.submitSchoolInfo(true, c1153170g0O);
                        } else {
                            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
                            if (companion.isLocationServiceEnabled() && AwemePermissionUtils.LIZ(this.getContext(), new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})) {
                                final ALambdaS601S0200000_25 aLambdaS601S0200000_25 = new ALambdaS601S0200000_25(this, c1153170g0O, 14);
                                SimpleLocationHelper instance = companion.getINSTANCE();
                                TokenCert tokenCertWith = TokenCert.Companion.with("bpea-friends_school_info_verify_use_cache_first");
                                tokenCertWith.auth("wwac");
                                instance.tryToLocate(tokenCertWith, new LocationCallback() { // from class: X.0g0P
                                    @Override // com.ss.android.ugc.aweme.location.LocationCallback
                                    public final void onLocationError(LocationException locationException) {
                                        Intrinsics.checkNotNullParameter(locationException, "locationException");
                                        aLambdaS601S0200000_25.invoke(Boolean.FALSE, Float.valueOf(0.0f));
                                    }

                                    @Override // com.ss.android.ugc.aweme.location.LocationCallback
                                    public final void onLocationSuccess(LocationResult locationResult) {
                                        if (locationResult != null) {
                                            final Function2<Boolean, Float, Unit> callback = aLambdaS601S0200000_25;
                                            if (locationResult.isFromCache() && (C802830VUo.LIZ() * 1000) - locationResult.getLocationServerTime() >= C1080650e7Q.LIZ().getLocationExpireInterval() * 1000) {
                                                Intrinsics.checkNotNullParameter(callback, "callback");
                                                SimpleLocationHelper instance2 = SimpleLocationHelper.Companion.getINSTANCE();
                                                TokenCert tokenCertWith2 = TokenCert.Companion.with("bpea-friends_school_info_verify_request_location");
                                                tokenCertWith2.auth("sktk");
                                                instance2.tryToLocate(tokenCertWith2, new LocationCallback() { // from class: X.0KeT
                                                    @Override // com.ss.android.ugc.aweme.location.LocationCallback
                                                    public final void onLocationError(LocationException locationException) {
                                                        Intrinsics.checkNotNullParameter(locationException, "locationException");
                                                        callback.invoke(Boolean.FALSE, Float.valueOf(0.0f));
                                                    }

                                                    @Override // com.ss.android.ugc.aweme.location.LocationCallback
                                                    public final void onLocationSuccess(LocationResult locationResult2) {
                                                        boolean z;
                                                        float accuracy;
                                                        Function2<Boolean, Float, Unit> function2 = callback;
                                                        if (locationResult2 != null) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        Boolean boolValueOf = Boolean.valueOf(z);
                                                        if (locationResult2 != null) {
                                                            accuracy = locationResult2.getAccuracy();
                                                        } else {
                                                            accuracy = 0.0f;
                                                        }
                                                        function2.invoke(boolValueOf, Float.valueOf(accuracy));
                                                    }
                                                });
                                                return;
                                            }
                                            callback.invoke(Boolean.TRUE, Float.valueOf(locationResult.getAccuracy()));
                                            return;
                                        }
                                        aLambdaS601S0200000_25.invoke(Boolean.FALSE, Float.valueOf(0.0f));
                                    }
                                });
                            } else {
                                this.switchToPermission();
                            }
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(schoolVerifyDialogFragment$initView$1$1.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.cam21.ver.SchoolVerifyDialogFragment$initView$1$1", "com_ss_android_ugc_aweme_school_campus2023_verify_SchoolVerifyDialogFragment$initView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        C1153140g0L vm2 = getVm();
        if (vm2 != null && (mutableLiveData = vm2.b) != null) {
            mutableLiveData.observe(this, new C1313404yH(new ALambdaS909S0100000_25(this, 177)));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1xj_res_0x7f0ab576);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1xk_res_0x7f0ab577);
        setDefaultSchool(textView, textView2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dnp);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS26S0300000_25(textView, textView2, this, 2));
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1xl_res_0x7f0ab578);
        C1153140g0L vm3 = getVm();
        if (vm3 != null && (c1153150g0M = vm3.f) != null && c1153150g0M.LIZJ) {
            textView3.setText(R.string.__res_0x7f11bc43);
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        String str;
        String str2;
        Integer num;
        String str3;
        String str4;
        String str5;
        C1153150g0M c1153150g0M;
        C1153150g0M c1153150g0M2;
        C1153150g0M c1153150g0M3;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1153140g0L vm = getVm();
        if (vm != null && (c1153150g0M3 = vm.f) != null) {
            str = c1153150g0M3.LIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        C1153140g0L vm2 = getVm();
        if (vm2 != null && (c1153150g0M2 = vm2.f) != null) {
            str2 = c1153150g0M2.LIZIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        C1153140g0L vm3 = getVm();
        if (vm3 != null && (c1153150g0M = vm3.f) != null) {
            num = c1153150g0M.LIZLLL;
        } else {
            num = null;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", num);
        eventMapBuilderNewBuilder.appendParam("school_detail_id", getSchoolId());
        eventMapBuilderNewBuilder.appendParam("school_detail_name", getSchoolName());
        C1153140g0L vm4 = getVm();
        if (vm4 != null) {
            str3 = vm4.c;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("panel_type", str3);
        C1153140g0L vm5 = getVm();
        if (vm5 != null) {
            str4 = vm5.d;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("school_source", str4);
        C1153140g0L vm6 = getVm();
        if (vm6 != null) {
            str5 = vm6.e;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("close_method", str5);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_selection_panel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment", "com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment", "onDismiss", "(Landroid/content/DialogInterface;)V", "0");
        C1153140g0L vm7 = getVm();
        if (vm7 != null) {
            vm7.a = null;
            vm7.c = "school";
            vm7.b = new MutableLiveData<>("");
            vm7.d = "empty";
            vm7.e = "finish";
            vm7.f = null;
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    private final void setDefaultSchool(TextView textView, TextView textView2) {
        MutableLiveData<String> mutableLiveData;
        String str = AccountProxyService.userService().getCurUser().schoolName;
        if (!TextUtils.isEmpty(str)) {
            if (textView != null) {
                textView.setText(str);
                textView.requestLayout();
            }
            if (textView2 != null) {
                textView2.setText("(来自个人资料)");
            }
            C1153140g0L vm = getVm();
            if (vm != null && (mutableLiveData = vm.b) != null) {
                if (str == null) {
                    str = "";
                }
                mutableLiveData.postValue(str);
            }
            C1153140g0L vm2 = getVm();
            if (vm2 != null) {
                vm2.d = "self_info";
            }
            reportShowDialog("self_info");
            return;
        }
        fetchDefaultSchool(new ALambdaS343S0300000_25(textView2, this, textView, 4));
    }

    public final void submitSchoolInfo(boolean z, C1153170g0O c1153170g0O) {
        MutableLiveData<String> mutableLiveData;
        String value;
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            Context context = getContext();
            if (context != null) {
                DuxToast.showText(context, R.string.__res_0x7f11134a);
            }
            VerifySchoolButton verifySchoolButton = this.submitButton;
            if (verifySchoolButton != null) {
                verifySchoolButton.LJFF();
                return;
            }
            return;
        }
        C1153140g0L vm = getVm();
        if (vm != null && (mutableLiveData = vm.b) != null && (value = mutableLiveData.getValue()) != null && !TextUtils.isEmpty(value)) {
            SchoolApi schoolApi = C1080620e7N.LIZ;
            Observable<SchoolAuthResponse> observableObserveOn = C1080620e7N.LIZ.verifySchool(AwemePermissionUtils.LIZ(getContext(), new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}), value, z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            observableObserveOn.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(this, c1153170g0O, 45), 105), new AConsumerS112S0100000_25((Function1) new ALambdaS498S0200000_25(this, c1153170g0O, 46), 105));
            return;
        }
        VerifySchoolButton verifySchoolButton2 = this.submitButton;
        if (verifySchoolButton2 != null) {
            verifySchoolButton2.LJFF();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4586, viewGroup, false);
    }

    public final void reportLocationTracking(boolean z, long j, float f) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("success", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("location_accuracy", Float.valueOf(f));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("campus_location_fetch_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment", "com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment", "reportLocationTracking", "(ZJF)V", "0");
    }

    public final void reportVerifyTracking(boolean z, long j, Boolean bool, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("success", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        if (bool != null) {
            eventMapBuilderNewBuilder.appendParam("is_fake_auth", bool.booleanValue() ? 1 : 0);
        }
        if (str != null) {
            eventMapBuilderNewBuilder.appendParam("university_name", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("new_school_verfiy_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment", "com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment", "reportVerifyTracking", "(ZJLjava/lang/Boolean;Ljava/lang/String;)V", "0");
    }
}
