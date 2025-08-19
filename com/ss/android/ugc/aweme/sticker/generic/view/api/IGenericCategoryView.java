package com.ss.android.ugc.aweme.sticker.generic.view.api;

import X.C1369710lde;
import X.InterfaceC1826720xWl;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public interface IGenericCategoryView<TabView, View> {
    C1369710lde LIZ(FragmentActivity fragmentActivity, GenericEffectCategoryModel genericEffectCategoryModel, TabLayout tabLayout, Function0 function0);

    InterfaceC1826720xWl<View> LIZIZ(int i, GenericEffectDependency$Required genericEffectDependency$Required, GenericEffectDependency$Optional genericEffectDependency$Optional, RecyclerView.RecycledViewPool recycledViewPool);
}
