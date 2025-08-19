package kotlin.jvm.internal;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.data.FeedDataOperation;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.FeedDataContextMonitor;
import kotlin.jvm.functions.Function1;

/* loaded from: classes36.dex */
public class ALambdaS88S0201000_40 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS88S0201000_40 aLambdaS88S0201000_40, Object obj) {
        String string;
        FeedDataOperation feedDataOperation = (FeedDataOperation) obj;
        ReplaceResult replaceResultLJIILJJIL = ((FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS88S0201000_40.l1).LIZIZ.LJIILJJIL("none", (Aweme) aLambdaS88S0201000_40.l0, aLambdaS88S0201000_40.i2);
        Aweme aweme = (Aweme) aLambdaS88S0201000_40.l0;
        int i = aLambdaS88S0201000_40.i2;
        if (feedDataOperation != null) {
            if (replaceResultLJIILJJIL == null || (string = Integer.valueOf(replaceResultLJIILJJIL.LIZ).toString()) == null) {
                string = "-999";
            }
            feedDataOperation.appendParam("status_code", string);
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            feedDataOperation.appendParam("aid", aid);
            feedDataOperation.appendParam("position", String.valueOf(i));
            feedDataOperation.appendParam("size", ProfileManager.VERSION);
        }
        return replaceResultLJIILJJIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS88S0201000_40 aLambdaS88S0201000_40, Object obj) {
        String str;
        FeedDataOperation feedDataOperation = (FeedDataOperation) obj;
        Boolean boolValueOf = Boolean.valueOf(((FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS88S0201000_40.l1).LIZIZ.LJFF("none", (Aweme) aLambdaS88S0201000_40.l0, aLambdaS88S0201000_40.i2));
        int i = aLambdaS88S0201000_40.i2;
        Aweme aweme = (Aweme) aLambdaS88S0201000_40.l0;
        boolean zBooleanValue = boolValueOf.booleanValue();
        if (feedDataOperation != null) {
            if (zBooleanValue) {
                str = "0";
            } else {
                str = "-999";
            }
            feedDataOperation.appendParam("status_code", str);
            feedDataOperation.appendParam("position", String.valueOf(i));
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            feedDataOperation.appendParam("aid", aid);
            feedDataOperation.appendParam("size", ProfileManager.VERSION);
        }
        return boolValueOf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S0201000_40(FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate, Aweme aweme, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = iFeedDataContextDelegate;
        this.l0 = aweme;
        this.i2 = i;
    }
}
