package com.ss.android.ugc.aweme.innerpush.manager.intercept.interceptors;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushBaseReverseExp;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.manager.intercept.model.AbsCommonInterceptor;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushBaseReverseInterceptor extends AbsCommonInterceptor {
    public final InnerPushBaseReverseExp.BaseReverseConfig expValue = InnerPushBaseReverseExp.INSTANCE.getValue();

    private final boolean checkGroupPass(InnerPushRequest innerPushRequest) {
        String imcGroup;
        InnerPushTemplateInfo templateInfo;
        if (innerPushRequest != null) {
            InnerPushMessage innerPushMessage = innerPushRequest.getInnerPushMessage();
            if (innerPushMessage == null || (templateInfo = innerPushMessage.getTemplateInfo()) == null || (imcGroup = templateInfo.getGroupTag()) == null) {
                imcGroup = innerPushRequest.getImcGroup();
            }
        } else {
            imcGroup = null;
        }
        List<String> groupList = this.expValue.getGroupList();
        if (TextUtils.isEmpty(imcGroup) || groupList == null || !CollectionsKt___CollectionsKt.contains(groupList, imcGroup)) {
            return true;
        }
        return false;
    }

    private final boolean checkIdPass(InnerPushRequest innerPushRequest) {
        InnerPushMessage innerPushMessage;
        Long lValueOf;
        String string = null;
        if (innerPushRequest != null && (((innerPushMessage = innerPushRequest.getInnerPushMessage()) != null && (lValueOf = innerPushMessage.getTemplateId()) != null) || (lValueOf = Long.valueOf(innerPushRequest.getImcTemplateID())) != null)) {
            string = lValueOf.toString();
        }
        List<String> idList = this.expValue.getIdList();
        if (TextUtils.isEmpty(string) || idList == null || !CollectionsKt___CollectionsKt.contains(idList, string)) {
            return true;
        }
        return false;
    }

    private final boolean checkTypePass(InnerPushRequest innerPushRequest) {
        String imcType;
        InnerPushTemplateInfo templateInfo;
        if (innerPushRequest != null) {
            InnerPushMessage innerPushMessage = innerPushRequest.getInnerPushMessage();
            if (innerPushMessage == null || (templateInfo = innerPushMessage.getTemplateInfo()) == null || (imcType = templateInfo.getTypeTag()) == null) {
                imcType = innerPushRequest.getImcType();
            }
        } else {
            imcType = null;
        }
        List<String> typeList = this.expValue.getTypeList();
        if (TextUtils.isEmpty(imcType) || typeList == null || !CollectionsKt___CollectionsKt.contains(typeList, imcType)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.manager.intercept.model.AbsCommonInterceptor
    public CheckResult check(InnerPushRequest innerPushRequest, IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(innerPushRequest, "innerPushRequest");
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (checkGroupPass(innerPushRequest) && checkTypePass(innerPushRequest) && checkIdPass(innerPushRequest)) {
            return new CheckResult(true, "");
        }
        return new CheckResult(false, "inner_push_base_reverse");
    }
}
