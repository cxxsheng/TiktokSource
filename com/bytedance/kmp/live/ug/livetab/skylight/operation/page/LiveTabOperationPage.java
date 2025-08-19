package com.bytedance.kmp.live.ug.livetab.skylight.operation.page;

import X.C0F32;
import X.C0F5S;
import X.C0F6J;
import X.C0F6R;
import X.C0F6S;
import X.C0FYF;
import X.C1IOV;
import X.C384740Ew1;
import X.C384770Ew4;
import X.C385390Ex4;
import X.C385400Ex5;
import X.C385420Ex7;
import X.C385460ExB;
import X.C385950Exy;
import X.C387800F2h;
import X.C388750F5y;
import X.C389040F7b;
import X.C389100F7h;
import X.C389280F7z;
import X.C389440F8p;
import X.C851710XMo;
import android.view.View;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.bytedance.kmp.krouter.KRoutePage;
import com.bytedance.kmp.krouter.config.PageTransitionType;
import com.bytedance.kmp.live.bean.feed.FeedItem;
import com.bytedance.kmp.live.commonui.feed.FlexListDataCenter;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.page.context.OperationPageContext;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.OperationpageKt;
import douyinkmp.douyin_business.business_modules.live.live_community.generated.resources.CommonMainDrawable0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS198S0101000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes54.dex */
public final class LiveTabOperationPage extends KRoutePage {
    public C385390Ex4 LIZJ;
    public boolean LIZLLL;
    public final OperationPageContext LIZIZ = new OperationPageContext();
    public final Function1<List<FeedItem>, Unit> LJ = new ALambdaS892S0100000_8(this, 111);

    @Override // X.C0FA2
    public final void LIZLLL() {
        C385460ExB<C385420Ex7, FeedItem> c385460ExB;
        FlexListDataCenter<C385420Ex7, FeedItem> flexListDataCenter;
        C385390Ex4 c385390Ex4 = this.LIZJ;
        if (c385390Ex4 != null && (c385460ExB = c385390Ex4.d) != null && (flexListDataCenter = c385460ExB.LJ) != null) {
            flexListDataCenter.LIZIZ();
        }
    }

    @Override // com.bytedance.kmp.krouter.KRoutePage
    public final C0F32 LJIIIZ() {
        C0F32 c0f32 = new C0F32();
        c0f32.LIZ = new C389100F7h(PageTransitionType.SideSlide, 300);
        return c0f32;
    }

    @Override // X.C0FA2
    public final void LJI() {
        String str;
        String str2;
        C384740Ew1 c384740Ew1 = new C384740Ew1();
        C385400Ex5 c385400Ex5 = this.LIZIZ.LIZJ;
        String str3 = "";
        if (c385400Ex5 == null || (str = c385400Ex5.LIZIZ) == null) {
            str = "";
        }
        c384740Ew1.LIZ = str;
        C385400Ex5 c385400Ex52 = this.LIZIZ.LIZJ;
        if (c385400Ex52 != null && (str2 = c385400Ex52.LIZJ) != null) {
            str3 = str2;
        }
        c384740Ew1.LIZIZ = str3;
        C384770Ew4.LIZ.LIZ("livesdk_content_operation_page_show", c384740Ew1);
    }

