package com.tt.miniapp.webbridge.sync.picker;

import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpTimePickerCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpTimePickerConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.WebViewManager;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ShowDatePickerViewHandler extends BasePickerEventHandler {
    private boolean compareDate(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i < i4) {
            return true;
        }
        if (i != i4 || i2 >= i5) {
            return i == i4 && i2 == i5 && i3 <= i6;
        }
        return true;
    }

    private boolean compareTime(int i, int i2, int i3, int i4) {
        if (i >= i3) {
            return i == i3 && i2 <= i4;
        }
        return true;
    }

    public int getCurrentDayForTest() {
        return getCurrentDay();
    }

    public int getCurrentHourForTest() {
        return getCurrentHour();
    }

    public int getCurrentMinuteForTest() {
        return getCurrentMinute();
    }

    public int getCurrentMonthForTest() {
        return getCurrentMonth();
    }

    public int getCurrentYearForTest() {
        return getCurrentYear();
    }

    public String makeDefaultEndDateForTest() {
        return makeDefaultEndDate();
    }

    public String makeDefaultStartDateForTest() {
        return makeDefaultStartDate();
    }

    private int getCurrentDay() {
        return Calendar.getInstance().get(5);
    }

    private int getCurrentHour() {
        return Calendar.getInstance().get(11);
    }

    private int getCurrentMinute() {
        return Calendar.getInstance().get(12);
    }

    private int getCurrentMonth() {
        return Calendar.getInstance().get(2) + 1;
    }

    private int getCurrentYear() {
        return Calendar.getInstance().get(1);
    }

    private String getCurrentDate() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
    }

    private String makeDefaultEndDate() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        int i = Calendar.getInstance().get(1);
        Calendar calendar = Calendar.getInstance();
        calendar.set(i + 100, 11, 31);
        return simpleDateFormat.format(calendar.getTime());
    }

    private String makeDefaultStartDate() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        int i = Calendar.getInstance().get(1);
        Calendar calendar = Calendar.getInstance();
        calendar.set(i - 100, 0, 1);
        return simpleDateFormat.format(calendar.getTime());
    }

    @Override // com.tt.miniapp.webbridge.sync.picker.BasePickerEventHandler
    public String pickerAct() {
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            String strOptString = jSONObject.optString("mode");
            if (TextUtils.equals(strOptString, "time")) {
                showTimePicker(jSONObject);
            } else if (TextUtils.equals(strOptString, "date")) {
                showDatePicker(jSONObject);
            } else {
                makeFailMsg("unsupported mode", 2, "D");
            }
            return createOkMsg();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.pic.sho36", "pickerAct", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("tma_ShowDatePickerViewHandler", "", e);
            return buildNativeException(e);
        }
    }

    public boolean isDateFormatValidForTest(String str) {
        return isDateFormatValid(str);
    }

    private boolean isDateFormatValid(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[1-9][0-9]{3}-(0?[1-9]|1[0-2])-(0?[1-9]|[1-2][0-9]|[3][0-1])").matcher(str).matches();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.web1.sy.pic.sho36", "isDateFormatValid", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isDateFormatValid  ");
            sb.append(th.getMessage());
            BdpLogger.e("tma_ShowDatePickerViewHandler", StringBuilderCache.release(sb));
            return false;
        }
    }

    public int[] parseTime(String str) {
        String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
        if (strArrSplit.length == 2) {
            return new int[]{Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1])};
        }
        return null;
    }

    private void showDatePicker(JSONObject jSONObject) {
        String strMakeDefaultStartDate;
        String strMakeDefaultEndDate;
        String currentDate;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("range");
        if (jSONObjectOptJSONObject == null) {
            invokeHandler(makeFailMsg("invoke params error", 99, "D"));
            return;
        }
        String strOptString = jSONObjectOptJSONObject.optString("start");
        String strOptString2 = jSONObjectOptJSONObject.optString("end");
        String strOptString3 = jSONObject.optString("current");
        final String strOptString4 = jSONObject.optString("fields");
        if (!TextUtils.isEmpty(strOptString)) {
            strMakeDefaultStartDate = strOptString.replace("/", Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        } else {
            strMakeDefaultStartDate = makeDefaultStartDate();
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            strMakeDefaultEndDate = strOptString2.replace("/", Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        } else {
            strMakeDefaultEndDate = makeDefaultEndDate();
        }
        if (!TextUtils.isEmpty(strOptString3)) {
            currentDate = strOptString3.replace("/", Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        } else {
            currentDate = getCurrentDate();
        }
        if (TextUtils.isEmpty(strOptString4)) {
            strOptString4 = "day";
        }
        final int[] date = parseDate(strMakeDefaultStartDate, strOptString4);
        final int[] date2 = parseDate(strMakeDefaultEndDate, strOptString4);
        final int[] date3 = parseDate(currentDate, strOptString4);
        BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.picker.ShowDatePickerViewHandler.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                WebViewManager.IRender iRender = ShowDatePickerViewHandler.this.mRender;
                if (iRender == null) {
                    BdpLogger.e("tma_ShowDatePickerViewHandler", "render is null");
                    return;
                }
                Activity currentActivity = iRender.getAppContext().getCurrentActivity();
                if (currentActivity == null) {
                    ShowDatePickerViewHandler showDatePickerViewHandler = ShowDatePickerViewHandler.this;
                    showDatePickerViewHandler.invokeHandler(showDatePickerViewHandler.buildInternalError("activity is null"));
                } else if (currentActivity.isFinishing()) {
                    ShowDatePickerViewHandler showDatePickerViewHandler2 = ShowDatePickerViewHandler.this;
                    showDatePickerViewHandler2.invokeHandler(showDatePickerViewHandler2.makeFailMsg("activity is finishing", 3, "D"));
                } else {
                    ShowDatePickerViewHandler.this.showDatePickerFinal(currentActivity, strOptString4, date, date2, date3);
                }
            }
        });
    }

    private void showTimePicker(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("range");
        if (jSONObjectOptJSONObject == null) {
            invokeHandler(makeFailMsg("invoke params error", 99, "D"));
            return;
        }
        String strOptString = jSONObjectOptJSONObject.optString("start");
        String strOptString2 = jSONObjectOptJSONObject.optString("end");
        String strOptString3 = jSONObject.optString("current");
        int[] time = parseTime(strOptString);
        int[] time2 = parseTime(strOptString2);
        int[] time3 = parseTime(strOptString3);
        if (time == null) {
            time = parseTime("00:00");
        }
        if (time2 == null) {
            time2 = parseTime("23:59");
        }
        if (time3 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getCurrentHour());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(getCurrentMinute());
            time3 = parseTime(StringBuilderCache.release(sb));
        }
        if (!compareTime(time[0], time[1], time3[0], time3[1]) || !compareTime(time3[0], time3[1], time2[0], time2[1])) {
            time[0] = 0;
            time[1] = 0;
            time2[0] = 23;
            time2[1] = 59;
            time3[0] = getCurrentHour();
            time3[1] = getCurrentMinute();
        }
        final int i = time[0];
        final int i2 = time[1];
        final int i3 = time2[0];
        final int i4 = time2[1];
        final int i5 = time3[0];
        final int i6 = time3[1];
        BdpPool.postMain(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.picker.ShowDatePickerViewHandler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                WebViewManager.IRender iRender = ShowDatePickerViewHandler.this.mRender;
                if (iRender == null) {
                    BdpLogger.e("tma_ShowDatePickerViewHandler", "render is null");
                    return;
                }
                Activity currentActivity = iRender.getAppContext().getCurrentActivity();
                if (currentActivity == null) {
                    ShowDatePickerViewHandler showDatePickerViewHandler = ShowDatePickerViewHandler.this;
                    showDatePickerViewHandler.invokeHandler(showDatePickerViewHandler.buildInternalError("activity is null"));
                } else if (currentActivity.isFinishing()) {
                    ShowDatePickerViewHandler showDatePickerViewHandler2 = ShowDatePickerViewHandler.this;
                    showDatePickerViewHandler2.invokeHandler(showDatePickerViewHandler2.makeFailMsg("activity is finishing", 3, "D"));
                } else {
                    ShowDatePickerViewHandler.this.showTimePickerFinal(currentActivity, i, i2, i3, i4, i5, i6);
                }
            }
        });
    }

    public int[] parseDate(String str, String str2) {
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        str2.getClass();
        switch (str2.hashCode()) {
            case 99228:
                if (!str2.equals("day")) {
                    return null;
                }
                if (strArrSplit.length != 3) {
                    strArrSplit = getCurrentDate().split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                }
                String str3 = strArrSplit[2];
                return new int[]{Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(str3.substring(0, Math.min(2, str3.length())))};
            case 3704893:
                if (!str2.equals("year")) {
                    return null;
                }
                int[] iArr = new int[1];
                if (strArrSplit.length < 1) {
                    iArr[0] = getCurrentYear();
                    return iArr;
                }
                iArr[0] = Integer.parseInt(strArrSplit[0]);
                return iArr;
            case 104080000:
                if (!str2.equals("month")) {
                    return null;
                }
                int[] iArr2 = new int[2];
                if (strArrSplit.length < 2) {
                    iArr2[0] = getCurrentYear();
                    iArr2[1] = getCurrentMonth();
                    return iArr2;
                }
                iArr2[0] = Integer.parseInt(strArrSplit[0]);
                iArr2[1] = Integer.parseInt(strArrSplit[1]);
                return iArr2;
            default:
                return null;
        }
    }

    public boolean compareTimeForTest(int i, int i2, int i3, int i4) {
        return compareTime(i, i2, i3, i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void showDatePickerFinal(android.app.Activity r21, java.lang.String r22, int[] r23, int[] r24, int[] r25) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.webbridge.sync.picker.ShowDatePickerViewHandler.showDatePickerFinal(android.app.Activity, java.lang.String, int[], int[], int[]):void");
    }

    public boolean compareDateForTest(int i, int i2, int i3, int i4, int i5, int i6) {
        return compareDate(i, i2, i3, i4, i5, i6);
    }

    public void showTimePickerFinal(Activity activity, int i, int i2, int i3, int i4, int i5, int i6) {
        BdpTimePickerConfig.Builder builder = new BdpTimePickerConfig.Builder();
        builder.setParams(this.mArgs);
        builder.setStartHour(i);
        builder.setStartMinute(i2);
        builder.setEndHour(i3);
        builder.setEndMinute(i4);
        builder.setCurrentHour(i5);
        builder.setCurrentMinute(i6);
        ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showTimePickerView(activity, builder.build(), createStyleConfig(), new BdpTimePickerCallback<String>() { // from class: com.tt.miniapp.webbridge.sync.picker.ShowDatePickerViewHandler.2
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpPickerBaseCallback
            public void onCancel() {
                ShowDatePickerViewHandler.this.onPickerCancel();
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpPickerBaseCallback
            public void onDismiss() {
                ShowDatePickerViewHandler.this.onPickerCancel();
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpPickerBaseCallback
            public void onFailure(String str) {
                BdpLogger.e("tma_ShowDatePickerViewHandler", str);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpTimePickerCallback
            public void onTimePicked(String str, String str2) throws JSONException {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_ShowDatePickerViewHandler", "timePicker hour ", str, " minute ", str2);
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(str2);
                    jSONObject.put("value", StringBuilderCache.release(sb));
                    ShowDatePickerViewHandler.this.onPickerConfirm(jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.pic.ShowDatePickerViewHandler$2", "onTimePicked", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.printStacktrace(e);
                }
            }
        });
    }
}
