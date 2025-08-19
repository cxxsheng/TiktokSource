package com.ss.android.ugc.aweme.performance;

import android.os.Parcelable;
import java.util.List;

/* loaded from: classes44.dex */
public interface PerformanceMonitor extends Parcelable {
    List<String> RO();

    String getContentSource();

    String getContentType();

    String getCreationId();

    String getEnterFrom();

    String getShootWay();

    String getSubType();

    String getType();

    int iS();
}
