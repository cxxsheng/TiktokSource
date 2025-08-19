package com.ss.android.ugc.aweme.view;

import X.C0S0W;
import X.C0S0Y;
import X.C1386110m46;
import X.C1386130m48;
import X.C1473905j4;
import X.C2144208Ll;
import X.C2144308Lm;
import X.C744750T3e;
import X.InterfaceC1386040m3z;
import X.InterfaceC1386190m4E;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class DuxPopoverPrompt extends DuxMultiStylePrompt {
    public final Activity LJ;
    public final View LJFF;
    public final boolean LJI;
    public final int LJII;
    public final Function0<Unit> LJIIIIZZ;
    public final int LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public int LJIIL;
    public ArrowLocation LJIILIIL;

    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    public final boolean LIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    public final String LIZIZ() {
        return "bubble";
    }

    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    public final void LIZJ() {
        LJII().dismiss();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ArrowLocation {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ArrowLocation[] $VALUES;
        public static final ArrowLocation LEFT;
        public static final ArrowLocation MIDDLE;
        public static final ArrowLocation RIGHT;

        public static EnumEntries<ArrowLocation> getEntries() {
            return $ENTRIES;
        }

        public static ArrowLocation[] values() {
            return (ArrowLocation[]) $VALUES.clone();
        }

        static {
            ArrowLocation arrowLocation = new ArrowLocation("LEFT", 0);
            LEFT = arrowLocation;
            ArrowLocation arrowLocation2 = new ArrowLocation("MIDDLE", 1);
            MIDDLE = arrowLocation2;
            ArrowLocation arrowLocation3 = new ArrowLocation("RIGHT", 2);
            RIGHT = arrowLocation3;
            ArrowLocation[] arrowLocationArr = {arrowLocation, arrowLocation2, arrowLocation3};
            $VALUES = arrowLocationArr;
            $ENTRIES = EnumEntriesKt.enumEntries(arrowLocationArr);
        }

        public static ArrowLocation valueOf(String str) {
            return (ArrowLocation) Enum.valueOf(ArrowLocation.class, str);
        }

        public ArrowLocation(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    public final boolean LIZLLL() {
        return LJII().isShowing();
    }

    public final InterfaceC1386040m3z LJII() {
        return (InterfaceC1386040m3z) this.LJIIJ.getValue();
    }

    public InterfaceC1386040m3z LJIIIIZZ() throws Throwable {
        boolean z;
        int i;
        int i2;
        C2144308Lm c2144308Lm = new C2144308Lm(this.LJ);
        Iterator<C0S0Y> it = this.LIZIZ.LIZ.iterator();
        while (true) {
            z = false;
            int iIntValue = 0;
            int iIntValue2 = 0;
            if (!it.hasNext()) {
                break;
            }
            C0S0Y next = it.next();
            if (next.LIZJ) {
                Integer num = next.LIZIZ;
                CharSequence charSequence = next.LIZ;
                Integer num2 = next.LIZLLL;
                ALambdaS901S0100000_17 aLambdaS901S0100000_17 = new ALambdaS901S0100000_17(next, 759);
                ArrayList<C744750T3e> arrayList = c2144308Lm.LIZIZ;
                if (num != null) {
                    iIntValue2 = num.intValue();
                }
                arrayList.add(new C744750T3e(iIntValue2, charSequence, num2, true, aLambdaS901S0100000_17));
            } else {
                Integer num3 = next.LIZIZ;
                CharSequence charSequence2 = next.LIZ;
                Integer num4 = next.LIZLLL;
                ALambdaS901S0100000_17 aLambdaS901S0100000_172 = new ALambdaS901S0100000_17(next, 760);
                ArrayList<C744750T3e> arrayList2 = c2144308Lm.LIZIZ;
                if (num3 != null) {
                    iIntValue = num3.intValue();
                }
                arrayList2.add(new C744750T3e(iIntValue, charSequence2, num4, false, aLambdaS901S0100000_172));
            }
        }
        if (this.LJI) {
            c2144308Lm.LIZJ = true;
        }
        int i3 = this.LJII;
        if (i3 > 0) {
            c2144308Lm.LIZLLL = i3;
        }
        C2144208Ll c2144208Ll = new C2144208Ll(c2144308Lm.LIZ);
        c2144208Ll.a = c2144308Lm.LIZIZ;
        c2144208Ll.b = c2144308Lm.LIZJ;
        c2144208Ll.c = c2144308Lm.LIZLLL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c2144208Ll.getContext()), R.layout.__res_0x7f0d1f6d, c2144208Ll, true);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2144208Ll, R.id.m6w);
        if (c2144208Ll.c > 0) {
            Context context = c2144208Ll.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iDip2Px = (int) UIUtils.dip2Px(context, c2144208Ll.c);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = iDip2Px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        }
        if (c2144208Ll.b) {
            i = R.color.__res_0x7f0600f2;
            i2 = R.color.TextPrimary;
        } else {
            i = R.color.LineReverse2;
            i2 = R.color.__res_0x7f0612dc;
        }
        Iterator<C744750T3e> it2 = c2144208Ll.a.iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            C744750T3e next2 = it2.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C744750T3e c744750T3e = next2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c2144208Ll.getContext()), R.layout.__res_0x7f0d1f6e, viewGroup, z);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jqf);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nc5);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2y8_res_0x7f0abc03);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c744750T3e, 1187));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(c744750T3e.LIZIZ);
            C1473905j4.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vag);
            if (i4 == 0) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2144208Ll.getContext(), i)));
            }
            if (c744750T3e.LIZ != 0) {
                imageView.setVisibility(0);
                imageView.setImageResource(c744750T3e.LIZ);
            } else {
                imageView.setVisibility(8);
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                Context context2 = c2144208Ll.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                ((LinearLayout.LayoutParams) layoutParams2).leftMargin = (int) UIUtils.dip2Px(context2, 21.0f);
            }
            CharSequence charSequence3 = c744750T3e.LIZIZ;
            if (charSequence3 != null) {
                textView.setText(charSequence3);
            }
            Integer num5 = c744750T3e.LIZJ;
            if (num5 != null) {
                Intrinsics.checkNotNull(num5);
                textView.setTextSize(1, num5.intValue());
            } else {
                textView.setTextSize(2, 15.0f);
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2144208Ll.getContext(), i2));
            if (c744750T3e.LIZLLL) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2144208Ll.getContext(), R.color.__res_0x7f0601e7));
            }
            viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            i4 = i5;
            z = false;
        }
        Activity activity = this.LJ;
        C1386130m48 c1386130m48 = new C1386130m48();
        c1386130m48.LIZLLL(c2144208Ll);
        c1386130m48.LIZ(this.LJIIIZ);
        C1386110m46 c1386110m46 = c1386130m48.LIZ;
        c1386110m46.LIZLLL = z;
        c1386110m46.LIZIZ = -1L;
        c1386110m46.LJIJI = true;
        c1386110m46.LJJ = new InterfaceC1386190m4E() { // from class: X.0T3f
            @Override // X.InterfaceC1386190m4E
            public final void bubbleDismiss() {
                Function0<Unit> function0 = this.LIZ.LJIIIIZZ;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        };
        return CreativeStylePopoverFactory.LIZ(activity, 1116, c1386130m48);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
    @Override // com.ss.android.ugc.aweme.view.DuxMultiStylePrompt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.view.DuxPopoverPrompt.LJFF(int, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxPopoverPrompt(Activity activity, C0S0W config, View anchor, boolean z, int i, Function0<Unit> function0) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        super(activity, config);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.LJ = activity;
        this.LJFF = anchor;
        this.LJI = z;
        this.LJII = i;
        this.LJIIIIZZ = function0;
        if (z) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = ColorUtils.compositeColors(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f061ba3), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f061bd2));
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f061bd5);
        }
        this.LJIIIZ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 861));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(811));
        this.LJIIL = 80;
        this.LJIILIIL = ArrowLocation.LEFT;
    }

    public /* synthetic */ DuxPopoverPrompt(Activity activity, C0S0W c0s0w, View view, boolean z, int i, Function0 function0, int i2) {
        this(activity, c0s0w, view, z, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? null : function0);
    }
}
