package com.bytedance.ug.sdk.luckydog.api.view;

import X.C0XNL;
import X.InterfaceC835450WjE;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;

/* loaded from: classes14.dex */
public class LuckyDogTabViewGroup extends RelativeLayout {
    public Bitmap mBitmap;
    public Context mContext;
    public ImageView mIvTab;
    public String mTabName;
    public ITipsStatusObserver mTipsStatusObserver;
    public InterfaceC835450WjE mTipsUpdateObserver;

    public interface ITipsStatusObserver {
        void onTipsStatus(boolean z);
    }

    public void addTipsUpdateObserver(InterfaceC835450WjE interfaceC835450WjE) {
    }

    public boolean com_bytedance_ug_sdk_luckydog_api_view_LuckyDogTabViewGroup__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public boolean isTipsShowing() {
        return false;
    }

    public void onClickTab() {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ug_sdk_luckydog_api_view_LuckyDogTabViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public ImageView getImageView() {
        return this.mIvTab;
    }

    public String getTabName() {
        if (TextUtils.isEmpty(this.mTabName)) {
            return "";
        }
        return this.mTabName;
    }

    public void addTipsStateObserver(ITipsStatusObserver iTipsStatusObserver) {
        this.mTipsStatusObserver = iTipsStatusObserver;
    }

    public void setTabName(String str) {
        this.mTabName = str;
    }

    public LuckyDogTabViewGroup(Context context) {
        super(context);
        this.mContext = context;
        initView(context);
    }

    public void initView(Context context) {
        View.inflate(context, R.layout.__res_0x7f0d2360, this);
        this.mIvTab = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p_s_res_0x7f0a6bd7);
    }

    public float px2sp(Context context, float f) {
        return (f / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f;
    }

    public void setImageBitmap(Bitmap bitmap, String str) {
        this.mBitmap = bitmap;
        setTabSize(this.mIvTab, str);
        this.mIvTab.setImageBitmap(bitmap);
    }

    public float sp2Px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f;
    }

    public static boolean com_bytedance_ug_sdk_luckydog_api_view_LuckyDogTabViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LuckyDogTabViewGroup luckyDogTabViewGroup, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(luckyDogTabViewGroup.com_bytedance_ug_sdk_luckydog_api_view_LuckyDogTabViewGroup__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, luckyDogTabViewGroup);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.v.LuckyDogTabViewGroup", "com_bytedance_ug_sdk_luckydog_api_view_LuckyDogTabViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setTabSize(ImageView imageView, String str) throws NumberFormatException {
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (strArrSplit.length == 2) {
                try {
                    int i = Integer.parseInt(strArrSplit[0]);
                    int i2 = Integer.parseInt(strArrSplit[1]);
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
                    if (i > 0) {
                        layoutParams.width = (int) sp2Px(this.mContext, i);
                    }
                    if (i2 > 0) {
                        layoutParams.height = (int) sp2Px(this.mContext, i2);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.v.LuckyDogTabViewGroup", "setTabSize", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }
}
