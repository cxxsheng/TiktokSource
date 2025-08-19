package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.edit;

import X.C0GR3;
import X.C0GX3;
import X.C0LSE;
import X.C0QVV;
import X.C0QWP;
import X.C0S4R;
import X.C1375700lnJ;
import X.C2311471FTa;
import X.C567970M9g;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C734770SlE;
import X.C739060Ss9;
import X.C739070SsA;
import X.C739450Ssm;
import X.C741900Swj;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC733950Sju;
import X.InterfaceC737840SqB;
import X.InterfaceC740980SvF;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS104S0100000_17;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.sticker.hashtag.HashTagInteractStickerViewNew;
import com.ss.android.ugc.aweme.sticker.hashtag.config.HashtagStyleConfigModel;
import com.ss.android.ugc.aweme.sticker.view.MeasureFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.edit.HashtagStickerEditSceneV2;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import com.ss.android.ugc.tools.infosticker.view.internal.IInfoStickerDragCloseView$Event;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class HashtagStickerEditSceneV2 extends UIScene<C739450Ssm, C0LSE> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final ObjectContainer a;
    public final C680150QfK b;
    public ViewGroup c;
    public ViewGroup d;
    public ViewGroup e;
    public final HashtagStyleConfigModel f;
    public C0QWP g;
    public final C680160QfL h;
    public boolean i;
    public HashTagInteractStickerViewNew j;
    public HashTagSticker k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public MeasureFrameLayout f13936m;
    public View n;
    public C741900Swj o;
    public C2311471FTa p;
    public C1375700lnJ q;
    public final CompositeDisposable r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13937t;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(HashtagStickerEditSceneV2.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(HashtagStickerEditSceneV2.class, "hashtagStickerApi", "getHashtagStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/interact2/business/sticker/hashtagv2/HashtagStickerV2Api;", 0);
        Reflection.property1(propertyReference1Impl2);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        C0GX3 c0gx3;
        super.onDestroyView();
        InterfaceC740980SvF interfaceC740980SvF = (InterfaceC740980SvF) this.f13937t.getValue();
        if (interfaceC740980SvF == null) {
            ComponentCallbacks2 activity = getActivity();
            if ((activity instanceof C0GX3) && (c0gx3 = (C0GX3) activity) != null) {
                c0gx3.LJJIJIIJIL((C0GR3) this.s.getValue());
                return;
            }
            return;
        }
        interfaceC740980SvF.LJJIJIIJIL((C0GR3) this.s.getValue());
    }

    public final void LLJJIJIIJIL() {
        C739070SsA c739070SsA;
        C739060Ss9 c739060Ss9;
        View coreView;
        C741900Swj c741900Swj;
        HashTagInteractStickerViewNew hashTagInteractStickerViewNew;
        int iDp2px;
        HashTagSticker hashTagSticker = getUiStates().getState().LIZ;
        if (hashTagSticker != null && (c739070SsA = hashTagSticker.N) != null && (c739060Ss9 = c739070SsA.LJ) != null && (coreView = c739060Ss9.getCoreView()) != null) {
            C741900Swj c741900Swj2 = this.o;
            if (c741900Swj2 != null) {
                c741900Swj2.LIZLLL = coreView;
                return;
            }
            MeasureFrameLayout measureFrameLayout = this.f13936m;
            if (measureFrameLayout != null && (hashTagInteractStickerViewNew = this.j) != null) {
                ViewParent parent = coreView.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                c741900Swj = new C741900Swj(measureFrameLayout, (ViewGroup) parent, hashTagInteractStickerViewNew, coreView);
                ViewGroup viewGroup = this.c;
                if (viewGroup != null) {
                    iDp2px = viewGroup.getMeasuredHeight();
                } else {
                    iDp2px = DuxUnitExtensionKt.dp2px(254);
                }
                int measuredHeight = iDp2px - c741900Swj.LIZJ.getMeasuredHeight();
                AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
                c741900Swj.LJIIL = ((measuredHeight - aVScreenAdaptPresenter.LIZLLL()) / 2) + aVScreenAdaptPresenter.LIZLLL();
            } else {
                c741900Swj = null;
            }
            this.o = c741900Swj;
        }
    }

    public final void onDragEvent(IInfoStickerDragCloseView$Event iInfoStickerDragCloseView$Event) {
        if (iInfoStickerDragCloseView$Event == IInfoStickerDragCloseView$Event.CLOSE) {
            getUiActions().LIZ.invoke();
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C0GX3 c0gx3;
        super.onActivityCreated(bundle);
        InterfaceC740980SvF interfaceC740980SvF = (InterfaceC740980SvF) this.f13937t.getValue();
        if (interfaceC740980SvF == null) {
            ComponentCallbacks2 activity = getActivity();
            if ((activity instanceof C0GX3) && (c0gx3 = (C0GX3) activity) != null) {
                c0gx3.LJJLIL((C0GR3) this.s.getValue());
                return;
            }
            return;
        }
        interfaceC740980SvF.LJJLIL((C0GR3) this.s.getValue());
    }

    public HashtagStickerEditSceneV2(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.f = new HashtagStyleConfigModel();
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC737840SqB.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1216));
        this.r = new CompositeDisposable();
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1217));
        this.f13937t = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1215));
    }

    public final float LLJJIJIL(float f, StickerContainer stickerContainer) {
        InterfaceC733950Sju interfaceC733950SjuInvoke;
        if (C0S4R.LIZ()) {
            Function0<InterfaceC733950Sju> value = ((InterfaceC730710Seg) this.b.getValue(this, u[0])).ce().getValue();
            if (value != null && (interfaceC733950SjuInvoke = value.invoke()) != null) {
                return interfaceC733950SjuInvoke.LJJIIZI().LJII(f);
            }
            return C734770SlE.LIZJ(f, stickerContainer);
        }
        return C734770SlE.LIZJ(f, stickerContainer);
    }

    /* JADX WARN: Type inference failed for: r2v53, types: [X.0SuK] */
    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        MeasureFrameLayout measureFrameLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0fcf, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup3 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.kiv);
        HashTagInteractStickerViewNew hashTagInteractStickerViewNew = (HashTagInteractStickerViewNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.kjb);
        SmartImageView smartImageView = hashTagInteractStickerViewNew.l;
        if (smartImageView != null) {
            smartImageView.setVisibility(8);
        }
        AppCompatEditText titleEt = hashTagInteractStickerViewNew.getTitleEt();
        if (titleEt != null) {
            titleEt.setVisibility(8);
        }
        DuxTextView titleTv = hashTagInteractStickerViewNew.getTitleTv();
        if (titleTv != null) {
            titleTv.setHint(this.f.getHashtagTitleStyleConfig().getHashtagTitleHint());
        }
        hashTagInteractStickerViewNew.P1(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.f.getHashtagTitleStyleConfig().getStickerTitleMarginTop(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.f.getHashtagTitleStyleConfig().getStickerTitleMarginBottom(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.f.getHashtagTitleStyleConfig().getStickerTitleMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.f.getHashtagTitleStyleConfig().getStickerTitleMarginRightInEdit(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        this.j = hashTagInteractStickerViewNew;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.kip);
        C2311471FTa c2311471FTa = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            viewGroup = null;
        }
        this.d = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.kio);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        } else {
            viewGroup2 = null;
        }
        this.e = viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.kja);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof MeasureFrameLayout) {
            measureFrameLayout = (MeasureFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        } else {
            measureFrameLayout = null;
        }
        this.f13936m = measureFrameLayout;
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.kir);
        ViewGroup viewGroup4 = this.d;
        if (viewGroup4 != null) {
            long j = 0;
            c2311471FTa = new C2311471FTa(viewGroup4, j, j, 14);
        }
        this.p = c2311471FTa;
        ViewGroup viewGroup5 = this.e;
        if (viewGroup5 != null) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            C0QWP c0qwp = new C0QWP(activityRequireActivity, new C0QVV() { // from class: X.0SuK
                @Override // X.C0QVV
                public final void getRecommendList() {
                    this.LIZ.getUiActions().LIZJ.invoke();
                }

                @Override // X.C0QVV
                public final void LIZIZ(String str) {
                    this.LIZ.getUiActions().LIZIZ.invoke(str);
                }

                @Override // X.C0QVV
                public final void LIZJ(String str) {
                    this.LIZ.getUiActions().LJ.invoke(str);
                }

                @Override // X.C0QVV
                public final void LIZ(final C0U4F hashtag) {
                    DuxTextView titleTv2;
                    Intrinsics.checkNotNullParameter(hashtag, "hashtag");
                    String str = hashtag.LIZ.challengeName;
                    HashTagInteractStickerViewNew hashTagInteractStickerViewNew2 = this.LIZ.j;
                    if (hashTagInteractStickerViewNew2 != null) {
                        Intrinsics.checkNotNull(str);
                        hashTagInteractStickerViewNew2.Q1(str);
                    }
                    HashTagInteractStickerViewNew hashTagInteractStickerViewNew3 = this.LIZ.j;
                    if (hashTagInteractStickerViewNew3 != null && (titleTv2 = hashTagInteractStickerViewNew3.getTitleTv()) != null) {
                        titleTv2.setText(str);
                    }
                    final HashtagStickerEditSceneV2 hashtagStickerEditSceneV2 = this.LIZ;
                    HashTagInteractStickerViewNew hashTagInteractStickerViewNew4 = hashtagStickerEditSceneV2.j;
                    if (hashTagInteractStickerViewNew4 != null) {
                        TimonTransmit.android_view_View_post(hashTagInteractStickerViewNew4, new Runnable() { // from class: X.0SuL
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int iDp2px;
                                int iDp2px2;
                                HashTagInteractStickerViewNew hashTagInteractStickerViewNew5 = hashtagStickerEditSceneV2.j;
                                if (hashTagInteractStickerViewNew5 != null) {
                                    iDp2px = hashTagInteractStickerViewNew5.getWidth() + DuxUnitExtensionKt.dp2px(20);
                                } else {
                                    iDp2px = DuxUnitExtensionKt.dp2px(167);
                                }
                                HashTagInteractStickerViewNew hashTagInteractStickerViewNew6 = hashtagStickerEditSceneV2.j;
                                if (hashTagInteractStickerViewNew6 != null) {
                                    iDp2px2 = hashTagInteractStickerViewNew6.getHeight();
                                } else {
                                    iDp2px2 = DuxUnitExtensionKt.dp2px(44);
                                }
                                hashtagStickerEditSceneV2.getUiActions().LIZLLL.invoke(hashtag, new C739430Ssk(iDp2px, iDp2px2));
                            }
                        });
                    } else {
                        hashtagStickerEditSceneV2.getUiActions().LIZLLL.invoke(hashtag, new C739430Ssk(DuxUnitExtensionKt.dp2px(167), DuxUnitExtensionKt.dp2px(44)));
                    }
                }
            });
            this.g = c0qwp;
            viewGroup5.addView(c0qwp);
        }
        ViewGroup viewGroup6 = this.c;
        if (viewGroup6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup6, new ACListenerS40S0100000_2(this, 4435));
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.edit.HashtagStickerEditSceneV2$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C739450Ssm) obj).LIZIZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 926), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.edit.HashtagStickerEditSceneV2$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C739450Ssm) obj).LJFF);
            }
        }, null, new ALambdaS901S0100000_17(this, 927), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.edit.HashtagStickerEditSceneV2$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C739450Ssm) obj).LJ);
            }
        }, null, new ALambdaS901S0100000_17(this, 928), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.edit.HashtagStickerEditSceneV2$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C739450Ssm) obj).LIZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 929), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.edit.HashtagStickerEditSceneV2$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C739450Ssm) obj).LIZJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1211), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.edit.HashtagStickerEditSceneV2$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C739450Ssm) obj).LIZLLL;
            }
        }, null, new ALambdaS900S0100000_16(this, 1212), 2, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.kiu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        C1375700lnJ c1375700lnJ = new C1375700lnJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        c1375700lnJ.LIZ(false);
        Observable<IInfoStickerDragCloseView$Event> observableHide = c1375700lnJ.LIZIZ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        Disposable disposableSubscribe = observableHide.subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 925), 42), C567970M9g.LIZ);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.r.add(disposableSubscribe);
        this.q = c1375700lnJ;
        return viewGroup3;
    }
}
