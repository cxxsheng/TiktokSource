package kotlin.jvm.internal;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public class ALambdaS48S2100000_33 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS48S2100000_33 aLambdaS48S2100000_33, Object obj) {
        QLiveData<Bitmap> qLiveData;
        Bitmap bitmap = (Bitmap) obj;
        C2AcViewModel c2AcViewModel = (C2AcViewModel) aLambdaS48S2100000_33.l2;
        if (c2AcViewModel != null && (qLiveData = c2AcViewModel.h) != null) {
            qLiveData.setValue(bitmap);
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            Bundle bundle = new Bundle();
            String str = aLambdaS48S2100000_33.s1;
            String str2 = aLambdaS48S2100000_33.s0;
            bundle.putBoolean("smoothScroll", false);
            bundle.putString("enterType", str);
            bundle.putString("parentTabId", "homepage_hot_container");
            bundle.putString("enter_from", str2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("C2TabChangeHelper_toC2TabWithAnim_");
            sb.append(str);
            bundle.putString("route_cid", StringBuilderCache.release(sb));
            topTabAbility.switchToTab("homepage_square", bundle);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0211  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS48S2100000_33 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS48S2100000_33.invoke$1(kotlin.jvm.internal.ALambdaS48S2100000_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S2100000_33(String str, String str2, SeriesViewModel seriesViewModel, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = seriesViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS48S2100000_33(C2AcViewModel c2AcViewModel, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = c2AcViewModel;
        this.s1 = str;
        this.s0 = str2;
    }
}
