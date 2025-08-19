package kotlin.jvm.internal;

import X.C02FP;
import X.C03WT;
import X.C905003Yv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.contactsKit.internal.AutoGrantUidPermissionHelper;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.feature.SingleFeatureCenter;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class ALambdaS53S0010000_1 extends Lambda implements Function0 {
    public final int $t;
    public boolean z0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS53S0010000_1 aLambdaS53S0010000_1) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isBackground=");
        if (aLambdaS53S0010000_1.z0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS53S0010000_1 aLambdaS53S0010000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchTouchEvent result  ");
        sb.append(aLambdaS53S0010000_1.z0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS53S0010000_1 aLambdaS53S0010000_1) {
        Iterator<C03WT> it = AutoGrantUidPermissionHelper.LIZ.iterator();
        while (it.hasNext()) {
            it.next().b.invoke(Boolean.valueOf(aLambdaS53S0010000_1.z0));
        }
        ((ArrayList) AutoGrantUidPermissionHelper.LIZ).clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS53S0010000_1 aLambdaS53S0010000_1) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        if (!aLambdaS53S0010000_1.z0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_mute", str);
        EventCenter.enqueueEvent(new Event("mangoPageFaceAudio", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS53S0010000_1 aLambdaS53S0010000_1) {
        ICommonFeedService iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ();
        Integer num = null;
        if (iCommonFeedServiceLJJJ == null) {
            return null;
        }
        iCommonFeedServiceLJJJ.LJIIJJI();
        SingleFeatureCenter singleFeatureCenter = SingleFeatureCenter.LIZ;
        if (aLambdaS53S0010000_1.z0) {
            num = 1;
        }
        return singleFeatureCenter.LIZIZ("recommend_api", new C02FP(num));
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS53S0010000_1 aLambdaS53S0010000_1) {
        C905003Yv c905003Yv = C905003Yv.LIZ;
        boolean z = aLambdaS53S0010000_1.z0;
        c905003Yv.getClass();
        int i = C905003Yv.LIZJ;
        int i2 = 10000;
        if (i >= 10000) {
            C905003Yv.LIZJ = 10000;
        } else if (i > 0) {
            Keva repo = Keva.getRepo("ab_repo_cold_boot");
            int i3 = C905003Yv.LIZJ + 1;
            C905003Yv.LIZJ = i3;
            repo.storeInt("report_feed_recommend_req_index_in_life", i3);
            i2 = C905003Yv.LIZJ;
        } else {
            if (Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue() && z) {
                C905003Yv.LIZJ = 1;
                Keva.getRepo("ab_repo_cold_boot").storeInt("report_feed_recommend_req_index_in_life", C905003Yv.LIZJ);
            } else {
                int i4 = Keva.getRepo("ab_repo_cold_boot").getInt("report_feed_recommend_req_index_in_life", -1);
                C905003Yv.LIZJ = i4;
                if (i4 < 0) {
                    C905003Yv.LIZJ = 1;
                    Keva.getRepo("ab_repo_cold_boot").storeInt("report_feed_recommend_req_index_in_life", C905003Yv.LIZJ);
                } else if (i4 >= 10000) {
                    C905003Yv.LIZJ = 10000;
                } else {
                    Keva repo2 = Keva.getRepo("ab_repo_cold_boot");
                    int i5 = C905003Yv.LIZJ + 1;
                    C905003Yv.LIZJ = i5;
                    repo2.storeInt("report_feed_recommend_req_index_in_life", i5);
                }
            }
            i2 = C905003Yv.LIZJ;
        }
        return Integer.valueOf(i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS53S0010000_1(boolean z, int i) {
        super(0);
        this.$t = i;
        this.z0 = z;
    }
}
