package com.ss.android.ugc.aweme.share.utils;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes18.dex */
public final /* synthetic */ class DownloadVideoMonitor$mobDownload$6 extends FunctionReferenceImpl implements Function2<String, String, EventMapBuilder> {
    public DownloadVideoMonitor$mobDownload$6(Object obj) {
        super(2, obj, EventMapBuilder.class, "appendParam", "appendParam(Ljava/lang/String;Ljava/lang/String;)Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final EventMapBuilder invoke(String str, String str2) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) this.receiver;
        eventMapBuilder.appendParam(str, str2);
        return eventMapBuilder;
    }
}
