package com.ss.android.ugc.aweme.base;

import X.C0W41;
import X.C0Y11;
import X.C0Y1T;
import X.C0Y1Z;
import X.C0Z8X;
import X.C1660070tBy;
import X.C1IUN;
import X.C21629519e6;
import X.C2380391I0c;
import X.C861410Xk0;
import X.C863490XnM;
import X.C863710Xni;
import X.C863720Xnj;
import X.C864380Xon;
import X.C864720XpL;
import X.C865830Xr8;
import X.C870990XzS;
import X.InterfaceC862100Xl7;
import X.InterfaceC862490Xlk;
import X.InterfaceC863380XnB;
import X.InterfaceC864890Xpc;
import X.InterfaceC867220XtN;
import X.InterfaceC873680Y9b;
import X.InterfaceC887930Ylg;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.base.module.keysegment.SearchKeySegmentBubbleHelper;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityNativeCardExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.common.SearchBtmProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchCardParams implements QModel, InterfaceC862490Xlk, InterfaceC863380XnB {
    public String A;
    public String B;
    public C870990XzS C;
    public SearchMixFeed D;
    public boolean E;
    public boolean F;
    public boolean G;
    public final Lazy H;
    public ScrollStateObserver I;

    /* renamed from: J, reason: collision with root package name */
    public C864720XpL f8615J;
    public C863490XnM K;
    public Function0<SearchSlidesPhotosAlbum> L;
    public Function0<C1660070tBy> M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f8616O;
    public Function0<? extends IPlayerManager> P;
    public SearchKeySegmentBubbleHelper Q;
    public Function0<Unit> R;
    public C864380Xon S;
    public String T;
    public String U;
    public final C863720Xnj V;
    public final InterfaceC862100Xl7 a;
    public C865830Xr8 b;
    public int c;
    public String d;
    public boolean e;
    public SearchResultParam f;
    public ItemMobParam g;
    public List<Runnable> h;
    public Integer i;
    public Integer j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Aweme f8617m;
    public List<Comment> n;
    public List<User> o;
    public int p;
    public String q;
    public InterfaceC887930Ylg r;
    public InterfaceC864890Xpc s;

    /* renamed from: t, reason: collision with root package name */
    public final C863710Xni f8618t;
    public final boolean u;
    public C0Y11 v;
    public InterfaceC873680Y9b w;
    public InterfaceC867220XtN x;
    public int y;
    public Integer z;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return -1;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EnterDetailMethod {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EnterDetailMethod[] $VALUES;
        public static final EnterDetailMethod SINGLE_COMMENT;
        public static final EnterDetailMethod TEXT_INFO;
        public static final EnterDetailMethod VIDEO_AI_BOT_ABSTRACT_TAG;
        public static final EnterDetailMethod VIDEO_INFO;
        public final String value;

        public static EnumEntries<EnterDetailMethod> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static EnterDetailMethod[] values() {
            return (EnterDetailMethod[]) $VALUES.clone();
        }

        static {
            EnterDetailMethod enterDetailMethod = new EnterDetailMethod("VIDEO_INFO", 0, "videoinfo");
            VIDEO_INFO = enterDetailMethod;
            EnterDetailMethod enterDetailMethod2 = new EnterDetailMethod("TEXT_INFO", 1, "textinfo");
            TEXT_INFO = enterDetailMethod2;
            EnterDetailMethod enterDetailMethod3 = new EnterDetailMethod("SINGLE_COMMENT", 2, "click_search_single_comment_card");
            SINGLE_COMMENT = enterDetailMethod3;
            EnterDetailMethod enterDetailMethod4 = new EnterDetailMethod("VIDEO_AI_BOT_ABSTRACT_TAG", 3, "video_ai_bot_abstract_tag");
            VIDEO_AI_BOT_ABSTRACT_TAG = enterDetailMethod4;
            EnterDetailMethod[] enterDetailMethodArr = {enterDetailMethod, enterDetailMethod2, enterDetailMethod3, enterDetailMethod4};
            $VALUES = enterDetailMethodArr;
            $ENTRIES = EnumEntriesKt.enumEntries(enterDetailMethodArr);
        }

        public static EnterDetailMethod valueOf(String str) {
            return (EnterDetailMethod) Enum.valueOf(EnterDetailMethod.class, str);
        }

        public EnterDetailMethod(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public ItemMobParam LIZJ() {
        return this.g;
    }

    public C0Y11 LIZLLL() {
        return this.v;
    }

    public SearchResultParam LJ() {
        return this.f;
    }

    @Override // X.InterfaceC863380XnB
    public final C865830Xr8 getConfig() {
        return this.b;
    }

    public String getEventType() {
        return this.d;
    }

    @Override // X.InterfaceC862490Xlk
    public final C0Y1Z<?> LIZ() {
        Aweme aweme = this.f8617m;
        if (aweme != null) {
            getEventType();
            return C0Y1T.LIZ(aweme, LIZJ(), this.q);
        }
        return null;
    }

    public final boolean LIZIZ() {
        Aweme aweme = this.f8617m;
        if (aweme != null) {
            if (C0W41.LIZ(aweme) && C1IUN.LIZJ.d(getEventType())) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final C2380391I0c LJFF() {
        if (!this.a.fragment().isDetached() && this.a.fragment().getActivity() != null) {
            return (C2380391I0c) ViewModelProviders.of(this.a.fragment()).get(C2380391I0c.class);
        }
        return null;
    }

    public void LJII(ItemMobParam itemMobParam) {
        this.g = itemMobParam;
    }

    public final void LJI(Aweme aweme) {
        boolean z = false;
        if ((SearchUiQualityNativeCardExperiment.LIZ() || !C21629519e6.LJJJIL(aweme)) && !PadCommonServiceImpl.LIZJ().isPad() && ((!SearchIterationCodeSettings.LIZIZ("fix_xigua_componentization_ui_abnormal")) || !C861410Xk0.LIZ(aweme))) {
            z = true;
        }
        this.F = z;
        this.U = SearchBtmProvider.INSTANCE.getCardBtm(aweme);
        this.f8617m = aweme;
    }

    public SearchCardParams(InterfaceC862100Xl7 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.p = -1;
        this.f8618t = new C863710Xni();
        this.u = C0Z8X.LIZ(context.fragment().getContext());
        this.A = "";
        this.B = "";
        this.H = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS319S0000000_21.get$arr$(6));
        this.N = true;
        this.f8616O = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(374));
        this.U = "";
        this.V = new C863720Xnj();
    }
}
