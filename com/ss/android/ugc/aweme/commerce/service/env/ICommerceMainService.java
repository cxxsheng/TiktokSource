package com.ss.android.ugc.aweme.commerce.service.env;

import X.AbstractC1023460cdB;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import java.util.Map;
import kotlin.Deprecated;

/* loaded from: classes18.dex */
public interface ICommerceMainService {
    void LIZ(Context context, Aweme aweme);

    @Deprecated(message = "会触发直播初始化，造成ANR,use liveOuterService")
    ILive LIZIZ();

    void LIZJ(String str, Activity activity, String str2, boolean z, boolean z2);

    boolean LIZLLL(Aweme aweme);

    void LJ(String str, Map<String, String> map, Context context);

    void LJFF(AbstractC1023460cdB<?, ?> abstractC1023460cdB);

    ILiveOuterService LJI();

    void LJII(Context context);

    void logCommerceTag(Context context, Aweme aweme, String str);

    void onFinish(Activity activity);

    boolean openAdWebUrl(Context context, String str, String str2, boolean z, Map<String, String> map, boolean z2);

    void openWebUrl(String str, Activity activity, String str2, boolean z, boolean z2);
}
