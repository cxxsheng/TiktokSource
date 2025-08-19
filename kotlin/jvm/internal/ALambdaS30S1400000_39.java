package kotlin.jvm.internal;

import X.C11I4;
import X.C19545211Sd;
import X.C197307121m;
import android.content.Context;
import android.view.View;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.download.DownloadActionHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.mensa.external.MensaCommonHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* loaded from: classes35.dex */
public class ALambdaS30S1400000_39 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S1400000_39 aLambdaS30S1400000_39, Object obj) throws JSONException {
        ((DownloadActionHelper) aLambdaS30S1400000_39.l4).LIZ((Context) aLambdaS30S1400000_39.l2, (C19545211Sd) aLambdaS30S1400000_39.l3, aLambdaS30S1400000_39.s0, (Function2) aLambdaS30S1400000_39.l1);
        GamePromoteTrack.LJIILLIIL((C19545211Sd) aLambdaS30S1400000_39.l3, "success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S1400000_39 aLambdaS30S1400000_39, Object obj) {
        int i;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getId() == R.id._4lb_res_0x7f0ac672) {
            MensaCommonHelper mensaCommonHelper = MensaCommonHelper.LIZ;
            Aweme aweme = (Aweme) aLambdaS30S1400000_39.l1;
            String str = aLambdaS30S1400000_39.s0;
            IFeedViewHolder iFeedViewHolder = (IFeedViewHolder) aLambdaS30S1400000_39.l4;
            mensaCommonHelper.getClass();
            if (MensaCommonHelper.LJIIL(iFeedViewHolder, aweme, str)) {
                i = 0;
            } else {
                i = 8;
            }
            C11I4 c11i4 = ((C197307121m) aLambdaS30S1400000_39.l3).LIZIZ;
            c11i4.getClass();
            c11i4.LIZ.put(Integer.valueOf(it.hashCode()), Integer.valueOf(i));
        } else {
            C11I4 c11i42 = ((C197307121m) aLambdaS30S1400000_39.l3).LIZIZ;
            c11i42.getClass();
            c11i42.LIZ.put(Integer.valueOf(it.hashCode()), Integer.valueOf(it.getVisibility()));
        }
        List list = (List) aLambdaS30S1400000_39.l2;
        if (list == null || !list.contains(Integer.valueOf(it.getId()))) {
            it.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS30S1400000_39(Aweme aweme, Aweme aweme2, String str, IFeedViewHolder iFeedViewHolder, C197307121m c197307121m, List<Integer> list) {
        super(1);
        this.$t = list;
        this.l1 = aweme;
        this.s0 = aweme2;
        this.l4 = str;
        this.l3 = iFeedViewHolder;
        this.l2 = c197307121m;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS30S1400000_39(DownloadActionHelper downloadActionHelper, DownloadActionHelper downloadActionHelper2, Context context, C19545211Sd c19545211Sd, String str, Function2<? super Boolean, ? super Pair<Integer, String>, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l4 = downloadActionHelper;
        this.l2 = downloadActionHelper2;
        this.l3 = context;
        this.s0 = c19545211Sd;
        this.l1 = str;
    }
}
