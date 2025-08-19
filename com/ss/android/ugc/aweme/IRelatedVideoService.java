package com.ss.android.ugc.aweme;

import X.AnonymousClass0945;
import X.C2386609Gr;
import X.InterfaceC23475091q;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.lynx.tasm.behavior.Behavior;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.model.AwemeDetail;
import com.ss.android.ugc.aweme.model.router.RelatedVideoPlaySharedInfo;
import com.ss.android.ugc.aweme.network.RecommendRelatedDataSource;
import com.ss.android.ugc.aweme.pay.PayViewModel;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.ugc.aweme.RelatedVideoStruct;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public interface IRelatedVideoService {
    public static final Companion Companion = Companion.LIZ;

    /* renamed from: com.ss.android.ugc.aweme.IRelatedVideoService$-CC, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static IRelatedVideoService get() {
            return IRelatedVideoService.Companion.get();
        }
    }

    List<Behavior> LIZIZ();

    long LIZJ(String str, String str2, String str3);

    PayViewModel LIZLLL(Fragment fragment);

    List<QUIModule> LJ();

    void LJFF(Aweme aweme);

    C2386609Gr LJI(String str, String str2);

    boolean LJII(RelatedVideoStruct relatedVideoStruct);

    void LJIIIIZZ();

    void LJIIIZ(Aweme aweme);

    IRetrofit LJIIJ();

    boolean LJIIJJI(String str);

    boolean LJIIL();

    InterfaceC23475091q LJIILIIL(FragmentActivity fragmentActivity, String str);

    View LJIILJJIL(Context context, ViewGroup viewGroup);

    C2386609Gr LJIILL(String str);

    RecommendRelatedDataSource LJIILLIIL(int i);

    void LJIIZILJ(Aweme aweme, String str, Map map);

    boolean LJIJ(FragmentActivity fragmentActivity, String str);

    void LJIJI(Aweme aweme, RelatedVideoPlaySharedInfo relatedVideoPlaySharedInfo);

    void LJIJJ();

    void LJIJJLI(String str, String str2);

    void LJIL(IResolution iResolution);

    Map<String, String> LJJ(FragmentActivity fragmentActivity);

    Object LJJI(Aweme aweme, int i, Continuation<? super Aweme> continuation);

    Object LJJIFFI(AnonymousClass0945 anonymousClass0945, Continuation<? super Aweme> continuation);

    boolean LJJII();

    @Deprecated(message = "RelatedVideoEnterParams#open")
    void LJJIII(Context context, RelatedVideoEnterParams relatedVideoEnterParams);

    void LJJIIJ(String str);

    void LJJIIJZLJL();

    void LJJIIZ();

    boolean LJJIIZI(Aweme aweme);

    void LJJIJ(Aweme aweme, Map map);

    CharSequence LJJIJIIJI(String str, String str2, Function0<Unit> function0);

    void LJJIJIIJIL(String str, Aweme aweme, String str2, long j);

    void LJJIJIL();

    Observable LJJIJL(String str, String str2, String str3, String str4);

    void LJJIJLIJ(Aweme aweme, Map map);

    void LJJIL(DuxTextView duxTextView, int i);

    void LJJIZ(long j, Aweme aweme, String str);

    AwemeDetail LJJJ(String str);

    IResolution getLastSelectResolution(IResolution[] iResolutionArr);

    void logChangeResolutionByRecord(Aweme aweme, IResolution iResolution, IResolution iResolution2, String str, String str2);

    /* loaded from: classes45.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        @JvmStatic
        public final IRelatedVideoService get() {
            IRelatedVideoService iRelatedVideoServiceLIZ = RelatedVideoServiceImpl.LIZ();
            Intrinsics.checkNotNullExpressionValue(iRelatedVideoServiceLIZ, "getService(...)");
            return iRelatedVideoServiceLIZ;
        }
    }
}
