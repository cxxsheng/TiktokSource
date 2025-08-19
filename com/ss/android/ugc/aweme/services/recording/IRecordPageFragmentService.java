package com.ss.android.ugc.aweme.services.recording;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;

/* loaded from: classes5.dex */
public interface IRecordPageFragmentService {
    boolean dispatchTouchEvent(MotionEvent motionEvent);

    void exitRecordFragment(boolean z, boolean z2);

    Class<? extends CommonPageFragment> getRecordPageFragmentClass();

    boolean interceptMainActivityFinishByVideoRecordFragment();

    boolean isRecordActivity(Activity activity);

    boolean isVideoRecordFragmentAdded();

    boolean isVideoRecordFragmentInStack();

    boolean isVideoRecordFragmentVisible();

    void monitorStartRecord();

    boolean onActivityFinish();

    void onActivityResult(int i, int i2, Intent intent);

    boolean onBackPress();

    void onConfigurationChanged(Configuration configuration);

    boolean onKeyDown(int i, KeyEvent keyEvent);

    boolean onKeyLongPress(int i, KeyEvent keyEvent);

    boolean onKeyUp(int i, KeyEvent keyEvent);

    boolean onNewIntent(Intent intent);

    boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr);

    boolean recordVideoShouldNotResumeVideo();

    void resetRecordFragment();

    LiveData<Boolean> videoRecordFragmentState();
}
