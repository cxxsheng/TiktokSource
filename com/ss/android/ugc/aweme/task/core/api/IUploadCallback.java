package com.ss.android.ugc.aweme.task.core.api;

import X.C1105170eky;
import java.util.List;

/* loaded from: classes19.dex */
public interface IUploadCallback {

    public static final class DefaultImpls {
        public static void uploadTaskResult2(IUploadCallback iUploadCallback, boolean z, List<String> list, List<C1105170eky> list2, Integer num, String str) {
        }
    }

    void LIZ(Integer num, List list, List list2, boolean z);

    void uploadTaskResult2(boolean z, List<String> list, List<C1105170eky> list2, Integer num, String str);
}
