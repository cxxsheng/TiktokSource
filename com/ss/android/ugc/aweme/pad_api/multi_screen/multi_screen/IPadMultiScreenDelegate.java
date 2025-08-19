package com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen;

import X.C0XZ0;
import X.C0XZ2;
import X.C1681970tlI;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.PadMultiScreenServiceImpl;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class IPadMultiScreenDelegate implements IPadMultiScreenService {
    public static final IPadMultiScreenDelegate INSTANCE = new IPadMultiScreenDelegate();
    public final /* synthetic */ IPadMultiScreenService LIZ = PadMultiScreenServiceImpl.LJJIJIL();

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LIZIZ(FragmentActivity fragmentActivity) {
        return this.LIZ.LIZIZ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LIZJ(FragmentActivity activity, boolean z, String str, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LIZJ(activity, z, str, function0);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LIZLLL(int i, int i2) {
        return this.LIZ.LIZLLL(i, i2);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final void LJFF(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ.LJFF(enterMethod);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJI(Fragment fragment) {
        return this.LIZ.LJI(fragment);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final String LJII(Context context) {
        return this.LIZ.LJII(context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final MutableLiveData<Float> LJIIIIZZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJIIIIZZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final String LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJIIJ(Context context) {
        return this.LIZ.LJIIJ(context);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final Fragment LJIIL(FragmentActivity fragmentActivity) {
        return this.LIZ.LJIIL(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJIILIIL(FragmentActivity fragmentActivity, BasePandaFragment basePandaFragment) {
        return this.LIZ.LJIILIIL(fragmentActivity, basePandaFragment);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final void LJIILJJIL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LJIILJJIL(activity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJIILL(FragmentActivity fragmentActivity, String str) {
        return this.LIZ.LJIILL(fragmentActivity, str);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final void LJIILLIIL() {
        this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final MutableLiveData<Integer> LJIIZILJ(FragmentActivity fragmentActivity) {
        return this.LIZ.LJIIZILJ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final void LJIJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ.LJIJ(type);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final void LJIJI(FragmentActivity fragmentActivity) {
        this.LIZ.LJIJI(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJIJJ(FragmentActivity fragmentActivity) {
        return this.LIZ.LJIJJ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJIJJLI(FragmentActivity fragmentActivity, boolean z) {
        return this.LIZ.LJIJJLI(fragmentActivity, z);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final MutableLiveData<C0XZ0> LJIL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJIL(activity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJJ(FragmentActivity fragmentActivity) {
        return this.LIZ.LJJ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final LiveData<C0XZ2> LJJI(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJJI(activity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJJIFFI() {
        return this.LIZ.LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final void LJJII(FragmentTransaction ft) {
        Intrinsics.checkNotNullParameter(ft, "ft");
        this.LIZ.LJJII(ft);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final MutableLiveData<C1681970tlI> LJJIII(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJJIII(activity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJJIIJ(FragmentActivity fragmentActivity) {
        return this.LIZ.LJJIIJ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJJIIJZLJL(FragmentActivity fragmentActivity) {
        return this.LIZ.LJJIIJZLJL(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJJIIZ(FragmentActivity fragmentActivity) {
        return this.LIZ.LJJIIZ(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final String LJJIIZI(FragmentActivity fragmentActivity) {
        return this.LIZ.LJJIIZI(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJJIJ(FragmentActivity activity, String splitScreenType, int i, Function0<? extends Fragment> getContentFragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(splitScreenType, "splitScreenType");
        Intrinsics.checkNotNullParameter(getContentFragment, "getContentFragment");
        return this.LIZ.LJJIJ(activity, splitScreenType, i, getContentFragment);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJJIJIIJI(FragmentActivity fragmentActivity) {
        return this.LIZ.LJJIJIIJI(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public final boolean LJJIJIIJIL(FragmentActivity fragmentActivity, String scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        return this.LIZ.LJJIJIIJIL(fragmentActivity, scheme);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenService
    public boolean isMultiSplitScreenOpen(FragmentActivity fragmentActivity) {
        return this.LIZ.isMultiSplitScreenOpen(fragmentActivity);
    }
}
