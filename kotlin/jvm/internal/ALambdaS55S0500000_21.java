package kotlin.jvm.internal;

import X.C0B3T;
import X.C0JY2;
import X.C0Y11;
import X.C0Y7Z;
import X.C0Y92;
import X.C873550Y8o;
import X.C873610Y8u;
import X.C885400Yhb;
import X.InterfaceC872300Y3t;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.music.video.SearchMusicMultiVideoSubHolder;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.xsearch.cityhorizontal.SearchHorizontalViewV2;
import kotlin.jvm.functions.Function0;

/* loaded from: classes15.dex */
public class ALambdaS55S0500000_21 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS55S0500000_21 aLambdaS55S0500000_21) {
        Context context = ((C885400Yhb) aLambdaS55S0500000_21.l3).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SearchMusicMultiVideoSubHolder searchMusicMultiVideoSubHolder = (SearchMusicMultiVideoSubHolder) aLambdaS55S0500000_21.l4;
        C873550Y8o c873550Y8o = new C873550Y8o(context, searchMusicMultiVideoSubHolder, (InterfaceC872300Y3t) searchMusicMultiVideoSubHolder.LJIJ().i.getValue(), ((SearchMusicMultiVideoSubHolder) aLambdaS55S0500000_21.l4).LJIJ().LIZ(), ((SearchMusicMultiVideoSubHolder) aLambdaS55S0500000_21.l4).LJIIZILJ(), (C0JY2) aLambdaS55S0500000_21.l1, (C873610Y8u) aLambdaS55S0500000_21.l2);
        c873550Y8o.b = (C0Y11) aLambdaS55S0500000_21.l0;
        ((SearchMusicMultiVideoSubHolder) aLambdaS55S0500000_21.l4).LJIJ().g = c873550Y8o;
        return c873550Y8o;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS55S0500000_21 aLambdaS55S0500000_21) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(((C0Y92) aLambdaS55S0500000_21.l4).n);
        View view = (View) aLambdaS55S0500000_21.l1;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup parent = (ViewGroup) view;
        InterfaceC872300Y3t provider = (InterfaceC872300Y3t) aLambdaS55S0500000_21.l0;
        C0Y11 playVideoObserver = (C0Y11) aLambdaS55S0500000_21.l2;
        C0JY2 c0jy2 = (C0JY2) aLambdaS55S0500000_21.l3;
        C873610Y8u c873610Y8u = ((C0Y92) aLambdaS55S0500000_21.l4).l;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(playVideoObserver, "playVideoObserver");
        SearchMusicMultiVideoSubHolder searchMusicMultiVideoSubHolder = new SearchMusicMultiVideoSubHolder(new C885400Yhb(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d30d6, parent)), provider, c0jy2, playVideoObserver, c873610Y8u);
        ((C0Y92) aLambdaS55S0500000_21.l4).n.addView(searchMusicMultiVideoSubHolder.LJIILL());
        ((C0Y92) aLambdaS55S0500000_21.l4).Qf(searchMusicMultiVideoSubHolder);
        searchMusicMultiVideoSubHolder.LJIJ().k = (C0Y92) aLambdaS55S0500000_21.l4;
        return searchMusicMultiVideoSubHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS55S0500000_21 aLambdaS55S0500000_21) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(((SearchHorizontalViewV2) aLambdaS55S0500000_21.l4).l);
        View view = (View) aLambdaS55S0500000_21.l1;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup parent = (ViewGroup) view;
        InterfaceC872300Y3t interfaceC872300Y3t = (InterfaceC872300Y3t) aLambdaS55S0500000_21.l0;
        C0Y11 c0y11 = (C0Y11) aLambdaS55S0500000_21.l3;
        SearchHorizontalViewV2 searchHorizontalViewV2 = (SearchHorizontalViewV2) aLambdaS55S0500000_21.l4;
        C0B3T lynxCallback = (C0B3T) aLambdaS55S0500000_21.l2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        View viewLIZJ = SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d324c, parent);
        TextView textView = new C885400Yhb(viewLIZJ).a;
        if (textView != null) {
            textView.setVisibility(8);
        }
        C0Y7Z c0y7z = new C0Y7Z(new C885400Yhb(viewLIZJ), interfaceC872300Y3t, c0y11, searchHorizontalViewV2, lynxCallback);
        ((SearchHorizontalViewV2) aLambdaS55S0500000_21.l4).l.addView(c0y7z.LJIILL());
        ((SearchHorizontalViewV2) aLambdaS55S0500000_21.l4).Qf(c0y7z);
        return c0y7z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0500000_21(C0Y92 c0y92, View view, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, C0JY2 c0jy2, int i) {
        super(0);
        this.$t = i;
        this.l4 = c0y92;
        this.l1 = view;
        this.l0 = interfaceC872300Y3t;
        this.l2 = c0y11;
        this.l3 = c0jy2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0500000_21(C885400Yhb c885400Yhb, SearchMusicMultiVideoSubHolder searchMusicMultiVideoSubHolder, C0JY2 c0jy2, C873610Y8u c873610Y8u, C0Y11 c0y11, int i) {
        super(0);
        this.$t = i;
        this.l3 = c885400Yhb;
        this.l4 = searchMusicMultiVideoSubHolder;
        this.l1 = c0jy2;
        this.l2 = c873610Y8u;
        this.l0 = c0y11;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS55S0500000_21(SearchHorizontalViewV2 searchHorizontalViewV2, View view, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, C0B3T c0b3t, int i) {
        super(0);
        this.$t = i;
        this.l4 = searchHorizontalViewV2;
        this.l1 = view;
        this.l0 = interfaceC872300Y3t;
        this.l3 = c0y11;
        this.l2 = c0b3t;
    }
}
