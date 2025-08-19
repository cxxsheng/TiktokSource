package com.bytedance.android.shopping.api.host.feed;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.model.video.ECBaseVideo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public interface IECFeedHostService {

    public static final class DefaultImpls {
    }

    void bindOtherFeedHostActivity(FragmentActivity fragmentActivity);

    void cancelAndClearCache(String str);

    void launchLivePlayActivityUseScaleAnim(Context context, String str, String str2, String str3, Bundle bundle, View view);

    Fragment obtainKolHeadFeedFragment(String str, String str2, Float f, String str3);

    void preloadKolHeadFirstResponse(String str, String str2, Function1<? super ECBaseVideo, Unit> function1);

    void registerCommerceFeedDetail(String str);
}
