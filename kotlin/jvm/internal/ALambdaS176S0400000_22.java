package kotlin.jvm.internal;

import X.C947920afL;
import X.C947930afM;
import X.C948080afb;
import X.C948090afc;
import X.C948250afs;
import X.C948450agC;
import X.C948810agm;
import X.C948840agp;
import X.C948900agv;
import X.C948920agx;
import X.C949280ahX;
import X.C950340ajF;
import X.C950390ajK;
import X.InterfaceC500170Jci;
import X.InterfaceC949680aiB;
import com.bytedance.android.dynamic.LiveDynamicPageActionType;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData;
import com.bytedance.rts.foundation.Promise;
import com.relax.relaxframework.CSSModifierProperty;
import com.relax.relaxframework.ModifierEngine;
import com.relax.relaxframework.ModifierValuePattern;
import com.relax.relaxframework.ModifierValue_Position;
import com.relax.relaxframework.PositionOffset_Type___;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.ScrollOrientation;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public class ALambdaS176S0400000_22 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS176S0400000_22 aLambdaS176S0400000_22, Object obj, Object obj2) {
        final Function1 resolve = (Function1) obj;
        final Function1 reject = (Function1) obj2;
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        for (final int i = 0; i < C948920agx.LJ((ArrayList) aLambdaS176S0400000_22.l3); i++) {
            Object obj3 = ((ArrayList) aLambdaS176S0400000_22.l3).get(i);
            Intrinsics.checkNotNullExpressionValue(obj3, "values[i]");
            final ArrayList arrayList = (ArrayList) aLambdaS176S0400000_22.l2;
            final Ref.IntRef intRef = (Ref.IntRef) aLambdaS176S0400000_22.l0;
            Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.bytedance.rts.foundation.Promise$Companion$all$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object obj4) {
                    arrayList.set(i, obj4);
                    Ref.IntRef intRef2 = intRef;
                    int i2 = intRef2.element - 1;
                    intRef2.element = i2;
                    if (i2 == 0) {
                        Function1<ArrayList<Object>, Unit> function12 = resolve;
                        ArrayList<Object> arrayList2 = arrayList;
                        Intrinsics.checkNotNull(arrayList2, "null cannot be cast to non-null type java.util.ArrayList<T0 of com.bytedance.rts.foundation.Promise.Companion.all>{ com.bytedance.rts.foundation.RTSArrayKt.RTSArray<T0 of com.bytedance.rts.foundation.Promise.Companion.all> }");
                        function12.invoke(arrayList2);
                    }
                    return Unit.INSTANCE;
                }
            };
            final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS176S0400000_22.l1;
            ((Promise) obj3).then(function1, new Function1<Object, Unit>() { // from class: com.bytedance.rts.foundation.Promise$Companion$all$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Object reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    Ref.ObjectRef<Object> objectRef2 = objectRef;
                    if (objectRef2.element == null) {
                        objectRef2.element = reason;
                        reject.invoke(reason);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS176S0400000_22 aLambdaS176S0400000_22, Object obj, Object obj2) {
        long jLongValue;
        HTSLiveLiveDynamicDetailsForAnchorData hTSLiveLiveDynamicDetailsForAnchorData;
        Long maxTime;
        Function1 resolve = (Function1) obj;
        Function1 reject = (Function1) obj2;
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        ((Ref.BooleanRef) aLambdaS176S0400000_22.l1).element = true;
        Pair[] pairArr = new Pair[3];
        if (((LiveDynamicPageActionType) aLambdaS176S0400000_22.l2) == LiveDynamicPageActionType.LOAD_MORE && (hTSLiveLiveDynamicDetailsForAnchorData = (HTSLiveLiveDynamicDetailsForAnchorData) ((Function0) aLambdaS176S0400000_22.l0).invoke()) != null && (maxTime = hTSLiveLiveDynamicDetailsForAnchorData.getMaxTime()) != null) {
            jLongValue = maxTime.longValue();
        } else {
            jLongValue = 0;
        }
        pairArr[0] = TuplesKt.to("max_time", Long.valueOf(jLongValue));
        pairArr[1] = TuplesKt.to("anchor_id", ((C949280ahX) aLambdaS176S0400000_22.l3).LIZ.getAnchorId());
        pairArr[2] = TuplesKt.to("version", 1);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C950340ajF.LIZ(new C950390ajK(Boolean.TRUE, "https://webcast.amemv.com/webcast/moment/anchor_show/", "GET", null, TypeIntrinsics.asMutableMap(mapMutableMapOf), null, 8168), new ALambdaS245S0300000_22((Ref.BooleanRef) aLambdaS176S0400000_22.l1, (Ref.BooleanRef) reject, (Function1<Object, Unit>) resolve, (Function1<Object, Unit>) 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS176S0400000_22 aLambdaS176S0400000_22, Object obj, Object obj2) {
        long jLongValue;
        HTSLiveLiveDynamicDetailsForAudienceData hTSLiveLiveDynamicDetailsForAudienceData;
        Long maxTime;
        Function1 resolve = (Function1) obj;
        Function1 reject = (Function1) obj2;
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        ((Ref.BooleanRef) aLambdaS176S0400000_22.l1).element = true;
        Pair[] pairArr = new Pair[3];
        if (((LiveDynamicPageActionType) aLambdaS176S0400000_22.l2) == LiveDynamicPageActionType.LOAD_MORE && (hTSLiveLiveDynamicDetailsForAudienceData = (HTSLiveLiveDynamicDetailsForAudienceData) ((Function0) aLambdaS176S0400000_22.l0).invoke()) != null && (maxTime = hTSLiveLiveDynamicDetailsForAudienceData.getMaxTime()) != null) {
            jLongValue = maxTime.longValue();
        } else {
            jLongValue = 0;
        }
        pairArr[0] = TuplesKt.to("max_time", Long.valueOf(jLongValue));
        pairArr[1] = TuplesKt.to("anchor_id", ((C949280ahX) aLambdaS176S0400000_22.l3).LIZ.getAnchorId());
        pairArr[2] = TuplesKt.to("version", 1);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C950340ajF.LIZ(new C950390ajK(Boolean.TRUE, "https://webcast.amemv.com/webcast/moment/audience_show/", "GET", null, TypeIntrinsics.asMutableMap(mapMutableMapOf), null, 8168), new ALambdaS245S0300000_22((Ref.BooleanRef) aLambdaS176S0400000_22.l1, (Ref.BooleanRef) reject, (Function1<Object, Unit>) resolve, (Function1<Object, Unit>) 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS176S0400000_22 aLambdaS176S0400000_22, Object obj, Object obj2) {
        C947930afM c947930afM;
        Function0 item = (Function0) obj;
        Function0 index = (Function0) obj2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(index, "index");
        C947920afL c947920afL = (C947920afL) aLambdaS176S0400000_22.l0;
        ScrollOrientation scrollOrientation = (ScrollOrientation) aLambdaS176S0400000_22.l3;
        C948840agp c948840agp = (C948840agp) aLambdaS176S0400000_22.l1;
        Function2 function2 = (Function2) aLambdaS176S0400000_22.l2;
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        C948810agm[] c948810agmArr = new C948810agm[2];
        c948810agmArr[0] = c947920afL;
        if (scrollOrientation == ScrollOrientation.Horizontal) {
            c947930afM = new C947930afM();
            Function0<Integer> PositionOffset_left = c948840agp.LJII.invoke(index);
            Intrinsics.checkNotNullParameter(PositionOffset_left, "PositionOffset_left");
            PositionOffset_Type___ positionOffset_Type___ = PositionOffset_Type___.TopLeft;
            C948090afc c948090afc = new C948090afc(positionOffset_Type___, PositionOffset_left);
            ModifierEngine.Companion companion = ModifierEngine.LIZ;
            int i = c947930afM.LIZ;
            C948250afs c948250afs = new C948250afs(CSSModifierProperty.Position.getValue());
            C948450agC c948450agC = new C948450agC(ModifierValue_Position.Absolute.getValue());
            ModifierValuePattern modifierValuePattern = ModifierValuePattern.ENUM;
            companion.getClass();
            ModifierEngine.Companion.LIZ(i, c948250afs, c948450agC, modifierValuePattern);
            PositionOffset_Type___ positionOffset_Type___2 = c948090afc.LIZ;
            if (positionOffset_Type___2 != positionOffset_Type___ && positionOffset_Type___2 != PositionOffset_Type___.TopRight) {
                c947930afM.LJIIIIZZ(new C948250afs(CSSModifierProperty.Bottom.getValue()), 0);
            } else {
                c947930afM.LJIIIIZZ(new C948250afs(CSSModifierProperty.Top.getValue()), 0);
            }
            PositionOffset_Type___ positionOffset_Type___3 = c948090afc.LIZ;
            if (positionOffset_Type___3 != positionOffset_Type___ && positionOffset_Type___3 != PositionOffset_Type___.BottomLeft) {
                C948250afs c948250afs2 = new C948250afs(CSSModifierProperty.Right.getValue());
                Function0<Integer> function0 = c948090afc.LIZIZ;
                int i2 = c947930afM.LIZ;
                ModifierValuePattern modifierValuePattern2 = ModifierValuePattern.PX;
                companion.getClass();
                ModifierEngine.Companion.LIZLLL(i2, c948250afs2, function0, modifierValuePattern2);
            } else {
                C948250afs c948250afs3 = new C948250afs(CSSModifierProperty.Left.getValue());
                Function0<Integer> function02 = c948090afc.LIZIZ;
                int i3 = c947930afM.LIZ;
                ModifierValuePattern modifierValuePattern3 = ModifierValuePattern.PX;
                companion.getClass();
                ModifierEngine.Companion.LIZLLL(i3, c948250afs3, function02, modifierValuePattern3);
            }
        } else {
            c947930afM = new C947930afM();
            Function0<Integer> PositionOffset_top = c948840agp.LJII.invoke(index);
            Intrinsics.checkNotNullParameter(PositionOffset_top, "PositionOffset_top");
            PositionOffset_Type___ positionOffset_Type___4 = PositionOffset_Type___.TopLeft;
            C948080afb c948080afb = new C948080afb(positionOffset_Type___4, PositionOffset_top);
            ModifierEngine.Companion companion2 = ModifierEngine.LIZ;
            int i4 = c947930afM.LIZ;
            C948250afs c948250afs4 = new C948250afs(CSSModifierProperty.Position.getValue());
            C948450agC c948450agC2 = new C948450agC(ModifierValue_Position.Absolute.getValue());
            ModifierValuePattern modifierValuePattern4 = ModifierValuePattern.ENUM;
            companion2.getClass();
            ModifierEngine.Companion.LIZ(i4, c948250afs4, c948450agC2, modifierValuePattern4);
            PositionOffset_Type___ positionOffset_Type___5 = c948080afb.LIZ;
            if (positionOffset_Type___5 != positionOffset_Type___4 && positionOffset_Type___5 != PositionOffset_Type___.TopRight) {
                C948250afs c948250afs5 = new C948250afs(CSSModifierProperty.Bottom.getValue());
                Function0<Integer> function03 = c948080afb.LIZIZ;
                int i5 = c947930afM.LIZ;
                ModifierValuePattern modifierValuePattern5 = ModifierValuePattern.PX;
                companion2.getClass();
                ModifierEngine.Companion.LIZLLL(i5, c948250afs5, function03, modifierValuePattern5);
            } else {
                C948250afs c948250afs6 = new C948250afs(CSSModifierProperty.Top.getValue());
                Function0<Integer> function04 = c948080afb.LIZIZ;
                int i6 = c947930afM.LIZ;
                ModifierValuePattern modifierValuePattern6 = ModifierValuePattern.PX;
                companion2.getClass();
                ModifierEngine.Companion.LIZLLL(i6, c948250afs6, function04, modifierValuePattern6);
            }
            PositionOffset_Type___ positionOffset_Type___6 = c948080afb.LIZ;
            if (positionOffset_Type___6 != positionOffset_Type___4 && positionOffset_Type___6 != PositionOffset_Type___.BottomLeft) {
                c947930afM.LJIIIIZZ(new C948250afs(CSSModifierProperty.Right.getValue()), 0);
            } else {
                c947930afM.LJIIIIZZ(new C948250afs(CSSModifierProperty.Left.getValue()), 0);
            }
        }
        c948810agmArr[1] = c947930afM;
        ArrayList<InterfaceC949680aiB> arrayListLJIIJJI = C948920agx.LJIIJJI(c948810agmArr);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxModifier>{ com.bytedance.rts.foundation.RTSArrayKt.RTSArray<com.relax.relaxframework.RxModifier> }");
        c948900agvInvoke.LJIJI(arrayListLJIIJJI);
        c948900agvInvoke.LJI((InterfaceC500170Jci) function2.invoke(item, index));
        Intrinsics.checkNotNull(c948900agvInvoke, "null cannot be cast to non-null type com.relax.relaxframework.RxElement");
        return c948900agvInvoke;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS176S0400000_22(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, LiveDynamicPageActionType liveDynamicPageActionType, Function0<HTSLiveLiveDynamicDetailsForAnchorData> function0, C949280ahX c949280ahX) {
        super(2);
        this.$t = c949280ahX;
        this.l1 = booleanRef;
        this.l2 = booleanRef2;
        this.l0 = liveDynamicPageActionType;
        this.l3 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS176S0400000_22(C947920afL c947920afL, C947920afL c947920afL2, ScrollOrientation scrollOrientation, C948840agp<Object> c948840agp, Function2<? super Function0<Object>, ? super Function0<Integer>, ? extends InterfaceC500170Jci> function2) {
        super(2);
        this.$t = function2;
        this.l0 = c947920afL;
        this.l3 = c947920afL2;
        this.l1 = scrollOrientation;
        this.l2 = c948840agp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS176S0400000_22(ArrayList arrayList, ArrayList<Promise<Object>> arrayList2, ArrayList<Object> arrayList3, Ref.IntRef intRef, Ref.ObjectRef<Object> objectRef) {
        super(2);
        this.$t = objectRef;
        this.l3 = arrayList;
        this.l2 = arrayList2;
        this.l0 = arrayList3;
        this.l1 = intRef;
    }
}
