package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.AbstractC1834280xix;
import X.C0FQC;
import X.C1723450uqC;
import X.C1748690vUu;
import X.C1754620veT;
import android.os.Bundle;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.join.config.settings.GroupQuestionPageConfig;
import com.ss.android.ugc.aweme.im.group.impl.business.join.config.settings.IMGroupReviewSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SetGroupQuestionDialog extends BaseBottomEditWithTitleDialog {
    public static final C0FQC Companion = new Object() { // from class: X.0FQC
    };
    public String conversationId;
    public String enterFrom;
    public String groupQuestion;
    public boolean isSettingQuestion;

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseBottomEditWithTitleDialog
    public boolean canSaveEmpty() {
        return C1748690vUu.LIZ(getInitInputText());
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseBottomEditWithTitleDialog
    public void initParams() {
        String string;
        super.initParams();
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("conversation_id");
        } else {
            string = null;
        }
        this.conversationId = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("enter_from");
        }
        this.enterFrom = string2;
        String str = this.conversationId;
        if (str == null || str.length() == 0) {
            dismissAllowingStateLoss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0xip] */
    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseBottomEditWithTitleDialog
    public void onSaveClick() {
        String str = this.conversationId;
        if (str == null || this.isSettingQuestion) {
            return;
        }
        this.isSettingQuestion = true;
        Intrinsics.checkNotNull(str);
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(str);
        String question = String.valueOf(getInput().getText());
        Map map = MapsKt__MapsKt.emptyMap();
        String str2 = this.conversationId;
        Intrinsics.checkNotNull(str2);
        ?? r1 = new AbstractC1834280xix<Conversation>(str2) { // from class: X.0xip
            @Override // X.AbstractC1834280xix
            public final C1834290xiy LIZ() {
                String str3 = this.b.enterFrom;
                if (str3 == null) {
                    str3 = "";
                }
                return new C1834290xiy("v1/conversation/set_core_info", System.currentTimeMillis(), "set_question", str3, MapsKt__MapsKt.emptyMap());
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                String string;
                super.onFailure(iMError);
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setGroupQuestion fail: ");
                if (iMError != null) {
                    string = iMError.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                C561310Lt8 c561310Lt8 = C561310Lt8.LIZIZ;
                String str3 = this.a;
                c561310Lt8.getClass();
                C561310Lt8.LJ(str3, false);
                this.b.isSettingQuestion = false;
                C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Object obj) {
                super.onSuccess(obj);
                IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "setGroupQuestion success", null);
                C561310Lt8 c561310Lt8 = C561310Lt8.LIZIZ;
                String str3 = this.a;
                c561310Lt8.getClass();
                C561310Lt8.LJ(str3, true);
                this.b.isSettingQuestion = false;
                C1745020vOz.LIZLLL(C1740710vI2.LIZJ(), R.string.__res_0x7f1149ba);
                this.b.dismissAllowingStateLoss();
            }
        };
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(map, "map");
        conversationModelImplLIZ.LJIJJ().LLJJI(question, map, r1);
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseBottomEditWithTitleDialog, com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseGroupEditDialog
    public void initView() {
        int iIntValue;
        String mainTitle;
        String placeHolderText;
        String cancelBtnText;
        String confirmBtnText;
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        Integer maxInputLength;
        super.initView();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        GroupQuestionPageConfig setGroupQuestionPageConfig = IMGroupReviewSetting.LIZ().getSetGroupQuestionPageConfig();
        if (setGroupQuestionPageConfig != null && (maxInputLength = setGroupQuestionPageConfig.getMaxInputLength()) != null) {
            iIntValue = maxInputLength.intValue();
        } else {
            iIntValue = 12;
        }
        setInputMaxLength(iIntValue);
        if (setGroupQuestionPageConfig == null || (mainTitle = setGroupQuestionPageConfig.getMainTitle()) == null) {
            mainTitle = "进群问题";
        }
        setDialogTitle(mainTitle);
        if (setGroupQuestionPageConfig == null || (placeHolderText = setGroupQuestionPageConfig.getPlaceHolderText()) == null) {
            placeHolderText = "设置问题";
        }
        setEditHint(placeHolderText);
        if (setGroupQuestionPageConfig == null || (cancelBtnText = setGroupQuestionPageConfig.getCancelBtnText()) == null) {
            cancelBtnText = "取消";
        }
        setCancelContent(cancelBtnText);
        if (setGroupQuestionPageConfig == null || (confirmBtnText = setGroupQuestionPageConfig.getConfirmBtnText()) == null) {
            confirmBtnText = "确认";
        }
        setSaveContent(confirmBtnText);
        if (conversationLJII == null || (coreInfo = conversationLJII.getCoreInfo()) == null || (ext = coreInfo.getExt()) == null || (str = ext.get("a:group_audit_question")) == null) {
            str = "";
        }
        setInitInputText(str);
    }
}
