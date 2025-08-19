package kotlin.jvm.internal;

import X.AnonymousClass1164;
import X.C1211100hVp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.mob.SearchSugMobEvent;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes20.dex */
public class ALambdaS10S3000000_26 extends Lambda implements Function0 {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S3000000_26 aLambdaS10S3000000_26) {
        SearchSugMobEvent searchSugMobEvent = new SearchSugMobEvent();
        searchSugMobEvent.LJJJJI("show");
        searchSugMobEvent.LJJI("sug_keyword", aLambdaS10S3000000_26.s0);
        searchSugMobEvent.LJJLIIIJL(aLambdaS10S3000000_26.s1);
        searchSugMobEvent.LJLIIIL(aLambdaS10S3000000_26.s2);
        String str = aLambdaS10S3000000_26.s0;
        PrivacySettingManager privacySettingManagerLJIIIIZZ = AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ();
        if (privacySettingManagerLJIIIIZZ.canBeSearchedByPhoneNumberEnable()) {
            searchSugMobEvent.LJJI("is_from_phone_num", String.valueOf(privacySettingManagerLJIIIIZZ.checkPhoneNumber(str) ? 1 : 0));
        }
        searchSugMobEvent.post();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S3000000_26 aLambdaS10S3000000_26) {
        String str;
        String str2 = aLambdaS10S3000000_26.s0;
        if (str2 != null && (str = aLambdaS10S3000000_26.s1) != null) {
            return new C1211100hVp(str2, str);
        }
        try {
            return (C1211100hVp) GsonUtil.fromJson(aLambdaS10S3000000_26.s2, C1211100hVp.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lan.GeneralSearchLandscapeDataSource$searchParams$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return new C1211100hVp(aLambdaS10S3000000_26.s0, aLambdaS10S3000000_26.s1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S3000000_26(String str, String str2, String str3, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }
}
