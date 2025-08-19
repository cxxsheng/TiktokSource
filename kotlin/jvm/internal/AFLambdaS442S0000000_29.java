package kotlin.jvm.internal;

import X.AbstractC1366260lY5;
import X.C1367540la9;
import X.C1771950w6Q;
import X.InterfaceC1357850lKW;
import X.InterfaceC1367450la0;
import X.InterfaceC1367500la5;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes24.dex */
public class AFLambdaS442S0000000_29 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(11);
    public final int $t;

    public static AFLambdaS442S0000000_29 get$arr$(int i) {
        AFLambdaS442S0000000_29 aFLambdaS442S0000000_29 = (AFLambdaS442S0000000_29) arr$.get(i);
        if (aFLambdaS442S0000000_29 != null) {
            return aFLambdaS442S0000000_29;
        }
        arr$.compareAndSet(i, null, new AFLambdaS442S0000000_29(i));
        return (AFLambdaS442S0000000_29) arr$.get(i);
    }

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
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS442S0000000_29(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS442S0000000_29 aFLambdaS442S0000000_29, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((InterfaceC1357850lKW) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS442S0000000_29 aFLambdaS442S0000000_29, Object obj, Object obj2) {
        final View view = (View) obj;
        final View view2 = (View) obj2;
        return new InterfaceC1367500la5(view, view2) { // from class: X.0la6
            public final View LIZ;
            public final View LIZIZ;
            public View.OnClickListener LIZJ;
            public boolean LIZLLL;

            @Override // X.InterfaceC1367500la5
            public final boolean getSelected() {
                View view3 = this.LIZ;
                if (view3 != null) {
                    return view3.isSelected();
                }
                return false;
            }

            @Override // X.InterfaceC1367500la5
            public final void setSelected(boolean z) {
                View view3;
                if (this.LIZLLL && (view3 = this.LIZ) != null) {
                    view3.setSelected(z);
                }
            }

            @Override // X.InterfaceC1367500la5
            public final void LIZ(ACListenerS40S0100000_2 aCListenerS40S0100000_2) {
                this.LIZJ = aCListenerS40S0100000_2;
                if (this.LIZLLL) {
                    View view3 = this.LIZ;
                    if (view3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, aCListenerS40S0100000_2);
                        return;
                    }
                    return;
                }
                View view4 = this.LIZ;
                if (view4 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, null);
            }

            @Override // X.InterfaceC1367500la5
            public final void setEnable(boolean z) {
                int i;
                this.LIZLLL = z;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                View view3 = this.LIZ;
                if (view3 != null) {
                    view3.setVisibility(i);
                }
                View view4 = this.LIZIZ;
                if (view4 != null) {
                    view4.setVisibility(i);
                }
                if (this.LIZLLL) {
                    View view5 = this.LIZ;
                    if (view5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, this.LIZJ);
                        return;
                    }
                    return;
                }
                View view6 = this.LIZ;
                if (view6 == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, null);
            }

            {
                this.LIZ = view;
                this.LIZIZ = view2;
                if (view != null) {
                    view.setSelected(false);
                }
                int i = this.LIZLLL ? 0 : 8;
                if (view != null) {
                    view.setVisibility(i);
                }
                if (view2 != null) {
                    view2.setVisibility(i);
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS442S0000000_29 aFLambdaS442S0000000_29, Object obj, Object obj2) {
        ((Number) obj).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS442S0000000_29 aFLambdaS442S0000000_29, Object obj, Object obj2) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((SlipEffect) obj2, "<unused var>");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS442S0000000_29 aFLambdaS442S0000000_29, Object obj, Object obj2) {
        ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((SlipEffect) obj2, "<unused var>");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS442S0000000_29 aFLambdaS442S0000000_29, Object obj, Object obj2) {
        ((Number) obj).intValue();
        SlipEffect data = (SlipEffect) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS442S0000000_29 aFLambdaS442S0000000_29, Object obj, Object obj2) {
        ((Number) obj).intValue();
        SlipEffect data = (SlipEffect) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS442S0000000_29 aFLambdaS442S0000000_29, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = C1771950w6Q.LIZ;
        C1771950w6Q.LIZJ(System.currentTimeMillis(), (String) obj2, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS442S0000000_29 aFLambdaS442S0000000_29, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = C1771950w6Q.LIZ;
        C1771950w6Q.LIZJ(System.currentTimeMillis(), (String) obj2, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS442S0000000_29 aFLambdaS442S0000000_29, Object obj, Object obj2) {
        return Integer.valueOf(((AbstractC1366260lY5) obj2).LIZLLL() - ((AbstractC1366260lY5) obj).LIZLLL());
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS442S0000000_29 aFLambdaS442S0000000_29, Object obj, Object obj2) {
        Context context = (Context) obj;
        InterfaceC1367450la0 tab = (InterfaceC1367450la0) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tab, "tab");
        return new C1367540la9(context, tab);
    }
}
