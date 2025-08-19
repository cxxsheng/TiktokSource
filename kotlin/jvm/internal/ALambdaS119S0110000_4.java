package kotlin.jvm.internal;

import X.C1025120cfr;
import X.C21020085f;
import android.view.MotionEvent;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OVideoPlayerPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes45.dex */
public class ALambdaS119S0110000_4 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS119S0110000_4 aLambdaS119S0110000_4) {
        boolean z;
        if (!((Boolean) ((Function0) aLambdaS119S0110000_4.l0).invoke()).booleanValue() && aLambdaS119S0110000_4.z1) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS119S0110000_4 aLambdaS119S0110000_4) {
        boolean z;
        if (((Boolean) ((Function0) aLambdaS119S0110000_4.l0).invoke()).booleanValue() && !aLambdaS119S0110000_4.z1) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS119S0110000_4 aLambdaS119S0110000_4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchTouchEvent event ");
        sb.append(((MotionEvent) aLambdaS119S0110000_4.l0).getAction());
        sb.append(" result: ");
        sb.append(aLambdaS119S0110000_4.z1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS119S0110000_4 aLambdaS119S0110000_4) {
        C21020085f c21020085f;
        MutableLiveData<Boolean> mutableLiveData;
        C1025120cfr c1025120cfr = ((FamiliarFollowButtonPresenter) aLambdaS119S0110000_4.l0).LJJIZ().feedItemFragment;
        if (c1025120cfr != null && c1025120cfr.isAdded() && (c21020085f = (C21020085f) ViewModelProviders.of(c1025120cfr).get(C21020085f.class)) != null && (mutableLiveData = c21020085f.a) != null) {
            mutableLiveData.postValue(Boolean.valueOf(aLambdaS119S0110000_4.z1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS119S0110000_4 aLambdaS119S0110000_4) {
        OVideoPlayerPresenter oVideoPlayerPresenter = (OVideoPlayerPresenter) aLambdaS119S0110000_4.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPlay，aid = (");
        LandscapeFeedItem landscapeFeedItem = ((OVideoPlayerPresenter) aLambdaS119S0110000_4.l0).u;
        String aid = null;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        sb.append(')');
        oVideoPlayerPresenter.LLLJL(StringBuilderCache.release(sb));
        ((OVideoPlayerPresenter) aLambdaS119S0110000_4.l0).LLLL(aLambdaS119S0110000_4.z1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0110000_4(MotionEvent motionEvent, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = motionEvent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0110000_4(OVideoPlayerPresenter oVideoPlayerPresenter, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = oVideoPlayerPresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS119S0110000_4(Function0 function0, Function0<Boolean> function02, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l0 = function0;
        this.z1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS119S0110000_4(FamiliarFollowButtonPresenter familiarFollowButtonPresenter, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = familiarFollowButtonPresenter;
        this.z1 = z;
    }
}
