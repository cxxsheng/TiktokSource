package com.ss.android.ugc.aweme.search.common.aisearch;

import X.C08PC;
import X.C0K2E;
import X.C1181180gjZ;
import X.C1190880gzD;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.common.ECSearchViewModel;
import com.ss.android.ugc.aweme.search.common.aisearch.AISearchKeva;
import com.ss.android.ugc.aweme.search.common.aisearch.ECAISearchEditViewPresenter;
import com.ss.android.ugc.aweme.search.common.bean.AISugEntity;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchAISugResponse;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.view.ECAISearchEditView;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS121S1000000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class ECAISearchEditViewPresenter {
    public final Fragment LIZ;
    public final ECAISearchEditView LIZIZ;
    public final ECSearchViewModel LIZJ;
    public final ECSearchParam LIZLLL;
    public ECAISearchEditView.ViewVersion LJ;
    public String LJFF;
    public final Lazy LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public Job LJIIIZ;
    public String LJIIJ;
    public final C1181180gjZ LJIIJJI;
    public int LJIIL;

    public final void LIZ() {
        final SmartImageView aISwitchBackgroundFirstView = this.LIZIZ.getAISwitchBackgroundFirstView();
        if (aISwitchBackgroundFirstView == null) {
            return;
        }
        aISwitchBackgroundFirstView.setVisibility(0);
        ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithSource(Uri.parse("https://lf3-static.bytednsdoc.com/obj/eden-cn/uldvbognuhps/ai_icon.webp")).build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0Zsc
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String str) {
                ECAISearchEditViewPresenter.LIZIZ(this.LIZ, aISwitchBackgroundFirstView);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                super.onFailure(str, th);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageFailed(String str, Throwable th) {
                super.onIntermediateImageFailed(str, th);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                super.onFinalImageSet(str, obj, animatable);
                aISwitchBackgroundFirstView.setVisibility(0);
                if (animatable instanceof AnimatedDrawable2) {
                    final ECAISearchEditViewPresenter eCAISearchEditViewPresenter = this.LIZ;
                    final SmartImageView smartImageView = aISwitchBackgroundFirstView;
                    ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0Zsb
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable2) {
                            super.onAnimationRepeat(animatedDrawable2);
                        }

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
                            super.onAnimationStart(animatedDrawable2);
                        }

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                            super.onAnimationStop(animatedDrawable2);
                            ECAISearchEditViewPresenter.LIZIZ(eCAISearchEditViewPresenter, smartImageView);
                        }
                    });
                }
            }
        });
        aISwitchBackgroundFirstView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public final boolean LIZJ() {
        if (this.LJIIJJI.a.getValue() != ECAISearchEditView.ViewVersion.SRP_AI_VERSION || !Intrinsics.areEqual(this.LJIIJ, "result_style") || ABManager.getInstance().getIntValue(true, "ec_search_ai_edit_view_srp_entrance", 31744, 0) != 1) {
            return false;
        }
        return true;
    }

    public final void LJII() {
        int i;
        C1181180gjZ c1181180gjZ = this.LJIIJJI;
        if (StringExtKt.isNotNullOrEmpty(this.LIZIZ.getText()) && this.LJIIJJI.a.getValue() != ECAISearchEditView.ViewVersion.SRP_AI_VERSION) {
            i = 0;
        } else {
            i = 8;
        }
        c1181180gjZ.b.setValue(Integer.valueOf(i));
    }

    public final void LIZLLL() {
        final C08PC onSearchEditViewListener = this.LIZIZ.getOnSearchEditViewListener();
        if (onSearchEditViewListener != null) {
            this.LIZIZ.setOnSearchEditViewListener(new C08PC() { // from class: X.0gjY
                @Override // X.C08PC
                public final boolean onBackClick() {
                    this.a.LJIIJJI.Yk1();
                    return onSearchEditViewListener.onBackClick();
                }

                @Override // X.C08PC
                public final void onClear() {
                    onSearchEditViewListener.onClear();
                    this.a.LJII();
                    this.a.LJIIJJI.Yk1();
                }

                @Override // X.C08PC
                public final void onScan() {
                    if (!Intrinsics.areEqual(this.a.LJIIJJI.f.getValue(), Boolean.TRUE)) {
                        return;
                    }
                    onSearchEditViewListener.onScan();
                    this.a.LJIIJJI.Yk1();
                }

                @Override // X.C08PC
                public final void onAISrpEntranceClick() {
                    ECSearchParam searchParams = this.a.LIZLLL;
                    Intrinsics.checkNotNullParameter(searchParams, "searchParams");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    C1181160gjX.LIZ(searchParams, eventMapBuilderNewBuilder);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_search_click_srp_ai_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.common.aisearch.AISearchMobHelper", "com.ss.android.ugc.aweme.search.common.aisearch.AISearchMobHelper", "clickSRPAIEntrance", "(Lcom/ss/android/ugc/aweme/search/common/bean/ECSearchParam;)V", "0");
                    onSearchEditViewListener.onAISrpEntranceClick();
                }

                @Override // X.C08PC
                public final void onQueryWordChanged(String str) {
                    onSearchEditViewListener.onQueryWordChanged(str);
                    this.a.LJ(str);
                    this.a.LJII();
                    this.a.LJIIJJI.Yk1();
                    if (str == null || str.length() == 0) {
                        ECAISearchEditViewPresenter eCAISearchEditViewPresenter = this.a;
                        if (eCAISearchEditViewPresenter.LJIIIIZZ) {
                            C1181180gjZ c1181180gjZ = eCAISearchEditViewPresenter.LJIIJJI;
                            c1181180gjZ.getClass();
                            c1181180gjZ.d.setValue("");
                            return;
                        }
                        eCAISearchEditViewPresenter.LJFF(0L);
                    }
                }

                @Override // X.C08PC
                public final void onAISwitchClick(boolean z) {
                    boolean zBooleanValue;
                    int i = this.a.LJIIL;
                    int iAbs = Math.abs(i - 1);
                    ECSearchParam searchParams = this.a.LIZLLL;
                    Intrinsics.checkNotNullParameter(searchParams, "searchParams");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("current_status", i);
                    eventMapBuilderNewBuilder.appendParam("to_status", iAbs);
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    C1181160gjX.LIZ(searchParams, eventMapBuilderNewBuilder);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_search_click_middle_ai_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.common.aisearch.AISearchMobHelper", "com.ss.android.ugc.aweme.search.common.aisearch.AISearchMobHelper", "clickMiddleAISwitch", "(IILcom/ss/android/ugc/aweme/search/common/bean/ECSearchParam;)V", "0");
                    this.a.LJIIL = Math.abs(r1.LJIIL - 1);
                    ECAISearchEditViewPresenter eCAISearchEditViewPresenter = this.a;
                    Boolean value = eCAISearchEditViewPresenter.LJIIJJI.c.getValue();
                    if (value != null) {
                        zBooleanValue = value.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    eCAISearchEditViewPresenter.LJIIJJI.c.setValue(Boolean.valueOf(!zBooleanValue));
                    this.a.LJIIJJI.Yk1();
                    if (z) {
                        this.a.LJFF(0L);
                    }
                }

                @Override // X.C08PC
                public final void onPageUpdate(String pageType) {
                    Intrinsics.checkNotNullParameter(pageType, "pageType");
                    this.a.LJIIJ = pageType;
                    int iHashCode = pageType.hashCode();
                    if (iHashCode != 99661623) {
                        if (iHashCode != 173545095) {
                            if (iHashCode == 529792783 && pageType.equals("result_style")) {
                                this.a.LJIIJJI.Yk1();
                                C1181180gjZ c1181180gjZ = this.a.LJIIJJI;
                                ECAISearchEditView.ViewVersion viewVersion = ECAISearchEditView.ViewVersion.SRP_AI_VERSION;
                                c1181180gjZ.getClass();
                                Intrinsics.checkNotNullParameter(viewVersion, "viewVersion");
                                c1181180gjZ.a.setValue(viewVersion);
                                return;
                            }
                            return;
                        }
                        if (!pageType.equals("middle_style")) {
                            return;
                        }
                        this.a.getClass();
                        if (AISearchKeva.LIZ()) {
                            return;
                        }
                        C1181180gjZ c1181180gjZ2 = this.a.LJIIJJI;
                        ECAISearchEditView.ViewVersion viewVersion2 = ECAISearchEditView.ViewVersion.M_AI_VERSION;
                        c1181180gjZ2.getClass();
                        Intrinsics.checkNotNullParameter(viewVersion2, "viewVersion");
                        c1181180gjZ2.a.setValue(viewVersion2);
                        return;
                    }
                    if (!pageType.equals("sug_style")) {
                        return;
                    }
                    this.a.LJIIJJI.Yk1();
                    C1181180gjZ c1181180gjZ3 = this.a.LJIIJJI;
                    ECAISearchEditView.ViewVersion viewVersion3 = ECAISearchEditView.ViewVersion.M_AI_VERSION;
                    c1181180gjZ3.getClass();
                    Intrinsics.checkNotNullParameter(viewVersion3, "viewVersion");
                    c1181180gjZ3.a.setValue(viewVersion3);
                }

                @Override // X.C08PC
                public final void onSearchBtnPredictSearch(String str, String str2) {
                    if (!Intrinsics.areEqual(this.a.LJIIJJI.c.getValue(), Boolean.TRUE)) {
                        onSearchEditViewListener.onSearchBtnPredictSearch(str, str2);
                    }
                }

                @Override // X.C08PC
                public final void onSearchBtnSearch(String str, String str2, int i) {
                    onSearchEditViewListener.onSearchBtnSearch(str, str2, i);
                    this.a.LJIIJJI.Yk1();
                }
            });
        }
        this.LJIIJJI.c.observe(this.LIZ, new C0K2E(new ALambdaS910S0100000_26(this, 396)));
        this.LJIIJJI.a.observe(this.LIZ, new C0K2E(new ALambdaS910S0100000_26(this, 397)));
        this.LJIIJJI.b.observe(this.LIZ, new C0K2E(new ALambdaS910S0100000_26(this, 398)));
        this.LJIIJJI.d.observe(this.LIZ, new C0K2E(new ALambdaS910S0100000_26(this, 399)));
        this.LJIIJJI.f.observe(this.LIZ, new C0K2E(new ALambdaS910S0100000_26(this, 400)));
    }

    public final void LJI() {
        String str;
        String value;
        Job job = this.LJIIIZ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        ECSearchViewModel eCSearchViewModel = this.LIZJ;
        if (eCSearchViewModel != null) {
            str = eCSearchViewModel.b;
        } else {
            str = null;
        }
        if (!StringExtKt.isNotNullOrEmpty(str) && (value = this.LJIIJJI.d.getValue()) != null && value.length() != 0 && !this.LJIIIIZZ) {
            this.LJIIIZ = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new ECAISearchEditViewPresenter$startDelayDismiss$1(this, null), 3, null);
        }
    }

    public final void LJFF(long j) {
        String str;
        if (!this.LJIIIIZZ) {
            ECSearchViewModel eCSearchViewModel = this.LIZJ;
            if (eCSearchViewModel != null) {
                str = eCSearchViewModel.b;
            } else {
                str = null;
            }
            if (!StringExtKt.isNotNullOrEmpty(str)) {
                TimonTransmit.android_view_View_postDelayed(this.LIZIZ, new Runnable() { // from class: X.0gje
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str2;
                        if (!Intrinsics.areEqual(this.a.LJIIJJI.d.getValue(), "诉求很多？展开说说")) {
                            ECAISearchEditViewPresenter eCAISearchEditViewPresenter = this.a;
                            if (!eCAISearchEditViewPresenter.LJIIIIZZ) {
                                ECSearchViewModel eCSearchViewModel2 = eCAISearchEditViewPresenter.LIZJ;
                                if (eCSearchViewModel2 != null) {
                                    str2 = eCSearchViewModel2.b;
                                } else {
                                    str2 = null;
                                }
                                if (!StringExtKt.isNotNullOrEmpty(str2)) {
                                    C1181180gjZ c1181180gjZ = this.a.LJIIJJI;
                                    c1181180gjZ.getClass();
                                    c1181180gjZ.d.setValue("诉求很多？展开说说");
                                    this.a.LJI();
                                }
                            }
                        }
                    }
                }, j);
            }
        }
    }

    public final void LJ(String query) {
        if (query != null && query.length() != 0) {
            C1190880gzD c1190880gzD = (C1190880gzD) this.LJI.getValue();
            final ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(this, 401);
            ALambdaS910S0100000_26 aLambdaS910S0100000_262 = new ALambdaS910S0100000_26(this, 402);
            c1190880gzD.getClass();
            Intrinsics.checkNotNullParameter(query, "query");
            try {
                Futures.LIZ(C1190880gzD.LIZ(c1190880gzD, query, new ALambdaS121S1000000_26(query, 4), aLambdaS910S0100000_262), new FutureCallback<ECSearchAISugResponse>() { // from class: X.0gwj
                    @Override // com.google.common.util.concurrent.FutureCallback
                    public final void onFailure(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                    }

                    @Override // com.google.common.util.concurrent.FutureCallback
                    public final void onSuccess(ECSearchAISugResponse eCSearchAISugResponse) {
                        List<AISugEntity> listLJJLIIIJLJLI;
                        AISugEntity aISugEntity;
                        String word;
                        List<AISugEntity> listLJJLIIIJLJLI2;
                        AISugEntity aISugEntity2;
                        ECSearchAISugResponse eCSearchAISugResponse2 = eCSearchAISugResponse;
                        String word2 = null;
                        if (eCSearchAISugResponse2 != null && (listLJJLIIIJLJLI2 = eCSearchAISugResponse2.LJJLIIIJLJLI()) != null && (aISugEntity2 = (AISugEntity) CollectionsKt___CollectionsKt.firstOrNull((List) listLJJLIIIJLJLI2)) != null) {
                            word2 = aISugEntity2.getWord();
                        }
                        if (StringExtKt.isNotNullOrEmpty(word2)) {
                            Function1<String, Unit> function1 = aLambdaS910S0100000_26;
                            if (eCSearchAISugResponse2 != null && (listLJJLIIIJLJLI = eCSearchAISugResponse2.LJJLIIIJLJLI()) != null && (aISugEntity = (AISugEntity) CollectionsKt___CollectionsKt.firstOrNull((List) listLJJLIIIJLJLI)) != null && (word = aISugEntity.getWord()) != null) {
                                function1.invoke(word);
                            } else {
                                "Required value was null.".toString();
                                throw new IllegalArgumentException("Required value was null.");
                            }
                        }
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.aisearch.AISugRequestManager", "fetchAISugs", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static final void LIZIZ(ECAISearchEditViewPresenter eCAISearchEditViewPresenter, SmartImageView smartImageView) {
        String str;
        String str2 = null;
        eCAISearchEditViewPresenter.LJ = null;
        eCAISearchEditViewPresenter.LJIIJJI.c.setValue(Boolean.FALSE);
        smartImageView.setVisibility(8);
        ECSearchViewModel eCSearchViewModel = eCAISearchEditViewPresenter.LIZJ;
        if (eCSearchViewModel != null) {
            str = eCSearchViewModel.b;
        } else {
            str = null;
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            ECSearchViewModel eCSearchViewModel2 = eCAISearchEditViewPresenter.LIZJ;
            if (eCSearchViewModel2 != null) {
                str2 = eCSearchViewModel2.b;
            }
            eCAISearchEditViewPresenter.LJ(str2);
            return;
        }
        eCAISearchEditViewPresenter.LJFF(0L);
    }

    public ECAISearchEditViewPresenter(Fragment fragment, ECAISearchEditView editView, ECSearchViewModel eCSearchViewModel, ECSearchParam searchParam) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(editView, "editView");
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        this.LIZ = fragment;
        this.LIZIZ = editView;
        this.LIZJ = eCSearchViewModel;
        this.LIZLLL = searchParam;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(660));
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.LJIIJJI = (C1181180gjZ) new ViewModelProvider(fragmentActivityRequireActivity).get(C1181180gjZ.class);
    }
}
