package com.ss.android.ugc.aweme.im.sdk.providedservices;

import X.AbstractC1023460cdB;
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
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.im.service.DmtSameLogicProxy;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Single;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes31.dex */
public class DefaultMainProxy implements IIMMainProxy {
    public void bindRecommendViewHolder(RecyclerView.ViewHolder viewHolder, User user, int i) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void connectWS() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void downloadPdf(Context context, String str, String str2) {
    }

    public void enterDetailActivity(Context context, String str, String str2, String str3, int i, int i2, String str4, View view, Bundle bundle) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void feedbackIm(String str, String str2) {
    }

    public Pair<String, Aweme> getCurrentPageAweme() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public DmtSameLogicProxy getDmtSameLogicProxy() {
        return null;
    }

    public String getEnterFrom() {
        return "";
    }

    public AbstractC1023460cdB<User, FollowerItemList> getFollowerFetchModel(String str, String str2) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public String getIMFrescoCachePath(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public String getImPictureChannelPath(String str) {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public String getInnerPushEnterFrom() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public Pair<String, Aweme> getLastPageAweme(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public InterfaceC1866230yYU getLiveProxy() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public int getMainTheme() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public InterfaceC1866240yYV getPublishNoticeProxy() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public String getSecretKey(String str) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public int getXPlanStyle() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public IIMXRtcProxy getXrtcProxy() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public boolean imDiskCacheOptEnable() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public boolean isInMainFeed() {
        return false;
    }

    public boolean isNewStyleCreateGroup() {
        return false;
    }

    public boolean isOldNoticeStructStyle() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public boolean isStorageSpaceSensitiveUser() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void jumpToDeepLink(Context context, String str) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void logIMShareHeadShow(Map<String, String> map) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void openLiveUrl(Context context, String str) {
    }

    public void openPrivacyReminder(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void openUrl(Context context, Uri uri, boolean z) {
    }

    public void openUrl(Context context, String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void popCaptcha(Activity activity, int i, InterfaceC2247151Cqc interfaceC2247151Cqc) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void publishComment(C2246131Coy c2246131Coy) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void registerAppStateCallback(InterfaceC2247141Cqb interfaceC2247141Cqb) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void registerIMPushCallback(boolean z, Function0<Unit> function0) {
    }

    public void saveLogPb(String str, String str2) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void saveShareCommandToSp(String str) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void sendShareOverEvent(String str, int i) {
    }

    public void setIMAwemeProvider(IIMAwemeIdProvider iIMAwemeIdProvider) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void shareToTargetChannel(Context context, String str) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public Single<String> startVerify(Activity activity, String str) {
        return null;
    }

    public void tryPauseVideoPlay() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void unregisterAppStateCallback(InterfaceC2247141Cqb interfaceC2247141Cqb) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void updateApk(Context context) {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public void updateStorageInfo() {
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public boolean useImHighFrequencyFrescoCache() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public boolean userFrescoImEncryptCache() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public boolean userFrescoImPrivateCache() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public C1746130vQm userFrescoImCache() {
        return new C1746130vQm(false, 0, 0, 0);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public C1866260yYX getIMSetting() {
        C1866260yYX c1866260yYX = new C1866260yYX();
        c1866260yYX.LIZ = 0;
        c1866260yYX.LIZIZ = 10;
        c1866260yYX.LJ = false;
        c1866260yYX.LJFF = 5;
        c1866260yYX.LJI = 3;
        return c1866260yYX;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public Long getFrescoCachePathExpiredTime(String str) {
        return -1L;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMMainProxy
    public Pair<byte[], Integer> decrypt(byte[] bArr, String str) {
        return new Pair<>(null, 0);
    }
}
