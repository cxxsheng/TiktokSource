package kotlin.jvm.internal;

import X.AbstractC380560EpH;
import androidx.compose.ui.platform.AndroidComposeView;
import com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes54.dex */
public class ALambdaS122S0110000_8 extends Lambda implements Function0 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS122S0110000_8 aLambdaS122S0110000_8) {
        if (aLambdaS122S0110000_8.z1) {
            ((AndroidComposeView) aLambdaS122S0110000_8.l0).clearFocus();
        } else {
            ((AndroidComposeView) aLambdaS122S0110000_8.l0).requestFocus();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS122S0110000_8 aLambdaS122S0110000_8) {
        List listLJFF = ((IBaseDao) aLambdaS122S0110000_8.l0).LJFF();
        if (!aLambdaS122S0110000_8.z1) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJFF) {
                if (!((AbstractC380560EpH) obj).LIZJ) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return listLJFF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0110000_8(boolean z, AndroidComposeView androidComposeView, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = androidComposeView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS122S0110000_8(IBaseDao iBaseDao, IBaseDao<AbstractC380560EpH> iBaseDao2, boolean z) {
        super(0);
        this.$t = z ? 1 : 0;
        this.l0 = iBaseDao;
        this.z1 = iBaseDao2;
    }
}
