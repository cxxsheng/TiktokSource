package com.bytedance.oscar.common.view.ui.case_;

import X.C0WE2;
import X.C0WST;
import X.C0WTG;
import X.C0WTH;
import X.C0XNL;
import X.C823930WDs;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.api.director.DirectorModuleApi;
import com.bytedance.oscar.filecache.extension.FileExtensionKt;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.threads.DispatchType;
import com.bytedance.oscar.threads.OscarDispatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes14.dex */
public final class InputDialog extends DialogFragment implements View.OnClickListener {
    public static final C0WTG Companion = new Object() { // from class: X.0WTG
    };
    public HashMap _$_findViewCache;
    public EditText inputDes;
    public EditText inputName;
    public boolean isCaseAIRecord;
    public final String screenRecordFilePath;
    public final String sdkLogFilePath;

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, i);
        this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_oscar_common_view_ui_case__InputDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final String getScreenRecordFilePath() {
        return this.screenRecordFilePath;
    }

    public final String getSdkLogFilePath() {
        return this.sdkLogFilePath;
    }

    public final boolean isCaseAIRecord() {
        return this.isCaseAIRecord;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        EditText editText = this.inputName;
        if (editText != null) {
            editText.requestFocus();
        }
    }

    public final void setCaseAIRecord(boolean z) {
        this.isCaseAIRecord = z;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1203a0);
    }

    private final void initView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "root.findViewById(R.id.title)");
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText("请输入用例名称");
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lx0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("回放用例_");
        OscarCaseListActivity.c.getClass();
        sb.append(SequencesKt___SequencesKt.count(SequencesKt___SequencesKt.filter(FileExtensionKt.LIZJ(C0WTH.LIZ().toFile(), false), AFLambdaS378S0000000_20.get$arr$(56))) + 1);
        editText.setText(StringBuilderCache.release(sb));
        this.inputName = editText;
        EditText it = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lxh);
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        it.setHint("请输入用例描述");
        this.inputDes = it;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.by4), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.by3), this);
    }

    public void com_bytedance_oscar_common_view_ui_case__InputDialog__onClick$___twin___(final View view) {
        Editable text;
        int id = view.getId();
        if (id == R.id.by4) {
            LLog.LIZIZ("InputDialog", "press OK", new Object[0]);
            EditText editText = this.inputName;
            Editable text2 = null;
            if (editText != null) {
                text = editText.getText();
            } else {
                text = null;
            }
            final String strValueOf = String.valueOf(text);
            EditText editText2 = this.inputDes;
            if (editText2 != null) {
                text2 = editText2.getText();
            }
            final String strValueOf2 = String.valueOf(text2);
            OscarDispatcher.LJI.getClass();
            OscarDispatcher.LIZ().execute(new Runnable() { // from class: com.bytedance.oscar.common.view.ui.case_.InputDialog.onClick.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object objInvoke;
                    DirectorModuleApi directorModuleApi;
                    Object objInvoke2;
                    if (C0WE2.LIZ) {
                        Function0<Object> function0 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                        if (function0 != null) {
                            objInvoke2 = function0.invoke();
                        } else {
                            objInvoke2 = null;
                        }
                        if (!(objInvoke2 instanceof DirectorModuleApi)) {
                            objInvoke2 = null;
                        }
                        directorModuleApi = (DirectorModuleApi) objInvoke2;
                        if (directorModuleApi == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("get ");
                            sb.append(DirectorModuleApi.class.getName());
                            sb.append(" before init, ");
                            sb.append("please check your init logic, and ensure deploy by reflect in SpearCollector");
                            throw new RuntimeException(StringBuilderCache.release(sb));
                        }
                    } else {
                        try {
                            Function0<Object> function02 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                            if (function02 != null) {
                                objInvoke = function02.invoke();
                            } else {
                                objInvoke = null;
                            }
                            if (!(objInvoke instanceof DirectorModuleApi)) {
                                objInvoke = null;
                            }
                            directorModuleApi = (DirectorModuleApi) objInvoke;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.os.com.v.ui.case_.InputDialog$onClick$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                    if (directorModuleApi != null) {
                        directorModuleApi.saveToLocal(strValueOf, strValueOf2, InputDialog.this.getScreenRecordFilePath(), InputDialog.this.getSdkLogFilePath(), InputDialog.this.isCaseAIRecord());
                    }
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0WST.LIZ(DispatchType.MAIN), null, new C01101(null), 2, null);
                }

                @DebugMetadata(c = "com.bytedance.oscar.common.view.ui.case_.InputDialog$onClick$1$1", f = "InputDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.bytedance.oscar.common.view.ui.case_.InputDialog$onClick$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes5.dex */
                public static final class C01101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public int label;
                    public CoroutineScope p$;

                    public C01101(Continuation continuation) {
                        super(2, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C01101 c01101 = AnonymousClass1.this.new C01101(continuation);
                        c01101.p$ = (CoroutineScope) obj;
                        return c01101;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            Intent intent = new Intent().setClass(view.getContext(), OscarCaseListActivity.class);
                            intent.addFlags(268435456);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(view.getContext(), intent);
                            InputDialog.this.dismiss();
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            });
            return;
        }
        if (id != R.id.by3) {
            return;
        }
        LLog.LIZIZ("InputDialog", "press cancel", new Object[0]);
        dismiss();
    }

    public static void com_bytedance_oscar_common_view_ui_case__InputDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(InputDialog inputDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_oscar_common_view_ui_case__InputDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(inputDialog, view);
        } else {
            OperateMonitor.onClick(view, inputDialog.getClass().getName());
            com_bytedance_oscar_common_view_ui_case__InputDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(inputDialog, view);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commit();
            super.show(fragmentManager, str);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.os.com.v.ui.case_.InputDialog", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("InputDialog", e, "", new Object[0]);
        }
    }

    public static void com_bytedance_oscar_common_view_ui_case__InputDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(InputDialog inputDialog, View view) {
        String simpleName;
        inputDialog.com_bytedance_oscar_common_view_ui_case__InputDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(inputDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.os.com.v.ui.case_.InputDialog", "com_bytedance_oscar_common_view_ui_case__InputDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public InputDialog(String str, String str2, boolean z) {
        this.screenRecordFilePath = str;
        this.sdkLogFilePath = str2;
        this.isCaseAIRecord = z;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2774, viewGroup, false);
        Intrinsics.checkExpressionValueIsNotNull(view, "view");
        initView(view);
        view.setTag("oscar");
        return view;
    }
}
