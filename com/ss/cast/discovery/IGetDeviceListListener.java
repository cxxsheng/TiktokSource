package com.ss.cast.discovery;

import com.byted.cast.common.source.SearchType;
import com.byted.cast.common.source.ServiceInfo;
import java.util.List;

/* loaded from: classes43.dex */
public interface IGetDeviceListListener {
    List<ServiceInfo> onGetDeviceList(SearchType searchType);
}
