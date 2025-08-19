package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C1834560xjP;
import android.os.Bundle;
import android.text.Editable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.group.impl.business.join.config.settings.GroupQuestionPageConfig;
import com.ss.android.ugc.aweme.im.group.impl.business.join.config.settings.IMGroupReviewSetting;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes31.dex */
public final class AnswerGroupQuestionDialog extends BaseBottomEditWithTitleDialog {
    public static final C1834560xjP Companion = new Object() { // from class: X.0xjP
    };
    public String groupQuestion = "";
    public Function1<? super String, Unit> saveAnswerCallback;

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseBottomEditWithTitleDialog
    public void initParams() {
        String string;
        super.initParams();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("", "")) != null) {
            str = string;
        }
        this.groupQuestion = str;
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseBottomEditWithTitleDialog
    public void onSaveClick() {
        Function1<? super String, Unit> function1;
        Editable text = getInput().getText();
        if (text != null && text.length() != 0 && (function1 = this.saveAnswerCallback) != null) {
            function1.invoke(String.valueOf(getInput().getText()));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseBottomEditWithTitleDialog, com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseGroupEditDialog
    public void initView() {
        int iIntValue;
        String mainTitle;
        String placeHolderText;
        String cancelBtnText;
        String confirmBtnText;
        Integer maxInputLength;
        super.initView();
        if (this.groupQuestion.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("问题：");
            sb.append(this.groupQuestion);
            setEditTitle(StringBuilderCache.release(sb));
        }
        GroupQuestionPageConfig answerGroupQuestionPageConfig = IMGroupReviewSetting.LIZ().getAnswerGroupQuestionPageConfig();
        if (answerGroupQuestionPageConfig != null && (maxInputLength = answerGroupQuestionPageConfig.getMaxInputLength()) != null) {
            iIntValue = maxInputLength.intValue();
        } else {
            iIntValue = 20;
        }
        setInputMaxLength(iIntValue);
        if (answerGroupQuestionPageConfig == null || (mainTitle = answerGroupQuestionPageConfig.getMainTitle()) == null) {
            mainTitle = "进群问题";
        }
        setDialogTitle(mainTitle);
        if (answerGroupQuestionPageConfig == null || (placeHolderText = answerGroupQuestionPageConfig.getPlaceHolderText()) == null) {
            placeHolderText = "群主和管理员将基于你的回答审核";
        }
        setEditHint(placeHolderText);
        if (answerGroupQuestionPageConfig == null || (cancelBtnText = answerGroupQuestionPageConfig.getCancelBtnText()) == null) {
            cancelBtnText = "取消";
        }
        setCancelContent(cancelBtnText);
        if (answerGroupQuestionPageConfig == null || (confirmBtnText = answerGroupQuestionPageConfig.getConfirmBtnText()) == null) {
            confirmBtnText = "确认";
        }
        setSaveContent(confirmBtnText);
    }
}
