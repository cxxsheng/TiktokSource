package com.ss.android.ugc.pendant_base.safe_zone;

import X.AbstractC1130440fPj;
import X.C1126400fJD;
import X.C1129900fOr;
import X.C1131490fRQ;
import X.InterfaceC1126510fJO;
import X.InterfaceC1129910fOs;
import X.InterfaceC1130900fQT;
import X.InterfaceC1132550fT8;
import X.InterfaceC1136760fZv;
import android.app.Activity;
import android.view.ViewGroup;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import com.ss.android.ugc.pendant.safe_zone.ISafeZoneComponent;
import com.ss.android.ugc.pendant.safe_zone.SafeZoneArea;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PendantSafeZoneComponent extends AbsBlockComponent<C1129900fOr> implements ISafeZoneComponent {
    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return "pendant_safe_zone";
    }

    @Override // com.ss.android.ugc.pendant.safe_zone.ISafeZoneComponent
    public final void LJLIIIL() {
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final BlockType LJJLJ() {
        return BlockType.MAIN_BODY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PendantSafeZoneComponent(C1126400fJD ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    @Override // com.ss.android.ugc.pendant.safe_zone.ISafeZoneComponent
    public final SafeZoneArea LLLLLLLLLL(Activity activity) {
        if (activity == null && (activity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            activity = ActivityStack.getTopActivity();
        }
        C1129900fOr c1129900fOr = (C1129900fOr) LLLLJ(LLIFFJFJJ(activity));
        if (c1129900fOr != null) {
            return c1129900fOr.c;
        }
        return null;
    }

    @Override // com.ss.android.ugc.pendant.safe_zone.ISafeZoneComponent
    public final SafeZoneArea LLLLLLZ(Activity activity) {
        if (activity == null && (activity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            activity = ActivityStack.getTopActivity();
        }
        C1129900fOr c1129900fOr = (C1129900fOr) LLLLJ(LLIFFJFJJ(activity));
        if (c1129900fOr != null) {
            return c1129900fOr.d;
        }
        return null;
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final AbstractC1130440fPj LLLFF(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        return new C1129900fOr(pendant, bContext);
    }

    @Override // com.ss.android.ugc.pendant.safe_zone.ISafeZoneComponent
    public final void updateSafeZone(final Activity activity, final boolean z, final boolean z2, final boolean z3, final SafeZoneArea safeZoneArea, final SafeZoneArea safeZoneArea2, long j) {
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.pendant_base.safe_zone.PendantSafeZoneComponent$updateSafeZone$call$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                InterfaceC1130900fQT interfaceC1130900fQT;
                InterfaceC1126510fJO interfaceC1126510fJOLLIFFJFJJ = this.this$0.LLIFFJFJJ(activity);
                if (interfaceC1126510fJOLLIFFJFJJ != null) {
                    PendantSafeZoneComponent pendantSafeZoneComponent = this.this$0;
                    SafeZoneArea safeZoneArea3 = safeZoneArea;
                    SafeZoneArea safeZoneArea4 = safeZoneArea2;
                    boolean z4 = z;
                    boolean z5 = z2;
                    C1129900fOr c1129900fOr = (C1129900fOr) pendantSafeZoneComponent.LLLLJ(interfaceC1126510fJOLLIFFJFJJ);
                    if (c1129900fOr != null) {
                        if (safeZoneArea3 != null) {
                            Float f = safeZoneArea3.LIZ;
                            if (f != null) {
                                float fFloatValue = f.floatValue();
                                c1129900fOr.c.LIZ = Float.valueOf(fFloatValue);
                            }
                            Float f2 = safeZoneArea3.LIZJ;
                            if (f2 != null) {
                                float fFloatValue2 = f2.floatValue();
                                c1129900fOr.c.LIZJ = Float.valueOf(fFloatValue2);
                            }
                            Float f3 = safeZoneArea3.LIZIZ;
                            if (f3 != null) {
                                float fFloatValue3 = f3.floatValue();
                                c1129900fOr.c.LIZIZ = Float.valueOf(fFloatValue3);
                            }
                            Float f4 = safeZoneArea3.LIZLLL;
                            if (f4 != null) {
                                float fFloatValue4 = f4.floatValue();
                                c1129900fOr.c.LIZLLL = Float.valueOf(fFloatValue4);
                            }
                        }
                        if (safeZoneArea4 != null) {
                            Float f5 = safeZoneArea4.LIZ;
                            if (f5 != null) {
                                float fFloatValue5 = f5.floatValue();
                                c1129900fOr.d.LIZ = Float.valueOf(fFloatValue5);
                            }
                            Float f6 = safeZoneArea4.LIZJ;
                            if (f6 != null) {
                                float fFloatValue6 = f6.floatValue();
                                c1129900fOr.d.LIZJ = Float.valueOf(fFloatValue6);
                            }
                            Float f7 = safeZoneArea4.LIZIZ;
                            if (f7 != null) {
                                float fFloatValue7 = f7.floatValue();
                                c1129900fOr.d.LIZIZ = Float.valueOf(fFloatValue7);
                            }
                            Float f8 = safeZoneArea4.LIZLLL;
                            if (f8 != null) {
                                float fFloatValue8 = f8.floatValue();
                                c1129900fOr.d.LIZLLL = Float.valueOf(fFloatValue8);
                            }
                        }
                        if (z4) {
                            if (C1131490fRQ.LIZIZ()) {
                                InterfaceC1129910fOs interfaceC1129910fOs = (InterfaceC1129910fOs) pendantSafeZoneComponent.a.query(InterfaceC1129910fOs.class);
                                if (interfaceC1129910fOs != null) {
                                    if (interfaceC1126510fJOLLIFFJFJJ instanceof InterfaceC1130900fQT) {
                                        interfaceC1130900fQT = (InterfaceC1130900fQT) interfaceC1126510fJOLLIFFJFJJ;
                                    } else {
                                        interfaceC1130900fQT = null;
                                    }
                                    interfaceC1129910fOs.LLILIL(interfaceC1130900fQT, z5);
                                }
                            } else {
                                InterfaceC1132550fT8 interfaceC1132550fT8 = (InterfaceC1132550fT8) interfaceC1126510fJOLLIFFJFJJ.LJJ(InterfaceC1132550fT8.class);
                                if (interfaceC1132550fT8 != null) {
                                    interfaceC1132550fT8.LLLILZLLLI(z5);
                                }
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        };
        if (j <= 0) {
            function0.invoke();
        } else {
            Task.delay(j).continueWith(new Continuation() { // from class: X.02ga
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    function0.invoke();
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }
}
