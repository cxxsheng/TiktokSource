package com.ss.android.ugc.gamora.editor.v2.sticker.core;

import X.AbstractC2274651Dts;
import X.C0S4R;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C513560JyJ;
import X.C680150QfK;
import X.C680170QfM;
import X.C680400Qfj;
import X.C694510R5y;
import X.C730890Sey;
import X.C731020SfB;
import X.C731040SfD;
import X.C731290Sfc;
import X.C737260SpF;
import X.C737920SqJ;
import X.C743850Szs;
import X.InterfaceC716520Rwt;
import X.InterfaceC730710Seg;
import X.InterfaceC733870Sjm;
import X.InterfaceC733880Sjn;
import X.InterfaceC733950Sju;
import X.InterfaceC737140Sp3;
import X.InterfaceC741090SvQ;
import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.edit.AiMusicUriFrameViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.sticker.container.StickerDisplayView;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.container.ResponsibleStickerContainer;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class EditStickerAdaptComponent extends UIGroupLogicComponent<EditStickerAdaptApi> implements EditStickerAdaptApi, InterfaceC730710Seg {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final /* synthetic */ InterfaceC730710Seg j;
    public final EditStickerApiHolder k;
    public final Function1<EditStickerAdaptApi.StickerEnvironmentConfig, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public EditStickerComponentV2 f13914m;
    public final MutableLiveData<Pair<C731290Sfc, Function0<StickerContainer>>> n;
    public final C694510R5y<EditStickerAdaptApi.WindowStateChangeEvent> o;
    public final C694510R5y<Boolean> p;
    public final C694510R5y<String> q;
    public final C680150QfK r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13915t;
    public final Lazy u;
    public final C730890Sey v;

    public EditStickerAdaptComponent() {
        throw null;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return R.layout.__res_0x7f0d2dd4;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final void AX() {
    }

    @Override // X.InterfaceC730710Seg
    public final void Aq0(View view, float f, float f2, float f3) {
        this.j.Aq0(view, f, f2, f3);
    }

    @Override // X.InterfaceC730710Seg
    public final void At(Effect effect, String str, StickerMobParams stickerMobParams, String str2) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.j.At(effect, str, stickerMobParams, str2);
    }

    @Override // X.InterfaceC730710Seg
    public final LiveData<String> B3() {
        return this.j.B3();
    }

    @Override // X.InterfaceC730710Seg
    public final void B71() {
        this.j.B71();
    }

    @Override // X.InterfaceC730710Seg
    public final MutableLiveData<Pair<TextStickerV2, Boolean>> BT0() {
        return this.j.BT0();
    }

    @Override // X.InterfaceC730710Seg
    public final void Ba1() {
        this.j.Ba1();
    }

    @Override // X.InterfaceC730710Seg
    public final void ER(ViewGroup.MarginLayoutParams params, int i, int i2) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.j.ER(params, i, i2);
    }

    @Override // X.InterfaceC730710Seg
    public final void Ed(BaseSticker baseSticker) {
        this.j.Ed(baseSticker);
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final void Ga0(BaseSticker sticker, String packUuid, EditStickerAdaptApi.StickerEventType eventType) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
    }

    @Override // X.InterfaceC730710Seg
    public final void Gl0(boolean z) {
        this.j.Gl0(z);
    }

    @Override // X.InterfaceC730710Seg
    public final boolean IT() {
        return this.j.IT();
    }

    @Override // X.InterfaceC730710Seg
    public final boolean LJJIJLIJ() {
        return this.j.LJJIJLIJ();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final boolean LJLJJLL() {
        return false;
    }

    @Override // X.InterfaceC730710Seg
    public final void LLZILL() {
        this.j.LLZILL();
    }

    @Override // X.InterfaceC730710Seg
    public final boolean M60() {
        return this.j.M60();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final boolean Mf0() {
        return false;
    }

    @Override // X.InterfaceC730710Seg
    public final C731040SfD OA() {
        return this.j.OA();
    }

    @Override // X.InterfaceC730710Seg
    public final void QK() {
        this.j.QK();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final void QW0(boolean z) {
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final void SI0(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
    }

    @Override // X.InterfaceC730710Seg
    public final void TP(C737260SpF enterParams) {
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        this.j.TP(enterParams);
    }

    @Override // X.InterfaceC730710Seg
    public final boolean Ua() {
        return this.j.Ua();
    }

    @Override // X.InterfaceC730710Seg
    public final void ZS0(boolean z) {
        this.j.ZS0(z);
    }

    @Override // X.InterfaceC730710Seg
    public final void a2() {
        this.j.a2();
    }

    @Override // X.InterfaceC730710Seg
    public final void aW0() {
        this.j.aW0();
    }

    @Override // X.InterfaceC730710Seg
    public final void bO(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.j.bO(url);
    }

    @Override // X.InterfaceC730710Seg
    public final void bp0(boolean z) {
        this.j.bp0(z);
    }

    @Override // X.InterfaceC730710Seg
    public final LiveData<Function0<InterfaceC733950Sju>> ce() {
        return this.j.ce();
    }

    @Override // X.InterfaceC730710Seg
    public final boolean f10(String str) {
        return this.j.f10(str);
    }

    @Override // X.InterfaceC730710Seg
    public final void fb0(float f, float f2, float f3, View view, int i, boolean z) {
        this.j.fb0(f, f2, f3, view, i, z);
    }

    @Override // X.InterfaceC730710Seg
    public final void hc1() {
        this.j.hc1();
    }

    @Override // X.InterfaceC730710Seg
    public final InterfaceC737140Sp3 hf0() {
        return this.j.hf0();
    }

    @Override // X.InterfaceC730710Seg
    public final void i90(Context context, CustomSticker sticker, String path, StickerMobParams stickerMobParams, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(path, "path");
        this.j.i90(context, sticker, path, stickerMobParams, str);
    }

    @Override // X.InterfaceC730710Seg
    public final void init() {
        this.j.init();
    }

    @Override // X.InterfaceC730710Seg
    public final void k61(int i) {
        this.j.k61(i);
    }

    @Override // X.InterfaceC730710Seg
    public final boolean mx() {
        return this.j.mx();
    }

    @Override // X.InterfaceC730710Seg
    public final MutableLiveData<Boolean> n51() {
        return this.j.n51();
    }

    @Override // X.InterfaceC730710Seg
    public final void nK() {
        this.j.nK();
    }

    @Override // X.InterfaceC730710Seg
    public final boolean ne() {
        return this.j.ne();
    }

    @Override // X.InterfaceC730710Seg
    public final void oQ(List<String> packs) {
        Intrinsics.checkNotNullParameter(packs, "packs");
        this.j.oQ(packs);
    }

    @Override // X.InterfaceC730710Seg
    public final boolean oa1() {
        return this.j.oa1();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public void onStickerEvent(BaseSticker baseSticker, String packUuid, EditStickerAdaptApi.StickerEventType eventType) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
    }

    @Override // X.InterfaceC730710Seg
    public final void qi1() {
        this.j.qi1();
    }

    @Override // X.InterfaceC730710Seg
    public final void qr0(boolean z) {
        this.j.qr0(z);
    }

    @Override // X.InterfaceC730710Seg
    public final void xW0(C737920SqJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.j.xW0(params);
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final void yL0(InterfaceC741090SvQ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final MutableLiveData Ak() {
        return this.n;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y K71() {
        return this.p;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y U71() {
        return this.q;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final InterfaceC733870Sjm hT0() {
        return this.v;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y rO0() {
        return this.o;
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y Br0() {
        return new C694510R5y();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y Qi0() {
        return new C694510R5y();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y Ri0() {
        return new C694510R5y();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y Rt0() {
        return new C694510R5y();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y TI() {
        return new C694510R5y();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y a70() {
        return new C694510R5y();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y iR() {
        return new C694510R5y();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final C694510R5y jo0() {
        return new C694510R5y();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final InterfaceC733880Sjn x60() {
        return new InterfaceC733880Sjn() { // from class: X.0Sex
            @Override // X.InterfaceC733880Sjn
            public final void LIZIZ(C733600SjL textSticker) {
                Intrinsics.checkNotNullParameter(textSticker, "textSticker");
            }

            @Override // X.InterfaceC733880Sjn
            public final void LIZ(C733600SjL textSticker, int i) {
                Intrinsics.checkNotNullParameter(textSticker, "textSticker");
            }

            @Override // X.InterfaceC733880Sjn
            public final void LIZJ(C733600SjL textSticker, EditStickerAdaptApi.StickerEventType eventType) {
                Intrinsics.checkNotNullParameter(textSticker, "textSticker");
                Intrinsics.checkNotNullParameter(eventType, "eventType");
            }
        };
    }

    public final VideoPublishEditModel D0() {
        return (VideoPublishEditModel) this.r.getValue(this, w[0]);
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final EditStickerAdaptApi.StickerEnvironmentConfig F41() {
        return (EditStickerAdaptApi.StickerEnvironmentConfig) this.u.getValue();
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.f13915t.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditStickerAdaptComponent.class, "publishEditModel", "getPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        w = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C743850Szs.LIZJ.LJIILLIIL("EditStickerAdapt", "onCreate", "old edit page");
        MutableLiveData<Pair<C731290Sfc, Function0<StickerContainer>>> mutableLiveData = this.n;
        C731290Sfc c731290Sfc = new C731290Sfc(0, "", this.s, new ALambdaS848S0100000_17(this, 1065));
        EditStickerComponentV2 editStickerComponentV2 = this.f13914m;
        if (editStickerComponentV2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editStickerComponentV2");
            editStickerComponentV2 = null;
        }
        mutableLiveData.setValue(TuplesKt.to(c731290Sfc, new AnonymousClass2(editStickerComponentV2)));
        ObjectContainer objectContainer = this.b;
        Activity activityLJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C680400Qfj.LIZ(objectContainer, (FragmentActivity) activityLJ).LIZ(AiMusicUriFrameViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        ((AiMusicUriFrameViewModel) jediViewModelLIZ).a.observe(this, new C513560JyJ(new ALambdaS901S0100000_17(this, 895)));
    }

    /* renamed from: com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptComponent$onCreate$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<StickerContainer> {
        public AnonymousClass2(Object obj) {
            super(0, obj, EditStickerComponentV2.class, "provideDefaultStickerContainer", "provideDefaultStickerContainer()Lcom/ss/android/ugc/tools/sticker/container/StickerContainer;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [T, android.view.View] */
        /* JADX WARN: Type inference failed for: r1v2, types: [T, android.view.View, com.ss.android.ugc.tools.sticker.container.ResponsibleStickerContainer] */
        /* JADX WARN: Type inference failed for: r1v3, types: [T, android.view.View, com.ss.android.ugc.aweme.sticker.container.StickerDisplayView] */
        @Override // kotlin.jvm.functions.Function0
        public final StickerContainer invoke() {
            EditStickerSceneV2 editStickerSceneV2 = (EditStickerSceneV2) ((EditStickerComponentV2) this.receiver).n.getValue();
            editStickerSceneV2.getClass();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            FrameLayout frameLayout = editStickerSceneV2.b;
            FrameLayout frameLayout2 = null;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                frameLayout = null;
            }
            ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.rn4);
            objectRef.element = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != 0) {
                return (StickerContainer) Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
            if (!C0S4R.LIZ()) {
                Context activity = editStickerSceneV2.getActivity();
                if (activity == null) {
                    activity = C2268221DjV.LIZIZ();
                }
                ?? stickerDisplayView = new StickerDisplayView(activity, null, 6);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(stickerDisplayView, new ViewGroup.LayoutParams(-1, -1));
                stickerDisplayView.setId(R.id.rn4);
                SceneContextHookUtil.setViewInvokePoint(stickerDisplayView, "com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2.provideDefaultStickerContainer()");
                objectRef.element = stickerDisplayView;
            }
            if (C0S4R.LIZ()) {
                Context activity2 = editStickerSceneV2.getActivity();
                if (activity2 == null) {
                    activity2 = C2268221DjV.LIZIZ();
                }
                ?? responsibleStickerContainer = new ResponsibleStickerContainer(activity2, null, 6);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(responsibleStickerContainer, new FrameLayout.LayoutParams(-1, -1));
                responsibleStickerContainer.setId(R.id.rn4);
                SceneContextHookUtil.setViewInvokePoint(responsibleStickerContainer, "com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerSceneV2.provideDefaultStickerContainer()");
                responsibleStickerContainer.setTag("provideDefaultStickerContainer");
                objectRef.element = responsibleStickerContainer;
            }
            FrameLayout frameLayout3 = editStickerSceneV2.b;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                frameLayout2 = frameLayout3;
            }
            frameLayout2.addView((View) objectRef.element, 0);
            T t2 = objectRef.element;
            Intrinsics.checkNotNull(t2);
            return (StickerContainer) t2;
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final InterfaceC733950Sju M6(String curPackUuid) {
        Intrinsics.checkNotNullParameter(curPackUuid, "curPackUuid");
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        UIGroupLogicComponent.x0(this, new ALambdaS901S0100000_17(this, 892));
        UIGroupLogicComponent.t0(this, new ALambdaS490S0200000_17(childComponentsContainer, this, 431));
        ObjectContainer objectContainerLJIIIIZZ = AlsDSLKt.LJIIIIZZ(childComponentsContainer);
        if (objectContainerLJIIIIZZ != null) {
            this.k.LIZ = objectContainerLJIIIIZZ.LJII(null, InterfaceC730710Seg.class);
            Object objLJII = objectContainerLJIIIIZZ.LJII(null, EditStickerComponentV2.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
            this.f13914m = (EditStickerComponentV2) objLJII;
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi
    public final RectF F91(boolean z) {
        Object objLJII = this.b.LJII(null, InterfaceC716520Rwt.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        InterfaceC716520Rwt interfaceC716520Rwt = (InterfaceC716520Rwt) objLJII;
        int iRF = interfaceC716520Rwt.RF();
        int iG61 = interfaceC716520Rwt.G61();
        ViewGroup.MarginLayoutParams marginLayoutParamsNQ = interfaceC716520Rwt.NQ();
        if (iG61 != 0 && D0().videoWidth() != 0) {
            float f = (iRF - r1) / 2.0f;
            float fVideoHeight = ((D0().videoHeight() * iG61) / D0().videoWidth()) + f;
            if (fVideoHeight > iRF) {
                return new RectF();
            }
            float f2 = marginLayoutParamsNQ.leftMargin;
            return new RectF(f2, f, iG61 + f2, fVideoHeight);
        }
        return new RectF();
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [X.0Sey] */
    public EditStickerAdaptComponent(EditRootScene parentGroupScene, ObjectContainer diContainer) {
        EditStickerApiHolder editStickerApiHolder = new EditStickerApiHolder();
        AFLambdaS373S0000000_17 configBuilder = AFLambdaS373S0000000_17.get$arr$(313);
        Intrinsics.checkNotNullParameter(parentGroupScene, "parentGroupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(configBuilder, "configBuilder");
        super(parentGroupScene, diContainer);
        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(InterfaceC730710Seg.class.getClassLoader(), new Class[]{InterfaceC730710Seg.class}, new C731020SfB(editStickerApiHolder));
        if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
            this.j = (InterfaceC730710Seg) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
            this.k = editStickerApiHolder;
            this.l = configBuilder;
            this.n = new MutableLiveData<>();
            this.o = new C694510R5y<>();
            this.p = new C694510R5y<>();
            this.q = new C694510R5y<>();
            this.r = C680170QfM.LIZ(this.b, VideoPublishEditModel.class);
            this.s = "EditStickerAdapt";
            this.f13915t = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(diContainer, 1064));
            this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1063));
            this.v = new InterfaceC733870Sjm() { // from class: X.0Sey
                @Override // X.InterfaceC733870Sjm
                public final void LIZJ(TextStickerV2 textSticker) {
                    Intrinsics.checkNotNullParameter(textSticker, "textSticker");
                }

                @Override // X.InterfaceC733870Sjm
                public final void LIZ(TextStickerV2 textSticker, int i) {
                    Intrinsics.checkNotNullParameter(textSticker, "textSticker");
                }

                @Override // X.InterfaceC733870Sjm
                public final void LIZIZ(TextStickerV2 textSticker, EditStickerAdaptApi.StickerEventType eventType) {
                    Intrinsics.checkNotNullParameter(textSticker, "textSticker");
                    Intrinsics.checkNotNullParameter(eventType, "eventType");
                }
            };
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerApiV2");
    }
}
