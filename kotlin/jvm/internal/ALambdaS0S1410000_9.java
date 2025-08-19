package kotlin.jvm.internal;

import X.C2268221DjV;
import X.C433100Grp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic;
import com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.panel.prop.PropDetailFeedPanel;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S1410000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public boolean z5;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1410000_9 aLambdaS0S1410000_9, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2268221DjV.LIZ().LJJJJLI().setCollectionChanged(true);
        String id = aLambdaS0S1410000_9.s0;
        boolean z = !aLambdaS0S1410000_9.z5;
        Intrinsics.checkNotNullParameter(id, "id");
        if (C433100Grp.LIZ == null) {
            C433100Grp.LIZ = new LinkedHashMap();
        }
        Map<String, Boolean> map = C433100Grp.LIZ;
        if (map != null) {
            map.put(id, Boolean.valueOf(z));
        }
        ((RecordInspireBottomPresenterLogic) aLambdaS0S1410000_9.l4).LJIIL(!aLambdaS0S1410000_9.z5);
        ((RecordInspireBottomPresenterLogic) aLambdaS0S1410000_9.l4).LJII(true ^ aLambdaS0S1410000_9.z5, (TmpMaterialDetail) aLambdaS0S1410000_9.l3, (Aweme) aLambdaS0S1410000_9.l1, (ICategory) aLambdaS0S1410000_9.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1410000_9 aLambdaS0S1410000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS20S0010000_9(aLambdaS0S1410000_9.z5, 3)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS10S1210000_12(aLambdaS0S1410000_9.s0, (PropDetailFeedPanel) aLambdaS0S1410000_9.l4, aLambdaS0S1410000_9.z5, (Aweme) aLambdaS0S1410000_9.l2, 6)));
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS232S0300000_9((InteractStickerStruct) aLambdaS0S1410000_9.l3, (Music) aLambdaS0S1410000_9.l1, (PropDetailFeedPanel) aLambdaS0S1410000_9.l4, 10)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1410000_9(String str, boolean z, RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic, TmpMaterialDetail tmpMaterialDetail, Aweme aweme, ICategory iCategory, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.z5 = z;
        this.l4 = recordInspireBottomPresenterLogic;
        this.l3 = tmpMaterialDetail;
        this.l1 = aweme;
        this.l2 = iCategory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S1410000_9(boolean z, String str, PropDetailFeedPanel propDetailFeedPanel, Aweme aweme, InteractStickerStruct interactStickerStruct, Music music, int i) {
        super(1);
        this.$t = i;
        this.z5 = z;
        this.s0 = str;
        this.l4 = propDetailFeedPanel;
        this.l2 = aweme;
        this.l3 = interactStickerStruct;
        this.l1 = music;
    }
}
