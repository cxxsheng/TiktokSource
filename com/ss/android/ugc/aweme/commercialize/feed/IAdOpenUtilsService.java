package com.ss.android.ugc.aweme.commercialize.feed;

import X.C1554370qRU;
import X.C1554520qRj;
import X.C1566330qkm;
import X.C21615119bm;
import X.InterfaceC1564960qiZ;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IAdOpenUtilsService {
    boolean LIZIZ(Context context, Aweme aweme);

    boolean LIZLLL(Context context, Aweme aweme, C21615119bm c21615119bm, int i, InterfaceC1564960qiZ interfaceC1564960qiZ);

    boolean LJ(String str);

    boolean LJFF(Context context, Aweme aweme, int i);

    boolean LJI(Context context, Aweme aweme);

    boolean LJII(String str);

    void LJIIIIZZ(Aweme aweme, String str);

    boolean LJIIJ(Context context, Aweme aweme);

    void LJIIL(Context context, Aweme aweme, int i);

    void LJIILIIL(Context context, String str);

    void LJIILJJIL(Context context, Aweme aweme);

    String LJIILL(Aweme aweme, String str, Fragment fragment);

    void LJIILLIIL(String str, String str2, Aweme aweme, C1554520qRj c1554520qRj);

    void LJIIZILJ(Activity activity, Aweme aweme);

    String LJIJ(String str);

    void LJIJI(AwemeRawAd awemeRawAd, String str);

    void LJIJJ(Aweme aweme, String str);

    void LJIJJLI(Context context, String str, Boolean bool);

    String LJIL(AwemeRawAd awemeRawAd, String str, String str2);

    boolean LJJ(Context context, Aweme aweme, C21615119bm c21615119bm, int i, String str, InterfaceC1564960qiZ interfaceC1564960qiZ);

    boolean LJJI(Context context, String str);

    JSONObject LJJIFFI(String str);

    boolean LJJII(Context context, String str, String str2, C1554370qRU c1554370qRU);

    boolean LJJIII(Context context, Aweme aweme);

    boolean LJJIIJ(Activity activity, Aweme aweme);

    String LJJIIJZLJL(String str, String str2);

    boolean LJJIIZ(Activity activity, Aweme aweme, int i);

    boolean LJJIIZI(Context context, String str);

    boolean LJJIJ(Context context, String str, String str2, Map map);

    String LJJIJIIJI(String str, boolean z);

    boolean LJJIJIIJIL(Context context, Aweme aweme, WeChatMiniAppInfo weChatMiniAppInfo, String str, String str2, String str3, String str4, int i, C1566330qkm c1566330qkm, int i2, JSONObject jSONObject, String str5);

    boolean LJJIJIL(Context context, Aweme aweme, String str);

    String LJJIJL(View view, Aweme aweme, String str);

    void LJJIJLIJ();

    boolean LJJIL(Context context, Aweme aweme);

    boolean openAdOpenUrl(Context context, String str, boolean z);

    boolean openAdWebUrl(Context context, String str, String str2);

    boolean startAdsAppActivity(Context context, String str);
}
