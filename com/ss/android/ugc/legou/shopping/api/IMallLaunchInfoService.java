package com.ss.android.ugc.legou.shopping.api;

import android.net.Uri;

/* loaded from: classes21.dex */
public interface IMallLaunchInfoService {
    String getLaunchFrom();

    String getLaunchMethod();

    Uri getLaunchUri();

    void initLaunchInfo(Uri uri, String str, String str2);
}
