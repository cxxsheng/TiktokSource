package kotlin.jvm.internal;

import X.AbstractC2194381Anh;
import X.C1374070lkg;
import X.C2193431AmA;
import android.view.View;
import android.widget.TextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaDiversionPopupCenter;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public class ALambdaS59S0500000_29 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS59S0500000_29 aLambdaS59S0500000_29) {
        ((AbsToolbarItemConfiguration) aLambdaS59S0500000_29.l0).LJIJJLI((SmartImageView) aLambdaS59S0500000_29.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS59S0500000_29 aLambdaS59S0500000_29) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS59S0500000_29.l2;
        objectRef.element = Boolean.TRUE;
        DanmuEmojiUtil.LJI((Ref.ObjectRef) aLambdaS59S0500000_29.l1, (Ref.ObjectRef) aLambdaS59S0500000_29.l3, objectRef, (Function1) aLambdaS59S0500000_29.l4, (C1374070lkg) aLambdaS59S0500000_29.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS59S0500000_29 aLambdaS59S0500000_29) {
        MiniLunaPlayParams miniLunaPlayParams;
        PageContext pageContext;
        MiniLunaCommonParams miniLunaCommonParams = (MiniLunaCommonParams) aLambdaS59S0500000_29.l0;
        AbstractC2194381Anh abstractC2194381Anh = ((C2193431AmA) aLambdaS59S0500000_29.l4).c;
        if (abstractC2194381Anh == null || (miniLunaPlayParams = abstractC2194381Anh.LJIIJJI()) == null) {
            miniLunaPlayParams = new MiniLunaPlayParams(null, "", "", "", "", "", "", false, null, null, null, null, null, null, null);
        }
        HashMap map = (HashMap) aLambdaS59S0500000_29.l1;
        map.put("status", "success");
        MiniLunaLoggerUtil.LJIIJJI(miniLunaCommonParams, miniLunaPlayParams, 0, map);
        MiniLunaDiversionPopupCenter miniLunaDiversionPopupCenter = MiniLunaDiversionPopupCenter.LIZ;
        AbstractC2194381Anh abstractC2194381Anh2 = ((C2193431AmA) aLambdaS59S0500000_29.l4).c;
        String originalID = null;
        if (abstractC2194381Anh2 != null) {
            pageContext = abstractC2194381Anh2.b;
        } else {
            pageContext = null;
        }
        TrackPlayable trackPlayable = (TrackPlayable) aLambdaS59S0500000_29.l3;
        miniLunaDiversionPopupCenter.getClass();
        MiniLunaDiversionPopupCenter.LJ(pageContext, trackPlayable);
        Function2 function2 = (Function2) aLambdaS59S0500000_29.l2;
        if (function2 != null) {
            Boolean bool = Boolean.TRUE;
            String originalID2 = ((TrackPlayable) aLambdaS59S0500000_29.l3).getOriginalID();
            TrackPlayable trackPlayable2 = ((C2193431AmA) aLambdaS59S0500000_29.l4).e;
            if (trackPlayable2 != null) {
                originalID = trackPlayable2.getOriginalID();
            }
            function2.invoke(bool, Boolean.valueOf(Intrinsics.areEqual(originalID2, originalID)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS59S0500000_29(Ref.ObjectRef objectRef, Ref.ObjectRef<Boolean> objectRef2, Ref.ObjectRef<Boolean> objectRef3, Ref.ObjectRef<Boolean> objectRef4, Function1<? super C1374070lkg, Unit> function1, C1374070lkg c1374070lkg) {
        super(0);
        this.$t = c1374070lkg;
        this.l2 = objectRef;
        this.l1 = objectRef2;
        this.l3 = objectRef3;
        this.l4 = objectRef4;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS59S0500000_29(AbsToolbarItemConfiguration absToolbarItemConfiguration, SmartImageView smartImageView, TextView textView, View view, View view2, int i) {
        super(0);
        this.$t = i;
        this.l0 = absToolbarItemConfiguration;
        this.l2 = smartImageView;
        this.l1 = textView;
        this.l4 = view;
        this.l3 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS59S0500000_29(MiniLunaCommonParams miniLunaCommonParams, MiniLunaCommonParams miniLunaCommonParams2, C2193431AmA c2193431AmA, HashMap<String, String> map, TrackPlayable trackPlayable, Function2<? super Boolean, ? super Boolean, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l0 = miniLunaCommonParams;
        this.l4 = miniLunaCommonParams2;
        this.l1 = c2193431AmA;
        this.l3 = map;
        this.l2 = trackPlayable;
    }
}
