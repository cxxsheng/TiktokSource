package com.bytedance.caijing.sdk.biz.outerpay.api;

import android.app.Activity;
import android.content.Intent;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.android.ttcjpaysdk.base.service.CJOuterPayCallback;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface CJOuterPayApiService extends ICJService {
    boolean getIsDisableBack(Activity activity);

    boolean isCurrentOuterPayColdStart();

    void notifyRooterBackPressed(Activity activity);

    void outerDyPayDestroy(String str);

    void outerDyPayNewIntent(AppCompatActivity appCompatActivity, String str, Intent intent);

    void preLoadOptConfigFromAB();

    void preload(Intent intent, String str);

    String startOuterDyPay(AppCompatActivity appCompatActivity, Intent intent, ViewGroup viewGroup, boolean z, CJOuterPayCallback cJOuterPayCallback);

    void startOuterPayNew(AppCompatActivity appCompatActivity, Intent intent, ViewGroup viewGroup, boolean z);
}
