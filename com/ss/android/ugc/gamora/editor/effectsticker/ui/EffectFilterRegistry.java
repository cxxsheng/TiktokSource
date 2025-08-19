package com.ss.android.ugc.gamora.editor.effectsticker.ui;

import X.C0RQX;
import X.C699860RQn;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EffectFilterRegistry {
    public final List<String> LIZ;
    public final List<FilterLogic> LIZIZ;
    public final EditInsertPropConfig LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public static abstract class FilterLogic {
        public final Function1<Effect, Boolean> LIZ;

        public FilterLogic() {
            throw null;
        }

        public Function1<Effect, Boolean> LIZ() {
            return this.LIZ;
        }

        public static final class AIGCSticker extends FilterLogic {
            public static final AIGCSticker LIZIZ = new AIGCSticker();

            public AIGCSticker() {
                super("AIGC", AnonymousClass1.INSTANCE);
            }

            /* renamed from: com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry$FilterLogic$AIGCSticker$1, reason: invalid class name */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1, C0RQX.class, "isAICreationProp", "isAICreationProp(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Effect effect) {
                    return Boolean.valueOf(C0RQX.LJIIIZ(effect));
                }
            }
        }

        public static final class AR extends FilterLogic {
            public static final AR LIZIZ = new AR();

            public AR() {
                super("AR", AnonymousClass1.INSTANCE);
            }

            /* renamed from: com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry$FilterLogic$AR$1, reason: invalid class name */
            /* loaded from: classes9.dex */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1, C0RQX.class, "isARSticker", "isARSticker(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Effect effect) {
                    return Boolean.valueOf(C0RQX.LJIIL(effect));
                }
            }
        }

        public static final class ARCore extends FilterLogic {
            public static final ARCore LIZIZ = new ARCore();

            public ARCore() {
                super("ARCore", AnonymousClass1.INSTANCE);
            }

            /* renamed from: com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry$FilterLogic$ARCore$1, reason: invalid class name */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1, C0RQX.class, "isARCoreSticker", "isARCoreSticker(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Effect effect) {
                    boolean zContains;
                    if (!C0RQX.LJIIL(effect)) {
                        zContains = false;
                    } else {
                        zContains = effect.getTypes().contains("ARCore");
                    }
                    return Boolean.valueOf(zContains);
                }
            }
        }

        public static final class Business extends FilterLogic {
            public static final Business LIZIZ = new Business();

            public Business() {
                super("Business", AnonymousClass1.INSTANCE);
            }

            /* renamed from: com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry$FilterLogic$Business$1, reason: invalid class name */
            /* loaded from: classes9.dex */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1, C0RQX.class, "isBusinessSticker", "isBusinessSticker(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
                }

                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Boolean invoke(com.ss.android.ugc.effectmanager.effect.model.Effect r7) {
                    /*
                        r6 = this;
                        r5 = 0
                        if (r7 == 0) goto L2f
                        boolean r0 = r7.isBusiness()
                        r3 = 1
                        if (r0 != 0) goto L21
                        com.google.gson.Gson r2 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L23
                        r2.<init>()     // Catch: java.lang.Exception -> L23
                        java.lang.String r1 = r7.getExtra()     // Catch: java.lang.Exception -> L23
                        java.lang.Class<com.ss.android.ugc.aweme.sticker.model.FaceStickerCommerceBean> r0 = com.ss.android.ugc.aweme.sticker.model.FaceStickerCommerceBean.class
                        java.lang.Object r0 = r2.fromJson(r1, r0)     // Catch: java.lang.Exception -> L23
                        com.ss.android.ugc.aweme.sticker.model.FaceStickerCommerceBean r0 = (com.ss.android.ugc.aweme.sticker.model.FaceStickerCommerceBean) r0     // Catch: java.lang.Exception -> L23
                        int r0 = r0.LIZJ()     // Catch: java.lang.Exception -> L23
                        if (r3 != r0) goto L2f
                    L21:
                        r5 = 1
                        goto L2f
                    L23:
                        r4 = move-exception
                        java.lang.String r3 = "c.s.a.u.aw.st.ut.sti6"
                        java.lang.String r2 = "isbussti"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    L2f:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry.FilterLogic.Business.AnonymousClass1.invoke(com.ss.android.ugc.effectmanager.effect.model.Effect):java.lang.Boolean");
                }
            }
        }

        public static final class DiyCustomized extends FilterLogic {
            public static final DiyCustomized LIZIZ = new DiyCustomized();

            public DiyCustomized() {
                super("DiyCustomized", AnonymousClass1.INSTANCE);
            }

            /* renamed from: com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry$FilterLogic$DiyCustomized$1, reason: invalid class name */
            /* loaded from: classes2.dex */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1, C0RQX.class, "isDiyCustomizedProp", "isDiyCustomizedProp(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Effect effect) {
                    return Boolean.valueOf(C0RQX.LJIJI(effect));
                }
            }
        }

        public static final class DiyTemplateProp extends FilterLogic {
            public static final DiyTemplateProp LIZIZ = new DiyTemplateProp();

            public DiyTemplateProp() {
                super("DiyTemplateProp", AnonymousClass1.INSTANCE);
            }

            /* renamed from: com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry$FilterLogic$DiyTemplateProp$1, reason: invalid class name */
            /* loaded from: classes2.dex */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1, C0RQX.class, "isDiyTemplateProp", "isDiyTemplateProp(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Effect effect) {
                    return Boolean.valueOf(C0RQX.LJIJJLI(effect));
                }
            }
        }

        public static final class EditUnusable extends FilterLogic {
            public static final EditUnusable LIZIZ = new EditUnusable();

            public EditUnusable() {
                super("EditUnusable", AnonymousClass1.INSTANCE);
            }

            /* renamed from: com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry$FilterLogic$EditUnusable$1, reason: invalid class name */
            /* loaded from: classes2.dex */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1, C0RQX.class, "isEditUnusableSticker", "isEditUnusableSticker(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Effect effect) {
                    boolean zLJIIZILJ;
                    if (effect != null && !TextUtils.isEmpty(effect.getLabels())) {
                        zLJIIZILJ = C699860RQn.LJIIZILJ(effect.getLabels(), "2989");
                    } else {
                        zLJIIZILJ = false;
                    }
                    return Boolean.valueOf(zLJIIZILJ);
                }
            }
        }

        public static final class Game extends FilterLogic {
            public static final Game LIZIZ = new Game();

            public Game() {
                super("Game", AnonymousClass1.INSTANCE);
            }

            /* renamed from: com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry$FilterLogic$Game$1, reason: invalid class name */
            /* loaded from: classes9.dex */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1, C0RQX.class, "isGameSticker", "isGameSticker(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Effect effect) {
                    return Boolean.valueOf(C699860RQn.LJIIJJI(effect));
                }
            }
        }

        public static final class GreenScreen extends FilterLogic {
            public static final GreenScreen LIZIZ = new GreenScreen();

            public GreenScreen() {
                super("GreenScreen", AnonymousClass1.INSTANCE);
            }

            /* renamed from: com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry$FilterLogic$GreenScreen$1, reason: invalid class name */
            /* loaded from: classes9.dex */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1, C0RQX.class, "isGreenScreen", "isGreenScreen(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Effect effect) {
                    return Boolean.valueOf(C0RQX.LJJIJIL(effect, "GreenScreen"));
                }
            }
        }

        public static final class ParentSticker extends FilterLogic {
            public static final ParentSticker LIZIZ = new ParentSticker();

            public ParentSticker() {
                super("Parent", AnonymousClass1.INSTANCE);
            }

            /* renamed from: com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry$FilterLogic$ParentSticker$1, reason: invalid class name */
            /* loaded from: classes9.dex */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1, C0RQX.class, "isParentSticker", "isParentSticker(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Effect effect) {
                    return Boolean.valueOf(C0RQX.LJJIIJZLJL(effect));
                }
            }
        }

        public static final class Voice extends FilterLogic {
            public static final Voice LIZIZ = new Voice();

            public Voice() {
                super("Voice", AnonymousClass1.INSTANCE);
            }

            /* renamed from: com.ss.android.ugc.gamora.editor.effectsticker.ui.EffectFilterRegistry$FilterLogic$Voice$1, reason: invalid class name */
            /* loaded from: classes9.dex */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1, C0RQX.class, "isVoiceTypeSticker", "isVoiceTypeSticker(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Effect effect) {
                    boolean z;
                    if (!C0RQX.LJJJI(effect) && !C699860RQn.LJIIIZ(effect)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            }
        }

        public static final class BlackList extends FilterLogic {
            public final Map<String, Boolean> LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BlackList(Map<String, Boolean> blackMap) {
                super("BlackList", new ALambdaS893S0100000_9(blackMap, (Map<String, String>) 1042));
                Intrinsics.checkNotNullParameter(blackMap, "blackMap");
                this.LIZIZ = blackMap;
            }
        }

        public FilterLogic(String str, Function1 function1) {
            this.LIZ = function1;
        }
    }

    public final boolean LIZ(Effect effect) {
        boolean z;
        List<String> inheritPropList;
        Intrinsics.checkNotNullParameter(effect, "effect");
        new ArrayList();
        EditInsertPropConfig editInsertPropConfig = this.LIZJ;
        if (editInsertPropConfig != null && (Intrinsics.areEqual(effect.getEffectId(), editInsertPropConfig.getPropId()) || ((inheritPropList = editInsertPropConfig.getInheritPropList()) != null && inheritPropList.contains(effect.getEffectId())))) {
            while (true) {
                boolean z2 = false;
                for (FilterLogic filterLogic : (List) this.LJ.getValue()) {
                    if (z2 || filterLogic.LIZ().invoke(effect).booleanValue()) {
                        z2 = true;
                    }
                }
                return z2;
            }
        }
        List<FilterLogic> list = this.LIZIZ;
        if (list != null) {
            loop2: while (true) {
                z = false;
                for (FilterLogic filterLogic2 : list) {
                    if (z || filterLogic2.LIZ().invoke(effect).booleanValue()) {
                        z = true;
                    }
                }
            }
        } else {
            z = false;
        }
        if (ABManager.getInstance().getBooleanValue(true, "edit_page_support_slide_close_local_filter", 31744, false)) {
            return z;
        }
        for (FilterLogic filterLogic3 : (List) this.LIZLLL.getValue()) {
            if (!z && !filterLogic3.LIZ().invoke(effect).booleanValue()) {
                z = false;
            } else {
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EffectFilterRegistry(List<String> blackList, List<? extends FilterLogic> list, EditInsertPropConfig editInsertPropConfig) {
        Intrinsics.checkNotNullParameter(blackList, "blackList");
        this.LIZ = blackList;
        this.LIZIZ = list;
        this.LIZJ = editInsertPropConfig;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 956));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(909));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 553));
    }

    public /* synthetic */ EffectFilterRegistry(List list, List list2, EditInsertPropConfig editInsertPropConfig, int i) {
        this(list, (i & 2) != 0 ? null : list2, (i & 4) != 0 ? null : editInsertPropConfig);
    }
}
