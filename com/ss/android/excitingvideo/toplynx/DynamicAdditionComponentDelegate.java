package com.ss.android.excitingvideo.toplynx;

import X.C21462818sJ;
import X.C21474818uF;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.api.IFallbackCallBack;
import com.bytedance.android.ad.rewarded.api.ILynxComponentContainerDelegate;
import com.bytedance.android.ad.rewarded.context.AdSdkContextProvider;
import com.bytedance.android.ad.rewarded.draw.IInnerDrawCompleteListener;
import com.bytedance.android.ad.rewarded.draw.InnerDrawCompleteListenerImpl;
import com.bytedance.android.ad.rewarded.lynx.AdLynxContainerType;
import com.bytedance.android.ad.rewarded.lynx.AdLynxRenderMode;
import com.bytedance.android.ad.rewarded.lynx.IDynamicAdditionComponentDelegate;
import com.bytedance.android.ad.rewarded.lynx.LynxTemplateLoadData;
import com.bytedance.android.ad.rewarded.model.DrawExtraComponentFakeVideoAd;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.model.data.ComponentLayoutParams;
import com.ss.android.excitingvideo.sdk.IFragmentCloseListenerInner;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class DynamicAdditionComponentDelegate implements IDynamicAdditionComponentDelegate {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final ViewGroup LIZJ;
    public final VideoCacheModel LIZLLL;
    public final FragmentManager LJ;
    public final InnerDrawCompleteListenerImpl LJFF;
    public final Map<String, WeakReference<C21462818sJ>> LJI;
    public int LJII;

    @Override // com.bytedance.android.ad.rewarded.lynx.IDynamicAdditionComponentDelegate
    public final void remove(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZIZ), Dispatchers.getMain(), null, new C2430171(containerId, null), 2, null);
    }

    @DebugMetadata(c = "com.ss.android.excitingvideo.toplynx.DynamicAdditionComponentDelegate$remove$1", f = "DynamicAdditionComponentDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.excitingvideo.toplynx.DynamicAdditionComponentDelegate$remove$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    public static final class C2430171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $containerId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430171(String str, Continuation<? super C2430171> continuation) {
            super(2, continuation);
            this.$containerId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DynamicAdditionComponentDelegate.this.new C2430171(this.$containerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C21462818sJ c21462818sJ;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                View viewFindViewWithTag = DynamicAdditionComponentDelegate.this.LIZJ.findViewWithTag(this.$containerId);
                if (viewFindViewWithTag == null) {
                    return Unit.INSTANCE;
                }
                WeakReference<C21462818sJ> weakReferenceRemove = DynamicAdditionComponentDelegate.this.LJI.remove(this.$containerId);
                if (weakReferenceRemove != null && (c21462818sJ = weakReferenceRemove.get()) != null) {
                    DynamicAdditionComponentDelegate dynamicAdditionComponentDelegate = DynamicAdditionComponentDelegate.this;
                    if (!dynamicAdditionComponentDelegate.LJ.isStateSaved() && !dynamicAdditionComponentDelegate.LJ.isDestroyed()) {
                        FragmentTransaction fragmentTransactionBeginTransaction = dynamicAdditionComponentDelegate.LJ.beginTransaction();
                        fragmentTransactionBeginTransaction.remove(c21462818sJ);
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(DynamicAdditionComponentDelegate.this.LIZJ, viewFindViewWithTag);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.excitingvideo.toplynx.DynamicAdditionComponentDelegate$add$1", f = "DynamicAdditionComponentDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.excitingvideo.toplynx.DynamicAdditionComponentDelegate$add$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $containerId;
        public final /* synthetic */ FrameLayout $containerView;
        public final /* synthetic */ DrawExtraComponentFakeVideoAd $fakeVideoAd;
        public final /* synthetic */ VideoCacheModel $fakeVideoCacheModel;
        public final /* synthetic */ ComponentLayoutParams $layout;
        public final /* synthetic */ LynxTemplateLoadData $lynxTemplateLoadData;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FrameLayout frameLayout, String str, DrawExtraComponentFakeVideoAd drawExtraComponentFakeVideoAd, VideoCacheModel videoCacheModel, LynxTemplateLoadData lynxTemplateLoadData, ComponentLayoutParams componentLayoutParams, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$containerView = frameLayout;
            this.$containerId = str;
            this.$fakeVideoAd = drawExtraComponentFakeVideoAd;
            this.$fakeVideoCacheModel = videoCacheModel;
            this.$lynxTemplateLoadData = lynxTemplateLoadData;
            this.$layout = componentLayoutParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DynamicAdditionComponentDelegate.this.new AnonymousClass1(this.$containerView, this.$containerId, this.$fakeVideoAd, this.$fakeVideoCacheModel, this.$lynxTemplateLoadData, this.$layout, continuation);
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
                DynamicAdditionComponentDelegate.this.LIZJ.addView(this.$containerView);
                C21462818sJ c21462818sJ = new C21462818sJ();
                DrawExtraComponentFakeVideoAd drawExtraComponentFakeVideoAd = this.$fakeVideoAd;
                VideoCacheModel videoCacheModel = this.$fakeVideoCacheModel;
                LynxTemplateLoadData lynxTemplateLoadData = this.$lynxTemplateLoadData;
                final DynamicAdditionComponentDelegate dynamicAdditionComponentDelegate = DynamicAdditionComponentDelegate.this;
                FrameLayout frameLayout = this.$containerView;
                final String str = this.$containerId;
                ComponentLayoutParams componentLayoutParams = this.$layout;
                c21462818sJ.setParamsModel(drawExtraComponentFakeVideoAd.getAdParamsModel(), videoCacheModel);
                c21462818sJ.c = new IFallbackCallBack() { // from class: X.18ro
                    @Override // com.bytedance.android.ad.rewarded.api.IFallbackCallBack
                    public final void onFallback() {
                        dynamicAdditionComponentDelegate.remove(str);
                    }
                };
                c21462818sJ.f4481t = new IFragmentCloseListenerInner() { // from class: X.18ri
                    @Override // com.ss.android.excitingvideo.sdk.IFragmentCloseListenerInner
                    public final void closeFragment(boolean z) {
                        dynamicAdditionComponentDelegate.remove(str);
                    }
                };
                c21462818sJ.M = lynxTemplateLoadData;
                c21462818sJ.f4479O.registerService(IDynamicAdditionComponentDelegate.class, dynamicAdditionComponentDelegate);
                AdSdkContextProvider adSdkContextProvider = c21462818sJ.f4479O;
                C21474818uF c21474818uF = new C21474818uF(frameLayout);
                if (componentLayoutParams != null) {
                    c21474818uF.setLayout(componentLayoutParams);
                }
                adSdkContextProvider.registerService(ILynxComponentContainerDelegate.class, c21474818uF);
                c21462818sJ.f4479O.registerService(IInnerDrawCompleteListener.class, dynamicAdditionComponentDelegate.LJFF);
                DynamicAdditionComponentDelegate.this.LJI.put(this.$containerId, new WeakReference<>(c21462818sJ));
                FragmentTransaction fragmentTransactionBeginTransaction = DynamicAdditionComponentDelegate.this.LJ.beginTransaction();
                fragmentTransactionBeginTransaction.add(this.$containerView.getId(), c21462818sJ);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.bytedance.android.ad.rewarded.lynx.IDynamicAdditionComponentDelegate
    public final String add(String templateUrl, JSONObject jSONObject, ComponentLayoutParams componentLayoutParams) {
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dynamic_addition_");
        int i = this.LJII;
        this.LJII = i + 1;
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        DrawExtraComponentFakeVideoAd drawExtraComponentFakeVideoAd = new DrawExtraComponentFakeVideoAd(this.LIZLLL.getVideoAd(), templateUrl, jSONObject, componentLayoutParams);
        VideoCacheModel.Builder builder = new VideoCacheModel.Builder();
        builder.videoAd(drawExtraComponentFakeVideoAd);
        VideoCacheModel videoCacheModelBuild = builder.build();
        FrameLayout frameLayout = new FrameLayout(this.LIZ);
        frameLayout.setId(View.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.excitingvideo.toplynx.DynamicAdditionComponentDelegate.add()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        LynxTemplateLoadData lynxTemplateLoadData = new LynxTemplateLoadData(AdLynxContainerType.DRAW_EXTRA_CONTAINER, strRelease, AdLynxRenderMode.MULTI, 0);
        String str = lynxTemplateLoadData.LIZLLL;
        frameLayout.setTag(str);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.LIZIZ), Dispatchers.getMain(), null, new AnonymousClass1(frameLayout, str, drawExtraComponentFakeVideoAd, videoCacheModelBuild, lynxTemplateLoadData, componentLayoutParams, null), 2, null);
        return str;
    }

    public DynamicAdditionComponentDelegate(Context context, LifecycleOwner lifecycleOwner, ViewGroup container, VideoCacheModel videoCacheModel, FragmentManager fragmentManager, InnerDrawCompleteListenerImpl mInnerDrawCompleteListenerImpl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(videoCacheModel, "videoCacheModel");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(mInnerDrawCompleteListenerImpl, "mInnerDrawCompleteListenerImpl");
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = container;
        this.LIZLLL = videoCacheModel;
        this.LJ = fragmentManager;
        this.LJFF = mInnerDrawCompleteListenerImpl;
        this.LJI = new LinkedHashMap();
    }
}
