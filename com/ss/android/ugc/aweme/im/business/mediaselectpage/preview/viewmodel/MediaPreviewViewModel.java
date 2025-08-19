package com.ss.android.ugc.aweme.im.business.mediaselectpage.preview.viewmodel;

import X.InterfaceC560570Lrw;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.preview.helper.MediaPlayHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.preview.model.MediaPreviewSettings;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

/* loaded from: classes6.dex */
public class MediaPreviewViewModel extends MediaChooseViewModel2 {
    public MediaPreviewSettings A;
    public InterfaceC560570Lrw B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;

    public final NextLiveData<MediaModel> El1() {
        return (NextLiveData) this.C.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        ((TTVideoPlayerManager) ((MediaPlayHelper) this.E.getValue()).LIZ.getValue()).LJIILJJIL();
    }

    public MediaPreviewViewModel() {
        MediaPreviewSettings.Companion.getClass();
        this.A = MediaPreviewSettings.DEFAULT;
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(254));
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(255));
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(256));
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(542));
    }
}
