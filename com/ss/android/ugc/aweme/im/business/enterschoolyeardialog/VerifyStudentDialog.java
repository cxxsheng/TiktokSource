package com.ss.android.ugc.aweme.im.business.enterschoolyeardialog;

import X.C05PZ;
import X.C0XNL;
import X.C1361005Ef;
import X.C1723450uqC;
import X.C1848800y6N;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes23.dex */
public final class VerifyStudentDialog extends BottomSheetDialogFragment {
    public static final C05PZ Companion = new Object() { // from class: X.05PZ
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public Disposable disposable;
    public Conversation mConversation;
    public String mEnterFrom;

    public final Disposable getDisposable() {
        return this.disposable;
    }

    public final Conversation getMConversation() {
        return this.mConversation;
    }

    public final String getMEnterFrom() {
        return this.mEnterFrom;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        this.disposable = null;
        try {
            dismissAllowingStateLoss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.enterschoolyeardialog.ver14", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere();
        }
    }

    public final void checkNextStepAvailable() {
        CharSequence text;
        String string;
        TextView textView = (TextView) _$_findCachedViewById(R.id.r_i_res_0x7f0a7860);
        Editable text2 = ((AppCompatEditText) _$_findCachedViewById(R.id.lwf)).getText();
        String string2 = null;
        if (text2 != null) {
            string2 = text2.toString();
        }
        boolean z = false;
        if (string2 != null && string2.length() != 0 && (text = ((DmtTextView) _$_findCachedViewById(R.id.xnx)).getText()) != null && (string = text.toString()) != null && string.length() != 0) {
            z = true;
        }
        textView.setEnabled(z);
    }

    public final void setDisposable(Disposable disposable) {
        this.disposable = disposable;
    }

    public final void setMConversation(Conversation conversation) {
        this.mConversation = conversation;
    }

    public final void setMEnterFrom(String str) {
        this.mEnterFrom = str;
    }

    public final String getYearMonthDayStr(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return new SimpleDateFormat("yyyy", Locale.CHINA).format(calendar.getTime());
    }

    public final class InnerDialog extends BottomSheetDialog {
        public final /* synthetic */ VerifyStudentDialog this$0;

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            setCancelable(true);
            setCanceledOnTouchOutside(true);
            View viewFindViewById = getDelegate().findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent));
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                if (bottomSheetBehaviorFrom != null) {
                    bottomSheetBehaviorFrom.setState(3);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerDialog(VerifyStudentDialog verifyStudentDialog, Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = verifyStudentDialog;
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String conversationId;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1208a7);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mConversation = C1723450uqC.LIZ().LJII(arguments.getString("KEY_CONVERSATION_ID"));
            this.mEnterFrom = arguments.getString("enter_from");
        }
        Conversation conversation = this.mConversation;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        C1848800y6N.LLFFF(conversationId, "show");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        InnerDialog innerDialog = new InnerDialog(this, context, R.style.__res_0x7f1208a5);
        Window window = innerDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        return innerDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.kyt), new ACListenerS40S0100000_2(this, 2480));
        TextView textView = (TextView) _$_findCachedViewById(R.id.xnx);
        String yearMonthDayStr = getYearMonthDayStr(System.currentTimeMillis());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(yearMonthDayStr);
        sb.append((char) 24180);
        textView.setHint(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.enterschoolyeardialog.VerifyStudentDialog$onViewCreated$2$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, VerifyStudentDialog$onViewCreated$2$1.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(VerifyStudentDialog$onViewCreated$2$1 verifyStudentDialog$onViewCreated$2$1, View view2) {
                String string;
                FragmentActivity activity = verifyStudentDialog$onViewCreated$2$1.a.getActivity();
                String simpleName = null;
                if (activity != null && activity.getSupportFragmentManager() != null) {
                    VerifyStudentDialog verifyStudentDialog = verifyStudentDialog$onViewCreated$2$1.a;
                    C1361005Ef c1361005Ef = ChooseEnterSchoolYearDialog.Companion;
                    FragmentActivity fragmentActivityRequireActivity = verifyStudentDialog.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    CharSequence text = ((DmtTextView) verifyStudentDialog._$_findCachedViewById(R.id.xnx)).getText();
                    if (text != null) {
                        string = text.toString();
                    } else {
                        string = null;
                    }
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(verifyStudentDialog, 238);
                    c1361005Ef.getClass();
                    ChooseEnterSchoolYearDialog chooseEnterSchoolYearDialog = new ChooseEnterSchoolYearDialog();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("year", string);
                    chooseEnterSchoolYearDialog.setArguments(bundle2);
                    chooseEnterSchoolYearDialog.setPickCallback(aLambdaS886S0100000_2);
                    if (fragmentActivityRequireActivity.getSupportFragmentManager().findFragmentByTag("choose_enter_school_year_dialog") == null) {
                        chooseEnterSchoolYearDialog.show(fragmentActivityRequireActivity.getSupportFragmentManager(), "choose_enter_school_year_dialog");
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(verifyStudentDialog$onViewCreated$2$1.toString());
                        sb2.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.enterschoolyeardialog.VerifyStudentDialog$onViewCreated$2$1", "com_ss_android_ugc_aweme_im_business_enterschoolyeardialog_VerifyStudentDialog$onViewCreated$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.checkbox);
        imageView.setSelected(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: X.04nb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1247204nb.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1247204nb viewOnClickListenerC1247204nb, View view2) {
                viewOnClickListenerC1247204nb.getClass();
                view2.setSelected(!view2.isSelected());
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1247204nb.toString() + ',' + view2.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.enterschoolyeardialog.VerifyStudentDialog$onViewCreated$3$1", "com_ss_android_ugc_aweme_im_business_enterschoolyeardialog_VerifyStudentDialog$onViewCreated$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.hint), new ACListenerS40S0100000_2(this, 2481));
        final DmtEditText dmtEditText = (DmtEditText) _$_findCachedViewById(R.id.lwf);
        dmtEditText.addTextChangedListener(new TextWatcher() { // from class: X.05PY
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                CharSequence charSequenceSubSequence;
                String string2;
                if (editable != null && (string = editable.toString()) != null && string.length() > 15) {
                    TextView textView2 = (TextView) this.a._$_findCachedViewById(R.id.lwf);
                    if (editable != null && (string2 = editable.toString()) != null) {
                        charSequenceSubSequence = string2.subSequence(0, 15);
                    } else {
                        charSequenceSubSequence = null;
                    }
                    textView2.setText(charSequenceSubSequence);
                    ((EditText) this.a._$_findCachedViewById(R.id.lwf)).setSelection(15);
                    C1745020vOz.LJIIIIZZ(dmtEditText.getContext(), "已超出最大字数限制", 0, 12);
                }
                this.a.checkNextStepAvailable();
            }
        });
        dmtEditText.requestFocus();
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.r_i_res_0x7f0a7860);
        textView2.setEnabled(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 2482));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1c8d, viewGroup, false);
    }

    public final void requestVerify(String str, int i, boolean z) {
        long jLongValue;
        String conversationId;
        Long longOrNull;
        ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
        Conversation conversation = this.mConversation;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(conversationId)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        this.disposable = chatRoomApi.verifyStudent(i, str, jLongValue, z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 239), 80), new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, ReportExperiment.MASK_REPORT), 80));
    }
}
