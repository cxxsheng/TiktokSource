package com.ss.android.ugc.aweme.im.sdk.group.view;

import X.AbstractC1754990vf4;
import X.AbstractC1834280xix;
import X.C0MS0;
import X.C1718820uij;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754620veT;
import X.C1834710xje;
import X.C1866710yZG;
import Y.ACListenerS40S0100000_2;
import Y.AContinuationS681S0100000_36;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatDialog;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupNameEditDialog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class GroupNameEditDialog extends AppCompatDialog {
    public static final C1834710xje Companion = new Object() { // from class: X.0xje
    };
    public final String conversationId;
    public final DmtButton mCancelBtn;
    public final ImageButton mClearBtn;
    public final DmtButton mConfirmBtn;
    public AbstractC1754990vf4 mConversationModel;
    public final DmtEditText mNameEdit;
    public final View mRootView;

    public final String getConversationId() {
        return this.conversationId;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        hideKeyboard();
        super.cancel();
    }

    private final void initData() {
        ConversationModelImpl conversationModelImplLIZ;
        String str = this.conversationId;
        if (str != null) {
            conversationModelImplLIZ = C1754620veT.LIZ(str);
        } else {
            conversationModelImplLIZ = null;
        }
        this.mConversationModel = conversationModelImplLIZ;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        hideKeyboard();
        EventBusWrapper.post(new C1718820uij(0));
        super.dismiss();
    }

    public final void hideKeyboard() {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.mNameEdit.getWindowToken(), 0);
        }
    }

    public final void showKeyBoard() {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(this.mNameEdit, 1);
        }
    }

    private final void initView() {
        Conversation conversationLIZIZ;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        this.mNameEdit.addTextChangedListener(new TextWatcher() { // from class: X.0xjc
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                Intrinsics.checkNotNullParameter(s, "s");
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                GroupNameEditDialog groupNameEditDialog = this.a;
                DmtEditText dmtEditText = groupNameEditDialog.mNameEdit;
                Intrinsics.checkNotNullExpressionValue(dmtEditText, "access$getMNameEdit$p(...)");
                groupNameEditDialog.checkLength(dmtEditText, 20);
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                String name;
                Conversation conversationLIZIZ2;
                ConversationCoreInfo coreInfo2;
                Intrinsics.checkNotNullParameter(s, "s");
                if (TextUtils.isEmpty(s)) {
                    this.a.mClearBtn.setVisibility(8);
                    this.a.mConfirmBtn.setEnabled(false);
                    this.a.mConfirmBtn.setAlpha(0.5f);
                    return;
                }
                String string = s.toString();
                AbstractC1754990vf4 abstractC1754990vf4 = this.a.mConversationModel;
                if (abstractC1754990vf4 != null && (conversationLIZIZ2 = abstractC1754990vf4.LIZIZ()) != null && (coreInfo2 = conversationLIZIZ2.getCoreInfo()) != null) {
                    name = coreInfo2.getName();
                } else {
                    name = null;
                }
                if (TextUtils.equals(string, name)) {
                    this.a.mClearBtn.setVisibility(0);
                    this.a.mConfirmBtn.setEnabled(false);
                    this.a.mConfirmBtn.setAlpha(0.5f);
                } else {
                    this.a.mClearBtn.setVisibility(0);
                    this.a.mConfirmBtn.setEnabled(true);
                    this.a.mConfirmBtn.setAlpha(1.0f);
                }
            }
        });
        AbstractC1754990vf4 abstractC1754990vf4 = this.mConversationModel;
        if (abstractC1754990vf4 != null && (conversationLIZIZ = abstractC1754990vf4.LIZIZ()) != null && (coreInfo = conversationLIZIZ.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null && ext.containsKey("a:s_name_operator") && !Intrinsics.areEqual(ext.get("a:s_name_operator"), "0")) {
            this.mNameEdit.setText(coreInfo.getName());
            Editable text = this.mNameEdit.getText();
            if (text != null) {
                this.mNameEdit.setSelection(text.length());
            }
        }
        ImageButton imageButton = this.mClearBtn;
        Editable text2 = this.mNameEdit.getText();
        int i = 0;
        if (text2 == null || text2.length() == 0) {
            i = 4;
        }
        imageButton.setVisibility(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mClearBtn, new ACListenerS40S0100000_2(this, 2791));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCancelBtn, new ACListenerS40S0100000_2(this, 2792));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mConfirmBtn, new ACListenerS40S0100000_2(this, 2793));
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0xjd
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Task.delay(100L).continueWith(new AContinuationS681S0100000_36(this.a, 21), Task.UI_THREAD_EXECUTOR);
            }
        });
    }

    public final void saveGroupName() {
        String name;
        Conversation conversationLIZIZ;
        ConversationCoreInfo coreInfo;
        Conversation conversationLIZIZ2;
        ConversationCoreInfo coreInfo2;
        Map<String, String> ext;
        Object text = this.mNameEdit.getText();
        if (text == null) {
            text = "";
        }
        String strLIZIZ = C0MS0.LIZIZ(text.toString());
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            AbstractC1754990vf4 abstractC1754990vf4 = this.mConversationModel;
            if (abstractC1754990vf4 != null && (conversationLIZIZ2 = abstractC1754990vf4.LIZIZ()) != null && (coreInfo2 = conversationLIZIZ2.getCoreInfo()) != null && (ext = coreInfo2.getExt()) != null && ext.containsKey("a:s_name_operator") && !Intrinsics.areEqual(ext.get("a:s_name_operator"), "0")) {
                booleanRef.element = false;
            }
            AbstractC1754990vf4 abstractC1754990vf42 = this.mConversationModel;
            if (abstractC1754990vf42 != null && (conversationLIZIZ = abstractC1754990vf42.LIZIZ()) != null && (coreInfo = conversationLIZIZ.getCoreInfo()) != null) {
                name = coreInfo.getName();
            } else {
                name = null;
            }
            if (TextUtils.equals(strLIZIZ, name)) {
                return;
            }
            HashMap map = new HashMap();
            map.put("conversation_id", this.conversationId);
            C1866710yZG.LJFF("group_name_confirm_quick_click", map);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            AbstractC1754990vf4 abstractC1754990vf43 = this.mConversationModel;
            if (abstractC1754990vf43 != null) {
                String strValueOf = String.valueOf(this.mNameEdit.getText());
                final String str = this.conversationId;
                abstractC1754990vf43.LJIILL(strValueOf, new AbstractC1834280xix<Conversation>(str) { // from class: X.0xiz
                    @Override // X.AbstractC1834280xix
                    public final C1834290xiy LIZ() {
                        return new C1834290xiy("v1/conversation/set_core_info", jCurrentTimeMillis, "name", "GroupNameEditDialog", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushMessage.KEY_CONTENT, String.valueOf(this.b.mNameEdit.getText()))));
                    }

                    @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        super.onFailure(iMError);
                        C398470Fd4.LIZJ(this.b.getContext(), iMError, true);
                    }

                    @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Object obj) {
                        super.onSuccess(obj);
                        if (obj != null) {
                            C1745020vOz.LIZIZ(this.b.getContext(), R.string.__res_0x7f11417c, 0, 12);
                            new C1854550yFe();
                            C1854550yFe.LLILLL(this.a, "quick_set", Boolean.TRUE, booleanRef.element);
                            this.b.dismiss();
                        }
                    }
                });
                return;
            }
            return;
        }
        C1745020vOz.LIZIZ(getContext(), R.string.__res_0x7f114179, 0, 12);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(this.mRootView);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-2, -2);
        }
        initData();
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupNameEditDialog(Context context, String str) {
        super(context, R.style.__res_0x7f1208ca);
        Intrinsics.checkNotNullParameter(context, "context");
        this.conversationId = str;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1aaf, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mRootView = viewInflate;
        this.mNameEdit = (DmtEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f_w);
        this.mClearBtn = (ImageButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dtd);
        this.mCancelBtn = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b5b);
        this.mConfirmBtn = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d5y);
    }

    public final void checkLength(EditText editText, int i) {
        Editable text = editText.getText();
        if (text.length() > i) {
            C1745020vOz.LIZJ(getContext(), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11417d, String.valueOf(i)), 12);
            int selectionEnd = Selection.getSelectionEnd(text);
            String strSubstring = text.toString().substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            editText.setText(strSubstring);
            Editable text2 = editText.getText();
            if (selectionEnd > text2.length()) {
                selectionEnd = text2.length();
            }
            Selection.setSelection(text2, selectionEnd);
        }
    }
}
