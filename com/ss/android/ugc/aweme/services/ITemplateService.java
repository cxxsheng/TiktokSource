package com.ss.android.ugc.aweme.services;

import android.app.Activity;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;

/* loaded from: classes22.dex */
public interface ITemplateService {

    public static final class DefaultImpls {
    }

    String cutSameFeatureBits();

    String getCityCode();

    String getCutSameSdkVersion();

    String getEffectSdkVersion();

    void startTemplateDetailActivity(Activity activity, NewMvItem newMvItem, String str, String str2, String str3);
}
