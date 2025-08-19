package com.ss.android.ugc.aweme.search.ecommerce.api.middlepage;

import Y.AObjectS164S0100000_26;
import androidx.fragment.app.FragmentActivity;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public interface IEcMiddlePageBffManager {
    void LIZ(AObjectS164S0100000_26 aObjectS164S0100000_26);

    void LIZIZ(FragmentActivity fragmentActivity, AObjectS164S0100000_26 aObjectS164S0100000_26);

    void LIZJ(AObjectS164S0100000_26 aObjectS164S0100000_26);

    void LIZLLL(FragmentActivity fragmentActivity, AObjectS164S0100000_26 aObjectS164S0100000_26);

    EcMiddlePageBffData getBffResponseData();

    EcMiddlePageLegacyData getNewerResponseData();

    void prefetchMiddlePageBff(JSONObject jSONObject);

    void tryPutBffDataToGlobalProps(JSONObject jSONObject);
}
