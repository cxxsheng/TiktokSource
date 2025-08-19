package com.ss.android.ugc.aweme.lvideo.theater.api.service;

import X.C09JB;
import X.C09JE;
import X.C10CB;
import X.C10CC;
import X.C10CD;
import X.C10D6;
import X.C1101720efP;
import X.InterfaceC2392009It;
import X.InterfaceC853900XUz;
import X.InterfaceC880270YYk;
import X.InterfaceC942030aVq;
import X.InterfaceC943460aY9;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.lynx.tasm.behavior.Behavior;
import com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.RecommendVideoScene;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LVTServiceDefaultImpl implements ILVTService {
    public final C1101720efP LIZIZ = new C1101720efP();

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final InterfaceC2392009It LIZ(Fragment fragment, RecommendVideoScene scene, Function1<? super String, Unit> onFocused) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(onFocused, "onFocused");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final void LIZJ(Context context, C10D6 params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Object LIZLLL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final String LJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final C10CB LJFF(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Class<?> LJI() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final C09JB LJII(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final void LJIIIIZZ(InterfaceC943460aY9 interfaceC943460aY9, InterfaceC942030aVq interfaceC942030aVq) {
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final InterfaceC943460aY9 LJIIJJI(Object playerData, FrameLayout viewContainer) {
        Intrinsics.checkNotNullParameter(playerData, "playerData");
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Fragment LJIIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final InterfaceC853900XUz LJIILIIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final C10CD LJIILJJIL(C10CD oldData, boolean z) {
        Intrinsics.checkNotNullParameter(oldData, "oldData");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final boolean LJIILLIIL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final C10CC LJIJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final boolean LJIJJ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final void LJIJJLI(FragmentActivity activity, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final C09JE LJIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final List<Behavior> LIZIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Lazy LJIILL(LandscapeFeedActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new Lazy<InterfaceC880270YYk>() { // from class: X.10DB
            @Override // kotlin.Lazy
            public final boolean isInitialized() {
                return true;
            }

            @Override // kotlin.Lazy
            public final InterfaceC880270YYk getValue() {
                return this.a.LIZIZ;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Lazy<InterfaceC880270YYk> LJIIZILJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return new Lazy<InterfaceC880270YYk>() { // from class: X.10DA
            @Override // kotlin.Lazy
            public final boolean isInitialized() {
                return true;
            }

            @Override // kotlin.Lazy
            public final InterfaceC880270YYk getValue() {
                return this.a.LIZIZ;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Fragment LJIJI(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return new Fragment();
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Fragment LJIIJ(Fragment outerFragment, String title) {
        Intrinsics.checkNotNullParameter(outerFragment, "outerFragment");
        Intrinsics.checkNotNullParameter(title, "title");
        return new Fragment();
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Fragment LJIIIZ(String str, String str2, String fromPage) {
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        return new Fragment();
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.service.ILVTService
    public final Fragment LJJ(String filterPageId, String fromPage, String module) {
        Intrinsics.checkNotNullParameter(filterPageId, "filterPageId");
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        Intrinsics.checkNotNullParameter(module, "module");
        return new Fragment();
    }
}
