package com.ss.android.ugc.aweme.tools.infini.cover.text;

import O.O;
import X.AbstractC2274651Dts;
import X.C0S4R;
import X.C0S6T;
import X.C0T36;
import X.C0U9U;
import X.C1371030lfm;
import X.C1371380lgL;
import X.C1372660liP;
import X.C1372700liT;
import X.C1382280lxv;
import X.C1G59;
import X.C2274291DtI;
import X.C2317371Fga;
import X.C445900HTt;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C732290ShE;
import X.C733600SjL;
import X.C734010Sk0;
import X.C734700Sl7;
import X.C734710Sl8;
import X.C736350Snm;
import X.C738060SqX;
import X.C744450T2a;
import X.C759160TjT;
import X.C762210ToO;
import X.C767190TwQ;
import X.C770910U5u;
import X.InterfaceC1372670liQ;
import X.InterfaceC1372740liX;
import X.InterfaceC679930Qey;
import X.InterfaceC680210QfQ;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC766270Tuw;
import X.InterfaceC769370Tzw;
import X.InterfaceC769390Tzy;
import X.InterfaceC771440U7v;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.template.v2.render.TextTemplateStickerRenderV2;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.property.TextTemplateStickerTransformOpt;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.tools.infini.cover.util.KeyboardWatcher;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS205S1100000_29;
import kotlin.jvm.internal.ALambdaS33S0102000_29;
import kotlin.jvm.internal.ALambdaS43S0001000_29;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS98S0110000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class CoverTextRootComponent extends UISlotComponent<InterfaceC769390Tzy, CoverTextRootScene, C1371030lfm, C770910U5u> implements InterfaceC680210QfQ, InterfaceC1372740liX, InterfaceC769390Tzy {
    public static final /* synthetic */ KProperty<Object>[] G;
    public static final String H;
    public final C738060SqX A;
    public final List<Function0<Unit>> B;
    public final Function0<C1371030lfm> C;
    public final Function0<C770910U5u> D;
    public final Lazy E;
    public final Function0<CoverTextRootScene> F;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final Lazy k;
    public InterfaceC679930Qey l;

    /* renamed from: m, reason: collision with root package name */
    public final List<Effect> f13257m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final Lazy p;
    public String q;
    public C733600SjL r;
    public C733600SjL s;

    /* renamed from: t, reason: collision with root package name */
    public C1372660liP f13258t;
    public Effect u;
    public final RenamedArrayMap v;
    public final RenamedArrayMap w;
    public final RenamedArrayMap x;
    public final RenamedArrayMap y;
    public String z;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1371030lfm> getDefaultStates() {
        return this.C;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C770910U5u> getSceneActions() {
        return this.D;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<CoverTextRootScene> getSceneInstance() {
        return this.F;
    }

    public final KeyboardWatcher A0() {
        return (KeyboardWatcher) this.o.getValue(this, G[9]);
    }

    public final InfiniWindowsPreviewApi B0() {
        return (InfiniWindowsPreviewApi) this.i.getValue(this, G[5]);
    }

    public final CoverTextRootScene D0() {
        return (CoverTextRootScene) this.E.getValue();
    }

    public final Pair<Integer, Integer> E0() {
        return (Pair) this.k.getValue();
    }

    public final InterfaceC771440U7v F0() {
        return (InterfaceC771440U7v) this.j.getValue(this, G[6]);
    }

    public final C734010Sk0 I0() {
        return (C734010Sk0) this.e.getValue(this, G[1]);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.n.getValue(this, G[8]);
    }

    @Override // X.InterfaceC769390Tzy
    public final void hideKeyboard() {
        D0().LLJJL(Boolean.FALSE);
    }

    public final InterfaceC766270Tuw x0() {
        return (InterfaceC766270Tuw) this.f.getValue(this, G[2]);
    }

    public final EditStickerAdaptApi z0() {
        return (EditStickerAdaptApi) this.g.getValue(this, G[3]);
    }

    public final void hidePanel() {
        if (this.a.isAdded(D0())) {
            this.a.hide(D0());
        }
    }

    public final void s0() {
        InterfaceC679930Qey interfaceC679930Qey;
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118afc, C2274291DtI.LJFF(this));
        InterfaceC679930Qey interfaceC679930Qey2 = this.l;
        if (interfaceC679930Qey2 != null && interfaceC679930Qey2.isShowing() && (interfaceC679930Qey = this.l) != null) {
            interfaceC679930Qey.dismiss();
        }
    }

    public final void LJJLIIIJ() {
        show();
        if (!this.a.isAdded(D0())) {
            C1382280lxv.LIZ(this.a, this.c, D0(), "CoverTextRootComponent");
        }
        this.a.show(D0());
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((InterfaceC769370Tzw) this.d.getValue(this, G[0])).aY0(null);
        KeyboardWatcher keyboardWatcherA0 = A0();
        keyboardWatcherA0.getClass();
        keyboardWatcherA0.LIZLLL.remove(this);
        C1372700liT c1372700liT = (C1372700liT) A0().LIZIZ.getValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(c1372700liT.LIZ.getViewTreeObserver(), c1372700liT.LJFF);
        c1372700liT.LJ.clear();
        ((ArrayList) this.B).clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CoverTextRootComponent.class, "adapterApi", "getAdapterApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverAdapterApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CoverTextRootComponent.class, "textTemplateApi", "getTextTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/text/CoverTextTemplateLogicComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CoverTextRootComponent.class, "coverPanelApi", "getCoverPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverPanelRootApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CoverTextRootComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CoverTextRootComponent.class, "coverEditBusinessRootApi", "getCoverEditBusinessRootApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverEditBusinessRootApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(CoverTextRootComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(CoverTextRootComponent.class, "tempalteBussinessApi", "getTempalteBussinessApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/business/TemplateBussinessApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(CoverTextRootComponent.class, "publishEditModel", "getPublishEditModel()Lcom/ss/android/ugc/aweme/shortvideo/newcover/InfiniCoverEditData;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(CoverTextRootComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(CoverTextRootComponent.class, "keyboardWatcher", "getKeyboardWatcher()Lcom/ss/android/ugc/aweme/tools/infini/cover/util/KeyboardWatcher;", 0);
        Reflection.property1(propertyReference1Impl10);
        G = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10};
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2317371Fga.LIZ).getAbsolutePath());
        sb.append(File.separator);
        sb.append("effect/empty_text_template");
        H = StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void O0() {
        /*
            r8 = this;
            X.0SqX r0 = r8.A
            com.bytedance.keva.Keva r2 = r0.LIZ
            java.lang.String r1 = "last_cover_edit_last_align"
            r0 = 2
            int r5 = r2.getInt(r1, r0)
            X.0SqX r0 = r8.A
            com.bytedance.keva.Keva r2 = r0.LIZ
            java.lang.String r1 = "last_cover_edit_last_color"
            r0 = -1
            int r4 = r2.getInt(r1, r0)
            X.0SqX r0 = r8.A
            int r0 = r0.LIZ()
            com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode r3 = com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText.FillMode.getFillMode(r0)
            X.0T36 r0 = X.C0T36.LJIIIIZZ()
            r7 = 6
            boolean r0 = r0.LJIIL(r7)
            r2 = 0
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            if (r0 == 0) goto L93
            X.0T36 r0 = X.C0T36.LJIIIIZZ()
            java.util.List r1 = r0.LJI()
            java.lang.String r0 = "getFontList(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L93
            X.0T36 r0 = X.C0T36.LJIIIIZZ()
            java.util.List r0 = r0.LJI()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r2)
            X.0lgL r0 = (X.C1371380lgL) r0
            java.lang.String r7 = r0.LJ
        L59:
            androidx.collection.RenamedArrayMap r1 = r8.v
            com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText$FillMode[] r0 = X.C744450T2a.LIZ
            int r0 = kotlin.collections.ArraysKt.indexOf(r0, r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.put(r6, r0)
            androidx.collection.RenamedArrayMap r2 = r8.x
            java.lang.Integer[] r1 = X.C744450T2a.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            int r0 = kotlin.collections.ArraysKt.indexOf(r1, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.put(r6, r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            androidx.collection.RenamedArrayMap r0 = r8.w
            r0.put(r6, r1)
            androidx.collection.RenamedArrayMap r0 = r8.y
            r0.put(r6, r7)
            kotlin.jvm.internal.ALambdaS33S0102000_29 r1 = new kotlin.jvm.internal.ALambdaS33S0102000_29
            r0 = 5
            r1.<init>(r3, r5, r4, r0)
            r8.setState(r1)
            return
        L93:
            X.0T36 r0 = X.C0T36.LJIIIIZZ()
            java.lang.String r7 = r0.LIZLLL(r7)
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootComponent.O0():void");
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        Context context;
        super.onCreate();
        ((InterfaceC769370Tzw) this.d.getValue(this, G[0])).aY0(this);
        String str = H;
        if (!FileUtils.LIZ(str)) {
            try {
                C445900HTt c445900HTt = C445900HTt.LIZ;
                Context contextLJFF = C2274291DtI.LJFF(this);
                c445900HTt.getClass();
                C445900HTt.LIZ(contextLJFF, "empty_text_template", str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.tex.cov6", "inres2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        O0();
        View view = this.a.getView();
        Context context2 = null;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        if (context instanceof FragmentActivity) {
            View view2 = this.a.getView();
            if (view2 != null) {
                context2 = view2.getContext();
            }
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ViewModelProviders.of((FragmentActivity) context2).get(EffectTextViewModel.class);
        }
        Q0(true);
        KeyboardWatcher keyboardWatcherA0 = A0();
        C1372700liT c1372700liT = (C1372700liT) keyboardWatcherA0.LIZIZ.getValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(c1372700liT.LIZ.getViewTreeObserver(), c1372700liT.LJFF);
        C1372700liT c1372700liT2 = (C1372700liT) keyboardWatcherA0.LIZIZ.getValue();
        c1372700liT2.getClass();
        c1372700liT2.LJ.add(keyboardWatcherA0);
        A0().LIZ(this);
    }

    @Override // X.InterfaceC1372730liW
    public final void LJII(int i) {
        InterfaceC1372670liQ interfaceC1372670liQ = (InterfaceC1372670liQ) this.h.getValue(this, G[4]);
        if (interfaceC1372670liQ != null) {
            interfaceC1372670liQ.Dc0(false);
        }
        this.A.LJFF(i);
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS860S0100000_29(this, 892));
    }

    public final void Q0(boolean z) {
        if (!((ArrayList) this.f13257m).isEmpty()) {
            if (!z) {
                setState(new ALambdaS913S0100000_29(this, 736));
                return;
            }
            return;
        }
        TextTemplateEffectHelper.LJFF((TextTemplateEffectHelper) this.p.getValue(), "cover_text_template", AFLambdaS387S0000000_29.get$arr$(271), new ALambdaS98S0110000_29(this, z, 5));
    }

    @Override // X.InterfaceC1372740liX
    public final void LJIIJJI(int i) {
        if (A0().LIZJ > 200) {
            this.A.LJFF(A0().LIZJ);
            InterfaceC766270Tuw interfaceC766270TuwX0 = x0();
            if (interfaceC766270TuwX0 != null) {
                interfaceC766270TuwX0.lX(CoverExtKt.LJFF(C2274291DtI.LJFF(this), this.A));
            }
            C767190TwQ c767190TwQLIZIZ = CoverExtKt.LIZIZ(C2274291DtI.LJFF(this), getCreationData(), F0().RA(), this.A);
            if (c767190TwQLIZIZ != null) {
                B0().rL(null, c767190TwQLIZIZ, true, null);
            }
        }
    }

    public final void u0(String str) {
        Object next;
        int iIndexOf;
        Iterator it = ((ArrayList) this.f13257m).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Effect) next).getEffectId(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Effect effect = (Effect) next;
        if (effect != null && (iIndexOf = ((ArrayList) this.f13257m).indexOf(effect)) >= 0) {
            this.f13258t = new C1372660liP(effect, "", new ArrayList(), new ArrayList(), N0(effect.getUnzipPath()));
            setState(new ALambdaS43S0001000_29(iIndexOf, 24));
        }
    }

    public static String N0(String str) throws Throwable {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        String asString;
        String asString2;
        try {
            new StringBuilder();
            FileReader fileReader = new FileReader(O.C(str, "/content.json"));
            Throwable th = null;
            try {
                JsonArray asJsonArray = new JsonParser().parse(fileReader).getAsJsonObject().getAsJsonObject("root").getAsJsonArray("children");
                Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                ArrayList arrayList = new ArrayList();
                Iterator<JsonElement> it = asJsonArray.iterator();
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    JsonPrimitive asJsonPrimitive = next.getAsJsonObject().getAsJsonPrimitive("type");
                    if (asJsonPrimitive != null) {
                        asString2 = asJsonPrimitive.getAsString();
                    } else {
                        asString2 = null;
                    }
                    if (Intrinsics.areEqual(asString2, "text")) {
                        arrayList.add(next);
                    }
                }
                boolean z = false;
                JsonObject asJsonObject2 = ((JsonElement) arrayList.get(0)).getAsJsonObject().getAsJsonObject("text_params");
                if (asJsonObject2 != null && (asJsonObject = asJsonObject2.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("text")) != null && (asString = jsonElement.getAsString()) != null) {
                    if (asString.length() > 0) {
                        z = true;
                    }
                    if (z) {
                        CloseableKt.closeFinally(fileReader, null);
                        return asString;
                    }
                }
                CloseableKt.closeFinally(fileReader, null);
                return "";
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.inf.cov.tex.cov6", "gtetemdefstr", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(fileReader, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.tex.cov6", "gtetemdefstr", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // X.InterfaceC1372730liW
    public final void onKeyboardShow(int i) {
        if (this.A.LIZLLL() <= 0) {
            this.A.LJFF(i);
            InterfaceC766270Tuw interfaceC766270TuwX0 = x0();
            if (interfaceC766270TuwX0 != null) {
                interfaceC766270TuwX0.lX(CoverExtKt.LJFF(C2274291DtI.LJFF(this), this.A));
            }
            C767190TwQ c767190TwQLIZIZ = CoverExtKt.LIZIZ(C2274291DtI.LJFF(this), getCreationData(), F0().RA(), this.A);
            if (c767190TwQLIZIZ != null) {
                B0().rL(null, c767190TwQLIZIZ, true, null);
            }
        }
        InterfaceC1372670liQ interfaceC1372670liQ = (InterfaceC1372670liQ) this.h.getValue(this, G[4]);
        if (interfaceC1372670liQ != null) {
            interfaceC1372670liQ.se0(false);
        }
        setState(AFLambdaS387S0000000_29.get$arr$(270));
        if (this.r == null) {
            String string = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f11719a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = C2274291DtI.LJFF(this).getString(R.string.__res_0x7f11719a);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            P0(null, null, string, string2);
        }
    }

    @Override // X.InterfaceC769390Tzy
    public final void wm(boolean z) {
        String effectID;
        String value;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        List<TextContent> textList;
        TextContent textContent;
        C732290ShE c732290ShE2;
        TextTemplateStickerModel textTemplateStickerModel2;
        C733600SjL c733600SjL;
        C734010Sk0 c734010Sk0I0;
        if (((C1372700liT) A0().LIZIZ.getValue()).LIZLLL) {
            C1G59.LJIILIIL(C0S6T.LIZIZ, "CoverTextRootComponent#hideKeyboard");
            hideKeyboard();
            return;
        }
        C1G59.LJIILIIL(C0S6T.LIZIZ, "CoverTextRootComponent#exitEditStatus");
        if (this.r == null) {
            return;
        }
        if (z && Intrinsics.areEqual(this.z, C2274291DtI.LJFF(this).getString(R.string.__res_0x7f11719a)) && (c734010Sk0I0 = I0()) != null) {
            C733600SjL c733600SjL2 = this.r;
            Intrinsics.checkNotNull(c733600SjL2);
            c734010Sk0I0.Cf1(c733600SjL2);
        }
        C733600SjL c733600SjL3 = this.r;
        if (c733600SjL3 != null && c733600SjL3.LJLIL() && (c733600SjL = this.r) != null) {
            c733600SjL.LJLIIL();
        }
        CreationData creationData = getCreationData();
        C733600SjL c733600SjL4 = this.r;
        if (c733600SjL4 != null && (c732290ShE2 = c733600SjL4.L) != null && (textTemplateStickerModel2 = c732290ShE2.LIZIZ) != null) {
            effectID = textTemplateStickerModel2.getEffectID();
        } else {
            effectID = null;
        }
        String str = this.q;
        C733600SjL c733600SjL5 = this.r;
        if (c733600SjL5 != null && (c732290ShE = c733600SjL5.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null && (textList = textTemplateStickerModel.getTextList()) != null && (textContent = (TextContent) CollectionsKt___CollectionsKt.firstOrNull((List) textList)) != null) {
            value = textContent.getValue();
        } else {
            value = null;
        }
        NoteMobUtils.LJIJJLI(creationData, effectID, str, value);
        if (C0T36.LJIIIIZZ().LJIIL(6)) {
            Intrinsics.checkNotNullExpressionValue(C0T36.LJIIIIZZ().LJI(), "getFontList(...)");
            if (!((ArrayList) r1).isEmpty()) {
                C0T36.LJIIIIZZ().LJIJ(6, ((C1371380lgL) ((ArrayList) C0T36.LJIIIIZZ().LJI()).get(0)).LJ);
            }
        }
        this.q = null;
        this.r = null;
        this.f13258t = null;
        this.z = null;
        this.u = null;
        setState(AFLambdaS387S0000000_29.get$arr$(268));
        CoverTextRootScene coverTextRootSceneD0 = D0();
        coverTextRootSceneD0.u = true;
        CoverTextInputView coverTextInputView = coverTextRootSceneD0.f13259m;
        if (coverTextInputView != null) {
            coverTextInputView.setText("");
        }
    }

    @Override // X.InterfaceC769390Tzy
    public final void Yf(C733600SjL sticker) {
        String value;
        int iIndexOf;
        int iIntValue;
        TextStickerEditText.FillMode fillMode;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        C733600SjL c733600SjL = this.r;
        if (c733600SjL != null && Intrinsics.areEqual(c733600SjL.k, sticker.k)) {
            C733600SjL c733600SjL2 = this.r;
            if (c733600SjL2 != null && c733600SjL2.LJLIL()) {
                C1G59.LJIILIIL(C0S6T.LIZIZ, "CoverTextRootComponent#showKeyboard");
                D0().LLJJL(Boolean.TRUE);
                InterfaceC766270Tuw interfaceC766270TuwX0 = x0();
                if (interfaceC766270TuwX0 != null) {
                    interfaceC766270TuwX0.Oj();
                    return;
                }
                return;
            }
            return;
        }
        C1G59.LJIILIIL(C0S6T.LIZIZ, "CoverTextRootComponent#enterEditStatus");
        this.r = sticker;
        this.v.clear();
        this.x.clear();
        this.w.clear();
        TextTemplateStickerModel textTemplateStickerModel = sticker.L.LIZIZ;
        TextContent textContent = (TextContent) CollectionsKt___CollectionsKt.firstOrNull((List) textTemplateStickerModel.getTextList());
        String value2 = null;
        if (textContent != null) {
            value = textContent.getValue();
        } else {
            value = null;
        }
        this.q = value;
        Integer num = textTemplateStickerModel.getTemplateAlignModes().get(0);
        if (num != null) {
            iIndexOf = num.intValue();
        } else {
            iIndexOf = ArraysKt___ArraysKt.indexOf(C744450T2a.LIZIZ, Integer.valueOf(this.A.LIZ.getInt("last_cover_edit_last_align", 2)));
        }
        Integer num2 = textTemplateStickerModel.getTemplateTextColors().get(0);
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = this.A.LIZ.getInt("last_cover_edit_last_color", -1);
        }
        if (textTemplateStickerModel.getTemplateTextModes().get(0) != null) {
            TextStickerEditText.FillMode[] fillModeArr = C744450T2a.LIZ;
            Integer num3 = textTemplateStickerModel.getTemplateTextModes().get(0);
            Intrinsics.checkNotNull(num3);
            fillMode = fillModeArr[num3.intValue()];
        } else {
            fillMode = TextStickerEditText.FillMode.getFillMode(this.A.LIZ());
        }
        if (textTemplateStickerModel.getEffectID().length() > 0) {
            C0T36.LJIIIIZZ().LJIJ(6, "default");
        }
        this.v.put(0, Integer.valueOf(ArraysKt___ArraysKt.indexOf(C744450T2a.LIZ, fillMode)));
        this.x.put(0, Integer.valueOf(iIndexOf));
        this.w.put(0, Integer.valueOf(iIntValue));
        setState(new ALambdaS33S0102000_29(fillMode, iIndexOf, iIntValue, 4));
        CoverTextRootScene coverTextRootSceneD0 = D0();
        TextContent textContent2 = (TextContent) CollectionsKt___CollectionsKt.firstOrNull((List) textTemplateStickerModel.getTextList());
        if (textContent2 != null) {
            value2 = textContent2.getValue();
        }
        coverTextRootSceneD0.u = true;
        CoverTextInputView coverTextInputView = coverTextRootSceneD0.f13259m;
        if (coverTextInputView != null) {
            coverTextInputView.setText(value2);
        }
        String effectID = textTemplateStickerModel.getEffectID();
        if (effectID != null && effectID.length() > 0) {
            String effectID2 = textTemplateStickerModel.getEffectID();
            if (((ArrayList) this.f13257m).isEmpty()) {
                ((ArrayList) this.B).add(new ALambdaS205S1100000_29(this, effectID2, 11));
            } else {
                u0(effectID2);
            }
        }
        NoteMobUtils.LJJIIJ(getCreationData(), textTemplateStickerModel.getEffectID());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverTextRootComponent(ObjectContainer diContainer, C0U9U parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.fcr;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC769370Tzw.class);
        this.e = C680170QfM.LIZIZ(diContainer, C734010Sk0.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC766270Tuw.class);
        this.g = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.h = C680170QfM.LIZIZ(diContainer, InterfaceC1372670liQ.class);
        this.i = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC771440U7v.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 551));
        this.f13257m = new ArrayList();
        C680170QfM.LIZIZ(diContainer, InfiniCoverEditData.class);
        this.n = C680170QfM.LIZ(diContainer, CreationData.class);
        this.o = C680170QfM.LIZ(diContainer, KeyboardWatcher.class);
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 891));
        this.v = new RenamedArrayMap();
        this.w = new RenamedArrayMap();
        this.x = new RenamedArrayMap();
        this.y = new RenamedArrayMap();
        this.A = new C738060SqX();
        this.B = new ArrayList();
        this.C = AFLambdaS327S0000000_29.get$arr$(640);
        this.D = new ALambdaS849S0100000_18(this, 493);
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(642));
        this.F = new ALambdaS860S0100000_29(this, 893);
    }

    public final void t0(Effect effect, String str, List<String> list, List<String> list2) throws Throwable {
        String strN0;
        String str2;
        JsonObject asJsonObject;
        JsonPrimitive asJsonPrimitive;
        String asString;
        InterfaceC679930Qey interfaceC679930Qey;
        InterfaceC679930Qey interfaceC679930Qey2 = this.l;
        if (interfaceC679930Qey2 != null && interfaceC679930Qey2.isShowing() && (interfaceC679930Qey = this.l) != null) {
            interfaceC679930Qey.dismiss();
        }
        if (!Intrinsics.areEqual(this.u, effect)) {
            return;
        }
        String str3 = "";
        if (C762210ToO.LIZ(effect)) {
            String unzipPath = effect.getUnzipPath();
            try {
                new StringBuilder();
                FileReader fileReader = new FileReader(O.C(unzipPath, "/content.json"));
                try {
                    JsonArray asJsonArray = new JsonParser().parse(fileReader).getAsJsonObject().getAsJsonArray("children");
                    Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                    ArrayList arrayList = new ArrayList();
                    Iterator<JsonElement> it = asJsonArray.iterator();
                    while (it.hasNext()) {
                        JsonElement next = it.next();
                        JsonPrimitive asJsonPrimitive2 = next.getAsJsonObject().getAsJsonPrimitive("type");
                        if (asJsonPrimitive2 != null) {
                            asString = asJsonPrimitive2.getAsString();
                        } else {
                            asString = null;
                        }
                        if (Intrinsics.areEqual(asString, "text")) {
                            arrayList.add(next);
                        }
                    }
                    JsonObject asJsonObject2 = ((JsonElement) arrayList.get(0)).getAsJsonObject().getAsJsonObject("text_params");
                    if (asJsonObject2 != null && (asJsonObject = asJsonObject2.getAsJsonObject("richText")) != null && (asJsonPrimitive = asJsonObject.getAsJsonPrimitive("text")) != null && (strN0 = asJsonPrimitive.getAsString()) != null) {
                        if (strN0.length() > 0) {
                            CloseableKt.closeFinally(fileReader, null);
                        }
                    }
                    CloseableKt.closeFinally(fileReader, null);
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.cov.tex.cov6", "getNewTextTemplateDefaultString", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            th = th2;
                            CloseableKt.closeFinally(fileReader, th);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th = null;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.cov.tex.cov6", "getNewTextTemplateDefaultString", "java/lang/Exception", ProfileManager.VERSION);
            }
            strN0 = "";
        } else {
            strN0 = N0(effect.getUnzipPath());
        }
        C1372660liP c1372660liP = this.f13258t;
        if (c1372660liP != null) {
            str2 = c1372660liP.LJ;
        } else {
            str2 = null;
        }
        this.f13258t = new C1372660liP(effect, str, list, list2, strN0);
        if (this.r == null) {
            CoverTextRootScene coverTextRootSceneD0 = D0();
            coverTextRootSceneD0.u = false;
            CoverTextInputView coverTextInputView = coverTextRootSceneD0.f13259m;
            if (coverTextInputView != null) {
                coverTextInputView.setText(strN0);
                return;
            }
            return;
        }
        C734010Sk0 c734010Sk0I0 = I0();
        if (c734010Sk0I0 != null) {
            C733600SjL c733600SjL = this.r;
            Intrinsics.checkNotNull(c733600SjL);
            c734010Sk0I0.Cf1(c733600SjL);
        }
        this.s = this.r;
        this.r = null;
        if (!Intrinsics.areEqual(this.z, str2) && !Intrinsics.areEqual(this.z, C2274291DtI.LJFF(this).getString(R.string.__res_0x7f11719a))) {
            String str4 = this.z;
            if (str4 == null) {
                str4 = "";
            } else {
                str3 = str4;
            }
            P0(null, null, str4, str3);
            return;
        }
        CoverTextRootScene coverTextRootSceneD02 = D0();
        coverTextRootSceneD02.u = false;
        CoverTextInputView coverTextInputView2 = coverTextRootSceneD02.f13259m;
        if (coverTextInputView2 == null) {
            return;
        }
        coverTextInputView2.setText(strN0);
    }

    public final void P0(Integer num, Integer num2, String str, String str2) {
        String path;
        ViewGroup viewGroupLJIJJ;
        Boolean boolValueOf;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        C1372660liP c1372660liP;
        Effect effect;
        TextTemplateStickerRenderV2 textTemplateStickerRenderV2;
        C734700Sl7 c734700Sl7LJJIII;
        C733600SjL c733600SjL;
        TextTemplateStickerRenderV2 textTemplateStickerRenderV22;
        ViewGroup viewGroupLJIJJ2;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        InterfaceC733950Sju interfaceC733950SjuXw02;
        InterfaceC733950Sju interfaceC733950SjuXw03;
        TextTemplateStickerRenderV2 textTemplateStickerRenderV23;
        int iIntValue;
        int iIntValue2;
        InterfaceC733950Sju interfaceC733950SjuXw04;
        C734710Sl8 c734710Sl8LJJIIZI;
        InterfaceC733950Sju interfaceC733950SjuXw05;
        C734710Sl8 c734710Sl8LJJIIZI2;
        Effect effect2;
        TextTemplateStickerRenderV2 textTemplateStickerRenderV24;
        TextTemplateStickerModel textTemplateStickerModel2;
        boolean zLIZ;
        Effect effect3;
        C733600SjL c733600SjLS0;
        C733600SjL c733600SjL2 = this.r;
        if (c733600SjL2 == null) {
            TextTemplateStickerModel textTemplateStickerModel3 = new TextTemplateStickerModel(-1, UUID.randomUUID().toString(), 0.0f, 0.0f, 0.0f, 0.0f, "", "", "", new ArrayList(), new ArrayList(), 0, new ArrayList(), false, -1, "", null, 0, null, null, new ArrayList(), null, new String[0], null, false, null, null, null, null, null, null, false, false, 0, 0, new ArrayList(), "", 1.0f, 0L, 0, false, false, null, null, false, null, null, null, false, null, false, true);
            if (this.f13258t != null) {
                int iIndexOf = ArraysKt___ArraysKt.indexOf((int[]) C744450T2a.LIZIZ, 2);
                TextStickerEditText.FillMode fillMode = TextStickerEditText.FillMode.MODE_TEXT_COLOR;
                this.v.put(0, Integer.valueOf(ArraysKt___ArraysKt.indexOf(C744450T2a.LIZ, fillMode)));
                this.x.put(0, Integer.valueOf(iIndexOf));
                this.w.put(0, -1);
                this.y.clear();
                C0T36.LJIIIIZZ().LJIJ(6, "default");
                setState(new ALambdaS33S0102000_29(fillMode, iIndexOf, -1, 6));
                textTemplateStickerModel3.setTextSticker(false);
                List<String> dependResIDList = textTemplateStickerModel3.getDependResIDList();
                C1372660liP c1372660liP2 = this.f13258t;
                Intrinsics.checkNotNull(c1372660liP2);
                dependResIDList.addAll(c1372660liP2.LIZJ);
                List<String> dependResPathList = textTemplateStickerModel3.getDependResPathList();
                C1372660liP c1372660liP3 = this.f13258t;
                Intrinsics.checkNotNull(c1372660liP3);
                dependResPathList.addAll(c1372660liP3.LIZLLL);
                C1372660liP c1372660liP4 = this.f13258t;
                Intrinsics.checkNotNull(c1372660liP4);
                textTemplateStickerModel3.setPath(c1372660liP4.LIZ.getUnzipPath());
                C1372660liP c1372660liP5 = this.f13258t;
                Intrinsics.checkNotNull(c1372660liP5);
                textTemplateStickerModel3.setEffectID(c1372660liP5.LIZ.getEffectId());
                textTemplateStickerModel3.getTextList().add(new TextContent(0, str, 0.0f, 0.0f, CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)), null, 0.0f, 0.0f, 0, 0, false, null, null, null));
                C1372660liP c1372660liP6 = this.f13258t;
                Intrinsics.checkNotNull(c1372660liP6);
                textTemplateStickerModel3.setUseNewTextTemplate(C762210ToO.LIZ(c1372660liP6.LIZ));
            } else {
                O0();
                textTemplateStickerModel3.setPath(H);
                textTemplateStickerModel3.setTextSticker(true);
                textTemplateStickerModel3.getTemplateTextModes().putAll(this.v);
                textTemplateStickerModel3.getTemplateTextColors().putAll(this.w);
                textTemplateStickerModel3.getTemplateAlignModes().putAll(this.x);
                if (!this.y.isEmpty()) {
                    textTemplateStickerModel3.getTemplateFontTypes().putAll(this.y);
                }
                textTemplateStickerModel3.getTextList().add(new TextContent(0, str2, 0.0f, 0.0f, CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)), null, 0.0f, 0.0f, 0, 0, false, null, null, null));
                C1372660liP c1372660liP7 = this.f13258t;
                if (c1372660liP7 != null && (effect3 = c1372660liP7.LIZ) != null) {
                    zLIZ = C762210ToO.LIZ(effect3);
                } else {
                    zLIZ = false;
                }
                textTemplateStickerModel3.setUseNewTextTemplate(zLIZ);
            }
            C733600SjL c733600SjL3 = this.s;
            if (c733600SjL3 != null) {
                textTemplateStickerModel3.setOffsetX(c733600SjL3.L.LIZIZ.getOffsetX());
                textTemplateStickerModel3.setOffsetY(c733600SjL3.L.LIZIZ.getOffsetY());
                textTemplateStickerModel3.setScale(c733600SjL3.L.LIZIZ.getScale());
                textTemplateStickerModel3.setRotation(c733600SjL3.L.LIZIZ.getRotation());
            }
            C734010Sk0 c734010Sk0I0 = I0();
            if (c734010Sk0I0 != null) {
                c733600SjLS0 = c734010Sk0I0.s0(textTemplateStickerModel3);
            } else {
                c733600SjLS0 = null;
            }
            this.r = c733600SjLS0;
            NoticeSessionUtilsKt.LJ(45L, new ALambdaS848S0100000_17(this, 550));
        } else {
            C732290ShE c732290ShE2 = c733600SjL2.L;
            if (c732290ShE2 != null && (textTemplateStickerModel2 = c732290ShE2.LIZIZ) != null) {
                path = textTemplateStickerModel2.getPath();
            } else {
                path = null;
            }
            if (Intrinsics.areEqual(path, H)) {
                C734010Sk0 c734010Sk0I02 = I0();
                if (c734010Sk0I02 != null) {
                    C733600SjL c733600SjL4 = this.r;
                    Intrinsics.checkNotNull(c733600SjL4);
                    viewGroupLJIJJ = null;
                    c734010Sk0I02.u0(c733600SjL4, str2, null, null);
                } else {
                    viewGroupLJIJJ = null;
                }
            } else {
                viewGroupLJIJJ = null;
                C733600SjL c733600SjL5 = this.r;
                if (c733600SjL5 != null && (c732290ShE = c733600SjL5.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null) {
                    boolValueOf = Boolean.valueOf(textTemplateStickerModel.isUseNewTextTemplate());
                } else {
                    boolValueOf = null;
                }
                if (C759160TjT.LIZLLL(boolValueOf)) {
                    C734010Sk0 c734010Sk0I03 = I0();
                    if (c734010Sk0I03 != null) {
                        C733600SjL c733600SjL6 = this.r;
                        Intrinsics.checkNotNull(c733600SjL6);
                        c734010Sk0I03.u0(c733600SjL6, str, num, num2);
                    }
                } else {
                    C734010Sk0 c734010Sk0I04 = I0();
                    if (c734010Sk0I04 != null) {
                        C733600SjL c733600SjL7 = this.r;
                        Intrinsics.checkNotNull(c733600SjL7);
                        c734010Sk0I04.u0(c733600SjL7, str, null, null);
                    }
                }
            }
            C733600SjL c733600SjL8 = this.r;
            if ((c733600SjL8 != null && CoverExtKt.LJIIL(c733600SjL8)) || ((c1372660liP = this.f13258t) != null && (effect = c1372660liP.LIZ) != null && C762210ToO.LIZ(effect))) {
                C1372660liP c1372660liP8 = this.f13258t;
                if (c1372660liP8 != null && (effect2 = c1372660liP8.LIZ) != null && C762210ToO.LIZ(effect2)) {
                    C733600SjL c733600SjL9 = this.r;
                    if (c733600SjL9 != null && (textTemplateStickerRenderV24 = c733600SjL9.L0) != null) {
                        textTemplateStickerRenderV24.LJJIIZ(AFLambdaS327S0000000_29.get$arr$(641));
                    }
                } else {
                    if (C0S4R.LIZ()) {
                        C733600SjL c733600SjL10 = this.r;
                        if (c733600SjL10 != null && (textTemplateStickerRenderV23 = c733600SjL10.L0) != null) {
                            InterfaceC732660Shp editStickerServiceApi = z0().hf0().getEditStickerServiceApi();
                            if (editStickerServiceApi != null && (interfaceC733950SjuXw05 = editStickerServiceApi.Xw0()) != null && (c734710Sl8LJJIIZI2 = interfaceC733950SjuXw05.LJJIIZI()) != null) {
                                iIntValue = c734710Sl8LJJIIZI2.LIZJ();
                            } else {
                                iIntValue = E0().getFirst().intValue();
                            }
                            InterfaceC732660Shp editStickerServiceApi2 = z0().hf0().getEditStickerServiceApi();
                            if (editStickerServiceApi2 != null && (interfaceC733950SjuXw04 = editStickerServiceApi2.Xw0()) != null && (c734710Sl8LJJIIZI = interfaceC733950SjuXw04.LJJIIZI()) != null) {
                                iIntValue2 = c734710Sl8LJJIIZI.LIZ();
                            } else {
                                iIntValue2 = E0().getSecond().intValue();
                            }
                            textTemplateStickerRenderV23.LJJIIJ(iIntValue, iIntValue2, E0(), TextTemplateStickerTransformOpt.LIZ(), false);
                        }
                        InterfaceC732660Shp editStickerServiceApi3 = z0().hf0().getEditStickerServiceApi();
                        if (editStickerServiceApi3 != null && (interfaceC733950SjuXw03 = editStickerServiceApi3.Xw0()) != null) {
                            interfaceC733950SjuXw03.LJJJ(this.r);
                        }
                    }
                    if (!C0S4R.LIZ() && (c733600SjL = this.r) != null && (textTemplateStickerRenderV22 = c733600SjL.L0) != null) {
                        C736350Snm c736350Snm = C736350Snm.LIZ;
                        InterfaceC732660Shp editStickerServiceApi4 = z0().hf0().getEditStickerServiceApi();
                        if (editStickerServiceApi4 != null && (interfaceC733950SjuXw02 = editStickerServiceApi4.Xw0()) != null) {
                            viewGroupLJIJJ2 = interfaceC733950SjuXw02.LJIJJ();
                        } else {
                            viewGroupLJIJJ2 = viewGroupLJIJJ;
                        }
                        c736350Snm.getClass();
                        int iLJ = C736350Snm.LJ(viewGroupLJIJJ2);
                        InterfaceC732660Shp editStickerServiceApi5 = z0().hf0().getEditStickerServiceApi();
                        if (editStickerServiceApi5 != null && (interfaceC733950SjuXw0 = editStickerServiceApi5.Xw0()) != null) {
                            viewGroupLJIJJ = interfaceC733950SjuXw0.LJIJJ();
                        }
                        textTemplateStickerRenderV22.LJJIIJ(iLJ, C736350Snm.LIZJ(viewGroupLJIJJ), E0(), TextTemplateStickerTransformOpt.LIZ(), false);
                    }
                    C733600SjL c733600SjL11 = this.r;
                    if (c733600SjL11 != null && (textTemplateStickerRenderV2 = c733600SjL11.L0) != null && (c734700Sl7LJJIII = textTemplateStickerRenderV2.LJJIII()) != null) {
                        c734700Sl7LJJIII.invalidate();
                    }
                }
            }
        }
        this.z = str;
    }
}
