package com.ss.android.ugc.aweme.comment.widgets.header;

import X.C09BC;
import X.C0G0D;
import X.C1027220cjF;
import X.C1032050cr2;
import X.C1037970d0a;
import X.C1043890dA8;
import X.C1050820dLJ;
import X.C1052020dNF;
import X.C1053860dQD;
import X.C1057860dWf;
import X.C1318760kJT;
import X.C197N;
import X.C19L0;
import X.C20848316bO;
import X.C2125308Ee;
import X.C21564919Ky;
import X.C21565019Kz;
import X.C405400FoF;
import X.C405410FoG;
import X.C951360akt;
import X.InterfaceC1057910dWk;
import X.InterfaceC1057970dWq;
import X.InterfaceC1057990dWs;
import X.InterfaceC1058060dWz;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.util.CommentRelatedArticleUtils;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.social.MusicAndSearchTopBarPriority;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.header.AdCardHeaderView;
import com.ss.android.ugc.aweme.header.ECommerceCommentHeaderView;
import com.ss.android.ugc.aweme.header.GeneralAnchorCommentHeaderView;
import com.ss.android.ugc.aweme.header.MicroAppCommentHeaderView;
import com.ss.android.ugc.aweme.header.MusicLinkCommentHeaderAdapter;
import com.ss.android.ugc.aweme.header.NewPoiStyleCommentHeaderView;
import com.ss.android.ugc.aweme.header.NovelBookCommentHeaderView;
import com.ss.android.ugc.aweme.header.PlayletBarTopCommentHeaderView;
import com.ss.android.ugc.aweme.header.PlayletCommentHeaderView;
import com.ss.android.ugc.aweme.header.PoiCategoryCommentAnchor;
import com.ss.android.ugc.aweme.header.PoiCommentHeaderView;
import com.ss.android.ugc.aweme.header.PoiTradeGoodsCommentAnchor;
import com.ss.android.ugc.aweme.header.RelatedSearchAdCommentHeaderView;
import com.ss.android.ugc.aweme.header.RelatedSearchCommentHeaderView;
import com.ss.android.ugc.aweme.header.YSZAnchorCommentHeaderView;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorCommentStruct;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CommentHeaderWidget extends C197N implements InterfaceC1057910dWk {
    public static final Lazy<C19L0> q = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(227));
    public InterfaceC1058060dWz j;
    public InterfaceC1057990dWs k;
    public boolean n;
    public boolean o;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(228));

    /* renamed from: m, reason: collision with root package name */
    public final HashMap<Class<?>, AbsCommentHeaderView> f9030m = new HashMap<>();
    public final C1057860dWf p = new InterfaceC1057970dWq() { // from class: X.0dWf
        @Override // X.InterfaceC1057970dWq
        public final void LIZ() {
            InterfaceC1057990dWs interfaceC1057990dWs = this.LIZ.k;
            if (interfaceC1057990dWs != null) {
                interfaceC1057990dWs.hide();
            }
        }

        @Override // X.InterfaceC1057970dWq
        public final boolean LIZIZ(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (NoDoubleClickUtils.isDoubleClick(view)) {
                return true;
            }
            InterfaceC1058060dWz interfaceC1058060dWz = this.LIZ.j;
            if (interfaceC1058060dWz != null && interfaceC1058060dWz.LIZ()) {
                return true;
            }
            return false;
        }
    };

    @Override // X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d04d4;
    }

    @Override // X.C197N, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ShowViewType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShowViewType[] $VALUES;
        public static final ShowViewType AD_SEARCH;
        public static final ShowViewType EMPTY;
        public static final ShowViewType SEARCH;

        public static EnumEntries<ShowViewType> getEntries() {
            return $ENTRIES;
        }

        public static ShowViewType[] values() {
            return (ShowViewType[]) $VALUES.clone();
        }

        static {
            ShowViewType showViewType = new ShowViewType("EMPTY", 0);
            EMPTY = showViewType;
            ShowViewType showViewType2 = new ShowViewType("SEARCH", 1);
            SEARCH = showViewType2;
            ShowViewType showViewType3 = new ShowViewType("AD_SEARCH", 2);
            AD_SEARCH = showViewType3;
            ShowViewType[] showViewTypeArr = {showViewType, showViewType2, showViewType3};
            $VALUES = showViewTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(showViewTypeArr);
        }

        public static ShowViewType valueOf(String str) {
            return (ShowViewType) Enum.valueOf(ShowViewType.class, str);
        }

        public ShowViewType(String str, int i) {
        }
    }

    public final C19L0 LJJIII() {
        return (C19L0) this.l.getValue();
    }

    @Override // X.C197N, X.AbstractC1330370kcC
    public final void onCreate() {
        super.onCreate();
        this.d.al1("comment_reopen_aweme_and_params", this, false);
    }

    @Override // X.C197N, X.AbstractC1330370kcC
    public final void onDestroy() {
        super.onDestroy();
        AbsCommentHeaderView absCommentHeaderView = this.f9030m.get(RelatedSearchCommentHeaderView.class);
        if (absCommentHeaderView != null) {
            absCommentHeaderView.LJIILJJIL();
        }
    }

    @Override // X.AbstractC1330370kcC
    public final void onResume() {
        super.onResume();
        AbsCommentHeaderView absCommentHeaderView = this.f9030m.get(RelatedSearchCommentHeaderView.class);
        if (absCommentHeaderView != null) {
            absCommentHeaderView.LJIILLIIL();
        }
    }

    @Override // X.AbstractC1330370kcC
    public final void onStop() {
        super.onStop();
        CommentRelatedArticleUtils.a.getClass();
        AbsCommentHeaderView absCommentHeaderView = this.f9030m.get(RelatedSearchCommentHeaderView.class);
        if (absCommentHeaderView != null) {
            absCommentHeaderView.LJIIZILJ();
        }
    }

    public final boolean LJJIIJ() {
        if (LJJI() && LJIJI() != null && C21565019Kz.LIZJ().LJJIIZI(LJIJI()) && C1027220cjF.LIZIZ().cansShowFoodTakeoutCommentHeader()) {
            return true;
        }
        return false;
    }

    public final boolean LJJIIJZLJL() {
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        if (!LJJI() || !LJJIII().LJJ(0, LJIJI(), true) || (anchorInfo = LJIJI().getAnchorInfo()) == null || anchorInfo.getTitle() == null || (anchorInfo2 = LJIJI().getAnchorInfo()) == null || anchorInfo2.getTitleTag() == null) {
            return false;
        }
        return true;
    }

    public final boolean LJJIIZ() {
        AnchorInfo anchorInfo;
        if (!LJJI() || !LJJIII().LJJIIJZLJL(0, LJIJI(), true) || (anchorInfo = LJIJI().getAnchorInfo()) == null || anchorInfo.getTitle() == null) {
            return false;
        }
        AnchorInfo anchorInfo2 = LJIJI().getAnchorInfo();
        Intrinsics.checkNotNull(anchorInfo2);
        if (anchorInfo2.getTitleTag() == null) {
            return false;
        }
        return true;
    }

    public final void LJJIIZI() {
        Iterator<Map.Entry<Class<?>, AbsCommentHeaderView>> it = this.f9030m.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LJIJJ(8);
        }
    }

    @Override // X.C197N, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((C09BC) obj);
    }

    public final <T extends AbsCommentHeaderView> void LJJIJ(Class<T> cls) {
        LJJIIZI();
        if (this.f9030m.containsKey(cls)) {
            AbsCommentHeaderView absCommentHeaderView = this.f9030m.get(cls);
            if (absCommentHeaderView != null) {
                absCommentHeaderView.LJIL(LJIJJLI(), LJIJI());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showView() cache hit: keyClass = ");
            sb.append(cls);
            StringBuilderCache.release(sb);
            return;
        }
        try {
            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(Context.class, ViewGroup.class, InterfaceC1057970dWq.class);
            declaredConstructor.setAccessible(true);
            View view = this.c;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            T tNewInstance = declaredConstructor.newInstance(this.a, view, this.p);
            this.f9030m.put(cls, tNewInstance);
            tNewInstance.LJIL(LJIJJLI(), LJIJI());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.wid.he.com362", "sv", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("showView() cache miss: keyClass = ");
        sb2.append(cls);
        StringBuilderCache.release(sb2);
    }

    public final boolean LJJIJIIJI(String str) {
        Aweme awemeLJIJI;
        Aweme awemeLJIJI2;
        Aweme awemeLJIJI3;
        LJJIII().LJIJJLI();
        if (Intrinsics.areEqual(str, "iron_man")) {
            if (!LJJI() || (awemeLJIJI3 = LJIJI()) == null || !C21565019Kz.LIZJ().LJIIJ(0, awemeLJIJI3, true) || awemeLJIJI3.getMicroAppInfo() == null) {
                return false;
            }
            return true;
        }
        LJJIII().LJIJJ();
        if (Intrinsics.areEqual(str, "poi")) {
            if (!LJJI() || (awemeLJIJI2 = LJIJI()) == null || !C21565019Kz.LIZJ().LJIJI(0, awemeLJIJI2, true) || awemeLJIJI2.getPoiStruct() == null) {
                return false;
            }
            return true;
        }
        LJJIII().LJJI();
        if (!Intrinsics.areEqual(str, "shopping_cart") || !LJJI() || (awemeLJIJI = LJIJI()) == null || !C21565019Kz.LIZJ().LJIIL(0, awemeLJIJI, true) || awemeLJIJI.getPromotion() == null) {
            return false;
        }
        return true;
    }

    @Override // X.C197N
    /* renamed from: LJJIFFI */
    public final void onChanged(C09BC c09bc) {
        VideoCommentPageParam videoCommentPageParam;
        AbsCommentHeaderView absCommentHeaderView;
        AbsCommentHeaderView absCommentHeaderView2;
        AbsCommentHeaderView absCommentHeaderView3;
        AbsCommentHeaderView absCommentHeaderView4;
        Aweme awemeLJIJI;
        AbsCommentHeaderView absCommentHeaderView5;
        AbsCommentHeaderView absCommentHeaderView6;
        AbsCommentHeaderView absCommentHeaderView7;
        Aweme awemeLJIJI2;
        AbsCommentHeaderView absCommentHeaderView8;
        AbsCommentHeaderView absCommentHeaderView9;
        Aweme awemeLJIJI3;
        AbsCommentHeaderView absCommentHeaderView10;
        AbsCommentHeaderView absCommentHeaderView11;
        AbsCommentHeaderView absCommentHeaderView12;
        AbsCommentHeaderView absCommentHeaderView13;
        PoiItemExtStruct poiItemExtStruct;
        PoiAnchorCommentStruct anchorComment;
        AbsCommentHeaderView absCommentHeaderView14;
        Pair pair;
        Aweme aweme;
        Pair pair2;
        Pair pair3;
        super.onChanged(c09bc);
        if (c09bc == null) {
            return;
        }
        String str = c09bc.LIZ;
        int iHashCode = str.hashCode();
        Boolean boolValueOf = null;
        videoCommentPageParam = null;
        VideoCommentPageParam videoCommentPageParam2 = null;
        if (iHashCode != 947201672) {
            if (iHashCode == 2016314694 && str.equals("comment_aweme_and_params") && LJJI() && this.i != null) {
                Object obj = c09bc.LIZIZ;
                if (obj == null) {
                    obj = null;
                }
                if ((obj instanceof Pair) && (pair3 = (Pair) obj) != null) {
                    aweme = (Aweme) pair3.getFirst();
                } else {
                    aweme = null;
                }
                Object obj2 = c09bc.LIZIZ;
                if (obj2 == null) {
                    obj2 = null;
                }
                if ((obj2 instanceof Pair) && (pair2 = (Pair) obj2) != null) {
                    videoCommentPageParam2 = (VideoCommentPageParam) pair2.getSecond();
                }
                if (LJJI()) {
                    View view = this.b;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    this.b.setPadding(0, 0, 0, 0);
                    this.c.setPadding(0, 0, 0, 0);
                    LJJIIZI();
                    Aweme awemeLJIJI4 = LJIJI();
                    VideoCommentPageParam videoCommentPageParamLJIJJLI = LJIJJLI();
                    CommentRoot<?> commentRootLIZ = C1050820dLJ.LIZ(LJIJI());
                    if (videoCommentPageParam2 != null) {
                        videoCommentPageParam2.getEnterCommentMethod();
                    }
                    boolean zLIZ = C1043890dA8.LIZ(videoCommentPageParamLJIJJLI, commentRootLIZ);
                    if (awemeLJIJI4 != null && awemeLJIJI4.commentXiguaRelatedBar != null) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("can_anchor_show", zLIZ ? 1 : 0);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_show_with_related_video_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.header.XiguaRelatedVideoCommentHeaderPresenter", "com.ss.android.ugc.aweme.header.XiguaRelatedVideoCommentHeaderPresenter$Companion", "reportCommentShowWithRelatedVideo", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Z)V", "0");
                    }
                    VideoCommentPageParam videoCommentPageParamLJIJJLI2 = LJIJJLI();
                    CommentRoot<?> commentRootLIZ2 = C1050820dLJ.LIZ(LJIJI());
                    if (videoCommentPageParam2 != null) {
                        videoCommentPageParam2.getEnterCommentMethod();
                    }
                    if (!C1043890dA8.LIZ(videoCommentPageParamLJIJJLI2, commentRootLIZ2)) {
                        this.n = false;
                    } else {
                        LJJII(videoCommentPageParam2);
                        AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS875S0100000_44(this, 158));
                        if (this.b.getVisibility() != 8) {
                            this.o = C1037970d0a.LIZ(videoCommentPageParam2);
                        }
                        this.n = true;
                    }
                }
                if (!C1053860dQD.LIZ(videoCommentPageParam2, C1050820dLJ.LIZ(aweme))) {
                    this.b.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        if (!str.equals("comment_reopen_aweme_and_params") || !LJJI() || this.i == null) {
            return;
        }
        Object obj3 = c09bc.LIZIZ;
        if (obj3 == null) {
            obj3 = null;
        }
        if ((obj3 instanceof Pair) && (pair = (Pair) obj3) != null) {
            videoCommentPageParam = (VideoCommentPageParam) pair.getSecond();
        } else {
            videoCommentPageParam = null;
        }
        if (!LJJI()) {
            return;
        }
        VideoCommentPageParam videoCommentPageParamLJIJJLI3 = LJIJJLI();
        CommentRoot<?> commentRootLIZ3 = C1050820dLJ.LIZ(LJIJI());
        if (videoCommentPageParam != null) {
            videoCommentPageParam.getEnterCommentMethod();
        }
        if (!C1043890dA8.LIZ(videoCommentPageParamLJIJJLI3, commentRootLIZ3)) {
            this.b.setVisibility(8);
            return;
        }
        View view2 = this.b;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        this.b.setPadding(0, 0, 0, 0);
        boolean zLIZ2 = C1037970d0a.LIZ(videoCommentPageParam);
        if (!this.n || zLIZ2 != this.o) {
            LJJII(videoCommentPageParam);
            this.n = true;
        }
        if (this.b.getVisibility() != 8) {
            this.o = zLIZ2;
        }
        if (LJJI() && C21565019Kz.LIZLLL(LJIJI()) && (absCommentHeaderView14 = this.f9030m.get(AdCardHeaderView.class)) != null) {
            absCommentHeaderView14.LJIJ();
        }
        LJJIII().LJIJJ();
        if (LJJIJIIJI("poi")) {
            PoiStruct poiStruct = LJIJI().getPoiStruct();
            if (poiStruct == null) {
                return;
            }
            PoiExtJsonStruct poiExtJsonStruct = poiStruct.poiJsonStruct;
            if (poiExtJsonStruct != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (anchorComment = poiItemExtStruct.getAnchorComment()) != null && anchorComment.getPoiAnchor() != null) {
                AbsCommentHeaderView absCommentHeaderView15 = this.f9030m.get(NewPoiStyleCommentHeaderView.class);
                if (absCommentHeaderView15 != null) {
                    absCommentHeaderView15.LJIJ();
                }
            } else {
                AbsCommentHeaderView absCommentHeaderView16 = this.f9030m.get(PoiCommentHeaderView.class);
                if (absCommentHeaderView16 != null) {
                    absCommentHeaderView16.LJIJ();
                }
            }
        }
        if (LJJIIZ() && LJIJI().getAnchorInfo() != null && (absCommentHeaderView13 = this.f9030m.get(PoiTradeGoodsCommentAnchor.class)) != null) {
            absCommentHeaderView13.LJIJ();
        }
        if (LJJIIJZLJL() && LJIJI().getAnchorInfo() != null && (absCommentHeaderView12 = this.f9030m.get(PoiCategoryCommentAnchor.class)) != null) {
            absCommentHeaderView12.LJIJ();
        }
        LJJIII().LJJI();
        if (LJJIJIIJI("shopping_cart") && (absCommentHeaderView11 = this.f9030m.get(ECommerceCommentHeaderView.class)) != null) {
            absCommentHeaderView11.LJIJ();
        }
        if (LJJI() && (awemeLJIJI3 = LJIJI()) != null && C21565019Kz.LIZJ().LJ(awemeLJIJI3) && (absCommentHeaderView10 = this.f9030m.get(ECInstantCommentHeaderView.class)) != null) {
            absCommentHeaderView10.LJIJ();
        }
        if (LJJIIJ() && (absCommentHeaderView9 = this.f9030m.get(ECFoodTakeoutHeaderView.class)) != null) {
            absCommentHeaderView9.LJIJ();
        }
        if (LJJI() && (awemeLJIJI2 = LJIJI()) != null && C21565019Kz.LIZJ().LJJII(0, awemeLJIJI2, true) && (absCommentHeaderView8 = this.f9030m.get(GeneralAnchorCommentHeaderView.class)) != null) {
            absCommentHeaderView8.LJIJ();
        }
        if (LJJI() && C2125308Ee.LIZ(LJIJI()) && (absCommentHeaderView7 = this.f9030m.get(RelatedSearchCommentHeaderView.class)) != null) {
            absCommentHeaderView7.LJIJ();
        }
        if (LJJI() && C951360akt.LIZ(LJIJI()) && (absCommentHeaderView6 = this.f9030m.get(RelatedSearchAdCommentHeaderView.class)) != null) {
            absCommentHeaderView6.LJIJ();
        }
        if (((LJJI() && C21565019Kz.LJ(LJIJI(), MusicAndSearchTopBarPriority.MusicHigh)) || (LJJI() && C21565019Kz.LJ(LJIJI(), MusicAndSearchTopBarPriority.SearchHigh))) && (absCommentHeaderView5 = this.f9030m.get(MusicLinkCommentHeaderAdapter.class)) != null) {
            absCommentHeaderView5.LJIJ();
        }
        if (LJJI() && (awemeLJIJI = LJIJI()) != null && C21565019Kz.LIZJ().LJIIJ(0, awemeLJIJI, true) && awemeLJIJI.getMicroAppInfo() != null) {
            MicroAppInfo microAppInfo = LJIJI().getMicroAppInfo();
            if (microAppInfo != null) {
                boolValueOf = Boolean.valueOf(microAppInfo.isApp());
            }
            if (C0G0D.LIZLLL(boolValueOf)) {
                AbsCommentHeaderView absCommentHeaderView17 = this.f9030m.get(MicroAppCommentHeaderView.class);
                if (absCommentHeaderView17 != null) {
                    absCommentHeaderView17.LJIJ();
                }
                Aweme awemeLJIJI5 = LJIJI();
                String strLJIJJ = LJIJJ();
                if (strLJIJJ == null) {
                    strLJIJJ = "";
                }
                C19L0 c19l0LJJIII = LJJIII();
                LJIILL();
                C21564919Ky.LIZLLL(awemeLJIJI5, strLJIJJ, videoCommentPageParam, c19l0LJJIII);
            }
        }
        if (LJJI() && C21565019Kz.LJFF(LJIJI()) && (absCommentHeaderView4 = this.f9030m.get(PlayletCommentHeaderView.class)) != null) {
            absCommentHeaderView4.LJIJ();
        }
        if (LJJI()) {
            String strLJIJJ2 = LJIJJ();
            Aweme awemeLJIJI6 = LJIJI();
            if (awemeLJIJI6 != null && C20848316bO.LIZ(awemeLJIJI6, strLJIJJ2) && (absCommentHeaderView3 = this.f9030m.get(PlayletBarTopCommentHeaderView.class)) != null) {
                absCommentHeaderView3.LJIJ();
            }
        }
        if (LJJI() && C405410FoG.LIZ(LJIJI()) && (absCommentHeaderView2 = this.f9030m.get(NovelBookCommentHeaderView.class)) != null) {
            absCommentHeaderView2.LJIJ();
        }
        if (!LJJI() || !C405400FoF.LIZ(LJIJI()) || (absCommentHeaderView = this.f9030m.get(YSZAnchorCommentHeaderView.class)) == null) {
            return;
        }
        absCommentHeaderView.LJIJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r6) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.widgets.header.CommentHeaderWidget.LJJII(com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam):void");
    }

    @Override // X.InterfaceC1057910dWk
    public final int LJIILIIL(FragmentActivity fragmentActivity, C1032050cr2 c1032050cr2) {
        if (fragmentActivity != null) {
            return C21565019Kz.LIZ(fragmentActivity, c1032050cr2.LIZ, c1032050cr2.LIZIZ);
        }
        return 0;
    }

    @Override // X.InterfaceC1057910dWk
    public final void LJI(C1032050cr2 c1032050cr2, boolean z) {
        Aweme awemeLIZIZ = null;
        if (z) {
            C1318760kJT c1318760kJT = this.d;
            if (c1318760kJT != null) {
                CommentRoot<?> commentRoot = c1032050cr2.LIZ;
                if (commentRoot != null) {
                    awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
                }
                c1318760kJT.bl1(new Pair(awemeLIZIZ, c1032050cr2.LIZIZ), "comment_aweme_and_params");
                return;
            }
            return;
        }
        C1318760kJT c1318760kJT2 = this.d;
        if (c1318760kJT2 == null) {
            return;
        }
        CommentRoot<?> commentRoot2 = c1032050cr2.LIZ;
        if (commentRoot2 != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2);
        }
        c1318760kJT2.bl1(new Pair(awemeLIZIZ, c1032050cr2.LIZIZ), "comment_reopen_aweme_and_params");
    }
}
