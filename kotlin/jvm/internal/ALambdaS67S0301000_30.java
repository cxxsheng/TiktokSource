package kotlin.jvm.internal;

import X.C1407180mc5;
import X.C1447800nfb;
import X.C1447890nfk;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.android.live.broadcast.dialog.MultiProcessLoadingDialog;
import com.bytedance.android.live.broadcastgame.effectgame.base.SafeThreadEffectFetchCallBackDelegate;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes25.dex */
public class ALambdaS67S0301000_30 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS67S0301000_30 aLambdaS67S0301000_30) {
        Bitmap bitmap = C1407180mc5.LIZIZ;
        if (bitmap != null) {
            MultiProcessLoadingDialog multiProcessLoadingDialog = (MultiProcessLoadingDialog) aLambdaS67S0301000_30.l1;
            Context context = (Context) aLambdaS67S0301000_30.l0;
            C1447890nfk c1447890nfk = (C1447890nfk) aLambdaS67S0301000_30.l2;
            int i = aLambdaS67S0301000_30.i3;
            if (multiProcessLoadingDialog != null) {
                multiProcessLoadingDialog.setBitmap(bitmap);
            }
            C1447800nfb.LIZIZ((Activity) context, multiProcessLoadingDialog, c1447890nfk, i, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS67S0301000_30 aLambdaS67S0301000_30) {
        ((SafeThreadEffectFetchCallBackDelegate) aLambdaS67S0301000_30.l2).LIZ.LIZLLL(aLambdaS67S0301000_30.i3, (Sticker) aLambdaS67S0301000_30.l1, (ExceptionResult) aLambdaS67S0301000_30.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S0301000_30(SafeThreadEffectFetchCallBackDelegate safeThreadEffectFetchCallBackDelegate, int i, Sticker sticker, ExceptionResult exceptionResult, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = safeThreadEffectFetchCallBackDelegate;
        this.i3 = i;
        this.l1 = sticker;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS67S0301000_30(MultiProcessLoadingDialog multiProcessLoadingDialog, Context context, C1447890nfk c1447890nfk, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = multiProcessLoadingDialog;
        this.l0 = context;
        this.l2 = c1447890nfk;
        this.i3 = i;
    }
}
