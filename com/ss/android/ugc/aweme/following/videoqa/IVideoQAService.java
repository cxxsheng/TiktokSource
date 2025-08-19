package com.ss.android.ugc.aweme.following.videoqa;

import X.C21538319As;
import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.following.model.QuestionInfo;
import com.ss.android.ugc.aweme.following.qa.VideoQAInterceptor;
import com.ss.android.ugc.aweme.following.qa.anchor.QuestionAnchor;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;

/* loaded from: classes28.dex */
public interface IVideoQAService {
    boolean LIZ(String str);

    void LIZIZ(Boolean bool, Boolean bool2, String str, String str2);

    void LIZJ(String str, QuestionInfoModel questionInfoModel, Aweme aweme);

    void LIZLLL(FragmentManager fragmentManager, QuestionInfo questionInfo, String str, String str2, String str3);

    QuestionAnchor LJ(ViewGroup viewGroup, Activity activity, String str, OnShowHeightChangeListener onShowHeightChangeListener, VideoItemParams videoItemParams);

    C21538319As LJFF();

    void LJI(Context context, String str);

    VideoQAInterceptor getRouterInterceptor();
}
