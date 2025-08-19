package com.ss.android.ugc.aweme.sticker.text2.edit.adveditor;

import X.AbstractC2274651Dts;
import X.C02JH;
import X.C0GR3;
import X.C0T2M;
import X.C0T36;
import X.C1363400lTT;
import X.C680150QfK;
import X.C680170QfM;
import X.C689040Qtf;
import X.C692300Qyv;
import X.C727410SYm;
import X.C734390Skc;
import X.C734680Sl5;
import X.C734690Sl6;
import X.C737920SqJ;
import X.C738060SqX;
import X.C738080SqZ;
import X.C739650St6;
import X.C740220Su1;
import X.InterfaceC1363420lTV;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC734470Skk;
import X.InterfaceC738070SqY;
import Y.AObjectS287S0100000_17;
import android.os.SystemClock;
import android.view.KeyEvent;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerAbilityApi;
import com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.ADVEditorTextStickerEditorComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.ugc.android.editor.core.listener.ActionType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS13S0300100_17;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS32S0001000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ADVEditorTextStickerEditorComponent extends UISlotComponent<ADVEditorTextStickerEditorApi, ADVEditorTextStickerEditorScene, C738080SqZ, C739650St6> implements InterfaceC1882870yzK, ADVEditorTextStickerEditorApi, InterfaceC680210QfQ, InterfaceC1363420lTV, C0GR3 {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer a;
    public final Lazy b;
    public TextStickerV2 c;
    public boolean d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C738060SqX g;
    public final Lazy h;
    public int i;
    public final Lazy j;
    public C734680Sl5 k;
    public C740220Su1 l;

    /* renamed from: m, reason: collision with root package name */
    public C740220Su1 f12832m;
    public final String n;
    public final Function0<ADVEditorTextStickerEditorScene> o;
    public final Function0<C738080SqZ> p;
    public final Function0<C739650St6> q;
    public final C692300Qyv<Boolean> r;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C738080SqZ> getDefaultStates() {
        return this.p;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.n;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C739650St6> getSceneActions() {
        return this.q;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<ADVEditorTextStickerEditorScene> getSceneInstance() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi
    public final C692300Qyv isShowing() {
        return this.r;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((C1363400lTT) this.h.getValue()).LIZ();
    }

    public final EditStickerAdaptApi s0() {
        return (EditStickerAdaptApi) this.e.getValue(this, s[0]);
    }

    public final ADVEditorTextStickerEditorScene t0() {
        return (ADVEditorTextStickerEditorScene) this.b.getValue();
    }

    public final ADVEditorTextStickerAbilityApi u0() {
        return (ADVEditorTextStickerAbilityApi) this.f.getValue(this, s[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ADVEditorTextStickerEditorComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ADVEditorTextStickerEditorComponent.class, "textStickerEditAbilityApi", "getTextStickerEditAbilityApi()Lcom/ss/android/ugc/aweme/sticker/ADVEditorTextStickerAbilityApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C689040Qtf<Boolean> c689040QtfLIZ;
        super.onCreate();
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = s0().jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null && (c689040QtfLIZ = interfaceC738070SqYLJIIIIZZ.LIZ()) != null) {
            c689040QtfLIZ.observe(this, new AObjectS287S0100000_17(this, 44));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0Sp9] */
    public final Pair<Boolean, String> x0() {
        boolean z;
        String stickerNleUuid;
        final ActionType actionType;
        C734680Sl5 c734680Sl5;
        List<String> list;
        TextStickerV2 textStickerV2 = this.c;
        if (textStickerV2 != null) {
            final C734680Sl5 c734680Sl5LLJJIJIIJIL = t0().LLJJIJIIJIL();
            final C740220Su1 c740220Su1LIZ = C727410SYm.LIZ(textStickerV2);
            z = true;
            if (c734680Sl5LLJJIJIIJIL != null && c734680Sl5LLJJIJIIJIL.LJ) {
                if (this.d) {
                    actionType = ActionType.ADD_TEXT_STICKER;
                } else {
                    actionType = ActionType.EDIT_TEXT_STICKER;
                }
                String str = c734680Sl5LLJJIJIIJIL.LIZJ.LIZ;
                if (str != null) {
                    C0T36.LJIIIIZZ().LJIILL(str);
                    C738060SqX c738060SqX = this.g;
                    c738060SqX.getClass();
                    c738060SqX.LIZ.storeString("last_selected_font_type_edit", str);
                }
                Integer numValueOf = Integer.valueOf(c734680Sl5LLJJIJIIJIL.LIZIZ.LIZIZ);
                int[] CIRCLE_COLOR_ARY = ColorSelectLayout.j;
                Intrinsics.checkNotNullExpressionValue(CIRCLE_COLOR_ARY, "CIRCLE_COLOR_ARY");
                if (ArraysKt___ArraysKt.contains(CIRCLE_COLOR_ARY, numValueOf.intValue())) {
                    this.g.LIZ.storeInt("last_selected_font_color_edit", numValueOf.intValue());
                }
                TextStickerEditText.FillMode fillMode = c734680Sl5LLJJIJIIJIL.LIZIZ.LIZ;
                if (fillMode != TextStickerEditText.FillMode.MODE_TEXT_NONE && fillMode != null) {
                    this.g.LIZ.storeInt("last_selected_font_shade_edit", fillMode.getFlag());
                }
                Integer numValueOf2 = Integer.valueOf(c734680Sl5LLJJIJIIJIL.LIZIZ.LIZJ);
                if (numValueOf2.intValue() != 0) {
                    this.g.LIZ.storeInt("last_selected_font_align_edit", numValueOf2.intValue());
                }
                u0().ap0(textStickerV2, c734680Sl5LLJJIJIIJIL);
                if (!textStickerV2.LLIILII().LIZIZ.getHasReadTextAudio() || ((c734680Sl5 = this.k) != null && (list = c734680Sl5.LIZ) != null && C02JH.LIZ(list, c734680Sl5LLJJIJIIJIL.LIZ))) {
                    z0(c740220Su1LIZ, c734680Sl5LLJJIJIIJIL, this, actionType);
                } else {
                    u0().Qp(textStickerV2, new InterfaceC734470Skk() { // from class: X.0Sp9
                        @Override // X.InterfaceC734470Skk
                        public final void onCancel() {
                            ADVEditorTextStickerEditorComponent aDVEditorTextStickerEditorComponent = this;
                            ADVEditorTextStickerEditorComponent.z0(c740220Su1LIZ, c734680Sl5LLJJIJIIJIL, aDVEditorTextStickerEditorComponent, actionType);
                        }

                        @Override // X.InterfaceC734470Skk
                        public final void onFail() {
                            ADVEditorTextStickerEditorComponent aDVEditorTextStickerEditorComponent = this;
                            ADVEditorTextStickerEditorComponent.z0(c740220Su1LIZ, c734680Sl5LLJJIJIIJIL, aDVEditorTextStickerEditorComponent, actionType);
                        }

                        @Override // X.InterfaceC734470Skk
                        public final void onSuccess() {
                            ADVEditorTextStickerEditorComponent aDVEditorTextStickerEditorComponent = this;
                            ADVEditorTextStickerEditorComponent.z0(c740220Su1LIZ, c734680Sl5LLJJIJIIJIL, aDVEditorTextStickerEditorComponent, actionType);
                        }
                    });
                }
            } else {
                ActionType actionType2 = ActionType.DELETE_TEXT_STICKER;
                u0().aq(ADVEditorTextStickerAbilityApi.RemoveStickerFrom.CLEAN_INPUT, textStickerV2, false);
                z0(c740220Su1LIZ, c734680Sl5LLJJIJIIJIL, this, actionType2);
                z = false;
            }
            stickerNleUuid = textStickerV2.LLIILII().LIZIZ.getStickerNleUuid();
            textStickerV2.G = false;
            textStickerV2.LLIIJI(false);
        } else {
            z = false;
            stickerNleUuid = null;
        }
        this.c = null;
        this.d = false;
        return TuplesKt.to(Boolean.valueOf(z), stickerNleUuid);
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi
    public final boolean IA0(TextStickerV2 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return Intrinsics.areEqual(this.c, sticker);
    }

    public static C734680Sl5 A0(C734680Sl5 c734680Sl5) {
        List text = CollectionsKt__CollectionsJVMKt.listOf("输入文字");
        C734390Skc textStyle = c734680Sl5.LIZIZ;
        C734690Sl6 fontStyle = c734680Sl5.LIZJ;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(textStyle, "textStyle");
        Intrinsics.checkNotNullParameter(fontStyle, "fontStyle");
        return new C734680Sl5(text, textStyle, fontStyle, true);
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi
    public final void iF0(TextStickerV2 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (IA0(sticker)) {
            this.c = null;
            Tu0(ADVEditorTextStickerEditorApi.HideEditorFrom.DELETE_STICKER);
        }
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardShow(int i) {
        this.i = i;
        if (!this.r.getValue().booleanValue()) {
            return;
        }
        setState(new ALambdaS32S0001000_17(i, 3));
        this.g.LJFF(i);
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi
    public final void Gs0(TextStickerV2 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = s0().jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null && interfaceC738070SqYLJIIIIZZ.LIZIZ() && !sticker.LLIILII().LIZIZ.isPlaceholder()) {
            this.f12832m = C727410SYm.LIZ(sticker);
        }
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardHide(int i) {
        String str;
        C0T2M c0t2m;
        this.i = 0;
        if (!this.r.getValue().booleanValue()) {
            return;
        }
        SimplePager simplePager = t0().q;
        if (simplePager == null || (c0t2m = simplePager.LIZJ) == null || (str = c0t2m.LIZ) == null) {
            str = "";
        }
        if (Intrinsics.areEqual(str, "PAGE_TAG_KEYBOARD")) {
            Tu0(ADVEditorTextStickerEditorApi.HideEditorFrom.KEYBOARD_HIDE);
        }
    }

    @Override // X.InterfaceC1363420lTV
    public final void keyBoardModify(int i) {
        this.i += i;
        if (!this.r.getValue().booleanValue()) {
            return;
        }
        setState(new ALambdaS901S0100000_17(this, 230));
        this.g.LJFF(this.i);
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi
    public final void Tu0(ADVEditorTextStickerEditorApi.HideEditorFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (!this.r.getValue().booleanValue()) {
            return;
        }
        this.r.LJFF(Boolean.FALSE);
        Pair<Boolean, String> pairX0 = x0();
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = s0().jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null) {
            if (pairX0.getFirst().booleanValue()) {
                interfaceC738070SqYLJIIIIZZ.Hc(pairX0.getSecond());
            } else {
                interfaceC738070SqYLJIIIIZZ.f0();
                interfaceC738070SqYLJIIIIZZ.Ji();
            }
        }
        this.k = null;
        this.l = null;
        hide();
        s0().jy().LIZIZ().LJJIJIIJIL(this);
        ((C1363400lTT) this.h.getValue()).LIZIZ(null);
        VideoEditPageMobHelper.LJIIZILJ(from, s0().jy().LIZLLL());
    }

    @Override // X.C0GR3
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && this.r.getValue().booleanValue()) {
            Tu0(ADVEditorTextStickerEditorApi.HideEditorFrom.CLICK_BACK);
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADVEditorTextStickerEditorComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(173));
        this.e = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.f = C680170QfM.LIZ(diContainer, ADVEditorTextStickerAbilityApi.class);
        this.g = new C738060SqX();
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 271));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 272));
        this.n = "ADVEditorTextStickerEditorComponent";
        this.o = new ALambdaS848S0100000_17(this, 275);
        this.p = new ALambdaS848S0100000_17(this, 270);
        this.q = new ALambdaS848S0100000_17(this, 274);
        this.r = new C692300Qyv<>(Boolean.FALSE);
    }

    public static final void z0(C740220Su1 c740220Su1, C734680Sl5 c734680Sl5, ADVEditorTextStickerEditorComponent aDVEditorTextStickerEditorComponent, ActionType actionType) {
        C740220Su1 c740220Su12;
        C734680Sl5 c734680Sl52 = aDVEditorTextStickerEditorComponent.k;
        if (c734680Sl52 != null && c734680Sl52.equals(c734680Sl5) && (c740220Su12 = aDVEditorTextStickerEditorComponent.l) != null && c740220Su12.equals(c740220Su1)) {
            return;
        }
        aDVEditorTextStickerEditorComponent.s0().jy().getEditor().LJIIIZ(null, null, actionType.getNameId());
    }

    @Override // com.ss.android.ugc.aweme.sticker.ADVEditorTextStickerEditorApi
    public final void h81(ADVEditorTextStickerEditorApi.ShowEditorFrom from, C737920SqJ mobParams, TextStickerV2 textStickerV2, String str) {
        TextStickerV2 textStickerV2YV0;
        boolean z;
        C740220Su1 c740220Su1LIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        if (!u0().He0(true)) {
            return;
        }
        TextStickerV2 textStickerV22 = this.c;
        if (textStickerV22 != null && Intrinsics.areEqual(textStickerV22, textStickerV2)) {
            return;
        }
        if (this.c != null) {
            x0();
        }
        if (textStickerV2 == null) {
            textStickerV2YV0 = u0().yV0(A0(u0().ha0(null)), this.f12832m);
        } else {
            textStickerV2YV0 = textStickerV2;
        }
        this.c = textStickerV2YV0;
        if (textStickerV2YV0 == null) {
            return;
        }
        textStickerV2YV0.G = true;
        textStickerV2YV0.LLIIJI(false);
        if (textStickerV2 == null) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        if (textStickerV2 != null) {
            u0().fD0(textStickerV2.LLIILII().LIZIZ);
        }
        setState(new ALambdaS142S1100000_17(this, str, 29));
        InterfaceC738070SqY interfaceC738070SqYLJIIIIZZ = s0().jy().LJIIIIZZ();
        if (interfaceC738070SqYLJIIIIZZ != null) {
            TextStickerV2 textStickerV23 = this.c;
            if (textStickerV23 != null) {
                Intrinsics.checkNotNull(textStickerV23);
                interfaceC738070SqYLJIIIIZZ.h2(textStickerV23);
            }
            interfaceC738070SqYLJIIIIZZ.pause();
        }
        this.r.LJFF(Boolean.TRUE);
        show();
        this.k = t0().LLJJIJIIJIL();
        TextStickerV2 textStickerV24 = this.c;
        if (textStickerV24 != null) {
            c740220Su1LIZ = C727410SYm.LIZ(textStickerV24);
        } else {
            c740220Su1LIZ = null;
        }
        this.l = c740220Su1LIZ;
        s0().jy().LIZIZ().LJJLIL(this);
        ((C1363400lTT) this.h.getValue()).LIZIZ(this);
        IEditDataDelegate iEditDataDelegateLIZLLL = s0().jy().LIZLLL();
        if (textStickerV2 == null) {
            from = null;
        }
        VideoEditPageMobHelper.LJIJJ(from, iEditDataDelegateLIZLLL);
        CreativeMonitorExperiment.LJII("tool_performance_text_editor_enter", new ALambdaS13S0300100_17(SystemClock.elapsedRealtime(), mobParams, textStickerV2, s0().jy().LIZLLL(), 1));
    }
}
