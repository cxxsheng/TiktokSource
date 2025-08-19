package com.ss.android.ugc.aweme.port.in;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.coverchoose.ICoverChooseJumpResultListener;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;

/* loaded from: classes11.dex */
public interface IDiagnoseVideoDownloadService {
    void LIZ(ReeditData reeditData);

    void LIZIZ(String str, ICoverChooseJumpResultListener iCoverChooseJumpResultListener);

    void onDestroy();

    void setContext(Activity activity);
}
