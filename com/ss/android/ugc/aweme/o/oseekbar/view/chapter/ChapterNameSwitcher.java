package com.ss.android.ugc.aweme.o.oseekbar.view.chapter;

import X.C1365970lXc;
import X.C1366010lXg;
import X.C2337208z1;
import X.C510440JtH;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.o.oseekbar.model.ChapterConfig;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.List;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ChapterNameSwitcher {
    public final RecyclerView LIZ;
    public final C2337208z1 LIZIZ;
    public List<? extends ChapterInfo> LIZJ;

    public ChapterNameSwitcher(RecyclerView r, QContext qContext, ChapterConfig chapterConfig, C2337208z1 c2337208z1) {
        NextLiveData<C1365970lXc> nextLiveData;
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        this.LIZ = r;
        this.LIZIZ = c2337208z1;
        if (c2337208z1 != null && (nextLiveData = c2337208z1.b) != null) {
            nextLiveData.observe(qContext.lifecycleOwner(), new C510440JtH(new ALambdaS913S0100000_29(this, 457)));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(r, new View.OnTouchListener() { // from class: X.0lXh
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        Context context = r.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        r.setLayoutManager(new ChapterLinearLayoutManager(context));
        r.setAdapter(new C1366010lXg(this, chapterConfig));
    }
}
