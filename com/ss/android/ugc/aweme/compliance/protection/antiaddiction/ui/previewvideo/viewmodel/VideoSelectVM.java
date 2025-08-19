package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.viewmodel;

import X.C1314450kCW;
import X.C961940b1x;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.PreviewVideoConfig;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.repository.VideoSelectRepository;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes22.dex */
public final class VideoSelectVM extends QViewModel {
    public final VideoSelectRepository a = new VideoSelectRepository();
    public final MutableLiveData<C961940b1x> b = new MutableLiveData<>();

    public final void Zk1(PreviewVideoConfig videoConfig, C1314450kCW customStyle) {
        Intrinsics.checkNotNullParameter(videoConfig, "videoConfig");
        Intrinsics.checkNotNullParameter(customStyle, "customStyle");
        BuildersKt__Builders_commonKt.launch$default(QViewModelKt.getViewModelScope(this), null, null, new VideoSelectVM$trySelectCurrentVideo$1(this, videoConfig, customStyle, null), 3, null);
    }

    public static Object Yk1(PreviewVideoConfig previewVideoConfig, String str, Continuation continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new VideoSelectVM$getCustomTitlesOrNull$2(previewVideoConfig, str, null), continuation);
    }
}
