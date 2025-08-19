package com.ss.android.ugc.aweme.following.qa;

import X.C1681020tjl;
import android.content.Context;
import android.net.Uri;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.ugc.aweme.QaUserInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VideoQAInterceptor implements IInterceptor {
    public static final C1681020tjl Companion = new Object() { // from class: X.0tjl
    };

    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "VideoQAInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        Uri uri;
        Uri uri2;
        StringBuilder sb = StringBuilderCache.get();
        String path = null;
        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
            host = uri2.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            path = uri.getPath();
        }
        sb.append(path);
        return Intrinsics.areEqual(StringBuilderCache.release(sb), "new/videoqa");
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) throws NumberFormatException {
        int i;
        int i2;
        int i3;
        if (routeIntent != null && routeIntent.getUri() != null && context != null) {
            Uri uri = routeIntent.getUri();
            String queryParameter = uri.getQueryParameter("question_text");
            String queryParameter2 = uri.getQueryParameter("question_type");
            if (StringUtilKt.isNotNullOrEmpty(queryParameter)) {
                String queryParameter3 = uri.getQueryParameter("asker_uid");
                String queryParameter4 = uri.getQueryParameter("asker_name");
                boolean booleanQueryParameter = uri.getBooleanQueryParameter("is_reply", true);
                String queryParameter5 = uri.getQueryParameter("asked_user_id");
                String queryParameter6 = uri.getQueryParameter("question_id");
                String queryParameter7 = uri.getQueryParameter("question_source");
                String queryParameter8 = uri.getQueryParameter("question_review_status");
                String queryParameter9 = uri.getQueryParameter("enter_from");
                String queryParameter10 = uri.getQueryParameter("enter_method");
                String queryParameter11 = uri.getQueryParameter("aweme_id");
                if (queryParameter2 != null) {
                    i = Integer.parseInt(queryParameter2);
                } else {
                    i = -1;
                }
                if (queryParameter7 != null) {
                    i2 = Integer.parseInt(queryParameter7);
                } else {
                    i2 = 1;
                }
                Intrinsics.checkNotNull(queryParameter);
                if (queryParameter6 == null) {
                    queryParameter6 = "";
                }
                if (queryParameter8 != null) {
                    i3 = Integer.parseInt(queryParameter8);
                } else {
                    i3 = 0;
                }
                QaUserInfo qaUserInfo = new QaUserInfo();
                qaUserInfo.authorNickname = queryParameter4;
                qaUserInfo.uid = queryParameter3;
                QuestionInfoModel questionInfoModel = new QuestionInfoModel(queryParameter6, queryParameter, i, i2, booleanQueryParameter, qaUserInfo, null, null, -1L, i3, null, queryParameter10, null);
                if (queryParameter5 != null) {
                    QaUserInfo qaUserInfo2 = new QaUserInfo();
                    qaUserInfo2.uid = queryParameter5;
                    questionInfoModel.setAskedAuthorInfo(qaUserInfo2);
                }
                QuestionAnswerUtil.LIZIZ(context, questionInfoModel, queryParameter9, queryParameter11);
                return true;
            }
            return true;
        }
        return true;
    }
}
