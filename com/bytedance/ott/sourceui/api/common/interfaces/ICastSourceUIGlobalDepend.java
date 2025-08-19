package com.bytedance.ott.sourceui.api.common.interfaces;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.bean.CastSelectionItemData;
import com.bytedance.ott.sourceui.api.bean.ICastLoadingView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public interface ICastSourceUIGlobalDepend {
    void addNpthTags(HashMap<String, String> map);

    void appendLogExtra(JSONObject jSONObject);

    void dismissHostInfoPanel();

    List<Activity> getAllCurrentActivitys();

    int getAppId();

    String getAppKey();

    String getAppName();

    String getAppSecret();

    String getCastSettings();

    String getDeviceId();

    String getDeviceName();

    IGeckoDepend getGeckoDepend();

    ICastLoadingView getHostLoadingView(Context context);

    ILongConnectionDepend getLongConnectionDepend();

    INetworkDepend getNetworkDepend();

    View getResizeTipsView(Context context, ViewGroup viewGroup, Function1<? super View, Unit> function1);

    ITestEnvDepend getTestEnvDepend();

    String getUserId();

    ICastSelectionPanelView hostSelectionPanelView(Context context, List<CastSelectionItemData> list, int i, String str, OnCastItemSelectListener onCastItemSelectListener);

    @Deprecated(message = "请通过CastSourceUIConfig注入ICastSourceUIAppLogEvent")
    void onEventV3(String str, JSONObject jSONObject);

    void openWebPage(Context context, String str);

    void registerSDKToNpth(int i, String str);

    void scanQrCode();

    void setCustomDensity(Activity activity);

    void show4KDialog(Context context, String str, ResolutionInfo resolutionInfo, String str2, Function0<Unit> function0, Function2<? super ResolutionInfo, ? super String, Boolean> function2, Function1<? super Boolean, Unit> function1);

    void show4KDialog2XSG(Context context, String str, String str2, ResolutionInfo resolutionInfo, String str3, Function0<Unit> function0, Function2<? super ResolutionInfo, ? super String, Boolean> function2, Function1<? super Boolean, Unit> function1);

    boolean showCastPlayExitGuideDialog(Context context, String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, boolean z, View.OnClickListener onClickListener3, int i);

    void showConnectFailDialog(Context context, String str, String str2, DialogInterface.OnClickListener onClickListener);

    boolean showHostCommonDialog(Context context, String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, boolean z);

    boolean showHostCommonDialogVertical(Context context, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, boolean z, boolean z2);

    boolean showHostInfoPanel(Context context, boolean z, Drawable drawable, int i, Pair<Integer, Integer> pair, String str, String str2, Map<String, ? extends Function0<Unit>> map);

    ICastPlaySettingView showPlaySettingView(Context context, String str, List<CastSelectionItemData> list);

    void showResizePopupView(View view, boolean z);

    void showTOUTIAODialogVertical(Context context, String str, String str2, String str3, IDialogClickListener iDialogClickListener);

    void showTOUTIAOHostCommonDialog(Context context, String str, String str2, String str3, String str4, IDialogClickListener iDialogClickListener, IDialogClickListener iDialogClickListener2);

    public static final class DefaultImpls {
        public static void addNpthTags(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, HashMap<String, String> map) {
        }

        public static void appendLogExtra(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, JSONObject jSONObject) {
        }

        public static void dismissHostInfoPanel(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend) {
        }

        public static IGeckoDepend getGeckoDepend(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend) {
            return null;
        }

        public static ICastLoadingView getHostLoadingView(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, Context context) {
            return null;
        }

        public static ILongConnectionDepend getLongConnectionDepend(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend) {
            return null;
        }

        public static View getResizeTipsView(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, Context context, ViewGroup viewGroup, Function1<? super View, Unit> function1) {
            return null;
        }

        public static ITestEnvDepend getTestEnvDepend(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend) {
            return null;
        }

        public static String getUserId(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend) {
            return "";
        }

        public static ICastSelectionPanelView hostSelectionPanelView(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, Context context, List<CastSelectionItemData> list, int i, String str, OnCastItemSelectListener onCastItemSelectListener) {
            return null;
        }

        @Deprecated(message = "请通过CastSourceUIConfig注入ICastSourceUIAppLogEvent")
        public static void onEventV3(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, String str, JSONObject jSONObject) {
        }

        public static void registerSDKToNpth(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, int i, String str) {
        }

        public static void scanQrCode(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend) {
        }

        public static void setCustomDensity(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, Activity activity) {
        }

        public static void show4KDialog(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, Context context, String str, ResolutionInfo resolutionInfo, String str2, Function0<Unit> function0, Function2<? super ResolutionInfo, ? super String, Boolean> function2, Function1<? super Boolean, Unit> function1) {
        }

        public static void show4KDialog2XSG(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, Context context, String str, String str2, ResolutionInfo resolutionInfo, String str3, Function0<Unit> function0, Function2<? super ResolutionInfo, ? super String, Boolean> function2, Function1<? super Boolean, Unit> function1) {
        }

        public static boolean showCastPlayExitGuideDialog(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, Context context, String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, boolean z, View.OnClickListener onClickListener3, int i) {
            return false;
        }

        public static void showConnectFailDialog(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, Context context, String str, String str2, DialogInterface.OnClickListener onClickListener) {
        }

        public static boolean showHostCommonDialog(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, Context context, String str, String str2, String str3, String str4, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, boolean z) {
            return false;
        }

        public static boolean showHostCommonDialogVertical(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, Context context, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, boolean z, boolean z2) {
            return false;
        }

        public static boolean showHostInfoPanel(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, Context context, boolean z, Drawable drawable, int i, Pair<Integer, Integer> pair, String str, String str2, Map<String, ? extends Function0<Unit>> map) {
            return false;
        }

        public static ICastPlaySettingView showPlaySettingView(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, Context context, String str, List<CastSelectionItemData> list) {
            return null;
        }

        public static void showResizePopupView(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, View view, boolean z) {
        }

        public static void showTOUTIAODialogVertical(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, Context context, String str, String str2, String str3, IDialogClickListener iDialogClickListener) {
        }

        public static void showTOUTIAOHostCommonDialog(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend, Context context, String str, String str2, String str3, String str4, IDialogClickListener iDialogClickListener, IDialogClickListener iDialogClickListener2) {
        }

        public static List<Activity> getAllCurrentActivitys(ICastSourceUIGlobalDepend iCastSourceUIGlobalDepend) {
            return new ArrayList();
        }
    }
}
