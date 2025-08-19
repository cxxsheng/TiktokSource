package com.ss.android.ugc.aweme.video.hashtag;

import X.C2311141FRt;
import X.C770050U2m;
import X.C770060U2n;
import X.InterfaceC766410TvA;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewStub;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.FixCameraPerformanceStatistic;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class FakeHorizontalHashTagListModule extends C770050U2m implements InterfaceC766410TvA {
    public final C770060U2n LIZJ;
    public RecyclerView LIZLLL;
    public final Lazy LJ;
    public Function0<Unit> LJFF;
    public Function0<Unit> LJI;

    public void LJ(AVChallenge challenge) {
        Intrinsics.checkNotNullParameter(challenge, "challenge");
    }

    public final HorizontalHashTagListAdapter LIZLLL() {
        return (HorizontalHashTagListAdapter) this.LJ.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FakeHorizontalHashTagListModule(C770060U2n constructorParam) {
        VideoPublishEditModel videoPublishEditModel;
        super(constructorParam);
        Intrinsics.checkNotNullParameter(constructorParam, "constructorParam");
        this.LIZJ = constructorParam;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 881));
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.LIZ, R.id._4rp_res_0x7f0ac771);
        if (viewStub != null) {
            RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewStub.inflate(), R.id.kqr);
            this.LIZLLL = recyclerView;
            if (recyclerView != null) {
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
                linearLayoutManager.setOrientation(0);
                recyclerView.setLayoutManager(linearLayoutManager);
                recyclerView.setAdapter(LIZLLL());
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Ti
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        float f;
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        if (parent.getChildAdapterPosition(view) == 0) {
                            f = 16.0f;
                        } else {
                            f = 8.0f;
                        }
                        outRect.set((int) UIUtils.dip2Px(f), 0, 0, (int) UIUtils.dip2Px(16.0f));
                    }
                });
                if (FixCameraPerformanceStatistic.LIZ() && (videoPublishEditModel = constructorParam.LJ) != null) {
                    recyclerView.addOnScrollListener(C2311141FRt.LIZIZ("publish_horizontal_hash_tag", "scroll-changed", "scroll_stop", new ALambdaS849S0100000_18(videoPublishEditModel, 880), null));
                }
            }
        }
    }
}
