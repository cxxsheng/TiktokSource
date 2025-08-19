package com.ss.android.ugc.aweme.poi.service;

import X.AbstractC1023460cdB;
import X.C20745915zy;
import android.os.Bundle;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public interface IPoiMobService {
    void LIZ();

    void LIZIZ();

    void LIZJ();

    void LIZLLL(JSONObject jSONObject, Aweme aweme);

    void LJ(Aweme aweme, String str, String str2, String str3);

    HashMap<String, String> LJFF(String str);

    EventMapBuilder LJI(Aweme aweme);

    void LJII(C20745915zy c20745915zy);

    void LJIIIIZZ(Aweme aweme, String str, boolean z);

    void LJIIIZ(Aweme aweme, String str, String str2);

    void LJIIJ();

    String LJIIJJI(Aweme aweme);

    void LJIIL(Aweme aweme, String str, String str2);

    void LJIILIIL(PoiStruct poiStruct, String str, EventMapBuilder eventMapBuilder);

    String LJIILJJIL(String str);

    void LJIILL(Aweme aweme);

    void LJIILLIIL(C20745915zy c20745915zy);

    String LJIIZILJ(String str);

    String LJIJ(LocationResult locationResult, PoiStruct poiStruct);

    Boolean LJIJI();

    void LJIJJ(EventMapBuilder eventMapBuilder, Aweme aweme);

    void LJIJJLI(Aweme aweme);

    void LJIL(Aweme aweme, String str);

    void LJJ(C20745915zy c20745915zy);

    void LJJI(Bundle bundle, JSONObject jSONObject);

    void LJJIFFI(SimplePoiInfoStruct simplePoiInfoStruct, String str, EventMapBuilder eventMapBuilder);

    void LJJII(Aweme aweme, Map map);

    HashMap<String, String> LJJIII(Aweme aweme);

    String LJJIIJ();

    void LJJIIJZLJL(C20745915zy c20745915zy);

    String[] LJJIIZ(LocationResult locationResult, PoiStruct poiStruct);

    void LJJIIZI(JSONObject jSONObject, Aweme aweme);

    void LJJIJ(AbstractC1023460cdB<?, ?> abstractC1023460cdB, String str);

    void LJJIJIIJI(String str, int i, Aweme aweme, String str2);

    void LJJIJIIJIL(EventMapBuilder eventMapBuilder, PoiStruct poiStruct);

    void onEventV3IncludingPoiParams(Aweme aweme, String str, EventMapBuilder eventMapBuilder);

    void onEventV3JsonIncludingPoiParams(Aweme aweme, String str, EventMapBuilder eventMapBuilder);

    void setUserType(String str);
}
