package com.ss.android.ugc.aweme.poi.service;

import X.C16BC;
import X.C16MC;
import X.C19XY;
import X.InterfaceC1914010znY;
import X.InterfaceC1914730zoi;
import Y.ADListenerS722S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.ui.coupon.GotCouponDialog;
import java.util.Map;

/* loaded from: classes38.dex */
public interface IPoiOpenPageService {
    void LIZ(Context context);

    void LIZIZ(Context context, String str, C16MC c16mc, Object obj, InterfaceC1914010znY interfaceC1914010znY);

    boolean LIZJ(Uri uri);

    boolean LIZLLL(Context context, AnchorInfo anchorInfo, Aweme aweme, OnShowHeightChangeListener onShowHeightChangeListener, InterfaceC1914730zoi interfaceC1914730zoi, Boolean bool, Map<String, String> map, String str, String str2, Long l, Long l2, boolean z, Fragment fragment);

    void LJ();

    boolean LJFF(Context context, String str, C16BC c16bc);

    boolean LJI(Context context, String str, C19XY c19xy, C16BC c16bc, String str2);

    void LJII(FragmentActivity fragmentActivity, PoiStruct poiStruct, PoiBundle poiBundle, VideoItemParams videoItemParams);

    void LJIIIIZZ(Context context);

    GotCouponDialog LJIIIZ(Activity activity, String str, CouponInfo couponInfo, PoiStruct poiStruct, ADListenerS722S0100000_42 aDListenerS722S0100000_42);

    void LJIIJ(Activity activity, String str, String str2);

    void openUrl(Context context, String str);

    void showManagePoiDialog(Context context, boolean z, long j, DialogInterface.OnDismissListener onDismissListener);

    void showPoiInfoDialogForAudience(Context context, String str, String str2, String str3);
}
