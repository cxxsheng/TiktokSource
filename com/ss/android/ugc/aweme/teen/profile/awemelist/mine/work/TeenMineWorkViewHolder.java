package com.ss.android.ugc.aweme.teen.profile.awemelist.mine.work;

import X.AbstractC1331410kds;
import X.C0XUE;
import X.C1300704wE;
import X.C1310760k6Z;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.track.TeenTrackMobHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenMineWorkViewHolder extends AbstractC1331410kds<Aweme> {
    public final LifecycleOwner f;
    public final Lazy g;
    public final Lazy h;
    public boolean i;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        UrlModel originCover;
        Video video;
        Object value = this.g.getValue();
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.q_2);
        Aweme aweme = (Aweme) this.a;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            originCover = video.getOriginCover();
        } else {
            originCover = null;
        }
        value.getClass();
        C1310760k6Z.LIZ(smartImageView, originCover);
    }

    public final void j2() {
        if (this.i) {
            return;
        }
        this.i = true;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"group_id", "rank"});
        TeenTrackMobHelper teenTrackMobHelper = TeenTrackMobHelper.LIZ;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        teenTrackMobHelper.trackEvent(itemView, "teen_personal_work_card_show", listListOf);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenMineWorkViewHolder(View itemView, LifecycleOwner lifecycleOwner) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = lifecycleOwner;
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.q_2);
        this.g = UiExtKt.LJJI(AFLambdaS326S0000000_28.get$arr$(612));
        this.h = C0XUE.LIZJ(C1300704wE.class, new ALambdaS859S0100000_28(this, 853));
    }
}