    @Override // X.C0FA2
    public final void LJFF() {
        new C0FYF();
        C385400Ex5 c385400Ex5 = new C385400Ex5(C0FYF.LIZ("insert_room_id"), C0FYF.LIZ("enter_from_merge"), C0FYF.LIZ("enter_method"), C0FYF.LIZ("page_title"), C0FYF.LIZ("page_background"), C0FYF.LIZ("bottom_right_desc_style"), C0FYF.LIZ("tablive_drawer_guide_entrance_type"), C0FYF.LIZ("tablive_entrance_room_id"), C0FYF.LIZ("tablive_entrance_anchor_id"));
        OperationPageContext operationPageContext = this.LIZIZ;
        operationPageContext.getClass();
        operationPageContext.LIZJ = c385400Ex5;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new LiveTabOperationPage$onPreContentView$1$1$1(c385400Ex5, null), 3, null);
    }

    @Override // X.C0FA2
    public final void LIZ(C0F5S c0f5s, int i) {
        int i2;
        CreationExtras extras;
        String str;
        C388750F5y value;
        String str2;
        int i3;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-473676521);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(this)) {
                i3 = 4;
            } else {
                i3 = 2;
            }
            i2 = i3 | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            KClass modelClass = Reflection.getOrCreateKotlinClass(C385390Ex4.class);
            ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: X.0F5z
                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(KClass<T> modelClass2, CreationExtras extras2) {
                    Intrinsics.checkNotNullParameter(modelClass2, "modelClass");
                    Intrinsics.checkNotNullParameter(extras2, "extras");
                    return new C385390Ex4(this.a.LIZIZ);
                }
            };
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            composerImplLJIJJLI.LJIILJJIL(1673618944);
            C385950Exy c385950Exy = LocalViewModelStoreOwner.LIZ;
            composerImplLJIJJLI.LJIILJJIL(-584162872);
            ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) composerImplLJIJJLI.LJIILLIIL(LocalViewModelStoreOwner.LIZ);
            if (viewModelStoreOwner == null) {
                composerImplLJIJJLI.LJIILJJIL(1382572291);
                viewModelStoreOwner = ViewTreeViewModelStoreOwner.get((View) composerImplLJIJJLI.LJIILLIIL(AndroidCompositionLocals_androidKt.LJFF));
                composerImplLJIJJLI.LJJJJ(false);
            }
            composerImplLJIJJLI.LJJJJ(false);
            if (viewModelStoreOwner != null) {
                if (viewModelStoreOwner instanceof HasDefaultViewModelProviderFactory) {
                    extras = ((HasDefaultViewModelProviderFactory) viewModelStoreOwner).getDefaultViewModelCreationExtras();
                } else {
                    extras = C389440F8p.LIZIZ;
                }
                Intrinsics.checkNotNullParameter(extras, "extras");
                C851710XMo c851710XMo = ViewModelProvider.Companion;
                ViewModelStore viewModelStore = viewModelStoreOwner.getViewModelStore();
                c851710XMo.getClass();
                ViewModel viewModel = C851710XMo.LIZ(viewModelStore, factory, extras).get((KClass<ViewModel>) modelClass);
                composerImplLJIJJLI.LJJJJ(false);
                this.LIZJ = (C385390Ex4) viewModel;
                C385390Ex4 c385390Ex4 = this.LIZJ;
                if (c385390Ex4 != null) {
                    C0F6R c0f6r = c385390Ex4.b;
                    C389040F7b c389040F7b = new C389040F7b();
                    C385400Ex5 c385400Ex5 = this.LIZIZ.LIZJ;
                    String str3 = "";
                    if (c385400Ex5 == null || (str = c385400Ex5.LJ) == null) {
                        str = "";
                    }
                    c389040F7b.LIZ = str;
                    c0f6r.getClass();
                    MutableStateFlow<C0F6J> mutableStateFlow = c0f6r.LIZ;
                    while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), C0F6J.LIZ(c0f6r.LIZ.getValue(), c389040F7b.LIZ, null, 2))) {
                    }
                    Intrinsics.checkNotNullParameter(C387800F2h.LIZ, "<this>");
                    C389280F7z backRes = (C389280F7z) CommonMainDrawable0.LLLLLLIL.getValue();
                    C385400Ex5 c385400Ex52 = this.LIZIZ.LIZJ;
                    if (c385400Ex52 != null && (str2 = c385400Ex52.LIZLLL) != null) {
                        str3 = str2;
                    }
                    C0F6S c0f6s = c385390Ex4.c;
                    c0f6s.getClass();
                    Intrinsics.checkNotNullParameter(backRes, "backRes");
                    MutableStateFlow<C388750F5y> mutableStateFlow2 = c0f6s.LIZ;
                    do {
                        value = mutableStateFlow2.getValue();
                        c0f6s.LIZ.getValue().getClass();
                    } while (!mutableStateFlow2.compareAndSet(value, new C388750F5y(backRes, str3)));
                    FlexListDataCenter<C385420Ex7, FeedItem> flexListDataCenter = c385390Ex4.d.LJ;
                    Function1<List<FeedItem>, Unit> listener = this.LJ;
                    flexListDataCenter.getClass();
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    flexListDataCenter.LIZJ.add(listener);
                    OperationpageKt.LIZIZ(c385390Ex4, composerImplLJIJJLI, 0);
                }
            } else {
                "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString();
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(this, i, 26);
        }
    }
}
