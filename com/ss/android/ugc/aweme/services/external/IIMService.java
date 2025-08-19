package com.ss.android.ugc.aweme.services.external;

import android.app.Activity;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public interface IIMService {
    String appendUrlParamForMomentMemory(String str, String str2, String str3);

    void decryptVideo(String str, String str2, String str3, Function0<Unit> function0, Function1<? super String, Unit> function1);

    void destory();

    String getMediaPropList(String str);

    void preloadAvEnv();

    void startEmojiEdit(Activity activity, boolean z, List<MediaModel> list, Map<String, String> map);

    void startMediaMessageEdit(Activity activity, InfiniIMShareModel infiniIMShareModel);

    void startMediaMessageEditForSolid(Activity activity, IMStartEditPageParam iMStartEditPageParam);

    void synthesisGif(String str, String str2, SynthesisTextConfig synthesisTextConfig, SynthesisPhotoCallBack synthesisPhotoCallBack);
}
