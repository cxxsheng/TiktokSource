package kotlin.jvm.internal;

import X.C1F00;
import X.C1G52;
import X.C20308514Rs;
import X.C2312191FVu;
import android.text.TextUtils;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.ability.IHunterLifecycle;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ecommerce.im.choosemedia.ECommerceIMMediaChooseActivity;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.InfiniCameraPositionTagContainerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALambdaS114S0110000_50 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS114S0110000_50 aLambdaS114S0110000_50, Object obj) {
        IHunterLifecycle it = (IHunterLifecycle) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        HunterLoadParams hunterLoadParams = (HunterLoadParams) aLambdaS114S0110000_50.l0;
        if (aLambdaS114S0110000_50.z1) {
            hunterLoadParams.LIZIZ(HunterLoadParams.HunterLoadStatus.SUCCESS);
        } else {
            hunterLoadParams.LIZIZ(HunterLoadParams.HunterLoadStatus.FAILED);
        }
        it.onHunterLoadEnd(hunterLoadParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS114S0110000_50 aLambdaS114S0110000_50, Object obj) {
        String packUuid = (String) obj;
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        if (TextUtils.equals(((InfiniCameraPositionTagContainerView) aLambdaS114S0110000_50.l0).a.LJ().getUuid(), packUuid)) {
            if (aLambdaS114S0110000_50.z1) {
                ((InfiniCameraPositionTagContainerView) aLambdaS114S0110000_50.l0).n.showLoadMoreLoading();
            } else {
                ((InfiniCameraPositionTagContainerView) aLambdaS114S0110000_50.l0).setDataDisplayStatus(new C1G52(true));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS114S0110000_50 aLambdaS114S0110000_50, Object obj) throws JSONException {
        String str;
        String pageBtm;
        JSONObject jSONObject = (JSONObject) obj;
        Regex regex = BtmFormatUtils.LIZ;
        jSONObject.put("btm", BtmFormatUtils.LJII(((BtmItem) aLambdaS114S0110000_50.l0).getBtm()));
        jSONObject.put("finder", C1F00.LIZIZ(((BtmItem) aLambdaS114S0110000_50.l0).getPageFinder()));
        Object objLIZ = C20308514Rs.LIZ();
        if (objLIZ != null) {
            String str2 = BtmPageRecorder.LIZ;
            PageInfo pageInfoLJII = BtmPageRecorder.LJII(objLIZ);
            String str3 = "null";
            if (pageInfoLJII == null || (pageBtm = pageInfoLJII.getPageBtm()) == null) {
                pageBtm = "null";
            }
            jSONObject.put("resumed_btm_page", pageBtm);
            String canonicalName = objLIZ.getClass().getCanonicalName();
            if (canonicalName != null) {
                str3 = canonicalName;
            }
            jSONObject.put("resumed_page_name", str3);
        }
        if (((BtmItem) aLambdaS114S0110000_50.l0).getEnterPage()) {
            if (aLambdaS114S0110000_50.z1) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("is_source_btm_token", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS114S0110000_50 aLambdaS114S0110000_50, Object obj) {
        C2312191FVu it = (C2312191FVu) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS114S0110000_50.z1) {
            it.LJIILJJIL.LJFF = new ALambdaS934S0100000_50((ECommerceIMMediaChooseActivity) aLambdaS114S0110000_50.l0, 144);
        }
        it.LIZIZ = false;
        it.LJ = false;
        it.LIZLLL = true;
        it.LJIIJ = new ALambdaS893S0100000_9((ECommerceIMMediaChooseActivity) aLambdaS114S0110000_50.l0, 152);
        String stringExtra = ((ECommerceIMMediaChooseActivity) aLambdaS114S0110000_50.l0).getIntent().getStringExtra("key.next.button.title");
        if (TextUtils.isEmpty(stringExtra)) {
            it.LJIILJJIL.LIZLLL = R.string.__res_0x7f1129ad;
        } else {
            it.LJIILJJIL.LJ = stringExtra;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS114S0110000_50 aLambdaS114S0110000_50, Object obj) {
        C2312191FVu it = (C2312191FVu) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS114S0110000_50.z1) {
            it.LJIILJJIL.LJFF = new ALambdaS934S0100000_50((ECommerceIMMediaChooseActivity) aLambdaS114S0110000_50.l0, 145);
        }
        it.LIZIZ = false;
        it.LJ = false;
        it.LIZLLL = true;
        it.LJIIJ = new ALambdaS893S0100000_9((ECommerceIMMediaChooseActivity) aLambdaS114S0110000_50.l0, 154);
        String stringExtra = ((ECommerceIMMediaChooseActivity) aLambdaS114S0110000_50.l0).getIntent().getStringExtra("key.next.button.title");
        if (TextUtils.isEmpty(stringExtra)) {
            it.LJIILJJIL.LIZLLL = R.string.__res_0x7f1129ad;
        } else {
            it.LJIILJJIL.LJ = stringExtra;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0110000_50(InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = infiniCameraPositionTagContainerView;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0110000_50(HunterLoadParams hunterLoadParams, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = hunterLoadParams;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0110000_50(BtmItem btmItem, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = btmItem;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0110000_50(boolean z, ECommerceIMMediaChooseActivity eCommerceIMMediaChooseActivity, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = eCommerceIMMediaChooseActivity;
    }
}
