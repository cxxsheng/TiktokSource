package com.ss.android.ugc.aweme.goldbooster.entrance;

import X.AbstractC1143580fkv;
import X.AbstractC1143730flA;
import X.C1139240fdv;
import X.C1143660fl3;
import X.C1143680fl5;
import X.C1143700fl7;
import X.C779860Ubl;
import X.C786620Umf;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.ss.android.ugc.aweme.goldbooster.ExtKt;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.EntranceComponents;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.OperateLevel;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.TipsData;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TipsFrame extends AbstractC1143580fkv<TipsData> {
    public static int LJIIIZ = 8;
    public static String LJIIJ = "";
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(287));
    public Disposable LJ;
    public Disposable LJFF;
    public TextView LJI;
    public C1143660fl3 LJII;
    public TipsData LJIIIIZZ;

    @Override // X.AbstractC1143580fkv
    public final void LIZLLL() {
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
            this.LJ = null;
        }
        if (this.LJFF != null && (!r0.isDisposed())) {
            Disposable disposable2 = this.LJFF;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.LJFF = null;
        }
    }

    public final void LJ() {
        C779860Ubl.LIZ("gold_entrance", "TipsFrame Recover default");
        this.LJIIIIZZ = null;
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
            this.LJ = null;
        }
        C1143700fl7 c1143700fl7 = C1143680fl5.LIZ;
        EntranceComponents components = EntranceComponents.Tips;
        synchronized (c1143700fl7) {
            Intrinsics.checkNotNullParameter(components, "components");
            HashMap<EntranceComponents, AbstractC1143730flA> map = C1143700fl7.b;
            if (map.get(components) != null) {
                map.remove(components);
            }
        }
        C1143700fl7.LIZLLL(components);
        if (!C1139240fdv.LIZ()) {
            IOperator.Companion companion = IOperator.Companion;
            OperateLevel.Companion.getClass();
            companion.from(OperateLevel.LIZJ).operate((TipsData) ExtKt.LIZJ.getValue());
        } else {
            TextView textView = this.LJI;
            if (textView != null) {
                textView.setVisibility(8);
            }
            LJIIIZ = 8;
        }
    }

    @Override // X.AbstractC1143580fkv
    public final View LIZ(Context context, FrameLayout parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        TextView textView = new TextView(context);
        this.LJI = textView;
        textView.setVisibility(4);
        this.LJII = new C1143660fl3(this.LJI);
        Pair<String, ? extends Drawable> pair = C786620Umf.LIZ;
        this.LJFF = C786620Umf.LJ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 106), 58), new AConsumerS112S0100000_25((Function1) AFLambdaS356S0000000_4.get$arr$(340), 58));
        return textView;
    }
}
