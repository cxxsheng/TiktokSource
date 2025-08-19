package kotlin.jvm.internal;

import X.C1DMJ;
import X.C1DMK;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.choosemusic.fragment.SearchMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.model.MusicSearchSuggestWordsResponse;
import com.ss.android.ugc.aweme.payment.ability.PaymentBlockAbility;
import com.ss.android.ugc.aweme.privacy.PublishPermissionDialog;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS13S0120000_48 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS13S0120000_48 aLambdaS13S0120000_48, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            ((PaymentBlockAbility) aLambdaS13S0120000_48.l0).LJIL(true, aLambdaS13S0120000_48.z2, aLambdaS13S0120000_48.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS13S0120000_48 aLambdaS13S0120000_48, Object obj) {
        if (((PublishPermissionDialog) aLambdaS13S0120000_48.l0).isNeedSetPrivacy(((Number) obj).intValue())) {
            ((PublishPermissionDialog) aLambdaS13S0120000_48.l0).handleClickPrivacyItem(aLambdaS13S0120000_48.z2, aLambdaS13S0120000_48.z1);
            ((PublishPermissionDialog) aLambdaS13S0120000_48.l0).changePermissionItemStatus();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS13S0120000_48 aLambdaS13S0120000_48, Object obj) {
        String strLIZIZ;
        Object next;
        C1DMK c1dmk;
        List<C1DMK> listLIZIZ;
        MusicSearchSuggestWordsResponse musicSearchSuggestWordsResponse = (MusicSearchSuggestWordsResponse) obj;
        if (musicSearchSuggestWordsResponse != null) {
            boolean z = aLambdaS13S0120000_48.z1;
            SearchMusicDataModel searchMusicDataModel = (SearchMusicDataModel) aLambdaS13S0120000_48.l0;
            boolean z2 = aLambdaS13S0120000_48.z2;
            List<C1DMJ> data = musicSearchSuggestWordsResponse.getData();
            if (data != null) {
                Iterator<T> it = data.iterator();
                while (true) {
                    strLIZIZ = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C1DMJ) next).LIZ(), "recom")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1DMJ c1dmj = (C1DMJ) next;
                if (c1dmj != null) {
                    if (z && (listLIZIZ = c1dmj.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
                        searchMusicDataModel.q.LIZIZ = c1dmj.LIZIZ();
                    }
                    if (z2) {
                        List<C1DMK> listLIZIZ2 = c1dmj.LIZIZ();
                        if (listLIZIZ2 != null && (c1dmk = (C1DMK) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ2)) != null) {
                            strLIZIZ = c1dmk.LIZIZ();
                        }
                        ((LiveData) searchMusicDataModel.I.getValue()).setValue(strLIZIZ);
                    }
                }
            }
            if (z) {
                searchMusicDataModel.il1();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0120000_48(boolean z, SearchMusicDataModel searchMusicDataModel, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = searchMusicDataModel;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0120000_48(PaymentBlockAbility paymentBlockAbility, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = paymentBlockAbility;
        this.z2 = z;
        this.z1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS13S0120000_48(PublishPermissionDialog publishPermissionDialog, boolean z, boolean z2, int i) {
        super(1);
        this.$t = i;
        this.l0 = publishPermissionDialog;
        this.z2 = z;
        this.z1 = z2;
    }
}
