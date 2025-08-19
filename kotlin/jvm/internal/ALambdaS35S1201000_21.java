package kotlin.jvm.internal;

import X.C0Y3F;
import X.C0Y3G;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoListenerDelegate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ALambdaS35S1201000_21 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S1201000_21 aLambdaS35S1201000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS35S1201000_21.l2).LIZIZ();
        String str = aLambdaS35S1201000_21.s0;
        int i = aLambdaS35S1201000_21.i3;
        JSONObject jSONObject = (JSONObject) aLambdaS35S1201000_21.l1;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3F) it.next()).onPlayerInternalEvent(str, i, jSONObject);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S1201000_21 aLambdaS35S1201000_21) {
        Set<C0Y3F> setLIZIZ = ((SearchVideoListenerDelegate) aLambdaS35S1201000_21.l2).LIZIZ();
        String str = aLambdaS35S1201000_21.s0;
        IResolution iResolution = (IResolution) aLambdaS35S1201000_21.l1;
        int i = aLambdaS35S1201000_21.i3;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLIZIZ, 10));
        Iterator<T> it = setLIZIZ.iterator();
        while (it.hasNext()) {
            ((C0Y3G) it.next()).onVideoBitrateChanged(str, iResolution, i);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S1201000_21(SearchVideoListenerDelegate searchVideoListenerDelegate, String str, int i, JSONObject jSONObject, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = searchVideoListenerDelegate;
        this.s0 = str;
        this.i3 = i;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S1201000_21(SearchVideoListenerDelegate searchVideoListenerDelegate, String str, IResolution iResolution, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = searchVideoListenerDelegate;
        this.s0 = str;
        this.l1 = iResolution;
        this.i3 = i;
    }
}
