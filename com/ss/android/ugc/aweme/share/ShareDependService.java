package com.ss.android.ugc.aweme.share;

import X.C1081320e8V;
import X.C1081600e8x;
import X.C1085690eFY;
import X.C1086180eGL;
import X.C1088560eKB;
import X.C120O;
import X.C1918400zud;
import X.C20667515nK;
import X.C20705915tW;
import X.C2401341Isj;
import X.InterfaceC20704415tH;
import X.InterfaceC20731915xi;
import X.InterfaceC20732315xm;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.fe.method.ShareMethod;
import com.ss.android.ugc.aweme.fe.method.share.JsbQrCodeChannel;
import com.ss.android.ugc.aweme.fe.method.share.JsbSaveChannel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import com.ss.android.ugc.aweme.miniapp_api.model.ShareInfoResp;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.CommonShareDialog;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.MicroAppSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.MicroGameScreenshotSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.refactor.main.share.improve.DynamicShareDialog;
import com.ss.android.ugc.aweme.share.improve.action.GoldLikeShareAction;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.shortvideo.model.DuetRecordShortcutConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public interface ShareDependService {
    public static final C1081320e8V LIZ = C1081320e8V.LIZ;

    void LIZ(InterfaceC20704415tH interfaceC20704415tH, GlobalMicroAppParams.MicroShareInfo microShareInfo, OnMicroShareEventListener onMicroShareEventListener);

    Video LIZIZ(Context context, Aweme aweme);

    void LIZJ(DuetRecordShortcutConfig duetRecordShortcutConfig);

    boolean LIZLLL(Aweme aweme);

    int LJ(Aweme aweme);

    boolean LJFF(Object obj);

    MicroGameScreenshotSharePackage LJI(Bundle bundle, OnMicroShareEventListener onMicroShareEventListener);

    void LJII(Aweme aweme, String str);

    CommonShareDialog LJIIIIZZ(Activity activity, SharePanelConfig sharePanelConfig, int i);

    C1088560eKB LJIIIZ(Aweme aweme, String str);

    void LJIIJ(Context context, Aweme aweme);

    C1081600e8x LJIIJJI(Aweme aweme);

    void LJIIL(Activity activity, Aweme aweme, String str);

    ShareMethod.JsbShareImChannel LJIILIIL(ImChannel imChannel, WebSharePackage webSharePackage, String str);

    MicroAppSharePackage LJIILJJIL(GlobalMicroAppParams.MicroShareInfo microShareInfo);

    InterfaceC20704415tH LJIILL(Activity activity, JSONObject jSONObject, OnMicroShareEventListener onMicroShareEventListener);

    IIMService LJIILLIIL();

    boolean LJIIZILJ(FragmentActivity fragmentActivity, Aweme aweme);

    void LJIJ(Context context, Aweme aweme);

    void LJIJI(Activity activity, Bundle bundle, OnMicroShareEventListener onMicroShareEventListener, boolean z);

    void LJIJJ(Aweme aweme, String str, Context context, String str2, int i, HashMap<String, String> map);

    String LJIJJLI(Context context, PoiStruct poiStruct);

    Intent LJIL(Context context);

    GoldLikeShareAction LJJ(Aweme aweme);

    C20667515nK LJJI();

    void LJJIFFI(ClipData clipData);

    void LJJII();

    boolean LJJIII();

    void LJJIIJ(Aweme aweme, AwemeAdStatus awemeAdStatus, Exception exc, String str, String str2, String str3, String str4, long j, boolean z);

    JsbSaveChannel LJJIIJZLJL(SharePackage sharePackage, IntentChannel intentChannel);

    InterfaceC20704415tH LJJIIZ(Activity activity, OnMicroShareEventListener onMicroShareEventListener, boolean z, ArrayList<String> arrayList);

    boolean LJJIIZI(Aweme aweme);

    C20705915tW LJJIJ(Aweme aweme);

    boolean LJJIJIIJI(Object obj);

    void LJJIJIIJIL(Context context, Aweme aweme, String str, String str2);

    Bitmap LJJIJIL(int i, int i2, Bitmap bitmap);

    boolean LJJIJL(Object obj);

    boolean LJJIJLIJ(Aweme aweme);

    String LJJIL(String str, int i, int i2, Aweme aweme);

    void LJJIZ(Context context, Object obj, String str);

    void LJJJ(Aweme aweme, EventMapBuilder eventMapBuilder);

    ImChannel LJJJI(SharePackage sharePackage, String str, int i, Callback callback);

    WebSharePackage LJJJIL(SharePackage.Builder builder);

    DynamicShareDialog LJJJJ(Activity activity, String[] strArr, OnMicroShareEventListener onMicroShareEventListener);

    void LJJJJI(InterfaceC20732315xm<Object> interfaceC20732315xm, String str, boolean z);

    void LJJJJIZL(Activity activity, IMiniAppService iMiniAppService, ShareInfoResp.Data data, String str, String str2, Map<String, String> map);

    C1086180eGL LJJJJJ(Aweme aweme, String str);

    SheetAction LJJJJJL(Aweme aweme);

    boolean LJJJJL(WeakReference<Context> weakReference, JSONObject jSONObject, InterfaceC20731915xi interfaceC20731915xi);

    MicroAppSharePackage LJJJJLI(GlobalMicroAppParams.MicroShareInfo microShareInfo, Context context);

    C2401341Isj LJJJJLL();

    JsbQrCodeChannel LJJJJZ(IntentChannel intentChannel, SharePackage sharePackage);

    C120O LJJJJZI();

    C1085690eFY LJJJLIIL(Aweme aweme, String str);

    void LJJJLL(DuetRecordShortcutConfig duetRecordShortcutConfig, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6);

    boolean LJJJLZIJ(Aweme aweme);

    C1918400zud LJJJZ(User user);

    void LJJL(Context context, Aweme aweme, int i, String str, String str2);

    Aweme LJJLI(Aweme aweme);

    boolean openAdWebUrl(Context context, String str, String str2);

    boolean shouldFilterMusic(Music music);
}
