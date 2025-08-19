package com.ss.android.ugc.aweme.detail.extensions.component;

import X.C2002307m6;
import X.C21629419e5;
import X.InterfaceC2238708j8;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.viewpager.widget.PagerAdapter;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;

/* loaded from: classes6.dex */
public interface IDetailFeedComponent<PARAM extends FeedParam> extends InterfaceC2238708j8<C21629419e5> {
    void afterCreateFeedPagerAdapter(PagerAdapter pagerAdapter);

    void afterOnViewCreated(View view, Bundle bundle);

    void afterSaveInstanceState(Bundle bundle);

    void afterSetAdapterData(C2002307m6 c2002307m6);

    void beforeOnViewCreated(View view, Bundle bundle);

    void eK();

    IDetailFeedContext<PARAM> getDetailFeedContext();

    void handleAfterDetailItemDeletion();

    void onActivityCreate(Bundle bundle);

    void onActivityDestroy();

    void onActivityPause();

    void onActivityReStart();

    void onActivityResume();

    void onActivityStart();

    void onActivityStop();

    void onBatchDetailFailed(Exception exc);

    void onBatchDetailLoading();

    void onBatchDetailSuccess(List<Aweme> list);

    void onConfigurationChanged(Configuration configuration);

    void onDetailFailed(Exception exc);

    void onDetailFinish(DetailFinishType detailFinishType);

    void onDetailSuccess(Aweme aweme);

    @Override // X.InterfaceC2238708j8
    /* synthetic */ void onInternalEvent(C21629419e5 c21629419e5);

    void onPull2Leave();

    void onSaveInstanceState(Bundle bundle);

    void onWindowFocusChanged(boolean z);

    void setUserVisibleHint(boolean z);

    boolean shouldHideComment(Aweme aweme);

    boolean shouldInterceptPull2Leave();
}
