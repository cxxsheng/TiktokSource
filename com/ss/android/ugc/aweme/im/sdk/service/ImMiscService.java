package com.ss.android.ugc.aweme.im.sdk.service;

import X.C0IFA;
import X.C0OEA;
import X.C14UK;
import X.C1720320ul9;
import X.C1731730v3Y;
import X.C1735790vA6;
import X.C1736990vC2;
import X.C1737240vCR;
import X.C1738670vEk;
import X.C1738700vEn;
import X.C1738720vEp;
import X.C1738730vEq;
import X.C1738740vEr;
import X.C1738750vEs;
import X.C1744470vO6;
import X.C1745010vOy;
import X.C1746440vRH;
import X.C1750380vXd;
import X.C1750770vYG;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1831510xeU;
import X.C1865790yXm;
import X.C1867080yZr;
import X.C1900090zR6;
import X.C2214361Bep;
import X.C408800Ftj;
import X.C427210GiK;
import X.C471540IUj;
import X.C515820K4r;
import X.C555440Ljf;
import X.C575280MaZ;
import X.C961180b0j;
import X.InterfaceC1738710vEo;
import X.InterfaceC19870312i2;
import X.InterfaceC2246511Cpa;
import X.InterfaceC503740JiT;
import X.InterfaceC562520Lv5;
import Y.ACallableS0S0110100_34;
import Y.AConsumerS121S0100000_34;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.AudioEmoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomExternalServiceImpl;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.external.IChatRoomExternalService;
import com.ss.android.ugc.aweme.im.format.service.IMFormatOuterService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupIdLogEventSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.MagicTextResourceDownloadManager;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.RepairModelProxy;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig;
import com.ss.android.ugc.aweme.im.sdk.resource.SpecialKeywordConf;
import com.ss.android.ugc.aweme.im.sdk.setting.ImCustomBlockSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApi;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.im.service.service.IIMFormatOutService;
import com.ss.android.ugc.aweme.im.service.service.IImMiscService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ImMiscService implements IImMiscService {
    public final IChatRoomExternalService LIZ = ChatRoomExternalServiceImpl.LIZIZ();
    public final IIMFormatOutService LIZIZ;

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final InterfaceC503740JiT getForceInsertSessionManager() {
        return C515820K4r.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final IIMFormatOutService getIMFormatOutService() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final InterfaceC19870312i2 getImPopViewFrequencyManager() {
        return C14UK.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final InterfaceC562520Lv5 getRepairModel() {
        return RepairModelProxy.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final boolean isNeedToContinuePlayInAct() {
        return C1865790yXm.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final boolean clearImCache() {
        return this.LIZ.LJJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final int getCurrentUserActiveLevel() {
        return C1738750vEs.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final File getImCachePath() {
        return this.LIZ.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final void forceRefreshActionBar() {
        EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar", null, true, false, null, false));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final int getCustomWordsMaxCount() {
        return ((C961180b0j) ImCustomBlockSettings.LIZIZ.getValue()).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final boolean isLiveTalkRoomFloatWindowShowing() {
        return PlatformAbility.LIZIZ.getLive().isLiveTalkRoomFloatWindowShowing();
    }

    public ImMiscService() {
        IIMFormatOutService iIMFormatOutServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMFormatOutService.class, false);
        if (serviceFromMap != null) {
            iIMFormatOutServiceLIZJ = (IIMFormatOutService) serviceFromMap;
        } else {
            iIMFormatOutServiceLIZJ = IMFormatOuterService.LIZJ();
        }
        this.LIZIZ = iIMFormatOutServiceLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final String getIMGreetCardNextShowTime() {
        return C427210GiK.LIZ(C1754050vdY.LJ().LJJIII() * 1000);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final C1738720vEp getRedPointReporterStatusInfo() {
        RedPointReporter.a.getClass();
        return new C1738720vEp(RedPointReporter.g.get(), RedPointReporter.f.get(), RedPointReporter.LIZ(), RedPointReporter.LIZJ(null));
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final boolean needRequestMicrophoneBySystem() {
        boolean z = C1754050vdY.LJ().LIZIZ.getBoolean("need_request_microphone_by_system", true);
        if (z) {
            C1754050vdY.LJ().LIZIZ.storeBoolean("need_request_microphone_by_system", false);
        }
        return z;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final void setNeedToContinuePlayInAct(boolean z) {
        C1865790yXm.LIZIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final C2214361Bep getFrequencyControlSetting(int i) {
        return C1754050vdY.LJ().LJIIZILJ(i);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final Bitmap getMosaicBitmapForMomentPfp(Bitmap bitmap) {
        if (bitmap != null) {
            return C0OEA.LIZ(bitmap, 13, 13, Bitmap.Config.RGB_565, 0.9f);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final int getNewMomentColorByUidWithScopeCheck(String str) {
        return PlatformAbility.LIZIZ.getMoment().getNewMomentColorByUidWithScopeCheck(str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final void getScreenshotInfo(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C471540IUj.LIZ(path);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final boolean isAwemeValidInIM(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.isAwemeValidInIM(aweme);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final IIMAwemeIdProvider.ImDiggInfo unwrapAidIfNecessary(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return this.LIZ.unwrapAidIfNecessary(aid);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final String getDefaultFeedEntryInteractText(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f114bd5);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final void appendMsgInfoForAweme(Aweme aweme) {
        List<Integer> list = C575280MaZ.LIZ;
        Message messageLIZLLL = C575280MaZ.LIZLLL(aweme);
        if (aweme != null && messageLIZLLL != null) {
            aweme.putOtherParams("extra_key_im_filter_group_chat", Boolean.valueOf(CommonExtKt.LJIJ(messageLIZLLL)));
            aweme.putOtherParams("extra_key_filter_im_share", Boolean.valueOf(C1750770vYG.LIZIZ(messageLIZLLL)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final void storageScreenshotInfo(C1738700vEn storageScreenshotInfo) {
        Intrinsics.checkNotNullParameter(storageScreenshotInfo, "storageScreenshotInfo");
        String str = storageScreenshotInfo.LIZ;
        if (str != null) {
            Map<String, C1744470vO6> map = C471540IUj.LIZ;
            if (!map.containsKey(str)) {
                String str2 = storageScreenshotInfo.LIZLLL;
                String str3 = storageScreenshotInfo.LIZJ;
                String str4 = storageScreenshotInfo.LJ;
                String str5 = storageScreenshotInfo.LJFF;
                String str6 = storageScreenshotInfo.LJI;
                Map<String, String> map2 = storageScreenshotInfo.LJII;
                String str7 = storageScreenshotInfo.LIZIZ;
                if (str7 == null) {
                    str7 = "";
                }
                map.put(str, new C1744470vO6(str2, str3, str4, str5, str6, str7, storageScreenshotInfo.LJIIIIZZ, map2));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final void setFrequencyControlSettings(List<C2214361Bep> list) {
        if (list != null && !list.isEmpty()) {
            for (C2214361Bep c2214361Bep : list) {
                if (c2214361Bep != null) {
                    C2214361Bep c2214361BepLJIIZILJ = C1754050vdY.LJ().LJIIZILJ(c2214361Bep.LIZ());
                    if (c2214361BepLJIIZILJ != null && c2214361BepLJIIZILJ.LJ() > c2214361Bep.LJ()) {
                        c2214361Bep.LJI(c2214361BepLJIIZILJ.LJ());
                    }
                    C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                    c1754050vdYLJ.getClass();
                    try {
                        String strLJIIJJI = GsonUtil.LJIIJJI(c2214361Bep);
                        c1754050vdYLJ.LIZ.storeString("key_frequency_control_" + c2214361Bep.LIZ(), strLJIIJJI);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "sefrecon10set", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setFrequencyControlSettings ");
                    sb.append(c2214361Bep);
                    StringBuilderCache.release(sb);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final void setUnReadNotification(int i) {
        int i2 = C1738730vEq.LIZ;
        C1754050vdY.LJ().LIZ.storeInt("KEY_CACHED_UNREAD_NOTIFICATION_COUNT", i);
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "MsgUnReadManager_setUnReadNotificationForMsgTab", MapsKt__MapsKt.mapOf(TuplesKt.to("count", String.valueOf(i)), TuplesKt.to("unReadNum", String.valueOf(C1738730vEq.LIZ))));
        if (C1738730vEq.LIZ != i) {
            C1738730vEq.LIZ = i;
            if (ActivityStack.getMainActivity() == null) {
                Iterator<InterfaceC1738710vEo> it = C1738730vEq.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().refreshUnReadCount(i);
                }
            } else {
                Iterator<InterfaceC1738710vEo> it2 = C1738730vEq.LIZIZ.iterator();
                while (it2.hasNext()) {
                    it2.next().refreshUnReadCount(i);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final void appendDiggInfo(Aweme data, String fromUid) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(fromUid, "fromUid");
        this.LIZ.appendDiggInfo(data, fromUid);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final IIMAwemeIdProvider.ImDiggInfo getImDiggInfoFromAweme(Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.getImDiggInfoFromAweme(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final String getNewCreateTimeDescriptionForSessionList(Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        return TimeUtils.getNewCreateTimeDescriptionForSessionList(context, j);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final String getSlideBarNoticeTimeDescription(Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        return TimeUtils.getSlideBarNoticeTimeDescription(context, j);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final void openAlbum(Activity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.openAlbum(activity, str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final String wrapAidIfNecessary(Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.wrapAidIfNecessary(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final void appendDiggInfo(Aweme data, C1731730v3Y imAweme) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(imAweme, "imAweme");
        this.LIZ.appendDiggInfo(data, imAweme);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final void syncFrequencyControlSettings2Server(int i, List<Integer> fcIds) {
        Intrinsics.checkNotNullParameter(fcIds, "fcIds");
        ImApi imApi = C1750380vXd.LIZ;
        StringBuilder sb = new StringBuilder("[");
        int size = fcIds.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append(fcIds.get(i2).intValue());
            if (i2 != fcIds.size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        sb.append("]");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1831510xeU.LIZJ(imApi.setSetting("notice_pop_up", i, string), new ApiObserver<BaseResponse>() { // from class: X.0UYI
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final /* bridge */ /* synthetic */ void LIZJ(BaseResponse baseResponse) {
            }
        }, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final void clearResource(boolean z, long j) {
        List<SpecialKeywordConf> listLJLI;
        if (((InterfaceC2246511Cpa) ImServiceProvider.LJII.getValue()).LJJIIZ()) {
            C1746440vRH.LJ().getClass();
            ArrayList<File> arrayListLJII = C1900090zR6.LJII(C1745010vOy.LIZIZ());
            if (arrayListLJII != null) {
                Iterator<File> it = arrayListLJII.iterator();
                while (it.hasNext()) {
                    File next = it.next();
                    if (C0IFA.LIZ(j, next, z)) {
                        FileHelper.LJIJJ(next.getPath());
                    }
                }
            }
            ResourceConfig resourceConfig = IMResourceManager.LIZLLL;
            if (resourceConfig != null && (listLJLI = resourceConfig.LJLI()) != null) {
                ConcurrentHashSet<String> concurrentHashSet = MagicTextResourceDownloadManager.LIZ;
                ImTask.callInBackground("MagicTextResourceDownloadManager_tryDeleteExpiredSpecialInfoFile", new ACallableS0S0110100_34(listLJLI, z, j, 0));
            }
            EmojiServiceProxy.get().LJJIL();
            C1737240vCR.LIZ.LJIJ(j, z);
            ArrayList<File> arrayListLJII2 = C1900090zR6.LJII(new File(C1735790vA6.LIZIZ()));
            List<AudioEmoji> listLJIIJJI = EmojiServiceProxy.get().LJIIJJI();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = listLJIIJJI.iterator();
            while (it2.hasNext()) {
                String voiceMd5 = ((AudioEmoji) it2.next()).getVoiceMd5();
                if (voiceMd5 != null) {
                    arrayList.add(voiceMd5);
                }
            }
            if (arrayListLJII2 != null) {
                Iterator<File> it3 = arrayListLJII2.iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    File next2 = it3.next();
                    if (arrayList.contains(next2.getName())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(next2.getName());
                        sb.append(" is official ,not clear");
                        IMLog.i(StringBuilderCache.release(sb));
                    } else {
                        float f = C0IFA.LIZ;
                        Intrinsics.checkNotNull(next2);
                        if (C0IFA.LIZ(j, next2, z)) {
                            FileHelper.LJIJJ(next2.getPath());
                        }
                    }
                }
            }
            C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
            Iterator it4 = ((LinkedHashMap) c1736990vC2.LIZIZ).entrySet().iterator();
            while (it4.hasNext()) {
                c1736990vC2.LIZIZ(j, (String) ((Map.Entry) it4.next()).getKey(), z);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final void setLastGroupId(String str, String str2, String str3) {
        if (!ImGroupIdLogEventSetting.LIZ()) {
            return;
        }
        C1738670vEk.b = str3;
        C1738670vEk.c = str;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final void bindImage(SimpleDraweeView draweeView, UrlModel urlModel, String callerId) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        C555440Ljf c555440Ljf = new C555440Ljf(draweeView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cause_");
        sb.append(callerId);
        c555440Ljf.LIZ(StringBuilderCache.release(sb));
        c555440Ljf.LIZ.setUrlModel(urlModel);
        c555440Ljf.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJIJJ = true;
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final void putSessionUnreadCountCheck(String sessionId, int i, boolean z, List<Integer> list) {
        C1738740vEr c1738740vEr;
        Integer num;
        C1738740vEr c1738740vEr2;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        RedPointReporter redPointReporter = RedPointReporter.a;
        redPointReporter.getClass();
        C1867080yZr.LIZJ(i, -11, sessionId, z, list);
        ConcurrentHashMap<String, C1738740vEr> concurrentHashMap = RedPointReporter.i;
        if (concurrentHashMap.get(sessionId) != null && (c1738740vEr = concurrentHashMap.get(sessionId)) != null && (num = c1738740vEr.LIZIZ) != null && i == num.intValue() && (c1738740vEr2 = concurrentHashMap.get(sessionId)) != null && Intrinsics.areEqual(Boolean.valueOf(z), c1738740vEr2.LIZLLL)) {
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointReporter_updateSessionCount1", MapsKt__MapsKt.mapOf(TuplesKt.to("sessionId", sessionId), TuplesKt.to("count", String.valueOf(i)), TuplesKt.to("bind", String.valueOf(z)), TuplesKt.to("groups", String.valueOf(list))));
        concurrentHashMap.put(sessionId, new C1738740vEr(sessionId, Integer.valueOf(i), Integer.valueOf(Math.min(i, 99)), Boolean.valueOf(z), list, 16));
        redPointReporter.LJII("updateSessionCount");
        PlatformAbility.LIZIZ.getAwemeMain().c1();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final void updateSessionCountRips(String sessionId, int i, boolean z, int i2, Integer num) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        RedPointReporter.a.LJIIIZ(sessionId, i, z, i2, num);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImMiscService
    public final Observable<BaseResponse> postChatBlockSetting(int i, long j, List<String> list, List<String> list2, int i2) {
        Observable<BaseResponse> observableDoOnNext = CommonNetApiUtil.LIZ.setChatBlock(new C408800Ftj(i, j, list, list2, i2)).subscribeOn(ImThreadManager.LIZLLL()).doOnNext(new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(261), 108));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }
}
