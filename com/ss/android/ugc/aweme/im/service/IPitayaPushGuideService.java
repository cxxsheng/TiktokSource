package com.ss.android.ugc.aweme.im.service;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public interface IPitayaPushGuideService {
    void LIZ(String str, String str2, Function1<? super PushGuideMessage, PushGuideMessage> function1);

    void LIZIZ(String str, Fragment fragment, List<PushGuideHeaderContentModel> list, Map<String, String> map, Function1<? super Boolean, Unit> function1, Function0<Unit> function0);

    DialogFragment LIZJ();
}
