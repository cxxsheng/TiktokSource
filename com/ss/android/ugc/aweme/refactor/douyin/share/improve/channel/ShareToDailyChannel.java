package com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel;

import X.AbstractC20673315oG;
import X.C1067490dmC;
import X.C1068800doJ;
import X.C1079320e5H;
import X.C1084410eDU;
import X.C1084430eDW;
import X.C1093580eSH;
import X.C1280360jJX;
import X.C1337900koL;
import X.C14BS;
import X.C1972707hK;
import X.C524500Kar;
import X.C545590LLe;
import X.C763260Tq5;
import X.C882420Ycn;
import X.InterfaceC1067450dm8;
import X.InterfaceC1067480dmB;
import X.InterfaceC763270Tq6;
import X.RunnableC1093520eSB;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.forward.share.DisableReason;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ShareToDailyChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.improve.channel.PureLogicChannel;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.MusicCardInfo;
import com.ss.ugc.aweme.MusicCardShareInfo;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ShareToDailyChannel extends PureLogicChannel {
    public static final /* synthetic */ int i = 0;
    public final SharePackage a;
    public final String b;
    public DoubleBallLoadingDialog c;
    public Context d;
    public final AtomicBoolean e;
    public final TransmitHandler f;
    public final RunnableC1093520eSB g;
    public String h;

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0830a2;
    }

    @Override // X.InterfaceC1094210eTI
    public final String key() {
        return "share_to_story";
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        String string = BrandService.INSTANCE.getString("分享到{social_brand}");
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            return iExternalService.abTestService().shareToDailyText();
        }
        return string;
    }

    public final void LIZ(Dialog dialog) {
        ContextWrapper contextWrapper;
        Context context = dialog.getContext();
        Context baseContext = null;
        if ((context instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
            baseContext = contextWrapper.getBaseContext();
        }
        if (dialog.isShowing()) {
            if (baseContext instanceof Activity) {
                if (!((Activity) baseContext).isFinishing()) {
                    dialog.dismiss();
                    return;
                }
                return;
            }
            dialog.dismiss();
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0eSB] */
    public ShareToDailyChannel(SharePackage sharePackage, String enterFrom) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = sharePackage;
        this.b = enterFrom;
        this.e = new AtomicBoolean(false);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ShareToDailyChannel_<init>_mainHandler");
        this.f = transmitHandler;
        this.g = new Runnable() { // from class: X.0eSB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
                Context context = this.a.d;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    context = null;
                }
                DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE;
                final ShareToDailyChannel shareToDailyChannel = this.a;
                InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.0eSC
                    @Override // X.InterfaceC1655406Tl
                    public final void LIZ() {
                        shareToDailyChannel.e.set(true);
                    }
                };
                c1345490l0a.getClass();
                DoubleBallLoadingDialog doubleBallLoadingDialogLIZIZ = C1345490l0a.LIZIZ(context, cancelType, interfaceC1655406Tl);
                doubleBallLoadingDialogLIZIZ.setMessage(C1621630sBy.LJJIII(R.string.__res_0x7f111aec));
                this.a.c = doubleBallLoadingDialogLIZIZ;
            }
        };
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) throws JSONException {
        boolean z;
        String ownerId;
        Long lValueOf;
        String shareEnterFrom;
        String enterMethod;
        String shareEnterMethod;
        String shareEnterMethod2;
        String strRelease;
        String str;
        List<String> urls;
        ShareParams shareParams;
        ShareParams shareParams2;
        IRoom room;
        IBaseUser owner;
        ShareParams shareParams3;
        ShareParams shareParams4;
        ShareParams shareParams5;
        ShareParams shareParams6;
        ShareParams shareParams7;
        String requestId;
        Aweme aweme;
        AwemeSharePackage awemeSharePackage;
        FragmentActivity fragmentActivity;
        Aweme aweme2;
        Music music;
        String mid;
        String str2;
        IDspHelper iDspHelper;
        String str3;
        HashMap map;
        MusicCardShareInfo musicCardShareInfo;
        AwemeSharePackage awemeSharePackage2;
        Aweme aweme3;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(C1280360jJX.LIZIZ(context), this.b, "click_shareim_button");
            return true;
        }
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        if (!c1093580eSH.getCommonService().LJIIIIZZ() && C14BS.LIZIZ.LJII().LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity())) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f111c5f).show();
            return true;
        }
        if (this.a.getExtras().getBoolean("is_dsp_music", false)) {
            return true;
        }
        String str4 = "music";
        if (TextUtils.equals("music", this.a.getItemType())) {
            MusicServiceV2Impl.LIZJ().LJJ();
            return true;
        }
        SharePackage sharePackage = this.a;
        Serializable serializable = null;
        if ((sharePackage instanceof AwemeSharePackage) && (awemeSharePackage2 = (AwemeSharePackage) sharePackage) != null && (aweme3 = awemeSharePackage2.a) != null && MusicCardExtKt.LIZIZ(aweme3)) {
            z = true;
        } else {
            z = false;
        }
        String str5 = "";
        String str6 = ProfileManager.VERSION;
        if (z) {
            SharePackage sharePackage2 = this.a;
            Intrinsics.checkNotNull(sharePackage2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage");
            AwemeSharePackage awemeSharePackage3 = (AwemeSharePackage) sharePackage2;
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            if (awemeSharePackage3 != null && (aweme2 = awemeSharePackage3.a) != null && (music = aweme2.getMusic()) != null && (mid = music.getMid()) != null && (!Intrinsics.areEqual(mid, "0"))) {
                MusicCardInfo musicCardInfo = awemeSharePackage3.a.musicCardInfo;
                if (musicCardInfo == null || (musicCardShareInfo = musicCardInfo.shareInfo) == null || (str2 = musicCardShareInfo.openAnchorShareId) == null) {
                    EnsureManager.ensureNotReachHere("openAnchorShareId is null");
                    str2 = null;
                }
                Bundle bundle = new Bundle();
                C1337900koL c1337900koLLJIIIIZZ = DspMusicSettings.LJIIJ().LJIIIIZZ();
                if (c1337900koLLJIIIIZZ == null) {
                    c1337900koLLJIIIIZZ = new C1337900koL();
                }
                bundle.putString("_aweme_open_sdk_params_client_key", c1337900koLLJIIIIZZ.LIZ());
                bundle.putString("_aweme_open_sdk_params_state", str2);
                Bundle bundle2 = new Bundle();
                ShareContext shareContext = new ShareContext(bundle);
                shareContext.mNeedShowDialog = false;
                bundle2.putSerializable("extra_share_context", shareContext);
                bundle2.putSerializable("shoot_way", "others_share");
                try {
                    JSONObject jSONObject = new JSONObject();
                    Bundle extras = awemeSharePackage3.getExtras();
                    if (extras != null) {
                        serializable = extras.getSerializable("biz_report_params");
                    }
                    if ((serializable instanceof HashMap) && (map = (HashMap) serializable) != null) {
                        jSONObject.put("aid", map.get("aid"));
                    }
                    bundle2.putString("op_music_share_info_model", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    JSONObject jSONObject2 = new JSONObject();
                    MusicCardInfo musicCardInfo2 = awemeSharePackage3.a.musicCardInfo;
                    if (musicCardInfo2 != null && (str3 = musicCardInfo2.songId) != null) {
                        str5 = str3;
                    }
                    bundle2.putString("publish_track_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2.put("meta_song_id", str5).put("from_aweme_type", String.valueOf(awemeSharePackage3.a.getAwemeType()))));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.sha.imp.cha1.sha162", "shlunmu", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (fragmentActivity == null || (iDspHelper = (IDspHelper) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IDspHelper.class))) == null) {
                    return true;
                }
                iDspHelper.LJI(fragmentActivity, mid, bundle2);
                return true;
            }
            EnsureManager.ensureNotReachHere("music id is null can't be shared");
            return true;
        }
        SharePackage sharePackage3 = this.a;
        if (sharePackage3 instanceof AwemeSharePackage) {
            if (c1093580eSH.getCommonService().LJIIIIZZ()) {
                c1093580eSH.getCommonService().LJI();
                C1084410eDU c1084410eDU = C1084410eDU.LIZ;
                SharePackage sharePackage4 = this.a;
                if ((sharePackage4 instanceof AwemeSharePackage) && (awemeSharePackage = (AwemeSharePackage) sharePackage4) != null) {
                    aweme = awemeSharePackage.a;
                } else {
                    aweme = null;
                }
                C1084430eDW c1084430eDWLIZ = c1084410eDU.LIZ(aweme, null, Boolean.TRUE);
                if (!c1084430eDWLIZ.LIZ) {
                    DmtToast.makeNeutralToast(context, c1084430eDWLIZ.LIZIZ.getReason()).show();
                    return true;
                }
                if (!NetworkUtils.isNetworkAvailable(context)) {
                    DmtToast.makeNeutralToast(context, DisableReason.NETWORK_ERROR.getReason()).show();
                    return true;
                }
            }
            SharePackage sharePackage5 = this.a;
            Intrinsics.checkNotNull(sharePackage5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage");
            AwemeSharePackage awemeSharePackage4 = (AwemeSharePackage) sharePackage5;
            HashMap<? extends String, ? extends String> map2 = new HashMap<>();
            C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
            InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(AhaUtil.Companion.activity().LIZIZ(), this.b, awemeSharePackage4.a.getAid());
            c1067490dmC.getClass();
            C1068800doJ.LJIIIIZZ(map2, C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ));
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", this.b);
            eventMapBuilder.appendParam("from_group_id", awemeSharePackage4.a.getAid());
            eventMapBuilder.appendParam("enter_method", "click_share_button");
            eventMapBuilder.appendParam("group_id", awemeSharePackage4.a.getGroupIdForMob());
            eventMapBuilder.appendParam("author_id", awemeSharePackage4.a.getAuthorUid());
            eventMapBuilder.appendParam("share_type", UGCMonitor.TYPE_VIDEO);
            eventMapBuilder.appendParam("from_aweme_type", awemeSharePackage4.a.getAwemeType());
            if (!Intrinsics.areEqual(awemeSharePackage4.a.getAuthorUid(), AccountProxyService.userService().getCurUserId())) {
                str6 = "0";
            }
            eventMapBuilder.appendParam("is_own_video", str6);
            if (!this.a.getExtras().getBoolean("is_dsp", false)) {
                str4 = "";
            }
            eventMapBuilder.appendParam("group_type", str4);
            eventMapBuilder.appendParam("music_id", awemeSharePackage4.getExtras().getString("music_id"));
            eventMapBuilder.appendParam(map2);
            if (Intrinsics.areEqual(this.b, "recommend_page")) {
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                Aweme aweme4 = awemeSharePackage4.a;
                if (aweme4 != null) {
                    requestId = aweme4.getRequestId();
                } else {
                    requestId = null;
                }
                eventMapBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
            }
            eventMapBuilder.appendParam("share_to_story_type", c1093580eSH.LJFF().LJIIIIZZ(awemeSharePackage4.a));
            Map<String, String> mapBuilder = eventMapBuilder.builder();
            c1093580eSH.LJFF().cacheMob(context, mapBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_share_to_diary", mapBuilder, "com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ShareToDailyChannel", "com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ShareToDailyChannel", "share", "(Lcom/ss/android/ugc/aweme/sharer/ShareContent;Landroid/content/Context;)Z", "0");
            this.d = context;
            C545590LLe c545590LLe = new C545590LLe(this, context, null, new Ref.LongRef());
            boolean z2 = awemeSharePackage4.getExtras().getBoolean("share_button_long_press");
            IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
            Context context2 = this.d;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context2 = null;
            }
            Aweme aweme5 = awemeSharePackage4.a;
            if (!iToolsExternalBusinessServiceLJJJJZI.LJJJIL(context2, aweme5, aweme5.getShareLocalData().getDailyPhotosSharePos(), this.e, c545590LLe, this.b, "click", z2, null)) {
                IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI2 = ToolsExternalBusinessServiceImpl.LJJJJZI();
                Context context3 = this.d;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                    context3 = null;
                }
                iToolsExternalBusinessServiceLJJJJZI2.LJIIJJI(context3, awemeSharePackage4.a, this.e, c545590LLe, this.b, "click", z2, null);
                return true;
            }
            return true;
        }
        if (sharePackage3 instanceof LiveSharePackage) {
            LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackage3;
            EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
            if (liveSharePackage != null && (shareParams7 = liveSharePackage.a) != null) {
                ownerId = shareParams7.getOwnerId();
            } else {
                ownerId = null;
            }
            eventMapBuilder2.appendParam("anchor_id", String.valueOf(ownerId));
            if (liveSharePackage != null && (shareParams6 = liveSharePackage.a) != null) {
                lValueOf = Long.valueOf(shareParams6.getRoomId());
            } else {
                lValueOf = null;
            }
            eventMapBuilder2.appendParam("room_id", String.valueOf(lValueOf));
            if (liveSharePackage != null && (shareParams5 = liveSharePackage.a) != null) {
                shareEnterFrom = shareParams5.getShareEnterFrom();
            } else {
                shareEnterFrom = null;
            }
            eventMapBuilder2.appendParam("enter_from_merge", String.valueOf(shareEnterFrom));
            eventMapBuilder2.appendParam("event_page", "live_detail");
            if (liveSharePackage != null && (shareParams4 = liveSharePackage.a) != null) {
                enterMethod = shareParams4.getEnterMethod();
            } else {
                enterMethod = null;
            }
            eventMapBuilder2.appendParam("enter_method", String.valueOf(enterMethod));
            if (liveSharePackage != null && (shareParams3 = liveSharePackage.a) != null) {
                shareEnterMethod = shareParams3.getShareEnterMethod();
            } else {
                shareEnterMethod = null;
            }
            eventMapBuilder2.appendParam("request_page", String.valueOf(shareEnterMethod));
            if (liveSharePackage == null || (shareParams2 = liveSharePackage.a) == null || (room = shareParams2.getRoom()) == null || (owner = room.getOwner()) == null || !owner.isFollowing()) {
                str6 = "0";
            }
            eventMapBuilder2.appendParam("is_fans", str6);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_share_to_diary_click", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ShareToDailyChannel", "com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ShareToDailyChannel", "share", "(Lcom/ss/android/ugc/aweme/sharer/ShareContent;Landroid/content/Context;)Z", "0");
            if (liveSharePackage != null && (shareParams = liveSharePackage.a) != null) {
                shareEnterMethod2 = shareParams.getShareEnterMethod();
            } else {
                shareEnterMethod2 = null;
            }
            if (!Intrinsics.areEqual(shareEnterMethod2, "outer_long_press") && !Intrinsics.areEqual(shareEnterMethod2, "inner_long_press")) {
                strRelease = null;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("live_room_");
                sb.append(shareEnterMethod2);
                strRelease = StringBuilderCache.release(sb);
            }
            this.h = strRelease;
            C524500Kar c524500Kar = new C524500Kar(context, liveSharePackage, this);
            LiveSharePackage liveSharePackage2 = c524500Kar.LIZIZ;
            if (liveSharePackage2 == null) {
                DmtToast.makeNeutralToast(c524500Kar.LIZ, "出现异常！");
                return true;
            }
            IImageModel cover = liveSharePackage2.a.getCover();
            if (cover != null && (urls = cover.getUrls()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
            } else {
                str = null;
            }
            InterfaceC763270Tq6 interfaceC763270Tq6LIZ = c1093580eSH.LIZ();
            Context context4 = c524500Kar.LIZ;
            C763260Tq5 c763260Tq5 = new C763260Tq5();
            c763260Tq5.LJIIJ = str;
            c763260Tq5.LJII = new ALambdaS896S0100000_12(c524500Kar, 739);
            c763260Tq5.LJIIJJI = true;
            interfaceC763270Tq6LIZ.LIZ(context4, c763260Tq5).showSheet();
            return true;
        }
        if (!(sharePackage3 instanceof WebSharePackage) || !sharePackage3.getExtras().getBoolean("from_jsb", false)) {
            return true;
        }
        int i2 = this.a.getExtras().getInt("story_type");
        String string = this.a.getExtras().getString("story_json_string", "");
        if (i2 != 0 || !StringUtilsKt.isNonNullOrEmpty(string)) {
            return true;
        }
        IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI3 = ToolsExternalBusinessServiceImpl.LJJJJZI();
        Intrinsics.checkNotNull(string);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        String str7 = this.b;
        NoticeSessionUtilsKt.runOnMain(this, new ALambdaS549S0200000_24(this, context, 91));
        iToolsExternalBusinessServiceLJJJJZI3.LJJ(context, string, atomicBoolean, new C545590LLe(this, context, null, new Ref.LongRef()), str7, "click", false, null);
        return true;
    }
}
