package com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.base.BaseMvMediaGoNextImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MvTextAudioGoNextImpl extends BaseMvMediaGoNextImpl {
    @Override // X.InterfaceC708140RjN
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.base.BaseMvMediaGoNextImpl, X.InterfaceC708140RjN
    public final void LIZ(final MvCreateVideoData videoData) {
        Intrinsics.checkNotNullParameter(videoData, "videoData");
        final ArrayList arrayList = new ArrayList();
        ArrayList<MvSourceItemInfo> sourceItemList = videoData.sourceItemList;
        Intrinsics.checkNotNullExpressionValue(sourceItemList, "sourceItemList");
        arrayList.addAll(sourceItemList);
        Task.call(new Callable() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvTextAudioGoNextImpl$startGoNextAction$1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                this.a.LIZJ(videoData, arrayList);
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MvTextAudioGoNextImpl(FragmentActivity activity, MvThemeData selectMvData, List list, ShortVideoContext shortVideoContext, Bundle bundle) {
        super(bundle, activity, shortVideoContext, selectMvData, list);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(selectMvData, "selectMvData");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
    }
}
