package com.ss.android.ugc.aweme.compliance.api.services.report;

import android.app.Activity;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes38.dex */
public interface IReportService {
    void LIZIZ(Activity activity, Uri.Builder builder);

    void LIZJ(Activity activity, Aweme aweme, Map<String, String> map, String str);

    void LIZLLL(String str, String str2, String str3, String str4, String str5);

    void LJ(String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, Map map);

    void LJFF(FragmentActivity fragmentActivity, HashMap map);

    void LJI(Activity activity, Aweme aweme, String str, String str2);

    String LJII(Aweme aweme);

    void LJIIIIZZ(Map<String, String> map);

    void LJIIIZ(Activity activity, Uri.Builder builder, Aweme aweme);

    void LJIIJ(Activity activity, Aweme aweme, String str, String str2, String str3, Map<String, String> map, String str4);

    void LJIIJJI(String str, String str2, String str3, String str4, String str5);

    boolean LJIIL();

    void LJIILIIL(Activity activity, Uri.Builder builder);
}
