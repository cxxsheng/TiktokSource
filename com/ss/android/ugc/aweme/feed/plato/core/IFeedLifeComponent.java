package com.ss.android.ugc.aweme.feed.plato.core;

import X.C1690660tzJ;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes49.dex */
public interface IFeedLifeComponent {
    void LJ(boolean z);

    void LJIIIZ();

    void LJJJLZIJ(List<? extends Aweme> list, boolean z);

    void LJJLIIIJJI(List<? extends Aweme> list, boolean z);

    void LJLILLLLZI(int i);

    void afterSaveInstanceState(Bundle bundle);

    boolean disableExpandSeekbarArea();

    void handlePauseP(C1690660tzJ c1690660tzJ);

    void handleResumeP(C1690660tzJ c1690660tzJ);

    void onActivityCreated(Bundle bundle);

    void onAttach(Activity activity, Fragment fragment);

    void onConfigurationChanged(Configuration configuration);

    void onContentPrepared();

    void onCreate(Bundle bundle);

    View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle);

    void onDestroy();

    void onDestroyView();

    void onDetach();

    void onLoadError(Throwable th);

    void onPageScrollStateChanged(int i);

    void onPageScrolled(int i, float f, int i2);

    void onPageSelected(int i);

    void onPause();

    void onRefreshResult(List<? extends Aweme> list);

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void onStart();

    void onStop();

    void onViewCreated(View view, Bundle bundle);

    void onViewStateRestored(Bundle bundle);

    void showLoadMoreError(Exception exc);
}
