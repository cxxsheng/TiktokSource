package com.ss.android.ugc.aweme.enterprise.downloadlist.network;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.enterprise.downloadlist.model.CertificateTaskInfoListResponse;
import com.ss.android.ugc.aweme.enterprise.downloadlist.model.DeleteCertificateTaskInfoResponse;
import com.ss.android.ugc.aweme.enterprise.downloadlist.model.MGetCertificateTaskInfoResponse;
import com.ss.android.ugc.aweme.enterprise.downloadlist.model.RetryCertificateTaskInfoResponse;
import io.reactivex.Observable;

/* loaded from: classes45.dex */
public interface CertificateTaskService {
    @GET("/aweme/v2/namek/merchant/download/delete/")
    Observable<DeleteCertificateTaskInfoResponse> deleteCertificateTaskInfo(@Query("download_id") String str);

    @GET("/aweme/v2/namek/merchant/download/list/")
    Observable<CertificateTaskInfoListResponse> getCertificateTaskList(@Query("download_type") int i);

    @GET("/aweme/v2/namek/merchant/download/mget/")
    Observable<MGetCertificateTaskInfoResponse> pollingCertificateTaskList(@Query("download_ids") String str);

    @GET("/aweme/v2/namek/merchant/download/retry/")
    Observable<RetryCertificateTaskInfoResponse> retryCertificateTaskInfo(@Query("download_id") String str);
}
