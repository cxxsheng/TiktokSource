package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.FeedDataContextMonitor;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public class ALambdaS39S1201000_40 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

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
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S1201000_40 aLambdaS39S1201000_40) {
        FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate = (FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS39S1201000_40.l2;
        String str = aLambdaS39S1201000_40.s0;
        return (InsertResult) iFeedDataContextDelegate.LJIIZILJ(str, "insertItem", new ALambdaS25S1201000_40(iFeedDataContextDelegate, (Aweme) aLambdaS39S1201000_40.l1, aLambdaS39S1201000_40.i3, str, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S1201000_40 aLambdaS39S1201000_40) {
        FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate = (FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS39S1201000_40.l2;
        String str = aLambdaS39S1201000_40.s0;
        return (InsertResult) iFeedDataContextDelegate.LJIIZILJ(str, "insertItemWithResult", new ALambdaS25S1201000_40(iFeedDataContextDelegate, (Aweme) aLambdaS39S1201000_40.l1, aLambdaS39S1201000_40.i3, str, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS39S1201000_40 aLambdaS39S1201000_40) {
        FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate = (FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS39S1201000_40.l2;
        String str = aLambdaS39S1201000_40.s0;
        return (InsertResult) iFeedDataContextDelegate.LJIIZILJ(str, "insertItems", new ALambdaS25S1201000_40(iFeedDataContextDelegate, (FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS39S1201000_40.l1, (List<Aweme>) aLambdaS39S1201000_40.i3, (int) str, (String) 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS39S1201000_40 aLambdaS39S1201000_40) {
        FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate = (FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS39S1201000_40.l2;
        String str = aLambdaS39S1201000_40.s0;
        return (Boolean) iFeedDataContextDelegate.LJIIZILJ(str, "insertItemsForce", new ALambdaS25S1201000_40(iFeedDataContextDelegate, (FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS39S1201000_40.l1, (List<Aweme>) aLambdaS39S1201000_40.i3, (int) str, (String) 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS39S1201000_40 aLambdaS39S1201000_40) {
        FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate = (FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS39S1201000_40.l2;
        return (ReplaceResult) iFeedDataContextDelegate.LJIIZILJ(aLambdaS39S1201000_40.s0, "replaceItem", new ALambdaS88S0201000_40(iFeedDataContextDelegate, (Aweme) aLambdaS39S1201000_40.l1, aLambdaS39S1201000_40.i3, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS39S1201000_40 aLambdaS39S1201000_40) {
        FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate = (FeedDataContextMonitor.IFeedDataContextDelegate) aLambdaS39S1201000_40.l2;
        return (Boolean) iFeedDataContextDelegate.LJIIZILJ(aLambdaS39S1201000_40.s0, "replaceItemForce", new ALambdaS88S0201000_40(iFeedDataContextDelegate, (Aweme) aLambdaS39S1201000_40.l1, aLambdaS39S1201000_40.i3, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S1201000_40(FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate, String str, Aweme aweme, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = iFeedDataContextDelegate;
        this.s0 = str;
        this.l1 = aweme;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS39S1201000_40(FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate, FeedDataContextMonitor.IFeedDataContextDelegate iFeedDataContextDelegate2, String str, List<Aweme> list, int i) {
        super(0);
        this.$t = i;
        this.l2 = iFeedDataContextDelegate;
        this.s0 = iFeedDataContextDelegate2;
        this.l1 = str;
        this.i3 = list;
    }
}
