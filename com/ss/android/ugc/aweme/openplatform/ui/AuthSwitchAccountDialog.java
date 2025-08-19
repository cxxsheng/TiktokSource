package com.ss.android.ugc.aweme.openplatform.ui;

import X.C1254790ieI;
import X.C1273304ro;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C809700Vin;
import Y.AConsumerS106S0100000_19;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.openplatform.entity.SwitchUserInfo;
import com.ss.android.ugc.aweme.openplatform.ui.SwitchAccountDataProvider;
import com.ss.android.ugc.aweme.openplatform.ui.adapter.AuthSwitchAccountItemDecoration;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS293S0300000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class AuthSwitchAccountDialog extends BottomSheetDialog {
    public final Lazy adapter$delegate;
    public final AuthLevelViewModel authLevelViewModel;
    public final SwitchAccountDataProvider dataProvider;
    public List<String> userIds;

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.dataProvider.LIZJ.set(true);
    }

    public final C809700Vin getAdapter() {
        return (C809700Vin) this.adapter$delegate.getValue();
    }

    private final boolean hasOngoingVideoPublish() {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().isPublishing();
    }

    public final void updateAllUserIds() {
        List<String> listAllUidList = AccountProxyService.userService().allUidList();
        Intrinsics.checkNotNullExpressionValue(listAllUidList, "allUidList(...)");
        this.userIds = listAllUidList;
        if (listAllUidList.size() > 6) {
            this.userIds = this.userIds.subList(0, 6);
        }
    }

    private final void initView() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        ((RecyclerView) findViewById(R.id.recycler_view)).setAdapter(getAdapter());
        ((RecyclerView) findViewById(R.id.recycler_view)).setLayoutManager(linearLayoutManager);
        ((RecyclerView) findViewById(R.id.recycler_view)).addItemDecoration(new AuthSwitchAccountItemDecoration());
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_openplatform_ui_AuthSwitchAccountDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        updateAllUserIds();
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null) {
            authLevelViewModel.yl1("aweme_auth_switch_notify", new ALambdaS903S0100000_19(this, 530), true);
        }
        final SwitchAccountDataProvider switchAccountDataProvider = this.dataProvider;
        switchAccountDataProvider.LIZJ.set(false);
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0Vik
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                if (!switchAccountDataProvider.LIZJ.get()) {
                    final SwitchAccountDataProvider switchAccountDataProvider2 = switchAccountDataProvider;
                    switchAccountDataProvider2.getClass();
                    List<String> listAllUidList = AccountProxyService.userService().allUidList();
                    Intrinsics.checkNotNullExpressionValue(listAllUidList, "allUidList(...)");
                    switchAccountDataProvider2.LIZLLL = listAllUidList;
                    if (listAllUidList.size() > 6) {
                        switchAccountDataProvider2.LIZLLL = switchAccountDataProvider2.LIZLLL.subList(0, 6);
                    }
                    List<String> list = switchAccountDataProvider2.LIZLLL;
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        C801500VPl c801500VPlFindSignificanUserInfo = AccountProxyService.userService().findSignificanUserInfo((String) it.next());
                        if (c801500VPlFindSignificanUserInfo != null) {
                            arrayList.add(c801500VPlFindSignificanUserInfo);
                        }
                    }
                    final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                    if (mutableList.size() == 1) {
                        Observable.create(C024D.LIZ).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(new ALambdaS293S0300000_19(switchAccountDataProvider2, (SwitchAccountDataProvider) mutableList, (List<C801500VPl>) AccountProxyService.userService().getCurUser(), (User) 11), (Function0<? extends ArrayList<C0A26>>) 531), 179));
                    }
                    if (!switchAccountDataProvider2.LIZJ.get()) {
                        final ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                        Iterator it2 = mutableList.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((C801500VPl) it2.next()).LJII());
                        }
                        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0VcS
                            @Override // io.reactivex.SingleOnSubscribe
                            public final void subscribe(final SingleEmitter<C809740Vir> emitter) {
                                Intrinsics.checkNotNullParameter(emitter, "emitter");
                                BDAccountDelegate.getCommonRequestProxy().LJI("/passport/account/list/", new HashMap(), new AbsApiCall<CommonRequestResponse>() { // from class: X.0VcR
                                    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                                    public final void onResponse(BaseApiResponse baseApiResponse) {
                                        JSONObject jSONObject = null;
                                        if (baseApiResponse != null) {
                                            try {
                                                jSONObject = baseApiResponse.result;
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.n.PassportAuthApi$getAccountList$1$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                            }
                                        }
                                        C809740Vir c809740Vir = (C809740Vir) GsonUtil.fromJson(String.valueOf(jSONObject), C809740Vir.class);
                                        if (c809740Vir != null) {
                                            emitter.onSuccess(c809740Vir);
                                            return;
                                        }
                                        emitter.onError(new Exception("parse response error"));
                                    }
                                });
                            }
                        });
                        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
                        singleCreate.observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new SingleObserver<C809740Vir>() { // from class: X.0Vim
                            @Override // io.reactivex.SingleObserver
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onError(Throwable e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("getAccountList failed ");
                                sb.append(e);
                                C535900KtF.LIZJ("AUTH_SwitchAccountDataProvider", StringBuilderCache.release(sb), null);
                                SwitchAccountDataProvider switchAccountDataProvider3 = switchAccountDataProvider2;
                                List<C801500VPl> list2 = mutableList;
                                switchAccountDataProvider3.getClass();
                                Observable.create(C024D.LIZ).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(new ALambdaS544S0200000_19((List) list2, (List<C801500VPl>) switchAccountDataProvider3, (SwitchAccountDataProvider) 80), (Function0<? extends ArrayList<C0A26>>) 531), 179));
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSuccess(C809740Vir c809740Vir) {
                                List<SwitchUserInfo> listLIZJ;
                                String secUserId;
                                SwitchUserInfo switchUserInfo;
                                Integer numValueOf;
                                String strLIZ;
                                C809740Vir resp = c809740Vir;
                                Intrinsics.checkNotNullParameter(resp, "resp");
                                if (!Intrinsics.areEqual(resp.LIZIZ(), "success")) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("getAccountList fail: error_code: ");
                                    C809730Viq c809730ViqLIZ = resp.LIZ();
                                    if (c809730ViqLIZ != null) {
                                        numValueOf = Integer.valueOf(c809730ViqLIZ.LIZIZ());
                                    } else {
                                        numValueOf = null;
                                    }
                                    sb.append(numValueOf);
                                    sb.append(" error_msg: ");
                                    C809730Viq c809730ViqLIZ2 = resp.LIZ();
                                    if (c809730ViqLIZ2 != null) {
                                        strLIZ = c809730ViqLIZ2.LIZ();
                                    } else {
                                        strLIZ = null;
                                    }
                                    sb.append(strLIZ);
                                    C535900KtF.LIZJ("AUTH_SwitchAccountDataProvider", StringBuilderCache.release(sb), null);
                                    return;
                                }
                                C809730Viq c809730ViqLIZ3 = resp.LIZ();
                                if (c809730ViqLIZ3 == null || (listLIZJ = c809730ViqLIZ3.LIZJ()) == null) {
                                    return;
                                }
                                List<String> list2 = arrayList2;
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj : listLIZJ) {
                                    if (CollectionsKt___CollectionsKt.contains(list2, ((SwitchUserInfo) obj).getSecUserId())) {
                                        arrayList3.add(obj);
                                    }
                                }
                                if (arrayList3.isEmpty()) {
                                    return;
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10)), 16));
                                Iterator it3 = arrayList3.iterator();
                                while (it3.hasNext()) {
                                    Object next = it3.next();
                                    linkedHashMap.put(((SwitchUserInfo) next).getSecUserId(), next);
                                }
                                List<C801500VPl> list3 = mutableList;
                                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                                for (C801500VPl c801500VPl : list3) {
                                    SwitchUserInfo switchUserInfo2 = (SwitchUserInfo) linkedHashMap.get(c801500VPl.LJII());
                                    if (switchUserInfo2 == null) {
                                        SwitchUserInfo.Companion.getClass();
                                        switchUserInfo = C809720Vip.LIZ(c801500VPl);
                                    } else {
                                        String strLJIIIZ = c801500VPl.LJIIIZ();
                                        String secUserId2 = switchUserInfo2.getSecUserId();
                                        String name = switchUserInfo2.getName();
                                        String bindPhone = switchUserInfo2.getBindPhone();
                                        if (bindPhone == null) {
                                            bindPhone = null;
                                        } else if (bindPhone.length() == 11) {
                                            StringBuilder sb2 = new StringBuilder(bindPhone);
                                            sb2.replace(3, 9, "******");
                                            bindPhone = sb2.toString();
                                        }
                                        switchUserInfo = new SwitchUserInfo(strLJIIIZ, secUserId2, name, bindPhone, switchUserInfo2.getAvatar(), Boolean.valueOf(c801500VPl.LJIIJJI()));
                                    }
                                    arrayList4.add(switchUserInfo);
                                }
                                Iterator it4 = arrayList4.iterator();
                                while (it4.hasNext()) {
                                    SwitchUserInfo switchUserInfo3 = (SwitchUserInfo) it4.next();
                                    Lazy lazy = SwitchAccountDataProvider.Cache.LIZ;
                                    if (switchUserInfo3 != null && (secUserId = switchUserInfo3.getSecUserId()) != null) {
                                        try {
                                            String json = GsonUtil.toJson(switchUserInfo3);
                                            Keva keva = (Keva) SwitchAccountDataProvider.Cache.LIZ.getValue();
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("user_info_data_cache_");
                                            sb3.append(secUserId);
                                            keva.storeString(StringBuilderCache.release(sb3), json);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ui.swi2", "uca", "java/lang/Exception", ProfileManager.VERSION);
                                            C535900KtF.LIZJ("AUTH_SwitchAccountDataProvider", "fail to update cache", e);
                                        }
                                    }
                                }
                                switchAccountDataProvider2.LIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4));
                            }
                        });
                    }
                }
            }
        });
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_openplatform_ui_AuthSwitchAccountDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_openplatform_ui_AuthSwitchAccountDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_openplatform_ui_AuthSwitchAccountDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_openplatform_ui_AuthSwitchAccountDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_openplatform_ui_AuthSwitchAccountDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_openplatform_ui_AuthSwitchAccountDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_openplatform_ui_AuthSwitchAccountDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_openplatform_ui_AuthSwitchAccountDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_openplatform_ui_AuthSwitchAccountDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_openplatform_ui_AuthSwitchAccountDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof BottomSheetDialog) || (bottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFF3F3F4"));
        }
        setContentView(R.layout.__res_0x7f0d2733);
        initView();
        View viewFindViewById = findViewById(R.id.kz__res_0x7f0a4a89);
        if (viewFindViewById == null) {
            return;
        }
        C1273304ro.LIZ(this, viewFindViewById);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_openplatform_ui_AuthSwitchAccountDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_openplatform_ui_AuthSwitchAccountDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    public final void check(Function0<Unit> function0, Function0<Unit> function02) {
        if (hasOngoingVideoPublish()) {
            function02.invoke();
        } else if (ComplianceServiceProvider.teenModeService().isRuleValid()) {
            function02.invoke();
        } else {
            function0.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthSwitchAccountDialog(Context context, AuthLevelViewModel authLevelViewModel) {
        super(context, R.style.__res_0x7f120ccc);
        Intrinsics.checkNotNullParameter(context, "context");
        this.authLevelViewModel = authLevelViewModel;
        this.dataProvider = new SwitchAccountDataProvider(new ALambdaS903S0100000_19(this, 529));
        this.userIds = new ArrayList();
        this.adapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 539));
    }
}
