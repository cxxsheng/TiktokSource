package com.ss.android.ugc.aweme.davinci.bottom.panel;

import X.C0BR0;
import X.C0SOV;
import X.C0SV1;
import X.C0SV2;
import X.C0SV8;
import X.C0SV9;
import X.C0SVA;
import X.C0SVQ;
import X.C726360SUl;
import X.C726400SUp;
import X.C726470SUw;
import X.C726490SUy;
import X.C726500SUz;
import X.InterfaceC2164808Tj;
import X.InterfaceC726420SUr;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.davinci.bottom.panel.TransitionTabItemFragment;
import com.ss.android.ugc.aweme.davinci.bottom.panel.TransitionViewModel;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.ugc.android.editor.base.resource.ResourceItem;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.base.theme.resource.Position;
import com.ss.ugc.android.editor.components.base.resourceview.ResourceListAdapter;
import com.ss.ugc.android.editor.components.base.resourceview.ResourceListView;
import com.ss.ugc.android.editor.core.NLEEditorContext;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class TransitionTabItemFragment extends C0SOV {
    public String e;
    public String f;
    public ResourceListView j;
    public Map<Integer, View> d = new LinkedHashMap();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 51));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 50));

    @Override // X.C0SOV, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/davinci/bottom/panel/TransitionTabItemFragment";
    }

    @Override // X.C0SOV, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TransitionTabItemFragment";
    }

    @Override // X.C0SOV
    public final int uV() {
        return R.layout.__res_0x7f0d01e8;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ResourceListView resourceListView = (ResourceListView) _$_findCachedViewById(R.id.v5q);
        if (resourceListView != null) {
            resourceListView.g = null;
            resourceListView.h = null;
            resourceListView.i = null;
        }
        super.onDestroyView();
        ((LinkedHashMap) this.d).clear();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.d).get(Integer.valueOf(R.id.v5q));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v5q)) != null) {
                this.d.put(Integer.valueOf(R.id.v5q), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        String string;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("category")) == null) {
            string = "";
        }
        this.e = string;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("category_name")) == null) {
            string2 = "";
        }
        this.f = string2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string3 = arguments3.getString("panel")) != null) {
            str = string3;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.v5q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        final ResourceListView resourceListView = (ResourceListView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(resourceListView, "<set-?>");
        this.j = resourceListView;
        Boolean bool = null;
        C726400SUp c726400SUp = new C726400SUp();
        c726400SUp.LJ = true;
        c726400SUp.LIZJ = str;
        String categoryKey = this.e;
        if (categoryKey == null) {
            Intrinsics.throwUninitializedPropertyAccessException("category");
            categoryKey = null;
        }
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        c726400SUp.LIZLLL = categoryKey;
        c726400SUp.LIZ = new LinearLayoutManager(getContext(), 0, false);
        c726400SUp.LIZIZ = new C0SVQ(8);
        c726400SUp.LJFF = false;
        C726470SUw downloadIconConfig = ThemeStore.LJIIIZ().LIZLLL;
        Intrinsics.checkNotNullParameter(downloadIconConfig, "downloadIconConfig");
        c726400SUp.LJIIIZ = downloadIconConfig;
        c726400SUp.LJI = new C0SV2(R.drawable.__res_0x7f080358, R.drawable.__res_0x7f080359, true, 48);
        c726400SUp.LJIIJ = new C0SV1(60, 60, R.drawable.__res_0x7f080352, true, ReportExperiment.MASK_REPORT);
        c726400SUp.LJIIIIZZ = new C726500SUz(52, 52, 8, 241);
        c726400SUp.LJII = new C726490SUy(R.color.__res_0x7f0602e3, R.color.white, Position.DOWN, 11, 5, 17);
        C726360SUl c726360SUl = new C726360SUl(c726400SUp);
        resourceListView.setResourceListInitListener(new C0SVA() { // from class: X.0SMi
            @Override // X.C0SVA
            public final void LIZ() {
                boolean z;
                List<ResourceItem> listLLLLIL;
                boolean z2;
                C723060SHt c723060SHt = TransitionViewModel.Companion;
                FragmentActivity fragmentActivityRequireActivity = this.LIZ.requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                c723060SHt.getClass();
                TransitionViewModel transitionViewModelLIZ = C723060SHt.LIZ(fragmentActivityRequireActivity);
                int saveIndex = transitionViewModelLIZ.getSaveIndex();
                String saveTab = transitionViewModelLIZ.getSaveTab();
                if (saveTab.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                String str2 = null;
                if (z) {
                    String str3 = this.LIZ.e;
                    if (str3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("category");
                        str3 = null;
                    }
                    if (!Intrinsics.areEqual(saveTab, str3)) {
                        return;
                    }
                }
                ResourceListAdapter resourceListAdapter = ((ResourceListView) this.LIZ._$_findCachedViewById(R.id.v5q)).getResourceListAdapter();
                if (resourceListAdapter != null && (listLLLLIL = resourceListAdapter.LLLLIL()) != null && !listLLLLIL.isEmpty() && saveIndex >= 0 && saveIndex < listLLLLIL.size()) {
                    String resourceId = listLLLLIL.get(saveIndex).getResourceId();
                    Intrinsics.checkNotNullExpressionValue(resourceId, "getResourceId(...)");
                    transitionViewModelLIZ.setCurApplyTransitionId(resourceId);
                    transitionViewModelLIZ.getOnChooseTransition().setValue(listLLLLIL.get(saveIndex).getResourceId());
                    ResourceListView resourceListView2 = (ResourceListView) this.LIZ._$_findCachedViewById(R.id.v5q);
                    String path = listLLLLIL.get(saveIndex).getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    ResourceListView.LIZLLL(resourceListView2, path);
                    RecyclerView recyclerView = ((ResourceListView) this.LIZ._$_findCachedViewById(R.id.v5q)).getRecyclerView();
                    if (recyclerView != null) {
                        recyclerView.scrollToPosition(saveIndex);
                    }
                    transitionViewModelLIZ.getDefaultDuration();
                    float millis = TimeUnit.MICROSECONDS.toMillis(transitionViewModelLIZ.getDefaultDuration()) / 1000.0f;
                    float fFloor = ((float) Math.floor(millis * r5)) / 10;
                    InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) this.LIZ.g.getValue();
                    if (interfaceC744940T3x != null) {
                        TransitionTabItemFragment transitionTabItemFragment = this.LIZ;
                        if (transitionTabItemFragment.getUserVisibleHint()) {
                            String resourceId2 = listLLLLIL.get(saveIndex).getResourceId();
                            String str4 = transitionTabItemFragment.f;
                            if (str4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("categoryName");
                            } else {
                                str2 = str4;
                            }
                            String resourceId3 = listLLLLIL.get(saveIndex).getResourceId();
                            if (resourceId3 != null && resourceId3.length() != 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            AdvancedEditMobHelperKt.LJ(true, z2, interfaceC744940T3x, resourceId2, C711600Rox.LIZ((NLEEditorContext) transitionTabItemFragment.h.getValue()), str2, Float.valueOf(fFloor));
                        }
                    }
                }
            }
        });
        resourceListView.e = c726360SUl;
        resourceListView.j = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(resourceListView.getContext()), R.layout.__res_0x7f0d0f5a, resourceListView, true);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(resourceListView, R.id.v5s);
        resourceListView.b = recyclerView;
        if (recyclerView != null) {
            RecyclerView.LayoutManager linearLayoutManager = c726360SUl.LIZ;
            if (linearLayoutManager == null) {
                linearLayoutManager = new LinearLayoutManager(recyclerView.getContext(), 0, false);
            }
            recyclerView.setLayoutManager(linearLayoutManager);
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
            RecyclerView.ItemDecoration c0svq = c726360SUl.LIZIZ;
            if (c0svq == null) {
                c0svq = new C0SVQ(10);
            }
            recyclerView.addItemDecoration(c0svq);
            C726360SUl c726360SUl2 = resourceListView.e;
            Intrinsics.checkNotNull(c726360SUl2);
            InterfaceC726420SUr interfaceC726420SUr = resourceListView.c;
            if (interfaceC726420SUr != null) {
                interfaceC726420SUr.LJII();
                bool = Boolean.FALSE;
            }
            ResourceListAdapter resourceListAdapter = new ResourceListAdapter(c726360SUl2, bool);
            resourceListView.f = resourceListAdapter;
            recyclerView.setAdapter(resourceListAdapter);
            C0BR0 c0br0 = resourceListView.d;
            RecyclerView recyclerView2 = c0br0.a;
            if (recyclerView2 != null) {
                recyclerView2.removeOnScrollListener(c0br0);
            }
            c0br0.a = recyclerView;
            recyclerView.addOnScrollListener(c0br0);
            RecyclerView recyclerView3 = c0br0.a;
            if (recyclerView3 != null) {
                TimonTransmit.android_view_View_removeCallbacks(recyclerView3, c0br0.c);
            }
            RecyclerView recyclerView4 = c0br0.a;
            if (recyclerView4 != null) {
                TimonTransmit.android_view_View_post(recyclerView4, c0br0.c);
            }
            resourceListView.d.b = resourceListView.l;
            resourceListView.LIZIZ();
            ResourceListAdapter resourceListAdapter2 = resourceListView.f;
            if (resourceListAdapter2 != null) {
                resourceListAdapter2.c = new InterfaceC2164808Tj() { // from class: X.0SUs
                    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
                    @Override // X.InterfaceC2164808Tj
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(X.C0SV0 r11, int r12) {
                        /*
                            r10 = this;
                            r7 = r11
                            if (r7 == 0) goto L35
                            com.ss.ugc.android.editor.components.base.resourceview.ResourceListView r4 = r1
                            X.0SUl r0 = r4.e
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                            r0.getClass()
                            com.ss.ugc.android.editor.base.resource.ResourceItem r0 = r7.LIZ
                            java.lang.String r0 = r0.getResourceId()
                            r4.j = r0
                            X.0SUr r3 = r4.c
                            r1 = 1
                            java.lang.String r2 = "getResourceId(...)"
                            r8 = r12
                            if (r3 == 0) goto L36
                            com.ss.ugc.android.editor.base.resource.ResourceItem r0 = r7.LIZ
                            java.lang.String r0 = r0.getResourceId()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
                            boolean r0 = r3.LIZLLL(r0)
                            if (r0 != r1) goto L36
                        L2c:
                            X.0SV9 r1 = r4.h
                            if (r1 == 0) goto L35
                            com.ss.ugc.android.editor.base.resource.ResourceItem r0 = r7.LIZ
                            r1.LIZ(r0, r8)
                        L35:
                            return
                        L36:
                            com.ss.ugc.android.editor.base.resource.ResourceItem r0 = r7.LIZ
                            java.lang.String r0 = r0.getResourceId()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
                            int r0 = r0.length()
                            if (r0 == 0) goto L2c
                            long r5 = java.lang.System.currentTimeMillis()
                            X.0SUr r1 = r4.c
                            if (r1 == 0) goto L35
                            com.ss.ugc.android.editor.base.resource.ResourceItem r0 = r7.LIZ
                            java.lang.String r0 = r0.getResourceId()
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
                            X.0SUo r3 = new X.0SUo
                            r9 = r7
                            r3.<init>(r4, r5, r7, r8, r9)
                            r1.LJFF(r3, r0)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C726430SUs.LIZ(X.0SV0, int):void");
                    }
                };
            }
        }
        resourceListView.setOnItemClickListener(new C0SV9() { // from class: X.0SMh
            @Override // X.C0SV9
            public final void LIZ(ResourceItem resourceItem, int i) {
                if (resourceItem != null) {
                    TransitionTabItemFragment transitionTabItemFragment = this.LIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    transitionTabItemFragment.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("applyTransition----");
                    sb.append(resourceItem.getPath());
                    sb.append("   ");
                    sb.append(resourceItem);
                    C721270SAw.LIZIZ("fetch res", StringBuilderCache.release(sb));
                    C723060SHt c723060SHt = TransitionViewModel.Companion;
                    FragmentActivity fragmentActivityRequireActivity = transitionTabItemFragment.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    c723060SHt.getClass();
                    TransitionViewModel transitionViewModelLIZ = C723060SHt.LIZ(fragmentActivityRequireActivity);
                    String str2 = null;
                    AVServiceImpl.LIZ().setLastStickerId(null, resourceItem.getResourceId(), -1);
                    String str3 = transitionTabItemFragment.e;
                    if (str3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("category");
                    } else {
                        str2 = str3;
                    }
                    String path = resourceItem.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    long defaultDuration = transitionViewModelLIZ.getDefaultDuration();
                    boolean z = resourceItem.overlap;
                    String resourceId = resourceItem.getResourceId();
                    Intrinsics.checkNotNullExpressionValue(resourceId, "getResourceId(...)");
                    String name = resourceItem.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    String str4 = null;
                    transitionViewModelLIZ.setTransition(str2, i, path, defaultDuration, z, resourceId, name);
                    MutableLiveData<Integer> seekBarPositionChangeEvent = transitionViewModelLIZ.getSeekBarPositionChangeEvent();
                    float defaultDuration2 = ((transitionViewModelLIZ.getDefaultDuration() - transitionViewModelLIZ.getMinDuration()) * 1.0f) / (transitionViewModelLIZ.getMaxDuration() - transitionViewModelLIZ.getMinDuration());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Transition p1----");
                    sb2.append(defaultDuration2);
                    sb2.append(' ');
                    C721270SAw.LIZ(StringBuilderCache.release(sb2));
                    seekBarPositionChangeEvent.setValue(Integer.valueOf((int) (defaultDuration2 * 100)));
                    AdvancedEditMobHelperKt.LJIJ(System.currentTimeMillis() - jCurrentTimeMillis);
                    ResourceListView resourceListView2 = (ResourceListView) transitionTabItemFragment._$_findCachedViewById(R.id.v5q);
                    String path2 = resourceItem.getPath();
                    Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                    ResourceListView.LIZLLL(resourceListView2, path2);
                    FragmentActivity fragmentActivityRequireActivity2 = transitionTabItemFragment.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                    TransitionViewModel transitionViewModelLIZ2 = C723060SHt.LIZ(fragmentActivityRequireActivity2);
                    transitionViewModelLIZ2.getSeekBarVisibilityChangeEvent().setValue(Boolean.TRUE);
                    String resourceId2 = resourceItem.getResourceId();
                    Intrinsics.checkNotNullExpressionValue(resourceId2, "getResourceId(...)");
                    transitionViewModelLIZ2.setCurApplyTransitionId(resourceId2);
                    transitionViewModelLIZ2.getOnChooseTransition().setValue(resourceItem.getResourceId());
                    transitionViewModelLIZ2.getDefaultDuration();
                    float millis = TimeUnit.MICROSECONDS.toMillis(transitionViewModelLIZ2.getDefaultDuration()) / 1000.0f;
                    float fFloor = ((float) Math.floor(millis * r4)) / 10;
                    InterfaceC744940T3x interfaceC744940T3x = (InterfaceC744940T3x) transitionTabItemFragment.g.getValue();
                    if (interfaceC744940T3x != null) {
                        String resourceId3 = resourceItem.getResourceId();
                        String str5 = transitionTabItemFragment.f;
                        if (str5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("categoryName");
                        } else {
                            str4 = str5;
                        }
                        AdvancedEditMobHelperKt.LJ(false, false, interfaceC744940T3x, resourceId3, C711600Rox.LIZ((NLEEditorContext) transitionTabItemFragment.h.getValue()), str4, Float.valueOf(fFloor));
                    }
                }
            }
        });
        resourceListView.setResourceListMobListener(new C0SV8() { // from class: X.0Rzg
            @Override // X.C0SV8
            public final void LIZIZ(boolean z, long j, Exception exc, Integer num) {
                String message;
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tab_name = ");
                String str2 = this.LIZ.f;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("categoryName");
                    str2 = null;
                }
                sb2.append(str2);
                sb2.append(';');
                sb.append(StringBuilderCache.release(sb2));
                if (exc == null || (message = exc.getMessage()) == null) {
                    message = "";
                }
                sb.append(message);
                String string4 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                AdvancedEditMobHelperKt.LJJIJLIJ(j, string4, num, z);
            }

            @Override // X.C0SV8
            public final void LIZ(boolean z, long j, String resourceId, Exception exc, Integer num) {
                String message;
                Intrinsics.checkNotNullParameter(resourceId, "resourceId");
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tab_name = ");
                String str2 = this.LIZ.f;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("categoryName");
                    str2 = null;
                }
                sb2.append(str2);
                sb2.append(';');
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("transfer_effect_id = ");
                sb3.append(resourceId);
                sb3.append(';');
                sb.append(StringBuilderCache.release(sb3));
                if (exc == null || (message = exc.getMessage()) == null) {
                    message = "";
                }
                sb.append(message);
                String string4 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                AdvancedEditMobHelperKt.LJJIJL(j, string4, num, z);
            }
        });
    }
}
