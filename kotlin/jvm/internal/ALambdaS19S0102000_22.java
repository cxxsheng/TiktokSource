package kotlin.jvm.internal;

import X.InterfaceC942950aXK;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.mixfeed.player.program.SearchVSStatusListenerDelegate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes16.dex */
public class ALambdaS19S0102000_22 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S0102000_22 aLambdaS19S0102000_22) {
        Set<InterfaceC942950aXK> setLJI = ((SearchVSStatusListenerDelegate) aLambdaS19S0102000_22.l0).LJI();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLJI, 10));
        Iterator<T> it = setLJI.iterator();
        while (it.hasNext()) {
            ((InterfaceC942950aXK) it.next()).LIZIZ();
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S0102000_22 aLambdaS19S0102000_22) {
        LivePlayerClient livePlayerClient = (LivePlayerClient) aLambdaS19S0102000_22.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoSizeChanged()  stream size ->  width : ");
        sb.append(aLambdaS19S0102000_22.i2);
        sb.append(", height : ");
        sb.append(aLambdaS19S0102000_22.i1);
        LivePlayerClient.log$default(livePlayerClient, StringBuilderCache.release(sb), null, false, 2, null);
        LivePlayerClient livePlayerClient2 = (LivePlayerClient) aLambdaS19S0102000_22.l0;
        if (livePlayerClient2.extraSurfaceController.LJII) {
            livePlayerClient2.setVideoSize(TuplesKt.to(Integer.valueOf(aLambdaS19S0102000_22.i2), Integer.valueOf(aLambdaS19S0102000_22.i1)));
        } else {
            livePlayerClient2.setVideoSize(TuplesKt.to(Integer.valueOf(aLambdaS19S0102000_22.i2), Integer.valueOf(aLambdaS19S0102000_22.i1)));
            ((LivePlayerClient) aLambdaS19S0102000_22.l0).getEventHub().getVideoSizeChanged().setValue(((LivePlayerClient) aLambdaS19S0102000_22.l0).getVideoSize());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0102000_22(LivePlayerClient livePlayerClient, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = livePlayerClient;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S0102000_22(SearchVSStatusListenerDelegate searchVSStatusListenerDelegate, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = searchVSStatusListenerDelegate;
        this.i2 = i;
        this.i1 = i2;
    }
}
