package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component;

import X.AbstractC2206581BHp;
import X.C098S;
import X.C1B8J;
import X.C1BCM;
import X.C1BJW;
import X.C2206511BHi;
import X.C2206521BHj;
import X.C2206531BHk;
import X.C2206601BHr;
import X.C2206611BHs;
import X.C2207011BJg;
import X.C2226908hE;
import X.InterfaceC1231840i3H;
import X.InterfaceC1682730tmW;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2_base.viewmodel.ButtonCoverStatus;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.c2feed.helper.ExitMethod;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.DCPadHelper;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EnterAnimationExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HideButtonAndChangeAnimExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchEntranceConfigExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecBackBtnAnimExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.c2recommend.floatplayer.model.HideReason;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class SelectedBtnComponent extends C1B8J implements InterfaceC1231840i3H {
    public ViewGroup b;
    public ViewGroup c;
    public View d;
    public C2207011BJg e;
    public C2206511BHi f;
    public Map<HideReason, Boolean> g;
    public int h;
    public SmartImageView j;
    public boolean p;
    public boolean q;
    public String s;
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(186));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 274));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 141));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8840m = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 140));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 279));
    public final C2206521BHj o = new DummyImageDisplayListener() { // from class: X.1BHj
        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
        public final void onFailed(Uri uri, View view, Throwable th) {
            MutableLiveData<ButtonCoverStatus> mutableLiveData;
            C2206531BHk c2206531BHkLJJIIZI = this.LIZIZ.LJJIIZI();
            if (c2206531BHkLJJIIZI != null && (mutableLiveData = c2206531BHkLJJIIZI.e) != null) {
                mutableLiveData.setValue(ButtonCoverStatus.Placeholder);
            }
        }

        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
        public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
            MutableLiveData<ButtonCoverStatus> mutableLiveData;
            DraweeView draweeView;
            Context context;
            GenericDraweeHierarchy genericDraweeHierarchy;
            if ((view instanceof SmartImageView) && (draweeView = (DraweeView) view) != null && (context = draweeView.getContext()) != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
                genericDraweeHierarchy.setOverlayImage(ContextCompat.getDrawable(context, R.color.__res_0x7f060627));
            }
            C2206531BHk c2206531BHkLJJIIZI = this.LIZIZ.LJJIIZI();
            if (c2206531BHkLJJIIZI != null && (mutableLiveData = c2206531BHkLJJIIZI.e) != null) {
                mutableLiveData.setValue(ButtonCoverStatus.Cover);
            }
        }
    };
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 278));

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    public final C2206531BHk LJJIIZI() {
        return (C2206531BHk) this.f8840m.getValue();
    }

    public final void LJJIJIIJI() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            ViewExtensionsKt.makeGone(viewGroup);
        }
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 != null) {
            ViewExtensionsKt.makeGone(viewGroup2);
        }
    }

    public final void initAction() {
        LifecycleOwner viewLifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        Fragment fragment = LJIILIIL().getFragment();
        if (fragment != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner)) != null) {
            lifecycleScope.launchWhenResumed(new AnonymousClass1(null));
        }
    }

    public static void LJJIJIIJIL() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("smoothScroll", false);
            bundle.putString("enterType", ExitMethod.CLICK_BUTTON.getMethod());
            bundle.putString("parentTabId", "homepage_hot_container");
            bundle.putString("route_cid", "SelectedBtnComponent_realSwitchToTab");
            topTabAbility.switchToTab("homepage_hot", bundle);
        }
    }

    public final void LJJIJIL() {
        if (C2RecommendFeedNewEntryExp.LJI()) {
            C1BJW c1bjw = (C1BJW) this.k.getValue();
            if (c1bjw != null) {
                c1bjw.BA(new ALambdaS877S0100000_46(this, 281));
            } else {
                LJJIJIIJIL();
            }
        } else if (C2RecommendFeedNewEntryExp.LJII()) {
            C2OtherEntranceViewModel c2OtherEntranceViewModel = (C2OtherEntranceViewModel) this.r.getValue();
            if (c2OtherEntranceViewModel != null) {
                C2OtherEntranceViewModel.wl1(c2OtherEntranceViewModel, LJIILIIL().getFragment().getActivity(), ExitMethod.CLICK_BUTTON.getMethod(), "homepage_square", null, false, false, new ALambdaS877S0100000_46(this, 282), 56);
            }
        } else {
            LJJIJIIJIL();
        }
        if (C2RecBackBtnAnimExp.LIZIZ()) {
            LJJIL();
        }
    }

    public final void LJJIJL() {
        AbstractC2206581BHp value;
        ViewGroup viewGroup;
        MutableLiveData<AbstractC2206581BHp> mutableLiveData;
        if (this.q) {
            return;
        }
        if (C2RecBackBtnAnimExp.LIZ()) {
            if (C2RecBackBtnAnimExp.LIZJ(this.s)) {
                C2206511BHi c2206511BHi = this.f;
                if (c2206511BHi != null) {
                    c2206511BHi.LIZJ();
                    return;
                }
                return;
            }
            if (this.h > ((Number) this.i.getValue()).intValue()) {
                C2206511BHi c2206511BHi2 = this.f;
                if (c2206511BHi2 == null) {
                    return;
                }
                c2206511BHi2.LIZJ();
                return;
            }
            C2206511BHi c2206511BHi3 = this.f;
            if (c2206511BHi3 == null) {
                return;
            }
            c2206511BHi3.LIZ();
            return;
        }
        C2206531BHk c2206531BHkLJJIIZI = LJJIIZI();
        if (c2206531BHkLJJIIZI != null && (mutableLiveData = c2206531BHkLJJIIZI.d) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (!Intrinsics.areEqual(value, C2206601BHr.LIZ) && Intrinsics.areEqual(value, C2206611BHs.LIZ)) {
            viewGroup = this.c;
        } else {
            viewGroup = this.b;
        }
        if (viewGroup != null) {
            ViewExtensionsKt.LJIIIIZZ(viewGroup);
            viewGroup.setScaleX(1.0f);
            viewGroup.setScaleY(1.0f);
            viewGroup.setAlpha(1.0f);
        }
    }

    public final void LJJIL() {
        FragmentActivity activity;
        C2206531BHk c2206531BHkLJJIIZI;
        NextLiveData<int[]> nextLiveData;
        NextLiveData<int[]> nextLiveData2;
        if (C2HideButtonAndChangeAnimExp.LIZ()) {
            C2206531BHk c2206531BHkLJJIIZI2 = LJJIIZI();
            if (c2206531BHkLJJIIZI2 != null && (nextLiveData2 = c2206531BHkLJJIIZI2.f) != null) {
                nextLiveData2.setValue(C2HideButtonAndChangeAnimExp.LIZJ());
                return;
            }
            return;
        }
        if (C2RecBackBtnAnimExp.LIZIZ()) {
            C2OtherEntranceViewModel c2OtherEntranceViewModel = (C2OtherEntranceViewModel) this.r.getValue();
            if (c2OtherEntranceViewModel != null && (activity = LJIILIIL().getFragment().getActivity()) != null && (c2206531BHkLJJIIZI = LJJIIZI()) != null && (nextLiveData = c2206531BHkLJJIIZI.f) != null) {
                nextLiveData.setValue(c2OtherEntranceViewModel.fl1(activity));
                return;
            }
            return;
        }
        LJJIZ();
    }

    public final void LJJIZ() {
        String string;
        NextLiveData<int[]> nextLiveData;
        int[] value;
        NextLiveData<int[]> nextLiveData2;
        int width;
        int height;
        int[] iArr = new int[2];
        SmartImageView smartImageView = this.j;
        if (smartImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(smartImageView, iArr);
        }
        C2206531BHk c2206531BHkLJJIIZI = LJJIIZI();
        if (c2206531BHkLJJIIZI != null && (nextLiveData2 = c2206531BHkLJJIIZI.f) != null) {
            int[] iArr2 = new int[4];
            SmartImageView smartImageView2 = this.j;
            if (smartImageView2 != null) {
                width = smartImageView2.getWidth();
            } else {
                width = 24;
            }
            iArr2[0] = width;
            SmartImageView smartImageView3 = this.j;
            if (smartImageView3 != null) {
                height = smartImageView3.getHeight();
            } else {
                height = 30;
            }
            iArr2[1] = height;
            iArr2[2] = iArr[0];
            iArr2[3] = iArr[1];
            nextLiveData2.setValue(iArr2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCoverPos value ");
        C2206531BHk c2206531BHkLJJIIZI2 = LJJIIZI();
        if (c2206531BHkLJJIIZI2 != null && (nextLiveData = c2206531BHkLJJIIZI2.f) != null && (value = nextLiveData.getValue()) != null) {
            string = Arrays.toString(value);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        sb.append(string);
        StringBuilderCache.release(sb);
    }

    public final void LJJIJ() {
        NextLiveData<int[]> nextLiveData;
        NextLiveData<int[]> nextLiveData2;
        int[] value;
        FragmentActivity activity;
        C2206531BHk c2206531BHkLJJIIZI;
        NextLiveData<int[]> nextLiveData3;
        NextLiveData<int[]> nextLiveData4;
        NextLiveData<int[]> nextLiveData5;
        int[] value2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCoverPos ");
        C2206531BHk c2206531BHkLJJIIZI2 = LJJIIZI();
        String string = null;
        if (c2206531BHkLJJIIZI2 != null && (nextLiveData5 = c2206531BHkLJJIIZI2.f) != null && (value2 = nextLiveData5.getValue()) != null) {
            string = Arrays.toString(value2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        sb.append(string);
        StringBuilderCache.release(sb);
        if (C2HideButtonAndChangeAnimExp.LIZ()) {
            C2206531BHk c2206531BHkLJJIIZI3 = LJJIIZI();
            if (c2206531BHkLJJIIZI3 != null && (nextLiveData4 = c2206531BHkLJJIIZI3.f) != null) {
                nextLiveData4.setValue(C2HideButtonAndChangeAnimExp.LIZJ());
                return;
            }
            return;
        }
        if (C2RecBackBtnAnimExp.LIZIZ()) {
            C2OtherEntranceViewModel c2OtherEntranceViewModel = (C2OtherEntranceViewModel) this.r.getValue();
            if (c2OtherEntranceViewModel != null && (activity = LJIILIIL().getFragment().getActivity()) != null && (c2206531BHkLJJIIZI = LJJIIZI()) != null && (nextLiveData3 = c2206531BHkLJJIIZI.f) != null) {
                nextLiveData3.setValue(c2OtherEntranceViewModel.fl1(activity));
                return;
            }
            return;
        }
        C2206531BHk c2206531BHkLJJIIZI4 = LJJIIZI();
        if (c2206531BHkLJJIIZI4 != null && (nextLiveData = c2206531BHkLJJIIZI4.f) != null && nextLiveData.getValue() != null) {
            C2206531BHk c2206531BHkLJJIIZI5 = LJJIIZI();
            if (c2206531BHkLJJIIZI5 != null && (nextLiveData2 = c2206531BHkLJJIIZI5.f) != null && (value = nextLiveData2.getValue()) != null) {
                for (int i : value) {
                    if (i != 0) {
                    }
                }
                return;
            }
            return;
        }
        LJJIZ();
    }

    public final void LJJIJLIJ() {
        MutableLiveData<ButtonCoverStatus> mutableLiveData;
        MutableLiveData<ButtonCoverStatus> mutableLiveData2;
        String uri;
        int width;
        UrlModel cover;
        UrlModel cover2;
        GenericDraweeHierarchy hierarchy;
        MutableLiveData<ButtonCoverStatus> mutableLiveData3;
        C2206531BHk c2206531BHkLJJIIZI = LJJIIZI();
        if (c2206531BHkLJJIIZI != null && (mutableLiveData3 = c2206531BHkLJJIIZI.e) != null) {
            mutableLiveData3.setValue(ButtonCoverStatus.Placeholder);
        }
        SmartImageView smartImageView = this.j;
        List<String> urlList = null;
        if (smartImageView != null && (hierarchy = smartImageView.getHierarchy()) != null) {
            hierarchy.setOverlayImage(null);
        }
        InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) this.l.getValue();
        if (interfaceC1682730tmW != null) {
            Aweme currentItem = interfaceC1682730tmW.getCurrentItem();
            if (currentItem != null) {
                if (C1BCM.LIZIZ(currentItem)) {
                    Video video = currentItem.getVideo();
                    if (video != null && (cover2 = video.getCover()) != null) {
                        uri = cover2.getUri();
                    } else {
                        uri = null;
                    }
                    Video video2 = currentItem.getVideo();
                    if (video2 != null && (cover = video2.getCover()) != null) {
                        urlList = cover.getUrlList();
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(uri, urlList));
                    SmartImageView smartImageView2 = this.j;
                    int height = 0;
                    if (smartImageView2 != null) {
                        width = smartImageView2.getWidth();
                    } else {
                        width = 0;
                    }
                    SmartImageView smartImageView3 = this.j;
                    if (smartImageView3 != null) {
                        height = smartImageView3.getHeight();
                    }
                    lightenImageRequestBuilderLoad.resize(width, height);
                    lightenImageRequestBuilderLoad.callerId("double_column_selected_btn_cover");
                    lightenImageRequestBuilderLoad.into(this.j);
                    lightenImageRequestBuilderLoad.display(this.o);
                    return;
                }
                C2206531BHk c2206531BHkLJJIIZI2 = LJJIIZI();
                if (c2206531BHkLJJIIZI2 != null && (mutableLiveData2 = c2206531BHkLJJIIZI2.e) != null) {
                    mutableLiveData2.setValue(ButtonCoverStatus.Placeholder);
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f080efb);
                lightenImageRequestBuilderLoad2.into(this.j);
                lightenImageRequestBuilderLoad2.display();
                return;
            }
            C2206531BHk c2206531BHkLJJIIZI3 = LJJIIZI();
            if (c2206531BHkLJJIIZI3 != null && (mutableLiveData = c2206531BHkLJJIIZI3.e) != null) {
                mutableLiveData.setValue(ButtonCoverStatus.Placeholder);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(R.drawable.__res_0x7f080efb);
            lightenImageRequestBuilderLoad3.into(this.j);
            lightenImageRequestBuilderLoad3.display();
        }
    }

    @Override // X.C1B8J
    public final void LJIILL(Configuration newConfig) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            LJJIIJZLJL(viewGroup2);
        }
        if (C2PinchEntranceConfigExp.LIZIZ() && (viewGroup = this.b) != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.1BHn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIL();
                }
            });
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
        if (C2RecommendFeedNewEntryExp.LJII() && C098S.LIZ(Boolean.valueOf(C2EnterAnimationExp.LIZ()))) {
            LJJIJ();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.SelectedBtnComponent$initAction$1", f = "SelectedBtnComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.SelectedBtnComponent$initAction$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelectedBtnComponent.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SelectedBtnComponent.this.LJIILIIL().y31().LJFF(new ALambdaS930S0100000_46(SelectedBtnComponent.this, 144));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void LJJIIJZLJL(View view) {
        if (!LJIILIIL().getArguments().LIZ.LIZ.LIZIZ) {
            return;
        }
        if (C2RecommendFeedNewEntryExp.LIZIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cy8);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                DCPadHelper.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                return;
            }
            return;
        }
        DCPadHelper.LJ(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0357  */
    @Override // X.C1B8J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(android.view.View r21, android.os.Bundle r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1933
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.SelectedBtnComponent.LJJIII(android.view.View, android.os.Bundle):void");
    }
}
