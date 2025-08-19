package com.bytedance.xbridge.cn.gen;

import X.C1G35;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.following.model.QuestionInfo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.QaCommentStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes47.dex */
public class xbridge2_Creator_openQADetail {
    public static IDLXBridgeMethod create() {
        return new C1G35() { // from class: X.1G33
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                FragmentActivity fragmentActivity;
                FragmentManager supportFragmentManager;
                Object objFromJson;
                Integer numValueOf;
                C1G34 params = (C1G34) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Context context = (Context) provideContext(Context.class);
                if (context != null) {
                    Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(context);
                    if ((activityByContext instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityByContext) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                        try {
                            objFromJson = GsonUtil.fromJson(params.getQuestionComment(), (Class<Object>) QaCommentStruct.class);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.hy.js.ope106.ope107", "h", "java/lang/Exception", ProfileManager.VERSION);
                            objFromJson = null;
                        }
                        QuestionInfo questionInfo = new QuestionInfo();
                        questionInfo.setQuestionId(params.getQuestionId());
                        questionInfo.setQuestionType(params.getQuestionType().intValue());
                        questionInfo.setQuestionText(params.getQuestionText());
                        questionInfo.setQuestionAuthorNickname(params.getQuestionAuthorNickname());
                        questionInfo.setQuestionReviewStatus(params.getQuestionReviewStatus().intValue());
                        questionInfo.setQuestionAuthorId(params.getQuestionAuthorId());
                        Number questionSource = params.getQuestionSource();
                        if (questionSource != null) {
                            numValueOf = Integer.valueOf(questionSource.intValue());
                        } else {
                            numValueOf = null;
                        }
                        questionInfo.setQuestionSource(numValueOf);
                        questionInfo.setQuestionComment((QaCommentStruct) objFromJson);
                        questionInfo.setLogExtra(params.getLogExtra());
                        questionInfo.setExtraData(params.getExtraData());
                        C550590Lbq.LIZ.LIZLLL(supportFragmentManager, questionInfo, params.getEnterFrom(), params.getAwemeGid(), null);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C1G36.class)), null, 2, null);
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "no fragmentManagr", null, 4, null);
                    return;
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, -2, "no context", null, 4, null);
            }
        };
    }
}
