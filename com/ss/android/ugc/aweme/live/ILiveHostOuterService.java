package com.ss.android.ugc.aweme.live;

import X.C15BD;
import X.C19716611yL;
import X.C19716711yM;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.hotspot.list.LiveHotSpotListDialog;
import io.reactivex.Single;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface ILiveHostOuterService {

    /* loaded from: classes37.dex */
    public interface ILiveJsbProvider {
        List<Class<? extends XBridgeMethod>> LJIJI();
    }

    void LIZ();

    void LIZIZ();

    void LIZJ(Activity activity);

    boolean LIZLLL();

    List<String> LJIIIZ();

    boolean LJIIJ();

    AbstractDialog LJIIJJI(Context context, String str, CharSequence charSequence, String str2, DialogInterface.OnClickListener onClickListener, String str3, DialogInterface.OnClickListener onClickListener2);

    boolean LJIIL(long j);

    void LJIILIIL(Context context, String str);

    void LJIILL(Context context);

    JsBridge2 LJJIJIIJI(Context context, Object obj);

    void LJJIJIIJIL(String str);

    LiveHotSpotListDialog LJJIJIL(Activity activity, String str, String str2, boolean z);

    void LJJIJL(Activity activity, boolean z, boolean z2);

    void LJJIJLIJ();

    boolean LJJIL();

    boolean LJJIZ();

    void LJJJ(boolean z);

    void LJJJI(Context context, Intent intent, C15BD c15bd);

    void LJJJIL();

    void LJJJJ(Activity activity, String str, String str2, String str3, Map map);

    void LJJJJI();

    void LJJJJIZL(Fragment fragment);

    void LJJJJJ(long j);

    void LJJJJJL(Context context);

    void LJJJJL(Context context, String str);

    long LJJJJLI();

    void LJJJJLL(Context context, JSONObject jSONObject, C19716611yL c19716611yL);

    void LJJJJZ();

    TextView LJJJJZI(Context context);

    Class LJJJLIIL();

    String LJJJLL();

    Intent LJJJLZIJ(Context context);

    void LJJJZ();

    void LJJL(Context context, JSONObject jSONObject, C19716711yM c19716711yM);

    boolean LJJLI();

    Intent LJJLIIIIJ(Context context, Uri uri);

    Single<String> LJJLIIIJ(Activity activity, String str);

    void LJJLIIIJILLIZJL(JsonObject jsonObject);

    boolean LJJLIIIJJI(Context context);

    void LJJLIIIJJIZ();

    void addTopicToPublish(JsonObject jsonObject);

    void beginDoFrameBoost(String str);

    void bulletHandleSchema(Context context, Uri uri);

    boolean enableBoe();

    boolean enableMiraClassLoaderOpt();

    boolean enablePpe();

    void endDoFrameBoost(String str);

    List<Activity> getAllActivity();

    List<Class> getAllLiveActivity();

    List<Class> getAllWatchLiveActivity();

    List<Class> getAllWatchLiveActivity(boolean z);

    void getAppIcon();

    Map<String, String> getCacheInfo();

    <T> T getLiveSettingValue(String str, T t2);

    String getOfflineRootDir();

    Activity getPreviousActivity();

    String getSessionId();

    String getTimingCloseActivityName();

    Activity getTopActivity();

    Intent getVerifyActivityIntent(Context context);

    boolean isEnableShowTeenageTip();

    boolean isFreeFlow();

    boolean isFull();

    Boolean isHostPlaying();

    Boolean isHostUnMutePlaying();

    boolean isNeedProtectUnderage();

    boolean isTeenModeON();

    void loadLynxSoLib(View view);

    void notifyRnAndH5(JSONObject jSONObject);

    void preloadClass(String str);

    void requestBlockGc(int i);

    void requestBlockJitCompile(boolean z);

    void setDexImageEnable(boolean z);

    void startBlockGc(String str);

    void startDexImageCollect(String str);

    void startDexImageCollect(String str, long j, boolean z);

    Single<String> startTwiceVerify(Activity activity, String str);

    void startVBoost(int i, int i2);

    void stopBlockGc(String str);

    void stopDexImageCollect(String str, boolean z);
}
