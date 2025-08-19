package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel;

import X.AbstractC1203350hJK;
import X.C1197360h9f;
import X.C1197370h9g;
import X.C1200360hEV;
import X.C1201570hGS;
import X.C1201850hGu;
import X.C1202130hHM;
import X.C1202310hHe;
import X.C1202540hI1;
import X.C1202550hI2;
import X.C1202560hI3;
import X.C1202580hI5;
import X.C1202690hIG;
import X.C1203210hJ6;
import X.C1203760hJz;
import X.C1203930hKG;
import X.C519620KJh;
import X.C850710XIs;
import X.InterfaceC1197320h9b;
import X.InterfaceC1201560hGR;
import X.InterfaceC1202680hIF;
import X.InterfaceC1204120hKZ;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.DeepSeekStateManager;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.UserModelConfig;
import com.ss.android.ugc.aweme.search.ai.data.AiPerformanceMobTrigger;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.component.ui.event.Type;
import com.ss.android.ugc.aweme.search.component.ui.input.state.ImageUploadStatus;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.a3;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class SearchAiViewModel extends ViewModel {
    public static final /* synthetic */ int R = 0;
    public String A;
    public boolean B;
    public boolean C;
    public final MutableLiveData<Boolean> D;
    public SearchAIInputEditBar E;
    public DeepSeekStateManager F;
    public String G;
    public final Lazy H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public String f12011J;
    public String K;
    public int L;
    public String M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public final MutableLiveData<Boolean> f12012O;
    public final MutableLiveData<ImageUploadStatus> P;
    public a3 Q;
    public C1202560hI3 a;
    public Fragment b;
    public AbstractC1203350hJK c;
    public final NextLiveData d;
    public final NextLiveData e;
    public final MutableLiveData<String> f;
    public final MutableLiveData<AiPageState> g;
    public final MutableLiveData<Boolean> h;
    public final MutableLiveData<Boolean> i;
    public final MutableLiveData<Boolean> j;
    public final MutableLiveData<Boolean> k;
    public UserModelConfig l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f12013m;
    public String n;
    public final MutableLiveData<C1202310hHe> o;
    public final NextLiveData<Boolean> p;
    public final MutableLiveData<Boolean> q;
    public final NextLiveData<InputMode> r;
    public final NextLiveData<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final NextLiveData<Boolean> f12014t;
    public final NextLiveData<Boolean> u;
    public final NextLiveData<Pair<String, Boolean>> v;
    public final NextLiveData<C1197360h9f> w;
    public final MutableLiveData<C1200360hEV> x;
    public final MutableLiveData<Boolean> y;
    public String z;

    public final InterfaceC1202680hIF Yk1() {
        AbstractC1203350hJK abstractC1203350hJK = this.c;
        if (abstractC1203350hJK != null) {
            return abstractC1203350hJK.LJ();
        }
        return null;
    }

    public final SearchAiHistoryViewModel Zk1() {
        return (SearchAiHistoryViewModel) this.H.getValue();
    }

    public final boolean bl1() {
        if (C1203760hJz.LIZJ(this.a) != Integer.MIN_VALUE) {
            return true;
        }
        return false;
    }

    public final boolean al1() {
        String value = this.f.getValue();
        if (value == null || !LoaderUtil.INSTANCE.isNotNullOrEmpty(value)) {
            return false;
        }
        return true;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        InterfaceC1204120hKZ interfaceC1204120hKZLJIJI;
        super.onCleared();
        InterfaceC1202680hIF interfaceC1202680hIFYk1 = Yk1();
        if (interfaceC1202680hIFYk1 != null && (interfaceC1204120hKZLJIJI = interfaceC1202680hIFYk1.LJIJI()) != null) {
            interfaceC1204120hKZLJIJI.LJJJLL(AiPerformanceMobTrigger.onCleared);
        }
    }

    public SearchAiViewModel() {
        C1201850hGu.a.getClass();
        this.d = C1201850hGu.b;
        this.e = C1201850hGu.c;
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.h = new MutableLiveData<>(bool);
        this.i = new MutableLiveData<>(bool);
        this.j = new MutableLiveData<>(bool);
        this.k = new MutableLiveData<>();
        this.f12013m = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        this.p = new NextLiveData<>();
        this.q = new MutableLiveData<>();
        this.r = new NextLiveData<>();
        this.s = new NextLiveData<>();
        this.f12014t = new NextLiveData<>();
        this.u = new NextLiveData<>();
        this.v = new NextLiveData<>();
        this.w = new NextLiveData<>();
        this.x = new MutableLiveData<>();
        this.y = new MutableLiveData<>(bool);
        this.z = "";
        this.A = "";
        this.D = new MutableLiveData<>();
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 594));
        this.f12011J = "";
        this.K = "";
        this.M = "";
        this.N = "ai_chat";
        this.f12012O = new MutableLiveData<>();
        this.P = new MutableLiveData<>(ImageUploadStatus.NORMAL);
        C850710XIs.LIZIZ(CameraPositionSearchWaitTime.DEFAULT);
    }

    public final void el1(InputMode inputMode, boolean z) {
        Intrinsics.checkNotNullParameter(inputMode, "inputMode");
        if (Intrinsics.areEqual(this.s.getValue(), Boolean.TRUE)) {
            return;
        }
        this.r.setValue(inputMode);
        if (z) {
            C1202130hHM.LIZIZ().storeInt("input_mode", inputMode.getValue());
        }
    }

    public static void dl1(SearchAiViewModel searchAiViewModel, C1197360h9f query, C1201570hGS c1201570hGS) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(query, "query");
        a3 a3Var = searchAiViewModel.Q;
        if (a3Var != null && (strLIZ = C1203210hJ6.LIZ(a3Var)) != null) {
            String str = query.LJIILJJIL;
            if (str == null) {
                str = "";
            }
            String strReplaceFirst$default = StringsKt__StringsJVMKt.replaceFirst$default(strLIZ, "[*占位符*]", str, false, 4, (Object) null);
            query.LJIILL = query.LJIILJJIL;
            query.LJIILJJIL = strReplaceFirst$default;
            query.LIZ = "agent_create";
        }
        if (c1201570hGS != null) {
            c1201570hGS.Yk1(query, false, true);
        }
    }

    public final void cl1(C1202560hI3 pageConfig, boolean z, C1201570hGS c1201570hGS) {
        C1202550hI2 c1202550hI2;
        boolean z2;
        boolean z3;
        Type type;
        C1197370h9g c1197370h9g;
        String strLJ;
        String strLIZIZ;
        Integer numLIZJ;
        List<String> listLIZLLL;
        C1202690hIG searchVideoParams;
        Integer numLIZ;
        InterfaceC1201560hGR interfaceC1201560hGRLJIIJ;
        InterfaceC1197320h9b interfaceC1197320h9bLJIIZILJ;
        InterfaceC1201560hGR interfaceC1201560hGRLJIIJ2;
        String strLIZ;
        Intrinsics.checkNotNullParameter(pageConfig, "pageConfig");
        Integer num = 0;
        if (pageConfig.LIZIZ.LIZ()) {
            this.I = false;
            return;
        }
        this.I = true;
        C1202580hI5 c1202580hI5 = pageConfig.LIZIZ.LJFF;
        C1200360hEV c1200360hEV = null;
        if (c1202580hI5 != null && (strLIZ = c1202580hI5.LIZ()) != null && strLIZ.length() != 0 && strLIZ.length() > 0) {
            Zk1().e = strLIZ;
        }
        C519620KJh.LIZIZ();
        C1202690hIG c1202690hIG = pageConfig.LJ;
        if ((StringExtKt.isNotNullOrEmpty(c1202690hIG.LIZ) && c1202690hIG.LIZIZ != null && c1202690hIG.LIZJ) || ((c1202550hI2 = pageConfig.LIZIZ.LJIIIIZZ) != null && c1202550hI2.LJ() != null)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (pageConfig.LIZIZ.LJII != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (C1203760hJz.LIZJ(pageConfig) != Integer.MIN_VALUE) {
            if (z) {
                return;
            }
            C1203760hJz.LIZ(Yk1());
            InterfaceC1202680hIF interfaceC1202680hIFYk1 = Yk1();
            if (interfaceC1202680hIFYk1 != null && (interfaceC1201560hGRLJIIJ2 = interfaceC1202680hIFYk1.LJIIJ()) != null) {
                interfaceC1201560hGRLJIIJ2.LLLLLIL(true);
            }
            C1203760hJz.LJIIJJI(Yk1());
            C1203930hKG c1203930hKGLIZLLL = C1203760hJz.LIZLLL();
            if (c1203930hKGLIZLLL != null && !c1203930hKGLIZLLL.LJIIIIZZ) {
                C1197360h9f c1197360h9fLJ = C1203760hJz.LJ();
                if (c1197360h9fLJ == null || c1197360h9fLJ.LJIIJ == null) {
                    ThreadUtils.LIZJ(200L, new Runnable() { // from class: X.0QSV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MutableLiveData<Boolean> mutableLiveData;
                            C1202270hHa c1202270hHaLIZ = C1202260hHZ.LIZ(ActivityStack.getTopActivity());
                            if (c1202270hHaLIZ != null && (mutableLiveData = c1202270hHaLIZ.c) != null) {
                                mutableLiveData.setValue(Boolean.TRUE);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC1202680hIF interfaceC1202680hIFYk12 = Yk1();
        if (interfaceC1202680hIFYk12 != null && (interfaceC1197320h9bLJIIZILJ = interfaceC1202680hIFYk12.LJIIZILJ()) != null) {
            interfaceC1197320h9bLJIIZILJ.LL();
        }
        InterfaceC1202680hIF interfaceC1202680hIFYk13 = Yk1();
        if (interfaceC1202680hIFYk13 != null && (interfaceC1201560hGRLJIIJ = interfaceC1202680hIFYk13.LJIIJ()) != null) {
            interfaceC1201560hGRLJIIJ.LLLLLIL(false);
        }
        if (c1201570hGS != null) {
            String str = pageConfig.LIZIZ.LIZ;
            String enterMethod = pageConfig.LIZ.getEnterMethod();
            if (enterMethod == null) {
                enterMethod = pageConfig.LIZ.getEnterFrom();
            }
            C1202540hI1 c1202540hI1 = pageConfig.LIZIZ;
            String str2 = c1202540hI1.LIZJ;
            HashMap<String, Object> map = c1202540hI1.LIZLLL;
            if (z2) {
                type = Type.Video;
            } else if (z3) {
                type = Type.Image;
            } else {
                type = Type.Text;
            }
            if (z2) {
                if (!StringsKt__StringsKt.isBlank(pageConfig.LJ.LIZ)) {
                    searchVideoParams = pageConfig.LJ;
                } else {
                    C1202550hI2 c1202550hI22 = pageConfig.LIZIZ.LJIIIIZZ;
                    if (c1202550hI22 != null) {
                        strLJ = c1202550hI22.LJ();
                    } else {
                        strLJ = null;
                    }
                    Intrinsics.checkNotNull(strLJ);
                    UrlModel urlModel = new UrlModel();
                    C1202550hI2 c1202550hI23 = pageConfig.LIZIZ.LJIIIIZZ;
                    if (c1202550hI23 != null) {
                        strLIZIZ = c1202550hI23.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    urlModel.setUri(strLIZIZ);
                    C1202550hI2 c1202550hI24 = pageConfig.LIZIZ.LJIIIIZZ;
                    if (c1202550hI24 == null || (numLIZJ = c1202550hI24.LIZJ()) == null) {
                        numLIZJ = num;
                    }
                    urlModel.setWidth(numLIZJ);
                    C1202550hI2 c1202550hI25 = pageConfig.LIZIZ.LJIIIIZZ;
                    if (c1202550hI25 != null && (numLIZ = c1202550hI25.LIZ()) != null) {
                        num = numLIZ;
                    }
                    urlModel.setHeight(num);
                    C1202550hI2 c1202550hI26 = pageConfig.LIZIZ.LJIIIIZZ;
                    if (c1202550hI26 != null) {
                        listLIZLLL = c1202550hI26.LIZLLL();
                    } else {
                        listLIZLLL = null;
                    }
                    urlModel.setUrlList(listLIZLLL);
                    searchVideoParams = new C1202690hIG(strLJ, urlModel);
                }
                Intrinsics.checkNotNullParameter(searchVideoParams, "searchVideoParams");
                c1197370h9g = new C1197370h9g(searchVideoParams.LIZ, searchVideoParams.LIZIZ);
            } else {
                c1197370h9g = null;
            }
            if (z3) {
                c1200360hEV = pageConfig.LIZIZ.LJII;
            }
            C1197360h9f c1197360h9f = new C1197360h9f(str, enterMethod, type, str2, map, c1200360hEV, c1197370h9g, null, false, pageConfig.LIZJ.LJIIJ, true, pageConfig.LIZIZ.LJIIJJI, 384);
            c1197360h9f.LJIILIIL = true;
            c1197360h9f.LJIIJJI = pageConfig.LIZIZ.LIZIZ;
            c1201570hGS.Yk1(c1197360h9f, true, pageConfig.LIZJ.LJI);
        }
    }
}
