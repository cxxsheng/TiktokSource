package com.bytedance.android.window.shop.home.tab;

import X.C0NPE;
import X.C597690NPo;
import X.C605410Ni4;
import X.C606130NjE;
import X.C606180NjJ;
import X.C606720NkB;
import X.C606820NkL;
import X.C607210Nky;
import X.InterfaceC606680Nk7;
import X.InterfaceC607170Nku;
import X.InterfaceC607260Nl3;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.tab.common.CategoryRequestParamKey;
import com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam;
import com.bytedance.android.window.shop.repository.api.WindowProductTabRequestParam;
import com.bytedance.android.window.shop.repository.dto.WindowHybridTabDataListResponseDTO;
import com.bytedance.android.window.shop.repository.tab.datasource.ShopWindowVODataType;
import com.bytedance.android.window.shop.repository.tab.datasource.impl.WindowTabHybridDataSource;
import com.bytedance.android.window.shop.repository.tab.datasource.mapping.WindowDataMapper;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS0S1600000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class WindowHybridTabViewModel extends BaseWindowTabViewModel {
    public static final C605410Ni4<Function2<C0NPE, Integer, Boolean>> z = new C605410Ni4<>("window_dynamic_card_range_checker", new Function2[0]);
    public int o;
    public Long r;
    public Boolean s;

    /* renamed from: t, reason: collision with root package name */
    public String f7336t;
    public String u;
    public long x;
    public C606720NkB y;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 684));
    public long p = System.currentTimeMillis();
    public boolean q = true;
    public final CompositeDisposable v = new CompositeDisposable();
    public final Lazy w = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(462));

    public final C597690NPo el1() {
        return (C597690NPo) this.n.getValue();
    }

    @Override // com.bytedance.android.window.shop.home.BaseWindowTabViewModel, com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.v.clear();
    }

    @Override // com.bytedance.android.window.shop.home.tab.BaseTabViewModel
    public final void al1() {
        C606720NkB c606720NkB = this.y;
        WindowTabHybridDataSource windowTabHybridDataSource = c606720NkB.e;
        if (windowTabHybridDataSource != null) {
            if (windowTabHybridDataSource.LJ.LIZ) {
                windowTabHybridDataSource.LIZ(c606720NkB);
                return;
            }
            InterfaceC607170Nku interfaceC607170Nku = c606720NkB.d;
            if (interfaceC607170Nku == null) {
                return;
            }
            interfaceC607170Nku.LJJIIZ(null);
        }
    }

    public WindowHybridTabViewModel() {
        C606720NkB c606720NkB = new C606720NkB();
        List<InterfaceC607260Nl3> interceptorList = Yk1();
        Intrinsics.checkNotNullParameter(interceptorList, "interceptorList");
        c606720NkB.f.addAll(interceptorList);
        this.y = c606720NkB;
        new ConcurrentHashMap();
    }

    @Override // com.bytedance.android.window.shop.home.BaseWindowTabViewModel
    public final void dl1(String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        this.f = categoryId;
        this.y.LIZIZ(new CategoryRequestParamKey(categoryId, null), null);
    }

    public final void gl1(WindowHybridTabDataListResponseDTO dto) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        ECHybridListVO eCHybridListVOLIZIZ = WindowDataMapper.LIZIZ(dto);
        InterfaceC607170Nku interfaceC607170Nku = this.y.d;
        if (interfaceC607170Nku != null) {
            interfaceC607170Nku.LLIILZL(new C606180NjJ((List<? extends C0NPE>) CollectionsKt__CollectionsKt.emptyList(), C606820NkL.LIZJ, eCHybridListVOLIZIZ, (ECHybridListVO) null), ShopWindowVODataType.NORMAL);
        }
    }

    public final void fl1(String secAuthorId, String str, WindowHybridTabDataListResponseDTO windowHybridTabDataListResponseDTO, ECWindowParam windowParam, JSONObject jSONObject) {
        String targetSelectCategoryId;
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        C606720NkB c606720NkB = this.y;
        String strLIZ = C606130NjE.LIZ(windowParam, jSONObject);
        c606720NkB.getClass();
        c606720NkB.a = secAuthorId;
        c606720NkB.c = str;
        c606720NkB.b = strLIZ;
        WindowTabHybridDataSource windowTabHybridDataSource = c606720NkB.e;
        if (windowTabHybridDataSource != null) {
            windowTabHybridDataSource.LIZIZ.LIZIZ().setSecAuthorId(secAuthorId);
            windowTabHybridDataSource.LIZIZ.LIZIZ().setPassThroughApi(str);
            String str2 = windowTabHybridDataSource.LIZ;
            if (windowHybridTabDataListResponseDTO != null) {
                targetSelectCategoryId = windowHybridTabDataListResponseDTO.getTargetSelectCategoryId();
            } else {
                targetSelectCategoryId = null;
            }
            if (Intrinsics.areEqual(str2, targetSelectCategoryId)) {
                windowTabHybridDataSource.LIZIZ.LIZJ = windowHybridTabDataListResponseDTO;
            }
            windowTabHybridDataSource.LIZIZ.getClass();
        }
    }

    public static void il1(WindowHybridTabViewModel windowHybridTabViewModel, Long l, Boolean bool, String str, WindowLayoutType windowLayoutType, WindowNavigationParam windowNavigationParam) {
        WindowNavigationParam.Companion.getClass();
        WindowNavigationParam<String> windowNavigationParam2 = WindowNavigationParam.useLastParam;
        Intrinsics.checkNotNull(windowNavigationParam2, "null cannot be cast to non-null type com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam<T of com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam.Companion.useLast>");
        windowHybridTabViewModel.hl1(l, bool, str, windowLayoutType, windowNavigationParam, windowNavigationParam2);
    }

    public final void hl1(Long l, Boolean bool, String str, WindowLayoutType layoutType, WindowNavigationParam<String> windowNavigationParam, WindowNavigationParam<String> windowNavigationParam2) {
        String commonPassThroughParam;
        C607210Nky c607210Nky;
        WindowProductTabRequestParam windowProductTabRequestParamLIZIZ;
        String str2 = str;
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        this.r = l;
        this.s = bool;
        if (str2 == null) {
            str2 = "";
        }
        this.g = str2;
        this.y.LIZ();
        C606720NkB c606720NkB = this.y;
        InterfaceC607170Nku interfaceC607170Nku = c606720NkB.d;
        c606720NkB.d = null;
        Iterator<InterfaceC606680Nk7> it = this.f7325m.iterator();
        while (it.hasNext()) {
            it.next().onRefresh();
        }
        C606720NkB c606720NkB2 = this.y;
        String str3 = c606720NkB2.a;
        String str4 = c606720NkB2.c;
        WindowTabHybridDataSource windowTabHybridDataSource = c606720NkB2.e;
        if (windowTabHybridDataSource != null && (c607210Nky = windowTabHybridDataSource.LIZIZ) != null && (windowProductTabRequestParamLIZIZ = c607210Nky.LIZIZ()) != null) {
            commonPassThroughParam = windowProductTabRequestParamLIZIZ.getCommonPassThroughParam();
        } else {
            commonPassThroughParam = null;
        }
        C606720NkB c606720NkB3 = new C606720NkB();
        c606720NkB3.a = str3;
        c606720NkB3.c = str4;
        c606720NkB3.d = interfaceC607170Nku;
        c606720NkB3.LIZIZ(new CategoryRequestParamKey(this.f, null), new ALambdaS0S1600000_14(this, (WindowHybridTabViewModel) l, (Long) bool, (Boolean) layoutType, (WindowLayoutType) windowNavigationParam, windowNavigationParam2, (WindowNavigationParam<String>) commonPassThroughParam, (String) 2));
        List<InterfaceC607260Nl3> interceptorList = Yk1();
        Intrinsics.checkNotNullParameter(interceptorList, "interceptorList");
        c606720NkB3.f.addAll(interceptorList);
        this.y = c606720NkB3;
        al1();
    }
}
