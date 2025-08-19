package com.ss.android.ugc.gamora.editor.v2.sticker.info;

import X.C680150QfK;
import X.C680170QfM;
import X.C731840SgV;
import X.C732820Si5;
import X.C733480Sj9;
import X.C737430SpW;
import X.InterfaceC680210QfQ;
import X.InterfaceC732900SiD;
import X.InterfaceC732920SiF;
import X.InterfaceC734980SlZ;
import Y.AConsumerS104S0100000_17;
import android.graphics.RectF;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.EnableDowngradeAlgoWhenDragStickerInterval;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.ugc.android.editor.core.listener.ActionType;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS1004S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public class InfoStickerEditorVEImpl implements InterfaceC734980SlZ, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] z;
    public final ObjectContainer a;
    public final Lazy b;
    public final C680150QfK c;
    public final PublishSubject<BaseSticker> d;
    public final PublishSubject<BaseSticker> e;
    public final PublishSubject<BaseSticker> f;
    public final PublishSubject<BaseSticker> g;
    public boolean h;
    public final Function4<BaseSticker, Integer, String, String, RectF> i;
    public final Function4<BaseSticker, Integer, String, String, Unit> j;
    public final Function6<BaseSticker, Integer, String, Float, Float, String, Unit> k;
    public final Function4<BaseSticker, Integer, String, String, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit> f13926m;
    public final Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit> n;
    public final Function4<String, Float, Float, String, Unit> o;
    public final Function1<String, Unit> p;
    public final Function1<String, Unit> q;
    public final Function4<C733480Sj9, Float, Float, String, Unit> r;
    public final Function5<BaseSticker, Integer, String, Float, String, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final Function5<BaseSticker, Integer, String, Float, String, Unit> f13927t;
    public final Function4<Integer, String, Float, String, Unit> u;
    public final Function1<String, Integer> v;
    public final Function4<Integer, String, Integer, String, Unit> w;
    public final Function3<Integer, String, String, Unit> x;
    public final Function4<BaseSticker, Integer, String, String, Unit> y;

    @Override // X.InterfaceC734980SlZ
    public final Function4<BaseSticker, Integer, String, String, Unit> LIZ() {
        return this.y;
    }

    @Override // X.InterfaceC734980SlZ
    public final Function4<String, Float, Float, String, Unit> LIZIZ() {
        return this.o;
    }

    @Override // X.InterfaceC734980SlZ
    public Function4<BaseSticker, Integer, String, String, Unit> LIZJ() {
        return this.l;
    }

    @Override // X.InterfaceC734980SlZ
    public Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit> LIZLLL() {
        return this.n;
    }

    @Override // X.InterfaceC734980SlZ
    public final Function3<Integer, String, String, Unit> LJFF() {
        return this.x;
    }

    @Override // X.InterfaceC734980SlZ
    public final Function4<BaseSticker, Integer, String, String, RectF> LJI() {
        return this.i;
    }

    @Override // X.InterfaceC734980SlZ
    public final Function4<BaseSticker, Integer, String, String, Unit> LJII() {
        return this.j;
    }

    @Override // X.InterfaceC734980SlZ
    public final Function4<Integer, String, Integer, String, Unit> LJIIIIZZ() {
        return this.w;
    }

    @Override // X.InterfaceC734980SlZ
    public final Function5<BaseSticker, Integer, String, Float, String, Unit> LJIIIZ() {
        return this.s;
    }

    @Override // X.InterfaceC734980SlZ
    public final Function1<String, Unit> LJIILIIL() {
        return this.q;
    }

    @Override // X.InterfaceC734980SlZ
    public final Function5<BaseSticker, Integer, String, Float, String, Unit> LJIILJJIL() {
        return this.f13927t;
    }

    @Override // X.InterfaceC734980SlZ
    public final Function1<String, Unit> LJIILL() {
        return this.p;
    }

    @Override // X.InterfaceC734980SlZ
    public final Function6<BaseSticker, Integer, String, Float, Float, String, Unit> LJIILLIIL() {
        return this.k;
    }

    @Override // X.InterfaceC734980SlZ
    public final Function4<C733480Sj9, Float, Float, String, Unit> LJIIZILJ() {
        return this.r;
    }

    @Override // X.InterfaceC734980SlZ
    public Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit> LJIJ() {
        return this.f13926m;
    }

    @Override // X.InterfaceC734980SlZ
    public final Function4<Integer, String, Float, String, Unit> getAlpha() {
        return this.u;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC734980SlZ
    public final Function1<String, Integer> getDuration() {
        return this.v;
    }

    public final IEditPageEventsDelegate LJIJJ() {
        return (IEditPageEventsDelegate) this.c.getValue(this, z[0]);
    }

    public final InterfaceC732920SiF LJIJJLI() {
        return (InterfaceC732920SiF) this.b.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfoStickerEditorVEImpl.class, "delegate", "getDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        z = new KProperty[]{propertyReference1Impl};
    }

    public InfoStickerEditorVEImpl(ObjectContainer diContainer, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = diContainer;
        this.b = GamoraAlsExtKt.LIZIZ(this, InterfaceC732920SiF.class);
        this.c = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        PublishSubject<BaseSticker> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.d = publishSubjectCreate;
        PublishSubject<BaseSticker> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.e = publishSubjectCreate2;
        PublishSubject<BaseSticker> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.f = publishSubjectCreate3;
        PublishSubject<BaseSticker> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.g = publishSubjectCreate4;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        publishSubjectCreate.throttleWithTimeout(1L, timeUnit).observeOn(Schedulers.io()).subscribe(new AConsumerS104S0100000_17(AFLambdaS373S0000000_17.get$arr$(320), 37));
        publishSubjectCreate2.throttleWithTimeout(1L, timeUnit).observeOn(Schedulers.io()).subscribe(new AConsumerS104S0100000_17(AFLambdaS373S0000000_17.get$arr$(321), 37));
        publishSubjectCreate3.throttleWithTimeout(1L, timeUnit).observeOn(Schedulers.io()).subscribe(new AConsumerS104S0100000_17(AFLambdaS373S0000000_17.get$arr$(322), 37));
        publishSubjectCreate4.throttleWithTimeout(1L, timeUnit).observeOn(Schedulers.io()).subscribe(new AConsumerS104S0100000_17(AFLambdaS373S0000000_17.get$arr$(323), 37));
        this.i = new Function4<BaseSticker, Integer, String, String, RectF>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl$getStickerRectF$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ RectF invoke(BaseSticker baseSticker, Integer num, String str, String str2) {
                int iIntValue = num.intValue();
                String stickerUuid = str;
                Intrinsics.checkNotNullParameter(baseSticker, "<unused var>");
                Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[InfoStickerEditorVEImpl:getStickerRectF] index: ");
                sb.append(iIntValue);
                sb.append(", stickerUuid: ");
                sb.append(stickerUuid);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                float[] fArrLJFF = this.this$0.LJIJJ().getEditor().LJFF(stickerUuid, str2);
                return new RectF(fArrLJFF[0], fArrLJFF[3], fArrLJFF[2], fArrLJFF[1]);
            }
        };
        new ALambdaS1004S0100000_17(this, 18);
        new ALambdaS1004S0100000_17(this, 17);
        this.j = new Function4<BaseSticker, Integer, String, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl$deleteSticker$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(BaseSticker baseSticker, Integer num, String str, String str2) {
                BaseSticker sticker = baseSticker;
                int iIntValue = num.intValue();
                String stickerUuid = str;
                String str3 = str2;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[InfoStickerEditorVEImpl:deleteSticker] index: ");
                sb.append(iIntValue);
                sb.append(", stickerUuid: ");
                sb.append(stickerUuid);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                if ((sticker instanceof C733480Sj9) && C732820Si5.LJ((C733480Sj9) sticker)) {
                    InterfaceC732920SiF interfaceC732920SiFLJIJJLI = this.this$0.LJIJJLI();
                    if (interfaceC732920SiFLJIJJLI != null) {
                        interfaceC732920SiFLJIJJLI.rH(sticker.j);
                    }
                } else {
                    InterfaceC732900SiD editor = this.this$0.LJIJJ().getEditor();
                    editor.LJLJL(stickerUuid, str3);
                    editor.LJJJJZ(str3);
                }
                return Unit.INSTANCE;
            }
        };
        this.k = new Function6<BaseSticker, Integer, String, Float, Float, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl$moveSticker$1
            {
                super(6);
            }

            @Override // kotlin.jvm.functions.Function6
            public /* bridge */ /* synthetic */ Unit invoke(BaseSticker baseSticker, Integer num, String str, Float f, Float f2, String str2) {
                InterfaceC732920SiF interfaceC732920SiFLJIJJLI;
                BaseSticker sticker = baseSticker;
                int iIntValue = num.intValue();
                String stickerUuid = str;
                float fFloatValue = f.floatValue();
                float fFloatValue2 = f2.floatValue();
                String str3 = str2;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[InfoStickerEditorVEImpl:moveSticker] index: ");
                sb.append(iIntValue);
                sb.append(", stickerUuid: ");
                sb.append(stickerUuid);
                sb.append(", centerX: ");
                sb.append(fFloatValue);
                sb.append(", centerY: ");
                sb.append(fFloatValue2);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                boolean z2 = sticker instanceof C733480Sj9;
                if (z2 && C732820Si5.LJ((C733480Sj9) sticker)) {
                    InterfaceC732920SiF interfaceC732920SiFLJIJJLI2 = this.this$0.LJIJJLI();
                    if (interfaceC732920SiFLJIJJLI2 != null) {
                        interfaceC732920SiFLJIJJLI2.Vc0(false, str3, fFloatValue, fFloatValue2);
                    }
                } else {
                    InterfaceC732900SiD editor = this.this$0.LJIJJ().getEditor();
                    editor.LJJIJLIJ(stickerUuid, str3, Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2));
                    editor.LJJJJZ(str3);
                    if (z2 && (interfaceC732920SiFLJIJJLI = this.this$0.LJIJJLI()) != null) {
                        interfaceC732920SiFLJIJJLI.Kd0((C733480Sj9) sticker, fFloatValue, fFloatValue2, str3);
                    }
                }
                this.this$0.g.onNext(sticker);
                return Unit.INSTANCE;
            }
        };
        this.l = new Function4<BaseSticker, Integer, String, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl$mirrorXSticker$1
            {
                super(4);
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
            @Override // kotlin.jvm.functions.Function4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.tools.sticker.manager.BaseSticker r4, java.lang.Integer r5, java.lang.String r6, java.lang.String r7) {
                /*
                    r3 = this;
                    com.ss.android.ugc.tools.sticker.manager.BaseSticker r4 = (com.ss.android.ugc.tools.sticker.manager.BaseSticker) r4
                    java.lang.Number r5 = (java.lang.Number) r5
                    int r2 = r5.intValue()
                    java.lang.String r6 = (java.lang.String) r6
                    java.lang.String r7 = (java.lang.String) r7
                    java.lang.String r0 = "sticker"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    java.lang.String r0 = "stickerUuid"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "[InfoStickerEditorVEImpl:mirrorXSticker] index: "
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r0 = ", stickerUuid: "
                    r1.append(r0)
                    r1.append(r6)
                    java.lang.String r0 = ", index: "
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r0 = ", packUuid: "
                    r1.append(r0)
                    r1.append(r7)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C737430SpW.LIZ(r0)
                    boolean r0 = r4 instanceof X.C733480Sj9
                    if (r0 == 0) goto L5c
                    X.0Sj9 r4 = (X.C733480Sj9) r4
                    boolean r0 = X.C732820Si5.LJ(r4)
                    if (r0 != 0) goto L59
                    boolean r0 = X.C732820Si5.LIZLLL(r4)
                    if (r0 != 0) goto L59
                    boolean r0 = X.C732820Si5.LIZJ(r4)
                    if (r0 == 0) goto L5c
                L59:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L5c:
                    com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl r0 = r3.this$0
                    com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate r0 = r0.LJIJJ()
                    X.0SiD r0 = r0.getEditor()
                    r0.LJJJJ(r6, r7)
                    r0.LJJJJZ(r7)
                    goto L59
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl$mirrorXSticker$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        this.f13926m = new Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl$singleFingerSticker$1
            {
                super(11);
            }

            @Override // kotlin.jvm.functions.Function11
            public /* bridge */ /* synthetic */ Unit invoke(BaseSticker baseSticker, Integer num, String str, Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Boolean bool, String str2) {
                InterfaceC732920SiF interfaceC732920SiFLJIJJLI;
                BaseSticker sticker = baseSticker;
                int iIntValue = num.intValue();
                String stickerUuid = str;
                float fFloatValue = f.floatValue();
                float fFloatValue2 = f2.floatValue();
                float fFloatValue3 = f3.floatValue();
                float fFloatValue4 = f4.floatValue();
                f5.floatValue();
                f6.floatValue();
                boolean zBooleanValue = bool.booleanValue();
                String str3 = str2;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[InfoStickerEditorVEImpl:moveSticker] singleFingerSticker index: ");
                sb.append(iIntValue);
                sb.append(", stickerUuid: ");
                sb.append(stickerUuid);
                sb.append(", centerX: ");
                sb.append(fFloatValue);
                sb.append(", centerY: ");
                sb.append(fFloatValue2);
                sb.append(" isEnd: ");
                sb.append(zBooleanValue);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                boolean z2 = sticker instanceof C733480Sj9;
                if (z2 && C732820Si5.LJ((C733480Sj9) sticker)) {
                    InterfaceC732920SiF interfaceC732920SiFLJIJJLI2 = this.this$0.LJIJJLI();
                    if (interfaceC732920SiFLJIJJLI2 != null) {
                        interfaceC732920SiFLJIJJLI2.Vc0(false, str3, fFloatValue, fFloatValue2);
                    }
                    if (zBooleanValue) {
                        this.this$0.LJIJJ().getEditor().LJJLIIIJL(str3, ActionType.MOVE_SUB_TILE_STICKER.getNameId());
                    }
                } else {
                    InterfaceC732900SiD editor = this.this$0.LJIJJ().getEditor();
                    this.this$0.LJIJI(sticker, str3, zBooleanValue);
                    if (zBooleanValue) {
                        editor.LJJJIL(stickerUuid, str3);
                        editor.LJJLIIIJL(str3, ActionType.MOVE_INFO_STICKER.getNameId());
                    } else {
                        editor.LJJLIIIJJI(fFloatValue3, fFloatValue4, null, null, stickerUuid, str3);
                    }
                    if (z2 && (interfaceC732920SiFLJIJJLI = this.this$0.LJIJJLI()) != null) {
                        interfaceC732920SiFLJIJJLI.Kd0((C733480Sj9) sticker, fFloatValue, fFloatValue2, str3);
                    }
                }
                this.this$0.g.onNext(sticker);
                return Unit.INSTANCE;
            }
        };
        this.n = new Function11<BaseSticker, Integer, String, Float, Float, Float, Float, Float, Float, Boolean, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl$twoFingersSticker$1
            {
                super(11);
            }

            @Override // kotlin.jvm.functions.Function11
            public /* bridge */ /* synthetic */ Unit invoke(BaseSticker baseSticker, Integer num, String str, Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Boolean bool, String str2) {
                InterfaceC732920SiF interfaceC732920SiFLJIJJLI;
                BaseSticker sticker = baseSticker;
                int iIntValue = num.intValue();
                String stickerUuid = str;
                float fFloatValue = f.floatValue();
                float fFloatValue2 = f2.floatValue();
                float fFloatValue3 = f3.floatValue();
                float fFloatValue4 = f4.floatValue();
                float fFloatValue5 = f5.floatValue();
                float fFloatValue6 = f6.floatValue();
                boolean zBooleanValue = bool.booleanValue();
                String str3 = str2;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[InfoStickerEditorVEImpl:moveSticker] twoFingersSticker index: ");
                sb.append(iIntValue);
                sb.append(", stickerUuid: ");
                sb.append(stickerUuid);
                sb.append(", centerX: ");
                sb.append(fFloatValue);
                sb.append(", centerY: ");
                sb.append(fFloatValue2);
                sb.append(" isEnd: ");
                sb.append(zBooleanValue);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                boolean z2 = sticker instanceof C733480Sj9;
                if (z2 && C732820Si5.LJ((C733480Sj9) sticker)) {
                    InterfaceC732920SiF interfaceC732920SiFLJIJJLI2 = this.this$0.LJIJJLI();
                    if (interfaceC732920SiFLJIJJLI2 != null) {
                        interfaceC732920SiFLJIJJLI2.Vc0(false, str3, fFloatValue, fFloatValue2);
                    }
                    if (zBooleanValue) {
                        this.this$0.LJIJJ().getEditor().LJJLIIIJL(str3, ActionType.PINCH_SUB_TILE_STICKER.getNameId());
                        this.this$0.g.onNext(sticker);
                        this.this$0.f.onNext(sticker);
                    }
                } else {
                    InterfaceC732900SiD editor = this.this$0.LJIJJ().getEditor();
                    this.this$0.LJIJI(sticker, str3, zBooleanValue);
                    if (zBooleanValue) {
                        editor.LJJJIL(stickerUuid, str3);
                        editor.LJJLIIIJL(str3, ActionType.PINCH_INFO_STICKER.getNameId());
                    } else {
                        editor.LJJLIIIJJI(fFloatValue3, fFloatValue4, Float.valueOf(fFloatValue6), Float.valueOf(fFloatValue5), stickerUuid, str3);
                    }
                    if (z2 && (interfaceC732920SiFLJIJJLI = this.this$0.LJIJJLI()) != null) {
                        interfaceC732920SiFLJIJJLI.Kd0((C733480Sj9) sticker, fFloatValue, fFloatValue2, str3);
                    }
                    if (zBooleanValue) {
                        this.this$0.g.onNext(sticker);
                        this.this$0.f.onNext(sticker);
                    }
                }
                if (fFloatValue6 > 1.01f) {
                    this.this$0.d.onNext(sticker);
                } else if (fFloatValue6 < 0.98f) {
                    this.this$0.e.onNext(sticker);
                }
                return Unit.INSTANCE;
            }
        };
        new Function4<String, Float, Float, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl$updateImageSticker$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, Float f, Float f2, String str2) {
                String uuid = str;
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                this.this$0.LJIJJ().getEditor().LJJJI(f.floatValue(), f2.floatValue(), uuid, str2);
                return Unit.INSTANCE;
            }
        };
        this.o = new Function4<String, Float, Float, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl$updateImageStickerRunTime$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(String str, Float f, Float f2, String str2) {
                String uuid = str;
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                this.this$0.LJIJJ().getEditor().LJJIL(f.floatValue(), f2.floatValue(), uuid, str2);
                return Unit.INSTANCE;
            }
        };
        this.p = new ALambdaS901S0100000_17(this, 914);
        this.q = new ALambdaS901S0100000_17(this, 913);
        this.r = new Function4<C733480Sj9, Float, Float, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl$moveLyricSticker$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(C733480Sj9 c733480Sj9, Float f, Float f2, String str) {
                C733480Sj9 sticker = c733480Sj9;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                int index = sticker.L.LIZIZ.getIndex();
                String stickerUuid = sticker.L.LIZIZ.getStickerUuid();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[InfoStickerEditorVEImpl:getLyricStickerRectF] index: ");
                sb.append(index);
                sb.append(", stickerUuid: ");
                sb.append(stickerUuid);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                this.this$0.LJIJJ().getEditor().LJJLIIIJJI(f.floatValue(), f2.floatValue(), null, null, stickerUuid, str);
                return Unit.INSTANCE;
            }
        };
        this.s = new Function5<BaseSticker, Integer, String, Float, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl$scaleSticker$1
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(BaseSticker baseSticker, Integer num, String str, Float f, String str2) {
                BaseSticker sticker = baseSticker;
                int iIntValue = num.intValue();
                String stickerUuid = str;
                float fFloatValue = f.floatValue();
                String str3 = str2;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
                if (fFloatValue > 1.01f) {
                    this.this$0.d.onNext(sticker);
                } else if (fFloatValue < 0.98f) {
                    this.this$0.e.onNext(sticker);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[InfoStickerEditorVEImpl:scaleSticker] index: ");
                sb.append(iIntValue);
                sb.append(", stickerUuid: ");
                sb.append(stickerUuid);
                sb.append(", scale: ");
                sb.append(fFloatValue);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                if ((sticker instanceof C733480Sj9) && C732820Si5.LJ((C733480Sj9) sticker)) {
                    InterfaceC732920SiF interfaceC732920SiFLJIJJLI = this.this$0.LJIJJLI();
                    if (interfaceC732920SiFLJIJJLI != null) {
                        interfaceC732920SiFLJIJJLI.HI(str3, fFloatValue);
                    }
                } else {
                    this.this$0.LJIJJ().getEditor().LLI(stickerUuid, fFloatValue, str3);
                    this.this$0.LJIJJ().getEditor().LJJJJZ(str3);
                }
                return Unit.INSTANCE;
            }
        };
        this.f13927t = new Function5<BaseSticker, Integer, String, Float, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl$rotateSticker$1
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(BaseSticker baseSticker, Integer num, String str, Float f, String str2) {
                BaseSticker sticker = baseSticker;
                int iIntValue = num.intValue();
                String stickerUuid = str;
                float fFloatValue = f.floatValue();
                String str3 = str2;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[InfoStickerEditorVEImpl:rotateSticker] index: ");
                sb.append(iIntValue);
                sb.append(", stickerUuid: ");
                sb.append(stickerUuid);
                sb.append(", rotation: ");
                sb.append(fFloatValue);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                if (Math.abs(Math.abs(sticker.LJJJJLI()) - Math.abs(fFloatValue)) >= 1.0f) {
                    this.this$0.f.onNext(sticker);
                }
                if ((sticker instanceof C733480Sj9) && C732820Si5.LJ((C733480Sj9) sticker)) {
                    InterfaceC732920SiF interfaceC732920SiFLJIJJLI = this.this$0.LJIJJLI();
                    if (interfaceC732920SiFLJIJJLI != null) {
                        interfaceC732920SiFLJIJJLI.b80(str3, fFloatValue);
                    }
                } else {
                    InterfaceC732900SiD editor = this.this$0.LJIJJ().getEditor();
                    editor.LJJ(stickerUuid, fFloatValue, str3);
                    editor.LJJJJZ(str3);
                }
                return Unit.INSTANCE;
            }
        };
        this.u = new Function4<Integer, String, Float, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl$alpha$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Float f, String str2) {
                int iIntValue = num.intValue();
                String stickerUuid = str;
                float fFloatValue = f.floatValue();
                Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[InfoStickerEditorVEImpl:alpha] index: ");
                sb.append(iIntValue);
                sb.append(", stickerUuid: ");
                sb.append(stickerUuid);
                sb.append(", alpha: ");
                sb.append(fFloatValue);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                this.this$0.LJIJJ().getEditor().LJIILJJIL(stickerUuid, fFloatValue, str2);
                return Unit.INSTANCE;
            }
        };
        this.v = new ALambdaS901S0100000_17(this, 912);
        this.w = new Function4<Integer, String, Integer, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl$updateStickerLayer$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Integer num2, String str2) {
                int iIntValue = num.intValue();
                String stickerUuid = str;
                int iIntValue2 = num2.intValue();
                String str3 = str2;
                Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[InfoStickerEditorVEImpl:updateStickerLayer] index: ");
                sb.append(iIntValue);
                sb.append(", stickerUuid: ");
                sb.append(stickerUuid);
                sb.append(", layer: ");
                sb.append(iIntValue2);
                C737430SpW.LIZ(StringBuilderCache.release(sb));
                InterfaceC732900SiD editor = this.this$0.LJIJJ().getEditor();
                editor.LJJIIZ(iIntValue2, stickerUuid, str3);
                editor.LJJJJZ(str3);
                return Unit.INSTANCE;
            }
        };
        this.x = new ALambdaS1004S0100000_17(this, 16);
        this.y = new Function4<BaseSticker, Integer, String, String, Unit>() { // from class: com.ss.android.ugc.gamora.editor.v2.sticker.info.InfoStickerEditorVEImpl$updateTimeRange$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(BaseSticker baseSticker, Integer num, String str, String str2) {
                BaseSticker sticker = baseSticker;
                num.intValue();
                String stickerUuid = str;
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(stickerUuid, "stickerUuid");
                this.this$0.LJIJJ().getEditor().LJJIJIIJI(sticker.LJJJLZIJ(), sticker.LJJIIZI(), stickerUuid, str2);
                return Unit.INSTANCE;
            }
        };
    }

    public final void LJIJI(BaseSticker sticker, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (!((Boolean) EnableDowngradeAlgoWhenDragStickerInterval.LIZ.getValue()).booleanValue() || !LJIJJ().LIZLLL().LJLLILLLL().LJIIIZ()) {
            return;
        }
        if (z2) {
            this.h = false;
            LJIJJ().getEditor().LJZ(str, C731840SgV.LIZ(sticker));
        } else {
            if (this.h) {
                return;
            }
            this.h = true;
            LJIJJ().getEditor().LJJIJ(((Number) EnableDowngradeAlgoWhenDragStickerInterval.LIZIZ.getValue()).intValue(), str, C731840SgV.LIZ(sticker));
        }
    }
}
