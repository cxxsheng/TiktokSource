package com.ss.android.ugc.aweme.im.business.mediaselectpage.edit;

import com.ss.android.ugc.aweme.im.abtest.ImLocalVideoPlayerReleaseSetting;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.helper.IMEditVideoPlayHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.preview.viewmodel.MediaPreviewViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

/* loaded from: classes6.dex */
public final class IMMediaEditViewModel extends MediaPreviewViewModel {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f10539J = 0;
    public int H;
    public final Lazy G = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(249));
    public final Lazy I = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(541));

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2
    public final int ql1() {
        Integer maxCount = this.A.getMaxCount();
        if (maxCount != null) {
            return maxCount.intValue();
        }
        return super.ql1();
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.preview.viewmodel.MediaPreviewViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        IMEditVideoPlayHelper iMEditVideoPlayHelper;
        super.onCleared();
        if (((Boolean) ImLocalVideoPlayerReleaseSetting.LIZ.getValue()).booleanValue() && (iMEditVideoPlayHelper = (IMEditVideoPlayHelper) this.G.getValue()) != null) {
            iMEditVideoPlayHelper.LIZ().LJIILJJIL();
            iMEditVideoPlayHelper.LIZIZ = null;
        }
    }
}
