package com.ss.android.ugc.aweme.im.service.shoot;

import X.C970110bF8;
import X.InterfaceC1736890vBs;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.ugc.aweme.ImSocialEffectModel;
import com.ss.ugc.aweme.ImSocialRequestType;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public interface IImPublishShareService {

    public interface IPublishShareCallBack<T> {
        void callBack(T t2);
    }

    /* loaded from: classes18.dex */
    public interface IShareCompleteCallback {
        void onShareStart();
    }

    void LIZ(ImSocialEffectModel imSocialEffectModel, List<ImSocialRequestType> list, Function1<? super C970110bF8, Unit> function1);

    String LJFF(int i);

    int LJI();

    boolean LJII();

    void LJIIIIZZ(ImEditOutData imEditOutData);

    Pair<Integer, Integer> getImOptResolution();

    boolean getShareCompleteExpValue();

    boolean isImPerformanceOpt();

    boolean isImSupportLivePhoto();

    boolean isSupportExchange(boolean z, String str, Boolean bool);

    boolean isVideoUploadOptEnable();

    void requestImageAiText(String str, InterfaceC1736890vBs interfaceC1736890vBs);

    void sendMediaMsg(Intent intent);

    void sendMediaMsg(Intent intent, IShareCompleteCallback iShareCompleteCallback);

    boolean sendWithNew();

    void showMultiChoosePanel(FragmentActivity fragmentActivity, Function1<? super List<String>, Unit> function1);

    DialogFragment showSharePanelWhenPublish(FragmentActivity fragmentActivity, Intent intent, String str, Runnable runnable, IPublishShareCallBack<Bundle> iPublishShareCallBack);
}
