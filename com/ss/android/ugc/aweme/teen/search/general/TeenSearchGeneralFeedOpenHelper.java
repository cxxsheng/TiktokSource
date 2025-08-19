package com.ss.android.ugc.aweme.teen.search.general;

import X.C1304650jwi;
import X.C1305540jy9;
import X.C1305840jyd;
import X.C1307310k10;
import X.C1309880k59;
import X.C1309910k5C;
import X.C1309990k5K;
import X.C1310000k5L;
import X.C1310040k5P;
import X.C1310090k5U;
import X.C1310410k60;
import X.C1310450k64;
import X.InterfaceC1308480k2t;
import X.InterfaceC1310030k5O;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.NestedScrollingRecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenSharedVideoStateVM;
import com.ss.android.ugc.aweme.teen.search.general.autoplay.GeneralSearchAutoPlayController;
import com.ss.android.ugc.aweme.teen.search.general.autoplay.mob.GeneralSearchMobShowController;
import com.ss.android.ugc.aweme.teen.search.general.recyclerview.GeneralFeedRecyclerViewHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenSearchGeneralFeedOpenHelper {
    public static final /* synthetic */ int LJIILIIL = 0;
    public final C1310450k64 LIZ;
    public final GeneralFeedRecyclerViewHelper LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final List<String> LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;

    public final TeenSearchGeneralViewModel LIZLLL() {
        return (TeenSearchGeneralViewModel) this.LIZLLL.getValue();
    }

    public final C1304650jwi LJ() {
        return (C1304650jwi) this.LJ.getValue();
    }

    public final C1305840jyd LJFF() {
        return (C1305840jyd) this.LJFF.getValue();
    }

    public final void LIZ() {
        InterfaceC1308480k2t interfaceC1308480k2t;
        InterfaceC1308480k2t interfaceC1308480k2t2;
        C1310090k5U c1310090k5U = (C1310090k5U) this.LIZJ.getValue();
        if (c1310090k5U != null) {
            c1310090k5U.k.clear();
            c1310090k5U.l.clear();
            InterfaceC1308480k2t interfaceC1308480k2t3 = (InterfaceC1308480k2t) c1310090k5U.e.getValue();
            if (interfaceC1308480k2t3 != null) {
                interfaceC1308480k2t3.LJIIL(c1310090k5U.n);
            }
        }
        C1305840jyd c1305840jydLJFF = LJFF();
        if (c1305840jydLJFF != null && (interfaceC1308480k2t2 = c1305840jydLJFF.a) != null) {
            interfaceC1308480k2t2.LJIIJ(null);
        }
        C1305840jyd c1305840jydLJFF2 = LJFF();
        if (c1305840jydLJFF2 != null && (interfaceC1308480k2t = c1305840jydLJFF2.a) != null) {
            interfaceC1308480k2t.LJIIJJI(null);
        }
    }

    public final void LJI() {
        InterfaceC1308480k2t interfaceC1308480k2t;
        MutableLiveData<Boolean> mutableLiveData;
        TeenAmeBaseFragment teenAmeBaseFragment = this.LIZ.LIZ;
        if (teenAmeBaseFragment == null) {
            return;
        }
        teenAmeBaseFragment.getLifecycle().addObserver((C1305540jy9) this.LJIIL.getValue());
        teenAmeBaseFragment.vV(new ALambdaS912S0100000_28(this, 584));
        TeenSearchGeneralViewModel teenSearchGeneralViewModelLIZLLL = LIZLLL();
        if (teenSearchGeneralViewModelLIZLLL != null) {
            teenSearchGeneralViewModelLIZLLL.r.observeForever((Observer) this.LJIIJ.getValue());
            teenSearchGeneralViewModelLIZLLL.f13009m.observeForever((Observer) this.LJIIJJI.getValue());
        }
        C1304650jwi c1304650jwiLJ = LJ();
        if (c1304650jwiLJ != null && (mutableLiveData = c1304650jwiLJ.i) != null) {
            mutableLiveData.observeForever((Observer) this.LJII.getValue());
        }
        C1310090k5U c1310090k5U = (C1310090k5U) this.LIZJ.getValue();
        if (c1310090k5U != null && (interfaceC1308480k2t = (InterfaceC1308480k2t) c1310090k5U.e.getValue()) != null) {
            interfaceC1308480k2t.LJIIJ(c1310090k5U.n);
        }
    }

    public final C1309880k59 LIZIZ(Aweme aweme) {
        InterfaceC1308480k2t interfaceC1308480k2t;
        String str;
        TeenSharedVideoStateVM teenSharedVideoStateVM = (TeenSharedVideoStateVM) this.LJI.getValue();
        if (teenSharedVideoStateVM != null) {
            teenSharedVideoStateVM.d = aweme;
        }
        C1305840jyd c1305840jydLJFF = LJFF();
        if (c1305840jydLJFF != null && (interfaceC1308480k2t = c1305840jydLJFF.a) != null) {
            C1309880k59 c1309880k59LIZ = C1310410k60.LIZ(interfaceC1308480k2t, aweme, true, null);
            if (c1309880k59LIZ != null) {
                str = c1309880k59LIZ.LIZJ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, aweme.getAid())) {
                return c1309880k59LIZ;
            }
            if (c1309880k59LIZ != null) {
                return C1309880k59.LIZ(c1309880k59LIZ, "", 2043);
            }
        }
        return null;
    }

    public final C1309910k5C LIZJ(Aweme aweme) {
        int i;
        TeenSearchGeneralViewModel teenSearchGeneralViewModelLIZLLL = LIZLLL();
        int i2 = -1;
        if (teenSearchGeneralViewModelLIZLLL != null) {
            i = -1;
            int i3 = 0;
            for (InterfaceC1310030k5O interfaceC1310030k5O : teenSearchGeneralViewModelLIZLLL.Zk1()) {
                List<Aweme> listLIZ = C1307310k10.LIZ(interfaceC1310030k5O);
                if (listLIZ != null) {
                    if (interfaceC1310030k5O.getData().getCardType() != 2) {
                        if (listLIZ.size() == 1) {
                            if (CollectionsKt___CollectionsKt.first((List) listLIZ) == aweme) {
                                i2 = i3;
                                break;
                            }
                        } else {
                            Iterator<Aweme> it = listLIZ.iterator();
                            i = 0;
                            while (true) {
                                if (it.hasNext()) {
                                    if (it.next() == aweme) {
                                        if (i != -1) {
                                        }
                                    } else {
                                        i++;
                                    }
                                } else {
                                    i = -1;
                                    break;
                                }
                            }
                        }
                    } else if (Intrinsics.areEqual(((Aweme) CollectionsKt___CollectionsKt.first((List) listLIZ)).getAid(), aweme.getAid())) {
                        i2 = i3;
                        break;
                    }
                }
                i3++;
            }
        } else {
            i = -1;
        }
        return new C1309910k5C(i2, i, aweme);
    }

    public final boolean LJIIIZ(final C1309910k5C c1309910k5C) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        final int i = c1309910k5C.LIZIZ;
        if (i != -1) {
            final Aweme aweme = c1309910k5C.LIZ;
            final int i2 = c1309910k5C.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doToPosition scrollGeneralFeedListToPosition ");
            sb.append(c1309910k5C);
            C1310040k5P.LIZ("TeenSearchGeneralFeedOp", StringBuilderCache.release(sb));
            TeenAmeBaseFragment teenAmeBaseFragment = this.LIZ.LIZ;
            if (teenAmeBaseFragment != null && (view = teenAmeBaseFragment.getView()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jxb);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            NestedScrollingRecyclerView nestedScrollingRecyclerView = (NestedScrollingRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (nestedScrollingRecyclerView != null) {
                GeneralSearchMobShowController generalSearchMobShowControllerLIZ = C1309990k5K.LIZ(this.LIZ);
                if (generalSearchMobShowControllerLIZ != null) {
                    generalSearchMobShowControllerLIZ.a = true;
                }
                this.LIZIZ.LJ(nestedScrollingRecyclerView, i, i2, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralFeedOpenHelper$doToPosition$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View view2;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("doToPosition scrollGeneralFeedListToPosition tryPlayVideo ");
                        sb2.append(c1309910k5C);
                        C1310040k5P.LIZ("TeenSearchGeneralFeedOp", StringBuilderCache.release(sb2));
                        GeneralSearchAutoPlayController generalSearchAutoPlayControllerLIZ = C1310000k5L.LIZ(this.LIZ);
                        if (generalSearchAutoPlayControllerLIZ != null) {
                            generalSearchAutoPlayControllerLIZ.LJFF(i, i2, aweme, true);
                        }
                        GeneralSearchMobShowController generalSearchMobShowControllerLIZ2 = C1309990k5K.LIZ(this.LIZ);
                        if (generalSearchMobShowControllerLIZ2 != null) {
                            TeenAmeBaseFragment teenAmeBaseFragment2 = this.LIZ.LIZ;
                            if (teenAmeBaseFragment2 != null && (view2 = teenAmeBaseFragment2.getView()) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jxb);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                            }
                            RecyclerView rv = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            Intrinsics.checkNotNullParameter(rv, "rv");
                            ((ArrayList) generalSearchMobShowControllerLIZ2.d).clear();
                            generalSearchMobShowControllerLIZ2.a = false;
                            generalSearchMobShowControllerLIZ2.LLJJJIL(rv);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(boolean r9) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralFeedOpenHelper.LJII(boolean):void");
    }

    public TeenSearchGeneralFeedOpenHelper(C1310450k64 viewHolderContext, GeneralFeedRecyclerViewHelper generalFeedRecyclerViewHelper) {
        Intrinsics.checkNotNullParameter(viewHolderContext, "viewHolderContext");
        Intrinsics.checkNotNullParameter(generalFeedRecyclerViewHelper, "generalFeedRecyclerViewHelper");
        this.LIZ = viewHolderContext;
        this.LIZIZ = generalFeedRecyclerViewHelper;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 909));
        this.LIZLLL = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 910));
        this.LJ = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 913));
        this.LJFF = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 916));
        this.LJI = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 915));
        this.LJII = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 912));
        this.LJIIIIZZ = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 914));
        this.LJIIIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_from", "search_id", "search_attach_info", "search_keyword", "search_result_id", "search_method"});
        this.LJIIJ = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 907));
        this.LJIIJJI = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 911));
        this.LJIIL = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 908));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(android.view.View r13, com.ss.android.ugc.aweme.feed.model.Aweme r14, java.lang.Integer r15, int r16) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralFeedOpenHelper.LJIIIIZZ(android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Integer, int):void");
    }
}
