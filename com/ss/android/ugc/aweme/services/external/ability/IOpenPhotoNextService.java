package com.ss.android.ugc.aweme.services.external.ability;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public interface IOpenPhotoNextService {
    void gotoMusicShare(FragmentActivity fragmentActivity, Bundle bundle, String str, boolean z, IPageToFinish iPageToFinish, Function1<? super VideoComposer, Unit> function1, Function1<? super Creation, Unit> function12);

    void gotoNextPage(FragmentActivity fragmentActivity, boolean z, Bundle bundle, List<String> list, boolean z2, IPageToFinish iPageToFinish);

    void gotoNextPage(FragmentActivity fragmentActivity, boolean z, Bundle bundle, List<String> list, boolean z2, boolean z3, boolean z4, IPageToFinish iPageToFinish);
}
