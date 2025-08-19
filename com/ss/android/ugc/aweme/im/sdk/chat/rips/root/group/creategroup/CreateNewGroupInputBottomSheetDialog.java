package com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.creategroup;

import X.AbstractC1838200xpH;
import X.C0XNL;
import X.C1434005cd;
import X.C1434105ce;
import X.C1866710yZG;
import Y.ACListenerS40S0100000_2;
import Y.ATListenerS443S0200000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.service.IImGroupService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class CreateNewGroupInputBottomSheetDialog extends BottomSheetDialogFragment {
    public static final C1434105ce Companion = new C1434105ce();
    public Function1<? super AbstractC1838200xpH, Unit> callback;
    public boolean mEnterChat;
    public String mEnterFrom;
    public String mEnterMethod;
    public HashMap<String, String> mobExtra;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public AbstractC1838200xpH callbackStatus = C1434005cd.LIZJ;

    public final Function1<AbstractC1838200xpH, Unit> getCallback() {
        return this.callback;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.callback = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void setCallback(Function1<? super AbstractC1838200xpH, Unit> function1) {
        this.callback = function1;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12088f);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function1<? super AbstractC1838200xpH, Unit> function1 = this.callback;
        if (function1 != null) {
            function1.invoke(this.callbackStatus);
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

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        InnerDialog innerDialog = new InnerDialog(this, contextRequireContext, R.style.__res_0x7f12088f);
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

    public final class InnerDialog extends BottomSheetDialog {
        public final /* synthetic */ CreateNewGroupInputBottomSheetDialog this$0;

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onCreate(Bundle bundle) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            BottomSheetBehavior bottomSheetBehaviorFrom;
            super.onCreate(bundle);
            setCancelable(true);
            setCanceledOnTouchOutside(true);
            View viewFindViewById = getDelegate().findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent));
            }
            UIUtils.dip2Px(getContext(), 0.0f);
            if (viewFindViewById != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById)) != null) {
                bottomSheetBehaviorFrom.setState(3);
            }
            Window window = getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new ATListenerS443S0200000_2(this.this$0, this, 3));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerDialog(CreateNewGroupInputBottomSheetDialog createNewGroupInputBottomSheetDialog, Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = createNewGroupInputBottomSheetDialog;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        String string2;
        boolean z;
        Serializable serializable;
        HashMap<String, String> map;
        String string3;
        String string4;
        String string5;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        final String string6 = null;
        if (arguments != null) {
            string = arguments.getString("KEY_ENTER_FROM");
        } else {
            string = null;
        }
        this.mEnterFrom = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("key_enter_method");
        } else {
            string2 = null;
        }
        this.mEnterMethod = string2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z = arguments3.getBoolean("KEY_NEED_ENTER_CHAT");
        } else {
            z = false;
        }
        this.mEnterChat = z;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            serializable = arguments4.getSerializable("KEY_MOB_EXTRA");
        } else {
            serializable = null;
        }
        if (serializable instanceof HashMap) {
            map = (HashMap) serializable;
        } else {
            map = null;
        }
        this.mobExtra = map;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            string3 = arguments5.getString("KEY_HINT");
        } else {
            string3 = null;
        }
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            string4 = arguments6.getString("key_positive_btn_des");
        } else {
            string4 = null;
        }
        Bundle arguments7 = getArguments();
        if (arguments7 != null) {
            string5 = arguments7.getString("key_negative_btn_des");
        } else {
            string5 = null;
        }
        Bundle arguments8 = getArguments();
        if (arguments8 != null) {
            string6 = arguments8.getString("key_group_create_source");
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.ev__res_0x7f0a23e8);
        if (string4 == null || string4.length() == 0) {
            string4 = "立即创建";
        }
        textView.setText(string4);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.c1o);
        if (string5 == null || string5.length() == 0) {
            string5 = "取消";
        }
        textView2.setText(string5);
        final DmtEditText dmtEditText = (DmtEditText) _$_findCachedViewById(R.id.lwj);
        dmtEditText.setHint(string3);
        dmtEditText.addTextChangedListener(new TextWatcher() { // from class: X.05cf
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string7;
                CharSequence charSequenceSubSequence;
                String string8;
                boolean z2 = false;
                if (editable != null && (string7 = editable.toString()) != null && string7.length() > 20) {
                    TextView textView3 = (TextView) this.a._$_findCachedViewById(R.id.lwj);
                    if (editable != null && (string8 = editable.toString()) != null) {
                        charSequenceSubSequence = string8.subSequence(0, 20);
                    } else {
                        charSequenceSubSequence = null;
                    }
                    textView3.setText(charSequenceSubSequence);
                    ((EditText) this.a._$_findCachedViewById(R.id.lwj)).setSelection(20);
                    C1745020vOz.LJIIIIZZ(dmtEditText.getContext(), "最多输入 20 个字符", 0, 12);
                }
                TextView textView4 = (TextView) this.a._$_findCachedViewById(R.id.ev__res_0x7f0a23e8);
                if (textView4 != null) {
                    if (editable != null && editable.length() > 0) {
                        z2 = true;
                    }
                    textView4.setEnabled(z2);
                }
            }
        });
        dmtEditText.requestFocus();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c1o), new ACListenerS40S0100000_2(this, 2675));
        ((TextView) _$_findCachedViewById(R.id.ev__res_0x7f0a23e8)).setEnabled(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ev__res_0x7f0a23e8), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.creategroup.CreateNewGroupInputBottomSheetDialog.onViewCreated.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass3.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass3 anonymousClass3, View view2) {
                String string7;
                CharSequence charSequenceTrim;
                long jLongValue;
                String string8;
                Long longOrNull;
                anonymousClass3.getClass();
                HashMap map2 = new HashMap();
                map2.put("enter_method", CreateNewGroupInputBottomSheetDialog.this.mEnterMethod);
                HashMap<String, String> map3 = CreateNewGroupInputBottomSheetDialog.this.mobExtra;
                if (map3 != null) {
                    map2.putAll(map3);
                }
                C1866710yZG.LJFF("create_group_click", map2);
                Editable text = ((AppCompatEditText) CreateNewGroupInputBottomSheetDialog.this._$_findCachedViewById(R.id.lwj)).getText();
                String simpleName = null;
                if (text != null && (string7 = text.toString()) != null && string7.length() != 0) {
                    Editable text2 = ((AppCompatEditText) CreateNewGroupInputBottomSheetDialog.this._$_findCachedViewById(R.id.lwj)).getText();
                    if (text2 != null && (charSequenceTrim = StringsKt__StringsKt.trim(text2)) != null && charSequenceTrim.length() != 0) {
                        ((TextView) CreateNewGroupInputBottomSheetDialog.this._$_findCachedViewById(R.id.ev__res_0x7f0a23e8)).setEnabled(false);
                        IImGroupService groupService = IMInternalProxy.get().getGroupService();
                        CreateGroupParams createGroupParams = new CreateGroupParams();
                        CreateNewGroupInputBottomSheetDialog createNewGroupInputBottomSheetDialog = CreateNewGroupInputBottomSheetDialog.this;
                        String str = string6;
                        String uid = PlatformAbility.LIZIZ.getAccount().getCurUser().getUid();
                        if (uid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
                            jLongValue = longOrNull.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        createGroupParams.addUserIdList(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(jLongValue)));
                        createGroupParams.setMobTechnicalExt(MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", createNewGroupInputBottomSheetDialog.mEnterFrom), TuplesKt.to("enter_method", createNewGroupInputBottomSheetDialog.mEnterMethod), TuplesKt.to("call_from", "CreateNewGroupInputBottomSheetDialog")));
                        createGroupParams.setFrom(createNewGroupInputBottomSheetDialog.mEnterFrom);
                        Map<String, String> extParams = createGroupParams.getExtParams();
                        Editable text3 = ((AppCompatEditText) createNewGroupInputBottomSheetDialog._$_findCachedViewById(R.id.lwj)).getText();
                        if (text3 == null || (string8 = text3.toString()) == null) {
                            string8 = "";
                        }
                        extParams.put("group_name", string8);
                        Map<String, String> extParams2 = createGroupParams.getExtParams();
                        if (str == null) {
                            str = "13";
                        }
                        extParams2.put("create_source", str);
                        createGroupParams.setCallbackForOut(new ALambdaS961S0100000_24(createNewGroupInputBottomSheetDialog, 59));
                        groupService.LJIIIZ(createGroupParams);
                    } else {
                        DuxToast.showText(CreateNewGroupInputBottomSheetDialog.this.requireContext(), "群名称不能为空");
                    }
                } else {
                    DuxToast.showText(CreateNewGroupInputBottomSheetDialog.this.requireContext(), "请填写群名");
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
                        sb.append(',');
                        if (view2 != null) {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ri.roo.gr.creategroup.CreateNewGroupInputBottomSheetDialog$onViewCreated$3", "com_ss_android_ugc_aweme_im_sdk_chat_rips_root_group_creategroup_CreateNewGroupInputBottomSheetDialog$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        _$_findCachedViewById(R.id.lwj).requestFocus();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1760, viewGroup, false);
    }
}
