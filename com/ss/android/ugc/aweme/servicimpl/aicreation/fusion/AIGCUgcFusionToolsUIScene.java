package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import X.C0GQU;
import X.C0GT7;
import X.C0GX6;
import X.C0GXL;
import X.C0GXM;
import X.C0GXR;
import X.C0GXU;
import X.C0GXV;
import X.C0GXX;
import X.C0GXY;
import X.C0O5S;
import X.C0XAL;
import X.C1223780hqH;
import X.C1358330lLI;
import X.C1898770zOy;
import X.C419470GQc;
import X.C419480GQd;
import X.C419500GQf;
import X.C419520GQh;
import X.C419560GQl;
import X.C419680GQx;
import X.C421270GXa;
import X.C676260QXt;
import X.C677850Qbc;
import X.C706770RhA;
import X.InterfaceC1223800hqJ;
import X.InterfaceC1372650liO;
import X.InterfaceC419650GQu;
import X.InterfaceC419670GQw;
import X.InterfaceC421310GXe;
import X.InterfaceC568000M9j;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS46S0100000_9;
import Y.AUListenerS195S0100000_9;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.content.ContextCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.BlurOptions;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.homepage.FetchTaskStatus;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationRemoteImageHelper;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.property.AICreationLoraUgcCustomKeywordsConfig;
import com.ss.android.ugc.aweme.servicimpl.aicreation.adapter.AIGCUgcFusionToolsQuickSelectorVerticalRVAdapter;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$onKeyboardHeightChanged$1$1;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$onKeyboardHeightChanged$1$2;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$onKeyboardHeightChanged$1$4;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.RecommendKeywordUIManager;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.span.AIFusionKeywordSpan;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.span.FusionDirtySpanWatcher;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPageCreateObjectAlbumData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.view.AICreationBottomPanel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.KeyboardMonitor;
import com.ss.android.ugc.tools.view.anim.Dimension;
import com.ss.android.ugc.tools.view.anim.Padding;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsUIScene extends UIScene<C419500GQf, C419470GQc> {
    public View A;
    public View B;
    public TextView C;
    public final Lazy C1;
    public View D;
    public View E;
    public Integer F;
    public Integer G;
    public Integer H;
    public final C0GT7 H0;
    public final Lazy H1;
    public Integer I;

    /* renamed from: J, reason: collision with root package name */
    public C0GXL f12238J;
    public C0GXV K;
    public C0GXV L;
    public boolean L0;
    public final Lazy L1;
    public final C0GXX M;
    public final RecommendKeywordUIManager N;

    /* renamed from: O, reason: collision with root package name */
    public final Function1<C419680GQx, Unit> f12239O;
    public final Lazy P;
    public final Lazy P0;
    public final Lazy P1;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public AICreationBottomPanel T1;
    public final Lazy U;
    public final Lazy V;
    public long V0;
    public final C0GXU V1;
    public final Lazy W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f12240X;

    /* renamed from: Y, reason: collision with root package name */
    public final C1223780hqH f12241Y;
    public final List<Integer> Z;
    public final C0GQU a;
    public View b;
    public int b1;
    public ValueAnimator b2;
    public View c;
    public View d;
    public ImageView e;
    public TextView f;
    public View g;
    public boolean g1;
    public SmartImageView h;
    public View i;
    public DuxTextView j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f12242m;
    public RecyclerView n;
    public View o;
    public View p;
    public boolean p1;
    public View q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public AppCompatEditText f12243t;
    public AppCompatEditText u;
    public KeyboardMonitor u1;
    public View v;
    public C0GXM v1;
    public SmartImageView w;
    public TextView x;
    public InputMethodManager x1;
    public View y;
    public final Lazy y1;
    public SmartImageView z;

    @Override // com.bytedance.scene.Scene
    public final void onStop() {
        super.onStop();
        ((ArrayList) this.Z).clear();
    }

    public final boolean LLLIILIL() {
        if (getUiStates().getState().LJII.getFirst() == FetchTaskStatus.SUCCESS) {
            return true;
        }
        return false;
    }

    public final boolean LLJJL() {
        if (getUiStates().getState().LJIIIIZZ) {
            if ((!getUiStates().getState().LJI.isEmpty()) || (!getUiStates().getState().LJII.getSecond().isEmpty())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LLLII() {
        ConcurrentHashMap<AICreationRemoteImageHelper.AICreationRemoteImageInfo, String> concurrentHashMap = AICreationRemoteImageHelper.LIZ;
        LightenImageRequestBuilder lightenImageRequestBuilderLIZ = AICreationRemoteImageHelper.LIZ(AICreationRemoteImageHelper.AICreationRemoteImageInfo.FUSION_TOOLS_EDITOR_HELPER_GENERATE_ANIM);
        lightenImageRequestBuilderLIZ.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLIZ.autoPlayAnimations(true);
        SmartImageView smartImageView = this.w;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsEditorHelperIv");
            smartImageView = null;
        }
        lightenImageRequestBuilderLIZ.into(smartImageView);
        lightenImageRequestBuilderLIZ.display();
    }

    public final void LLJJJIL() {
        float f;
        boolean z = false;
        if (!getUiStates().getState().LJFF.isRunning() && getUiStates().getState().LIZ != null && (getUiStates().getState().LIZIZ.LIZIZ.length() > 0 || getUiStates().getState().LIZJ != null)) {
            z = true;
        }
        View view = this.E;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsGenerateBtn");
            view = null;
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.4f;
        }
        view.setAlpha(f);
    }

    public final void LLJZIJLIL() {
        int i = C419520GQh.LIZ[getUiStates().getState().LJ.ordinal()];
        int i2 = 8;
        View view = null;
        if (i != 1 && i != 2) {
            if (i == 3) {
                ImageView imageView = this.e;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectHintImageView");
                    imageView = null;
                }
                imageView.setImageResource(R.drawable.__res_0x7f0803d9);
                TextView textView = this.f;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectHintTextView");
                    textView = null;
                }
                textView.setText(requireActivity().getString(R.string.__res_0x7f1104d7));
                View view2 = this.k;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectDeleteBtn");
                } else {
                    view = view2;
                }
                view.setVisibility(8);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        ImageView imageView2 = this.e;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectHintImageView");
            imageView2 = null;
        }
        imageView2.setImageResource(R.drawable.__res_0x7f0803d8);
        TextView textView2 = this.f;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectHintTextView");
            textView2 = null;
        }
        textView2.setText(requireActivity().getString(R.string.__res_0x7f1104d6));
        View view3 = this.k;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectDeleteBtn");
        } else {
            view = view3;
        }
        if (getUiStates().getState().LIZ != null) {
            i2 = 0;
        }
        view.setVisibility(i2);
    }

    public final void LLL() {
        boolean z;
        if (getUiStates().getState().LIZIZ.LIZIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        AppCompatEditText appCompatEditText = null;
        if (z) {
            AppCompatEditText appCompatEditText2 = this.u;
            if (appCompatEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
            } else {
                appCompatEditText = appCompatEditText2;
            }
            appCompatEditText.setHint(ContextCompat.getString(requireActivity(), R.string.__res_0x7f1104cf));
            return;
        }
        InterfaceC419650GQu interfaceC419650GQu = getUiStates().getState().LIZ;
        if (interfaceC419650GQu instanceof AIGCUgcFusionToolsPageCreateObjectAlbumData) {
            AIGCUgcFusionToolsPageCreateObjectAlbumData aIGCUgcFusionToolsPageCreateObjectAlbumData = (AIGCUgcFusionToolsPageCreateObjectAlbumData) interfaceC419650GQu;
            Integer faceCount = aIGCUgcFusionToolsPageCreateObjectAlbumData.getFaceCount();
            if (faceCount != null && faceCount.intValue() > 0) {
                AppCompatEditText appCompatEditText3 = this.u;
                if (appCompatEditText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
                } else {
                    appCompatEditText = appCompatEditText3;
                }
                appCompatEditText.setHint(ContextCompat.getString(requireActivity(), R.string.__res_0x7f1104ce));
                return;
            }
            Integer petCount = aIGCUgcFusionToolsPageCreateObjectAlbumData.getPetCount();
            if (petCount != null && petCount.intValue() > 0) {
                AppCompatEditText appCompatEditText4 = this.u;
                if (appCompatEditText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
                } else {
                    appCompatEditText = appCompatEditText4;
                }
                appCompatEditText.setHint(ContextCompat.getString(requireActivity(), R.string.__res_0x7f1104cd));
                return;
            }
            AppCompatEditText appCompatEditText5 = this.u;
            if (appCompatEditText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
            } else {
                appCompatEditText = appCompatEditText5;
            }
            appCompatEditText.setHint(ContextCompat.getString(requireActivity(), R.string.__res_0x7f1104cc));
            return;
        }
        if (interfaceC419650GQu instanceof C419480GQd) {
            AppCompatEditText appCompatEditText6 = this.u;
            if (appCompatEditText6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
            } else {
                appCompatEditText = appCompatEditText6;
            }
            appCompatEditText.setHint(ContextCompat.getString(requireActivity(), R.string.__res_0x7f1104d1));
            return;
        }
        AppCompatEditText appCompatEditText7 = this.u;
        if (appCompatEditText7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
        } else {
            appCompatEditText = appCompatEditText7;
        }
        appCompatEditText.setHint(ContextCompat.getString(requireActivity(), R.string.__res_0x7f1104cf));
    }

    public final void LLLFF() {
        View view = this.f12242m;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelector");
            view = null;
        }
        if (view.getVisibility() == 8 && getUiStates().getState().LJIIIIZZ) {
            SceneExtensionsKt.LIZLLL(this, new Runnable() { // from class: X.0GT6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene = this.a;
                    C0GQU c0gqu = aIGCUgcFusionToolsUIScene.a;
                    AIGCMobUtils.LJJJJJ(aIGCUgcFusionToolsUIScene.getUiStates().getState().LJI.size(), this.a.getUiStates().getState().LJII.getSecond().size(), c0gqu.LIZIZ, c0gqu.LIZJ);
                }
            }, 2000L);
        }
        if (!LLJJL()) {
            View view2 = this.f12242m;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelector");
                view2 = null;
            }
            view2.setVisibility(8);
            return;
        }
        View view3 = this.f12242m;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelector");
            view3 = null;
        }
        view3.setVisibility(0);
        ArrayList arrayList = new ArrayList();
        List<AiPortraitModelStruct> list = getUiStates().getState().LJI;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C419480GQd((AiPortraitModelStruct) it.next()));
        }
        arrayList.addAll(arrayList2);
        List<InterfaceC568000M9j> second = getUiStates().getState().LJII.getSecond();
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(second, 10));
        Iterator<T> it2 = second.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new C419560GQl((InterfaceC568000M9j) it2.next()));
        }
        arrayList.addAll(arrayList3);
        if (!LLLIILIL() && this.L0) {
            RecyclerView recyclerView = this.n;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelectorList");
                recyclerView = null;
            }
            recyclerView.removeOnScrollListener((RecyclerView.OnScrollListener) this.P0.getValue());
            this.L0 = false;
        }
        RecyclerView recyclerView2 = this.n;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelectorList");
            recyclerView2 = null;
        }
        ViewGroup.LayoutParams layoutParams = recyclerView2.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            C0GXL c0gxl = this.f12238J;
            if (c0gxl == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageViewPropertyHolder");
                c0gxl = null;
            }
            int size = getUiStates().getState().LJI.size();
            int size2 = getUiStates().getState().LJII.getSecond().size();
            boolean zLLLIILIL = LLLIILIL();
            float dimension = c0gxl.LIZ.getResources().getDimension(R.dimen.__res_0x7f0700f6);
            float fApplyDimension = TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            float f = size * dimension;
            float fApplyDimension2 = 0.0f;
            if (size2 > 0) {
                float fApplyDimension3 = TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) + fApplyDimension + (size2 * (dimension + fApplyDimension));
                if (zLLLIILIL) {
                    fApplyDimension2 = fApplyDimension + TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                }
                fApplyDimension2 += fApplyDimension3;
            }
            float dimension2 = c0gxl.LIZ.getResources().getDimension(R.dimen.__res_0x7f0700f7);
            float dimension3 = c0gxl.LIZ.getResources().getDimension(R.dimen.__res_0x7f0700f5);
            float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(f + fApplyDimension2, (c0gxl.LJIIJ.LIZ.LIZ.LIZIZ - dimension2) - dimension3);
            C421270GXa c421270GXa = new C421270GXa(new C0GXY(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), dimension2 + fCoerceAtMost + dimension3), new C0GXY(c0gxl.LIZ.getResources().getDimension(R.dimen.__res_0x7f0700f6), fCoerceAtMost));
            c0gxl.LJIILL = c421270GXa;
            marginLayoutParams.height = (int) c421270GXa.LIZIZ.LIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, marginLayoutParams);
            if (LLLIILIL() && !this.L0) {
                RecyclerView recyclerView3 = this.n;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelectorList");
                    recyclerView3 = null;
                }
                recyclerView3.addOnScrollListener((RecyclerView.OnScrollListener) this.P0.getValue());
                this.L0 = true;
            }
            AIGCUgcFusionToolsQuickSelectorVerticalRVAdapter aIGCUgcFusionToolsQuickSelectorVerticalRVAdapter = (AIGCUgcFusionToolsQuickSelectorVerticalRVAdapter) this.f12240X.getValue();
            aIGCUgcFusionToolsQuickSelectorVerticalRVAdapter.getClass();
            final List list2 = CollectionsKt___CollectionsKt.toList(aIGCUgcFusionToolsQuickSelectorVerticalRVAdapter.f);
            ((ArrayList) aIGCUgcFusionToolsQuickSelectorVerticalRVAdapter.f).clear();
            ((ArrayList) aIGCUgcFusionToolsQuickSelectorVerticalRVAdapter.f).addAll(arrayList);
            final List<InterfaceC419670GQw> list3 = aIGCUgcFusionToolsQuickSelectorVerticalRVAdapter.f;
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list2, list3) { // from class: X.0GST
                public final List<InterfaceC419670GQw> a;
                public final List<InterfaceC419670GQw> b;

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getNewListSize() {
                    return this.b.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    return this.a.size();
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(list2, "oldList");
                    Intrinsics.checkNotNullParameter(list3, "newList");
                    this.a = list2;
                    this.b = list3;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int i, int i2) {
                    if (i == 0) {
                        return false;
                    }
                    return Intrinsics.areEqual(this.a.get(i), this.b.get(i2));
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int i, int i2) {
                    InterfaceC419670GQw interfaceC419670GQw = this.a.get(i);
                    InterfaceC419670GQw interfaceC419670GQw2 = this.b.get(i2);
                    if ((interfaceC419670GQw instanceof C419480GQd) && (interfaceC419670GQw2 instanceof C419480GQd)) {
                        return Intrinsics.areEqual(((C419480GQd) interfaceC419670GQw).a.getModeIdImpl(), ((C419480GQd) interfaceC419670GQw2).a.getModeIdImpl());
                    }
                    if ((interfaceC419670GQw instanceof C419560GQl) && (interfaceC419670GQw2 instanceof C419560GQl)) {
                        return Intrinsics.areEqual(((C419560GQl) interfaceC419670GQw).a.getPath(), ((C419560GQl) interfaceC419670GQw2).a.getPath());
                    }
                    return Intrinsics.areEqual(interfaceC419670GQw, interfaceC419670GQw2);
                }
            });
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            diffResultCalculateDiff.dispatchUpdatesTo(aIGCUgcFusionToolsQuickSelectorVerticalRVAdapter);
            RecyclerView recyclerView4 = this.n;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelectorList");
                recyclerView4 = null;
            }
            TimonTransmit.android_view_View_post(recyclerView4, new Runnable() { // from class: X.0GXW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView recyclerView5 = this.a.n;
                    View view4 = null;
                    if (recyclerView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelectorList");
                        recyclerView5 = null;
                    }
                    recyclerView5.scrollToPosition(0);
                    RecyclerView recyclerView6 = this.a.n;
                    if (recyclerView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelectorList");
                        recyclerView6 = null;
                    }
                    if (!recyclerView6.canScrollVertically(-1)) {
                        View view5 = this.a.o;
                        if (view5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelectorTopMask");
                            view5 = null;
                        }
                        view5.setVisibility(4);
                    }
                    RecyclerView recyclerView7 = this.a.n;
                    if (recyclerView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelectorList");
                        recyclerView7 = null;
                    }
                    if (!recyclerView7.canScrollVertically(1)) {
                        View view6 = this.a.p;
                        if (view6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelectorBottomMask");
                        } else {
                            view4 = view6;
                        }
                        view4.setVisibility(4);
                    }
                }
            });
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static int LLJLIL(AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene) {
        Context contextRequireActivity;
        View view = aIGCUgcFusionToolsUIScene.getView();
        if (view == null || (contextRequireActivity = view.getContext()) == null) {
            contextRequireActivity = aIGCUgcFusionToolsUIScene.requireActivity();
            Intrinsics.checkNotNullExpressionValue(contextRequireActivity, "requireActivity(...)");
        }
        Integer num = aIGCUgcFusionToolsUIScene.G;
        if (num != null) {
            return num.intValue();
        }
        int iLJI = C706770RhA.LJI(contextRequireActivity);
        aIGCUgcFusionToolsUIScene.G = Integer.valueOf(iLJI);
        return iLJI;
    }

    public final void LLJLLL(Function0<Unit> function0) {
        if (!getUiStates().getState().LJFF.isRunning()) {
            function0.invoke();
            return;
        }
        Activity activityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = getString(R.string.__res_0x7f1104d3);
        c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
        CreativeStyleToastFactory.LIZ(activityRequireActivity, c677850Qbc).show();
    }

    public final void LLLIIL(boolean z) {
        this.V0 = System.currentTimeMillis();
        int length = 0;
        AppCompatEditText appCompatEditText = null;
        if (z) {
            AppCompatEditText appCompatEditText2 = this.u;
            if (appCompatEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
                appCompatEditText2 = null;
            }
            appCompatEditText2.requestFocus();
            AppCompatEditText appCompatEditText3 = this.u;
            if (appCompatEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
                appCompatEditText3 = null;
            }
            AppCompatEditText appCompatEditText4 = this.u;
            if (appCompatEditText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
                appCompatEditText4 = null;
            }
            Editable text = appCompatEditText4.getText();
            if (text != null) {
                length = text.length();
            }
            appCompatEditText3.setSelection(length);
            InputMethodManager inputMethodManager = this.x1;
            if (inputMethodManager != null) {
                AppCompatEditText appCompatEditText5 = this.u;
                if (appCompatEditText5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
                } else {
                    appCompatEditText = appCompatEditText5;
                }
                inputMethodManager.showSoftInput(appCompatEditText, 1);
                return;
            }
            return;
        }
        InputMethodManager inputMethodManager2 = this.x1;
        if (inputMethodManager2 == null) {
            return;
        }
        AppCompatEditText appCompatEditText6 = this.u;
        if (appCompatEditText6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
        } else {
            appCompatEditText = appCompatEditText6;
        }
        inputMethodManager2.hideSoftInputFromWindow(appCompatEditText.getWindowToken(), 0);
    }

    public final void LLLILZ(String str) {
        Context contextRequireActivity;
        int iLJIILIIL;
        int iIntValue;
        Rect rect = new Rect();
        AppCompatEditText appCompatEditText = this.u;
        if (appCompatEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
            appCompatEditText = null;
        }
        appCompatEditText.getGlobalVisibleRect(rect);
        Activity activityRequireActivity = requireActivity();
        Integer num = this.H;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            int iLLJLIL = LLJLIL(this);
            View view = getView();
            if (view == null || (contextRequireActivity = view.getContext()) == null) {
                contextRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(contextRequireActivity, "requireActivity(...)");
            }
            Integer num2 = this.I;
            if (num2 != null) {
                iLJIILIIL = num2.intValue();
            } else {
                iLJIILIIL = C706770RhA.LJIILIIL(contextRequireActivity);
                this.I = Integer.valueOf(iLJIILIIL);
            }
            iIntValue = iLLJLIL + iLJIILIIL;
            this.H = Integer.valueOf(iIntValue);
        }
        int iPx2dip = UIUtils.px2dip(activityRequireActivity, ((iIntValue - rect.top) - rect.bottom) / 2.0f);
        Activity activityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity2, "requireActivity(...)");
        C677850Qbc c677850Qbc = new C677850Qbc();
        c677850Qbc.LIZ.LIZ = str;
        c677850Qbc.LIZ.LIZJ = new C676260QXt(17, -iPx2dip, 2);
        CreativeStyleToastFactory.LIZ(activityRequireActivity2, c677850Qbc).show();
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0GT7] */
    /* JADX WARN: Type inference failed for: r0v47, types: [X.0GXU] */
    public AIGCUgcFusionToolsUIScene(C0GQU mob) {
        Intrinsics.checkNotNullParameter(mob, "mob");
        this.a = mob;
        C0GXX c0gxx = new C0GXX();
        c0gxx.LIZ = new InterfaceC421310GXe() { // from class: X.0GXu
            @Override // X.InterfaceC421310GXe
            public final Spannable LIZ(AIFusionKeywordSpan keyword) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                return C430650Gns.LIZ(keyword.a.LIZ, keyword);
            }

            @Override // X.InterfaceC421310GXe
            public final void LIZIZ(AppCompatEditText editText, Function1 function1) {
                Intrinsics.checkNotNullParameter(editText, "editText");
                editText.setText((CharSequence) null);
                editText.setEditableFactory(new C430660Gnt(new FusionDirtySpanWatcher(AFLambdaS362S0000000_9.get$arr$(228), function1)));
                editText.setOnKeyListener(new View.OnKeyListener() { // from class: X.0GeY
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                        if (i == 67 && keyEvent.getAction() == 0) {
                            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.EditText");
                            Editable text = ((EditText) view).getText();
                            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                            C1211350hWE.LIZ(text);
                            return false;
                        }
                        return false;
                    }
                });
            }
        };
        this.M = c0gxx;
        this.N = new RecommendKeywordUIManager();
        this.f12239O = new ALambdaS893S0100000_9(this, 374);
        this.P = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, BuildConfig.VERSION_CODE));
        this.Q = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 119));
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 118));
        this.S = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 123));
        this.T = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 125));
        this.U = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 120));
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 122));
        this.W = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 124));
        this.f12240X = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 117));
        this.f12241Y = new C1223780hqH();
        this.Z = new ArrayList();
        this.H0 = new InterfaceC1223800hqJ() { // from class: X.0GT7
            @Override // X.InterfaceC1223800hqJ
            public final void LIZJ(int i, boolean z) {
            }

            @Override // X.InterfaceC1223800hqJ
            public final void LIZIZ(int i) {
                ((ArrayList) this.LIZ.Z).remove(Integer.valueOf(i));
            }

            @Override // X.InterfaceC1223800hqJ
            public final void LIZ(int i, boolean z) {
                Object orNull;
                String str;
                if (((ArrayList) this.LIZ.Z).contains(Integer.valueOf(i)) || !z || (orNull = CollectionsKt___CollectionsKt.getOrNull(((AIGCUgcFusionToolsQuickSelectorVerticalRVAdapter) this.LIZ.f12240X.getValue()).f, i)) == null) {
                    return;
                }
                ((ArrayList) this.LIZ.Z).add(Integer.valueOf(i));
                C0GQU c0gqu = this.LIZ.a;
                String str2 = c0gqu.LIZIZ;
                String str3 = c0gqu.LIZJ;
                if (orNull instanceof C419480GQd) {
                    str = "aigc_role";
                } else {
                    str = "album_pic";
                }
                AIGCMobUtils.LJJJJL(i, str2, str3, str);
            }
        };
        this.P0 = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 383));
        this.y1 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(483));
        this.C1 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(479));
        this.H1 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(480));
        this.L1 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(481));
        this.P1 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(482));
        this.V1 = new DummyImageDisplayListener() { // from class: X.0GXU
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, final ImageInfo imageInfo, Animatable animatable) {
                if (imageInfo != null) {
                    final AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene = this.LIZIZ;
                    if (view != null) {
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0GXO
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                float width = imageInfo.getWidth() / RangesKt___RangesKt.coerceAtLeast(imageInfo.getHeight(), 1);
                                AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene2 = aIGCUgcFusionToolsUIScene;
                                C0GXL c0gxl = aIGCUgcFusionToolsUIScene2.f12238J;
                                C0GXV c0gxv = null;
                                if (c0gxl == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("pageViewPropertyHolder");
                                    c0gxl = null;
                                }
                                aIGCUgcFusionToolsUIScene2.L = c0gxl.LIZIZ(width);
                                AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene3 = aIGCUgcFusionToolsUIScene;
                                C0GXV c0gxv2 = aIGCUgcFusionToolsUIScene3.L;
                                if (c0gxv2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("createObjectContainerProperty");
                                    c0gxv2 = null;
                                }
                                float f = c0gxv2.LIZ.LIZ.LIZ;
                                C0GXV c0gxv3 = aIGCUgcFusionToolsUIScene.L;
                                if (c0gxv3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("createObjectContainerProperty");
                                    c0gxv3 = null;
                                }
                                aIGCUgcFusionToolsUIScene3.LLLILZJ(f, c0gxv3.LIZ.LIZ.LIZIZ, width);
                                View view2 = aIGCUgcFusionToolsUIScene.g;
                                if (view2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectContainer");
                                    view2 = null;
                                }
                                C0GXV c0gxv4 = aIGCUgcFusionToolsUIScene.L;
                                if (c0gxv4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("createObjectContainerProperty");
                                    c0gxv4 = null;
                                }
                                view2.setOutlineProvider(c0gxv4.LIZ.LIZIZ.LIZIZ);
                                View view3 = aIGCUgcFusionToolsUIScene.g;
                                if (view3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectContainer");
                                    view3 = null;
                                }
                                C0GXV c0gxv5 = aIGCUgcFusionToolsUIScene.L;
                                if (c0gxv5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("createObjectContainerProperty");
                                } else {
                                    c0gxv = c0gxv5;
                                }
                                view3.setBackground(c0gxv.LIZ.LIZIZ.LIZ);
                            }
                        });
                    }
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v190, types: [X.0GXM, X.0liO] */
    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Throwable {
        Object systemService;
        InputMethodManager inputMethodManager;
        Context contextRequireActivity;
        int iLJIIIZ;
        super.onActivityCreated(bundle);
        if (this.f12238J == null) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            int iLLJLIL = LLJLIL(this);
            View view = getView();
            if (view == null || (contextRequireActivity = view.getContext()) == null) {
                contextRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(contextRequireActivity, "requireActivity(...)");
            }
            Integer num = this.F;
            if (num != null) {
                iLJIIIZ = num.intValue();
            } else {
                iLJIIIZ = C706770RhA.LJIIIZ(contextRequireActivity);
                this.F = Integer.valueOf(iLJIIIZ);
            }
            C0GXL c0gxl = new C0GXL(activityRequireActivity, iLLJLIL, iLJIIIZ);
            this.f12238J = c0gxl;
            this.K = c0gxl.LIZJ();
            C0GXL c0gxl2 = this.f12238J;
            if (c0gxl2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageViewPropertyHolder");
                c0gxl2 = null;
            }
            this.L = c0gxl2.LIZJ();
        }
        View viewRequireViewById = requireViewById(R.id.ae0);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.b = viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.afe);
        Intrinsics.checkNotNull(viewRequireViewById2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById2, new ACListenerS16S0200000_2(viewRequireViewById2, this, 952));
        View viewRequireViewById3 = requireViewById(R.id.afc);
        Intrinsics.checkNotNull(viewRequireViewById3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById3, new ACListenerS16S0200000_2(viewRequireViewById3, this, 953));
        View viewRequireViewById4 = requireViewById(R.id.afd);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.c = viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.ae5);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float f = (float) 0.5d;
        gradientDrawable.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f060360));
        float f2 = 20;
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f060351));
        viewRequireViewById5.setBackground(gradientDrawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById5, new ACListenerS16S0200000_2(viewRequireViewById5, this, 948));
        this.d = viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id.ae6);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.e = (ImageView) viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id.ae7);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.f = (TextView) viewRequireViewById7;
        View viewRequireViewById8 = requireViewById(R.id.ae2);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        C0GXV c0gxv = this.L;
        if (c0gxv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createObjectContainerProperty");
            c0gxv = null;
        }
        viewRequireViewById8.setBackground(c0gxv.LIZIZ.LIZJ.LIZ);
        viewRequireViewById8.setClipToOutline(true);
        C0GXV c0gxv2 = this.L;
        if (c0gxv2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("createObjectContainerProperty");
            c0gxv2 = null;
        }
        viewRequireViewById8.setOutlineProvider(c0gxv2.LIZIZ.LIZJ.LIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById8, new ACListenerS16S0200000_2(viewRequireViewById8, this, 946));
        this.g = viewRequireViewById8;
        View viewRequireViewById9 = requireViewById(R.id.ae1);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewRequireViewById9;
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(smartImageView.getResources());
        ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.FIT_CENTER;
        genericDraweeHierarchyBuilder.setActualImageScaleType(scaleType);
        smartImageView.setHierarchy(genericDraweeHierarchyBuilder.build());
        this.h = smartImageView;
        View viewRequireViewById10 = requireViewById(R.id.ae4);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
        this.i = viewRequireViewById10;
        View viewRequireViewById11 = requireViewById(R.id.ae__res_0x7f0a0765);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById11, "requireViewById(...)");
        this.j = (DuxTextView) viewRequireViewById11;
        View viewRequireViewById12 = requireViewById(R.id.ae3);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById12, "requireViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById12, new ACListenerS40S0100000_2(this, 3735));
        this.k = viewRequireViewById12;
        View viewRequireViewById13 = requireViewById(R.id.ae_);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById13, "requireViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById13, new ACListenerS16S0200000_2(viewRequireViewById13, this, 947));
        this.l = viewRequireViewById13;
        SmartImageView smartImageView2 = (SmartImageView) requireViewById(R.id.ae__res_0x7f0a0767);
        RoundingParams roundingParamsFromCornersRadius = RoundingParams.fromCornersRadius(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        roundingParamsFromCornersRadius.setRoundAsCircle(false);
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder2 = new GenericDraweeHierarchyBuilder(smartImageView2.getResources());
        genericDraweeHierarchyBuilder2.setRoundingParams(roundingParamsFromCornersRadius);
        genericDraweeHierarchyBuilder2.setActualImageScaleType(scaleType);
        smartImageView2.setHierarchy(genericDraweeHierarchyBuilder2.build());
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0803da);
        lightenImageRequestBuilderLoad.blur(new BlurOptions(25));
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.into(smartImageView2);
        lightenImageRequestBuilderLoad.display();
        View viewRequireViewById14 = requireViewById(R.id.aef);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById14, "requireViewById(...)");
        this.f12242m = viewRequireViewById14;
        ((TextView) requireViewById(R.id.aeq)).setText(StyleRecommendTextManager.LIZ(15));
        View viewRequireViewById15 = requireViewById(R.id.aej);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById15, "requireViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewRequireViewById15;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireSceneContext(), 1, false));
        recyclerView.setAdapter((RecyclerView.Adapter) this.f12240X.getValue());
        final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        final int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f3 = 8;
        final int iRoundToInt3 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f060353);
        final ALambdaS840S0100000_9 aLambdaS840S0100000_9 = new ALambdaS840S0100000_9(this, 116);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iRoundToInt, iRoundToInt2, iRoundToInt3, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, aLambdaS840S0100000_9) { // from class: X.05S9
            public final int a;
            public final int b;
            public final int c;
            public final Function0<Integer> d;
            public final Paint e;

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childCount = parent.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
                    if (parent.getChildAdapterPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) == this.d.invoke().intValue()) {
                        int bottom = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() + this.c;
                        int i2 = this.b + bottom;
                        float left = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() + (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() / 2.0f);
                        int i3 = this.a;
                        c.drawRect(left - (i3 / 2.0f), bottom, left + (i3 / 2.0f), i2, this.e);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view2) == this.d.invoke().intValue()) {
                    outRect.bottom = this.c + this.b;
                }
            }

            {
                Intrinsics.checkNotNullParameter(aLambdaS840S0100000_9, "targetPositionProvider");
                this.a = iRoundToInt;
                this.b = iRoundToInt2;
                this.c = iRoundToInt3;
                this.d = aLambdaS840S0100000_9;
                Paint paint = new Paint();
                paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                paint.setAntiAlias(true);
                paint.setStyle(Paint.Style.FILL);
                this.e = paint;
            }
        });
        this.f12241Y.LIZJ(recyclerView, this.H0);
        this.n = recyclerView;
        View viewRequireViewById16 = requireViewById(R.id.aep);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById16, "requireViewById(...)");
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setGradientType(0);
        gradientDrawable2.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        gradientDrawable2.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f06035e), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f06035f)});
        viewRequireViewById16.setBackground(gradientDrawable2);
        viewRequireViewById16.setVisibility(4);
        this.o = viewRequireViewById16;
        View viewRequireViewById17 = requireViewById(R.id.aeg);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById17, "requireViewById(...)");
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setGradientType(0);
        gradientDrawable3.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable3.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f06035e), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f06035f)});
        viewRequireViewById17.setBackground(gradientDrawable3);
        viewRequireViewById17.setVisibility(0);
        this.p = viewRequireViewById17;
        View viewRequireViewById18 = requireViewById(R.id.ad8);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById18, "requireViewById(...)");
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f060360));
        float fApplyDimension = TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        gradientDrawable4.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable4.setShape(0);
        gradientDrawable4.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f060351));
        viewRequireViewById18.setBackground(gradientDrawable4);
        this.q = viewRequireViewById18;
        View viewRequireViewById19 = requireViewById(R.id.ad__res_0x7f0a073d);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById19, "requireViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById19, new ACListenerS40S0100000_2(this, 3736));
        this.r = viewRequireViewById19;
        View viewRequireViewById20 = requireViewById(R.id.ad_);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById20, "requireViewById(...)");
        this.f12243t = (AppCompatEditText) viewRequireViewById20;
        View viewRequireViewById21 = requireViewById(R.id.ad9);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById21, "requireViewById(...)");
        AppCompatEditText appCompatEditText = (AppCompatEditText) viewRequireViewById21;
        SceneExtensionsKt.LIZJ(this, new C0GXR(this));
        appCompatEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0GXc
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 0) {
                    return false;
                }
                this.a.LLLIIL(false);
                return true;
            }
        });
        appCompatEditText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(AICreationLoraUgcCustomKeywordsConfig.LIZ())});
        appCompatEditText.addTextChangedListener(new TextWatcher() { // from class: X.0GWy
            public int a = 1;

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                boolean z;
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                Function1<CharSequence, Unit> function1 = this.b.getUiActions().LIZ;
                CharSequence charSequence = editable;
                if (editable == null) {
                    charSequence = "";
                }
                function1.invoke(charSequence);
                if (string.length() >= AICreationLoraUgcCustomKeywordsConfig.LIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                AppCompatEditText appCompatEditText2 = this.b.u;
                if (appCompatEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
                    appCompatEditText2 = null;
                }
                int lineCount = appCompatEditText2.getLineCount();
                if (lineCount != this.a) {
                    this.a = lineCount;
                    AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene = this.b;
                    aIGCUgcFusionToolsUIScene.getClass();
                    SceneExtensionsKt.LIZJ(aIGCUgcFusionToolsUIScene, new C0GXR(aIGCUgcFusionToolsUIScene));
                }
                if (z) {
                    Activity activityRequireActivity2 = this.b.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(activityRequireActivity2, "requireActivity(...)");
                    C677850Qbc c677850Qbc = new C677850Qbc();
                    c677850Qbc.LIZ.LIZ = this.b.getString(R.string.__res_0x7f1103c9, Integer.valueOf(AICreationLoraUgcCustomKeywordsConfig.LIZ()));
                    c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                    CreativeStyleToastFactory.LIZ(activityRequireActivity2, c677850Qbc).show();
                }
            }
        });
        this.u = appCompatEditText;
        View viewRequireViewById22 = requireViewById(R.id.ad__res_0x7f0a0740);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById22, "requireViewById(...)");
        GradientDrawable gradientDrawable5 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewRequireViewById22.getContext(), R.color.__res_0x7f06035b), 0});
        gradientDrawable5.setShape(0);
        gradientDrawable5.setGradientType(0);
        viewRequireViewById22.setBackground(gradientDrawable5);
        viewRequireViewById22.setVisibility(8);
        this.s = viewRequireViewById22;
        View viewRequireViewById23 = requireViewById(R.id.aff);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById23, "requireViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById23, new ACListenerS46S0100000_9(this, 15));
        this.v = viewRequireViewById23;
        View viewRequireViewById24 = requireViewById(R.id.afg);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById24, "requireViewById(...)");
        this.w = (SmartImageView) viewRequireViewById24;
        View viewRequireViewById25 = requireViewById(R.id.afh);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById25, "requireViewById(...)");
        this.x = (TextView) viewRequireViewById25;
        C0GXX c0gxx = this.M;
        AppCompatEditText appCompatEditText2 = this.u;
        if (appCompatEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
            appCompatEditText2 = null;
        }
        c0gxx.LIZIZ(appCompatEditText2, this.f12239O);
        View viewRequireViewById26 = requireViewById(R.id.aex);
        GradientDrawable gradientDrawable6 = new GradientDrawable();
        gradientDrawable6.setShape(0);
        gradientDrawable6.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f060359));
        gradientDrawable6.setCornerRadius(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        viewRequireViewById26.setBackground(gradientDrawable6);
        Intrinsics.checkNotNull(viewRequireViewById26);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById26, new ACListenerS16S0200000_2(viewRequireViewById26, this, 954));
        View viewRequireViewById27 = requireViewById(R.id.aea);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById27, "requireViewById(...)");
        this.y = viewRequireViewById27;
        View viewRequireViewById28 = requireViewById(R.id.aew);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById28, "requireViewById(...)");
        SmartImageView smartImageView3 = (SmartImageView) viewRequireViewById28;
        smartImageView3.getHierarchy().setRoundingParams(RoundingParams.fromCornersRadius(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        this.z = smartImageView3;
        View viewRequireViewById29 = requireViewById(R.id.aey);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById29, "requireViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById29, new ACListenerS16S0200000_2(viewRequireViewById29, this, 955));
        this.A = viewRequireViewById29;
        View viewRequireViewById30 = requireViewById(R.id.aeb);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById30, "requireViewById(...)");
        GradientDrawable gradientDrawable7 = new GradientDrawable();
        gradientDrawable7.setShape(0);
        gradientDrawable7.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireActivity(), R.color.__res_0x7f060359));
        gradientDrawable7.setCornerRadius(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        viewRequireViewById30.setBackground(gradientDrawable7);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById30, new ACListenerS16S0200000_2(viewRequireViewById30, this, 956));
        this.B = viewRequireViewById30;
        View viewRequireViewById31 = requireViewById(R.id.aed);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById31, "requireViewById(...)");
        this.C = (TextView) viewRequireViewById31;
        View viewRequireViewById32 = requireViewById(R.id.aec);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById32, "requireViewById(...)");
        this.D = viewRequireViewById32;
        View viewRequireViewById33 = requireViewById(R.id.aee);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById33, "requireViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewRequireViewById33, new ACListenerS16S0200000_2(viewRequireViewById33, this, 957));
        this.E = viewRequireViewById33;
        RecommendKeywordUIManager recommendKeywordUIManager = this.N;
        View viewRequireViewById34 = requireViewById(R.id.aer);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById34, "requireViewById(...)");
        ViewGroup container = (ViewGroup) viewRequireViewById34;
        recommendKeywordUIManager.getClass();
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d022b, container, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rou);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView2 = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        recommendKeywordUIManager.LIZ = recyclerView2;
        recyclerView2.setLayoutManager(new StaggeredGridLayoutManager(2, 0));
        recyclerView2.setAdapter(recommendKeywordUIManager.LIZIZ);
        container.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        RecommendKeywordUIManager recommendKeywordUIManager2 = this.N;
        ALambdaS946S0100000_9 aLambdaS946S0100000_9 = new ALambdaS946S0100000_9(this, 28);
        recommendKeywordUIManager2.getClass();
        recommendKeywordUIManager2.LJ = aLambdaS946S0100000_9;
        RecommendKeywordUIManager recommendKeywordUIManager3 = this.N;
        ALambdaS946S0100000_9 aLambdaS946S0100000_92 = new ALambdaS946S0100000_9(this, 29);
        recommendKeywordUIManager3.getClass();
        recommendKeywordUIManager3.LJFF = aLambdaS946S0100000_92;
        RecommendKeywordUIManager recommendKeywordUIManager4 = this.N;
        ALambdaS946S0100000_9 aLambdaS946S0100000_93 = new ALambdaS946S0100000_9(this, 30);
        recommendKeywordUIManager4.getClass();
        recommendKeywordUIManager4.LIZLLL = aLambdaS946S0100000_93;
        RecommendKeywordUIManager recommendKeywordUIManager5 = this.N;
        ALambdaS946S0100000_9 aLambdaS946S0100000_94 = new ALambdaS946S0100000_9(this, 31);
        recommendKeywordUIManager5.getClass();
        recommendKeywordUIManager5.LJI = aLambdaS946S0100000_94;
        Activity activityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity2, "requireActivity(...)");
        KeyboardMonitor keyboardMonitorLIZ = C0GX6.LIZ(activityRequireActivity2);
        this.u1 = keyboardMonitorLIZ;
        ?? r0 = new InterfaceC1372650liO() { // from class: X.0GXM
            @Override // X.InterfaceC1372650liO
            public final void onKeyboardHeightChanged(int i) throws Resources.NotFoundException {
                boolean z;
                Pair pair;
                Pair pair2;
                float height;
                Interpolator interpolator;
                int i2;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                float fLLJLIL;
                float dimension;
                int i3;
                ViewGroup.MarginLayoutParams marginLayoutParams2;
                AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene = this.LIZ;
                aIGCUgcFusionToolsUIScene.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onKeyboardHeightChanged: height = ");
                sb.append(i);
                sb.append(", lastKeyboardHeight = ");
                sb.append(aIGCUgcFusionToolsUIScene.b1);
                sb.append(", rootHeight ");
                View view2 = aIGCUgcFusionToolsUIScene.b;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolsRoot");
                    view2 = null;
                }
                sb.append(view2.getHeight());
                StringBuilderCache.release(sb);
                if (i != aIGCUgcFusionToolsUIScene.b1) {
                    aIGCUgcFusionToolsUIScene.b1 = i;
                    if (i > 0 && !aIGCUgcFusionToolsUIScene.g1) {
                        z = true;
                    } else if (!aIGCUgcFusionToolsUIScene.g1 || i > 0) {
                        return;
                    } else {
                        z = false;
                    }
                    aIGCUgcFusionToolsUIScene.g1 = z;
                    if (!z && aIGCUgcFusionToolsUIScene.getLifecycle().getCurrentState().compareTo(Lifecycle.State.STARTED) <= 0) {
                        return;
                    }
                    if (z) {
                        View view3 = aIGCUgcFusionToolsUIScene.d;
                        if (view3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectHintContainer");
                            view3 = null;
                        }
                        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            i3 = marginLayoutParams2.topMargin;
                        } else {
                            i3 = 0;
                        }
                        C0GXV c0gxv3 = aIGCUgcFusionToolsUIScene.K;
                        if (c0gxv3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("createObjectHintProperty");
                            c0gxv3 = null;
                        }
                        if (i3 == ((int) c0gxv3.LIZJ.LIZ)) {
                            return;
                        }
                    }
                    C0GXL c0gxl3 = aIGCUgcFusionToolsUIScene.f12238J;
                    if (c0gxl3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageViewPropertyHolder");
                        c0gxl3 = null;
                    }
                    c0gxl3.LIZJ = i;
                    Resources resources = aIGCUgcFusionToolsUIScene.requireActivity().getResources();
                    if (z) {
                        C0GXV c0gxv4 = aIGCUgcFusionToolsUIScene.K;
                        if (c0gxv4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("createObjectHintProperty");
                            c0gxv4 = null;
                        }
                        Integer numValueOf = Integer.valueOf((int) c0gxv4.LIZJ.LIZ);
                        C0GXV c0gxv5 = aIGCUgcFusionToolsUIScene.K;
                        if (c0gxv5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("createObjectHintProperty");
                            c0gxv5 = null;
                        }
                        pair = TuplesKt.to(numValueOf, Integer.valueOf((int) c0gxv5.LIZJ.LIZIZ));
                    } else {
                        C0GXV c0gxv6 = aIGCUgcFusionToolsUIScene.K;
                        if (c0gxv6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("createObjectHintProperty");
                            c0gxv6 = null;
                        }
                        Integer numValueOf2 = Integer.valueOf((int) c0gxv6.LIZIZ.LIZ);
                        C0GXV c0gxv7 = aIGCUgcFusionToolsUIScene.K;
                        if (c0gxv7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("createObjectHintProperty");
                            c0gxv7 = null;
                        }
                        pair = TuplesKt.to(numValueOf2, Integer.valueOf((int) c0gxv7.LIZIZ.LIZIZ));
                    }
                    int iIntValue = ((Number) pair.getFirst()).intValue();
                    int iIntValue2 = ((Number) pair.getSecond()).intValue();
                    if (z) {
                        C0GXV c0gxv8 = aIGCUgcFusionToolsUIScene.L;
                        if (c0gxv8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("createObjectContainerProperty");
                            c0gxv8 = null;
                        }
                        Integer numValueOf3 = Integer.valueOf((int) c0gxv8.LIZJ.LIZ);
                        C0GXV c0gxv9 = aIGCUgcFusionToolsUIScene.L;
                        if (c0gxv9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("createObjectContainerProperty");
                            c0gxv9 = null;
                        }
                        pair2 = TuplesKt.to(numValueOf3, Integer.valueOf((int) c0gxv9.LIZJ.LIZIZ));
                    } else {
                        C0GXV c0gxv10 = aIGCUgcFusionToolsUIScene.L;
                        if (c0gxv10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("createObjectContainerProperty");
                            c0gxv10 = null;
                        }
                        Integer numValueOf4 = Integer.valueOf((int) c0gxv10.LIZIZ.LIZ);
                        C0GXV c0gxv11 = aIGCUgcFusionToolsUIScene.L;
                        if (c0gxv11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("createObjectContainerProperty");
                            c0gxv11 = null;
                        }
                        pair2 = TuplesKt.to(numValueOf4, Integer.valueOf((int) c0gxv11.LIZIZ.LIZIZ));
                    }
                    int iIntValue3 = ((Number) pair2.getFirst()).intValue();
                    int iIntValue4 = ((Number) pair2.getSecond()).intValue();
                    C1358330lLI c1358330lLI = new C1358330lLI();
                    View view4 = aIGCUgcFusionToolsUIScene.d;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectHintContainer");
                        view4 = null;
                    }
                    AIGCUgcFusionToolsUIScene.LLJJIJIL(c1358330lLI, view4, iIntValue, iIntValue2);
                    View view5 = aIGCUgcFusionToolsUIScene.g;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectContainer");
                        view5 = null;
                    }
                    AIGCUgcFusionToolsUIScene.LLJJIJIL(c1358330lLI, view5, iIntValue3, iIntValue4);
                    float dimension2 = resources.getDimension(R.dimen.__res_0x7f0700f4);
                    View view6 = aIGCUgcFusionToolsUIScene.g;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectContainer");
                        view6 = null;
                    }
                    if (view6.getVisibility() == 0) {
                        if (z) {
                            fLLJLIL = AIGCUgcFusionToolsUIScene.LLJLIL(aIGCUgcFusionToolsUIScene) - dimension2;
                            dimension = i;
                        } else {
                            fLLJLIL = AIGCUgcFusionToolsUIScene.LLJLIL(aIGCUgcFusionToolsUIScene);
                            dimension = resources.getDimension(R.dimen.__res_0x7f0700f3);
                        }
                        float f4 = ((fLLJLIL - dimension) - iIntValue3) - iIntValue4;
                        float f5 = 1.3333334f * f4;
                        SmartImageView smartImageView4 = aIGCUgcFusionToolsUIScene.h;
                        if (smartImageView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObject");
                            smartImageView4 = null;
                        }
                        AIGCUgcFusionToolsUIScene.LLJJIJIIJIL(c1358330lLI, smartImageView4, f5, f4);
                        View view7 = aIGCUgcFusionToolsUIScene.g;
                        if (view7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectContainer");
                            view7 = null;
                        }
                        AIGCUgcFusionToolsUIScene.LLJJIJIIJIL(c1358330lLI, view7, f5, f4);
                    }
                    if (z) {
                        float fLLJLIL2 = (((AIGCUgcFusionToolsUIScene.LLJLIL(aIGCUgcFusionToolsUIScene) - dimension2) - i) - iIntValue) - iIntValue2;
                        View view8 = aIGCUgcFusionToolsUIScene.d;
                        if (view8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectHintContainer");
                            view8 = null;
                        }
                        height = fLLJLIL2 / view8.getHeight();
                    } else {
                        height = 1.0f;
                    }
                    if (z) {
                        View view9 = aIGCUgcFusionToolsUIScene.q;
                        if (view9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsEditArea");
                            view9 = null;
                        }
                        AIGCUgcFusionToolsUIScene$onKeyboardHeightChanged$1$1 aIGCUgcFusionToolsUIScene$onKeyboardHeightChanged$1$1 = new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$onKeyboardHeightChanged$1$1
                            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return Integer.valueOf(((ViewGroup.MarginLayoutParams) obj).height);
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                            public void set(Object obj, Object obj2) {
                                ((ViewGroup.MarginLayoutParams) obj).height = ((Number) obj2).intValue();
                            }
                        };
                        View view10 = aIGCUgcFusionToolsUIScene.q;
                        if (view10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsEditArea");
                            view10 = null;
                        }
                        C0O5S.LIZIZ(c1358330lLI, view9, aIGCUgcFusionToolsUIScene$onKeyboardHeightChanged$1$1, view10.getHeight(), ((int) dimension2) + i);
                        View view11 = aIGCUgcFusionToolsUIScene.q;
                        if (view11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsEditArea");
                            view11 = null;
                        }
                        Padding padding = Padding.BOTTOM;
                        View view12 = aIGCUgcFusionToolsUIScene.q;
                        if (view12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsEditArea");
                            view12 = null;
                        }
                        C0O5S.LIZJ(c1358330lLI, view11, padding, view12.getPaddingBottom(), i);
                        View view13 = aIGCUgcFusionToolsUIScene.f12242m;
                        if (view13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelector");
                            view13 = null;
                        }
                        C0O5S.LIZ(c1358330lLI, view13, 1.0f, 0.0f);
                        View view14 = aIGCUgcFusionToolsUIScene.f12242m;
                        if (view14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelector");
                            view14 = null;
                        }
                        Dimension dimension3 = Dimension.HEIGHT;
                        View view15 = aIGCUgcFusionToolsUIScene.f12242m;
                        if (view15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelector");
                            view15 = null;
                        }
                        int height2 = view15.getHeight();
                        View view16 = aIGCUgcFusionToolsUIScene.f12242m;
                        if (view16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelector");
                            view16 = null;
                        }
                        C0O5S.LIZLLL(c1358330lLI, view14, dimension3, height2, (int) (view16.getHeight() * height));
                        View view17 = aIGCUgcFusionToolsUIScene.c;
                        if (view17 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsTitle");
                            view17 = null;
                        }
                        C0O5S.LIZ(c1358330lLI, view17, 1.0f, 0.0f);
                        TextView textView = aIGCUgcFusionToolsUIScene.f;
                        if (textView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectHintTextView");
                            textView = null;
                        }
                        AIGCUgcFusionToolsUIScene$onKeyboardHeightChanged$1$2 aIGCUgcFusionToolsUIScene$onKeyboardHeightChanged$1$2 = new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$onKeyboardHeightChanged$1$2
                            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return Integer.valueOf(((ViewGroup.MarginLayoutParams) obj).topMargin);
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                            public void set(Object obj, Object obj2) {
                                ((ViewGroup.MarginLayoutParams) obj).topMargin = ((Number) obj2).intValue();
                            }
                        };
                        TextView textView2 = aIGCUgcFusionToolsUIScene.f;
                        if (textView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectHintTextView");
                            textView2 = null;
                        }
                        ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
                        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                            i2 = marginLayoutParams.topMargin;
                        } else {
                            i2 = 0;
                        }
                        C0O5S.LIZIZ(c1358330lLI, textView, aIGCUgcFusionToolsUIScene$onKeyboardHeightChanged$1$2, i2, 0);
                        TextView textView3 = aIGCUgcFusionToolsUIScene.f;
                        if (textView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectHintTextView");
                            textView3 = null;
                        }
                        C0O5S.LIZ(c1358330lLI, textView3, 1.0f, 0.0f);
                        TextView textView4 = aIGCUgcFusionToolsUIScene.f;
                        if (textView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectHintTextView");
                            textView4 = null;
                        }
                        TextView textView5 = aIGCUgcFusionToolsUIScene.f;
                        if (textView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectHintTextView");
                            textView5 = null;
                        }
                        C0O5S.LIZLLL(c1358330lLI, textView4, dimension3, textView5.getHeight(), 0);
                        C1358330lLI.LIZ(c1358330lLI, new ALambdaS893S0100000_9(aIGCUgcFusionToolsUIScene, 372), null, null, 14);
                        AppCompatEditText appCompatEditText3 = aIGCUgcFusionToolsUIScene.u;
                        if (appCompatEditText3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
                            appCompatEditText3 = null;
                        }
                        appCompatEditText3.setCursorVisible(true);
                        aIGCUgcFusionToolsUIScene.N.LIZ(RecommendKeywordUIManager.LineStatus.Single);
                    } else {
                        int dimension4 = (int) resources.getDimension(R.dimen.__res_0x7f0700f3);
                        View view18 = aIGCUgcFusionToolsUIScene.q;
                        if (view18 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsEditArea");
                            view18 = null;
                        }
                        AIGCUgcFusionToolsUIScene$onKeyboardHeightChanged$1$4 aIGCUgcFusionToolsUIScene$onKeyboardHeightChanged$1$4 = new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$onKeyboardHeightChanged$1$4
                            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return Integer.valueOf(((ViewGroup.MarginLayoutParams) obj).height);
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                            public void set(Object obj, Object obj2) {
                                ((ViewGroup.MarginLayoutParams) obj).height = ((Number) obj2).intValue();
                            }
                        };
                        View view19 = aIGCUgcFusionToolsUIScene.q;
                        if (view19 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsEditArea");
                            view19 = null;
                        }
                        C0O5S.LIZIZ(c1358330lLI, view18, aIGCUgcFusionToolsUIScene$onKeyboardHeightChanged$1$4, view19.getHeight(), dimension4);
                        View view20 = aIGCUgcFusionToolsUIScene.q;
                        if (view20 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsEditArea");
                            view20 = null;
                        }
                        Padding padding2 = Padding.BOTTOM;
                        View view21 = aIGCUgcFusionToolsUIScene.q;
                        if (view21 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsEditArea");
                            view21 = null;
                        }
                        C0O5S.LIZJ(c1358330lLI, view20, padding2, view21.getPaddingBottom(), 0);
                        View view22 = aIGCUgcFusionToolsUIScene.f12242m;
                        if (view22 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelector");
                            view22 = null;
                        }
                        C0O5S.LIZ(c1358330lLI, view22, 0.0f, 1.0f);
                        View view23 = aIGCUgcFusionToolsUIScene.f12242m;
                        if (view23 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelector");
                            view23 = null;
                        }
                        Dimension dimension5 = Dimension.HEIGHT;
                        View view24 = aIGCUgcFusionToolsUIScene.f12242m;
                        if (view24 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsQuickSelector");
                            view24 = null;
                        }
                        int height3 = view24.getHeight();
                        C0GXL c0gxl4 = aIGCUgcFusionToolsUIScene.f12238J;
                        if (c0gxl4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pageViewPropertyHolder");
                            c0gxl4 = null;
                        }
                        C0O5S.LIZLLL(c1358330lLI, view23, dimension5, height3, (int) c0gxl4.LJIILL.LIZ.LIZIZ);
                        View view25 = aIGCUgcFusionToolsUIScene.c;
                        if (view25 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsTitle");
                            view25 = null;
                        }
                        C0O5S.LIZ(c1358330lLI, view25, 0.0f, 1.0f);
                        TextView textView6 = aIGCUgcFusionToolsUIScene.f;
                        if (textView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectHintTextView");
                            textView6 = null;
                        }
                        C0O5S.LIZ(c1358330lLI, textView6, 0.0f, 1.0f);
                        TextView textView7 = aIGCUgcFusionToolsUIScene.f;
                        if (textView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectHintTextView");
                            textView7 = null;
                        }
                        C0O5S.LIZIZ(c1358330lLI, textView7, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$onKeyboardHeightChanged$1$5
                            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return Integer.valueOf(((ViewGroup.MarginLayoutParams) obj).topMargin);
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                            public void set(Object obj, Object obj2) {
                                ((ViewGroup.MarginLayoutParams) obj).topMargin = ((Number) obj2).intValue();
                            }
                        }, 0, (int) resources.getDimension(R.dimen.__res_0x7f0700fa));
                        TextView textView8 = aIGCUgcFusionToolsUIScene.f;
                        if (textView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectHintTextView");
                            textView8 = null;
                        }
                        C0O5S.LIZLLL(c1358330lLI, textView8, dimension5, 0, (int) resources.getDimension(R.dimen.__res_0x7f0700f8));
                        C1358330lLI.LIZ(c1358330lLI, null, new ALambdaS893S0100000_9(aIGCUgcFusionToolsUIScene, 373), null, 13);
                        AppCompatEditText appCompatEditText4 = aIGCUgcFusionToolsUIScene.u;
                        if (appCompatEditText4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
                            appCompatEditText4 = null;
                        }
                        appCompatEditText4.clearFocus();
                        AppCompatEditText appCompatEditText5 = aIGCUgcFusionToolsUIScene.u;
                        if (appCompatEditText5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("toolsEditor");
                            appCompatEditText5 = null;
                        }
                        appCompatEditText5.setCursorVisible(false);
                        aIGCUgcFusionToolsUIScene.getUiActions().LJIILJJIL.invoke();
                        aIGCUgcFusionToolsUIScene.N.LIZ(RecommendKeywordUIManager.LineStatus.Double);
                    }
                    C1358330lLI.LIZ(c1358330lLI, null, null, new ALambdaS80S0110000_9(z, aIGCUgcFusionToolsUIScene, 13), 11);
                    C1358330lLI.LIZ(c1358330lLI, new ALambdaS80S0110000_9(aIGCUgcFusionToolsUIScene, z, 14), null, null, 14);
                    if (z) {
                        interpolator = PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f);
                    } else {
                        interpolator = new LinearInterpolator();
                    }
                    Intrinsics.checkNotNull(interpolator);
                    Intrinsics.checkNotNullParameter(interpolator, "interpolator");
                    c1358330lLI.LIZIZ = interpolator;
                    c1358330lLI.LIZJ = RangesKt___RangesKt.coerceAtMost(System.currentTimeMillis() - aIGCUgcFusionToolsUIScene.V0, 150L);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(c1358330lLI.LIZJ);
                    valueAnimatorOfFloat.setInterpolator(c1358330lLI.LIZIZ);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS195S0100000_9(c1358330lLI, 11));
                    Iterator it = ((ArrayList) c1358330lLI.LIZLLL).iterator();
                    while (it.hasNext()) {
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, (Animator.AnimatorListener) it.next());
                    }
                    valueAnimatorOfFloat.start();
                }
            }
        };
        this.v1 = r0;
        keyboardMonitorLIZ.LIZ(r0);
        Context sceneContext = getSceneContext();
        if (sceneContext != null) {
            systemService = sceneContext.getSystemService("input_method");
        } else {
            systemService = null;
        }
        if (systemService instanceof InputMethodManager) {
            inputMethodManager = (InputMethodManager) systemService;
        } else {
            inputMethodManager = null;
        }
        this.x1 = inputMethodManager;
        getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0GXh
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_RESUME) {
                    C417920GKd.LJI("FusionToolsPage", "ON_RESUME");
                    final AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene = this.a;
                    SceneExtensionsKt.LIZJ(aIGCUgcFusionToolsUIScene, new Runnable() { // from class: X.0GXg
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            KeyboardMonitor keyboardMonitor = aIGCUgcFusionToolsUIScene.u1;
                            if (keyboardMonitor == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("keyboardMonitor");
                                keyboardMonitor = null;
                            }
                            keyboardMonitor.LJI();
                            final AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene2 = aIGCUgcFusionToolsUIScene;
                            if (aIGCUgcFusionToolsUIScene2.p1 && !aIGCUgcFusionToolsUIScene2.g1) {
                                SceneExtensionsKt.LIZJ(aIGCUgcFusionToolsUIScene2, new Runnable() { // from class: X.0GXf
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        aIGCUgcFusionToolsUIScene2.LLLIIL(true);
                                    }
                                });
                            }
                            aIGCUgcFusionToolsUIScene.p1 = false;
                        }
                    });
                }
                if (event == Lifecycle.Event.ON_PAUSE) {
                    AIGCUgcFusionToolsUIScene aIGCUgcFusionToolsUIScene2 = this.a;
                    if (aIGCUgcFusionToolsUIScene2.g1) {
                        aIGCUgcFusionToolsUIScene2.p1 = true;
                    }
                    C417920GKd.LJI("FusionToolsPage", "ON_PAUSE");
                }
                if (event == Lifecycle.Event.ON_STOP) {
                    C417920GKd.LJI("FusionToolsPage", "ON_STOP");
                }
                if (event == Lifecycle.Event.ON_DESTROY) {
                    C417920GKd.LJI("FusionToolsPage", "ON_DESTROY");
                    KeyboardMonitor keyboardMonitor = this.a.u1;
                    KeyboardMonitor keyboardMonitor2 = null;
                    if (keyboardMonitor == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("keyboardMonitor");
                        keyboardMonitor = null;
                    }
                    C0GXM c0gxm = this.a.v1;
                    if (c0gxm == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("keyboardMonitorListener");
                        c0gxm = null;
                    }
                    keyboardMonitor.LJ(c0gxm);
                    KeyboardMonitor keyboardMonitor3 = this.a.u1;
                    if (keyboardMonitor3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("keyboardMonitor");
                    } else {
                        keyboardMonitor2 = keyboardMonitor3;
                    }
                    keyboardMonitor2.LJFF();
                }
            }
        });
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C419500GQf) obj).LIZ;
            }
        }, null, new ALambdaS893S0100000_9(this, 368), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C419500GQf) obj).LIZIZ;
            }
        }, null, new ALambdaS893S0100000_9(this, 369), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C419500GQf) obj).LIZJ;
            }
        }, null, new ALambdaS893S0100000_9(this, 370), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C419500GQf) obj).LIZLLL;
            }
        }, null, new ALambdaS893S0100000_9(this, 371), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C419500GQf) obj).LJ;
            }
        }, null, new ALambdaS893S0100000_9(this, 360), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C419500GQf) obj).LJFF;
            }
        }, null, new ALambdaS893S0100000_9(this, 361), 2, null);
        observe(getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$initObserver$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C419500GQf) obj).LJIIIIZZ);
            }
        }), new ALambdaS893S0100000_9(this, 362));
        observe(getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$initObserver$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C419500GQf) obj).LJI;
            }
        }), new ALambdaS893S0100000_9(this, 363));
        getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$initObserver$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C419500GQf) obj).LJII;
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS893S0100000_9(this, 364));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$initObserver$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C419500GQf) obj).LJIIJJI;
            }
        }, null, new ALambdaS893S0100000_9(this, 365), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$initObserver$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C419500GQf) obj).LJIIL;
            }
        }, null, new ALambdaS893S0100000_9(this, 366), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$initObserver$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C419500GQf) obj).LJIILIIL);
            }
        }, null, new ALambdaS893S0100000_9(this, 367), 2, null);
    }

    public final SpannedString LLJJJ(float f, String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        C0XAL c0xal = new C0XAL(f, this);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(c0xal, length, spannableStringBuilder.length(), 17);
        return new SpannedString(spannableStringBuilder);
    }

    public final void LLJLLIL(C419680GQx c419680GQx, int i, String str) {
        C0GQU c0gqu = this.a;
        AIGCMobUtils.LJJIJL(c0gqu.LIZIZ, c0gqu.LIZJ, str, c419680GQx.LIZ, null, "recom_words", Integer.valueOf(i), null, null, null, "aigc_create_page", 896);
    }

    public final void LLLILZJ(float f, float f2, float f3) {
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(f, f2 * f3);
        float fCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(f2, f / f3);
        SmartImageView smartImageView = this.h;
        View view = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObject");
            smartImageView = null;
        }
        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) fCoerceAtMost;
            layoutParams.height = (int) fCoerceAtMost2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
            float f4 = f2 * 0.5f;
            float f5 = f * 0.5f;
            View view2 = this.g;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolsCreateObjectContainer");
            } else {
                view = view2;
            }
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = (int) RangesKt___RangesKt.coerceAtLeast(fCoerceAtMost, f4);
                layoutParams2.height = (int) RangesKt___RangesKt.coerceAtLeast(fCoerceAtMost2, f5);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        int iLJIILIIL;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d022e, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Integer num = this.I;
        if (num != null) {
            iLJIILIIL = num.intValue();
        } else {
            iLJIILIIL = C706770RhA.LJIILIIL(context);
            this.I = Integer.valueOf(iLJIILIIL);
        }
        marginLayoutParams.topMargin = iLJIILIIL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
        return viewGroup;
    }

    public static void LLJJIJIL(C1358330lLI c1358330lLI, View view, int i, int i2) {
        int i3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        AIGCUgcFusionToolsUIScene$animateViewMargins$1 aIGCUgcFusionToolsUIScene$animateViewMargins$1 = new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$animateViewMargins$1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ViewGroup.MarginLayoutParams) obj).topMargin);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ViewGroup.MarginLayoutParams) obj).topMargin = ((Number) obj2).intValue();
            }
        };
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i3 = marginLayoutParams.topMargin;
        } else {
            i3 = 0;
        }
        C0O5S.LIZIZ(c1358330lLI, view, aIGCUgcFusionToolsUIScene$animateViewMargins$1, i3, i);
        C0O5S.LIZIZ(c1358330lLI, view, new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIScene$animateViewMargins$2
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ViewGroup.MarginLayoutParams) obj).bottomMargin);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ViewGroup.MarginLayoutParams) obj).bottomMargin = ((Number) obj2).intValue();
            }
        }, IMExtKt.getBottomMargin(view), i2);
    }

    public static void LLJJIJIIJIL(C1358330lLI c1358330lLI, View view, float f, float f2) {
        float width = view.getWidth() / view.getHeight();
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(f, f2 * width);
        float fCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(f2, f / width);
        C0O5S.LIZLLL(c1358330lLI, view, Dimension.WIDTH, view.getWidth(), (int) fCoerceAtMost);
        C0O5S.LIZLLL(c1358330lLI, view, Dimension.HEIGHT, view.getHeight(), (int) fCoerceAtMost2);
    }

    public final void LLLIIIIL(String str, SmartImageView smartImageView, ScaleType scaleType, CircleOptions circleOptions, DummyImageDisplayListener dummyImageDisplayListener) {
        if (FileAdapterUtils.LJIJJLI(str)) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.circle(circleOptions);
            lightenImageRequestBuilderLoad.with(requireSceneContext());
            lightenImageRequestBuilderLoad.actualImageScaleType(scaleType);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display(dummyImageDisplayListener);
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C1898770zOy.LIZ(str, true));
        lightenImageRequestBuilderLoad2.circle(circleOptions);
        lightenImageRequestBuilderLoad2.with(requireSceneContext());
        lightenImageRequestBuilderLoad2.actualImageScaleType(scaleType);
        lightenImageRequestBuilderLoad2.into(smartImageView);
        lightenImageRequestBuilderLoad2.display(dummyImageDisplayListener);
    }
}
