package com.ss.android.ugc.aweme.following.qa;

import X.C1080480e79;
import X.C1681060tjp;
import X.C1681130tjw;
import X.C21538319As;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.following.model.QuestionInfo;
import com.ss.android.ugc.aweme.following.qa.anchor.QuestionAnchor;
import com.ss.android.ugc.aweme.following.videoqa.IVideoQAService;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.ugc.aweme.QaUserInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VideoQAServiceImpl implements IVideoQAService {
    public static volatile VideoQAServiceImpl LIZ;

    public static VideoQAServiceImpl LJII() {
        if (LIZ == null) {
            synchronized (VideoQAServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new VideoQAServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.following.videoqa.IVideoQAService
    public final C21538319As LJFF() {
        return new C21538319As();
    }

    @Override // com.ss.android.ugc.aweme.following.videoqa.IVideoQAService
    public final VideoQAInterceptor getRouterInterceptor() {
        return new VideoQAInterceptor();
    }

    @Override // com.ss.android.ugc.aweme.following.videoqa.IVideoQAService
    public final boolean LIZ(String str) {
        List<String> list = C1080480e79.LIZ;
        if (((ArrayList) list).isEmpty()) {
            return false;
        }
        return CollectionsKt___CollectionsKt.contains(list, str);
    }

    @Override // com.ss.android.ugc.aweme.following.videoqa.IVideoQAService
    public final void LJI(Context context, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(context, "context");
        Uri uri = Uri.parse(schema);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderPath = new Uri.Builder().scheme(uri.getScheme()).authority("lynxview").path(uri.getPath());
        for (String str : queryParameterNames) {
            if (!Intrinsics.areEqual(str, "is_pop_up")) {
                builderPath.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        SmartRouter.buildRoute(context, builderPath.build().toString()).open();
    }

    @Override // com.ss.android.ugc.aweme.following.videoqa.IVideoQAService
    public final void LIZJ(String str, QuestionInfoModel questionInfoModel, Aweme aweme) {
        String str2;
        Intrinsics.checkNotNullParameter(questionInfoModel, "questionInfoModel");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        QaUserInfo askedAuthorInfo = questionInfoModel.getAskedAuthorInfo();
        if (askedAuthorInfo != null) {
            str2 = askedAuthorInfo.uid;
        } else {
            str2 = null;
        }
        C1681130tjw.LIZIZ(Integer.valueOf(questionInfoModel.getQuestionType()), str, str2, questionInfoModel.getQuestionId(), aweme.getGroupId(), questionInfoModel.getPreviousPage());
    }

    @Override // com.ss.android.ugc.aweme.following.videoqa.IVideoQAService
    public final void LIZIZ(Boolean bool, Boolean bool2, String str, String str2) {
        C1681130tjw.LIZ(bool, bool2, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.following.videoqa.IVideoQAService
    public final void LIZLLL(FragmentManager fm, QuestionInfo questionInfo, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        QuestionAnswerDetailBottomSheet.Companion.getClass();
        C1681060tjp.LIZ(questionInfo, str, str2, str3).show(fm, "QaDetail");
    }

    @Override // com.ss.android.ugc.aweme.following.videoqa.IVideoQAService
    public final QuestionAnchor LJ(ViewGroup parent, Activity activity, String str, OnShowHeightChangeListener onShowHeightChangeListener, VideoItemParams videoItemParams) {
        VideoItemParams videoItemParams2 = videoItemParams;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!(videoItemParams2 instanceof VideoItemParams)) {
            videoItemParams2 = null;
        }
        return new QuestionAnchor(parent, activity, str, onShowHeightChangeListener, videoItemParams2);
    }
}
