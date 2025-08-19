package com.ss.android.ugc.aweme.commercialize.feed.mannor.componentutils;

import X.C191N;
import X.C192Q;
import X.C192U;
import X.C196Y;
import X.C215161192e;
import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS318S0300000_44;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MaskUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        User author;
        if (aweme != null) {
            if (aweme.isAd() && (author = aweme.getAuthor()) != null && author.isLive()) {
                C196Y.LIZIZ.LJIIIIZZ(aweme, "homepage_hot");
                if (aweme == null) {
                    return;
                }
            }
            if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getAdStyleType() == 11) {
                C196Y.LIZIZ.LJIIIZ(aweme);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @JvmStatic
    public static final void LIZIZ(C191N mannorDataProvider, JSONObject params) {
        View rootView;
        Context context;
        C192Q c192q;
        C215161192e c215161192eLIZ;
        C192U c192uLIZ;
        Long adId;
        Intrinsics.checkNotNullParameter(mannorDataProvider, "mannorDataProvider");
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = mannorDataProvider.LIZ.getAweme();
        if (aweme != null && (rootView = mannorDataProvider.LIZ.getRootView()) != null && (context = rootView.getContext()) != null && (c192q = mannorDataProvider.LIZIZ) != null && (c215161192eLIZ = c192q.LIZ()) != null && (c192uLIZ = c215161192eLIZ.LIZ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MaskUtils id=");
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                adId = awemeRawAdLIZIZ.getAdId();
            } else {
                adId = null;
            }
            sb.append(adId);
            sb.append(", label=click, params=");
            sb.append(params);
            AdALogHelper.LJIIIIZZ("Spider_Mannor_SDK_Info", StringBuilderCache.release(sb));
            ALambdaS318S0300000_44 aLambdaS318S0300000_44 = new ALambdaS318S0300000_44(context, aweme, c192uLIZ, 8);
            ALambdaS318S0300000_44 aLambdaS318S0300000_442 = new ALambdaS318S0300000_44(mannorDataProvider, aweme, c192uLIZ, 9);
            ALambdaS569S0200000_44 aLambdaS569S0200000_44 = new ALambdaS569S0200000_44(aweme, c192uLIZ, 25);
            ALambdaS569S0200000_44 aLambdaS569S0200000_442 = new ALambdaS569S0200000_44(aweme, c192uLIZ, 26);
            ALambdaS569S0200000_44 aLambdaS569S0200000_443 = new ALambdaS569S0200000_44(aweme, c192uLIZ, 27);
            String strOptString = params.optString("click_position");
            if (strOptString == null) {
                return;
            }
            switch (strOptString.hashCode()) {
                case -1213775596:
                    if (strOptString.equals("replayArea")) {
                        aLambdaS318S0300000_44.invoke();
                        break;
                    }
                    break;
                case 274604957:
                    if (strOptString.equals("maskDesc")) {
                        aLambdaS569S0200000_44.invoke();
                        break;
                    }
                    break;
                case 274751877:
                    if (strOptString.equals("maskIcon")) {
                        aLambdaS569S0200000_442.invoke();
                        break;
                    }
                    break;
                case 274898839:
                    if (strOptString.equals("maskName")) {
                        aLambdaS569S0200000_443.invoke();
                        break;
                    }
                    break;
                case 1859926334:
                    if (strOptString.equals("maskButton")) {
                        aLambdaS318S0300000_442.invoke();
                        break;
                    }
                    break;
            }
        }
    }
}
