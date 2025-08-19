package com.ss.android.ugc.aweme.teen.search.general.card.single_video;

import X.AbstractC1309890k5A;
import X.C1309800k51;
import X.C1309810k52;
import X.C1318760kJT;
import X.C2203208dP;
import X.C2224908gu;
import X.InterfaceC1067450dm8;
import X.InterfaceC1309980k5J;
import X.InterfaceC1310170k5c;
import X.InterfaceC1310180k5d;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.model.TeenVideoCard;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.search.general.card.single_video.SingleVideoItemDelegate;
import com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper;
import com.ss.android.ugc.aweme.teen.search.general.recyclerview.viewholder.item.base.AbsFeedItemDelegateExtKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class SingleVideoItemDelegate extends AbstractC1309890k5A<TeenVideoCard> implements InterfaceC1310180k5d, InterfaceC1310170k5c {
    public final C1309800k51 d;
    public TeenVideoCard e;
    public Aweme f;
    public Integer g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13012m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;

    @Override // X.InterfaceC1310180k5d
    public final InterfaceC1309980k5J W() {
        return (SearchVideoPlayerViewHelper) this.l.getValue();
    }

    @Override // X.InterfaceC1310170k5c
    public final List<View> getMobShowDetectViews() {
        return (List) this.r.getValue();
    }

    @Override // X.InterfaceC1310180k5d
    public final View getVideoPlayerView() {
        return (View) this.j.getValue();
    }

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZLLL() {
        C2203208dP.LIZIZ(this.a, this.d);
        LJI((List) this.q.getValue());
        super.LIZLLL();
    }

    @Override // X.InterfaceC1310170k5c
    public final void a0() {
        C2224908gu.LJI(this.a);
        C1318760kJT c1318760kJT = (C1318760kJT) this.h.getValue();
        if (c1318760kJT != null) {
            c1318760kJT.bl1(this.g, "on_page_selected");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0k51] */
    public SingleVideoItemDelegate(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.d = new InterfaceC1067450dm8() { // from class: X.0k51
            @Override // X.InterfaceC1067450dm8
            public final ITrackContext mh() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 referrerTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 parentTrackNode() {
                TeenAmeBaseFragment teenAmeBaseFragment;
                C1310450k64 c1310450k64 = this.a.b;
                if (c1310450k64 != null) {
                    teenAmeBaseFragment = c1310450k64.LIZ;
                } else {
                    teenAmeBaseFragment = null;
                }
                if (!(teenAmeBaseFragment instanceof InterfaceC1067450dm8)) {
                    return null;
                }
                return (InterfaceC1067450dm8) teenAmeBaseFragment;
            }

            @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
            public final void w9(C03B7 params) {
                String strOptString;
                JSONObject mobData;
                Intrinsics.checkNotNullParameter(params, "params");
                SingleVideoItemDelegate singleVideoItemDelegate = this.a;
                params.LIZJ("video_card", "show_type", false, "default");
                params.LIZJ(1, "can_auto_play", false, "default");
                TeenVideoCard teenVideoCard = singleVideoItemDelegate.e;
                if (teenVideoCard != null && (mobData = teenVideoCard.getMobData()) != null) {
                    strOptString = mobData.optString("search_attach_info");
                } else {
                    strOptString = null;
                }
                params.LIZJ(strOptString, "search_attach_info", false, "default");
                Aweme aweme = singleVideoItemDelegate.f;
                if (aweme != null) {
                    C2224908gu.LIZ(params, aweme);
                }
            }
        };
        this.h = AbsFeedItemDelegateExtKt.LIZ(this);
        this.i = UiExtKt.LJJI(new ALambdaS853S0100000_22(itemView, 781));
        this.j = UiExtKt.LJJI(new ALambdaS853S0100000_22(itemView, 782));
        this.k = UiExtKt.LJJI(new ALambdaS859S0100000_28(itemView, 931));
        this.l = UiExtKt.LJJI(new ALambdaS553S0200000_28(itemView, this, 91));
        this.f13012m = UiExtKt.LJJI(new ALambdaS859S0100000_28(itemView, 932));
        this.n = UiExtKt.LJJI(new ALambdaS859S0100000_28(itemView, 927));
        this.o = UiExtKt.LJJI(new ALambdaS859S0100000_28(itemView, 930));
        this.p = UiExtKt.LJJI(new ALambdaS859S0100000_28(itemView, 928));
        this.q = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 933));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 929));
    }

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(TeenVideoCard teenVideoCard, int i) {
        Aweme awemeInfo;
        super.LIZIZ(i, teenVideoCard);
        this.e = teenVideoCard;
        this.g = Integer.valueOf(i);
        if (teenVideoCard != null && (awemeInfo = teenVideoCard.getAwemeInfo()) != null) {
            C1309810k52.LIZ((View) this.i.getValue(), (FrameLayout) this.j.getValue(), (SmartImageView) this.k.getValue(), awemeInfo);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.yfu);
            if (textView != null) {
                UiExtKt.LJJ(textView, awemeInfo.getDesc());
            }
        } else {
            awemeInfo = null;
        }
        this.f = awemeInfo;
    }
}
