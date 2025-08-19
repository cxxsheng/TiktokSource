package com.ss.android.ugc.aweme.im.service;

import X.C1746130vQm;
import X.C1866260yYX;
import X.C2246131Coy;
import X.InterfaceC1866230yYU;
import X.InterfaceC1866240yYV;
import X.InterfaceC2247141Cqb;
import X.InterfaceC2247151Cqc;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.Pair;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Single;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public interface IIMMainProxy {
    void connectWS();

    Pair<byte[], Integer> decrypt(byte[] bArr, String str);

    void downloadPdf(Context context, String str, String str2);

    void feedbackIm(String str, String str2);

    DmtSameLogicProxy getDmtSameLogicProxy();

    Long getFrescoCachePathExpiredTime(String str);

    String getIMFrescoCachePath(String str);

    C1866260yYX getIMSetting();

    String getImPictureChannelPath(String str);

    String getInnerPushEnterFrom();

    Pair<String, Aweme> getLastPageAweme(String str);

    InterfaceC1866230yYU getLiveProxy();

    int getMainTheme();

    InterfaceC1866240yYV getPublishNoticeProxy();

    String getSecretKey(String str);

    int getXPlanStyle();

    IIMXRtcProxy getXrtcProxy();

    boolean imDiskCacheOptEnable();

    boolean isInMainFeed();

    boolean isStorageSpaceSensitiveUser();

    void jumpToDeepLink(Context context, String str);

    void logIMShareHeadShow(Map<String, String> map);

    void openLiveUrl(Context context, String str);

    void openUrl(Context context, Uri uri, boolean z);

    void popCaptcha(Activity activity, int i, InterfaceC2247151Cqc interfaceC2247151Cqc);

    void publishComment(C2246131Coy c2246131Coy);

    void registerAppStateCallback(InterfaceC2247141Cqb interfaceC2247141Cqb);

    void registerIMPushCallback(boolean z, Function0<Unit> function0);

    void saveShareCommandToSp(String str);

    void sendShareOverEvent(String str, int i);

    void shareToTargetChannel(Context context, String str);

    Single<String> startVerify(Activity activity, String str);

    void unregisterAppStateCallback(InterfaceC2247141Cqb interfaceC2247141Cqb);

    void updateApk(Context context);

    void updateStorageInfo();

    boolean useImHighFrequencyFrescoCache();

    C1746130vQm userFrescoImCache();

    boolean userFrescoImEncryptCache();

    boolean userFrescoImPrivateCache();
}
