package kotlin.jvm.internal;

import X.C0LR9;
import X.C0MCT;
import android.view.View;
import cn.ever.cloud.utils.error.ErrorCode;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MentionState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.TimeState;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public class ALambdaS28S0001000_13 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S0001000_13(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S0001000_13 aLambdaS28S0001000_13, Object obj) {
        ErrorCode it = (ErrorCode) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(Intrinsics.compare(it.getCode(), aLambdaS28S0001000_13.i0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S0001000_13 aLambdaS28S0001000_13, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS28S0001000_13.i0 && (it instanceof DmtEditText)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS28S0001000_13 aLambdaS28S0001000_13, Object obj) {
        boolean z;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == aLambdaS28S0001000_13.i0 && (it instanceof DmtEditText)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS28S0001000_13 aLambdaS28S0001000_13, Object obj) {
        MentionState setState = (MentionState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(null, setState.textSizeSp, Integer.valueOf(aLambdaS28S0001000_13.i0), false, setState.isSender);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS28S0001000_13 aLambdaS28S0001000_13, Object obj) {
        NoticeState setState = (NoticeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.info, setState.isWallpaperSet, setState.belowInfo, setState.msg, setState.content, setState.smartAssistantTipsData, setState.groupNoticeData, aLambdaS28S0001000_13.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS28S0001000_13 aLambdaS28S0001000_13, Object obj) {
        TimeState setState = (TimeState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.text, setState.contentDescription, setState.unreadTipsInfoVisible, setState.hasWallpaper, setState.visible, aLambdaS28S0001000_13.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS28S0001000_13 aLambdaS28S0001000_13, Object obj) {
        C0LR9 setState = (C0LR9) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS28S0001000_13.i0;
        setState.getClass();
        return new C0LR9(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS28S0001000_13 aLambdaS28S0001000_13, Object obj) {
        C0MCT setState = (C0MCT) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS28S0001000_13.i0;
        setState.getClass();
        return new C0MCT(i, true);
    }
}
