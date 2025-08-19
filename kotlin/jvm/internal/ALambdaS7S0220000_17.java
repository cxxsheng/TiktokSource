package kotlin.jvm.internal;

import X.C0T3S;
import X.C2237981Cbp;
import X.C693630R2o;
import X.C724810SOm;
import X.C739640St5;
import X.InterfaceC737250SpE;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.manager.VEImageBufferManager;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaComponent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes10.dex */
public class ALambdaS7S0220000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS7S0220000_17 aLambdaS7S0220000_17, Object obj) {
        List musicName = (List) obj;
        Intrinsics.checkNotNullParameter(musicName, "musicName");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS2S0320000_17(aLambdaS7S0220000_17.z2, aLambdaS7S0220000_17.z3, (boolean) aLambdaS7S0220000_17.l1, (InfiniMusicPreloadComponent) musicName, (List<String>) aLambdaS7S0220000_17.l0, (AVMusic) 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS7S0220000_17 aLambdaS7S0220000_17, Object obj) {
        String str;
        int i;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C2237981Cbp c2237981Cbp = (C2237981Cbp) aLambdaS7S0220000_17.l1;
        String strLIZ = null;
        if (c2237981Cbp != null) {
            str = c2237981Cbp.LIZ;
        } else {
            str = null;
        }
        creativeMobEvent.appendParam("tone_name", str);
        C2237981Cbp c2237981Cbp2 = (C2237981Cbp) aLambdaS7S0220000_17.l1;
        if (c2237981Cbp2 != null) {
            strLIZ = c2237981Cbp2.LIZ();
        }
        creativeMobEvent.appendParam("tone_id", strLIZ);
        VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
        if (((C2237981Cbp) aLambdaS7S0220000_17.l1) == null) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_none", i);
        creativeMobEvent.appendParam("is_change_tone", aLambdaS7S0220000_17.z2 ? 1 : 0);
        creativeMobEvent.appendParam("is_changed", aLambdaS7S0220000_17.z3 ? 1 : 0);
        creativeMobEvent.appendParam("save_type", "icon");
        VideoEditPageMobHelper.LIZIZ(creativeMobEvent, (IEditDataDelegate) aLambdaS7S0220000_17.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS7S0220000_17 aLambdaS7S0220000_17, Object obj) {
        boolean z;
        float f;
        DisplayMetrics displayMetrics;
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        Boolean bool = Boolean.TRUE;
        InfiniEditTextPanelTopAreaComponent infiniEditTextPanelTopAreaComponent = (InfiniEditTextPanelTopAreaComponent) aLambdaS7S0220000_17.l1;
        boolean z2 = aLambdaS7S0220000_17.z3;
        boolean z3 = aLambdaS7S0220000_17.z2;
        infiniEditTextPanelTopAreaComponent.getClass();
        int iRoundToInt = 0;
        if (z2 || (C724810SOm.LIZ() && z3)) {
            z = true;
        } else {
            z = false;
        }
        C693630R2o c693630R2o = new C693630R2o(Boolean.valueOf(z));
        if (aLambdaS7S0220000_17.z3) {
            if (C739640St5.LIZ(((InfiniEditTextPanelTopAreaComponent) aLambdaS7S0220000_17.l1).getCreationData(), aLambdaS7S0220000_17.z2)) {
                f = 9;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 4;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
        }
        return C0T3S.LIZ(setState, null, null, null, null, null, bool, null, null, null, null, null, null, null, c693630R2o, new C693630R2o(Integer.valueOf(iRoundToInt)), null, new C693630R2o(Boolean.valueOf(aLambdaS7S0220000_17.z3)), null, null, null, (Float) aLambdaS7S0220000_17.l0, 49610687);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS7S0220000_17 aLambdaS7S0220000_17, Object obj) {
        boolean z;
        boolean z2;
        int iRoundToInt;
        float f;
        DisplayMetrics displayMetrics;
        C0T3S setState = (C0T3S) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        InterfaceC737250SpE interfaceC737250SpEA0 = ((InfiniEditTextPanelTopAreaComponent) aLambdaS7S0220000_17.l1).A0();
        if (interfaceC737250SpEA0 != null && interfaceC737250SpEA0.aa()) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(!z);
        InfiniEditTextPanelTopAreaComponent infiniEditTextPanelTopAreaComponent = (InfiniEditTextPanelTopAreaComponent) aLambdaS7S0220000_17.l1;
        boolean z3 = aLambdaS7S0220000_17.z2;
        infiniEditTextPanelTopAreaComponent.getClass();
        if (C724810SOm.LIZ() && z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        C693630R2o c693630R2o = new C693630R2o(Boolean.valueOf(z2));
        if (aLambdaS7S0220000_17.z3) {
            if (C739640St5.LIZ(((InfiniEditTextPanelTopAreaComponent) aLambdaS7S0220000_17.l1).getCreationData(), aLambdaS7S0220000_17.z2)) {
                f = 9;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 4;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
        } else {
            iRoundToInt = 0;
        }
        return C0T3S.LIZ(setState, null, null, null, null, null, boolValueOf, null, null, null, null, null, null, null, c693630R2o, new C693630R2o(Integer.valueOf(iRoundToInt)), null, new C693630R2o(Boolean.valueOf(aLambdaS7S0220000_17.z3)), null, null, null, (Float) aLambdaS7S0220000_17.l0, 49610687);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0220000_17(C2237981Cbp c2237981Cbp, boolean z, boolean z2, IEditDataDelegate iEditDataDelegate, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2237981Cbp;
        this.z2 = z;
        this.z3 = z2;
        this.l0 = iEditDataDelegate;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS7S0220000_17(com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaComponent r3, boolean r4, boolean r5, java.lang.Float r6, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            int r7 = 2 - r7
            if (r7 == 0) goto L14
            r1 = r2
            r1.l1 = r3
            r1.z2 = r4
            r1.z3 = r5
            r1.l0 = r6
            r0 = 1
        L10:
            r1.<init>(r0)
            return
        L14:
            r1 = r2
            r1.l1 = r3
            r1.z3 = r4
            r1.z2 = r5
            r1.l0 = r6
            r0 = 1
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS7S0220000_17.<init>(com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelTopAreaComponent, boolean, boolean, java.lang.Float, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS7S0220000_17(boolean z, boolean z2, InfiniMusicPreloadComponent infiniMusicPreloadComponent, AVMusic aVMusic, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.z3 = z2;
        this.l1 = infiniMusicPreloadComponent;
        this.l0 = aVMusic;
    }
}
