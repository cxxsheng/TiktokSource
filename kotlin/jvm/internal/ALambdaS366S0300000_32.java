package kotlin.jvm.internal;

import X.C0AKG;
import X.C1626890sKS;
import X.C260300A1x;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.ShortTouchRetrofitApi;
import com.bytedance.android.livesdk.chatroom.viewmodule.CommonShortTouchWidget;
import com.bytedance.android.livesdk.interactivity.InteractivityContext;
import com.bytedance.android.livesdk.interactivity.InteractivityContextInitHelper;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes27.dex */
public class ALambdaS366S0300000_32 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS366S0300000_32(CommonShortTouchWidget commonShortTouchWidget, ShortTouchRetrofitApi shortTouchRetrofitApi, C1626890sKS c1626890sKS, int i) {
        super(3);
        this.$t = i;
        this.l2 = commonShortTouchWidget;
        this.l1 = shortTouchRetrofitApi;
        this.l0 = c1626890sKS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS366S0300000_32(InteractivityContext interactivityContext, RoomContext roomContext, CompositeDisposable compositeDisposable, int i) {
        super(3);
        this.$t = i;
        this.l1 = interactivityContext;
        this.l2 = roomContext;
        this.l0 = compositeDisposable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS366S0300000_32 aLambdaS366S0300000_32, Object obj, Object obj2, Object obj3) {
        long j;
        C0AKG c0akg = (C0AKG) obj;
        BackendGeneratedData backendGeneratedData = (BackendGeneratedData) obj2;
        BackendItem backendItem = (BackendItem) obj3;
        CommonShortTouchWidget commonShortTouchWidget = (CommonShortTouchWidget) aLambdaS366S0300000_32.l2;
        if (!commonShortTouchWidget.c) {
            commonShortTouchWidget.c = true;
            if (backendGeneratedData != null) {
                j = backendGeneratedData.now;
            } else {
                j = 0;
            }
            if (backendItem != null) {
                j = backendItem.now;
            }
            if (c0akg != null) {
                commonShortTouchWidget.xh(c0akg, j);
            } else if (!commonShortTouchWidget.isDestroyed) {
                commonShortTouchWidget.uh((ShortTouchRetrofitApi) aLambdaS366S0300000_32.l1, (C1626890sKS) aLambdaS366S0300000_32.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS366S0300000_32 aLambdaS366S0300000_32, Object obj, Object obj2, Object obj3) {
        C260300A1x c260300A1x = (C260300A1x) obj;
        if (c260300A1x != null) {
            InteractivityContextInitHelper.LIZIZ(c260300A1x, (InteractivityContext) aLambdaS366S0300000_32.l1, (RoomContext) aLambdaS366S0300000_32.l2);
        } else {
            InteractivityContextInitHelper.LIZJ((RoomContext) aLambdaS366S0300000_32.l2, (InteractivityContext) aLambdaS366S0300000_32.l1, (CompositeDisposable) aLambdaS366S0300000_32.l0);
        }
        return Unit.INSTANCE;
    }
}
