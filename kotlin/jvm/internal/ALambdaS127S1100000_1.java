package kotlin.jvm.internal;

import X.C1BQX;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.common.view.ECAISearchEditView;
import com.ss.android.ugc.aweme.service.RelationService;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes12.dex */
public class ALambdaS127S1100000_1 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS127S1100000_1 aLambdaS127S1100000_1, Object obj) {
        TextView textView = ((ECAISearchEditView) aLambdaS127S1100000_1.l1).G;
        if (textView != null) {
            textView.setText(aLambdaS127S1100000_1.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS127S1100000_1 aLambdaS127S1100000_1, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), aLambdaS127S1100000_1.s0).open();
            Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS127S1100000_1.l1).element;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS127S1100000_1 aLambdaS127S1100000_1, Object obj) {
        String authorUid;
        boolean z;
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.getAweme();
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        boolean z2 = true;
        if (Intrinsics.areEqual(authorUid, aLambdaS127S1100000_1.s0) && !RelationService.INSTANCE.isRecUserBigCard(it.getAweme())) {
            z = true;
        } else {
            z = false;
        }
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS127S1100000_1.l1;
        if (!booleanRef.element && !z) {
            z2 = false;
        }
        booleanRef.element = z2;
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS127S1100000_1 aLambdaS127S1100000_1, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setText(aLambdaS127S1100000_1.s0);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((FragmentActivity) aLambdaS127S1100000_1.l1, R.color.TextPrimary));
        textView.setTextSize(2, 15.0f);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS127S1100000_1 aLambdaS127S1100000_1, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("businessInHomeSideBar, biz:");
        sb.append(aLambdaS127S1100000_1.s0);
        sb.append(",  has:");
        sb.append(zBooleanValue);
        c1bqx.LIZLLL("HomeSideBarService", StringBuilderCache.release(sb));
        ((Function1) aLambdaS127S1100000_1.l1).invoke(Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S1100000_1(String str, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S1100000_1(ECAISearchEditView eCAISearchEditView, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = eCAISearchEditView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS127S1100000_1(String str, String str2, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S1100000_1(String str, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS127S1100000_1(String str, String str2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
    }
}
