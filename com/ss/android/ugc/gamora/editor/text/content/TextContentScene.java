package com.ss.android.ugc.gamora.editor.text.content;

import X.C0R1K;
import X.C1384840m23;
import X.C1541590q6s;
import X.C513520JyF;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C706770RhA;
import X.InterfaceC680210QfQ;
import X.InterfaceC709620Rll;
import X.InterfaceC716520Rwt;
import X.InterfaceC719620S4n;
import X.InterfaceC719990S5y;
import Y.ACallableS399S0100000_12;
import Y.AObjectS289S0100000_29;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.data.HotSpotStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.text.content.TextContentData;
import com.ss.android.ugc.gamora.editor.text.content.TextContentScene;
import com.ss.android.ugc.gamora.editor.text.toolbar.BgImageHelper;
import com.ss.android.ugc.gamora.editor.text.toolbar.PrefetchEnterType;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS290S0300000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import org.json.JSONException;

/* loaded from: classes24.dex */
public final class TextContentScene extends Scene implements BaseJediView, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public ViewGroup h;
    public ViewGroup i;
    public BulletContainerView j;
    public C1384840m23 k;
    public WebView l;

    /* renamed from: m, reason: collision with root package name */
    public int f13885m;
    public int n;
    public final EditOriginTextModel o;
    public boolean p;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final TextContentViewModel LLJJIJIIJIL() {
        return (TextContentViewModel) this.c.getValue();
    }

    public final InterfaceC709620Rll LLJJIJIL() {
        return (InterfaceC709620Rll) this.g.getValue();
    }

    public final VideoPublishEditModel LLJJJ() {
        return (VideoPublishEditModel) this.b.getValue(this, q[0]);
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        C1384840m23 c1384840m23 = this.k;
        if (c1384840m23 != null) {
            c1384840m23.LIZLLL();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TextContentScene.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        q = new KProperty[]{propertyReference1Impl};
    }

    public TextContentScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(TextContentViewModel.class);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS290S0300000_16(this, orCreateKotlinClass, orCreateKotlinClass, 44));
        this.d = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.e = GamoraAlsExtKt.LIZ(this, InterfaceC719990S5y.class);
        this.f = GamoraAlsExtKt.LIZ(this, InterfaceC719620S4n.class);
        this.g = GamoraAlsExtKt.LIZ(this, InterfaceC709620Rll.class);
        EditOriginTextModel originTextModel = VideoPublishEditModel.makeCopy(LLJJJ()).getOriginTextModel();
        this.o = originTextModel == null ? new EditOriginTextModel() : originTextModel;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        int bottomMargin;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.webview);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = (BulletContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Activity activity = getActivity();
        ViewGroup viewGroup = null;
        if (activity != null) {
            BulletContainerView bulletContainerView = this.j;
            if (bulletContainerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bulletView");
                bulletContainerView = null;
            }
            bulletContainerView.setActivityWrapper(new C1541590q6s(activity));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4_e_res_0x7f0aca6a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Activity activity2 = getActivity();
        if (activity2 != null) {
            int iLJFF = C706770RhA.LJFF(activity2);
            AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
            if (iLJFF != aVScreenAdaptPresenter.LJIIIIZZ()) {
                aVScreenAdaptPresenter.LJFF(iLJFF);
            }
        }
        AVScreenAdaptPresenter aVScreenAdaptPresenter2 = AVScreenAdaptPresenter.LIZ;
        if (aVScreenAdaptPresenter2.getBottomMargin() == aVScreenAdaptPresenter2.LJIIIIZZ()) {
            bottomMargin = aVScreenAdaptPresenter2.LJIILJJIL(null);
        } else {
            bottomMargin = aVScreenAdaptPresenter2.getBottomMargin();
        }
        int iLIZJ = C706770RhA.LIZJ(getActivity()) - bottomMargin;
        int iLJIIIZ = C706770RhA.LJIIIZ(getActivity());
        int i = iLIZJ * 9;
        int i2 = iLJIIIZ * 16;
        if (i > i2) {
            int i3 = i / 16;
            ViewGroup viewGroup2 = this.h;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
                viewGroup2 = null;
            }
            ViewGroup viewGroup3 = this.h;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
                viewGroup3 = null;
            }
            ViewGroup.LayoutParams layoutParams = viewGroup3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            layoutParams.width = i3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
        } else {
            int i4 = i2 / 9;
            ViewGroup viewGroup4 = this.h;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
                viewGroup4 = null;
            }
            ViewGroup viewGroup5 = this.h;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
                viewGroup5 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = viewGroup5.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            layoutParams2.height = i4;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup4, layoutParams2);
        }
        ViewGroup viewGroup6 = this.i;
        if (viewGroup6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webRoot");
            viewGroup6 = null;
        }
        ViewGroup viewGroup7 = this.i;
        if (viewGroup7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webRoot");
        } else {
            viewGroup = viewGroup7;
        }
        ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams3.width = iLJIIIZ;
        layoutParams3.height = iLIZJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup6, layoutParams3);
        SceneExtensionsKt.LIZJ(this, new Runnable() { // from class: X.0m1x
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String content;
                EditOriginTextModel originTextModel;
                EditOriginTextModel originTextModel2;
                ArrayList<String> hashtagList;
                int i5;
                TextContentData textContentData;
                String content2;
                final TextContentScene textContentScene = this.a;
                if (!NetUtils.LIZJ(textContentScene.getActivity())) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11075f, textContentScene.getActivity());
                    return;
                }
                AVPerformance.a.step("tool_performance_open_origin_text_edit", "TextContentScene#initBullet");
                EditOriginTextModel originTextModel3 = textContentScene.LLJJJ().getOriginTextModel();
                if (originTextModel3 != null) {
                    content = originTextModel3.getContent();
                } else {
                    content = null;
                }
                if (content == null || content.length() == 0 ? ((originTextModel = textContentScene.LLJJJ().getOriginTextModel()) == null || (hashtagList = originTextModel.getHashtagList()) == null || !(!hashtagList.isEmpty())) && ((originTextModel2 = textContentScene.LLJJJ().getOriginTextModel()) == null || originTextModel2.getHotSpotTag() == null) : (textContentData = (TextContentData) GsonProtectorUtils.fromJson(new Gson(), content, TextContentData.class)) == null || (content2 = textContentData.getContent()) == null || content2.length() == 0) {
                    i5 = 0;
                } else {
                    i5 = 1;
                }
                StringBuilder sb = StringBuilderCache.get();
                String str = "https://fe.amemv.com/falcon/social_camera_edit/pages/index/index.html";
                String stringValue = SettingsManager.getInstance().getStringValue("studio_original_text_edit_url", "https://fe.amemv.com/falcon/social_camera_edit/pages/index/index.html");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                if (stringValue.length() != 0) {
                    str = stringValue;
                }
                sb.append(str);
                sb.append("?firstPTextBigSize=");
                sb.append(1);
                sb.append("&hasContent=");
                sb.append(i5);
                String strRelease = StringBuilderCache.release(sb);
                BulletContainerView bulletContainerView2 = textContentScene.j;
                if (bulletContainerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bulletView");
                    bulletContainerView2 = null;
                }
                Uri uri = Uri.parse(strRelease);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                bulletContainerView2.loadUri(uri, null, null, new IBulletLifeCycle.Base() { // from class: X.0m21
                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadFail(Uri uri2, Throwable e) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        Intrinsics.checkNotNullParameter(e, "e");
                        super.onLoadFail(uri2, e);
                        AVPerformance.a.end("tool_performance_open_origin_text_edit", "TextContentScene#onLoadFail");
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadStart(Uri uri2, IBulletContainer iBulletContainer) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        super.onLoadStart(uri2, iBulletContainer);
                        AVPerformance.a.step("tool_performance_open_origin_text_edit", "TextContentScene#onLoadStart");
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        super.onLoadUriSuccess(uri2, iKitViewService);
                        AVPerformance.a.end("tool_performance_open_origin_text_edit", "TextContentScene#onLoadUriSuccess");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v10, types: [X.0m1z] */
                    /* JADX WARN: Type inference failed for: r0v11, types: [X.0m22] */
                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onKitViewCreate(Uri uri2, IKitViewService iKitViewService) {
                        View viewRealView;
                        boolean defaultShowKeyBoard;
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        super.onKitViewCreate(uri2, iKitViewService);
                        TextContentScene textContentScene2 = textContentScene;
                        if (iKitViewService != null) {
                            viewRealView = iKitViewService.realView();
                        } else {
                            viewRealView = null;
                        }
                        Intrinsics.checkNotNull(viewRealView, "null cannot be cast to non-null type android.webkit.WebView");
                        textContentScene2.l = (WebView) viewRealView;
                        WebView webView = textContentScene.l;
                        if (webView != null) {
                            webView.setOverScrollMode(2);
                        }
                        final TextContentScene textContentScene3 = textContentScene;
                        textContentScene3.getClass();
                        Activity activity3 = textContentScene3.getActivity();
                        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        C1384840m23 c1384840m23 = new C1384840m23(textContentScene3.a, (FragmentActivity) activity3);
                        c1384840m23.LIZJ(textContentScene3.l);
                        EditOriginTextModel originTextModel4 = textContentScene3.LLJJJ().getOriginTextModel();
                        if (originTextModel4 != null) {
                            defaultShowKeyBoard = originTextModel4.getDefaultShowKeyBoard();
                        } else {
                            defaultShowKeyBoard = true;
                        }
                        c1384840m23.LJ(defaultShowKeyBoard);
                        c1384840m23.LIZIZ(new InterfaceC1384810m20() { // from class: X.0m1z
                            @Override // X.InterfaceC1384810m20
                            public final void LIZ(int i6) {
                                TextContentScene textContentScene4 = textContentScene3;
                                if (i6 > 0) {
                                    if (Math.abs(i6 - textContentScene4.n) >= 30) {
                                        textContentScene4.n = i6;
                                        textContentScene4.LLJJIJIL().zs0("", true);
                                    } else if (Math.abs(i6 - textContentScene4.f13885m) >= 10 || textContentScene4.f13885m == 0) {
                                        textContentScene4.f13885m = i6;
                                        textContentScene4.LLJJIJIL().zs0("", false);
                                    }
                                } else if (i6 == 0) {
                                    textContentScene4.f13885m = i6;
                                    textContentScene4.n = i6;
                                    textContentScene4.LLJJIJIL().mw0();
                                } else {
                                    textContentScene4.getClass();
                                }
                                TextContentScene textContentScene5 = textContentScene3;
                                if (!textContentScene5.p) {
                                    textContentScene5.p = true;
                                    CreativeMonitorExperiment.LJII("input_text", new ALambdaS913S0100000_29(textContentScene5, 1180));
                                }
                            }
                        });
                        c1384840m23.LIZ(new InterfaceC1384850m24() { // from class: X.0m22
                            @Override // X.InterfaceC1384850m24
                            public final void LIZ() {
                                AVPerformance.a.step("tool_performance_open_origin_text_edit", "TextContentScene#onDomReady");
                                final TextContentScene textContentScene4 = textContentScene3;
                                SceneExtensionsKt.LIZLLL(textContentScene4, new Runnable() { // from class: X.0m1w
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws JSONException {
                                        String content3;
                                        ArrayList<String> hashtagList2;
                                        HotSpotStruct hotSpotTag;
                                        String mentionText;
                                        String bgColor;
                                        String textColor;
                                        String content4;
                                        EditOriginTextModel originTextModel5 = textContentScene4.LLJJJ().getOriginTextModel();
                                        String bgEffectId = null;
                                        if (originTextModel5 != null) {
                                            content3 = originTextModel5.getContent();
                                        } else {
                                            content3 = null;
                                        }
                                        EditOriginTextModel originTextModel6 = textContentScene4.LLJJJ().getOriginTextModel();
                                        if (originTextModel6 != null) {
                                            hashtagList2 = originTextModel6.getHashtagList();
                                        } else {
                                            hashtagList2 = null;
                                        }
                                        EditOriginTextModel originTextModel7 = textContentScene4.LLJJJ().getOriginTextModel();
                                        if (originTextModel7 != null) {
                                            hotSpotTag = originTextModel7.getHotSpotTag();
                                        } else {
                                            hotSpotTag = null;
                                        }
                                        EditOriginTextModel originTextModel8 = textContentScene4.LLJJJ().getOriginTextModel();
                                        if (originTextModel8 != null) {
                                            mentionText = originTextModel8.getMentionText();
                                        } else {
                                            mentionText = null;
                                        }
                                        int length = 0;
                                        if (content3 != null && content3.length() != 0) {
                                            TextContentData textContentData2 = (TextContentData) GsonProtectorUtils.fromJson(new Gson(), content3, TextContentData.class);
                                            if (textContentData2 != null && (content4 = textContentData2.getContent()) != null && content4.length() != 0) {
                                                Boolean value = textContentScene4.LLJJIJIIJIL().F2().getValue();
                                                Boolean bool = Boolean.TRUE;
                                                if (!Intrinsics.areEqual(value, bool)) {
                                                    C1384790m1y.LIZ(textContentScene4.l, content4, hashtagList2, hotSpotTag);
                                                    textContentScene4.LLJJIJIIJIL().F2().LJFF(bool);
                                                    TextContentScene textContentScene5 = textContentScene4;
                                                    String textContent = ((TextContentData) GsonProtectorUtils.fromJson(new Gson(), content3, TextContentData.class)).getTextContent();
                                                    if (textContent != null) {
                                                        length = textContent.length();
                                                    }
                                                    textContentScene5.f13885m = length;
                                                    TextContentScene textContentScene6 = textContentScene4;
                                                    textContentScene6.n = textContentScene6.f13885m;
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("ContentHelper setContent = ");
                                                    sb2.append(content4);
                                                    C535310KsI.LIZ(StringBuilderCache.release(sb2));
                                                }
                                            }
                                        } else if ((hashtagList2 != null && (!hashtagList2.isEmpty())) || hotSpotTag != null) {
                                            C1384790m1y.LIZ(textContentScene4.l, "", hashtagList2, hotSpotTag);
                                        } else if (mentionText != null && mentionText.length() > 0) {
                                            C1384790m1y.LIZ(textContentScene4.l, mentionText, null, null);
                                        }
                                        InterfaceC719620S4n interfaceC719620S4n = (InterfaceC719620S4n) textContentScene4.f.getValue();
                                        EditOriginTextModel originTextModel9 = textContentScene4.LLJJJ().getOriginTextModel();
                                        if (originTextModel9 != null) {
                                            bgColor = originTextModel9.getBgColor();
                                        } else {
                                            bgColor = null;
                                        }
                                        EditOriginTextModel originTextModel10 = textContentScene4.LLJJJ().getOriginTextModel();
                                        if (originTextModel10 != null) {
                                            textColor = originTextModel10.getTextColor();
                                        } else {
                                            textColor = null;
                                        }
                                        EditOriginTextModel originTextModel11 = textContentScene4.LLJJJ().getOriginTextModel();
                                        if (originTextModel11 != null) {
                                            bgEffectId = originTextModel11.getBgEffectId();
                                        }
                                        interfaceC719620S4n.Md1(bgColor, textColor, bgEffectId);
                                    }
                                }, 10L);
                                Lazy lazy = BgImageHelper.LIZ;
                                PrefetchEnterType enterType = PrefetchEnterType.DOMREADY;
                                Intrinsics.checkNotNullParameter(enterType, "enterType");
                                Task.callInBackground(new ACallableS399S0100000_12(enterType, 44));
                            }
                        });
                        textContentScene3.k = c1384840m23;
                        textContentScene3.LLJJIJIIJIL().b = textContentScene3.l;
                        AVPerformance.a.step("tool_performance_open_origin_text_edit", "TextContentScene#onKitViewCreate");
                    }
                });
            }
        });
        selectNonNullSubscribe(LLJJIJIIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.text.content.TextContentScene$initObserve$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((TextContentState) obj).getBgData();
            }
        }, new SubscriptionConfig(), new ALambdaS966S0100000_29(this, 82));
        selectNonNullSubscribe(LLJJIJIIJIL(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.text.content.TextContentScene$initObserve$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((TextContentState) obj).getFocusToWebView();
            }
        }, new SubscriptionConfig(), new ALambdaS953S0100000_16(this, 103));
        ((InterfaceC716520Rwt) this.d.getValue()).S().observe(this, new C513520JyF(new ALambdaS900S0100000_16(this, 1200)));
        ((InterfaceC719990S5y) this.e.getValue()).jL().observe(this, new C513520JyF(new ALambdaS913S0100000_29(this, 1179)));
        ((InterfaceC716520Rwt) this.d.getValue()).qO().observe(this, new AObjectS289S0100000_29(this, 93));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2eac, container, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0a5_res_0x7f0aab8f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextContentViewModel textContentViewModelLLJJIJIIJIL = LLJJIJIIJIL();
        ViewGroup viewGroup = this.h;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
            viewGroup = null;
        }
        textContentViewModelLLJJIJIIJIL.a = viewGroup;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
