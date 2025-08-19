package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.AbstractC1834280xix;
import X.C0FGW;
import X.C0MS0;
import X.C1723450uqC;
import X.C1754620veT;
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
import com.bytedance.im.core.model.Member;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupDesEditDialog;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupDesEditDialog extends BaseGroupEditDialog {
    public static final C0FGW Companion = new C0FGW();
    public DuxTextView cancelBtn;
    public String enterFrom;
    public ViewGroup inputLayout;
    public DuxTextView saveBtn;
    public ViewGroup titleLayout;
    public DuxTextView titleTv;
    public final Lazy inputMaxLength$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(365));
    public String initText = "";
    public String conversationId = "";

    @JvmStatic
    public static final GroupDesEditDialog newInstance(String str, String str2) {
        Companion.getClass();
        return C0FGW.LIZ(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseGroupEditDialog
    public int getLayoutResource() {
        return R.layout.__res_0x7f0d1aad;
    }

    public final int getInputMaxLength() {
        return ((Number) this.inputMaxLength$delegate.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseGroupEditDialog
    public void initEvent() {
        DuxTextView duxTextView = this.saveBtn;
        DuxTextView duxTextView2 = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveBtn");
            duxTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(this, 2602));
        DuxTextView duxTextView3 = this.cancelBtn;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelBtn");
        } else {
            duxTextView2 = duxTextView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS40S0100000_2(this, 2603));
        getInput().addTextChangedListener(new TextWatcher() { // from class: X.0xj6
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String strLIZIZ = C0MS0.LIZIZ(String.valueOf(editable));
                DuxTextView duxTextView4 = this.a.saveBtn;
                if (duxTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("saveBtn");
                    duxTextView4 = null;
                }
                duxTextView4.setEnabled(!TextUtils.equals(strLIZIZ, this.a.initText));
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                GroupDesEditDialog groupDesEditDialog = this.a;
                groupDesEditDialog.checkLength(groupDesEditDialog.getInput(), this.a.getInputMaxLength());
            }
        });
        getInput().setOnKeyListener(new View.OnKeyListener() { // from class: X.0xj7
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return i == 66;
            }
        });
    }

    public final void saveEditGroupDes() {
        Object text = getInput().getText();
        if (text == null) {
            text = "";
        }
        final String desc = C0MS0.LIZIZ(text.toString());
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.conversationId);
        Intrinsics.checkNotNull(desc);
        final String str = this.conversationId;
        AbstractC1834280xix<Conversation> abstractC1834280xix = new AbstractC1834280xix<Conversation>(str) { // from class: X.0xio
            @Override // X.AbstractC1834280xix
            public final C1834290xiy LIZ() {
                return new C1834290xiy("v1/conversation/set_core_info", jCurrentTimeMillis, "desc", "GroupDesEditDialog", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushMessage.KEY_CONTENT, desc)));
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                super.onFailure(iMError);
                C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                String strLJJJLZIJ;
                int role;
                Conversation conversationLIZIZ;
                Member member;
                Conversation conversationLIZIZ2;
                super.onSuccess(obj);
                C1745020vOz.LIZLLL(C1740710vI2.LIZJ(), R.string.__res_0x7f1149ba);
                this.b.dismiss();
                String str2 = this.a;
                String str3 = this.b.enterFrom;
                AbstractC1754990vf4 abstractC1754990vf4 = conversationModelImplLIZ;
                if (abstractC1754990vf4 != null && (conversationLIZIZ2 = abstractC1754990vf4.LIZIZ()) != null) {
                    strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLIZIZ2);
                } else {
                    strLJJJLZIJ = "";
                }
                AbstractC1754990vf4 abstractC1754990vf42 = conversationModelImplLIZ;
                if (abstractC1754990vf42 != null && (conversationLIZIZ = abstractC1754990vf42.LIZIZ()) != null && (member = conversationLIZIZ.getMember()) != null) {
                    role = member.getRole();
                } else {
                    role = -1;
                }
                C1854550yFe.LJJJJI(role, str2, str3, "click_button", strLJJJLZIJ);
            }
        };
        Intrinsics.checkNotNullParameter(desc, "desc");
        conversationModelImplLIZ.LJIJJ().q0(desc, abstractC1834280xix);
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
            } else {
                viewGroup2 = viewGroup4;
            }
            UnitExtensionKt.setMargins(viewGroup2, UExKt.LIZIZ(12), UExKt.LIZIZ(80), UExKt.LIZIZ(12), UExKt.LIZIZ(16));
            UnitExtensionKt.setMargins(getInput(), UExKt.LIZIZ(16), UExKt.LIZIZ(16), UExKt.LIZIZ(16), UExKt.LIZIZ(16));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseGroupEditDialog
    public void initView() {
        String desc;
        ConversationCoreInfo coreInfo;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.titleTv = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.u_6_res_0x7f0a8bd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.saveBtn = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.b5b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.cancelBtn = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.zub);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.titleLayout = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.input_layout);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.inputLayout = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        DuxTextView duxTextView = this.titleTv;
        DuxTextView duxTextView2 = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleTv");
            duxTextView = null;
        }
        duxTextView.setText(getText(R.string.__res_0x7f1149a4));
        getInput().setHint(getText(R.string.__res_0x7f1149a5));
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (conversationLJII == null || (coreInfo = conversationLJII.getCoreInfo()) == null || (desc = coreInfo.getDesc()) == null) {
            desc = "";
        }
        this.initText = desc;
        getInput().setText(this.initText);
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
