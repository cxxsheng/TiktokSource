package com.ss.android.ugc.aweme.im.service.service;

import X.C0KVD;
import X.C0MPG;
import X.C504640Jjv;
import X.C542550L9m;
import android.content.Context;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import com.ss.android.ugc.aweme.im.ShootTogetherPageText;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.sdk.comment.ImCommentReplyDialog;
import com.ss.android.ugc.aweme.im.service.model.RecognizeSenseExerciseUploadResponse;
import com.ss.android.ugc.aweme.tools.infini.flow.IMShootTogetherFlowControl$doNextAction$1;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;

/* loaded from: classes5.dex */
public interface IExternalMessageService extends IImMessageService {
    boolean LIZ();

    void LIZLLL();

    boolean LJI();

    void LJII(List list, C542550L9m c542550L9m);

    void LJIIIIZZ(Context context, AmeBaseFragment ameBaseFragment);

    Observable<RecognizeSenseExerciseUploadResponse> LJIIIZ(C504640Jjv c504640Jjv);

    ImCommentReplyDialog LJIJ(Context context, C0MPG c0mpg);

    void LJIJJ(ImEditOutData imEditOutData, IMShootTogetherFlowControl$doNextAction$1 iMShootTogetherFlowControl$doNextAction$1);

    void LJIJJLI(C0KVD c0kvd, C0KVD c0kvd2, Map<String, String> map, RecognizeSenseExerciseUploadResponse recognizeSenseExerciseUploadResponse, String str);

    boolean LJIL();

    Triple<String, String, String> getShootTogetherAgainText(boolean z);

    Pair<String, String> getShootTogetherBtnText(boolean z);

    ShootTogetherPageText getShootTogetherPageText(boolean z);

    void launchShootTogether(ShootTogetherEntryData shootTogetherEntryData);
}
