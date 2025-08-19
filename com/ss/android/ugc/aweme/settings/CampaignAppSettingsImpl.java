package com.ss.android.ugc.aweme.settings;

import io.reactivex.subjects.BehaviorSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class CampaignAppSettingsImpl implements ICampaignAppSettingsApi {
    public static final Lazy<BehaviorSubject<JSONObject>> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(851));
    public static volatile CampaignAppSettingsImpl LIZIZ;

    public static CampaignAppSettingsImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (CampaignAppSettingsImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CampaignAppSettingsImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.settings.ICampaignAppSettingsApi
    public final BehaviorSubject<JSONObject> onSendAppSettings() {
        BehaviorSubject<JSONObject> value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }
}
