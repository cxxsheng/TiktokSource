package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.AbstractC1834280xix;
import X.C0FGX;
import X.C0MS0;
import X.C1723450uqC;
import X.C1745020vOz;
import X.C1754620veT;
import X.C568800MCl;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupNameEditBottomDialog;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class GroupNameEditBottomDialog extends BaseGroupEditDialog {
    public static final C0FGX Companion = new C0FGX();
    public View btnClear;
    public DuxTextView cancelBtn;
    public String enterFrom;
    public ViewGroup inputLayout;
    public boolean isUpdating;
    public DuxTextView saveBtn;
    public ViewGroup titleLayout;
    public DuxTextView titleTv;
    public final Lazy inputMaxLength$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(366));
    public String initText = "";
    public String conversationId = "";

    @JvmStatic
    public static final GroupNameEditBottomDialog newInstance(String str, String str2) {
        Companion.getClass();
        return C0FGX.LIZ(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseGroupEditDialog
    public int getLayoutResource() {
        return R.layout.__res_0x7f0d1aae;
    }

    public final int getInputMaxLength() {
        return ((Number) this.inputMaxLength$delegate.getValue()).intValue();
    }

    private final void adapterZoom() {
        if (ImSafeGroupBigFontSetting.LIZ()) {
            ViewGroup viewGroup = this.titleLayout;
            ViewGroup viewGroup2 = null;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
                viewGroup = null;
            }
            ViewGroup viewGroup3 = this.titleLayout;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
                viewGroup3 = null;
            }
            ViewGroup.LayoutParams layoutParams = viewGroup3.getLayoutParams();
            layoutParams.height = UExKt.LIZIZ(56);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            ViewGroup viewGroup4 = this.inputLayout;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputLayout");
                viewGroup4 = null;
            }
            UnitExtensionKt.setMargins(viewGroup4, UExKt.LIZIZ(12), UExKt.LIZIZ(80), UExKt.LIZIZ(12), UExKt.LIZIZ(16));
            ViewGroup viewGroup5 = this.inputLayout;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inputLayout");
            } else {
                viewGroup2 = viewGroup5;
            }
            viewGroup2.setPadding(UExKt.LIZIZ(16), UExKt.LIZIZ(17), UExKt.LIZIZ(16), UExKt.LIZIZ(17));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseGroupEditDialog
    public void initEvent() {
        DuxTextView duxTextView = this.saveBtn;
        View view = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveBtn");
            duxTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(this, 2604));
        DuxTextView duxTextView2 = this.cancelBtn;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelBtn");
            duxTextView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS40S0100000_2(this, 2605));
        getInput().addTextChangedListener(new TextWatcher() { // from class: X.0xj8
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String strLIZIZ = C0MS0.LIZIZ(String.valueOf(editable));
                int i = 0;
                View view2 = null;
                if (TextUtils.isEmpty(editable)) {
                    DuxTextView duxTextView3 = this.a.saveBtn;
                    if (duxTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("saveBtn");
                        duxTextView3 = null;
                    }
                    duxTextView3.setEnabled(false);
                } else {
                    DuxTextView duxTextView4 = this.a.saveBtn;
                    if (duxTextView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("saveBtn");
                        duxTextView4 = null;
                    }
                    duxTextView4.setEnabled(!TextUtils.equals(strLIZIZ, this.a.initText));
                }
                View view3 = this.a.btnClear;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnClear");
                } else {
                    view2 = view3;
                }
                if (!this.a.isKeyboardShow() || TextUtils.isEmpty(editable)) {
                    i = 8;
                }
                view2.setVisibility(i);
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                GroupNameEditBottomDialog groupNameEditBottomDialog = this.a;
                groupNameEditBottomDialog.checkLength(groupNameEditBottomDialog.getInput(), this.a.getInputMaxLength());
            }
        });
        getInput().setOnKeyListener(new View.OnKeyListener() { // from class: X.0xj9
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                return i == 66;
            }
        });
        View view2 = this.btnClear;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClear");
        } else {
            view = view2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 2606));
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseGroupEditDialog
    public void initView() {
        ConversationCoreInfo coreInfo;
        String name;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.titleTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.u_6_res_0x7f0a8bd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.saveBtn = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.b5b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.cancelBtn = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.dtd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.btnClear = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.input_layout);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.inputLayout = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.zub);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.titleLayout = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        DuxTextView duxTextView = this.titleTv;
        DuxTextView duxTextView2 = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            duxTextView = null;
        }
        duxTextView.setText(getText(R.string.__res_0x7f1149a6));
        getInput().setHint(getText(R.string.__res_0x7f113e92));
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        String str = "";
        if (ConversationExtKt.LLLFFI(conversationLJII)) {
            this.initText = "";
        } else {
            if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (name = coreInfo.getName()) != null) {
                str = name;
            }
            this.initText = str;
        }
        getInput().setText(this.initText);
        if (TextUtils.isEmpty(this.initText)) {
            View view = this.btnClear;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClear");
                view = null;
            }
            view.setVisibility(8);
        }
        Editable text = getInput().getText();
        if (text != null) {
            getInput().setSelection(text.length());
        }
        DuxTextView duxTextView3 = this.saveBtn;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveBtn");
        } else {
            duxTextView2 = duxTextView3;
        }
        duxTextView2.setEnabled(false);
        adapterZoom();
    }

    public final void saveEditGroupName() {
        ConversationCoreInfo coreInfo;
        if (this.isUpdating) {
            return;
        }
        Object text = getInput().getText();
        if (text == null) {
            text = "";
        }
        final String strLIZIZ = C0MS0.LIZIZ(text.toString());
        if (TextUtils.isEmpty(strLIZIZ)) {
            C1745020vOz.LIZIZ(getActivity(), R.string.__res_0x7f114179, 0, 12);
            return;
        }
        if (TextUtils.equals(strLIZIZ, this.initText)) {
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.conversationId);
        Conversation conversationLIZIZ = conversationModelImplLIZ.LIZIZ();
        if (conversationLIZIZ != null && (coreInfo = conversationLIZIZ.getCoreInfo()) != null) {
            Map<String, String> ext = coreInfo.getExt();
            if (ext != null && ext.containsKey("a:s_name_operator") && !Intrinsics.areEqual(ext.get("a:s_name_operator"), "0")) {
                booleanRef.element = false;
            }
            if (C568800MCl.LJII(String.valueOf(coreInfo.getOwner()))) {
                booleanRef2.element = true;
            }
        }
        this.isUpdating = true;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNull(strLIZIZ);
        final String str = this.conversationId;
        conversationModelImplLIZ.LJIILL(strLIZIZ, new AbstractC1834280xix<Conversation>(str) { // from class: X.0Fed
            @Override // X.AbstractC1834280xix
            public final C1834290xiy LIZ() {
                return new C1834290xiy("v1/conversation/set_core_info", jCurrentTimeMillis, "name", "GroupNameEditBottomDialog", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushMessage.KEY_CONTENT, strLIZIZ)));
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                super.onFailure(iMError);
                this.b.isUpdating = false;
                C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                super.onSuccess(obj);
                this.b.isUpdating = false;
                C1745020vOz.LIZIZ(C1740710vI2.LIZJ(), R.string.__res_0x7f1149ba, 0, 12);
                this.b.dismiss();
                new C1854550yFe();
                String str2 = this.a;
                String str3 = this.b.enterFrom;
                if (str3 == null) {
                    str3 = "chat_setting";
                }
                C1854550yFe.LLILLL(str2, str3, Boolean.valueOf(booleanRef2.element), booleanRef.element);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseGroupEditDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.enterFrom = arguments.getString("enter_from");
            String string = arguments.getString("conversation_id");
            if (string == null) {
                string = "";
            }
            this.conversationId = string;
        }
    }
}
