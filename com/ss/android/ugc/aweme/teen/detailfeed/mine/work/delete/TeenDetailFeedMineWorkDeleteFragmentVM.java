package com.ss.android.ugc.aweme.teen.detailfeed.mine.work.delete;

import X.C0LS8;
import X.C0LSA;
import X.C0LSB;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelKt;
import com.ss.android.ugc.aweme.teen.base.model.TeenResultWrapperLiveData;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.detailfeed.model.AwemeV1AwemeDeleteResponse;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class TeenDetailFeedMineWorkDeleteFragmentVM extends QViewModel {
    public final TeenResultWrapperLiveData<AwemeV1AwemeDeleteResponse> a = new TeenResultWrapperLiveData<>();

    public final void Yk1(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Boolean boolLJIJ = UiExtKt.LJIJ();
        if (boolLJIJ != null) {
            boolLJIJ.booleanValue();
            C0LSA c0lsa = (C0LSA) this.a.getValue();
            if (c0lsa != null && c0lsa.a == 1) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(QViewModelKt.getViewModelScope(this), Dispatchers.getMain().plus(new C0LS8(CoroutineExceptionHandler.Key, this, aid)), null, new TeenDetailFeedMineWorkDeleteFragmentVM$deleteAweme$1(this, aid, null), 2, null);
        }
    }

    public final void Zk1(String str, Throwable th) {
        TeenResultWrapperLiveData<AwemeV1AwemeDeleteResponse> teenResultWrapperLiveData = this.a;
        AwemeV1AwemeDeleteResponse awemeV1AwemeDeleteResponse = new AwemeV1AwemeDeleteResponse(null, null);
        C0LSB c0lsb = new C0LSB(awemeV1AwemeDeleteResponse, "aid", null);
        JSONObject extraJson = c0lsb.LIZ.getExtraJson();
        if (extraJson != null) {
            extraJson.put(c0lsb.LIZIZ, str);
        }
        C0LSA c0lsa = new C0LSA(-2, awemeV1AwemeDeleteResponse);
        C0LSB<Throwable> c0lsb2 = c0lsa.d;
        JSONObject extraJson2 = c0lsb2.LIZ.getExtraJson();
        if (extraJson2 != null) {
            extraJson2.put(c0lsb2.LIZIZ, th);
        }
        teenResultWrapperLiveData.postValue(c0lsa);
    }
}
